package com.example.a24112025_geo.onBoardingFragments

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import com.example.a24112025_geo.R
import com.example.a24112025_geo.databinding.FragmentRegisterBinding
import com.google.firebase.auth.FirebaseAuth


class RegisterFragment : Fragment() {

    lateinit var binding : FragmentRegisterBinding

    private val auth = FirebaseAuth.getInstance()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentRegisterBinding.inflate(layoutInflater,container,false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) = with(binding) {
        super.onViewCreated(view, savedInstanceState)

        registerSignUpBtn.setOnClickListener {

            val email = registerEmailET.text.toString()
            val password = registerPasswordET.text.toString()

            if (email.isEmpty() || password.isEmpty() || password.contains(' ')){
                return@setOnClickListener
            }

            auth.createUserWithEmailAndPassword(email,password).addOnCompleteListener { result ->
                if(result.isSuccessful){
                    replaceFragment(ProfileFragment())
                } else {
                    Toast.makeText(context, result.exception?.message, Toast.LENGTH_SHORT).show()
                }
            }

        }

        registerGoToSignInBtn.setOnClickListener {
            replaceFragment(LoginFragment())
        }

    }

    fun replaceFragment(f : Fragment){
        parentFragmentManager.beginTransaction().replace(R.id.main,f).commit()

    }

}