package androidx.compose.p005ui.semantics;

import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.node.DelegatableNodeKt;
import androidx.compose.p005ui.node.DelegatingNode;
import androidx.compose.p005ui.node.LayoutNode;
import androidx.compose.p005ui.node.NodeChain;
import androidx.compose.p005ui.node.NodeKind;
import androidx.compose.p005ui.node.SemanticsModifierNode;
import androidx.compose.runtime.collection.MutableVector;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.http2.Http2Connection;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a)\u0010\t\u001a\u0004\u0018\u00010\u0000*\u00020\u00002\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0007H\u0000¢\u0006\u0004\b\t\u0010\n\u001a\u0013\u0010\f\u001a\u00020\u000b*\u00020\u0004H\u0002¢\u0006\u0004\b\f\u0010\r\u001a\u0013\u0010\u000e\u001a\u00020\u000b*\u00020\u0004H\u0002¢\u0006\u0004\b\u000e\u0010\r\"\u001a\u0010\u0012\u001a\u0004\u0018\u00010\u000f*\u00020\u00008@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011\"\u001a\u0010\u0016\u001a\u0004\u0018\u00010\u0013*\u00020\u00048BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m150671d2 = {"Landroidx/compose/ui/node/LayoutNode;", "layoutNode", "", "mergingEnabled", "Landroidx/compose/ui/semantics/SemanticsNode;", "a", "(Landroidx/compose/ui/node/LayoutNode;Z)Landroidx/compose/ui/semantics/SemanticsNode;", "Lkotlin/Function1;", "selector", "f", "(Landroidx/compose/ui/node/LayoutNode;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/node/LayoutNode;", "", "e", "(Landroidx/compose/ui/semantics/SemanticsNode;)I", "i", "Landroidx/compose/ui/node/SemanticsModifierNode;", "g", "(Landroidx/compose/ui/node/LayoutNode;)Landroidx/compose/ui/node/SemanticsModifierNode;", "outerMergingSemantics", "Landroidx/compose/ui/semantics/Role;", "h", "(Landroidx/compose/ui/semantics/SemanticsNode;)Landroidx/compose/ui/semantics/Role;", "role", "ui_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class SemanticsNodeKt {
    /* JADX WARN: Code duplicated, block: B:36:0x0075 A[LOOP:0: B:5:0x0016->B:36:0x0075, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:41:0x007a A[EDGE_INSN: B:41:0x007a->B:37:0x007a BREAK  A[LOOP:0: B:5:0x0016->B:36:0x0075], SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    public static final SemanticsNode m21784a(LayoutNode layoutNode, boolean z2) {
        NodeChain nodes = layoutNode.getNodes();
        int iM20631a = NodeKind.m20631a(8);
        Object obj = null;
        if ((nodes.m20506i() & iM20631a) != 0) {
            loop0: for (Modifier.Node head = nodes.getCom.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_HEAD java.lang.String(); head != null; head = head.getChild()) {
                if ((head.getKindSet() & iM20631a) == 0) {
                    if ((head.getAggregateChildKindSet() & iM20631a) != 0) {
                        break;
                        break;
                    }
                } else {
                    Modifier.Node nodeM19990g = head;
                    MutableVector mutableVector = null;
                    while (nodeM19990g != null) {
                        if (nodeM19990g instanceof SemanticsModifierNode) {
                            obj = nodeM19990g;
                            break loop0;
                        }
                        if ((nodeM19990g.getKindSet() & iM20631a) != 0 && (nodeM19990g instanceof DelegatingNode)) {
                            int i3 = 0;
                            for (Modifier.Node delegate = ((DelegatingNode) nodeM19990g).getDelegate(); delegate != null; delegate = delegate.getChild()) {
                                if ((delegate.getKindSet() & iM20631a) != 0) {
                                    i3++;
                                    if (i3 == 1) {
                                        nodeM19990g = delegate;
                                    } else {
                                        if (mutableVector == null) {
                                            mutableVector = new MutableVector(new Modifier.Node[16], 0);
                                        }
                                        if (nodeM19990g != null) {
                                            mutableVector.m16059b(nodeM19990g);
                                            nodeM19990g = null;
                                        }
                                        mutableVector.m16059b(delegate);
                                    }
                                }
                            }
                            if (i3 == 1) {
                            }
                        }
                        nodeM19990g = DelegatableNodeKt.m19990g(mutableVector);
                    }
                    if ((head.getAggregateChildKindSet() & iM20631a) != 0) {
                        break;
                    }
                }
            }
        }
        Intrinsics.m151741g(obj);
        Modifier.Node node = ((SemanticsModifierNode) obj).getNode();
        SemanticsConfiguration semanticsConfigurationM20162I = layoutNode.m20162I();
        Intrinsics.m151741g(semanticsConfigurationM20162I);
        return new SemanticsNode(node, z2, layoutNode, semanticsConfigurationM20162I);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static final int m21788e(SemanticsNode semanticsNode) {
        return semanticsNode.getId() + 2000000000;
    }

    /* JADX INFO: renamed from: f */
    public static final LayoutNode m21789f(LayoutNode layoutNode, Function1 function1) {
        for (LayoutNode layoutNodeM20224p0 = layoutNode.m20224p0(); layoutNodeM20224p0 != null; layoutNodeM20224p0 = layoutNodeM20224p0.m20224p0()) {
            if (((Boolean) function1.invoke(layoutNodeM20224p0)).booleanValue()) {
                return layoutNodeM20224p0;
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x007e A[LOOP:0: B:5:0x0016->B:38:0x007e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:43:0x0083 A[EDGE_INSN: B:43:0x0083->B:39:0x0083 BREAK  A[LOOP:0: B:5:0x0016->B:38:0x007e], SYNTHETIC] */
    /* JADX INFO: renamed from: g */
    public static final SemanticsModifierNode m21790g(LayoutNode layoutNode) {
        NodeChain nodes = layoutNode.getNodes();
        int iM20631a = NodeKind.m20631a(8);
        Object obj = null;
        if ((nodes.m20506i() & iM20631a) != 0) {
            loop0: for (Modifier.Node head = nodes.getCom.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_HEAD java.lang.String(); head != null; head = head.getChild()) {
                if ((head.getKindSet() & iM20631a) == 0) {
                    if ((head.getAggregateChildKindSet() & iM20631a) != 0) {
                        break;
                        break;
                    }
                } else {
                    Modifier.Node nodeM19990g = head;
                    MutableVector mutableVector = null;
                    while (nodeM19990g != null) {
                        if (nodeM19990g instanceof SemanticsModifierNode) {
                            if (((SemanticsModifierNode) nodeM19990g).getMergeDescendants()) {
                                obj = nodeM19990g;
                                break loop0;
                            }
                        } else if ((nodeM19990g.getKindSet() & iM20631a) != 0 && (nodeM19990g instanceof DelegatingNode)) {
                            int i3 = 0;
                            for (Modifier.Node delegate = ((DelegatingNode) nodeM19990g).getDelegate(); delegate != null; delegate = delegate.getChild()) {
                                if ((delegate.getKindSet() & iM20631a) != 0) {
                                    i3++;
                                    if (i3 == 1) {
                                        nodeM19990g = delegate;
                                    } else {
                                        if (mutableVector == null) {
                                            mutableVector = new MutableVector(new Modifier.Node[16], 0);
                                        }
                                        if (nodeM19990g != null) {
                                            mutableVector.m16059b(nodeM19990g);
                                            nodeM19990g = null;
                                        }
                                        mutableVector.m16059b(delegate);
                                    }
                                }
                            }
                            if (i3 == 1) {
                            }
                        }
                        nodeM19990g = DelegatableNodeKt.m19990g(mutableVector);
                    }
                    if ((head.getAggregateChildKindSet() & iM20631a) != 0) {
                        break;
                    }
                }
            }
        }
        return (SemanticsModifierNode) obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public static final Role m21791h(SemanticsNode semanticsNode) {
        return (Role) SemanticsConfigurationKt.m21744a(semanticsNode.getUnmergedConfig(), SemanticsProperties.f29582a.m21827y());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static final int m21792i(SemanticsNode semanticsNode) {
        return semanticsNode.getId() + Http2Connection.DEGRADED_PONG_TIMEOUT_NS;
    }
}
