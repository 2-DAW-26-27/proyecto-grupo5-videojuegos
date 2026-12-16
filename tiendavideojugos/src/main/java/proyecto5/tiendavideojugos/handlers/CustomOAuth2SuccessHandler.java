package proyecto5.tiendavideojugos.handlers;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.oauth2.client.authentication.OAuth2AuthenticationToken;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.stereotype.Component;
import proyecto5.tiendavideojugos.controllers.AccountController;
import proyecto5.tiendavideojugos.controllers.RegistrationController;
import proyecto5.tiendavideojugos.entities.User;
import proyecto5.tiendavideojugos.oauth2.OAuth2UserInfo;
import proyecto5.tiendavideojugos.oauth2.OAuth2UserInfoFactory;
import proyecto5.tiendavideojugos.oauth2.PendingOAuth2Registration;
import proyecto5.tiendavideojugos.repositories.UserRepository;
import proyecto5.tiendavideojugos.services.OAuth2AccountService;
import proyecto5.tiendavideojugos.services.SignInService;

import java.io.IOException;
import java.util.Optional;

@Component
public class CustomOAuth2SuccessHandler implements AuthenticationSuccessHandler {

    private final OAuth2AccountService accountService;
    private final SignInService signInService;
    private final UserRepository userRepository;

    public CustomOAuth2SuccessHandler(OAuth2AccountService accountService,
                                      SignInService signInService,
                                      UserRepository userRepository) {
        this.accountService = accountService;
        this.signInService = signInService;
        this.userRepository = userRepository;
    }

    @Override
    public void onAuthenticationSuccess(HttpServletRequest request,
                                        HttpServletResponse response,
                                        Authentication authentication) throws IOException, ServletException {
        OAuth2AuthenticationToken token = (OAuth2AuthenticationToken) authentication;
        String provider = token.getAuthorizedClientRegistrationId();
        OAuth2UserInfo info = OAuth2UserInfoFactory.from(provider, token.getPrincipal());

        HttpSession session = request.getSession();
        Long linkingUserId = (Long) session.getAttribute(AccountController.LINKING_USER_ID);

        if (linkingUserId != null) {
            session.removeAttribute(AccountController.LINKING_USER_ID);
            try {
                accountService.link(linkingUserId, info);
                session.setAttribute("accountMessage", "Cuenta de " + provider + " vinculada correctamente.");
            } catch (Exception e) {
                session.setAttribute("accountError", e.getMessage());
            }
            User localUser = userRepository.findById(linkingUserId).orElseThrow();
            UserDetails userDetails = signInService.load(localUser.getUsername());
            signInService.signIn(userDetails, request, response);
            response.sendRedirect("/accounts");
            return;
        }

        Optional<User> user = accountService.resolveUser(info);

        if (user.isEmpty()) {
            signInService.signOut(request, response);
            HttpSession newSession = request.getSession(true);
            newSession.setAttribute(RegistrationController.PENDING_REGISTRATION, PendingOAuth2Registration.from(info));
            response.sendRedirect("/register/oauth2");
            return;
        }

        if (!user.get().isEnabled()) {
            signInService.signOut(request, response);
            request.getSession(true).setAttribute("loginError", "La cuenta de usuario está deshabilitada.");
            response.sendRedirect("/login");
            return;
        }

        UserDetails userDetails = signInService.load(user.get().getUsername());
        signInService.signIn(userDetails, request, response);
        response.sendRedirect("/");
    }
}
