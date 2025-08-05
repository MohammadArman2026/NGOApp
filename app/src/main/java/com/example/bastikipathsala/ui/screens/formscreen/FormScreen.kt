package com.example.bastikipathsala.ui.screens.formscreen

import android.widget.Toast
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.bastikipathsala.data.postItem
import com.example.bastikipathsala.ui.screens.utils.BottomBar

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FormScreen(navController: NavController,formViewModel: FormViewModel = viewModel()){

val context=LocalContext.current
   var name by remember {
       mutableStateOf("")
   }
    var email by remember {
        mutableStateOf("")
    }
    var location by remember {
        mutableStateOf("")
    }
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
            BottomBar(2,navController)
        }
    ){
       Column(
           modifier = Modifier
               .padding(it)
               .verticalScroll(rememberScrollState())
       ){
         Text(text = "Form",
             fontSize = 20.sp,
             fontWeight = FontWeight.SemiBold,
             modifier = Modifier
                 .fillMaxWidth()
                 .padding(16.dp),
             textAlign = TextAlign.Center,
             fontStyle = FontStyle.Italic
         )

           OutlinedTextField(
               modifier = Modifier
                   .fillMaxWidth()
                   .padding(top = 16.dp, start = 16.dp, end = 16.dp),
               value=name,
               onValueChange = {
                   name=it
               },
               placeholder = {
                   Text("Name")
               },
               leadingIcon = {
                   Icon(imageVector = Icons.Default.Person, contentDescription = "name")
               },
               singleLine = true,
               maxLines = 1,
               shape = RoundedCornerShape(16.dp)
           )

           OutlinedTextField(
               modifier = Modifier
                   .fillMaxWidth()
                   .padding(top = 16.dp, start = 16.dp, end = 16.dp),
               value=email,
               onValueChange = {
                   email=it
               },
               placeholder = {
                   Text("123@gmail.com")
               },
               leadingIcon = {
                   Icon(imageVector = Icons.Default.Email, contentDescription = "contact")
               },
               singleLine = true,
               maxLines = 1,
               shape = RoundedCornerShape(16.dp)
           )

           OutlinedTextField(
               modifier = Modifier
                   .fillMaxWidth()
                   .padding(top = 16.dp, start = 16.dp, end = 16.dp),
               value=location,
               onValueChange = {
                   location=it
               },
               placeholder = {
                   Text("Address")
               },
               leadingIcon = {
                   Icon(imageVector = Icons.Default.LocationOn, contentDescription = "city")
               },
               singleLine = true,
               maxLines = 1,
               shape = RoundedCornerShape(16.dp)
           )

           Button(
               onClick = {
                   if(name.isNotEmpty() && email.isNotEmpty() && location.isNotEmpty()){
                       val postItem= postItem(name = name, email = email, location = location)
                     formViewModel.sendFormData(postItem)
                       Toast.makeText(context,"Form Submitted",Toast.LENGTH_SHORT).show()
                       name=""
                       email=""
                       location=""
                   }
               },
               modifier = Modifier
                   .fillMaxWidth()
                   .padding(16.dp),
               colors = ButtonDefaults.buttonColors(
                   containerColor = MaterialTheme.colorScheme.secondary,
                   contentColor = MaterialTheme.colorScheme.onSecondary

               )
           ){
               Text(text = "Submit")
           }
       }
    }
}


