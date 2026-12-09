package tacos.security;
<<<<<<< HEAD
=======

>>>>>>> 94e30ba0403af0ee104f951c7bfd8731a85ee655
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
<<<<<<< HEAD
=======

>>>>>>> 94e30ba0403af0ee104f951c7bfd8731a85ee655
import tacos.data.UserRepository;

@Controller
@RequestMapping("/register")
public class RegistrationController {
<<<<<<< HEAD
  
  private UserRepository userRepo;
  private PasswordEncoder passwordEncoder;

  public RegistrationController(
      UserRepository userRepo, PasswordEncoder passwordEncoder) {
    this.userRepo = userRepo;
    this.passwordEncoder = passwordEncoder;
  }
  
=======

  private final UserRepository userRepo;
  private final PasswordEncoder passwordEncoder;

  public RegistrationController(UserRepository userRepo, PasswordEncoder passwordEncoder) {
    this.userRepo = userRepo;
    this.passwordEncoder = passwordEncoder;
  }

>>>>>>> 94e30ba0403af0ee104f951c7bfd8731a85ee655
  @GetMapping
  public String registerForm() {
    return "registration";
  }
<<<<<<< HEAD
  
=======

>>>>>>> 94e30ba0403af0ee104f951c7bfd8731a85ee655
  @PostMapping
  public String processRegistration(RegistrationForm form) {
    userRepo.save(form.toUser(passwordEncoder));
    return "redirect:/login";
  }
<<<<<<< HEAD

}
=======
}
>>>>>>> 94e30ba0403af0ee104f951c7bfd8731a85ee655
