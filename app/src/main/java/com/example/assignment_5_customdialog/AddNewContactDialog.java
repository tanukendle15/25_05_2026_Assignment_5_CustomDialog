package com.example.assignment_5_customdialog;
import android.app.Dialog;
import android.content.Context;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.annotation.NonNull;

public class AddNewContactDialog extends Dialog
{

    EditText edtTextName , edtTextPhone;
    Button btnSave , btnCancel;

    public interface OnAddCustomDialogListener
    {
        void onSuccess(String name , String phone);
        void onFailure();
    }

    public OnAddCustomDialogListener onAddCustomDialogListener;
    public AddNewContactDialog(@NonNull Context context) {
        super(context);
        setContentView(R.layout.custom_dialogs);
        initViews();
        setUpListeners();
    }

    public void setOnAddCustomDialogClickListener(OnAddCustomDialogListener onAddCustomDialogClickListener)
    {
        this.onAddCustomDialogListener = onAddCustomDialogClickListener;
    }

    public void initViews()
    {
        edtTextName = findViewById(R.id.edtTextName);
        edtTextPhone = findViewById(R.id.edtTextPhone);
        btnSave = findViewById(R.id.saveBtn);
        btnCancel = findViewById(R.id.cancelBtn);
    }

    public void setUpListeners()
    {
        btnSave.setOnClickListener(new MyBtnSaveListener());
        btnCancel.setOnClickListener(new MyBtnCancelListener());
    }

    public class MyBtnSaveListener implements View.OnClickListener
    {

        @Override
        public void onClick(View v)
        {
            String name = edtTextName.getText().toString();
            String phone = edtTextPhone.getText().toString();
            onAddCustomDialogListener.onSuccess(name , phone);
            dismiss();

        }
    }

    public class MyBtnCancelListener implements View.OnClickListener
    {
        @Override
        public void onClick(View v) {
            onAddCustomDialogListener.onFailure();
            dismiss();
        }
    }





}