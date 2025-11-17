package com.company.shopping.model.client;

public class ProfessionalClient extends Client {
    private final String companyName;
    private final String intraCommunityVat; // optional
    private final String businessRegistrationNumber;
    private final long annualRevenue;

    public ProfessionalClient(Long id, String companyName, String intraCommunityVat, String businessRegistrationNumber, long annualRevenue) {
        super(id);
        this.companyName = companyName;
        this.intraCommunityVat = intraCommunityVat;
        this.businessRegistrationNumber = businessRegistrationNumber;
        this.annualRevenue = annualRevenue;
    }

    public String getCompanyName() { return companyName; }
    public String getIntraCommunityVat() { return intraCommunityVat; }
    public String getBusinessRegistrationNumber() { return businessRegistrationNumber; }
    public long getAnnualRevenue() { return annualRevenue; }
}
