package com.example.data

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AutoAwesome
import androidx.compose.material.icons.outlined.Bolt
import androidx.compose.material.icons.outlined.Brush
import androidx.compose.material.icons.outlined.Devices
import androidx.compose.material.icons.outlined.Layers
import androidx.compose.material.icons.outlined.QueryStats
import androidx.compose.ui.graphics.Color
import com.example.R
import com.example.model.CapabilityItem
import com.example.model.CaseStudy
import com.example.model.FaqItem
import com.example.model.LegalDocType
import com.example.model.PricingTier
import com.example.model.StudioMetric
import com.example.model.Testimonial

object StudioRepository {

    val heroMetrics = listOf(
        StudioMetric("99.4%", "Frame & Core Web Vitals"),
        StudioMetric("42+", "Flagship Launches"),
        StudioMetric("14x", "Design Industry Awards")
    )

    val partnerBrands = listOf(
        "VERIDIAN",
        "SOLSTICE LABS",
        "KINETIC PAY",
        "AETHER AUDIO",
        "MONOLITH",
        "ARC STUDIO"
    )

    val capabilityCategories = listOf("All", "Design", "Engineering", "Strategy")

    val capabilities = listOf(
        CapabilityItem(
            id = "cap_systems",
            title = "Design Systems",
            subtitle = "Multi-platform token architectures, Figma libraries, and accessible Compose & React component kits built to scale.",
            category = "Design",
            timeline = "3–5 Weeks",
            icon = Icons.Outlined.Layers,
            deliverables = listOf(
                "Semantic color, type & spacing tokens",
                "WCAG AA accessible component library",
                "Interactive Storybook & Compose previews",
                "Automated design-to-code token sync"
            )
        ),
        CapabilityItem(
            id = "cap_product",
            title = "Product UI/UX",
            subtitle = "High-conversion user journeys, micro-interactions, and tactile visual craft tailored for mobile and desktop.",
            category = "Design",
            timeline = "2–4 Weeks",
            icon = Icons.Outlined.Brush,
            deliverables = listOf(
                "User flow & information architecture",
                "High-fidelity responsive prototypes",
                "Custom motion & spring choreography",
                "Usability testing with target cohorts"
            )
        ),
        CapabilityItem(
            id = "cap_fullstack",
            title = "Frontend & Mobile",
            subtitle = "Production Kotlin, Jetpack Compose, TypeScript, and Tailwind engineering with sub-second load times.",
            category = "Engineering",
            timeline = "4–8 Weeks",
            icon = Icons.Outlined.Devices,
            deliverables = listOf(
                "Responsive adaptive layouts (Compact to Desktop)",
                "Clean state architecture & unit test suite",
                "60/120Hz animation performance tuning",
                "CI/CD release pipeline & store readiness"
            )
        ),
        CapabilityItem(
            id = "cap_perf",
            title = "Performance & SEO",
            subtitle = "Core Web Vitals optimization, semantic markup, bundle pruning, and edge caching for maximum organic reach.",
            category = "Engineering",
            timeline = "1–2 Weeks",
            icon = Icons.Outlined.Bolt,
            deliverables = listOf(
                "Lighthouse 98+ technical audit & fixes",
                "Structured schema & OpenGraph metadata",
                "Next-gen image & font subsetting",
                "Accessibility & keyboard navigation audit"
            )
        ),
        CapabilityItem(
            id = "cap_brand",
            title = "Brand Direction",
            subtitle = "Distinctive visual identities, editorial art direction, and cohesive digital guidelines that cut through noise.",
            category = "Strategy",
            timeline = "3–4 Weeks",
            icon = Icons.Outlined.AutoAwesome,
            deliverables = listOf(
                "Visual positioning & moodboards",
                "Custom typography & color direction",
                "3D/editorial art direction toolkit",
                "Launch narrative & pitch deck design"
            )
        ),
        CapabilityItem(
            id = "cap_growth",
            title = "Conversion Strategy",
            subtitle = "Data-backed funnel diagnostics, onboarding experimentation, and retention loops grounded in real telemetry.",
            category = "Strategy",
            timeline = "2–3 Weeks",
            icon = Icons.Outlined.QueryStats,
            deliverables = listOf(
                "Drop-off funnel & heatmap synthesis",
                "Onboarding & activation redesign",
                "Pricing page hierarchy optimization",
                "Experiment roadmap & KPI dashboard"
            )
        )
    )

    val workCategories = listOf("All", "Fintech", "Spatial", "Brand")

    val caseStudies = listOf(
        CaseStudy(
            id = "work_kinetic",
            title = "Kinetic Treasury OS",
            client = "Kinetic Financial",
            category = "Fintech",
            year = "2026",
            metricBadge = "+142% Activation",
            summary = "Reimagining institutional cash management with tactile glassmorphic cards, instant liquidity forecasting, and zero-latency approvals.",
            challenge = "Enterprise CFOs struggled with fragmented legacy dashboards requiring 11 clicks to approve cross-border wire batches.",
            solution = "We unified treasury workflows into an adaptive 3-pane command center with keyboard-first shortcuts, real-time FX simulation, and clear risk typography.",
            imageRes = R.drawable.img_work_fintech,
            paletteColors = listOf(Color(0xFF0E172B), Color(0xFF2045F5), Color(0xFF6BA4FF), Color(0xFFE5A95E)),
            tags = listOf("Design System", "Responsive Web", "Mobile Companion")
        ),
        CaseStudy(
            id = "work_solstice",
            title = "Solstice Optics Companion",
            client = "Solstice Labs",
            category = "Spatial",
            year = "2025",
            metricBadge = "4.9★ App Rating",
            summary = "A warm, sunlit companion experience bridging precision optical hardware with effortless ambient calibration and lens presets.",
            challenge = "Wearable hardware setup felt overly technical, causing 28% onboarding abandonment during initial Bluetooth pairing.",
            solution = "Crafted a calm guided calibration flow with haptic spring feedback, travertine-inspired neutral tones, and real-time spatial preview.",
            imageRes = R.drawable.img_work_spatial,
            paletteColors = listOf(Color(0xFFF5EFE6), Color(0xFFCBB18D), Color(0xFF7D5D3B), Color(0xFF24211E)),
            tags = listOf("Product UI/UX", "Jetpack Compose", "Hardware Companion")
        ),
        CaseStudy(
            id = "work_aether",
            title = "Aether Acoustic Studio",
            client = "Aether Audio",
            category = "Brand",
            year = "2026",
            metricBadge = "Red Dot Winner",
            summary = "Digital flagship and room-calibration configurator for sculptural architectural speakers crafted in anodized bronze.",
            challenge = "Translating the tactile warmth of handcrafted acoustic hardware into a fast, shoppable digital experience without sluggish 3D bloat.",
            solution = "Built an ultra-lightweight interactive soundstage configurator paired with editorial photography and crisp typographic storytelling.",
            imageRes = R.drawable.img_work_sound,
            paletteColors = listOf(Color(0xFF1F1E1D), Color(0xFF9C7248), Color(0xFFD6CEC2), Color(0xFFFAF8F5)),
            tags = listOf("Brand Direction", "E-Commerce UX", "Motion System")
        )
    )

    val pricingTiers = listOf(
        PricingTier(
            id = "tier_sprint",
            name = "Launch Sprint",
            tagline = "Ideal for startups shipping an MVP, flagship landing page, or high-impact product redesign.",
            sprintPrice = "$6,500",
            retainerPrice = "$4,800/mo",
            deliveryWindow = "2-week turnaround",
            isPopular = false,
            features = listOf(
                "Dedicated Principal Designer",
                "Responsive Mobile + Tablet + Desktop UI",
                "Interactive clickable prototype",
                "Production token & asset handoff",
                "2 rounds of structured revision"
            )
        ),
        PricingTier(
            id = "tier_partner",
            name = "Product Partner",
            tagline = "Embedded senior design + engineering pod building end-to-end shipped experiences.",
            sprintPrice = "$14,000",
            retainerPrice = "$9,800/mo",
            deliveryWindow = "Continuous weekly drops",
            isPopular = true,
            features = listOf(
                "Senior Product Designer + Lead Engineer",
                "Full Design System & Component Kit",
                "Kotlin Compose or React + Tailwind build",
                "SEO, Performance & Accessibility (WCAG AA)",
                "Async Slack & weekly live review"
            )
        ),
        PricingTier(
            id = "tier_enterprise",
            name = "Flagship System",
            tagline = "Multi-product design architecture and full-stack rollout for scaling organizations.",
            sprintPrice = "$28,000",
            retainerPrice = "$18,500/mo",
            deliveryWindow = "Custom roadmap",
            isPopular = false,
            features = listOf(
                "Multi-disciplinary 4-person studio pod",
                "Cross-platform token pipeline",
                "User research & usability lab testing",
                "Team workshops & governance playbook",
                "Priority SLA & executive reporting"
            )
        )
    )

    val testimonials = listOf(
        Testimonial(
            id = "test_1",
            quote = "Luminary transformed our complex treasury workflow into an interface our enterprise clients genuinely love opening every morning.",
            author = "Elena Vance",
            role = "VP of Product",
            company = "Kinetic Financial"
        ),
        Testimonial(
            id = "test_2",
            quote = "Their attention to typography, spacing, and 60fps polish cut our onboarding drop-off in half within three weeks of launch.",
            author = "Marcus Chen",
            role = "Co-Founder & CTO",
            company = "Solstice Labs"
        ),
        Testimonial(
            id = "test_3",
            quote = "Rarely do you find a studio that understands editorial brand craft and production code engineering with equal rigor.",
            author = "Soren Lindqvist",
            role = "Head of Brand",
            company = "Aether Audio"
        )
    )

    val faqs = listOf(
        FaqItem(
            id = "faq_1",
            question = "How quickly can Luminary kick off a new engagement?",
            answer = "We onboard new partners on Mondays and typically have 1–2 studio pod slots open per month. After submitting your project brief, we schedule a 30-minute scoping call within 24 hours."
        ),
        FaqItem(
            id = "faq_2",
            question = "Do you deliver production code or only design files?",
            answer = "Both! While Launch Sprints focus on design systems and interactive prototypes, our Product Partner and Flagship engagements ship clean, tested Jetpack Compose, Kotlin, or React & Tailwind production code."
        ),
        FaqItem(
            id = "faq_3",
            question = "How do you ensure responsiveness across phones, tablets, and desktops?",
            answer = "Every layout is engineered mobile-first using adaptive Window Size Classes and fluid grid breakpoints, verified across compact handhelds, foldables, tablets, and wide desktop viewports."
        ),
        FaqItem(
            id = "faq_4",
            question = "Can we pause or adjust our monthly retainer?",
            answer = "Yes. Retainers operate on flexible 30-day cycles with zero lock-in fees, allowing you to scale studio velocity up before major launches or pause during quiet periods."
        )
    )

    fun legalContent(type: LegalDocType): String = when (type) {
        LegalDocType.PRIVACY ->
            "Luminary Studio respects your privacy. Project inquiry briefs and newsletter email addresses submitted in this app are processed solely to respond to your consultation request or share curated studio dispatches. We never sell, rent, or share personal details with third-party data brokers."
        LegalDocType.TERMS ->
            "All engagements begin with a transparent Statement of Work outlining milestones, deliverables, and intellectual property assignment. Upon final milestone completion, 100% of custom design assets and production codebases transfer directly to the client."
        LegalDocType.ACCESSIBILITY ->
            "We are committed to WCAG 2.1 Level AA standards across every product we craft—including minimum 48dp touch targets, scalable typography, high-contrast color tokens, and semantic screen-reader labeling."
    }
}
