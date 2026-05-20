package com.utama.aplikasiloginsederhana

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import com.utama.aplikasiloginsederhana.databinding.FragmentProfileBinding
/**
 * A simple [Fragment] subclass.
 * Use the [ProfileFragment.newInstance] factory method to
 * create an instance of this fragment.
 */
class ProfileFragment : Fragment() {
    private var _binding: FragmentProfileBinding? = null
    private val binding get() = _binding!!
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentProfileBinding.inflate(inflater, container,
            false)
        return binding.root
    }
    override fun onViewCreated(view: View, savedInstanceState: Bundle?)
    {
        super.onViewCreated(view, savedInstanceState)
        val sessiionManager = SessiionManager(requireContext())

        val username = sessiionManager.getUsername()
        binding.tvProfileName.text = username
        binding.tvProfileEmail.text = "daffa@example.com"
        binding.tvInfoName.text = "Daffa Adhyastha"
        binding.tvInfoEmail.text = "daffa@example.com"
        binding.tvInfoPhone.text = "+62 812-3456-7890"

        // Statistik
        binding.tvCountRegistered.text = "3"
        binding.tvCountAttended.text = "1"
        binding.tvCountTickets.text = "2"
        binding.btnEditProfile.setOnClickListener {
            androidx.appcompat.app.AlertDialog.Builder(requireContext())
                .setTitle("Komfirmasi Keluar")
                .setMessage("Apakah Anda yakin ingin keluar?")
                .setPositiveButton("Keluar"){_,_->
                    val intent = android.content.Intent(
                        requireContext(), MainActivity::class.java
                    )
                    intent.flags=
                        android.content.Intent.FLAG_ACTIVITY_NEW_TASK or
                                android.content.Intent.FLAG_ACTIVITY_CLEAR_TASK
                    startActivity(intent)
                }
                .setNegativeButton("Batal", null)
                .show()
        }

    }
    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
