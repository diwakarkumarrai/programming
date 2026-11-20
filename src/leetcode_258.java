public class leetcode_258 {
//Given an integer num, repeatedly add all its digits until the result has only one digit, and return it.
//this method is typically slow comparing to below method
 public static int addDigit1(int x){
    while(x>=10){
        int sum =0;
        while(x!=0){
            sum=sum+(x%10);
            x=x/10;
        }
        x=sum;
    }
    return x;
}
//this method is typically fast comparing to previous one
public static int addDigit2(int x){
     if(x==0) return 0;
     return 1+(x-1)%9;
}

    public static void main(String[] args) {

        System.out.println(addDigit1(653));
        System.out.println(addDigit2(653));
    }
}
