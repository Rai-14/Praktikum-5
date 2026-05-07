package com.example.prak5;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        EditText etNIM = findViewById(R.id.etLoginNIM);
        EditText etPass = findViewById(R.id.etLoginPass);
        Button btnLogin = findViewById(R.id.btnLogin);
        Button btnGoReg = findViewById(R.id.btnGoRegister);

        btnLogin.setOnClickListener(v -> {
            SharedPreferences pref = getSharedPreferences("UserDB", MODE_PRIVATE);
            String regNIM = pref.getString("nim", "");
            String regPass = pref.getString("password", "");

            if (etNIM.getText().toString().equals(regNIM) && etPass.getText().toString().equals(regPass)) {
                Intent intent = new Intent(this, HomeActivity.class);
                intent.putExtra("NIM_USER", regNIM);
                startActivity(intent);
                finish();
            } else {
                Toast.makeText(this, "NIM atau Password salah!", Toast.LENGTH_SHORT).show();
            }
        });

        btnGoReg.setOnClickListener(v -> startActivity(new Intent(this, RegisterActivity.class)));
    }
}