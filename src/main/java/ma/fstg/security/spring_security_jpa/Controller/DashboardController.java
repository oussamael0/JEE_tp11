package ma.fstg.security.spring_security_jpa.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DashboardController {

    @GetMapping("/")
    public String index() {
        return "redirect:/login";
    }

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @GetMapping("/admin/dashboard")
    public String admin() {
        return "admin-dashboard";
    }

    @GetMapping("/user/dashboard")
    public String user() {
        return "user-dashboard";
    }
}