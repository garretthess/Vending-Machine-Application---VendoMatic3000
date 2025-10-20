package com.techelevator;
import java.io.FileOutputStream;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.*;

public class MachineInventory {


    File stockFile = new File("vendingmachine.csv");

    private Integer stock = 5;
    private Integer sales = 0;
    protected Map<String, String> nameLocation = new HashMap<>();
    protected Map<String, Double> namePrice = new HashMap<>();
    protected Map<String, String> nameType = new HashMap<>();

    protected Map<String, Integer> nameStock = new HashMap<>();

    protected Map<String, String> locationName = new HashMap<>();
    protected Map<String, Integer> salesReportMap = new HashMap<>();

    public double currentBalance = 0.00f;


    public Double getCurrentBalance() {
        return this.currentBalance;
    }

    public void setCurrentBalance(Double currentBalance) {
        this.currentBalance = currentBalance;
    }


    public Map<String, Double> getNamePrice() {
        return namePrice;
    }

    public void createInventory() throws IOException {

        File inputFile = null;
        String path = "vendingmachine.csv";
        inputFile = new File(path);
        try (Scanner input = new Scanner(inputFile.getAbsoluteFile())) {

            while (input.hasNextLine()) {

                String lineInput = input.nextLine();
                String[] wordsOnCurrentLine = lineInput.split("\\|");

                String name = wordsOnCurrentLine[1];
                String location = wordsOnCurrentLine[0];
                Double price = Double.parseDouble(wordsOnCurrentLine[2]);
                String type = wordsOnCurrentLine[3];
                nameLocation.put(name, location);
                namePrice.put(name, price);
                nameType.put(name, type);
                nameStock.put(name, stock);
                locationName.put(location, name);
                salesReportMap.put(name, sales);
            }
        }
    }

    public String getSelectionName(String selection) {
        return locationName.get(selection);
    }

    public String getSelectionType(String name) {
        return nameType.get(name);
    }

    public void printItemList() {

        for (String key : nameLocation.keySet()) {

            String location = nameLocation.get(key);
            Double price = namePrice.get(key);
            String type = nameType.get(key);
            Integer stock = nameStock.get(key);

            System.out.println(location + " | " + key + " | $" + price + " | stock: " + stock);

        }
    }

    public boolean isSelectionValid(String selection) {

        return nameLocation.containsValue(selection);
    }

    public boolean isFundsEnough(String name, Double currentBalance) {

        return namePrice.get(name) <= currentBalance;
    }

    public boolean isItemInStock(String name) {

        return nameStock.get(name) > 0;
    }


    public void dispense(String name, String message) throws IOException {


        // print name, cost and money remaining, then message
        Map<String, Double> dispenseCost = getNamePrice();
        Double cost = namePrice.get(name);
        nameStock.put(name, (nameStock.get(name) - 1));
        salesReportMap.put(name, (salesReportMap.get(name) + 1));
        Double remainingbalance = getCurrentBalance() - cost;
        System.out.println(name + ", $" + cost);
        System.out.println("Remaining balance: $" + String.format("%.2f", remainingbalance));
        System.out.println(message);
        setCurrentBalance(remainingbalance);
        String logMessage = name + " " + nameLocation.get(name);
        writeToLog(logMessage, cost);
    }

    public void getChange(Double currentBalance) throws IOException {
        BigDecimal bd = new BigDecimal(currentBalance);
        bd = bd.setScale(2, RoundingMode.HALF_UP);
        double roundedBalance = bd.doubleValue();
        int postQuarterBalance = 0;
        Double processBalance = roundedBalance * 100;
        int balance = processBalance.intValue();
        int originalCurrentBalance = balance;
        final Integer QUARTERS = 25;
        final Integer DIMES = 10;
        final Integer NICKELS = 5;
        int totalQuarters = balance % QUARTERS;
        int totalDimes = balance % DIMES;
        int totalNickels = balance % NICKELS;


        if (balance != 0 && balance % QUARTERS == 0) {
            totalQuarters = balance / QUARTERS;
            setCurrentBalance(0.0);
            balance = 0;
            System.out.println("Change Returned: " + totalQuarters + " quarters.");

        } else {
            balance = balance % QUARTERS;
            totalQuarters = (originalCurrentBalance - balance) / QUARTERS;
            postQuarterBalance = balance;

        }
        if (balance != 0 && balance % DIMES == 0) {
            totalDimes = balance / DIMES;
            setCurrentBalance(0.0);
            balance = 0;
            System.out.println("Change Returned: " + totalQuarters + " quarters and " + totalDimes + " dimes.");
        } else {
            balance = balance % DIMES;
            totalDimes = (postQuarterBalance - balance) / DIMES;

        }
        if (balance != 0 && balance % NICKELS == 0) {
            totalNickels = balance / NICKELS;
            setCurrentBalance(0.0);
            balance = 0;
            System.out.println("Change Returned: " + totalQuarters + " quarters, " + totalDimes + " dimes and " + totalNickels + " nickels.");
        }

        writeToLog("GIVE CHANGE: ", currentBalance);
    }

    public void writeToLog(String logMessage, Double cost) throws IOException {
        File log = new File("log.txt");

        boolean exists = log.exists();
        if (!exists) {
            log.createNewFile();
        } else {
            try (PrintWriter writer = new PrintWriter(new FileOutputStream(log.getAbsolutePath(), true))) {
                LocalDateTime dateTime = LocalDateTime.now();

                // time.minusNanos(10);
                //LocalDate date = LocalDate.parse(dateFormat, DateTimeFormatter.BASIC_ISO_DATE);
                DateTimeFormatter format = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss a");
                String formattedDateTime = dateTime.format(format);
                writer.println(formattedDateTime + " " + logMessage + " $" + String.format("%.2f", cost) + " $" + String.format("%.2f", getCurrentBalance()));
            }
        }
    }

    public void writeToSalesReport() throws IOException {

        double totalSaleDollars = 0.0;
        LocalDateTime dateTime = LocalDateTime.now();
        DateTimeFormatter format = DateTimeFormatter.ofPattern("yyyy_MM_dd-HH_mm_ss-a");
        String formattedDateTime = dateTime.format(format);
        String fileName = formattedDateTime + "-SalesReport.txt";
        File salesReport = new File(fileName);
        boolean exists = salesReport.exists();

        salesReport.createNewFile();
        try (PrintWriter writer = new PrintWriter(new FileOutputStream(salesReport.getAbsolutePath(), true))) {
            for (String name : salesReportMap.keySet()) {

                writer.println(name + "|" + salesReportMap.get(name));

                if (salesReportMap.get(name) > 0) {
                    totalSaleDollars = totalSaleDollars + (salesReportMap.get(name) * namePrice.get(name));
                }
            }
            writer.println("");
            writer.println("**TOTAL SALES** $" + String.format("%.2f", totalSaleDollars));
        }
    }
}



