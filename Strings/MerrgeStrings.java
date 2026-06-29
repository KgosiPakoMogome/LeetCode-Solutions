public class Mstring {
    public static void main(String[] args) {
        String w1 = "abnws";
        String w2 = "vfd";
        mergeSdi(w1, w2);
}
        public static void mergeSdi(String w1, String w2){
        int len = w1.length();
        int len2 = w2.length();
        int i = 0;
        while(len !=i && len2 !=i){
            char char1 = w1.charAt(i);
            char char2 = w2.charAt(i);
            System.out.print(char1);
            System.out.print(char2);
                i++; }

            while (i < len){
                System.out.print(w1.charAt(i));
                i++;
            }
            while (i<len2){
                System.out.print(w2.charAt(i));
                i++;
            }
           
            
    
        }
}