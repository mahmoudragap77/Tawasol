package com.nawa.tawasol.components


import androidx.annotation.DrawableRes
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.nawa.tawasol.R
import com.nawa.tawasol.ui.theme.TawasolTheme

@Composable
fun LoadingView(modifier: Modifier = Modifier) {
    Box(modifier = modifier, contentAlignment = Alignment.Center) {
        CircularProgressIndicator()
    }
}

@Composable
fun EmptyView(
    message: String,
    modifier: Modifier = Modifier,
    @DrawableRes icon: Int = R.drawable.info,
) {
    StateMessage(message = message, icon = icon, modifier = modifier)
}

@Composable
fun ErrorView(
    message: String,
    onRetryClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    StateMessage(
        message = message,
        icon = R.drawable.info,
        modifier = modifier,
        actionText = stringResource(R.string.retry),
        onActionClick = onRetryClick,
    )
}

@Composable
private fun StateMessage(
    message: String,
    @DrawableRes icon: Int,
    modifier: Modifier = Modifier,
    actionText: String? = null,
    onActionClick: (() -> Unit)? = null,
) {
    Box(modifier = modifier.padding(32.dp), contentAlignment = Alignment.Center) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Icon(
                painter = painterResource(icon),
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.size(40.dp),
            )
            Text(
                text = message,
                style = MaterialTheme.typography.bodyLarge,
                textAlign = TextAlign.Center,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            if (actionText != null && onActionClick != null) {
                Button(onClick = onActionClick) { Text(actionText) }
            }
        }
    }
}

@Preview(showBackground = true, locale = "ar")
@Composable
private fun ErrorViewPreview() = TawasolTheme {
    ErrorView(message = stringResource(R.string.error_generic), onRetryClick = {})
}

@Preview(showBackground = true, locale = "ar")
@Composable
private fun EmptyViewPreview() = TawasolTheme {
    EmptyView(message = stringResource(R.string.no_donations_yet))
}