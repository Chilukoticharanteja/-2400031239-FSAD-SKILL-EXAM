package com.klef.fsad.exam.service;

import java.util.List;
import com.klef.fsad.exam.model.SupplierOrder;

public interface SupplierOrderService
{
    public SupplierOrder addSupplierOrder(SupplierOrder order);

    public List<SupplierOrder> viewAllOrders();
}