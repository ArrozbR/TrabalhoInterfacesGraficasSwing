import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;

public class carregarTabela {

    public carregarTabela(DefaultTableModel modelo) {
        File file = new File("registros_tabela.txt");

        if (!file.exists()) {
            JOptionPane.showMessageDialog(null, "Arquivo 'registros_tabela.txt' não encontrado.", "Erro", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try (FileReader fr = new FileReader(file); BufferedReader br = new BufferedReader(fr)) {
            modelo.setRowCount(0);
            br.readLine();
            String linha;
            while ((linha = br.readLine()) != null) {
                String[] registrosDaLinha = linha.split("\t");

                if (registrosDaLinha.length == modelo.getColumnCount()) {
                    modelo.addRow(registrosDaLinha);
                }
            }

            JOptionPane.showMessageDialog(null, "registros carregados com sucesso!");

        }
        catch (IOException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(null, "Erro ao carregar o arquivo: " + ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }
}