public class Reverse_word {
    public static void main(String [] args){
        String str="i love coding hero";
        String[] word=str.split(" ");
        for(int i=word.length-1;i>=0;i--){
            System.out.print(word[i]);
            if(i>0){
                System.out.print(" ");
            }
        }

    }
}
