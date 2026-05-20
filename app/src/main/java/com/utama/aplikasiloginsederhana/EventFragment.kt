package com.utama.aplikasiloginsederhana

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.*
import android.view.ViewGroup
import android.widget.EditText
import android.widget.ProgressBar
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.utama.aplikasiloginsederhana.databinding.FragmentEventBinding

// TODO: Rename parameter arguments, choose names that match
// the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"

/**
 * A simple [Fragment] subclass.
 * Use the [EventFragment.newInstance] factory method to
 * create an instance of this fragment.
 */
class EventFragment : Fragment() {
    // TODO: Rename and change types of parameters
    private var param1: String? = null
    private var param2: String? = null
    private var _binding: FragmentEventBinding? = null
    private val binding get() = _binding!!
    private lateinit var viewModel: EventViewModel


    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentEventBinding.inflate(inflater, container,
            false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState:
    Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val repository = EventRepository(requireContext())
        val factory = EventViewModelFactory(repository)
        viewModel = ViewModelProvider(this, factory)[EventViewModel :: class.java]

        viewModel.events.observe(viewLifecycleOwner){ eventlist ->
            val adapter = EventAdapter (eventlist){ event ->
                showEventDetailDialog(event)
            }
            binding.rvEvents.adapter = adapter
        }

        // Observasi LiveData: data event
        viewModel.events.observe(viewLifecycleOwner) { eventList ->
            val adapter = EventAdapter(eventList) { event ->
                showEventDetailDialog(event)
            }
            binding.rvEvents.adapter = adapter
        }

        viewModel.isLoading.observe(viewLifecycleOwner){ loading ->
            binding.progressBar.visibility =
                if (loading) android.view.View.VISIBLE else
                    android.view.View.GONE
        }

        // Observasi LiveData: error
        viewModel.errorMessage.observe(viewLifecycleOwner) { msg ->
            msg?.let { Toast.makeText(requireContext(), it,
                Toast.LENGTH_LONG).show() }
        }
        binding.fabAddEvent.setOnClickListener {
            showAddEventDialog()
        }
    }
    // Dialog untuk menampilkan detail event
    private fun showEventDetailDialog(event: Event) {
        AlertDialog.Builder(requireContext())
            .setTitle(event.name)
            .setMessage("Tanggal: ${event.date}\nLokasi:${event.location}\nHarga: ${event.getFormattedPrice()}")
            .setPositiveButton("Daftar") { _, _ ->
                viewModel.registerEvent(event.id) }
            .setNegativeButton("Hapus")  { _, _ ->
                viewModel.deleteEvent(event.id) }
            .setNeutralButton("Tutup", null)
            .show()

    }
    // Dialog untuk menambah event baru
    private fun showAddEventDialog() {
        val dialogView = LayoutInflater.from(requireContext())
            .inflate(R.layout.dialog_add_event, null)
        AlertDialog.Builder(requireContext())
            .setTitle("Tambah Event Baru")
            .setView(dialogView)
            .setPositiveButton("Simpan") { _, _ ->
                val name     =
                    dialogView.findViewById<EditText>(R.id.etEventName).text.toString().trim()
                val date     =
                    dialogView.findViewById<EditText>(R.id.etEventDate).text.toString().trim()
                val location =
                    dialogView.findViewById<EditText>(R.id.etEventLocation).text.toString(
                    ).trim()
                val price    =
                    dialogView.findViewById<EditText>(R.id.etEventPrice).text.toString().toIntOrNull() ?: 0
                if (name.isEmpty() || date.isEmpty() ||
                    location.isEmpty()) {
                    Toast.makeText(requireContext(), "Isi semua field wajib!", Toast.LENGTH_SHORT).show()
                        return@setPositiveButton
                }
                viewModel.addEvent(Event(0, name, date, location,
                    price))
                Toast.makeText(requireContext(), "Event berhasil ditambahkan!", Toast.LENGTH_SHORT).show()
            }
            .setNegativeButton("Batal", null)
            .show()

    }
    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }


}





