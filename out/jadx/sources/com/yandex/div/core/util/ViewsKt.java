package com.yandex.div.core.util;

import android.os.Build;
import android.view.View;
import androidx.core.view.ViewCompat;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntProgression;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\t\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a#\u0010\b\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\b\u0010\t\u001a\u0013\u0010\u000b\u001a\u00020\n*\u00020\u0000H\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a\u0015\u0010\r\u001a\u0004\u0018\u00010\u0000*\u00020\u0000H\u0002¢\u0006\u0004\b\r\u0010\u000e\"\u0015\u0010\u0010\u001a\u00020\u0001*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0003\"\u0018\u0010\u0012\u001a\u00020\u0001*\u00020\u00008@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0003¨\u0006\u0013"}, m150671d2 = {"Landroid/view/View;", "", "f", "(Landroid/view/View;)Z", "", "start", "count", "Lkotlin/ranges/IntProgression;", "c", "(Landroid/view/View;II)Lkotlin/ranges/IntProgression;", "", "g", "(Landroid/view/View;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroid/view/View;)Landroid/view/View;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "isActuallyLaidOut", "e", "isHierarchyLaidOut", "div_release"}, m150672k = 2, m150673mv = {1, 5, 1}, m150675xi = 48)
@SourceDebugExtension
public final class ViewsKt {
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final View m120818b(View view) {
        View view2 = null;
        while (view != null) {
            if (!m120820d(view) || view.isLayoutRequested()) {
                view2 = view;
            }
            Object parent = view.getParent();
            view = parent instanceof View ? (View) parent : null;
        }
        return view2;
    }

    /* JADX INFO: renamed from: c */
    public static final IntProgression m120819c(View view, int i3, int i4) {
        Intrinsics.m151744j(view, "<this>");
        int i5 = i4 + i3;
        return m120822f(view) ? RangesKt.m151917r(i5 - 1, i3) : RangesKt.m151920u(i3, i5);
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m120820d(View view) {
        Intrinsics.m151744j(view, "<this>");
        return view.getWidth() > 0 || view.getHeight() > 0;
    }

    /* JADX INFO: renamed from: e */
    public static final boolean m120821e(View view) {
        Intrinsics.m151744j(view, "<this>");
        return m120818b(view) == null;
    }

    /* JADX INFO: renamed from: f */
    public static final boolean m120822f(View view) {
        Intrinsics.m151744j(view, "<this>");
        return ViewCompat.m27870F(view) == 1;
    }

    /* JADX INFO: renamed from: g */
    public static final void m120823g(View view) {
        Intrinsics.m151744j(view, "<this>");
        view.setFocusable(true);
        view.setFocusableInTouchMode(true);
        if (Build.VERSION.SDK_INT >= 26) {
            view.setDefaultFocusHighlightEnabled(false);
        }
    }
}
