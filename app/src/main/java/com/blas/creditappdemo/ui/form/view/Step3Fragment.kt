package com.blas.creditappdemo.ui.form.view

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import com.blas.creditappdemo.R
import com.blas.creditappdemo.databinding.FragmentStep2Binding
import com.blas.creditappdemo.databinding.FragmentStep3Binding
import com.blas.creditappdemo.ui.form.viewmodel.SharedFormViewModel
import dagger.hilt.android.AndroidEntryPoint
import kotlin.getValue
@AndroidEntryPoint
class Step3Fragment : Fragment() {
    private var _binding: FragmentStep3Binding? = null
    private val binding get() = _binding!!

    private val viewModel: SharedFormViewModel by activityViewModels()

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentStep3Binding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.btnNext.setOnClickListener {
            findNavController().navigate(R.id.action_step3_to_step4)
        }
        binding.btnBack.setOnClickListener {
            parentFragmentManager.popBackStack()
        }
        super.onViewCreated(view, savedInstanceState)

//        startScoring()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
//    private fun startScoring() {
//        Thread {
//            for (i in 0..100) {
//                Thread.sleep(50)
//
//                activity?.runOnUiThread {
//                    binding.progressScoring.progress = i
//                    binding.tvProgressPercent.text = "$i%"
//                }
//            }
//
//            activity?.runOnUiThread {
//                binding.tvScoringStatus.text = "Scoring Selesai"
//            }
//        }.start()
//    }
}