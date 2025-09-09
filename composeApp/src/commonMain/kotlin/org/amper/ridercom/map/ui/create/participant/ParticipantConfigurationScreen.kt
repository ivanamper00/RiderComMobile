package org.amper.ridercom.map.ui.create.participant

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Groups2
import androidx.compose.material.icons.filled.PersonAdd
import androidx.compose.material.icons.filled.PersonSearch
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import org.amper.ridercom.auth.domain.model.UserDetail
import org.amper.ridercom.core.ui.CardInputText
import org.amper.ridercom.core.ui.DefaultSpacer
import org.amper.ridercom.core.ui.InputTextData
import org.amper.ridercom.imageSample
import org.amper.ridercom.map.domain.model.InvitationType
import org.amper.ridercom.map.ui.component.EventSearchBar
import org.amper.ridercom.map.ui.component.ParticipantItem
import org.amper.ridercom.map.ui.component.SummaryTitleItem
import org.amper.ridercom.map.ui.create.CreateActivityAction
import org.amper.ridercom.theme.RiderComTheme
import org.amper.ridercom.theme.spacing16dp
import org.amper.ridercom.theme.spacing1dp
import org.amper.ridercom.theme.spacing8dp
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
@Preview
private fun ParticipantConfigurationScreenPreview(){
    RiderComTheme {
        ParticipantConfigurationScreen(
            state = ParticipantConfigurationState(
                searchResult = (0..10).map {
                    UserDetail(
                        profilePic = imageSample,
                        username = "sampl"
                    )
                },
                participants = (0..10).map {
                    UserDetail(
                        profilePic = imageSample,
                        username = "sampl"
                    )
                }
            )
        )
    }
}

@Composable
fun ParticipantConfigurationScreen(
    modifier: Modifier = Modifier,
    state: ParticipantConfigurationState,
    onAction: (CreateActivityAction) -> Unit = {}
) {
    var maxParticipant by remember { mutableStateOf("") }
    var inviteType by remember { mutableStateOf("") }
    var dropDownVisible by remember { mutableStateOf(false) }
    Column(
        modifier = modifier.fillMaxSize()
    ) {
        EventSearchBar(
            modifier = Modifier.fillMaxWidth(),
            searchIcon = Icons.Default.PersonSearch,
            onSearch = {
                onAction(CreateActivityAction.OnSearchParticipant(it))
            },
            content = {
                state.searchResult.forEach { _ ->
                    ParticipantItem(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(spacing16dp),
                        hasTrailingIcon = false,
                    )
                }
            },
            placeHolder = "Search participant"
        )
        Column(
            modifier = Modifier.fillMaxWidth()
                .padding(horizontal = spacing16dp)
                .padding(top = spacing16dp)
        ) {
            SummaryTitleItem(
                text = "Configuration",
                isEditVisible = false,
            )
            CardInputText(
                modifier = Modifier.fillMaxWidth(),
                data = InputTextData(
                    value = maxParticipant,
                    onChange = {
                        maxParticipant = it
                    },
                    label = "Max Participants",
                    leadingIcon = Icons.Filled.Groups2,
                    keyboardType = KeyboardType.Number
                )
            )
            DefaultSpacer(height = spacing16dp)
            Column {
                CardInputText(
                    modifier = Modifier.fillMaxWidth()
                        .clickable {
                            dropDownVisible = true
                        },
                    data = InputTextData(
                        value = inviteType,
                        onChange = {
                            inviteType = it
                        },
                        label = "Invite Type",
                        leadingIcon = Icons.Filled.PersonAdd,
                        isEnabled = false,
                    )
                )
                DropdownMenu(
                    modifier = Modifier
                        .fillMaxWidth(0.8F),
                    expanded = dropDownVisible,
                    onDismissRequest = {
                        dropDownVisible = false
                    },
                    content = {
                        InvitationType.entries.forEach {
                            Text(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(spacing8dp)
                                    .clickable{
                                    inviteType = it.tag
                                    dropDownVisible = false
                                },
                                text = it.tag,
                                style = MaterialTheme.typography.bodyLarge.copy(
                                    color = MaterialTheme.colorScheme.onBackground
                                ),
                                textAlign = TextAlign.Center
                            )
                            HorizontalDivider(
                                thickness = spacing1dp
                            )
                        }
                    }
                )
            }
            DefaultSpacer(height = spacing16dp)
            SummaryTitleItem(
                text = "Participants",
                isEditVisible = false,
            )
            LazyColumn(
                modifier = Modifier.weight(1F),
                contentPadding = PaddingValues(horizontal = spacing16dp)
            ) {
                items(state.participants) {
                    ParticipantItem(
                        modifier = Modifier.fillMaxWidth(),
                        hasTrailingIcon = true,
                        onTrailingIconClick = {
                            onAction(CreateActivityAction.OnRemoveParticipant(it))
                        }
                    )
                }
            }
        }
    }
}