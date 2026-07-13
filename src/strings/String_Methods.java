package strings;

public class String_Methods {
    public static void main(String args[]) {
     /*  String name="Krishna";
        String name1="Krishna";
        System.out.println(name==name1);

        String name2=new String("krishna");
        String name3=new String("krishna");

        String username="Ramani Aligandla";
                System.out.println(name.length());

                String username1="RamaniAligandla";
        System.out.println(name.charAt(8));*/

        //2.toUpperCase()

        String word = "abcdefgh";
        System.out.println("Actual String:" + word);
        System.out.println("UpperCase:" + word.toUpperCase());

        //3.toLowercase()
        String word1 = "ABCDEFGH";
        System.out.println("Actual String:" + word1);
        System.out.println("LowerCase:" + word1.toLowerCase());


        //4.trim()
        String name = "     ramani nani";
        System.out.println("Actual String:" + name);
        System.out.println("Trimmed String:" + name.trim());

        //5.concatenation
        String Name = "Manu";
        String surname = "Aligandla";

        System.out.println("Concatinated String:" + Name.concat(surname));

        //6.String Replace() method
        String firstname = "Manu";
        System.out.println("Actual String:" + firstname);
        System.out.println("Replaced String:" + firstname.replace('n', 'N'));

        //7.Copy Value method
        String S1 = "ABCDEFGH";
        String S2 = " ";

        System.out.println("Before Copying:" + S2);
        System.out.println("After copying:" + S2.valueOf(S1));


        char ch1 = 'A';
        String ch2 = " ";

        System.out.println("Before Copying:" + ch2);
        System.out.println("After copying:" + ch2.valueOf(ch1));

    }
}