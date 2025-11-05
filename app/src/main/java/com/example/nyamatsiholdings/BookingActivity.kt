package com.nyamatsi.holdings

import android.app.DatePickerDialog
import android.app.TimePickerDialog
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.os.Handler
import android.view.View
import android.widget.*
import com.example.nyamatsiholdings.R
import java.text.SimpleDateFormat
import java.util.*

class BookingActivity : AppCompatActivity() {

    private lateinit var etCustomerName: EditText
    private lateinit var etCustomerEmail: EditText
    private lateinit var etCustomerPhone: EditText
    private lateinit var etAddress: EditText
    private lateinit var etInstructions: EditText
    private lateinit var btnPickDate: Button
    private lateinit var tvSelectedDate: TextView
    private lateinit var btnSubmit: Button
    private lateinit var progressBar: ProgressBar
    private lateinit var selectedServiceLayout: LinearLayout
    private lateinit var selectedServiceName: TextView
    private lateinit var selectedServicePrice: TextView

    private var selectedDateTime: Calendar = Calendar.getInstance()
    private var selectedServiceId: Int = 0
    private var selectedServicePriceValue: Double = 0.0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_booking)

        initializeViews()
        setupClickListeners()
        checkForPreSelectedService()
    }

    private fun initializeViews() {
        etCustomerName = findViewById(R.id.etCustomerName)
        etCustomerEmail = findViewById(R.id.etCustomerEmail)
        etCustomerPhone = findViewById(R.id.etCustomerPhone)
        etAddress = findViewById(R.id.etAddress)
        etInstructions = findViewById(R.id.etInstructions)
        btnPickDate = findViewById(R.id.btnPickDate)
        tvSelectedDate = findViewById(R.id.tvSelectedDate)
        btnSubmit = findViewById(R.id.btnSubmitBooking)
        progressBar = findViewById(R.id.progressBar)
        selectedServiceLayout = findViewById(R.id.selectedServiceLayout)
        selectedServiceName = findViewById(R.id.selectedServiceName)
        selectedServicePrice = findViewById(R.id.selectedServicePrice)
    }

    private fun setupClickListeners() {
        btnPickDate.setOnClickListener { showDateTimePicker() }
        btnSubmit.setOnClickListener { submitBooking() }
    }

    private fun checkForPreSelectedService() {
        val serviceId = intent.getIntExtra("service_id", 0)
        val serviceName = intent.getStringExtra("service_name")
        val servicePrice = intent.getDoubleExtra("service_price", 0.0)

        if (serviceId > 0 && serviceName != null) {
            selectedServiceId = serviceId
            selectedServicePriceValue = servicePrice

            selectedServiceLayout.visibility = View.VISIBLE
            selectedServiceName.text = serviceName
            selectedServicePrice.text = "R $servicePrice"
        }
    }

    private fun showDateTimePicker() {
        val dateSetListener = DatePickerDialog.OnDateSetListener { _, year, month, day ->
            selectedDateTime.set(Calendar.YEAR, year)
            selectedDateTime.set(Calendar.MONTH, month)
            selectedDateTime.set(Calendar.DAY_OF_MONTH, day)

            // After date is set, show time picker
            showTimePicker()
        }

        DatePickerDialog(
            this,
            dateSetListener,
            selectedDateTime.get(Calendar.YEAR),
            selectedDateTime.get(Calendar.MONTH),
            selectedDateTime.get(Calendar.DAY_OF_MONTH)
        ).show()
    }

    private fun showTimePicker() {
        val timeSetListener = TimePickerDialog.OnTimeSetListener { _, hour, minute ->
            selectedDateTime.set(Calendar.HOUR_OF_DAY, hour)
            selectedDateTime.set(Calendar.MINUTE, minute)

            updateSelectedDateTimeText()
        }

        TimePickerDialog(
            this,
            timeSetListener,
            selectedDateTime.get(Calendar.HOUR_OF_DAY),
            selectedDateTime.get(Calendar.MINUTE),
            true
        ).show()
    }

    private fun updateSelectedDateTimeText() {
        val dateFormat = SimpleDateFormat("EEE, MMM d, yyyy 'at' h:mm a", Locale.getDefault())
        tvSelectedDate.text = dateFormat.format(selectedDateTime.time)
    }

    private fun submitBooking() {
        val name = etCustomerName.text.toString().trim()
        val email = etCustomerEmail.text.toString().trim()
        val phone = etCustomerPhone.text.toString().trim()
        val address = etAddress.text.toString().trim()
        val instructions = etInstructions.text.toString().trim()

        if (name.isEmpty() || email.isEmpty() || phone.isEmpty() || address.isEmpty()) {
            Toast.makeText(this, "Please fill in all required fields", Toast.LENGTH_SHORT).show()
            return
        }

        if (selectedServiceId == 0) {
            Toast.makeText(this, "Please select a service first", Toast.LENGTH_SHORT).show()
            return
        }

        // For now, just show success message - we'll connect to API later
        progressBar.visibility = View.VISIBLE
        btnSubmit.isEnabled = false

        // Simulate API call
        Handler().postDelayed({
            progressBar.visibility = View.GONE
            btnSubmit.isEnabled = true

            Toast.makeText(this, "Booking submitted successfully!", Toast.LENGTH_LONG).show()
            finish()
        }, 2000)
    }
}