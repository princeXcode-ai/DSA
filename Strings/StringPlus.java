public class StringPlus {
    public static void main(String[] args) {
        String s = "bhakti";
        s =s + " hi sakti hai";
        System.out.println(s);
        // no requirement to concat

        s += 10;
        s += 'c';
        s += '\n';
        s += 'p';
        s+= " mai tera hua";
        System.out.println(s);

        System.out.println("raghav"+10+20);
        System.out.println(10+20+"raghav");
        System.out.println(10+"raghav"+20);
        System.out.println("raghav"+(10+20));


    }
}
