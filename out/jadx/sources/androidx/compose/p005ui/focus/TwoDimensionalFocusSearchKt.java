package androidx.compose.p005ui.focus;

import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.geometry.Rect;
import androidx.compose.p005ui.layout.BeyondBoundsLayout;
import androidx.compose.p005ui.node.DelegatableNode;
import androidx.compose.p005ui.node.DelegatableNodeKt;
import androidx.compose.p005ui.node.DelegatingNode;
import androidx.compose.p005ui.node.NodeKind;
import androidx.compose.runtime.collection.MutableVector;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0014\u001a>\u0010\b\u001a\u0004\u0018\u00010\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00060\u0005H\u0000ø\u0001\u0000¢\u0006\u0004\b\b\u0010\t\u001a2\u0010\n\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00060\u0005H\u0000ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a:\u0010\r\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\f\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u00012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00060\u0005H\u0002ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a:\u0010\u000f\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\f\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u00012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00060\u0005H\u0002ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u000e\u001a!\u0010\u0014\u001a\u00020\u0013*\u00020\u00102\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00000\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015\u001a.\u0010\u0017\u001a\u0004\u0018\u00010\u0000*\b\u0012\u0004\u0012\u00020\u00000\u00112\u0006\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0001H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018\u001a2\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0001H\u0002ø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u001d\u001a2\u0010!\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u00032\u0006\u0010\u001f\u001a\u00020\u00032\u0006\u0010 \u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0001H\u0002ø\u0001\u0000¢\u0006\u0004\b!\u0010\u001d\u001a\u0013\u0010\"\u001a\u00020\u0003*\u00020\u0003H\u0002¢\u0006\u0004\b\"\u0010#\u001a\u0013\u0010$\u001a\u00020\u0003*\u00020\u0003H\u0002¢\u0006\u0004\b$\u0010#\u001a\u0013\u0010%\u001a\u00020\u0000*\u00020\u0000H\u0002¢\u0006\u0004\b%\u0010&\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006'"}, m150671d2 = {"Landroidx/compose/ui/focus/FocusTargetNode;", "Landroidx/compose/ui/focus/FocusDirection;", "direction", "Landroidx/compose/ui/geometry/Rect;", "previouslyFocusedRect", "Lkotlin/Function1;", "", "onFound", "t", "(Landroidx/compose/ui/focus/FocusTargetNode;ILandroidx/compose/ui/geometry/Rect;Lkotlin/jvm/functions/Function1;)Ljava/lang/Boolean;", CampaignEx.JSON_KEY_AD_K, "(Landroidx/compose/ui/focus/FocusTargetNode;ILkotlin/jvm/functions/Function1;)Z", "focusedItem", "l", "(Landroidx/compose/ui/focus/FocusTargetNode;Landroidx/compose/ui/geometry/Rect;ILkotlin/jvm/functions/Function1;)Z", "r", "Landroidx/compose/ui/node/DelegatableNode;", "Landroidx/compose/runtime/collection/MutableVector;", "accessibleChildren", "", "i", "(Landroidx/compose/ui/node/DelegatableNode;Landroidx/compose/runtime/collection/MutableVector;)V", "focusRect", "j", "(Landroidx/compose/runtime/collection/MutableVector;Landroidx/compose/ui/geometry/Rect;I)Landroidx/compose/ui/focus/FocusTargetNode;", "proposedCandidate", "currentCandidate", "focusedRect", "m", "(Landroidx/compose/ui/geometry/Rect;Landroidx/compose/ui/geometry/Rect;Landroidx/compose/ui/geometry/Rect;I)Z", "source", "rect1", "rect2", "c", "s", "(Landroidx/compose/ui/geometry/Rect;)Landroidx/compose/ui/geometry/Rect;", "h", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/ui/focus/FocusTargetNode;)Landroidx/compose/ui/focus/FocusTargetNode;", "ui_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class TwoDimensionalFocusSearchKt {

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f26355a;

        static {
            int[] iArr = new int[FocusStateImpl.values().length];
            try {
                iArr[FocusStateImpl.ActiveParent.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[FocusStateImpl.Active.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[FocusStateImpl.Captured.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[FocusStateImpl.Inactive.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f26355a = iArr;
        }
    }

    /* JADX INFO: renamed from: b */
    private static final FocusTargetNode m17403b(FocusTargetNode focusTargetNode) {
        if (focusTargetNode.m17351y2() != FocusStateImpl.ActiveParent) {
            throw new IllegalStateException("Searching for active node in inactive hierarchy");
        }
        FocusTargetNode focusTargetNodeM17384b = FocusTraversalKt.m17384b(focusTargetNode);
        if (focusTargetNodeM17384b != null) {
            return focusTargetNodeM17384b;
        }
        throw new IllegalStateException("ActiveParent must have a focusedChild");
    }

    /* JADX INFO: renamed from: c */
    private static final boolean m17404c(Rect rect, Rect rect2, Rect rect3, int i3) {
        if (m17405d(rect3, i3, rect) || !m17405d(rect2, i3, rect)) {
            return false;
        }
        if (m17406e(rect3, i3, rect)) {
            FocusDirection.Companion companion = FocusDirection.INSTANCE;
            if (!FocusDirection.m17201l(i3, companion.m17208d()) && !FocusDirection.m17201l(i3, companion.m17211g()) && m17407f(rect2, i3, rect) >= m17408g(rect3, i3, rect)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: d */
    private static final boolean m17405d(Rect rect, int i3, Rect rect2) {
        FocusDirection.Companion companion = FocusDirection.INSTANCE;
        if (!(FocusDirection.m17201l(i3, companion.m17208d()) ? true : FocusDirection.m17201l(i3, companion.m17211g()))) {
            if (!(FocusDirection.m17201l(i3, companion.m17212h()) ? true : FocusDirection.m17201l(i3, companion.m17205a()))) {
                throw new IllegalStateException("This function should only be used for 2-D focus search");
            }
            if (rect.m17497p() > rect2.m17496o() && rect.m17496o() < rect2.m17497p()) {
                return true;
            }
        } else if (rect.m17490i() > rect2.m17499r() && rect.m17499r() < rect2.m17490i()) {
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: e */
    private static final boolean m17406e(Rect rect, int i3, Rect rect2) {
        FocusDirection.Companion companion = FocusDirection.INSTANCE;
        if (FocusDirection.m17201l(i3, companion.m17208d())) {
            if (rect2.m17496o() < rect.m17497p()) {
                return false;
            }
        } else if (FocusDirection.m17201l(i3, companion.m17211g())) {
            if (rect2.m17497p() > rect.m17496o()) {
                return false;
            }
        } else if (FocusDirection.m17201l(i3, companion.m17212h())) {
            if (rect2.m17499r() < rect.m17490i()) {
                return false;
            }
        } else {
            if (!FocusDirection.m17201l(i3, companion.m17205a())) {
                throw new IllegalStateException("This function should only be used for 2-D focus search");
            }
            if (rect2.m17490i() > rect.m17499r()) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: f */
    private static final float m17407f(Rect rect, int i3, Rect rect2) {
        float fM17499r;
        float fM17490i;
        float fM17499r2;
        float fM17490i2;
        float f3;
        FocusDirection.Companion companion = FocusDirection.INSTANCE;
        if (!FocusDirection.m17201l(i3, companion.m17208d())) {
            if (FocusDirection.m17201l(i3, companion.m17211g())) {
                fM17499r = rect.m17496o();
                fM17490i = rect2.m17497p();
            } else if (FocusDirection.m17201l(i3, companion.m17212h())) {
                fM17499r2 = rect2.m17499r();
                fM17490i2 = rect.m17490i();
            } else {
                if (!FocusDirection.m17201l(i3, companion.m17205a())) {
                    throw new IllegalStateException("This function should only be used for 2-D focus search");
                }
                fM17499r = rect.m17499r();
                fM17490i = rect2.m17490i();
            }
            f3 = fM17499r - fM17490i;
            return Math.max(0.0f, f3);
        }
        fM17499r2 = rect2.m17496o();
        fM17490i2 = rect.m17497p();
        f3 = fM17499r2 - fM17490i2;
        return Math.max(0.0f, f3);
    }

    /* JADX INFO: renamed from: g */
    private static final float m17408g(Rect rect, int i3, Rect rect2) {
        float fM17490i;
        float fM17490i2;
        float fM17499r;
        float fM17499r2;
        float f3;
        FocusDirection.Companion companion = FocusDirection.INSTANCE;
        if (!FocusDirection.m17201l(i3, companion.m17208d())) {
            if (FocusDirection.m17201l(i3, companion.m17211g())) {
                fM17490i = rect.m17497p();
                fM17490i2 = rect2.m17497p();
            } else if (FocusDirection.m17201l(i3, companion.m17212h())) {
                fM17499r = rect2.m17499r();
                fM17499r2 = rect.m17499r();
            } else {
                if (!FocusDirection.m17201l(i3, companion.m17205a())) {
                    throw new IllegalStateException("This function should only be used for 2-D focus search");
                }
                fM17490i = rect.m17490i();
                fM17490i2 = rect2.m17490i();
            }
            f3 = fM17490i - fM17490i2;
            return Math.max(1.0f, f3);
        }
        fM17499r = rect2.m17496o();
        fM17499r2 = rect.m17496o();
        f3 = fM17499r - fM17499r2;
        return Math.max(1.0f, f3);
    }

    /* JADX INFO: renamed from: h */
    private static final Rect m17409h(Rect rect) {
        return new Rect(rect.m17497p(), rect.m17490i(), rect.m17497p(), rect.m17490i());
    }

    /* JADX INFO: renamed from: i */
    private static final void m17410i(DelegatableNode delegatableNode, MutableVector mutableVector) {
        int iM20631a = NodeKind.m20631a(1024);
        if (!delegatableNode.getNode().getIsAttached()) {
            throw new IllegalStateException("visitChildren called on an unattached node");
        }
        MutableVector mutableVector2 = new MutableVector(new Modifier.Node[16], 0);
        Modifier.Node child = delegatableNode.getNode().getChild();
        if (child == null) {
            DelegatableNodeKt.m19986c(mutableVector2, delegatableNode.getNode());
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
                                FocusTargetNode focusTargetNode = (FocusTargetNode) nodeM19990g;
                                if (focusTargetNode.getIsAttached() && !DelegatableNodeKt.m19996m(focusTargetNode).getIsDeactivated()) {
                                    if (focusTargetNode.m17349w2().getCanFocus()) {
                                        mutableVector.m16059b(focusTargetNode);
                                    } else {
                                        m17410i(focusTargetNode, mutableVector);
                                    }
                                }
                            } else if ((nodeM19990g.getKindSet() & iM20631a) != 0 && (nodeM19990g instanceof DelegatingNode)) {
                                int i3 = 0;
                                for (Modifier.Node delegate = ((DelegatingNode) nodeM19990g).getDelegate(); delegate != null; delegate = delegate.getChild()) {
                                    if ((delegate.getKindSet() & iM20631a) != 0) {
                                        i3++;
                                        if (i3 == 1) {
                                            nodeM19990g = delegate;
                                        } else {
                                            if (mutableVector3 == null) {
                                                mutableVector3 = new MutableVector(new Modifier.Node[16], 0);
                                            }
                                            if (nodeM19990g != null) {
                                                mutableVector3.m16059b(nodeM19990g);
                                                nodeM19990g = null;
                                            }
                                            mutableVector3.m16059b(delegate);
                                        }
                                    }
                                }
                                if (i3 == 1) {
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
    }

    /* JADX INFO: renamed from: j */
    private static final FocusTargetNode m17411j(MutableVector mutableVector, Rect rect, int i3) {
        Rect rectM17482A;
        FocusDirection.Companion companion = FocusDirection.INSTANCE;
        if (FocusDirection.m17201l(i3, companion.m17208d())) {
            rectM17482A = rect.m17482A(rect.m17503v() + 1, 0.0f);
        } else if (FocusDirection.m17201l(i3, companion.m17211g())) {
            rectM17482A = rect.m17482A(-(rect.m17503v() + 1), 0.0f);
        } else if (FocusDirection.m17201l(i3, companion.m17212h())) {
            rectM17482A = rect.m17482A(0.0f, rect.m17495n() + 1);
        } else {
            if (!FocusDirection.m17201l(i3, companion.m17205a())) {
                throw new IllegalStateException("This function should only be used for 2-D focus search");
            }
            rectM17482A = rect.m17482A(0.0f, -(rect.m17495n() + 1));
        }
        int size = mutableVector.getSize();
        FocusTargetNode focusTargetNode = null;
        if (size > 0) {
            Object[] content = mutableVector.getContent();
            int i4 = 0;
            do {
                FocusTargetNode focusTargetNode2 = (FocusTargetNode) content[i4];
                if (FocusTraversalKt.m17389g(focusTargetNode2)) {
                    Rect rectM17386d = FocusTraversalKt.m17386d(focusTargetNode2);
                    if (m17414m(rectM17386d, rectM17482A, rect, i3)) {
                        focusTargetNode = focusTargetNode2;
                        rectM17482A = rectM17386d;
                    }
                }
                i4++;
            } while (i4 < size);
        }
        return focusTargetNode;
    }

    /* JADX INFO: renamed from: k */
    public static final boolean m17412k(FocusTargetNode focusTargetNode, int i3, Function1 function1) {
        Rect rectM17409h;
        MutableVector mutableVector = new MutableVector(new FocusTargetNode[16], 0);
        m17410i(focusTargetNode, mutableVector);
        if (mutableVector.getSize() <= 1) {
            FocusTargetNode focusTargetNode2 = (FocusTargetNode) (mutableVector.m16073p() ? null : mutableVector.getContent()[0]);
            if (focusTargetNode2 != null) {
                return ((Boolean) function1.invoke(focusTargetNode2)).booleanValue();
            }
            return false;
        }
        FocusDirection.Companion companion = FocusDirection.INSTANCE;
        if (FocusDirection.m17201l(i3, companion.m17206b())) {
            i3 = companion.m17211g();
        }
        if (FocusDirection.m17201l(i3, companion.m17211g()) ? true : FocusDirection.m17201l(i3, companion.m17205a())) {
            rectM17409h = m17420s(FocusTraversalKt.m17386d(focusTargetNode));
        } else {
            if (!(FocusDirection.m17201l(i3, companion.m17208d()) ? true : FocusDirection.m17201l(i3, companion.m17212h()))) {
                throw new IllegalStateException("This function should only be used for 2-D focus search");
            }
            rectM17409h = m17409h(FocusTraversalKt.m17386d(focusTargetNode));
        }
        FocusTargetNode focusTargetNodeM17411j = m17411j(mutableVector, rectM17409h, i3);
        if (focusTargetNodeM17411j != null) {
            return ((Boolean) function1.invoke(focusTargetNodeM17411j)).booleanValue();
        }
        return false;
    }

    /* JADX INFO: renamed from: l */
    private static final boolean m17413l(final FocusTargetNode focusTargetNode, final Rect rect, final int i3, final Function1 function1) {
        if (m17419r(focusTargetNode, rect, i3, function1)) {
            return true;
        }
        Boolean bool = (Boolean) BeyondBoundsLayoutKt.m17184a(focusTargetNode, i3, new Function1<BeyondBoundsLayout.BeyondBoundsScope, Boolean>() { // from class: androidx.compose.ui.focus.TwoDimensionalFocusSearchKt$generateAndSearchChildren$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(BeyondBoundsLayout.BeyondBoundsScope beyondBoundsScope) {
                boolean zM17419r = TwoDimensionalFocusSearchKt.m17419r(focusTargetNode, rect, i3, function1);
                Boolean boolValueOf = Boolean.valueOf(zM17419r);
                if (zM17419r || !beyondBoundsScope.getHasMoreContent()) {
                    return boolValueOf;
                }
                return null;
            }
        });
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    /* JADX INFO: renamed from: m */
    private static final boolean m17414m(Rect rect, Rect rect2, Rect rect3, int i3) {
        if (m17415n(rect, i3, rect3)) {
            return !m17415n(rect2, i3, rect3) || m17404c(rect3, rect, rect2, i3) || (!m17404c(rect3, rect2, rect, i3) && m17418q(i3, rect3, rect) < m17418q(i3, rect3, rect2));
        }
        return false;
    }

    /* JADX INFO: renamed from: n */
    private static final boolean m17415n(Rect rect, int i3, Rect rect2) {
        FocusDirection.Companion companion = FocusDirection.INSTANCE;
        if (FocusDirection.m17201l(i3, companion.m17208d())) {
            if ((rect2.m17497p() <= rect.m17497p() && rect2.m17496o() < rect.m17497p()) || rect2.m17496o() <= rect.m17496o()) {
                return false;
            }
        } else if (FocusDirection.m17201l(i3, companion.m17211g())) {
            if ((rect2.m17496o() >= rect.m17496o() && rect2.m17497p() > rect.m17496o()) || rect2.m17497p() >= rect.m17497p()) {
                return false;
            }
        } else if (FocusDirection.m17201l(i3, companion.m17212h())) {
            if ((rect2.m17490i() <= rect.m17490i() && rect2.m17499r() < rect.m17490i()) || rect2.m17499r() <= rect.m17499r()) {
                return false;
            }
        } else {
            if (!FocusDirection.m17201l(i3, companion.m17205a())) {
                throw new IllegalStateException("This function should only be used for 2-D focus search");
            }
            if ((rect2.m17499r() >= rect.m17499r() && rect2.m17490i() > rect.m17499r()) || rect2.m17490i() >= rect.m17490i()) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: o */
    private static final float m17416o(Rect rect, int i3, Rect rect2) {
        float fM17499r;
        float fM17490i;
        float fM17499r2;
        float fM17490i2;
        float f3;
        FocusDirection.Companion companion = FocusDirection.INSTANCE;
        if (!FocusDirection.m17201l(i3, companion.m17208d())) {
            if (FocusDirection.m17201l(i3, companion.m17211g())) {
                fM17499r = rect.m17496o();
                fM17490i = rect2.m17497p();
            } else if (FocusDirection.m17201l(i3, companion.m17212h())) {
                fM17499r2 = rect2.m17499r();
                fM17490i2 = rect.m17490i();
            } else {
                if (!FocusDirection.m17201l(i3, companion.m17205a())) {
                    throw new IllegalStateException("This function should only be used for 2-D focus search");
                }
                fM17499r = rect.m17499r();
                fM17490i = rect2.m17490i();
            }
            f3 = fM17499r - fM17490i;
            return Math.max(0.0f, f3);
        }
        fM17499r2 = rect2.m17496o();
        fM17490i2 = rect.m17497p();
        f3 = fM17499r2 - fM17490i2;
        return Math.max(0.0f, f3);
    }

    /* JADX INFO: renamed from: p */
    private static final float m17417p(Rect rect, int i3, Rect rect2) {
        float f3;
        float fM17496o;
        float fM17496o2;
        float fM17503v;
        FocusDirection.Companion companion = FocusDirection.INSTANCE;
        if (FocusDirection.m17201l(i3, companion.m17208d()) ? true : FocusDirection.m17201l(i3, companion.m17211g())) {
            f3 = 2;
            fM17496o = rect2.m17499r() + (rect2.m17495n() / f3);
            fM17496o2 = rect.m17499r();
            fM17503v = rect.m17495n();
        } else {
            if (!(FocusDirection.m17201l(i3, companion.m17212h()) ? true : FocusDirection.m17201l(i3, companion.m17205a()))) {
                throw new IllegalStateException("This function should only be used for 2-D focus search");
            }
            f3 = 2;
            fM17496o = rect2.m17496o() + (rect2.m17503v() / f3);
            fM17496o2 = rect.m17496o();
            fM17503v = rect.m17503v();
        }
        return fM17496o - (fM17496o2 + (fM17503v / f3));
    }

    /* JADX INFO: renamed from: q */
    private static final long m17418q(int i3, Rect rect, Rect rect2) {
        long jAbs = (long) Math.abs(m17416o(rect2, i3, rect));
        long jAbs2 = (long) Math.abs(m17417p(rect2, i3, rect));
        return (((long) 13) * jAbs * jAbs) + (jAbs2 * jAbs2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r */
    public static final boolean m17419r(FocusTargetNode focusTargetNode, Rect rect, int i3, Function1 function1) {
        FocusTargetNode focusTargetNodeM17411j;
        MutableVector mutableVector = new MutableVector(new FocusTargetNode[16], 0);
        int iM20631a = NodeKind.m20631a(1024);
        if (!focusTargetNode.getNode().getIsAttached()) {
            throw new IllegalStateException("visitChildren called on an unattached node");
        }
        MutableVector mutableVector2 = new MutableVector(new Modifier.Node[16], 0);
        Modifier.Node child = focusTargetNode.getNode().getChild();
        if (child == null) {
            DelegatableNodeKt.m19986c(mutableVector2, focusTargetNode.getNode());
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
                                FocusTargetNode focusTargetNode2 = (FocusTargetNode) nodeM19990g;
                                if (focusTargetNode2.getIsAttached()) {
                                    mutableVector.m16059b(focusTargetNode2);
                                }
                            } else if ((nodeM19990g.getKindSet() & iM20631a) != 0 && (nodeM19990g instanceof DelegatingNode)) {
                                int i4 = 0;
                                for (Modifier.Node delegate = ((DelegatingNode) nodeM19990g).getDelegate(); delegate != null; delegate = delegate.getChild()) {
                                    if ((delegate.getKindSet() & iM20631a) != 0) {
                                        i4++;
                                        if (i4 == 1) {
                                            nodeM19990g = delegate;
                                        } else {
                                            if (mutableVector3 == null) {
                                                mutableVector3 = new MutableVector(new Modifier.Node[16], 0);
                                            }
                                            if (nodeM19990g != null) {
                                                mutableVector3.m16059b(nodeM19990g);
                                                nodeM19990g = null;
                                            }
                                            mutableVector3.m16059b(delegate);
                                        }
                                    }
                                }
                                if (i4 == 1) {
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
        while (mutableVector.m16074q() && (focusTargetNodeM17411j = m17411j(mutableVector, rect, i3)) != null) {
            if (focusTargetNodeM17411j.m17349w2().getCanFocus()) {
                return ((Boolean) function1.invoke(focusTargetNodeM17411j)).booleanValue();
            }
            if (m17413l(focusTargetNodeM17411j, rect, i3, function1)) {
                return true;
            }
            mutableVector.m16077t(focusTargetNodeM17411j);
        }
        return false;
    }

    /* JADX INFO: renamed from: s */
    private static final Rect m17420s(Rect rect) {
        return new Rect(rect.m17496o(), rect.m17499r(), rect.m17496o(), rect.m17499r());
    }

    /* JADX INFO: renamed from: t */
    public static final Boolean m17421t(FocusTargetNode focusTargetNode, int i3, Rect rect, Function1 function1) {
        FocusStateImpl focusStateImplM17351y2 = focusTargetNode.m17351y2();
        int[] iArr = WhenMappings.f26355a;
        int i4 = iArr[focusStateImplM17351y2.ordinal()];
        if (i4 != 1) {
            if (i4 == 2 || i4 == 3) {
                return Boolean.valueOf(m17412k(focusTargetNode, i3, function1));
            }
            if (i4 != 4) {
                throw new NoWhenBranchMatchedException();
            }
            if (focusTargetNode.m17349w2().getCanFocus()) {
                return (Boolean) function1.invoke(focusTargetNode);
            }
            return rect == null ? Boolean.valueOf(m17412k(focusTargetNode, i3, function1)) : Boolean.valueOf(m17419r(focusTargetNode, rect, i3, function1));
        }
        FocusTargetNode focusTargetNodeM17388f = FocusTraversalKt.m17388f(focusTargetNode);
        if (focusTargetNodeM17388f == null) {
            throw new IllegalStateException("ActiveParent must have a focusedChild");
        }
        int i5 = iArr[focusTargetNodeM17388f.m17351y2().ordinal()];
        if (i5 == 1) {
            Boolean boolM17421t = m17421t(focusTargetNodeM17388f, i3, rect, function1);
            if (!Intrinsics.m151739e(boolM17421t, Boolean.FALSE)) {
                return boolM17421t;
            }
            if (rect == null) {
                rect = FocusTraversalKt.m17386d(m17403b(focusTargetNodeM17388f));
            }
            return Boolean.valueOf(m17413l(focusTargetNode, rect, i3, function1));
        }
        if (i5 == 2 || i5 == 3) {
            if (rect == null) {
                rect = FocusTraversalKt.m17386d(focusTargetNodeM17388f);
            }
            return Boolean.valueOf(m17413l(focusTargetNode, rect, i3, function1));
        }
        if (i5 != 4) {
            throw new NoWhenBranchMatchedException();
        }
        throw new IllegalStateException("ActiveParent must have a focusedChild");
    }
}
