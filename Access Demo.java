//Name-Himadriza Phukan,Roll no.- 33

class Test {
    int a;
    public int b;
    private int c;

    void setc(int i) {
        c = i;
    }

    int getc() {
        return c;
    }
}

class AccessDemo {
    public static void main(String args[]) {

        Test ob = new Test();

        ob.a = 10;
        ob.b = 20;
        ob.setc(30);

        System.out.println("a = " + ob.a);
        System.out.println("b = " + ob.b);
        System.out.println("c = " + ob.getc());
    }
}




//output
a=10
b=20
c=30
