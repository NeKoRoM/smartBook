package androidx.compose.p005ui.viewinterop;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewParent;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.focus.FocusModifierKt;
import androidx.compose.p005ui.focus.FocusOwner;
import androidx.compose.p005ui.node.DelegatableNodeKt;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0001\u001a\u00020\u0000*\u00020\u0000H\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u0013\u0010\u0005\u001a\u00020\u0004*\u00020\u0003H\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001b\u0010\t\u001a\u00020\b*\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\n\u001a)\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m150671d2 = {"Landroidx/compose/ui/Modifier;", "e", "(Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;", "Landroidx/compose/ui/Modifier$Node;", "Landroid/view/View;", "g", "(Landroidx/compose/ui/Modifier$Node;)Landroid/view/View;", "other", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroid/view/View;Landroid/view/View;)Z", "Landroidx/compose/ui/focus/FocusOwner;", "focusOwner", "hostView", "embeddedView", "Landroid/graphics/Rect;", "f", "(Landroidx/compose/ui/focus/FocusOwner;Landroid/view/View;Landroid/view/View;)Landroid/graphics/Rect;", "ui_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class FocusGroupNode_androidKt {
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final boolean m23793d(View view, View view2) {
        for (ViewParent parent = view2.getParent(); parent != null; parent = parent.getParent()) {
            if (parent == view.getParent()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: e */
    public static final Modifier m23794e(Modifier modifier) {
        return FocusModifierKt.m17237a(FocusModifierKt.m17237a(modifier.mo2732j0(FocusGroupPropertiesElement.f30773b)).mo2732j0(FocusTargetPropertiesElement.f30775b));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static final Rect m23795f(FocusOwner focusOwner, View view, View view2) {
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        int[] iArr2 = new int[2];
        view2.getLocationOnScreen(iArr2);
        androidx.compose.p005ui.geometry.Rect rectMo17254n = focusOwner.mo17254n();
        if (rectMo17254n == null) {
            return null;
        }
        return new Rect((((int) rectMo17254n.m17496o()) + iArr[0]) - iArr2[0], (((int) rectMo17254n.m17499r()) + iArr[1]) - iArr2[1], (((int) rectMo17254n.m17497p()) + iArr[0]) - iArr2[0], (((int) rectMo17254n.m17490i()) + iArr[1]) - iArr2[1]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static final View m23796g(Modifier.Node node) {
        View viewM20184S = DelegatableNodeKt.m19996m(node.getNode()).m20184S();
        if (viewM20184S != null) {
            return viewM20184S;
        }
        throw new IllegalStateException("Could not fetch interop view");
    }
}
