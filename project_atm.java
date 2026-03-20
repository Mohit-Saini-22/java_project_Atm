package opps;

import java.util.Scanner;

public class project_atm {

    class atm{
        float balance;
        int pin=5674;

        Scanner sc=new Scanner(System.in);
        public void checkpin(){
            System.out.println("enter ypur pin");
           
            int enterpin=sc.nextInt();
            if(enterpin==pin){
                menu();


            }
            else{
                System.out.println("Please enter valid Pin");
                menu();
            }

        }

        public void menu(){
            System.out.println("enter your choise");
            System.out.println("1. check A/C Balance");
            System.out.println("2. withdraw Money");
            System.out.println("3. Exit");

            Scanner sc=new Scanner(System.in);
            int opt=sc.nextInt();

            if(opt==1){
                checkBlance();
            }
            else if(opt==2){
                withdrawMoney();
            }
            else if(opt==3){
                despositeMoney();
            }
            else if(opt==4){
                return;

            }
            else{
                System.out.println("Enter a valid choice");

            }
            menu();

            
            
        
        

        }
        public void checkBlance(){
            System.out.println("Balance" + balance);
            menu();
        }
        public void withdrawMoney(){
            System.out.println("enter amount");
            float amount=sc.nextFloat();
            if(amount>balance){
                System.out.println("insufficient Balance");

            }
            else{
                balance=balance-amount;
                System.out.println("money withwraw Sucessful");
               
                
            }
            menu();

           
            
            


            
        }
        public void despositeMoney(){
            System.out.println("enter your amount ");
            Scanner sc=new Scanner(System.in);
            float amount=sc.nextFloat();
            balance=balance+amount;
            System.out.println("Money deposited sucessfully");

        }





    }

    public static void main(String[] args) {
        
        project_atm Atm =new project_atm();
        atm userATM = Atm.new atm();
        userATM.checkpin(); 
        

       


    }

    
}
