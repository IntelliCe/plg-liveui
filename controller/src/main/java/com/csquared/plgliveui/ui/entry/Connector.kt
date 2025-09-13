package com.csquared.plgliveui.ui.entry

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.PhonelinkOff
import androidx.compose.material.icons.rounded.RssFeed
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun Connector(contentPadding: PaddingValues, onConnect: () -> Unit) {
    Column(
        Modifier
            .fillMaxSize()
            .padding(contentPadding),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Icon(
            imageVector = Icons.Rounded.PhonelinkOff,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.onPrimaryContainer,
            modifier = Modifier
                .size(120.dp)
                .background(MaterialTheme.colorScheme.primaryContainer, CircleShape)
                .padding(30.dp)
        )
        Spacer(Modifier.height(16.dp))
        Text("未连接到 LiveUI Server", style = MaterialTheme.typography.titleLarge)
        Text("和服务器连接到同一局域网下，然后开始连接")
        Spacer(Modifier.height(24.dp))
        val size = ButtonDefaults.MediumContainerHeight
        Button(onClick = onConnect, modifier = Modifier.heightIn(size)) {
            Icon(Icons.Rounded.RssFeed, null, Modifier.size(ButtonDefaults.iconSizeFor(size)))
            Spacer(Modifier.size(ButtonDefaults.iconSpacingFor(size)))
            Text("连接", style = ButtonDefaults.textStyleFor(size))
        }
    }
}