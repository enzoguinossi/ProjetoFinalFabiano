package com.faetec.projetofinal.view;

public interface FormularioBase {
    abstract public void salvar();
    abstract public void alterar();
    abstract public void excluir();
    abstract public void listar();
    abstract public void limparCampos();
    abstract public boolean validarCampos();
}
