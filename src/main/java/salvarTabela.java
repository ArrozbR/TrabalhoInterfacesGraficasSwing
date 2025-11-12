import javax.swing.*;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.io.File;

public class salvarTabela {
    JTable tabela;

    public salvarTabela(JTable tabela) {
        this.tabela = tabela;

        if (tabela.getRowCount() == 0) {
            JOptionPane.showMessageDialog(null, "A tabela está vazia!", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            File file = new File("registros_tabela.txt");
            FileWriter fw = new FileWriter(file);
            BufferedWriter bw = new BufferedWriter(fw);

            for (int i = 0; i < tabela.getColumnCount(); i++) {
                bw.write(tabela.getColumnName(i));
                if (i < tabela.getColumnCount() - 1) {
                    bw.write("\t");
                }
            }
            bw.newLine();

            for (int i = 0; i < tabela.getRowCount(); i++) {
                for (int j = 0; j < tabela.getColumnCount(); j++) {
                    Object value = tabela.getValueAt(i, j);
                    if (value != null) {
                        bw.write(value.toString());
                    } else {
                        bw.write("");
                    }
                    if (j < tabela.getColumnCount() - 1) {
                        bw.write("\t");
                    }
                }
                bw.newLine();
            }

            bw.close();
            fw.close();
            JOptionPane.showMessageDialog(null, "Dados salvos com sucesso em registros_tabela.txt");
        }
        catch (IOException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(null, "Erro ao salvar o arquivo: " + ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }
}