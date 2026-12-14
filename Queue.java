package restaurantsystem;

import java.util.NoSuchElementException;

public class Queue <T>{
    T[] Queue;
    int front;
    int rear;
    int counter;

    // Constructor
    public Queue(int capacity) {

        Queue = (T[]) new Object[capacity];

        front = 0;
        rear = 0;
        counter = 0;
    }

    // size
    public int size() {
        return counter;
    }

    // isEmpty
    public boolean isEmpty() {
        return counter == 0;
    }

    // enqueue / add
    public void enqueue(T element) {

        if (size() == Queue.length) {
            throw new IllegalStateException("Queue is full!");
        } else {

            Queue[rear] = element;
            rear = (rear + 1) % Queue.length;
            counter++;
        }
    }

    // dequeue
    public T dequeue() {

        if (isEmpty()) {
            throw new NoSuchElementException("Queue is empty!");
        } else {

            T result = Queue[front];

            Queue[front] = null;

            front = (front + 1) % Queue.length;

            counter--;

            return result;
        }
    }

    // first
    public T first() {

        if (isEmpty()) {
            throw new NoSuchElementException("Queue is empty!");
        } else {
            return Queue[front];
        }
    }

    // last
    public T last() {

        if (isEmpty()) {
            throw new NoSuchElementException("Queue is empty!");
        }

        int index = (rear - 1 + Queue.length) % Queue.length;

        return Queue[index];
    }

    // Display
    public void Display() {

        if (isEmpty()) {
            System.out.println("Queue is empty!");
            return;
        }

        int index = front;

        for (int i = 0; i < counter; i++) {

            System.out.println(Queue[index]);

            index = (index + 1) % Queue.length;
        }

        System.out.println();
    }

    // clear
    public void clear() {

        int index = front;

        for (int i = 0; i < counter; i++) {

            Queue[index] = null;

            index = (index + 1) % Queue.length;
        }

        front = rear = counter = 0;
    }
}
