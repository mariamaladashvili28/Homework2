package org.example;


public class Task3 {
    public static void main(String[] args) {
        int [] finaleScore = {51,63,73,87,93,98};
        for (int i = 0; i < finaleScore.length; i++){
        if (finaleScore[i] < 75) {
            continue;
        }

        System.out.println(finaleScore[i]);
    }
}
}









