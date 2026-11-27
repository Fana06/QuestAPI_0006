package com.example.mydatasiswa.route

import com.example.mydatasiswa.R

object DestinasiDetail : DestinasiNavigasi {
    override val route = "item_details"
    override val titleRes = R.string.detail_siswa
    const val itemIdArg = "id"
    val routeWithArgs = "$route/{$itemIdArg}"
}
