package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.KeyboardArrowUp
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SmallFloatingActionButton
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.model.NavSection
import com.example.ui.StudioViewModel
import com.example.ui.components.CapabilitiesSection
import com.example.ui.components.CapabilityDetailSheet
import com.example.ui.components.CaseStudyDetailSheet
import com.example.ui.components.FooterSection
import com.example.ui.components.HeroSection
import com.example.ui.components.LegalDocSheet
import com.example.ui.components.PricingSection
import com.example.ui.components.ProjectInquirySheet
import com.example.ui.components.ScreenClass
import com.example.ui.components.StudioHeader
import com.example.ui.components.TestimonialsAndFaqSection
import com.example.ui.components.WorkShowcaseSection
import com.example.ui.theme.LuminaryTheme
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LuminaryApp()
        }
    }
}

@Composable
fun LuminaryApp(
    studioViewModel: StudioViewModel = viewModel()
) {
    val systemDark = isSystemInDarkTheme()
    LaunchedEffect(systemDark) {
        studioViewModel.syncSystemTheme(systemDark)
    }

    val uiState by studioViewModel.uiState.collectAsStateWithLifecycle()
    val snackbarHostState = remember { SnackbarHostState() }
    val listState = rememberLazyListState()
    val coroutineScope = rememberCoroutineScope()

    val showBackToTop by remember {
        derivedStateOf { listState.firstVisibleItemIndex > 0 || listState.firstVisibleItemScrollOffset > 300 }
    }

    // Track scroll position to keep sticky navbar active pill in sync
    val visibleSection by remember {
        derivedStateOf {
            when (listState.firstVisibleItemIndex) {
                0 -> NavSection.HERO
                1 -> NavSection.CAPABILITIES
                2 -> NavSection.WORK
                3 -> NavSection.PRICING
                4 -> NavSection.FAQ
                else -> NavSection.CONTACT
            }
        }
    }

    LaunchedEffect(visibleSection) {
        studioViewModel.setActiveSection(visibleSection)
    }

    LaunchedEffect(uiState.snackbarMessage) {
        val message = uiState.snackbarMessage
        if (message != null) {
            snackbarHostState.showSnackbar(message)
            studioViewModel.consumeMessage()
        }
    }

    val scrollToSection: (NavSection) -> Unit = { section ->
        studioViewModel.setActiveSection(section)
        coroutineScope.launch {
            listState.animateScrollToItem(section.listIndex)
        }
    }

    LuminaryTheme(darkTheme = uiState.isDarkTheme) {
        BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
            val screenClass = ScreenClass.fromWidth(maxWidth)

            Scaffold(
                containerColor = MaterialTheme.colorScheme.background,
                snackbarHost = {
                    SnackbarHost(
                        hostState = snackbarHostState,
                        modifier = Modifier.navigationBarsPadding()
                    )
                },
                floatingActionButton = {
                    AnimatedVisibility(
                        visible = showBackToTop,
                        enter = fadeIn() + scaleIn(),
                        exit = fadeOut() + scaleOut()
                    ) {
                        SmallFloatingActionButton(
                            onClick = { scrollToSection(NavSection.HERO) },
                            shape = CircleShape,
                            containerColor = MaterialTheme.colorScheme.primaryContainer,
                            contentColor = MaterialTheme.colorScheme.onPrimaryContainer,
                            modifier = Modifier
                                .navigationBarsPadding()
                                .testTag("back_to_top_fab")
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.KeyboardArrowUp,
                                contentDescription = "Scroll back to top"
                            )
                        }
                    }
                }
            ) { innerPadding ->
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(bottom = innerPadding.calculateBottomPadding())
                ) {
                    StudioHeader(
                        screenClass = screenClass,
                        activeSection = uiState.activeSection,
                        isDarkTheme = uiState.isDarkTheme,
                        onToggleTheme = studioViewModel::toggleTheme,
                        onNavigateToSection = scrollToSection,
                        onStartProjectClick = { studioViewModel.openProjectSheet() }
                    )

                    Box(modifier = Modifier.weight(1f).fillMaxWidth()) {
                        LazyColumn(
                            state = listState,
                            modifier = Modifier
                                .fillMaxSize()
                                .testTag("studio_main_feed")
                        ) {
                            item(key = "hero") {
                                HeroSection(
                                    screenClass = screenClass,
                                    onStartProjectClick = { studioViewModel.openProjectSheet() },
                                    onExploreWorkClick = { scrollToSection(NavSection.WORK) }
                                )
                            }

                            item(key = "capabilities") {
                                CapabilitiesSection(
                                    screenClass = screenClass,
                                    selectedCategory = uiState.selectedCapabilityCategory,
                                    capabilities = uiState.filteredCapabilities,
                                    onSelectCategory = studioViewModel::selectCapabilityCategory,
                                    onCapabilityClick = studioViewModel::openCapability
                                )
                            }

                            item(key = "work") {
                                WorkShowcaseSection(
                                    screenClass = screenClass,
                                    selectedCategory = uiState.selectedWorkCategory,
                                    caseStudies = uiState.filteredCaseStudies,
                                    bookmarkedIds = uiState.bookmarkedCaseIds,
                                    onSelectCategory = studioViewModel::selectWorkCategory,
                                    onBookmarkToggle = studioViewModel::toggleBookmark,
                                    onCaseStudyClick = studioViewModel::openCaseStudy
                                )
                            }

                            item(key = "pricing") {
                                PricingSection(
                                    screenClass = screenClass,
                                    isRetainerBilling = uiState.isRetainerBilling,
                                    onToggleBilling = studioViewModel::toggleBillingMode,
                                    onSelectPlan = { tier ->
                                        studioViewModel.openProjectSheet(tier.name)
                                    }
                                )
                            }

                            item(key = "testimonials_faq") {
                                TestimonialsAndFaqSection(
                                    screenClass = screenClass,
                                    expandedFaqIds = uiState.expandedFaqIds,
                                    onToggleFaq = studioViewModel::toggleFaq
                                )
                            }

                            item(key = "footer") {
                                FooterSection(
                                    screenClass = screenClass,
                                    newsletterEmail = uiState.newsletterEmail,
                                    newsletterError = uiState.newsletterError,
                                    newsletterSubscribed = uiState.newsletterSubscribed,
                                    onNewsletterEmailChange = studioViewModel::updateNewsletterEmail,
                                    onSubscribeClick = studioViewModel::subscribeNewsletter,
                                    onStartProjectClick = { studioViewModel.openProjectSheet() },
                                    onNavigateToSection = scrollToSection,
                                    onOpenLegalDoc = studioViewModel::openLegalDoc,
                                    onSocialFeedback = studioViewModel::showMessage
                                )
                            }
                        }
                    }
                }
            }

            // Interactive Modals
            uiState.activeCaseStudy?.let { study ->
                CaseStudyDetailSheet(
                    caseStudy = study,
                    isBookmarked = study.id in uiState.bookmarkedCaseIds,
                    onBookmarkToggle = { studioViewModel.toggleBookmark(study.id) },
                    onStartSimilarProject = {
                        studioViewModel.openProjectSheet("Product Partner")
                    },
                    onDismiss = studioViewModel::closeCaseStudy
                )
            }

            uiState.activeCapability?.let { capability ->
                CapabilityDetailSheet(
                    capability = capability,
                    onRequestService = {
                        studioViewModel.openProjectSheet("Product Partner")
                    },
                    onDismiss = studioViewModel::closeCapability
                )
            }

            if (uiState.isProjectSheetOpen) {
                ProjectInquirySheet(
                    initialPlanName = uiState.preselectedPlanName,
                    onSubmit = studioViewModel::submitProjectInquiry,
                    onDismiss = studioViewModel::closeProjectSheet
                )
            }

            uiState.activeLegalDoc?.let { doc ->
                LegalDocSheet(
                    docType = doc,
                    onDismiss = studioViewModel::closeLegalDoc
                )
            }
        }
    }
}
