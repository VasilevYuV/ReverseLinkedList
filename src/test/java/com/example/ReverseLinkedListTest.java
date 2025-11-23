package com.example;

import org.junit.Test;
import static org.junit.Assert.assertNull;

import static com.example.ReverseLinkedList.*;
import static org.hamcrest.CoreMatchers.*;
import static org.hamcrest.MatcherAssert.assertThat;


public class ReverseLinkedListTest {

    @Test
    public void testReverseUsingLoop() {
        Node head = buildLinkedList();

        Node newHead = ReverseUsingLoop(head);
        checkReversedList(newHead);
    }

    @Test
    public void testReverseUsingLoopForNull(){
        assertNull(ReverseUsingLoop(null));
    }

    @Test
    public void testReverseUsingStack() {
        Node head = buildLinkedList();

        Node newHead = ReverseUsingStack(head);
        checkReversedList(newHead);
    }

    @Test
    public void testReverseUsingStackForNull(){
        assertNull(ReverseUsingStack(null));
    }

    @Test
    public void testReverseUsingRecursion() {
        Node head = buildLinkedList();

        Node newHead = ReverseUsingRecursion(head);
        checkReversedList(newHead);
    }

    @Test
    public void testReverseUsingRecursionForNull(){
        assertNull(ReverseUsingRecursion(null));
    }

    private Node buildLinkedList() {
        return new Node(3, new Node(7, new Node(12, new Node(10, null))));
    }

    private void checkReversedList(Node head) {
        assertThat("Wrong 0 item of reversed list", head.getValue(), is(10));
        assertThat("Wrong 1 item of reversed list", head.getNext().getValue(), is(12));
        assertThat("Wrong 2 item of reversed list", head.getNext().getNext().getValue(), is(7));
        assertThat("Wrong 3 item of reversed list", head.getNext().getNext().getNext().getValue(), is(3));
        assertNull("Wrong next of 3th item of reversed list", head.getNext().getNext().getNext().getNext());
    }
}