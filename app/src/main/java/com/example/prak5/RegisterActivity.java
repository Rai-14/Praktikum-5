package com.example.prak5;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class RegisterActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        EditText etNIM = findViewById(R.id.etRegNIM);
        EditText etPass = findViewById(R.id.etRegPassword);
        Button btnReg = findViewById(R.id.btnDoRegister);

        btnReg.setOnClickListener(v -> {
            String nim = etNIM.getText().toString();
            String pass = etPass.getText().toString();

            if (nim.isEmpty() || pass.isEmpty()) {
                Toast.makeText(this, "Data tidak boleh kosong", Toast.LENGTH_SHORT).show();
            } else {
                SharedPreferences pref = getSharedPreferences("UserDB", MODE_PRIVATE);
                SharedPreferences.Editor editor = pref.edit();
                editor.putString("nim", nim);
                editor.putString("password", pass);
                editor.apply();

                Toast.makeText(this, "Berhasil Daftar!", Toast.LENGTH_SHORT).show();
                finish(); // Kembali ke Login
            }
        });
    }
}