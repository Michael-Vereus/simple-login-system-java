package com.mika.simpleloginsystem;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.mika.simpleloginsystem.controller.LoginController;

public class sign_up extends AppCompatActivity {

    private Button back, signUp;
    private LoginController lc;
    private EditText username, password;

    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_sign_up);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        username = findViewById(R.id.inputUsername);
        password = findViewById(R.id.inputPassword);
        back = findViewById(R.id.backToLoginPage);
        signUp = findViewById(R.id.signUp);
        lc = new LoginController(sign_up.this);

        back.setOnClickListener(v -> {
            String msg = "Are you sure want to go back to login page ?";
            confirmationDisplay(sign_up.this, MainActivity.class,msg );
        });

        signUp.setOnClickListener(v -> {
            String usrname = username.getText().toString();
            String passwrd = password.getText().toString();

            boolean status = lc.signUp(usrname, passwrd);
            String msg;
            if (status){
                msg = "Sign Up Successfull";
            } else {
                msg = "Failed to Sign Up";
            }
            Toast.makeText(sign_up.this, msg , Toast.LENGTH_SHORT).show();
        });
    }
    protected void confirmationDisplay(Context curContext, Class toClass,String dialogMessage){
        AlertDialog.Builder build = new AlertDialog.Builder(curContext);

        build.setTitle("Confirm Action");
        build.setMessage(dialogMessage);

        build.setPositiveButton("Yes", (dialog, which) -> {
            Intent intent = new Intent(curContext, toClass);
            startActivity(intent);
        });

        build.setNegativeButton("Nein", (dialog, which) -> {
            dialog.dismiss();
        });

        AlertDialog alertDialog = build.create();
        alertDialog.show();
    }
}