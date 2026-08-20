package br.pucpr.user;

import br.pucpr.table.TableData;

public record User(Long id, String name, String email, String cpf) implements TableData {

    @Override
    public String[] getHeaders() {
        return new String[]{"ID", "NOME", "EMAIL", "CPF"};
    }

    @Override
    public String[][] getData() {
        String idFormatado = id != null ? id.toString() : "0";

        String nomeFormatado = name;

        if (nomeFormatado == null || nomeFormatado.isEmpty()) {
            nomeFormatado = "NÃO INFORMADO";
        }

        String emailFormatado = email;

        if (emailFormatado == null || !emailFormatado.contains("@")) {
            emailFormatado = "INVÁLIDO";
        }

        String cpfFormatado = cpf;

        if (cpfFormatado == null || cpfFormatado.length() != 11) {
            cpfFormatado = "CPF INVÁLIDO";
        }

        return new String[][]{
                {idFormatado, nomeFormatado, emailFormatado, cpfFormatado}
        };
    }
}