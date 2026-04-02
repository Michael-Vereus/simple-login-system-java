package com.mika.simpleloginsystem;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class welcomeScreen extends AppCompatActivity {
    private Button logout ;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_welcome_screen);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        logout = findViewById(R.id.logoutBtn);

        logout.setOnClickListener(v -> {
            confirmationDisplay(welcomeScreen.this, MainActivity.class);
        });

    }
    protected void confirmationDisplay(Context curContext, Class toClass){
        AlertDialog.Builder build = new AlertDialog.Builder(curContext);

        build.setTitle("Confirm Action");
        build.setMessage("Are you sure want to Log Out ?");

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