import org.springframework.web.bind.annotation.*;
@RestController
public class DemoController {
  @GetMapping("/items")
  public String items(@RequestParam String sort) throws Exception {
    Class<?> clazz = Class.forName(sort);
    return "ok";
  }
}
