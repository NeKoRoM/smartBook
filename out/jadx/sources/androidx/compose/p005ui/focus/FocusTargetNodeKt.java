package androidx.compose.p005ui.focus;

import androidx.compose.p005ui.node.DelegatableNodeKt;
import androidx.compose.p005ui.node.LayoutNode;
import androidx.compose.p005ui.node.NodeCoordinator;
import androidx.compose.p005ui.node.Owner;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0005\u001a\u00020\u0004*\u00020\u0000H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\"\u001a\u0010\b\u001a\u0004\u0018\u00010\u0001*\u00020\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0003¨\u0006\t"}, m150671d2 = {"Landroidx/compose/ui/focus/FocusTargetNode;", "Landroidx/compose/ui/focus/FocusTransactionManager;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroidx/compose/ui/focus/FocusTargetNode;)Landroidx/compose/ui/focus/FocusTransactionManager;", "", "c", "(Landroidx/compose/ui/focus/FocusTargetNode;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "focusTransactionManager", "ui_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class FocusTargetNodeKt {
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final FocusTransactionManager m17356b(FocusTargetNode focusTargetNode) {
        LayoutNode layoutNode;
        Owner owner;
        FocusOwner focusOwner;
        NodeCoordinator coordinator = focusTargetNode.getNode().getCoordinator();
        if (coordinator == null || (layoutNode = coordinator.getLayoutNode()) == null || (owner = layoutNode.getOwner()) == null || (focusOwner = owner.getFocusOwner()) == null) {
            return null;
        }
        return focusOwner.getFocusTransactionManager();
    }

    /* JADX INFO: renamed from: c */
    public static final void m17357c(FocusTargetNode focusTargetNode) {
        DelegatableNodeKt.m19997n(focusTargetNode).getFocusOwner().mo17250j(focusTargetNode);
    }

    /* JADX INFO: renamed from: d */
    public static final FocusTransactionManager m17358d(FocusTargetNode focusTargetNode) {
        return DelegatableNodeKt.m19997n(focusTargetNode).getFocusOwner().getFocusTransactionManager();
    }
}
