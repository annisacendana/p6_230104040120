package id.antasari.p6_230104040120.ui

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import androidx.navigation.NavType
import id.antasari.p6_230104040120.data.DiaryStore

object Routes {
    const val ONBOARDING = "onboarding"
    const val HOME = "home"
    const val ADD = "add"
    const val EDIT = "edit"
}


@Composable
fun AppNav(navController: NavHostController) {

    NavHost(
        navController = navController,
        startDestination = Routes.ONBOARDING
    ) {

        composable(Routes.ONBOARDING) {
            OnboardingScreen(
                onContinue = {
                    navController.navigate(Routes.HOME) {
                        popUpTo(Routes.ONBOARDING) {
                            inclusive = true
                        }
                    }
                }
            )
        }

        composable(Routes.HOME) {
            HomeScreen(
                onAdd = {
                    navController.navigate(Routes.ADD)
                },
                onEdit = { id ->
                    navController.navigate("${Routes.EDIT}/$id")
                }
            )
        }

        composable(Routes.ADD) {
            AddEditScreen(
                title = "Tambah Catatan",
                initialTitle = "",
                initialContent = "",
                onSave = { title, content ->
                    DiaryStore.add(title, content)
                    navController.popBackStack()
                },
                onBack = {
                    navController.popBackStack()
                }
            )
        }

        composable(
            route = "${Routes.EDIT}/{id}",
            arguments = listOf(
                navArgument("id") {
                    type = NavType.IntType
                }
            )
        ) { backStackEntry ->

            val id = backStackEntry.arguments?.getInt("id") ?: 0
            val diary = DiaryStore.getById(id)

            AddEditScreen(
                title = "Edit Catatan",
                initialTitle = diary?.title ?: "",
                initialContent = diary?.content ?: "",
                onSave = { title, content ->
                    DiaryStore.update(id, title, content)
                    navController.popBackStack()
                },
                onBack = {
                    navController.popBackStack()
                }
            )
        }
    }
}
