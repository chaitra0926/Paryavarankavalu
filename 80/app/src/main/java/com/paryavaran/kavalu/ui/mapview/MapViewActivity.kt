package com.paryavaran.kavalu.ui.mapview

import android.content.Intent
import android.os.Bundle
import android.widget.AdapterView
import android.widget.ArrayAdapter
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.GoogleMap
import com.google.android.gms.maps.OnMapReadyCallback
import com.google.android.gms.maps.SupportMapFragment
import com.google.android.gms.maps.model.BitmapDescriptorFactory
import com.google.android.gms.maps.model.LatLng
import com.google.android.gms.maps.model.LatLngBounds
import com.google.android.gms.maps.model.MarkerOptions
import com.paryavaran.kavalu.R
import com.paryavaran.kavalu.data.database.entities.Report
import com.paryavaran.kavalu.data.database.entities.ReportStatus
import com.paryavaran.kavalu.databinding.ActivityMapViewBinding
import com.paryavaran.kavalu.ui.reportdetails.ReportDetailsActivity
import com.paryavaran.kavalu.utils.LocationHelper
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MapViewActivity : AppCompatActivity(), OnMapReadyCallback {
    private lateinit var binding: ActivityMapViewBinding
    private val viewModel: MapViewModel by viewModels()
    private var googleMap: GoogleMap? = null
    private var allReports = emptyList<Report>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMapViewBinding.inflate(layoutInflater)
        setContentView(binding.root)
        binding.toolbar.setNavigationOnClickListener { finish() }

        binding.spinnerFilter.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, listOf("All", "Pending", "Cleaned"))
        binding.spinnerFilter.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>?, view: android.view.View?, position: Int, id: Long) = renderMarkers()
            override fun onNothingSelected(parent: AdapterView<*>?) = Unit
        }
        binding.btnRefresh.setOnClickListener { renderMarkers() }

        val mapFragment = supportFragmentManager.findFragmentById(R.id.map) as SupportMapFragment
        mapFragment.getMapAsync(this)

        viewModel.reports.observe(this) {
            allReports = it
            renderMarkers()
        }
    }

    override fun onMapReady(map: GoogleMap) {
        googleMap = map
        map.uiSettings.isZoomControlsEnabled = true
        map.uiSettings.isCompassEnabled = true
        map.uiSettings.isMyLocationButtonEnabled = true
        try {
            if (LocationHelper.hasLocationPermission(this)) map.isMyLocationEnabled = true
        } catch (_: SecurityException) {
        }
        map.setOnInfoWindowClickListener { marker ->
            (marker.tag as? Long)?.let { reportId ->
                startActivity(Intent(this, ReportDetailsActivity::class.java).putExtra("report_id", reportId))
            }
        }
        renderMarkers()
    }

    private fun renderMarkers() {
        val map = googleMap ?: return
        val filter = binding.spinnerFilter.selectedItem?.toString() ?: "All"
        val reports = allReports.filter {
            filter == "All" ||
                (filter == "Pending" && it.status == ReportStatus.PENDING) ||
                (filter == "Cleaned" && it.status == ReportStatus.CLEANED)
        }

        map.clear()
        if (reports.isEmpty()) {
            val bengaluru = LatLng(12.9716, 77.5946)
            map.moveCamera(CameraUpdateFactory.newLatLngZoom(bengaluru, 12f))
            binding.tvMapSummary.text = "No reports yet. Submit a report to place a pin on the map."
            return
        }

        val bounds = LatLngBounds.builder()
        reports.forEach { report ->
            val position = LatLng(report.latitude, report.longitude)
            bounds.include(position)
            val hue = if (report.status == ReportStatus.PENDING) {
                BitmapDescriptorFactory.HUE_RED
            } else {
                BitmapDescriptorFactory.HUE_GREEN
            }
            map.addMarker(
                MarkerOptions()
                    .position(position)
                    .title(report.wasteType)
                    .snippet("${report.status} - ${report.address}")
                    .icon(BitmapDescriptorFactory.defaultMarker(hue))
            )?.tag = report.id
        }

        if (reports.size == 1) {
            map.animateCamera(CameraUpdateFactory.newLatLngZoom(LatLng(reports.first().latitude, reports.first().longitude), 15f))
        } else {
            map.animateCamera(CameraUpdateFactory.newLatLngBounds(bounds.build(), 120))
        }

        val pending = reports.count { it.status == ReportStatus.PENDING }
        val cleaned = reports.count { it.status == ReportStatus.CLEANED }
        binding.tvMapSummary.text = "Showing ${reports.size} reports. Red = $pending pending, Green = $cleaned cleaned. Tap a marker bubble for details."
    }
}
