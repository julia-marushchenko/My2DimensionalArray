/**
 *  Java program to demonstrate 2D arrays.
 */

package com.myarray;

import java.util.Arrays;

/**
 *  Main class.
 */
public class Main {

    // JVM entry point.
    public static void main(String[] args) {

        // Creating a two-dimensional array.
        int[][] array = {{5, 7, 9, 0, 4}, {8, 5, 4, 1, 4}, {1, 2, 7, 9, 4}};

        // Printing the array to console.
        for (int i = 0; i < array.length; i++) {
            System.out.println(Arrays.toString(array[i]));
        }

        // Setting a new value to element number [0][4]
        array[2][3] = 2;

        System.out.println("***************");
        // Printing the new array to console.
        for (int i = 0; i < array.length; i++) {
            System.out.println(Arrays.toString(array[i]));
        }

        // Getting number of columns of the array.
        System.out.println("Columns:" + array[0].length);

        // Getting number of rows of the array.
        System.out.println("Rows:" + array.length);

    }
}
