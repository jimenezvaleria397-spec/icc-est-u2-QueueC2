package queue;

import java.util.ArrayDeque;
import java.util.Comparator;
import java.util.Deque;
import java.util.LinkedList;
import java.util.PriorityQueue;
import java.util.Queue;

import models.Person;

public class QueueEjemplos {
    public QueueEjemplos(){
        runEjemplo1();
        runEjemplo2();
        runEjemlplo3();
        runEjemplo4();
    }

    private void runEjemplo4() {
        Queue<Person> colaFifo = new ArrayDeque<>();
        Queue<Person> colaPriority = new PriorityQueue<>(Comparator.comparingInt(Person::getAge).reversed());
        Person[] personas = {
            new Person(1,"Carlos", 25),
            new Person(2,"Ana", 10),
            new Person(3,"David", 21),
            new Person(4,"Juan", 25),
        };
        for(Person person : personas){
            colaFifo.offer(person);
            colaPriority.offer(person);
        }
        System.out.println("Cola FIFO");
        while(!colaFifo.isEmpty()){
            System.out.print(colaFifo.poll() + " - ");
        }
        System.out.println("Cola de prioridad");
        while(!colaPriority.isEmpty()){
            System.out.print(colaPriority.poll() + " - ");
        }
        System.out.println();
    }

    private void runEjemlplo3() {
        Queue<Integer> colaFifo = new ArrayDeque<>();
        Queue<Integer> colaPriority = new PriorityQueue<>();
        //hACER OFFER Y PEEK
        for(int n : new int[]{8,2,5}){
            colaFifo.offer(n);
            colaPriority.offer(n);
        }
        //sacara todos lo items de la cola hasta que sean vacias 
        while(!colaFifo.isEmpty()){
            System.out.print(colaFifo.poll()+ " - ");
        }
        while(!colaPriority.isEmpty()){
            System.out.println(colaPriority.poll() + " - ");
        }
        System.out.println();
    }

    private void runEjemplo2() {
        Deque<Integer> colaArrayDeque = new ArrayDeque<>();
        colaArrayDeque.offerLast(8);
        colaArrayDeque.pop();
    }

    private void runEjemplo1() {
        //fifo
        Queue<Integer> colaLinkedList = new LinkedList<>();
        //Cola tipo array
        Queue<Integer> colaArrayDeque = new ArrayDeque<>();
        colaLinkedList.offer(10);
        colaLinkedList.offer(20);
        colaLinkedList.offer(30);

        colaArrayDeque.offer(10);
        colaArrayDeque.offer(20);
        colaArrayDeque.offer(30);
        
        colaLinkedList.poll();
        colaArrayDeque.poll();
        System.out.println(colaLinkedList.peek());
        colaArrayDeque.peek();

    }
    
}
