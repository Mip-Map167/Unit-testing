import java.util.Scanner;
import java.math.*;

public class Main {
    public static void main(String[] args) {
        System.out.println("Выбрите способ умножения");
        System.out.println("1-через сложение");
        System.out.println("2-через деления");
        System.out.println("3-через логарифмы");
        System.out.println("4-через multply");
        System.out.println("5-через рекурсию");
        Scanner scan =new Scanner(System.in);
        System.out.println("Введите номер сбособа:");
        int p= scan.nextInt();
        if(p>0&&p<6){
            System.out.println("Введите первое чесло");
            double a = scan.nextDouble();
            System.out.println("Введите второе чесло");
            double b = scan.nextDouble();
            if(p==1) {
                //1-
                Multi multi = new Multi();
                System.out.println(multi.addmulti(a,b));

            } else if (p==2) {
                //2-
                Multi multi =new Multi();
                System.out.println(multi.delmulti(a,b));}
            else if (p==3) {
                //3-
                Multi multi =new Multi();
                System.out.println(multi.logmulti(a,b));
            }
            else if (p==4) {
                //4-
                Multi multi =new Multi();
                System.out.println(multi.bigdicemalmulti(a,b));
            } else if (p==5) {
                //5-
                Multi mult =new Multi();
                System.out.println(mult.multiply(a,b));

            }}else {
            System.out.println("NOTHING!!!");
        }
    }
}
class Multi{
    public  double multiply(double a, double b){
        if( b ==0){
            return 0;
        }
        if (b < 0){
            return -multiply(a, -b);
        }
        return a+multiply(a,b - 1);
    }
    public double addmulti(double a, double b){
        double c=0;
        for (int i = 0; b > i; i++){
            c =c+ a;
        }
        return c;
    }
    public double delmulti(double a ,double b){
        double c =a/(1/b);;
        return c;
    }
    public double logmulti(double a, double b){
        double loga =Math.log(a);
        double logb =Math.log(b);
        double res =Math.exp(loga +logb);
        long resu =Math.round(res);
        return resu;
    }
    public Integer bigdicemalmulti(double a, double b){
        BigDecimal num1 = new BigDecimal(a);
        BigDecimal num2 = new BigDecimal(b);
        BigDecimal resu = num1.multiply(num2);
        Integer intvalue = resu.intValue();
        return intvalue;
    }


}
