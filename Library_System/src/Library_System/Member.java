
package Library_System;

public class Member {
    
    //attributes
    private String memberID;
    private String firstName;
    private String lastName;
    private int birthYear;
    
    //constructors
    public Member(){
        
    }
    
    public Member(String memberID, String firstName, String lastName, int birthYear) {
        this.memberID = memberID;
        this.firstName = firstName;
        this.lastName = lastName;
        this.birthYear = birthYear;
    }
    
    //getters and setters
    public String getMemberID() {
        return memberID;
    }

    public void setMemberID(String memberID) {
        this.memberID = memberID;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public int getBirthYear() {
        return birthYear;
    }

    public void setBirthYear(int birthYear) {
        this.birthYear = birthYear;
    }
    
    //toString to return member information
    @Override
    public String toString() {
        StringBuilder m = new StringBuilder();
        m.append("Member Information\n");
        m.append("ID= " + memberID + "\n");
        m.append("Name= " + firstName + " " + lastName + "\n");
        m.append("Birth Year= " + birthYear + "\n");
        
        return m.toString();  
    }
    
    
}
