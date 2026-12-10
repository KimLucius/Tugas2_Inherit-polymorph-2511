package soal2;

public class B extends A {
    private int nilai = 5;

    public B() {
        super();
        System.out.println("B dibuat, nilai=" + nilai);
    }

    @Override
    public void init() {
        System.out.println("init B, nilai=" + nilai);
    }
}
