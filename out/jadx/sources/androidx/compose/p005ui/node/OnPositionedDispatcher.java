package androidx.compose.p005ui.node;

import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.runtime.internal.StabilityInferred;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0004\b\u0000\u0018\u0000 \n2\u00020\u0001:\u0001\u0018B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\r\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\bJ\u0015\u0010\u000e\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\bJ\u0015\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0004¢\u0006\u0004\b\u0010\u0010\bJ\r\u0010\u0011\u001a\u00020\u0006¢\u0006\u0004\b\u0011\u0010\u0003R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00040\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0013R \u0010\u0017\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\u0016¨\u0006\u0019"}, m150671d2 = {"Landroidx/compose/ui/node/OnPositionedDispatcher;", "", "<init>", "()V", "Landroidx/compose/ui/node/LayoutNode;", "layoutNode", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/ui/node/LayoutNode;)V", "", "c", "()Z", "node", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "f", "rootNode", "e", "a", "Landroidx/compose/runtime/collection/MutableVector;", "Landroidx/compose/runtime/collection/MutableVector;", "layoutNodes", "", "[Landroidx/compose/ui/node/LayoutNode;", "cachedNodes", "Companion", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class OnPositionedDispatcher {

    /* JADX INFO: renamed from: d */
    public static final int f28633d = 8;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final MutableVector layoutNodes = new MutableVector(new LayoutNode[16], 0);

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private LayoutNode[] cachedNodes;

    /* JADX INFO: renamed from: b */
    private final void m20662b(LayoutNode layoutNode) {
        layoutNode.m20141A();
        int i3 = 0;
        layoutNode.m20158G1(false);
        MutableVector mutableVectorM20238x0 = layoutNode.m20238x0();
        int size = mutableVectorM20238x0.getSize();
        if (size > 0) {
            Object[] content = mutableVectorM20238x0.getContent();
            do {
                m20662b((LayoutNode) content[i3]);
                i3++;
            } while (i3 < size);
        }
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0014  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public final void m20663a() {
        LayoutNode[] layoutNodeArr;
        this.layoutNodes.m16057A(Companion.DepthComparator.f28636b);
        int size = this.layoutNodes.getSize();
        LayoutNode[] layoutNodeArr2 = this.cachedNodes;
        if (layoutNodeArr2 != null) {
            int length = layoutNodeArr2.length;
            layoutNodeArr = layoutNodeArr2;
            if (length < size) {
                layoutNodeArr = new LayoutNode[Math.max(16, this.layoutNodes.getSize())];
            }
        } else {
            layoutNodeArr = new LayoutNode[Math.max(16, this.layoutNodes.getSize())];
        }
        this.cachedNodes = null;
        for (int i3 = 0; i3 < size; i3++) {
            layoutNodeArr[i3] = this.layoutNodes.getContent()[i3];
        }
        this.layoutNodes.m16065h();
        while (true) {
            size--;
            if (-1 >= size) {
                this.cachedNodes = layoutNodeArr;
                return;
            }
            LayoutNode layoutNode = layoutNodeArr[size];
            Intrinsics.m151741g(layoutNode);
            if (layoutNode.getNeedsOnPositionedDispatch()) {
                m20662b(layoutNode);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final boolean m20664c() {
        return this.layoutNodes.m16074q();
    }

    /* JADX INFO: renamed from: d */
    public final void m20665d(LayoutNode node) {
        this.layoutNodes.m16059b(node);
        node.m20158G1(true);
    }

    /* JADX INFO: renamed from: e */
    public final void m20666e(LayoutNode rootNode) {
        this.layoutNodes.m16065h();
        this.layoutNodes.m16059b(rootNode);
        rootNode.m20158G1(true);
    }

    /* JADX INFO: renamed from: f */
    public final void m20667f(LayoutNode node) {
        this.layoutNodes.m16077t(node);
    }
}
