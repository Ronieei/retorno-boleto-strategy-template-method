import com.manoelcampos.retornoboleto.LeituraRetorno;
import com.manoelcampos.retornoboleto.LeituraRetornoBancoBrasil;
import com.manoelcampos.retornoboleto.ProcessarBoletos;

void main() {
    var processador = new ProcessarBoletos();
    LeituraRetorno leitura = new LeituraRetornoBancoBrasil();
    processador.setLeituraRetorno(leitura);

    var nomeArq = URI.create("src/main/resources/banco-brasil-1.csv");
    processador.processar(nomeArq);
}
