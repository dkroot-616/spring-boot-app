package com.example.order.model;

public class ReturnRecord {
    private String returnId;
    private String reason;
    private Double refundAmount;
    private String processedDate;

    public String getReturnId() {
        return returnId;
    }

    public void setReturnId(String v) {
        this.returnId = v;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String v) {
        this.reason = v;
    }

    public Double getRefundAmount() {
        return refundAmount;
    }

    public void setRefundAmount(Double v) {
        this.refundAmount = v;
    }

    public String getProcessedDate() {
        return processedDate;
    }

    public void setProcessedDate(String v) {
        this.processedDate = v;
    }
}
