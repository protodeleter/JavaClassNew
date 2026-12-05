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
     *
     * @param st
     * @return Stack of integers
     */
    public static boolean exe17(Stack<String> st, Stack<String> st1) {


        Stack<String> temp1 = new Stack<>();
        Stack<String> temp2 = new Stack<>();

        int cc = 0, cc1 = 0;

        boolean flag = true;

        while (!st.isEmpty()) {
            String item_1 = st.pop();
            temp1.push(item_1);
            cc++;
        }
        while (!st1.isEmpty()) {
            String item_2 = st1.pop();
            temp2.push(item_2);
            cc1++;
        }

        if (cc != cc1) {
            while (!temp1.isEmpty()) {
                st.push(temp1.pop());
            }
            while (!temp2.isEmpty()) {
                st1.push(temp2.pop());
            }
            return false;
        }


        String str1 = "";

        for (int i = 0; i < cc - 1; i++) {

            String item1 = temp1.pop();
            String item2 = temp2.pop();

            if (!item1.equals(item2)) {
                flag = false;
            }
            st.push(item1);
            st1.push(item2);
        }

        return flag;
    }

    public static Stack<Integer> exe18(Stack<Integer> st, int n) {
        Stack<Integer> temp = new Stack<>();
        while (!st.isEmpty()) {
            temp.push(st.pop());
        }
        while (!temp.isEmpty()) {
            int pop = temp.pop();
            if (!temp.isEmpty()) {
                int top = temp.top();
                if (n > top && n < pop) {
                    st.push(n);
                }
            }
            st.push(pop);
        }
        return st;
    }

}
