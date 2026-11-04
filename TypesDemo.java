public class TypesDemo {
    public static void main(String[] args) {
        byte b=1;
        short s=55;
        int i=5788;
        long l = 8585858585l;
        float f = 1.25f;
        double d=15.252125;
        char c = '=';
        boolean bo = true;
        System.out.println(b);
        System.out.println(s);
        System.out.println(i);
        System.out.println(l);
        System.out.println(f);
        System.out.println(d);
        System.out.println(c);
        System.out.println(bo);


        int ff=5;
        int gg=8;
        int temp = ff;
//        ff=gg;
//        gg=temp;
//        System.out.println(ff);
//        System.out.println(gg);
        ff = ff^gg;
        gg = ff^gg;
                    ff = ff^gg;
        System.out.println(ff);
        System.out.println(gg);

    }

}
