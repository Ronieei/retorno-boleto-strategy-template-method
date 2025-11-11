package com.manoelcampos.retornoboleto;
import java.net.URI;

public class ProcessarBoletos {
    private LeituraRetorno leituraRetorno;
    public void setLeituraRetorno(LeituraRetorno leituraRetorno) {
        this.leituraRetorno = leituraRetorno;
    }
    public void processar(URI nomeArq){
        var listaBoletos = leituraRetorno.lerArquivo(nomeArq);
        for (Boleto boleto : listaBoletos) {
            System.out.println(boleto);
        }
    }
}
