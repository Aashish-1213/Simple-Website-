package com.example.ui

import androidx.lifecycle.ViewModel
import com.example.data.StudioRepository
import com.example.model.CapabilityItem
import com.example.model.CaseStudy
import com.example.model.LegalDocType
import com.example.model.NavSection
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class StudioUiState(
    val isDarkTheme: Boolean = false,
    val hasUserOverriddenTheme: Boolean = false,
    val activeSection: NavSection = NavSection.HERO,
    val selectedCapabilityCategory: String = "All",
    val selectedWorkCategory: String = "All",
    val isRetainerBilling: Boolean = true,
    val bookmarkedCaseIds: Set<String> = emptySet(),
    val expandedFaqIds: Set<String> = setOf("faq_1"),
    val activeCaseStudy: CaseStudy? = null,
    val activeCapability: CapabilityItem? = null,
    val activeLegalDoc: LegalDocType? = null,
    val isProjectSheetOpen: Boolean = false,
    val preselectedPlanName: String = "Product Partner",
    val newsletterEmail: String = "",
    val newsletterError: String? = null,
    val newsletterSubscribed: Boolean = false,
    val submittedInquiriesCount: Int = 0,
    val snackbarMessage: String? = null
) {
    val filteredCapabilities: List<CapabilityItem>
        get() = if (selectedCapabilityCategory == "All") {
            StudioRepository.capabilities
        } else {
            StudioRepository.capabilities.filter { it.category == selectedCapabilityCategory }
        }

    val filteredCaseStudies: List<CaseStudy>
        get() = if (selectedWorkCategory == "All") {
            StudioRepository.caseStudies
        } else {
            StudioRepository.caseStudies.filter { it.category == selectedWorkCategory }
        }
}

class StudioViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(StudioUiState())
    val uiState: StateFlow<StudioUiState> = _uiState.asStateFlow()

    fun syncSystemTheme(systemDark: Boolean) {
        _uiState.update { state ->
            if (!state.hasUserOverriddenTheme) state.copy(isDarkTheme = systemDark) else state
        }
    }

    fun toggleTheme() {
        _uiState.update {
            it.copy(isDarkTheme = !it.isDarkTheme, hasUserOverriddenTheme = true)
        }
    }

    fun setActiveSection(section: NavSection) {
        _uiState.update { it.copy(activeSection = section) }
    }

    fun selectCapabilityCategory(category: String) {
        _uiState.update { it.copy(selectedCapabilityCategory = category) }
    }

    fun selectWorkCategory(category: String) {
        _uiState.update { it.copy(selectedWorkCategory = category) }
    }

    fun toggleBillingMode(isRetainer: Boolean) {
        _uiState.update { it.copy(isRetainerBilling = isRetainer) }
    }

    fun toggleBookmark(caseId: String) {
        _uiState.update { state ->
            val updated = if (caseId in state.bookmarkedCaseIds) {
                state.bookmarkedCaseIds - caseId
            } else {
                state.bookmarkedCaseIds + caseId
            }
            val added = caseId !in state.bookmarkedCaseIds
            state.copy(
                bookmarkedCaseIds = updated,
                snackbarMessage = if (added) "Saved case study to your shortlist" else "Removed from shortlist"
            )
        }
    }

    fun toggleFaq(faqId: String) {
        _uiState.update { state ->
            val updated = if (faqId in state.expandedFaqIds) {
                state.expandedFaqIds - faqId
            } else {
                state.expandedFaqIds + faqId
            }
            state.copy(expandedFaqIds = updated)
        }
    }

    fun openCaseStudy(caseStudy: CaseStudy) {
        _uiState.update { it.copy(activeCaseStudy = caseStudy) }
    }

    fun closeCaseStudy() {
        _uiState.update { it.copy(activeCaseStudy = null) }
    }

    fun openCapability(capability: CapabilityItem) {
        _uiState.update { it.copy(activeCapability = capability) }
    }

    fun closeCapability() {
        _uiState.update { it.copy(activeCapability = null) }
    }

    fun openLegalDoc(docType: LegalDocType) {
        _uiState.update { it.copy(activeLegalDoc = docType) }
    }

    fun closeLegalDoc() {
        _uiState.update { it.copy(activeLegalDoc = null) }
    }

    fun openProjectSheet(planName: String? = null) {
        _uiState.update { state ->
            state.copy(
                isProjectSheetOpen = true,
                activeCapability = null,
                activeCaseStudy = null,
                preselectedPlanName = planName ?: state.preselectedPlanName
            )
        }
    }

    fun closeProjectSheet() {
        _uiState.update { it.copy(isProjectSheetOpen = false) }
    }

    fun submitProjectInquiry(name: String, plan: String) {
        _uiState.update {
            it.copy(
                isProjectSheetOpen = false,
                submittedInquiriesCount = it.submittedInquiriesCount + 1,
                snackbarMessage = "Brief received for $plan, ${name.trim()}. We'll reply within 24 hours."
            )
        }
    }

    fun updateNewsletterEmail(email: String) {
        _uiState.update {
            it.copy(
                newsletterEmail = email,
                newsletterError = null,
                newsletterSubscribed = false
            )
        }
    }

    fun subscribeNewsletter() {
        val email = _uiState.value.newsletterEmail.trim()
        val isValid = android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()
        if (!isValid) {
            _uiState.update {
                it.copy(newsletterError = "Please enter a valid email address")
            }
            return
        }
        _uiState.update {
            it.copy(
                newsletterSubscribed = true,
                newsletterError = null,
                snackbarMessage = "Subscribed $email to the Luminary Dispatch"
            )
        }
    }

    fun showMessage(message: String) {
        _uiState.update { it.copy(snackbarMessage = message) }
    }

    fun consumeMessage() {
        _uiState.update { it.copy(snackbarMessage = null) }
    }
}
