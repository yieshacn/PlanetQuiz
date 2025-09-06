package com.example.planetquiz

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import androidx.fragment.app.Fragment

class QuestionsFragment : Fragment() {
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_questions, container, false)

        val q1 = view.findViewById<Button>(R.id.btn_q1)
        val q2 = view.findViewById<Button>(R.id.btn_q2)
        val q3 = view.findViewById<Button>(R.id.btn_q3)

        q1.setOnClickListener { openOptions(0) }
        q2.setOnClickListener { openOptions(1) }
        q3.setOnClickListener { openOptions(2) }

        return view
    }

    private fun openOptions(questionIndex: Int) {
        val fragment = OptionsFragment.newInstance(questionIndex)
        (activity as MainActivity).openFragment(fragment)
    }

}