// import java.util.Arrays;

class ArrayList {
    int count = -1;
    int initialCapacity = 1;
    ArrayList(int initialCapacity) {
        if(initialCapacity==0) return;
        this.initialCapacity = initialCapacity;
    }
    ArrayList() {}   //Default Constructor
    int[] a = new int[initialCapacity];
    void add(int val) {
        count++;
        if(count<a.length) a[count] = val;
        else {
            int[] arr = new int[a.length*2];
            for(int i = 0; i<a.length; i++) {
                arr[i] = a[i];
            }
            a = arr;  // a is now pointing to reference of arr
            //OR
            // int[] arr = Arrays.copyOf(a, a.length*2);
            // a = arr;
            a[count] = val;
        }  
    }
    int get(int idx) {
        return a[idx];
    }
    int size() {
        return count+1;
    }
    void set(int idx, int num) {
        a[idx] = num;
    }
}

public class ArrayListCreation {
    public static void main(String[] args) {
        ArrayList l = new ArrayList();
        for(int i = 0; i<10; i++) {
            l.add(i);
        }
        l.set(5, 8);
        for(int i = 0; i<l.size(); i++) {
            System.out.print(l.get(i) + " ");
        }
        System.out.println("\nSize of arraylist : " + l.size());
    }
}
