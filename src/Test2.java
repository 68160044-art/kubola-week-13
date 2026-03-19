
class One2 {
    One2() {
        System.out.println("1");
    }
    public void print1() {
        System.out.println("one");
    }
}
public class Test2 {
    public static void main(String[] args) {
        Three t = new Three();
        t.print2();
        t.print1();
        t.print3();
    }
}
class Two2 extends One {
    Two2() {
        System.out.println("2");
    }
    public void print2() {
        System.out.println("two");
    }
}
class Three2 extends Two {
    Three2() {
        System.out.println("3");
    }
    public void print3() {
        System.out.println("three");
    }
}


