package com.example.pesquisaelei;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;

public class Login extends AppCompatActivity {

    private TextInputEditText editEmail, editPassword;
    private MaterialButton btnLogin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        editEmail = findViewById(R.id.editEmail);
        editPassword = findViewById(R.id.editPassword);
        btnLogin = findViewById(R.id.btnLogin);

        btnLogin.setOnClickListener(v -> fazerLogin());
    }

    private void fazerLogin() {

        String usuario = editEmail.getText().toString().trim();
        String senha = editPassword.getText().toString().trim();


        if (usuario.equals("admin") && senha.equals("admin")) {

            Toast.makeText(this, "Login Admin", Toast.LENGTH_SHORT).show();

            startActivity(new Intent(this, AdminActivity.class));

        } else if (usuario.equals("entrevistador") && senha.equals("entrevistador")) {

            Toast.makeText(this, "Login Entrevistador", Toast.LENGTH_SHORT).show();

            startActivity(new Intent(this, MenuPesquisa.class));

        } else {

            Toast.makeText(this, "Usuário ou senha inválidos", Toast.LENGTH_SHORT).show();
        }
    }
}