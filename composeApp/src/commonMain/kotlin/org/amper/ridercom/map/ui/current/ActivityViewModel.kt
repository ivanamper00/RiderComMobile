package org.amper.ridercom.map.ui.current

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import org.amper.ridercom.map.domain.model.Checkpoint
import org.amper.ridercom.map.domain.model.LatLong
import org.amper.ridercom.map.domain.model.MarkerType
import org.amper.ridercom.map.domain.model.Member
import org.amper.ridercom.map.domain.model.MemberMarker

class ActivityViewModel(): ViewModel() {

    private val _mapState = MutableStateFlow(ActivityState())
    val mapState = _mapState
        .onStart {
            setData()
        }.stateIn(
            viewModelScope,
            SharingStarted.WhileSubscribed(5000L),
            _mapState.value
        )

    fun onAction(action: ActivityAction){

    }
    fun setData() {
        val list = listOf(
            MemberMarker(
                member = Member(
                    memberId = "1",
                    memberName = "Juan",
                    memberColorHue = 240F,
                    profilePic = ""
                ),
                location = LatLong(
                    15.546012, 121.081486
                ),
            ),
            MemberMarker(
                member = Member(
                    memberId = "2",
                    memberName = "James",
                    memberColorHue = 200F,
                    profilePic = "https://avatars.githubusercontent.com/u/57562156?v=4"
                ),
                location = LatLong(
                    15.546022, 121.087486
                ),
            ), Checkpoint(
                name = "Palayan",
                description = "Origin",
                location = LatLong(15.5385856,121.0875904),
                markerType = MarkerType.ORIGIN
            ), Checkpoint(
                name = "Cabanatuan",
                description = "Destination",
                location = LatLong(15.4936213,120.9743732),
                markerType = MarkerType.DESTINATION
            ), Checkpoint(
                name = "Bedanas Farm",
                description = "Stop",
                location = LatLong(15.5293223,121.0618162),
                markerType = MarkerType.CHECKPOINT
            )
        )
    }

    fun updateAll() {
        _mapState.update {
            it.copy(
                members = it.members.map { i ->
                    i.copy(
                        member = i.member,
                        location = i.location.copy(
                            i.location.latitude + 0.001,
                            i.location.longitude + 0.001,
                        )
                    )
                }
            )
        }
    }
}