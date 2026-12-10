package androidx.compose.foundation.relocation;

import android.view.View;
import androidx.compose.p005ui.geometry.Rect;
import androidx.compose.p005ui.layout.LayoutCoordinates;
import androidx.compose.p005ui.layout.LayoutCoordinatesKt;
import androidx.compose.p005ui.node.DelegatableNode;
import androidx.compose.p005ui.node.DelegatableNode_androidKt;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m150671d2 = {"Landroidx/compose/ui/node/DelegatableNode;", "Landroidx/compose/foundation/relocation/BringIntoViewParent;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/ui/node/DelegatableNode;)Landroidx/compose/foundation/relocation/BringIntoViewParent;", "Landroidx/compose/ui/geometry/Rect;", "Landroid/graphics/Rect;", "c", "(Landroidx/compose/ui/geometry/Rect;)Landroid/graphics/Rect;", "foundation_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class BringIntoViewResponder_androidKt {
    /* JADX INFO: renamed from: b */
    public static final BringIntoViewParent m6824b(final DelegatableNode delegatableNode) {
        return new BringIntoViewParent() { // from class: androidx.compose.foundation.relocation.BringIntoViewResponder_androidKt$defaultBringIntoViewParent$1
            @Override // androidx.compose.foundation.relocation.BringIntoViewParent
            /* JADX INFO: renamed from: U0 */
            public final Object mo6800U0(LayoutCoordinates layoutCoordinates, Function0 function0, Continuation continuation) {
                View viewM19998a = DelegatableNode_androidKt.m19998a(delegatableNode);
                long jM19660e = LayoutCoordinatesKt.m19660e(layoutCoordinates);
                Rect rect = (Rect) function0.invoke();
                Rect rectM17483B = rect != null ? rect.m17483B(jM19660e) : null;
                if (rectM17483B != null) {
                    viewM19998a.requestRectangleOnScreen(BringIntoViewResponder_androidKt.m6825c(rectM17483B), false);
                }
                return Unit.f175455a;
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final android.graphics.Rect m6825c(Rect rect) {
        return new android.graphics.Rect((int) rect.m17496o(), (int) rect.m17499r(), (int) rect.m17497p(), (int) rect.m17490i());
    }
}
