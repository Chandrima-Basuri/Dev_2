package com.capgemini.calculator;
enum OrderStatus {
    NEW, PROCESSING, COMPLETED, CANCELLED
}
public class Assign2 {

	    public boolean canCancel(OrderStatus status) {
	        return status == OrderStatus.NEW;
	    }
}
