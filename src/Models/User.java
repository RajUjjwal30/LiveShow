package Models;

public class User {
    private String name;
//    private String email;
//    private String password;

    public User(String name){
     //   this.email = email;
        this.name = name;
    //    this.password = password;
    }

    public String getName() {
        return name;
    }

//    public String getEmail() {
//        return email;
//    }
}
