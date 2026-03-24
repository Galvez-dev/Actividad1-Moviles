package com.example.appprincipal;

public class UsuarioLogin {
    private String usuario;
    private String password;

    public UsuarioLogin(String usuario, String password) {
        this.usuario = usuario;
        this.password = password;
    }

    public String getUsuario() {
        return usuario;
    }

    public String getPassword() {
        return password;
    }
}