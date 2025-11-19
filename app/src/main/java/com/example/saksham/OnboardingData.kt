package com.example.saksham

import androidx.annotation.StringRes

data class OnboardingCard(
    val id: String,
    val assetUrl: String?,
    @StringRes val title: Int,
    @StringRes val subtitle: Int,
    @StringRes val contentDescription: Int
)

fun getOnboardingCards(): List<OnboardingCard> = listOf(
    OnboardingCard(
        id = "onb_01",
        assetUrl = "https://github.com/Aditya948351/Used-Images/blob/main/Smartphone%20Scanning%20ID%20with%20Security%20Verification.png?raw=true",
        title = R.string.onboarding_card_1_title,
        subtitle = R.string.onboarding_card_1_subtitle,
        contentDescription = R.string.onboarding_card_1_title
    ),
    OnboardingCard(
        id = "onb_02",
        assetUrl = "https://github.com/Aditya948351/Used-Images/blob/main/Widening%20your%20learning%20with%20rewards.png?raw=true",
        title = R.string.onboarding_card_2_title,
        subtitle = R.string.onboarding_card_2_subtitle,
        contentDescription = R.string.onboarding_card_2_title
    ),
    OnboardingCard(
        id = "onb_03",
        assetUrl = "https://github.com/Aditya948351/Used-Images/blob/main/Transparent%20Benefits%20and%20Rewards%20System.png?raw=true",
        title = R.string.onboarding_card_3_title,
        subtitle = R.string.onboarding_card_3_subtitle,
        contentDescription = R.string.onboarding_card_3_title
    )
)
