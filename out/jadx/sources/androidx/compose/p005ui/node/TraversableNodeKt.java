package androidx.compose.p005ui.node;

import androidx.compose.p005ui.Actual_jvmKt;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.internal.InlineClassHelperKt;
import androidx.compose.runtime.collection.MutableVector;
import com.google.android.gms.ads.RequestConfiguration;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001d\u0010\u0004\u001a\u0004\u0018\u00010\u0003*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001d\u0010\u0007\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u0006*\u00020\u0003*\u00028\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a/\u0010\r\u001a\u00020\f*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u00012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\r\u0010\u000e\u001a/\u0010\u000f\u001a\u00020\f\"\b\b\u0000\u0010\u0006*\u00020\u0003*\u00028\u00002\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\u000f\u0010\u0010\u001a/\u0010\u0012\u001a\u00020\f*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u00012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00110\t¢\u0006\u0004\b\u0012\u0010\u000e\u001a/\u0010\u0013\u001a\u00020\f\"\b\b\u0000\u0010\u0006*\u00020\u0003*\u00028\u00002\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00110\t¢\u0006\u0004\b\u0013\u0010\u0010¨\u0006\u0014"}, m150671d2 = {"Landroidx/compose/ui/node/DelegatableNode;", "", C14170v8.h.f104159W, "Landroidx/compose/ui/node/TraversableNode;", "a", "(Landroidx/compose/ui/node/DelegatableNode;Ljava/lang/Object;)Landroidx/compose/ui/node/TraversableNode;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/ui/node/TraversableNode;)Landroidx/compose/ui/node/TraversableNode;", "Lkotlin/Function1;", "", "block", "", "c", "(Landroidx/compose/ui/node/DelegatableNode;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroidx/compose/ui/node/TraversableNode;Lkotlin/jvm/functions/Function1;)V", "Landroidx/compose/ui/node/TraversableNode$Companion$TraverseDescendantsAction;", "e", "f", "ui_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class TraversableNodeKt {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v10, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r3v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r3v9 */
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
    public static final TraversableNode m20744a(DelegatableNode delegatableNode, Object obj) {
        NodeChain nodes;
        int iM20631a = NodeKind.m20631a(262144);
        if (!delegatableNode.getNode().getIsAttached()) {
            throw new IllegalStateException("visitAncestors called on an unattached node");
        }
        Modifier.Node parent = delegatableNode.getNode().getParent();
        LayoutNode layoutNodeM19996m = DelegatableNodeKt.m19996m(delegatableNode);
        while (layoutNodeM19996m != null) {
            if ((layoutNodeM19996m.getNodes().getHead().getAggregateChildKindSet() & iM20631a) != 0) {
                while (parent != null) {
                    if ((parent.getKindSet() & iM20631a) != 0) {
                        ?? M19990g = parent;
                        ?? mutableVector = 0;
                        while (M19990g != 0) {
                            if (M19990g instanceof TraversableNode) {
                                TraversableNode traversableNode = (TraversableNode) M19990g;
                                if (Intrinsics.m151739e(obj, traversableNode.getTraverseKey())) {
                                    return traversableNode;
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
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v10, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r4v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX INFO: renamed from: b */
    public static final TraversableNode m20745b(TraversableNode traversableNode) {
        NodeChain nodes;
        int iM20631a = NodeKind.m20631a(262144);
        if (!traversableNode.getNode().getIsAttached()) {
            throw new IllegalStateException("visitAncestors called on an unattached node");
        }
        Modifier.Node parent = traversableNode.getNode().getParent();
        LayoutNode layoutNodeM19996m = DelegatableNodeKt.m19996m(traversableNode);
        while (layoutNodeM19996m != null) {
            if ((layoutNodeM19996m.getNodes().getHead().getAggregateChildKindSet() & iM20631a) != 0) {
                while (parent != null) {
                    if ((parent.getKindSet() & iM20631a) != 0) {
                        ?? M19990g = parent;
                        ?? mutableVector = 0;
                        while (M19990g != 0) {
                            if (M19990g instanceof TraversableNode) {
                                TraversableNode traversableNode2 = (TraversableNode) M19990g;
                                if (Intrinsics.m151739e(traversableNode.getTraverseKey(), traversableNode2.getTraverseKey()) && Actual_jvmKt.m16906a(traversableNode, traversableNode2)) {
                                    return traversableNode2;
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
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [kotlin.jvm.functions.Function1] */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r2v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7, types: [androidx.compose.ui.Modifier$Node] */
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
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX INFO: renamed from: c */
    public static final void m20746c(DelegatableNode delegatableNode, Object obj, Function1 function1) {
        NodeChain nodes;
        int iM20631a = NodeKind.m20631a(262144);
        if (!delegatableNode.getNode().getIsAttached()) {
            throw new IllegalStateException("visitAncestors called on an unattached node");
        }
        Modifier.Node parent = delegatableNode.getNode().getParent();
        LayoutNode layoutNodeM19996m = DelegatableNodeKt.m19996m(delegatableNode);
        while (layoutNodeM19996m != null) {
            if ((layoutNodeM19996m.getNodes().getHead().getAggregateChildKindSet() & iM20631a) != 0) {
                while (parent != null) {
                    if ((parent.getKindSet() & iM20631a) != 0) {
                        ?? M19990g = parent;
                        ?? mutableVector = 0;
                        while (M19990g != 0) {
                            if (M19990g instanceof TraversableNode) {
                                TraversableNode traversableNode = (TraversableNode) M19990g;
                                if (!(Intrinsics.m151739e(obj, traversableNode.getTraverseKey()) ? ((Boolean) function1.invoke(traversableNode)).booleanValue() : true)) {
                                    return;
                                }
                            } else {
                                if (((M19990g.getKindSet() & iM20631a) != 0) && (M19990g instanceof DelegatingNode)) {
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
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [kotlin.jvm.functions.Function1] */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r3v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX INFO: renamed from: d */
    public static final void m20747d(TraversableNode traversableNode, Function1 function1) {
        NodeChain nodes;
        int iM20631a = NodeKind.m20631a(262144);
        if (!traversableNode.getNode().getIsAttached()) {
            throw new IllegalStateException("visitAncestors called on an unattached node");
        }
        Modifier.Node parent = traversableNode.getNode().getParent();
        LayoutNode layoutNodeM19996m = DelegatableNodeKt.m19996m(traversableNode);
        while (layoutNodeM19996m != null) {
            if ((layoutNodeM19996m.getNodes().getHead().getAggregateChildKindSet() & iM20631a) != 0) {
                while (parent != null) {
                    if ((parent.getKindSet() & iM20631a) != 0) {
                        ?? M19990g = parent;
                        ?? mutableVector = 0;
                        while (M19990g != 0) {
                            boolean zBooleanValue = true;
                            if (M19990g instanceof TraversableNode) {
                                TraversableNode traversableNode2 = (TraversableNode) M19990g;
                                if (Intrinsics.m151739e(traversableNode.getTraverseKey(), traversableNode2.getTraverseKey()) && Actual_jvmKt.m16906a(traversableNode, traversableNode2)) {
                                    zBooleanValue = ((Boolean) function1.invoke(traversableNode2)).booleanValue();
                                }
                                if (!zBooleanValue) {
                                    return;
                                }
                            } else {
                                if (((M19990g.getKindSet() & iM20631a) != 0) && (M19990g instanceof DelegatingNode)) {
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
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v0, types: [kotlin.jvm.functions.Function1] */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r7v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX INFO: renamed from: e */
    public static final void m20748e(DelegatableNode delegatableNode, Object obj, Function1 function1) {
        int iM20631a = NodeKind.m20631a(262144);
        if (!delegatableNode.getNode().getIsAttached()) {
            InlineClassHelperKt.m19569b("visitSubtreeIf called on an unattached node");
        }
        MutableVector mutableVector = new MutableVector(new Modifier.Node[16], 0);
        Modifier.Node child = delegatableNode.getNode().getChild();
        if (child == null) {
            DelegatableNodeKt.m19986c(mutableVector, delegatableNode.getNode());
        } else {
            mutableVector.m16059b(child);
        }
        while (mutableVector.m16074q()) {
            Modifier.Node node = (Modifier.Node) mutableVector.m16079v(mutableVector.getSize() - 1);
            if ((node.getAggregateChildKindSet() & iM20631a) != 0) {
                Modifier.Node child2 = node;
                while (true) {
                    if (child2 != null) {
                        if ((child2.getKindSet() & iM20631a) != 0) {
                            ?? M19990g = child2;
                            ?? mutableVector2 = 0;
                            while (M19990g != 0) {
                                if (M19990g instanceof TraversableNode) {
                                    TraversableNode traversableNode = (TraversableNode) M19990g;
                                    TraversableNode.Companion.TraverseDescendantsAction traverseDescendantsAction = Intrinsics.m151739e(obj, traversableNode.getTraverseKey()) ? (TraversableNode.Companion.TraverseDescendantsAction) function1.invoke(traversableNode) : TraversableNode.Companion.TraverseDescendantsAction.ContinueTraversal;
                                    if (traverseDescendantsAction != TraversableNode.Companion.TraverseDescendantsAction.CancelTraversal) {
                                        if (traverseDescendantsAction == TraversableNode.Companion.TraverseDescendantsAction.SkipSubtreeAndContinueTraversal) {
                                            break;
                                        }
                                    } else {
                                        return;
                                    }
                                } else if ((M19990g.getKindSet() & iM20631a) != 0 && (M19990g instanceof DelegatingNode)) {
                                    Modifier.Node delegate = ((DelegatingNode) M19990g).getDelegate();
                                    int i3 = 0;
                                    M19990g = M19990g;
                                    mutableVector2 = mutableVector2;
                                    while (delegate != null) {
                                        if ((delegate.getKindSet() & iM20631a) != 0) {
                                            i3++;
                                            mutableVector2 = mutableVector2;
                                            if (i3 == 1) {
                                                M19990g = delegate;
                                            } else {
                                                if (mutableVector2 == 0) {
                                                    mutableVector2 = new MutableVector(new Modifier.Node[16], 0);
                                                }
                                                if (M19990g != 0) {
                                                    mutableVector2.m16059b(M19990g);
                                                    M19990g = 0;
                                                }
                                                mutableVector2.m16059b(delegate);
                                            }
                                        }
                                        delegate = delegate.getChild();
                                        M19990g = M19990g;
                                        mutableVector2 = mutableVector2;
                                    }
                                    if (i3 == 1) {
                                    }
                                }
                                M19990g = DelegatableNodeKt.m19990g(mutableVector2);
                            }
                        }
                        child2 = child2.getChild();
                    }
                }
            }
            DelegatableNodeKt.m19986c(mutableVector, node);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v9 */
    /* JADX WARN: Type inference failed for: r14v0, types: [kotlin.jvm.functions.Function1] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r8v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v6, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX WARN: Type inference failed for: r9v9 */
    /* JADX INFO: renamed from: f */
    public static final void m20749f(TraversableNode traversableNode, Function1 function1) {
        int iM20631a = NodeKind.m20631a(262144);
        if (!traversableNode.getNode().getIsAttached()) {
            InlineClassHelperKt.m19569b("visitSubtreeIf called on an unattached node");
        }
        MutableVector mutableVector = new MutableVector(new Modifier.Node[16], 0);
        Modifier.Node child = traversableNode.getNode().getChild();
        if (child == null) {
            DelegatableNodeKt.m19986c(mutableVector, traversableNode.getNode());
        } else {
            mutableVector.m16059b(child);
        }
        while (mutableVector.m16074q()) {
            Modifier.Node node = (Modifier.Node) mutableVector.m16079v(mutableVector.getSize() - 1);
            if ((node.getAggregateChildKindSet() & iM20631a) != 0) {
                Modifier.Node child2 = node;
                while (true) {
                    if (child2 != null) {
                        if ((child2.getKindSet() & iM20631a) != 0) {
                            ?? M19990g = child2;
                            ?? mutableVector2 = 0;
                            while (M19990g != 0) {
                                if (M19990g instanceof TraversableNode) {
                                    TraversableNode traversableNode2 = (TraversableNode) M19990g;
                                    TraversableNode.Companion.TraverseDescendantsAction traverseDescendantsAction = (Intrinsics.m151739e(traversableNode.getTraverseKey(), traversableNode2.getTraverseKey()) && Actual_jvmKt.m16906a(traversableNode, traversableNode2)) ? (TraversableNode.Companion.TraverseDescendantsAction) function1.invoke(traversableNode2) : TraversableNode.Companion.TraverseDescendantsAction.ContinueTraversal;
                                    if (traverseDescendantsAction != TraversableNode.Companion.TraverseDescendantsAction.CancelTraversal) {
                                        if (traverseDescendantsAction == TraversableNode.Companion.TraverseDescendantsAction.SkipSubtreeAndContinueTraversal) {
                                            break;
                                        }
                                    } else {
                                        return;
                                    }
                                } else if ((M19990g.getKindSet() & iM20631a) != 0 && (M19990g instanceof DelegatingNode)) {
                                    Modifier.Node delegate = ((DelegatingNode) M19990g).getDelegate();
                                    int i3 = 0;
                                    M19990g = M19990g;
                                    mutableVector2 = mutableVector2;
                                    while (delegate != null) {
                                        if ((delegate.getKindSet() & iM20631a) != 0) {
                                            i3++;
                                            mutableVector2 = mutableVector2;
                                            if (i3 == 1) {
                                                M19990g = delegate;
                                            } else {
                                                if (mutableVector2 == 0) {
                                                    mutableVector2 = new MutableVector(new Modifier.Node[16], 0);
                                                }
                                                if (M19990g != 0) {
                                                    mutableVector2.m16059b(M19990g);
                                                    M19990g = 0;
                                                }
                                                mutableVector2.m16059b(delegate);
                                            }
                                        }
                                        delegate = delegate.getChild();
                                        M19990g = M19990g;
                                        mutableVector2 = mutableVector2;
                                    }
                                    if (i3 == 1) {
                                    }
                                }
                                M19990g = DelegatableNodeKt.m19990g(mutableVector2);
                            }
                        }
                        child2 = child2.getChild();
                    }
                }
            }
            DelegatableNodeKt.m19986c(mutableVector, node);
        }
    }
}
