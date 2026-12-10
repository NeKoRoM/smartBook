package androidx.compose.p005ui.viewinterop;

import android.graphics.Rect;
import android.view.FocusFinder;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.focus.FocusDirection;
import androidx.compose.p005ui.focus.FocusInteropUtils_androidKt;
import androidx.compose.p005ui.focus.FocusOwner;
import androidx.compose.p005ui.focus.FocusProperties;
import androidx.compose.p005ui.focus.FocusPropertiesModifierNode;
import androidx.compose.p005ui.focus.FocusRequester;
import androidx.compose.p005ui.focus.FocusTargetNode;
import androidx.compose.p005ui.focus.FocusTransactionManager;
import androidx.compose.p005ui.focus.FocusTransactionsKt;
import androidx.compose.p005ui.internal.InlineClassHelperKt;
import androidx.compose.p005ui.node.DelegatableNodeKt;
import androidx.compose.p005ui.node.DelegatingNode;
import androidx.compose.p005ui.node.NodeKind;
import androidx.compose.p005ui.node.Owner;
import androidx.compose.runtime.collection.MutableVector;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.TsExtractor;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0002\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0018\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0013J\u0018\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0013J#\u0010\u0018\u001a\u00020\f2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\u0010\u0017\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001a\u0010\u0006J\u000f\u0010\u001b\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001b\u0010\u0006J\u0017\u0010\u001d\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u001f\u0010\u001eR$\u0010%\u001a\u0004\u0018\u00010\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010\u001e\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006&"}, m150671d2 = {"Landroidx/compose/ui/viewinterop/FocusGroupPropertiesNode;", "Landroidx/compose/ui/Modifier$Node;", "Landroidx/compose/ui/focus/FocusPropertiesModifierNode;", "Landroid/view/ViewTreeObserver$OnGlobalFocusChangeListener;", "Landroid/view/View$OnAttachStateChangeListener;", "<init>", "()V", "Landroidx/compose/ui/focus/FocusTargetNode;", "r2", "()Landroidx/compose/ui/focus/FocusTargetNode;", "Landroidx/compose/ui/focus/FocusProperties;", "focusProperties", "", "r1", "(Landroidx/compose/ui/focus/FocusProperties;)V", "Landroidx/compose/ui/focus/FocusDirection;", "focusDirection", "Landroidx/compose/ui/focus/FocusRequester;", "s2", "(I)Landroidx/compose/ui/focus/FocusRequester;", "t2", "Landroid/view/View;", "oldFocus", "newFocus", "onGlobalFocusChanged", "(Landroid/view/View;Landroid/view/View;)V", "b2", "c2", "v", "onViewAttachedToWindow", "(Landroid/view/View;)V", "onViewDetachedFromWindow", TtmlNode.TAG_P, "Landroid/view/View;", "getFocusedChild", "()Landroid/view/View;", "setFocusedChild", "focusedChild", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
final class FocusGroupPropertiesNode extends Modifier.Node implements FocusPropertiesModifierNode, ViewTreeObserver.OnGlobalFocusChangeListener, View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private View focusedChild;

    /* JADX INFO: renamed from: r2 */
    private final FocusTargetNode m23799r2() {
        int iM20631a = NodeKind.m20631a(1024);
        if (!getNode().getIsAttached()) {
            InlineClassHelperKt.m19569b("visitLocalDescendants called on an unattached node");
        }
        Modifier.Node node = getNode();
        if ((node.getAggregateChildKindSet() & iM20631a) != 0) {
            boolean z2 = false;
            for (Modifier.Node child = node.getChild(); child != null; child = child.getChild()) {
                if ((child.getKindSet() & iM20631a) != 0) {
                    Modifier.Node nodeM19990g = child;
                    MutableVector mutableVector = null;
                    while (nodeM19990g != null) {
                        if (nodeM19990g instanceof FocusTargetNode) {
                            FocusTargetNode focusTargetNode = (FocusTargetNode) nodeM19990g;
                            if (z2) {
                                return focusTargetNode;
                            }
                            z2 = true;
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
                }
            }
        }
        throw new IllegalStateException("Could not find focus target of embedded view wrapper");
    }

    @Override // androidx.compose.ui.Modifier.Node
    /* JADX INFO: renamed from: b2 */
    public void mo2914b2() {
        super.mo2914b2();
        FocusGroupNode_androidKt.m23796g(this).addOnAttachStateChangeListener(this);
    }

    @Override // androidx.compose.ui.Modifier.Node
    /* JADX INFO: renamed from: c2 */
    public void mo2965c2() {
        FocusGroupNode_androidKt.m23796g(this).removeOnAttachStateChangeListener(this);
        this.focusedChild = null;
        super.mo2965c2();
    }

    @Override // android.view.ViewTreeObserver.OnGlobalFocusChangeListener
    public void onGlobalFocusChanged(View oldFocus, View newFocus) {
        if (DelegatableNodeKt.m19996m(this).getOwner() == null) {
            return;
        }
        View viewM23796g = FocusGroupNode_androidKt.m23796g(this);
        FocusOwner focusOwner = DelegatableNodeKt.m19997n(this).getFocusOwner();
        Owner ownerM19997n = DelegatableNodeKt.m19997n(this);
        boolean z2 = (oldFocus == null || Intrinsics.m151739e(oldFocus, ownerM19997n) || !FocusGroupNode_androidKt.m23793d(viewM23796g, oldFocus)) ? false : true;
        boolean z3 = (newFocus == null || Intrinsics.m151739e(newFocus, ownerM19997n) || !FocusGroupNode_androidKt.m23793d(viewM23796g, newFocus)) ? false : true;
        if (z2 && z3) {
            this.focusedChild = newFocus;
            return;
        }
        if (!z3) {
            if (!z2) {
                this.focusedChild = null;
                return;
            }
            this.focusedChild = null;
            if (m23799r2().m17351y2().mo17333a()) {
                focusOwner.mo17246e(false, true, false, FocusDirection.INSTANCE.m17207c());
                return;
            }
            return;
        }
        this.focusedChild = newFocus;
        FocusTargetNode focusTargetNodeM23799r2 = m23799r2();
        if (focusTargetNodeM23799r2.m17351y2().mo17334b()) {
            return;
        }
        FocusTransactionManager focusTransactionManagerMo17242a = focusOwner.mo17242a();
        try {
            if (focusTransactionManagerMo17242a.ongoingTransaction) {
                focusTransactionManagerMo17242a.m17365g();
            }
            focusTransactionManagerMo17242a.m17364f();
            FocusTransactionsKt.m17377i(focusTargetNodeM23799r2);
        } finally {
            focusTransactionManagerMo17242a.m17366h();
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View v2) {
        v2.getViewTreeObserver().addOnGlobalFocusChangeListener(this);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View v2) {
        v2.getViewTreeObserver().removeOnGlobalFocusChangeListener(this);
    }

    @Override // androidx.compose.p005ui.focus.FocusPropertiesModifierNode
    /* JADX INFO: renamed from: r1 */
    public void mo4057r1(FocusProperties focusProperties) {
        focusProperties.mo17275e(false);
        focusProperties.mo17280j(new FocusGroupPropertiesNode$applyFocusProperties$1(this));
        focusProperties.mo17277g(new FocusGroupPropertiesNode$applyFocusProperties$2(this));
    }

    /* JADX INFO: renamed from: s2 */
    public final FocusRequester m23800s2(int focusDirection) {
        View viewM23796g = FocusGroupNode_androidKt.m23796g(this);
        if (viewM23796g.isFocused() || viewM23796g.hasFocus()) {
            return FocusRequester.INSTANCE.m17309b();
        }
        FocusOwner focusOwner = DelegatableNodeKt.m19997n(this).getFocusOwner();
        Object objM19997n = DelegatableNodeKt.m19997n(this);
        Intrinsics.m151742h(objM19997n, "null cannot be cast to non-null type android.view.View");
        return FocusInteropUtils_androidKt.m17223b(viewM23796g, FocusInteropUtils_androidKt.m17224c(focusDirection), FocusGroupNode_androidKt.m23795f(focusOwner, (View) objM19997n, viewM23796g)) ? FocusRequester.INSTANCE.m17309b() : FocusRequester.INSTANCE.m17308a();
    }

    /* JADX INFO: renamed from: t2 */
    public final FocusRequester m23801t2(int focusDirection) {
        View viewM23796g = FocusGroupNode_androidKt.m23796g(this);
        if (!viewM23796g.hasFocus()) {
            return FocusRequester.INSTANCE.m17309b();
        }
        FocusOwner focusOwner = DelegatableNodeKt.m19997n(this).getFocusOwner();
        Object objM19997n = DelegatableNodeKt.m19997n(this);
        Intrinsics.m151742h(objM19997n, "null cannot be cast to non-null type android.view.View");
        View view = (View) objM19997n;
        if (!(viewM23796g instanceof ViewGroup)) {
            if (view.requestFocus()) {
                return FocusRequester.INSTANCE.m17309b();
            }
            throw new IllegalStateException("host view did not take focus");
        }
        Rect rectM23795f = FocusGroupNode_androidKt.m23795f(focusOwner, view, viewM23796g);
        Integer numM17224c = FocusInteropUtils_androidKt.m17224c(focusDirection);
        int iIntValue = numM17224c != null ? numM17224c.intValue() : TsExtractor.TS_STREAM_TYPE_HDMV_DTS;
        FocusFinder focusFinder = FocusFinder.getInstance();
        View view2 = this.focusedChild;
        View viewFindNextFocus = view2 != null ? focusFinder.findNextFocus((ViewGroup) view, view2, iIntValue) : focusFinder.findNextFocusFromRect((ViewGroup) view, rectM23795f, iIntValue);
        if (viewFindNextFocus != null && FocusGroupNode_androidKt.m23793d(viewM23796g, viewFindNextFocus)) {
            viewFindNextFocus.requestFocus(iIntValue, rectM23795f);
            return FocusRequester.INSTANCE.m17308a();
        }
        if (view.requestFocus()) {
            return FocusRequester.INSTANCE.m17309b();
        }
        throw new IllegalStateException("host view did not take focus");
    }
}
