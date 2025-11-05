package service;

import entity.Invoice;
import java.sql.SQLException;
import java.util.List;

public class BillingService {
    public CustomerService customerService = new CustomerService();
    public InvoiceService invoiceService = new InvoiceService();

    public void addCustomer(entity.Customer customer) {
        try {
            customerService.addCustomer(customer);
        } catch (SQLException e) {
            System.out.println("❌ Failed to add customer: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("⚠️ Unexpected error while adding customer: " + e.getMessage());
        }
    }

    public void createInvoice(int customer_id, int vehicles_id, List<Integer> serviceIds) {
        try {
            for (int serviceId : serviceIds) {
                invoiceService.addInvoice(new Invoice(0, customer_id, vehicles_id, serviceId));
            }
            System.out.println("✅ Invoice(s) generated successfully!");
        } catch (SQLException e) {
            System.out.println("❌ Failed to create invoice: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("⚠️ Unexpected error while creating invoice: " + e.getMessage());
        }
    }

    public void showAllInvoices() {
        try {
            List<Invoice> invoices = invoiceService.getAllInvoices();
            if (invoices.isEmpty()) {
                System.out.println("No invoices found.");
                return;
            }
            System.out.println("\n===== All Invoices =====");
            for (Invoice invoice : invoices) {
                System.out.println(invoice);
            }
        } catch (SQLException e) {
            System.out.println("❌ Failed to fetch invoices: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("⚠️ Unexpected error while showing invoices: " + e.getMessage());
        }
    }
}
