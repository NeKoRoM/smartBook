package androidx.appcompat.widget;

import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.accessibility.AccessibilityManager;
import androidx.annotation.RestrictTo;
import androidx.core.view.ViewCompat;
import androidx.core.view.ViewConfigurationCompat;

/* JADX INFO: loaded from: classes12.dex */
@RestrictTo
class TooltipCompatHandler implements View.OnLongClickListener, View.OnHoverListener, View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: m */
    private static TooltipCompatHandler f3579m;

    /* JADX INFO: renamed from: n */
    private static TooltipCompatHandler f3580n;

    /* JADX INFO: renamed from: b */
    private final View f3581b;

    /* JADX INFO: renamed from: c */
    private final CharSequence f3582c;

    /* JADX INFO: renamed from: d */
    private final int f3583d;

    /* JADX INFO: renamed from: f */
    private final Runnable f3584f = new Runnable() { // from class: androidx.appcompat.widget.m
        @Override // java.lang.Runnable
        public final void run() {
            this.f3610b.m1920e();
        }
    };

    /* JADX INFO: renamed from: g */
    private final Runnable f3585g = new Runnable() { // from class: androidx.appcompat.widget.n
        @Override // java.lang.Runnable
        public final void run() {
            this.f3611b.m1925d();
        }
    };

    /* JADX INFO: renamed from: h */
    private int f3586h;

    /* JADX INFO: renamed from: i */
    private int f3587i;

    /* JADX INFO: renamed from: j */
    private TooltipPopup f3588j;

    /* JADX INFO: renamed from: k */
    private boolean f3589k;

    /* JADX INFO: renamed from: l */
    private boolean f3590l;

    private TooltipCompatHandler(View view, CharSequence charSequence) {
        this.f3581b = view;
        this.f3582c = charSequence;
        this.f3583d = ViewConfigurationCompat.m28082g(ViewConfiguration.get(view.getContext()));
        m1919c();
        view.setOnLongClickListener(this);
        view.setOnHoverListener(this);
    }

    /* JADX INFO: renamed from: b */
    private void m1918b() {
        this.f3581b.removeCallbacks(this.f3584f);
    }

    /* JADX INFO: renamed from: c */
    private void m1919c() {
        this.f3590l = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public /* synthetic */ void m1920e() {
        m1926i(false);
    }

    /* JADX INFO: renamed from: f */
    private void m1921f() {
        this.f3581b.postDelayed(this.f3584f, ViewConfiguration.getLongPressTimeout());
    }

    /* JADX INFO: renamed from: g */
    private static void m1922g(TooltipCompatHandler tooltipCompatHandler) {
        TooltipCompatHandler tooltipCompatHandler2 = f3579m;
        if (tooltipCompatHandler2 != null) {
            tooltipCompatHandler2.m1918b();
        }
        f3579m = tooltipCompatHandler;
        if (tooltipCompatHandler != null) {
            tooltipCompatHandler.m1921f();
        }
    }

    /* JADX INFO: renamed from: h */
    public static void m1923h(View view, CharSequence charSequence) {
        TooltipCompatHandler tooltipCompatHandler = f3579m;
        if (tooltipCompatHandler != null && tooltipCompatHandler.f3581b == view) {
            m1922g(null);
        }
        if (!TextUtils.isEmpty(charSequence)) {
            new TooltipCompatHandler(view, charSequence);
            return;
        }
        TooltipCompatHandler tooltipCompatHandler2 = f3580n;
        if (tooltipCompatHandler2 != null && tooltipCompatHandler2.f3581b == view) {
            tooltipCompatHandler2.m1925d();
        }
        view.setOnLongClickListener(null);
        view.setLongClickable(false);
        view.setOnHoverListener(null);
    }

    /* JADX INFO: renamed from: j */
    private boolean m1924j(MotionEvent motionEvent) {
        int x2 = (int) motionEvent.getX();
        int y2 = (int) motionEvent.getY();
        if (!this.f3590l && Math.abs(x2 - this.f3586h) <= this.f3583d && Math.abs(y2 - this.f3587i) <= this.f3583d) {
            return false;
        }
        this.f3586h = x2;
        this.f3587i = y2;
        this.f3590l = false;
        return true;
    }

    /* JADX INFO: renamed from: d */
    void m1925d() {
        if (f3580n == this) {
            f3580n = null;
            TooltipPopup tooltipPopup = this.f3588j;
            if (tooltipPopup != null) {
                tooltipPopup.m1929c();
                this.f3588j = null;
                m1919c();
                this.f3581b.removeOnAttachStateChangeListener(this);
            } else {
                Log.e("TooltipCompatHandler", "sActiveHandler.mPopup == null");
            }
        }
        if (f3579m == this) {
            m1922g(null);
        }
        this.f3581b.removeCallbacks(this.f3585g);
    }

    /* JADX INFO: renamed from: i */
    void m1926i(boolean z2) {
        long longPressTimeout;
        long j3;
        long j4;
        if (ViewCompat.m27908Y(this.f3581b)) {
            m1922g(null);
            TooltipCompatHandler tooltipCompatHandler = f3580n;
            if (tooltipCompatHandler != null) {
                tooltipCompatHandler.m1925d();
            }
            f3580n = this;
            this.f3589k = z2;
            TooltipPopup tooltipPopup = new TooltipPopup(this.f3581b.getContext());
            this.f3588j = tooltipPopup;
            tooltipPopup.m1931e(this.f3581b, this.f3586h, this.f3587i, this.f3589k, this.f3582c);
            this.f3581b.addOnAttachStateChangeListener(this);
            if (this.f3589k) {
                j4 = 2500;
            } else {
                if ((ViewCompat.m27894R(this.f3581b) & 1) == 1) {
                    longPressTimeout = ViewConfiguration.getLongPressTimeout();
                    j3 = 3000;
                } else {
                    longPressTimeout = ViewConfiguration.getLongPressTimeout();
                    j3 = 15000;
                }
                j4 = j3 - longPressTimeout;
            }
            this.f3581b.removeCallbacks(this.f3585g);
            this.f3581b.postDelayed(this.f3585g, j4);
        }
    }

    @Override // android.view.View.OnHoverListener
    public boolean onHover(View view, MotionEvent motionEvent) {
        if (this.f3588j != null && this.f3589k) {
            return false;
        }
        AccessibilityManager accessibilityManager = (AccessibilityManager) this.f3581b.getContext().getSystemService("accessibility");
        if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled()) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action != 7) {
            if (action == 10) {
                m1919c();
                m1925d();
            }
        } else if (this.f3581b.isEnabled() && this.f3588j == null && m1924j(motionEvent)) {
            m1922g(this);
        }
        return false;
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        this.f3586h = view.getWidth() / 2;
        this.f3587i = view.getHeight() / 2;
        m1926i(true);
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        m1925d();
    }
}
