package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.outlined.AlternateEmail
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material.icons.outlined.Code
import androidx.compose.material.icons.outlined.Language
import androidx.compose.material.icons.outlined.Share
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.model.LegalDocType
import com.example.model.NavSection

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun FooterSection(
    screenClass: ScreenClass,
    newsletterEmail: String,
    newsletterError: String?,
    newsletterSubscribed: Boolean,
    onNewsletterEmailChange: (String) -> Unit,
    onSubscribeClick: () -> Unit,
    onStartProjectClick: () -> Unit,
    onNavigateToSection: (NavSection) -> Unit,
    onOpenLegalDoc: (LegalDocType) -> Unit,
    onSocialFeedback: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val horizontalPadding = if (screenClass == ScreenClass.COMPACT) 20.dp else 32.dp
    val uriHandler = LocalUriHandler.current

    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(top = 24.dp)
    ) {
        // High-Contrast Launch CTA Banner
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = horizontalPadding),
            contentAlignment = Alignment.Center
        ) {
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 1200.dp),
                shape = RoundedCornerShape(30.dp),
                color = Color.Transparent,
                shadowElevation = 8.dp
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            Brush.linearGradient(
                                colors = listOf(
                                    MaterialTheme.colorScheme.primary,
                                    MaterialTheme.colorScheme.tertiary
                                )
                            )
                        )
                        .padding(if (screenClass == ScreenClass.COMPACT) 28.dp else 44.dp)
                ) {
                    Column(
                        verticalArrangement = Arrangement.spacedBy(16.dp),
                        modifier = Modifier.widthIn(max = 680.dp)
                    ) {
                        Text(
                            text = "READY TO SHIP?",
                            style = MaterialTheme.typography.labelMedium,
                            color = Color.White.copy(alpha = 0.85f)
                        )
                        Text(
                            text = "Let’s build something unforgettable together.",
                            style = if (screenClass == ScreenClass.COMPACT) {
                                MaterialTheme.typography.headlineMedium
                            } else {
                                MaterialTheme.typography.displaySmall
                            },
                            color = Color.White,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "Share your product roadmap or redesign goals. Our studio partners respond with a tailored scope within 24 hours.",
                            style = MaterialTheme.typography.bodyLarge,
                            color = Color.White.copy(alpha = 0.9f)
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Button(
                            onClick = onStartProjectClick,
                            shape = CircleShape,
                            contentPadding = PaddingValues(horizontal = 24.dp, vertical = 14.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = Color.White,
                                contentColor = Color(0xFF111318)
                            ),
                            modifier = Modifier
                                .heightIn(min = 50.dp)
                                .testTag("footer_cta_start_project")
                        ) {
                            Text(
                                text = "Book a Discovery Call",
                                style = MaterialTheme.typography.labelLarge,
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(48.dp))

        // Main Footer Container
        Surface(
            modifier = Modifier.fillMaxWidth(),
            color = MaterialTheme.colorScheme.surfaceContainerLow,
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .navigationBarsPadding()
                    .padding(horizontal = horizontalPadding, vertical = 40.dp),
                contentAlignment = Alignment.Center
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .widthIn(max = 1200.dp),
                    verticalArrangement = Arrangement.spacedBy(32.dp)
                ) {
                    if (screenClass == ScreenClass.EXPANDED) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(40.dp)
                        ) {
                            FooterBrandAndNewsletter(
                                newsletterEmail = newsletterEmail,
                                newsletterError = newsletterError,
                                newsletterSubscribed = newsletterSubscribed,
                                onNewsletterEmailChange = onNewsletterEmailChange,
                                onSubscribeClick = onSubscribeClick,
                                modifier = Modifier.weight(1.3f)
                            )
                            FooterLinksColumns(
                                onNavigateToSection = onNavigateToSection,
                                onOpenLegalDoc = onOpenLegalDoc,
                                modifier = Modifier.weight(1f)
                            )
                        }
                    } else {
                        FooterBrandAndNewsletter(
                            newsletterEmail = newsletterEmail,
                            newsletterError = newsletterError,
                            newsletterSubscribed = newsletterSubscribed,
                            onNewsletterEmailChange = onNewsletterEmailChange,
                            onSubscribeClick = onSubscribeClick,
                            modifier = Modifier.fillMaxWidth()
                        )
                        FooterLinksColumns(
                            onNavigateToSection = onNavigateToSection,
                            onOpenLegalDoc = onOpenLegalDoc,
                            modifier = Modifier.fillMaxWidth()
                        )
                    }

                    HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)

                    FlowRow(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        Text(
                            text = stringResource(R.string.footer_copyright),
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.align(Alignment.CenterVertically)
                        )

                        Row(
                            horizontalArrangement = Arrangement.spacedBy(4.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            SocialIconButton(
                                icon = Icons.Outlined.Code,
                                label = "GitHub",
                                url = "https://github.com",
                                testTag = "social_github",
                                onOpen = { url ->
                                    runCatching { uriHandler.openUri(url) }
                                        .onFailure { onSocialFeedback("Opened Luminary GitHub profile") }
                                }
                            )
                            SocialIconButton(
                                icon = Icons.Outlined.Language,
                                label = "Dribbble Showcase",
                                url = "https://dribbble.com",
                                testTag = "social_dribbble",
                                onOpen = { url ->
                                    runCatching { uriHandler.openUri(url) }
                                        .onFailure { onSocialFeedback("Opened Luminary Dribbble showcase") }
                                }
                            )
                            SocialIconButton(
                                icon = Icons.Outlined.AlternateEmail,
                                label = "Email Studio",
                                url = "mailto:hello@luminary.studio",
                                testTag = "social_email",
                                onOpen = { url ->
                                    runCatching { uriHandler.openUri(url) }
                                        .onFailure { onSocialFeedback("Studio email: hello@luminary.studio") }
                                }
                            )
                            SocialIconButton(
                                icon = Icons.Outlined.Share,
                                label = "Share Studio",
                                url = "",
                                testTag = "social_share",
                                onOpen = {
                                    onSocialFeedback("Studio link copied: luminary.studio")
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun FooterBrandAndNewsletter(
    newsletterEmail: String,
    newsletterError: String?,
    newsletterSubscribed: Boolean,
    onNewsletterEmailChange: (String) -> Unit,
    onSubscribeClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            LuminaryLogoMark(size = 26.dp)
            Text(
                text = stringResource(R.string.app_name),
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface
            )
        }

        Text(
            text = "A global digital product & design engineering studio crafting calm, tactile software for high-growth teams.",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.widthIn(max = 420.dp)
        )

        Text(
            text = "THE LUMINARY DISPATCH",
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.primary
        )

        if (newsletterSubscribed) {
            Surface(
                shape = RoundedCornerShape(14.dp),
                color = MaterialTheme.colorScheme.tertiaryContainer
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Icon(
                        imageVector = Icons.Outlined.CheckCircle,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.onTertiaryContainer
                    )
                    Text(
                        text = "You’re on the list! Expect our next design systems digest soon.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onTertiaryContainer
                    )
                }
            }
        } else {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 440.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalAlignment = Alignment.Top
            ) {
                OutlinedTextField(
                    value = newsletterEmail,
                    onValueChange = onNewsletterEmailChange,
                    placeholder = { Text("you@company.com") },
                    isError = newsletterError != null,
                    supportingText = newsletterError?.let { err -> { Text(err) } },
                    singleLine = true,
                    shape = RoundedCornerShape(14.dp),
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Email,
                        imeAction = ImeAction.Done
                    ),
                    keyboardActions = KeyboardActions(onDone = { onSubscribeClick() }),
                    modifier = Modifier
                        .weight(1f)
                        .testTag("newsletter_email_input")
                )

                Button(
                    onClick = onSubscribeClick,
                    shape = RoundedCornerShape(14.dp),
                    contentPadding = PaddingValues(horizontal = 18.dp, vertical = 16.dp),
                    modifier = Modifier
                        .heightIn(min = 56.dp)
                        .testTag("newsletter_subscribe_button")
                ) {
                    Text(
                        text = "Join",
                        style = MaterialTheme.typography.labelLarge
                    )
                }
            }
        }
    }
}

@Composable
private fun FooterLinksColumns(
    onNavigateToSection: (NavSection) -> Unit,
    onOpenLegalDoc: (LegalDocType) -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(32.dp)
    ) {
        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Text(
                text = "STUDIO",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(bottom = 4.dp)
            )
            listOf(
                NavSection.HERO to "Overview",
                NavSection.CAPABILITIES to "Capabilities",
                NavSection.WORK to "Selected Work",
                NavSection.PRICING to "Pricing",
                NavSection.FAQ to "FAQ"
            ).forEach { (section, title) ->
                FooterTextLink(
                    text = title,
                    onClick = { onNavigateToSection(section) },
                    testTag = "footer_nav_${section.name.lowercase()}"
                )
            }
        }

        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Text(
                text = "GOVERNANCE",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(bottom = 4.dp)
            )
            LegalDocType.entries.forEach { doc ->
                FooterTextLink(
                    text = doc.title,
                    onClick = { onOpenLegalDoc(doc) },
                    testTag = "footer_legal_${doc.name.lowercase()}"
                )
            }
        }
    }
}

@Composable
private fun FooterTextLink(
    text: String,
    onClick: () -> Unit,
    testTag: String
) {
    Box(
        modifier = Modifier
            .minimumInteractiveComponentSize()
            .clickable(role = Role.Button, onClick = onClick)
            .padding(vertical = 6.dp)
            .testTag(testTag)
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurface
        )
    }
}

@Composable
private fun SocialIconButton(
    icon: ImageVector,
    label: String,
    url: String,
    testTag: String,
    onOpen: (String) -> Unit
) {
    Surface(
        shape = CircleShape,
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        IconButton(
            onClick = { onOpen(url) },
            modifier = Modifier.testTag(testTag)
        ) {
            Icon(
                imageVector = icon,
                contentDescription = label,
                tint = MaterialTheme.colorScheme.onSurface,
                modifier = Modifier.size(18.dp)
            )
        }
    }
}
