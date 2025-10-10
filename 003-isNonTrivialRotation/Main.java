public class Main {
    public static boolean isNonTrivialRotation(String s1, String s2){
        if(s1.length() != s2.length()) return false;
        if(s1.equals(s2)) return false;
        String contat = s1 + s1;
        if(contat.contains(s2)){
            return true;
        }else{
            return false;
        }
    }
}
