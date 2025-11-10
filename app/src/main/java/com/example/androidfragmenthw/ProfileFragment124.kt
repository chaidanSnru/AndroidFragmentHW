package com.example.androidfragmenthw

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment

class ProfileFragment124 : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_profile124, container, false)
        // แก้เป็นชื่อ-สกุลภาษาไทยของคุณ
        view.findViewById<TextView>(R.id.txtFullname).text = "ชื่อจริง นามสกุลจริง"
        return view
    }
}
