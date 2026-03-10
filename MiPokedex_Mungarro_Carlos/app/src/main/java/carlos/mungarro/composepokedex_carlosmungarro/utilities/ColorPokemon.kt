package carlos.mungarro.composepokedex_carlosmungarro.utilities

import androidx.compose.ui.graphics.Color
import carlos.mungarro.composepokedex_carlosmungarro.domain.Pokemon
import carlos.mungarro.composepokedex_carlosmungarro.ui.theme.Bug
import carlos.mungarro.composepokedex_carlosmungarro.ui.theme.DarkGray
import carlos.mungarro.composepokedex_carlosmungarro.ui.theme.Dragon
import carlos.mungarro.composepokedex_carlosmungarro.ui.theme.Electric
import carlos.mungarro.composepokedex_carlosmungarro.ui.theme.Fairy
import carlos.mungarro.composepokedex_carlosmungarro.ui.theme.Fight
import carlos.mungarro.composepokedex_carlosmungarro.ui.theme.Fire
import carlos.mungarro.composepokedex_carlosmungarro.ui.theme.Flying
import carlos.mungarro.composepokedex_carlosmungarro.ui.theme.Ghost
import carlos.mungarro.composepokedex_carlosmungarro.ui.theme.Grass
import carlos.mungarro.composepokedex_carlosmungarro.ui.theme.Ground
import carlos.mungarro.composepokedex_carlosmungarro.ui.theme.Normal
import carlos.mungarro.composepokedex_carlosmungarro.ui.theme.OffWhite
import carlos.mungarro.composepokedex_carlosmungarro.ui.theme.Poison
import carlos.mungarro.composepokedex_carlosmungarro.ui.theme.Psych
import carlos.mungarro.composepokedex_carlosmungarro.ui.theme.Rock
import carlos.mungarro.composepokedex_carlosmungarro.ui.theme.Water

fun getColorType(pokemon: Pokemon): Pair<Color, Color> {

    val type = pokemon.type.split("/")[0]

    var color: Color = Normal
    var dark = true
    when(type){

        "normal" -> color = Normal

        "electric" -> {
            color = Electric
            dark = false
        }

        "water" -> color = Water

        "fire" -> color = Fire

        "fairy" -> {
            color = Fairy
            dark = false
        }

        "grass" -> color = Grass

        "ghost" -> color = Ghost

        "bug" -> color = Bug

        "poison" -> color = Poison

        "ground" -> color = Ground

        "rock" -> color = Rock

        "flying" -> {
            color = Flying
            dark = false
        }

        "fight" -> color = Fight

        "psych" -> color = Psych

        "dragon" -> color = Dragon
    }

    return Pair(color, if (dark) OffWhite else DarkGray)
}