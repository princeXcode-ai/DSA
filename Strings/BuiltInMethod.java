public class BuiltInMethod{
    public static void main(String[] args) {
        String st ="Arpit bansal";
        System.out.println(st.indexOf('t'));

        System.out.println(st.toLowerCase());
        System.out.println(st.toUpperCase());

        System.out.println(st.contains("ban"));
        if(st.contains("rp")){
            System.out.println("happy");
        }
        System.out.println(st.endsWith("al"));
        System.out.println(st.startsWith("Arp"));
    }
}