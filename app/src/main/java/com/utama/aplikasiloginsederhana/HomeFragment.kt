package com.utama.aplikasiloginsederhana

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.utama.aplikasiloginsederhana.databinding.FragmentHomeBinding

/**
 * A simple [Fragment] subclass.
 * Use the [HomeFragment.newInstance] factory method to
 * create an instance of this fragment.
 */
class HomeFragment : Fragment() {
    // TODO: Rename and change types of parameters
    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container,
            false)
        return binding.root
    }
    // onViewCreated: logika UI setelah view siap
    override fun onViewCreated(view: View, savedInstanceState: Bundle?)
    {
        super.onViewCreated(view, savedInstanceState)
        val sessiionManager = SessiionManager(requireContext())
        val username = sessiionManager.getUsername()

        // Set data dinamis
        binding.tvUsername.text = username
        binding.tvUpcomingEvent.text = "Seminar Teknologi AI"
        binding.tvUpcomingDate.text = "10 April 2026 - Gedung Serba Guna"

        // Navigasi dari card shortcut ke fragment Event
        binding.cardEvent.setOnClickListener {
            parentFragmentManager.beginTransaction()
                .replace(R.id.fragmentContainer, EventFragment())
                .addToBackStack(null)
                .commit()
        }

        // Navigasi dari card shortcut ke fragment Tiket
        binding.cardTicket.setOnClickListener {
            parentFragmentManager.beginTransaction()
                .replace(R.id.fragmentContainer, TicketFragment())
                .addToBackStack(null)
                .commit()
        }
    }

    // Wajib: bebaskan binding saat view dihancurkan
    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}



