package ru.yoomoney.sdk.kassa.payments.utils;

import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.style.URLSpan;
import androidx.core.text.HtmlCompat;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.utils.l */
/* JADX INFO: loaded from: classes9.dex */
public final class C27877l {
    /* JADX INFO: renamed from: a */
    public static final SpannableStringBuilder m167201a(String htmlText, Function1 action) {
        Intrinsics.m151744j(htmlText, "htmlText");
        Intrinsics.m151744j(action, "action");
        Spanned spannedM27576a = HtmlCompat.m27576a(htmlText, 0);
        Intrinsics.m151743i(spannedM27576a, "fromHtml(htmlText, HtmlC…at.FROM_HTML_MODE_LEGACY)");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(spannedM27576a);
        URLSpan[] urls = (URLSpan[]) spannableStringBuilder.getSpans(0, spannedM27576a.length(), URLSpan.class);
        Intrinsics.m151743i(urls, "urls");
        for (URLSpan span : urls) {
            Intrinsics.m151743i(span, "span");
            Intrinsics.m151744j(spannableStringBuilder, "<this>");
            Intrinsics.m151744j(span, "span");
            Intrinsics.m151744j(action, "action");
            spannableStringBuilder.setSpan(new C27876k(action, span), spannableStringBuilder.getSpanStart(span), spannableStringBuilder.getSpanEnd(span), spannableStringBuilder.getSpanFlags(span));
            spannableStringBuilder.removeSpan(span);
        }
        return spannableStringBuilder;
    }
}
