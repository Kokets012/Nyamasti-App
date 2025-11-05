package com.nyamatsi.holdings

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.nyamatsiholdings.R
import com.example.nyamatsiholdings.models.Service

class ServicesActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var progressBar: View
    private val services = mutableListOf<Service>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_services)

        recyclerView = findViewById(R.id.servicesRecyclerView)
        progressBar = findViewById(R.id.progressBar)

        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = ServicesAdapter(services)

        // For now, use mock data - we'll connect to API later
        loadMockServices()
    }

    private fun loadMockServices() {
        services.clear()
        services.addAll(listOf(
            Service(1, "Deep Cleaning", "Complete deep cleaning service", 450.00, "cleaning", 1),
            Service(2, "Regular Cleaning", "Basic cleaning service", 300.00, "cleaning", 1),
            Service(3, "Rubble Removal", "Construction debris removal", 800.00, "construction", 2),
            Service(4, "Building Repairs", "General construction repairs", 1200.00, "construction", 3)
        ))
        recyclerView.adapter?.notifyDataSetChanged()
    }

    inner class ServicesAdapter(private val services: List<Service>) :
        RecyclerView.Adapter<ServicesAdapter.ServiceViewHolder>() {

        inner class ServiceViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
            val name: TextView = itemView.findViewById(R.id.serviceName)
            val description: TextView = itemView.findViewById(R.id.serviceDescription)
            val price: TextView = itemView.findViewById(R.id.servicePrice)
            val category: TextView = itemView.findViewById(R.id.serviceCategory)
            val bookButton: Button = itemView.findViewById(R.id.btnBookService)
        }

        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ServiceViewHolder {
            val view = LayoutInflater.from(parent.context)
                .inflate(R.layout.item_service, parent, false)
            return ServiceViewHolder(view)
        }

        override fun onBindViewHolder(holder: ServiceViewHolder, position: Int) {
            val service = services[position]
            holder.name.text = service.name
            holder.description.text = service.description
            holder.price.text = "R ${service.price}"
            holder.category.text = service.category

            holder.bookButton.setOnClickListener {
                // Start booking activity with service pre-selected
                val intent = Intent(this@ServicesActivity, BookingActivity::class.java).apply {
                    putExtra("service_id", service.service_id)
                    putExtra("service_name", service.name)
                    putExtra("service_price", service.price)
                }
                startActivity(intent)
            }
        }

        override fun getItemCount() = services.size
    }
}