package umg.edu.gt.datastructure.queue;

import java.util.NoSuchElementException;

public class CustomQueue<T>
{
    private Node<T> head;
    private Node<T> tail;
    private int size;

    public CustomQueue()
    {
        this.head = null;
        this.tail = null;
        this.size = 0;
    }

    public void enqueue(T item)
    {
        Node<T> newNode = new Node<>(item);
        if (isEmpty())
        {
            head = tail = newNode;
        }
        else
        {
            tail.next = newNode;
            tail = newNode;
        }
        size++;
    }

    public T dequeue()
    {
        if (isEmpty())
        {
           throw new NoSuchElementException("No se puede hacer Dequeue porque la cola esta vacia");
        }
        T data = head.data;
        head = head.next;
        if (head == null) //si la cola queda vacia limpiamos el tail
        {
            tail = null;
        }
        size--;
        return data;
    }

    public T peek()
    {
        if (isEmpty())
        {
            throw new NoSuchElementException("La cola esta vacia");
        }
        return head.data;
    }

    public boolean isEmpty()
    {
        return head == null;
    }

    public int size()
    {
        return size;
    }
}