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
import com.example.e_walletapp.databinding.FragmentSignInBinding

// TODO: Rename parameter arguments, choose names that match
// the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"

/**
 * A simple [Fragment] subclass.
 * Use the [chargeFragment.newInstance] factory method to
 * create an instance of this fragment.
 */
class chargeFragment : Fragment() {
    // TODO: Rename and change types of parameters
    private var _binding: FragmentChargeBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?,
                              savedInstanceState: Bundle?): View? {
        // Inflate the layout for this fragment
        _binding = FragmentChargeBinding.inflate(inflater,container,false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.visa.setOnClickListener {
            findNavController().navigate(R.id.action_chargeFragment_to_enterVisaFragment)
        }
        binding.paypal.setOnClickListener {
            findNavController().navigate(R.id.action_chargeFragment_to_enterPaypalFragment)
        }
        binding.mastercard.setOnClickListener {
            findNavController().navigate(R.id.action_chargeFragment_to_enterMastercaedFragment)
        }
        binding.profile.setOnClickListener {
            val popup = PopupMenu(requireContext(), binding.profile)
            popup.menuInflater.inflate(R.menu.pages_menu, popup.menu) // menu with logout option
            popup.setOnMenuItemClickListener { item ->
                when (item.itemId) {
                    R.id.logout -> {
                        findNavController().navigate(R.id.action_chargeFragment_to_signInFragment)
                        Toast.makeText(requireContext(), "Logged out", Toast.LENGTH_SHORT).show()
                        true
                    }
                    R.id.back -> {
                        findNavController().navigate(R.id.action_chargeFragment_to_profileFragment)
                        true
                    }
                    else -> false
                }
            }
            popup.show()
        }
    }
    }