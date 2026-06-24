public class School {
}

abstract class User(){
    private int userId;
    private String name;
    private String email;

    public User(int userId, String name, String email) {
        this.userId = userId;
        this.name = name;
        this.email = email;
    }
    public int getUserId() {
        return userId;
    }
    public String getName() {
        return name;
    }
    public String getEmail() {
        return email;
    }

    public void login(){
        System.out.println("Login Successful");
    }

    public void logout(){
        System.out.println("Logout Successful");
    }
}

class Lecturer extends User{
    private String specialization;
}

