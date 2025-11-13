package com.example.logincompose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.text.input.PasswordVisualTransformation
import com.example.logincompose.ui.theme.LoginComposeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LoginComposeTheme {
                MainScreen()
            }
        }
    }
}

@Composable
fun MainScreen(){
    Column(
        modifier = Modifier.fillMaxWidth()
            .fillMaxHeight()

    ) {

        var results by remember { mutableStateOf("") }

        Row(
            modifier = Modifier.fillMaxWidth()
                .padding(10.dp)
        ) {
            Image(
                painter = painterResource(id = R.drawable.ic_launcher_foreground),
                contentDescription = "BACK ARROW",
                modifier = Modifier.size(40.dp),
                contentScale = ContentScale.Fit
            )

            Text(
                text = "Login Page",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black,
                modifier = Modifier.padding(start = 100.dp, top = 10.dp,bottom = 10.dp)
            )
        }

        Text(
            text = "Happy to have you back",
            fontSize = 14.sp,
            fontWeight = FontWeight.Thin,
            color = Color.Yellow,
            modifier = Modifier.padding(start = 10.dp, top = 20.dp)
        )

        var name by remember { mutableStateOf("") }

        OutlinedTextField(
            value = name,
            onValueChange = {name = it},
            label = {Text("name")},
            placeholder = {Text("johndoe")},
            modifier = Modifier
                .fillMaxWidth()
                .padding(10.dp)

        )

        var email by remember{mutableStateOf("")}

        OutlinedTextField(
            value = email,
            label = {Text("email")},
            onValueChange = {email = it},
            placeholder = {Text("johndoe@gmail.com")},
            modifier = Modifier
                .fillMaxWidth()
                .padding(10.dp)
        )

        var password by remember { mutableStateOf("") }

        OutlinedTextField(
            value = password,
            onValueChange = {password = it},
            label = {Text("password")},
            placeholder = {Text("Password")},
            visualTransformation =  PasswordVisualTransformation(),
            modifier = Modifier
                .fillMaxWidth()
                .padding(10.dp)
        )

        Button(
            onClick = {

            },
            shape = RoundedCornerShape(10.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.Cyan,
                contentColor = Color.White
            ),
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 30.dp, horizontal = 10.dp)
                .height(50.dp)
        ) {
            Text("Login")
        }

        Text(
            text = "credentials: $results"
        )
    }
}


@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    LoginComposeTheme {
        MainScreen()
    }
}