package com.example.agrigrowthapplication.screens.mycrops

import android.Manifest
import android.annotation.SuppressLint
import android.app.Activity
import android.content.Intent
import android.content.pm.PackageManager
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.net.Uri
import android.os.Bundle
import android.os.Environment
import android.provider.MediaStore
import android.widget.Button
import android.widget.EditText
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.core.content.FileProvider
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.agrigrowthapplication.R
import com.example.agrigrowthapplication.data.Crop
import com.example.agrigrowthapplication.screens.dashboard.DashboardActivity
import com.example.agrigrowthapplication.screens.profile.ProfileActivity
import com.example.agrigrowthapplication.screens.shop.ShopActivity
import com.example.agrigrowthapplication.screens.weather.WeatherActivity
import com.example.agrigrowthapplication.utils.app
import com.example.agrigrowthapplication.utils.start
import java.io.File
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class CropActivity : Activity(), CropContract.View {

    private lateinit var textCropName: EditText
    private lateinit var textAge: EditText
    private lateinit var recyclerView: RecyclerView
    private lateinit var btnAdd: Button
    private lateinit var btnScan: Button
    private lateinit var previewImage: ImageView
    private lateinit var detectedHealth: TextView
    private lateinit var btnProfile: ImageButton
    private lateinit var btnDashboard: Button
    private lateinit var btnWeather: Button
    private lateinit var btnShop: Button

    private lateinit var presenter: CropPresenter
    private lateinit var adapter: CropAdapter

    private val cropList = ArrayList<Crop>()
    private var currentPhotoPath: String? = null
    private var photoUri: Uri? = null

    companion object {
        const val IMAGE_REQUEST = 100
        const val CAMERA_PERMISSION_REQUEST = 101
    }

    @SuppressLint("SetTextI18n")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.crop_view)

        recyclerView    = findViewById(R.id.recyclerViewCrops)
        btnAdd          = findViewById(R.id.btnAddCrop)
        btnScan         = findViewById(R.id.btnScan)
        previewImage    = findViewById(R.id.imageView)
        textCropName    = findViewById(R.id.etxtCropName)
        textAge         = findViewById(R.id.etxtAge)
        detectedHealth  = findViewById(R.id.txtHealth)
        btnProfile      = findViewById(R.id.btnProfile)
        btnDashboard    = findViewById(R.id.btnDashboard)
        btnWeather      = findViewById(R.id.btnWeather)
        btnShop         = findViewById(R.id.btnShop)

        detectedHealth.text = "Healthy"

        btnProfile.setOnClickListener   { navigateToProf() }
        btnDashboard.setOnClickListener { navigateToDashboard() }
        btnWeather.setOnClickListener   { navigateToWeather() }
        btnShop.setOnClickListener      { navigateToShop() }

        presenter = CropPresenter(this, CropModel(app()))

        // Adapter with no image — image column is hidden inside the adapter
        adapter = CropAdapter(cropList) { position -> presenter.removeCrop(position) }

        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = adapter

        presenter.loadCrops()

        btnScan.setOnClickListener {
            if (checkSelfPermission(Manifest.permission.CAMERA) != PackageManager.PERMISSION_GRANTED) {
                requestPermissions(arrayOf(Manifest.permission.CAMERA), CAMERA_PERMISSION_REQUEST)
            } else {
                openCamera()
            }
        }

        btnAdd.setOnClickListener {
            val cropName = textCropName.text.toString()
            var ageText  = textAge.text.toString()
            val health   = detectedHealth.text.toString()

            if (cropName.isEmpty()) {
                showMessage("Please provide a name")
                return@setOnClickListener
            }
            if (ageText.isEmpty()) ageText = "1"

            presenter.addCrop(Crop(cropName, health, ageText.toInt()))

            textCropName.text?.clear()
            textAge.text.clear()
            detectedHealth.text = "Healthy"
            previewImage.setImageDrawable(null)
            currentPhotoPath = null
            photoUri = null
        }
    }

    override fun onRequestPermissionsResult(
        requestCode: Int,
        permissions: Array<out String>,
        grantResults: IntArray
    ) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
        if (requestCode == CAMERA_PERMISSION_REQUEST) {
            if (grantResults.isNotEmpty() && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                openCamera()
            } else {
                showMessage("Camera permission is required to scan crops")
            }
        }
    }

    private fun openCamera() {
        val photoFile = createImageFile()
        currentPhotoPath = photoFile.absolutePath
        photoUri = FileProvider.getUriForFile(this, "${packageName}.provider", photoFile)
        val intent = Intent(MediaStore.ACTION_IMAGE_CAPTURE).apply {
            putExtra(MediaStore.EXTRA_OUTPUT, photoUri)
        }
        startActivityForResult(intent, IMAGE_REQUEST)
    }

    private fun createImageFile(): File {
        val timestamp = SimpleDateFormat("yyyyMMdd_HHmmss", Locale.getDefault()).format(Date())
        val storageDir = getExternalFilesDir(Environment.DIRECTORY_PICTURES)
        return File.createTempFile("CROP_${timestamp}_", ".jpg", storageDir)
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (requestCode == IMAGE_REQUEST && resultCode == RESULT_OK) {
            val uri = photoUri ?: run { showMessage("Failed to retrieve image"); return }
            val bitmap: Bitmap? = contentResolver.openInputStream(uri)?.use { BitmapFactory.decodeStream(it) }
            if (bitmap == null) { showMessage("Failed to capture image"); return }
            previewImage.setImageBitmap(bitmap)
            detectedHealth.text = presenter.scanCropImage(bitmap)
        }
    }

    override fun showCrops(crops: ArrayList<Crop>) {
        cropList.clear()
        cropList.addAll(crops)
        adapter.notifyDataSetChanged()
    }

    override fun showMessage(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
    }

    override fun navigateToDashboard() { start(DashboardActivity::class.java) }
    override fun navigateToWeather()   { start(WeatherActivity::class.java) }
    override fun navigateToShop()      { start(ShopActivity::class.java) }
    override fun navigateToProf()      { start(ProfileActivity::class.java) }
}