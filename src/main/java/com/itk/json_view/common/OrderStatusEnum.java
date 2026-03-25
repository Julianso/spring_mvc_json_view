package com.itk.json_view.common;

public enum OrderStatusEnum {

    NEW(1, "new"),
    DELIVERY(2, "delivery"),
    COMPLETED(3, "completed");

    private final long id;
    private final String status;

    private OrderStatusEnum(long id, String status) {
        this.id = id;
        this.status = status;
    }

    public long getId() {
        return id;
    }

    public String getStatus() {
        return status;
    }
}
