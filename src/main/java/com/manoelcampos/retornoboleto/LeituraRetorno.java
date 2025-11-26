package com.manoelcampos.retornoboleto;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.net.URI;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public abstract class LeituraRetorno {
    // continua arquitetura strategy + template method
    public static final DateTimeFormatter FORMATO_DATA = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    public static final DateTimeFormatter FORMATO_DATA_HORA_12h = DateTimeFormatter.ofPattern("dd/MM/yyyy hh:mm:ss");
    public static final DateTimeFormatter FORMATO_DATA_HORA_24H = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

    // metodo modelo: define a estrutura de um algoritmo
    public final List<Boleto> lerArquivo(URI nomeArq){
        System.out.println("Lendo arquivo do Banco");
        var listaBoletos = new ArrayList<Boleto>();
        try {
            List<String> linhas = Files.readAllLines(Path.of(nomeArq.getPath()));
            for (String linha : linhas) {
                String[] vetor = linha.split(",");
                Boleto boleto = getBoleto(vetor);

                listaBoletos.add(boleto);
            }
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }

        return listaBoletos;
    }

    // o que muda é a implementação do metodo getBoleto de acordo com o tipo de arquivo do banco
    // quem implementa esta classe deve implementar este metodo que sao as classes filhas
    protected abstract Boleto getBoleto(String[] vetor);
}
