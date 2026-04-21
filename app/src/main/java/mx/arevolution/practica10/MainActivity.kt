package mx.arevolution.practica10

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.google.firebase.database.FirebaseDatabase
import mx.arevolution.practica10.ui.theme.Practica10Theme

class MainActivity : ComponentActivity() {

    private val database = FirebaseDatabase.getInstance().getReference("Users")

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Practica10Theme {
                UserForm()
            }
        }
    }

    @Composable
    fun UserForm() {
        var firstName by remember { mutableStateOf("") }
        var lastName  by remember { mutableStateOf("") }
        var age       by remember { mutableStateOf("") }

        UserFormContent(
            firstName = firstName,
            onFirstNameChange = { firstName = it },
            lastName = lastName,
            onLastNameChange = { lastName = it },
            age = age,
            onAgeChange = { age = it },
            onSaveClick = {
                if (firstName.isNotEmpty() && lastName.isNotEmpty() && age.isNotEmpty()) {

                    val userId = database.push().key!!
                    val user   = User(firstName, lastName, age)

                    database.child(userId).setValue(user)
                        .addOnSuccessListener {
                            Toast.makeText(
                                this@MainActivity,
                                "Usuario guardado",
                                Toast.LENGTH_SHORT
                            ).show()
                            firstName = ""
                            lastName  = ""
                            age       = ""
                        }
                        .addOnFailureListener {
                            Toast.makeText(
                                this@MainActivity,
                                "Error al guardar",
                                Toast.LENGTH_SHORT
                            ).show()
                        }

                } else {
                    Toast.makeText(
                        this@MainActivity,
                        "Completa todos los campos",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }
        )
    }
}

@Composable
fun UserFormContent(
    firstName: String,
    onFirstNameChange: (String) -> Unit,
    lastName: String,
    onLastNameChange: (String) -> Unit,
    age: String,
    onAgeChange: (String) -> Unit,
    onSaveClick: () -> Unit
) {
    Surface(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .padding(20.dp)
                .fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Text(
                text  = "Datos del Usuario",
                style = MaterialTheme.typography.headlineMedium
            )

            Spacer(modifier = Modifier.height(20.dp))

            OutlinedTextField(
                value         = firstName,
                onValueChange = onFirstNameChange,
                label         = { Text("First Name") },
                modifier      = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(10.dp))

            OutlinedTextField(
                value         = lastName,
                onValueChange = onLastNameChange,
                label         = { Text("Last Name") },
                modifier      = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(10.dp))

            OutlinedTextField(
                value           = age,
                onValueChange   = onAgeChange,
                label           = { Text("Age") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier        = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(20.dp))

            Button(
                onClick = onSaveClick,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Guardar")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun UserFormPreview() {
    Practica10Theme {
        UserFormContent(
            firstName = "Dana",
            onFirstNameChange = {},
            lastName = "Chavez",
            onLastNameChange = {},
            age = "21",
            onAgeChange = {},
            onSaveClick = {}
        )
    }
}
