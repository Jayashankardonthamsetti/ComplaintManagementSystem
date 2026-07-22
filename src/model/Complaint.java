package model;

import java.sql.Date;

public class Complaint {

    private int complaintId;
    private int userId;
    private int officerId;
    private String complaintType;
    private String description;
    private Date complaintDate;
    private String status;

    public Complaint() {
    }

    public Complaint(int complaintId, int userId, int officerId, String complaintType,
                     String description, Date complaintDate, String status) {

        this.complaintId = complaintId;
        this.userId = userId;
        this.officerId = officerId;
        this.complaintType = complaintType;
        this.description = description;
        this.complaintDate = complaintDate;
        this.status = status;
    }

    public int getComplaintId() {
        return complaintId;
    }

    public void setComplaintId(int complaintId) {
        this.complaintId = complaintId;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public int getOfficerId() {
        return officerId;
    }

    public void setOfficerId(int officerId) {
        this.officerId = officerId;
    }

    public String getComplaintType() {
        return complaintType;
    }

    public void setComplaintType(String complaintType) {
        this.complaintType = complaintType;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Date getComplaintDate() {
        return complaintDate;
    }

    public void setComplaintDate(Date complaintDate) {
        this.complaintDate = complaintDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}