package com.example.addcontactdialog;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity implements Custom_Dialog.OnContactAddedListener {

    Button btnAddContact;
    TextView txtContact;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnAddContact = findViewById(R.id.btnnewcontact);
        txtContact = findViewById(R.id.txtdetail);

        btnAddContact.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Custom_Dialog dialog = new Custom_Dialog(MainActivity.this, MainActivity.this);
                dialog.show();

            }
        });
    }

    @SuppressLint("SetTextI18n")
    @Override
    public void onContactAdded(String name, String phone) {

        txtContact.setText(
                "Name : " + name +
                        "\nPhone : " + phone
        );

    }
}