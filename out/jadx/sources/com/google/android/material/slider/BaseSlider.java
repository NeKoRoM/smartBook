package com.google.android.material.slider;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityManager;
import android.widget.SeekBar;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.math.MathUtils;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.customview.widget.ExploreByTouchHelper;
import com.google.android.material.R;
import com.google.android.material.animation.AnimationUtils;
import com.google.android.material.drawable.DrawableUtils;
import com.google.android.material.internal.DescendantOffsetUtils;
import com.google.android.material.internal.ViewOverlayImpl;
import com.google.android.material.internal.ViewUtils;
import com.google.android.material.motion.MotionUtils;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.shape.ShapeAppearanceModel;
import com.google.android.material.slider.BaseOnChangeListener;
import com.google.android.material.slider.BaseOnSliderTouchListener;
import com.google.android.material.slider.BaseSlider;
import com.google.android.material.tooltip.TooltipDrawable;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.math.BigDecimal;
import java.math.MathContext;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import okio.Segment;

/* JADX INFO: loaded from: classes3.dex */
abstract class BaseSlider<S extends BaseSlider<S, L, T>, L extends BaseOnChangeListener<S>, T extends BaseOnSliderTouchListener<S>> extends View {

    /* JADX INFO: renamed from: y0 */
    private static final String f84483y0 = "BaseSlider";

    /* JADX INFO: renamed from: A */
    private int f84485A;

    /* JADX INFO: renamed from: B */
    private int f84486B;

    /* JADX INFO: renamed from: C */
    private int f84487C;

    /* JADX INFO: renamed from: D */
    private int f84488D;

    /* JADX INFO: renamed from: E */
    private int f84489E;

    /* JADX INFO: renamed from: F */
    private int f84490F;

    /* JADX INFO: renamed from: G */
    private int f84491G;

    /* JADX INFO: renamed from: H */
    private int f84492H;

    /* JADX INFO: renamed from: I */
    private int f84493I;

    /* JADX INFO: renamed from: J */
    private int f84494J;

    /* JADX INFO: renamed from: K */
    private int f84495K;

    /* JADX INFO: renamed from: L */
    private int f84496L;

    /* JADX INFO: renamed from: M */
    private int f84497M;

    /* JADX INFO: renamed from: N */
    private int f84498N;

    /* JADX INFO: renamed from: O */
    private int f84499O;

    /* JADX INFO: renamed from: P */
    private float f84500P;

    /* JADX INFO: renamed from: Q */
    private MotionEvent f84501Q;

    /* JADX INFO: renamed from: R */
    private LabelFormatter f84502R;

    /* JADX INFO: renamed from: S */
    private boolean f84503S;

    /* JADX INFO: renamed from: T */
    private float f84504T;

    /* JADX INFO: renamed from: U */
    private float f84505U;

    /* JADX INFO: renamed from: V */
    private ArrayList f84506V;

    /* JADX INFO: renamed from: W */
    private int f84507W;

    /* JADX INFO: renamed from: a0 */
    private int f84508a0;

    /* JADX INFO: renamed from: b */
    private final Paint f84509b;

    /* JADX INFO: renamed from: b0 */
    private float f84510b0;

    /* JADX INFO: renamed from: c */
    private final Paint f84511c;

    /* JADX INFO: renamed from: c0 */
    private float[] f84512c0;

    /* JADX INFO: renamed from: d */
    private final Paint f84513d;

    /* JADX INFO: renamed from: d0 */
    private boolean f84514d0;

    /* JADX INFO: renamed from: e0 */
    private int f84515e0;

    /* JADX INFO: renamed from: f */
    private final Paint f84516f;

    /* JADX INFO: renamed from: f0 */
    private int f84517f0;

    /* JADX INFO: renamed from: g */
    private final Paint f84518g;

    /* JADX INFO: renamed from: g0 */
    private int f84519g0;

    /* JADX INFO: renamed from: h */
    private final Paint f84520h;

    /* JADX INFO: renamed from: h0 */
    private boolean f84521h0;

    /* JADX INFO: renamed from: i */
    private final Paint f84522i;

    /* JADX INFO: renamed from: i0 */
    private boolean f84523i0;

    /* JADX INFO: renamed from: j */
    private final AccessibilityHelper f84524j;

    /* JADX INFO: renamed from: j0 */
    private boolean f84525j0;

    /* JADX INFO: renamed from: k */
    private final AccessibilityManager f84526k;

    /* JADX INFO: renamed from: k0 */
    private ColorStateList f84527k0;

    /* JADX INFO: renamed from: l */
    private AccessibilityEventSender f84528l;

    /* JADX INFO: renamed from: l0 */
    private ColorStateList f84529l0;

    /* JADX INFO: renamed from: m */
    private int f84530m;

    /* JADX INFO: renamed from: m0 */
    private ColorStateList f84531m0;

    /* JADX INFO: renamed from: n */
    private final List f84532n;

    /* JADX INFO: renamed from: n0 */
    private ColorStateList f84533n0;

    /* JADX INFO: renamed from: o */
    private final List f84534o;

    /* JADX INFO: renamed from: o0 */
    private ColorStateList f84535o0;

    /* JADX INFO: renamed from: p */
    private final List f84536p;

    /* JADX INFO: renamed from: p0 */
    private final Path f84537p0;

    /* JADX INFO: renamed from: q */
    private boolean f84538q;

    /* JADX INFO: renamed from: q0 */
    private final RectF f84539q0;

    /* JADX INFO: renamed from: r */
    private ValueAnimator f84540r;

    /* JADX INFO: renamed from: r0 */
    private final RectF f84541r0;

    /* JADX INFO: renamed from: s */
    private ValueAnimator f84542s;

    /* JADX INFO: renamed from: s0 */
    private final MaterialShapeDrawable f84543s0;

    /* JADX INFO: renamed from: t */
    private final int f84544t;

    /* JADX INFO: renamed from: t0 */
    private Drawable f84545t0;

    /* JADX INFO: renamed from: u */
    private int f84546u;

    /* JADX INFO: renamed from: u0 */
    private List f84547u0;

    /* JADX INFO: renamed from: v */
    private int f84548v;

    /* JADX INFO: renamed from: v0 */
    private float f84549v0;

    /* JADX INFO: renamed from: w */
    private int f84550w;

    /* JADX INFO: renamed from: w0 */
    private int f84551w0;

    /* JADX INFO: renamed from: x */
    private int f84552x;

    /* JADX INFO: renamed from: x0 */
    private final ViewTreeObserver.OnScrollChangedListener f84553x0;

    /* JADX INFO: renamed from: y */
    private int f84554y;

    /* JADX INFO: renamed from: z */
    private int f84555z;

    /* JADX INFO: renamed from: z0 */
    static final int f84484z0 = R.style.f81580S;

    /* JADX INFO: renamed from: A0 */
    private static final int f84479A0 = R.attr.f81196Y;

    /* JADX INFO: renamed from: B0 */
    private static final int f84480B0 = R.attr.f81201b0;

    /* JADX INFO: renamed from: C0 */
    private static final int f84481C0 = R.attr.f81209f0;

    /* JADX INFO: renamed from: D0 */
    private static final int f84482D0 = R.attr.f81205d0;

    /* JADX INFO: renamed from: com.google.android.material.slider.BaseSlider$3 */
    /* JADX INFO: loaded from: classes7.dex */
    static /* synthetic */ class C108043 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f84558a;

        static {
            int[] iArr = new int[FullCornerDirection.values().length];
            f84558a = iArr;
            try {
                iArr[FullCornerDirection.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f84558a[FullCornerDirection.LEFT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f84558a[FullCornerDirection.RIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f84558a[FullCornerDirection.BOTH.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    private class AccessibilityEventSender implements Runnable {

        /* JADX INFO: renamed from: b */
        int f84559b;

        private AccessibilityEventSender() {
            this.f84559b = -1;
        }

        /* JADX INFO: renamed from: a */
        void m77933a(int i3) {
            this.f84559b = i3;
        }

        @Override // java.lang.Runnable
        public void run() {
            BaseSlider.this.f84524j.m28864X(this.f84559b, 4);
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    private static class AccessibilityHelper extends ExploreByTouchHelper {

        /* JADX INFO: renamed from: q */
        private final BaseSlider f84561q;

        /* JADX INFO: renamed from: r */
        final Rect f84562r;

        /* JADX INFO: renamed from: Z */
        private String m77934Z(int i3) {
            if (i3 == this.f84561q.getValues().size() - 1) {
                return this.f84561q.getContext().getString(R.string.f81550o);
            }
            return i3 == 0 ? this.f84561q.getContext().getString(R.string.f81551p) : "";
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        /* JADX INFO: renamed from: B */
        protected int mo28849B(float f3, float f4) {
            for (int i3 = 0; i3 < this.f84561q.getValues().size(); i3++) {
                this.f84561q.m77932o0(i3, this.f84562r);
                if (this.f84562r.contains((int) f3, (int) f4)) {
                    return i3;
                }
            }
            return -1;
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        /* JADX INFO: renamed from: C */
        protected void mo28850C(List list) {
            for (int i3 = 0; i3 < this.f84561q.getValues().size(); i3++) {
                list.add(Integer.valueOf(i3));
            }
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        /* JADX INFO: renamed from: M */
        protected boolean mo28856M(int i3, int i4, Bundle bundle) {
            if (!this.f84561q.isEnabled()) {
                return false;
            }
            if (i4 != 4096 && i4 != 8192) {
                if (i4 == 16908349 && bundle != null && bundle.containsKey("android.view.accessibility.action.ARGUMENT_PROGRESS_VALUE")) {
                    if (this.f84561q.m77903m0(i3, bundle.getFloat("android.view.accessibility.action.ARGUMENT_PROGRESS_VALUE"))) {
                        this.f84561q.m77908p0();
                        this.f84561q.postInvalidate();
                        m28852F(i3);
                        return true;
                    }
                }
                return false;
            }
            float fM77898k = this.f84561q.m77898k(20);
            if (i4 == 8192) {
                fM77898k = -fM77898k;
            }
            if (this.f84561q.m77930P()) {
                fM77898k = -fM77898k;
            }
            if (!this.f84561q.m77903m0(i3, MathUtils.m27401a(this.f84561q.getValues().get(i3).floatValue() + fM77898k, this.f84561q.getValueFrom(), this.f84561q.getValueTo()))) {
                return false;
            }
            this.f84561q.m77908p0();
            this.f84561q.postInvalidate();
            m28852F(i3);
            return true;
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        /* JADX INFO: renamed from: Q */
        protected void mo28860Q(int i3, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            accessibilityNodeInfoCompat.m28358b(AccessibilityNodeInfoCompat.AccessibilityActionCompat.f36119L);
            List<Float> values = this.f84561q.getValues();
            float fFloatValue = values.get(i3).floatValue();
            float valueFrom = this.f84561q.getValueFrom();
            float valueTo = this.f84561q.getValueTo();
            if (this.f84561q.isEnabled()) {
                if (fFloatValue > valueFrom) {
                    accessibilityNodeInfoCompat.m28356a(Segment.SIZE);
                }
                if (fFloatValue < valueTo) {
                    accessibilityNodeInfoCompat.m28356a(4096);
                }
            }
            accessibilityNodeInfoCompat.m28333O0(AccessibilityNodeInfoCompat.RangeInfoCompat.m28435a(1, valueFrom, valueTo, fFloatValue));
            accessibilityNodeInfoCompat.m28383p0(SeekBar.class.getName());
            StringBuilder sb = new StringBuilder();
            if (this.f84561q.getContentDescription() != null) {
                sb.append(this.f84561q.getContentDescription());
                sb.append(StringUtils.COMMA);
            }
            String strM77927z = this.f84561q.m77927z(fFloatValue);
            String string = this.f84561q.getContext().getString(R.string.f81552q);
            if (values.size() > 1) {
                string = m77934Z(i3);
            }
            sb.append(String.format(Locale.US, "%s, %s", string, strM77927z));
            accessibilityNodeInfoCompat.m28390t0(sb.toString());
            this.f84561q.m77932o0(i3, this.f84562r);
            accessibilityNodeInfoCompat.m28374k0(this.f84562r);
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    private enum FullCornerDirection {
        BOTH,
        LEFT,
        RIGHT,
        NONE
    }

    /* JADX INFO: loaded from: classes14.dex */
    static class SliderState extends View.BaseSavedState {
        public static final Parcelable.Creator<SliderState> CREATOR = new Parcelable.Creator<SliderState>() { // from class: com.google.android.material.slider.BaseSlider.SliderState.1
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public SliderState createFromParcel(Parcel parcel) {
                return new SliderState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public SliderState[] newArray(int i3) {
                return new SliderState[i3];
            }
        };

        /* JADX INFO: renamed from: b */
        float f84568b;

        /* JADX INFO: renamed from: c */
        float f84569c;

        /* JADX INFO: renamed from: d */
        ArrayList f84570d;

        /* JADX INFO: renamed from: f */
        float f84571f;

        /* JADX INFO: renamed from: g */
        boolean f84572g;

        private SliderState(Parcel parcel) {
            super(parcel);
            this.f84568b = parcel.readFloat();
            this.f84569c = parcel.readFloat();
            ArrayList arrayList = new ArrayList();
            this.f84570d = arrayList;
            parcel.readList(arrayList, Float.class.getClassLoader());
            this.f84571f = parcel.readFloat();
            this.f84572g = parcel.createBooleanArray()[0];
        }

        SliderState(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i3) {
            super.writeToParcel(parcel, i3);
            parcel.writeFloat(this.f84568b);
            parcel.writeFloat(this.f84569c);
            parcel.writeList(this.f84570d);
            parcel.writeFloat(this.f84571f);
            parcel.writeBooleanArray(new boolean[]{this.f84572g});
        }
    }

    /* JADX INFO: renamed from: A */
    private float[] m77852A() {
        float fFloatValue = ((Float) this.f84506V.get(0)).floatValue();
        ArrayList arrayList = this.f84506V;
        float fFloatValue2 = ((Float) arrayList.get(arrayList.size() - 1)).floatValue();
        if (this.f84506V.size() == 1) {
            fFloatValue = this.f84504T;
        }
        float fM77878Z = m77878Z(fFloatValue);
        float fM77878Z2 = m77878Z(fFloatValue2);
        return m77930P() ? new float[]{fM77878Z2, fM77878Z} : new float[]{fM77878Z, fM77878Z2};
    }

    /* JADX INFO: renamed from: A0 */
    private boolean m77853A0(float f3) {
        return m77867N(new BigDecimal(Float.toString(f3)).subtract(new BigDecimal(Float.toString(this.f84504T)), MathContext.DECIMAL64).doubleValue());
    }

    /* JADX INFO: renamed from: B */
    private static float m77854B(ValueAnimator valueAnimator, float f3) {
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            return f3;
        }
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        valueAnimator.cancel();
        return fFloatValue;
    }

    /* JADX INFO: renamed from: B0 */
    private float m77855B0(float f3) {
        return (m77878Z(f3) * this.f84519g0) + this.f84490F;
    }

    /* JADX INFO: renamed from: C */
    private float m77856C(int i3, float f3) {
        float minSeparation = getMinSeparation();
        if (this.f84551w0 == 0) {
            minSeparation = m77907p(minSeparation);
        }
        if (m77930P()) {
            minSeparation = -minSeparation;
        }
        int i4 = i3 + 1;
        int i5 = i3 - 1;
        return MathUtils.m27401a(f3, i5 < 0 ? this.f84504T : ((Float) this.f84506V.get(i5)).floatValue() + minSeparation, i4 >= this.f84506V.size() ? this.f84505U : ((Float) this.f84506V.get(i4)).floatValue() - minSeparation);
    }

    /* JADX INFO: renamed from: C0 */
    private void m77857C0() {
        float f3 = this.f84510b0;
        if (f3 == 0.0f) {
            return;
        }
        if (((int) f3) != f3) {
            Log.w(f84483y0, String.format("Floating point value used for %s(%s). Using floats can have rounding errors which may result in incorrect values. Instead, consider using integers with a custom LabelFormatter to display the value correctly.", "stepSize", Float.valueOf(f3)));
        }
        float f4 = this.f84504T;
        if (((int) f4) != f4) {
            Log.w(f84483y0, String.format("Floating point value used for %s(%s). Using floats can have rounding errors which may result in incorrect values. Instead, consider using integers with a custom LabelFormatter to display the value correctly.", "valueFrom", Float.valueOf(f4)));
        }
        float f5 = this.f84505U;
        if (((int) f5) != f5) {
            Log.w(f84483y0, String.format("Floating point value used for %s(%s). Using floats can have rounding errors which may result in incorrect values. Instead, consider using integers with a custom LabelFormatter to display the value correctly.", "valueTo", Float.valueOf(f5)));
        }
    }

    /* JADX INFO: renamed from: D */
    private int m77858D(ColorStateList colorStateList) {
        return colorStateList.getColorForState(getDrawableState(), colorStateList.getDefaultColor());
    }

    /* JADX INFO: renamed from: E */
    private float[] m77859E(float f3, float f4) {
        return new float[]{f3, f3, f4, f4, f4, f4, f3, f3};
    }

    /* JADX INFO: renamed from: F */
    private float m77860F() {
        double dM77901l0 = m77901l0(this.f84549v0);
        if (m77930P()) {
            dM77901l0 = 1.0d - dM77901l0;
        }
        float f3 = this.f84505U;
        float f4 = this.f84504T;
        return (float) ((dM77901l0 * ((double) (f3 - f4))) + ((double) f4));
    }

    /* JADX INFO: renamed from: G */
    private float m77861G() {
        float f3 = this.f84549v0;
        if (m77930P()) {
            f3 = 1.0f - f3;
        }
        float f4 = this.f84505U;
        float f5 = this.f84504T;
        return (f3 * (f4 - f5)) + f5;
    }

    /* JADX INFO: renamed from: H */
    private boolean m77862H() {
        return this.f84494J > 0;
    }

    /* JADX INFO: renamed from: J */
    private Drawable m77863J(Drawable drawable) {
        Drawable drawableNewDrawable = drawable.mutate().getConstantState().newDrawable();
        m77890g(drawableNewDrawable);
        return drawableNewDrawable;
    }

    /* JADX INFO: renamed from: K */
    private void m77864K() {
        this.f84509b.setStrokeWidth(this.f84489E);
        this.f84511c.setStrokeWidth(this.f84489E);
    }

    /* JADX INFO: renamed from: L */
    private boolean m77865L() {
        for (ViewParent parent = getParent(); parent instanceof ViewGroup; parent = parent.getParent()) {
            ViewGroup viewGroup = (ViewGroup) parent;
            if ((viewGroup.canScrollVertically(1) || viewGroup.canScrollVertically(-1)) && viewGroup.shouldDelayChildPressedState()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: M */
    private static boolean m77866M(MotionEvent motionEvent) {
        return motionEvent.getToolType(0) == 3;
    }

    /* JADX INFO: renamed from: N */
    private boolean m77867N(double d3) {
        double dDoubleValue = new BigDecimal(Double.toString(d3)).divide(new BigDecimal(Float.toString(this.f84510b0)), MathContext.DECIMAL64).doubleValue();
        return Math.abs(((double) Math.round(dDoubleValue)) - dDoubleValue) < 1.0E-4d;
    }

    /* JADX INFO: renamed from: O */
    private boolean m77868O(MotionEvent motionEvent) {
        return !m77866M(motionEvent) && m77865L();
    }

    /* JADX INFO: renamed from: Q */
    private boolean m77869Q() {
        Rect rect = new Rect();
        ViewUtils.m77044i(this).getHitRect(rect);
        return getLocalVisibleRect(rect);
    }

    /* JADX INFO: renamed from: R */
    private void m77870R() {
        if (this.f84510b0 <= 0.0f) {
            return;
        }
        m77918u0();
        int iMin = Math.min((int) (((this.f84505U - this.f84504T) / this.f84510b0) + 1.0f), (this.f84519g0 / this.f84555z) + 1);
        float[] fArr = this.f84512c0;
        if (fArr == null || fArr.length != iMin * 2) {
            this.f84512c0 = new float[iMin * 2];
        }
        float f3 = this.f84519g0 / (iMin - 1);
        for (int i3 = 0; i3 < iMin * 2; i3 += 2) {
            float[] fArr2 = this.f84512c0;
            fArr2[i3] = this.f84490F + ((i3 / 2.0f) * f3);
            fArr2[i3 + 1] = m77900l();
        }
    }

    /* JADX INFO: renamed from: S */
    private void m77871S(Canvas canvas, int i3, int i4) {
        if (m77897j0()) {
            int iM77878Z = (int) (this.f84490F + (m77878Z(((Float) this.f84506V.get(this.f84508a0)).floatValue()) * i3));
            if (Build.VERSION.SDK_INT < 28) {
                int i5 = this.f84493I;
                canvas.clipRect(iM77878Z - i5, i4 - i5, iM77878Z + i5, i5 + i4, Region.Op.UNION);
            }
            canvas.drawCircle(iM77878Z, i4, this.f84493I, this.f84516f);
        }
    }

    /* JADX INFO: renamed from: T */
    private void m77872T(Canvas canvas, int i3) {
        if (this.f84497M <= 0) {
            return;
        }
        if (this.f84506V.size() >= 1) {
            ArrayList arrayList = this.f84506V;
            float fFloatValue = ((Float) arrayList.get(arrayList.size() - 1)).floatValue();
            float f3 = this.f84505U;
            if (fFloatValue < f3) {
                canvas.drawPoint(m77855B0(f3), i3, this.f84522i);
            }
        }
        if (this.f84506V.size() > 1) {
            float fFloatValue2 = ((Float) this.f84506V.get(0)).floatValue();
            float f4 = this.f84504T;
            if (fFloatValue2 > f4) {
                canvas.drawPoint(m77855B0(f4), i3, this.f84522i);
            }
        }
    }

    /* JADX INFO: renamed from: U */
    private void m77873U(Canvas canvas) {
        if (!this.f84514d0 || this.f84510b0 <= 0.0f) {
            return;
        }
        float[] fArrM77852A = m77852A();
        int iCeil = (int) Math.ceil(fArrM77852A[0] * ((this.f84512c0.length / 2.0f) - 1.0f));
        int iFloor = (int) Math.floor(fArrM77852A[1] * ((this.f84512c0.length / 2.0f) - 1.0f));
        if (iCeil > 0) {
            canvas.drawPoints(this.f84512c0, 0, iCeil * 2, this.f84518g);
        }
        if (iCeil <= iFloor) {
            canvas.drawPoints(this.f84512c0, iCeil * 2, ((iFloor - iCeil) + 1) * 2, this.f84520h);
        }
        int i3 = (iFloor + 1) * 2;
        float[] fArr = this.f84512c0;
        if (i3 < fArr.length) {
            canvas.drawPoints(fArr, i3, fArr.length - i3, this.f84518g);
        }
    }

    /* JADX INFO: renamed from: V */
    private boolean m77874V() {
        int iMax = this.f84546u + Math.max(Math.max(Math.max((this.f84491G / 2) - this.f84548v, 0), Math.max((this.f84489E - this.f84550w) / 2, 0)), Math.max(Math.max(this.f84515e0 - this.f84552x, 0), Math.max(this.f84517f0 - this.f84554y, 0)));
        if (this.f84490F == iMax) {
            return false;
        }
        this.f84490F = iMax;
        if (!ViewCompat.m27910Z(this)) {
            return true;
        }
        m77914s0(getWidth());
        return true;
    }

    /* JADX INFO: renamed from: W */
    private boolean m77875W() {
        int iMax = Math.max(this.f84486B, Math.max(this.f84489E + getPaddingTop() + getPaddingBottom(), this.f84492H + getPaddingTop() + getPaddingBottom()));
        if (iMax == this.f84487C) {
            return false;
        }
        this.f84487C = iMax;
        return true;
    }

    /* JADX INFO: renamed from: X */
    private boolean m77876X(int i3) {
        int i4 = this.f84508a0;
        int iM27403c = (int) MathUtils.m27403c(((long) i4) + ((long) i3), 0L, this.f84506V.size() - 1);
        this.f84508a0 = iM27403c;
        if (iM27403c == i4) {
            return false;
        }
        if (this.f84507W != -1) {
            this.f84507W = iM27403c;
        }
        m77908p0();
        postInvalidate();
        return true;
    }

    /* JADX INFO: renamed from: Y */
    private boolean m77877Y(int i3) {
        if (m77930P()) {
            i3 = i3 == Integer.MIN_VALUE ? Integer.MAX_VALUE : -i3;
        }
        return m77876X(i3);
    }

    /* JADX INFO: renamed from: Z */
    private float m77878Z(float f3) {
        float f4 = this.f84504T;
        float f5 = (f3 - f4) / (this.f84505U - f4);
        return m77930P() ? 1.0f - f5 : f5;
    }

    /* JADX INFO: renamed from: a0 */
    private Boolean m77880a0(int i3, KeyEvent keyEvent) {
        if (i3 == 61) {
            if (keyEvent.hasNoModifiers()) {
                return Boolean.valueOf(m77876X(1));
            }
            return keyEvent.isShiftPressed() ? Boolean.valueOf(m77876X(-1)) : Boolean.FALSE;
        }
        if (i3 != 66) {
            if (i3 != 81) {
                if (i3 == 69) {
                    m77876X(-1);
                    return Boolean.TRUE;
                }
                if (i3 != 70) {
                    switch (i3) {
                        case 21:
                            m77877Y(-1);
                            return Boolean.TRUE;
                        case 22:
                            m77877Y(1);
                            return Boolean.TRUE;
                        case 23:
                            break;
                        default:
                            return null;
                    }
                }
            }
            m77876X(1);
            return Boolean.TRUE;
        }
        this.f84507W = this.f84508a0;
        postInvalidate();
        return Boolean.TRUE;
    }

    /* JADX INFO: renamed from: b0 */
    private void m77882b0() {
        Iterator it = this.f84536p.iterator();
        while (it.hasNext()) {
            ((BaseOnSliderTouchListener) it.next()).m77850a(this);
        }
    }

    /* JADX INFO: renamed from: c0 */
    private void m77884c0() {
        Iterator it = this.f84536p.iterator();
        while (it.hasNext()) {
            ((BaseOnSliderTouchListener) it.next()).m77851b(this);
        }
    }

    /* JADX INFO: renamed from: e0 */
    private void m77887e0(TooltipDrawable tooltipDrawable, float f3) {
        int iM77878Z = (this.f84490F + ((int) (m77878Z(f3) * this.f84519g0))) - (tooltipDrawable.getIntrinsicWidth() / 2);
        int iM77900l = m77900l() - (this.f84499O + (this.f84492H / 2));
        tooltipDrawable.setBounds(iM77878Z, iM77900l - tooltipDrawable.getIntrinsicHeight(), tooltipDrawable.getIntrinsicWidth() + iM77878Z, iM77900l);
        Rect rect = new Rect(tooltipDrawable.getBounds());
        DescendantOffsetUtils.m76880c(ViewUtils.m77044i(this), this, rect);
        tooltipDrawable.setBounds(rect);
    }

    /* JADX INFO: renamed from: f0 */
    private void m77889f0(int i3) {
        AccessibilityEventSender accessibilityEventSender = this.f84528l;
        if (accessibilityEventSender == null) {
            this.f84528l = new AccessibilityEventSender();
        } else {
            removeCallbacks(accessibilityEventSender);
        }
        this.f84528l.m77933a(i3);
        postDelayed(this.f84528l, 200L);
    }

    /* JADX INFO: renamed from: g */
    private void m77890g(Drawable drawable) {
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        if (intrinsicWidth == -1 && intrinsicHeight == -1) {
            drawable.setBounds(0, 0, this.f84491G, this.f84492H);
        } else {
            float fMax = Math.max(this.f84491G, this.f84492H) / Math.max(intrinsicWidth, intrinsicHeight);
            drawable.setBounds(0, 0, (int) (intrinsicWidth * fMax), (int) (intrinsicHeight * fMax));
        }
    }

    /* JADX INFO: renamed from: g0 */
    private void m77891g0(TooltipDrawable tooltipDrawable, float f3) {
        tooltipDrawable.m78677C0(m77927z(f3));
        m77887e0(tooltipDrawable, f3);
        ViewUtils.m77045j(this).mo77030b(tooltipDrawable);
    }

    /* JADX INFO: renamed from: h */
    private void m77892h(TooltipDrawable tooltipDrawable) {
        tooltipDrawable.m78675A0(ViewUtils.m77044i(this));
    }

    /* JADX INFO: renamed from: h0 */
    private void m77893h0(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            throw new IllegalArgumentException("At least one value must be set");
        }
        Collections.sort(arrayList);
        if (this.f84506V.size() == arrayList.size() && this.f84506V.equals(arrayList)) {
            return;
        }
        this.f84506V = arrayList;
        this.f84525j0 = true;
        this.f84508a0 = 0;
        m77908p0();
        m77904n();
        m77911r();
        postInvalidate();
    }

    /* JADX INFO: renamed from: i */
    private Float m77894i(int i3) {
        float fM77898k = this.f84523i0 ? m77898k(20) : m77896j();
        if (i3 == 21) {
            if (!m77930P()) {
                fM77898k = -fM77898k;
            }
            return Float.valueOf(fM77898k);
        }
        if (i3 == 22) {
            if (m77930P()) {
                fM77898k = -fM77898k;
            }
            return Float.valueOf(fM77898k);
        }
        if (i3 == 69) {
            return Float.valueOf(-fM77898k);
        }
        if (i3 == 70 || i3 == 81) {
            return Float.valueOf(fM77898k);
        }
        return null;
    }

    /* JADX INFO: renamed from: i0 */
    private boolean m77895i0() {
        return this.f84488D == 3;
    }

    /* JADX INFO: renamed from: j */
    private float m77896j() {
        float f3 = this.f84510b0;
        if (f3 == 0.0f) {
            return 1.0f;
        }
        return f3;
    }

    /* JADX INFO: renamed from: j0 */
    private boolean m77897j0() {
        return this.f84521h0 || !(getBackground() instanceof RippleDrawable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public float m77898k(int i3) {
        float fM77896j = m77896j();
        float f3 = (this.f84505U - this.f84504T) / fM77896j;
        float f4 = i3;
        return f3 <= f4 ? fM77896j : Math.round(f3 / f4) * fM77896j;
    }

    /* JADX INFO: renamed from: k0 */
    private boolean m77899k0(float f3) {
        return m77903m0(this.f84507W, f3);
    }

    /* JADX INFO: renamed from: l */
    private int m77900l() {
        return (this.f84487C / 2) + ((this.f84488D == 1 || m77895i0()) ? ((TooltipDrawable) this.f84532n.get(0)).getIntrinsicHeight() : 0);
    }

    /* JADX INFO: renamed from: l0 */
    private double m77901l0(float f3) {
        float f4 = this.f84510b0;
        if (f4 <= 0.0f) {
            return f3;
        }
        int i3 = (int) ((this.f84505U - this.f84504T) / f4);
        return ((double) Math.round(f3 * i3)) / ((double) i3);
    }

    /* JADX INFO: renamed from: m */
    private ValueAnimator m77902m(boolean z2) {
        int iM77123f;
        TimeInterpolator timeInterpolatorM77124g;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(m77854B(z2 ? this.f84542s : this.f84540r, z2 ? 0.0f : 1.0f), z2 ? 1.0f : 0.0f);
        if (z2) {
            iM77123f = MotionUtils.m77123f(getContext(), f84479A0, 83);
            timeInterpolatorM77124g = MotionUtils.m77124g(getContext(), f84481C0, AnimationUtils.f82175e);
        } else {
            iM77123f = MotionUtils.m77123f(getContext(), f84480B0, 117);
            timeInterpolatorM77124g = MotionUtils.m77124g(getContext(), f84482D0, AnimationUtils.f82173c);
        }
        valueAnimatorOfFloat.setDuration(iM77123f);
        valueAnimatorOfFloat.setInterpolator(timeInterpolatorM77124g);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.slider.BaseSlider.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                Iterator it = BaseSlider.this.f84532n.iterator();
                while (it.hasNext()) {
                    ((TooltipDrawable) it.next()).m78676B0(fFloatValue);
                }
                ViewCompat.m27938m0(BaseSlider.this);
            }
        });
        return valueAnimatorOfFloat;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m0 */
    public boolean m77903m0(int i3, float f3) {
        this.f84508a0 = i3;
        if (Math.abs(f3 - ((Float) this.f84506V.get(i3)).floatValue()) < 1.0E-4d) {
            return false;
        }
        this.f84506V.set(i3, Float.valueOf(m77856C(i3, f3)));
        m77909q(i3);
        return true;
    }

    /* JADX INFO: renamed from: n */
    private void m77904n() {
        if (this.f84532n.size() > this.f84506V.size()) {
            List<TooltipDrawable> listSubList = this.f84532n.subList(this.f84506V.size(), this.f84532n.size());
            for (TooltipDrawable tooltipDrawable : listSubList) {
                if (ViewCompat.m27908Y(this)) {
                    m77906o(tooltipDrawable);
                }
            }
            listSubList.clear();
        }
        while (true) {
            if (this.f84532n.size() >= this.f84506V.size()) {
                break;
            }
            TooltipDrawable tooltipDrawableM78670u0 = TooltipDrawable.m78670u0(getContext(), null, 0, this.f84530m);
            this.f84532n.add(tooltipDrawableM78670u0);
            if (ViewCompat.m27908Y(this)) {
                m77892h(tooltipDrawableM78670u0);
            }
        }
        int i3 = this.f84532n.size() != 1 ? 1 : 0;
        Iterator it = this.f84532n.iterator();
        while (it.hasNext()) {
            ((TooltipDrawable) it.next()).m77574m0(i3);
        }
    }

    /* JADX INFO: renamed from: n0 */
    private boolean m77905n0() {
        return m77899k0(m77860F());
    }

    /* JADX INFO: renamed from: o */
    private void m77906o(TooltipDrawable tooltipDrawable) {
        ViewOverlayImpl viewOverlayImplM77045j = ViewUtils.m77045j(this);
        if (viewOverlayImplM77045j != null) {
            viewOverlayImplM77045j.mo77029a(tooltipDrawable);
            tooltipDrawable.m78679w0(ViewUtils.m77044i(this));
        }
    }

    /* JADX INFO: renamed from: p */
    private float m77907p(float f3) {
        if (f3 == 0.0f) {
            return 0.0f;
        }
        float f4 = (f3 - this.f84490F) / this.f84519g0;
        float f5 = this.f84504T;
        return (f4 * (f5 - this.f84505U)) + f5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p0 */
    public void m77908p0() {
        if (m77897j0() || getMeasuredWidth() <= 0) {
            return;
        }
        Drawable background = getBackground();
        if (background instanceof RippleDrawable) {
            int iM77878Z = (int) ((m77878Z(((Float) this.f84506V.get(this.f84508a0)).floatValue()) * this.f84519g0) + this.f84490F);
            int iM77900l = m77900l();
            int i3 = this.f84493I;
            DrawableCompat.m27193l(background, iM77878Z - i3, iM77900l - i3, iM77878Z + i3, iM77900l + i3);
        }
    }

    /* JADX INFO: renamed from: q */
    private void m77909q(int i3) {
        Iterator it = this.f84534o.iterator();
        while (it.hasNext()) {
            ((BaseOnChangeListener) it.next()).m77849a(this, ((Float) this.f84506V.get(i3)).floatValue(), true);
        }
        AccessibilityManager accessibilityManager = this.f84526k;
        if (accessibilityManager == null || !accessibilityManager.isEnabled()) {
            return;
        }
        m77889f0(i3);
    }

    /* JADX INFO: renamed from: q0 */
    private void m77910q0() {
        int i3 = this.f84488D;
        if (i3 == 0 || i3 == 1) {
            if (this.f84507W == -1 || !isEnabled()) {
                m77923x();
                return;
            } else {
                m77921w();
                return;
            }
        }
        if (i3 == 2) {
            m77923x();
            return;
        }
        if (i3 != 3) {
            throw new IllegalArgumentException("Unexpected labelBehavior: " + this.f84488D);
        }
        if (isEnabled() && m77869Q()) {
            m77921w();
        } else {
            m77923x();
        }
    }

    /* JADX INFO: renamed from: r */
    private void m77911r() {
        for (BaseOnChangeListener baseOnChangeListener : this.f84534o) {
            Iterator it = this.f84506V.iterator();
            while (it.hasNext()) {
                baseOnChangeListener.m77849a(this, ((Float) it.next()).floatValue(), false);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0042  */
    /* JADX WARN: Code duplicated, block: B:14:0x0053  */
    /* JADX WARN: Code duplicated, block: B:16:0x0072 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:17:0x0074  */
    /* JADX WARN: Code duplicated, block: B:18:0x0088  */
    /* JADX WARN: Code duplicated, block: B:19:0x0098  */
    /* JADX INFO: renamed from: r0 */
    private void m77912r0(Canvas canvas, Paint paint, RectF rectF, FullCornerDirection fullCornerDirection) {
        int i3;
        float fMax;
        int i4;
        int i5 = this.f84489E;
        float f3 = i5 / 2.0f;
        float f4 = i5 / 2.0f;
        int[] iArr = C108043.f84558a;
        int i6 = iArr[fullCornerDirection.ordinal()];
        if (i6 != 1) {
            if (i6 == 2) {
                i3 = this.f84498N;
            } else if (i6 == 3) {
                f3 = this.f84498N;
            }
            paint.setStyle(Paint.Style.FILL);
            paint.setStrokeCap(Paint.Cap.BUTT);
            paint.setAntiAlias(true);
            this.f84537p0.reset();
            if (rectF.width() >= f3 + f4) {
                this.f84537p0.addRoundRect(rectF, m77859E(f3, f4), Path.Direction.CW);
                canvas.drawPath(this.f84537p0, paint);
                return;
            }
            float fMin = Math.min(f3, f4);
            fMax = Math.max(f3, f4);
            canvas.save();
            this.f84537p0.addRoundRect(rectF, fMin, fMin, Path.Direction.CW);
            canvas.clipPath(this.f84537p0);
            i4 = iArr[fullCornerDirection.ordinal()];
            if (i4 != 2) {
                RectF rectF2 = this.f84541r0;
                float f5 = rectF.left;
                rectF2.set(f5, rectF.top, (2.0f * fMax) + f5, rectF.bottom);
            } else if (i4 != 3) {
                this.f84541r0.set(rectF.centerX() - fMax, rectF.top, rectF.centerX() + fMax, rectF.bottom);
            } else {
                RectF rectF3 = this.f84541r0;
                float f6 = rectF.right;
                rectF3.set(f6 - (2.0f * fMax), rectF.top, f6, rectF.bottom);
            }
            canvas.drawRoundRect(this.f84541r0, fMax, fMax, paint);
            canvas.restore();
        }
        i3 = this.f84498N;
        f3 = i3;
        f4 = i3;
        paint.setStyle(Paint.Style.FILL);
        paint.setStrokeCap(Paint.Cap.BUTT);
        paint.setAntiAlias(true);
        this.f84537p0.reset();
        if (rectF.width() >= f3 + f4) {
            this.f84537p0.addRoundRect(rectF, m77859E(f3, f4), Path.Direction.CW);
            canvas.drawPath(this.f84537p0, paint);
            return;
        }
        float fMin2 = Math.min(f3, f4);
        fMax = Math.max(f3, f4);
        canvas.save();
        this.f84537p0.addRoundRect(rectF, fMin2, fMin2, Path.Direction.CW);
        canvas.clipPath(this.f84537p0);
        i4 = iArr[fullCornerDirection.ordinal()];
        if (i4 != 2) {
            RectF rectF4 = this.f84541r0;
            float f7 = rectF.left;
            rectF4.set(f7, rectF.top, (2.0f * fMax) + f7, rectF.bottom);
        } else if (i4 != 3) {
            this.f84541r0.set(rectF.centerX() - fMax, rectF.top, rectF.centerX() + fMax, rectF.bottom);
        } else {
            RectF rectF5 = this.f84541r0;
            float f8 = rectF.right;
            rectF5.set(f8 - (2.0f * fMax), rectF.top, f8, rectF.bottom);
        }
        canvas.drawRoundRect(this.f84541r0, fMax, fMax, paint);
        canvas.restore();
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:40:0x00b7 A[SYNTHETIC] */
    /* JADX INFO: renamed from: s */
    private void m77913s(Canvas canvas, int i3, int i4) {
        int i5;
        float[] fArrM77852A = m77852A();
        int i6 = this.f84490F;
        float f3 = i3;
        float f4 = i6 + (fArrM77852A[1] * f3);
        float fM77855B0 = i6 + (fArrM77852A[0] * f3);
        if (!m77862H()) {
            this.f84511c.setStyle(Paint.Style.STROKE);
            this.f84511c.setStrokeCap(Paint.Cap.ROUND);
            float f5 = i4;
            canvas.drawLine(fM77855B0, f5, f4, f5, this.f84511c);
            return;
        }
        FullCornerDirection fullCornerDirection = FullCornerDirection.NONE;
        if (this.f84506V.size() == 1) {
            fullCornerDirection = m77930P() ? FullCornerDirection.RIGHT : FullCornerDirection.LEFT;
        }
        for (int i7 = 0; i7 < this.f84506V.size(); i7++) {
            if (this.f84506V.size() > 1) {
                if (i7 > 0) {
                    fM77855B0 = m77855B0(((Float) this.f84506V.get(i7 - 1)).floatValue());
                }
                float fM77855B1 = m77855B0(((Float) this.f84506V.get(i7)).floatValue());
                if (m77930P()) {
                    f4 = fM77855B0;
                    fM77855B0 = fM77855B1;
                } else {
                    f4 = fM77855B1;
                }
            }
            int i8 = C108043.f84558a[fullCornerDirection.ordinal()];
            if (i8 != 1) {
                if (i8 == 2) {
                    fM77855B0 -= this.f84489E / 2.0f;
                    i5 = this.f84494J;
                } else if (i8 == 3) {
                    fM77855B0 += this.f84494J;
                    f4 += this.f84489E / 2.0f;
                }
                if (fM77855B0 >= f4) {
                    RectF rectF = this.f84539q0;
                    float f6 = i4;
                    int i9 = this.f84489E;
                    rectF.set(fM77855B0, f6 - (i9 / 2.0f), f4, f6 + (i9 / 2.0f));
                    m77912r0(canvas, this.f84511c, this.f84539q0, fullCornerDirection);
                }
            } else {
                i5 = this.f84494J;
                fM77855B0 += i5;
            }
            f4 -= i5;
            if (fM77855B0 >= f4) {
                RectF rectF2 = this.f84539q0;
                float f7 = i4;
                int i10 = this.f84489E;
                rectF2.set(fM77855B0, f7 - (i10 / 2.0f), f4, f7 + (i10 / 2.0f));
                m77912r0(canvas, this.f84511c, this.f84539q0, fullCornerDirection);
            }
        }
    }

    /* JADX INFO: renamed from: s0 */
    private void m77914s0(int i3) {
        this.f84519g0 = Math.max(i3 - (this.f84490F * 2), 0);
        m77870R();
    }

    /* JADX INFO: renamed from: t */
    private void m77915t(Canvas canvas, int i3, int i4) {
        float[] fArrM77852A = m77852A();
        int i5 = this.f84490F;
        float f3 = i3;
        float f4 = i5 + (fArrM77852A[1] * f3);
        if (f4 < i5 + i3) {
            if (m77862H()) {
                RectF rectF = this.f84539q0;
                float f5 = f4 + this.f84494J;
                float f6 = i4;
                int i6 = this.f84489E;
                rectF.set(f5, f6 - (i6 / 2.0f), this.f84490F + i3 + (i6 / 2.0f), f6 + (i6 / 2.0f));
                m77912r0(canvas, this.f84509b, this.f84539q0, FullCornerDirection.RIGHT);
            } else {
                this.f84509b.setStyle(Paint.Style.STROKE);
                this.f84509b.setStrokeCap(Paint.Cap.ROUND);
                float f7 = i4;
                canvas.drawLine(f4, f7, this.f84490F + i3, f7, this.f84509b);
            }
        }
        int i7 = this.f84490F;
        float f8 = i7 + (fArrM77852A[0] * f3);
        if (f8 > i7) {
            if (!m77862H()) {
                this.f84509b.setStyle(Paint.Style.STROKE);
                this.f84509b.setStrokeCap(Paint.Cap.ROUND);
                float f9 = i4;
                canvas.drawLine(this.f84490F, f9, f8, f9, this.f84509b);
                return;
            }
            RectF rectF2 = this.f84539q0;
            float f10 = this.f84490F;
            int i8 = this.f84489E;
            float f11 = i4;
            rectF2.set(f10 - (i8 / 2.0f), f11 - (i8 / 2.0f), f8 - this.f84494J, f11 + (i8 / 2.0f));
            m77912r0(canvas, this.f84509b, this.f84539q0, FullCornerDirection.LEFT);
        }
    }

    /* JADX INFO: renamed from: t0 */
    private void m77916t0() {
        boolean zM77875W = m77875W();
        boolean zM77874V = m77874V();
        if (zM77875W) {
            requestLayout();
        } else if (zM77874V) {
            postInvalidate();
        }
    }

    /* JADX INFO: renamed from: u */
    private void m77917u(Canvas canvas, int i3, int i4, float f3, Drawable drawable) {
        canvas.save();
        canvas.translate((this.f84490F + ((int) (m77878Z(f3) * i3))) - (drawable.getBounds().width() / 2.0f), i4 - (drawable.getBounds().height() / 2.0f));
        drawable.draw(canvas);
        canvas.restore();
    }

    /* JADX INFO: renamed from: u0 */
    private void m77918u0() {
        if (this.f84525j0) {
            m77924x0();
            m77926y0();
            m77922w0();
            m77928z0();
            m77920v0();
            m77857C0();
            this.f84525j0 = false;
        }
    }

    /* JADX INFO: renamed from: v */
    private void m77919v(Canvas canvas, int i3, int i4) {
        for (int i5 = 0; i5 < this.f84506V.size(); i5++) {
            float fFloatValue = ((Float) this.f84506V.get(i5)).floatValue();
            Drawable drawable = this.f84545t0;
            if (drawable != null) {
                m77917u(canvas, i3, i4, fFloatValue, drawable);
            } else if (i5 < this.f84547u0.size()) {
                m77917u(canvas, i3, i4, fFloatValue, (Drawable) this.f84547u0.get(i5));
            } else {
                if (!isEnabled()) {
                    canvas.drawCircle(this.f84490F + (m77878Z(fFloatValue) * i3), i4, getThumbRadius(), this.f84513d);
                }
                m77917u(canvas, i3, i4, fFloatValue, this.f84543s0);
            }
        }
    }

    /* JADX INFO: renamed from: v0 */
    private void m77920v0() {
        float minSeparation = getMinSeparation();
        if (minSeparation < 0.0f) {
            throw new IllegalStateException(String.format("minSeparation(%s) must be greater or equal to 0", Float.valueOf(minSeparation)));
        }
        float f3 = this.f84510b0;
        if (f3 <= 0.0f || minSeparation <= 0.0f) {
            return;
        }
        if (this.f84551w0 != 1) {
            throw new IllegalStateException(String.format("minSeparation(%s) cannot be set as a dimension when using stepSize(%s)", Float.valueOf(minSeparation), Float.valueOf(this.f84510b0)));
        }
        if (minSeparation < f3 || !m77867N(minSeparation)) {
            throw new IllegalStateException(String.format("minSeparation(%s) must be greater or equal and a multiple of stepSize(%s) when using stepSize(%s)", Float.valueOf(minSeparation), Float.valueOf(this.f84510b0), Float.valueOf(this.f84510b0)));
        }
    }

    /* JADX INFO: renamed from: w */
    private void m77921w() {
        if (!this.f84538q) {
            this.f84538q = true;
            ValueAnimator valueAnimatorM77902m = m77902m(true);
            this.f84540r = valueAnimatorM77902m;
            this.f84542s = null;
            valueAnimatorM77902m.start();
        }
        Iterator it = this.f84532n.iterator();
        for (int i3 = 0; i3 < this.f84506V.size() && it.hasNext(); i3++) {
            if (i3 != this.f84508a0) {
                m77891g0((TooltipDrawable) it.next(), ((Float) this.f84506V.get(i3)).floatValue());
            }
        }
        if (!it.hasNext()) {
            throw new IllegalStateException(String.format("Not enough labels(%d) to display all the values(%d)", Integer.valueOf(this.f84532n.size()), Integer.valueOf(this.f84506V.size())));
        }
        m77891g0((TooltipDrawable) it.next(), ((Float) this.f84506V.get(this.f84508a0)).floatValue());
    }

    /* JADX INFO: renamed from: w0 */
    private void m77922w0() {
        if (this.f84510b0 > 0.0f && !m77853A0(this.f84505U)) {
            throw new IllegalStateException(String.format("The stepSize(%s) must be 0, or a factor of the valueFrom(%s)-valueTo(%s) range", Float.valueOf(this.f84510b0), Float.valueOf(this.f84504T), Float.valueOf(this.f84505U)));
        }
    }

    /* JADX INFO: renamed from: x */
    private void m77923x() {
        if (this.f84538q) {
            this.f84538q = false;
            ValueAnimator valueAnimatorM77902m = m77902m(false);
            this.f84542s = valueAnimatorM77902m;
            this.f84540r = null;
            valueAnimatorM77902m.addListener(new AnimatorListenerAdapter() { // from class: com.google.android.material.slider.BaseSlider.2
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    super.onAnimationEnd(animator);
                    ViewOverlayImpl viewOverlayImplM77045j = ViewUtils.m77045j(BaseSlider.this);
                    Iterator it = BaseSlider.this.f84532n.iterator();
                    while (it.hasNext()) {
                        viewOverlayImplM77045j.mo77029a((TooltipDrawable) it.next());
                    }
                }
            });
            this.f84542s.start();
        }
    }

    /* JADX INFO: renamed from: x0 */
    private void m77924x0() {
        if (this.f84504T >= this.f84505U) {
            throw new IllegalStateException(String.format("valueFrom(%s) must be smaller than valueTo(%s)", Float.valueOf(this.f84504T), Float.valueOf(this.f84505U)));
        }
    }

    /* JADX INFO: renamed from: y */
    private void m77925y(int i3) {
        if (i3 == 1) {
            m77876X(Integer.MAX_VALUE);
            return;
        }
        if (i3 == 2) {
            m77876X(Integer.MIN_VALUE);
        } else if (i3 == 17) {
            m77877Y(Integer.MAX_VALUE);
        } else {
            if (i3 != 66) {
                return;
            }
            m77877Y(Integer.MIN_VALUE);
        }
    }

    /* JADX INFO: renamed from: y0 */
    private void m77926y0() {
        if (this.f84505U <= this.f84504T) {
            throw new IllegalStateException(String.format("valueTo(%s) must be greater than valueFrom(%s)", Float.valueOf(this.f84505U), Float.valueOf(this.f84504T)));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: z */
    public String m77927z(float f3) {
        if (mo77929I()) {
            return this.f84502R.mo77937a(f3);
        }
        return String.format(((float) ((int) f3)) == f3 ? "%.0f" : "%.2f", Float.valueOf(f3));
    }

    /* JADX INFO: renamed from: z0 */
    private void m77928z0() {
        for (Float f3 : this.f84506V) {
            if (f3.floatValue() < this.f84504T || f3.floatValue() > this.f84505U) {
                throw new IllegalStateException(String.format("Slider value(%s) must be greater or equal to valueFrom(%s), and lower or equal to valueTo(%s)", f3, Float.valueOf(this.f84504T), Float.valueOf(this.f84505U)));
            }
            if (this.f84510b0 > 0.0f && !m77853A0(f3.floatValue())) {
                throw new IllegalStateException(String.format("Value(%s) must be equal to valueFrom(%s) plus a multiple of stepSize(%s) when using stepSize(%s)", f3, Float.valueOf(this.f84504T), Float.valueOf(this.f84510b0), Float.valueOf(this.f84510b0)));
            }
        }
    }

    /* JADX INFO: renamed from: I */
    public boolean mo77929I() {
        return this.f84502R != null;
    }

    /* JADX INFO: renamed from: P */
    final boolean m77930P() {
        return ViewCompat.m27870F(this) == 1;
    }

    /* JADX INFO: renamed from: d0 */
    protected boolean mo77931d0() {
        if (this.f84507W != -1) {
            return true;
        }
        float fM77861G = m77861G();
        float fM77855B0 = m77855B0(fM77861G);
        this.f84507W = 0;
        float fAbs = Math.abs(((Float) this.f84506V.get(0)).floatValue() - fM77861G);
        for (int i3 = 1; i3 < this.f84506V.size(); i3++) {
            float fAbs2 = Math.abs(((Float) this.f84506V.get(i3)).floatValue() - fM77861G);
            float fM77855B1 = m77855B0(((Float) this.f84506V.get(i3)).floatValue());
            if (Float.compare(fAbs2, fAbs) > 0) {
                break;
            }
            boolean z2 = !m77930P() ? fM77855B1 - fM77855B0 >= 0.0f : fM77855B1 - fM77855B0 <= 0.0f;
            if (Float.compare(fAbs2, fAbs) < 0) {
                this.f84507W = i3;
            } else {
                if (Float.compare(fAbs2, fAbs) != 0) {
                    continue;
                } else {
                    if (Math.abs(fM77855B1 - fM77855B0) < this.f84544t) {
                        this.f84507W = -1;
                        return false;
                    }
                    if (z2) {
                        this.f84507W = i3;
                    }
                }
            }
            fAbs = fAbs2;
        }
        return this.f84507W != -1;
    }

    @Override // android.view.View
    public boolean dispatchHoverEvent(MotionEvent motionEvent) {
        return this.f84524j.m28866v(motionEvent) || super.dispatchHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        this.f84509b.setColor(m77858D(this.f84535o0));
        this.f84511c.setColor(m77858D(this.f84533n0));
        this.f84518g.setColor(m77858D(this.f84531m0));
        this.f84520h.setColor(m77858D(this.f84529l0));
        this.f84522i.setColor(m77858D(this.f84533n0));
        for (TooltipDrawable tooltipDrawable : this.f84532n) {
            if (tooltipDrawable.isStateful()) {
                tooltipDrawable.setState(getDrawableState());
            }
        }
        if (this.f84543s0.isStateful()) {
            this.f84543s0.setState(getDrawableState());
        }
        this.f84516f.setColor(m77858D(this.f84527k0));
        this.f84516f.setAlpha(63);
    }

    @Override // android.view.View
    public CharSequence getAccessibilityClassName() {
        return SeekBar.class.getName();
    }

    @VisibleForTesting
    final int getAccessibilityFocusedVirtualViewId() {
        return this.f84524j.m28868x();
    }

    public int getActiveThumbIndex() {
        return this.f84507W;
    }

    public int getFocusedThumbIndex() {
        return this.f84508a0;
    }

    public int getHaloRadius() {
        return this.f84493I;
    }

    public ColorStateList getHaloTintList() {
        return this.f84527k0;
    }

    public int getLabelBehavior() {
        return this.f84488D;
    }

    protected float getMinSeparation() {
        return 0.0f;
    }

    public float getStepSize() {
        return this.f84510b0;
    }

    public float getThumbElevation() {
        return this.f84543s0.m77580w();
    }

    public int getThumbHeight() {
        return this.f84492H;
    }

    public int getThumbRadius() {
        return this.f84491G / 2;
    }

    public ColorStateList getThumbStrokeColor() {
        return this.f84543s0.m77546E();
    }

    public float getThumbStrokeWidth() {
        return this.f84543s0.m77547G();
    }

    public ColorStateList getThumbTintList() {
        return this.f84543s0.m77581x();
    }

    public int getThumbTrackGapSize() {
        return this.f84494J;
    }

    public int getThumbWidth() {
        return this.f84491G;
    }

    public int getTickActiveRadius() {
        return this.f84515e0;
    }

    public ColorStateList getTickActiveTintList() {
        return this.f84529l0;
    }

    public int getTickInactiveRadius() {
        return this.f84517f0;
    }

    public ColorStateList getTickInactiveTintList() {
        return this.f84531m0;
    }

    public ColorStateList getTickTintList() {
        if (this.f84531m0.equals(this.f84529l0)) {
            return this.f84529l0;
        }
        throw new IllegalStateException("The inactive and active ticks are different colors. Use the getTickColorInactive() and getTickColorActive() methods instead.");
    }

    public ColorStateList getTrackActiveTintList() {
        return this.f84533n0;
    }

    public int getTrackHeight() {
        return this.f84489E;
    }

    public ColorStateList getTrackInactiveTintList() {
        return this.f84535o0;
    }

    public int getTrackInsideCornerSize() {
        return this.f84498N;
    }

    public int getTrackSidePadding() {
        return this.f84490F;
    }

    public int getTrackStopIndicatorSize() {
        return this.f84497M;
    }

    public ColorStateList getTrackTintList() {
        if (this.f84535o0.equals(this.f84533n0)) {
            return this.f84533n0;
        }
        throw new IllegalStateException("The inactive and active parts of the track are different colors. Use the getInactiveTrackColor() and getActiveTrackColor() methods instead.");
    }

    public int getTrackWidth() {
        return this.f84519g0;
    }

    public float getValueFrom() {
        return this.f84504T;
    }

    public float getValueTo() {
        return this.f84505U;
    }

    @NonNull
    List<Float> getValues() {
        return new ArrayList(this.f84506V);
    }

    /* JADX INFO: renamed from: o0 */
    void m77932o0(int i3, Rect rect) {
        int iM77878Z = this.f84490F + ((int) (m77878Z(getValues().get(i3).floatValue()) * this.f84519g0));
        int iM77900l = m77900l();
        int iMax = Math.max(this.f84491G / 2, this.f84485A / 2);
        int iMax2 = Math.max(this.f84492H / 2, this.f84485A / 2);
        rect.set(iM77878Z - iMax, iM77900l - iMax2, iM77878Z + iMax, iM77900l + iMax2);
    }

    @Override // android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        getViewTreeObserver().addOnScrollChangedListener(this.f84553x0);
        Iterator it = this.f84532n.iterator();
        while (it.hasNext()) {
            m77892h((TooltipDrawable) it.next());
        }
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        AccessibilityEventSender accessibilityEventSender = this.f84528l;
        if (accessibilityEventSender != null) {
            removeCallbacks(accessibilityEventSender);
        }
        this.f84538q = false;
        Iterator it = this.f84532n.iterator();
        while (it.hasNext()) {
            m77906o((TooltipDrawable) it.next());
        }
        getViewTreeObserver().removeOnScrollChangedListener(this.f84553x0);
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        if (this.f84525j0) {
            m77918u0();
            m77870R();
        }
        super.onDraw(canvas);
        int iM77900l = m77900l();
        float fFloatValue = ((Float) this.f84506V.get(0)).floatValue();
        ArrayList arrayList = this.f84506V;
        float fFloatValue2 = ((Float) arrayList.get(arrayList.size() - 1)).floatValue();
        if (fFloatValue2 < this.f84505U || (this.f84506V.size() > 1 && fFloatValue > this.f84504T)) {
            m77915t(canvas, this.f84519g0, iM77900l);
        }
        if (fFloatValue2 > this.f84504T) {
            m77913s(canvas, this.f84519g0, iM77900l);
        }
        m77873U(canvas);
        m77872T(canvas, iM77900l);
        if ((this.f84503S || isFocused()) && isEnabled()) {
            m77871S(canvas, this.f84519g0, iM77900l);
        }
        m77910q0();
        m77919v(canvas, this.f84519g0, iM77900l);
    }

    @Override // android.view.View
    protected void onFocusChanged(boolean z2, int i3, Rect rect) {
        super.onFocusChanged(z2, i3, rect);
        if (z2) {
            m77925y(i3);
            this.f84524j.m28863W(this.f84508a0);
        } else {
            this.f84507W = -1;
            this.f84524j.m28865o(this.f84508a0);
        }
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i3, KeyEvent keyEvent) {
        if (!isEnabled()) {
            return super.onKeyDown(i3, keyEvent);
        }
        if (this.f84506V.size() == 1) {
            this.f84507W = 0;
        }
        if (this.f84507W == -1) {
            Boolean boolM77880a0 = m77880a0(i3, keyEvent);
            return boolM77880a0 != null ? boolM77880a0.booleanValue() : super.onKeyDown(i3, keyEvent);
        }
        this.f84523i0 |= keyEvent.isLongPress();
        Float fM77894i = m77894i(i3);
        if (fM77894i != null) {
            if (m77899k0(((Float) this.f84506V.get(this.f84507W)).floatValue() + fM77894i.floatValue())) {
                m77908p0();
                postInvalidate();
            }
            return true;
        }
        if (i3 != 23) {
            if (i3 == 61) {
                if (keyEvent.hasNoModifiers()) {
                    return m77876X(1);
                }
                if (keyEvent.isShiftPressed()) {
                    return m77876X(-1);
                }
                return false;
            }
            if (i3 != 66) {
                return super.onKeyDown(i3, keyEvent);
            }
        }
        this.f84507W = -1;
        postInvalidate();
        return true;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i3, KeyEvent keyEvent) {
        this.f84523i0 = false;
        return super.onKeyUp(i3, keyEvent);
    }

    @Override // android.view.View
    protected void onMeasure(int i3, int i4) {
        super.onMeasure(i3, View.MeasureSpec.makeMeasureSpec(this.f84487C + ((this.f84488D == 1 || m77895i0()) ? ((TooltipDrawable) this.f84532n.get(0)).getIntrinsicHeight() : 0), 1073741824));
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        SliderState sliderState = (SliderState) parcelable;
        super.onRestoreInstanceState(sliderState.getSuperState());
        this.f84504T = sliderState.f84568b;
        this.f84505U = sliderState.f84569c;
        m77893h0(sliderState.f84570d);
        this.f84510b0 = sliderState.f84571f;
        if (sliderState.f84572g) {
            requestFocus();
        }
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        SliderState sliderState = new SliderState(super.onSaveInstanceState());
        sliderState.f84568b = this.f84504T;
        sliderState.f84569c = this.f84505U;
        sliderState.f84570d = new ArrayList(this.f84506V);
        sliderState.f84571f = this.f84510b0;
        sliderState.f84572g = hasFocus();
        return sliderState;
    }

    @Override // android.view.View
    protected void onSizeChanged(int i3, int i4, int i5, int i6) {
        m77914s0(i3);
        m77908p0();
    }

    /* JADX WARN: Code duplicated, block: B:24:0x006f  */
    /* JADX WARN: Code duplicated, block: B:37:0x00b5  */
    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        MotionEvent motionEvent2;
        int i3;
        if (!isEnabled()) {
            return false;
        }
        float x2 = motionEvent.getX();
        float f3 = (x2 - this.f84490F) / this.f84519g0;
        this.f84549v0 = f3;
        float fMax = Math.max(0.0f, f3);
        this.f84549v0 = fMax;
        this.f84549v0 = Math.min(1.0f, fMax);
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f84500P = x2;
            if (!m77868O(motionEvent)) {
                getParent().requestDisallowInterceptTouchEvent(true);
                if (mo77931d0()) {
                    requestFocus();
                    this.f84503S = true;
                    m77905n0();
                    m77908p0();
                    if (m77862H()) {
                        int i4 = this.f84491G;
                        this.f84495K = i4;
                        this.f84496L = this.f84494J;
                        int iRound = Math.round(i4 * 0.5f);
                        int i5 = this.f84491G - iRound;
                        setThumbWidth(iRound);
                        setThumbTrackGapSize(this.f84494J - (i5 / 2));
                    }
                    invalidate();
                    m77882b0();
                }
            }
        } else if (actionMasked == 1) {
            this.f84503S = false;
            motionEvent2 = this.f84501Q;
            if (motionEvent2 != null && motionEvent2.getActionMasked() == 0 && Math.abs(this.f84501Q.getX() - motionEvent.getX()) <= this.f84544t && Math.abs(this.f84501Q.getY() - motionEvent.getY()) <= this.f84544t && mo77931d0()) {
                m77882b0();
            }
            if (this.f84507W != -1) {
                m77905n0();
                m77908p0();
                if (m77862H() && (i3 = this.f84495K) != -1 && this.f84496L != -1) {
                    setThumbWidth(i3);
                    setThumbTrackGapSize(this.f84496L);
                }
                this.f84507W = -1;
                m77884c0();
            }
            invalidate();
        } else if (actionMasked == 2) {
            if (!this.f84503S) {
                if (m77868O(motionEvent) && Math.abs(x2 - this.f84500P) < this.f84544t) {
                    return false;
                }
                getParent().requestDisallowInterceptTouchEvent(true);
                m77882b0();
            }
            if (mo77931d0()) {
                this.f84503S = true;
                m77905n0();
                m77908p0();
                invalidate();
            }
        } else if (actionMasked == 3) {
            this.f84503S = false;
            motionEvent2 = this.f84501Q;
            if (motionEvent2 != null) {
                m77882b0();
            }
            if (this.f84507W != -1) {
                m77905n0();
                m77908p0();
                if (m77862H()) {
                    setThumbWidth(i3);
                    setThumbTrackGapSize(this.f84496L);
                }
                this.f84507W = -1;
                m77884c0();
            }
            invalidate();
        }
        setPressed(this.f84503S);
        this.f84501Q = MotionEvent.obtain(motionEvent);
        return true;
    }

    @Override // android.view.View
    protected void onVisibilityChanged(View view, int i3) {
        ViewOverlayImpl viewOverlayImplM77045j;
        super.onVisibilityChanged(view, i3);
        if (i3 == 0 || (viewOverlayImplM77045j = ViewUtils.m77045j(this)) == null) {
            return;
        }
        Iterator it = this.f84532n.iterator();
        while (it.hasNext()) {
            viewOverlayImplM77045j.mo77029a((TooltipDrawable) it.next());
        }
    }

    protected void setActiveThumbIndex(int i3) {
        this.f84507W = i3;
    }

    void setCustomThumbDrawable(int i3) {
        setCustomThumbDrawable(getResources().getDrawable(i3));
    }

    void setCustomThumbDrawable(Drawable drawable) {
        this.f84545t0 = m77863J(drawable);
        this.f84547u0.clear();
        postInvalidate();
    }

    void setCustomThumbDrawablesForValues(@NonNull @DrawableRes int... iArr) {
        Drawable[] drawableArr = new Drawable[iArr.length];
        for (int i3 = 0; i3 < iArr.length; i3++) {
            drawableArr[i3] = getResources().getDrawable(iArr[i3]);
        }
        setCustomThumbDrawablesForValues(drawableArr);
    }

    void setCustomThumbDrawablesForValues(@NonNull Drawable... drawableArr) {
        this.f84545t0 = null;
        this.f84547u0 = new ArrayList();
        for (Drawable drawable : drawableArr) {
            this.f84547u0.add(m77863J(drawable));
        }
        postInvalidate();
    }

    @Override // android.view.View
    public void setEnabled(boolean z2) {
        super.setEnabled(z2);
        setLayerType(z2 ? 0 : 2, null);
    }

    public void setFocusedThumbIndex(int i3) {
        if (i3 < 0 || i3 >= this.f84506V.size()) {
            throw new IllegalArgumentException("index out of range");
        }
        this.f84508a0 = i3;
        this.f84524j.m28863W(i3);
        postInvalidate();
    }

    public void setHaloRadius(int i3) {
        if (i3 == this.f84493I) {
            return;
        }
        this.f84493I = i3;
        Drawable background = getBackground();
        if (m77897j0() || !(background instanceof RippleDrawable)) {
            postInvalidate();
        } else {
            DrawableUtils.m76558m((RippleDrawable) background, this.f84493I);
        }
    }

    public void setHaloRadiusResource(int i3) {
        setHaloRadius(getResources().getDimensionPixelSize(i3));
    }

    public void setHaloTintList(ColorStateList colorStateList) {
        if (colorStateList.equals(this.f84527k0)) {
            return;
        }
        this.f84527k0 = colorStateList;
        Drawable background = getBackground();
        if (!m77897j0() && (background instanceof RippleDrawable)) {
            ((RippleDrawable) background).setColor(colorStateList);
            return;
        }
        this.f84516f.setColor(m77858D(colorStateList));
        this.f84516f.setAlpha(63);
        invalidate();
    }

    public void setLabelBehavior(int i3) {
        if (this.f84488D != i3) {
            this.f84488D = i3;
            requestLayout();
        }
    }

    public void setLabelFormatter(LabelFormatter labelFormatter) {
        this.f84502R = labelFormatter;
    }

    protected void setSeparationUnit(int i3) {
        this.f84551w0 = i3;
        this.f84525j0 = true;
        postInvalidate();
    }

    public void setStepSize(float f3) {
        if (f3 < 0.0f) {
            throw new IllegalArgumentException(String.format("The stepSize(%s) must be 0, or a factor of the valueFrom(%s)-valueTo(%s) range", Float.valueOf(f3), Float.valueOf(this.f84504T), Float.valueOf(this.f84505U)));
        }
        if (this.f84510b0 != f3) {
            this.f84510b0 = f3;
            this.f84525j0 = true;
            postInvalidate();
        }
    }

    public void setThumbElevation(float f3) {
        this.f84543s0.m77559Z(f3);
    }

    public void setThumbElevationResource(int i3) {
        setThumbElevation(getResources().getDimension(i3));
    }

    public void setThumbHeight(int i3) {
        if (i3 == this.f84492H) {
            return;
        }
        this.f84492H = i3;
        this.f84543s0.setBounds(0, 0, this.f84491G, i3);
        Drawable drawable = this.f84545t0;
        if (drawable != null) {
            m77890g(drawable);
        }
        Iterator it = this.f84547u0.iterator();
        while (it.hasNext()) {
            m77890g((Drawable) it.next());
        }
        m77916t0();
    }

    public void setThumbHeightResource(int i3) {
        setThumbHeight(getResources().getDimensionPixelSize(i3));
    }

    public void setThumbRadius(int i3) {
        int i4 = i3 * 2;
        setThumbWidth(i4);
        setThumbHeight(i4);
    }

    public void setThumbRadiusResource(int i3) {
        setThumbRadius(getResources().getDimensionPixelSize(i3));
    }

    public void setThumbStrokeColor(ColorStateList colorStateList) {
        this.f84543s0.m77573l0(colorStateList);
        postInvalidate();
    }

    public void setThumbStrokeColorResource(int i3) {
        if (i3 != 0) {
            setThumbStrokeColor(AppCompatResources.m874a(getContext(), i3));
        }
    }

    public void setThumbStrokeWidth(float f3) {
        this.f84543s0.m77574m0(f3);
        postInvalidate();
    }

    public void setThumbStrokeWidthResource(int i3) {
        if (i3 != 0) {
            setThumbStrokeWidth(getResources().getDimension(i3));
        }
    }

    public void setThumbTintList(ColorStateList colorStateList) {
        if (colorStateList.equals(this.f84543s0.m77581x())) {
            return;
        }
        this.f84543s0.m77560a0(colorStateList);
        invalidate();
    }

    public void setThumbTrackGapSize(int i3) {
        if (this.f84494J == i3) {
            return;
        }
        this.f84494J = i3;
        invalidate();
    }

    public void setThumbWidth(int i3) {
        if (i3 == this.f84491G) {
            return;
        }
        this.f84491G = i3;
        this.f84543s0.setShapeAppearanceModel(ShapeAppearanceModel.m77594a().m77644q(0, this.f84491G / 2.0f).m77641m());
        this.f84543s0.setBounds(0, 0, this.f84491G, this.f84492H);
        Drawable drawable = this.f84545t0;
        if (drawable != null) {
            m77890g(drawable);
        }
        Iterator it = this.f84547u0.iterator();
        while (it.hasNext()) {
            m77890g((Drawable) it.next());
        }
        m77916t0();
    }

    public void setThumbWidthResource(int i3) {
        setThumbWidth(getResources().getDimensionPixelSize(i3));
    }

    public void setTickActiveRadius(int i3) {
        if (this.f84515e0 != i3) {
            this.f84515e0 = i3;
            this.f84520h.setStrokeWidth(i3 * 2);
            m77916t0();
        }
    }

    public void setTickActiveTintList(ColorStateList colorStateList) {
        if (colorStateList.equals(this.f84529l0)) {
            return;
        }
        this.f84529l0 = colorStateList;
        this.f84520h.setColor(m77858D(colorStateList));
        invalidate();
    }

    public void setTickInactiveRadius(int i3) {
        if (this.f84517f0 != i3) {
            this.f84517f0 = i3;
            this.f84518g.setStrokeWidth(i3 * 2);
            m77916t0();
        }
    }

    public void setTickInactiveTintList(ColorStateList colorStateList) {
        if (colorStateList.equals(this.f84531m0)) {
            return;
        }
        this.f84531m0 = colorStateList;
        this.f84518g.setColor(m77858D(colorStateList));
        invalidate();
    }

    public void setTickTintList(ColorStateList colorStateList) {
        setTickInactiveTintList(colorStateList);
        setTickActiveTintList(colorStateList);
    }

    public void setTickVisible(boolean z2) {
        if (this.f84514d0 != z2) {
            this.f84514d0 = z2;
            postInvalidate();
        }
    }

    public void setTrackActiveTintList(ColorStateList colorStateList) {
        if (colorStateList.equals(this.f84533n0)) {
            return;
        }
        this.f84533n0 = colorStateList;
        this.f84511c.setColor(m77858D(colorStateList));
        this.f84522i.setColor(m77858D(this.f84533n0));
        invalidate();
    }

    public void setTrackHeight(int i3) {
        if (this.f84489E != i3) {
            this.f84489E = i3;
            m77864K();
            m77916t0();
        }
    }

    public void setTrackInactiveTintList(ColorStateList colorStateList) {
        if (colorStateList.equals(this.f84535o0)) {
            return;
        }
        this.f84535o0 = colorStateList;
        this.f84509b.setColor(m77858D(colorStateList));
        invalidate();
    }

    public void setTrackInsideCornerSize(int i3) {
        if (this.f84498N == i3) {
            return;
        }
        this.f84498N = i3;
        invalidate();
    }

    public void setTrackStopIndicatorSize(int i3) {
        if (this.f84497M == i3) {
            return;
        }
        this.f84497M = i3;
        this.f84522i.setStrokeWidth(i3);
        invalidate();
    }

    public void setTrackTintList(ColorStateList colorStateList) {
        setTrackInactiveTintList(colorStateList);
        setTrackActiveTintList(colorStateList);
    }

    public void setValueFrom(float f3) {
        this.f84504T = f3;
        this.f84525j0 = true;
        postInvalidate();
    }

    public void setValueTo(float f3) {
        this.f84505U = f3;
        this.f84525j0 = true;
        postInvalidate();
    }

    void setValues(@NonNull List<Float> list) {
        m77893h0(new ArrayList(list));
    }

    void setValues(@NonNull Float... fArr) {
        ArrayList arrayList = new ArrayList();
        Collections.addAll(arrayList, fArr);
        m77893h0(arrayList);
    }
}
