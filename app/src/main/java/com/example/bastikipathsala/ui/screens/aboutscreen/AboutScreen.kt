package com.example.bastikipathsala.ui.screens.aboutscreen

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.bastikipathsala.ui.screens.utils.BottomBar

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AboutScreen(navController: NavController){
    Scaffold (
        topBar = {
            TopAppBar(
                title = {
                    Text("Basti Ki Pathshala",
                        fontWeight = FontWeight.SemiBold)
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.secondary
                )
            )
        },
        bottomBar = {
            BottomBar(
                index = 1,
                navController = navController
            )
        }
    ){
        Column (modifier = Modifier
            .padding(it)
            .verticalScroll(rememberScrollState())){
            Text(text = "About Us",
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Center,
                fontSize = 20.sp,
                fontWeight = FontWeight.SemiBold)
            Text(text= "Basti Ki Pathshala Foundation is a non-profit organization dedicated to providing quality education " +
                    "to children in underserved communities and urban slums. We believe that every child deserves an equal " +
                    "opportunity to learn and grow, regardless of their socio-economic background.",
                modifier = Modifier.padding(16.dp))

            Text(text="Our Mission",
                modifier = Modifier.fillMaxWidth().padding(16.dp),
                textAlign = TextAlign.Center,
                fontSize = 20.sp,
                fontWeight = FontWeight.SemiBold)

            Text(text="Our mission is to break the barriers of education by offering free, accessible, " +
                    "and holistic learning experiences to children who lack formal schooling. " +
                    "We strive to empower underprivileged children with the knowledge " +
                    "and skills they need to build a brighter future for themselves and their communities.",
                modifier = Modifier.padding(16.dp))


            Text(text="What We Do",
                modifier = Modifier.fillMaxWidth().padding(16.dp),
                textAlign = TextAlign.Center,
                fontSize = 20.sp,
                fontWeight = FontWeight.SemiBold)

            Text(text="Set up community-based learning centers in slum areas\n" +
                    "\n" +
                    "Provide free education, books, and resources to children\n" +
                    "\n" +
                    "Organize interactive workshops, skill-building, and awareness programs\n" +
                    "\n" +
                    "Collaborate with volunteers and partners to foster sustainable change",
                modifier = Modifier.padding(16.dp))

            Text(text="Why It Matters",
                modifier = Modifier.fillMaxWidth().padding(16.dp),
                textAlign = TextAlign.Center,
                fontSize = 20.sp,
                fontWeight = FontWeight.SemiBold,)

            Text(text="Millions of children in India struggle to access basic education," +
                    " which limits their opportunities and perpetuates the cycle of poverty." +
                    " By bringing education to their doorsteps, we bridge the gap and create lasting impact in society.",
                modifier = Modifier.padding(16.dp))

        }
    }

}