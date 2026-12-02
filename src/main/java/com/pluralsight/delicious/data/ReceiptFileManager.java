package com.pluralsight.delicious.data;

import com.pluralsight.delicious.model.Order;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ReceiptFileManager {
    private LocalDateTime localDateTime = LocalDateTime.now();
    private final DateTimeFormatter DATETIMEFORMATTER = DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss");
    private Order order;

    public ReceiptFileManager(Order order) {
        this.order = order;
    }

    public void saveReceipt(){
        try {
            BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter("receipts/" + DATETIMEFORMATTER.format(localDateTime) + ".txt"));
            bufferedWriter.write(order.orderItems() + "Purchase Total: " +order.getTotalPrice());
            bufferedWriter.close();
            System.out.println("Receipt Saved");
        }catch (IOException e) {
            System.out.println("Error creating receipt!");
        }
    }
}
