package com.google.android.material.behavior;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.view.accessibility.AccessibilityViewCommand;
import androidx.customview.widget.ViewDragHelper;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;

/* JADX INFO: loaded from: classes.dex */
public class SwipeDismissBehavior<V extends View> extends CoordinatorLayout.Behavior<V> {

    /* JADX INFO: renamed from: b */
    ViewDragHelper f82372b;

    /* JADX INFO: renamed from: c */
    OnDismissListener f82373c;

    /* JADX INFO: renamed from: d */
    private boolean f82374d;

    /* JADX INFO: renamed from: f */
    private boolean f82375f;

    /* JADX INFO: renamed from: h */
    private boolean f82377h;

    /* JADX INFO: renamed from: g */
    private float f82376g = 0.0f;

    /* JADX INFO: renamed from: i */
    int f82378i = 2;

    /* JADX INFO: renamed from: j */
    float f82379j = 0.5f;

    /* JADX INFO: renamed from: k */
    float f82380k = 0.0f;

    /* JADX INFO: renamed from: l */
    float f82381l = 0.5f;

    /* JADX INFO: renamed from: m */
    private final ViewDragHelper.Callback f82382m = new ViewDragHelper.Callback() { // from class: com.google.android.material.behavior.SwipeDismissBehavior.1

        /* JADX INFO: renamed from: a */
        private int f82383a;

        /* JADX INFO: renamed from: b */
        private int f82384b = -1;

        /* JADX INFO: renamed from: n */
        private boolean m75074n(View view, float f3) {
            if (f3 == 0.0f) {
                return Math.abs(view.getLeft() - this.f82383a) >= Math.round(((float) view.getWidth()) * SwipeDismissBehavior.this.f82379j);
            }
            boolean z2 = ViewCompat.m27870F(view) == 1;
            int i3 = SwipeDismissBehavior.this.f82378i;
            if (i3 == 2) {
                return true;
            }
            if (i3 == 0) {
                if (z2) {
                    if (f3 >= 0.0f) {
                        return false;
                    }
                } else if (f3 <= 0.0f) {
                    return false;
                }
                return true;
            }
            if (i3 != 1) {
                return false;
            }
            if (z2) {
                if (f3 <= 0.0f) {
                    return false;
                }
            } else if (f3 >= 0.0f) {
                return false;
            }
            return true;
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        /* JADX INFO: renamed from: a */
        public int mo28936a(View view, int i3, int i4) {
            int width;
            int width2;
            int width3;
            boolean z2 = ViewCompat.m27870F(view) == 1;
            int i5 = SwipeDismissBehavior.this.f82378i;
            if (i5 == 0) {
                if (z2) {
                    width = this.f82383a - view.getWidth();
                    width2 = this.f82383a;
                } else {
                    width = this.f82383a;
                    width3 = view.getWidth();
                    width2 = width3 + width;
                }
            } else if (i5 != 1) {
                width = this.f82383a - view.getWidth();
                width2 = view.getWidth() + this.f82383a;
            } else if (z2) {
                width = this.f82383a;
                width3 = view.getWidth();
                width2 = width3 + width;
            } else {
                width = this.f82383a - view.getWidth();
                width2 = this.f82383a;
            }
            return SwipeDismissBehavior.m75065N(width, i3, width2);
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        /* JADX INFO: renamed from: b */
        public int mo28937b(View view, int i3, int i4) {
            return view.getTop();
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        /* JADX INFO: renamed from: d */
        public int mo28939d(View view) {
            return view.getWidth();
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        /* JADX INFO: renamed from: i */
        public void mo28944i(View view, int i3) {
            this.f82384b = i3;
            this.f82383a = view.getLeft();
            ViewParent parent = view.getParent();
            if (parent != null) {
                SwipeDismissBehavior.this.f82375f = true;
                parent.requestDisallowInterceptTouchEvent(true);
                SwipeDismissBehavior.this.f82375f = false;
            }
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        /* JADX INFO: renamed from: j */
        public void mo28945j(int i3) {
            OnDismissListener onDismissListener = SwipeDismissBehavior.this.f82373c;
            if (onDismissListener != null) {
                onDismissListener.mo75076b(i3);
            }
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        /* JADX INFO: renamed from: k */
        public void mo28946k(View view, int i3, int i4, int i5, int i6) {
            float width = view.getWidth() * SwipeDismissBehavior.this.f82380k;
            float width2 = view.getWidth() * SwipeDismissBehavior.this.f82381l;
            float fAbs = Math.abs(i3 - this.f82383a);
            if (fAbs <= width) {
                view.setAlpha(1.0f);
            } else if (fAbs >= width2) {
                view.setAlpha(0.0f);
            } else {
                view.setAlpha(SwipeDismissBehavior.m75064M(0.0f, 1.0f - SwipeDismissBehavior.m75067P(width, width2, fAbs), 1.0f));
            }
        }

        /* JADX WARN: Code duplicated, block: B:10:0x001d  */
        @Override // androidx.customview.widget.ViewDragHelper.Callback
        /* JADX INFO: renamed from: l */
        public void mo28947l(View view, float f3, float f4) {
            int i3;
            boolean z2;
            OnDismissListener onDismissListener;
            this.f82384b = -1;
            int width = view.getWidth();
            if (m75074n(view, f3)) {
                if (f3 >= 0.0f) {
                    int left = view.getLeft();
                    int i4 = this.f82383a;
                    if (left < i4) {
                        i3 = this.f82383a - width;
                    } else {
                        i3 = i4 + width;
                    }
                } else {
                    i3 = this.f82383a - width;
                }
                z2 = true;
            } else {
                i3 = this.f82383a;
                z2 = false;
            }
            if (SwipeDismissBehavior.this.f82372b.m28922Q(i3, view.getTop())) {
                ViewCompat.m27940n0(view, new SettleRunnable(view, z2));
            } else {
                if (!z2 || (onDismissListener = SwipeDismissBehavior.this.f82373c) == null) {
                    return;
                }
                onDismissListener.mo75075a(view);
            }
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        /* JADX INFO: renamed from: m */
        public boolean mo28948m(View view, int i3) {
            int i4 = this.f82384b;
            return (i4 == -1 || i4 == i3) && SwipeDismissBehavior.this.mo75069L(view);
        }
    };

    /* JADX INFO: loaded from: classes12.dex */
    public interface OnDismissListener {
        /* JADX INFO: renamed from: a */
        void mo75075a(View view);

        /* JADX INFO: renamed from: b */
        void mo75076b(int i3);
    }

    /* JADX INFO: loaded from: classes12.dex */
    private class SettleRunnable implements Runnable {

        /* JADX INFO: renamed from: b */
        private final View f82387b;

        /* JADX INFO: renamed from: c */
        private final boolean f82388c;

        SettleRunnable(View view, boolean z2) {
            this.f82387b = view;
            this.f82388c = z2;
        }

        @Override // java.lang.Runnable
        public void run() {
            OnDismissListener onDismissListener;
            ViewDragHelper viewDragHelper = SwipeDismissBehavior.this.f82372b;
            if (viewDragHelper != null && viewDragHelper.m28931n(true)) {
                ViewCompat.m27940n0(this.f82387b, this);
            } else {
                if (!this.f82388c || (onDismissListener = SwipeDismissBehavior.this.f82373c) == null) {
                    return;
                }
                onDismissListener.mo75075a(this.f82387b);
            }
        }
    }

    /* JADX INFO: renamed from: M */
    static float m75064M(float f3, float f4, float f5) {
        return Math.min(Math.max(f3, f4), f5);
    }

    /* JADX INFO: renamed from: N */
    static int m75065N(int i3, int i4, int i5) {
        return Math.min(Math.max(i3, i4), i5);
    }

    /* JADX INFO: renamed from: O */
    private void m75066O(ViewGroup viewGroup) {
        if (this.f82372b == null) {
            this.f82372b = this.f82377h ? ViewDragHelper.m28903o(viewGroup, this.f82376g, this.f82382m) : ViewDragHelper.m28904p(viewGroup, this.f82382m);
        }
    }

    /* JADX INFO: renamed from: P */
    static float m75067P(float f3, float f4, float f5) {
        return (f5 - f3) / (f4 - f3);
    }

    /* JADX INFO: renamed from: U */
    private void m75068U(View view) {
        ViewCompat.m27944p0(view, ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES);
        if (mo75069L(view)) {
            ViewCompat.m27948r0(view, AccessibilityNodeInfoCompat.AccessibilityActionCompat.f36150y, null, new AccessibilityViewCommand() { // from class: com.google.android.material.behavior.SwipeDismissBehavior.2
                @Override // androidx.core.view.accessibility.AccessibilityViewCommand
                /* JADX INFO: renamed from: a */
                public boolean mo28441a(View view2, AccessibilityViewCommand.CommandArguments commandArguments) {
                    if (!SwipeDismissBehavior.this.mo75069L(view2)) {
                        return false;
                    }
                    boolean z2 = ViewCompat.m27870F(view2) == 1;
                    int i3 = SwipeDismissBehavior.this.f82378i;
                    ViewCompat.m27924f0(view2, (!(i3 == 0 && z2) && (i3 != 1 || z2)) ? view2.getWidth() : -view2.getWidth());
                    view2.setAlpha(0.0f);
                    OnDismissListener onDismissListener = SwipeDismissBehavior.this.f82373c;
                    if (onDismissListener != null) {
                        onDismissListener.mo75075a(view2);
                    }
                    return true;
                }
            });
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* JADX INFO: renamed from: J */
    public boolean mo26275J(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        if (this.f82372b == null) {
            return false;
        }
        if (this.f82375f && motionEvent.getActionMasked() == 3) {
            return true;
        }
        this.f82372b.m28917H(motionEvent);
        return true;
    }

    /* JADX INFO: renamed from: L */
    public boolean mo75069L(View view) {
        return true;
    }

    /* JADX INFO: renamed from: Q */
    public void m75070Q(float f3) {
        this.f82381l = m75064M(0.0f, f3, 1.0f);
    }

    /* JADX INFO: renamed from: R */
    public void m75071R(OnDismissListener onDismissListener) {
        this.f82373c = onDismissListener;
    }

    /* JADX INFO: renamed from: S */
    public void m75072S(float f3) {
        this.f82380k = m75064M(0.0f, f3, 1.0f);
    }

    /* JADX INFO: renamed from: T */
    public void m75073T(int i3) {
        this.f82378i = i3;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* JADX INFO: renamed from: q */
    public boolean mo26286q(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        boolean zM26247F = this.f82374d;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            zM26247F = coordinatorLayout.m26247F(view, (int) motionEvent.getX(), (int) motionEvent.getY());
            this.f82374d = zM26247F;
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.f82374d = false;
        }
        if (!zM26247F) {
            return false;
        }
        m75066O(coordinatorLayout);
        return !this.f82375f && this.f82372b.m28923R(motionEvent);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* JADX INFO: renamed from: r */
    public boolean mo26287r(CoordinatorLayout coordinatorLayout, View view, int i3) {
        boolean zMo26287r = super.mo26287r(coordinatorLayout, view, i3);
        if (ViewCompat.m27866D(view) == 0) {
            ViewCompat.m27873G0(view, 1);
            m75068U(view);
        }
        return zMo26287r;
    }
}
