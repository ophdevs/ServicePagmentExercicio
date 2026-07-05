package model.entities;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Contract {
    private Integer NumeroContract;
    private LocalDate DateContact;
    private Double ValueContract;

    private List<Installment> installments = new ArrayList<>();

    public Contract() {
    }

    public Contract(Double valueContract, LocalDate dateContact, Integer numeroContract) {
        ValueContract = valueContract;
        DateContact = dateContact;
        NumeroContract = numeroContract;
    }


    public Integer getNumeroContract() {
        return NumeroContract;
    }

    public void setNumeroContract(Integer numeroContract) {
        NumeroContract = numeroContract;
    }

    public LocalDate getDateContact() {
        return DateContact;
    }

    public void setDateContact(LocalDate dateContact) {
        DateContact = dateContact;
    }

    public Double getValueContract() {
        return ValueContract;
    }

    public void setValueContract(Double valueContract) {
        ValueContract = valueContract;
    }

    public List<Installment> getInstallments() {
        return installments;
    }

}
