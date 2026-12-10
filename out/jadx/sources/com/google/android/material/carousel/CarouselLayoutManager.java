package com.google.android.material.carousel;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.core.graphics.ColorUtils;
import androidx.core.math.MathUtils;
import androidx.core.util.Preconditions;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.R;
import com.google.android.material.animation.AnimationUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class CarouselLayoutManager extends RecyclerView.LayoutManager implements Carousel, RecyclerView.SmoothScroller.ScrollVectorProvider {

    /* JADX INFO: renamed from: h */
    int f82674h;

    /* JADX INFO: renamed from: i */
    int f82675i;

    /* JADX INFO: renamed from: j */
    int f82676j;

    /* JADX INFO: renamed from: k */
    private boolean f82677k;

    /* JADX INFO: renamed from: l */
    private final DebugItemDecoration f82678l;

    /* JADX INFO: renamed from: m */
    private CarouselStrategy f82679m;

    /* JADX INFO: renamed from: n */
    private KeylineStateList f82680n;

    /* JADX INFO: renamed from: o */
    private KeylineState f82681o;

    /* JADX INFO: renamed from: p */
    private int f82682p;

    /* JADX INFO: renamed from: q */
    private Map f82683q;

    /* JADX INFO: renamed from: r */
    private CarouselOrientationHelper f82684r;

    /* JADX INFO: renamed from: s */
    private final View.OnLayoutChangeListener f82685s;

    /* JADX INFO: renamed from: t */
    private int f82686t;

    /* JADX INFO: renamed from: u */
    private int f82687u;

    /* JADX INFO: renamed from: v */
    private int f82688v;

    /* JADX INFO: loaded from: classes13.dex */
    private static final class ChildCalculations {

        /* JADX INFO: renamed from: a */
        final View f82690a;

        /* JADX INFO: renamed from: b */
        final float f82691b;

        /* JADX INFO: renamed from: c */
        final float f82692c;

        /* JADX INFO: renamed from: d */
        final KeylineRange f82693d;

        ChildCalculations(View view, float f3, float f4, KeylineRange keylineRange) {
            this.f82690a = view;
            this.f82691b = f3;
            this.f82692c = f4;
            this.f82693d = keylineRange;
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    private static class DebugItemDecoration extends RecyclerView.ItemDecoration {

        /* JADX INFO: renamed from: a */
        private final Paint f82694a;

        /* JADX INFO: renamed from: b */
        private List f82695b;

        DebugItemDecoration() {
            Paint paint = new Paint();
            this.f82694a = paint;
            this.f82695b = Collections.unmodifiableList(new ArrayList());
            paint.setStrokeWidth(5.0f);
            paint.setColor(-65281);
        }

        /* JADX INFO: renamed from: a */
        void m75514a(List list) {
            this.f82695b = Collections.unmodifiableList(list);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
        public void onDrawOver(Canvas canvas, RecyclerView recyclerView, RecyclerView.State state) {
            super.onDrawOver(canvas, recyclerView, state);
            this.f82694a.setStrokeWidth(recyclerView.getResources().getDimension(R.dimen.f81303A));
            for (KeylineState.Keyline keyline : this.f82695b) {
                this.f82694a.setColor(ColorUtils.m27078e(-65281, -16776961, keyline.f82725c));
                if (((CarouselLayoutManager) recyclerView.getLayoutManager()).mo75453f()) {
                    canvas.drawLine(keyline.f82724b, ((CarouselLayoutManager) recyclerView.getLayoutManager()).m75502t0(), keyline.f82724b, ((CarouselLayoutManager) recyclerView.getLayoutManager()).m75497o0(), this.f82694a);
                } else {
                    canvas.drawLine(((CarouselLayoutManager) recyclerView.getLayoutManager()).m75499q0(), keyline.f82724b, ((CarouselLayoutManager) recyclerView.getLayoutManager()).m75500r0(), keyline.f82724b, this.f82694a);
                }
            }
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    private static class KeylineRange {

        /* JADX INFO: renamed from: a */
        final KeylineState.Keyline f82696a;

        /* JADX INFO: renamed from: b */
        final KeylineState.Keyline f82697b;

        KeylineRange(KeylineState.Keyline keyline, KeylineState.Keyline keyline2) {
            Preconditions.m27663a(keyline.f82723a <= keyline2.f82723a);
            this.f82696a = keyline;
            this.f82697b = keyline2;
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    private static class LayoutDirection {
    }

    public CarouselLayoutManager() {
        this(new MultiBrowseCarouselStrategy());
    }

    @SuppressLint({"UnknownNullness"})
    public CarouselLayoutManager(Context context, AttributeSet attributeSet, int i3, int i4) {
        this.f82677k = false;
        this.f82678l = new DebugItemDecoration();
        this.f82682p = 0;
        this.f82685s = new View.OnLayoutChangeListener() { // from class: com.google.android.material.carousel.a
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12) {
                this.f82747b.m75457B0(view, i5, i6, i7, i8, i9, i10, i11, i12);
            }
        };
        this.f82687u = -1;
        this.f82688v = 0;
        m75509L0(new MultiBrowseCarouselStrategy());
        m75466K0(context, attributeSet);
    }

    public CarouselLayoutManager(CarouselStrategy carouselStrategy) {
        this(carouselStrategy, 0);
    }

    public CarouselLayoutManager(CarouselStrategy carouselStrategy, int i3) {
        this.f82677k = false;
        this.f82678l = new DebugItemDecoration();
        this.f82682p = 0;
        this.f82685s = new View.OnLayoutChangeListener() { // from class: com.google.android.material.carousel.a
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12) {
                this.f82747b.m75457B0(view, i5, i6, i7, i8, i9, i10, i11, i12);
            }
        };
        this.f82687u = -1;
        this.f82688v = 0;
        m75509L0(carouselStrategy);
        setOrientation(i3);
    }

    /* JADX INFO: renamed from: A0 */
    private boolean m75456A0(float f3, KeylineRange keylineRange) {
        float fM75478S = m75478S(f3, m75496l0(f3, keylineRange) / 2.0f);
        if (m75513y0()) {
            if (fM75478S <= m75491g0()) {
                return false;
            }
        } else if (fM75478S >= 0.0f) {
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: B0 */
    public /* synthetic */ void m75457B0(View view, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
        if (i3 == i7 && i4 == i8 && i5 == i9 && i6 == i10) {
            return;
        }
        view.post(new Runnable() { // from class: com.google.android.material.carousel.b
            @Override // java.lang.Runnable
            public final void run() {
                this.f82748b.m75462G0();
            }
        });
    }

    /* JADX INFO: renamed from: C0 */
    private void m75458C0() {
        if (this.f82677k && Log.isLoggable("CarouselLayoutManager", 3)) {
            Log.d("CarouselLayoutManager", "internal representation of views on the screen");
            for (int i3 = 0; i3 < getChildCount(); i3++) {
                View childAt = getChildAt(i3);
                Log.d("CarouselLayoutManager", "item position " + getPosition(childAt) + ", center:" + m75492h0(childAt) + ", child index:" + i3);
            }
            Log.d("CarouselLayoutManager", "==============");
        }
    }

    /* JADX INFO: renamed from: D0 */
    private ChildCalculations m75459D0(RecyclerView.Recycler recycler, float f3, int i3) {
        View viewM40092o = recycler.m40092o(i3);
        measureChildWithMargins(viewM40092o, 0, 0);
        float fM75478S = m75478S(f3, this.f82681o.m75563f() / 2.0f);
        KeylineRange keylineRangeM75506x0 = m75506x0(this.f82681o.m75564g(), fM75478S, false);
        return new ChildCalculations(viewM40092o, fM75478S, m75483X(viewM40092o, fM75478S, keylineRangeM75506x0), keylineRangeM75506x0);
    }

    /* JADX INFO: renamed from: E0 */
    private float m75460E0(View view, float f3, float f4, Rect rect) {
        float fM75478S = m75478S(f3, f4);
        KeylineRange keylineRangeM75506x0 = m75506x0(this.f82681o.m75564g(), fM75478S, false);
        float fM75483X = m75483X(view, fM75478S, keylineRangeM75506x0);
        super.getDecoratedBoundsWithMargins(view, rect);
        m75469M0(view, fM75478S, keylineRangeM75506x0);
        this.f82684r.mo75529o(view, rect, f4, fM75483X);
        return fM75483X;
    }

    /* JADX INFO: renamed from: F0 */
    private void m75461F0(RecyclerView.Recycler recycler) {
        View viewM40092o = recycler.m40092o(0);
        measureChildWithMargins(viewM40092o, 0, 0);
        KeylineState keylineStateMo75544g = this.f82679m.mo75544g(this, viewM40092o);
        if (m75513y0()) {
            keylineStateMo75544g = KeylineState.m75557n(keylineStateMo75544g, m75491g0());
        }
        this.f82680n = KeylineStateList.m75586f(this, keylineStateMo75544g, m75493i0(), m75495k0(), m75503u0());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: G0 */
    public void m75462G0() {
        this.f82680n = null;
        requestLayout();
    }

    /* JADX INFO: renamed from: H0 */
    private void m75463H0(RecyclerView.Recycler recycler) {
        while (getChildCount() > 0) {
            View childAt = getChildAt(0);
            float fM75492h0 = m75492h0(childAt);
            if (!m75456A0(fM75492h0, m75506x0(this.f82681o.m75564g(), fM75492h0, true))) {
                break;
            } else {
                removeAndRecycleView(childAt, recycler);
            }
        }
        while (getChildCount() - 1 >= 0) {
            View childAt2 = getChildAt(getChildCount() - 1);
            float fM75492h1 = m75492h0(childAt2);
            if (!m75507z0(fM75492h1, m75506x0(this.f82681o.m75564g(), fM75492h1, true))) {
                return;
            } else {
                removeAndRecycleView(childAt2, recycler);
            }
        }
    }

    /* JADX INFO: renamed from: I0 */
    private void m75464I0(RecyclerView recyclerView, int i3) {
        if (mo75453f()) {
            recyclerView.scrollBy(i3, 0);
        } else {
            recyclerView.scrollBy(0, i3);
        }
    }

    /* JADX INFO: renamed from: K0 */
    private void m75466K0(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.f81776P0);
            m75508J0(typedArrayObtainStyledAttributes.getInt(R.styleable.f81786Q0, 0));
            setOrientation(typedArrayObtainStyledAttributes.getInt(R.styleable.f81925d6, 0));
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: M0 */
    private void m75469M0(View view, float f3, KeylineRange keylineRange) {
        if (view instanceof Maskable) {
            KeylineState.Keyline keyline = keylineRange.f82696a;
            float f4 = keyline.f82725c;
            KeylineState.Keyline keyline2 = keylineRange.f82697b;
            float fM74722b = AnimationUtils.m74722b(f4, keyline2.f82725c, keyline.f82723a, keyline2.f82723a, f3);
            float height = view.getHeight();
            float width = view.getWidth();
            RectF rectFMo75520f = this.f82684r.mo75520f(height, width, AnimationUtils.m74722b(0.0f, height / 2.0f, 0.0f, 1.0f, fM74722b), AnimationUtils.m74722b(0.0f, width / 2.0f, 0.0f, 1.0f, fM74722b));
            float fM75483X = m75483X(view, f3, keylineRange);
            RectF rectF = new RectF(fM75483X - (rectFMo75520f.width() / 2.0f), fM75483X - (rectFMo75520f.height() / 2.0f), fM75483X + (rectFMo75520f.width() / 2.0f), (rectFMo75520f.height() / 2.0f) + fM75483X);
            RectF rectF2 = new RectF(m75499q0(), m75502t0(), m75500r0(), m75497o0());
            if (this.f82679m.mo75543f()) {
                this.f82684r.mo75518a(rectFMo75520f, rectF, rectF2);
            }
            this.f82684r.mo75528n(rectFMo75520f, rectF, rectF2);
            ((Maskable) view).setMaskRectF(rectFMo75520f);
        }
    }

    /* JADX INFO: renamed from: N0 */
    private void m75471N0(KeylineStateList keylineStateList) {
        int i3 = this.f82676j;
        int i4 = this.f82675i;
        if (i3 <= i4) {
            this.f82681o = m75513y0() ? keylineStateList.m75598h() : keylineStateList.m75602l();
        } else {
            this.f82681o = keylineStateList.m75600j(this.f82674h, i4, i3);
        }
        this.f82678l.m75514a(this.f82681o.m75564g());
    }

    /* JADX INFO: renamed from: O0 */
    private void m75473O0() {
        int itemCount = getItemCount();
        int i3 = this.f82686t;
        if (itemCount == i3 || this.f82680n == null) {
            return;
        }
        if (this.f82679m.mo75545h(this, i3)) {
            m75462G0();
        }
        this.f82686t = itemCount;
    }

    /* JADX INFO: renamed from: P0 */
    private void m75475P0() {
        if (!this.f82677k || getChildCount() < 1) {
            return;
        }
        int i3 = 0;
        while (i3 < getChildCount() - 1) {
            int position = getPosition(getChildAt(i3));
            int i4 = i3 + 1;
            int position2 = getPosition(getChildAt(i4));
            if (position > position2) {
                m75458C0();
                throw new IllegalStateException("Detected invalid child order. Child at index [" + i3 + "] had adapter position [" + position + "] and child at index [" + i4 + "] had adapter position [" + position2 + "].");
            }
            i3 = i4;
        }
    }

    /* JADX INFO: renamed from: R */
    private void m75477R(View view, int i3, ChildCalculations childCalculations) {
        float fM75563f = this.f82681o.m75563f() / 2.0f;
        addView(view, i3);
        float f3 = childCalculations.f82692c;
        this.f82684r.mo75527m(view, (int) (f3 - fM75563f), (int) (f3 + fM75563f));
        m75469M0(view, childCalculations.f82691b, childCalculations.f82693d);
    }

    /* JADX INFO: renamed from: S */
    private float m75478S(float f3, float f4) {
        return m75513y0() ? f3 - f4 : f3 + f4;
    }

    /* JADX INFO: renamed from: T */
    private float m75479T(float f3, float f4) {
        return m75513y0() ? f3 + f4 : f3 - f4;
    }

    /* JADX INFO: renamed from: U */
    private void m75480U(RecyclerView.Recycler recycler, int i3, int i4) {
        if (i3 < 0 || i3 >= getItemCount()) {
            return;
        }
        ChildCalculations childCalculationsM75459D0 = m75459D0(recycler, m75484Y(i3), i3);
        m75477R(childCalculationsM75459D0.f82690a, i4, childCalculationsM75459D0);
    }

    /* JADX INFO: renamed from: V */
    private void m75481V(RecyclerView.Recycler recycler, RecyclerView.State state, int i3) {
        float fM75484Y = m75484Y(i3);
        while (i3 < state.m40113b()) {
            ChildCalculations childCalculationsM75459D0 = m75459D0(recycler, fM75484Y, i3);
            if (m75507z0(childCalculationsM75459D0.f82692c, childCalculationsM75459D0.f82693d)) {
                return;
            }
            fM75484Y = m75478S(fM75484Y, this.f82681o.m75563f());
            if (!m75456A0(childCalculationsM75459D0.f82692c, childCalculationsM75459D0.f82693d)) {
                m75477R(childCalculationsM75459D0.f82690a, -1, childCalculationsM75459D0);
            }
            i3++;
        }
    }

    /* JADX INFO: renamed from: W */
    private void m75482W(RecyclerView.Recycler recycler, int i3) {
        float fM75484Y = m75484Y(i3);
        while (i3 >= 0) {
            ChildCalculations childCalculationsM75459D0 = m75459D0(recycler, fM75484Y, i3);
            if (m75456A0(childCalculationsM75459D0.f82692c, childCalculationsM75459D0.f82693d)) {
                return;
            }
            fM75484Y = m75479T(fM75484Y, this.f82681o.m75563f());
            if (!m75507z0(childCalculationsM75459D0.f82692c, childCalculationsM75459D0.f82693d)) {
                m75477R(childCalculationsM75459D0.f82690a, 0, childCalculationsM75459D0);
            }
            i3--;
        }
    }

    /* JADX INFO: renamed from: X */
    private float m75483X(View view, float f3, KeylineRange keylineRange) {
        KeylineState.Keyline keyline = keylineRange.f82696a;
        float f4 = keyline.f82724b;
        KeylineState.Keyline keyline2 = keylineRange.f82697b;
        float fM74722b = AnimationUtils.m74722b(f4, keyline2.f82724b, keyline.f82723a, keyline2.f82723a, f3);
        if (keylineRange.f82697b != this.f82681o.m75560c() && keylineRange.f82696a != this.f82681o.m75567j()) {
            return fM74722b;
        }
        float fMo75519e = this.f82684r.mo75519e((RecyclerView.LayoutParams) view.getLayoutParams()) / this.f82681o.m75563f();
        KeylineState.Keyline keyline3 = keylineRange.f82697b;
        return fM74722b + ((f3 - keyline3.f82723a) * ((1.0f - keyline3.f82725c) + fMo75519e));
    }

    /* JADX INFO: renamed from: Y */
    private float m75484Y(int i3) {
        return m75478S(m75501s0() - this.f82674h, this.f82681o.m75563f() * i3);
    }

    /* JADX INFO: renamed from: Z */
    private int m75485Z(RecyclerView.State state, KeylineStateList keylineStateList) {
        boolean zM75513y0 = m75513y0();
        KeylineState keylineStateM75602l = zM75513y0 ? keylineStateList.m75602l() : keylineStateList.m75598h();
        KeylineState.Keyline keylineM75558a = zM75513y0 ? keylineStateM75602l.m75558a() : keylineStateM75602l.m75565h();
        int iM40113b = (int) (((((state.m40113b() - 1) * keylineStateM75602l.m75563f()) * (zM75513y0 ? -1.0f : 1.0f)) - (keylineM75558a.f82723a - m75501s0())) + (m75498p0() - keylineM75558a.f82723a) + (zM75513y0 ? -keylineM75558a.f82729g : keylineM75558a.f82730h));
        return zM75513y0 ? Math.min(0, iM40113b) : Math.max(0, iM40113b);
    }

    /* JADX INFO: renamed from: b0 */
    private static int m75486b0(int i3, int i4, int i5, int i6) {
        int i7 = i4 + i3;
        if (i7 < i5) {
            return i5 - i4;
        }
        return i7 > i6 ? i6 - i4 : i3;
    }

    /* JADX INFO: renamed from: c0 */
    private int m75487c0(KeylineStateList keylineStateList) {
        boolean zM75513y0 = m75513y0();
        KeylineState keylineStateM75598h = zM75513y0 ? keylineStateList.m75598h() : keylineStateList.m75602l();
        return (int) (m75501s0() - m75479T((zM75513y0 ? keylineStateM75598h.m75565h() : keylineStateM75598h.m75558a()).f82723a, keylineStateM75598h.m75563f() / 2.0f));
    }

    private int convertFocusDirectionToLayoutDirection(int i3) {
        int orientation = getOrientation();
        if (i3 == 1) {
            return -1;
        }
        if (i3 == 2) {
            return 1;
        }
        if (i3 == 17) {
            if (orientation == 0) {
                return m75513y0() ? 1 : -1;
            }
            return Integer.MIN_VALUE;
        }
        if (i3 == 33) {
            return orientation == 1 ? -1 : Integer.MIN_VALUE;
        }
        if (i3 == 66) {
            if (orientation == 0) {
                return m75513y0() ? -1 : 1;
            }
            return Integer.MIN_VALUE;
        }
        if (i3 == 130) {
            return orientation == 1 ? 1 : Integer.MIN_VALUE;
        }
        Log.d("CarouselLayoutManager", "Unknown focus request:" + i3);
        return Integer.MIN_VALUE;
    }

    /* JADX INFO: renamed from: d0 */
    private void m75488d0(RecyclerView.Recycler recycler, RecyclerView.State state) {
        m75463H0(recycler);
        if (getChildCount() == 0) {
            m75482W(recycler, this.f82682p - 1);
            m75481V(recycler, state, this.f82682p);
        } else {
            int position = getPosition(getChildAt(0));
            int position2 = getPosition(getChildAt(getChildCount() - 1));
            m75482W(recycler, position - 1);
            m75481V(recycler, state, position2 + 1);
        }
        m75475P0();
    }

    /* JADX INFO: renamed from: e0 */
    private View m75489e0() {
        return getChildAt(m75513y0() ? 0 : getChildCount() - 1);
    }

    /* JADX INFO: renamed from: f0 */
    private View m75490f0() {
        return getChildAt(m75513y0() ? getChildCount() - 1 : 0);
    }

    /* JADX INFO: renamed from: g0 */
    private int m75491g0() {
        return mo75453f() ? mo75454p() : mo75452b();
    }

    /* JADX INFO: renamed from: h0 */
    private float m75492h0(View view) {
        Rect rect = new Rect();
        super.getDecoratedBoundsWithMargins(view, rect);
        return mo75453f() ? rect.centerX() : rect.centerY();
    }

    /* JADX INFO: renamed from: i0 */
    private int m75493i0() {
        int i3;
        int i4;
        if (getChildCount() <= 0) {
            return 0;
        }
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) getChildAt(0).getLayoutParams();
        if (this.f82684r.f82698a == 0) {
            i3 = ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin;
            i4 = ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
        } else {
            i3 = ((ViewGroup.MarginLayoutParams) layoutParams).topMargin;
            i4 = ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
        }
        return i3 + i4;
    }

    /* JADX INFO: renamed from: j0 */
    private KeylineState m75494j0(int i3) {
        KeylineState keylineState;
        Map map = this.f82683q;
        return (map == null || (keylineState = (KeylineState) map.get(Integer.valueOf(MathUtils.m27402b(i3, 0, Math.max(0, getItemCount() + (-1)))))) == null) ? this.f82680n.m75597g() : keylineState;
    }

    /* JADX INFO: renamed from: k0 */
    private int m75495k0() {
        if (getClipToPadding() || !this.f82679m.mo75543f()) {
            return 0;
        }
        return getOrientation() == 1 ? getPaddingTop() : getPaddingLeft();
    }

    /* JADX INFO: renamed from: l0 */
    private float m75496l0(float f3, KeylineRange keylineRange) {
        KeylineState.Keyline keyline = keylineRange.f82696a;
        float f4 = keyline.f82726d;
        KeylineState.Keyline keyline2 = keylineRange.f82697b;
        return AnimationUtils.m74722b(f4, keyline2.f82726d, keyline.f82724b, keyline2.f82724b, f3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o0 */
    public int m75497o0() {
        return this.f82684r.mo75521g();
    }

    /* JADX INFO: renamed from: p0 */
    private int m75498p0() {
        return this.f82684r.mo75522h();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q0 */
    public int m75499q0() {
        return this.f82684r.mo75523i();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r0 */
    public int m75500r0() {
        return this.f82684r.mo75524j();
    }

    /* JADX INFO: renamed from: s0 */
    private int m75501s0() {
        return this.f82684r.mo75525k();
    }

    private int scrollBy(int i3, RecyclerView.Recycler recycler, RecyclerView.State state) {
        if (getChildCount() == 0 || i3 == 0) {
            return 0;
        }
        if (this.f82680n == null) {
            m75461F0(recycler);
        }
        int iM75486b0 = m75486b0(i3, this.f82674h, this.f82675i, this.f82676j);
        this.f82674h += iM75486b0;
        m75471N0(this.f82680n);
        float fM75563f = this.f82681o.m75563f() / 2.0f;
        float fM75484Y = m75484Y(getPosition(getChildAt(0)));
        Rect rect = new Rect();
        float f3 = m75513y0() ? this.f82681o.m75565h().f82724b : this.f82681o.m75558a().f82724b;
        float f4 = Float.MAX_VALUE;
        for (int i4 = 0; i4 < getChildCount(); i4++) {
            View childAt = getChildAt(i4);
            float fAbs = Math.abs(f3 - m75460E0(childAt, fM75484Y, fM75563f, rect));
            if (childAt != null && fAbs < f4) {
                this.f82687u = getPosition(childAt);
                f4 = fAbs;
            }
            fM75484Y = m75478S(fM75484Y, this.f82681o.m75563f());
        }
        m75488d0(recycler, state);
        return iM75486b0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t0 */
    public int m75502t0() {
        return this.f82684r.mo75526l();
    }

    /* JADX INFO: renamed from: u0 */
    private int m75503u0() {
        if (getClipToPadding() || !this.f82679m.mo75543f()) {
            return 0;
        }
        return getOrientation() == 1 ? getPaddingBottom() : getPaddingRight();
    }

    /* JADX INFO: renamed from: v0 */
    private int m75504v0(int i3, KeylineState keylineState) {
        return m75513y0() ? (int) (((m75491g0() - keylineState.m75565h().f82723a) - (i3 * keylineState.m75563f())) - (keylineState.m75563f() / 2.0f)) : (int) (((i3 * keylineState.m75563f()) - keylineState.m75558a().f82723a) + (keylineState.m75563f() / 2.0f));
    }

    /* JADX INFO: renamed from: w0 */
    private int m75505w0(int i3, KeylineState keylineState) {
        int i4 = Integer.MAX_VALUE;
        for (KeylineState.Keyline keyline : keylineState.m75562e()) {
            float fM75563f = (i3 * keylineState.m75563f()) + (keylineState.m75563f() / 2.0f);
            int iM75491g0 = (m75513y0() ? (int) ((m75491g0() - keyline.f82723a) - fM75563f) : (int) (fM75563f - keyline.f82723a)) - this.f82674h;
            if (Math.abs(i4) > Math.abs(iM75491g0)) {
                i4 = iM75491g0;
            }
        }
        return i4;
    }

    /* JADX INFO: renamed from: x0 */
    private static KeylineRange m75506x0(List list, float f3, boolean z2) {
        float f4 = Float.MAX_VALUE;
        float f5 = Float.MAX_VALUE;
        float f6 = Float.MAX_VALUE;
        float f7 = -3.4028235E38f;
        int i3 = -1;
        int i4 = -1;
        int i5 = -1;
        int i6 = -1;
        for (int i7 = 0; i7 < list.size(); i7++) {
            KeylineState.Keyline keyline = (KeylineState.Keyline) list.get(i7);
            float f8 = z2 ? keyline.f82724b : keyline.f82723a;
            float fAbs = Math.abs(f8 - f3);
            if (f8 <= f3 && fAbs <= f4) {
                i3 = i7;
                f4 = fAbs;
            }
            if (f8 > f3 && fAbs <= f5) {
                i5 = i7;
                f5 = fAbs;
            }
            if (f8 <= f6) {
                i4 = i7;
                f6 = f8;
            }
            if (f8 > f7) {
                i6 = i7;
                f7 = f8;
            }
        }
        if (i3 == -1) {
            i3 = i4;
        }
        if (i5 == -1) {
            i5 = i6;
        }
        return new KeylineRange((KeylineState.Keyline) list.get(i3), (KeylineState.Keyline) list.get(i5));
    }

    /* JADX INFO: renamed from: z0 */
    private boolean m75507z0(float f3, KeylineRange keylineRange) {
        float fM75479T = m75479T(f3, m75496l0(f3, keylineRange) / 2.0f);
        if (m75513y0()) {
            if (fM75479T >= 0.0f) {
                return false;
            }
        } else if (fM75479T <= m75491g0()) {
            return false;
        }
        return true;
    }

    /* JADX INFO: renamed from: J0 */
    public void m75508J0(int i3) {
        this.f82688v = i3;
        m75462G0();
    }

    /* JADX INFO: renamed from: L0 */
    public void m75509L0(CarouselStrategy carouselStrategy) {
        this.f82679m = carouselStrategy;
        m75462G0();
    }

    /* JADX INFO: renamed from: a0 */
    int m75510a0(int i3) {
        return (int) (this.f82674h - m75504v0(i3, m75494j0(i3)));
    }

    @Override // com.google.android.material.carousel.Carousel
    /* JADX INFO: renamed from: b */
    public int mo75452b() {
        return getHeight();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean canScrollHorizontally() {
        return mo75453f();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean canScrollVertically() {
        return !mo75453f();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeHorizontalScrollExtent(RecyclerView.State state) {
        if (getChildCount() == 0 || this.f82680n == null || getItemCount() <= 1) {
            return 0;
        }
        return (int) (getWidth() * (this.f82680n.m75597g().m75563f() / computeHorizontalScrollRange(state)));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeHorizontalScrollOffset(RecyclerView.State state) {
        return this.f82674h;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeHorizontalScrollRange(RecyclerView.State state) {
        return this.f82676j - this.f82675i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.SmoothScroller.ScrollVectorProvider
    public PointF computeScrollVectorForPosition(int i3) {
        if (this.f82680n == null) {
            return null;
        }
        int iM75511m0 = m75511m0(i3, m75494j0(i3));
        return mo75453f() ? new PointF(iM75511m0, 0.0f) : new PointF(0.0f, iM75511m0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeVerticalScrollExtent(RecyclerView.State state) {
        if (getChildCount() == 0 || this.f82680n == null || getItemCount() <= 1) {
            return 0;
        }
        return (int) (getHeight() * (this.f82680n.m75597g().m75563f() / computeVerticalScrollRange(state)));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeVerticalScrollOffset(RecyclerView.State state) {
        return this.f82674h;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeVerticalScrollRange(RecyclerView.State state) {
        return this.f82676j - this.f82675i;
    }

    @Override // com.google.android.material.carousel.Carousel
    /* JADX INFO: renamed from: f */
    public boolean mo75453f() {
        return this.f82684r.f82698a == 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public RecyclerView.LayoutParams generateDefaultLayoutParams() {
        return new RecyclerView.LayoutParams(-2, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void getDecoratedBoundsWithMargins(View view, Rect rect) {
        super.getDecoratedBoundsWithMargins(view, rect);
        float fCenterY = rect.centerY();
        if (mo75453f()) {
            fCenterY = rect.centerX();
        }
        float fM75496l0 = m75496l0(fCenterY, m75506x0(this.f82681o.m75564g(), fCenterY, true));
        float fWidth = mo75453f() ? (rect.width() - fM75496l0) / 2.0f : 0.0f;
        float fHeight = mo75453f() ? 0.0f : (rect.height() - fM75496l0) / 2.0f;
        rect.set((int) (rect.left + fWidth), (int) (rect.top + fHeight), (int) (rect.right - fWidth), (int) (rect.bottom - fHeight));
    }

    public int getOrientation() {
        return this.f82684r.f82698a;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean isAutoMeasureEnabled() {
        return true;
    }

    /* JADX INFO: renamed from: m0 */
    int m75511m0(int i3, KeylineState keylineState) {
        return m75504v0(i3, keylineState) - this.f82674h;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void measureChildWithMargins(View view, int i3, int i4) {
        if (!(view instanceof Maskable)) {
            throw new IllegalStateException("All children of a RecyclerView using CarouselLayoutManager must use MaskableFrameLayout as their root ViewGroup.");
        }
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
        Rect rect = new Rect();
        calculateItemDecorationsForChild(view, rect);
        int i5 = i3 + rect.left + rect.right;
        int i6 = i4 + rect.top + rect.bottom;
        KeylineStateList keylineStateList = this.f82680n;
        float fM75563f = (keylineStateList == null || this.f82684r.f82698a != 0) ? ((ViewGroup.MarginLayoutParams) layoutParams).width : keylineStateList.m75597g().m75563f();
        KeylineStateList keylineStateList2 = this.f82680n;
        view.measure(RecyclerView.LayoutManager.getChildMeasureSpec(getWidth(), getWidthMode(), getPaddingLeft() + getPaddingRight() + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin + i5, (int) fM75563f, canScrollHorizontally()), RecyclerView.LayoutManager.getChildMeasureSpec(getHeight(), getHeightMode(), getPaddingTop() + getPaddingBottom() + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin + i6, (int) ((keylineStateList2 == null || this.f82684r.f82698a != 1) ? ((ViewGroup.MarginLayoutParams) layoutParams).height : keylineStateList2.m75597g().m75563f()), canScrollVertically()));
    }

    /* JADX INFO: renamed from: n0 */
    int m75512n0(int i3, boolean z2) {
        int iM75511m0 = m75511m0(i3, this.f82680n.m75601k(this.f82674h, this.f82675i, this.f82676j, true));
        int iM75511m1 = this.f82683q != null ? m75511m0(i3, m75494j0(i3)) : iM75511m0;
        return (!z2 || Math.abs(iM75511m1) >= Math.abs(iM75511m0)) ? iM75511m0 : iM75511m1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onAttachedToWindow(RecyclerView recyclerView) {
        super.onAttachedToWindow(recyclerView);
        this.f82679m.m75542e(recyclerView.getContext());
        m75462G0();
        recyclerView.addOnLayoutChangeListener(this.f82685s);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onDetachedFromWindow(RecyclerView recyclerView, RecyclerView.Recycler recycler) {
        super.onDetachedFromWindow(recyclerView, recycler);
        recyclerView.removeOnLayoutChangeListener(this.f82685s);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public View onFocusSearchFailed(View view, int i3, RecyclerView.Recycler recycler, RecyclerView.State state) {
        int iConvertFocusDirectionToLayoutDirection;
        if (getChildCount() == 0 || (iConvertFocusDirectionToLayoutDirection = convertFocusDirectionToLayoutDirection(i3)) == Integer.MIN_VALUE) {
            return null;
        }
        if (iConvertFocusDirectionToLayoutDirection == -1) {
            if (getPosition(view) == 0) {
                return null;
            }
            m75480U(recycler, getPosition(getChildAt(0)) - 1, 0);
            return m75490f0();
        }
        if (getPosition(view) == getItemCount() - 1) {
            return null;
        }
        m75480U(recycler, getPosition(getChildAt(getChildCount() - 1)) + 1, -1);
        return m75489e0();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        if (getChildCount() > 0) {
            accessibilityEvent.setFromIndex(getPosition(getChildAt(0)));
            accessibilityEvent.setToIndex(getPosition(getChildAt(getChildCount() - 1)));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onItemsAdded(RecyclerView recyclerView, int i3, int i4) {
        super.onItemsAdded(recyclerView, i3, i4);
        m75473O0();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onItemsRemoved(RecyclerView recyclerView, int i3, int i4) {
        super.onItemsRemoved(recyclerView, i3, i4);
        m75473O0();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) {
        if (state.m40113b() <= 0 || m75491g0() <= 0.0f) {
            removeAndRecycleAllViews(recycler);
            this.f82682p = 0;
            return;
        }
        boolean zM75513y0 = m75513y0();
        boolean z2 = this.f82680n == null;
        if (z2) {
            m75461F0(recycler);
        }
        int iM75487c0 = m75487c0(this.f82680n);
        int iM75485Z = m75485Z(state, this.f82680n);
        this.f82675i = zM75513y0 ? iM75485Z : iM75487c0;
        if (zM75513y0) {
            iM75485Z = iM75487c0;
        }
        this.f82676j = iM75485Z;
        if (z2) {
            this.f82674h = iM75487c0;
            this.f82683q = this.f82680n.m75599i(getItemCount(), this.f82675i, this.f82676j, m75513y0());
            int i3 = this.f82687u;
            if (i3 != -1) {
                this.f82674h = m75504v0(i3, m75494j0(i3));
            }
        }
        int i4 = this.f82674h;
        this.f82674h = i4 + m75486b0(0, i4, this.f82675i, this.f82676j);
        this.f82682p = MathUtils.m27402b(this.f82682p, 0, state.m40113b());
        m75471N0(this.f82680n);
        detachAndScrapAttachedViews(recycler);
        m75488d0(recycler, state);
        this.f82686t = getItemCount();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onLayoutCompleted(RecyclerView.State state) {
        super.onLayoutCompleted(state);
        if (getChildCount() == 0) {
            this.f82682p = 0;
        } else {
            this.f82682p = getPosition(getChildAt(0));
        }
        m75475P0();
    }

    @Override // com.google.android.material.carousel.Carousel
    /* JADX INFO: renamed from: p */
    public int mo75454p() {
        return getWidth();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean requestChildRectangleOnScreen(RecyclerView recyclerView, View view, Rect rect, boolean z2, boolean z3) {
        int iM75505w0;
        if (this.f82680n == null || (iM75505w0 = m75505w0(getPosition(view), m75494j0(getPosition(view)))) == 0) {
            return false;
        }
        m75464I0(recyclerView, m75505w0(getPosition(view), this.f82680n.m75600j(this.f82674h + m75486b0(iM75505w0, this.f82674h, this.f82675i, this.f82676j), this.f82675i, this.f82676j)));
        return true;
    }

    @Override // com.google.android.material.carousel.Carousel
    /* JADX INFO: renamed from: s */
    public int mo75455s() {
        return this.f82688v;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int scrollHorizontallyBy(int i3, RecyclerView.Recycler recycler, RecyclerView.State state) {
        if (canScrollHorizontally()) {
            return scrollBy(i3, recycler, state);
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void scrollToPosition(int i3) {
        this.f82687u = i3;
        if (this.f82680n == null) {
            return;
        }
        this.f82674h = m75504v0(i3, m75494j0(i3));
        this.f82682p = MathUtils.m27402b(i3, 0, Math.max(0, getItemCount() - 1));
        m75471N0(this.f82680n);
        requestLayout();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int scrollVerticallyBy(int i3, RecyclerView.Recycler recycler, RecyclerView.State state) {
        if (canScrollVertically()) {
            return scrollBy(i3, recycler, state);
        }
        return 0;
    }

    public void setOrientation(int i3) {
        if (i3 != 0 && i3 != 1) {
            throw new IllegalArgumentException("invalid orientation:" + i3);
        }
        assertNotInLayoutOrScroll(null);
        CarouselOrientationHelper carouselOrientationHelper = this.f82684r;
        if (carouselOrientationHelper == null || i3 != carouselOrientationHelper.f82698a) {
            this.f82684r = CarouselOrientationHelper.m75516c(this, i3);
            m75462G0();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.State state, int i3) {
        LinearSmoothScroller linearSmoothScroller = new LinearSmoothScroller(recyclerView.getContext()) { // from class: com.google.android.material.carousel.CarouselLayoutManager.1
            @Override // androidx.recyclerview.widget.LinearSmoothScroller
            public int calculateDxToMakeVisible(View view, int i4) {
                if (CarouselLayoutManager.this.f82680n == null || !CarouselLayoutManager.this.mo75453f()) {
                    return 0;
                }
                CarouselLayoutManager carouselLayoutManager = CarouselLayoutManager.this;
                return carouselLayoutManager.m75510a0(carouselLayoutManager.getPosition(view));
            }

            @Override // androidx.recyclerview.widget.LinearSmoothScroller
            public int calculateDyToMakeVisible(View view, int i4) {
                if (CarouselLayoutManager.this.f82680n == null || CarouselLayoutManager.this.mo75453f()) {
                    return 0;
                }
                CarouselLayoutManager carouselLayoutManager = CarouselLayoutManager.this;
                return carouselLayoutManager.m75510a0(carouselLayoutManager.getPosition(view));
            }

            @Override // androidx.recyclerview.widget.RecyclerView.SmoothScroller
            public PointF computeScrollVectorForPosition(int i4) {
                return CarouselLayoutManager.this.computeScrollVectorForPosition(i4);
            }
        };
        linearSmoothScroller.setTargetPosition(i3);
        startSmoothScroll(linearSmoothScroller);
    }

    /* JADX INFO: renamed from: y0 */
    boolean m75513y0() {
        return mo75453f() && getLayoutDirection() == 1;
    }
}
