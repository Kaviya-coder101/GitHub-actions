package springbootkafkaexample.service;

public class ServiceOrderResponse {

    private String serviceOrderId;
    private String status;
    private String reason;

    public ServiceOrderResponse() {
    }

    public ServiceOrderResponse(String serviceOrderId, String status, String reason) {
        this.serviceOrderId = serviceOrderId;
        this.status = status;
        this.reason = reason;
    }

    public String getServiceOrderId() {
        return serviceOrderId;
    }

    public void setServiceOrderId(String serviceOrderId) {
        this.serviceOrderId = serviceOrderId;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }
}