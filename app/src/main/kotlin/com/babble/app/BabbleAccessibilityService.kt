package com.babble.app

import android.accessibilityservice.AccessibilityService
import android.view.accessibility.AccessibilityEvent
import android.view.accessibility.AccessibilityNodeInfo

class BabbleAccessibilityService : AccessibilityService() {

    companion object {
        var instance: BabbleAccessibilityService? = null
    }

    override fun onServiceConnected() {
        instance = this
    }

    override fun onAccessibilityEvent(event: AccessibilityEvent?) {
        // Only reads data on demand when user taps the bubble — no background scanning
    }

    override fun onInterrupt() {
        instance = null
    }

    override fun onDestroy() {
        instance = null
        super.onDestroy()
    }

    fun scrapeJobData(): JobData {
        val root = rootInActiveWindow ?: return JobData()
        return JobData(
            jobNumber = extractJobNumber(root),
            address = findTextNearLabel(root, listOf("Address", "Job Address", "Site Address")),
            owner = findTextNearLabel(root, listOf("Owner", "Contact", "Client", "Customer")),
            yearBuilt = findTextNearLabel(root, listOf("Year Built", "Year", "Built")),
            claimNumber = findTextNearLabel(root, listOf("Claim #", "Claim Number", "Claim No", "CL-"))
        )
    }

    fun scrapeEquipment(): Map<String, MutableList<String>> {
        val root = rootInActiveWindow ?: return emptyMap()
        val equipment = mutableMapOf<String, MutableList<String>>()

        collectAllText(root).forEach { text ->
            val category = categorizeEquipment(text)
            if (category != null) {
                equipment.getOrPut(category) { mutableListOf() }.add(text.trim())
            }
        }
        return equipment
    }

    private fun findTextNearLabel(root: AccessibilityNodeInfo, labels: List<String>): String? {
        for (label in labels) {
            val nodes = root.findAccessibilityNodeInfosByText(label)
            for (node in nodes) {
                val parent = node.parent ?: continue
                for (i in 0 until parent.childCount) {
                    val sibling = parent.getChild(i) ?: continue
                    val text = sibling.text?.toString()
                    if (!text.isNullOrBlank() && !labels.any { text.contains(it, ignoreCase = true) }) {
                        return text
                    }
                }
            }
        }
        return null
    }

    private fun extractJobNumber(root: AccessibilityNodeInfo): String? {
        val jobPattern = Regex("""\d{2}-\d{5}-[A-Z]{2}-[A-Z]{3}""")
        return collectAllText(root).firstNotNullOfOrNull { jobPattern.find(it)?.value }
    }

    private fun collectAllText(node: AccessibilityNodeInfo): List<String> {
        val texts = mutableListOf<String>()
        node.text?.toString()?.let { if (it.isNotBlank()) texts.add(it) }
        for (i in 0 until node.childCount) {
            node.getChild(i)?.let { texts.addAll(collectAllText(it)) }
        }
        return texts
    }

    private fun categorizeEquipment(text: String): String? {
        val t = text.lowercase()
        return when {
            t.contains("dehu") || t.contains("desiccant") -> "DEHUMIDIFIERS"
            t.contains("fan") || t.contains("air mover") || t.contains("axial") -> "FANS"
            t.contains("panel") || t.contains("power") -> "POWER PANEL"
            t.contains("inject") -> "INJECTION DRYER"
            t.contains("hardwood") || t.contains("mat") -> "HARDWOOD MAT SYSTEM"
            else -> null
        }
    }
}

data class JobData(
    val jobNumber: String? = null,
    val address: String? = null,
    val owner: String? = null,
    val yearBuilt: String? = null,
    val claimNumber: String? = null
) {
    fun isEmpty() = listOf(jobNumber, address, owner, yearBuilt, claimNumber).all { it == null }

    fun toDisplayString(): String = buildString {
        jobNumber?.let { appendLine("JOB: $it") }
        address?.let { appendLine("ADDRESS: $it") }
        owner?.let { appendLine("OWNER: $it") }
        yearBuilt?.let { appendLine("YEAR BUILT: $it") }
        claimNumber?.let { appendLine("CLAIM: $it") }
    }.trim()
}
