/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package espinosa1;
//Crystal Amaze O Espinosa 
//BSIT 2B
// September 09,2025
public class Espinosa1 {
    private int[] data;   // Array to store elements
    private int size;     // Current number of elements

    // Constructor to initialize the array with an initial capacity
    public Espinosa1() {
        data = new int[5]; // initial capacity
        size = 0;
    }

    /**
     * Adds a new element to the end of the array.
     * Expands the array size if it's full.
     */
    public void add(int value) {
        if (size == data.length) {
            expandArray(); // Increase array size if needed
        }
        data[size] = value;
        size++;
    }

    /**
     * Removes and returns the first element in the array.
     * Shifts remaining elements to the left.
     * Returns -1 if the array is empty.
     */
    public int poll() {
        if (size == 0) {
            return -1; // array is empty
        }
        int firstElement = data[0];
        // Shift elements to the left
        for (int i = 1; i < size; i++) {
            data[i - 1] = data[i];
        }
        size--;
        return firstElement;
    }

    /**
     * Returns the first element without removing it.
     * Returns -1 if the array is empty.
     */
    public int peek() {
        if (size == 0) {
            return -1;
        }
        return data[0];
    }

    /**
     * Removes and returns the last element in the array.
     * Returns -1 if the array is empty.
     */
    public int pop() {
        if (size == 0) {
            return -1;
        }
        size--;
        return data[size];
    }

    /**
     * Helper method to double the size of the array when full.
     */
    private void expandArray() {
        int[] newData = new int[data.length * 2]; // double the capacity
        for (int i = 0; i < data.length; i++) {
            newData[i] = data[i];
        }
        data = newData;
    }

    /**
     * Displays current elements in the array.
     */
    public void printArray() {
        System.out.print("Current array: ");
        for (int i = 0; i < size; i++) {
            System.out.print(data[i] + " ");
        }
        System.out.println();
    }

    /**
     * Main method to test add, poll, peek, and pop.
     */
    public static void main(String[] args) {
        Espinosa1 list = new Espinosa1();

        // Adding 5 elements
        list.add(10);
        list.add(20);
        list.add(30);
        list.add(40);
        list.add(50);
        list.printArray();

        // Adding 6th element to test expansion
        list.add(60);
        list.printArray();

        // Testing peek
        System.out.println("Peek: " + list.peek());

        // Testing poll (removing head)
        System.out.println("Poll: " + list.poll());
        list.printArray();

        // Testing pop (removing tail)
        System.out.println("Pop: " + list.pop());
        list.printArray();

        // More polls
        System.out.println("Poll: " + list.poll());
        System.out.println("Poll: " + list.poll());
        list.printArray();

        // Emptying the list completely
        System.out.println("Pop: " + list.pop());
        System.out.println("Pop: " + list.pop());
        System.out.println("Pop on empty: " + list.pop()); // should return -1
        System.out.println("Peek on empty: " + list.peek()); // should return -1
        list.printArray();
    }
}

    

