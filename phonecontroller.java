package Placement.example.demo.controller;

import org.springframework.web.bind.annotation.RequestBody;

@RequestBody('placement/')
public class phonecontroller {
    public phoneservice phoneservice;
    @postmapping('/phone'){
        publicotp verifyphone(@requesbody phone phonenumber){
        return phoneservice.verifyphone(phonenumber);
        }
    }
}
