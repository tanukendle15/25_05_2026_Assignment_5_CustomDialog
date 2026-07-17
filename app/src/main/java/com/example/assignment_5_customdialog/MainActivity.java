package com.example.assignment_5_customdialog;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity
{
    Button addContactButton;
    TextView textView1;
    Intent intent;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        addContactButton = findViewById(R.id.addContactBtn);
        textView1 = findViewById(R.id.txtView1);


        addContactButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                AddNewContactDialog addNewContactDialog = new AddNewContactDialog(MainActivity.this);
                addNewContactDialog.setOnAddCustomDialogClickListener(new MyAddContactClickListener());
                addNewContactDialog.show();

            }
        });

    }
    class MyAddContactClickListener implements AddNewContactDialog.OnAddCustomDialogListener
    {

        @Override
        public void onSuccess(String name , String phone)
        {
            textView1.setText(" ● Name = "+name + "                             " +
                    " ● Phone Number = "+phone);
        }

        @Override
        public void onFailure()
        {
            Log.e("tag","inside third activity, login unsuccessful!");

        }
    }

}