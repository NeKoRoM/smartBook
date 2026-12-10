package com.google.android.material.bottomsheet;

import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.view.accessibility.AccessibilityViewCommand;
import com.google.android.material.R;
import okhttp3.internal.http2.Http2;

/* JADX INFO: loaded from: classes8.dex */
public class BottomSheetDragHandleView extends AppCompatImageView implements AccessibilityManager.AccessibilityStateChangeListener {

    /* JADX INFO: renamed from: l */
    private static final int f82550l = R.style.f81607w;

    /* JADX INFO: renamed from: b */
    private final AccessibilityManager f82551b;

    /* JADX INFO: renamed from: c */
    private BottomSheetBehavior f82552c;

    /* JADX INFO: renamed from: d */
    private boolean f82553d;

    /* JADX INFO: renamed from: f */
    private boolean f82554f;

    /* JADX INFO: renamed from: g */
    private boolean f82555g;

    /* JADX INFO: renamed from: h */
    private final String f82556h;

    /* JADX INFO: renamed from: i */
    private final String f82557i;

    /* JADX INFO: renamed from: j */
    private final String f82558j;

    /* JADX INFO: renamed from: k */
    private final BottomSheetBehavior.BottomSheetCallback f82559k;

    /* JADX INFO: renamed from: com.google.android.material.bottomsheet.BottomSheetDragHandleView$1 */
    class C104551 extends BottomSheetBehavior.BottomSheetCallback {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ BottomSheetDragHandleView f82560a;

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
        public void onSlide(View view, float f3) {
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
        public void onStateChanged(View view, int i3) {
            this.f82560a.m75283t(i3);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.bottomsheet.BottomSheetDragHandleView$2 */
    class C104562 extends AccessibilityDelegateCompat {

        /* JADX INFO: renamed from: d */
        final /* synthetic */ BottomSheetDragHandleView f82561d;

        @Override // androidx.core.view.AccessibilityDelegateCompat
        /* JADX INFO: renamed from: h */
        public void mo27692h(View view, AccessibilityEvent accessibilityEvent) {
            super.mo27692h(view, accessibilityEvent);
            if (accessibilityEvent.getEventType() == 1) {
                this.f82561d.m75279p();
            }
        }
    }

    /* JADX INFO: renamed from: o */
    private void m75278o(String str) {
        if (this.f82551b == null) {
            return;
        }
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(Http2.INITIAL_MAX_FRAME_SIZE);
        accessibilityEventObtain.getText().add(str);
        this.f82551b.sendAccessibilityEvent(accessibilityEventObtain);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public boolean m75279p() {
        boolean z2 = false;
        if (!this.f82554f) {
            return false;
        }
        m75278o(this.f82558j);
        if (!this.f82552c.m75223B0() && !this.f82552c.m75252f1()) {
            z2 = true;
        }
        int state = this.f82552c.getState();
        int i3 = 6;
        if (state == 4) {
            if (!z2) {
                i3 = 3;
            }
        } else if (state != 3) {
            i3 = this.f82555g ? 3 : 4;
        } else if (!z2) {
            i3 = 4;
        }
        this.f82552c.m75251f(i3);
        return true;
    }

    /* JADX INFO: renamed from: q */
    private BottomSheetBehavior m75280q() {
        View viewM75281r = this;
        while (true) {
            viewM75281r = m75281r(viewM75281r);
            if (viewM75281r == null) {
                return null;
            }
            ViewGroup.LayoutParams layoutParams = viewM75281r.getLayoutParams();
            if (layoutParams instanceof CoordinatorLayout.LayoutParams) {
                CoordinatorLayout.Behavior behaviorM26304f = ((CoordinatorLayout.LayoutParams) layoutParams).m26304f();
                if (behaviorM26304f instanceof BottomSheetBehavior) {
                    return (BottomSheetBehavior) behaviorM26304f;
                }
            }
        }
    }

    /* JADX INFO: renamed from: r */
    private static View m75281r(View view) {
        Object parent = view.getParent();
        if (parent instanceof View) {
            return (View) parent;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: s */
    public /* synthetic */ boolean m75282s(View view, AccessibilityViewCommand.CommandArguments commandArguments) {
        return m75279p();
    }

    private void setBottomSheetBehavior(@Nullable BottomSheetBehavior<?> bottomSheetBehavior) {
        BottomSheetBehavior bottomSheetBehavior2 = this.f82552c;
        if (bottomSheetBehavior2 != null) {
            bottomSheetBehavior2.m75228H0(this.f82559k);
            this.f82552c.m75229M0(null);
        }
        this.f82552c = bottomSheetBehavior;
        if (bottomSheetBehavior != null) {
            bottomSheetBehavior.m75229M0(this);
            m75283t(this.f82552c.getState());
            this.f82552c.m75249e0(this.f82559k);
        }
        m75284u();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public void m75283t(int i3) {
        if (i3 == 4) {
            this.f82555g = true;
        } else if (i3 == 3) {
            this.f82555g = false;
        }
        ViewCompat.m27948r0(this, AccessibilityNodeInfoCompat.AccessibilityActionCompat.f36134i, this.f82555g ? this.f82556h : this.f82557i, new AccessibilityViewCommand() { // from class: com.google.android.material.bottomsheet.a
            @Override // androidx.core.view.accessibility.AccessibilityViewCommand
            /* JADX INFO: renamed from: a */
            public final boolean mo28441a(View view, AccessibilityViewCommand.CommandArguments commandArguments) {
                return this.f82566a.m75282s(view, commandArguments);
            }
        });
    }

    /* JADX INFO: renamed from: u */
    private void m75284u() {
        this.f82554f = this.f82553d && this.f82552c != null;
        ViewCompat.m27873G0(this, this.f82552c == null ? 2 : 1);
        setClickable(this.f82554f);
    }

    @Override // android.view.accessibility.AccessibilityManager.AccessibilityStateChangeListener
    public void onAccessibilityStateChanged(boolean z2) {
        this.f82553d = z2;
        m75284u();
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        setBottomSheetBehavior(m75280q());
        AccessibilityManager accessibilityManager = this.f82551b;
        if (accessibilityManager != null) {
            accessibilityManager.addAccessibilityStateChangeListener(this);
            onAccessibilityStateChanged(this.f82551b.isEnabled());
        }
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDetachedFromWindow() {
        AccessibilityManager accessibilityManager = this.f82551b;
        if (accessibilityManager != null) {
            accessibilityManager.removeAccessibilityStateChangeListener(this);
        }
        setBottomSheetBehavior(null);
        super.onDetachedFromWindow();
    }
}
