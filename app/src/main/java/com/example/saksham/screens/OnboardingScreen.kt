package com.example.saksham.screens

import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.Button
import androidx.compose.material.Text
import androidx.compose.material.TextButton
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.example.saksham.LanguageSwitch
import com.example.saksham.LanguageViewModel
import com.example.saksham.OnboardingCard
import com.example.saksham.R
import com.example.saksham.getOnboardingCards
import com.google.accompanist.pager.ExperimentalPagerApi
import com.google.accompanist.pager.HorizontalPager
import com.google.accompanist.pager.HorizontalPagerIndicator
import com.google.accompanist.pager.rememberPagerState
import kotlinx.coroutines.launch

@OptIn(ExperimentalPagerApi::class)
@Composable
fun OnboardingScreen(
    navController: NavController,
    languageViewModel: LanguageViewModel = viewModel(),
    onFinish: () -> Unit // <-- FIXED: Added onFinish parameter
) {
    val cards = remember { getOnboardingCards() }
    val pagerState = rememberPagerState(initialPage = 0)
    val scope = rememberCoroutineScope()

    Surface(modifier = Modifier.fillMaxSize(), color = Color(0xFFF4F7FB)) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 18.dp, vertical = 12.dp)
        ) {
            TopBar(
                onLanguageToggle = { languageViewModel.onLanguageChange(it) },
                onSkip = onFinish, // Now correctly passes the function
                languageViewModel = languageViewModel
            )

            Spacer(modifier = Modifier.height(8.dp))

            HorizontalPager(
                count = cards.size,
                state = pagerState,
                modifier = Modifier
                    .weight(1f)
            ) { page ->
                val card = cards[page]
                OnboardingCardView(
                    card = card
                )
            }

            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                HorizontalPagerIndicator(
                    pagerState = pagerState,
                    activeColor = Color(0xFFFF9933),
                    inactiveColor = Color(0xFFBDBDBD),
                    indicatorWidth = 10.dp,
                    spacing = 8.dp,
                    modifier = Modifier.padding(8.dp)
                )

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    TextButton(onClick = {
                        scope.launch {
                            val prev = (pagerState.currentPage - 1).coerceAtLeast(0)
                            pagerState.animateScrollToPage(prev)
                        }
                    }) {
                        Text(text = stringResource(id = R.string.back), color = Color(0xFF001F3F))
                    }

                    if (pagerState.currentPage == cards.lastIndex) {
                        Button(onClick = onFinish) { // Now correctly passes the function
                            Text(text = stringResource(id = R.string.get_started))
                        }
                    } else {
                        Button(onClick = {
                            scope.launch {
                                val next = (pagerState.currentPage + 1).coerceAtMost(cards.lastIndex)
                                pagerState.animateScrollToPage(next)
                            }
                        }) {
                            Text(text = stringResource(id = R.string.next))
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun TopBar(
    onLanguageToggle: (java.util.Locale) -> Unit,
    onSkip: () -> Unit,
    languageViewModel: LanguageViewModel
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        LanguageSwitch(languageViewModel = languageViewModel, modifier = Modifier)
        TextButton(onClick = onSkip) {
            Text(text = stringResource(id = R.string.skip), color = Color(0xFF001F3F))
        }
    }
}

@Composable
private fun OnboardingCardView(card: OnboardingCard) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(vertical = 18.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .weight(0.6f)
                .fillMaxWidth(),
            contentAlignment = Alignment.Center
        ) {
            val context = LocalContext.current
            val req = ImageRequest.Builder(context)
                .data(card.assetUrl)
                .build()
            AsyncImage(
                model = req,
                contentDescription = stringResource(id = card.contentDescription),
                modifier = Modifier.size(280.dp)
            )
        }

        Spacer(modifier = Modifier.height(18.dp))

        Text(
            text = stringResource(id = card.title),
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF001F3F),
            textAlign = TextAlign.Center,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp)
                .animateContentSize()
        )

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text = stringResource(id = card.subtitle),
            fontSize = 14.sp,
            color = Color(0xFF37474F),
            textAlign = TextAlign.Center,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 28.dp)
        )
    }
}
