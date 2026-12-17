package com.stylesheet48.aivoicestudio

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AudioFile
import androidx.compose.material.icons.rounded.Folder
import androidx.compose.material.icons.rounded.GraphicEq
import androidx.compose.material.icons.rounded.LibraryMusic
import androidx.compose.material.icons.rounded.Menu
import androidx.compose.material.icons.rounded.Mic
import androidx.compose.material.icons.rounded.RecordVoiceOver
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material.icons.rounded.TextFields
import androidx.compose.material.icons.rounded.Tune
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.launch
import com.stylesheet48.aivoicestudio.ui.theme.AIVoiceStudioTheme

private data class StudioDestination(
    val title: String,
    val subtitle: String,
    val icon: ImageVector
)

private val destinations = listOf(
    StudioDestination("Dashboard", "Your voice production overview", Icons.Rounded.GraphicEq),
    StudioDestination("My Voices", "Manage your consented voice profiles", Icons.Rounded.RecordVoiceOver),
    StudioDestination("Instant Clone", "Create a voice profile from a sample", Icons.Rounded.Mic),
    StudioDestination("Custom Training", "Prepare and validate a custom voice model", Icons.Rounded.Tune),
    StudioDestination("AI Script Studio", "Prepare narration and dialogue scripts", Icons.Rounded.TextFields),
    StudioDestination("Audio Studio", "Arrange narration and audio projects", Icons.Rounded.AudioFile),
    StudioDestination("Projects", "Continue saved production projects", Icons.Rounded.Folder),
    StudioDestination("Model Library", "Review compatible local AI models", Icons.Rounded.LibraryMusic),
    StudioDestination("Settings", "Privacy, audio, models and appearance", Icons.Rounded.Settings)
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            AIVoiceStudioTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    VoiceStudioApp()
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun VoiceStudioApp() {
    var selectedTitle by remember { mutableStateOf("Dashboard") }
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()
    val selected = destinations.first { it.title == selectedTitle }

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            Column(
                modifier = Modifier
                    .fillMaxWidth(0.86f)
                    .verticalScroll(rememberScrollState())
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Text(
                    "AI Voice Studio",
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(vertical = 18.dp, horizontal = 12.dp)
                )
                destinations.forEach { destination ->
                    NavigationDrawerItem(
                        label = { Text(destination.title) },
                        selected = selectedTitle == destination.title,
                        icon = { Icon(destination.icon, contentDescription = null) },
                        onClick = {
                            selectedTitle = destination.title
                            scope.launch { drawerState.close() }
                        }
                    )
                }
                Text(
                    "Offline-first foundation · AI engines not connected",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(12.dp)
                )
            }
        }
    ) {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = {
                        Column {
                            Text(selected.title)
                            Text(
                                selected.subtitle,
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    },
                    navigationIcon = {
                        IconButton(onClick = { scope.launch { drawerState.open() } }) {
                            Icon(Icons.Rounded.Menu, contentDescription = "Open navigation")
                        }
                    }
                )
            }
        ) { padding ->
            DestinationScreen(
                destination = selected,
                modifier = Modifier.padding(padding)
            )
        }
    }
}

@Composable
private fun DestinationScreen(
    destination: StudioDestination,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        if (destination.title == "Dashboard") {
            Text(
                "Create with your voice",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold
            )
            InfoCard(
                "Instant Voice Clone",
                "Create a voice profile from a recording you own or have permission to use.",
                Icons.Rounded.RecordVoiceOver
            )
            InfoCard(
                "Custom Voice Training",
                "Prepare a dataset, train a voice model, and validate its quality.",
                Icons.Rounded.Mic
            )
            InfoCard(
                "Audio Studio",
                "Build projects with narration, emotion, music, effects, and subtitles.",
                Icons.Rounded.GraphicEq
            )
            InfoCard(
                "Local-first privacy",
                "Voice samples and profiles are intended to remain on this device unless you explicitly export them.",
                Icons.Rounded.Settings
            )
        } else {
            InfoCard(
                destination.title,
                destination.subtitle,
                destination.icon
            )
            Text(
                "This module is scaffolded in the app navigation. Its functional workflow will be implemented with validated local storage, model/runtime support, and device testing.",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            if (destination.title == "Settings") {
                listOf(
                    "Appearance & Themes",
                    "Voice & Audio",
                    "AI Engine",
                    "Emotion Intelligence",
                    "Language & Pronunciation",
                    "Recording",
                    "Audio Studio",
                    "Model & Storage",
                    "Privacy & Security",
                    "Device & Performance",
                    "Accessibility",
                    "About & Developer"
                ).forEach { setting ->
                    InfoCard(setting, "Settings category foundation", Icons.Rounded.Tune)
                }
            }
        }
        Spacer(Modifier.height(12.dp))
        Text(
            "Foundation build · Voice AI engines are not connected yet",
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Composable
private fun InfoCard(
    title: String,
    description: String,
    icon: ImageVector
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier.padding(18.dp),
            horizontalArrangement = Arrangement.spacedBy(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary
            )
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(
                    title,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold
                )
                Text(
                    description,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}
