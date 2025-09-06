package com.example.planetquiz

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.fragment.app.Fragment

class OptionsFragment : Fragment() {

    private var questionIndex: Int = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        questionIndex = arguments?.getInt(ARG_QUESTION_INDEX) ?: 0
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_options, container, false)

        val tvQuestion = view.findViewById<TextView>(R.id.tv_question)
        val questions = resources.getStringArray(R.array.questions)
        tvQuestion.text = questions[questionIndex]

        val planets = resources.getStringArray(R.array.planets)
        val correctAnswers = arrayOf("JUPITER", "SATURN", "URANUS")

        val detailAnswers = arrayOf(
            getString(R.string.answer_jupiter),
            getString(R.string.answer_saturn),
            getString(R.string.answer_uranus)
        )

        // Set up buttons
        val buttons = listOf(
            R.id.btn_mercury, R.id.btn_venus, R.id.btn_earth, R.id.btn_mars,
            R.id.btn_jupiter, R.id.btn_saturn, R.id.btn_uranus, R.id.btn_neptune
        )

        for (i in planets.indices) {
            val btn = view.findViewById<Button>(buttons[i])
            btn.textSize = 20f // make text larger
            btn.setOnClickListener {
                val selected = planets[i]
                val isCorrect = selected == correctAnswers[questionIndex]

                val answerFragment = AnswerFragment.newInstance(
                    if (isCorrect) getString(R.string.correct) else getString(R.string.wrong),
                    detailAnswers[questionIndex]
                )
                (activity as MainActivity).openFragment(answerFragment)
            }
        }

        return view
    }

    companion object {
        private const val ARG_QUESTION_INDEX = "question_index"

        fun newInstance(questionIndex: Int) = OptionsFragment().apply {
            arguments = Bundle().apply {
                putInt(ARG_QUESTION_INDEX, questionIndex)
            }
        }
    }
}