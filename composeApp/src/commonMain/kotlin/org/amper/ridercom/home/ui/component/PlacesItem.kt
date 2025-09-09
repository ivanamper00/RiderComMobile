package org.amper.ridercom.home.ui.component

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import org.amper.ridercom.theme.RiderComTheme
import org.jetbrains.compose.ui.tooling.preview.Preview

@Preview
@Composable
private fun PlacesItemPreview(){
    RiderComTheme {
        PlacesItem()
    }
}

@Composable
fun PlacesItem(
    modifier: Modifier = Modifier,
//    place: Place
) {
//    place.apply {
//        val bodyTextStyle = MaterialTheme.typography.bodyMedium.copy(
//            color = MaterialTheme.colorScheme.onBackground
//        )
//
//        ElevatedCard (
//            modifier = modifier
//                .aspectRatio(3/4F),
//            elevation = CardDefaults.elevatedCardElevation(spacing8dp)
//        ) {
//            Column {
//                ImageLoader(
//                    modifier = Modifier
//                        .background(color = MaterialTheme.colorScheme.primary)
//                        .aspectRatio(4/3F),
//                    url = photos?.first()?.getImageUrl().orEmpty(),
//                )
//                Column(
//                    modifier = modifier
//                        .padding(horizontal = spacing16dp, vertical = spacing8dp),
//                    verticalArrangement = Arrangement.spacedBy(spacing8dp)
//                ) {
//                    Text(
//                        text = displayName?.text.orEmpty(),
//                        style = MaterialTheme.typography.bodyLarge.copy(
//                            color = MaterialTheme.colorScheme.onBackground
//                        )
//                    )
//                    Text(
//                        text = formattedAddress.orEmpty(),
//                        style = bodyTextStyle
//                    )
//                }
//            }
//        }
//    }
}