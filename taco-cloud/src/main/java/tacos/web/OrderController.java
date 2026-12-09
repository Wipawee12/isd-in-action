package tacos.web;

import jakarta.validation.Valid;

<<<<<<< HEAD
=======
import lombok.extern.slf4j.Slf4j;

>>>>>>> 94e30ba0403af0ee104f951c7bfd8731a85ee655
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.SessionAttributes;
import org.springframework.web.bind.support.SessionStatus;

import lombok.extern.slf4j.Slf4j;
import tacos.TacoOrder;
import tacos.User;
import tacos.data.OrderRepository;

@Slf4j
@Controller
@RequestMapping("/orders")
@SessionAttributes("tacoOrder")
public class OrderController {

  private OrderRepository orderRepo;

  public OrderController(OrderRepository orderRepo) {
    this.orderRepo = orderRepo;
  }

  @GetMapping("/current")
<<<<<<< HEAD
  public String orderForm(@AuthenticationPrincipal User user,
=======
  public String orderForm(
      @AuthenticationPrincipal User user,
>>>>>>> 94e30ba0403af0ee104f951c7bfd8731a85ee655
      @ModelAttribute TacoOrder order) {
    if (order.getDeliveryName() == null) {
      order.setDeliveryName(user.getFullname());
    }
    if (order.getDeliveryStreet() == null) {
      order.setDeliveryStreet(user.getStreet());
    }
    if (order.getDeliveryCity() == null) {
      order.setDeliveryCity(user.getCity());
    }
    if (order.getDeliveryState() == null) {
      order.setDeliveryState(user.getState());
    }
    if (order.getDeliveryZip() == null) {
      order.setDeliveryZip(user.getZip());
    }
<<<<<<< HEAD

    return "orderForm";
  }

  @PostMapping
  public String processOrder(@Valid TacoOrder order, Errors errors,
      SessionStatus sessionStatus,
      @AuthenticationPrincipal User user) {

=======
    return "orderForm";
  }

@PostMapping
  public String processOrder(@Valid TacoOrder order, Errors errors,
      SessionStatus sessionStatus,
      @AuthenticationPrincipal User user) {
      
>>>>>>> 94e30ba0403af0ee104f951c7bfd8731a85ee655
    if (errors.hasErrors()) {
      return "orderForm";
    }

    order.setUser(user);
    orderRepo.save(order);

    log.debug("Order submitted: {}", order);
    sessionStatus.setComplete();

    return "redirect:/";
  }

}
