package org.example;

import java.util.*;

public class NewExamples {

    public static void main(String[] args){
//        String s ="Tamilselvan";
        int [] s = {10,20,30,40,50,60,10,20};
        Map<Integer,Integer> map = new TreeMap<>();
        for(int c :s)
        {
            map.put(c,map.getOrDefault(c,0)+1);
        }
        Set<Integer> keys = map.keySet();
        for(int c : keys)
        {
            if(map.get(c)>1) //it shows count of each words
                // if(map.get(c)>1) - it shows only duplicates
            {
                System.out.println(","+c+"'"+" character "+map.get(c)+" times");
            }
        }
    }
}
