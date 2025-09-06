package com.example.planetquiz

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.fragment.app.Fragment

class AnswerFragment : Fragment() {

    private var result: String? = null
    private var detail: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
            result = it.getString(ARG_RESULT)
            detail = it.getString(ARG_DETAIL)
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_answers, container, false)

        val tvResult = view.findViewById<TextView>(R.id.tv_result)
        val tvDetail = view.findViewById<TextView>(R.id.tv_detail)
        val btnBack = view.findViewById<Button>(R.id.btn_back)

        tvResult.text = result
        tvResult.textSize = 22f
        tvDetail.text = detail
        tvDetail.textSize = 18f

        btnBack.setOnClickListener {
            (activity as MainActivity).openFragment(QuestionsFragment(), addToBackStack = false)
        }

        return view
    }

    companion object {
        private const val ARG_RESULT = "result"
        private const val ARG_DETAIL = "detail"

        fun newInstance(result: String, detail: String) = AnswerFragment().apply {
            arguments = Bundle().apply {
                putString(ARG_RESULT, result)
                putString(ARG_DETAIL, detail)
            }
        }
    }
}