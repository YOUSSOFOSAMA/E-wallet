package com.example.e_walletapp

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.PopupMenu
import android.widget.Toast
import androidx.navigation.fragment.findNavController
import com.example.e_walletapp.databinding.FragmentChargeBinding
import com.example.e_walletapp.databinding.FragmentEnterMastercaedBinding

// TODO: Rename parameter arguments, choose names that match
// the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"

/**
 * A simple [Fragment] subclass.
 * Use the [enterMastercaedFragment.newInstance] factory method to
 * create an instance of this fragment.
 */
class enterMastercaedFragment : Fragment() {
    // TODO: Rename and change types of parameters
    private var _binding: FragmentEnterMastercaedBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?,
                              savedInstanceState: Bundle?): View? {
        // Inflate the layout for this fragment
        _binding = FragmentEnterMastercaedBinding.inflate(inflater,container,false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.profile.setOnClickListener {
            val popup = PopupMenu(requireContext(), binding.profile)
            popup.menuInflater.inflate(R.menu.pages_menu, popup.menu) // menu with logout option
            popup.setOnMenuItemClickListener { item ->
                when (item.itemId) {
                    R.id.logout -> {
                        findNavController().navigate(R.id.action_enterMastercaedFragment_to_signInFragment)
                        Toast.makeText(requireContext(), "Logged out", Toast.LENGTH_SHORT).show()
                        true
                    }
                    R.id.back -> {
                        findNavController().navigate(R.id.action_enterMastercaedFragment_to_chargeFragment)
                        true
                    }
                    else -> false
                }
            }
            popup.show()
        }
    }
}