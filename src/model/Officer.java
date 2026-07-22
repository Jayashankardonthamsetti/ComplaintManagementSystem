package model;

public class Officer {

    private int officerId;
    private String officerName;
    private String department;
    private String phone;

    public Officer() {
    }

    public Officer(int officerId, String officerName, String department, String phone) {
        this.officerId = officerId;
        this.officerName = officerName;
        this.department = department;
        this.phone = phone;
    }

    public int getOfficerId() {
        return officerId;
    }

    public void setOfficerId(int officerId) {
        this.officerId = officerId;
    }

    public String getOfficerName() {
        return officerName;
    }

    public void setOfficerName(String officerName) {
        this.officerName = officerName;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }
}