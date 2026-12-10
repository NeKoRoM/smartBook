package androidx.compose.foundation;

import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.compose.p005ui.input.key.KeyEventType;
import androidx.compose.p005ui.input.key.KeyEvent_androidKt;
import androidx.compose.p005ui.input.key.Key_androidKt;
import androidx.compose.p005ui.node.DelegatableNode;
import androidx.compose.p005ui.node.DelegatableNode_androidKt;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0005\u001a\u00020\u0001*\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006\"\u001a\u0010\u000b\u001a\u00020\u00078\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\n\"\u0018\u0010\u000f\u001a\u00020\u0001*\u00020\f8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e\"\u0018\u0010\u0011\u001a\u00020\u0001*\u00020\f8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u000e\"\u0018\u0010\u0013\u001a\u00020\u0001*\u00020\f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u000e¨\u0006\u0014"}, m150671d2 = {"Landroidx/compose/ui/node/DelegatableNode;", "", "c", "(Landroidx/compose/ui/node/DelegatableNode;)Z", "Landroid/view/View;", "e", "(Landroid/view/View;)Z", "", "a", "J", "()J", "TapIndicationDelay", "Landroidx/compose/ui/input/key/KeyEvent;", "f", "(Landroid/view/KeyEvent;)Z", "isPress", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "isClick", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "isEnter", "foundation_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class Clickable_androidKt {

    /* JADX INFO: renamed from: a */
    private static final long f5731a = ViewConfiguration.getTapTimeout();

    /* JADX INFO: renamed from: a */
    public static final long m3972a() {
        return f5731a;
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m3973b(KeyEvent keyEvent) {
        return KeyEventType.m19198f(KeyEvent_androidKt.m19206b(keyEvent), KeyEventType.INSTANCE.m19203b()) && m3975d(keyEvent);
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m3974c(DelegatableNode delegatableNode) {
        return m3976e(DelegatableNode_androidKt.m19998a(delegatableNode));
    }

    /* JADX INFO: renamed from: d */
    private static final boolean m3975d(KeyEvent keyEvent) {
        int iM19218b = Key_androidKt.m19218b(KeyEvent_androidKt.m19205a(keyEvent));
        return iM19218b == 23 || iM19218b == 66 || iM19218b == 160;
    }

    /* JADX INFO: renamed from: e */
    private static final boolean m3976e(View view) {
        ViewParent parent = view.getParent();
        while (parent != null && (parent instanceof ViewGroup)) {
            ViewGroup viewGroup = (ViewGroup) parent;
            if (viewGroup.shouldDelayChildPressedState()) {
                return true;
            }
            parent = viewGroup.getParent();
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public static final boolean m3977f(KeyEvent keyEvent) {
        return KeyEventType.m19198f(KeyEvent_androidKt.m19206b(keyEvent), KeyEventType.INSTANCE.m19202a()) && m3975d(keyEvent);
    }
}
