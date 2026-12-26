package model;

public class Member {
    private int memberId;
    private String name;
    private String email;
    private String phone;

    // Default Constructor
    public Member(){

    }

    // Parameterized Constructor
    public Member(int memberId, String name, String email, String phone) {
       this.memberId = memberId;
       this.name = name;
       this.email = email;
       this.phone = phone;
    }
    // member Id -> getter and setter method
    public int getMemberId() {
        return memberId;
    }

    public void setMemberId(int memberId) {
        this.memberId = memberId;
    }

    // name -> getter and setter method
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    // email -> getter and setter method
    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
    // phone -> getter and setter method
    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }
}
