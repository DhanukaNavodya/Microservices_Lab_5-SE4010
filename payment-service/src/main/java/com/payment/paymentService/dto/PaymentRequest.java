package com.payment.paymentService.dto;

public class PaymentRequest {
    private String orderId;
    private double amount;
    private String method;

    public PaymentRequest() {}

    public String getOrderId() { return orderId; }
    public double getAmount() { return amount; }
    public String getMethod() { return method; }

    public void setOrderId(String orderId) { this.orderId = orderId; }
    public void setAmount(double amount) { this.amount = amount; }
    public void setMethod(String method) { this.method = method; }
}