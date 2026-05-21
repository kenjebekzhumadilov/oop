package oop;

public class BankAccount {
    private String owner;
    private double balance;

    public void setOwner(){
        this.owner = owner;
    }
    public String getOwner(){
        return owner;
    }
    public void setBalance(){
        this.balance = balance;
    }
    public double getBalance(){
        return balance;
    }
    public void deposit(int amount){
        if (amount > 0)balance += amount;
        else System.out.println("An correct summa!");
    }
    public void withdraw(int amount){
        if (amount > 0 && balance >= amount)balance -= amount;
        else System.out.println("Cash not ");

        }
    }

