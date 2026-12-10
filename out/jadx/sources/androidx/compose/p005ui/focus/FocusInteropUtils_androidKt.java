package androidx.compose.p005ui.focus;

import android.view.FocusFinder;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.p005ui.geometry.Rect;
import androidx.compose.p005ui.platform.AndroidComposeView;
import androidx.compose.p005ui.unit.LayoutDirection;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.TsExtractor;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u00000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u0000*\u00020\u0002H\u0000ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0019\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\t\u0010\n\u001a\u0013\u0010\r\u001a\u00020\f*\u00020\u000bH\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a'\u0010\u0013\u001a\u00020\u0012*\u00020\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00002\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0000¢\u0006\u0004\b\u0013\u0010\u0014\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0015"}, m150671d2 = {"", "androidDirection", "Landroidx/compose/ui/focus/FocusDirection;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(I)Landroidx/compose/ui/focus/FocusDirection;", "c", "(I)Ljava/lang/Integer;", "androidLayoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "e", "(I)Landroidx/compose/ui/unit/LayoutDirection;", "Landroid/view/View;", "Landroidx/compose/ui/geometry/Rect;", "a", "(Landroid/view/View;)Landroidx/compose/ui/geometry/Rect;", "direction", "Landroid/graphics/Rect;", "rect", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroid/view/View;Ljava/lang/Integer;Landroid/graphics/Rect;)Z", "ui_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class FocusInteropUtils_androidKt {
    /* JADX INFO: renamed from: a */
    public static final Rect m17222a(View view) {
        int[] iArrM17221a = FocusInteropUtils.INSTANCE.m17221a();
        view.getLocationInWindow(iArrM17221a);
        int i3 = iArrM17221a[0];
        return new Rect(i3, iArrM17221a[1], i3 + view.getWidth(), iArrM17221a[1] + view.getHeight());
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m17223b(View view, Integer num, android.graphics.Rect rect) {
        if (num == null) {
            return view.requestFocus();
        }
        if (!(view instanceof ViewGroup)) {
            return view.requestFocus(num.intValue(), rect);
        }
        ViewGroup viewGroup = (ViewGroup) view;
        if (viewGroup.isFocused()) {
            return true;
        }
        if ((!viewGroup.isFocusable() || view.hasFocus()) && !(view instanceof AndroidComposeView)) {
            if (rect != null) {
                View viewFindNextFocusFromRect = FocusFinder.getInstance().findNextFocusFromRect(viewGroup, rect, num.intValue());
                return viewFindNextFocusFromRect != null ? viewFindNextFocusFromRect.requestFocus(num.intValue(), rect) : view.requestFocus(num.intValue(), rect);
            }
            View viewFindNextFocus = FocusFinder.getInstance().findNextFocus(viewGroup, view.hasFocus() ? view.findFocus() : null, num.intValue());
            return viewFindNextFocus != null ? viewFindNextFocus.requestFocus(num.intValue()) : view.requestFocus(num.intValue());
        }
        return view.requestFocus(num.intValue(), rect);
    }

    /* JADX INFO: renamed from: c */
    public static final Integer m17224c(int i3) {
        FocusDirection.Companion companion = FocusDirection.INSTANCE;
        if (FocusDirection.m17201l(i3, companion.m17212h())) {
            return 33;
        }
        if (FocusDirection.m17201l(i3, companion.m17205a())) {
            return Integer.valueOf(TsExtractor.TS_STREAM_TYPE_HDMV_DTS);
        }
        if (FocusDirection.m17201l(i3, companion.m17208d())) {
            return 17;
        }
        if (FocusDirection.m17201l(i3, companion.m17211g())) {
            return 66;
        }
        if (FocusDirection.m17201l(i3, companion.m17209e())) {
            return 2;
        }
        return FocusDirection.m17201l(i3, companion.m17210f()) ? 1 : null;
    }

    /* JADX INFO: renamed from: d */
    public static final FocusDirection m17225d(int i3) {
        if (i3 == 1) {
            return FocusDirection.m17198i(FocusDirection.INSTANCE.m17210f());
        }
        if (i3 == 2) {
            return FocusDirection.m17198i(FocusDirection.INSTANCE.m17209e());
        }
        if (i3 == 17) {
            return FocusDirection.m17198i(FocusDirection.INSTANCE.m17208d());
        }
        if (i3 == 33) {
            return FocusDirection.m17198i(FocusDirection.INSTANCE.m17212h());
        }
        if (i3 == 66) {
            return FocusDirection.m17198i(FocusDirection.INSTANCE.m17211g());
        }
        if (i3 != 130) {
            return null;
        }
        return FocusDirection.m17198i(FocusDirection.INSTANCE.m17205a());
    }

    /* JADX INFO: renamed from: e */
    public static final LayoutDirection m17226e(int i3) {
        if (i3 == 0) {
            return LayoutDirection.Ltr;
        }
        if (i3 != 1) {
            return null;
        }
        return LayoutDirection.Rtl;
    }
}
