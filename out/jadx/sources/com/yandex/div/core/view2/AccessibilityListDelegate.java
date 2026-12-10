package com.yandex.div.core.view2;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.widget.Button;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewGroupKt;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerViewAccessibilityDelegate;
import com.json.C13832nb;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.div.core.view2.backbutton.BackHandlingRecyclerView;
import com.yandex.div.core.view2.backbutton.BackKeyPressedHelper;
import com.yandex.div.core.widget.DivViewWrapper;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.SequencesKt;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\b\u0000\u0018\u00002\u00020\u0001:\u0002=>B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\bJ\u000f\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\bJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0013\u0010\u000f\u001a\u00020\u0006*\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0013\u0010\u0012\u001a\u00020\u0006*\u00020\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0014\u0010\bJ\u0013\u0010\u0015\u001a\u00020\u0006*\u00020\u000eH\u0002¢\u0006\u0004\b\u0015\u0010\u0010J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ)\u0010\"\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020\u001e2\b\u0010!\u001a\u0004\u0018\u00010 H\u0016¢\u0006\u0004\b\"\u0010#R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R$\u0010*\u001a\u0012\u0012\u0004\u0012\u00020'0&j\b\u0012\u0004\u0012\u00020'`(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010)R\u0014\u0010.\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0018\u00101\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R$\u00106\u001a\u00020\u000b2\u0006\u00102\u001a\u00020\u000b8\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\b\"\u00103\"\u0004\b4\u00105R\u0018\u00109\u001a\u00020\u000e*\u00020\u000e8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b7\u00108R\u001a\u0010<\u001a\u0004\u0018\u00010\u000e*\u00020\u00118BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b:\u0010;¨\u0006?"}, m150671d2 = {"Lcom/yandex/div/core/view2/AccessibilityListDelegate;", "Landroidx/recyclerview/widget/RecyclerViewAccessibilityDelegate;", "Lcom/yandex/div/core/view2/backbutton/BackHandlingRecyclerView;", "recyclerView", "<init>", "(Lcom/yandex/div/core/view2/backbutton/BackHandlingRecyclerView;)V", "", "w", "()V", "x", "v", "", "C", "()Z", "Landroid/view/View;", "F", "(Landroid/view/View;)V", "Landroid/view/ViewGroup;", "B", "(Landroid/view/ViewGroup;)V", "D", "y", "Landroidx/core/view/AccessibilityDelegateCompat;", C13832nb.f102296q, "()Landroidx/core/view/AccessibilityDelegateCompat;", "host", "Landroidx/core/view/accessibility/AccessibilityNodeInfoCompat;", "info", "g", "(Landroid/view/View;Landroidx/core/view/accessibility/AccessibilityNodeInfoCompat;)V", "", "action", "Landroid/os/Bundle;", "args", "j", "(Landroid/view/View;ILandroid/os/Bundle;)Z", "f", "Lcom/yandex/div/core/view2/backbutton/BackHandlingRecyclerView;", "Ljava/util/ArrayList;", "Lcom/yandex/div/core/view2/AccessibilityListDelegate$ViewAccessibilityState;", "Lkotlin/collections/ArrayList;", "Ljava/util/ArrayList;", "list", "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "h", "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "visibilityListener", "i", "Landroidx/core/view/AccessibilityDelegateCompat;", "itemDelegate", "value", "Z", "E", "(Z)V", "isItemsFocusActive", "A", "(Landroid/view/View;)Landroid/view/View;", "unwrap", "z", "(Landroid/view/ViewGroup;)Landroid/view/View;", "firstChild", "ItemAccessibilityDelegate", "ViewAccessibilityState", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@SourceDebugExtension
public final class AccessibilityListDelegate extends RecyclerViewAccessibilityDelegate {

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final BackHandlingRecyclerView recyclerView;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final ArrayList list;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final ViewTreeObserver.OnGlobalLayoutListener visibilityListener;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private AccessibilityDelegateCompat itemDelegate;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private boolean isItemsFocusActive;

    @Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m150671d2 = {"Lcom/yandex/div/core/view2/AccessibilityListDelegate$ItemAccessibilityDelegate;", "Landroidx/recyclerview/widget/RecyclerViewAccessibilityDelegate$ItemDelegate;", "<init>", "(Lcom/yandex/div/core/view2/AccessibilityListDelegate;)V", "Landroid/view/View;", "host", "Landroidx/core/view/accessibility/AccessibilityNodeInfoCompat;", "info", "", "g", "(Landroid/view/View;Landroidx/core/view/accessibility/AccessibilityNodeInfoCompat;)V", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public final class ItemAccessibilityDelegate extends RecyclerViewAccessibilityDelegate.ItemDelegate {
        public ItemAccessibilityDelegate() {
            super(AccessibilityListDelegate.this);
        }

        @Override // androidx.recyclerview.widget.RecyclerViewAccessibilityDelegate.ItemDelegate, androidx.core.view.AccessibilityDelegateCompat
        /* JADX INFO: renamed from: g */
        public void mo20895g(View host, AccessibilityNodeInfoCompat info) {
            Intrinsics.m151744j(host, "host");
            Intrinsics.m151744j(info, "info");
            super.mo20895g(host, info);
            info.m28383p0(Reflection.m151767b(Button.class).mo151720u());
            AccessibilityListDelegate.this.m120922F(host);
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(m150670d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\b\u0002\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u000b\u0010\r\u001a\u0004\b\t\u0010\u000e¨\u0006\u000f"}, m150671d2 = {"Lcom/yandex/div/core/view2/AccessibilityListDelegate$ViewAccessibilityState;", "", "Ljava/lang/ref/WeakReference;", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "", "accessibilityState", "<init>", "(Ljava/lang/ref/WeakReference;I)V", "a", "Ljava/lang/ref/WeakReference;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Ljava/lang/ref/WeakReference;", "I", "()I", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    private static final class ViewAccessibilityState {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final WeakReference view;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final int accessibilityState;

        public ViewAccessibilityState(WeakReference view, int i3) {
            Intrinsics.m151744j(view, "view");
            this.view = view;
            this.accessibilityState = i3;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final int getAccessibilityState() {
            return this.accessibilityState;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final WeakReference getView() {
            return this.view;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AccessibilityListDelegate(BackHandlingRecyclerView recyclerView) {
        super(recyclerView);
        Intrinsics.m151744j(recyclerView, "recyclerView");
        this.recyclerView = recyclerView;
        this.list = new ArrayList();
        ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.yandex.div.core.view2.a
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                AccessibilityListDelegate.m120923G(this.f132721b);
            }
        };
        this.visibilityListener = onGlobalLayoutListener;
        if (recyclerView.isAttachedToWindow()) {
            recyclerView.getViewTreeObserver().addOnGlobalLayoutListener(onGlobalLayoutListener);
        }
        recyclerView.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: com.yandex.div.core.view2.AccessibilityListDelegate.1
            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewAttachedToWindow(View view) {
                Intrinsics.m151744j(view, "view");
                AccessibilityListDelegate.this.recyclerView.getViewTreeObserver().addOnGlobalLayoutListener(AccessibilityListDelegate.this.visibilityListener);
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewDetachedFromWindow(View view) {
                Intrinsics.m151744j(view, "view");
                AccessibilityListDelegate.this.recyclerView.getViewTreeObserver().removeOnGlobalLayoutListener(AccessibilityListDelegate.this.visibilityListener);
                AccessibilityListDelegate.this.m120930v();
            }
        });
        int childCount = recyclerView.getChildCount();
        if (childCount > 0) {
            int i3 = 0;
            while (true) {
                int i4 = i3 + 1;
                View childAt = recyclerView.getChildAt(i3);
                Intrinsics.m151743i(childAt, "getChildAt(index)");
                m120922F(childAt);
                if (i4 >= childCount) {
                    break;
                } else {
                    i3 = i4;
                }
            }
        }
        this.recyclerView.setOnBackClickListener(new BackKeyPressedHelper.OnBackClickListener() { // from class: com.yandex.div.core.view2.AccessibilityListDelegate.3
            @Override // com.yandex.div.core.view2.backbutton.BackKeyPressedHelper.OnBackClickListener
            /* JADX INFO: renamed from: a */
            public boolean mo120935a() {
                return AccessibilityListDelegate.this.m120919C();
            }
        });
    }

    /* JADX INFO: renamed from: A */
    private final View m120917A(View view) {
        View child;
        return (!(view instanceof DivViewWrapper) || (child = ((DivViewWrapper) view).getChild()) == null) ? view : child;
    }

    /* JADX INFO: renamed from: B */
    private final void m120918B(ViewGroup viewGroup) {
        ViewParent parent = viewGroup.getParent();
        ViewGroup viewGroup2 = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup2 == null || Intrinsics.m151739e(viewGroup, viewGroup2.getRootView())) {
            return;
        }
        for (View view : ViewGroupKt.m28099b(viewGroup2)) {
            if (!Intrinsics.m151739e(view, viewGroup) && view.getImportantForAccessibility() != 4) {
                this.list.add(new ViewAccessibilityState(new WeakReference(view), view.getImportantForAccessibility()));
                view.setImportantForAccessibility(4);
            }
        }
        m120918B(viewGroup2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: C */
    public final boolean m120919C() {
        if (!this.isItemsFocusActive) {
            return false;
        }
        m120932x();
        return true;
    }

    /* JADX INFO: renamed from: D */
    private final void m120920D() {
        for (ViewAccessibilityState viewAccessibilityState : this.list) {
            View view = (View) viewAccessibilityState.getView().get();
            if (view != null) {
                view.setImportantForAccessibility(viewAccessibilityState.getAccessibilityState());
            }
        }
        this.list.clear();
    }

    /* JADX INFO: renamed from: E */
    private final void m120921E(boolean z2) {
        if (this.isItemsFocusActive == z2) {
            return;
        }
        this.isItemsFocusActive = z2;
        BackHandlingRecyclerView backHandlingRecyclerView = this.recyclerView;
        int childCount = backHandlingRecyclerView.getChildCount();
        if (childCount <= 0) {
            return;
        }
        int i3 = 0;
        while (true) {
            int i4 = i3 + 1;
            View childAt = backHandlingRecyclerView.getChildAt(i3);
            Intrinsics.m151743i(childAt, "getChildAt(index)");
            m120922F(childAt);
            if (i4 >= childCount) {
                return;
            } else {
                i3 = i4;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: F */
    public final void m120922F(View view) {
        view.setImportantForAccessibility(this.isItemsFocusActive ? 1 : 4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: G */
    public static final void m120923G(AccessibilityListDelegate this$0) {
        Intrinsics.m151744j(this$0, "this$0");
        if (!this$0.isItemsFocusActive || this$0.recyclerView.getVisibility() == 0) {
            return;
        }
        this$0.m120930v();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: v */
    public final void m120930v() {
        m120921E(false);
        m120920D();
    }

    /* JADX INFO: renamed from: w */
    private final void m120931w() {
        m120921E(true);
        m120918B(this.recyclerView);
        View viewM120934z = m120934z(this.recyclerView);
        if (viewM120934z != null) {
            m120933y(viewM120934z);
        }
    }

    /* JADX INFO: renamed from: x */
    private final void m120932x() {
        m120933y(this.recyclerView);
        m120930v();
    }

    /* JADX INFO: renamed from: y */
    private final void m120933y(View view) {
        View viewM120917A = m120917A(view);
        viewM120917A.performAccessibilityAction(64, null);
        viewM120917A.sendAccessibilityEvent(1);
    }

    /* JADX INFO: renamed from: z */
    private final View m120934z(ViewGroup viewGroup) {
        return (View) SequencesKt.m157799G(ViewGroupKt.m28099b(viewGroup), ComparisonsKt.m151392b(AccessibilityListDelegate$firstChild$1.f132482b, AccessibilityListDelegate$firstChild$2.f132483b));
    }

    @Override // androidx.recyclerview.widget.RecyclerViewAccessibilityDelegate, androidx.core.view.AccessibilityDelegateCompat
    /* JADX INFO: renamed from: g */
    public void mo20895g(View host, AccessibilityNodeInfoCompat info) {
        Intrinsics.m151744j(host, "host");
        Intrinsics.m151744j(info, "info");
        super.mo20895g(host, info);
        info.m28383p0(this.isItemsFocusActive ? Reflection.m151767b(RecyclerView.class).mo151720u() : Reflection.m151767b(Button.class).mo151720u());
        info.m28356a(16);
        info.m28385q0(true);
        info.m28313D0(true);
        info.m28337Q0(true);
        BackHandlingRecyclerView backHandlingRecyclerView = this.recyclerView;
        int childCount = backHandlingRecyclerView.getChildCount();
        if (childCount <= 0) {
            return;
        }
        int i3 = 0;
        while (true) {
            int i4 = i3 + 1;
            View childAt = backHandlingRecyclerView.getChildAt(i3);
            Intrinsics.m151743i(childAt, "getChildAt(index)");
            m120922F(childAt);
            if (i4 >= childCount) {
                return;
            } else {
                i3 = i4;
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerViewAccessibilityDelegate, androidx.core.view.AccessibilityDelegateCompat
    /* JADX INFO: renamed from: j */
    public boolean mo27694j(View host, int action, Bundle args) {
        boolean z2;
        Intrinsics.m151744j(host, "host");
        if (action == 16) {
            m120931w();
            z2 = true;
        } else {
            z2 = false;
        }
        return super.mo27694j(host, action, args) || z2;
    }

    @Override // androidx.recyclerview.widget.RecyclerViewAccessibilityDelegate
    /* JADX INFO: renamed from: n */
    public AccessibilityDelegateCompat mo40127n() {
        AccessibilityDelegateCompat accessibilityDelegateCompat = this.itemDelegate;
        if (accessibilityDelegateCompat != null) {
            return accessibilityDelegateCompat;
        }
        ItemAccessibilityDelegate itemAccessibilityDelegate = new ItemAccessibilityDelegate();
        this.itemDelegate = itemAccessibilityDelegate;
        return itemAccessibilityDelegate;
    }
}
