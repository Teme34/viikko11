package com.example.viikko11;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class AddContactActivity extends AppCompatActivity {

    private EditText firstNameEdit, lastNameEdit, phoneNumberEdit;
    private RadioButton personalNumber, workNumber;
    private Button addContactButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_contact);
        firstNameEdit = findViewById(R.id.FirstNameEdit);
        lastNameEdit = findViewById(R.id.LastNameEdit);
        phoneNumberEdit = findViewById(R.id.PhoneNumberEdit);
        personalNumber = findViewById(R.id.PersonalRadioButton);
        workNumber = findViewById(R.id.WorkRadioButton);
        addContactButton = findViewById(R.id.AddContactButton);

        addContactButton.setOnClickListener(view -> {
            String firstName = firstNameEdit.getText().toString();
            String lastName = lastNameEdit.getText().toString();
            String number = phoneNumberEdit.getText().toString();
            String group = personalNumber.isChecked() ?  "Työ" : "Henkilökohtainen";

            Contact newContact = new Contact(firstName, lastName, number, group);
            ContactStorage.getInstance().addContact(newContact);
            finish();
        });
    }
}