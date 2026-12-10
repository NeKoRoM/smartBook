package androidx.compose.p005ui.node;

import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.internal.InlineClassHelperKt;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.runtime.internal.StabilityInferred;
import com.json.C13832nb;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes4.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001:\u0002cdB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJG\u0010\u0019\u001a\u00060\u0018R\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00102\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001e\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJC\u0010!\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u00102\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010 \u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b!\u0010\"J\u0017\u0010$\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\u0006H\u0002¢\u0006\u0004\b$\u0010\u000bJ\u0017\u0010%\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\u0006H\u0002¢\u0006\u0004\b%\u0010\u000bJ\u001f\u0010(\u001a\u00020\u00062\u0006\u0010&\u001a\u00020\u00132\u0006\u0010'\u001a\u00020\u0006H\u0002¢\u0006\u0004\b(\u0010)J\u001f\u0010*\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\u00062\u0006\u0010'\u001a\u00020\u0006H\u0002¢\u0006\u0004\b*\u0010+J'\u0010.\u001a\u00020\f2\u0006\u0010,\u001a\u00020\u00132\u0006\u0010-\u001a\u00020\u00132\u0006\u0010#\u001a\u00020\u0006H\u0002¢\u0006\u0004\b.\u0010/J\u0017\u00102\u001a\u00020\f2\u0006\u00101\u001a\u000200H\u0000¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u00020\fH\u0000¢\u0006\u0004\b4\u0010\u000eJ\r\u00105\u001a\u00020\f¢\u0006\u0004\b5\u0010\u000eJ\r\u00106\u001a\u00020\f¢\u0006\u0004\b6\u0010\u000eJ\r\u00107\u001a\u00020\f¢\u0006\u0004\b7\u0010\u000eJ\u000f\u00108\u001a\u00020\fH\u0000¢\u0006\u0004\b8\u0010\u000eJ\u000f\u00109\u001a\u00020\fH\u0000¢\u0006\u0004\b9\u0010\u000eJ\u001e\u0010<\u001a\u00020\u00162\n\u0010;\u001a\u0006\u0012\u0002\b\u00030:H\u0000ø\u0001\u0000¢\u0006\u0004\b<\u0010=J\u0017\u0010?\u001a\u00020\u00162\u0006\u0010>\u001a\u00020\u0010H\u0000¢\u0006\u0004\b?\u0010=J\u000f\u0010A\u001a\u00020@H\u0016¢\u0006\u0004\bA\u0010BR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bC\u0010D\u001a\u0004\b1\u0010ER\u001a\u0010K\u001a\u00020F8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bG\u0010H\u001a\u0004\bI\u0010JR$\u0010Q\u001a\u00020\u001c2\u0006\u0010L\u001a\u00020\u001c8\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\bM\u0010N\u001a\u0004\bO\u0010PR\u001a\u0010 \u001a\u00020\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\bR\u0010S\u001a\u0004\bT\u0010\bR$\u0010\u000f\u001a\u00020\u00062\u0006\u0010L\u001a\u00020\u00068\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\bU\u0010S\u001a\u0004\bV\u0010\bR\u001e\u0010Y\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u0010XR\u001e\u0010Z\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010XR\u001c\u0010\\\u001a\b\u0018\u00010\u0018R\u00020\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010[R\u0018\u0010`\u001a\u0004\u0018\u00010]8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010_R\u0014\u0010b\u001a\u00020\u00108BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b^\u0010a\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006e"}, m150671d2 = {"Landroidx/compose/ui/node/NodeChain;", "", "Landroidx/compose/ui/node/LayoutNode;", "layoutNode", "<init>", "(Landroidx/compose/ui/node/LayoutNode;)V", "Landroidx/compose/ui/Modifier$Node;", "u", "()Landroidx/compose/ui/Modifier$Node;", "paddedHead", "D", "(Landroidx/compose/ui/Modifier$Node;)Landroidx/compose/ui/Modifier$Node;", "", "B", "()V", TtmlNode.TAG_HEAD, "", "offset", "Landroidx/compose/runtime/collection/MutableVector;", "Landroidx/compose/ui/Modifier$Element;", "before", "after", "", "shouldAttachOnInsert", "Landroidx/compose/ui/node/NodeChain$Differ;", "j", "(Landroidx/compose/ui/Modifier$Node;ILandroidx/compose/runtime/collection/MutableVector;Landroidx/compose/runtime/collection/MutableVector;Z)Landroidx/compose/ui/node/NodeChain$Differ;", "start", "Landroidx/compose/ui/node/NodeCoordinator;", "coordinator", "v", "(Landroidx/compose/ui/Modifier$Node;Landroidx/compose/ui/node/NodeCoordinator;)V", "tail", "A", "(ILandroidx/compose/runtime/collection/MutableVector;Landroidx/compose/runtime/collection/MutableVector;Landroidx/compose/ui/Modifier$Node;Z)V", "node", "h", "w", "element", "parent", "g", "(Landroidx/compose/ui/Modifier$Element;Landroidx/compose/ui/Modifier$Node;)Landroidx/compose/ui/Modifier$Node;", "r", "(Landroidx/compose/ui/Modifier$Node;Landroidx/compose/ui/Modifier$Node;)Landroidx/compose/ui/Modifier$Node;", "prev", "next", "F", "(Landroidx/compose/ui/Modifier$Element;Landroidx/compose/ui/Modifier$Element;Landroidx/compose/ui/Modifier$Node;)V", "Landroidx/compose/ui/Modifier;", "m", "E", "(Landroidx/compose/ui/Modifier;)V", "x", "C", "s", "y", "t", "z", "Landroidx/compose/ui/node/NodeKind;", "type", CampaignEx.JSON_KEY_AD_Q, "(I)Z", "mask", TtmlNode.TAG_P, "", "toString", "()Ljava/lang/String;", "a", "Landroidx/compose/ui/node/LayoutNode;", "()Landroidx/compose/ui/node/LayoutNode;", "Landroidx/compose/ui/node/InnerNodeCoordinator;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/compose/ui/node/InnerNodeCoordinator;", "l", "()Landroidx/compose/ui/node/InnerNodeCoordinator;", "innerCoordinator", "<set-?>", "c", "Landroidx/compose/ui/node/NodeCoordinator;", C13832nb.f102296q, "()Landroidx/compose/ui/node/NodeCoordinator;", "outerCoordinator", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Landroidx/compose/ui/Modifier$Node;", "o", "e", CampaignEx.JSON_KEY_AD_K, "f", "Landroidx/compose/runtime/collection/MutableVector;", "current", "buffer", "Landroidx/compose/ui/node/NodeChain$Differ;", "cachedDiffer", "Landroidx/compose/ui/node/NodeChain$Logger;", "i", "Landroidx/compose/ui/node/NodeChain$Logger;", "logger", "()I", "aggregateChildKindSet", "Differ", "Logger", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class NodeChain {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final LayoutNode layoutNode;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final InnerNodeCoordinator innerCoordinator;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private NodeCoordinator outerCoordinator;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Modifier.Node tail;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private Modifier.Node head;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private MutableVector current;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private MutableVector buffer;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private Differ cachedDiffer;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private Logger logger;

    @Metadata(m150670d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u001c\b\u0082\u0004\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0018\u0010\u0017R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\u0014R(\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R(\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\"\u001a\u0004\b'\u0010$\"\u0004\b(\u0010&R\"\u0010\u000b\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-¨\u0006."}, m150671d2 = {"Landroidx/compose/ui/node/NodeChain$Differ;", "Landroidx/compose/ui/node/DiffCallback;", "Landroidx/compose/ui/Modifier$Node;", "node", "", "offset", "Landroidx/compose/runtime/collection/MutableVector;", "Landroidx/compose/ui/Modifier$Element;", "before", "after", "", "shouldAttachOnInsert", "<init>", "(Landroidx/compose/ui/node/NodeChain;Landroidx/compose/ui/Modifier$Node;ILandroidx/compose/runtime/collection/MutableVector;Landroidx/compose/runtime/collection/MutableVector;Z)V", "oldIndex", "newIndex", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(II)Z", "", "c", "(I)V", "atIndex", "a", "(II)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Landroidx/compose/ui/Modifier$Node;", "getNode", "()Landroidx/compose/ui/Modifier$Node;", "g", "(Landroidx/compose/ui/Modifier$Node;)V", "I", "getOffset", "()I", "h", "Landroidx/compose/runtime/collection/MutableVector;", "getBefore", "()Landroidx/compose/runtime/collection/MutableVector;", "f", "(Landroidx/compose/runtime/collection/MutableVector;)V", "getAfter", "e", "Z", "getShouldAttachOnInsert", "()Z", "i", "(Z)V", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    @SourceDebugExtension
    private final class Differ implements DiffCallback {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private Modifier.Node node;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private int offset;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private MutableVector before;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private MutableVector after;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        private boolean shouldAttachOnInsert;

        public Differ(Modifier.Node node, int i3, MutableVector mutableVector, MutableVector mutableVector2, boolean z2) {
            this.node = node;
            this.offset = i3;
            this.before = mutableVector;
            this.after = mutableVector2;
            this.shouldAttachOnInsert = z2;
        }

        @Override // androidx.compose.p005ui.node.DiffCallback
        /* JADX INFO: renamed from: a */
        public void mo20022a(int atIndex, int oldIndex) {
            Modifier.Node child = this.node.getChild();
            Intrinsics.m151741g(child);
            Logger logger = NodeChain.this.logger;
            if (logger != null) {
                MutableVector mutableVector = this.before;
                logger.m20534d(oldIndex, (Modifier.Element) mutableVector.getContent()[this.offset + oldIndex], child);
            }
            if ((NodeKind.m20631a(2) & child.getKindSet()) != 0) {
                NodeCoordinator coordinator = child.getCoordinator();
                Intrinsics.m151741g(coordinator);
                NodeCoordinator nodeCoordinatorM20617t2 = coordinator.getWrappedBy();
                NodeCoordinator nodeCoordinatorM20616s2 = coordinator.getWrapped();
                Intrinsics.m151741g(nodeCoordinatorM20616s2);
                if (nodeCoordinatorM20617t2 != null) {
                    nodeCoordinatorM20617t2.m20596X2(nodeCoordinatorM20616s2);
                }
                nodeCoordinatorM20616s2.m20598Y2(nodeCoordinatorM20617t2);
                NodeChain.this.m20510v(this.node, nodeCoordinatorM20616s2);
            }
            this.node = NodeChain.this.m20505h(child);
        }

        @Override // androidx.compose.p005ui.node.DiffCallback
        /* JADX INFO: renamed from: b */
        public boolean mo20023b(int oldIndex, int newIndex) {
            return NodeChainKt.m20539d((Modifier.Element) this.before.getContent()[this.offset + oldIndex], (Modifier.Element) this.after.getContent()[this.offset + newIndex]) != 0;
        }

        @Override // androidx.compose.p005ui.node.DiffCallback
        /* JADX INFO: renamed from: c */
        public void mo20024c(int newIndex) {
            int i3 = this.offset + newIndex;
            Modifier.Node node = this.node;
            this.node = NodeChain.this.m20504g((Modifier.Element) this.after.getContent()[i3], node);
            Logger logger = NodeChain.this.logger;
            if (logger != null) {
                logger.m20531a(i3, i3, (Modifier.Element) this.after.getContent()[i3], node, this.node);
            }
            if (!this.shouldAttachOnInsert) {
                this.node.m16960k2(true);
                return;
            }
            Modifier.Node child = this.node.getChild();
            Intrinsics.m151741g(child);
            NodeCoordinator coordinator = child.getCoordinator();
            Intrinsics.m151741g(coordinator);
            LayoutModifierNode layoutModifierNodeM19987d = DelegatableNodeKt.m19987d(this.node);
            if (layoutModifierNodeM19987d != null) {
                LayoutModifierNodeCoordinator layoutModifierNodeCoordinator = new LayoutModifierNodeCoordinator(NodeChain.this.getLayoutNode(), layoutModifierNodeM19987d);
                this.node.mo16966q2(layoutModifierNodeCoordinator);
                NodeChain.this.m20510v(this.node, layoutModifierNodeCoordinator);
                layoutModifierNodeCoordinator.m20598Y2(coordinator.getWrappedBy());
                layoutModifierNodeCoordinator.m20596X2(coordinator);
                coordinator.m20598Y2(layoutModifierNodeCoordinator);
            } else {
                this.node.mo16966q2(coordinator);
            }
            this.node.mo16952Z1();
            this.node.mo16955f2();
            NodeKindKt.m20636a(this.node);
        }

        @Override // androidx.compose.p005ui.node.DiffCallback
        /* JADX INFO: renamed from: d */
        public void mo20025d(int oldIndex, int newIndex) {
            Modifier.Node child = this.node.getChild();
            Intrinsics.m151741g(child);
            this.node = child;
            MutableVector mutableVector = this.before;
            Modifier.Element element = (Modifier.Element) mutableVector.getContent()[this.offset + oldIndex];
            MutableVector mutableVector2 = this.after;
            Modifier.Element element2 = (Modifier.Element) mutableVector2.getContent()[this.offset + newIndex];
            if (Intrinsics.m151739e(element, element2)) {
                Logger logger = NodeChain.this.logger;
                if (logger != null) {
                    int i3 = this.offset;
                    logger.m20535e(i3 + oldIndex, i3 + newIndex, element, element2, this.node);
                    return;
                }
                return;
            }
            NodeChain.this.m20497F(element, element2, this.node);
            Logger logger2 = NodeChain.this.logger;
            if (logger2 != null) {
                int i4 = this.offset;
                logger2.m20532b(i4 + oldIndex, i4 + newIndex, element, element2, this.node);
            }
        }

        /* JADX INFO: renamed from: e */
        public final void m20526e(MutableVector mutableVector) {
            this.after = mutableVector;
        }

        /* JADX INFO: renamed from: f */
        public final void m20527f(MutableVector mutableVector) {
            this.before = mutableVector;
        }

        /* JADX INFO: renamed from: g */
        public final void m20528g(Modifier.Node node) {
            this.node = node;
        }

        /* JADX INFO: renamed from: h */
        public final void m20529h(int i3) {
            this.offset = i3;
        }

        /* JADX INFO: renamed from: i */
        public final void m20530i(boolean z2) {
            this.shouldAttachOnInsert = z2;
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0010\b`\u0018\u00002\u00020\u0001J/\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\n\u0010\u000bJ7\u0010\u000e\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\u000e\u0010\u000fJ7\u0010\u0010\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\u0010\u0010\u000fJ7\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u0007H&¢\u0006\u0004\b\u0015\u0010\u0016J'\u0010\u0017\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\u0017\u0010\u0018ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0019À\u0006\u0001"}, m150671d2 = {"Landroidx/compose/ui/node/NodeChain$Logger;", "", "", "index", "Landroidx/compose/ui/Modifier$Element;", "prev", "next", "Landroidx/compose/ui/Modifier$Node;", "node", "", "c", "(ILandroidx/compose/ui/Modifier$Element;Landroidx/compose/ui/Modifier$Element;Landroidx/compose/ui/Modifier$Node;)V", "oldIndex", "newIndex", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(IILandroidx/compose/ui/Modifier$Element;Landroidx/compose/ui/Modifier$Element;Landroidx/compose/ui/Modifier$Node;)V", "e", "atIndex", "element", "child", "inserted", "a", "(IILandroidx/compose/ui/Modifier$Element;Landroidx/compose/ui/Modifier$Node;Landroidx/compose/ui/Modifier$Node;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(ILandroidx/compose/ui/Modifier$Element;Landroidx/compose/ui/Modifier$Node;)V", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public interface Logger {
        /* JADX INFO: renamed from: a */
        void m20531a(int atIndex, int newIndex, Modifier.Element element, Modifier.Node child, Modifier.Node inserted);

        /* JADX INFO: renamed from: b */
        void m20532b(int oldIndex, int newIndex, Modifier.Element prev, Modifier.Element next, Modifier.Node node);

        /* JADX INFO: renamed from: c */
        void m20533c(int index, Modifier.Element prev, Modifier.Element next, Modifier.Node node);

        /* JADX INFO: renamed from: d */
        void m20534d(int oldIndex, Modifier.Element element, Modifier.Node node);

        /* JADX INFO: renamed from: e */
        void m20535e(int oldIndex, int newIndex, Modifier.Element prev, Modifier.Element next, Modifier.Node node);
    }

    public NodeChain(LayoutNode layoutNode) {
        this.layoutNode = layoutNode;
        InnerNodeCoordinator innerNodeCoordinator = new InnerNodeCoordinator(layoutNode);
        this.innerCoordinator = innerNodeCoordinator;
        this.outerCoordinator = innerNodeCoordinator;
        TailModifierNode tailModifierNodeM20067m3 = innerNodeCoordinator.mo20070r2();
        this.tail = tailModifierNodeM20067m3;
        this.head = tailModifierNodeM20067m3;
    }

    /* JADX INFO: renamed from: A */
    private final void m20494A(int offset, MutableVector before, MutableVector after, Modifier.Node tail, boolean shouldAttachOnInsert) {
        MyersDiffKt.m20486e(before.getSize() - offset, after.getSize() - offset, m20507j(tail, offset, before, after, shouldAttachOnInsert));
        m20495B();
    }

    /* JADX INFO: renamed from: B */
    private final void m20495B() {
        int kindSet = 0;
        for (Modifier.Node parent = this.tail.getParent(); parent != null && parent != NodeChainKt.f28551a; parent = parent.getParent()) {
            kindSet |= parent.getKindSet();
            parent.m16957h2(kindSet);
        }
    }

    /* JADX INFO: renamed from: D */
    private final Modifier.Node m20496D(Modifier.Node paddedHead) {
        if (!(paddedHead == NodeChainKt.f28551a)) {
            InlineClassHelperKt.m19569b("trimChain called on already trimmed chain");
        }
        Modifier.Node child = NodeChainKt.f28551a.getChild();
        if (child == null) {
            child = this.tail;
        }
        child.m16963n2(null);
        NodeChainKt.f28551a.m16959j2(null);
        NodeChainKt.f28551a.m16957h2(-1);
        NodeChainKt.f28551a.mo16966q2(null);
        if (!(child != NodeChainKt.f28551a)) {
            InlineClassHelperKt.m19569b("trimChain did not update the head");
        }
        return child;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: F */
    public final void m20497F(Modifier.Element prev, Modifier.Element next, Modifier.Node node) {
        if ((prev instanceof ModifierNodeElement) && (next instanceof ModifierNodeElement)) {
            NodeChainKt.m20541f((ModifierNodeElement) next, node);
            if (node.getIsAttached()) {
                NodeKindKt.m20640e(node);
                return;
            } else {
                node.m16964o2(true);
                return;
            }
        }
        if (!(node instanceof BackwardsCompatNode)) {
            throw new IllegalStateException("Unknown Modifier.Node type");
        }
        ((BackwardsCompatNode) node).m19942w2(next);
        if (node.getIsAttached()) {
            NodeKindKt.m20640e(node);
        } else {
            node.m16964o2(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public final Modifier.Node m20504g(Modifier.Element element, Modifier.Node parent) {
        Modifier.Node backwardsCompatNode;
        if (element instanceof ModifierNodeElement) {
            backwardsCompatNode = ((ModifierNodeElement) element).mo2836a();
            backwardsCompatNode.m16961l2(NodeKindKt.m20643h(backwardsCompatNode));
        } else {
            backwardsCompatNode = new BackwardsCompatNode(element);
        }
        if (backwardsCompatNode.getIsAttached()) {
            InlineClassHelperKt.m19569b("A ModifierNodeElement cannot return an already attached node from create() ");
        }
        backwardsCompatNode.m16960k2(true);
        return m20508r(backwardsCompatNode, parent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public final Modifier.Node m20505h(Modifier.Node node) {
        if (node.getIsAttached()) {
            NodeKindKt.m20639d(node);
            node.mo16956g2();
            node.mo16953a2();
        }
        return m20511w(node);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public final int m20506i() {
        return this.head.getAggregateChildKindSet();
    }

    /* JADX INFO: renamed from: j */
    private final Differ m20507j(Modifier.Node head, int offset, MutableVector before, MutableVector after, boolean shouldAttachOnInsert) {
        Differ differ = this.cachedDiffer;
        if (differ == null) {
            Differ differ2 = new Differ(head, offset, before, after, shouldAttachOnInsert);
            this.cachedDiffer = differ2;
            return differ2;
        }
        differ.m20528g(head);
        differ.m20529h(offset);
        differ.m20527f(before);
        differ.m20526e(after);
        differ.m20530i(shouldAttachOnInsert);
        return differ;
    }

    /* JADX INFO: renamed from: r */
    private final Modifier.Node m20508r(Modifier.Node node, Modifier.Node parent) {
        Modifier.Node child = parent.getChild();
        if (child != null) {
            child.m16963n2(node);
            node.m16959j2(child);
        }
        parent.m16959j2(node);
        node.m16963n2(parent);
        return node;
    }

    /* JADX INFO: renamed from: u */
    private final Modifier.Node m20509u() {
        if (!(this.head != NodeChainKt.f28551a)) {
            InlineClassHelperKt.m19569b("padChain called on already padded chain");
        }
        Modifier.Node node = this.head;
        node.m16963n2(NodeChainKt.f28551a);
        NodeChainKt.f28551a.m16959j2(node);
        return NodeChainKt.f28551a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: v */
    public final void m20510v(Modifier.Node start, NodeCoordinator coordinator) {
        for (Modifier.Node parent = start.getParent(); parent != null; parent = parent.getParent()) {
            if (parent == NodeChainKt.f28551a) {
                LayoutNode layoutNodeM20224p0 = this.layoutNode.m20224p0();
                coordinator.m20598Y2(layoutNodeM20224p0 != null ? layoutNodeM20224p0.m20182Q() : null);
                this.outerCoordinator = coordinator;
                return;
            } else {
                if ((NodeKind.m20631a(2) & parent.getKindSet()) != 0) {
                    return;
                }
                parent.mo16966q2(coordinator);
            }
        }
    }

    /* JADX INFO: renamed from: w */
    private final Modifier.Node m20511w(Modifier.Node node) {
        Modifier.Node child = node.getChild();
        Modifier.Node parent = node.getParent();
        if (child != null) {
            child.m16963n2(parent);
            node.m16959j2(null);
        }
        if (parent != null) {
            parent.m16959j2(child);
            node.m16963n2(null);
        }
        Intrinsics.m151741g(parent);
        return parent;
    }

    /* JADX INFO: renamed from: C */
    public final void m20512C() {
        NodeCoordinator layoutModifierNodeCoordinator;
        NodeCoordinator nodeCoordinator = this.innerCoordinator;
        for (Modifier.Node parent = this.tail.getParent(); parent != null; parent = parent.getParent()) {
            LayoutModifierNode layoutModifierNodeM19987d = DelegatableNodeKt.m19987d(parent);
            if (layoutModifierNodeM19987d != null) {
                if (parent.getCoordinator() != null) {
                    NodeCoordinator coordinator = parent.getCoordinator();
                    Intrinsics.m151742h(coordinator, "null cannot be cast to non-null type androidx.compose.ui.node.LayoutModifierNodeCoordinator");
                    layoutModifierNodeCoordinator = (LayoutModifierNodeCoordinator) coordinator;
                    LayoutModifierNode layoutModifierNodeM20104n3 = layoutModifierNodeCoordinator.getLayoutModifierNode();
                    layoutModifierNodeCoordinator.m20107r3(layoutModifierNodeM19987d);
                    if (layoutModifierNodeM20104n3 != parent) {
                        layoutModifierNodeCoordinator.m20583H2();
                    }
                } else {
                    layoutModifierNodeCoordinator = new LayoutModifierNodeCoordinator(this.layoutNode, layoutModifierNodeM19987d);
                    parent.mo16966q2(layoutModifierNodeCoordinator);
                }
                nodeCoordinator.m20598Y2(layoutModifierNodeCoordinator);
                layoutModifierNodeCoordinator.m20596X2(nodeCoordinator);
                nodeCoordinator = layoutModifierNodeCoordinator;
            } else {
                parent.mo16966q2(nodeCoordinator);
            }
        }
        LayoutNode layoutNodeM20224p0 = this.layoutNode.m20224p0();
        nodeCoordinator.m20598Y2(layoutNodeM20224p0 != null ? layoutNodeM20224p0.m20182Q() : null);
        this.outerCoordinator = nodeCoordinator;
    }

    /* JADX INFO: renamed from: E */
    public final void m20513E(Modifier m2) {
        Logger logger;
        Modifier.Node nodeM20509u = m20509u();
        MutableVector mutableVector = this.current;
        int i3 = 0;
        int iM16071n = mutableVector != null ? mutableVector.getSize() : 0;
        MutableVector mutableVector2 = this.buffer;
        if (mutableVector2 == null) {
            mutableVector2 = new MutableVector(new Modifier.Element[16], 0);
        }
        MutableVector mutableVectorM20540e = NodeChainKt.m20540e(m2, mutableVector2);
        MutableVector mutableVector3 = null;
        if (mutableVectorM20540e.getSize() == iM16071n) {
            Modifier.Node child = nodeM20509u.getChild();
            int i4 = 0;
            while (child != null && i4 < iM16071n) {
                if (mutableVector == null) {
                    InlineClassHelperKt.m19570c("expected prior modifier list to be non-empty");
                    throw new KotlinNothingValueException();
                }
                Modifier.Element element = (Modifier.Element) mutableVector.getContent()[i4];
                Modifier.Element element2 = (Modifier.Element) mutableVectorM20540e.getContent()[i4];
                int iM20539d = NodeChainKt.m20539d(element, element2);
                if (iM20539d == 0) {
                    Logger logger2 = this.logger;
                    if (logger2 != null) {
                        logger2.m20533c(i4, element, element2, child);
                    }
                    child = child.getParent();
                    break;
                }
                if (iM20539d == 1) {
                    m20497F(element, element2, child);
                    Logger logger3 = this.logger;
                    if (logger3 != null) {
                        logger3.m20532b(i4, i4, element, element2, child);
                    }
                } else if (iM20539d == 2 && (logger = this.logger) != null) {
                    logger.m20535e(i4, i4, element, element2, child);
                }
                child = child.getChild();
                i4++;
            }
            Modifier.Node node = child;
            if (i4 < iM16071n) {
                if (mutableVector == null) {
                    InlineClassHelperKt.m19570c("expected prior modifier list to be non-empty");
                    throw new KotlinNothingValueException();
                }
                if (node == null) {
                    InlineClassHelperKt.m19570c("structuralUpdate requires a non-null tail");
                    throw new KotlinNothingValueException();
                }
                m20494A(i4, mutableVector, mutableVectorM20540e, node, !this.layoutNode.m20149D());
                i3 = 1;
            }
        } else {
            if (this.layoutNode.m20149D() && iM16071n == 0) {
                Modifier.Node node2 = nodeM20509u;
                while (i3 < mutableVectorM20540e.getSize()) {
                    Modifier.Element element3 = (Modifier.Element) mutableVectorM20540e.getContent()[i3];
                    Modifier.Node nodeM20504g = m20504g(element3, node2);
                    Logger logger4 = this.logger;
                    if (logger4 != null) {
                        logger4.m20531a(0, i3, element3, node2, nodeM20504g);
                    }
                    i3++;
                    node2 = nodeM20504g;
                }
                m20495B();
            } else if (mutableVectorM20540e.getSize() != 0) {
                if (mutableVector == null) {
                    mutableVector = new MutableVector(new Modifier.Element[16], 0);
                }
                m20494A(0, mutableVector, mutableVectorM20540e, nodeM20509u, !this.layoutNode.m20149D());
            } else {
                if (mutableVector == null) {
                    InlineClassHelperKt.m19570c("expected prior modifier list to be non-empty");
                    throw new KotlinNothingValueException();
                }
                Modifier.Node child2 = nodeM20509u.getChild();
                for (int i5 = 0; child2 != null && i5 < mutableVector.getSize(); i5++) {
                    Logger logger5 = this.logger;
                    if (logger5 != null) {
                        logger5.m20534d(i5, (Modifier.Element) mutableVector.getContent()[i5], child2);
                    }
                    child2 = m20505h(child2).getChild();
                }
                InnerNodeCoordinator innerNodeCoordinator = this.innerCoordinator;
                LayoutNode layoutNodeM20224p0 = this.layoutNode.m20224p0();
                innerNodeCoordinator.m20598Y2(layoutNodeM20224p0 != null ? layoutNodeM20224p0.m20182Q() : null);
                this.outerCoordinator = this.innerCoordinator;
            }
            i3 = 1;
        }
        this.current = mutableVectorM20540e;
        if (mutableVector != null) {
            mutableVector.m16065h();
            mutableVector3 = mutableVector;
        }
        this.buffer = mutableVector3;
        this.head = m20496D(nodeM20509u);
        if (i3 != 0) {
            m20512C();
        }
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final Modifier.Node getHead() {
        return this.head;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final InnerNodeCoordinator getInnerCoordinator() {
        return this.innerCoordinator;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final LayoutNode getLayoutNode() {
        return this.layoutNode;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final NodeCoordinator getOuterCoordinator() {
        return this.outerCoordinator;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final Modifier.Node getTail() {
        return this.tail;
    }

    /* JADX INFO: renamed from: p */
    public final boolean m20519p(int mask) {
        return (mask & m20506i()) != 0;
    }

    /* JADX INFO: renamed from: q */
    public final boolean m20520q(int type) {
        return (type & m20506i()) != 0;
    }

    /* JADX INFO: renamed from: s */
    public final void m20521s() {
        for (Modifier.Node head = getHead(); head != null; head = head.getChild()) {
            head.mo16952Z1();
        }
    }

    /* JADX INFO: renamed from: t */
    public final void m20522t() {
        for (Modifier.Node tail = getTail(); tail != null; tail = tail.getParent()) {
            if (tail.getIsAttached()) {
                tail.mo16953a2();
            }
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(C14170v8.i.f104246d);
        if (this.head == this.tail) {
            sb.append(C14170v8.i.f104248e);
        } else {
            for (Modifier.Node head = getHead(); head != null && head != getTail(); head = head.getChild()) {
                sb.append(String.valueOf(head));
                if (head.getChild() == this.tail) {
                    sb.append(C14170v8.i.f104248e);
                    break;
                }
                sb.append(StringUtils.COMMA);
            }
        }
        String string = sb.toString();
        Intrinsics.m151743i(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    /* JADX INFO: renamed from: x */
    public final void m20523x() {
        for (Modifier.Node tail = getTail(); tail != null; tail = tail.getParent()) {
            if (tail.getIsAttached()) {
                tail.mo16954e2();
            }
        }
        m20525z();
        m20522t();
    }

    /* JADX INFO: renamed from: y */
    public final void m20524y() {
        for (Modifier.Node head = getHead(); head != null; head = head.getChild()) {
            head.mo16955f2();
            if (head.getInsertedNodeAwaitingAttachForInvalidation()) {
                NodeKindKt.m20636a(head);
            }
            if (head.getUpdatedNodeAwaitingAttachForInvalidation()) {
                NodeKindKt.m20640e(head);
            }
            head.m16960k2(false);
            head.m16964o2(false);
        }
    }

    /* JADX INFO: renamed from: z */
    public final void m20525z() {
        for (Modifier.Node tail = getTail(); tail != null; tail = tail.getParent()) {
            if (tail.getIsAttached()) {
                tail.mo16956g2();
            }
        }
    }
}
