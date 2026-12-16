package proyecto5.tiendavideojugos.controllers;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import proyecto5.tiendavideojugos.dto.OAuth2RegisterForm;
import proyecto5.tiendavideojugos.dto.RegisterForm;
import proyecto5.tiendavideojugos.entities.User;
import proyecto5.tiendavideojugos.oauth2.OAuth2ProviderCatalog;
import proyecto5.tiendavideojugos.oauth2.PendingOAuth2Registration;
import proyecto5.tiendavideojugos.services.SignInService;
import proyecto5.tiendavideojugos.services.UserRegistrationService;

@Controller
public class RegistrationController {

    public static final String PENDING_REGISTRATION = "PENDING_OAUTH2_REGISTRATION";

    private final UserRegistrationService registrationService;
    private final SignInService signInService;
    private final OAuth2ProviderCatalog providerCatalog;

    public RegistrationController(UserRegistrationService registrationService,
                                  SignInService signInService,
                                  OAuth2ProviderCatalog providerCatalog) {
        this.registrationService = registrationService;
        this.signInService = signInService;
        this.providerCatalog = providerCatalog;
    }

    @GetMapping("/register")
    public String showRegisterForm(Model model) {
        model.addAttribute("form", new RegisterForm());
        model.addAttribute("providers", providerCatalog.getProviders());
        return "register";
    }

    @PostMapping("/register")
    public String processRegister(@Valid @ModelAttribute("form") RegisterForm form,
                                  BindingResult result,
                                  Model model,
                                  HttpServletRequest request,
                                  HttpServletResponse response) {
        model.addAttribute("providers", providerCatalog.getProviders());
        if (result.hasErrors()) {
            return "register";
        }
        try {
            User user = registrationService.registerClassic(form.getUsername(), form.getEmail(), form.getPassword());
            UserDetails userDetails = signInService.load(user.getUsername());
            signInService.signIn(userDetails, request, response);
            return "redirect:/";
        } catch (IllegalArgumentException e) {
            model.addAttribute("errorMessage", e.getMessage());
            return "register";
        }
    }

    @GetMapping("/register/oauth2")
    public String showOAuth2RegisterForm(HttpSession session, Model model) {
        PendingOAuth2Registration pending = (PendingOAuth2Registration) session.getAttribute(PENDING_REGISTRATION);
        if (pending == null) {
            return "redirect:/login";
        }
        OAuth2RegisterForm form = new OAuth2RegisterForm();
        form.setUsername(registrationService.suggestUsername(pending));
        form.setEmail(pending.email());

        model.addAttribute("pending", pending);
        model.addAttribute("form", form);
        return "register-oauth2";
    }

    @PostMapping("/register/oauth2")
    public String processOAuth2Register(@Valid @ModelAttribute("form") OAuth2RegisterForm form,
                                        BindingResult result,
                                        HttpSession session,
                                        Model model,
                                        HttpServletRequest request,
                                        HttpServletResponse response) {
        PendingOAuth2Registration pending = (PendingOAuth2Registration) session.getAttribute(PENDING_REGISTRATION);
        if (pending == null) {
            return "redirect:/login";
        }
        model.addAttribute("pending", pending);
        if (result.hasErrors()) {
            return "register-oauth2";
        }
        String finalEmail = pending.emailVerified() ? pending.email() : form.getEmail();
        try {
            User user = registrationService.registerOAuth2(form.getUsername(), finalEmail, pending);
            session.removeAttribute(PENDING_REGISTRATION);
            UserDetails userDetails = signInService.load(user.getUsername());
            signInService.signIn(userDetails, request, response);
            return "redirect:/";
        } catch (IllegalArgumentException e) {
            model.addAttribute("errorMessage", e.getMessage());
            return "register-oauth2";
        }
    }
}
