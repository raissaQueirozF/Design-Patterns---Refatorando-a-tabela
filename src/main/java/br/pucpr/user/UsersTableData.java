package br.pucpr.user;

import br.pucpr.table.TableData;
import java.util.ArrayList;

public class UsersTableData implements TableData {

    private ArrayList<User> users;
    private boolean maskCpf;

    public UsersTableData(ArrayList<User> users, boolean maskCpf) {
        this.users = users;
        this.maskCpf = maskCpf;
    }

    @Override
    public String[] getHeaders() {
        return new String[]{"ID", "NOME", "EMAIL", "CPF"};
    }

    @Override
    public String[][] getData() {
        String[][] data = new String[users.size()][4];

        for (int i = 0; i < users.size(); i++) {
            User user = users.get(i);

            String id = user.id() != null ? user.id().toString() : "0";

            String name = user.name();

            if (name == null || name.isEmpty()) {
                name = "NÃO INFORMADO";
            }

            String email = user.email();

            if (email == null || !email.contains("@")) {
                email = "INVÁLIDO";
            }

            String cpf = user.cpf();

            if (cpf == null || cpf.length() != 11) {
                cpf = "CPF INVÁLIDO";
            } else if (maskCpf) {
                cpf = "***." + cpf.substring(3, 6) + "." +
                        cpf.substring(6, 9) + "-**";
            } else {
                cpf = cpf.substring(0, 3) + "." +
                        cpf.substring(3, 6) + "." +
                        cpf.substring(6, 9) + "-" +
                        cpf.substring(9, 11);
            }

            data[i][0] = id;
            data[i][1] = name;
            data[i][2] = email;
            data[i][3] = cpf;
        }

        return data;
    }
}