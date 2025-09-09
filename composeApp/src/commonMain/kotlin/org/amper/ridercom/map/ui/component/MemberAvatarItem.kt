package org.amper.ridercom.map.ui.component

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.SportsMotorsports
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import coil3.compose.rememberAsyncImagePainter
import org.amper.ridercom.map.domain.model.Member
import org.amper.ridercom.theme.spacing16dp
import org.amper.ridercom.theme.spacing24dp
import org.amper.ridercom.theme.spacing4dp
import org.amper.ridercom.theme.spacing60dp
import org.amper.ridercom.theme.spacing8dp
import org.jetbrains.compose.resources.painterResource
import ridercom.composeapp.generated.resources.Res
import ridercom.composeapp.generated.resources.man_avatar

@Composable
fun MemberAvatarItem(
    modifier: Modifier = Modifier,
    member: Member,
){
    var isSuccess by remember { mutableStateOf<Boolean>(false) }
    val painter = rememberAsyncImagePainter(
        model = member.profilePic,
        onSuccess = {
            val size = it.painter.intrinsicSize
            isSuccess = size.width > 1 && size.height > 1
        },
        onError = {
            it.result.throwable.printStackTrace()
            isSuccess = false
        }
    )
    val color = Color.hsv(
        hue = member.memberColorHue,
        saturation = 1F,
        value = 1F
    )

    Box(
        modifier = modifier
            .clip(RoundedCornerShape(spacing16dp))
            .background(
                MaterialTheme.colorScheme.surface.copy(
                    alpha = 0.5F
                )
            )
    ) {
        Image(
            modifier = Modifier
                .size(spacing60dp)
                .padding(spacing8dp)
                .clip(CircleShape),
            painter = if(isSuccess) {
                painter
            } else {
                painterResource(Res.drawable.man_avatar)
            },
            contentDescription = null,
            contentScale = ContentScale.Crop
        )
        Icon(
            modifier = Modifier
                .padding(spacing4dp)
                .size(spacing24dp)
                .align(Alignment.BottomEnd),
            imageVector = Icons.Filled.SportsMotorsports,
            contentDescription = null,
            tint = color
        )
    }

}