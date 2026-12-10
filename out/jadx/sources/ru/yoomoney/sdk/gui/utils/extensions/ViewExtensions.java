package ru.yoomoney.sdk.gui.utils.extensions;

import android.content.res.ColorStateList;
import android.graphics.RectF;
import android.graphics.drawable.RippleDrawable;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.core.content.ContextCompat;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import ru.yoomoney.sdk.gui.gui.R;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\n\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0004\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0004\u0010\u0003\u001a\u0019\u0010\b\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\t\u001a\u0019\u0010\f\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\r\u001a\u0011\u0010\u000e\u001a\u00020\u0007*\u00020\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0011\u0010\u0010\u001a\u00020\u0007*\u00020\u0000¢\u0006\u0004\b\u0010\u0010\u000f\u001a\u001f\u0010\u0013\u001a\u00020\u0007*\u00020\u00002\n\b\u0003\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0007¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u0019\u0010\u0016\u001a\u00020\u0011*\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u0011¢\u0006\u0004\b\u0016\u0010\u0017\"\u0015\u0010\u001a\u001a\u00020\n*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, m150671d2 = {"Landroid/view/View;", "Landroid/graphics/RectF;", "c", "(Landroid/view/View;)Landroid/graphics/RectF;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "", "g", "(Landroid/view/View;Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;)V", "", "visible", "h", "(Landroid/view/View;Z)V", "i", "(Landroid/view/View;)V", "e", "", "color", "a", "(Landroid/view/View;Ljava/lang/Integer;)V", "res", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroid/view/View;I)I", "f", "(Landroid/view/View;)Z", "isGone", "ru.yoomoney.sdk.gui.ui-lib"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
@JvmName
public final class ViewExtensions {
    /* JADX INFO: renamed from: a */
    public static final void m166271a(View view, Integer num) {
        Intrinsics.m151744j(view, "<this>");
        if (DeviceUtilKt.m166256a()) {
            view.setBackground(new RippleDrawable(ColorStateList.valueOf(num != null ? num.intValue() : ContextCompat.getColor(view.getContext(), R.color.f189813e)), view.getBackground(), null));
        }
    }

    /* JADX INFO: renamed from: b */
    public static final RectF m166272b(View view) {
        Intrinsics.m151744j(view, "<this>");
        int[] iArr = new int[2];
        view.getLocationInWindow(iArr);
        int i3 = iArr[0];
        return new RectF(i3, iArr[1], i3 + view.getMeasuredWidth(), iArr[1] + view.getMeasuredHeight());
    }

    /* JADX INFO: renamed from: c */
    public static final RectF m166273c(View view) {
        Intrinsics.m151744j(view, "<this>");
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        int i3 = iArr[0];
        return new RectF(i3, iArr[1], i3 + view.getMeasuredWidth(), iArr[1] + view.getMeasuredHeight());
    }

    /* JADX INFO: renamed from: d */
    public static final int m166274d(View view, int i3) {
        Intrinsics.m151744j(view, "<this>");
        return view.getContext().getResources().getDimensionPixelOffset(i3);
    }

    /* JADX INFO: renamed from: e */
    public static final void m166275e(View view) {
        Intrinsics.m151744j(view, "<this>");
        m166278h(view, false);
    }

    /* JADX INFO: renamed from: f */
    public static final boolean m166276f(View view) {
        Intrinsics.m151744j(view, "<this>");
        return view.getVisibility() == 8;
    }

    /* JADX INFO: renamed from: g */
    public static final void m166277g(View view, ViewTreeObserver.OnGlobalLayoutListener listener) {
        Intrinsics.m151744j(view, "<this>");
        Intrinsics.m151744j(listener, "listener");
        view.getViewTreeObserver().removeOnGlobalLayoutListener(listener);
    }

    /* JADX INFO: renamed from: h */
    public static final void m166278h(View view, boolean z2) {
        Intrinsics.m151744j(view, "<this>");
        view.setVisibility(z2 ? 0 : 8);
    }

    /* JADX INFO: renamed from: i */
    public static final void m166279i(View view) {
        Intrinsics.m151744j(view, "<this>");
        m166278h(view, true);
    }
}
