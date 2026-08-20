package br.pucpr.table;

import br.pucpr.user.Theme;

public class Table {

    public void print(TableData data, boolean alignRight, Theme theme) {

        String[] headers = data.getHeaders();
        String[][] rows = data.getData();

        int[] widths = new int[headers.length];

        // A largura começa com o tamanho do título
        for (int i = 0; i < headers.length; i++) {
            widths[i] = headers[i].length();
        }

        String border = String.valueOf(theme.getBorderChar());

        StringBuilder sb = new StringBuilder();

        // Borda superior
        for (int i = 0; i < headers.length; i++) {
            sb.append("+");

            for (int j = 0; j < widths[i] + 2; j++) {
                sb.append(border);
            }
        }

        sb.append("+\n");

        // Cabeçalho
        sb.append("|");

        for (int i = 0; i < headers.length; i++) {
            sb.append(" ");
            sb.append(headers[i]);
            sb.append(" |");
        }

        sb.append("\n");

        // Borda abaixo do cabeçalho
        for (int i = 0; i < headers.length; i++) {
            sb.append("+");

            for (int j = 0; j < widths[i] + 2; j++) {
                sb.append(border);
            }
        }

        sb.append("+\n");

        // Dados
        for (String[] row : rows) {

            sb.append("|");

            for (int i = 0; i < headers.length; i++) {

                String value = row[i];

                sb.append(" ");
                sb.append(value);
                sb.append(" |");
            }

            sb.append("\n");
        }

        // Borda inferior
        for (int i = 0; i < headers.length; i++) {
            sb.append("+");

            for (int j = 0; j < widths[i] + 2; j++) {
                sb.append(border);
            }
        }

        sb.append("+\n");

        if (alignRight) {
            String[] lines = sb.toString().split("\n");

            for (String line : lines) {
                System.out.println("                    " + line);
            }
        } else {
            System.out.print(sb);
        }
    }
}