import java.util.*;

/* =======================
   ЛАБОРАТОРНАЯ РАБОТА №7
   ======================= */

public class Main {
    public static void main(String[] args) {

        System.out.println("=== Задание 1 ===");
        Parent p = new Parent("Hello");
        Child c = new Child("Hello", "World");
        System.out.println(p);
        System.out.println(c);

        System.out.println("\n=== Задание 2 ===");
        Derived d = new Derived("Java", 5);
        d.set("Inheritance", 10);
        System.out.println("Длина строки: " + d.length());
        System.out.println("Число: " + d.number);

        System.out.println("\n=== Задание 3 ===");
        C obj = new C(10, 'A', "Text");
        System.out.println(obj);

        System.out.println("\n=== Задание 4 ===");
        Third a = new Third('B', "Copy", 7);
        Third b = new Third(a);
        System.out.println(b.c + " " + b.s + " " + b.x);

        System.out.println("\n=== Задание 5 ===");
        SuperClass s1 = new SubOne("Text", 5);
        SuperClass s2 = new SubTwo("Hello", 'Z');
        s1.show();
        s2.show();
    }
}

/* =======================
   ЗАДАНИЕ 1
   ======================= */

class Parent {
    private String text;

    public Parent(String text) {
        this.text = text;
    }

    public String toString() {
        return "Parent: text=" + text;
    }
}

class Child extends Parent {
    private String extraText;

    public Child(String text, String extraText) {
        super(text);
        this.extraText = extraText;
    }

    public String toString() {
        return "Child: " + super.toString() + ", extraText=" + extraText;
    }
}

/* =======================
   ЗАДАНИЕ 2
   ======================= */

class Base {
    private String text;

    public Base(String text) {
        this.text = text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public int length() {
        return text.length();
    }
}

class Derived extends Base {
    public int number;

    public Derived(String text, int number) {
        super(text);
        this.number = number;
    }

    public void set() {
        number = 0;
    }

    public void set(String text) {
        setText(text);
    }

    public void set(int number) {
        this.number = number;
    }

    public void set(String text, int number) {
        setText(text);
        this.number = number;
    }
}

/* =======================
   ЗАДАНИЕ 3
   ======================= */

class A {
    public int x;

    public A(int x) {
        this.x = x;
    }

    public String toString() {
        return "A: x=" + x;
    }
}

class B extends A {
    public char c;

    public B(int x, char c) {
        super(x);
        this.c = c;
    }

    public String toString() {
        return "B: x=" + x + ", c=" + c;
    }
}

class C extends B {
    public String s;

    public C(int x, char c, String s) {
        super(x, c);
        this.s = s;
    }

    public String toString() {
        return "C: x=" + x + ", c=" + c + ", s=" + s;
    }
}

/* =======================
   ЗАДАНИЕ 4
   ======================= */

class First {
    public char c;

    public First(char c) {
        this.c = c;
    }

    public First(First other) {
        this.c = other.c;
    }
}

class Second extends First {
    public String s;

    public Second(char c, String s) {
        super(c);
        this.s = s;
    }

    public Second(Second other) {
        super(other);
        this.s = other.s;
    }
}

class Third extends Second {
    public int x;

    public Third(char c, String s, int x) {
        super(c, s);
        this.x = x;
    }

    public Third(Third other) {
        super(other);
        this.x = other.x;
    }
}

/* =======================
   ЗАДАНИЕ 5
   ======================= */

class SuperClass {
    private String text;

    public SuperClass(String text) {
        this.text = text;
    }

    public void show() {
        System.out.println("SuperClass: " + text);
    }
}

class SubOne extends SuperClass {
    protected int n;

    public SubOne(String text, int n) {
        super(text);
        this.n = n;
    }

    public void show() {
        System.out.println("SubOne: n=" + n);
    }
}

class SubTwo extends SuperClass {
    protected char c;

    public SubTwo(String text, char c) {
        super(text);
        this.c = c;
    }

    public void show() {
        System.out.println("SubTwo: c=" + c);
    }
}

/* ==================================================
   ЗАДАЧИ С САЙТА TIMUS (ОТДЕЛЬНЫЕ main!)
   ================================================== */

/* -------- Timus 1025 -------- */
class Timus1025 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] a = new int[n];

        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        Arrays.sort(a);

        int need = n / 2 + 1;
        int sum = 0;

        for (int i = 0; i < need; i++) {
            sum += a[i] / 2 + 1;
        }

        System.out.println(sum);
    }
}

/* -------- Timus 1209 -------- */
class Timus1209 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            long x = sc.nextLong() - 1;
            long d = (long) Math.sqrt(1 + 8 * x);

            if (d * d == 1 + 8 * x) {
                System.out.print("1 ");
            } else {
                System.out.print("0 ");
            }
        }
    }
}
