package com.example.easyfind1.InstituteAdapter

import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.easyfind1.CollegeDetails
import com.example.easyfind1.Institutes
import com.example.easyfind1.R
import com.example.easyfind1.p_school_Adapter.privateschoolAdapter

class InstituteAdapter(
	val context: Institutes,

	private val time: Array<String>,
	private val views: Array<Int>,
	val descriptionArr: Array<String>,

	) : RecyclerView.Adapter<InstituteAdapter.ViewHolder>() {

	// create new views
	override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {


		val view = LayoutInflater.from(parent.context)
			.inflate(R.layout.institutes_row, parent, false)

		return ViewHolder(view)
	}


	override fun onBindViewHolder(holder: ViewHolder, position: Int) {



		holder.imageView.setImageResource(views[position])
		holder.batchTime.setText(""+time[position])
		//Toast.makeText(batchTime, "process successfully", Toast.LENGTH_SHORT).show()
		holder.imageView.setOnClickListener{
			val intnt= Intent(context, CollegeDetails::class.java)
			intnt.putExtra("collegeName", time[position])
			intnt.putExtra("desc", descriptionArr[position])
			context.startActivity(intnt)

		}


	}

	// return the number of the items in the list
	override fun getItemCount(): Int {
		return time.size
	}

	// Holds the views for adding it to image and text
	class ViewHolder(ItemView: View) : RecyclerView.ViewHolder(ItemView) {
		val imageView: ImageView = itemView.findViewById(R.id.talentview)
		val batchTime: TextView = itemView.findViewById(R.id.talenttext)
	}
}
