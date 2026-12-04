package com.dimas.laporkampus.ui.profile

data class ProfileUiState(
    val nama: String = "Dimas Zhafran Adiwiyoto",
    val nim: String = "124140029",
    val bio: String = "Mahasiswa Teknik Informatika ITERA",
    val sedangEdit: Boolean = false,
    val drafNama: String = "",
    val drafBio: String = "",
    val modeGelap: Boolean = false,
) {
    val bisaSimpan: Boolean
        get() = sedangEdit && drafNama.isNotBlank()
}
