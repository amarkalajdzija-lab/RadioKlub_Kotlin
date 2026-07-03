package ba.deltatravnik.airsoft.ui.gallery

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.GridLayoutManager
import ba.deltatravnik.airsoft.R
import ba.deltatravnik.airsoft.databinding.FragmentGalleryBinding

class GalleryFragment : Fragment() {

    private var _binding: FragmentGalleryBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentGalleryBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // OVDJE dodaj svoje fotografije - vidi uputstvo u README.md kako ubaciti
        // prave slike u res/drawable umjesto placeholder-a.
        val photos = listOf(
            GalleryPhoto(R.drawable.gallery_default_1),
            GalleryPhoto(R.drawable.gallery_default_2),
            GalleryPhoto(R.drawable.gallery_default_3)
        )

        binding.rvGallery.layoutManager = GridLayoutManager(requireContext(), 3)
        binding.rvGallery.adapter = GalleryAdapter(photos)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
