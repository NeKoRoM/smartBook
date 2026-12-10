package androidx.viewpager.widget;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.SoundEffectConstants;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.animation.Interpolator;
import android.widget.EdgeEffect;
import android.widget.Scroller;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.customview.view.AbsSavedState;
import com.json.InterfaceC13347c3;
import java.lang.annotation.ElementType;
import java.lang.annotation.Inherited;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import okio.Segment;

/* JADX INFO: loaded from: classes5.dex */
public class ViewPager extends ViewGroup {

    /* JADX INFO: renamed from: j0 */
    static final int[] f48117j0 = {R.attr.layout_gravity};

    /* JADX INFO: renamed from: k0 */
    private static final Comparator f48118k0 = new Comparator<ItemInfo>() { // from class: androidx.viewpager.widget.ViewPager.1
        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(ItemInfo itemInfo, ItemInfo itemInfo2) {
            return itemInfo.f48181b - itemInfo2.f48181b;
        }
    };

    /* JADX INFO: renamed from: l0 */
    private static final Interpolator f48119l0 = new Interpolator() { // from class: androidx.viewpager.widget.ViewPager.2
        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f3) {
            float f4 = f3 - 1.0f;
            return (f4 * f4 * f4 * f4 * f4) + 1.0f;
        }
    };

    /* JADX INFO: renamed from: m0 */
    private static final ViewPositionComparator f48120m0 = new ViewPositionComparator();

    /* JADX INFO: renamed from: A */
    private boolean f48121A;

    /* JADX INFO: renamed from: B */
    private boolean f48122B;

    /* JADX INFO: renamed from: C */
    private int f48123C;

    /* JADX INFO: renamed from: D */
    private int f48124D;

    /* JADX INFO: renamed from: E */
    private int f48125E;

    /* JADX INFO: renamed from: F */
    private float f48126F;

    /* JADX INFO: renamed from: G */
    private float f48127G;

    /* JADX INFO: renamed from: H */
    private float f48128H;

    /* JADX INFO: renamed from: I */
    private float f48129I;

    /* JADX INFO: renamed from: J */
    private int f48130J;

    /* JADX INFO: renamed from: K */
    private VelocityTracker f48131K;

    /* JADX INFO: renamed from: L */
    private int f48132L;

    /* JADX INFO: renamed from: M */
    private int f48133M;

    /* JADX INFO: renamed from: N */
    private int f48134N;

    /* JADX INFO: renamed from: O */
    private int f48135O;

    /* JADX INFO: renamed from: P */
    private boolean f48136P;

    /* JADX INFO: renamed from: Q */
    private EdgeEffect f48137Q;

    /* JADX INFO: renamed from: R */
    private EdgeEffect f48138R;

    /* JADX INFO: renamed from: S */
    private boolean f48139S;

    /* JADX INFO: renamed from: T */
    private boolean f48140T;

    /* JADX INFO: renamed from: U */
    private boolean f48141U;

    /* JADX INFO: renamed from: V */
    private int f48142V;

    /* JADX INFO: renamed from: W */
    private List f48143W;

    /* JADX INFO: renamed from: a0 */
    private OnPageChangeListener f48144a0;

    /* JADX INFO: renamed from: b */
    private int f48145b;

    /* JADX INFO: renamed from: b0 */
    private OnPageChangeListener f48146b0;

    /* JADX INFO: renamed from: c */
    private final ArrayList f48147c;

    /* JADX INFO: renamed from: c0 */
    private List f48148c0;

    /* JADX INFO: renamed from: d */
    private final ItemInfo f48149d;

    /* JADX INFO: renamed from: d0 */
    private PageTransformer f48150d0;

    /* JADX INFO: renamed from: e0 */
    private int f48151e0;

    /* JADX INFO: renamed from: f */
    private final Rect f48152f;

    /* JADX INFO: renamed from: f0 */
    private int f48153f0;

    /* JADX INFO: renamed from: g */
    PagerAdapter f48154g;

    /* JADX INFO: renamed from: g0 */
    private ArrayList f48155g0;

    /* JADX INFO: renamed from: h */
    int f48156h;

    /* JADX INFO: renamed from: h0 */
    private final Runnable f48157h0;

    /* JADX INFO: renamed from: i */
    private int f48158i;

    /* JADX INFO: renamed from: i0 */
    private int f48159i0;

    /* JADX INFO: renamed from: j */
    private Parcelable f48160j;

    /* JADX INFO: renamed from: k */
    private ClassLoader f48161k;

    /* JADX INFO: renamed from: l */
    private Scroller f48162l;

    /* JADX INFO: renamed from: m */
    private boolean f48163m;

    /* JADX INFO: renamed from: n */
    private PagerObserver f48164n;

    /* JADX INFO: renamed from: o */
    private int f48165o;

    /* JADX INFO: renamed from: p */
    private Drawable f48166p;

    /* JADX INFO: renamed from: q */
    private int f48167q;

    /* JADX INFO: renamed from: r */
    private int f48168r;

    /* JADX INFO: renamed from: s */
    private float f48169s;

    /* JADX INFO: renamed from: t */
    private float f48170t;

    /* JADX INFO: renamed from: u */
    private int f48171u;

    /* JADX INFO: renamed from: v */
    private int f48172v;

    /* JADX INFO: renamed from: w */
    private boolean f48173w;

    /* JADX INFO: renamed from: x */
    private boolean f48174x;

    /* JADX INFO: renamed from: y */
    private boolean f48175y;

    /* JADX INFO: renamed from: z */
    private int f48176z;

    /* JADX INFO: loaded from: classes12.dex */
    @Target({ElementType.TYPE})
    @Inherited
    @Retention(RetentionPolicy.RUNTIME)
    public @interface DecorView {
    }

    /* JADX INFO: loaded from: classes12.dex */
    static class ItemInfo {

        /* JADX INFO: renamed from: a */
        Object f48180a;

        /* JADX INFO: renamed from: b */
        int f48181b;

        /* JADX INFO: renamed from: c */
        boolean f48182c;

        /* JADX INFO: renamed from: d */
        float f48183d;

        /* JADX INFO: renamed from: e */
        float f48184e;

        ItemInfo() {
        }
    }

    public static class LayoutParams extends ViewGroup.LayoutParams {

        /* JADX INFO: renamed from: a */
        public boolean f48185a;

        /* JADX INFO: renamed from: b */
        public int f48186b;

        /* JADX INFO: renamed from: c */
        float f48187c;

        /* JADX INFO: renamed from: d */
        boolean f48188d;

        /* JADX INFO: renamed from: e */
        int f48189e;

        /* JADX INFO: renamed from: f */
        int f48190f;

        public LayoutParams() {
            super(-1, -1);
            this.f48187c = 0.0f;
        }

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f48187c = 0.0f;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, ViewPager.f48117j0);
            this.f48186b = typedArrayObtainStyledAttributes.getInteger(0, 48);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    class MyAccessibilityDelegate extends AccessibilityDelegateCompat {
        MyAccessibilityDelegate() {
        }

        /* JADX INFO: renamed from: n */
        private boolean m41316n() {
            PagerAdapter pagerAdapter = ViewPager.this.f48154g;
            return pagerAdapter != null && pagerAdapter.getCount() > 1;
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        /* JADX INFO: renamed from: f */
        public void mo27691f(View view, AccessibilityEvent accessibilityEvent) {
            PagerAdapter pagerAdapter;
            super.mo27691f(view, accessibilityEvent);
            accessibilityEvent.setClassName(ViewPager.class.getName());
            accessibilityEvent.setScrollable(m41316n());
            if (accessibilityEvent.getEventType() != 4096 || (pagerAdapter = ViewPager.this.f48154g) == null) {
                return;
            }
            accessibilityEvent.setItemCount(pagerAdapter.getCount());
            accessibilityEvent.setFromIndex(ViewPager.this.f48156h);
            accessibilityEvent.setToIndex(ViewPager.this.f48156h);
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        /* JADX INFO: renamed from: g */
        public void mo20895g(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            super.mo20895g(view, accessibilityNodeInfoCompat);
            accessibilityNodeInfoCompat.m28383p0(ViewPager.class.getName());
            accessibilityNodeInfoCompat.m28339R0(m41316n());
            if (ViewPager.this.canScrollHorizontally(1)) {
                accessibilityNodeInfoCompat.m28356a(4096);
            }
            if (ViewPager.this.canScrollHorizontally(-1)) {
                accessibilityNodeInfoCompat.m28356a(Segment.SIZE);
            }
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        /* JADX INFO: renamed from: j */
        public boolean mo27694j(View view, int i3, Bundle bundle) {
            if (super.mo27694j(view, i3, bundle)) {
                return true;
            }
            if (i3 == 4096) {
                if (!ViewPager.this.canScrollHorizontally(1)) {
                    return false;
                }
                ViewPager viewPager = ViewPager.this;
                viewPager.setCurrentItem(viewPager.f48156h + 1);
                return true;
            }
            if (i3 != 8192 || !ViewPager.this.canScrollHorizontally(-1)) {
                return false;
            }
            ViewPager viewPager2 = ViewPager.this;
            viewPager2.setCurrentItem(viewPager2.f48156h - 1);
            return true;
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    public interface OnAdapterChangeListener {
        /* JADX INFO: renamed from: a */
        void mo41263a(ViewPager viewPager, PagerAdapter pagerAdapter, PagerAdapter pagerAdapter2);
    }

    /* JADX INFO: loaded from: classes12.dex */
    public interface OnPageChangeListener {
        /* JADX INFO: renamed from: b */
        void mo41264b(int i3);

        /* JADX INFO: renamed from: c */
        void mo41265c(int i3, float f3, int i4);

        /* JADX INFO: renamed from: d */
        void mo41266d(int i3);
    }

    /* JADX INFO: loaded from: classes12.dex */
    public interface PageTransformer {
        /* JADX INFO: renamed from: a */
        void mo41317a(View view, float f3);
    }

    /* JADX INFO: loaded from: classes13.dex */
    private class PagerObserver extends DataSetObserver {
        PagerObserver() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            ViewPager.this.m41307i();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            ViewPager.this.m41307i();
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.ClassLoaderCreator<SavedState>() { // from class: androidx.viewpager.widget.ViewPager.SavedState.1
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i3) {
                return new SavedState[i3];
            }
        };

        /* JADX INFO: renamed from: d */
        int f48193d;

        /* JADX INFO: renamed from: f */
        Parcelable f48194f;

        /* JADX INFO: renamed from: g */
        ClassLoader f48195g;

        SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            classLoader = classLoader == null ? getClass().getClassLoader() : classLoader;
            this.f48193d = parcel.readInt();
            this.f48194f = parcel.readParcelable(classLoader);
            this.f48195g = classLoader;
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        public String toString() {
            return "FragmentPager.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " position=" + this.f48193d + "}";
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i3) {
            super.writeToParcel(parcel, i3);
            parcel.writeInt(this.f48193d);
            parcel.writeParcelable(this.f48194f, i3);
        }
    }

    public static class SimpleOnPageChangeListener implements OnPageChangeListener {
        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        /* JADX INFO: renamed from: b */
        public void mo41264b(int i3) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        /* JADX INFO: renamed from: c */
        public void mo41265c(int i3, float f3, int i4) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        /* JADX INFO: renamed from: d */
        public void mo41266d(int i3) {
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    static class ViewPositionComparator implements Comparator<View> {
        ViewPositionComparator() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(View view, View view2) {
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            LayoutParams layoutParams2 = (LayoutParams) view2.getLayoutParams();
            boolean z2 = layoutParams.f48185a;
            if (z2 != layoutParams2.f48185a) {
                return z2 ? 1 : -1;
            }
            return layoutParams.f48189e - layoutParams2.f48189e;
        }
    }

    public ViewPager(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f48147c = new ArrayList();
        this.f48149d = new ItemInfo();
        this.f48152f = new Rect();
        this.f48158i = -1;
        this.f48160j = null;
        this.f48161k = null;
        this.f48169s = -3.4028235E38f;
        this.f48170t = Float.MAX_VALUE;
        this.f48176z = 1;
        this.f48130J = -1;
        this.f48139S = true;
        this.f48140T = false;
        this.f48157h0 = new Runnable() { // from class: androidx.viewpager.widget.ViewPager.3
            @Override // java.lang.Runnable
            public void run() {
                ViewPager.this.setScrollState(0);
                ViewPager.this.m41290F();
            }
        };
        this.f48159i0 = 0;
        m41313w();
    }

    /* JADX INFO: renamed from: A */
    private void m41267A(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.f48130J) {
            int i3 = actionIndex == 0 ? 1 : 0;
            this.f48126F = motionEvent.getX(i3);
            this.f48130J = motionEvent.getPointerId(i3);
            VelocityTracker velocityTracker = this.f48131K;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    /* JADX INFO: renamed from: D */
    private boolean m41268D(int i3) {
        if (this.f48147c.size() == 0) {
            if (this.f48139S) {
                return false;
            }
            this.f48141U = false;
            m41314z(0, 0.0f, 0);
            if (this.f48141U) {
                return false;
            }
            throw new IllegalStateException("onPageScrolled did not call superclass implementation");
        }
        ItemInfo itemInfoM41285u = m41285u();
        int clientWidth = getClientWidth();
        int i4 = this.f48165o;
        int i5 = clientWidth + i4;
        float f3 = clientWidth;
        int i6 = itemInfoM41285u.f48181b;
        float f4 = ((i3 / f3) - itemInfoM41285u.f48184e) / (itemInfoM41285u.f48183d + (i4 / f3));
        this.f48141U = false;
        m41314z(i6, f4, (int) (i5 * f4));
        if (this.f48141U) {
            return true;
        }
        throw new IllegalStateException("onPageScrolled did not call superclass implementation");
    }

    /* JADX INFO: renamed from: E */
    private boolean m41269E(float f3) {
        boolean z2;
        boolean z3;
        float f4 = this.f48126F - f3;
        this.f48126F = f3;
        float scrollX = getScrollX() + f4;
        float clientWidth = getClientWidth();
        float f5 = this.f48169s * clientWidth;
        float f6 = this.f48170t * clientWidth;
        boolean z4 = false;
        ItemInfo itemInfo = (ItemInfo) this.f48147c.get(0);
        ArrayList arrayList = this.f48147c;
        ItemInfo itemInfo2 = (ItemInfo) arrayList.get(arrayList.size() - 1);
        if (itemInfo.f48181b != 0) {
            f5 = itemInfo.f48184e * clientWidth;
            z2 = false;
        } else {
            z2 = true;
        }
        if (itemInfo2.f48181b != this.f48154g.getCount() - 1) {
            f6 = itemInfo2.f48184e * clientWidth;
            z3 = false;
        } else {
            z3 = true;
        }
        if (scrollX < f5) {
            if (z2) {
                this.f48137Q.onPull(Math.abs(f5 - scrollX) / clientWidth);
                z4 = true;
            }
            scrollX = f5;
        } else if (scrollX > f6) {
            if (z3) {
                this.f48138R.onPull(Math.abs(scrollX - f6) / clientWidth);
                z4 = true;
            }
            scrollX = f6;
        }
        int i3 = (int) scrollX;
        this.f48126F += scrollX - i3;
        scrollTo(i3, getScrollY());
        m41268D(i3);
        return z4;
    }

    /* JADX INFO: renamed from: H */
    private void m41270H(int i3, int i4, int i5, int i6) {
        if (i4 > 0 && !this.f48147c.isEmpty()) {
            if (!this.f48162l.isFinished()) {
                this.f48162l.setFinalX(getCurrentItem() * getClientWidth());
                return;
            } else {
                scrollTo((int) ((getScrollX() / (((i4 - getPaddingLeft()) - getPaddingRight()) + i6)) * (((i3 - getPaddingLeft()) - getPaddingRight()) + i5)), getScrollY());
                return;
            }
        }
        ItemInfo itemInfoM41312v = m41312v(this.f48156h);
        int iMin = (int) ((itemInfoM41312v != null ? Math.min(itemInfoM41312v.f48184e, this.f48170t) : 0.0f) * ((i3 - getPaddingLeft()) - getPaddingRight()));
        if (iMin != getScrollX()) {
            m41277h(false);
            scrollTo(iMin, getScrollY());
        }
    }

    /* JADX INFO: renamed from: I */
    private void m41271I() {
        int i3 = 0;
        while (i3 < getChildCount()) {
            if (!((LayoutParams) getChildAt(i3).getLayoutParams()).f48185a) {
                removeViewAt(i3);
                i3--;
            }
            i3++;
        }
    }

    /* JADX INFO: renamed from: L */
    private void m41272L(boolean z2) {
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(z2);
        }
    }

    /* JADX INFO: renamed from: M */
    private boolean m41273M() {
        this.f48130J = -1;
        m41283p();
        this.f48137Q.onRelease();
        this.f48138R.onRelease();
        return this.f48137Q.isFinished() || this.f48138R.isFinished();
    }

    /* JADX INFO: renamed from: N */
    private void m41274N(int i3, boolean z2, int i4, boolean z3) {
        ItemInfo itemInfoM41312v = m41312v(i3);
        int clientWidth = itemInfoM41312v != null ? (int) (getClientWidth() * Math.max(this.f48169s, Math.min(itemInfoM41312v.f48184e, this.f48170t))) : 0;
        if (z2) {
            m41300U(clientWidth, 0, i4);
            if (z3) {
                m41280l(i3);
                return;
            }
            return;
        }
        if (z3) {
            m41280l(i3);
        }
        m41277h(false);
        scrollTo(clientWidth, 0);
        m41268D(clientWidth);
    }

    /* JADX INFO: renamed from: V */
    private void m41275V() {
        if (this.f48153f0 != 0) {
            ArrayList arrayList = this.f48155g0;
            if (arrayList == null) {
                this.f48155g0 = new ArrayList();
            } else {
                arrayList.clear();
            }
            int childCount = getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                this.f48155g0.add(getChildAt(i3));
            }
            Collections.sort(this.f48155g0, f48120m0);
        }
    }

    /* JADX INFO: renamed from: e */
    private void m41276e(ItemInfo itemInfo, int i3, ItemInfo itemInfo2) {
        int i4;
        int i5;
        ItemInfo itemInfo3;
        ItemInfo itemInfo4;
        int count = this.f48154g.getCount();
        int clientWidth = getClientWidth();
        float f3 = clientWidth > 0 ? this.f48165o / clientWidth : 0.0f;
        if (itemInfo2 != null) {
            int i6 = itemInfo2.f48181b;
            int i7 = itemInfo.f48181b;
            if (i6 < i7) {
                float pageWidth = itemInfo2.f48184e + itemInfo2.f48183d + f3;
                int i8 = i6 + 1;
                int i9 = 0;
                while (i8 <= itemInfo.f48181b && i9 < this.f48147c.size()) {
                    Object obj = this.f48147c.get(i9);
                    while (true) {
                        itemInfo4 = (ItemInfo) obj;
                        if (i8 <= itemInfo4.f48181b || i9 >= this.f48147c.size() - 1) {
                            break;
                        }
                        i9++;
                        obj = this.f48147c.get(i9);
                    }
                    while (i8 < itemInfo4.f48181b) {
                        pageWidth += this.f48154g.getPageWidth(i8) + f3;
                        i8++;
                    }
                    itemInfo4.f48184e = pageWidth;
                    pageWidth += itemInfo4.f48183d + f3;
                    i8++;
                }
            } else if (i6 > i7) {
                int size = this.f48147c.size() - 1;
                float pageWidth2 = itemInfo2.f48184e;
                while (true) {
                    i6--;
                    if (i6 < itemInfo.f48181b || size < 0) {
                        break;
                    }
                    Object obj2 = this.f48147c.get(size);
                    while (true) {
                        itemInfo3 = (ItemInfo) obj2;
                        if (i6 >= itemInfo3.f48181b || size <= 0) {
                            break;
                        }
                        size--;
                        obj2 = this.f48147c.get(size);
                    }
                    while (i6 > itemInfo3.f48181b) {
                        pageWidth2 -= this.f48154g.getPageWidth(i6) + f3;
                        i6--;
                    }
                    pageWidth2 -= itemInfo3.f48183d + f3;
                    itemInfo3.f48184e = pageWidth2;
                }
            }
        }
        int size2 = this.f48147c.size();
        float pageWidth3 = itemInfo.f48184e;
        int i10 = itemInfo.f48181b;
        int i11 = i10 - 1;
        this.f48169s = i10 == 0 ? pageWidth3 : -3.4028235E38f;
        int i12 = count - 1;
        this.f48170t = i10 == i12 ? (itemInfo.f48183d + pageWidth3) - 1.0f : Float.MAX_VALUE;
        int i13 = i3 - 1;
        while (i13 >= 0) {
            ItemInfo itemInfo5 = (ItemInfo) this.f48147c.get(i13);
            while (true) {
                i5 = itemInfo5.f48181b;
                if (i11 <= i5) {
                    break;
                }
                pageWidth3 -= this.f48154g.getPageWidth(i11) + f3;
                i11--;
            }
            pageWidth3 -= itemInfo5.f48183d + f3;
            itemInfo5.f48184e = pageWidth3;
            if (i5 == 0) {
                this.f48169s = pageWidth3;
            }
            i13--;
            i11--;
        }
        float pageWidth4 = itemInfo.f48184e + itemInfo.f48183d + f3;
        int i14 = itemInfo.f48181b + 1;
        int i15 = i3 + 1;
        while (i15 < size2) {
            ItemInfo itemInfo6 = (ItemInfo) this.f48147c.get(i15);
            while (true) {
                i4 = itemInfo6.f48181b;
                if (i14 >= i4) {
                    break;
                }
                pageWidth4 += this.f48154g.getPageWidth(i14) + f3;
                i14++;
            }
            if (i4 == i12) {
                this.f48170t = (itemInfo6.f48183d + pageWidth4) - 1.0f;
            }
            itemInfo6.f48184e = pageWidth4;
            pageWidth4 += itemInfo6.f48183d + f3;
            i15++;
            i14++;
        }
        this.f48140T = false;
    }

    private int getClientWidth() {
        return (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
    }

    /* JADX INFO: renamed from: h */
    private void m41277h(boolean z2) {
        boolean z3 = this.f48159i0 == 2;
        if (z3) {
            setScrollingCacheEnabled(false);
            if (!this.f48162l.isFinished()) {
                this.f48162l.abortAnimation();
                int scrollX = getScrollX();
                int scrollY = getScrollY();
                int currX = this.f48162l.getCurrX();
                int currY = this.f48162l.getCurrY();
                if (scrollX != currX || scrollY != currY) {
                    scrollTo(currX, currY);
                    if (currX != scrollX) {
                        m41268D(currX);
                    }
                }
            }
        }
        this.f48175y = false;
        for (int i3 = 0; i3 < this.f48147c.size(); i3++) {
            ItemInfo itemInfo = (ItemInfo) this.f48147c.get(i3);
            if (itemInfo.f48182c) {
                itemInfo.f48182c = false;
                z3 = true;
            }
        }
        if (z3) {
            if (z2) {
                ViewCompat.m27940n0(this, this.f48157h0);
            } else {
                this.f48157h0.run();
            }
        }
    }

    /* JADX INFO: renamed from: j */
    private int m41278j(int i3, float f3, int i4, int i5) {
        if (Math.abs(i5) <= this.f48134N || Math.abs(i4) <= this.f48132L) {
            i3 += (int) (f3 + (i3 >= this.f48156h ? 0.4f : 0.6f));
        } else if (i4 <= 0) {
            i3++;
        }
        if (this.f48147c.size() <= 0) {
            return i3;
        }
        ItemInfo itemInfo = (ItemInfo) this.f48147c.get(0);
        ArrayList arrayList = this.f48147c;
        return Math.max(itemInfo.f48181b, Math.min(i3, ((ItemInfo) arrayList.get(arrayList.size() - 1)).f48181b));
    }

    /* JADX INFO: renamed from: k */
    private void m41279k(int i3, float f3, int i4) {
        OnPageChangeListener onPageChangeListener = this.f48144a0;
        if (onPageChangeListener != null) {
            onPageChangeListener.mo41265c(i3, f3, i4);
        }
        List list = this.f48143W;
        if (list != null) {
            int size = list.size();
            for (int i5 = 0; i5 < size; i5++) {
                OnPageChangeListener onPageChangeListener2 = (OnPageChangeListener) this.f48143W.get(i5);
                if (onPageChangeListener2 != null) {
                    onPageChangeListener2.mo41265c(i3, f3, i4);
                }
            }
        }
        OnPageChangeListener onPageChangeListener3 = this.f48146b0;
        if (onPageChangeListener3 != null) {
            onPageChangeListener3.mo41265c(i3, f3, i4);
        }
    }

    /* JADX INFO: renamed from: l */
    private void m41280l(int i3) {
        OnPageChangeListener onPageChangeListener = this.f48144a0;
        if (onPageChangeListener != null) {
            onPageChangeListener.mo41264b(i3);
        }
        List list = this.f48143W;
        if (list != null) {
            int size = list.size();
            for (int i4 = 0; i4 < size; i4++) {
                OnPageChangeListener onPageChangeListener2 = (OnPageChangeListener) this.f48143W.get(i4);
                if (onPageChangeListener2 != null) {
                    onPageChangeListener2.mo41264b(i3);
                }
            }
        }
        OnPageChangeListener onPageChangeListener3 = this.f48146b0;
        if (onPageChangeListener3 != null) {
            onPageChangeListener3.mo41264b(i3);
        }
    }

    /* JADX INFO: renamed from: m */
    private void m41281m(int i3) {
        OnPageChangeListener onPageChangeListener = this.f48144a0;
        if (onPageChangeListener != null) {
            onPageChangeListener.mo41266d(i3);
        }
        List list = this.f48143W;
        if (list != null) {
            int size = list.size();
            for (int i4 = 0; i4 < size; i4++) {
                OnPageChangeListener onPageChangeListener2 = (OnPageChangeListener) this.f48143W.get(i4);
                if (onPageChangeListener2 != null) {
                    onPageChangeListener2.mo41266d(i3);
                }
            }
        }
        OnPageChangeListener onPageChangeListener3 = this.f48146b0;
        if (onPageChangeListener3 != null) {
            onPageChangeListener3.mo41266d(i3);
        }
    }

    /* JADX INFO: renamed from: o */
    private void m41282o(boolean z2) {
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            getChildAt(i3).setLayerType(z2 ? this.f48151e0 : 0, null);
        }
    }

    /* JADX INFO: renamed from: p */
    private void m41283p() {
        this.f48121A = false;
        this.f48122B = false;
        VelocityTracker velocityTracker = this.f48131K;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f48131K = null;
        }
    }

    /* JADX INFO: renamed from: r */
    private Rect m41284r(Rect rect, View view) {
        if (rect == null) {
            rect = new Rect();
        }
        if (view == null) {
            rect.set(0, 0, 0, 0);
            return rect;
        }
        rect.left = view.getLeft();
        rect.right = view.getRight();
        rect.top = view.getTop();
        rect.bottom = view.getBottom();
        ViewParent parent = view.getParent();
        while ((parent instanceof ViewGroup) && parent != this) {
            ViewGroup viewGroup = (ViewGroup) parent;
            rect.left += viewGroup.getLeft();
            rect.right += viewGroup.getRight();
            rect.top += viewGroup.getTop();
            rect.bottom += viewGroup.getBottom();
            parent = viewGroup.getParent();
        }
        return rect;
    }

    private void setScrollingCacheEnabled(boolean z2) {
        if (this.f48174x != z2) {
            this.f48174x = z2;
        }
    }

    /* JADX INFO: renamed from: u */
    private ItemInfo m41285u() {
        int i3;
        int clientWidth = getClientWidth();
        float f3 = 0.0f;
        float scrollX = clientWidth > 0 ? getScrollX() / clientWidth : 0.0f;
        float f4 = clientWidth > 0 ? this.f48165o / clientWidth : 0.0f;
        ItemInfo itemInfo = null;
        float f5 = 0.0f;
        int i4 = -1;
        int i5 = 0;
        boolean z2 = true;
        while (i5 < this.f48147c.size()) {
            ItemInfo itemInfo2 = (ItemInfo) this.f48147c.get(i5);
            if (!z2 && itemInfo2.f48181b != (i3 = i4 + 1)) {
                itemInfo2 = this.f48149d;
                itemInfo2.f48184e = f3 + f5 + f4;
                itemInfo2.f48181b = i3;
                itemInfo2.f48183d = this.f48154g.getPageWidth(i3);
                i5--;
            }
            ItemInfo itemInfo3 = itemInfo2;
            f3 = itemInfo3.f48184e;
            float f6 = itemInfo3.f48183d + f3 + f4;
            if (!z2 && scrollX < f3) {
                return itemInfo;
            }
            if (scrollX < f6 || i5 == this.f48147c.size() - 1) {
                return itemInfo3;
            }
            int i6 = itemInfo3.f48181b;
            float f7 = itemInfo3.f48183d;
            i5++;
            z2 = false;
            i4 = i6;
            f5 = f7;
            itemInfo = itemInfo3;
        }
        return itemInfo;
    }

    /* JADX INFO: renamed from: x */
    private static boolean m41286x(View view) {
        return view.getClass().getAnnotation(DecorView.class) != null;
    }

    /* JADX INFO: renamed from: y */
    private boolean m41287y(float f3, float f4) {
        return (f3 < ((float) this.f48124D) && f4 > 0.0f) || (f3 > ((float) (getWidth() - this.f48124D)) && f4 < 0.0f);
    }

    /* JADX INFO: renamed from: B */
    boolean m41288B() {
        int i3 = this.f48156h;
        if (i3 <= 0) {
            return false;
        }
        mo41294O(i3 - 1, true);
        return true;
    }

    /* JADX INFO: renamed from: C */
    boolean m41289C() {
        PagerAdapter pagerAdapter = this.f48154g;
        if (pagerAdapter == null || this.f48156h >= pagerAdapter.getCount() - 1) {
            return false;
        }
        mo41294O(this.f48156h + 1, true);
        return true;
    }

    /* JADX INFO: renamed from: F */
    void m41290F() {
        m41291G(this.f48156h);
    }

    /* JADX WARN: Code duplicated, block: B:55:0x00cb A[PHI: r7 r10 r15
      0x00cb: PHI (r7v6 int) = (r7v5 int), (r7v4 int), (r7v9 int) binds: [B:64:0x00ef, B:61:0x00d9, B:53:0x00c0] A[DONT_GENERATE, DONT_INLINE]
      0x00cb: PHI (r10v9 int) = (r10v1 int), (r10v8 int), (r10v12 int) binds: [B:64:0x00ef, B:61:0x00d9, B:53:0x00c0] A[DONT_GENERATE, DONT_INLINE]
      0x00cb: PHI (r15v7 float) = (r15v5 float), (r15v6 float), (r15v4 float) binds: [B:64:0x00ef, B:61:0x00d9, B:53:0x00c0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: G */
    void m41291G(int i3) {
        ItemInfo itemInfoM41312v;
        String hexString;
        ItemInfo itemInfoM41301a;
        ItemInfo itemInfoM41311t;
        ItemInfo itemInfo;
        int i4 = this.f48156h;
        if (i4 != i3) {
            itemInfoM41312v = m41312v(i4);
            this.f48156h = i3;
        } else {
            itemInfoM41312v = null;
        }
        if (this.f48154g == null) {
            m41275V();
            return;
        }
        if (this.f48175y) {
            m41275V();
            return;
        }
        if (getWindowToken() == null) {
            return;
        }
        this.f48154g.startUpdate((ViewGroup) this);
        int i5 = this.f48176z;
        int iMax = Math.max(0, this.f48156h - i5);
        int count = this.f48154g.getCount();
        int iMin = Math.min(count - 1, this.f48156h + i5);
        if (count != this.f48145b) {
            try {
                hexString = getResources().getResourceName(getId());
            } catch (Resources.NotFoundException unused) {
                hexString = Integer.toHexString(getId());
            }
            throw new IllegalStateException("The application's PagerAdapter changed the adapter's contents without calling PagerAdapter#notifyDataSetChanged! Expected adapter item count: " + this.f48145b + ", found: " + count + " Pager id: " + hexString + " Pager class: " + getClass() + " Problematic adapter: " + this.f48154g.getClass());
        }
        int i6 = 0;
        while (true) {
            if (i6 < this.f48147c.size()) {
                itemInfoM41301a = (ItemInfo) this.f48147c.get(i6);
                int i7 = itemInfoM41301a.f48181b;
                int i8 = this.f48156h;
                if (i7 >= i8) {
                    if (i7 != i8) {
                        break;
                    } else {
                        break;
                    }
                }
                i6++;
            }
            itemInfoM41301a = null;
            break;
        }
        if (itemInfoM41301a == null && count > 0) {
            itemInfoM41301a = m41301a(this.f48156h, i6);
        }
        if (itemInfoM41301a != null) {
            int i9 = i6 - 1;
            ItemInfo itemInfo2 = i9 >= 0 ? (ItemInfo) this.f48147c.get(i9) : null;
            int clientWidth = getClientWidth();
            float paddingLeft = clientWidth <= 0 ? 0.0f : (2.0f - itemInfoM41301a.f48183d) + (getPaddingLeft() / clientWidth);
            float f3 = 0.0f;
            for (int i10 = this.f48156h - 1; i10 >= 0; i10--) {
                if (f3 < paddingLeft || i10 >= iMax) {
                    if (itemInfo2 == null || i10 != itemInfo2.f48181b) {
                        f3 += m41301a(i10, i9 + 1).f48183d;
                        i6++;
                        if (i9 >= 0) {
                            itemInfo = (ItemInfo) this.f48147c.get(i9);
                        } else {
                            itemInfo = null;
                        }
                    } else {
                        f3 += itemInfo2.f48183d;
                        i9--;
                        if (i9 >= 0) {
                            itemInfo = (ItemInfo) this.f48147c.get(i9);
                        } else {
                            itemInfo = null;
                        }
                    }
                    itemInfo2 = itemInfo;
                } else {
                    if (itemInfo2 == null) {
                        break;
                    }
                    if (i10 == itemInfo2.f48181b && !itemInfo2.f48182c) {
                        this.f48147c.remove(i9);
                        this.f48154g.destroyItem((ViewGroup) this, i10, itemInfo2.f48180a);
                        i9--;
                        i6--;
                        if (i9 >= 0) {
                            itemInfo = (ItemInfo) this.f48147c.get(i9);
                        } else {
                            itemInfo = null;
                        }
                        itemInfo2 = itemInfo;
                    }
                }
            }
            float f4 = itemInfoM41301a.f48183d;
            int i11 = i6 + 1;
            if (f4 < 2.0f) {
                ItemInfo itemInfo3 = i11 < this.f48147c.size() ? (ItemInfo) this.f48147c.get(i11) : null;
                float paddingRight = clientWidth <= 0 ? 0.0f : (getPaddingRight() / clientWidth) + 2.0f;
                int i12 = this.f48156h;
                while (true) {
                    i12++;
                    if (i12 >= count) {
                        break;
                    }
                    if (f4 >= paddingRight && i12 > iMin) {
                        if (itemInfo3 == null) {
                            break;
                        }
                        if (i12 == itemInfo3.f48181b && !itemInfo3.f48182c) {
                            this.f48147c.remove(i11);
                            this.f48154g.destroyItem((ViewGroup) this, i12, itemInfo3.f48180a);
                            if (i11 < this.f48147c.size()) {
                                itemInfo3 = (ItemInfo) this.f48147c.get(i11);
                            }
                        }
                    } else if (itemInfo3 == null || i12 != itemInfo3.f48181b) {
                        ItemInfo itemInfoM41301a2 = m41301a(i12, i11);
                        i11++;
                        f4 += itemInfoM41301a2.f48183d;
                        itemInfo3 = i11 < this.f48147c.size() ? (ItemInfo) this.f48147c.get(i11) : null;
                    } else {
                        f4 += itemInfo3.f48183d;
                        i11++;
                        if (i11 < this.f48147c.size()) {
                            itemInfo3 = (ItemInfo) this.f48147c.get(i11);
                        }
                    }
                }
            }
            m41276e(itemInfoM41301a, i6, itemInfoM41312v);
            this.f48154g.setPrimaryItem((ViewGroup) this, this.f48156h, itemInfoM41301a.f48180a);
        }
        this.f48154g.finishUpdate((ViewGroup) this);
        int childCount = getChildCount();
        for (int i13 = 0; i13 < childCount; i13++) {
            View childAt = getChildAt(i13);
            LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
            layoutParams.f48190f = i13;
            if (!layoutParams.f48185a && layoutParams.f48187c == 0.0f && (itemInfoM41311t = m41311t(childAt)) != null) {
                layoutParams.f48187c = itemInfoM41311t.f48183d;
                layoutParams.f48189e = itemInfoM41311t.f48181b;
            }
        }
        m41275V();
        if (hasFocus()) {
            View viewFindFocus = findFocus();
            ItemInfo itemInfoM41310s = viewFindFocus != null ? m41310s(viewFindFocus) : null;
            if (itemInfoM41310s == null || itemInfoM41310s.f48181b != this.f48156h) {
                for (int i14 = 0; i14 < getChildCount(); i14++) {
                    View childAt2 = getChildAt(i14);
                    ItemInfo itemInfoM41311t2 = m41311t(childAt2);
                    if (itemInfoM41311t2 != null && itemInfoM41311t2.f48181b == this.f48156h && childAt2.requestFocus(2)) {
                        return;
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: J */
    public void m41292J(OnAdapterChangeListener onAdapterChangeListener) {
        List list = this.f48148c0;
        if (list != null) {
            list.remove(onAdapterChangeListener);
        }
    }

    /* JADX INFO: renamed from: K */
    public void mo41293K(OnPageChangeListener onPageChangeListener) {
        List list = this.f48143W;
        if (list != null) {
            list.remove(onPageChangeListener);
        }
    }

    /* JADX INFO: renamed from: O */
    public void mo41294O(int i3, boolean z2) {
        this.f48175y = false;
        m41295P(i3, z2, false);
    }

    /* JADX INFO: renamed from: P */
    void m41295P(int i3, boolean z2, boolean z3) {
        m41296Q(i3, z2, z3, 0);
    }

    /* JADX INFO: renamed from: Q */
    void m41296Q(int i3, boolean z2, boolean z3, int i4) {
        PagerAdapter pagerAdapter = this.f48154g;
        if (pagerAdapter == null || pagerAdapter.getCount() <= 0) {
            setScrollingCacheEnabled(false);
            return;
        }
        if (!z3 && this.f48156h == i3 && this.f48147c.size() != 0) {
            setScrollingCacheEnabled(false);
            return;
        }
        if (i3 < 0) {
            i3 = 0;
        } else if (i3 >= this.f48154g.getCount()) {
            i3 = this.f48154g.getCount() - 1;
        }
        int i5 = this.f48176z;
        int i6 = this.f48156h;
        if (i3 > i6 + i5 || i3 < i6 - i5) {
            for (int i7 = 0; i7 < this.f48147c.size(); i7++) {
                ((ItemInfo) this.f48147c.get(i7)).f48182c = true;
            }
        }
        boolean z4 = this.f48156h != i3;
        if (!this.f48139S) {
            m41291G(i3);
            m41274N(i3, z2, i4, z4);
        } else {
            this.f48156h = i3;
            if (z4) {
                m41280l(i3);
            }
            requestLayout();
        }
    }

    /* JADX INFO: renamed from: R */
    OnPageChangeListener m41297R(OnPageChangeListener onPageChangeListener) {
        OnPageChangeListener onPageChangeListener2 = this.f48146b0;
        this.f48146b0 = onPageChangeListener;
        return onPageChangeListener2;
    }

    /* JADX INFO: renamed from: S */
    public void m41298S(boolean z2, PageTransformer pageTransformer) {
        m41299T(z2, pageTransformer, 2);
    }

    /* JADX INFO: renamed from: T */
    public void m41299T(boolean z2, PageTransformer pageTransformer, int i3) {
        boolean z3 = pageTransformer != null;
        boolean z4 = z3 != (this.f48150d0 != null);
        this.f48150d0 = pageTransformer;
        setChildrenDrawingOrderEnabled(z3);
        if (z3) {
            this.f48153f0 = z2 ? 2 : 1;
            this.f48151e0 = i3;
        } else {
            this.f48153f0 = 0;
        }
        if (z4) {
            m41290F();
        }
    }

    /* JADX INFO: renamed from: U */
    void m41300U(int i3, int i4, int i5) {
        int scrollX;
        int iAbs;
        if (getChildCount() == 0) {
            setScrollingCacheEnabled(false);
            return;
        }
        Scroller scroller = this.f48162l;
        if (scroller == null || scroller.isFinished()) {
            scrollX = getScrollX();
        } else {
            scrollX = this.f48163m ? this.f48162l.getCurrX() : this.f48162l.getStartX();
            this.f48162l.abortAnimation();
            setScrollingCacheEnabled(false);
        }
        int i6 = scrollX;
        int scrollY = getScrollY();
        int i7 = i3 - i6;
        int i8 = i4 - scrollY;
        if (i7 == 0 && i8 == 0) {
            m41277h(false);
            m41290F();
            setScrollState(0);
            return;
        }
        setScrollingCacheEnabled(true);
        setScrollState(2);
        int clientWidth = getClientWidth();
        int i9 = clientWidth / 2;
        float f3 = clientWidth;
        float f4 = i9;
        float fM41308n = f4 + (m41308n(Math.min(1.0f, (Math.abs(i7) * 1.0f) / f3)) * f4);
        int iAbs2 = Math.abs(i5);
        if (iAbs2 > 0) {
            iAbs = Math.round(Math.abs(fM41308n / iAbs2) * 1000.0f) * 4;
        } else {
            iAbs = (int) (((Math.abs(i7) / ((f3 * this.f48154g.getPageWidth(this.f48156h)) + this.f48165o)) + 1.0f) * 100.0f);
        }
        int iMin = Math.min(iAbs, 600);
        this.f48163m = false;
        this.f48162l.startScroll(i6, scrollY, i7, i8, iMin);
        ViewCompat.m27938m0(this);
    }

    /* JADX INFO: renamed from: a */
    ItemInfo m41301a(int i3, int i4) {
        ItemInfo itemInfo = new ItemInfo();
        itemInfo.f48181b = i3;
        itemInfo.f48180a = this.f48154g.instantiateItem((ViewGroup) this, i3);
        itemInfo.f48183d = this.f48154g.getPageWidth(i3);
        if (i4 < 0 || i4 >= this.f48147c.size()) {
            this.f48147c.add(itemInfo);
        } else {
            this.f48147c.add(i4, itemInfo);
        }
        return itemInfo;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList arrayList, int i3, int i4) {
        ItemInfo itemInfoM41311t;
        int size = arrayList.size();
        int descendantFocusability = getDescendantFocusability();
        if (descendantFocusability != 393216) {
            for (int i5 = 0; i5 < getChildCount(); i5++) {
                View childAt = getChildAt(i5);
                if (childAt.getVisibility() == 0 && (itemInfoM41311t = m41311t(childAt)) != null && itemInfoM41311t.f48181b == this.f48156h) {
                    childAt.addFocusables(arrayList, i3, i4);
                }
            }
        }
        if ((descendantFocusability != 262144 || size == arrayList.size()) && isFocusable()) {
            if ((i4 & 1) == 1 && isInTouchMode() && !isFocusableInTouchMode()) {
                return;
            }
            arrayList.add(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addTouchables(ArrayList arrayList) {
        ItemInfo itemInfoM41311t;
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            View childAt = getChildAt(i3);
            if (childAt.getVisibility() == 0 && (itemInfoM41311t = m41311t(childAt)) != null && itemInfoM41311t.f48181b == this.f48156h) {
                childAt.addTouchables(arrayList);
            }
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i3, ViewGroup.LayoutParams layoutParams) {
        if (!checkLayoutParams(layoutParams)) {
            layoutParams = generateLayoutParams(layoutParams);
        }
        LayoutParams layoutParams2 = (LayoutParams) layoutParams;
        boolean zM41286x = layoutParams2.f48185a | m41286x(view);
        layoutParams2.f48185a = zM41286x;
        if (!this.f48173w) {
            super.addView(view, i3, layoutParams);
        } else {
            if (zM41286x) {
                throw new IllegalStateException("Cannot add pager decor view during layout");
            }
            layoutParams2.f48188d = true;
            addViewInLayout(view, i3, layoutParams);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m41302b(OnAdapterChangeListener onAdapterChangeListener) {
        if (this.f48148c0 == null) {
            this.f48148c0 = new ArrayList();
        }
        this.f48148c0.add(onAdapterChangeListener);
    }

    /* JADX INFO: renamed from: c */
    public void mo41303c(OnPageChangeListener onPageChangeListener) {
        if (this.f48143W == null) {
            this.f48143W = new ArrayList();
        }
        this.f48143W.add(onPageChangeListener);
    }

    @Override // android.view.View
    public boolean canScrollHorizontally(int i3) {
        if (this.f48154g == null) {
            return false;
        }
        int clientWidth = getClientWidth();
        int scrollX = getScrollX();
        if (i3 < 0) {
            return scrollX > ((int) (((float) clientWidth) * this.f48169s));
        }
        return i3 > 0 && scrollX < ((int) (((float) clientWidth) * this.f48170t));
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof LayoutParams) && super.checkLayoutParams(layoutParams);
    }

    @Override // android.view.View
    public void computeScroll() {
        this.f48163m = true;
        if (this.f48162l.isFinished() || !this.f48162l.computeScrollOffset()) {
            m41277h(true);
            return;
        }
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        int currX = this.f48162l.getCurrX();
        int currY = this.f48162l.getCurrY();
        if (scrollX != currX || scrollY != currY) {
            scrollTo(currX, currY);
            if (!m41268D(currX)) {
                this.f48162l.abortAnimation();
                scrollTo(0, currY);
            }
        }
        ViewCompat.m27938m0(this);
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00bf  */
    /* JADX INFO: renamed from: d */
    public boolean m41304d(int i3) {
        boolean zM41288B;
        View viewFindFocus = findFocus();
        if (viewFindFocus == this) {
            viewFindFocus = null;
            break;
        }
        if (viewFindFocus != null) {
            ViewParent parent = viewFindFocus.getParent();
            while (true) {
                if (!(parent instanceof ViewGroup)) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(viewFindFocus.getClass().getSimpleName());
                    for (ViewParent parent2 = viewFindFocus.getParent(); parent2 instanceof ViewGroup; parent2 = parent2.getParent()) {
                        sb.append(" => ");
                        sb.append(parent2.getClass().getSimpleName());
                    }
                    Log.e("ViewPager", "arrowScroll tried to find focus based on non-child current focused view " + sb.toString());
                    viewFindFocus = null;
                    break;
                }
                if (parent == this) {
                    break;
                }
                parent = parent.getParent();
            }
        }
        View viewFindNextFocus = FocusFinder.getInstance().findNextFocus(this, viewFindFocus, i3);
        if (viewFindNextFocus == null || viewFindNextFocus == viewFindFocus) {
            if (i3 == 17 || i3 == 1) {
                zM41288B = m41288B();
            } else if (i3 == 66 || i3 == 2) {
                zM41288B = m41289C();
            } else {
                zM41288B = false;
            }
        } else if (i3 == 17) {
            zM41288B = (viewFindFocus == null || m41284r(this.f48152f, viewFindNextFocus).left < m41284r(this.f48152f, viewFindFocus).left) ? viewFindNextFocus.requestFocus() : m41288B();
        } else if (i3 == 66) {
            zM41288B = (viewFindFocus == null || m41284r(this.f48152f, viewFindNextFocus).left > m41284r(this.f48152f, viewFindFocus).left) ? viewFindNextFocus.requestFocus() : m41289C();
        } else {
            zM41288B = false;
        }
        if (zM41288B) {
            playSoundEffect(SoundEffectConstants.getContantForFocusDirection(i3));
        }
        return zM41288B;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent) || m41309q(keyEvent);
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        ItemInfo itemInfoM41311t;
        if (accessibilityEvent.getEventType() == 4096) {
            return super.dispatchPopulateAccessibilityEvent(accessibilityEvent);
        }
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt.getVisibility() == 0 && (itemInfoM41311t = m41311t(childAt)) != null && itemInfoM41311t.f48181b == this.f48156h && childAt.dispatchPopulateAccessibilityEvent(accessibilityEvent)) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        PagerAdapter pagerAdapter;
        super.draw(canvas);
        int overScrollMode = getOverScrollMode();
        boolean zDraw = false;
        if (overScrollMode == 0 || (overScrollMode == 1 && (pagerAdapter = this.f48154g) != null && pagerAdapter.getCount() > 1)) {
            if (!this.f48137Q.isFinished()) {
                int iSave = canvas.save();
                int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
                int width = getWidth();
                canvas.rotate(270.0f);
                canvas.translate((-height) + getPaddingTop(), this.f48169s * width);
                this.f48137Q.setSize(height, width);
                zDraw = this.f48137Q.draw(canvas);
                canvas.restoreToCount(iSave);
            }
            if (!this.f48138R.isFinished()) {
                int iSave2 = canvas.save();
                int width2 = getWidth();
                int height2 = (getHeight() - getPaddingTop()) - getPaddingBottom();
                canvas.rotate(90.0f);
                canvas.translate(-getPaddingTop(), (-(this.f48170t + 1.0f)) * width2);
                this.f48138R.setSize(height2, width2);
                zDraw |= this.f48138R.draw(canvas);
                canvas.restoreToCount(iSave2);
            }
        } else {
            this.f48137Q.finish();
            this.f48138R.finish();
        }
        if (zDraw) {
            ViewCompat.m27938m0(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f48166p;
        if (drawable == null || !drawable.isStateful()) {
            return;
        }
        drawable.setState(getDrawableState());
    }

    /* JADX INFO: renamed from: f */
    protected boolean m41305f(View view, boolean z2, int i3, int i4, int i5) {
        int i6;
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int scrollX = view.getScrollX();
            int scrollY = view.getScrollY();
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                int i7 = i4 + scrollX;
                if (i7 >= childAt.getLeft() && i7 < childAt.getRight() && (i6 = i5 + scrollY) >= childAt.getTop() && i6 < childAt.getBottom() && m41305f(childAt, true, i3, i7 - childAt.getLeft(), i6 - childAt.getTop())) {
                    return true;
                }
            }
        }
        return z2 && view.canScrollHorizontally(-i3);
    }

    /* JADX INFO: renamed from: g */
    public void mo41306g() {
        List list = this.f48143W;
        if (list != null) {
            list.clear();
        }
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams();
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return generateDefaultLayoutParams();
    }

    @Nullable
    public PagerAdapter getAdapter() {
        return this.f48154g;
    }

    @Override // android.view.ViewGroup
    protected int getChildDrawingOrder(int i3, int i4) {
        if (this.f48153f0 == 2) {
            i4 = (i3 - 1) - i4;
        }
        return ((LayoutParams) ((View) this.f48155g0.get(i4)).getLayoutParams()).f48190f;
    }

    public int getCurrentItem() {
        return this.f48156h;
    }

    public int getOffscreenPageLimit() {
        return this.f48176z;
    }

    public int getPageMargin() {
        return this.f48165o;
    }

    /* JADX INFO: renamed from: i */
    void m41307i() {
        int count = this.f48154g.getCount();
        this.f48145b = count;
        boolean z2 = this.f48147c.size() < (this.f48176z * 2) + 1 && this.f48147c.size() < count;
        int iMax = this.f48156h;
        int i3 = 0;
        boolean z3 = false;
        while (i3 < this.f48147c.size()) {
            ItemInfo itemInfo = (ItemInfo) this.f48147c.get(i3);
            int itemPosition = this.f48154g.getItemPosition(itemInfo.f48180a);
            if (itemPosition != -1) {
                if (itemPosition == -2) {
                    this.f48147c.remove(i3);
                    i3--;
                    if (!z3) {
                        this.f48154g.startUpdate((ViewGroup) this);
                        z3 = true;
                    }
                    this.f48154g.destroyItem((ViewGroup) this, itemInfo.f48181b, itemInfo.f48180a);
                    int i4 = this.f48156h;
                    if (i4 == itemInfo.f48181b) {
                        iMax = Math.max(0, Math.min(i4, count - 1));
                    }
                } else {
                    int i5 = itemInfo.f48181b;
                    if (i5 != itemPosition) {
                        if (i5 == this.f48156h) {
                            iMax = itemPosition;
                        }
                        itemInfo.f48181b = itemPosition;
                    }
                }
                z2 = true;
            }
            i3++;
        }
        if (z3) {
            this.f48154g.finishUpdate((ViewGroup) this);
        }
        Collections.sort(this.f48147c, f48118k0);
        if (z2) {
            int childCount = getChildCount();
            for (int i6 = 0; i6 < childCount; i6++) {
                LayoutParams layoutParams = (LayoutParams) getChildAt(i6).getLayoutParams();
                if (!layoutParams.f48185a) {
                    layoutParams.f48187c = 0.0f;
                }
            }
            m41295P(iMax, false, true);
            requestLayout();
        }
    }

    /* JADX INFO: renamed from: n */
    float m41308n(float f3) {
        return (float) Math.sin((f3 - 0.5f) * 0.47123894f);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f48139S = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        removeCallbacks(this.f48157h0);
        Scroller scroller = this.f48162l;
        if (scroller != null && !scroller.isFinished()) {
            this.f48162l.abortAnimation();
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        int i3;
        float f3;
        super.onDraw(canvas);
        if (this.f48165o <= 0 || this.f48166p == null || this.f48147c.size() <= 0 || this.f48154g == null) {
            return;
        }
        int scrollX = getScrollX();
        int width = getWidth();
        float f4 = width;
        float f5 = this.f48165o / f4;
        int i4 = 0;
        ItemInfo itemInfo = (ItemInfo) this.f48147c.get(0);
        float f6 = itemInfo.f48184e;
        int size = this.f48147c.size();
        int i5 = itemInfo.f48181b;
        int i6 = ((ItemInfo) this.f48147c.get(size - 1)).f48181b;
        while (i5 < i6) {
            while (true) {
                i3 = itemInfo.f48181b;
                if (i5 <= i3 || i4 >= size) {
                    break;
                }
                i4++;
                itemInfo = (ItemInfo) this.f48147c.get(i4);
            }
            if (i5 == i3) {
                float f7 = itemInfo.f48184e;
                float f8 = itemInfo.f48183d;
                f3 = (f7 + f8) * f4;
                f6 = f7 + f8 + f5;
            } else {
                float pageWidth = this.f48154g.getPageWidth(i5);
                f3 = (f6 + pageWidth) * f4;
                f6 += pageWidth + f5;
            }
            if (this.f48165o + f3 > scrollX) {
                this.f48166p.setBounds(Math.round(f3), this.f48167q, Math.round(this.f48165o + f3), this.f48168r);
                this.f48166p.draw(canvas);
            }
            if (f3 > scrollX + width) {
                return;
            }
            i5++;
            f5 = f5;
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction() & 255;
        if (action == 3 || action == 1) {
            m41273M();
            return false;
        }
        if (action != 0) {
            if (this.f48121A) {
                return true;
            }
            if (this.f48122B) {
                return false;
            }
        }
        if (action == 0) {
            float x2 = motionEvent.getX();
            this.f48128H = x2;
            this.f48126F = x2;
            float y2 = motionEvent.getY();
            this.f48129I = y2;
            this.f48127G = y2;
            this.f48130J = motionEvent.getPointerId(0);
            this.f48122B = false;
            this.f48163m = true;
            this.f48162l.computeScrollOffset();
            if (this.f48159i0 != 2 || Math.abs(this.f48162l.getFinalX() - this.f48162l.getCurrX()) <= this.f48135O) {
                m41277h(false);
                this.f48121A = false;
            } else {
                this.f48162l.abortAnimation();
                this.f48175y = false;
                m41290F();
                this.f48121A = true;
                m41272L(true);
                setScrollState(1);
            }
        } else if (action == 2) {
            int i3 = this.f48130J;
            if (i3 != -1) {
                int iFindPointerIndex = motionEvent.findPointerIndex(i3);
                float x3 = motionEvent.getX(iFindPointerIndex);
                float f3 = x3 - this.f48126F;
                float fAbs = Math.abs(f3);
                float y3 = motionEvent.getY(iFindPointerIndex);
                float fAbs2 = Math.abs(y3 - this.f48129I);
                if (f3 != 0.0f && !m41287y(this.f48126F, f3) && m41305f(this, false, (int) f3, (int) x3, (int) y3)) {
                    this.f48126F = x3;
                    this.f48127G = y3;
                    this.f48122B = true;
                    return false;
                }
                int i4 = this.f48125E;
                if (fAbs > i4 && fAbs * 0.5f > fAbs2) {
                    this.f48121A = true;
                    m41272L(true);
                    setScrollState(1);
                    float f4 = this.f48128H;
                    float f5 = this.f48125E;
                    this.f48126F = f3 > 0.0f ? f4 + f5 : f4 - f5;
                    this.f48127G = y3;
                    setScrollingCacheEnabled(true);
                } else if (fAbs2 > i4) {
                    this.f48122B = true;
                }
                if (this.f48121A && m41269E(x3)) {
                    ViewCompat.m27938m0(this);
                }
            }
        } else if (action == 6) {
            m41267A(motionEvent);
        }
        if (this.f48131K == null) {
            this.f48131K = VelocityTracker.obtain();
        }
        this.f48131K.addMovement(motionEvent);
        return this.f48121A;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0072  */
    /* JADX WARN: Code duplicated, block: B:24:0x0076  */
    /* JADX WARN: Code duplicated, block: B:26:0x007a  */
    /* JADX WARN: Code duplicated, block: B:27:0x007c  */
    /* JADX WARN: Code duplicated, block: B:29:0x008e  */
    /* JADX WARN: Code duplicated, block: B:30:0x0094  */
    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z2, int i3, int i4, int i5, int i6) {
        boolean z3;
        ItemInfo itemInfoM41311t;
        int iMax;
        int measuredWidth;
        int iMax2;
        int measuredHeight;
        int childCount = getChildCount();
        int i7 = i5 - i3;
        int i8 = i6 - i4;
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingRight = getPaddingRight();
        int paddingBottom = getPaddingBottom();
        int scrollX = getScrollX();
        int i9 = 0;
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if (childAt.getVisibility() != 8) {
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                if (layoutParams.f48185a) {
                    int i11 = layoutParams.f48186b;
                    int i12 = i11 & 7;
                    int i13 = i11 & InterfaceC13347c3.d.b.f99519j;
                    if (i12 != 1) {
                        if (i12 == 3) {
                            measuredWidth = childAt.getMeasuredWidth() + paddingLeft;
                        } else if (i12 != 5) {
                            measuredWidth = paddingLeft;
                        } else {
                            iMax = (i7 - paddingRight) - childAt.getMeasuredWidth();
                            paddingRight += childAt.getMeasuredWidth();
                        }
                        if (i13 != 16) {
                            if (i13 != 48) {
                                measuredHeight = childAt.getMeasuredHeight() + paddingTop;
                            } else if (i13 != 80) {
                                measuredHeight = paddingTop;
                            } else {
                                iMax2 = (i8 - paddingBottom) - childAt.getMeasuredHeight();
                                paddingBottom += childAt.getMeasuredHeight();
                            }
                            int i14 = paddingLeft + scrollX;
                            childAt.layout(i14, paddingTop, childAt.getMeasuredWidth() + i14, paddingTop + childAt.getMeasuredHeight());
                            i9++;
                            paddingTop = measuredHeight;
                            paddingLeft = measuredWidth;
                        } else {
                            iMax2 = Math.max((i8 - childAt.getMeasuredHeight()) / 2, paddingTop);
                        }
                        int i15 = iMax2;
                        measuredHeight = paddingTop;
                        paddingTop = i15;
                        int i16 = paddingLeft + scrollX;
                        childAt.layout(i16, paddingTop, childAt.getMeasuredWidth() + i16, paddingTop + childAt.getMeasuredHeight());
                        i9++;
                        paddingTop = measuredHeight;
                        paddingLeft = measuredWidth;
                    } else {
                        iMax = Math.max((i7 - childAt.getMeasuredWidth()) / 2, paddingLeft);
                    }
                    int i17 = iMax;
                    measuredWidth = paddingLeft;
                    paddingLeft = i17;
                    if (i13 != 16) {
                        if (i13 != 48) {
                            measuredHeight = childAt.getMeasuredHeight() + paddingTop;
                        } else if (i13 != 80) {
                            measuredHeight = paddingTop;
                        } else {
                            iMax2 = (i8 - paddingBottom) - childAt.getMeasuredHeight();
                            paddingBottom += childAt.getMeasuredHeight();
                        }
                        int i18 = paddingLeft + scrollX;
                        childAt.layout(i18, paddingTop, childAt.getMeasuredWidth() + i18, paddingTop + childAt.getMeasuredHeight());
                        i9++;
                        paddingTop = measuredHeight;
                        paddingLeft = measuredWidth;
                    } else {
                        iMax2 = Math.max((i8 - childAt.getMeasuredHeight()) / 2, paddingTop);
                    }
                    int i19 = iMax2;
                    measuredHeight = paddingTop;
                    paddingTop = i19;
                    int i110 = paddingLeft + scrollX;
                    childAt.layout(i110, paddingTop, childAt.getMeasuredWidth() + i110, paddingTop + childAt.getMeasuredHeight());
                    i9++;
                    paddingTop = measuredHeight;
                    paddingLeft = measuredWidth;
                }
            }
        }
        int i20 = (i7 - paddingLeft) - paddingRight;
        for (int i21 = 0; i21 < childCount; i21++) {
            View childAt2 = getChildAt(i21);
            if (childAt2.getVisibility() != 8) {
                LayoutParams layoutParams2 = (LayoutParams) childAt2.getLayoutParams();
                if (!layoutParams2.f48185a && (itemInfoM41311t = m41311t(childAt2)) != null) {
                    float f3 = i20;
                    int i22 = ((int) (itemInfoM41311t.f48184e * f3)) + paddingLeft;
                    if (layoutParams2.f48188d) {
                        layoutParams2.f48188d = false;
                        childAt2.measure(View.MeasureSpec.makeMeasureSpec((int) (f3 * layoutParams2.f48187c), 1073741824), View.MeasureSpec.makeMeasureSpec((i8 - paddingTop) - paddingBottom, 1073741824));
                    }
                    childAt2.layout(i22, paddingTop, childAt2.getMeasuredWidth() + i22, childAt2.getMeasuredHeight() + paddingTop);
                }
            }
        }
        this.f48167q = paddingTop;
        this.f48168r = i8 - paddingBottom;
        this.f48142V = i9;
        if (this.f48139S) {
            z3 = false;
            m41274N(this.f48156h, false, 0, false);
        } else {
            z3 = false;
        }
        this.f48139S = z3;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0081 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:34:0x0086  */
    /* JADX WARN: Code duplicated, block: B:35:0x0088  */
    /* JADX WARN: Code duplicated, block: B:38:0x008d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:40:0x0090  */
    /* JADX WARN: Code duplicated, block: B:41:0x0092  */
    /* JADX WARN: Code duplicated, block: B:44:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:45:0x00a7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:46:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:65:0x00ae A[SYNTHETIC] */
    @Override // android.view.View
    protected void onMeasure(int i3, int i4) {
        LayoutParams layoutParams;
        LayoutParams layoutParams2;
        int i5;
        int i6;
        int i7;
        setMeasuredDimension(View.getDefaultSize(0, i3), View.getDefaultSize(0, i4));
        int measuredWidth = getMeasuredWidth();
        this.f48124D = Math.min(measuredWidth / 10, this.f48123C);
        int paddingLeft = (measuredWidth - getPaddingLeft()) - getPaddingRight();
        int measuredHeight = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
        int childCount = getChildCount();
        int i8 = 0;
        while (true) {
            boolean z2 = true;
            int i9 = 1073741824;
            if (i8 >= childCount) {
                break;
            }
            View childAt = getChildAt(i8);
            if (childAt.getVisibility() != 8 && (layoutParams2 = (LayoutParams) childAt.getLayoutParams()) != null && layoutParams2.f48185a) {
                int i10 = layoutParams2.f48186b;
                int i11 = i10 & 7;
                int i12 = i10 & InterfaceC13347c3.d.b.f99519j;
                boolean z3 = i12 == 48 || i12 == 80;
                if (i11 != 3 && i11 != 5) {
                    z2 = false;
                }
                int i13 = Integer.MIN_VALUE;
                if (z3) {
                    i13 = 1073741824;
                } else {
                    i5 = z2 ? 1073741824 : Integer.MIN_VALUE;
                    i6 = ((ViewGroup.LayoutParams) layoutParams2).width;
                    if (i6 != -2) {
                        if (i6 == -1) {
                            i6 = paddingLeft;
                        }
                        i13 = 1073741824;
                    } else {
                        i6 = paddingLeft;
                    }
                    i7 = ((ViewGroup.LayoutParams) layoutParams2).height;
                    if (i7 != -2) {
                        i7 = measuredHeight;
                        i9 = i5;
                    } else if (i7 == -1) {
                        i7 = measuredHeight;
                    }
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i6, i13), View.MeasureSpec.makeMeasureSpec(i7, i9));
                    if (z3) {
                        measuredHeight -= childAt.getMeasuredHeight();
                    } else if (z2) {
                        paddingLeft -= childAt.getMeasuredWidth();
                    }
                }
                i6 = ((ViewGroup.LayoutParams) layoutParams2).width;
                if (i6 != -2) {
                    if (i6 == -1) {
                        i6 = paddingLeft;
                    }
                    i13 = 1073741824;
                } else {
                    i6 = paddingLeft;
                }
                i7 = ((ViewGroup.LayoutParams) layoutParams2).height;
                if (i7 != -2) {
                    i7 = measuredHeight;
                    i9 = i5;
                } else if (i7 == -1) {
                    i7 = measuredHeight;
                }
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i6, i13), View.MeasureSpec.makeMeasureSpec(i7, i9));
                if (z3) {
                    measuredHeight -= childAt.getMeasuredHeight();
                } else if (z2) {
                    paddingLeft -= childAt.getMeasuredWidth();
                }
            }
            i8++;
        }
        this.f48171u = View.MeasureSpec.makeMeasureSpec(paddingLeft, 1073741824);
        this.f48172v = View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824);
        this.f48173w = true;
        m41290F();
        this.f48173w = false;
        int childCount2 = getChildCount();
        for (int i14 = 0; i14 < childCount2; i14++) {
            View childAt2 = getChildAt(i14);
            if (childAt2.getVisibility() != 8 && ((layoutParams = (LayoutParams) childAt2.getLayoutParams()) == null || !layoutParams.f48185a)) {
                childAt2.measure(View.MeasureSpec.makeMeasureSpec((int) (paddingLeft * layoutParams.f48187c), 1073741824), this.f48172v);
            }
        }
    }

    @Override // android.view.ViewGroup
    protected boolean onRequestFocusInDescendants(int i3, Rect rect) {
        int i4;
        int i5;
        int i6;
        ItemInfo itemInfoM41311t;
        int childCount = getChildCount();
        if ((i3 & 2) != 0) {
            i5 = childCount;
            i4 = 0;
            i6 = 1;
        } else {
            i4 = childCount - 1;
            i5 = -1;
            i6 = -1;
        }
        while (i4 != i5) {
            View childAt = getChildAt(i4);
            if (childAt.getVisibility() == 0 && (itemInfoM41311t = m41311t(childAt)) != null && itemInfoM41311t.f48181b == this.f48156h && childAt.requestFocus(i3, rect)) {
                return true;
            }
            i4 += i6;
        }
        return false;
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.m28827c());
        PagerAdapter pagerAdapter = this.f48154g;
        if (pagerAdapter != null) {
            pagerAdapter.restoreState(savedState.f48194f, savedState.f48195g);
            m41295P(savedState.f48193d, false, true);
        } else {
            this.f48158i = savedState.f48193d;
            this.f48160j = savedState.f48194f;
            this.f48161k = savedState.f48195g;
        }
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f48193d = this.f48156h;
        PagerAdapter pagerAdapter = this.f48154g;
        if (pagerAdapter != null) {
            savedState.f48194f = pagerAdapter.saveState();
        }
        return savedState;
    }

    @Override // android.view.View
    protected void onSizeChanged(int i3, int i4, int i5, int i6) {
        super.onSizeChanged(i3, i4, i5, i6);
        if (i3 != i5) {
            int i7 = this.f48165o;
            m41270H(i3, i5, i7, i7);
        }
    }

    /* JADX WARN: Code duplicated, block: B:53:0x00dc  */
    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        PagerAdapter pagerAdapter;
        if (this.f48136P) {
            return true;
        }
        boolean zM41273M = false;
        if ((motionEvent.getAction() == 0 && motionEvent.getEdgeFlags() != 0) || (pagerAdapter = this.f48154g) == null || pagerAdapter.getCount() == 0) {
            return false;
        }
        if (this.f48131K == null) {
            this.f48131K = VelocityTracker.obtain();
        }
        this.f48131K.addMovement(motionEvent);
        int action = motionEvent.getAction() & 255;
        if (action == 0) {
            this.f48162l.abortAnimation();
            this.f48175y = false;
            m41290F();
            float x2 = motionEvent.getX();
            this.f48128H = x2;
            this.f48126F = x2;
            float y2 = motionEvent.getY();
            this.f48129I = y2;
            this.f48127G = y2;
            this.f48130J = motionEvent.getPointerId(0);
        } else if (action != 1) {
            if (action != 2) {
                if (action != 3) {
                    if (action == 5) {
                        int actionIndex = motionEvent.getActionIndex();
                        this.f48126F = motionEvent.getX(actionIndex);
                        this.f48130J = motionEvent.getPointerId(actionIndex);
                    } else if (action == 6) {
                        m41267A(motionEvent);
                        this.f48126F = motionEvent.getX(motionEvent.findPointerIndex(this.f48130J));
                    }
                } else if (this.f48121A) {
                    m41274N(this.f48156h, true, 0, false);
                    zM41273M = m41273M();
                }
            } else if (!this.f48121A) {
                int iFindPointerIndex = motionEvent.findPointerIndex(this.f48130J);
                if (iFindPointerIndex == -1) {
                    zM41273M = m41273M();
                } else {
                    float x3 = motionEvent.getX(iFindPointerIndex);
                    float fAbs = Math.abs(x3 - this.f48126F);
                    float y3 = motionEvent.getY(iFindPointerIndex);
                    float fAbs2 = Math.abs(y3 - this.f48127G);
                    if (fAbs > this.f48125E && fAbs > fAbs2) {
                        this.f48121A = true;
                        m41272L(true);
                        float f3 = this.f48128H;
                        this.f48126F = x3 - f3 > 0.0f ? f3 + this.f48125E : f3 - this.f48125E;
                        this.f48127G = y3;
                        setScrollState(1);
                        setScrollingCacheEnabled(true);
                        ViewParent parent = getParent();
                        if (parent != null) {
                            parent.requestDisallowInterceptTouchEvent(true);
                        }
                    }
                    if (this.f48121A) {
                        zM41273M = m41269E(motionEvent.getX(motionEvent.findPointerIndex(this.f48130J)));
                    }
                }
            } else if (this.f48121A) {
                zM41273M = m41269E(motionEvent.getX(motionEvent.findPointerIndex(this.f48130J)));
            }
        } else if (this.f48121A) {
            VelocityTracker velocityTracker = this.f48131K;
            velocityTracker.computeCurrentVelocity(1000, this.f48133M);
            int xVelocity = (int) velocityTracker.getXVelocity(this.f48130J);
            this.f48175y = true;
            int clientWidth = getClientWidth();
            int scrollX = getScrollX();
            ItemInfo itemInfoM41285u = m41285u();
            float f4 = clientWidth;
            m41296Q(m41278j(itemInfoM41285u.f48181b, ((scrollX / f4) - itemInfoM41285u.f48184e) / (itemInfoM41285u.f48183d + (this.f48165o / f4)), xVelocity, (int) (motionEvent.getX(motionEvent.findPointerIndex(this.f48130J)) - this.f48128H)), true, true, xVelocity);
            zM41273M = m41273M();
        }
        if (zM41273M) {
            ViewCompat.m27938m0(this);
        }
        return true;
    }

    /* JADX INFO: renamed from: q */
    public boolean m41309q(KeyEvent keyEvent) {
        if (keyEvent.getAction() == 0) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode == 21) {
                return keyEvent.hasModifiers(2) ? m41288B() : m41304d(17);
            }
            if (keyCode == 22) {
                return keyEvent.hasModifiers(2) ? m41289C() : m41304d(66);
            }
            if (keyCode == 61) {
                if (keyEvent.hasNoModifiers()) {
                    return m41304d(2);
                }
                if (keyEvent.hasModifiers(1)) {
                    return m41304d(1);
                }
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        if (this.f48173w) {
            removeViewInLayout(view);
        } else {
            super.removeView(view);
        }
    }

    /* JADX INFO: renamed from: s */
    ItemInfo m41310s(View view) {
        while (true) {
            Object parent = view.getParent();
            if (parent == this) {
                return m41311t(view);
            }
            if (parent == null || !(parent instanceof View)) {
                return null;
            }
            view = (View) parent;
        }
    }

    public void setAdapter(@Nullable PagerAdapter pagerAdapter) {
        PagerAdapter pagerAdapter2 = this.f48154g;
        if (pagerAdapter2 != null) {
            pagerAdapter2.setViewPagerObserver(null);
            this.f48154g.startUpdate((ViewGroup) this);
            for (int i3 = 0; i3 < this.f48147c.size(); i3++) {
                ItemInfo itemInfo = (ItemInfo) this.f48147c.get(i3);
                this.f48154g.destroyItem((ViewGroup) this, itemInfo.f48181b, itemInfo.f48180a);
            }
            this.f48154g.finishUpdate((ViewGroup) this);
            this.f48147c.clear();
            m41271I();
            this.f48156h = 0;
            scrollTo(0, 0);
        }
        PagerAdapter pagerAdapter3 = this.f48154g;
        this.f48154g = pagerAdapter;
        this.f48145b = 0;
        if (pagerAdapter != null) {
            if (this.f48164n == null) {
                this.f48164n = new PagerObserver();
            }
            this.f48154g.setViewPagerObserver(this.f48164n);
            this.f48175y = false;
            boolean z2 = this.f48139S;
            this.f48139S = true;
            this.f48145b = this.f48154g.getCount();
            if (this.f48158i >= 0) {
                this.f48154g.restoreState(this.f48160j, this.f48161k);
                m41295P(this.f48158i, false, true);
                this.f48158i = -1;
                this.f48160j = null;
                this.f48161k = null;
            } else if (z2) {
                requestLayout();
            } else {
                m41290F();
            }
        }
        List list = this.f48148c0;
        if (list == null || list.isEmpty()) {
            return;
        }
        int size = this.f48148c0.size();
        for (int i4 = 0; i4 < size; i4++) {
            ((OnAdapterChangeListener) this.f48148c0.get(i4)).mo41263a(this, pagerAdapter3, pagerAdapter);
        }
    }

    public void setCurrentItem(int i3) {
        this.f48175y = false;
        m41295P(i3, !this.f48139S, false);
    }

    public void setOffscreenPageLimit(int i3) {
        if (i3 < 1) {
            Log.w("ViewPager", "Requested offscreen page limit " + i3 + " too small; defaulting to 1");
            i3 = 1;
        }
        if (i3 != this.f48176z) {
            this.f48176z = i3;
            m41290F();
        }
    }

    @Deprecated
    public void setOnPageChangeListener(OnPageChangeListener onPageChangeListener) {
        this.f48144a0 = onPageChangeListener;
    }

    public void setPageMargin(int i3) {
        int i4 = this.f48165o;
        this.f48165o = i3;
        int width = getWidth();
        m41270H(width, width, i3, i4);
        requestLayout();
    }

    public void setPageMarginDrawable(@DrawableRes int i3) {
        setPageMarginDrawable(ContextCompat.getDrawable(getContext(), i3));
    }

    public void setPageMarginDrawable(@Nullable Drawable drawable) {
        this.f48166p = drawable;
        if (drawable != null) {
            refreshDrawableState();
        }
        setWillNotDraw(drawable == null);
        invalidate();
    }

    void setScrollState(int i3) {
        if (this.f48159i0 == i3) {
            return;
        }
        this.f48159i0 = i3;
        if (this.f48150d0 != null) {
            m41282o(i3 != 0);
        }
        m41281m(i3);
    }

    /* JADX INFO: renamed from: t */
    ItemInfo m41311t(View view) {
        for (int i3 = 0; i3 < this.f48147c.size(); i3++) {
            ItemInfo itemInfo = (ItemInfo) this.f48147c.get(i3);
            if (this.f48154g.isViewFromObject(view, itemInfo.f48180a)) {
                return itemInfo;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: v */
    ItemInfo m41312v(int i3) {
        for (int i4 = 0; i4 < this.f48147c.size(); i4++) {
            ItemInfo itemInfo = (ItemInfo) this.f48147c.get(i4);
            if (itemInfo.f48181b == i3) {
                return itemInfo;
            }
        }
        return null;
    }

    @Override // android.view.View
    protected boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f48166p;
    }

    /* JADX INFO: renamed from: w */
    void m41313w() {
        setWillNotDraw(false);
        setDescendantFocusability(262144);
        setFocusable(true);
        Context context = getContext();
        this.f48162l = new Scroller(context, f48119l0);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        float f3 = context.getResources().getDisplayMetrics().density;
        this.f48125E = viewConfiguration.getScaledPagingTouchSlop();
        this.f48132L = (int) (400.0f * f3);
        this.f48133M = viewConfiguration.getScaledMaximumFlingVelocity();
        this.f48137Q = new EdgeEffect(context);
        this.f48138R = new EdgeEffect(context);
        this.f48134N = (int) (25.0f * f3);
        this.f48135O = (int) (2.0f * f3);
        this.f48123C = (int) (f3 * 16.0f);
        ViewCompat.m27958w0(this, new MyAccessibilityDelegate());
        if (ViewCompat.m27866D(this) == 0) {
            ViewCompat.m27873G0(this, 1);
        }
        ViewCompat.m27887N0(this, new OnApplyWindowInsetsListener() { // from class: androidx.viewpager.widget.ViewPager.4

            /* JADX INFO: renamed from: b */
            private final Rect f48178b = new Rect();

            @Override // androidx.core.view.OnApplyWindowInsetsListener
            /* JADX INFO: renamed from: a */
            public WindowInsetsCompat mo721a(View view, WindowInsetsCompat windowInsetsCompat) {
                WindowInsetsCompat windowInsetsCompatM27928h0 = ViewCompat.m27928h0(view, windowInsetsCompat);
                if (windowInsetsCompatM27928h0.m28200q()) {
                    return windowInsetsCompatM27928h0;
                }
                Rect rect = this.f48178b;
                rect.left = windowInsetsCompatM27928h0.m28195k();
                rect.top = windowInsetsCompatM27928h0.m28197m();
                rect.right = windowInsetsCompatM27928h0.m28196l();
                rect.bottom = windowInsetsCompatM27928h0.m28194j();
                int childCount = ViewPager.this.getChildCount();
                for (int i3 = 0; i3 < childCount; i3++) {
                    WindowInsetsCompat windowInsetsCompatM27931j = ViewCompat.m27931j(ViewPager.this.getChildAt(i3), windowInsetsCompatM27928h0);
                    rect.left = Math.min(windowInsetsCompatM27931j.m28195k(), rect.left);
                    rect.top = Math.min(windowInsetsCompatM27931j.m28197m(), rect.top);
                    rect.right = Math.min(windowInsetsCompatM27931j.m28196l(), rect.right);
                    rect.bottom = Math.min(windowInsetsCompatM27931j.m28194j(), rect.bottom);
                }
                return windowInsetsCompatM27928h0.m28202s(rect.left, rect.top, rect.right, rect.bottom);
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0065  */
    /* JADX INFO: renamed from: z */
    protected void m41314z(int i3, float f3, int i4) {
        int iMax;
        int width;
        int left;
        if (this.f48142V > 0) {
            int scrollX = getScrollX();
            int paddingLeft = getPaddingLeft();
            int paddingRight = getPaddingRight();
            int width2 = getWidth();
            int childCount = getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                View childAt = getChildAt(i5);
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                if (layoutParams.f48185a) {
                    int i6 = layoutParams.f48186b & 7;
                    if (i6 != 1) {
                        if (i6 == 3) {
                            width = childAt.getWidth() + paddingLeft;
                        } else if (i6 != 5) {
                            width = paddingLeft;
                        } else {
                            iMax = (width2 - paddingRight) - childAt.getMeasuredWidth();
                            paddingRight += childAt.getMeasuredWidth();
                        }
                        left = (paddingLeft + scrollX) - childAt.getLeft();
                        if (left != 0) {
                            childAt.offsetLeftAndRight(left);
                        }
                        paddingLeft = width;
                    } else {
                        iMax = Math.max((width2 - childAt.getMeasuredWidth()) / 2, paddingLeft);
                    }
                    int i7 = iMax;
                    width = paddingLeft;
                    paddingLeft = i7;
                    left = (paddingLeft + scrollX) - childAt.getLeft();
                    if (left != 0) {
                        childAt.offsetLeftAndRight(left);
                    }
                    paddingLeft = width;
                }
            }
        }
        m41279k(i3, f3, i4);
        if (this.f48150d0 != null) {
            int scrollX2 = getScrollX();
            int childCount2 = getChildCount();
            for (int i8 = 0; i8 < childCount2; i8++) {
                View childAt2 = getChildAt(i8);
                if (!((LayoutParams) childAt2.getLayoutParams()).f48185a) {
                    this.f48150d0.mo41317a(childAt2, (childAt2.getLeft() - scrollX2) / getClientWidth());
                }
            }
        }
        this.f48141U = true;
    }
}
