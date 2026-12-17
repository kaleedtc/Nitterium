package com.kaleedtc.nitterium.ui.common

import org.json.JSONObject

/** Never interpolate remote text as JavaScript source. */
internal fun shareTweetScript(url: String): String = """
    (function() {
        var links = document.querySelectorAll('a');
        for (var i = 0; i < links.length; i++) {
            if (links[i].href && links[i].href.includes(${JSONObject.quote(url)})) {
                var tweetItem = links[i].closest('.timeline-item, .main-thread, .reply');
                if (tweetItem) {
                    var contentEl = tweetItem.querySelector('.tweet-content');
                    if (contentEl) return contentEl.innerText;
                }
            }
        }
        return '';
    })()
""".trimIndent()

/**
 * Nitter puts an invisible link over each post and sets the text to capture
 * pointer events, so a tap on the words never reaches that link. Follow the
 * post link unless the tap is on something that already has its own action,
 * or the reader is selecting text.
 */
internal fun openPostFromTextScript(): String = """
    if (!window.nitterTextOpenListenerAttached) {
        document.addEventListener('click', function(e) {
            if (e.defaultPrevented || e.button || e.metaKey || e.ctrlKey || e.shiftKey || e.altKey) return;
            var node = e.target;
            if (!node || !node.closest) return;
            if (node.closest('a, button, input, textarea, select, video, audio, label, summary')) return;
            var selection = window.getSelection && window.getSelection();
            if (selection && !selection.isCollapsed) return;
            var text = node.closest('.quote-text, .tweet-content');
            if (!text) return;
            var card = text.closest('.quote, .timeline-item');
            if (!card) return;
            var link = card.querySelector(':scope > a.quote-link, :scope > a.tweet-link');
            if (!link || !link.href) return;
            window.location.assign(link.href);
        });
        window.nitterTextOpenListenerAttached = true;
    }
""".trimIndent()
