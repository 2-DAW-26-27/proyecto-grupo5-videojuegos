package proyecto5.tiendavideojugos.controllers;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import proyecto5.tiendavideojugos.oauth2.OAuth2ProviderCatalog;

@Controller
public class LoginController {

    private final OAuth2ProviderCatalog providerCatalog;

    public LoginController(OAuth2ProviderCatalog providerCatalog) {
        this.providerCatalog = providerCatalog;
    }

    @GetMapping("/login")
    public String showLogin(HttpSession session, Model model) {
        model.addAttribute("providers", providerCatalog.getProviders());
        Object loginError = session.getAttribute("loginError");
        if (loginError != null) {
            model.addAttribute("loginError", loginError);
            session.removeAttribute("loginError");
        }
        return "login";
    }
}
