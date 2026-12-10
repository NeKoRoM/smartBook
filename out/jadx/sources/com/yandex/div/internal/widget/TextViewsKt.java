package com.yandex.div.internal.widget;

import android.os.Build;
import android.widget.TextView;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0007\u001a\u001d\u0010\u0003\u001a\u00020\u0001*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001b\u0010\u0006\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0006\u0010\u0004\u001a\u000f\u0010\b\u001a\u00020\u0007H\u0001¢\u0006\u0004\b\b\u0010\t\u001a\u0013\u0010\n\u001a\u00020\u0007*\u00020\u0000H\u0000¢\u0006\u0004\b\n\u0010\u000b\"\u0018\u0010\u000f\u001a\u00020\f*\u00020\u00008@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e\"\u0018\u0010\u0012\u001a\u00020\u0001*\u00020\u00008@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m150671d2 = {"Landroid/widget/TextView;", "", "lines", "f", "(Landroid/widget/TextView;I)I", "vertical", "e", "", "a", "()Z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroid/widget/TextView;)Z", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroid/widget/TextView;)F", "fontHeight", "c", "(Landroid/widget/TextView;)I", "fontHeightInt", "div_release"}, m150672k = 2, m150673mv = {1, 5, 1}, m150675xi = 48)
public final class TextViewsKt {
    /* JADX INFO: renamed from: a */
    public static final boolean m123771a() {
        return Build.VERSION.SDK_INT >= 26;
    }

    /* JADX INFO: renamed from: b */
    public static final float m123772b(TextView textView) {
        Intrinsics.m151744j(textView, "<this>");
        return textView.getPaint().getFontMetrics(null);
    }

    /* JADX INFO: renamed from: c */
    public static final int m123773c(TextView textView) {
        Intrinsics.m151744j(textView, "<this>");
        return textView.getPaint().getFontMetricsInt(null);
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m123774d(TextView textView) {
        Intrinsics.m151744j(textView, "<this>");
        return m123771a() && textView.getHyphenationFrequency() != 0;
    }

    /* JADX INFO: renamed from: e */
    public static final int m123775e(TextView textView, int i3) {
        Intrinsics.m151744j(textView, "<this>");
        if (textView.getLayout() == null) {
            return 0;
        }
        return textView.getLayout().getLineForVertical(i3);
    }

    /* JADX INFO: renamed from: f */
    public static final int m123776f(TextView textView, int i3) {
        Intrinsics.m151744j(textView, "<this>");
        if (textView.getLayout() == null) {
            return 0;
        }
        if (i3 > 0 && i3 <= textView.getLayout().getLineCount()) {
            return textView.getLayout().getLineTop(i3) - textView.getLayout().getLineTop(0);
        }
        return textView.getLayout().getHeight();
    }
}
