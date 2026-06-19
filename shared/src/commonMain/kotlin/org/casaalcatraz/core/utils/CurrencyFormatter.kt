package org.casaalcatraz.core.utils

fun Double.toCurrencyFormat(): String {
    val longPart = this.toLong()
    val decimalPart = ((this - longPart) * 100).toLong()
    val absoluteDecimal = if (decimalPart < 0) -decimalPart else decimalPart

    // Formatea la parte entera añadiendo comas de forma manual y limpia
    val regex = "(\\d)(?=(\\d{3})+(?!\\d))".toRegex()
    val formattedLong = longPart.toString().replace(regex, "$1,")

    // Asegura que el decimal siempre tenga 2 dígitos (ej. .05 o .50)
    val formattedDecimal = absoluteDecimal.toString().padStart(2, '0')

    return "$$formattedLong.$formattedDecimal"
}