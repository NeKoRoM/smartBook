package androidx.compose.p005ui.node;

import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.geometry.Rect;
import androidx.compose.p005ui.layout.LayoutCoordinatesKt;
import androidx.compose.p005ui.semantics.SemanticsActions;
import androidx.compose.p005ui.semantics.SemanticsConfiguration;
import androidx.compose.p005ui.semantics.SemanticsConfigurationKt;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u001b\u0010\b\u001a\u00020\u0007*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\b\u0010\t\"\u0018\u0010\u0006\u001a\u00020\u0005*\u00020\n8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, m150671d2 = {"Landroidx/compose/ui/node/SemanticsModifierNode;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/ui/node/SemanticsModifierNode;)V", "Landroidx/compose/ui/Modifier$Node;", "", "useMinimumTouchTarget", "Landroidx/compose/ui/geometry/Rect;", "c", "(Landroidx/compose/ui/Modifier$Node;Z)Landroidx/compose/ui/geometry/Rect;", "Landroidx/compose/ui/semantics/SemanticsConfiguration;", "a", "(Landroidx/compose/ui/semantics/SemanticsConfiguration;)Z", "ui_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class SemanticsModifierNodeKt {
    /* JADX INFO: renamed from: a */
    public static final boolean m20725a(SemanticsConfiguration semanticsConfiguration) {
        return SemanticsConfigurationKt.m21744a(semanticsConfiguration, SemanticsActions.f29525a.m21715k()) != null;
    }

    /* JADX INFO: renamed from: b */
    public static final void m20726b(SemanticsModifierNode semanticsModifierNode) {
        DelegatableNodeKt.m19996m(semanticsModifierNode).m20166J0();
    }

    /* JADX INFO: renamed from: c */
    public static final Rect m20727c(Modifier.Node node, boolean z2) {
        if (node.getNode().getIsAttached()) {
            return !z2 ? LayoutCoordinatesKt.m19657b(DelegatableNodeKt.m19991h(node, NodeKind.m20631a(8))) : DelegatableNodeKt.m19991h(node, NodeKind.m20631a(8)).m20605e3();
        }
        return Rect.INSTANCE.m17508a();
    }
}
