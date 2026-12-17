package com.purvanchal.tentlighthouse

import android.content.Context
import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Ink = Color(0xFF182A3A)
private val Muted = Color(0xFF667582)
private val Gold = Color(0xFFE7B75B)
private val Canvas = Color(0xFFF6F4EF)
private val Green = Color(0xFF315D4A)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme(
                colorScheme = lightColorScheme(
                    primary = Green,
                    onPrimary = Color.White,
                    background = Canvas,
                    surface = Color.White,
                    onSurface = Ink,
                    onBackground = Ink,
                    outline = Color(0xFFD8D8D2),
                ),
            ) {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = Canvas,
                ) {
                    ServiceHome()
                }
            }
        }
    }
}

@Composable
private fun ServiceHome() {
    var selectedService by rememberSaveable { mutableStateOf("Tent & lighting") }
    var name by rememberSaveable { mutableStateOf("") }
    var phone by rememberSaveable { mutableStateOf("") }
    var eventDetails by rememberSaveable { mutableStateOf("") }
    var feedback by rememberSaveable { mutableStateOf("") }
    var feedbackIsError by rememberSaveable { mutableStateOf(false) }
    val context = LocalContext.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .safeDrawingPadding()
            .imePadding()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 20.dp, vertical = 18.dp),
    ) {
        BrandHeader()
        Spacer(Modifier.height(20.dp))
        HeroCard()
        Spacer(Modifier.height(26.dp))
        SectionHeading("Services", "Make your occasion shine")
        Spacer(Modifier.height(12.dp))

        listOf(
            ServiceOption(
                title = "Tent setup",
                description = "A welcoming covered space for your gathering.",
                mark = "01",
            ),
            ServiceOption(
                title = "Decorative lighting",
                description = "Warm lighting to bring your venue to life.",
                mark = "02",
            ),
            ServiceOption(
                title = "Tent & lighting",
                description = "Bring both together for one coordinated setup.",
                mark = "03",
            ),
        ).forEach { service ->
            ServiceCard(
                service = service,
                selected = selectedService == service.title,
                onClick = {
                    selectedService = service.title
                    feedback = ""
                    feedbackIsError = false
                },
            )
            Spacer(Modifier.height(10.dp))
        }

        Spacer(Modifier.height(16.dp))
        SectionHeading("Plan your event", "Tell us a little about what you need")
        Spacer(Modifier.height(12.dp))
        Card(
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
        ) {
            Column(
                modifier = Modifier.padding(18.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                OutlinedTextField(
                    value = name,
                    onValueChange = {
                        name = it
                        feedback = ""
                        feedbackIsError = false
                    },
                    label = { Text("Your name *") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(14.dp),
                )
                OutlinedTextField(
                    value = phone,
                    onValueChange = {
                        phone = it
                        feedback = ""
                        feedbackIsError = false
                    },
                    label = { Text("Your phone number (optional)") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(14.dp),
                )
                OutlinedTextField(
                    value = eventDetails,
                    onValueChange = {
                        eventDetails = it
                        feedback = ""
                        feedbackIsError = false
                    },
                    label = { Text("Event date, location, and details *") },
                    minLines = 3,
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(14.dp),
                )
                if (feedback.isNotBlank()) {
                    Text(
                        text = feedback,
                        color = if (feedbackIsError) Color(0xFF9A3D30) else Green,
                        style = MaterialTheme.typography.bodyMedium,
                    )
                }
                Button(
                    onClick = {
                        if (name.isBlank() || eventDetails.isBlank()) {
                            feedback = "Please add your name and event details."
                            feedbackIsError = true
                        } else {
                            val message = buildString {
                                appendLine("Hello, I'd like a quote from Purvanchal Tent & Light House.")
                                appendLine("Service: $selectedService")
                                appendLine("Name: ${name.trim()}")
                                if (phone.isNotBlank()) appendLine("Phone: ${phone.trim()}")
                                append("Event details: ${eventDetails.trim()}")
                            }
                            shareEnquiry(context, message)
                            feedback = "Choose an app to share your enquiry."
                            feedbackIsError = false
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(54.dp),
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Green),
                ) {
                    Text("Request a quote", fontWeight = FontWeight.SemiBold, fontSize = 16.sp)
                }
                Text(
                    text = "Your message stays with you until you choose where to send it.",
                    color = Muted,
                    style = MaterialTheme.typography.bodySmall,
                )
            }
        }

        Spacer(Modifier.height(22.dp))
        Text(
            text = "Purvanchal Tent & Light House",
            color = Ink,
            style = MaterialTheme.typography.titleSmall,
            fontWeight = FontWeight.SemiBold,
        )
        Text(
            text = "Thoughtful setups for memorable gatherings.",
            color = Muted,
            style = MaterialTheme.typography.bodySmall,
            modifier = Modifier.padding(top = 4.dp, bottom = 16.dp),
        )
    }
}

@Composable
private fun BrandHeader() {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(11.dp),
    ) {
        Text(
            text = "P",
            color = Ink,
            fontWeight = FontWeight.Bold,
            fontSize = 24.sp,
            modifier = Modifier
                .size(46.dp)
                .clip(CircleShape)
                .background(Gold)
                .padding(top = 8.dp, start = 16.dp),
        )
        Column {
            Text(
                text = "PURVANCHAL",
                color = Ink,
                fontSize = 15.sp,
                fontWeight = FontWeight.ExtraBold,
                letterSpacing = 1.4.sp,
            )
            Text(
                text = "TENT & LIGHT HOUSE",
                color = Muted,
                fontSize = 10.sp,
                fontWeight = FontWeight.SemiBold,
                letterSpacing = 1.7.sp,
            )
        }
    }
}

@Composable
private fun HeroCard() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(28.dp))
            .background(
                Brush.linearGradient(
                    colors = listOf(Color(0xFF1F3C4B), Color(0xFF315D4A)),
                ),
            )
            .padding(24.dp),
    ) {
        Text(
            text = "CELEBRATE TOGETHER",
            color = Gold,
            fontSize = 11.sp,
            fontWeight = FontWeight.Bold,
            letterSpacing = 1.8.sp,
        )
        Spacer(Modifier.height(13.dp))
        Text(
            text = "Make every gathering feel special.",
            color = Color.White,
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
            lineHeight = 34.sp,
        )
        Spacer(Modifier.height(10.dp))
        Text(
            text = "Explore tent and lighting options, then tell us about your event.",
            color = Color(0xFFE1E9E4),
            style = MaterialTheme.typography.bodyMedium,
            lineHeight = 22.sp,
        )
        Spacer(Modifier.height(20.dp))
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text("✦", color = Gold, fontSize = 19.sp)
            Text(
                text = "  Thoughtful details. A warm welcome.",
                color = Color.White,
                style = MaterialTheme.typography.labelLarge,
                fontWeight = FontWeight.Medium,
            )
        }
    }
}

@Composable
private fun SectionHeading(title: String, subtitle: String) {
    Column {
        Text(
            text = title,
            color = Ink,
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold,
        )
        Text(
            text = subtitle,
            color = Muted,
            style = MaterialTheme.typography.bodyMedium,
            modifier = Modifier.padding(top = 3.dp),
        )
    }
}

private data class ServiceOption(
    val title: String,
    val description: String,
    val mark: String,
)

@Composable
private fun ServiceCard(
    service: ServiceOption,
    selected: Boolean,
    onClick: () -> Unit,
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .selectable(
                selected = selected,
                onClick = onClick,
                role = Role.RadioButton,
            ),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (selected) Color(0xFFE9EFE9) else Color.White,
        ),
        border = if (selected) androidx.compose.foundation.BorderStroke(1.dp, Green) else null,
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(14.dp),
        ) {
            Text(
                text = service.mark,
                color = Green,
                fontSize = 13.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier
                    .size(42.dp)
                    .clip(CircleShape)
                    .background(if (selected) Color.White else Canvas)
                    .padding(top = 13.dp, start = 11.dp),
            )
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = service.title,
                    color = Ink,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold,
                )
                Text(
                    text = service.description,
                    color = Muted,
                    style = MaterialTheme.typography.bodySmall,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.padding(top = 3.dp),
                )
            }
            if (selected) {
                Text("✓", color = Green, fontWeight = FontWeight.Bold, fontSize = 18.sp)
            }
        }
    }
}

private fun shareEnquiry(context: Context, message: String) {
    val sendIntent = Intent(Intent.ACTION_SEND).apply {
        type = "text/plain"
        putExtra(Intent.EXTRA_SUBJECT, "Quote request - Purvanchal Tent & Light House")
        putExtra(Intent.EXTRA_TEXT, message)
    }
    context.startActivity(
        Intent.createChooser(sendIntent, "Send your quote request"),
    )
}
