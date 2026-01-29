public class TypeCasting {
   /*  public static void main(String[] args){
        {
        byte b1,b2;
        short s1,s2;
        b1=120;
        s1=127;
        b2=(byte)s1;
        s2=b1;
        System.out.println("Value of byte b1:"+b1+"and short s1:"+s1);
        System.out.println("after casting Value of byte b2:" +b2+"and short s2: "+s2);

        }
    } */


    public static void main(String[] args) {
        {
            int n;
            double d;
            float f;
            n=26567;
            d=n;
            f=n;
            System.out.println("Value of n: "+n+"f:"+f+"d:"+d);
            f=145.56f;
            n=(int)f;
            d=f;
            System.out.println("Value of n:"+n+"f:"+f+"d:"+d);
            d=1234.5689754;
            n=(int)d;
            f=(float)d;
            System.out.println("Value of n:"+n+"f:"+f+"d:"+d);


            System.out.println((2+3.5)-15*2+5/2);
            
        }
    }






    }