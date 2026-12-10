package androidx.compose.p005ui.focus;

import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.layout.PinnableContainer;
import androidx.compose.p005ui.layout.PinnableContainerKt;
import androidx.compose.p005ui.node.CompositionLocalConsumerModifierNodeKt;
import androidx.compose.p005ui.node.DelegatableNodeKt;
import androidx.compose.p005ui.node.DelegatingNode;
import androidx.compose.p005ui.node.NodeKind;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.runtime.saveable.SaveableStateRegistry;
import androidx.compose.runtime.saveable.SaveableStateRegistryKt;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0001¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\u0001¢\u0006\u0004\b\u0004\u0010\u0003\u001a\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0005*\u00020\u0000H\u0000¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m150671d2 = {"Landroidx/compose/ui/focus/FocusTargetNode;", "", "c", "(Landroidx/compose/ui/focus/FocusTargetNode;)Z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/compose/ui/layout/PinnableContainer$PinnedHandle;", "a", "(Landroidx/compose/ui/focus/FocusTargetNode;)Landroidx/compose/ui/layout/PinnableContainer$PinnedHandle;", "ui_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class FocusRestorerKt {
    /* JADX INFO: renamed from: a */
    public static final PinnableContainer.PinnedHandle m17324a(FocusTargetNode focusTargetNode) {
        PinnableContainer pinnableContainer;
        FocusTargetNode focusTargetNodeM17384b = FocusTraversalKt.m17384b(focusTargetNode);
        if (focusTargetNodeM17384b == null || (pinnableContainer = (PinnableContainer) CompositionLocalConsumerModifierNodeKt.m19983a(focusTargetNodeM17384b, PinnableContainerKt.m19777a())) == null) {
            return null;
        }
        return pinnableContainer.mo6290a();
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m17325b(FocusTargetNode focusTargetNode) {
        SaveableStateRegistry saveableStateRegistry;
        Object objMo6338f;
        if (focusTargetNode.getPreviouslyFocusedChildHash() == 0 && (saveableStateRegistry = (SaveableStateRegistry) CompositionLocalConsumerModifierNodeKt.m19983a(focusTargetNode, SaveableStateRegistryKt.m16588d())) != null && (objMo6338f = saveableStateRegistry.mo6338f("previouslyFocusedChildHash")) != null) {
            focusTargetNode.m17347G2(((Integer) objMo6338f).intValue());
        }
        if (focusTargetNode.getPreviouslyFocusedChildHash() == 0) {
            return false;
        }
        int iM20631a = NodeKind.m20631a(1024);
        if (!focusTargetNode.getNode().getIsAttached()) {
            throw new IllegalStateException("visitChildren called on an unattached node");
        }
        MutableVector mutableVector = new MutableVector(new Modifier.Node[16], 0);
        Modifier.Node child = focusTargetNode.getNode().getChild();
        if (child == null) {
            DelegatableNodeKt.m19986c(mutableVector, focusTargetNode.getNode());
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
                                FocusTargetNode focusTargetNode2 = (FocusTargetNode) nodeM19990g;
                                if (focusTargetNode2.getIsAttached() && DelegatableNodeKt.m19996m(focusTargetNode2).getCompositeKeyHash() == focusTargetNode.getPreviouslyFocusedChildHash()) {
                                    return m17325b(focusTargetNode2) || FocusTransactionsKt.m17378j(focusTargetNode2);
                                }
                            } else if ((nodeM19990g.getKindSet() & iM20631a) != 0 && (nodeM19990g instanceof DelegatingNode)) {
                                int i3 = 0;
                                for (Modifier.Node delegate = ((DelegatingNode) nodeM19990g).getDelegate(); delegate != null; delegate = delegate.getChild()) {
                                    if ((delegate.getKindSet() & iM20631a) != 0) {
                                        i3++;
                                        if (i3 == 1) {
                                            nodeM19990g = delegate;
                                        } else {
                                            if (mutableVector2 == null) {
                                                mutableVector2 = new MutableVector(new Modifier.Node[16], 0);
                                            }
                                            if (nodeM19990g != null) {
                                                mutableVector2.m16059b(nodeM19990g);
                                                nodeM19990g = null;
                                            }
                                            mutableVector2.m16059b(delegate);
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
        return false;
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m17326c(final FocusTargetNode focusTargetNode) {
        if (!focusTargetNode.m17351y2().mo17334b()) {
            return false;
        }
        int iM20631a = NodeKind.m20631a(1024);
        if (!focusTargetNode.getNode().getIsAttached()) {
            throw new IllegalStateException("visitChildren called on an unattached node");
        }
        MutableVector mutableVector = new MutableVector(new Modifier.Node[16], 0);
        Modifier.Node child = focusTargetNode.getNode().getChild();
        if (child == null) {
            DelegatableNodeKt.m19986c(mutableVector, focusTargetNode.getNode());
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
                                FocusTargetNode focusTargetNode2 = (FocusTargetNode) nodeM19990g;
                                if (focusTargetNode2.m17351y2().mo17334b()) {
                                    focusTargetNode.m17347G2(DelegatableNodeKt.m19996m(focusTargetNode2).getCompositeKeyHash());
                                    SaveableStateRegistry saveableStateRegistry = (SaveableStateRegistry) CompositionLocalConsumerModifierNodeKt.m19983a(focusTargetNode, SaveableStateRegistryKt.m16588d());
                                    if (saveableStateRegistry != null) {
                                        saveableStateRegistry.mo6334b("previouslyFocusedChildHash", new Function0<Object>() { // from class: androidx.compose.ui.focus.FocusRestorerKt$saveFocusedChild$1$1
                                            {
                                                super(0);
                                            }

                                            @Override // kotlin.jvm.functions.Function0
                                            public final Object invoke() {
                                                return Integer.valueOf(focusTargetNode.getPreviouslyFocusedChildHash());
                                            }
                                        });
                                    }
                                    return true;
                                }
                            } else if ((nodeM19990g.getKindSet() & iM20631a) != 0 && (nodeM19990g instanceof DelegatingNode)) {
                                int i3 = 0;
                                for (Modifier.Node delegate = ((DelegatingNode) nodeM19990g).getDelegate(); delegate != null; delegate = delegate.getChild()) {
                                    if ((delegate.getKindSet() & iM20631a) != 0) {
                                        i3++;
                                        if (i3 == 1) {
                                            nodeM19990g = delegate;
                                        } else {
                                            if (mutableVector2 == null) {
                                                mutableVector2 = new MutableVector(new Modifier.Node[16], 0);
                                            }
                                            if (nodeM19990g != null) {
                                                mutableVector2.m16059b(nodeM19990g);
                                                nodeM19990g = null;
                                            }
                                            mutableVector2.m16059b(delegate);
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
        return false;
    }
}
