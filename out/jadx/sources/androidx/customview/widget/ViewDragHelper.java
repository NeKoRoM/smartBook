package androidx.customview.widget;

import android.content.Context;
import android.util.Log;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.OverScroller;
import androidx.core.view.ViewCompat;
import java.util.Arrays;

/* JADX INFO: loaded from: classes13.dex */
public class ViewDragHelper {

    /* JADX INFO: renamed from: x */
    private static final Interpolator f36331x = new Interpolator() { // from class: androidx.customview.widget.ViewDragHelper.1
        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f3) {
            float f4 = f3 - 1.0f;
            return (f4 * f4 * f4 * f4 * f4) + 1.0f;
        }
    };

    /* JADX INFO: renamed from: a */
    private int f36332a;

    /* JADX INFO: renamed from: b */
    private int f36333b;

    /* JADX INFO: renamed from: d */
    private float[] f36335d;

    /* JADX INFO: renamed from: e */
    private float[] f36336e;

    /* JADX INFO: renamed from: f */
    private float[] f36337f;

    /* JADX INFO: renamed from: g */
    private float[] f36338g;

    /* JADX INFO: renamed from: h */
    private int[] f36339h;

    /* JADX INFO: renamed from: i */
    private int[] f36340i;

    /* JADX INFO: renamed from: j */
    private int[] f36341j;

    /* JADX INFO: renamed from: k */
    private int f36342k;

    /* JADX INFO: renamed from: l */
    private VelocityTracker f36343l;

    /* JADX INFO: renamed from: m */
    private float f36344m;

    /* JADX INFO: renamed from: n */
    private float f36345n;

    /* JADX INFO: renamed from: o */
    private int f36346o;

    /* JADX INFO: renamed from: p */
    private final int f36347p;

    /* JADX INFO: renamed from: q */
    private int f36348q;

    /* JADX INFO: renamed from: r */
    private OverScroller f36349r;

    /* JADX INFO: renamed from: s */
    private final Callback f36350s;

    /* JADX INFO: renamed from: t */
    private View f36351t;

    /* JADX INFO: renamed from: u */
    private boolean f36352u;

    /* JADX INFO: renamed from: v */
    private final ViewGroup f36353v;

    /* JADX INFO: renamed from: c */
    private int f36334c = -1;

    /* JADX INFO: renamed from: w */
    private final Runnable f36354w = new Runnable() { // from class: androidx.customview.widget.ViewDragHelper.2
        @Override // java.lang.Runnable
        public void run() {
            ViewDragHelper.this.m28918M(0);
        }
    };

    /* JADX INFO: loaded from: classes11.dex */
    public static abstract class Callback {
        /* JADX INFO: renamed from: a */
        public int mo28936a(View view, int i3, int i4) {
            return 0;
        }

        /* JADX INFO: renamed from: b */
        public int mo28937b(View view, int i3, int i4) {
            return 0;
        }

        /* JADX INFO: renamed from: c */
        public int m28938c(int i3) {
            return i3;
        }

        /* JADX INFO: renamed from: d */
        public int mo28939d(View view) {
            return 0;
        }

        /* JADX INFO: renamed from: e */
        public int mo28940e(View view) {
            return 0;
        }

        /* JADX INFO: renamed from: f */
        public void mo28941f(int i3, int i4) {
        }

        /* JADX INFO: renamed from: g */
        public boolean mo28942g(int i3) {
            return false;
        }

        /* JADX INFO: renamed from: h */
        public void mo28943h(int i3, int i4) {
        }

        /* JADX INFO: renamed from: i */
        public void mo28944i(View view, int i3) {
        }

        /* JADX INFO: renamed from: j */
        public void mo28945j(int i3) {
        }

        /* JADX INFO: renamed from: k */
        public void mo28946k(View view, int i3, int i4, int i5, int i6) {
        }

        /* JADX INFO: renamed from: l */
        public void mo28947l(View view, float f3, float f4) {
        }

        /* JADX INFO: renamed from: m */
        public abstract boolean mo28948m(View view, int i3);
    }

    private ViewDragHelper(Context context, ViewGroup viewGroup, Callback callback) {
        if (viewGroup == null) {
            throw new IllegalArgumentException("Parent view may not be null");
        }
        if (callback == null) {
            throw new IllegalArgumentException("Callback may not be null");
        }
        this.f36353v = viewGroup;
        this.f36350s = callback;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        int i3 = (int) ((context.getResources().getDisplayMetrics().density * 20.0f) + 0.5f);
        this.f36347p = i3;
        this.f36346o = i3;
        this.f36333b = viewConfiguration.getScaledTouchSlop();
        this.f36344m = viewConfiguration.getScaledMaximumFlingVelocity();
        this.f36345n = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f36349r = new OverScroller(context, f36331x);
    }

    /* JADX INFO: renamed from: F */
    private boolean m28890F(int i3) {
        if (m28915E(i3)) {
            return true;
        }
        Log.e("ViewDragHelper", "Ignoring pointerId=" + i3 + " because ACTION_DOWN was not received for this pointer before ACTION_MOVE. It likely happened because  ViewDragHelper did not receive all the events in the event stream.");
        return false;
    }

    /* JADX INFO: renamed from: I */
    private void m28891I() {
        this.f36343l.computeCurrentVelocity(1000, this.f36344m);
        m28905q(m28897h(this.f36343l.getXVelocity(this.f36334c), this.f36345n, this.f36344m), m28897h(this.f36343l.getYVelocity(this.f36334c), this.f36345n, this.f36344m));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4, types: [int] */
    /* JADX WARN: Type inference failed for: r3v3, types: [androidx.customview.widget.ViewDragHelper$Callback] */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: J */
    private void m28892J(float f3, float f4, int i3) {
        boolean zM28895d = m28895d(f3, f4, i3, 1);
        ?? r2 = zM28895d;
        if (m28895d(f4, f3, i3, 4)) {
            r2 = (zM28895d ? 1 : 0) | 4;
        }
        ?? r3 = r2;
        if (m28895d(f3, f4, i3, 2)) {
            r3 = (r2 == true ? 1 : 0) | 2;
        }
        ?? r4 = r3;
        if (m28895d(f4, f3, i3, 8)) {
            r4 = (r3 == true ? 1 : 0) | 8;
        }
        if (r4 != 0) {
            int[] iArr = this.f36340i;
            iArr[i3] = (iArr[i3] | r4) == true ? 1 : 0;
            this.f36350s.mo28941f(r4, i3);
        }
    }

    /* JADX INFO: renamed from: K */
    private void m28893K(float f3, float f4, int i3) {
        m28908t(i3);
        float[] fArr = this.f36335d;
        this.f36337f[i3] = f3;
        fArr[i3] = f3;
        float[] fArr2 = this.f36336e;
        this.f36338g[i3] = f4;
        fArr2[i3] = f4;
        this.f36339h[i3] = m28910z((int) f3, (int) f4);
        this.f36342k |= 1 << i3;
    }

    /* JADX INFO: renamed from: L */
    private void m28894L(MotionEvent motionEvent) {
        int pointerCount = motionEvent.getPointerCount();
        for (int i3 = 0; i3 < pointerCount; i3++) {
            int pointerId = motionEvent.getPointerId(i3);
            if (m28890F(pointerId)) {
                float x2 = motionEvent.getX(i3);
                float y2 = motionEvent.getY(i3);
                this.f36337f[pointerId] = x2;
                this.f36338g[pointerId] = y2;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    private boolean m28895d(float f3, float f4, int i3, int i4) {
        float fAbs = Math.abs(f3);
        float fAbs2 = Math.abs(f4);
        if ((this.f36339h[i3] & i4) != i4 || (this.f36348q & i4) == 0 || (this.f36341j[i3] & i4) == i4 || (this.f36340i[i3] & i4) == i4) {
            return false;
        }
        int i5 = this.f36333b;
        if (fAbs <= i5 && fAbs2 <= i5) {
            return false;
        }
        if (fAbs >= fAbs2 * 0.5f || !this.f36350s.mo28942g(i4)) {
            return (this.f36340i[i3] & i4) == 0 && fAbs > ((float) this.f36333b);
        }
        int[] iArr = this.f36341j;
        iArr[i3] = iArr[i3] | i4;
        return false;
    }

    /* JADX INFO: renamed from: g */
    private boolean m28896g(View view, float f3, float f4) {
        if (view == null) {
            return false;
        }
        boolean z2 = this.f36350s.mo28939d(view) > 0;
        boolean z3 = this.f36350s.mo28940e(view) > 0;
        if (z2 && z3) {
            float f5 = (f3 * f3) + (f4 * f4);
            int i3 = this.f36333b;
            return f5 > ((float) (i3 * i3));
        }
        if (z2) {
            return Math.abs(f3) > ((float) this.f36333b);
        }
        return z3 && Math.abs(f4) > ((float) this.f36333b);
    }

    /* JADX INFO: renamed from: h */
    private float m28897h(float f3, float f4, float f5) {
        float fAbs = Math.abs(f3);
        if (fAbs < f4) {
            return 0.0f;
        }
        if (fAbs > f5) {
            return f3 > 0.0f ? f5 : -f5;
        }
        return f3;
    }

    /* JADX INFO: renamed from: i */
    private int m28898i(int i3, int i4, int i5) {
        int iAbs = Math.abs(i3);
        if (iAbs < i4) {
            return 0;
        }
        if (iAbs > i5) {
            return i3 > 0 ? i5 : -i5;
        }
        return i3;
    }

    /* JADX INFO: renamed from: j */
    private void m28899j() {
        float[] fArr = this.f36335d;
        if (fArr == null) {
            return;
        }
        Arrays.fill(fArr, 0.0f);
        Arrays.fill(this.f36336e, 0.0f);
        Arrays.fill(this.f36337f, 0.0f);
        Arrays.fill(this.f36338g, 0.0f);
        Arrays.fill(this.f36339h, 0);
        Arrays.fill(this.f36340i, 0);
        Arrays.fill(this.f36341j, 0);
        this.f36342k = 0;
    }

    /* JADX INFO: renamed from: k */
    private void m28900k(int i3) {
        if (this.f36335d == null || !m28915E(i3)) {
            return;
        }
        this.f36335d[i3] = 0.0f;
        this.f36336e[i3] = 0.0f;
        this.f36337f[i3] = 0.0f;
        this.f36338g[i3] = 0.0f;
        this.f36339h[i3] = 0;
        this.f36340i[i3] = 0;
        this.f36341j[i3] = 0;
        this.f36342k = (~(1 << i3)) & this.f36342k;
    }

    /* JADX INFO: renamed from: l */
    private int m28901l(int i3, int i4, int i5) {
        if (i3 == 0) {
            return 0;
        }
        int width = this.f36353v.getWidth();
        float f3 = width / 2;
        float fM28906r = f3 + (m28906r(Math.min(1.0f, Math.abs(i3) / width)) * f3);
        int iAbs = Math.abs(i4);
        return Math.min(iAbs > 0 ? Math.round(Math.abs(fM28906r / iAbs) * 1000.0f) * 4 : (int) (((Math.abs(i3) / i5) + 1.0f) * 256.0f), 600);
    }

    /* JADX INFO: renamed from: m */
    private int m28902m(View view, int i3, int i4, int i5, int i6) {
        float f3;
        float f4;
        float f5;
        float f6;
        int iM28898i = m28898i(i5, (int) this.f36345n, (int) this.f36344m);
        int iM28898i2 = m28898i(i6, (int) this.f36345n, (int) this.f36344m);
        int iAbs = Math.abs(i3);
        int iAbs2 = Math.abs(i4);
        int iAbs3 = Math.abs(iM28898i);
        int iAbs4 = Math.abs(iM28898i2);
        int i7 = iAbs3 + iAbs4;
        int i8 = iAbs + iAbs2;
        if (iM28898i != 0) {
            f3 = iAbs3;
            f4 = i7;
        } else {
            f3 = iAbs;
            f4 = i8;
        }
        float f7 = f3 / f4;
        if (iM28898i2 != 0) {
            f5 = iAbs4;
            f6 = i7;
        } else {
            f5 = iAbs2;
            f6 = i8;
        }
        return (int) ((m28901l(i3, iM28898i, this.f36350s.mo28939d(view)) * f7) + (m28901l(i4, iM28898i2, this.f36350s.mo28940e(view)) * (f5 / f6)));
    }

    /* JADX INFO: renamed from: o */
    public static ViewDragHelper m28903o(ViewGroup viewGroup, float f3, Callback callback) {
        ViewDragHelper viewDragHelperM28904p = m28904p(viewGroup, callback);
        viewDragHelperM28904p.f36333b = (int) (viewDragHelperM28904p.f36333b * (1.0f / f3));
        return viewDragHelperM28904p;
    }

    /* JADX INFO: renamed from: p */
    public static ViewDragHelper m28904p(ViewGroup viewGroup, Callback callback) {
        return new ViewDragHelper(viewGroup.getContext(), viewGroup, callback);
    }

    /* JADX INFO: renamed from: q */
    private void m28905q(float f3, float f4) {
        this.f36352u = true;
        this.f36350s.mo28947l(this.f36351t, f3, f4);
        this.f36352u = false;
        if (this.f36332a == 1) {
            m28918M(0);
        }
    }

    /* JADX INFO: renamed from: r */
    private float m28906r(float f3) {
        return (float) Math.sin((f3 - 0.5f) * 0.47123894f);
    }

    /* JADX INFO: renamed from: s */
    private void m28907s(int i3, int i4, int i5, int i6) {
        int left = this.f36351t.getLeft();
        int top = this.f36351t.getTop();
        if (i5 != 0) {
            i3 = this.f36350s.mo28936a(this.f36351t, i3, i5);
            ViewCompat.m27924f0(this.f36351t, i3 - left);
        }
        int i7 = i3;
        if (i6 != 0) {
            i4 = this.f36350s.mo28937b(this.f36351t, i4, i6);
            ViewCompat.m27926g0(this.f36351t, i4 - top);
        }
        int i8 = i4;
        if (i5 == 0 && i6 == 0) {
            return;
        }
        this.f36350s.mo28946k(this.f36351t, i7, i8, i7 - left, i8 - top);
    }

    /* JADX INFO: renamed from: t */
    private void m28908t(int i3) {
        float[] fArr = this.f36335d;
        if (fArr == null || fArr.length <= i3) {
            int i4 = i3 + 1;
            float[] fArr2 = new float[i4];
            float[] fArr3 = new float[i4];
            float[] fArr4 = new float[i4];
            float[] fArr5 = new float[i4];
            int[] iArr = new int[i4];
            int[] iArr2 = new int[i4];
            int[] iArr3 = new int[i4];
            if (fArr != null) {
                System.arraycopy(fArr, 0, fArr2, 0, fArr.length);
                float[] fArr6 = this.f36336e;
                System.arraycopy(fArr6, 0, fArr3, 0, fArr6.length);
                float[] fArr7 = this.f36337f;
                System.arraycopy(fArr7, 0, fArr4, 0, fArr7.length);
                float[] fArr8 = this.f36338g;
                System.arraycopy(fArr8, 0, fArr5, 0, fArr8.length);
                int[] iArr4 = this.f36339h;
                System.arraycopy(iArr4, 0, iArr, 0, iArr4.length);
                int[] iArr5 = this.f36340i;
                System.arraycopy(iArr5, 0, iArr2, 0, iArr5.length);
                int[] iArr6 = this.f36341j;
                System.arraycopy(iArr6, 0, iArr3, 0, iArr6.length);
            }
            this.f36335d = fArr2;
            this.f36336e = fArr3;
            this.f36337f = fArr4;
            this.f36338g = fArr5;
            this.f36339h = iArr;
            this.f36340i = iArr2;
            this.f36341j = iArr3;
        }
    }

    /* JADX INFO: renamed from: v */
    private boolean m28909v(int i3, int i4, int i5, int i6) {
        int left = this.f36351t.getLeft();
        int top = this.f36351t.getTop();
        int i7 = i3 - left;
        int i8 = i4 - top;
        if (i7 == 0 && i8 == 0) {
            this.f36349r.abortAnimation();
            m28918M(0);
            return false;
        }
        this.f36349r.startScroll(left, top, i7, i8, m28902m(this.f36351t, i7, i8, i5, i6));
        m28918M(2);
        return true;
    }

    /* JADX INFO: renamed from: z */
    private int m28910z(int i3, int i4) {
        int i5 = i3 < this.f36353v.getLeft() + this.f36346o ? 1 : 0;
        if (i4 < this.f36353v.getTop() + this.f36346o) {
            i5 |= 4;
        }
        if (i3 > this.f36353v.getRight() - this.f36346o) {
            i5 |= 2;
        }
        return i4 > this.f36353v.getBottom() - this.f36346o ? i5 | 8 : i5;
    }

    /* JADX INFO: renamed from: A */
    public float m28911A() {
        return this.f36345n;
    }

    /* JADX INFO: renamed from: B */
    public int m28912B() {
        return this.f36333b;
    }

    /* JADX INFO: renamed from: C */
    public int m28913C() {
        return this.f36332a;
    }

    /* JADX INFO: renamed from: D */
    public boolean m28914D(int i3, int i4) {
        return m28916G(this.f36351t, i3, i4);
    }

    /* JADX INFO: renamed from: E */
    public boolean m28915E(int i3) {
        return ((1 << i3) & this.f36342k) != 0;
    }

    /* JADX INFO: renamed from: G */
    public boolean m28916G(View view, int i3, int i4) {
        return view != null && i3 >= view.getLeft() && i3 < view.getRight() && i4 >= view.getTop() && i4 < view.getBottom();
    }

    /* JADX INFO: renamed from: H */
    public void m28917H(MotionEvent motionEvent) {
        int i3;
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            m28927b();
        }
        if (this.f36343l == null) {
            this.f36343l = VelocityTracker.obtain();
        }
        this.f36343l.addMovement(motionEvent);
        int i4 = 0;
        if (actionMasked == 0) {
            float x2 = motionEvent.getX();
            float y2 = motionEvent.getY();
            int pointerId = motionEvent.getPointerId(0);
            View viewM28932u = m28932u((int) x2, (int) y2);
            m28893K(x2, y2, pointerId);
            m28925T(viewM28932u, pointerId);
            int i5 = this.f36339h[pointerId];
            int i6 = this.f36348q;
            if ((i5 & i6) != 0) {
                this.f36350s.mo28943h(i5 & i6, pointerId);
                return;
            }
            return;
        }
        if (actionMasked == 1) {
            if (this.f36332a == 1) {
                m28891I();
            }
            m28927b();
            return;
        }
        if (actionMasked == 2) {
            if (this.f36332a == 1) {
                if (m28890F(this.f36334c)) {
                    int iFindPointerIndex = motionEvent.findPointerIndex(this.f36334c);
                    float x3 = motionEvent.getX(iFindPointerIndex);
                    float y3 = motionEvent.getY(iFindPointerIndex);
                    float[] fArr = this.f36337f;
                    int i7 = this.f36334c;
                    int i8 = (int) (x3 - fArr[i7]);
                    int i9 = (int) (y3 - this.f36338g[i7]);
                    m28907s(this.f36351t.getLeft() + i8, this.f36351t.getTop() + i9, i8, i9);
                    m28894L(motionEvent);
                    return;
                }
                return;
            }
            int pointerCount = motionEvent.getPointerCount();
            while (i4 < pointerCount) {
                int pointerId2 = motionEvent.getPointerId(i4);
                if (m28890F(pointerId2)) {
                    float x4 = motionEvent.getX(i4);
                    float y4 = motionEvent.getY(i4);
                    float f3 = x4 - this.f36335d[pointerId2];
                    float f4 = y4 - this.f36336e[pointerId2];
                    m28892J(f3, f4, pointerId2);
                    if (this.f36332a != 1) {
                        View viewM28932u2 = m28932u((int) x4, (int) y4);
                        if (m28896g(viewM28932u2, f3, f4) && m28925T(viewM28932u2, pointerId2)) {
                            break;
                        }
                    } else {
                        break;
                    }
                }
                i4++;
            }
            m28894L(motionEvent);
            return;
        }
        if (actionMasked == 3) {
            if (this.f36332a == 1) {
                m28905q(0.0f, 0.0f);
            }
            m28927b();
            return;
        }
        if (actionMasked == 5) {
            int pointerId3 = motionEvent.getPointerId(actionIndex);
            float x5 = motionEvent.getX(actionIndex);
            float y5 = motionEvent.getY(actionIndex);
            m28893K(x5, y5, pointerId3);
            if (this.f36332a != 0) {
                if (m28914D((int) x5, (int) y5)) {
                    m28925T(this.f36351t, pointerId3);
                    return;
                }
                return;
            } else {
                m28925T(m28932u((int) x5, (int) y5), pointerId3);
                int i10 = this.f36339h[pointerId3];
                int i11 = this.f36348q;
                if ((i10 & i11) != 0) {
                    this.f36350s.mo28943h(i10 & i11, pointerId3);
                    return;
                }
                return;
            }
        }
        if (actionMasked != 6) {
            return;
        }
        int pointerId4 = motionEvent.getPointerId(actionIndex);
        if (this.f36332a == 1 && pointerId4 == this.f36334c) {
            int pointerCount2 = motionEvent.getPointerCount();
            while (true) {
                if (i4 >= pointerCount2) {
                    i3 = -1;
                    break;
                }
                int pointerId5 = motionEvent.getPointerId(i4);
                if (pointerId5 != this.f36334c) {
                    View viewM28932u3 = m28932u((int) motionEvent.getX(i4), (int) motionEvent.getY(i4));
                    View view = this.f36351t;
                    if (viewM28932u3 == view && m28925T(view, pointerId5)) {
                        i3 = this.f36334c;
                        break;
                    }
                }
                i4++;
            }
            if (i3 == -1) {
                m28891I();
            }
        }
        m28900k(pointerId4);
    }

    /* JADX INFO: renamed from: M */
    void m28918M(int i3) {
        this.f36353v.removeCallbacks(this.f36354w);
        if (this.f36332a != i3) {
            this.f36332a = i3;
            this.f36350s.mo28945j(i3);
            if (this.f36332a == 0) {
                this.f36351t = null;
            }
        }
    }

    /* JADX INFO: renamed from: N */
    public void m28919N(int i3) {
        this.f36346o = i3;
    }

    /* JADX INFO: renamed from: O */
    public void m28920O(int i3) {
        this.f36348q = i3;
    }

    /* JADX INFO: renamed from: P */
    public void m28921P(float f3) {
        this.f36345n = f3;
    }

    /* JADX INFO: renamed from: Q */
    public boolean m28922Q(int i3, int i4) {
        if (this.f36352u) {
            return m28909v(i3, i4, (int) this.f36343l.getXVelocity(this.f36334c), (int) this.f36343l.getYVelocity(this.f36334c));
        }
        throw new IllegalStateException("Cannot settleCapturedViewAt outside of a call to Callback#onViewReleased");
    }

    /* JADX WARN: Code duplicated, block: B:54:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ff  */
    /* JADX INFO: renamed from: R */
    public boolean m28923R(MotionEvent motionEvent) {
        boolean z2;
        View viewM28932u;
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            m28927b();
        }
        if (this.f36343l == null) {
            this.f36343l = VelocityTracker.obtain();
        }
        this.f36343l.addMovement(motionEvent);
        if (actionMasked != 0) {
            if (actionMasked == 1) {
                m28927b();
            } else if (actionMasked != 2) {
                if (actionMasked == 3) {
                    m28927b();
                } else if (actionMasked == 5) {
                    int pointerId = motionEvent.getPointerId(actionIndex);
                    float x2 = motionEvent.getX(actionIndex);
                    float y2 = motionEvent.getY(actionIndex);
                    m28893K(x2, y2, pointerId);
                    int i3 = this.f36332a;
                    if (i3 == 0) {
                        int i4 = this.f36339h[pointerId];
                        int i5 = this.f36348q;
                        if ((i4 & i5) != 0) {
                            this.f36350s.mo28943h(i4 & i5, pointerId);
                        }
                    } else if (i3 == 2 && (viewM28932u = m28932u((int) x2, (int) y2)) == this.f36351t) {
                        m28925T(viewM28932u, pointerId);
                    }
                } else if (actionMasked == 6) {
                    m28900k(motionEvent.getPointerId(actionIndex));
                }
            } else if (this.f36335d != null && this.f36336e != null) {
                int pointerCount = motionEvent.getPointerCount();
                for (int i6 = 0; i6 < pointerCount; i6++) {
                    int pointerId2 = motionEvent.getPointerId(i6);
                    if (m28890F(pointerId2)) {
                        float x3 = motionEvent.getX(i6);
                        float y3 = motionEvent.getY(i6);
                        float f3 = x3 - this.f36335d[pointerId2];
                        float f4 = y3 - this.f36336e[pointerId2];
                        View viewM28932u2 = m28932u((int) x3, (int) y3);
                        boolean z3 = viewM28932u2 != null && m28896g(viewM28932u2, f3, f4);
                        if (!z3) {
                            m28892J(f3, f4, pointerId2);
                            if (this.f36332a != 1) {
                                break;
                            }
                        } else {
                            int left = viewM28932u2.getLeft();
                            int i7 = (int) f3;
                            int iMo28936a = this.f36350s.mo28936a(viewM28932u2, left + i7, i7);
                            int top = viewM28932u2.getTop();
                            int i8 = (int) f4;
                            int iMo28937b = this.f36350s.mo28937b(viewM28932u2, top + i8, i8);
                            int iMo28939d = this.f36350s.mo28939d(viewM28932u2);
                            int iMo28940e = this.f36350s.mo28940e(viewM28932u2);
                            if ((iMo28939d == 0 || (iMo28939d > 0 && iMo28936a == left)) && (iMo28940e == 0 || (iMo28940e > 0 && iMo28937b == top))) {
                                break;
                            }
                            m28892J(f3, f4, pointerId2);
                            if (this.f36332a != 1 || (z3 && m28925T(viewM28932u2, pointerId2))) {
                                break;
                            }
                        }
                    }
                }
                m28894L(motionEvent);
            }
            z2 = false;
        } else {
            float x4 = motionEvent.getX();
            float y4 = motionEvent.getY();
            z2 = false;
            int pointerId3 = motionEvent.getPointerId(0);
            m28893K(x4, y4, pointerId3);
            View viewM28932u3 = m28932u((int) x4, (int) y4);
            if (viewM28932u3 == this.f36351t && this.f36332a == 2) {
                m28925T(viewM28932u3, pointerId3);
            }
            int i9 = this.f36339h[pointerId3];
            int i10 = this.f36348q;
            if ((i9 & i10) != 0) {
                this.f36350s.mo28943h(i9 & i10, pointerId3);
            }
        }
        if (this.f36332a == 1) {
            return true;
        }
        return z2;
    }

    /* JADX INFO: renamed from: S */
    public boolean m28924S(View view, int i3, int i4) {
        this.f36351t = view;
        this.f36334c = -1;
        boolean zM28909v = m28909v(i3, i4, 0, 0);
        if (!zM28909v && this.f36332a == 0 && this.f36351t != null) {
            this.f36351t = null;
        }
        return zM28909v;
    }

    /* JADX INFO: renamed from: T */
    boolean m28925T(View view, int i3) {
        if (view == this.f36351t && this.f36334c == i3) {
            return true;
        }
        if (view == null || !this.f36350s.mo28948m(view, i3)) {
            return false;
        }
        this.f36334c = i3;
        m28928c(view, i3);
        return true;
    }

    /* JADX INFO: renamed from: a */
    public void m28926a() {
        m28927b();
        if (this.f36332a == 2) {
            int currX = this.f36349r.getCurrX();
            int currY = this.f36349r.getCurrY();
            this.f36349r.abortAnimation();
            int currX2 = this.f36349r.getCurrX();
            int currY2 = this.f36349r.getCurrY();
            this.f36350s.mo28946k(this.f36351t, currX2, currY2, currX2 - currX, currY2 - currY);
        }
        m28918M(0);
    }

    /* JADX INFO: renamed from: b */
    public void m28927b() {
        this.f36334c = -1;
        m28899j();
        VelocityTracker velocityTracker = this.f36343l;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f36343l = null;
        }
    }

    /* JADX INFO: renamed from: c */
    public void m28928c(View view, int i3) {
        if (view.getParent() == this.f36353v) {
            this.f36351t = view;
            this.f36334c = i3;
            this.f36350s.mo28944i(view, i3);
            m28918M(1);
            return;
        }
        throw new IllegalArgumentException("captureChildView: parameter must be a descendant of the ViewDragHelper's tracked parent view (" + this.f36353v + ")");
    }

    /* JADX INFO: renamed from: e */
    public boolean m28929e(int i3) {
        int length = this.f36335d.length;
        for (int i4 = 0; i4 < length; i4++) {
            if (m28930f(i3, i4)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public boolean m28930f(int i3, int i4) {
        if (!m28915E(i4)) {
            return false;
        }
        boolean z2 = (i3 & 1) == 1;
        boolean z3 = (i3 & 2) == 2;
        float f3 = this.f36337f[i4] - this.f36335d[i4];
        float f4 = this.f36338g[i4] - this.f36336e[i4];
        if (z2 && z3) {
            float f5 = (f3 * f3) + (f4 * f4);
            int i5 = this.f36333b;
            return f5 > ((float) (i5 * i5));
        }
        if (z2) {
            return Math.abs(f3) > ((float) this.f36333b);
        }
        return z3 && Math.abs(f4) > ((float) this.f36333b);
    }

    /* JADX INFO: renamed from: n */
    public boolean m28931n(boolean z2) {
        if (this.f36332a == 2) {
            boolean zComputeScrollOffset = this.f36349r.computeScrollOffset();
            int currX = this.f36349r.getCurrX();
            int currY = this.f36349r.getCurrY();
            int left = currX - this.f36351t.getLeft();
            int top = currY - this.f36351t.getTop();
            if (left != 0) {
                ViewCompat.m27924f0(this.f36351t, left);
            }
            if (top != 0) {
                ViewCompat.m27926g0(this.f36351t, top);
            }
            if (left != 0 || top != 0) {
                this.f36350s.mo28946k(this.f36351t, currX, currY, left, top);
            }
            if (zComputeScrollOffset && currX == this.f36349r.getFinalX() && currY == this.f36349r.getFinalY()) {
                this.f36349r.abortAnimation();
                zComputeScrollOffset = false;
            }
            if (!zComputeScrollOffset) {
                if (z2) {
                    this.f36353v.post(this.f36354w);
                } else {
                    m28918M(0);
                }
            }
        }
        return this.f36332a == 2;
    }

    /* JADX INFO: renamed from: u */
    public View m28932u(int i3, int i4) {
        for (int childCount = this.f36353v.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = this.f36353v.getChildAt(this.f36350s.m28938c(childCount));
            if (i3 >= childAt.getLeft() && i3 < childAt.getRight() && i4 >= childAt.getTop() && i4 < childAt.getBottom()) {
                return childAt;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: w */
    public View m28933w() {
        return this.f36351t;
    }

    /* JADX INFO: renamed from: x */
    public int m28934x() {
        return this.f36347p;
    }

    /* JADX INFO: renamed from: y */
    public int m28935y() {
        return this.f36346o;
    }
}
