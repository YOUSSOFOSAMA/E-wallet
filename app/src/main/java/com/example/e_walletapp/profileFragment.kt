package com.example.e_walletapp

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.PopupMenu
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.e_walletapp.databinding.FragmentProfileBinding
import com.example.e_walletapp.databinding.FragmentSignInBinding

class profileFragment : Fragment(R.layout.fragment_profile) {

    private var _binding: FragmentProfileBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?,
                              savedInstanceState: Bundle?): View? {
        // Inflate the layout for this fragment
        _binding = FragmentProfileBinding.inflate(inflater,container,false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.charge.setOnClickListener {
            findNavController().navigate(R.id.action_profileFragment_to_chargeFragment)
        }
        binding.transfer.setOnClickListener {
            findNavController().navigate(R.id.action_profileFragment_to_transferFragment)
        }

        binding.profile.setOnClickListener {
            val popup = PopupMenu(requireContext(), binding.profile)
            popup.menuInflater.inflate(R.menu.profile_menu, popup.menu) // menu with logout option
            popup.setOnMenuItemClickListener { item ->
                when (item.itemId) {
                    R.id.logout -> {
                        findNavController().navigate(R.id.action_profileFragment_to_signInFragment)
                        Toast.makeText(requireContext(), "Logged out", Toast.LENGTH_SHORT).show()
                        true
                    }
                    else -> false
                }
            }
            popup.show()
        }

        val recyclerView = view.findViewById<RecyclerView>(R.id.transactionRecycler)

        // ✅ create sample transactions right here
        val transactions = listOf(
            Transaction("Charge", "24 Aug 2025", "$250"),
            Transaction("Transfer", "23 Aug 2025", "$300"),
            Transaction("Charge", "22 Aug 2025", "$120")
        )

        recyclerView.layoutManager = LinearLayoutManager(requireContext())
        recyclerView.adapter = TransactionAdapter(transactions)
    }
}
