package com.manoelcampos.retornoboleto;

import java.net.URI;
import java.time.LocalDate;
import java.util.List;

public class LeituraRetornoBancoBradesco extends LeituraRetorno {


    @Override
    protected Boleto getBoleto(String[] vetor) {
        var boleto = new Boleto();

        boleto.setId(Integer.parseInt(vetor[0]));
        // TODO Falta implementar o restante dos campos
        boleto.setCodBanco(vetor[1]);
        boleto.setDataVencimento(LocalDate.parse(vetor[2], FORMATO_DATA));
        boleto.setDataPagamento(LocalDate.parse(vetor[3], FORMATO_DATA).atStartOfDay());
        boleto.setCpfCliente(vetor[4]);
        boleto.setValor(Double.parseDouble(vetor[5]));
        boleto.setJuros(Double.parseDouble(vetor[6]));
        boleto.setMulta(Double.parseDouble(vetor[7]));

        return boleto;
    }
}
