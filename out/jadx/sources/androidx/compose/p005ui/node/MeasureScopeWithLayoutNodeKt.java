package androidx.compose.p005ui.node;

import androidx.compose.p005ui.layout.IntrinsicMeasureScope;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a#\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0013\u0010\b\u001a\u00020\u0007*\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m150671d2 = {"Landroidx/compose/ui/layout/IntrinsicMeasureScope;", "scope", "", "Landroidx/compose/ui/layout/Measurable;", "a", "(Landroidx/compose/ui/layout/IntrinsicMeasureScope;)Ljava/util/List;", "Landroidx/compose/ui/node/LayoutNode;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/ui/node/LayoutNode;)Z", "ui_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class MeasureScopeWithLayoutNodeKt {

    @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f28529a;

        static {
            int[] iArr = new int[LayoutNode.LayoutState.values().length];
            try {
                iArr[LayoutNode.LayoutState.LookaheadMeasuring.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LayoutNode.LayoutState.LookaheadLayingOut.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[LayoutNode.LayoutState.Measuring.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[LayoutNode.LayoutState.LayingOut.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[LayoutNode.LayoutState.Idle.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f28529a = iArr;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final List m20473a(IntrinsicMeasureScope intrinsicMeasureScope) {
        Intrinsics.m151742h(intrinsicMeasureScope, "null cannot be cast to non-null type androidx.compose.ui.node.MeasureScopeWithLayoutNode");
        LayoutNode layoutNode = ((MeasureScopeWithLayoutNode) intrinsicMeasureScope).getLayoutNode();
        boolean zM20474b = m20474b(layoutNode);
        List listM20176N = layoutNode.m20176N();
        ArrayList arrayList = new ArrayList(listM20176N.size());
        int size = listM20176N.size();
        for (int i3 = 0; i3 < size; i3++) {
            LayoutNode layoutNode2 = (LayoutNode) listM20176N.get(i3);
            arrayList.add(zM20474b ? layoutNode2.m20154F() : layoutNode2.m20156G());
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: b */
    private static final boolean m20474b(LayoutNode layoutNode) {
        int i3 = WhenMappings.f28529a[layoutNode.m20194X().ordinal()];
        if (i3 == 1 || i3 == 2) {
            return true;
        }
        if (i3 == 3 || i3 == 4) {
            return false;
        }
        if (i3 != 5) {
            throw new NoWhenBranchMatchedException();
        }
        LayoutNode layoutNodeM20224p0 = layoutNode.m20224p0();
        if (layoutNodeM20224p0 != null) {
            return m20474b(layoutNodeM20224p0);
        }
        throw new IllegalArgumentException("no parent for idle node");
    }
}
