package campus.secondhand.system;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import org.apache.ibatis.annotations.Param;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.Map;

@RestController
@RequestMapping("/coshts")
public class UserController {
    private UserService userservice;
    public UserController(UserService userservice){
        this.userservice=userservice;
    }
  public Map<String,Object> safe(User user){
   return Map.of("Id",user.getId(),
           "account",user.getAccount(),
           "name",user.getName(),
           "email",user.getEmail(),
           "address",user.getAddress()==null?"":user.getAddress(),
           "birthday",user.getBirthday()==null?"":user.getBirthday()
           );
    }
    public record Register(
            @NotBlank @Size(max=40) String account,
            @NotBlank @Size(max=40) String hashpassword,
            @NotBlank String name,
            @NotBlank @Pattern(regexp="^1\\d{10}$",message="11位手机号") String phone,
            @Email String email,
            String address, LocalDate birthday){
    }
@PostMapping("/register")
    public Map<String,Object> register(@Valid @RequestBody Register r){
               return Map.of(r.name(),safe(userservice.serviceRegister(r.account(),r.hashpassword(),r.name(),r.phone(),
                       r.email(),r.address(),r.birthday())));
    }
 public record Login(@NotBlank @Size(max=40) String account,
                     @NotBlank @Size(max=40) String password){
    }
    @PostMapping("/login")
public Map<String,Object> Login(@Valid @RequestBody Login l){
return  Map.of("欢迎",safe(userservice.sLogin(l.account(),l.password())));
    }
    @GetMapping("/profile/{id}")
public Map<String,Object> profile(@RequestParam @NotBlank long id){
    return Map.of("user",safe(userservice.Profile(id)));
    }
    public record update(@NotBlank String name,String Address,LocalDate birthday){
}

@PutMapping("/update/{id}")
public Map<String,Object> conUpdate(@RequestParam long id,@Valid @RequestBody update u){
return Map.of("user",safe(userservice.Update(id,u.name(),u.Address(),u.birthday())));
    }
    public record updatepassword(@NotBlank @Size(max=40) String oldpassword,@NotBlank String newpassword){
    }
    @PutMapping("/updatepassword/{id}")
  public Map<String,String> conUpdatepassword(long id,@Valid @RequestBody updatepassword up){
        userservice.updatePassword(id,up.oldpassword,up.newpassword);
      return Map.of("message","密码修改成功");
    }
}
