package model.services;

import model.entities.Contract;
import model.entities.Installment;

import java.time.LocalDate;

public class ContractService {
    private OnlinePaymentService onlinePaymentService;

    public ContractService(OnlinePaymentService onlinePaymentService) {
        this.onlinePaymentService = onlinePaymentService;
    }

    public void processContract(Contract contract, int months){
        double installment = contract.getValueContract() / months;
        for (int i = 1; i <= months; i++){
            LocalDate dueValue = contract.getDateContact().plusMonths(i);
            double interest = onlinePaymentService.interest(installment, i);
            double payment = onlinePaymentService.paymentFee(installment + interest);
            double valueFinal = installment + interest + payment;
            contract.getInstallments().add(new Installment(dueValue, valueFinal));
        }


    }

}
