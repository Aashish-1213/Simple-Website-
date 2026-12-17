package com.example.model

import androidx.annotation.DrawableRes
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector

enum class NavSection(val label: String, val listIndex: Int) {
    HERO("Home", 0),
    CAPABILITIES("Capabilities", 1),
    WORK("Work", 2),
    PRICING("Pricing", 3),
    FAQ("FAQ", 4),
    CONTACT("Contact", 5)
}

enum class LegalDocType(val title: String) {
    PRIVACY("Privacy Policy"),
    TERMS("Terms of Engagement"),
    ACCESSIBILITY("Accessibility Commitment")
}

data class StudioMetric(
    val value: String,
    val label: String
)

data class CapabilityItem(
    val id: String,
    val title: String,
    val subtitle: String,
    val category: String,
    val timeline: String,
    val icon: ImageVector,
    val deliverables: List<String>
)

data class CaseStudy(
    val id: String,
    val title: String,
    val client: String,
    val category: String,
    val year: String,
    val metricBadge: String,
    val summary: String,
    val challenge: String,
    val solution: String,
    @DrawableRes val imageRes: Int,
    val paletteColors: List<Color>,
    val tags: List<String>
)

data class PricingTier(
    val id: String,
    val name: String,
    val tagline: String,
    val sprintPrice: String,
    val retainerPrice: String,
    val deliveryWindow: String,
    val isPopular: Boolean,
    val features: List<String>
)

data class Testimonial(
    val id: String,
    val quote: String,
    val author: String,
    val role: String,
    val company: String
)

data class FaqItem(
    val id: String,
    val question: String,
    val answer: String
)
