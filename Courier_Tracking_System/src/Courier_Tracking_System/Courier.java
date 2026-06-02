package Courier_Tracking_System;

public class Courier {

    private int courierId;
    private String senderName;
    private String receiverName;
    private String contactNumber;
    private String source;
    private String destination;
    private String status;

    public Courier(int courierId, String senderName,
                   String receiverName,
                   String contactNumber,
                   String source,
                   String destination,
                   String status) {

        this.courierId = courierId;
        this.senderName = senderName;
        this.receiverName = receiverName;
        this.contactNumber = contactNumber;
        this.source = source;
        this.destination = destination;
        this.status = status;
    }

    public int getCourierId() {
        return courierId;
    }

    public String getSenderName() {
        return senderName;
    }

    public String getReceiverName() {
        return receiverName;
    }

    public String getContactNumber() {
        return contactNumber;
    }

    public String getSource() {
        return source;
    }

    public String getDestination() {
        return destination;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {

        return "\nCourier ID : " + courierId +
                "\nSender : " + senderName +
                "\nReceiver : " + receiverName +
                "\nContact : " + contactNumber +
                "\nSource : " + source +
                "\nDestination : " + destination +
                "\nStatus : " + status;
    }
}
