package androidx.compose.p005ui.node;

import androidx.collection.MutableObjectIntMap;
import androidx.collection.ObjectIntMapKt;
import androidx.compose.p005ui.Actual_jvmKt;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.draw.DrawModifier;
import androidx.compose.p005ui.focus.FocusEventModifier;
import androidx.compose.p005ui.focus.FocusEventModifierNode;
import androidx.compose.p005ui.focus.FocusEventModifierNodeKt;
import androidx.compose.p005ui.focus.FocusOrderModifier;
import androidx.compose.p005ui.focus.FocusPropertiesModifierNode;
import androidx.compose.p005ui.focus.FocusPropertiesModifierNodeKt;
import androidx.compose.p005ui.focus.FocusTargetNode;
import androidx.compose.p005ui.focus.FocusTargetNodeKt;
import androidx.compose.p005ui.input.key.KeyInputModifierNode;
import androidx.compose.p005ui.input.key.SoftKeyboardInterceptionModifierNode;
import androidx.compose.p005ui.input.pointer.PointerInputModifier;
import androidx.compose.p005ui.input.rotary.RotaryInputModifierNode;
import androidx.compose.p005ui.internal.InlineClassHelperKt;
import androidx.compose.p005ui.layout.ApproachLayoutModifierNode;
import androidx.compose.p005ui.layout.LayoutModifier;
import androidx.compose.p005ui.layout.OnGloballyPositionedModifier;
import androidx.compose.p005ui.layout.OnPlacedModifier;
import androidx.compose.p005ui.layout.OnRemeasuredModifier;
import androidx.compose.p005ui.layout.ParentDataModifier;
import androidx.compose.p005ui.modifier.ModifierLocalConsumer;
import androidx.compose.p005ui.modifier.ModifierLocalModifierNode;
import androidx.compose.p005ui.modifier.ModifierLocalProvider;
import androidx.compose.p005ui.semantics.SemanticsModifier;
import androidx.compose.runtime.collection.MutableVector;
import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.http2.Http2;
import okio.Segment;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a\u0017\u0010\f\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\f\u0010\u000b\u001a\u0017\u0010\r\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\r\u0010\u000b\u001a'\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a'\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0013\u0010\u0011\u001a\u0013\u0010\u0015\u001a\u00020\t*\u00020\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0013\u0010\u0018\u001a\u00020\u0017*\u00020\u0014H\u0002¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u0017\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\u001a\u0010\b\"\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u001d\"\u001c\u0010\"\u001a\u00020\u0017*\u0006\u0012\u0002\b\u00030\u001f8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b \u0010!¨\u0006#"}, m150671d2 = {"Landroidx/compose/ui/Modifier$Element;", "element", "", "f", "(Landroidx/compose/ui/Modifier$Element;)I", "Landroidx/compose/ui/Modifier$Node;", "node", "g", "(Landroidx/compose/ui/Modifier$Node;)I", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroidx/compose/ui/Modifier$Node;)V", "a", "e", "remainingSet", "phase", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/ui/Modifier$Node;II)V", "selfKindSet", "c", "Landroidx/compose/ui/focus/FocusPropertiesModifierNode;", "j", "(Landroidx/compose/ui/focus/FocusPropertiesModifierNode;)V", "", CampaignEx.JSON_KEY_AD_K, "(Landroidx/compose/ui/focus/FocusPropertiesModifierNode;)Z", "h", "Landroidx/collection/MutableObjectIntMap;", "", "Landroidx/collection/MutableObjectIntMap;", "classToKindSetMap", "Landroidx/compose/ui/node/NodeKind;", "i", "(I)Z", "includeSelfInTraversal", "ui_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class NodeKindKt {

    /* JADX INFO: renamed from: a */
    private static final MutableObjectIntMap f28615a = ObjectIntMapKt.m2566b();

    /* JADX INFO: renamed from: a */
    public static final void m20636a(Modifier.Node node) {
        if (!node.getIsAttached()) {
            InlineClassHelperKt.m19569b("autoInvalidateInsertedNode called on unattached node");
        }
        m20637b(node, -1, 1);
    }

    /* JADX INFO: renamed from: b */
    public static final void m20637b(Modifier.Node node, int i3, int i4) {
        if (!(node instanceof DelegatingNode)) {
            m20638c(node, i3 & node.getKindSet(), i4);
            return;
        }
        DelegatingNode delegatingNode = (DelegatingNode) node;
        m20638c(node, delegatingNode.getSelfKindSet() & i3, i4);
        int i5 = (~delegatingNode.getSelfKindSet()) & i3;
        for (Modifier.Node nodeM20002s2 = delegatingNode.getDelegate(); nodeM20002s2 != null; nodeM20002s2 = nodeM20002s2.getChild()) {
            m20637b(nodeM20002s2, i5, i4);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: c */
    private static final void m20638c(Modifier.Node node, int i3, int i4) {
        if (i4 != 0 || node.getShouldAutoInvalidate()) {
            if ((NodeKind.m20631a(2) & i3) != 0 && (node instanceof LayoutModifierNode)) {
                LayoutModifierNodeKt.m20113b((LayoutModifierNode) node);
                if (i4 == 2) {
                    DelegatableNodeKt.m19991h(node, NodeKind.m20631a(2)).m20588M2();
                }
            }
            if ((NodeKind.m20631a(128) & i3) != 0 && (node instanceof LayoutAwareModifierNode) && i4 != 2) {
                DelegatableNodeKt.m19996m(node).m20157G0();
            }
            if ((NodeKind.m20631a(256) & i3) != 0 && (node instanceof GlobalPositionAwareModifierNode) && i4 != 2) {
                DelegatableNodeKt.m19996m(node).m20160H0();
            }
            if ((NodeKind.m20631a(4) & i3) != 0 && (node instanceof DrawModifierNode)) {
                DrawModifierNodeKt.m20034a((DrawModifierNode) node);
            }
            if ((NodeKind.m20631a(8) & i3) != 0 && (node instanceof SemanticsModifierNode)) {
                SemanticsModifierNodeKt.m20726b((SemanticsModifierNode) node);
            }
            if ((NodeKind.m20631a(64) & i3) != 0 && (node instanceof ParentDataModifierNode)) {
                ParentDataModifierNodeKt.m20719a((ParentDataModifierNode) node);
            }
            if ((NodeKind.m20631a(1024) & i3) != 0 && (node instanceof FocusTargetNode) && i4 != 2) {
                FocusTargetNodeKt.m17357c((FocusTargetNode) node);
            }
            if ((NodeKind.m20631a(C13781a.f101803n) & i3) != 0 && (node instanceof FocusPropertiesModifierNode)) {
                FocusPropertiesModifierNode focusPropertiesModifierNode = (FocusPropertiesModifierNode) node;
                if (m20646k(focusPropertiesModifierNode)) {
                    if (i4 == 2) {
                        m20645j(focusPropertiesModifierNode);
                    } else {
                        FocusPropertiesModifierNodeKt.m17300a(focusPropertiesModifierNode);
                    }
                }
            }
            if ((i3 & NodeKind.m20631a(4096)) == 0 || !(node instanceof FocusEventModifierNode)) {
                return;
            }
            FocusEventModifierNodeKt.m17217b((FocusEventModifierNode) node);
        }
    }

    /* JADX INFO: renamed from: d */
    public static final void m20639d(Modifier.Node node) {
        if (!node.getIsAttached()) {
            InlineClassHelperKt.m19569b("autoInvalidateRemovedNode called on unattached node");
        }
        m20637b(node, -1, 2);
    }

    /* JADX INFO: renamed from: e */
    public static final void m20640e(Modifier.Node node) {
        if (!node.getIsAttached()) {
            InlineClassHelperKt.m19569b("autoInvalidateUpdatedNode called on unattached node");
        }
        m20637b(node, -1, 0);
    }

    /* JADX INFO: renamed from: f */
    public static final int m20641f(Modifier.Element element) {
        int iM20631a = NodeKind.m20631a(1);
        if (element instanceof LayoutModifier) {
            iM20631a |= NodeKind.m20631a(2);
        }
        if (element instanceof DrawModifier) {
            iM20631a |= NodeKind.m20631a(4);
        }
        if (element instanceof SemanticsModifier) {
            iM20631a |= NodeKind.m20631a(8);
        }
        if (element instanceof PointerInputModifier) {
            iM20631a |= NodeKind.m20631a(16);
        }
        if ((element instanceof ModifierLocalConsumer) || (element instanceof ModifierLocalProvider)) {
            iM20631a |= NodeKind.m20631a(32);
        }
        if (element instanceof FocusEventModifier) {
            iM20631a |= NodeKind.m20631a(4096);
        }
        if (element instanceof FocusOrderModifier) {
            iM20631a |= NodeKind.m20631a(C13781a.f101803n);
        }
        if (element instanceof OnGloballyPositionedModifier) {
            iM20631a |= NodeKind.m20631a(256);
        }
        if (element instanceof ParentDataModifier) {
            iM20631a |= NodeKind.m20631a(64);
        }
        return ((element instanceof OnPlacedModifier) || (element instanceof OnRemeasuredModifier)) ? iM20631a | NodeKind.m20631a(128) : iM20631a;
    }

    /* JADX INFO: renamed from: g */
    public static final int m20642g(Modifier.Node node) {
        if (node.getKindSet() != 0) {
            return node.getKindSet();
        }
        MutableObjectIntMap mutableObjectIntMap = f28615a;
        Object objM16907b = Actual_jvmKt.m16907b(node);
        int iM2558b = mutableObjectIntMap.m2558b(objM16907b);
        if (iM2558b >= 0) {
            return mutableObjectIntMap.values[iM2558b];
        }
        int iM20631a = NodeKind.m20631a(1);
        if (node instanceof LayoutModifierNode) {
            iM20631a |= NodeKind.m20631a(2);
        }
        if (node instanceof DrawModifierNode) {
            iM20631a |= NodeKind.m20631a(4);
        }
        if (node instanceof SemanticsModifierNode) {
            iM20631a |= NodeKind.m20631a(8);
        }
        if (node instanceof PointerInputModifierNode) {
            iM20631a |= NodeKind.m20631a(16);
        }
        if (node instanceof ModifierLocalModifierNode) {
            iM20631a |= NodeKind.m20631a(32);
        }
        if (node instanceof ParentDataModifierNode) {
            iM20631a |= NodeKind.m20631a(64);
        }
        if (node instanceof LayoutAwareModifierNode) {
            iM20631a |= NodeKind.m20631a(128);
        }
        if (node instanceof GlobalPositionAwareModifierNode) {
            iM20631a |= NodeKind.m20631a(256);
        }
        if (node instanceof ApproachLayoutModifierNode) {
            iM20631a |= NodeKind.m20631a(512);
        }
        if (node instanceof FocusTargetNode) {
            iM20631a |= NodeKind.m20631a(1024);
        }
        if (node instanceof FocusPropertiesModifierNode) {
            iM20631a |= NodeKind.m20631a(C13781a.f101803n);
        }
        if (node instanceof FocusEventModifierNode) {
            iM20631a |= NodeKind.m20631a(4096);
        }
        if (node instanceof KeyInputModifierNode) {
            iM20631a |= NodeKind.m20631a(Segment.SIZE);
        }
        if (node instanceof RotaryInputModifierNode) {
            iM20631a |= NodeKind.m20631a(Http2.INITIAL_MAX_FRAME_SIZE);
        }
        if (node instanceof CompositionLocalConsumerModifierNode) {
            iM20631a |= NodeKind.m20631a(32768);
        }
        if (node instanceof SoftKeyboardInterceptionModifierNode) {
            iM20631a |= NodeKind.m20631a(131072);
        }
        int iM20631a2 = node instanceof TraversableNode ? NodeKind.m20631a(262144) | iM20631a : iM20631a;
        mutableObjectIntMap.m2477s(objM16907b, iM20631a2);
        return iM20631a2;
    }

    /* JADX INFO: renamed from: h */
    public static final int m20643h(Modifier.Node node) {
        if (!(node instanceof DelegatingNode)) {
            return m20642g(node);
        }
        DelegatingNode delegatingNode = (DelegatingNode) node;
        int iM20003t2 = delegatingNode.getSelfKindSet();
        for (Modifier.Node nodeM20002s2 = delegatingNode.getDelegate(); nodeM20002s2 != null; nodeM20002s2 = nodeM20002s2.getChild()) {
            iM20003t2 |= m20643h(nodeM20002s2);
        }
        return iM20003t2;
    }

    /* JADX INFO: renamed from: i */
    public static final boolean m20644i(int i3) {
        return (i3 & NodeKind.m20631a(128)) != 0;
    }

    /* JADX INFO: renamed from: j */
    private static final void m20645j(FocusPropertiesModifierNode focusPropertiesModifierNode) {
        int iM20631a = NodeKind.m20631a(1024);
        if (!focusPropertiesModifierNode.getNode().getIsAttached()) {
            throw new IllegalStateException("visitChildren called on an unattached node");
        }
        MutableVector mutableVector = new MutableVector(new Modifier.Node[16], 0);
        Modifier.Node child = focusPropertiesModifierNode.getNode().getChild();
        if (child == null) {
            DelegatableNodeKt.m19986c(mutableVector, focusPropertiesModifierNode.getNode());
        } else {
            mutableVector.m16059b(child);
        }
        while (mutableVector.m16074q()) {
            Modifier.Node nodeM19990g = (Modifier.Node) mutableVector.m16079v(mutableVector.getSize() - 1);
            if ((nodeM19990g.getAggregateChildKindSet() & iM20631a) == 0) {
                DelegatableNodeKt.m19986c(mutableVector, nodeM19990g);
            } else {
                while (nodeM19990g != null) {
                    if ((nodeM19990g.getKindSet() & iM20631a) != 0) {
                        MutableVector mutableVector2 = null;
                        while (nodeM19990g != null) {
                            if (nodeM19990g instanceof FocusTargetNode) {
                                FocusTargetNodeKt.m17357c((FocusTargetNode) nodeM19990g);
                            } else if ((nodeM19990g.getKindSet() & iM20631a) != 0 && (nodeM19990g instanceof DelegatingNode)) {
                                int i3 = 0;
                                for (Modifier.Node nodeM20002s2 = ((DelegatingNode) nodeM19990g).getDelegate(); nodeM20002s2 != null; nodeM20002s2 = nodeM20002s2.getChild()) {
                                    if ((nodeM20002s2.getKindSet() & iM20631a) != 0) {
                                        i3++;
                                        if (i3 == 1) {
                                            nodeM19990g = nodeM20002s2;
                                        } else {
                                            if (mutableVector2 == null) {
                                                mutableVector2 = new MutableVector(new Modifier.Node[16], 0);
                                            }
                                            if (nodeM19990g != null) {
                                                mutableVector2.m16059b(nodeM19990g);
                                                nodeM19990g = null;
                                            }
                                            mutableVector2.m16059b(nodeM20002s2);
                                        }
                                    }
                                }
                                if (i3 == 1) {
                                }
                            }
                            nodeM19990g = DelegatableNodeKt.m19990g(mutableVector2);
                        }
                        break;
                    }
                    nodeM19990g = nodeM19990g.getChild();
                }
            }
        }
    }

    /* JADX INFO: renamed from: k */
    private static final boolean m20646k(FocusPropertiesModifierNode focusPropertiesModifierNode) {
        CanFocusChecker canFocusChecker = CanFocusChecker.f28253a;
        canFocusChecker.m19953l();
        focusPropertiesModifierNode.mo4057r1(canFocusChecker);
        return canFocusChecker.m19952k();
    }
}
