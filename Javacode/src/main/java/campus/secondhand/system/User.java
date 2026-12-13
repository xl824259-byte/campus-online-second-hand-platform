package campus.secondhand.system;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

import java.time.LocalDate;
import java.time.LocalDateTime;


@TableName("user")
public class User{
    @TableId(type= IdType.AUTO)
    private long id;
    private String account;
    private String hashpassword;
    private String name;
    private String phone;
    private String email;
    private String address;
    private LocalDate birthday;
    private String status;
    private LocalDateTime createdtime;
    private LocalDateTime updatedtime;
    public void setId(long id){
        this.id=id;
    }
    public long getId(){
        return id;
    }
    public void setAccount(String account){
        this.account=account;
    }
    public String getAccount(){
        return account;
    }
    public void setHashpassword(String hashpassword){
        this.hashpassword=hashpassword;
    }
    public String getHashpassword(){
        return hashpassword;
    } public void setName(String name){
        this.name=name;
    }
    public String getName(){
        return name;
    } public void setPhone(String phone){
        this.phone=phone;
    }
    public String getPhone(){
        return phone;
    } public void setEmail(String email){
        this.email=email;
    }
    public String getEmail(){
        return email;
    }
    public void setAddress(String address){
        this.address=address;
    }
    public String getAddress(){
        return address;
    } public void setBirthday(LocalDate birthday){
        this.birthday=birthday;
    }
    public LocalDate getBirthday(){
        return birthday;
    } public void setStatus(String status){
        this.status=status;
    }
    public String getStatus(){
        return status;
    }
    public void setCreatedtime(LocalDateTime createdtime){
        this.createdtime=createdtime;
    }
    public LocalDateTime getCreatedtime(){return createdtime;}

}