package edu.moh.timeperoidcalculation7

import android.annotation.SuppressLint
import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.DialogInterface
import android.content.Intent
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.core.app.NotificationCompat

class UnitConvertFragment : Fragment() {
    val Chaneel_Id="channel_01"
    var id22=2134324

    @SuppressLint("NewApi", "UseRequireInsteadOfGet", "MissingInflatedId")
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?,
    ): View? {
        val viewfragment=inflater.inflate(R.layout.fragment_unit_convert, container, false)
        val ed1=viewfragment.findViewById<EditText>(R.id.editTextTextPersonName2)
        val ed2=viewfragment.findViewById<EditText>(R.id.editTextTextPersonName3)
        val bt1=viewfragment.findViewById<Button>(R.id.button4)

        bt1.setOnClickListener {

            val numsecText=ed1.text.toString().trim()
            val unit=ed2.text.toString().trim()

            if (numsecText.isEmpty() || unit.isEmpty()) {
                Toast.makeText(requireContext(),
                    "الرجاء إدخال جميع الحقول",
                    Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val numsec=numsecText.toIntOrNull()
            if (numsec == null) {
                Toast.makeText(requireContext(),
                    "أدخل رقم صحيح",
                    Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (unit == "ميلي ثانية") {
                val result=numsec * 1000
                AlertDialog.Builder(requireActivity())
                    .setTitle("محول وحدات الزمن")
                    .setMessage("قيمة الزمن $numsec ثانية = $result ميلي ثانية")
                    .setPositiveButton("حسناً", null)
                    .show()
            } else if (unit == "ميكرو ثانية") {
                val result=numsec * 1_000_000

                val manager=requireContext()
                    .getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager

                val channelId="channel_01"
                val channel=NotificationChannel(
                    channelId,
                    "اسم القناة",
                    NotificationManager.IMPORTANCE_HIGH
                )
                manager.createNotificationChannel(channel)

                val notification=NotificationCompat.Builder(requireContext(), channelId)
                    .setSmallIcon(R.drawable.ic_launcher_foreground)
                    .setContentTitle("محول وحدات الزمن")
                    .setContentText("قيمة الزمن $numsec ثانية = $result ميكرو ثانية")
                    .build()

                manager.notify(id22, notification)
            } else {
                Toast.makeText(require Context(),
                    "اختر وحدة صحيحة",
                    Toast.LENGTH_SHORT).show()
            }
        }
        return viewfragment
    }
}