//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.


import ClassWorks.WorkerExe;
import Exercises.MyCircle;
import Exercises.MyPoint;
import Point.Point;
import unit4.collectionsLib.Stack;
import StackExersises.StackExersises;

public class Main {


    public static void main(String[] args) {

//        TestArrayOfPoints tap = new TestArrayOfPoints();
//        tap.testAdd();
//
//        ArrayOfPoints a = new ArrayOfPoints();
//
//        System.out.println(tap.testArrayOfPoints(a, new Point(2,3)));

//        WorkerExe worker = new WorkerExe(1, "Pavel", 40, 80);
//
//        worker.setName("Pavel nansv");
//        System.out.println(worker.calculateSalary());
//
//        System.out.println(worker.print());
//
//        worker.setSalaryPerHour(66);
//
//        worker.calculateSalary();
//
//        System.out.println( worker.print() );


//        WorkerExe w = new WorkerExe(1, "test", 20.5, 12);
//        WorkerExe w2 = new WorkerExe(1, "test", 20.5, 12);
//        WorkerExe w3 = new WorkerExe(3, "test 3", 10, 10);
//
//
//        System.out.println(w.equals(w2));
//
//        System.out.println(w);
//        System.out.println(w2);
//        System.out.println(w3);
//
//
//        System.out.println(w.getClass().getSimpleName());
//        System.out.println(w2.getClass().getSimpleName());
//        System.out.println(w3.getClass().getSimpleName());
//
//        System.out.println(w2.equals(w3));


//        Stack<Integer> st = new Stack<Integer>();
//
//
//        st.push(5);
//        st.push(4);
//        st.push(3);
//        st.push(2);
//        st.push(1);

//        5
//        4
//        3
//        2
//        1


//        System.out.println(StackExersises.exeOne(st));
//        System.out.println(StackExersises.exe16(st));



        MyPoint mp = new MyPoint(4,5);

        MyCircle mc = new MyCircle( mp , 5);

        System.out.println(mc.getArea());



    }


}