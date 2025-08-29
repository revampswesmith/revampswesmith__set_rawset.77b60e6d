public class MyClassNew {

    public RawSet<Integer> intSet;

    public MyClassNew() {
        this.intSet = new RawSet<>();
    }

    public MyClassNew(RawSet<Integer> v0) {
        this.intSet = v0;
    }

    public int size() {
        int size = 0;
        for (Integer i : this.intSet) {
            size += 1;
        }
        return size;
    }

    public boolean contains(Integer value) {
        boolean contains = false;
        for (Integer integer : intSet) {
            contains = contains || integer.equals(value);
        }
        return contains;
    }

    public void add(Integer value) {
        intSet.add(value);
    }

    public void remove(Integer value) {
        intSet.remove(value);
    }

}
