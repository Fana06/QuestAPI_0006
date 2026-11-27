package com.example.mydatasiswa.route

import com.example.mydatasiswa.R

object DestinasiEdit : DestinasiNavigasi {
    override val route = "item_edit"
    override val titleRes = R.string.edit_siswa
    const val itemIdArg = "id"
    val routeWithArgs = "$route/{$itemIdArg}"
}
