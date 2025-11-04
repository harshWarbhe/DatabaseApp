package practicePro;

public class MergeStringsArray {
    public static void main(String[] args) {
        char[] a = {'H', 'e', 'l', 'l', 'o'};
        char[] b = {'W', 'o', 'r', 'l', 'd'};
        char[] merged = new char[a.length + b.length];
        int k = 0;
        for (int i = 0; i < a.length; i++)
            merged[k++] = a[i];
        for (int i = 0; i < b.length; i++)
            merged[k++] = b[i];
        System.out.println(new String(merged));
    }
}


