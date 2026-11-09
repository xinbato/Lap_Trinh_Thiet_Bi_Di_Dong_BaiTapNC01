package com.example.baitap01

import android.Manifest
import android.content.Context
import android.content.pm.PackageManager
import android.content.res.Configuration
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import com.example.baitap01.ui.theme.BaiTap01Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            BaiTap01Theme {
                PermissionOnboardingScreen()
            }
        }
    }
}

private fun Context.hasPermission(permission: String): Boolean {
    return ContextCompat.checkSelfPermission(
        this,
        permission
    ) == PackageManager.PERMISSION_GRANTED
}

@Composable
fun PermissionOnboardingScreen(modifier: Modifier = Modifier) {
    val context = LocalContext.current

    val steps = remember {
        buildList {
            add(
                PermissionStep(
                    permission = Manifest.permission.ACCESS_FINE_LOCATION,
                    titleRes = R.string.location_title,
                    descRes = R.string.location_desc,
                    iconRes = R.drawable.ic_location,
                    actionBtnRes = R.string.location_action
                )
            )
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                add(
                    PermissionStep(
                        permission = Manifest.permission.POST_NOTIFICATIONS,
                        titleRes = R.string.notification_title,
                        descRes = R.string.notification_desc,
                        iconRes = R.drawable.ic_notification,
                        actionBtnRes = R.string.notification_action
                    )
                )
            }
            add(
                PermissionStep(
                    permission = Manifest.permission.CAMERA,
                    titleRes = R.string.camera_title,
                    descRes = R.string.camera_desc,
                    iconRes = R.drawable.ic_camera,
                    actionBtnRes = R.string.camera_action
                )
            )
        }
    }

    var currentStepIndex by rememberSaveable { mutableIntStateOf(0) }
    val currentStep = steps.getOrNull(currentStepIndex)

    LaunchedEffect(currentStepIndex) {
        val step = steps.getOrNull(currentStepIndex)
        if (step != null && context.hasPermission(step.permission)) {
            currentStepIndex++
        }
    }

    val permissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { _ ->
        currentStepIndex++
    }

    Box(modifier = modifier.fillMaxSize()) {
        MainBackgroundContent()

        currentStep?.let { step ->
            PermissionDialog(
                step = step,
                onAllow = { permissionLauncher.launch(step.permission) },
                onSkip = { currentStepIndex++ }
            )
        }
    }
}

@Composable
fun MainBackgroundContent(modifier: Modifier = Modifier) {
    Scaffold(modifier = modifier.fillMaxSize()) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(24.dp),
            verticalArrangement = Arrangement.Bottom
        ) {


            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Button(
                    onClick = {},
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFC84B31)),
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                ) {
                    Text(text = stringResource(id = R.string.login), color = Color.White)
                }

                Spacer(modifier = Modifier.height(12.dp))

                OutlinedButton(
                    onClick = {},
                    border = BorderStroke(2.dp, Color(0xFFC84B31)),
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                ) {
                    Text(
                        text = stringResource(id = R.string.continue_without_account),
                        color = Color(0xFFC84B31)
                    )
                }
            }
        }
    }
}



@Preview(name = "Main Light Mode", showBackground = true)
@Preview(name = "Main Dark Mode", uiMode = Configuration.UI_MODE_NIGHT_YES, showBackground = true)
@Composable
fun MainBackgroundContentPreview() {
    BaiTap01Theme {
        MainBackgroundContent()
    }
}
