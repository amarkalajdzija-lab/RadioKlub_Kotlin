package ba.deltatravnik.airsoft.ui.links

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import ba.deltatravnik.airsoft.databinding.FragmentLinksBinding

class LinksFragment : Fragment() {

    private var _binding: FragmentLinksBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentLinksBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // OVDJE uredi listu linkova - dodaj/izmijeni/obriši po želji.
        // Svaki link ima: naslov, kratki opis, i URL koji se otvara u pretraživaču.
        val links = listOf(
            LinkItem(
                title = "Asocijacija radioamatera u BiH (ARAuBiH)",
                subtitle = "Nacionalni savez radioamatera Bosne i Hercegovine",
                url = "https://arabih.ba/"
            ),
            LinkItem(
                title = "Zajednica radioamatera Herceg-Bosne (ZRHB)",
                subtitle = "Regionalna zajednica klubova",
                url = "http://www.zrhb.org/"
            ),
            LinkItem(
                title = "Regulatorna agencija za komunikacije BiH",
                subtitle = "Informacije o radioamaterskim dozvolama",
                url = "https://www.rak.ba/en/rf-radio-amateurs"
            )
            // Dodaj ovdje svoj klupski Facebook/Instagram/sajt, npr:
            // LinkItem(
            //     title = "Radio klub Travnik - Facebook",
            //     subtitle = "Naša klupska stranica",
            //     url = "https://facebook.com/tvojastranica"
            // )
        )

        binding.rvLinks.layoutManager = LinearLayoutManager(requireContext())
        binding.rvLinks.adapter = LinksAdapter(links) { link ->
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(link.url))
            startActivity(intent)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
