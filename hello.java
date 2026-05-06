class hello {
    public static void main(String[] args) {
        String name="World";
        System.out.println(name);
        int num=10;
        float fnum = 10.75f;
        int numm = (int) fnum;
        char ch = 'A';
        boolean bool = true;
        double dnum = 20.99;
        System.out.println(dnum);
        System.out.println(bool);
        System.out.println(ch);
        System.out.println("Float: " + fnum);
        System.out.println("Int: " + numm);
        System.out.println(((Object)num).getClass().getSimpleName());
        System.out.println(name.getClass().getSimpleName());

        System.out.println("Hello, World!");
    }
}
