package model;

import java.sql.Date;   

public class Transaction {
    private int userId;
    private int categoryId;
    private double amount;
    private String type;
    private String description;
    private Date transactionDate;

public Transaction(int userId,int categoryId,double amount,String type,String description,Date transactionDate){
    this.userId=userId;
    this.categoryId=categoryId;
    this.amount=amount;
    this.type=type;
    this.description=description;
    this.transactionDate=transactionDate;
}

   //Getter and Setter for Userid
   public int getUserId(){
    return userId;
   }
   public void setUserId(int userId){
    this.userId=userId;
   }

   //Getter and Setter for categoryId
   public int getCategoryId(){
    return categoryId;
   }
   public void setCategoryId(int categoryId){
    this.categoryId=categoryId;
   }

   //Getter and Setter for amount
   public double getAmount(){
    return amount;
   }
   public void setAmount(double amount){
    this.amount=amount;
   }

   //Getter and Setter for Type
   public String getType(){
    return type;
   }
   public void setType(String type){
    this.type=type;
   }

   //Getter and Setter for description
   public String getDescription(){
    return description;
   }
   public void setDescription(String description){
    this.description=description;
   }
    //Getter and Setter for TransactionDate
   public Date getTransactionDate(){
    return transactionDate;
   }
   public void setTransactionDate(Date transactionDate){
    this.transactionDate=transactionDate;
   }
}
