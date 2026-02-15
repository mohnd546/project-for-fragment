package edu.moh.timeperoidcalculation7

import android.annotation.SuppressLint
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
class TimeperoidFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        val viewFragment = inflater.inflate(R.layout.fragment_timeperoid, container, false)

        val buttonCalc = viewFragment.findViewById<Button>(R.id.button3)
        val tvResult = viewFragment.findViewById<TextView>(R.id.textView2)

        buttonCalc.setOnClickListener {

            val dialogView = LayoutInflater.from(requireContext())
                .inflate(R.layout.customdialog, null)

            val editInput = dialogView.findViewById<EditText>(R.id.editTextTextPersonName3)
            val btnOk = dialogView.findViewById<Button>(R.id.button5)
            val btnCancel = dialogView.findViewById<Button>(R.id.button6)

            val dialog = AlertDialog.Builder(requireContext())
                .setView(dialogView)
                .create()

            dialog.show()

            btnOk.setOnClickListener {
                val value = editInput.text.toString().toIntOrNull()

                if (value == null || value == 0) {
                    Toast.makeText(requireContext(),
                        "الرجاء إدخال قيمة صحيحة",
                        Toast.LENGTH_SHORT).show()
                } else {
                    val result = 1.0 / value
                    tvResult.text = result.toString()
                    dialog.dismiss()
                }
            }

            btnCancel.setOnClickListener {
                dialog.dismiss()
            }
        }

        return viewFragment
    }
}
