package StackExersises;

import unit4.collectionsLib.Stack;

public class StackExersises {

    public StackExersises() {

    }

    /**
     * Complexity O(n) variable length of stack and only one loop
     *
     * @param st
     * @return Stack
     */
    public static Stack<Integer> exeOne(Stack<Integer> st) {
        Stack<Integer> temp = new Stack<Integer>();
        while (!st.isEmpty()) {
            temp.push(st.pop());
        }
        return temp;
    }

    /**
     * Complexity O(n) variable length of stack and only one loop
     *
     * @param st
     * @return boolean
     */
    public static boolean exeTwo(Stack<Integer> st) {
        Stack<Integer> temp = new Stack<Integer>();
        boolean flag = true;
        int next;
        while (!st.isEmpty()) {
            int cur = st.pop();
            if (!st.isEmpty()) {
                next = st.top();
                if (cur > next) {
                    flag = false;
                }
            }
        }
        return flag;
    }


    /**
     * Complexity O(n) variable length of stack and only one loop
     *
     * @param st
     * @return
     */
    public static Stack<Integer> exeThree(Stack<Integer> st) {
        Stack<Integer> temp = new Stack<Integer>();
        int frst = 0, last = 0;
        int cc = 0;
        while (!st.isEmpty()) {
            if (cc == 0) {
                frst = st.pop();
            } else {
                temp.push(st.pop());
            }
            cc++;
        }
        cc = 0;
        while (!temp.isEmpty()) {
            if (cc == 0) {
                last = temp.pop();
            } else {
                st.push(temp.pop());
            }
            cc++;
        }

        cc = 0;
        while (!st.isEmpty()) {
            if (cc == 0) {
                temp.push(last);
            } else {
                temp.push(st.pop());
            }
            cc++;
        }
        cc = 0;
        while (!temp.isEmpty()) {
            if (cc == 0) {
                st.push(frst);
            } else {
                st.push(temp.pop());
            }
            cc++;
        }
        return st;
    }

    /**
     * Complexity O(n) variable length of stack and only one loop
     *
     * @param st
     * @return Stack of integers
     */
    public static Stack<Integer> exe16(Stack<Integer> st) {


        Stack<Integer> temp = new Stack<Integer>();

        int fst = 0, len = 0;

        System.out.println(st);
        while (!st.isEmpty()) {
            temp.push(st.pop());
            len++;
        }

        for (int i = 0; i < len; i++) {
            if (i == 0) {
                fst = temp.pop();
            } else {
                st.push(temp.pop());
            }
        }

        for (int i = 0; i < len; i++) {

            if (i == 0) {
                temp.push(fst);
            } else {
                temp.push(st.pop());
            }

        }


        while (!temp.isEmpty()) {
            st.push(temp.pop());
        }

        System.out.println(st);
        return st;
    }

    /**
     * Complexity O(n) variable length of stack and only one loop
     * @param st
     * @return Stack of integers
     */
    public static boolean exe17(Stack<String> st, Stack<String> st1) {


        Stack<String> temp1 = new Stack<>();
        Stack<String> temp2 = new Stack<>();


        while ( !st.isEmpty() ) {

            String temp = st.pop();

            while ( !st1.isEmpty() ) {

//                String temp2 = st1.pop();



            }

        }

        return false;
    }


}
