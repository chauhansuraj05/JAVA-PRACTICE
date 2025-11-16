class VowelConsonant {
    public static void main(String[] args) {
        char ch = 'E';  

        
        ch = Character.toLowerCase(ch);

      
        String result = (ch=='a' || ch=='e' || ch=='i' || ch=='o' || ch=='u') 
                        ? "Vowel" 
                        : "Consonant";

        System.out.println(ch + " is a " + result);
    }
}
