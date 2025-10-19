package com.example.lab3peregudov

import android.graphics.Bitmap
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.setFragmentResultListener
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.lab3peregudov.databinding.FragmentFirstBinding

class FirstFragment : Fragment() {

    private var _binding: FragmentFirstBinding? = null
    private val binding get() = _binding!!
    
    private lateinit var adapter: ContactsAdapter
    private val contacts = mutableListOf<Contact>()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentFirstBinding.inflate(inflater, container, false)
        return binding.root
    }
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupRecyclerView()
        updateEmptyView()

        binding.addContactFab.setOnClickListener {
            findNavController().navigate(R.id.action_FirstFragment_to_SecondFragment)
        }
        // for new contact from SecondFragment
        setFragmentResultListener("contact_added") { _, bundle ->
            val name = bundle.getString("name") ?: ""
            val email = bundle.getString("email") ?: ""
            val phone = bundle.getString("phone") ?: ""
            val photo = if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.TIRAMISU) {
                bundle.getParcelable("photo", Bitmap::class.java)
            } else {
                @Suppress("DEPRECATION")
                bundle.getParcelable("photo")
            }
            val newContact = Contact(
                id = System.currentTimeMillis(),
                name = name,
                email = email,
                phone = phone,
                photo = photo
            )
            
            contacts.add(newContact)
            adapter.notifyItemInserted(contacts.size - 1)
            updateEmptyView()
        }
    }
    private fun setupRecyclerView() {
        adapter = ContactsAdapter(contacts) { position ->
            contacts.removeAt(position)
            adapter.notifyItemRemoved(position)
            updateEmptyView()
        }
        
        binding.contactsRecyclerView.layoutManager = LinearLayoutManager(requireContext())
        binding.contactsRecyclerView.adapter = adapter
    }
    private fun updateEmptyView() {
        if (contacts.isEmpty()) {
            binding.contactsRecyclerView.visibility = View.GONE
            binding.emptyView.visibility = View.VISIBLE
        } else {
            binding.contactsRecyclerView.visibility = View.VISIBLE
            binding.emptyView.visibility = View.GONE
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
