package com.example.addcontactdialog;

import android.app.Dialog;
import android.content.Context;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.NonNull;

public class Custom_Dialog extends Dialog {

    EditText edtname , edtphone;

    Button btnSave, btncancel;

    OnContactAddedListener listener;

    public Custom_Dialog(@NonNull Context context, OnContactAddedListener listener) {
        super(context);

        this.listener = listener;

        setContentView(R.layout.custom_dialog);

        initView();
        setUpListener();
    }

    public interface OnContactAddedListener {
        void onContactAdded(String name, String phone);
    }

    public void initView(){
        edtname = findViewById(R.id.edtname);
        edtphone = findViewById(R.id.edtphone);
        btnSave = findViewById(R.id.btnsave);
        btncancel = findViewById(R.id.btncancel);
    }

    public void setUpListener(){
        btnSave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String name = edtname.getText().toString().trim();
                String phone = edtphone.getText().toString().trim();

                if (name.isEmpty() || phone.isEmpty()) {
                    Toast.makeText(getContext(), "Please fill all information", Toast.LENGTH_SHORT).show();
                    return;
                }

                listener.onContactAdded(name, phone);

                dismiss();
            }
        });

        btncancel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dismiss();
            }
        });
    }



}


