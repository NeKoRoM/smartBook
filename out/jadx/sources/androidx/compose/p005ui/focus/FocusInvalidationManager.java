package androidx.compose.p005ui.focus;

import androidx.collection.MutableScatterSet;
import androidx.collection.ScatterSetKt;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.internal.InlineClassHelperKt;
import androidx.compose.p005ui.node.DelegatableNodeKt;
import androidx.compose.p005ui.node.DelegatingNode;
import androidx.compose.p005ui.node.NodeKind;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.runtime.internal.StabilityInferred;
import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes3.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0000\u0018\u00002\u00020\u0001B/\u0012\u0018\u0010\u0005\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0004\u0012\u00020\u00040\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\f\u001a\u00020\u0004\"\u0004\b\u0000\u0010\t*\b\u0012\u0004\u0012\u00028\u00000\n2\u0006\u0010\u000b\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001a\u0010\u001bR&\u0010\u0005\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001eR\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00100\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u001fR\u001a\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00130\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u001fR\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00160\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u001fR\u001a\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00100\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u001f¨\u0006$"}, m150671d2 = {"Landroidx/compose/ui/focus/FocusInvalidationManager;", "", "Lkotlin/Function1;", "Lkotlin/Function0;", "", "onRequestApplyChangesListener", "invalidateOwnerFocusState", "<init>", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Landroidx/collection/MutableScatterSet;", "node", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroidx/collection/MutableScatterSet;Ljava/lang/Object;)V", "c", "()V", "Landroidx/compose/ui/focus/FocusTargetNode;", "g", "(Landroidx/compose/ui/focus/FocusTargetNode;)V", "Landroidx/compose/ui/focus/FocusEventModifierNode;", "e", "(Landroidx/compose/ui/focus/FocusEventModifierNode;)V", "Landroidx/compose/ui/focus/FocusPropertiesModifierNode;", "f", "(Landroidx/compose/ui/focus/FocusPropertiesModifierNode;)V", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Z", "a", "Lkotlin/jvm/functions/Function1;", "Lkotlin/jvm/functions/Function0;", "Landroidx/collection/MutableScatterSet;", "focusTargetNodes", "focusEventNodes", "focusPropertiesNodes", "focusTargetsWithInvalidatedFocusEvents", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class FocusInvalidationManager {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Function1 onRequestApplyChangesListener;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Function0 invalidateOwnerFocusState;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final MutableScatterSet focusTargetNodes = ScatterSetKt.m2622a();

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final MutableScatterSet focusEventNodes = ScatterSetKt.m2622a();

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final MutableScatterSet focusPropertiesNodes = ScatterSetKt.m2622a();

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final MutableScatterSet focusTargetsWithInvalidatedFocusEvents = ScatterSetKt.m2622a();

    public FocusInvalidationManager(Function1 function1, Function0 function0) {
        this.onRequestApplyChangesListener = function1;
        this.invalidateOwnerFocusState = function0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:86:0x017a  */
    /* JADX INFO: renamed from: c */
    public final void m17228c() {
        long[] jArr;
        Object[] objArr;
        long[] jArr2;
        Object[] objArr2;
        FocusState focusStateM17351y2;
        int i3;
        int i4;
        long[] jArr3;
        Object[] objArr3;
        boolean z2;
        Object[] objArr4;
        long[] jArr4;
        long[] jArr5;
        long[] jArr6;
        MutableScatterSet mutableScatterSet = this.focusPropertiesNodes;
        Object[] objArr5 = mutableScatterSet.elements;
        long[] jArr7 = mutableScatterSet.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_METADATA java.lang.String;
        int length = jArr7.length - 2;
        char c3 = 7;
        long j3 = -9187201950435737472L;
        int i5 = 1;
        if (length >= 0) {
            int i6 = 0;
            while (true) {
                long j4 = jArr7[i6];
                if ((((~j4) << c3) & j4 & j3) != j3) {
                    int i7 = 8 - ((~(i6 - length)) >>> 31);
                    int i8 = 0;
                    while (i8 < i7) {
                        if ((j4 & 255) < 128) {
                            FocusPropertiesModifierNode focusPropertiesModifierNode = (FocusPropertiesModifierNode) objArr5[(i6 << 3) + i8];
                            if (focusPropertiesModifierNode.getNode().getIsAttached()) {
                                int iM20631a = NodeKind.m20631a(1024);
                                Modifier.Node node = focusPropertiesModifierNode.getNode();
                                MutableVector mutableVector = null;
                                while (node != null) {
                                    if (node instanceof FocusTargetNode) {
                                        this.focusTargetNodes.m2535i((FocusTargetNode) node);
                                    } else {
                                        if ((node.getKindSet() & iM20631a) != 0 && (node instanceof DelegatingNode)) {
                                            Modifier.Node delegate = ((DelegatingNode) node).getDelegate();
                                            int i9 = 0;
                                            while (delegate != null) {
                                                if ((delegate.getKindSet() & iM20631a) != 0) {
                                                    i9++;
                                                    if (i9 == i5) {
                                                        jArr7 = jArr7;
                                                        node = delegate;
                                                    } else {
                                                        if (mutableVector == null) {
                                                            mutableVector = new MutableVector(new Modifier.Node[16], 0);
                                                        }
                                                        if (node != null) {
                                                            mutableVector.m16059b(node);
                                                            node = null;
                                                        }
                                                        mutableVector.m16059b(delegate);
                                                    }
                                                } else {
                                                    jArr7 = jArr7;
                                                }
                                                delegate = delegate.getChild();
                                                jArr7 = jArr7;
                                                i5 = 1;
                                            }
                                            jArr6 = jArr7;
                                            if (i9 == 1) {
                                            }
                                            jArr7 = jArr6;
                                            i5 = 1;
                                        }
                                        node = DelegatableNodeKt.m19990g(mutableVector);
                                        jArr7 = jArr6;
                                        i5 = 1;
                                    }
                                    jArr6 = jArr7;
                                    node = DelegatableNodeKt.m19990g(mutableVector);
                                    jArr7 = jArr6;
                                    i5 = 1;
                                }
                                jArr5 = jArr7;
                                if (!focusPropertiesModifierNode.getNode().getIsAttached()) {
                                    throw new IllegalStateException("visitChildren called on an unattached node");
                                }
                                MutableVector mutableVector2 = new MutableVector(new Modifier.Node[16], 0);
                                Modifier.Node child = focusPropertiesModifierNode.getNode().getChild();
                                if (child == null) {
                                    DelegatableNodeKt.m19986c(mutableVector2, focusPropertiesModifierNode.getNode());
                                } else {
                                    mutableVector2.m16059b(child);
                                }
                                while (mutableVector2.m16074q()) {
                                    Modifier.Node nodeM19990g = (Modifier.Node) mutableVector2.m16079v(mutableVector2.getSize() - 1);
                                    if ((nodeM19990g.getAggregateChildKindSet() & iM20631a) == 0) {
                                        DelegatableNodeKt.m19986c(mutableVector2, nodeM19990g);
                                    } else {
                                        while (nodeM19990g != null) {
                                            if ((nodeM19990g.getKindSet() & iM20631a) != 0) {
                                                MutableVector mutableVector3 = null;
                                                while (nodeM19990g != null) {
                                                    if (nodeM19990g instanceof FocusTargetNode) {
                                                        this.focusTargetNodes.m2535i((FocusTargetNode) nodeM19990g);
                                                    } else if ((nodeM19990g.getKindSet() & iM20631a) != 0 && (nodeM19990g instanceof DelegatingNode)) {
                                                        int i10 = 0;
                                                        for (Modifier.Node delegate2 = ((DelegatingNode) nodeM19990g).getDelegate(); delegate2 != null; delegate2 = delegate2.getChild()) {
                                                            if ((delegate2.getKindSet() & iM20631a) != 0) {
                                                                i10++;
                                                                if (i10 == 1) {
                                                                    nodeM19990g = delegate2;
                                                                } else {
                                                                    if (mutableVector3 == null) {
                                                                        mutableVector3 = new MutableVector(new Modifier.Node[16], 0);
                                                                    }
                                                                    if (nodeM19990g != null) {
                                                                        mutableVector3.m16059b(nodeM19990g);
                                                                        nodeM19990g = null;
                                                                    }
                                                                    mutableVector3.m16059b(delegate2);
                                                                }
                                                            }
                                                        }
                                                        if (i10 == 1) {
                                                        }
                                                    }
                                                    nodeM19990g = DelegatableNodeKt.m19990g(mutableVector3);
                                                }
                                                break;
                                            }
                                            nodeM19990g = nodeM19990g.getChild();
                                        }
                                    }
                                }
                            } else {
                                jArr5 = jArr7;
                            }
                        } else {
                            jArr5 = jArr7;
                        }
                        j4 >>= 8;
                        i8++;
                        jArr7 = jArr5;
                        i5 = 1;
                    }
                    jArr4 = jArr7;
                    if (i7 != 8) {
                        break;
                    }
                } else {
                    jArr4 = jArr7;
                }
                if (i6 == length) {
                    break;
                }
                i6++;
                jArr7 = jArr4;
                c3 = 7;
                j3 = -9187201950435737472L;
                i5 = 1;
            }
        }
        this.focusPropertiesNodes.m2540n();
        MutableScatterSet mutableScatterSet2 = this.focusEventNodes;
        Object[] objArr6 = mutableScatterSet2.elements;
        long[] jArr8 = mutableScatterSet2.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_METADATA java.lang.String;
        int length2 = jArr8.length - 2;
        if (length2 >= 0) {
            int i11 = 0;
            while (true) {
                long j5 = jArr8[i11];
                if ((((~j5) << 7) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i12 = 8 - ((~(i11 - length2)) >>> 31);
                    int i13 = 0;
                    while (i13 < i12) {
                        if ((j5 & 255) < 128) {
                            FocusEventModifierNode focusEventModifierNode = (FocusEventModifierNode) objArr6[(i11 << 3) + i13];
                            if (focusEventModifierNode.getNode().getIsAttached()) {
                                int iM20631a2 = NodeKind.m20631a(1024);
                                Modifier.Node node2 = focusEventModifierNode.getNode();
                                boolean z3 = false;
                                boolean z4 = true;
                                FocusTargetNode focusTargetNode = null;
                                MutableVector mutableVector4 = null;
                                while (node2 != null) {
                                    if (node2 instanceof FocusTargetNode) {
                                        FocusTargetNode focusTargetNode2 = (FocusTargetNode) node2;
                                        if (focusTargetNode != null) {
                                            z3 = true;
                                        }
                                        if (this.focusTargetNodes.m2614b(focusTargetNode2)) {
                                            this.focusTargetsWithInvalidatedFocusEvents.m2535i(focusTargetNode2);
                                            z4 = false;
                                        }
                                        jArr3 = jArr8;
                                        objArr3 = objArr6;
                                        focusTargetNode = focusTargetNode2;
                                    } else {
                                        if ((node2.getKindSet() & iM20631a2) == 0 || !(node2 instanceof DelegatingNode)) {
                                            jArr3 = jArr8;
                                            objArr3 = objArr6;
                                            z2 = z3;
                                        } else {
                                            Modifier.Node delegate3 = ((DelegatingNode) node2).getDelegate();
                                            jArr3 = jArr8;
                                            int i14 = 0;
                                            while (delegate3 != null) {
                                                if ((delegate3.getKindSet() & iM20631a2) != 0) {
                                                    i14++;
                                                    objArr4 = objArr6;
                                                    if (i14 == 1) {
                                                        node2 = delegate3;
                                                    } else {
                                                        MutableVector mutableVector5 = mutableVector4 == null ? new MutableVector(new Modifier.Node[16], 0) : mutableVector4;
                                                        if (node2 != null) {
                                                            mutableVector5.m16059b(node2);
                                                            node2 = null;
                                                        }
                                                        mutableVector5.m16059b(delegate3);
                                                        mutableVector4 = mutableVector5;
                                                        i14 = i14;
                                                    }
                                                    delegate3 = delegate3.getChild();
                                                    objArr6 = objArr4;
                                                    z3 = z3;
                                                } else {
                                                    objArr4 = objArr6;
                                                }
                                                z3 = z3;
                                                delegate3 = delegate3.getChild();
                                                objArr6 = objArr4;
                                                z3 = z3;
                                            }
                                            objArr3 = objArr6;
                                            z2 = z3;
                                            if (i14 == 1) {
                                                jArr8 = jArr3;
                                                objArr6 = objArr3;
                                                z3 = z2;
                                            }
                                        }
                                        z3 = z2;
                                    }
                                    node2 = DelegatableNodeKt.m19990g(mutableVector4);
                                    jArr8 = jArr3;
                                    objArr6 = objArr3;
                                }
                                jArr2 = jArr8;
                                objArr2 = objArr6;
                                boolean z5 = z3;
                                if (!focusEventModifierNode.getNode().getIsAttached()) {
                                    throw new IllegalStateException("visitChildren called on an unattached node");
                                }
                                MutableVector mutableVector6 = new MutableVector(new Modifier.Node[16], 0);
                                Modifier.Node child2 = focusEventModifierNode.getNode().getChild();
                                if (child2 == null) {
                                    DelegatableNodeKt.m19986c(mutableVector6, focusEventModifierNode.getNode());
                                } else {
                                    mutableVector6.m16059b(child2);
                                }
                                boolean z6 = z5;
                                while (mutableVector6.m16074q()) {
                                    Modifier.Node nodeM19990g2 = (Modifier.Node) mutableVector6.m16079v(mutableVector6.getSize() - 1);
                                    if ((nodeM19990g2.getAggregateChildKindSet() & iM20631a2) == 0) {
                                        DelegatableNodeKt.m19986c(mutableVector6, nodeM19990g2);
                                    } else {
                                        while (true) {
                                            if (nodeM19990g2 != null) {
                                                if ((nodeM19990g2.getKindSet() & iM20631a2) != 0) {
                                                    MutableVector mutableVector7 = null;
                                                    while (nodeM19990g2 != null) {
                                                        if (nodeM19990g2 instanceof FocusTargetNode) {
                                                            FocusTargetNode focusTargetNode3 = (FocusTargetNode) nodeM19990g2;
                                                            if (focusTargetNode != null) {
                                                                z6 = true;
                                                            }
                                                            if (this.focusTargetNodes.m2614b(focusTargetNode3)) {
                                                                this.focusTargetsWithInvalidatedFocusEvents.m2535i(focusTargetNode3);
                                                                z4 = false;
                                                            }
                                                            focusTargetNode = focusTargetNode3;
                                                        } else {
                                                            if ((nodeM19990g2.getKindSet() & iM20631a2) != 0 && (nodeM19990g2 instanceof DelegatingNode)) {
                                                                Modifier.Node delegate4 = ((DelegatingNode) nodeM19990g2).getDelegate();
                                                                mutableVector6 = mutableVector6;
                                                                int i15 = 0;
                                                                while (delegate4 != null) {
                                                                    if ((delegate4.getKindSet() & iM20631a2) != 0) {
                                                                        i15++;
                                                                        i4 = iM20631a2;
                                                                        if (i15 == 1) {
                                                                            nodeM19990g2 = delegate4;
                                                                        } else {
                                                                            if (mutableVector7 == null) {
                                                                                mutableVector7 = new MutableVector(new Modifier.Node[16], 0);
                                                                            }
                                                                            if (nodeM19990g2 != null) {
                                                                                mutableVector7.m16059b(nodeM19990g2);
                                                                                nodeM19990g2 = null;
                                                                            }
                                                                            mutableVector7.m16059b(delegate4);
                                                                            i15 = i15;
                                                                        }
                                                                        delegate4 = delegate4.getChild();
                                                                        iM20631a2 = i4;
                                                                    } else {
                                                                        i4 = iM20631a2;
                                                                    }
                                                                    delegate4 = delegate4.getChild();
                                                                    iM20631a2 = i4;
                                                                }
                                                                i3 = iM20631a2;
                                                                if (i15 != 1) {
                                                                    nodeM19990g2 = DelegatableNodeKt.m19990g(mutableVector7);
                                                                }
                                                            }
                                                            mutableVector6 = mutableVector6;
                                                            iM20631a2 = i3;
                                                        }
                                                        i3 = iM20631a2;
                                                        nodeM19990g2 = DelegatableNodeKt.m19990g(mutableVector7);
                                                        mutableVector6 = mutableVector6;
                                                        iM20631a2 = i3;
                                                    }
                                                } else {
                                                    nodeM19990g2 = nodeM19990g2.getChild();
                                                    iM20631a2 = iM20631a2;
                                                }
                                            }
                                        }
                                    }
                                    mutableVector6 = mutableVector6;
                                    iM20631a2 = iM20631a2;
                                }
                                if (z4) {
                                    if (z6) {
                                        focusStateM17351y2 = FocusEventModifierNodeKt.m17216a(focusEventModifierNode);
                                    } else if (focusTargetNode == null || (focusStateM17351y2 = focusTargetNode.m17351y2()) == null) {
                                        focusStateM17351y2 = FocusStateImpl.Inactive;
                                    }
                                    focusEventModifierNode.mo3775B(focusStateM17351y2);
                                }
                            } else {
                                focusEventModifierNode.mo3775B(FocusStateImpl.Inactive);
                                jArr2 = jArr8;
                                objArr2 = objArr6;
                            }
                        } else {
                            jArr2 = jArr8;
                            objArr2 = objArr6;
                        }
                        j5 >>= 8;
                        i13++;
                        jArr8 = jArr2;
                        objArr6 = objArr2;
                    }
                    jArr = jArr8;
                    objArr = objArr6;
                    if (i12 != 8) {
                        break;
                    }
                } else {
                    jArr = jArr8;
                    objArr = objArr6;
                }
                if (i11 == length2) {
                    break;
                }
                i11++;
                jArr8 = jArr;
                objArr6 = objArr;
            }
        }
        this.focusEventNodes.m2540n();
        MutableScatterSet mutableScatterSet3 = this.focusTargetNodes;
        Object[] objArr7 = mutableScatterSet3.elements;
        long[] jArr9 = mutableScatterSet3.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_METADATA java.lang.String;
        int length3 = jArr9.length - 2;
        if (length3 >= 0) {
            int i16 = 0;
            while (true) {
                long j6 = jArr9[i16];
                if ((((~j6) << 7) & j6 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i17 = 8 - ((~(i16 - length3)) >>> 31);
                    for (int i18 = 0; i18 < i17; i18++) {
                        if ((j6 & 255) < 128) {
                            FocusTargetNode focusTargetNode4 = (FocusTargetNode) objArr7[(i16 << 3) + i18];
                            if (focusTargetNode4.getIsAttached()) {
                                FocusStateImpl focusStateImplM17351y2 = focusTargetNode4.m17351y2();
                                focusTargetNode4.m17345E2();
                                if (focusStateImplM17351y2 != focusTargetNode4.m17351y2() || this.focusTargetsWithInvalidatedFocusEvents.m2614b(focusTargetNode4)) {
                                    FocusEventModifierNodeKt.m17218c(focusTargetNode4);
                                }
                            }
                        }
                        j6 >>= 8;
                    }
                    if (i17 != 8) {
                        break;
                    }
                }
                if (i16 == length3) {
                    break;
                } else {
                    i16++;
                }
            }
        }
        this.focusTargetNodes.m2540n();
        this.focusTargetsWithInvalidatedFocusEvents.m2540n();
        this.invalidateOwnerFocusState.invoke();
        if (!this.focusPropertiesNodes.m2617e()) {
            InlineClassHelperKt.m19569b("Unprocessed FocusProperties nodes");
        }
        if (!this.focusEventNodes.m2617e()) {
            InlineClassHelperKt.m19569b("Unprocessed FocusEvent nodes");
        }
        if (this.focusTargetNodes.m2617e()) {
            return;
        }
        InlineClassHelperKt.m19569b("Unprocessed FocusTarget nodes");
    }

    /* JADX INFO: renamed from: d */
    private final void m17229d(MutableScatterSet mutableScatterSet, Object obj) {
        if (mutableScatterSet.m2535i(obj) && this.focusTargetNodes.get_size() + this.focusEventNodes.get_size() + this.focusPropertiesNodes.get_size() == 1) {
            this.onRequestApplyChangesListener.invoke(new FocusInvalidationManager$scheduleInvalidation$1(this));
        }
    }

    /* JADX INFO: renamed from: b */
    public final boolean m17230b() {
        return this.focusTargetNodes.m2618f() || this.focusPropertiesNodes.m2618f() || this.focusEventNodes.m2618f();
    }

    /* JADX INFO: renamed from: e */
    public final void m17231e(FocusEventModifierNode node) {
        m17229d(this.focusEventNodes, node);
    }

    /* JADX INFO: renamed from: f */
    public final void m17232f(FocusPropertiesModifierNode node) {
        m17229d(this.focusPropertiesNodes, node);
    }

    /* JADX INFO: renamed from: g */
    public final void m17233g(FocusTargetNode node) {
        m17229d(this.focusTargetNodes, node);
    }
}
