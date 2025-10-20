package com.example.testapp2025.test

import android.widget.Toast
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.testapp2025.reusables.CustomButton

//Text Only
@Composable
fun TextOnlyButton(){
    val context = LocalContext.current.applicationContext

    CustomButton(onClick = { Toast.makeText(context, "Continue Clicked", Toast.LENGTH_SHORT).show() }) {
        Text("Continue")
        
    }
}

//Icon + Text
@Composable
fun IconAndTextButton(){
    val context = LocalContext.current.applicationContext

    CustomButton(
        onClick = { Toast.makeText(context, "Added to cart", Toast.LENGTH_SHORT).show() },
        colors = ButtonDefaults.buttonColors(
            containerColor = Color.Green
        )
    ) {
        Icon(
            imageVector = Icons.Default.ShoppingCart,
            contentDescription = "shopping cart",
            tint = Color.White
        )
        Spacer(modifier = Modifier.width(8.dp))
        Text(
            text = "Add to Cart",
            color = Color.White
        )
    }
}

//Text + Icon
@Composable
fun TextAndIcon(){
    val context = LocalContext.current.applicationContext

    CustomButton(
        onClick = { Toast.makeText(context, "Next Clicked", Toast.LENGTH_SHORT).show() },
        colors = ButtonDefaults.buttonColors(
            containerColor = Color.Magenta
        )
        ) {
        Text(
            text = "Next",
            color = Color.Black)
        Spacer(modifier = Modifier.width(8.dp))
        Icon(
            imageVector = Icons.Default.ArrowForward,
            contentDescription = "Next",
            tint = Color.Black
        )

    }
}

//Center Text + Icon on Right(use spacer and weight)
@Composable
fun CenterTextWithEndIcon(){
    val context = LocalContext.current.applicationContext
    CustomButton(
        onClick = { Toast.makeText(context, "Upload Clicked", Toast.LENGTH_SHORT).show() },
        colors = ButtonDefaults.buttonColors(
            containerColor = Color.Blue
        ),
        modifier = Modifier.width(150.dp)
        ) {
        Text(
            text = "Upload",
            color = Color.White)
        Spacer(modifier = Modifier.weight(1f))
        Icon(
            imageVector = Icons.Filled.FavoriteBorder,
            contentDescription = "heart",
            tint = Color.White
        )

    }

}

//Loading State(Text + Progress Indicator)
@Composable
fun LoadingButtonExample(isLoading:Boolean){
    val context = LocalContext.current.applicationContext

    CustomButton(
        onClick = { Toast.makeText(context, "Not loading anymore", Toast.LENGTH_SHORT).show()}) {
        if(isLoading){
            CircularProgressIndicator(
                color = Color.White,
                strokeWidth = 2.dp,
                modifier = Modifier.size(20.dp)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text("Loading")
        }
        else{
            Text("Submit")
        }
    }
}

//Two text(Label + Subtitle
@Composable
fun TwoLineButton(){
    val context = LocalContext.current.applicationContext

    CustomButton(
        onClick = { Toast.makeText(context, "Profile Clicked!", Toast.LENGTH_SHORT).show() }) {

        Column(horizontalAlignment = Alignment.CenterHorizontally){
            Text("Profile", fontWeight = FontWeight.Bold)
            Text("Tap to view", fontSize = 12.sp)
        }
    }
}

//Icon + Text + Dynamic Style
@Composable
fun ColoredIconButton(){
    val context = LocalContext.current.applicationContext

    CustomButton(
        onClick = {Toast.makeText(context, "Download Clicked!", Toast.LENGTH_SHORT).show()},
        colors = ButtonDefaults.buttonColors(
            containerColor = Color.Green
        )
    ){
        Icon(
            imageVector = Icons.Default.ArrowDropDown,
            contentDescription = "download",
            tint = Color.White
        )
        Spacer(modifier = Modifier.width(6.dp))
        Text("Download",color = Color.White)
    }
}

