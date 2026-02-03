/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java t
 */
package adt;

import java.util.Iterator;

public interface ListInterface<T> extends Iterable<T> {

    boolean add(T newEntry);

    boolean add(int newPosition, T newEntry);

    T remove(int givenPosition);

    void clear();

    boolean replace(int givenPosition, T newEntry);

    T getEntry(int givenPosition);

    boolean contains(T anEntry);

    int getNumberOfEntries();

    boolean isEmpty();

    boolean isFull();

    Iterator<T> iterator();
}
