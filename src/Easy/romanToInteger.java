package Easy;

import java.util.HashMap;
import java.util.Map;

public class romanToInteger {
    public static void main(String[] args) {
        System.out.println(romanToInt("MCMXCIV"));
    }

    static int romanToInt(String s){
        Map<Character, Integer> romanMap = new HashMap<>();
        romanMap.put('I',1);
        romanMap.put('V',5);
        romanMap.put('X',10);
        romanMap.put('L',50);
        romanMap.put('C',100);
        romanMap.put('D',500);
        romanMap.put('M',1000);

        int total = 0;

        for(int i = 0;i < s.length() - 1;i++){
            char current = s.charAt(i);
            char next = s.charAt(i + 1);

            int currentValue = romanMap.get(current);
            int nextValue = romanMap.get(next);

            if(currentValue >= nextValue){
                total = total + currentValue;
            }else{
                total = total - currentValue;
            }
        }

        total = total + romanMap.get(s.charAt(s.length()- 1));
        return total;
    }
}
