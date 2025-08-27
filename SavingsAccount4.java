public class SavingsAccount4 {
    public String name;
    public double balance;
    public double rate;
    public int term;
    public int monthRemaining;

public void setTermAndRate(int t){
    if(t>=0 && t<12)
    rate = 0.005;
    else if(t>=12 && t<24)
    rate = 0.010;
    else if(t>=24 && t<36)
    rate = 0.015;
    else if(t>=36 && t<48)
    rate = 0.020;
    else if(t>=48 && t<=60)
    rate = 0.025;
    else{
        System.out.println("Invalid Term");
        t = 0;
    }
    term = t;
    monthRemaining = t;
}//end method setTermAndRate

public void earnInterest(){
    if(monthRemaining > 0){
        balance  += balance * rate / 12;
        monthRemaining--;
        System.out.println("Balance: $" + balance);
        System.out.println("Rate: " +rate);
        System.out.println("Months Remaining: " + monthRemaining);
    }
    else{
        System.out.println("Bond Matured");
    }//endif
    }//end method earnInterest
     }//end class Bond
