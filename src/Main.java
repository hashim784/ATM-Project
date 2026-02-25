import java.sql.*;
import java.util.Scanner;

class  Atm{
    private int balance;
    private  int pin=0;
    private  int enteredpin;
    private static final String url="jdbc:mysql://localhost:3307/atm";
    private static final String user="root";
    private static final String password="Hashim3000@";

    public Atm() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Your PIN");
        enteredpin = sc.nextInt();
        databaseCheck();

    }
    public void menu(){


        while (true) {
            System.out.println("Press 1 for Balance inquire ");
            System.out.println("Press 2 for Withdraw Balance ");
            System.out.println("Press 3 for Deposit Balance ");
            System.out.println("Press 4 for Exit");

            Scanner sc = new Scanner(System.in);
            int choose = sc.nextInt();
            switch (choose){
                case 1:
                    balanceInquire();
                    break;
                case  2:
                    withdrawBalance();
                    break;
                case 3:
                    depositBalance();
                    break;
                case 4:
                    return;
                default:
                    System.out.println("InValid Choice");
            }

        }
    }
    private int amount;
    private void balanceInquire(){
        System.out.println("Balance: "+ balance);
    }
    private void withdrawBalance(){
        System.out.println("Enter amount for withdraw: ");
        Scanner sc = new Scanner(System.in);
        amount = sc.nextInt();
        balance = balance - amount;
        databaseUpdate();
        System.out.println("Withdraw amount: " +amount +" Remaing Balance: "+balance);


    }
    private void depositBalance(){
        System.out.println("Enter amount for Deposit amount : ");
        Scanner sc = new Scanner(System.in);
        amount = sc.nextInt();
        balance = balance + amount;
        databaseUpdate();
        System.out.println("Deposit amount: " +amount +" Remaing Balance: "+balance);
    }

    private void databaseCheck (){
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
        try{
            Connection connection = DriverManager.getConnection(url,user,password);
            String query = "SELECT balance from users WHERE pin = ?";
            PreparedStatement preparedStatement = connection.prepareStatement(query);

                preparedStatement.setInt(1, enteredpin);

                ResultSet resultSet = preparedStatement.executeQuery();

                if (resultSet.next()) {
                     pin = enteredpin;
                    balance = resultSet.getInt("balance");

                      menu();

                    System.out.println("balance db: " + balance);
                } else {
                    System.out.println("wrong Pin");
                }


        } catch (
                SQLException e) {
            e.printStackTrace();
        }
    }
    private void databaseUpdate (){
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
        try{
            Connection connection = DriverManager.getConnection(url,user,password);
            String query = "UPDATE users SET balance = ? WHERE pin = ?";
            PreparedStatement preparedStatement = connection.prepareStatement(query);
            preparedStatement.setInt(1,balance);
            preparedStatement.setInt(2,enteredpin);
            preparedStatement.executeUpdate();
        } catch (
                SQLException e) {
            e.printStackTrace();
        }}}
public class Main {
    public static void main(String[] args){
        Atm atm = new Atm();

    }
}
