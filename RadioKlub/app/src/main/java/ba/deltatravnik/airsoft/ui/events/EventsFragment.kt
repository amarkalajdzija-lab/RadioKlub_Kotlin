package ba.deltatravnik.airsoft.ui.events

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import ba.deltatravnik.airsoft.databinding.FragmentEventsBinding

class EventsFragment : Fragment() {

    private var _binding: FragmentEventsBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentEventsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // OVDJE uredi raspored - dodaj/izmijeni/obriši sastanke i događaje po želji.
        val events = listOf(
            EventItem(title = "Klupski sastanak", location = "Dom kulture Travnik", date = "15.07.2026."),
            EventItem(title = "Radio radionica", location = "Prostorije kluba", date = "22.07.2026."),
            EventItem(title = "Terenska vježba", location = "Vlašić", date = "05.08.2026.")
        )

        binding.rvEvents.layoutManager = LinearLayoutManager(requireContext())
        binding.rvEvents.adapter = EventsAdapter(events)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
