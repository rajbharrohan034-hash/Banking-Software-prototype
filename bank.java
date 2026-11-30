import java.util.Scanner;
interface Payment{
    void Withdraw(double ammount,int acc);
}
class Account implements Payment{
    static int count=0;
    double balance;
    String Name;
    String Bank;
    int accno;
    Account(String n,int b,String Bank,int no){
        Name=n;
        balance=b;
        this.Bank=Bank;
        accno=no;
        count++;


    }
    public void Withdraw(double ammount,int acc){
        if(acc==accno&&ammount>0 && ammount<=balance){
            System.out.println("Account holder name"+Name);
            System.out.println("Bank name"+Bank);
            balance=balance-ammount;
            System.out.println("Withdrawl Successfull From Account : "+Name);

            System.out.println("Avalable Balance="+balance);

        }
        else if(acc!=accno){
            System.out.println("Incorrect PIN");
        }
        else{
            System.out.println("Ivalid input insufficeient balance");
        }
    }

}
class bank{
    public static void main(String [] args){
        Account A1=new Account("Yash Kumar",50000,"Bank of baroda",1574);
        Account A2=new Account("Ranjeet kumar",25000,"union bank of india",1394);
        Account A3=new Account("Ram kishan",38000,"Sbi",3481);
        Account A4=new Account("Ragini",20000,"UNion bank of india",1692);
        Account A5=new Account("Shamla devi",2000,"Indian bank Alahabad",3302);

        System.out.println("Number of accounts are:"+Account.count);
        System.out.println("Account 1:"+A1.Name+"  Bank name:"+A1.Bank+"  avalable balance:"+A1.balance);
        System.out.println("Account 2:"+A2.Name+"  Bank name:"+A2.Bank+"  avalable balance:"+A2.balance);
        System.out.println("Account 3:"+A3.Name+"  Bank name:"+A3.Bank+"  avalable balance:"+A3.balance);
        System.out.println("Account 4:"+A4.Name+"  Bank name:"+A4.Bank+"  avalable balance:"+A4.balance);
        System.out.println("Account 5:"+A5.Name+"  Bank name:"+A5.Bank+"  avalable balance:"+A5.balance);

        System.out.println("Enter the account holder name ");
        Scanner sc=new Scanner(System.in);
        String ch=sc.nextLine();
        switch(ch){
            case "yash":
                System.out.println("Enter ammount");
                double amm1=sc.nextInt();

                System.out.println("Enter PIN");
                int pin1=sc.nextInt();
                A1.Withdraw(amm1,pin1);
                break;
            case "ragini":
                System.out.println("Enter ammount");
                double amm2=sc.nextInt();

                System.out.println("Enter PIN");
                int pin2=sc.nextInt();
                A1.Withdraw(amm2,pin2);
                break;
            case "ranjeet":
                System.out.println("Enter ammount");
                double amm3=sc.nextInt();

                System.out.println("Enter PIN");
                int pin3=sc.nextInt();
                A1.Withdraw(amm3,pin3);
                break;
            case "shamla":
                System.out.println("Enter ammount");
                double amm4=sc.nextInt();

                System.out.println("Enter PIN");
                int pin4=sc.nextInt();
                A1.Withdraw(amm4,pin4);
                break;
            case "ram":
                System.out.println("Enter ammount");
                double amm5=sc.nextInt();

                System.out.println("Enter PIN");
                int pin5=sc.nextInt();
                A1.Withdraw(amm5,pin5);
                break;
            
        }

    }
}