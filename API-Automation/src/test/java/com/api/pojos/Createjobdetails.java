
package com.api.pojos;

public class Createjobdetails {

    private int mst_service_location_id;
    private int mst_platform_id;
    private int mst_warrenty_status_id;
    private int mst_oem_id;

    private Customer customer;

    private CustomerAddressdetails customer_address;

    private Customerproductdetails customer_product;

    private Problem[] problems;

    // Parameterized constructor
    public Createjobdetails(
            int mst_service_location_id,
            int mst_platform_id,
            int mst_warrenty_status_id,
            int mst_oem_id,
            Customer customer,
            CustomerAddressdetails customer_address,
            Customerproductdetails customer_product,
            Problem[] problems) {

        this.mst_service_location_id = mst_service_location_id;
        this.mst_platform_id = mst_platform_id;
        this.mst_warrenty_status_id = mst_warrenty_status_id;
        this.mst_oem_id = mst_oem_id;
        this.customer = customer;
        this.customer_address = customer_address;
        this.customer_product = customer_product;
        this.problems = problems;
    }

    public int getMst_service_location_id() {
        return mst_service_location_id;
    }

    public void setMst_service_location_id(int id) {
        this.mst_service_location_id = id;
    }

    public int getMst_platform_id() {
        return mst_platform_id;
    }

    public void setMst_platform_id(int id) {
        this.mst_platform_id = id;
    }

    public int getMst_warrenty_status_id() {
        return mst_warrenty_status_id;
    }

    public void setMst_warrenty_status_id(int id) {
        this.mst_warrenty_status_id = id;
    }

    public int getMst_oem_id() {
        return mst_oem_id;
    }

    public void setMst_oem_id(int id) {
        this.mst_oem_id = id;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public CustomerAddressdetails getCustomer_address() {
        return customer_address;
    }

    public void setCustomer_address(CustomerAddressdetails customer_address) {
        this.customer_address = customer_address;
    }

    public Customerproductdetails getCustomer_product() {
        return customer_product;
    }

    public void setCustomer_product(Customerproductdetails customer_product) {
        this.customer_product = customer_product;
    }

    public Problem[] getProblems() {
        return problems;
    }

    public void setProblems(Problem[] problems) {
        this.problems = problems;
    }
}
