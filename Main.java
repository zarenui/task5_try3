package task5_try3;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Stack;

class Main{
    public static void main(String[] args) {
        System.out.print("Это добавлено в ветке main");
        int a = 0;
        int b = 10;
        int c = a+b;
        System.out.println(c);
        ArrayList<Integer> array = new ArrayList<>();
        array.add(c);
        Stack<Integer> stack = new Stack<>();
        HashMap<Integer, String> map = new HashMap<>();
    }
}