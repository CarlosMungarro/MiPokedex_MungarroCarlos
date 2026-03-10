package carlos.mungarro.composepokedex_carlosmungarro.navigations

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import carlos.mungarro.composepokedex_carlosmungarro.dummys.getPokemon
import carlos.mungarro.composepokedex_carlosmungarro.dummys.showAllPokemons
import carlos.mungarro.composepokedex_carlosmungarro.screen.LoginScreen
import carlos.mungarro.composepokedex_carlosmungarro.screen.PokedexMenuScreen
import carlos.mungarro.composepokedex_carlosmungarro.screen.PokemonDetailScreen
import carlos.mungarro.composepokedex_carlosmungarro.dummys.getNeighbors
import carlos.mungarro.composepokedex_carlosmungarro.screen.RegisterScreen

@Composable
fun MyApp(){
    val navController = rememberNavController()
    NavHost(navController, startDestination = Login){

        composable<Login>{
            LoginScreen(onLoginSuccess = { navController.navigate(PokemonList){
                popUpTo(Login){inclusive = true}
            }
            },
                onGoToRegister = {navController.navigate(Register)}
            )
        }
        composable <Register>{
            RegisterScreen(onRegisterSuccess = {navController.navigate(PokemonList){
                popUpTo(Login){inclusive = true}
            }
            },
                onGoToLogin = {navController.popBackStack()}
            )
        }
        composable<PokemonList>{
            PokedexMenuScreen(showAllPokemons(), {id -> navController.navigate(route = PokemonDetail(id = id))})
        }
        composable < PokemonDetail>{ backStackEntry ->
            val route: PokemonDetail = backStackEntry.toRoute()
            val pokemon = getPokemon(route.id)
            if (pokemon == null){
                navController.popBackStack()
                return@composable
            }
            val (prev, next) = getNeighbors(route.id)

            PokemonDetailScreen(
                pokemon = pokemon,
                prevPokemon = prev,
                nextPokemon = next,
                onNavigate = {id ->
                    navController.navigate(PokemonDetail(id = id)){
                        popUpTo<PokemonDetail> { inclusive = true}
                    }
                }
            )
        }
    }
}