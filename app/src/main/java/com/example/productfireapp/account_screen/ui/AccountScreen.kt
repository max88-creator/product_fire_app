package com.example.productfireapp.account_screen.ui

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.result.PickVisualMediaRequest
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil.compose.AsyncImage
import com.example.productfireapp.R
import com.example.productfireapp.account_screen.viewModel.AccountEvents
import com.example.productfireapp.account_screen.viewModel.AccountUiEvents
import com.example.productfireapp.account_screen.viewModel.AccountViewModel
import com.example.productfireapp.ui.theme.AppFontFamily
import com.example.productfireapp.ui.theme.CustomGray
import com.example.productfireapp.ui.theme.Primary

@Composable
fun AccountScreen(
    onAddressesListNavigate: () -> Unit,
    onCardsListNavigate: () -> Unit,
    onDescriptionScreenNavigate: () -> Unit,
    onFavoritesScreenNavigate: () -> Unit,
    onNotificationsListNavigate: () -> Unit,
    onOrdersListNavigate: () -> Unit,
    onTransactionsListNavigate: () -> Unit,
    viewModel: AccountViewModel = hiltViewModel()
) {

    val state = viewModel.state.collectAsStateWithLifecycle()
    val vmItem = state.value
    val bigSize = 255
    val normalSize = 114

    val avatarSize = if (vmItem.isBigAvatarSize) bigSize else normalSize

    val photo = ActivityResultContracts.PickVisualMedia()

    val photoRequest = PickVisualMediaRequest(
        mediaType = ActivityResultContracts.PickVisualMedia.ImageOnly
    )
    val choiceAvatar = rememberLauncherForActivityResult(
        contract = photo
    ) { uri ->
        viewModel.onEvent(
            AccountEvents.OnChangePhoto(uri)
        )
    }
    LaunchedEffect(true) {
        viewModel.uiState.collect { event ->
            when (event) {
                AccountUiEvents.OnAddressesNavigate -> onAddressesListNavigate()
                AccountUiEvents.OnCardsNavigate -> onCardsListNavigate()
                AccountUiEvents.OnDescriptionNavigate -> onDescriptionScreenNavigate()
                AccountUiEvents.OnFavoritesNavigate -> onFavoritesScreenNavigate()
                AccountUiEvents.OnNotificationsNavigate -> onNotificationsListNavigate()
                AccountUiEvents.OnOrdersNavigate -> onOrdersListNavigate()
                AccountUiEvents.OnTransactionsNavigate -> onTransactionsListNavigate()
            }
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(color = CustomGray.copy(alpha = 0.2f))
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(145.dp)
                        .background(color = Color.White)
                )
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .fillMaxHeight()
                        .background(color = CustomGray.copy(alpha = 0.2f))
                ) {
                    Column(
                        modifier = Modifier
                            .padding(horizontal = 36.dp)
                    ) {
                        Spacer(modifier = Modifier.height(117.dp))
                        AccountDirectionsList(
                            onAddressClick = {
                                viewModel.onEvent(
                                    AccountEvents.OnAddressesNavigate
                                )
                            },
                            onCardsClick = {
                                viewModel.onEvent(
                                    AccountEvents.OnCardsNavigate
                                )
                            },
                            onDescriptionClick = {
                                viewModel.onEvent(
                                    AccountEvents.OnDescriptionNavigate
                                )
                            },
                            onFavoritesClick = {
                                viewModel.onEvent(
                                    AccountEvents.OnFavoritesNavigate
                                )
                            },
                            onNotification = {
                                viewModel.onEvent(
                                    AccountEvents.OnNotificationsNavigate
                                )
                            },
                            onOrderClick = {
                                viewModel.onEvent(
                                    AccountEvents.OnOrdersNavigate
                                )
                            },
                            onTransactionClick = {
                                viewModel.onEvent(
                                    AccountEvents.OnTransactionsNavigate
                                )
                            }
                        )
                    }
                }
            }
        }
        Column(
            modifier = Modifier
                .fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(70.dp))
            Box(
                modifier = Modifier
                    .size(avatarSize.dp)
                    .clickable {
                        viewModel.onEvent(
                            AccountEvents.ChangeAvatarSize
                        )
                    }
            ) {
                if (vmItem.imageUri == null) {
                    Box(
                        modifier = Modifier
                            .size(avatarSize.dp)
                            .clip(CircleShape)
                            .background(Color.Red)
                    )
                } else {
                    AsyncImage(
                        model = vmItem.imageUri,
                        contentDescription = null,
                        modifier = Modifier
                            .size(avatarSize.dp)
                            .clip(CircleShape),
                        contentScale = ContentScale.Crop
                    )
                }
                Box(
                    modifier = Modifier
                        .align(alignment = Alignment.BottomEnd)
                ) {
                    Box(
                        modifier = Modifier
                            .size(24.dp)
                            .background(
                                color = Primary,
                                shape = CircleShape
                            )
                            .clickable {
                                choiceAvatar.launch(
                                    input = photoRequest
                                )
                            },
                        contentAlignment = Alignment.Center
                    ) {
                        Image(
                            painter = painterResource(R.drawable.photo_camera_image),
                            contentDescription = null,
                            modifier = Modifier
                                .width(13.dp)
                                .height(10.dp)
                        )
                    }
                }
            }
            Spacer(modifier = Modifier.height(5.dp))
            Text(
                text = "AccountScreen name lastName",
                style = TextStyle(
                    fontFamily = AppFontFamily,
                    fontSize = 15.sp,
                    fontWeight = FontWeight(600)
                )
            )
            Text(
                text = "AccountScreen email",
                style = TextStyle(
                    fontFamily = AppFontFamily,
                    fontSize = 12.sp,
                    fontWeight = FontWeight(400),
                    color = CustomGray
                )
            )
        }
    }
}
