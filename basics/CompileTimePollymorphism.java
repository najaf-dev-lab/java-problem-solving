package practice;
class CompileTimePollymorphismtest {
    int add(int a, int b) {
        return a + b;
    }

    int add(int a, int b, int c) {      // different number of parameters
        return a + b + c;
    }

    double add(double a, double b) {    // different type of parameters
        return a + b;
    }
}

public class CompileTimePollymorphism {
    public static void main(String[] args) {
        CompileTimePollymorphismtest c = new CompileTimePollymorphismtest();
        System.out.println(c.add(2, 3));        // calls add(int, int)
        System.out.println(c.add(2, 3, 4));     // calls add(int, int, int)
        System.out.println(c.add(2.5, 3.5));    // calls add(double, double)
    }
}
