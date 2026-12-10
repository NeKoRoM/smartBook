package androidx.customview.widget;

import android.graphics.Rect;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import androidx.collection.SparseArrayCompat;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.view.accessibility.AccessibilityNodeProviderCompat;
import androidx.core.view.accessibility.AccessibilityRecordCompat;
import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.TsExtractor;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public abstract class ExploreByTouchHelper extends AccessibilityDelegateCompat {

    /* JADX INFO: renamed from: n */
    private static final Rect f36313n = new Rect(Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE);

    /* JADX INFO: renamed from: o */
    private static final FocusStrategy.BoundsAdapter f36314o = new FocusStrategy.BoundsAdapter<AccessibilityNodeInfoCompat>() { // from class: androidx.customview.widget.ExploreByTouchHelper.1
        @Override // androidx.customview.widget.FocusStrategy.BoundsAdapter
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo28869a(AccessibilityNodeInfoCompat accessibilityNodeInfoCompat, Rect rect) {
            accessibilityNodeInfoCompat.m28376m(rect);
        }
    };

    /* JADX INFO: renamed from: p */
    private static final FocusStrategy.CollectionAdapter f36315p = new FocusStrategy.CollectionAdapter<SparseArrayCompat<AccessibilityNodeInfoCompat>, AccessibilityNodeInfoCompat>() { // from class: androidx.customview.widget.ExploreByTouchHelper.2
        @Override // androidx.customview.widget.FocusStrategy.CollectionAdapter
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public AccessibilityNodeInfoCompat mo28871a(SparseArrayCompat sparseArrayCompat, int i3) {
            return (AccessibilityNodeInfoCompat) sparseArrayCompat.m2649s(i3);
        }

        @Override // androidx.customview.widget.FocusStrategy.CollectionAdapter
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public int mo28872b(SparseArrayCompat sparseArrayCompat) {
            return sparseArrayCompat.m2648r();
        }
    };

    /* JADX INFO: renamed from: h */
    private final AccessibilityManager f36320h;

    /* JADX INFO: renamed from: i */
    private final View f36321i;

    /* JADX INFO: renamed from: j */
    private MyNodeProvider f36322j;

    /* JADX INFO: renamed from: d */
    private final Rect f36316d = new Rect();

    /* JADX INFO: renamed from: e */
    private final Rect f36317e = new Rect();

    /* JADX INFO: renamed from: f */
    private final Rect f36318f = new Rect();

    /* JADX INFO: renamed from: g */
    private final int[] f36319g = new int[2];

    /* JADX INFO: renamed from: k */
    int f36323k = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: l */
    int f36324l = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: m */
    private int f36325m = Integer.MIN_VALUE;

    /* JADX INFO: loaded from: classes3.dex */
    private class MyNodeProvider extends AccessibilityNodeProviderCompat {
        MyNodeProvider() {
        }

        @Override // androidx.core.view.accessibility.AccessibilityNodeProviderCompat
        /* JADX INFO: renamed from: b */
        public AccessibilityNodeInfoCompat mo21018b(int i3) {
            return AccessibilityNodeInfoCompat.m28295c0(ExploreByTouchHelper.this.m28854K(i3));
        }

        @Override // androidx.core.view.accessibility.AccessibilityNodeProviderCompat
        /* JADX INFO: renamed from: d */
        public AccessibilityNodeInfoCompat mo21019d(int i3) {
            int i4 = i3 == 2 ? ExploreByTouchHelper.this.f36323k : ExploreByTouchHelper.this.f36324l;
            if (i4 == Integer.MIN_VALUE) {
                return null;
            }
            return mo21018b(i4);
        }

        @Override // androidx.core.view.accessibility.AccessibilityNodeProviderCompat
        /* JADX INFO: renamed from: f */
        public boolean mo21020f(int i3, int i4, Bundle bundle) {
            return ExploreByTouchHelper.this.m28862S(i3, i4, bundle);
        }
    }

    public ExploreByTouchHelper(View view) {
        if (view == null) {
            throw new IllegalArgumentException("View may not be null");
        }
        this.f36321i = view;
        this.f36320h = (AccessibilityManager) view.getContext().getSystemService("accessibility");
        view.setFocusable(true);
        if (ViewCompat.m27866D(view) == 0) {
            ViewCompat.m27873G0(view, 1);
        }
    }

    /* JADX INFO: renamed from: D */
    private static Rect m28831D(View view, int i3, Rect rect) {
        int width = view.getWidth();
        int height = view.getHeight();
        if (i3 == 17) {
            rect.set(width, 0, width, height);
        } else if (i3 == 33) {
            rect.set(0, height, width, height);
        } else if (i3 == 66) {
            rect.set(-1, 0, -1, height);
        } else {
            if (i3 != 130) {
                throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
            }
            rect.set(0, -1, width, -1);
        }
        return rect;
    }

    /* JADX INFO: renamed from: H */
    private boolean m28832H(Rect rect) {
        if (rect == null || rect.isEmpty() || this.f36321i.getWindowVisibility() != 0) {
            return false;
        }
        Object parent = this.f36321i.getParent();
        while (parent instanceof View) {
            View view = (View) parent;
            if (view.getAlpha() <= 0.0f || view.getVisibility() != 0) {
                return false;
            }
            parent = view.getParent();
        }
        return parent != null;
    }

    /* JADX INFO: renamed from: I */
    private static int m28833I(int i3) {
        if (i3 == 19) {
            return 33;
        }
        if (i3 == 21) {
            return 17;
        }
        if (i3 != 22) {
            return TsExtractor.TS_STREAM_TYPE_HDMV_DTS;
        }
        return 66;
    }

    /* JADX INFO: renamed from: J */
    private boolean m28834J(int i3, Rect rect) {
        AccessibilityNodeInfoCompat accessibilityNodeInfoCompat;
        SparseArrayCompat sparseArrayCompatM28846y = m28846y();
        int i4 = this.f36324l;
        AccessibilityNodeInfoCompat accessibilityNodeInfoCompat2 = i4 == Integer.MIN_VALUE ? null : (AccessibilityNodeInfoCompat) sparseArrayCompatM28846y.m2638e(i4);
        if (i3 == 1 || i3 == 2) {
            accessibilityNodeInfoCompat = (AccessibilityNodeInfoCompat) FocusStrategy.m28878d(sparseArrayCompatM28846y, f36315p, f36314o, accessibilityNodeInfoCompat2, i3, ViewCompat.m27870F(this.f36321i) == 1, false);
        } else {
            if (i3 != 17 && i3 != 33 && i3 != 66 && i3 != 130) {
                throw new IllegalArgumentException("direction must be one of {FOCUS_FORWARD, FOCUS_BACKWARD, FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
            }
            Rect rect2 = new Rect();
            int i5 = this.f36324l;
            if (i5 != Integer.MIN_VALUE) {
                m28847z(i5, rect2);
            } else if (rect != null) {
                rect2.set(rect);
            } else {
                m28831D(this.f36321i, i3, rect2);
            }
            accessibilityNodeInfoCompat = (AccessibilityNodeInfoCompat) FocusStrategy.m28877c(sparseArrayCompatM28846y, f36315p, f36314o, accessibilityNodeInfoCompat2, rect2, i3);
        }
        return m28863W(accessibilityNodeInfoCompat != null ? sparseArrayCompatM28846y.m2644n(sparseArrayCompatM28846y.m2642l(accessibilityNodeInfoCompat)) : Integer.MIN_VALUE);
    }

    /* JADX INFO: renamed from: T */
    private boolean m28835T(int i3, int i4, Bundle bundle) {
        if (i4 == 1) {
            return m28863W(i3);
        }
        if (i4 == 2) {
            return m28865o(i3);
        }
        if (i4 != 64) {
            return i4 != 128 ? mo28856M(i3, i4, bundle) : m28839n(i3);
        }
        return m28837V(i3);
    }

    /* JADX INFO: renamed from: U */
    private boolean m28836U(int i3, Bundle bundle) {
        return ViewCompat.m27934k0(this.f36321i, i3, bundle);
    }

    /* JADX INFO: renamed from: V */
    private boolean m28837V(int i3) {
        int i4;
        if (!this.f36320h.isEnabled() || !this.f36320h.isTouchExplorationEnabled() || (i4 = this.f36323k) == i3) {
            return false;
        }
        if (i4 != Integer.MIN_VALUE) {
            m28839n(i4);
        }
        this.f36323k = i3;
        this.f36321i.invalidate();
        m28864X(i3, 32768);
        return true;
    }

    /* JADX INFO: renamed from: Y */
    private void m28838Y(int i3) {
        int i4 = this.f36325m;
        if (i4 == i3) {
            return;
        }
        this.f36325m = i3;
        m28864X(i3, 128);
        m28864X(i4, 256);
    }

    /* JADX INFO: renamed from: n */
    private boolean m28839n(int i3) {
        if (this.f36323k != i3) {
            return false;
        }
        this.f36323k = Integer.MIN_VALUE;
        this.f36321i.invalidate();
        m28864X(i3, 65536);
        return true;
    }

    /* JADX INFO: renamed from: p */
    private boolean m28840p() {
        int i3 = this.f36324l;
        return i3 != Integer.MIN_VALUE && mo28856M(i3, 16, null);
    }

    /* JADX INFO: renamed from: q */
    private AccessibilityEvent m28841q(int i3, int i4) {
        return i3 != -1 ? m28842r(i3, i4) : m28843s(i4);
    }

    /* JADX INFO: renamed from: r */
    private AccessibilityEvent m28842r(int i3, int i4) {
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(i4);
        AccessibilityNodeInfoCompat accessibilityNodeInfoCompatM28854K = m28854K(i3);
        accessibilityEventObtain.getText().add(accessibilityNodeInfoCompatM28854K.m28310C());
        accessibilityEventObtain.setContentDescription(accessibilityNodeInfoCompatM28854K.m28389t());
        accessibilityEventObtain.setScrollable(accessibilityNodeInfoCompatM28854K.m28346V());
        accessibilityEventObtain.setPassword(accessibilityNodeInfoCompatM28854K.m28344U());
        accessibilityEventObtain.setEnabled(accessibilityNodeInfoCompatM28854K.m28332O());
        accessibilityEventObtain.setChecked(accessibilityNodeInfoCompatM28854K.m28326L());
        m28858O(i3, accessibilityEventObtain);
        if (accessibilityEventObtain.getText().isEmpty() && accessibilityEventObtain.getContentDescription() == null) {
            throw new RuntimeException("Callbacks must add text or a content description in populateEventForVirtualViewId()");
        }
        accessibilityEventObtain.setClassName(accessibilityNodeInfoCompatM28854K.m28384q());
        AccessibilityRecordCompat.m28440c(accessibilityEventObtain, this.f36321i, i3);
        accessibilityEventObtain.setPackageName(this.f36321i.getContext().getPackageName());
        return accessibilityEventObtain;
    }

    /* JADX INFO: renamed from: s */
    private AccessibilityEvent m28843s(int i3) {
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(i3);
        this.f36321i.onInitializeAccessibilityEvent(accessibilityEventObtain);
        return accessibilityEventObtain;
    }

    /* JADX INFO: renamed from: t */
    private AccessibilityNodeInfoCompat m28844t(int i3) {
        AccessibilityNodeInfoCompat accessibilityNodeInfoCompatM28293a0 = AccessibilityNodeInfoCompat.m28293a0();
        accessibilityNodeInfoCompatM28293a0.m28398x0(true);
        accessibilityNodeInfoCompatM28293a0.m28401z0(true);
        accessibilityNodeInfoCompatM28293a0.m28383p0("android.view.View");
        Rect rect = f36313n;
        accessibilityNodeInfoCompatM28293a0.m28374k0(rect);
        accessibilityNodeInfoCompatM28293a0.m28375l0(rect);
        accessibilityNodeInfoCompatM28293a0.m28327L0(this.f36321i);
        mo28860Q(i3, accessibilityNodeInfoCompatM28293a0);
        if (accessibilityNodeInfoCompatM28293a0.m28310C() == null && accessibilityNodeInfoCompatM28293a0.m28389t() == null) {
            throw new RuntimeException("Callbacks must add text or a content description in populateNodeForVirtualViewId()");
        }
        accessibilityNodeInfoCompatM28293a0.m28376m(this.f36317e);
        if (this.f36317e.equals(rect)) {
            throw new RuntimeException("Callbacks must set parent bounds in populateNodeForVirtualViewId()");
        }
        int iM28373k = accessibilityNodeInfoCompatM28293a0.m28373k();
        if ((iM28373k & 64) != 0) {
            throw new RuntimeException("Callbacks must not add ACTION_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
        }
        if ((iM28373k & 128) != 0) {
            throw new RuntimeException("Callbacks must not add ACTION_CLEAR_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
        }
        accessibilityNodeInfoCompatM28293a0.m28323J0(this.f36321i.getContext().getPackageName());
        accessibilityNodeInfoCompatM28293a0.m28347V0(this.f36321i, i3);
        if (this.f36323k == i3) {
            accessibilityNodeInfoCompatM28293a0.m28370h0(true);
            accessibilityNodeInfoCompatM28293a0.m28356a(128);
        } else {
            accessibilityNodeInfoCompatM28293a0.m28370h0(false);
            accessibilityNodeInfoCompatM28293a0.m28356a(64);
        }
        boolean z2 = this.f36324l == i3;
        if (z2) {
            accessibilityNodeInfoCompatM28293a0.m28356a(2);
        } else if (accessibilityNodeInfoCompatM28293a0.m28334P()) {
            accessibilityNodeInfoCompatM28293a0.m28356a(1);
        }
        accessibilityNodeInfoCompatM28293a0.m28307A0(z2);
        this.f36321i.getLocationOnScreen(this.f36319g);
        accessibilityNodeInfoCompatM28293a0.m28378n(this.f36316d);
        if (this.f36316d.equals(rect)) {
            accessibilityNodeInfoCompatM28293a0.m28376m(this.f36316d);
            if (accessibilityNodeInfoCompatM28293a0.f36106b != -1) {
                AccessibilityNodeInfoCompat accessibilityNodeInfoCompatM28293a1 = AccessibilityNodeInfoCompat.m28293a0();
                for (int i4 = accessibilityNodeInfoCompatM28293a0.f36106b; i4 != -1; i4 = accessibilityNodeInfoCompatM28293a1.f36106b) {
                    accessibilityNodeInfoCompatM28293a1.m28329M0(this.f36321i, -1);
                    accessibilityNodeInfoCompatM28293a1.m28374k0(f36313n);
                    mo28860Q(i4, accessibilityNodeInfoCompatM28293a1);
                    accessibilityNodeInfoCompatM28293a1.m28376m(this.f36317e);
                    Rect rect2 = this.f36316d;
                    Rect rect3 = this.f36317e;
                    rect2.offset(rect3.left, rect3.top);
                }
                accessibilityNodeInfoCompatM28293a1.m28365e0();
            }
            this.f36316d.offset(this.f36319g[0] - this.f36321i.getScrollX(), this.f36319g[1] - this.f36321i.getScrollY());
        }
        if (this.f36321i.getLocalVisibleRect(this.f36318f)) {
            this.f36318f.offset(this.f36319g[0] - this.f36321i.getScrollX(), this.f36319g[1] - this.f36321i.getScrollY());
            if (this.f36316d.intersect(this.f36318f)) {
                accessibilityNodeInfoCompatM28293a0.m28375l0(this.f36316d);
                if (m28832H(this.f36316d)) {
                    accessibilityNodeInfoCompatM28293a0.m28366e1(true);
                }
            }
        }
        return accessibilityNodeInfoCompatM28293a0;
    }

    /* JADX INFO: renamed from: u */
    private AccessibilityNodeInfoCompat m28845u() {
        AccessibilityNodeInfoCompat accessibilityNodeInfoCompatM28294b0 = AccessibilityNodeInfoCompat.m28294b0(this.f36321i);
        ViewCompat.m27930i0(this.f36321i, accessibilityNodeInfoCompatM28294b0);
        ArrayList arrayList = new ArrayList();
        mo28850C(arrayList);
        if (accessibilityNodeInfoCompatM28294b0.m28382p() > 0 && arrayList.size() > 0) {
            throw new RuntimeException("Views cannot have both real and virtual children");
        }
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            accessibilityNodeInfoCompatM28294b0.m28362d(this.f36321i, ((Integer) arrayList.get(i3)).intValue());
        }
        return accessibilityNodeInfoCompatM28294b0;
    }

    /* JADX INFO: renamed from: y */
    private SparseArrayCompat m28846y() {
        ArrayList arrayList = new ArrayList();
        mo28850C(arrayList);
        SparseArrayCompat sparseArrayCompat = new SparseArrayCompat();
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            sparseArrayCompat.m2645o(((Integer) arrayList.get(i3)).intValue(), m28844t(((Integer) arrayList.get(i3)).intValue()));
        }
        return sparseArrayCompat;
    }

    /* JADX INFO: renamed from: z */
    private void m28847z(int i3, Rect rect) {
        m28854K(i3).m28376m(rect);
    }

    /* JADX INFO: renamed from: A */
    public final int m28848A() {
        return this.f36324l;
    }

    /* JADX INFO: renamed from: B */
    protected abstract int mo28849B(float f3, float f4);

    /* JADX INFO: renamed from: C */
    protected abstract void mo28850C(List list);

    /* JADX INFO: renamed from: E */
    public final void m28851E() {
        m28853G(-1, 1);
    }

    /* JADX INFO: renamed from: F */
    public final void m28852F(int i3) {
        m28853G(i3, 0);
    }

    /* JADX INFO: renamed from: G */
    public final void m28853G(int i3, int i4) {
        ViewParent parent;
        if (i3 == Integer.MIN_VALUE || !this.f36320h.isEnabled() || (parent = this.f36321i.getParent()) == null) {
            return;
        }
        AccessibilityEvent accessibilityEventM28841q = m28841q(i3, C13781a.f101803n);
        AccessibilityEventCompat.m28284b(accessibilityEventM28841q, i4);
        parent.requestSendAccessibilityEvent(this.f36321i, accessibilityEventM28841q);
    }

    /* JADX INFO: renamed from: K */
    AccessibilityNodeInfoCompat m28854K(int i3) {
        return i3 == -1 ? m28845u() : m28844t(i3);
    }

    /* JADX INFO: renamed from: L */
    public final void m28855L(boolean z2, int i3, Rect rect) {
        int i4 = this.f36324l;
        if (i4 != Integer.MIN_VALUE) {
            m28865o(i4);
        }
        if (z2) {
            m28834J(i3, rect);
        }
    }

    /* JADX INFO: renamed from: M */
    protected abstract boolean mo28856M(int i3, int i4, Bundle bundle);

    /* JADX INFO: renamed from: N */
    protected void m28857N(AccessibilityEvent accessibilityEvent) {
    }

    /* JADX INFO: renamed from: O */
    protected void m28858O(int i3, AccessibilityEvent accessibilityEvent) {
    }

    /* JADX INFO: renamed from: P */
    protected void mo28859P(AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
    }

    /* JADX INFO: renamed from: Q */
    protected abstract void mo28860Q(int i3, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat);

    /* JADX INFO: renamed from: R */
    protected void mo28861R(int i3, boolean z2) {
    }

    /* JADX INFO: renamed from: S */
    boolean m28862S(int i3, int i4, Bundle bundle) {
        return i3 != -1 ? m28835T(i3, i4, bundle) : m28836U(i4, bundle);
    }

    /* JADX INFO: renamed from: W */
    public final boolean m28863W(int i3) {
        int i4;
        if ((!this.f36321i.isFocused() && !this.f36321i.requestFocus()) || (i4 = this.f36324l) == i3) {
            return false;
        }
        if (i4 != Integer.MIN_VALUE) {
            m28865o(i4);
        }
        if (i3 == Integer.MIN_VALUE) {
            return false;
        }
        this.f36324l = i3;
        mo28861R(i3, true);
        m28864X(i3, 8);
        return true;
    }

    /* JADX INFO: renamed from: X */
    public final boolean m28864X(int i3, int i4) {
        ViewParent parent;
        if (i3 == Integer.MIN_VALUE || !this.f36320h.isEnabled() || (parent = this.f36321i.getParent()) == null) {
            return false;
        }
        return parent.requestSendAccessibilityEvent(this.f36321i, m28841q(i3, i4));
    }

    @Override // androidx.core.view.AccessibilityDelegateCompat
    /* JADX INFO: renamed from: b */
    public AccessibilityNodeProviderCompat mo21005b(View view) {
        if (this.f36322j == null) {
            this.f36322j = new MyNodeProvider();
        }
        return this.f36322j;
    }

    @Override // androidx.core.view.AccessibilityDelegateCompat
    /* JADX INFO: renamed from: f */
    public void mo27691f(View view, AccessibilityEvent accessibilityEvent) {
        super.mo27691f(view, accessibilityEvent);
        m28857N(accessibilityEvent);
    }

    @Override // androidx.core.view.AccessibilityDelegateCompat
    /* JADX INFO: renamed from: g */
    public void mo20895g(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        super.mo20895g(view, accessibilityNodeInfoCompat);
        mo28859P(accessibilityNodeInfoCompat);
    }

    /* JADX INFO: renamed from: o */
    public final boolean m28865o(int i3) {
        if (this.f36324l != i3) {
            return false;
        }
        this.f36324l = Integer.MIN_VALUE;
        mo28861R(i3, false);
        m28864X(i3, 8);
        return true;
    }

    /* JADX INFO: renamed from: v */
    public final boolean m28866v(MotionEvent motionEvent) {
        if (!this.f36320h.isEnabled() || !this.f36320h.isTouchExplorationEnabled()) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action == 7 || action == 9) {
            int iMo28849B = mo28849B(motionEvent.getX(), motionEvent.getY());
            m28838Y(iMo28849B);
            return iMo28849B != Integer.MIN_VALUE;
        }
        if (action != 10 || this.f36325m == Integer.MIN_VALUE) {
            return false;
        }
        m28838Y(Integer.MIN_VALUE);
        return true;
    }

    /* JADX INFO: renamed from: w */
    public final boolean m28867w(KeyEvent keyEvent) {
        int i3 = 0;
        if (keyEvent.getAction() == 1) {
            return false;
        }
        int keyCode = keyEvent.getKeyCode();
        if (keyCode == 61) {
            if (keyEvent.hasNoModifiers()) {
                return m28834J(2, null);
            }
            if (keyEvent.hasModifiers(1)) {
                return m28834J(1, null);
            }
            return false;
        }
        if (keyCode != 66) {
            switch (keyCode) {
                case 19:
                case 20:
                case 21:
                case 22:
                    if (!keyEvent.hasNoModifiers()) {
                        return false;
                    }
                    int iM28833I = m28833I(keyCode);
                    int repeatCount = keyEvent.getRepeatCount() + 1;
                    boolean z2 = false;
                    while (i3 < repeatCount && m28834J(iM28833I, null)) {
                        i3++;
                        z2 = true;
                    }
                    return z2;
                case 23:
                    break;
                default:
                    return false;
            }
        }
        if (!keyEvent.hasNoModifiers() || keyEvent.getRepeatCount() != 0) {
            return false;
        }
        m28840p();
        return true;
    }

    /* JADX INFO: renamed from: x */
    public final int m28868x() {
        return this.f36323k;
    }
}
