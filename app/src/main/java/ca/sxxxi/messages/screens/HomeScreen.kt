package ca.sxxxi.messages.screens

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavController
import androidx.navigation.NavGraph
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.navigation
import androidx.navigation.compose.rememberNavController
import ca.sxxxi.messages.constants.Screen
import ca.sxxxi.messages.navigation.conversationListScreen
import ca.sxxxi.messages.navigation.conversationScreen
import ca.sxxxi.messages.navigation.navigateToConversation

sealed interface HomeDestination {

}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    modifier: Modifier = Modifier,
    navController: NavHostController = rememberNavController()
) {
    Scaffold { paddingValues ->
        NavHost(
            modifier = modifier.padding(paddingValues = paddingValues),
            navController = navController,
            startDestination = Screen.ConversationList.route
        ) {
            conversationListScreen(
                onNavigateToConversation = navController::navigateToConversation
            )

            conversationScreen()
        }

    }
}
