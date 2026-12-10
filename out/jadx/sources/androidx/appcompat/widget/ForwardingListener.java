package androidx.appcompat.widget;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewParent;
import androidx.annotation.RestrictTo;
import androidx.appcompat.view.menu.ShowableListMenu;

/* JADX INFO: loaded from: classes12.dex */
@RestrictTo
public abstract class ForwardingListener implements View.OnTouchListener, View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: b */
    private final float f3264b;

    /* JADX INFO: renamed from: c */
    private final int f3265c;

    /* JADX INFO: renamed from: d */
    private final int f3266d;

    /* JADX INFO: renamed from: f */
    final View f3267f;

    /* JADX INFO: renamed from: g */
    private Runnable f3268g;

    /* JADX INFO: renamed from: h */
    private Runnable f3269h;

    /* JADX INFO: renamed from: i */
    private boolean f3270i;

    /* JADX INFO: renamed from: j */
    private int f3271j;

    /* JADX INFO: renamed from: k */
    private final int[] f3272k = new int[2];

    /* JADX INFO: loaded from: classes7.dex */
    private class DisallowIntercept implements Runnable {
        DisallowIntercept() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ViewParent parent = ForwardingListener.this.f3267f.getParent();
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    private class TriggerLongPress implements Runnable {
        TriggerLongPress() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ForwardingListener.this.m1620e();
        }
    }

    public ForwardingListener(View view) {
        this.f3267f = view;
        view.setLongClickable(true);
        view.addOnAttachStateChangeListener(this);
        this.f3264b = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
        int tapTimeout = ViewConfiguration.getTapTimeout();
        this.f3265c = tapTimeout;
        this.f3266d = (tapTimeout + ViewConfiguration.getLongPressTimeout()) / 2;
    }

    /* JADX INFO: renamed from: a */
    private void m1614a() {
        Runnable runnable = this.f3269h;
        if (runnable != null) {
            this.f3267f.removeCallbacks(runnable);
        }
        Runnable runnable2 = this.f3268g;
        if (runnable2 != null) {
            this.f3267f.removeCallbacks(runnable2);
        }
    }

    /* JADX INFO: renamed from: f */
    private boolean m1615f(MotionEvent motionEvent) {
        DropDownListView dropDownListView;
        View view = this.f3267f;
        ShowableListMenu showableListMenuMo1018b = mo1018b();
        if (showableListMenuMo1018b == null || !showableListMenuMo1018b.mo1050a() || (dropDownListView = (DropDownListView) showableListMenuMo1018b.mo1052j()) == null || !dropDownListView.isShown()) {
            return false;
        }
        MotionEvent motionEventObtainNoHistory = MotionEvent.obtainNoHistory(motionEvent);
        m1618i(view, motionEventObtainNoHistory);
        m1619j(dropDownListView, motionEventObtainNoHistory);
        boolean zMo1603g = dropDownListView.mo1603g(motionEventObtainNoHistory, this.f3271j);
        motionEventObtainNoHistory.recycle();
        int actionMasked = motionEvent.getActionMasked();
        return zMo1603g && (actionMasked != 1 && actionMasked != 3);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x003d  */
    /* JADX INFO: renamed from: g */
    private boolean m1616g(MotionEvent motionEvent) {
        View view = this.f3267f;
        if (!view.isEnabled()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f3271j = motionEvent.getPointerId(0);
            if (this.f3268g == null) {
                this.f3268g = new DisallowIntercept();
            }
            view.postDelayed(this.f3268g, this.f3265c);
            if (this.f3269h == null) {
                this.f3269h = new TriggerLongPress();
            }
            view.postDelayed(this.f3269h, this.f3266d);
        } else if (actionMasked == 1) {
            m1614a();
        } else if (actionMasked == 2) {
            int iFindPointerIndex = motionEvent.findPointerIndex(this.f3271j);
            if (iFindPointerIndex >= 0 && !m1617h(view, motionEvent.getX(iFindPointerIndex), motionEvent.getY(iFindPointerIndex), this.f3264b)) {
                m1614a();
                view.getParent().requestDisallowInterceptTouchEvent(true);
                return true;
            }
        } else if (actionMasked == 3) {
            m1614a();
        }
        return false;
    }

    /* JADX INFO: renamed from: h */
    private static boolean m1617h(View view, float f3, float f4, float f5) {
        float f6 = -f5;
        return f3 >= f6 && f4 >= f6 && f3 < ((float) (view.getRight() - view.getLeft())) + f5 && f4 < ((float) (view.getBottom() - view.getTop())) + f5;
    }

    /* JADX INFO: renamed from: i */
    private boolean m1618i(View view, MotionEvent motionEvent) {
        int[] iArr = this.f3272k;
        view.getLocationOnScreen(iArr);
        motionEvent.offsetLocation(iArr[0], iArr[1]);
        return true;
    }

    /* JADX INFO: renamed from: j */
    private boolean m1619j(View view, MotionEvent motionEvent) {
        int[] iArr = this.f3272k;
        view.getLocationOnScreen(iArr);
        motionEvent.offsetLocation(-iArr[0], -iArr[1]);
        return true;
    }

    /* JADX INFO: renamed from: b */
    public abstract ShowableListMenu mo1018b();

    /* JADX INFO: renamed from: c */
    protected boolean mo1019c() {
        ShowableListMenu showableListMenuMo1018b = mo1018b();
        if (showableListMenuMo1018b == null || showableListMenuMo1018b.mo1050a()) {
            return true;
        }
        showableListMenuMo1018b.show();
        return true;
    }

    /* JADX INFO: renamed from: d */
    protected boolean mo1271d() {
        ShowableListMenu showableListMenuMo1018b = mo1018b();
        if (showableListMenuMo1018b == null || !showableListMenuMo1018b.mo1050a()) {
            return true;
        }
        showableListMenuMo1018b.dismiss();
        return true;
    }

    /* JADX INFO: renamed from: e */
    void m1620e() {
        m1614a();
        View view = this.f3267f;
        if (view.isEnabled() && !view.isLongClickable() && mo1019c()) {
            view.getParent().requestDisallowInterceptTouchEvent(true);
            long jUptimeMillis = SystemClock.uptimeMillis();
            MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
            view.onTouchEvent(motionEventObtain);
            motionEventObtain.recycle();
            this.f3270i = true;
        }
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        boolean z2;
        boolean z3 = this.f3270i;
        if (z3) {
            z2 = m1615f(motionEvent) || !mo1271d();
        } else {
            z2 = m1616g(motionEvent) && mo1019c();
            if (z2) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                this.f3267f.onTouchEvent(motionEventObtain);
                motionEventObtain.recycle();
            }
        }
        this.f3270i = z2;
        return z2 || z3;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        this.f3270i = false;
        this.f3271j = -1;
        Runnable runnable = this.f3268g;
        if (runnable != null) {
            this.f3267f.removeCallbacks(runnable);
        }
    }
}
