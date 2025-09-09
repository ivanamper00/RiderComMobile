package org.amper.ridercom.profile.ui.tab.about

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.MyLocation
import androidx.compose.material.icons.filled.TwoWheeler
import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.RectangleShape
import org.amper.ridercom.core.ui.CustomTextField
import org.amper.ridercom.core.ui.InputTextData
import org.amper.ridercom.profile.domain.model.Profile
import org.amper.ridercom.theme.RiderComTheme
import org.amper.ridercom.theme.spacing8dp
import org.jetbrains.compose.resources.stringResource
import org.jetbrains.compose.ui.tooling.preview.Preview
import ridercom.composeapp.generated.resources.Res
import ridercom.composeapp.generated.resources.address_label
import ridercom.composeapp.generated.resources.contact_number_label
import ridercom.composeapp.generated.resources.first_name_label
import ridercom.composeapp.generated.resources.last_name_label
import ridercom.composeapp.generated.resources.total_distance_label

@Preview
@Composable
private fun AboutViewPreview() {
    RiderComTheme {
        AboutView(
            profile = Profile (
                firstName = "Ivan Rey Amper",
                address = "Palayan City",
                username = "@ivanMoto",
            )
        )
    }
}

@Composable
fun AboutView(
    modifier: Modifier = Modifier,
    profile: Profile,
    isEditable: Boolean = false,
) {
    LazyColumn (
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(spacing8dp),
        contentPadding = PaddingValues(vertical = spacing8dp)
    ) {

        profile.firstName?.let {
            item {
                CustomTextField(
                    data = InputTextData(
                        value = it,
                        isEnabled = isEditable,
                        label = stringResource(Res.string.first_name_label),
                        leadingIcon = Icons.Filled.AccountCircle,
                        isSingleLine = true,
                    ),
                    shape = RectangleShape,
                    textStyle = LocalTextStyle.current.copy(
                        color = MaterialTheme.colorScheme.onBackground
                    )
                )
            }
        }

        profile.lastName?.let {
            item {
                CustomTextField(
                    data = InputTextData(
                        value = it,
                        isEnabled = isEditable,
                        label = stringResource(Res.string.last_name_label),
                        leadingIcon = Icons.Filled.AccountCircle,
                        isSingleLine = true,
                    ),
                    shape = RectangleShape,
                    textStyle = LocalTextStyle.current.copy(
                        color = MaterialTheme.colorScheme.onBackground
                    )
                )
            }
        }

        profile.address?.let {
            item {
                CustomTextField(
                    data = InputTextData(
                        value = it,
                        isEnabled = isEditable,
                        label = stringResource(Res.string.address_label),
                        leadingIcon = Icons.Filled.MyLocation,
                        isSingleLine = true
                    ),
                    shape = RectangleShape,
                    textStyle = LocalTextStyle.current.copy(
                        color = MaterialTheme.colorScheme.onBackground
                    )
                )
            }
        }

        profile.contactNumber?.let {
            item {
                CustomTextField(
                    data = InputTextData(
                        value = it,
                        isEnabled = isEditable,
                        label = stringResource(Res.string.contact_number_label),
                        leadingIcon = Icons.Filled.Call,
                        isSingleLine = true
                    ),
                    shape = RectangleShape,
                    textStyle = LocalTextStyle.current.copy(
                        color = MaterialTheme.colorScheme.onBackground
                    )
                )
            }
        }

        profile.distance.let {
            item {
                CustomTextField(
                    data = InputTextData(
                        value = it.total.toString(),
                        isEnabled = isEditable,
                        label = stringResource(Res.string.total_distance_label),
                        leadingIcon = Icons.Filled.TwoWheeler,
                        isSingleLine = true
                    ),
                    shape = RectangleShape,
                    textStyle = LocalTextStyle.current.copy(
                        color = MaterialTheme.colorScheme.onBackground
                    )
                )
            }
        }
    }
}