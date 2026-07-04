package com.example.easyfind1.schoolAdapter

import android.content.Intent
import android.view.ContentInfo
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.easyfind1.*
import com.example.easyfind1.adapters.CollegeAdapter

class schoolAdapter(


	val context: Government_Schools,

	private val time: Array<String>,
	private val views: Array<Int>,
	val descriptionArr: Array<String>,
	val image: Array<Int>,

	) : RecyclerView.Adapter<schoolAdapter.ViewHolder>() {

	// create new views
	override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {


		val view = LayoutInflater.from(parent.context)
			.inflate(R.layout.g_school_row, parent, false)

		return ViewHolder(view)
	}


	override fun onBindViewHolder(holder: ViewHolder, position: Int) {



		holder.imageView.setImageResource(views[position])
		holder.batchTime.setText(""+time[position])
		//Toast.makeText(batchTime, "process successfully", Toast.LENGTH_SHORT).show()
		holder.imageView.setOnClickListener{
			val intnt= Intent(context, g_school_details::class.java)
			intnt.putExtra("collegeName", time[position])
			intnt.putExtra("desc", descriptionArr[position])
			intnt.putExtra("image", image[position])
			context.startActivity(intnt)

		}


	}

	// return the number of the items in the list
	override fun getItemCount(): Int {
		return time.size
	}

	// Holds the views for adding it to image and text
	class ViewHolder(ItemView: View) : RecyclerView.ViewHolder(ItemView) {
		val imageView: ImageView = itemView.findViewById(R.id.girlschoolview)
		val batchTime: TextView = itemView.findViewById(R.id.girltext)
	}
}

