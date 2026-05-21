package com.anz.userapplication.presentation.compose

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil.compose.AsyncImage
import com.anz.userapplication.domain.User
import com.anz.userapplication.presentation.UserViewModel
import com.anz.userapplication.presentation.util.UserNavigationEvent
import com.anz.userapplication.presentation.util.UserUiState


@Composable
fun UserScreen(
    viewModel: UserViewModel = hiltViewModel(),
    onNavigate: (User) -> Unit
) {

    val state by viewModel.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {

        viewModel.navigation.collect { event ->

            when (event) {

                is UserNavigationEvent.NavigateToDetail -> {
                    onNavigate(event.user)
                }
            }
        }
    }

    when (state) {

        UserUiState.Loading -> {

            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
        }

        is UserUiState.Success -> {

            val users =
                (state as UserUiState.Success).users

            LazyColumn {

                items(users) { user ->

                    UserItem(
                        user = user,
                        onClick = {
                            viewModel.onUserClick(user)
                        }
                    )
                }
            }
        }

        is UserUiState.Error -> {

            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {

                Text(
                    text = (state as UserUiState.Error).message
                )
            }
        }

        else -> {}
    }
}



@Composable
fun UserItem(
    user: User,
    onClick: () -> Unit
) {

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp)
            .clickable {
                onClick()
            }
    ) {

        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            AsyncImage(
                model = user.photo,
                contentDescription = null,
                modifier = Modifier
                    .size(70.dp)
                    .clip(CircleShape)
            )

            Spacer(modifier = Modifier.width(12.dp))

            Column {

                Text(
                    text = user.name,
                    fontWeight = FontWeight.Bold
                )

                Text(text = user.company)

                Text(text = user.email)
            }
        }
    }
}