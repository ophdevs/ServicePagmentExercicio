package application;

import model.entities.Contract;
import model.entities.Installment;
import model.services.ContractService;
import model.services.PaypalService;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");


        System.out.println("Entre com os dados do contrato: ");
        System.out.print("Numero: ");
        int numberContract = sc.nextInt();
        System.out.print("Data (dd/MM/yyyy): ");
        LocalDate dataContract = LocalDate.parse(sc.next(), fmt);
        System.out.print("Valor do contrato: ");
        double valueContract = sc.nextDouble();

        Contract obj = new Contract(valueContract, dataContract, numberContract);

        System.out.print("Entre com o numero de parcelas: ");
        int numParcelas = sc.nextInt();

        ContractService contractService = new ContractService(new PaypalService());

        contractService.processContract(obj, numParcelas);

        System.out.println("Parcelas: ");

        for (Installment installment: obj.getInstallments()){
            System.out.println(installment);
        }

    }
}
