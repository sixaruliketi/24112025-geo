package com.example.a24112025_geo.onBoardingFragments

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.bumptech.glide.Glide
import com.example.a24112025_geo.HomeFragment
import com.example.a24112025_geo.R
import com.example.a24112025_geo.databinding.FragmentProfileBinding
import com.google.firebase.auth.FirebaseAuth

class ProfileFragment : Fragment() {

    lateinit var binding: FragmentProfileBinding

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentProfileBinding.inflate(layoutInflater,container,false)

        Glide.with(binding.root).load("https://shorturl.at/vYAjn").centerCrop().into(binding.imageView)

        binding.signOut.setOnClickListener {
            FirebaseAuth.getInstance().signOut()
            parentFragmentManager.beginTransaction().replace(R.id.main, HomeFragment()).commit()
        }

        return binding.root
    }

}