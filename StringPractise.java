public class StringPractise {
    public static void main (String args[]){
        String str1 = "Hello";//String created in pool
        String str2 = new String ("Hello");//String created in heap
        System.out.println(str1 == str2);
        char c[] = {'A','N','S','H'};
        String str3 = new String (c);
        System.out.println(str3);
    }
}
