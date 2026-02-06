package com.murattarslan.feature.login.presentation.view

import android.content.res.Configuration
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.requiredWidthIn
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.Wallpapers
import androidx.compose.ui.unit.dp
import com.murattarslan.core.ui.BaseTheme
import com.murattarslan.feature.login.R


@Composable
fun FooterContent(modifier: Modifier = Modifier, onNavigate: (String) -> Unit = {}) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier.fillMaxWidth()
    )
    {
        Text(
            text = stringResource(R.string.legal_requirement_description),
            style = MaterialTheme.typography.bodySmall,
            textAlign = TextAlign.Center,
            color = Color.Gray,
            modifier = Modifier.padding(bottom = 8.dp)
        )
        Row(
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = stringResource(R.string.privacy_policy),
                color = MaterialTheme.colorScheme.primary,
                style = MaterialTheme.typography.bodySmall,
                modifier = Modifier.clickable(onClick = {
                    onNavigate("pdf_screen/privacy-policy")
                })
            )
            Text(
                text = " • ",
                color = Color.Gray,
                style = MaterialTheme.typography.bodySmall
            )
            Text(
                text = stringResource(R.string.user_agreement),
                color = MaterialTheme.colorScheme.primary,
                style = MaterialTheme.typography.bodySmall,
                modifier = Modifier.clickable(onClick = {
                    onNavigate("pdf_screen/user-agreement")
                })
            )
        }
    }
}

// Preview için temayı sağlıyoruz
@Preview(
    showBackground = true, showSystemUi = false, name = "Login Screen",
    wallpaper = Wallpapers.YELLOW_DOMINATED_EXAMPLE,
    uiMode = Configuration.UI_MODE_TYPE_NORMAL
)
@Composable
fun PreviewFooterContent() {
    BaseTheme {
        FooterContent()
    }
}