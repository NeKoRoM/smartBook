package com.google.android.material.timepicker;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import com.google.android.material.R;
import com.google.android.material.animation.AnimationUtils;
import com.google.android.material.internal.ViewUtils;
import com.google.android.material.math.MathUtils;
import com.google.android.material.motion.MotionUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes14.dex */
class ClockHandView extends View {

    /* JADX INFO: renamed from: b */
    private final int f85030b;

    /* JADX INFO: renamed from: c */
    private final TimeInterpolator f85031c;

    /* JADX INFO: renamed from: d */
    private final ValueAnimator f85032d;

    /* JADX INFO: renamed from: f */
    private boolean f85033f;

    /* JADX INFO: renamed from: g */
    private float f85034g;

    /* JADX INFO: renamed from: h */
    private float f85035h;

    /* JADX INFO: renamed from: i */
    private boolean f85036i;

    /* JADX INFO: renamed from: j */
    private final int f85037j;

    /* JADX INFO: renamed from: k */
    private boolean f85038k;

    /* JADX INFO: renamed from: l */
    private final List f85039l;

    /* JADX INFO: renamed from: m */
    private final int f85040m;

    /* JADX INFO: renamed from: n */
    private final float f85041n;

    /* JADX INFO: renamed from: o */
    private final Paint f85042o;

    /* JADX INFO: renamed from: p */
    private final RectF f85043p;

    /* JADX INFO: renamed from: q */
    private final int f85044q;

    /* JADX INFO: renamed from: r */
    private float f85045r;

    /* JADX INFO: renamed from: s */
    private boolean f85046s;

    /* JADX INFO: renamed from: t */
    private OnActionUpListener f85047t;

    /* JADX INFO: renamed from: u */
    private double f85048u;

    /* JADX INFO: renamed from: v */
    private int f85049v;

    /* JADX INFO: renamed from: w */
    private int f85050w;

    /* JADX INFO: loaded from: classes.dex */
    public interface OnActionUpListener {
        /* JADX INFO: renamed from: b */
        void mo78579b(float f3, boolean z2);
    }

    /* JADX INFO: loaded from: classes12.dex */
    public interface OnRotateListener {
        /* JADX INFO: renamed from: e */
        void mo78555e(float f3, boolean z2);
    }

    public ClockHandView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.f81187P);
    }

    public ClockHandView(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        this.f85032d = new ValueAnimator();
        this.f85039l = new ArrayList();
        Paint paint = new Paint();
        this.f85042o = paint;
        this.f85043p = new RectF();
        this.f85050w = 1;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.f81756N1, i3, R.style.f81582U);
        this.f85030b = MotionUtils.m77123f(context, R.attr.f81193V, 200);
        this.f85031c = MotionUtils.m77124g(context, R.attr.f81209f0, AnimationUtils.f82172b);
        this.f85049v = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.f81777P1, 0);
        this.f85040m = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.f81787Q1, 0);
        Resources resources = getResources();
        this.f85044q = resources.getDimensionPixelSize(R.dimen.f81334R);
        this.f85041n = resources.getDimensionPixelSize(R.dimen.f81332P);
        int color = typedArrayObtainStyledAttributes.getColor(R.styleable.f81767O1, 0);
        paint.setAntiAlias(true);
        paint.setColor(color);
        m78575q(0.0f);
        this.f85037j = ViewConfiguration.get(context).getScaledTouchSlop();
        ViewCompat.m27873G0(this, 2);
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX INFO: renamed from: c */
    private void m78559c(float f3, float f4) {
        this.f85050w = MathUtils.m77067a((float) (getWidth() / 2), (float) (getHeight() / 2), f3, f4) > ((float) m78562i(2)) + ViewUtils.m77042g(getContext(), 12) ? 1 : 2;
    }

    /* JADX INFO: renamed from: d */
    private void m78560d(Canvas canvas) {
        int height = getHeight() / 2;
        int width = getWidth() / 2;
        int iM78562i = m78562i(this.f85050w);
        float f3 = width;
        float f4 = iM78562i;
        float fCos = (((float) Math.cos(this.f85048u)) * f4) + f3;
        float f5 = height;
        float fSin = (f4 * ((float) Math.sin(this.f85048u))) + f5;
        this.f85042o.setStrokeWidth(0.0f);
        canvas.drawCircle(fCos, fSin, this.f85040m, this.f85042o);
        double dSin = Math.sin(this.f85048u);
        double dCos = Math.cos(this.f85048u);
        double d3 = iM78562i - this.f85040m;
        this.f85042o.setStrokeWidth(this.f85044q);
        canvas.drawLine(f3, f5, width + ((int) (dCos * d3)), height + ((int) (d3 * dSin)), this.f85042o);
        canvas.drawCircle(f3, f5, this.f85041n, this.f85042o);
    }

    /* JADX INFO: renamed from: g */
    private int m78561g(float f3, float f4) {
        int degrees = (int) Math.toDegrees(Math.atan2(f4 - (getHeight() / 2), f3 - (getWidth() / 2)));
        int i3 = degrees + 90;
        return i3 < 0 ? degrees + 450 : i3;
    }

    /* JADX INFO: renamed from: i */
    private int m78562i(int i3) {
        return i3 == 2 ? Math.round(this.f85049v * 0.66f) : this.f85049v;
    }

    /* JADX INFO: renamed from: k */
    private Pair m78563k(float f3) {
        float fM78570h = m78570h();
        if (Math.abs(fM78570h - f3) > 180.0f) {
            if (fM78570h > 180.0f && f3 < 180.0f) {
                f3 += 360.0f;
            }
            if (fM78570h < 180.0f && f3 > 180.0f) {
                fM78570h += 360.0f;
            }
        }
        return new Pair(Float.valueOf(fM78570h), Float.valueOf(f3));
    }

    /* JADX INFO: renamed from: l */
    private boolean m78564l(float f3, float f4, boolean z2, boolean z3, boolean z4) {
        float fM78561g = m78561g(f3, f4);
        boolean z5 = false;
        boolean z6 = m78570h() != fM78561g;
        if (z3 && z6) {
            return true;
        }
        if (!z6 && !z2) {
            return false;
        }
        if (z4 && this.f85033f) {
            z5 = true;
        }
        m78576r(fM78561g, z5);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public /* synthetic */ void m78565m(ValueAnimator valueAnimator) {
        m78566s(((Float) valueAnimator.getAnimatedValue()).floatValue(), true);
    }

    /* JADX INFO: renamed from: s */
    private void m78566s(float f3, boolean z2) {
        float f4 = f3 % 360.0f;
        this.f85045r = f4;
        this.f85048u = Math.toRadians(f4 - 90.0f);
        int height = getHeight() / 2;
        int width = getWidth() / 2;
        float fM78562i = m78562i(this.f85050w);
        float fCos = width + (((float) Math.cos(this.f85048u)) * fM78562i);
        float fSin = height + (fM78562i * ((float) Math.sin(this.f85048u)));
        RectF rectF = this.f85043p;
        int i3 = this.f85040m;
        rectF.set(fCos - i3, fSin - i3, fCos + i3, fSin + i3);
        Iterator it = this.f85039l.iterator();
        while (it.hasNext()) {
            ((OnRotateListener) it.next()).mo78555e(f4, z2);
        }
        invalidate();
    }

    /* JADX INFO: renamed from: b */
    public void m78567b(OnRotateListener onRotateListener) {
        this.f85039l.add(onRotateListener);
    }

    /* JADX INFO: renamed from: e */
    int m78568e() {
        return this.f85050w;
    }

    /* JADX INFO: renamed from: f */
    public RectF m78569f() {
        return this.f85043p;
    }

    /* JADX INFO: renamed from: h */
    public float m78570h() {
        return this.f85045r;
    }

    /* JADX INFO: renamed from: j */
    public int m78571j() {
        return this.f85040m;
    }

    /* JADX INFO: renamed from: n */
    public void m78572n(boolean z2) {
        this.f85033f = z2;
    }

    /* JADX INFO: renamed from: o */
    public void m78573o(int i3) {
        this.f85049v = i3;
        invalidate();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        m78560d(canvas);
    }

    @Override // android.view.View
    protected void onLayout(boolean z2, int i3, int i4, int i5, int i6) {
        super.onLayout(z2, i3, i4, i5, i6);
        if (this.f85032d.isRunning()) {
            return;
        }
        m78575q(m78570h());
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z2;
        boolean z3;
        boolean z4;
        OnActionUpListener onActionUpListener;
        int actionMasked = motionEvent.getActionMasked();
        float x2 = motionEvent.getX();
        float y2 = motionEvent.getY();
        if (actionMasked != 0) {
            if (actionMasked == 1 || actionMasked == 2) {
                int i3 = (int) (x2 - this.f85034g);
                int i4 = (int) (y2 - this.f85035h);
                this.f85036i = (i3 * i3) + (i4 * i4) > this.f85037j;
                boolean z5 = this.f85046s;
                z2 = actionMasked == 1;
                if (this.f85038k) {
                    m78559c(x2, y2);
                }
                z3 = z5;
            } else {
                z2 = false;
                z3 = false;
            }
            z4 = false;
        } else {
            this.f85034g = x2;
            this.f85035h = y2;
            this.f85036i = true;
            this.f85046s = false;
            z2 = false;
            z3 = false;
            z4 = true;
        }
        boolean zM78564l = m78564l(x2, y2, z3, z4, z2) | this.f85046s;
        this.f85046s = zM78564l;
        if (zM78564l && z2 && (onActionUpListener = this.f85047t) != null) {
            onActionUpListener.mo78579b(m78561g(x2, y2), this.f85036i);
        }
        return true;
    }

    /* JADX INFO: renamed from: p */
    void m78574p(int i3) {
        this.f85050w = i3;
        invalidate();
    }

    /* JADX INFO: renamed from: q */
    public void m78575q(float f3) {
        m78576r(f3, false);
    }

    /* JADX INFO: renamed from: r */
    public void m78576r(float f3, boolean z2) {
        ValueAnimator valueAnimator = this.f85032d;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (!z2) {
            m78566s(f3, false);
            return;
        }
        Pair pairM78563k = m78563k(f3);
        this.f85032d.setFloatValues(((Float) pairM78563k.first).floatValue(), ((Float) pairM78563k.second).floatValue());
        this.f85032d.setDuration(this.f85030b);
        this.f85032d.setInterpolator(this.f85031c);
        this.f85032d.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.timepicker.b
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                this.f85132a.m78565m(valueAnimator2);
            }
        });
        this.f85032d.addListener(new AnimatorListenerAdapter() { // from class: com.google.android.material.timepicker.ClockHandView.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                animator.end();
            }
        });
        this.f85032d.start();
    }

    /* JADX INFO: renamed from: t */
    void m78577t(boolean z2) {
        if (this.f85038k && !z2) {
            this.f85050w = 1;
        }
        this.f85038k = z2;
        invalidate();
    }

    /* JADX INFO: renamed from: u */
    public void m78578u(OnActionUpListener onActionUpListener) {
        this.f85047t = onActionUpListener;
    }
}
