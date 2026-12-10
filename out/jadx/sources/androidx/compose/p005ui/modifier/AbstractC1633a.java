package androidx.compose.p005ui.modifier;

import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.internal.InlineClassHelperKt;
import androidx.compose.p005ui.node.DelegatableNodeKt;
import androidx.compose.p005ui.node.DelegatingNode;
import androidx.compose.p005ui.node.LayoutNode;
import androidx.compose.p005ui.node.NodeChain;
import androidx.compose.p005ui.node.NodeKind;
import androidx.compose.runtime.collection.MutableVector;

/* JADX INFO: renamed from: androidx.compose.ui.modifier.a */
/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class AbstractC1633a {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r2v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX INFO: renamed from: a */
    public static Object m19900a(ModifierLocalModifierNode modifierLocalModifierNode, ModifierLocal modifierLocal) {
        NodeChain nodes;
        if (!modifierLocalModifierNode.getNode().getIsAttached()) {
            InlineClassHelperKt.m19568a("ModifierLocal accessed from an unattached node");
        }
        int iM20631a = NodeKind.m20631a(32);
        if (!modifierLocalModifierNode.getNode().getIsAttached()) {
            throw new IllegalStateException("visitAncestors called on an unattached node");
        }
        Modifier.Node parent = modifierLocalModifierNode.getNode().getParent();
        LayoutNode layoutNodeM19996m = DelegatableNodeKt.m19996m(modifierLocalModifierNode);
        while (layoutNodeM19996m != null) {
            if ((layoutNodeM19996m.getNodes().getCom.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_HEAD java.lang.String().getAggregateChildKindSet() & iM20631a) != 0) {
                while (parent != null) {
                    if ((parent.getKindSet() & iM20631a) != 0) {
                        ?? M19990g = parent;
                        ?? mutableVector = 0;
                        while (M19990g != 0) {
                            if (M19990g instanceof ModifierLocalModifierNode) {
                                ModifierLocalModifierNode modifierLocalModifierNode2 = (ModifierLocalModifierNode) M19990g;
                                if (modifierLocalModifierNode2.getProvidedValues().mo19881a(modifierLocal)) {
                                    return modifierLocalModifierNode2.getProvidedValues().mo19882b(modifierLocal);
                                }
                            } else if ((M19990g.getKindSet() & iM20631a) != 0 && (M19990g instanceof DelegatingNode)) {
                                Modifier.Node delegate = ((DelegatingNode) M19990g).getDelegate();
                                int i3 = 0;
                                M19990g = M19990g;
                                mutableVector = mutableVector;
                                while (delegate != null) {
                                    if ((delegate.getKindSet() & iM20631a) != 0) {
                                        i3++;
                                        mutableVector = mutableVector;
                                        if (i3 == 1) {
                                            M19990g = delegate;
                                        } else {
                                            if (mutableVector == 0) {
                                                mutableVector = new MutableVector(new Modifier.Node[16], 0);
                                            }
                                            if (M19990g != 0) {
                                                mutableVector.m16059b(M19990g);
                                                M19990g = 0;
                                            }
                                            mutableVector.m16059b(delegate);
                                        }
                                    }
                                    delegate = delegate.getChild();
                                    M19990g = M19990g;
                                    mutableVector = mutableVector;
                                }
                                if (i3 == 1) {
                                }
                            }
                            M19990g = DelegatableNodeKt.m19990g(mutableVector);
                        }
                    }
                    parent = parent.getParent();
                }
            }
            layoutNodeM19996m = layoutNodeM19996m.m20224p0();
            parent = (layoutNodeM19996m == null || (nodes = layoutNodeM19996m.getNodes()) == null) ? null : nodes.getTail();
        }
        return modifierLocal.getDefaultFactory().invoke();
    }

    /* JADX INFO: renamed from: b */
    public static ModifierLocalMap m19901b(ModifierLocalModifierNode modifierLocalModifierNode) {
        return EmptyMap.f28210a;
    }

    /* JADX INFO: renamed from: c */
    public static void m19902c(ModifierLocalModifierNode modifierLocalModifierNode, ModifierLocal modifierLocal, Object obj) {
        if (!(modifierLocalModifierNode.getProvidedValues() != EmptyMap.f28210a)) {
            InlineClassHelperKt.m19568a("In order to provide locals you must override providedValues: ModifierLocalMap");
        }
        if (!modifierLocalModifierNode.getProvidedValues().mo19881a(modifierLocal)) {
            InlineClassHelperKt.m19568a("Any provided key must be initially provided in the overridden providedValues: ModifierLocalMap property. Key " + modifierLocal + " was not found.");
        }
        modifierLocalModifierNode.getProvidedValues().mo19883c(modifierLocal, obj);
    }
}
