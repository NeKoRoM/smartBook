package androidx.viewpager2.widget;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.view.accessibility.AccessibilityViewCommand;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.PagerSnapHelper;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.adapter.StatefulAdapter;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import okio.Segment;

/* JADX INFO: loaded from: classes2.dex */
public final class ViewPager2 extends ViewGroup {

    /* JADX INFO: renamed from: w */
    static boolean f48254w = true;

    /* JADX INFO: renamed from: b */
    private final Rect f48255b;

    /* JADX INFO: renamed from: c */
    private final Rect f48256c;

    /* JADX INFO: renamed from: d */
    private CompositeOnPageChangeCallback f48257d;

    /* JADX INFO: renamed from: f */
    int f48258f;

    /* JADX INFO: renamed from: g */
    boolean f48259g;

    /* JADX INFO: renamed from: h */
    private RecyclerView.AdapterDataObserver f48260h;

    /* JADX INFO: renamed from: i */
    LinearLayoutManager f48261i;

    /* JADX INFO: renamed from: j */
    private int f48262j;

    /* JADX INFO: renamed from: k */
    private Parcelable f48263k;

    /* JADX INFO: renamed from: l */
    RecyclerView f48264l;

    /* JADX INFO: renamed from: m */
    private PagerSnapHelper f48265m;

    /* JADX INFO: renamed from: n */
    ScrollEventAdapter f48266n;

    /* JADX INFO: renamed from: o */
    private CompositeOnPageChangeCallback f48267o;

    /* JADX INFO: renamed from: p */
    private FakeDrag f48268p;

    /* JADX INFO: renamed from: q */
    private PageTransformerAdapter f48269q;

    /* JADX INFO: renamed from: r */
    private RecyclerView.ItemAnimator f48270r;

    /* JADX INFO: renamed from: s */
    private boolean f48271s;

    /* JADX INFO: renamed from: t */
    private boolean f48272t;

    /* JADX INFO: renamed from: u */
    private int f48273u;

    /* JADX INFO: renamed from: v */
    AccessibilityProvider f48274v;

    /* JADX INFO: loaded from: classes12.dex */
    private abstract class AccessibilityProvider {
        private AccessibilityProvider() {
        }

        /* JADX INFO: renamed from: a */
        boolean mo41405a() {
            return false;
        }

        /* JADX INFO: renamed from: b */
        boolean mo41406b(int i3) {
            return false;
        }

        /* JADX INFO: renamed from: c */
        boolean mo41407c(int i3, Bundle bundle) {
            return false;
        }

        /* JADX INFO: renamed from: d */
        boolean mo41408d() {
            return false;
        }

        /* JADX INFO: renamed from: e */
        void mo41409e(RecyclerView.Adapter adapter) {
        }

        /* JADX INFO: renamed from: f */
        void mo41410f(RecyclerView.Adapter adapter) {
        }

        /* JADX INFO: renamed from: g */
        String mo41411g() {
            throw new IllegalStateException("Not implemented.");
        }

        /* JADX INFO: renamed from: h */
        void mo41412h(CompositeOnPageChangeCallback compositeOnPageChangeCallback, RecyclerView recyclerView) {
        }

        /* JADX INFO: renamed from: i */
        void mo41413i(AccessibilityNodeInfo accessibilityNodeInfo) {
        }

        /* JADX INFO: renamed from: j */
        void mo41414j(AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        }

        /* JADX INFO: renamed from: k */
        void mo41415k(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        }

        /* JADX INFO: renamed from: l */
        boolean mo41416l(int i3) {
            throw new IllegalStateException("Not implemented.");
        }

        /* JADX INFO: renamed from: m */
        boolean mo41417m(int i3, Bundle bundle) {
            throw new IllegalStateException("Not implemented.");
        }

        /* JADX INFO: renamed from: n */
        void mo41418n() {
        }

        /* JADX INFO: renamed from: o */
        CharSequence mo41419o() {
            throw new IllegalStateException("Not implemented.");
        }

        /* JADX INFO: renamed from: p */
        void mo41420p(AccessibilityEvent accessibilityEvent) {
        }

        /* JADX INFO: renamed from: q */
        void mo41421q() {
        }

        /* JADX INFO: renamed from: r */
        void mo41422r() {
        }

        /* JADX INFO: renamed from: s */
        void mo41423s() {
        }

        /* JADX INFO: renamed from: t */
        void mo41424t() {
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    class BasicAccessibilityProvider extends AccessibilityProvider {
        BasicAccessibilityProvider() {
            super();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AccessibilityProvider
        /* JADX INFO: renamed from: b */
        public boolean mo41406b(int i3) {
            return (i3 == 8192 || i3 == 4096) && !ViewPager2.this.m41397f();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AccessibilityProvider
        /* JADX INFO: renamed from: d */
        public boolean mo41408d() {
            return true;
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AccessibilityProvider
        /* JADX INFO: renamed from: j */
        public void mo41414j(AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            if (ViewPager2.this.m41397f()) {
                return;
            }
            accessibilityNodeInfoCompat.m28368f0(AccessibilityNodeInfoCompat.AccessibilityActionCompat.f36143r);
            accessibilityNodeInfoCompat.m28368f0(AccessibilityNodeInfoCompat.AccessibilityActionCompat.f36142q);
            accessibilityNodeInfoCompat.m28339R0(false);
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AccessibilityProvider
        /* JADX INFO: renamed from: l */
        public boolean mo41416l(int i3) {
            if (mo41406b(i3)) {
                return false;
            }
            throw new IllegalStateException();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AccessibilityProvider
        /* JADX INFO: renamed from: o */
        public CharSequence mo41419o() {
            if (mo41408d()) {
                return "androidx.viewpager.widget.ViewPager";
            }
            throw new IllegalStateException();
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    private static abstract class DataSetChangeObserver extends RecyclerView.AdapterDataObserver {
        private DataSetChangeObserver() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public abstract void onChanged();

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public final void onItemRangeChanged(int i3, int i4) {
            onChanged();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public final void onItemRangeChanged(int i3, int i4, Object obj) {
            onChanged();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public final void onItemRangeInserted(int i3, int i4) {
            onChanged();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public final void onItemRangeMoved(int i3, int i4, int i5) {
            onChanged();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public final void onItemRangeRemoved(int i3, int i4) {
            onChanged();
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    private class LinearLayoutManagerImpl extends LinearLayoutManager {
        LinearLayoutManagerImpl(Context context) {
            super(context);
        }

        @Override // androidx.recyclerview.widget.LinearLayoutManager
        protected void calculateExtraLayoutSpace(RecyclerView.State state, int[] iArr) {
            int offscreenPageLimit = ViewPager2.this.getOffscreenPageLimit();
            if (offscreenPageLimit == -1) {
                super.calculateExtraLayoutSpace(state, iArr);
                return;
            }
            int pageSize = ViewPager2.this.getPageSize() * offscreenPageLimit;
            iArr[0] = pageSize;
            iArr[1] = pageSize;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
        public void onInitializeAccessibilityNodeInfo(RecyclerView.Recycler recycler, RecyclerView.State state, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            super.onInitializeAccessibilityNodeInfo(recycler, state, accessibilityNodeInfoCompat);
            ViewPager2.this.f48274v.mo41414j(accessibilityNodeInfoCompat);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
        public void onInitializeAccessibilityNodeInfoForItem(RecyclerView.Recycler recycler, RecyclerView.State state, View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            ViewPager2.this.f48274v.mo41415k(view, accessibilityNodeInfoCompat);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
        public boolean performAccessibilityAction(RecyclerView.Recycler recycler, RecyclerView.State state, int i3, Bundle bundle) {
            return ViewPager2.this.f48274v.mo41406b(i3) ? ViewPager2.this.f48274v.mo41416l(i3) : super.performAccessibilityAction(recycler, state, i3, bundle);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
        public boolean requestChildRectangleOnScreen(RecyclerView recyclerView, View view, Rect rect, boolean z2, boolean z3) {
            return false;
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    @IntRange
    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface OffscreenPageLimit {
    }

    /* JADX INFO: loaded from: classes11.dex */
    public static abstract class OnPageChangeCallback {
        public void onPageScrollStateChanged(int i3) {
        }

        public void onPageScrolled(int i3, float f3, @Px int i4) {
        }

        public void onPageSelected(int i3) {
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface Orientation {
    }

    /* JADX INFO: loaded from: classes11.dex */
    class PageAwareAccessibilityProvider extends AccessibilityProvider {

        /* JADX INFO: renamed from: b */
        private final AccessibilityViewCommand f48282b;

        /* JADX INFO: renamed from: c */
        private final AccessibilityViewCommand f48283c;

        /* JADX INFO: renamed from: d */
        private RecyclerView.AdapterDataObserver f48284d;

        PageAwareAccessibilityProvider() {
            super();
            this.f48282b = new AccessibilityViewCommand() { // from class: androidx.viewpager2.widget.ViewPager2.PageAwareAccessibilityProvider.1
                @Override // androidx.core.view.accessibility.AccessibilityViewCommand
                /* JADX INFO: renamed from: a */
                public boolean mo28441a(View view, AccessibilityViewCommand.CommandArguments commandArguments) {
                    PageAwareAccessibilityProvider.this.m41428x(((ViewPager2) view).getCurrentItem() + 1);
                    return true;
                }
            };
            this.f48283c = new AccessibilityViewCommand() { // from class: androidx.viewpager2.widget.ViewPager2.PageAwareAccessibilityProvider.2
                @Override // androidx.core.view.accessibility.AccessibilityViewCommand
                /* JADX INFO: renamed from: a */
                public boolean mo28441a(View view, AccessibilityViewCommand.CommandArguments commandArguments) {
                    PageAwareAccessibilityProvider.this.m41428x(((ViewPager2) view).getCurrentItem() - 1);
                    return true;
                }
            };
        }

        /* JADX INFO: renamed from: u */
        private void m41425u(AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            int itemCount;
            int itemCount2;
            if (ViewPager2.this.getAdapter() != null) {
                itemCount2 = 1;
                if (ViewPager2.this.getOrientation() == 1) {
                    itemCount2 = ViewPager2.this.getAdapter().getItemCount();
                    itemCount = 1;
                } else {
                    itemCount = ViewPager2.this.getAdapter().getItemCount();
                }
            } else {
                itemCount = 0;
                itemCount2 = 0;
            }
            accessibilityNodeInfoCompat.m28386r0(AccessibilityNodeInfoCompat.CollectionInfoCompat.m28433b(itemCount2, itemCount, false, 0));
        }

        /* JADX INFO: renamed from: v */
        private void m41426v(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            accessibilityNodeInfoCompat.m28388s0(AccessibilityNodeInfoCompat.CollectionItemInfoCompat.m28434a(ViewPager2.this.getOrientation() == 1 ? ViewPager2.this.f48261i.getPosition(view) : 0, 1, ViewPager2.this.getOrientation() == 0 ? ViewPager2.this.f48261i.getPosition(view) : 0, 1, false, false));
        }

        /* JADX INFO: renamed from: w */
        private void m41427w(AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            int itemCount;
            RecyclerView.Adapter adapter = ViewPager2.this.getAdapter();
            if (adapter == null || (itemCount = adapter.getItemCount()) == 0 || !ViewPager2.this.m41397f()) {
                return;
            }
            if (ViewPager2.this.f48258f > 0) {
                accessibilityNodeInfoCompat.m28356a(Segment.SIZE);
            }
            if (ViewPager2.this.f48258f < itemCount - 1) {
                accessibilityNodeInfoCompat.m28356a(4096);
            }
            accessibilityNodeInfoCompat.m28339R0(true);
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AccessibilityProvider
        /* JADX INFO: renamed from: a */
        public boolean mo41405a() {
            return true;
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AccessibilityProvider
        /* JADX INFO: renamed from: c */
        public boolean mo41407c(int i3, Bundle bundle) {
            return i3 == 8192 || i3 == 4096;
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AccessibilityProvider
        /* JADX INFO: renamed from: e */
        public void mo41409e(RecyclerView.Adapter adapter) {
            m41429y();
            if (adapter != null) {
                adapter.registerAdapterDataObserver(this.f48284d);
            }
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AccessibilityProvider
        /* JADX INFO: renamed from: f */
        public void mo41410f(RecyclerView.Adapter adapter) {
            if (adapter != null) {
                adapter.unregisterAdapterDataObserver(this.f48284d);
            }
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AccessibilityProvider
        /* JADX INFO: renamed from: g */
        public String mo41411g() {
            if (mo41405a()) {
                return "androidx.viewpager.widget.ViewPager";
            }
            throw new IllegalStateException();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AccessibilityProvider
        /* JADX INFO: renamed from: h */
        public void mo41412h(CompositeOnPageChangeCallback compositeOnPageChangeCallback, RecyclerView recyclerView) {
            ViewCompat.m27873G0(recyclerView, 2);
            this.f48284d = new DataSetChangeObserver() { // from class: androidx.viewpager2.widget.ViewPager2.PageAwareAccessibilityProvider.3
                @Override // androidx.viewpager2.widget.ViewPager2.DataSetChangeObserver, androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
                public void onChanged() {
                    PageAwareAccessibilityProvider.this.m41429y();
                }
            };
            if (ViewCompat.m27866D(ViewPager2.this) == 0) {
                ViewCompat.m27873G0(ViewPager2.this, 1);
            }
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AccessibilityProvider
        /* JADX INFO: renamed from: i */
        public void mo41413i(AccessibilityNodeInfo accessibilityNodeInfo) {
            AccessibilityNodeInfoCompat accessibilityNodeInfoCompatM28299g1 = AccessibilityNodeInfoCompat.m28299g1(accessibilityNodeInfo);
            m41425u(accessibilityNodeInfoCompatM28299g1);
            m41427w(accessibilityNodeInfoCompatM28299g1);
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AccessibilityProvider
        /* JADX INFO: renamed from: k */
        void mo41415k(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            m41426v(view, accessibilityNodeInfoCompat);
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AccessibilityProvider
        /* JADX INFO: renamed from: m */
        public boolean mo41417m(int i3, Bundle bundle) {
            if (!mo41407c(i3, bundle)) {
                throw new IllegalStateException();
            }
            m41428x(i3 == 8192 ? ViewPager2.this.getCurrentItem() - 1 : ViewPager2.this.getCurrentItem() + 1);
            return true;
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AccessibilityProvider
        /* JADX INFO: renamed from: n */
        public void mo41418n() {
            m41429y();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AccessibilityProvider
        /* JADX INFO: renamed from: p */
        public void mo41420p(AccessibilityEvent accessibilityEvent) {
            accessibilityEvent.setSource(ViewPager2.this);
            accessibilityEvent.setClassName(mo41411g());
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AccessibilityProvider
        /* JADX INFO: renamed from: q */
        public void mo41421q() {
            m41429y();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AccessibilityProvider
        /* JADX INFO: renamed from: r */
        public void mo41422r() {
            m41429y();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AccessibilityProvider
        /* JADX INFO: renamed from: s */
        public void mo41423s() {
            m41429y();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AccessibilityProvider
        /* JADX INFO: renamed from: t */
        public void mo41424t() {
            m41429y();
        }

        /* JADX INFO: renamed from: x */
        void m41428x(int i3) {
            if (ViewPager2.this.m41397f()) {
                ViewPager2.this.m41402m(i3, true);
            }
        }

        /* JADX INFO: renamed from: y */
        void m41429y() {
            int itemCount;
            ViewPager2 viewPager2 = ViewPager2.this;
            int i3 = R.id.accessibilityActionPageLeft;
            ViewCompat.m27944p0(viewPager2, R.id.accessibilityActionPageLeft);
            ViewCompat.m27944p0(viewPager2, R.id.accessibilityActionPageRight);
            ViewCompat.m27944p0(viewPager2, R.id.accessibilityActionPageUp);
            ViewCompat.m27944p0(viewPager2, R.id.accessibilityActionPageDown);
            if (ViewPager2.this.getAdapter() == null || (itemCount = ViewPager2.this.getAdapter().getItemCount()) == 0 || !ViewPager2.this.m41397f()) {
                return;
            }
            if (ViewPager2.this.getOrientation() != 0) {
                if (ViewPager2.this.f48258f < itemCount - 1) {
                    ViewCompat.m27948r0(viewPager2, new AccessibilityNodeInfoCompat.AccessibilityActionCompat(R.id.accessibilityActionPageDown, null), null, this.f48282b);
                }
                if (ViewPager2.this.f48258f > 0) {
                    ViewCompat.m27948r0(viewPager2, new AccessibilityNodeInfoCompat.AccessibilityActionCompat(R.id.accessibilityActionPageUp, null), null, this.f48283c);
                    return;
                }
                return;
            }
            boolean zM41396e = ViewPager2.this.m41396e();
            int i4 = zM41396e ? R.id.accessibilityActionPageLeft : R.id.accessibilityActionPageRight;
            if (zM41396e) {
                i3 = R.id.accessibilityActionPageRight;
            }
            if (ViewPager2.this.f48258f < itemCount - 1) {
                ViewCompat.m27948r0(viewPager2, new AccessibilityNodeInfoCompat.AccessibilityActionCompat(i4, null), null, this.f48282b);
            }
            if (ViewPager2.this.f48258f > 0) {
                ViewCompat.m27948r0(viewPager2, new AccessibilityNodeInfoCompat.AccessibilityActionCompat(i3, null), null, this.f48283c);
            }
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    public interface PageTransformer {
        /* JADX INFO: renamed from: a */
        void mo41367a(View view, float f3);
    }

    private class PagerSnapHelperImpl extends PagerSnapHelper {
        PagerSnapHelperImpl() {
        }

        @Override // androidx.recyclerview.widget.PagerSnapHelper, androidx.recyclerview.widget.SnapHelper
        public View findSnapView(RecyclerView.LayoutManager layoutManager) {
            if (ViewPager2.this.m41395d()) {
                return null;
            }
            return super.findSnapView(layoutManager);
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    private class RecyclerViewImpl extends RecyclerView {
        RecyclerViewImpl(Context context) {
            super(context);
        }

        @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
        public CharSequence getAccessibilityClassName() {
            return ViewPager2.this.f48274v.mo41408d() ? ViewPager2.this.f48274v.mo41419o() : super.getAccessibilityClassName();
        }

        @Override // android.view.View
        public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
            super.onInitializeAccessibilityEvent(accessibilityEvent);
            accessibilityEvent.setFromIndex(ViewPager2.this.f48258f);
            accessibilityEvent.setToIndex(ViewPager2.this.f48258f);
            ViewPager2.this.f48274v.mo41420p(accessibilityEvent);
        }

        @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
        public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
            return ViewPager2.this.m41397f() && super.onInterceptTouchEvent(motionEvent);
        }

        @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
        public boolean onTouchEvent(MotionEvent motionEvent) {
            return ViewPager2.this.m41397f() && super.onTouchEvent(motionEvent);
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.ClassLoaderCreator<SavedState>() { // from class: androidx.viewpager2.widget.ViewPager2.SavedState.1
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return createFromParcel(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return Build.VERSION.SDK_INT >= 24 ? new SavedState(parcel, classLoader) : new SavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i3) {
                return new SavedState[i3];
            }
        };

        /* JADX INFO: renamed from: b */
        int f48291b;

        /* JADX INFO: renamed from: c */
        int f48292c;

        /* JADX INFO: renamed from: d */
        Parcelable f48293d;

        SavedState(Parcel parcel) {
            super(parcel);
            m41430a(parcel, null);
        }

        SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            m41430a(parcel, classLoader);
        }

        SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        /* JADX INFO: renamed from: a */
        private void m41430a(Parcel parcel, ClassLoader classLoader) {
            this.f48291b = parcel.readInt();
            this.f48292c = parcel.readInt();
            this.f48293d = parcel.readParcelable(classLoader);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i3) {
            super.writeToParcel(parcel, i3);
            parcel.writeInt(this.f48291b);
            parcel.writeInt(this.f48292c);
            parcel.writeParcelable(this.f48293d, i3);
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface ScrollState {
    }

    private static class SmoothScrollToPosition implements Runnable {

        /* JADX INFO: renamed from: b */
        private final int f48294b;

        /* JADX INFO: renamed from: c */
        private final RecyclerView f48295c;

        SmoothScrollToPosition(int i3, RecyclerView recyclerView) {
            this.f48294b = i3;
            this.f48295c = recyclerView;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f48295c.smoothScrollToPosition(this.f48294b);
        }
    }

    public ViewPager2(Context context) {
        super(context);
        this.f48255b = new Rect();
        this.f48256c = new Rect();
        this.f48257d = new CompositeOnPageChangeCallback(3);
        this.f48259g = false;
        this.f48260h = new DataSetChangeObserver() { // from class: androidx.viewpager2.widget.ViewPager2.1
            @Override // androidx.viewpager2.widget.ViewPager2.DataSetChangeObserver, androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public void onChanged() {
                ViewPager2 viewPager2 = ViewPager2.this;
                viewPager2.f48259g = true;
                viewPager2.f48266n.m41384j();
            }
        };
        this.f48262j = -1;
        this.f48270r = null;
        this.f48271s = false;
        this.f48272t = true;
        this.f48273u = -1;
        m41389c(context, null);
    }

    public ViewPager2(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f48255b = new Rect();
        this.f48256c = new Rect();
        this.f48257d = new CompositeOnPageChangeCallback(3);
        this.f48259g = false;
        this.f48260h = new DataSetChangeObserver() { // from class: androidx.viewpager2.widget.ViewPager2.1
            @Override // androidx.viewpager2.widget.ViewPager2.DataSetChangeObserver, androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public void onChanged() {
                ViewPager2 viewPager2 = ViewPager2.this;
                viewPager2.f48259g = true;
                viewPager2.f48266n.m41384j();
            }
        };
        this.f48262j = -1;
        this.f48270r = null;
        this.f48271s = false;
        this.f48272t = true;
        this.f48273u = -1;
        m41389c(context, attributeSet);
    }

    /* JADX INFO: renamed from: b */
    private RecyclerView.OnChildAttachStateChangeListener m41388b() {
        return new RecyclerView.OnChildAttachStateChangeListener() { // from class: androidx.viewpager2.widget.ViewPager2.4
            @Override // androidx.recyclerview.widget.RecyclerView.OnChildAttachStateChangeListener
            public void onChildViewAttachedToWindow(View view) {
                RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
                if (((ViewGroup.MarginLayoutParams) layoutParams).width != -1 || ((ViewGroup.MarginLayoutParams) layoutParams).height != -1) {
                    throw new IllegalStateException("Pages must fill the whole ViewPager2 (use match_parent)");
                }
            }

            @Override // androidx.recyclerview.widget.RecyclerView.OnChildAttachStateChangeListener
            public void onChildViewDetachedFromWindow(View view) {
            }
        };
    }

    /* JADX INFO: renamed from: c */
    private void m41389c(Context context, AttributeSet attributeSet) {
        this.f48274v = f48254w ? new PageAwareAccessibilityProvider() : new BasicAccessibilityProvider();
        RecyclerViewImpl recyclerViewImpl = new RecyclerViewImpl(context);
        this.f48264l = recyclerViewImpl;
        recyclerViewImpl.setId(ViewCompat.m27943p());
        this.f48264l.setDescendantFocusability(131072);
        LinearLayoutManagerImpl linearLayoutManagerImpl = new LinearLayoutManagerImpl(context);
        this.f48261i = linearLayoutManagerImpl;
        this.f48264l.setLayoutManager(linearLayoutManagerImpl);
        this.f48264l.setScrollingTouchSlop(1);
        m41392n(context, attributeSet);
        this.f48264l.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        this.f48264l.addOnChildAttachStateChangeListener(m41388b());
        ScrollEventAdapter scrollEventAdapter = new ScrollEventAdapter(this);
        this.f48266n = scrollEventAdapter;
        this.f48268p = new FakeDrag(this, scrollEventAdapter, this.f48264l);
        PagerSnapHelperImpl pagerSnapHelperImpl = new PagerSnapHelperImpl();
        this.f48265m = pagerSnapHelperImpl;
        pagerSnapHelperImpl.attachToRecyclerView(this.f48264l);
        this.f48264l.addOnScrollListener(this.f48266n);
        CompositeOnPageChangeCallback compositeOnPageChangeCallback = new CompositeOnPageChangeCallback(3);
        this.f48267o = compositeOnPageChangeCallback;
        this.f48266n.m41386m(compositeOnPageChangeCallback);
        OnPageChangeCallback onPageChangeCallback = new OnPageChangeCallback() { // from class: androidx.viewpager2.widget.ViewPager2.2
            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public void onPageScrollStateChanged(int i3) {
                if (i3 == 0) {
                    ViewPager2.this.m41404q();
                }
            }

            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public void onPageSelected(int i3) {
                ViewPager2 viewPager2 = ViewPager2.this;
                if (viewPager2.f48258f != i3) {
                    viewPager2.f48258f = i3;
                    viewPager2.f48274v.mo41422r();
                }
            }
        };
        OnPageChangeCallback onPageChangeCallback2 = new OnPageChangeCallback() { // from class: androidx.viewpager2.widget.ViewPager2.3
            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public void onPageSelected(int i3) {
                ViewPager2.this.clearFocus();
                if (ViewPager2.this.hasFocus()) {
                    ViewPager2.this.f48264l.requestFocus(2);
                }
            }
        };
        this.f48267o.m41365a(onPageChangeCallback);
        this.f48267o.m41365a(onPageChangeCallback2);
        this.f48274v.mo41412h(this.f48267o, this.f48264l);
        this.f48267o.m41365a(this.f48257d);
        PageTransformerAdapter pageTransformerAdapter = new PageTransformerAdapter(this.f48261i);
        this.f48269q = pageTransformerAdapter;
        this.f48267o.m41365a(pageTransformerAdapter);
        RecyclerView recyclerView = this.f48264l;
        attachViewToParent(recyclerView, 0, recyclerView.getLayoutParams());
    }

    /* JADX INFO: renamed from: g */
    private void m41390g(RecyclerView.Adapter adapter) {
        if (adapter != null) {
            adapter.registerAdapterDataObserver(this.f48260h);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: k */
    private void m41391k() {
        RecyclerView.Adapter adapter;
        if (this.f48262j == -1 || (adapter = getAdapter()) == 0) {
            return;
        }
        Parcelable parcelable = this.f48263k;
        if (parcelable != null) {
            if (adapter instanceof StatefulAdapter) {
                ((StatefulAdapter) adapter).restoreState(parcelable);
            }
            this.f48263k = null;
        }
        int iMax = Math.max(0, Math.min(this.f48262j, adapter.getItemCount() - 1));
        this.f48258f = iMax;
        this.f48262j = -1;
        this.f48264l.scrollToPosition(iMax);
        this.f48274v.mo41418n();
    }

    /* JADX INFO: renamed from: n */
    private void m41392n(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, androidx.viewpager2.R.styleable.f48196a);
        ViewCompat.m27954u0(this, context, androidx.viewpager2.R.styleable.f48196a, attributeSet, typedArrayObtainStyledAttributes, 0, 0);
        try {
            setOrientation(typedArrayObtainStyledAttributes.getInt(androidx.viewpager2.R.styleable.f48197b, 0));
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: renamed from: o */
    private void m41393o(RecyclerView.Adapter adapter) {
        if (adapter != null) {
            adapter.unregisterAdapterDataObserver(this.f48260h);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m41394a(RecyclerView.ItemDecoration itemDecoration) {
        this.f48264l.addItemDecoration(itemDecoration);
    }

    @Override // android.view.View
    public boolean canScrollHorizontally(int i3) {
        return this.f48264l.canScrollHorizontally(i3);
    }

    @Override // android.view.View
    public boolean canScrollVertically(int i3) {
        return this.f48264l.canScrollVertically(i3);
    }

    /* JADX INFO: renamed from: d */
    public boolean m41395d() {
        return this.f48268p.m41368a();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchRestoreInstanceState(SparseArray sparseArray) {
        Parcelable parcelable = (Parcelable) sparseArray.get(getId());
        if (parcelable instanceof SavedState) {
            int i3 = ((SavedState) parcelable).f48291b;
            sparseArray.put(this.f48264l.getId(), (Parcelable) sparseArray.get(i3));
            sparseArray.remove(i3);
        }
        super.dispatchRestoreInstanceState(sparseArray);
        m41391k();
    }

    /* JADX INFO: renamed from: e */
    boolean m41396e() {
        return this.f48261i.getLayoutDirection() == 1;
    }

    /* JADX INFO: renamed from: f */
    public boolean m41397f() {
        return this.f48272t;
    }

    @Override // android.view.ViewGroup, android.view.View
    @RequiresApi
    public CharSequence getAccessibilityClassName() {
        return this.f48274v.mo41405a() ? this.f48274v.mo41411g() : super.getAccessibilityClassName();
    }

    @Nullable
    public RecyclerView.Adapter getAdapter() {
        return this.f48264l.getAdapter();
    }

    public int getCurrentItem() {
        return this.f48258f;
    }

    public int getItemDecorationCount() {
        return this.f48264l.getItemDecorationCount();
    }

    public int getOffscreenPageLimit() {
        return this.f48273u;
    }

    public int getOrientation() {
        return this.f48261i.getOrientation() == 1 ? 1 : 0;
    }

    int getPageSize() {
        int height;
        int paddingBottom;
        RecyclerView recyclerView = this.f48264l;
        if (getOrientation() == 0) {
            height = recyclerView.getWidth() - recyclerView.getPaddingLeft();
            paddingBottom = recyclerView.getPaddingRight();
        } else {
            height = recyclerView.getHeight() - recyclerView.getPaddingTop();
            paddingBottom = recyclerView.getPaddingBottom();
        }
        return height - paddingBottom;
    }

    public int getScrollState() {
        return this.f48266n.m41381f();
    }

    /* JADX INFO: renamed from: h */
    public void m41398h(OnPageChangeCallback onPageChangeCallback) {
        this.f48257d.m41365a(onPageChangeCallback);
    }

    /* JADX INFO: renamed from: i */
    public void m41399i(int i3) {
        this.f48264l.removeItemDecorationAt(i3);
    }

    /* JADX INFO: renamed from: j */
    public void m41400j() {
        if (this.f48269q.m41370a() == null) {
            return;
        }
        double dM41380e = this.f48266n.m41380e();
        int i3 = (int) dM41380e;
        float f3 = (float) (dM41380e - ((double) i3));
        this.f48269q.onPageScrolled(i3, f3, Math.round(getPageSize() * f3));
    }

    /* JADX INFO: renamed from: l */
    public void m41401l(int i3, boolean z2) {
        if (m41395d()) {
            throw new IllegalStateException("Cannot change current item when ViewPager2 is fake dragging");
        }
        m41402m(i3, z2);
    }

    /* JADX INFO: renamed from: m */
    void m41402m(int i3, boolean z2) {
        RecyclerView.Adapter adapter = getAdapter();
        if (adapter == null) {
            if (this.f48262j != -1) {
                this.f48262j = Math.max(i3, 0);
                return;
            }
            return;
        }
        if (adapter.getItemCount() <= 0) {
            return;
        }
        int iMin = Math.min(Math.max(i3, 0), adapter.getItemCount() - 1);
        if (iMin == this.f48258f && this.f48266n.m41383h()) {
            return;
        }
        int i4 = this.f48258f;
        if (iMin == i4 && z2) {
            return;
        }
        double dM41380e = i4;
        this.f48258f = iMin;
        this.f48274v.mo41422r();
        if (!this.f48266n.m41383h()) {
            dM41380e = this.f48266n.m41380e();
        }
        this.f48266n.m41385k(iMin, z2);
        if (!z2) {
            this.f48264l.scrollToPosition(iMin);
            return;
        }
        double d3 = iMin;
        if (Math.abs(d3 - dM41380e) <= 3.0d) {
            this.f48264l.smoothScrollToPosition(iMin);
            return;
        }
        this.f48264l.scrollToPosition(d3 > dM41380e ? iMin - 3 : iMin + 3);
        RecyclerView recyclerView = this.f48264l;
        recyclerView.post(new SmoothScrollToPosition(iMin, recyclerView));
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        this.f48274v.mo41413i(accessibilityNodeInfo);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z2, int i3, int i4, int i5, int i6) {
        int measuredWidth = this.f48264l.getMeasuredWidth();
        int measuredHeight = this.f48264l.getMeasuredHeight();
        this.f48255b.left = getPaddingLeft();
        this.f48255b.right = (i5 - i3) - getPaddingRight();
        this.f48255b.top = getPaddingTop();
        this.f48255b.bottom = (i6 - i4) - getPaddingBottom();
        Gravity.apply(8388659, measuredWidth, measuredHeight, this.f48255b, this.f48256c);
        RecyclerView recyclerView = this.f48264l;
        Rect rect = this.f48256c;
        recyclerView.layout(rect.left, rect.top, rect.right, rect.bottom);
        if (this.f48259g) {
            m41404q();
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i3, int i4) {
        measureChild(this.f48264l, i3, i4);
        int measuredWidth = this.f48264l.getMeasuredWidth();
        int measuredHeight = this.f48264l.getMeasuredHeight();
        int measuredState = this.f48264l.getMeasuredState();
        int paddingLeft = measuredWidth + getPaddingLeft() + getPaddingRight();
        int paddingTop = measuredHeight + getPaddingTop() + getPaddingBottom();
        setMeasuredDimension(View.resolveSizeAndState(Math.max(paddingLeft, getSuggestedMinimumWidth()), i3, measuredState), View.resolveSizeAndState(Math.max(paddingTop, getSuggestedMinimumHeight()), i4, measuredState << 16));
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.f48262j = savedState.f48292c;
        this.f48263k = savedState.f48293d;
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f48291b = this.f48264l.getId();
        int i3 = this.f48262j;
        if (i3 == -1) {
            i3 = this.f48258f;
        }
        savedState.f48292c = i3;
        Parcelable parcelable = this.f48263k;
        if (parcelable != null) {
            savedState.f48293d = parcelable;
        } else {
            Object adapter = this.f48264l.getAdapter();
            if (adapter instanceof StatefulAdapter) {
                savedState.f48293d = ((StatefulAdapter) adapter).mo41332d();
            }
        }
        return savedState;
    }

    @Override // android.view.ViewGroup
    public void onViewAdded(View view) {
        throw new IllegalStateException(ViewPager2.class.getSimpleName() + " does not support direct child views");
    }

    /* JADX INFO: renamed from: p */
    public void m41403p(OnPageChangeCallback onPageChangeCallback) {
        this.f48257d.m41366b(onPageChangeCallback);
    }

    @Override // android.view.View
    public boolean performAccessibilityAction(int i3, Bundle bundle) {
        return this.f48274v.mo41407c(i3, bundle) ? this.f48274v.mo41417m(i3, bundle) : super.performAccessibilityAction(i3, bundle);
    }

    /* JADX INFO: renamed from: q */
    void m41404q() {
        PagerSnapHelper pagerSnapHelper = this.f48265m;
        if (pagerSnapHelper == null) {
            throw new IllegalStateException("Design assumption violated.");
        }
        View viewFindSnapView = pagerSnapHelper.findSnapView(this.f48261i);
        if (viewFindSnapView == null) {
            return;
        }
        int position = this.f48261i.getPosition(viewFindSnapView);
        if (position != this.f48258f && getScrollState() == 0) {
            this.f48267o.onPageSelected(position);
        }
        this.f48259g = false;
    }

    public void setAdapter(@Nullable RecyclerView.Adapter adapter) {
        RecyclerView.Adapter adapter2 = this.f48264l.getAdapter();
        this.f48274v.mo41410f(adapter2);
        m41393o(adapter2);
        this.f48264l.setAdapter(adapter);
        this.f48258f = 0;
        m41391k();
        this.f48274v.mo41409e(adapter);
        m41390g(adapter);
    }

    public void setCurrentItem(int i3) {
        m41401l(i3, true);
    }

    @Override // android.view.View
    @RequiresApi
    public void setLayoutDirection(int i3) {
        super.setLayoutDirection(i3);
        this.f48274v.mo41421q();
    }

    public void setOffscreenPageLimit(int i3) {
        if (i3 < 1 && i3 != -1) {
            throw new IllegalArgumentException("Offscreen page limit must be OFFSCREEN_PAGE_LIMIT_DEFAULT or a number > 0");
        }
        this.f48273u = i3;
        this.f48264l.requestLayout();
    }

    public void setOrientation(int i3) {
        this.f48261i.setOrientation(i3);
        this.f48274v.mo41423s();
    }

    public void setPageTransformer(@Nullable PageTransformer pageTransformer) {
        if (pageTransformer != null) {
            if (!this.f48271s) {
                this.f48270r = this.f48264l.getItemAnimator();
                this.f48271s = true;
            }
            this.f48264l.setItemAnimator(null);
        } else if (this.f48271s) {
            this.f48264l.setItemAnimator(this.f48270r);
            this.f48270r = null;
            this.f48271s = false;
        }
        if (pageTransformer == this.f48269q.m41370a()) {
            return;
        }
        this.f48269q.m41371b(pageTransformer);
        m41400j();
    }

    public void setUserInputEnabled(boolean z2) {
        this.f48272t = z2;
        this.f48274v.mo41424t();
    }
}
