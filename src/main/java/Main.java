import org.sosy_lab.sv_benchmarks.Verifier;

public class Main {

    public static void main(String[] args) {
        testConstructor0();
        testSize();
        testContains();
        testAdd();
        testRemove();
    }

    public static void testConstructor0() {
        MyClassOrig o = new MyClassOrig();
        Verifier.assume(cex_harness(o));
        MyClassNew n = new MyClassNew();
        assert (check(o, n));
    }

    public static void testSize() {
        MyClassOrig o = nondetMyClassOrig(2);
        MyClassNew n = nondetMyClassNew(2);
        Verifier.assume(check(o, n));
        int v0 = o.size();
        Verifier.assume(cex_harness(o));
        int v1 = n.size();
        assert (check(o, n));
        assert (v0 == v1);
    }

    public static void testContains() {
        Integer v0 = Verifier.nondetInt();
        MyClassOrig o = nondetMyClassOrig(2);
        MyClassNew n = nondetMyClassNew(2);
        Verifier.assume(check(o, n));
        boolean v1 = o.contains(v0);
        Verifier.assume(cex_harness(o));
        boolean v2 = n.contains(v0);
        assert (check(o, n));
        assert (v1 == v2);
    }

    public static void testAdd() {
        Integer v0 = Verifier.nondetInt();
        MyClassOrig o = nondetMyClassOrig(1);
        MyClassNew n = nondetMyClassNew(1);
        Verifier.assume(check(o, n));
        o.add(v0);
        Verifier.assume(cex_harness(o));
        n.add(v0);
        assert (check(o, n));
    }

    public static void testRemove() {
        Integer v0 = Verifier.nondetInt();
        MyClassOrig o = nondetMyClassOrig(1);
        MyClassNew n = nondetMyClassNew(1);
        Verifier.assume(check(o, n));
        o.remove(v0);
        Verifier.assume(cex_harness(o));
        n.remove(v0);
        assert (check(o, n));
    }

    public static MyClassOrig nondetMyClassOrig(int depth) {
        MyClassOrig r = new MyClassOrig();
        int i = 0;
        while (i < depth) {
            if (Verifier.nondetBoolean()) {
                Integer v0 = Verifier.nondetInt();
                r.add(v0);
            } else if (Verifier.nondetBoolean()) {
                Integer v1 = Verifier.nondetInt();
                r.remove(v1);
            } else if (Verifier.nondetBoolean()) {
                r.size();
            } else if (Verifier.nondetBoolean()) {
                Integer v2 = Verifier.nondetInt();
                r.contains(v2);
            }
            i++;
        }
        return r;
    }

    public static MyClassNew nondetMyClassNew(int depth) {
        RawSet<Integer> v0 = nondetRawSet_Integer(depth);
        MyClassNew r = new MyClassNew(v0);
        return r;
    }

    public static RawSet<Integer> nondetRawSet_Integer(int depth) {
        RawSet<Integer> r = new RawSet<>();
        int i = 0;
        while (i < depth) {
            if (Verifier.nondetBoolean()) {
                Integer v0 = Verifier.nondetInt();
                r.add(v0);
            }
            i++;
        }
        return r;
    }

    public static boolean obj_equals(Object o1, Object o2) {
        if (o1 == null) return o2 == null;
        if (o2 == null) return o1 == null;
        if (o1 == o2) return true;
        return o1.equals(o2);
    }

    public static String nondetString(int i) {
        if (i == 0) return "a";
        if (i == 1) return "b";
        if (i == 2) return "c";
        if (i == 3) return "d";
        if (i == 4) return "A";
        if (i == 5) return "B";
        if (i == 6) return "C";
        return "D";
    }

    public static boolean cex_harness(MyClassOrig o) {
        MyClassNew n = nondetMyClassNew(2);
        return check(o, n);
    }

    public static boolean check(MyClassOrig o, MyClassNew n) {
        return n.intSet.content.equals(o.ints);
    }
}