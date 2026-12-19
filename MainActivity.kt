package com.suruhonline.app

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.net.URLEncoder

private val Ink = Color(0xFF111827)
private val Gold = Color(0xFFFFC928)
private const val RATE_PER_KM = 20000
private const val OWNER_WHATSAPP = "6285811851530"

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { SuruhOnlineApp() }
    }
}

@Composable
fun SuruhOnlineApp() {
    val context = LocalContext.current
    var customer by remember { mutableStateOf("") }
    var address by remember { mutableStateOf("") }
    var task by remember { mutableStateOf("") }
    var distance by remember { mutableStateOf("1") }
    var notes by remember { mutableStateOf("") }
    var safe by remember { mutableStateOf(false) }
    val km = distance.toDoubleOrNull()?.coerceAtLeast(0.0) ?: 0.0
    val fee = (km * RATE_PER_KM).toLong()
    val feeText = "%,d".format(fee).replace(",", ".")

    MaterialTheme(colorScheme = lightColorScheme(primary = Ink, secondary = Gold)) {
        Column(Modifier.fillMaxSize().background(Color(0xFFF4F5F7))
            .verticalScroll(rememberScrollState()).padding(18.dp)) {
            Text("SURUH ONLINE", color = Ink, fontSize = 27.sp, fontWeight = FontWeight.Black)
            Text("SATU APLIKASI, SEGALA KEBUTUHAN", color = Color.Gray, fontSize = 10.sp, letterSpacing = 1.sp)
            Spacer(Modifier.height(18.dp))
            Surface(color = Ink, shape = RoundedCornerShape(22.dp)) {
                Column(Modifier.fillMaxWidth().padding(20.dp)) {
                    Text("Butuh bantuan?", color = Color.White, fontSize = 24.sp, fontWeight = FontWeight.Bold)
                    Text("Kami siap bergerak membantu kebutuhan Anda yang aman dan legal.",
                        color = Color(0xFFE5E7EB), fontSize = 13.sp)
                    Spacer(Modifier.height(18.dp))
                    Text("TARIF JASA", color = Gold, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                    Text("Rp20.000 / km", color = Color.White, fontSize = 24.sp, fontWeight = FontWeight.ExtraBold)
                }
            }
            Spacer(Modifier.height(20.dp))
            Text("Pesan layanan", color = Ink, fontSize = 20.sp, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(10.dp))
            Field("Nama Anda", customer, { customer = it })
            Field("Alamat / lokasi Anda", address, { address = it })
            Field("Jelaskan bantuan yang dibutuhkan", task, { task = it }, 3)
            Field("Jarak dari lokasi penyedia jasa ke Anda (km)", distance,
                { distance = it.filter { c -> c.isDigit() || c == '.' } })
            Field("Catatan tambahan (opsional)", notes, { notes = it }, 2)
            Surface(color = Color.White, shape = RoundedCornerShape(16.dp)) {
                Column(Modifier.fillMaxWidth().padding(16.dp)) {
                    Text("Estimasi biaya jasa", color = Color.Gray, fontSize = 12.sp)
                    Text("Rp$feeText", color = Ink, fontSize = 27.sp, fontWeight = FontWeight.ExtraBold)
                    Text("$km km × Rp20.000", color = Color.Gray, fontSize = 12.sp)
                    Text("Belum termasuk belanja barang, parkir, tol, dan biaya lain yang disetujui.",
                        color = Color.Gray, fontSize = 11.sp)
                }
            }
            Spacer(Modifier.height(10.dp))
            Row {
                Checkbox(checked = safe, onCheckedChange = { safe = it })
                Text("Saya memahami layanan hanya menerima tugas yang aman, legal, dan tidak merugikan pihak lain.",
                    modifier = Modifier.padding(top = 10.dp), fontSize = 12.sp, color = Ink)
            }
            Button(
                onClick = {
                    val message = listOf(
                        "*PESANAN BARU - SURUH ONLINE*",
                        "Nama: $customer",
                        "Alamat pelanggan: $address",
                        "Permintaan: $task",
                        "Jarak estimasi: $km km",
                        "Estimasi jasa: Rp$feeText",
                        "Catatan: $notes",
                        "",
                        "Mohon konfirmasi ketersediaan dan biaya akhir."
                    ).joinToString("\n")
                    val encoded = URLEncoder.encode(message, "UTF-8")
                    val uri = Uri.parse("https://wa.me/$OWNER_WHATSAPP?text=$encoded")
                    context.startActivity(Intent(Intent.ACTION_VIEW, uri))
                },
                enabled = customer.isNotBlank() && address.isNotBlank() && task.isNotBlank() && km > 0 && safe,
                modifier = Modifier.fillMaxWidth().height(54.dp),
                shape = RoundedCornerShape(14.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Gold, contentColor = Ink)
            ) { Text("Kirim pesanan via WhatsApp", fontWeight = FontWeight.Bold) }
            Spacer(Modifier.height(16.dp))
            Text("Suruh Online • Jasa personal runner", color = Color.Gray, fontSize = 11.sp)
            Text("Tarif adalah estimasi berdasarkan jarak yang dimasukkan pelanggan; konfirmasi sebelum pekerjaan dimulai.",
                color = Color.Gray, fontSize = 10.sp)
        }
    }
}

@Composable
private fun Field(label: String, value: String, change: (String) -> Unit, lines: Int = 1) {
    OutlinedTextField(value = value, onValueChange = change, label = { Text(label) },
        modifier = Modifier.fillMaxWidth().padding(bottom = 9.dp), minLines = lines,
        shape = RoundedCornerShape(13.dp),
        colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = Gold, focusedLabelColor = Ink))
}
