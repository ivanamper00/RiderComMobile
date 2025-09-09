package org.amper.ridercom.map.ui.component

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import coil3.Bitmap
import org.amper.ridercom.map.domain.Marker
import org.amper.ridercom.map.domain.model.LatLong
import org.amper.ridercom.map.domain.model.MemberMarker
import org.amper.ridercom.theme.spacing8dp

@Composable
fun BottomMemberLocator(
    modifier: Modifier = Modifier,
    members: List<MemberMarker>,
    onMemberClick: (Marker) -> Unit,
){
    LazyRow (
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(spacing8dp)
    ) {
        items(members){ item ->
            MemberAvatarItem(
                modifier = Modifier.clickable(
                    interactionSource = null,
                    indication = null,
                    onClick = {
                        onMemberClick(item)
                    },
                ),
                member = item.member,
            )
        }
    }
}