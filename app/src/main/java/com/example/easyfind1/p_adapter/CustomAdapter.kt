package com.example.easyfind1.p_adapter
import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.easyfind1.R
import com.example.easyfind1.CollegeDetails
import com.example.easyfind1.Private_college
import com.example.easyfind1.Private_details


class CustomAdapter(

    val context: Private_college,

    private val time: Array<String>,
    private val views: Array<Int>,
    val descriptionArr: Array<String>,
	val image1: Array<Int>,

    ) : RecyclerView.Adapter<CustomAdapter.ViewHolder>() {

	// create new views
	override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CustomAdapter.ViewHolder {


		val view = LayoutInflater.from(parent.context)
			.inflate(R.layout.p_structure, parent, false)

		return ViewHolder(view)
	}


	override fun onBindViewHolder(holder: CustomAdapter.ViewHolder, position: Int) {



		holder.imageView.setImageResource(views[position])
		holder.batchTime.setText(""+time[position])
		//Toast.makeText(batchTime, "process successfully", Toast.LENGTH_SHORT).show()
		holder.imageView.setOnClickListener{
			val intnt= Intent(context, Private_details::class.java)
			intnt.putExtra("collegeName", time[position])
			intnt.putExtra("desc", descriptionArr[position])
			intnt.putExtra("images", image1[position])

			context.startActivity(intnt)

		}


	}

	// return the number of the items in the list
	override fun getItemCount(): Int {
		return time.size
	}

	// Holds the views for adding it to image and text
	class ViewHolder(ItemView: View) : RecyclerView.ViewHolder(ItemView) {
		val imageView: ImageView = itemView.findViewById(R.id.Aisectview)
		val batchTime: TextView = itemView.findViewById(R.id.Aisecttext)

	}
}