package campus.secondhand.system;

import jakarta.transaction.Transactional;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class UserService {
    private final UserMapper mapper;
    private final BCryptPasswordEncoder encoder;

    public UserService(UserMapper mapper, BCryptPasswordEncoder encoder) {
        this.mapper = mapper;
        this.encoder = encoder;
    }

    @Transactional
    public User register(String account, String password, String name, String phone, String email, String address,
                         LocalDate birthday) {
        long count = mapper.selectCountByAccount(account);
        if (count > 0) {
            throw new IllegalArgumentException("该账户已被注册");
        }
        User user = new User();
        user.setAccount(account);
        user.setName(name);
        user.setPhone(phone);
        user.setEmail(email);
        user.setAddress(address);
        user.setBirthday(birthday);
        user.setStatus("ACTIVE");
        user.setHashpassword(encoder.encode(password));
        mapper.insert(user);
        return user;
    }

    public String Login(String account, String password) {
        User user = mapper.selectByAccount(account);
        if (!encoder.matches(password, user.getHashpassword())) {
            throw new IllegalArgumentException("账号或密码错误");
        }
        if (!"ACTIVE".equals(user.getStatus())) {
            throw new IllegalArgumentException("该账户不可用");
        }
        return "欢迎回来" + user.getName();
    }

    public User Profile(long id) {
        User user=mapper.selectById(id);
        if(user==null){
            throw new IllegalArgumentException("该用户不存在");
        }
        return user;
    }

    public void  updatePassword(long id,String oldpassword,String  newpassword){
        User user=mapper.selectById(id);
       if(!encoder.matches(oldpassword,user.getHashpassword())){
           throw new IllegalArgumentException("密码错误");
       }
       String newhashpassword=encoder.encode(newpassword);
       user.setHashpassword(newhashpassword);
       mapper.updateById(user);
    }
}


