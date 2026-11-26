package Placement.example.demo.service;
import java.sql.Timestamp;
import org.springframework.stereotype.Service;
import Placement.example.demo.model.phone;
import Placement.example.demo.model.otp;
@Service 
public class phoneservice{
    
    public final phonerespority phonerespority;
    public phoneservice(phonerespority phonerespority){
        this.phonerespority=phonerespority;
    }
    public otp verifyphone(String phoneNumber) {
        // Implementation to verify the phone number
           phone phone= new phone();
         
           if(phone ==null){
            throw new runtimeexception("Phone not found");
           }
           if(phone.gettime().isbefore(Timestamp.now().minusminutes(5))){
            throw new runtimeexception("OTP expired");
           }
           otp opt=new otp();
           opt.setNumber(phoneNumber);
           opt.setTime(Timestamp.now());
           return opt;
    }
}