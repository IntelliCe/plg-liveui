package com.csquared.plgliveui.ui.controller

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ButtonGroupDefaults
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.ToggleButton
import androidx.compose.material3.ToggleButtonDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.role
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun RowScope.MainButton(
    title: String,
    icon: ImageVector,
    direction: LayoutDirection = LayoutDirection.Ltr,
    onClick: () -> Unit
) {
    val size = ButtonDefaults.MediumContainerHeight
    CompositionLocalProvider(LocalLayoutDirection provides direction) {
        Button(
            onClick = onClick,
            modifier = Modifier
                .heightIn(size)
                .weight(1f),
            shapes = ButtonDefaults.shapesFor(size)
        ) {
            Text(
                title,
                modifier = Modifier.weight(1f),
                style = ButtonDefaults.textStyleFor(size),
                textAlign = TextAlign.Center
            )
            Spacer(Modifier.size(ButtonDefaults.iconSpacingFor(size)))
            Icon(
                imageVector = icon,
                contentDescription = null,
                modifier = Modifier.size(ButtonDefaults.iconSizeFor(size))
            )
        }
    }
}

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun RowScope.NormalButton(
    title: String,
    icon: ImageVector,
    onClick: () -> Unit
) {
    val size = ButtonDefaults.MinHeight
    Button(
        onClick = onClick,
        modifier = Modifier
            .heightIn(size)
            .weight(1f),
        shapes = ButtonDefaults.shapesFor(size)
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            modifier = Modifier.size(ButtonDefaults.iconSizeFor(size))
        )
        Spacer(Modifier.size(ButtonDefaults.iconSpacingFor(size)))
        Text(
            title,
            modifier = Modifier.weight(1f),
            style = ButtonDefaults.textStyleFor(size),
            textAlign = TextAlign.Center
        )
    }
}

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun SmallIconButton(
    icon: ImageVector,
    onClick: () -> Unit
) {
    Button(
        onClick = onClick,
        modifier = Modifier.size(ButtonDefaults.MinHeight),
        contentPadding = PaddingValues(0.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = MaterialTheme.colorScheme.tertiaryContainer,
            contentColor = MaterialTheme.colorScheme.onTertiaryContainer
        ),
        shapes = ButtonDefaults.shapes()
    ) {
        Icon(icon, null)
    }
}

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun MainIconButton(
    icon: ImageVector,
    onClick: () -> Unit
) {
    Button(
        onClick = onClick,
        modifier = Modifier.size(ButtonDefaults.MediumContainerHeight),
        contentPadding = PaddingValues(0.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = MaterialTheme.colorScheme.tertiaryContainer,
            contentColor = MaterialTheme.colorScheme.onTertiaryContainer
        ),
        shapes = ButtonDefaults.shapes()
    ) {
        Icon(icon, null)
    }
}

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun RowScope.NormalToggleButton(
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
    index: Pair<Int, Int>,
    content: @Composable () -> Unit
) {
    ToggleButton(
        checked = checked,
        onCheckedChange = onCheckedChange,
        colors = ToggleButtonDefaults.toggleButtonColors(
            containerColor = MaterialTheme.colorScheme.primaryFixedDim
        ),
        shapes = when (index.first) {
            0 -> ButtonGroupDefaults.connectedLeadingButtonShapes()
            index.second - 1 -> ButtonGroupDefaults.connectedTrailingButtonShapes()
            else -> ButtonGroupDefaults.connectedMiddleButtonShapes()
        },
        modifier = Modifier
            .weight(1f)
            .semantics { role = Role.RadioButton },
        contentPadding = PaddingValues(horizontal = 0.dp)
    ) {
        content()
    }
}

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun NormalWrappedToggleButton(
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
    index: Pair<Int, Int>,
    content: @Composable () -> Unit
) {
    ToggleButton(
        checked = checked,
        onCheckedChange = onCheckedChange,
        colors = ToggleButtonDefaults.toggleButtonColors(
            containerColor = MaterialTheme.colorScheme.primaryFixedDim
        ),
        shapes = when (index.first) {
            0 -> ButtonGroupDefaults.connectedLeadingButtonShapes()
            index.second - 1 -> ButtonGroupDefaults.connectedTrailingButtonShapes()
            else -> ButtonGroupDefaults.connectedMiddleButtonShapes()
        },
        modifier = Modifier.semantics { role = Role.RadioButton }
    ) {
        content()
    }
}