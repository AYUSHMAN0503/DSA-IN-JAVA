//https://leetcode.com/problems/lemonade-change/
import java.util.*;

public class lemonadeChangge {
    public boolean lemonadeChange(int[] bills) {
        int count5 = 0;
        int count10 = 0;

        for (int i = 0; i < bills.length; i++) {
            int bill = bills[i];
            if(bill == 5){
                count5++;
            } else if(bill == 10){
                if(count5 == 0) return false;
                count5--;
                count10++;
            } else{ //bill = 20
                if(count10>0 && count5 >0){
                    count5--;
                    count10--;
                } else if(count5>=3){
                    count5-=3;
                } else return false;
            }
        }
        return true;
    }
}
