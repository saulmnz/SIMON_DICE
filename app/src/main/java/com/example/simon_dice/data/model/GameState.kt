package com.example.simon_dice.data.model

enum class GameState {
    IDLE,
    JUGANDO,
    MOSTRANDO_SECUENCIA,
    ESPERANDO_ENTRADA,
    VERIFICANDO_ENTRADA,
    RONDA_SUPERADA,
    PERDISTE
}

enum class SimonColor(val id: Int) {
    ROJO(0), VERDE(1), AZUL(2), AMARILLO(3)
}