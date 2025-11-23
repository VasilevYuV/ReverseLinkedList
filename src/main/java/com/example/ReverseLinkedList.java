package com.example;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.ArrayDeque;
import java.util.Deque;

public class ReverseLinkedList {

    @Data
    @AllArgsConstructor
    public static class Node<T>{
        private T value;
        private Node next;

        @Override
        public String toString() {
            return "Node{" +
                    "value=" + value +
                    '}';
        }
    }

    public static Node ReverseUsingLoop(Node head) {
        Node current = head;
        Node prev = null;

        while (current != null){
            Node tmp = current.next;
            current.next = prev;
            prev = current;
            current = tmp;
        }
        return prev;
    }
    public static Node ReverseUsingStack(Node head) {
        Deque<Node> stack = new ArrayDeque<>();
        Node current = head;

        while (current != null){
            stack.push(current);
            current = current.next;
        }

        Node newHead = stack.peek();
        Node prev = newHead;
        while (!stack.isEmpty()){
            prev.next = stack.pop();
            prev = prev.next;
            prev.next = null;
        }
        return newHead;
    }
    public static Node ReverseUsingRecursion(Node head) {
        return recursion(null, head);
    }
    public static Node recursion(Node prev, Node current) {
        if (current == null){
            return prev;
        }
        Node next = current.next;
        current.next = prev;
        return recursion(current, next);
    }
}