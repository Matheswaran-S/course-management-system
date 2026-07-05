package com.coursemanagement.interfaces;

public interface Purchasable {
    double getPurchasePrice();
    boolean canPurchase(double userBalance);
}
