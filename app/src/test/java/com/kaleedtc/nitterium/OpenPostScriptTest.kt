package com.kaleedtc.nitterium

import com.kaleedtc.nitterium.ui.common.openPostFromTextScript
import org.junit.Assert.assertTrue
import org.junit.Test

class OpenPostScriptTest {
    @Test fun textTapFollowsThePostLinkAndLeavesRealControlsAlone() {
        val script = openPostFromTextScript()
        assertTrue(script.contains("nitterTextOpenListenerAttached"))
        assertTrue(script.contains(".quote-text, .tweet-content"))
        assertTrue(script.contains(":scope > a.quote-link, :scope > a.tweet-link"))
        assertTrue(script.contains("node.closest('a, button, input, textarea, select, video, audio, label, summary')"))
        assertTrue(script.contains("!selection.isCollapsed"))
    }
}
