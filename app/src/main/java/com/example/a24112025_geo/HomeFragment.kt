package com.example.a24112025_geo

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.a24112025_geo.adapters.ClassicRecyclerViewAdapter
import com.example.a24112025_geo.adapters.RecyclerViewListAdapter
import com.example.a24112025_geo.databinding.FragmentHomeBinding
import com.example.a24112025_geo.models.Email
import com.example.a24112025_geo.onBoardingFragments.RegisterFragment

class HomeFragment : Fragment() {

    val data = listOf(
        Email(
            userName = "alex",
            mainText = "გთხოვთ გამოგვიგზავნოთ განახლებული მენიუ."
        ),
        Email(
            userName = "mari",
            mainText = "შეხვედრის დრო ხომ არ გადაიწევა?",
            subject = "შეხვედრის თემა"
        ),
        Email(
            userName = "demoUser",
            mainText = "მადლობა სწრაფი პასუხისთვის."
        ),
        Email(
            userName = "giorgi",
            mainText = "გადაცემული ფაილი ვერ გაიხსნა.",
            subject = "ფაილის პრობლემა"
        ),
        Email(
            userName = "sandro",
            mainText = "მინდა დავბრუნდე წინა ვერსიაზე."
        ),
        Email(
            userName = "nina",
            mainText = "გთხოვთ ამ საკითხს დღესვე გადაამოწმოთ.",
            subject = "სასწრაფო"
        ),
        Email(
            userName = "katia",
            mainText = "შეგვიძლია ხვალისთვის მოვამზადოთ?",
        ),
        Email(
            userName = "levani",
            mainText = "მონაცემები წარმატებით განახლდა.",
            subject = "განახლება"
        ),
        Email(
            userName = "tony",
            mainText = "ფოსტა მივიღე, მადლობა!"
        ),
        Email(
            userName = "elene",
            mainText = "შეგიძლიათ გამომიგზავნოთ ინვოისი?",
            subject = "ინვოისის მოთხოვნა"
        ),
        Email(
            userName = "alex",
            mainText = "გთხოვთ გამოგვიგზავნოთ განახლებული მენიუ."
        ),
        Email(
            userName = "mari",
            mainText = "შეხვედრის დრო ხომ არ გადაიწევა?",
            subject = "შეხვედრის თემა"
        ),
        Email(
            userName = "demoUser",
            mainText = "მადლობა სწრაფი პასუხისთვის."
        ),
        Email(
            userName = "giorgi",
            mainText = "გადაცემული ფაილი ვერ გაიხსნა.",
            subject = "ფაილის პრობლემა"
        ),
        Email(
            userName = "sandro",
            mainText = "მინდა დავბრუნდე წინა ვერსიაზე."
        ),
        Email(
            userName = "nina",
            mainText = "გთხოვთ ამ საკითხს დღესვე გადაამოწმოთ.",
            subject = "სასწრაფო"
        ),
        Email(
            userName = "katia",
            mainText = "შეგვიძლია ხვალისთვის მოვამზადოთ?",
        ),
        Email(
            userName = "levani",
            mainText = "მონაცემები წარმატებით განახლდა.",
            subject = "განახლება"
        ),
        Email(
            userName = "tony",
            mainText = "ფოსტა მივიღე, მადლობა!"
        ),
        Email(
            userName = "elene",
            mainText = "შეგიძლიათ გამომიგზავნოთ ინვოისი?",
            subject = "ინვოისის მოთხოვნა"
        ),
    )

    lateinit var binding : FragmentHomeBinding

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentHomeBinding.inflate(layoutInflater,container,false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) = with(binding) {
        super.onViewCreated(view, savedInstanceState)

        classicRVInit()
//        listRVInit()

        authBtn.setOnClickListener {
            parentFragmentManager.beginTransaction().replace(R.id.main, RegisterFragment()).commit()
        }
    }

    fun listRVInit() = with(binding) {
        val listRVAdapter = RecyclerViewListAdapter()
        homeRecyclerView.adapter = listRVAdapter
        homeRecyclerView.layoutManager = LinearLayoutManager(context, LinearLayoutManager.HORIZONTAL,false)
        listRVAdapter.submitList(data)
    }

    lateinit var rvAdapter : ClassicRecyclerViewAdapter
    fun classicRVInit() = with(binding){
        rvAdapter = ClassicRecyclerViewAdapter(data)
        homeRecyclerView.adapter = rvAdapter
        homeRecyclerView.layoutManager = LinearLayoutManager(context)
    }

    companion object {
        @JvmStatic
        fun newInstance() = HomeFragment()
    }
}
