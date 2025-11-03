package com.example.aprendeapp.ui.resources

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.aprendeapp.data.repository.ResourceRepository
import com.example.aprendeapp.databinding.FragmentResourceListBinding
import kotlinx.coroutines.launch

class ResourceListFragment : Fragment() {
    private var _binding: FragmentResourceListBinding? = null
    private val binding get() = _binding!!
    private val repo = ResourceRepository()
    private lateinit var adapter: com.example.aprendeapp.ui.adapters.ResourceAdapter

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentResourceListBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        adapter = com.example.aprendeapp.ui.adapters.ResourceAdapter { resource, action ->
            // acciones: edit/delete/open
        }
        binding.recycler.layoutManager = LinearLayoutManager(requireContext())
        binding.recycler.adapter = adapter

        binding.swipeRefresh.setOnRefreshListener { loadResources() }
        loadResources()

        binding.fabAdd.setOnClickListener {
            // navegar a AddEditResourceFragment
        }
    }

    private fun loadResources() {
        binding.swipeRefresh.isRefreshing = true
        lifecycleScope.launch {
            val response = repo.getAll()
            if (response.isSuccessful) {
                val list = response.body() ?: emptyList()
                adapter.submitList(list)
            }
            binding.swipeRefresh.isRefreshing = false
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
