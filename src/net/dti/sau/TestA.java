package net.dti.sau;

public class TestA {
    public int aa = 10;

    public void showHi() {

    }

    public TestA() {
        System.out.println(111);
    }

    public TestA(int data1) {
        System.out.println(data1);
        this(123.456);
    }

    public TestA(double data2) {
        this();
        System.out.println(data2);
    }
}
