package proyecto5.tiendavideojugos.controllers;

import jakarta.servlet.http.HttpSession;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import proyecto5.tiendavideojugos.entities.User;
import proyecto5.tiendavideojugos.entities.UserIdentity;
import proyecto5.tiendavideojugos.oauth2.OAuth2ProviderCatalog;
import proyecto5.tiendavideojugos.repositories.UserRepository;
import proyecto5.tiendavideojugos.services.OAuth2AccountService;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Controller
public class AccountController {

    public static final String LINKING_USER_ID = "LINKING_OAUTH2_USER_ID";

    private final UserRepository userRepository;
    private final OAuth2AccountService accountService;
    private final OAuth2ProviderCatalog providerCatalog;

    public AccountController(UserRepository userRepository,
                             OAuth2AccountService accountService,
                             OAuth2ProviderCatalog providerCatalog) {
        this.userRepository = userRepository;
        this.accountService = accountService;
        this.providerCatalog = providerCatalog;
    }

    @GetMapping("/accounts")
    public String showAccounts(@AuthenticationPrincipal UserDetails userDetails,
                               HttpSession session,
                               Model model) {
        User user = userRepository.findByUsername(userDetails.getUsername()).orElseThrow();
        List<UserIdentity> identities = accountService.getIdentities(user.getId());
        Set<String> linkedProviders = identities.stream()
                .map(UserIdentity::getProvider)
                .collect(Collectors.toSet());

        model.addAttribute("user", user);
        model.addAttribute("identities", identities);
        model.addAttribute("linkedProviders", linkedProviders);
        model.addAttribute("providers", providerCatalog.getProviders());

        Object msg = session.getAttribute("accountMessage");
        if (msg != null) {
            model.addAttribute("accountMessage", msg);
            session.removeAttribute("accountMessage");
        }
        Object err = session.getAttribute("accountError");
        if (err != null) {
            model.addAttribute("accountError", err);
            session.removeAttribute("accountError");
        }
        return "accounts";
    }

    @GetMapping("/accounts/link/{provider}")
    public String startLink(@PathVariable String provider,
                            @AuthenticationPrincipal UserDetails userDetails,
                            HttpSession session) {
        User user = userRepository.findByUsername(userDetails.getUsername()).orElseThrow();
        session.setAttribute(LINKING_USER_ID, user.getId());
        return "redirect:/oauth2/authorization/" + provider.toLowerCase();
    }

    @PostMapping("/accounts/unlink/{provider}")
    public String unlink(@PathVariable String provider,
                         @AuthenticationPrincipal UserDetails userDetails,
                         HttpSession session) {
        User user = userRepository.findByUsername(userDetails.getUsername()).orElseThrow();
        try {
            accountService.unlink(user.getId(), provider.toLowerCase());
            session.setAttribute("accountMessage", "Cuenta de " + provider + " desvinculada.");
        } catch (Exception e) {
            session.setAttribute("accountError", e.getMessage());
        }
        return "redirect:/accounts";
    }
}
