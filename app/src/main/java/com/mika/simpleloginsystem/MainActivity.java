package com.mika.simpleloginsystem;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.mika.simpleloginsystem.controller.LoginController;
import com.mika.simpleloginsystem.dto.LoginResponse;

public class MainActivity extends AppCompatActivity {
    private EditText usrInput, passInput;
    private Button loginBtn, signUpBtn ;
    private LoginController lc;

    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        this.usrInput = findViewById(R.id.inputUsername);
        this.passInput = findViewById(R.id.inputPassword);
        this.loginBtn = findViewById(R.id.loginBtn);
        this.lc = new LoginController(this);
        this.signUpBtn = findViewById(R.id.toSignUpPage);

        loginBtn.setOnClickListener(v -> {
            String username = usrInput.getText().toString();
            String password = passInput.getText().toString();

            LoginResponse loginResponse = lc.login(username, password);

            if (loginResponse.checkStatus()){
                Intent intent = new Intent(MainActivity.this, welcomeScreen.class);

                startActivity(intent);
            } else {
                Toast.makeText(MainActivity.this, loginResponse.getErrorMessage(), Toast.LENGTH_SHORT).show();
            }
        });
        signUpBtn.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, sign_up.class);
            startActivity(intent);
        });
    }
}