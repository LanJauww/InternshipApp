package dao;

import adt.*;
import entity.Company;

public class CompanyInitializer {
    public ListInterface<Company> initializeCompanies() {
        ListInterface<Company> list = new DoublyLinkedList<>();

        list.add(new Company("Smart Networks", "Kuala Lumpur", "Technology"));
        list.add(new Company("NextGen Enterprises", "Shah Alam", "Education"));
        list.add(new Company("Asia Holdings", "Cyberjaya", "Finance"));
        list.add(new Company("Digital Group", "Petaling Jaya", "Retail"));
        list.add(new Company("Techno Corp", "Johor Bahru", "Technology"));

        return list;
    }
}