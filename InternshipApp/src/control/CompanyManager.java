package control;

import adt.DoublyLinkedList;
import adt.ListInterface;
import entity.Company;

public class CompanyManager {

    private ListInterface<Company> companyList = new DoublyLinkedList<>();
    private JobManager jobManager;
    public CompanyManager(ListInterface<Company> companyList, JobManager jobManager) {
        this.companyList = companyList;
        this.jobManager = jobManager;
    }

    public void addCompany(Company c) {
        companyList.add(c);
    }

    public boolean removeCompany(int index) {
        Company toRemove = companyList.getEntry(index);
        if (toRemove == null) return false;

        // Delegate job removal to JobManager
        jobManager.removeJobsByCompany(toRemove);

        return companyList.remove(index) != null;
    }
    public Company getCompany(int index) {
        return companyList.getEntry(index);
    }

    public void listCompanies() {
        if (companyList.isEmpty()) {
            System.out.println("No companies available.");
            return;
        }
        for (int i = 1; i <= companyList.getNumberOfEntries(); i++) {
            Company c = companyList.getEntry(i);
            System.out.println(i + ". " + c.getName() + " - " + c.getLocation() + " - " + c.getIndustry());
        }
    }
    public int totalCompanies() {
        return companyList.getNumberOfEntries();
    }

}
