package com.example.viikko11;

import android.content.Context;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;

public class ContactListAdapter extends RecyclerView.Adapter<ContactViewHolder> {
    private Context context;
    private ArrayList<Contact> contacts;

    public ContactListAdapter(Context context, ArrayList<Contact> contacts) {
        this.context = context;
        this.contacts = contacts;
    }

    // Source: week 11 source code
    @NonNull
    @Override
    public ContactViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.contact_view_holder, parent, false);
        return new ContactViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ContactViewHolder holder, int position) {
        Contact contact = contacts.get(position);
        holder.contactName.setText(contact.getFullName());
        holder.contactNumber.setText(contact.getNumber());
        holder.contactGroup.setText(contact.getContactGroup());

        holder.contactNumber.setVisibility(View.GONE);
        holder.contactGroup.setVisibility(View.GONE);

        holder.contactDetailsButton.setOnClickListener(view -> {
            boolean isVisible = holder.contactNumber.getVisibility() == View.VISIBLE;
            holder.contactNumber.setVisibility(isVisible ? View.GONE : View.VISIBLE);
            holder.contactGroup.setVisibility(isVisible ? View.GONE : View.VISIBLE);
        });

        holder.contactDeleteButton.setOnClickListener(view -> {
            int pos = holder.getAdapterPosition();
            if (pos != RecyclerView.NO_POSITION) {
                ContactStorage.getInstance().removeContact(pos);
                notifyItemRemoved(pos);
            }
        });
    }

    @Override
    public int getItemCount() {
        return contacts.size();
    }
    // Source: Stack Overflow https://stackoverflow.com/questions/66815623/sort-collection-while-iterating-through-it,
    // Source: https://stackoverflow.com/questions/7469643/how-to-sort-alphabetically-while-ignoring-case-sensitive
    public void sortByName() {
        contacts.sort(Comparator.comparing(Contact::getFullName, String.CASE_INSENSITIVE_ORDER));
        notifyDataSetChanged();
    }

    // Source: Stack Overflow https://stackoverflow.com/questions/34775888/understanding-java-iterator
    // https://stackoverflow.com/questions/5157862/sort-and-group-a-java-collection
    public void sortByGroup() {
        Collections.sort(contacts, (c1, c2) -> {
            if (c1.getContactGroup().equals("Työ") && !c2.getContactGroup().equals("Työ")) {
                return -1;
            } else if (!c1.getContactGroup().equals("Työ") && c2.getContactGroup().equals("Työ")) {
                return 1;
            }
            return c1.getContactGroup().compareTo(c2.getContactGroup());
        });
        notifyDataSetChanged();
    }
}