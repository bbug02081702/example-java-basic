package org.example;

public class SaveCustomerData {
    public static void main(String[] args) {
        String[] customerNames = new String[10];
        String[] customerEmails = new String[10];
        String[] customerPhoneNumbers = new String[10];
        String[] customerAddresses = new String[10];
        String[] customerCityNames = new String[10];
        String[] customerZipCodes = new String[10];
        int[] customerAge = new int[5];
        customerNames[0] = "Nguyễn Thị Hải Yến";
        customerEmails[0] = "Haiyen@bbugsoft.com";
        customerAge[0] = 28;
        for(int i = 0; i < customerNames.length; i++){
            if(customerNames[i] != null){
                System.out.println("Họ và tên: " + customerNames[i] + " Email: " + customerEmails[i] + " Tuổi: " + customerAge[i]);
            }
        }

    }
}
