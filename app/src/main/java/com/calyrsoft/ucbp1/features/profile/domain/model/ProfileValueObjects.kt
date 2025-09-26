package com.calyrsoft.ucbp1.features.profile.domain.model

@JvmInline
value class ProfileName(val value: String) {
    init {
        require(value.isNotBlank()) { "El nombre no puede estar vacío." }
    }
}

@JvmInline
value class ProfileEmail(val value: String) {
    init {
        require(value.isNotBlank() && value.contains("@")) { "El formato del email es inválido." }
    }
}

@JvmInline
value class ProfileCellphone(val value: String) {
    init {
        require(value.isNotBlank()) { "El celular no puede estar vacío." }
    }
}

@JvmInline
value class ProfileUrl(val value: String) {
    init {
        require(value.startsWith("https://") || value.startsWith("http://")) { "La URL debe ser válida." }
    }
}

@JvmInline
value class ProfileSummary(val value: String) {
    init {
        require(value.length <= 200) { "El resumen no puede exceder los 200 caracteres." }
    }
}
