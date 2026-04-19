package hust.soict.dsai.garbage;

public class NoGarbage {
    public static void main(String[] args) {
        long start = System.currentTimeMillis();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 100000; i++) {
            sb.append("a"); 
        }
        String s = sb.toString();
        long end = System.currentTimeMillis();
        System.out.println("NoGarbage time: " + (end - start) + " ms");
        System.out.println("Length: " + s.length());
    }
}