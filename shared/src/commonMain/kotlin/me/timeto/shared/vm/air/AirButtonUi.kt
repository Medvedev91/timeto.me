package me.timeto.shared.vm.air

import me.timeto.shared.HomeButtonSort
import me.timeto.shared.vm.home.buttons.homeButtonsCellsCount

data class AirButtonUi(
    val data: AirActivityData,
    val sort: HomeButtonSort,
    val width: Float,
    val offsetX: Float,
    val offsetY: Float,
) {

    companion object {

        fun build(
            data: AirActivityData,
            sort: HomeButtonSort,
            fullWidth: Float,
            rowHeight: Float,
            spacing: Float,
        ): AirButtonUi {
            val cellWidth: Float =
                (fullWidth - ((homeButtonsCellsCount - 1) * spacing)) / homeButtonsCellsCount
            return AirButtonUi(
                data = data,
                sort = sort,
                width = (cellWidth * sort.size) + ((sort.size - 1) * spacing),
                offsetX = (sort.cellIdx * cellWidth) + (sort.cellIdx * spacing),
                offsetY = sort.rowIdx * rowHeight,
            )
        }
    }
}
