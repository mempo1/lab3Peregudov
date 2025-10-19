package com.example.lab3peregudov

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class ContactsAdapter(
    private val contacts: MutableList<Contact>,
    private val onDeleteClick: (Int) -> Unit
) : RecyclerView.Adapter<ContactsAdapter.ContactViewHolder>() {

    class ContactViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val photoImageView: ImageView = itemView.findViewById(R.id.contact_photo)
        val nameTextView: TextView = itemView.findViewById(R.id.contact_name)
        val emailTextView: TextView = itemView.findViewById(R.id.contact_email)
        val phoneTextView: TextView = itemView.findViewById(R.id.contact_phone)
        val deleteButton: Button = itemView.findViewById(R.id.delete_button)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ContactViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_contact, parent, false)
        return ContactViewHolder(view)
    }

    override fun onBindViewHolder(holder: ContactViewHolder, position: Int) {
        val contact = contacts[position]
        
        holder.nameTextView.text = contact.name
        holder.emailTextView.text = contact.email
        holder.phoneTextView.text = contact.phone
        
        if (contact.photo != null) {
            holder.photoImageView.setImageBitmap(contact.photo)
        } else {
            holder.photoImageView.setImageResource(android.R.drawable.ic_menu_gallery)
        }
        
        holder.deleteButton.setOnClickListener {
            onDeleteClick(position)
        }
    }

    override fun getItemCount(): Int = contacts.size
}
