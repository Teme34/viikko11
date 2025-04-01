package com.example.viikko11;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

public class MainActivity extends AppCompatActivity {


    private RecyclerView recyclerView;
    private ContactListAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        recyclerView = findViewById(R.id.ListContactsRV);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        adapter = new ContactListAdapter(this, ContactStorage.getInstance().getContacts());
        recyclerView.setAdapter(adapter);

        Button sortAlphabeticallyButton = findViewById(R.id.SortAlphabeticallyButton);
        Button sortByGroupButton = findViewById(R.id.SortByGroupButton);

        sortAlphabeticallyButton.setOnClickListener(view -> {
            adapter.sortByName();
        });

        sortByGroupButton.setOnClickListener(view -> {
            adapter.sortByGroup();
        });
    }

    public void switchToAddContact(View view) {
        Intent intent = new Intent(this, AddContactActivity.class);
        startActivity(intent);
    }

    protected void onResume() {
        super.onResume();
        adapter.notifyDataSetChanged();
    }
}