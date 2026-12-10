package androidx.viewpager.widget;

import android.R;
import android.content.Context;
import android.database.DataSetObserver;
import android.graphics.drawable.Drawable;
import android.text.method.SingleLineTransformationMethod;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.annotation.FloatRange;
import com.json.InterfaceC13347c3;
import java.lang.ref.WeakReference;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
@ViewPager.DecorView
public class PagerTitleStrip extends ViewGroup {

    /* JADX INFO: renamed from: q */
    private static final int[] f48098q = {R.attr.textAppearance, R.attr.textSize, R.attr.textColor, R.attr.gravity};

    /* JADX INFO: renamed from: r */
    private static final int[] f48099r = {R.attr.textAllCaps};

    /* JADX INFO: renamed from: b */
    ViewPager f48100b;

    /* JADX INFO: renamed from: c */
    TextView f48101c;

    /* JADX INFO: renamed from: d */
    TextView f48102d;

    /* JADX INFO: renamed from: f */
    TextView f48103f;

    /* JADX INFO: renamed from: g */
    private int f48104g;

    /* JADX INFO: renamed from: h */
    float f48105h;

    /* JADX INFO: renamed from: i */
    private int f48106i;

    /* JADX INFO: renamed from: j */
    private int f48107j;

    /* JADX INFO: renamed from: k */
    private boolean f48108k;

    /* JADX INFO: renamed from: l */
    private boolean f48109l;

    /* JADX INFO: renamed from: m */
    private final PageListener f48110m;

    /* JADX INFO: renamed from: n */
    private WeakReference f48111n;

    /* JADX INFO: renamed from: o */
    private int f48112o;

    /* JADX INFO: renamed from: p */
    int f48113p;

    /* JADX INFO: loaded from: classes12.dex */
    private class PageListener extends DataSetObserver implements ViewPager.OnPageChangeListener, ViewPager.OnAdapterChangeListener {

        /* JADX INFO: renamed from: a */
        private int f48114a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ PagerTitleStrip f48115b;

        @Override // androidx.viewpager.widget.ViewPager.OnAdapterChangeListener
        /* JADX INFO: renamed from: a */
        public void mo41263a(ViewPager viewPager, PagerAdapter pagerAdapter, PagerAdapter pagerAdapter2) {
            this.f48115b.m41261a(pagerAdapter, pagerAdapter2);
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        /* JADX INFO: renamed from: b */
        public void mo41264b(int i3) {
            if (this.f48114a == 0) {
                PagerTitleStrip pagerTitleStrip = this.f48115b;
                pagerTitleStrip.m41262b(pagerTitleStrip.f48100b.getCurrentItem(), this.f48115b.f48100b.getAdapter());
                PagerTitleStrip pagerTitleStrip2 = this.f48115b;
                float f3 = pagerTitleStrip2.f48105h;
                if (f3 < 0.0f) {
                    f3 = 0.0f;
                }
                pagerTitleStrip2.mo41260c(pagerTitleStrip2.f48100b.getCurrentItem(), f3, true);
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        /* JADX INFO: renamed from: c */
        public void mo41265c(int i3, float f3, int i4) {
            if (f3 > 0.5f) {
                i3++;
            }
            this.f48115b.mo41260c(i3, f3, false);
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        /* JADX INFO: renamed from: d */
        public void mo41266d(int i3) {
            this.f48114a = i3;
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            PagerTitleStrip pagerTitleStrip = this.f48115b;
            pagerTitleStrip.m41262b(pagerTitleStrip.f48100b.getCurrentItem(), this.f48115b.f48100b.getAdapter());
            PagerTitleStrip pagerTitleStrip2 = this.f48115b;
            float f3 = pagerTitleStrip2.f48105h;
            if (f3 < 0.0f) {
                f3 = 0.0f;
            }
            pagerTitleStrip2.mo41260c(pagerTitleStrip2.f48100b.getCurrentItem(), f3, true);
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    private static class SingleLineAllCapsTransform extends SingleLineTransformationMethod {

        /* JADX INFO: renamed from: a */
        private Locale f48116a;

        SingleLineAllCapsTransform(Context context) {
            this.f48116a = context.getResources().getConfiguration().locale;
        }

        @Override // android.text.method.ReplacementTransformationMethod, android.text.method.TransformationMethod
        public CharSequence getTransformation(CharSequence charSequence, View view) {
            CharSequence transformation = super.getTransformation(charSequence, view);
            if (transformation != null) {
                return transformation.toString().toUpperCase(this.f48116a);
            }
            return null;
        }
    }

    private static void setSingleLineAllCaps(TextView textView) {
        textView.setTransformationMethod(new SingleLineAllCapsTransform(textView.getContext()));
    }

    /* JADX INFO: renamed from: a */
    void m41261a(PagerAdapter pagerAdapter, PagerAdapter pagerAdapter2) {
        if (pagerAdapter != null) {
            pagerAdapter.unregisterDataSetObserver(this.f48110m);
            this.f48111n = null;
        }
        if (pagerAdapter2 != null) {
            pagerAdapter2.registerDataSetObserver(this.f48110m);
            this.f48111n = new WeakReference(pagerAdapter2);
        }
        ViewPager viewPager = this.f48100b;
        if (viewPager != null) {
            this.f48104g = -1;
            this.f48105h = -1.0f;
            m41262b(viewPager.getCurrentItem(), pagerAdapter2);
            requestLayout();
        }
    }

    /* JADX INFO: renamed from: b */
    void m41262b(int i3, PagerAdapter pagerAdapter) {
        int count = pagerAdapter != null ? pagerAdapter.getCount() : 0;
        this.f48108k = true;
        CharSequence pageTitle = null;
        this.f48101c.setText((i3 < 1 || pagerAdapter == null) ? null : pagerAdapter.getPageTitle(i3 - 1));
        this.f48102d.setText((pagerAdapter == null || i3 >= count) ? null : pagerAdapter.getPageTitle(i3));
        int i4 = i3 + 1;
        if (i4 < count && pagerAdapter != null) {
            pageTitle = pagerAdapter.getPageTitle(i4);
        }
        this.f48103f.setText(pageTitle);
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.max(0, (int) (((getWidth() - getPaddingLeft()) - getPaddingRight()) * 0.8f)), Integer.MIN_VALUE);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(Math.max(0, (getHeight() - getPaddingTop()) - getPaddingBottom()), Integer.MIN_VALUE);
        this.f48101c.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
        this.f48102d.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
        this.f48103f.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
        this.f48104g = i3;
        if (!this.f48109l) {
            mo41260c(i3, this.f48105h, false);
        }
        this.f48108k = false;
    }

    /* JADX INFO: renamed from: c */
    void mo41260c(int i3, float f3, boolean z2) {
        int i4;
        int i5;
        int i6;
        int i7;
        if (i3 != this.f48104g) {
            m41262b(i3, this.f48100b.getAdapter());
        } else if (!z2 && f3 == this.f48105h) {
            return;
        }
        this.f48109l = true;
        int measuredWidth = this.f48101c.getMeasuredWidth();
        int measuredWidth2 = this.f48102d.getMeasuredWidth();
        int measuredWidth3 = this.f48103f.getMeasuredWidth();
        int i8 = measuredWidth2 / 2;
        int width = getWidth();
        int height = getHeight();
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int i9 = paddingRight + i8;
        int i10 = (width - (paddingLeft + i8)) - i9;
        float f4 = 0.5f + f3;
        if (f4 > 1.0f) {
            f4 -= 1.0f;
        }
        int i11 = ((width - i9) - ((int) (i10 * f4))) - i8;
        int i12 = measuredWidth2 + i11;
        int baseline = this.f48101c.getBaseline();
        int baseline2 = this.f48102d.getBaseline();
        int baseline3 = this.f48103f.getBaseline();
        int iMax = Math.max(Math.max(baseline, baseline2), baseline3);
        int i13 = iMax - baseline;
        int i14 = iMax - baseline2;
        int i15 = iMax - baseline3;
        int iMax2 = Math.max(Math.max(this.f48101c.getMeasuredHeight() + i13, this.f48102d.getMeasuredHeight() + i14), this.f48103f.getMeasuredHeight() + i15);
        int i16 = this.f48107j & InterfaceC13347c3.d.b.f99519j;
        if (i16 != 16) {
            if (i16 != 80) {
                i5 = i13 + paddingTop;
                i6 = i14 + paddingTop;
                i7 = paddingTop + i15;
            } else {
                i4 = (height - paddingBottom) - iMax2;
            }
            TextView textView = this.f48102d;
            textView.layout(i11, i6, i12, textView.getMeasuredHeight() + i6);
            int iMin = Math.min(paddingLeft, (i11 - this.f48106i) - measuredWidth);
            TextView textView2 = this.f48101c;
            textView2.layout(iMin, i5, measuredWidth + iMin, textView2.getMeasuredHeight() + i5);
            int iMax3 = Math.max((width - paddingRight) - measuredWidth3, i12 + this.f48106i);
            TextView textView3 = this.f48103f;
            textView3.layout(iMax3, i7, iMax3 + measuredWidth3, textView3.getMeasuredHeight() + i7);
            this.f48105h = f3;
            this.f48109l = false;
        }
        i4 = (((height - paddingTop) - paddingBottom) - iMax2) / 2;
        i5 = i13 + i4;
        i6 = i14 + i4;
        i7 = i4 + i15;
        TextView textView4 = this.f48102d;
        textView4.layout(i11, i6, i12, textView4.getMeasuredHeight() + i6);
        int iMin2 = Math.min(paddingLeft, (i11 - this.f48106i) - measuredWidth);
        TextView textView5 = this.f48101c;
        textView5.layout(iMin2, i5, measuredWidth + iMin2, textView5.getMeasuredHeight() + i5);
        int iMax4 = Math.max((width - paddingRight) - measuredWidth3, i12 + this.f48106i);
        TextView textView6 = this.f48103f;
        textView6.layout(iMax4, i7, iMax4 + measuredWidth3, textView6.getMeasuredHeight() + i7);
        this.f48105h = f3;
        this.f48109l = false;
    }

    int getMinHeight() {
        Drawable background = getBackground();
        if (background != null) {
            return background.getIntrinsicHeight();
        }
        return 0;
    }

    public int getTextSpacing() {
        return this.f48106i;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        ViewParent parent = getParent();
        if (!(parent instanceof ViewPager)) {
            throw new IllegalStateException("PagerTitleStrip must be a direct child of a ViewPager.");
        }
        ViewPager viewPager = (ViewPager) parent;
        PagerAdapter adapter = viewPager.getAdapter();
        viewPager.m41297R(this.f48110m);
        viewPager.m41302b(this.f48110m);
        this.f48100b = viewPager;
        WeakReference weakReference = this.f48111n;
        m41261a(weakReference != null ? (PagerAdapter) weakReference.get() : null, adapter);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ViewPager viewPager = this.f48100b;
        if (viewPager != null) {
            m41261a(viewPager.getAdapter(), null);
            this.f48100b.m41297R(null);
            this.f48100b.m41292J(this.f48110m);
            this.f48100b = null;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z2, int i3, int i4, int i5, int i6) {
        if (this.f48100b != null) {
            float f3 = this.f48105h;
            if (f3 < 0.0f) {
                f3 = 0.0f;
            }
            mo41260c(this.f48104g, f3, true);
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i3, int i4) {
        int iMax;
        if (View.MeasureSpec.getMode(i3) != 1073741824) {
            throw new IllegalStateException("Must measure with an exact width");
        }
        int paddingTop = getPaddingTop() + getPaddingBottom();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i4, paddingTop, -2);
        int size = View.MeasureSpec.getSize(i3);
        int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i3, (int) (size * 0.2f), -2);
        this.f48101c.measure(childMeasureSpec2, childMeasureSpec);
        this.f48102d.measure(childMeasureSpec2, childMeasureSpec);
        this.f48103f.measure(childMeasureSpec2, childMeasureSpec);
        if (View.MeasureSpec.getMode(i4) == 1073741824) {
            iMax = View.MeasureSpec.getSize(i4);
        } else {
            iMax = Math.max(getMinHeight(), this.f48102d.getMeasuredHeight() + paddingTop);
        }
        setMeasuredDimension(size, View.resolveSizeAndState(iMax, i4, this.f48102d.getMeasuredState() << 16));
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (this.f48108k) {
            return;
        }
        super.requestLayout();
    }

    public void setGravity(int i3) {
        this.f48107j = i3;
        requestLayout();
    }

    public void setNonPrimaryAlpha(@FloatRange float f3) {
        int i3 = ((int) (f3 * 255.0f)) & 255;
        this.f48112o = i3;
        int i4 = (i3 << 24) | (this.f48113p & 16777215);
        this.f48101c.setTextColor(i4);
        this.f48103f.setTextColor(i4);
    }

    public void setTextColor(@ColorInt int i3) {
        this.f48113p = i3;
        this.f48102d.setTextColor(i3);
        int i4 = (this.f48112o << 24) | (this.f48113p & 16777215);
        this.f48101c.setTextColor(i4);
        this.f48103f.setTextColor(i4);
    }

    public void setTextSpacing(int i3) {
        this.f48106i = i3;
        requestLayout();
    }
}
