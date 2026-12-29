package cit.practice.spring.security.Exceptions.user;

public class UsernameNotFoundException extends org.springframework.security.core.userdetails.UsernameNotFoundException {
    public UsernameNotFoundException(){
        super("Username Not Found");
    }
}
