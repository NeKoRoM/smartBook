package com.google.android.material.timepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.google.android.material.R;
import com.google.android.material.resources.MaterialResources;
import java.util.Arrays;

/* JADX INFO: loaded from: classes12.dex */
class ClockFaceView extends RadialViewGroup implements ClockHandView.OnRotateListener {

    /* JADX INFO: renamed from: f */
    private final ClockHandView f85013f;

    /* JADX INFO: renamed from: g */
    private final Rect f85014g;

    /* JADX INFO: renamed from: h */
    private final RectF f85015h;

    /* JADX INFO: renamed from: i */
    private final Rect f85016i;

    /* JADX INFO: renamed from: j */
    private final SparseArray f85017j;

    /* JADX INFO: renamed from: k */
    private final AccessibilityDelegateCompat f85018k;

    /* JADX INFO: renamed from: l */
    private final int[] f85019l;

    /* JADX INFO: renamed from: m */
    private final float[] f85020m;

    /* JADX INFO: renamed from: n */
    private final int f85021n;

    /* JADX INFO: renamed from: o */
    private final int f85022o;

    /* JADX INFO: renamed from: p */
    private final int f85023p;

    /* JADX INFO: renamed from: q */
    private final int f85024q;

    /* JADX INFO: renamed from: r */
    private String[] f85025r;

    /* JADX INFO: renamed from: s */
    private float f85026s;

    /* JADX INFO: renamed from: t */
    private final ColorStateList f85027t;

    public ClockFaceView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.f81187P);
    }

    public ClockFaceView(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        this.f85014g = new Rect();
        this.f85015h = new RectF();
        this.f85016i = new Rect();
        this.f85017j = new SparseArray();
        this.f85020m = new float[]{0.0f, 0.9f, 1.0f};
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.f81723K1, i3, R.style.f81582U);
        Resources resources = getResources();
        ColorStateList colorStateListM77339a = MaterialResources.m77339a(context, typedArrayObtainStyledAttributes, R.styleable.f81745M1);
        this.f85027t = colorStateListM77339a;
        LayoutInflater.from(context).inflate(R.layout.f81492o, (ViewGroup) this, true);
        ClockHandView clockHandView = (ClockHandView) findViewById(R.id.f81447n);
        this.f85013f = clockHandView;
        this.f85021n = resources.getDimensionPixelSize(R.dimen.f81333Q);
        int colorForState = colorStateListM77339a.getColorForState(new int[]{android.R.attr.state_selected}, colorStateListM77339a.getDefaultColor());
        this.f85019l = new int[]{colorForState, colorForState, colorStateListM77339a.getDefaultColor()};
        clockHandView.m78567b(this);
        int defaultColor = AppCompatResources.m874a(context, R.color.f81272W).getDefaultColor();
        ColorStateList colorStateListM77339a2 = MaterialResources.m77339a(context, typedArrayObtainStyledAttributes, R.styleable.f81734L1);
        setBackgroundColor(colorStateListM77339a2 != null ? colorStateListM77339a2.getDefaultColor() : defaultColor);
        getViewTreeObserver().addOnPreDrawListener(new ViewTreeObserver.OnPreDrawListener() { // from class: com.google.android.material.timepicker.ClockFaceView.1
            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public boolean onPreDraw() {
                if (!ClockFaceView.this.isShown()) {
                    return true;
                }
                ClockFaceView.this.getViewTreeObserver().removeOnPreDrawListener(this);
                ClockFaceView.this.mo78556r(((ClockFaceView.this.getHeight() / 2) - ClockFaceView.this.f85013f.m78571j()) - ClockFaceView.this.f85021n);
                return true;
            }
        });
        setFocusable(true);
        typedArrayObtainStyledAttributes.recycle();
        this.f85018k = new AccessibilityDelegateCompat() { // from class: com.google.android.material.timepicker.ClockFaceView.2
            @Override // androidx.core.view.AccessibilityDelegateCompat
            /* JADX INFO: renamed from: g */
            public void mo20895g(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
                super.mo20895g(view, accessibilityNodeInfoCompat);
                int iIntValue = ((Integer) view.getTag(R.id.f81397C)).intValue();
                if (iIntValue > 0) {
                    accessibilityNodeInfoCompat.m28355Z0((View) ClockFaceView.this.f85017j.get(iIntValue - 1));
                }
                accessibilityNodeInfoCompat.m28388s0(AccessibilityNodeInfoCompat.CollectionItemInfoCompat.m28434a(0, 1, iIntValue, 1, false, view.isSelected()));
                accessibilityNodeInfoCompat.m28385q0(true);
                accessibilityNodeInfoCompat.m28358b(AccessibilityNodeInfoCompat.AccessibilityActionCompat.f36134i);
            }

            @Override // androidx.core.view.AccessibilityDelegateCompat
            /* JADX INFO: renamed from: j */
            public boolean mo27694j(View view, int i4, Bundle bundle) {
                if (i4 != 16) {
                    return super.mo27694j(view, i4, bundle);
                }
                long jUptimeMillis = SystemClock.uptimeMillis();
                view.getHitRect(ClockFaceView.this.f85014g);
                float fCenterX = ClockFaceView.this.f85014g.centerX();
                float fCenterY = ClockFaceView.this.f85014g.centerY();
                ClockFaceView.this.f85013f.onTouchEvent(MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 0, fCenterX, fCenterY, 0));
                ClockFaceView.this.f85013f.onTouchEvent(MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 1, fCenterX, fCenterY, 0));
                return true;
            }
        };
        String[] strArr = new String[12];
        Arrays.fill(strArr, "");
        m78554F(strArr, 0);
        this.f85022o = resources.getDimensionPixelSize(R.dimen.f81352e0);
        this.f85023p = resources.getDimensionPixelSize(R.dimen.f81354f0);
        this.f85024q = resources.getDimensionPixelSize(R.dimen.f81335S);
    }

    /* JADX INFO: renamed from: B */
    private RadialGradient m78543B(RectF rectF, TextView textView) {
        textView.getHitRect(this.f85014g);
        this.f85015h.set(this.f85014g);
        textView.getLineBounds(0, this.f85016i);
        RectF rectF2 = this.f85015h;
        Rect rect = this.f85016i;
        rectF2.inset(rect.left, rect.top);
        if (RectF.intersects(rectF, this.f85015h)) {
            return new RadialGradient(rectF.centerX() - this.f85015h.left, rectF.centerY() - this.f85015h.top, rectF.width() * 0.5f, this.f85019l, this.f85020m, Shader.TileMode.CLAMP);
        }
        return null;
    }

    /* JADX INFO: renamed from: C */
    private TextView m78544C(RectF rectF) {
        float f3 = Float.MAX_VALUE;
        TextView textView = null;
        for (int i3 = 0; i3 < this.f85017j.size(); i3++) {
            TextView textView2 = (TextView) this.f85017j.get(i3);
            if (textView2 != null) {
                textView2.getHitRect(this.f85014g);
                this.f85015h.set(this.f85014g);
                this.f85015h.union(rectF);
                float fWidth = this.f85015h.width() * this.f85015h.height();
                if (fWidth < f3) {
                    textView = textView2;
                    f3 = fWidth;
                }
            }
        }
        return textView;
    }

    /* JADX INFO: renamed from: D */
    private static float m78545D(float f3, float f4, float f5) {
        return Math.max(Math.max(f3, f4), f5);
    }

    /* JADX INFO: renamed from: G */
    private void m78546G(int i3) {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        int size = this.f85017j.size();
        boolean z2 = false;
        for (int i4 = 0; i4 < Math.max(this.f85025r.length, size); i4++) {
            TextView textView = (TextView) this.f85017j.get(i4);
            if (i4 >= this.f85025r.length) {
                removeView(textView);
                this.f85017j.remove(i4);
            } else {
                if (textView == null) {
                    textView = (TextView) layoutInflaterFrom.inflate(R.layout.f81491n, (ViewGroup) this, false);
                    this.f85017j.put(i4, textView);
                    addView(textView);
                }
                textView.setText(this.f85025r[i4]);
                textView.setTag(R.id.f81397C, Integer.valueOf(i4));
                int i5 = (i4 / 12) + 1;
                textView.setTag(R.id.f81449o, Integer.valueOf(i5));
                if (i5 > 1) {
                    z2 = true;
                }
                ViewCompat.m27958w0(textView, this.f85018k);
                textView.setTextColor(this.f85027t);
                if (i3 != 0) {
                    textView.setContentDescription(getResources().getString(i3, this.f85025r[i4]));
                }
            }
        }
        this.f85013f.m78577t(z2);
    }

    /* JADX INFO: renamed from: z */
    private void m78551z() {
        RectF rectFM78569f = this.f85013f.m78569f();
        TextView textViewM78544C = m78544C(rectFM78569f);
        for (int i3 = 0; i3 < this.f85017j.size(); i3++) {
            TextView textView = (TextView) this.f85017j.get(i3);
            if (textView != null) {
                textView.setSelected(textView == textViewM78544C);
                textView.getPaint().setShader(m78543B(rectFM78569f, textView));
                textView.invalidate();
            }
        }
    }

    /* JADX INFO: renamed from: A */
    int m78552A() {
        return this.f85013f.m78568e();
    }

    /* JADX INFO: renamed from: E */
    void m78553E(int i3) {
        this.f85013f.m78574p(i3);
    }

    /* JADX INFO: renamed from: F */
    public void m78554F(String[] strArr, int i3) {
        this.f85025r = strArr;
        m78546G(i3);
    }

    @Override // com.google.android.material.timepicker.ClockHandView.OnRotateListener
    /* JADX INFO: renamed from: e */
    public void mo78555e(float f3, boolean z2) {
        if (Math.abs(this.f85026s - f3) > 0.001f) {
            this.f85026s = f3;
            m78551z();
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        AccessibilityNodeInfoCompat.m28299g1(accessibilityNodeInfo).m28386r0(AccessibilityNodeInfoCompat.CollectionInfoCompat.m28433b(1, this.f85025r.length, false, 1));
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z2, int i3, int i4, int i5, int i6) {
        super.onLayout(z2, i3, i4, i5, i6);
        m78551z();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    protected void onMeasure(int i3, int i4) {
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        int iM78545D = (int) (this.f85024q / m78545D(this.f85022o / displayMetrics.heightPixels, this.f85023p / displayMetrics.widthPixels, 1.0f));
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iM78545D, 1073741824);
        setMeasuredDimension(iM78545D, iM78545D);
        super.onMeasure(iMakeMeasureSpec, iMakeMeasureSpec);
    }

    @Override // com.google.android.material.timepicker.RadialViewGroup
    /* JADX INFO: renamed from: r */
    public void mo78556r(int i3) {
        if (i3 != m78600q()) {
            super.mo78556r(i3);
            this.f85013f.m78573o(m78600q());
        }
    }

    @Override // com.google.android.material.timepicker.RadialViewGroup
    /* JADX INFO: renamed from: t */
    protected void mo78557t() {
        super.mo78557t();
        for (int i3 = 0; i3 < this.f85017j.size(); i3++) {
            ((TextView) this.f85017j.get(i3)).setVisibility(0);
        }
    }
}
