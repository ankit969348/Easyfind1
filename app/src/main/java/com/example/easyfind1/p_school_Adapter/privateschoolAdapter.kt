package com.example.easyfind1.p_school_Adapter
import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.easyfind1.CollegeDetails
import com.example.easyfind1.Private_details
import com.example.easyfind1.Private_schools
import com.example.easyfind1.R


class privateschoolAdapter(
	val context: Private_schools,

	private val time: Array<String>,
	private val views: Array<Int>,
	val descriptionArr: Array<String>,
	val image: Array<Int>,

	) : RecyclerView.Adapter<privateschoolAdapter.ViewHolder>() {

	// create new views
	override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {


		val view = LayoutInflater.from(parent.context)
			.inflate(R.layout.p_schools_row, parent, false)

		return ViewHolder(view)
	}


	override fun onBindViewHolder(holder: ViewHolder, position: Int) {



		holder.imageView.setImageResource(views[position])
		holder.batchTime.setText(""+time[position])
		//Toast.makeText(batchTime, "process successfully", Toast.LENGTH_SHORT).show()
		holder.imageView.setOnClickListener{
			val intnt= Intent(context, Private_details::class.java)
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
		val imageView: ImageView = itemView.findViewById(R.id.p_schoolview)
		val batchTime: TextView = itemView.findViewById(R.id.p_schooltext)
	}
}
