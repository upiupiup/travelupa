package com.example.travelupa.ui

// IMPORT

// Compose core
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

// Layout & list
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items

// Material
import androidx.compose.material.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add

// Firebase
import com.google.firebase.firestore.FirebaseFirestore

// App local
import com.example.travelupa.R
import com.example.travelupa.model.TempatWisata

// SCREEN
import androidx.compose.ui.platform.LocalContext

@Composable
fun RekomendasiTempatScreen(
    onBackToLogin: () -> Unit
) {
    var daftarTempatWisata by remember {
        mutableStateOf(
            listOf(
                TempatWisata(
                    "Tumpak Sewu",
                    "Air terjun tercantik di Jawa Timur.",
                    gambarResId = R.drawable.tumpak_sewu
                ),
                TempatWisata(
                    "Gunung Bromo",
                    "Matahari terbitnya bagus banget.",
                    gambarResId = R.drawable.gunung_bromo
                )
            )
        )
    }


    var showTambahDialog by remember { mutableStateOf(false) }

    val firestore = FirebaseFirestore.getInstance()
    val context = LocalContext.current

    Scaffold(
        floatingActionButton = {
            FloatingActionButton(
                onClick = { showTambahDialog = true },
                backgroundColor = MaterialTheme.colors.primary
            ) {
                Icon(Icons.Filled.Add, contentDescription = "Tambah")
            }
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .padding(paddingValues)
                .padding(16.dp)
        ) {
            LazyColumn {
                items(daftarTempatWisata) { tempat ->
                    TempatItemEditable(
                        tempat = tempat,
                        onDelete = {
                            daftarTempatWisata =
                                daftarTempatWisata.filter { it != tempat }
                        }
                    )
                }
            }
        }

        if (showTambahDialog) {
            TambahTempatWisataDialog(
                firestore = firestore,
                context = context,
                onDismiss = { showTambahDialog = false },
                onTambah = { nama, deskripsi, gambarUri ->
                    println("ON TAMBAH KEPIANGGIL: $nama")

                    daftarTempatWisata =
                        daftarTempatWisata + TempatWisata(
                            nama = nama,
                            deskripsi = deskripsi,
                            gambarUriString = gambarUri
                        )

                    showTambahDialog = false
                }

            )
        }
    }
}