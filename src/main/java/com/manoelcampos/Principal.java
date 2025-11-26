import com.manoelcampos.retornoboleto.LeituraRetorno;
import com.manoelcampos.retornoboleto.LeituraRetornoBancoBradesco;
import com.manoelcampos.retornoboleto.LeituraRetornoBancoBrasil;
import com.manoelcampos.retornoboleto.ProcessarBoletos;

void main() {
    var processador = new ProcessarBoletos();
    LeituraRetorno leitura = new LeituraRetornoBancoBrasil();
    processador.setLeituraRetorno(leitura);

    var nomeArq = URI.create("src/main/resources/banco-brasil-1.csv");
    processador.processar(nomeArq);

    leitura = new LeituraRetornoBancoBradesco();
    processador.setLeituraRetorno(leitura);

    var nomeArquivoBradesco = URI.create("src/main/resources/bradesco-1.csv");
    processador.processar(nomeArquivoBradesco);
}
