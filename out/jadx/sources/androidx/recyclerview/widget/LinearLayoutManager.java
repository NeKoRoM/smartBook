package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.PointF;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class LinearLayoutManager extends RecyclerView.LayoutManager implements ItemTouchHelper.ViewDropHandler, RecyclerView.SmoothScroller.ScrollVectorProvider {
    static final boolean DEBUG = false;
    public static final int HORIZONTAL = 0;
    public static final int INVALID_OFFSET = Integer.MIN_VALUE;
    private static final float MAX_SCROLL_FACTOR = 0.33333334f;
    private static final String TAG = "LinearLayoutManager";
    public static final int VERTICAL = 1;
    final AnchorInfo mAnchorInfo;
    private int mInitialPrefetchItemCount;
    private boolean mLastStackFromEnd;
    private final LayoutChunkResult mLayoutChunkResult;
    private LayoutState mLayoutState;
    int mOrientation;
    OrientationHelper mOrientationHelper;
    SavedState mPendingSavedState;
    int mPendingScrollPosition;
    int mPendingScrollPositionOffset;
    private boolean mRecycleChildrenOnDetach;
    private int[] mReusableIntPair;
    private boolean mReverseLayout;
    boolean mShouldReverseLayout;
    private boolean mSmoothScrollbarEnabled;
    private boolean mStackFromEnd;

    /* JADX INFO: loaded from: classes.dex */
    static class AnchorInfo {

        /* JADX INFO: renamed from: a */
        OrientationHelper f46716a;

        /* JADX INFO: renamed from: b */
        int f46717b;

        /* JADX INFO: renamed from: c */
        int f46718c;

        /* JADX INFO: renamed from: d */
        boolean f46719d;

        /* JADX INFO: renamed from: e */
        boolean f46720e;

        AnchorInfo() {
            m39926e();
        }

        /* JADX INFO: renamed from: a */
        void m39922a() {
            this.f46718c = this.f46719d ? this.f46716a.mo39975i() : this.f46716a.mo39980n();
        }

        /* JADX INFO: renamed from: b */
        public void m39923b(View view, int i3) {
            if (this.f46719d) {
                this.f46718c = this.f46716a.mo39970d(view) + this.f46716a.m39982p();
            } else {
                this.f46718c = this.f46716a.mo39973g(view);
            }
            this.f46717b = i3;
        }

        /* JADX INFO: renamed from: c */
        public void m39924c(View view, int i3) {
            int iM39982p = this.f46716a.m39982p();
            if (iM39982p >= 0) {
                m39923b(view, i3);
                return;
            }
            this.f46717b = i3;
            if (this.f46719d) {
                int iMo39975i = (this.f46716a.mo39975i() - iM39982p) - this.f46716a.mo39970d(view);
                this.f46718c = this.f46716a.mo39975i() - iMo39975i;
                if (iMo39975i > 0) {
                    int iMo39971e = this.f46718c - this.f46716a.mo39971e(view);
                    int iMo39980n = this.f46716a.mo39980n();
                    int iMin = iMo39971e - (iMo39980n + Math.min(this.f46716a.mo39973g(view) - iMo39980n, 0));
                    if (iMin < 0) {
                        this.f46718c += Math.min(iMo39975i, -iMin);
                        return;
                    }
                    return;
                }
                return;
            }
            int iMo39973g = this.f46716a.mo39973g(view);
            int iMo39980n2 = iMo39973g - this.f46716a.mo39980n();
            this.f46718c = iMo39973g;
            if (iMo39980n2 > 0) {
                int iMo39975i2 = (this.f46716a.mo39975i() - Math.min(0, (this.f46716a.mo39975i() - iM39982p) - this.f46716a.mo39970d(view))) - (iMo39973g + this.f46716a.mo39971e(view));
                if (iMo39975i2 < 0) {
                    this.f46718c -= Math.min(iMo39980n2, -iMo39975i2);
                }
            }
        }

        /* JADX INFO: renamed from: d */
        boolean m39925d(View view, RecyclerView.State state) {
            RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
            return !layoutParams.m40040e() && layoutParams.m40038c() >= 0 && layoutParams.m40038c() < state.m40113b();
        }

        /* JADX INFO: renamed from: e */
        void m39926e() {
            this.f46717b = -1;
            this.f46718c = Integer.MIN_VALUE;
            this.f46719d = false;
            this.f46720e = false;
        }

        public String toString() {
            return "AnchorInfo{mPosition=" + this.f46717b + ", mCoordinate=" + this.f46718c + ", mLayoutFromEnd=" + this.f46719d + ", mValid=" + this.f46720e + '}';
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    protected static class LayoutChunkResult {

        /* JADX INFO: renamed from: a */
        public int f46721a;

        /* JADX INFO: renamed from: b */
        public boolean f46722b;

        /* JADX INFO: renamed from: c */
        public boolean f46723c;

        /* JADX INFO: renamed from: d */
        public boolean f46724d;

        protected LayoutChunkResult() {
        }

        /* JADX INFO: renamed from: a */
        void m39927a() {
            this.f46721a = 0;
            this.f46722b = false;
            this.f46723c = false;
            this.f46724d = false;
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    static class LayoutState {

        /* JADX INFO: renamed from: b */
        int f46726b;

        /* JADX INFO: renamed from: c */
        int f46727c;

        /* JADX INFO: renamed from: d */
        int f46728d;

        /* JADX INFO: renamed from: e */
        int f46729e;

        /* JADX INFO: renamed from: f */
        int f46730f;

        /* JADX INFO: renamed from: g */
        int f46731g;

        /* JADX INFO: renamed from: k */
        int f46735k;

        /* JADX INFO: renamed from: m */
        boolean f46737m;

        /* JADX INFO: renamed from: a */
        boolean f46725a = true;

        /* JADX INFO: renamed from: h */
        int f46732h = 0;

        /* JADX INFO: renamed from: i */
        int f46733i = 0;

        /* JADX INFO: renamed from: j */
        boolean f46734j = false;

        /* JADX INFO: renamed from: l */
        List f46736l = null;

        LayoutState() {
        }

        /* JADX INFO: renamed from: e */
        private View m39928e() {
            int size = this.f46736l.size();
            for (int i3 = 0; i3 < size; i3++) {
                View view = ((RecyclerView.ViewHolder) this.f46736l.get(i3)).itemView;
                RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
                if (!layoutParams.m40040e() && this.f46728d == layoutParams.m40038c()) {
                    m39930b(view);
                    return view;
                }
            }
            return null;
        }

        /* JADX INFO: renamed from: a */
        public void m39929a() {
            m39930b(null);
        }

        /* JADX INFO: renamed from: b */
        public void m39930b(View view) {
            View viewM39933f = m39933f(view);
            if (viewM39933f == null) {
                this.f46728d = -1;
            } else {
                this.f46728d = ((RecyclerView.LayoutParams) viewM39933f.getLayoutParams()).m40038c();
            }
        }

        /* JADX INFO: renamed from: c */
        boolean m39931c(RecyclerView.State state) {
            int i3 = this.f46728d;
            return i3 >= 0 && i3 < state.m40113b();
        }

        /* JADX INFO: renamed from: d */
        View m39932d(RecyclerView.Recycler recycler) {
            if (this.f46736l != null) {
                return m39928e();
            }
            View viewM40092o = recycler.m40092o(this.f46728d);
            this.f46728d += this.f46729e;
            return viewM40092o;
        }

        /* JADX INFO: renamed from: f */
        public View m39933f(View view) {
            int iM40038c;
            int size = this.f46736l.size();
            View view2 = null;
            int i3 = Integer.MAX_VALUE;
            for (int i4 = 0; i4 < size; i4++) {
                View view3 = ((RecyclerView.ViewHolder) this.f46736l.get(i4)).itemView;
                RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view3.getLayoutParams();
                if (view3 != view && !layoutParams.m40040e() && (iM40038c = (layoutParams.m40038c() - this.f46728d) * this.f46729e) >= 0 && iM40038c < i3) {
                    view2 = view3;
                    if (iM40038c == 0) {
                        break;
                    }
                    i3 = iM40038c;
                }
            }
            return view2;
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    @SuppressLint({"BanParcelableUsage"})
    @RestrictTo
    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.Creator<SavedState>() { // from class: androidx.recyclerview.widget.LinearLayoutManager.SavedState.1
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i3) {
                return new SavedState[i3];
            }
        };

        /* JADX INFO: renamed from: b */
        int f46738b;

        /* JADX INFO: renamed from: c */
        int f46739c;

        /* JADX INFO: renamed from: d */
        boolean f46740d;

        public SavedState() {
        }

        SavedState(Parcel parcel) {
            this.f46738b = parcel.readInt();
            this.f46739c = parcel.readInt();
            this.f46740d = parcel.readInt() == 1;
        }

        public SavedState(SavedState savedState) {
            this.f46738b = savedState.f46738b;
            this.f46739c = savedState.f46739c;
            this.f46740d = savedState.f46740d;
        }

        /* JADX INFO: renamed from: c */
        boolean m39934c() {
            return this.f46738b >= 0;
        }

        /* JADX INFO: renamed from: d */
        void m39935d() {
            this.f46738b = -1;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i3) {
            parcel.writeInt(this.f46738b);
            parcel.writeInt(this.f46739c);
            parcel.writeInt(this.f46740d ? 1 : 0);
        }
    }

    public LinearLayoutManager(Context context) {
        this(context, 1, false);
    }

    public LinearLayoutManager(Context context, int i3, boolean z2) {
        this.mOrientation = 1;
        this.mReverseLayout = false;
        this.mShouldReverseLayout = false;
        this.mStackFromEnd = false;
        this.mSmoothScrollbarEnabled = true;
        this.mPendingScrollPosition = -1;
        this.mPendingScrollPositionOffset = Integer.MIN_VALUE;
        this.mPendingSavedState = null;
        this.mAnchorInfo = new AnchorInfo();
        this.mLayoutChunkResult = new LayoutChunkResult();
        this.mInitialPrefetchItemCount = 2;
        this.mReusableIntPair = new int[2];
        setOrientation(i3);
        setReverseLayout(z2);
    }

    @SuppressLint({"UnknownNullness"})
    public LinearLayoutManager(Context context, AttributeSet attributeSet, int i3, int i4) {
        this.mOrientation = 1;
        this.mReverseLayout = false;
        this.mShouldReverseLayout = false;
        this.mStackFromEnd = false;
        this.mSmoothScrollbarEnabled = true;
        this.mPendingScrollPosition = -1;
        this.mPendingScrollPositionOffset = Integer.MIN_VALUE;
        this.mPendingSavedState = null;
        this.mAnchorInfo = new AnchorInfo();
        this.mLayoutChunkResult = new LayoutChunkResult();
        this.mInitialPrefetchItemCount = 2;
        this.mReusableIntPair = new int[2];
        RecyclerView.LayoutManager.Properties properties = RecyclerView.LayoutManager.getProperties(context, attributeSet, i3, i4);
        setOrientation(properties.f46801a);
        setReverseLayout(properties.f46803c);
        setStackFromEnd(properties.f46804d);
    }

    /* JADX INFO: renamed from: K */
    private int m39896K(RecyclerView.State state) {
        if (getChildCount() == 0) {
            return 0;
        }
        ensureLayoutState();
        return ScrollbarHelper.m40131a(state, this.mOrientationHelper, findFirstVisibleChildClosestToStart(!this.mSmoothScrollbarEnabled, true), findFirstVisibleChildClosestToEnd(!this.mSmoothScrollbarEnabled, true), this, this.mSmoothScrollbarEnabled);
    }

    /* JADX INFO: renamed from: L */
    private int m39897L(RecyclerView.State state) {
        if (getChildCount() == 0) {
            return 0;
        }
        ensureLayoutState();
        return ScrollbarHelper.m40132b(state, this.mOrientationHelper, findFirstVisibleChildClosestToStart(!this.mSmoothScrollbarEnabled, true), findFirstVisibleChildClosestToEnd(!this.mSmoothScrollbarEnabled, true), this, this.mSmoothScrollbarEnabled, this.mShouldReverseLayout);
    }

    /* JADX INFO: renamed from: M */
    private int m39898M(RecyclerView.State state) {
        if (getChildCount() == 0) {
            return 0;
        }
        ensureLayoutState();
        return ScrollbarHelper.m40133c(state, this.mOrientationHelper, findFirstVisibleChildClosestToStart(!this.mSmoothScrollbarEnabled, true), findFirstVisibleChildClosestToEnd(!this.mSmoothScrollbarEnabled, true), this, this.mSmoothScrollbarEnabled);
    }

    /* JADX INFO: renamed from: N */
    private View m39899N() {
        return findOnePartiallyOrCompletelyInvisibleChild(0, getChildCount());
    }

    /* JADX INFO: renamed from: O */
    private View m39900O() {
        return findOnePartiallyOrCompletelyInvisibleChild(getChildCount() - 1, -1);
    }

    /* JADX INFO: renamed from: P */
    private View m39901P() {
        return this.mShouldReverseLayout ? m39899N() : m39900O();
    }

    /* JADX INFO: renamed from: Q */
    private View m39902Q() {
        return this.mShouldReverseLayout ? m39900O() : m39899N();
    }

    /* JADX INFO: renamed from: R */
    private int m39903R(int i3, RecyclerView.Recycler recycler, RecyclerView.State state, boolean z2) {
        int iMo39975i;
        int iMo39975i2 = this.mOrientationHelper.mo39975i() - i3;
        if (iMo39975i2 <= 0) {
            return 0;
        }
        int i4 = -scrollBy(-iMo39975i2, recycler, state);
        int i5 = i3 + i4;
        if (!z2 || (iMo39975i = this.mOrientationHelper.mo39975i() - i5) <= 0) {
            return i4;
        }
        this.mOrientationHelper.mo39985s(iMo39975i);
        return iMo39975i + i4;
    }

    /* JADX INFO: renamed from: S */
    private int m39904S(int i3, RecyclerView.Recycler recycler, RecyclerView.State state, boolean z2) {
        int iMo39980n;
        int iMo39980n2 = i3 - this.mOrientationHelper.mo39980n();
        if (iMo39980n2 <= 0) {
            return 0;
        }
        int i4 = -scrollBy(iMo39980n2, recycler, state);
        int i5 = i3 + i4;
        if (!z2 || (iMo39980n = i5 - this.mOrientationHelper.mo39980n()) <= 0) {
            return i4;
        }
        this.mOrientationHelper.mo39985s(-iMo39980n);
        return i4 - iMo39980n;
    }

    /* JADX INFO: renamed from: T */
    private View m39905T() {
        return getChildAt(this.mShouldReverseLayout ? 0 : getChildCount() - 1);
    }

    /* JADX INFO: renamed from: U */
    private View m39906U() {
        return getChildAt(this.mShouldReverseLayout ? getChildCount() - 1 : 0);
    }

    /* JADX INFO: renamed from: V */
    private void m39907V(RecyclerView.Recycler recycler, RecyclerView.State state, int i3, int i4) {
        if (!state.m40118g() || getChildCount() == 0 || state.m40116e() || !supportsPredictiveItemAnimations()) {
            return;
        }
        List listM40088k = recycler.m40088k();
        int size = listM40088k.size();
        int position = getPosition(getChildAt(0));
        int iMo39971e = 0;
        int iMo39971e2 = 0;
        for (int i5 = 0; i5 < size; i5++) {
            RecyclerView.ViewHolder viewHolder = (RecyclerView.ViewHolder) listM40088k.get(i5);
            if (!viewHolder.isRemoved()) {
                if ((viewHolder.getLayoutPosition() < position) != this.mShouldReverseLayout) {
                    iMo39971e += this.mOrientationHelper.mo39971e(viewHolder.itemView);
                } else {
                    iMo39971e2 += this.mOrientationHelper.mo39971e(viewHolder.itemView);
                }
            }
        }
        this.mLayoutState.f46736l = listM40088k;
        if (iMo39971e > 0) {
            m39920i0(getPosition(m39906U()), i3);
            LayoutState layoutState = this.mLayoutState;
            layoutState.f46732h = iMo39971e;
            layoutState.f46727c = 0;
            layoutState.m39929a();
            fill(recycler, this.mLayoutState, state, false);
        }
        if (iMo39971e2 > 0) {
            m39918g0(getPosition(m39905T()), i4);
            LayoutState layoutState2 = this.mLayoutState;
            layoutState2.f46732h = iMo39971e2;
            layoutState2.f46727c = 0;
            layoutState2.m39929a();
            fill(recycler, this.mLayoutState, state, false);
        }
        this.mLayoutState.f46736l = null;
    }

    /* JADX INFO: renamed from: W */
    private void m39908W() {
        Log.d(TAG, "internal representation of views on the screen");
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            View childAt = getChildAt(i3);
            Log.d(TAG, "item " + getPosition(childAt) + ", coord:" + this.mOrientationHelper.mo39973g(childAt));
        }
        Log.d(TAG, "==============");
    }

    /* JADX INFO: renamed from: X */
    private void m39909X(RecyclerView.Recycler recycler, LayoutState layoutState) {
        if (!layoutState.f46725a || layoutState.f46737m) {
            return;
        }
        int i3 = layoutState.f46731g;
        int i4 = layoutState.f46733i;
        if (layoutState.f46730f == -1) {
            m39911Z(recycler, i3, i4);
        } else {
            m39912a0(recycler, i3, i4);
        }
    }

    /* JADX INFO: renamed from: Y */
    private void m39910Y(RecyclerView.Recycler recycler, int i3, int i4) {
        if (i3 == i4) {
            return;
        }
        if (i4 <= i3) {
            while (i3 > i4) {
                removeAndRecycleViewAt(i3, recycler);
                i3--;
            }
        } else {
            for (int i5 = i4 - 1; i5 >= i3; i5--) {
                removeAndRecycleViewAt(i5, recycler);
            }
        }
    }

    /* JADX INFO: renamed from: Z */
    private void m39911Z(RecyclerView.Recycler recycler, int i3, int i4) {
        int childCount = getChildCount();
        if (i3 < 0) {
            return;
        }
        int iMo39974h = (this.mOrientationHelper.mo39974h() - i3) + i4;
        if (this.mShouldReverseLayout) {
            for (int i5 = 0; i5 < childCount; i5++) {
                View childAt = getChildAt(i5);
                if (this.mOrientationHelper.mo39973g(childAt) < iMo39974h || this.mOrientationHelper.mo39984r(childAt) < iMo39974h) {
                    m39910Y(recycler, 0, i5);
                    return;
                }
            }
            return;
        }
        int i6 = childCount - 1;
        for (int i7 = i6; i7 >= 0; i7--) {
            View childAt2 = getChildAt(i7);
            if (this.mOrientationHelper.mo39973g(childAt2) < iMo39974h || this.mOrientationHelper.mo39984r(childAt2) < iMo39974h) {
                m39910Y(recycler, i6, i7);
                return;
            }
        }
    }

    /* JADX INFO: renamed from: a0 */
    private void m39912a0(RecyclerView.Recycler recycler, int i3, int i4) {
        if (i3 < 0) {
            return;
        }
        int i5 = i3 - i4;
        int childCount = getChildCount();
        if (!this.mShouldReverseLayout) {
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = getChildAt(i6);
                if (this.mOrientationHelper.mo39970d(childAt) > i5 || this.mOrientationHelper.mo39983q(childAt) > i5) {
                    m39910Y(recycler, 0, i6);
                    return;
                }
            }
            return;
        }
        int i7 = childCount - 1;
        for (int i8 = i7; i8 >= 0; i8--) {
            View childAt2 = getChildAt(i8);
            if (this.mOrientationHelper.mo39970d(childAt2) > i5 || this.mOrientationHelper.mo39983q(childAt2) > i5) {
                m39910Y(recycler, i7, i8);
                return;
            }
        }
    }

    /* JADX INFO: renamed from: b0 */
    private void m39913b0() {
        if (this.mOrientation == 1 || !isLayoutRTL()) {
            this.mShouldReverseLayout = this.mReverseLayout;
        } else {
            this.mShouldReverseLayout = !this.mReverseLayout;
        }
    }

    /* JADX INFO: renamed from: c0 */
    private boolean m39914c0(RecyclerView.Recycler recycler, RecyclerView.State state, AnchorInfo anchorInfo) {
        View viewFindReferenceChild;
        boolean z2 = false;
        if (getChildCount() == 0) {
            return false;
        }
        View focusedChild = getFocusedChild();
        if (focusedChild != null && anchorInfo.m39925d(focusedChild, state)) {
            anchorInfo.m39924c(focusedChild, getPosition(focusedChild));
            return true;
        }
        boolean z3 = this.mLastStackFromEnd;
        boolean z4 = this.mStackFromEnd;
        if (z3 != z4 || (viewFindReferenceChild = findReferenceChild(recycler, state, anchorInfo.f46719d, z4)) == null) {
            return false;
        }
        anchorInfo.m39923b(viewFindReferenceChild, getPosition(viewFindReferenceChild));
        if (!state.m40116e() && supportsPredictiveItemAnimations()) {
            int iMo39973g = this.mOrientationHelper.mo39973g(viewFindReferenceChild);
            int iMo39970d = this.mOrientationHelper.mo39970d(viewFindReferenceChild);
            int iMo39980n = this.mOrientationHelper.mo39980n();
            int iMo39975i = this.mOrientationHelper.mo39975i();
            boolean z5 = iMo39970d <= iMo39980n && iMo39973g < iMo39980n;
            if (iMo39973g >= iMo39975i && iMo39970d > iMo39975i) {
                z2 = true;
            }
            if (z5 || z2) {
                if (anchorInfo.f46719d) {
                    iMo39980n = iMo39975i;
                }
                anchorInfo.f46718c = iMo39980n;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: d0 */
    private boolean m39915d0(RecyclerView.State state, AnchorInfo anchorInfo) {
        int i3;
        if (!state.m40116e() && (i3 = this.mPendingScrollPosition) != -1) {
            if (i3 >= 0 && i3 < state.m40113b()) {
                anchorInfo.f46717b = this.mPendingScrollPosition;
                SavedState savedState = this.mPendingSavedState;
                if (savedState != null && savedState.m39934c()) {
                    boolean z2 = this.mPendingSavedState.f46740d;
                    anchorInfo.f46719d = z2;
                    if (z2) {
                        anchorInfo.f46718c = this.mOrientationHelper.mo39975i() - this.mPendingSavedState.f46739c;
                    } else {
                        anchorInfo.f46718c = this.mOrientationHelper.mo39980n() + this.mPendingSavedState.f46739c;
                    }
                    return true;
                }
                if (this.mPendingScrollPositionOffset != Integer.MIN_VALUE) {
                    boolean z3 = this.mShouldReverseLayout;
                    anchorInfo.f46719d = z3;
                    if (z3) {
                        anchorInfo.f46718c = this.mOrientationHelper.mo39975i() - this.mPendingScrollPositionOffset;
                    } else {
                        anchorInfo.f46718c = this.mOrientationHelper.mo39980n() + this.mPendingScrollPositionOffset;
                    }
                    return true;
                }
                View viewFindViewByPosition = findViewByPosition(this.mPendingScrollPosition);
                if (viewFindViewByPosition == null) {
                    if (getChildCount() > 0) {
                        anchorInfo.f46719d = (this.mPendingScrollPosition < getPosition(getChildAt(0))) == this.mShouldReverseLayout;
                    }
                    anchorInfo.m39922a();
                } else {
                    if (this.mOrientationHelper.mo39971e(viewFindViewByPosition) > this.mOrientationHelper.mo39981o()) {
                        anchorInfo.m39922a();
                        return true;
                    }
                    if (this.mOrientationHelper.mo39973g(viewFindViewByPosition) - this.mOrientationHelper.mo39980n() < 0) {
                        anchorInfo.f46718c = this.mOrientationHelper.mo39980n();
                        anchorInfo.f46719d = false;
                        return true;
                    }
                    if (this.mOrientationHelper.mo39975i() - this.mOrientationHelper.mo39970d(viewFindViewByPosition) < 0) {
                        anchorInfo.f46718c = this.mOrientationHelper.mo39975i();
                        anchorInfo.f46719d = true;
                        return true;
                    }
                    anchorInfo.f46718c = anchorInfo.f46719d ? this.mOrientationHelper.mo39970d(viewFindViewByPosition) + this.mOrientationHelper.m39982p() : this.mOrientationHelper.mo39973g(viewFindViewByPosition);
                }
                return true;
            }
            this.mPendingScrollPosition = -1;
            this.mPendingScrollPositionOffset = Integer.MIN_VALUE;
        }
        return false;
    }

    /* JADX INFO: renamed from: e0 */
    private void m39916e0(RecyclerView.Recycler recycler, RecyclerView.State state, AnchorInfo anchorInfo) {
        if (m39915d0(state, anchorInfo) || m39914c0(recycler, state, anchorInfo)) {
            return;
        }
        anchorInfo.m39922a();
        anchorInfo.f46717b = this.mStackFromEnd ? state.m40113b() - 1 : 0;
    }

    /* JADX INFO: renamed from: f0 */
    private void m39917f0(int i3, int i4, boolean z2, RecyclerView.State state) {
        int iMo39980n;
        this.mLayoutState.f46737m = resolveIsInfinite();
        this.mLayoutState.f46730f = i3;
        int[] iArr = this.mReusableIntPair;
        iArr[0] = 0;
        iArr[1] = 0;
        calculateExtraLayoutSpace(state, iArr);
        int iMax = Math.max(0, this.mReusableIntPair[0]);
        int iMax2 = Math.max(0, this.mReusableIntPair[1]);
        boolean z3 = i3 == 1;
        LayoutState layoutState = this.mLayoutState;
        int i5 = z3 ? iMax2 : iMax;
        layoutState.f46732h = i5;
        if (!z3) {
            iMax = iMax2;
        }
        layoutState.f46733i = iMax;
        if (z3) {
            layoutState.f46732h = i5 + this.mOrientationHelper.mo39976j();
            View viewM39905T = m39905T();
            LayoutState layoutState2 = this.mLayoutState;
            layoutState2.f46729e = this.mShouldReverseLayout ? -1 : 1;
            int position = getPosition(viewM39905T);
            LayoutState layoutState3 = this.mLayoutState;
            layoutState2.f46728d = position + layoutState3.f46729e;
            layoutState3.f46726b = this.mOrientationHelper.mo39970d(viewM39905T);
            iMo39980n = this.mOrientationHelper.mo39970d(viewM39905T) - this.mOrientationHelper.mo39975i();
        } else {
            View viewM39906U = m39906U();
            this.mLayoutState.f46732h += this.mOrientationHelper.mo39980n();
            LayoutState layoutState4 = this.mLayoutState;
            layoutState4.f46729e = this.mShouldReverseLayout ? 1 : -1;
            int position2 = getPosition(viewM39906U);
            LayoutState layoutState5 = this.mLayoutState;
            layoutState4.f46728d = position2 + layoutState5.f46729e;
            layoutState5.f46726b = this.mOrientationHelper.mo39973g(viewM39906U);
            iMo39980n = (-this.mOrientationHelper.mo39973g(viewM39906U)) + this.mOrientationHelper.mo39980n();
        }
        LayoutState layoutState6 = this.mLayoutState;
        layoutState6.f46727c = i4;
        if (z2) {
            layoutState6.f46727c = i4 - iMo39980n;
        }
        layoutState6.f46731g = iMo39980n;
    }

    /* JADX INFO: renamed from: g0 */
    private void m39918g0(int i3, int i4) {
        this.mLayoutState.f46727c = this.mOrientationHelper.mo39975i() - i4;
        LayoutState layoutState = this.mLayoutState;
        layoutState.f46729e = this.mShouldReverseLayout ? -1 : 1;
        layoutState.f46728d = i3;
        layoutState.f46730f = 1;
        layoutState.f46726b = i4;
        layoutState.f46731g = Integer.MIN_VALUE;
    }

    /* JADX INFO: renamed from: h0 */
    private void m39919h0(AnchorInfo anchorInfo) {
        m39918g0(anchorInfo.f46717b, anchorInfo.f46718c);
    }

    /* JADX INFO: renamed from: i0 */
    private void m39920i0(int i3, int i4) {
        this.mLayoutState.f46727c = i4 - this.mOrientationHelper.mo39980n();
        LayoutState layoutState = this.mLayoutState;
        layoutState.f46728d = i3;
        layoutState.f46729e = this.mShouldReverseLayout ? 1 : -1;
        layoutState.f46730f = -1;
        layoutState.f46726b = i4;
        layoutState.f46731g = Integer.MIN_VALUE;
    }

    /* JADX INFO: renamed from: j0 */
    private void m39921j0(AnchorInfo anchorInfo) {
        m39920i0(anchorInfo.f46717b, anchorInfo.f46718c);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    @SuppressLint({"UnknownNullness"})
    public void assertNotInLayoutOrScroll(String str) {
        if (this.mPendingSavedState == null) {
            super.assertNotInLayoutOrScroll(str);
        }
    }

    protected void calculateExtraLayoutSpace(@NonNull RecyclerView.State state, @NonNull int[] iArr) {
        int i3;
        int extraLayoutSpace = getExtraLayoutSpace(state);
        if (this.mLayoutState.f46730f == -1) {
            i3 = 0;
        } else {
            i3 = extraLayoutSpace;
            extraLayoutSpace = 0;
        }
        iArr[0] = extraLayoutSpace;
        iArr[1] = i3;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean canScrollHorizontally() {
        return this.mOrientation == 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean canScrollVertically() {
        return this.mOrientation == 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    @SuppressLint({"UnknownNullness"})
    public void collectAdjacentPrefetchPositions(int i3, int i4, RecyclerView.State state, RecyclerView.LayoutManager.LayoutPrefetchRegistry layoutPrefetchRegistry) {
        if (this.mOrientation != 0) {
            i3 = i4;
        }
        if (getChildCount() == 0 || i3 == 0) {
            return;
        }
        ensureLayoutState();
        m39917f0(i3 > 0 ? 1 : -1, Math.abs(i3), true, state);
        collectPrefetchPositionsForLayoutState(state, this.mLayoutState, layoutPrefetchRegistry);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    @SuppressLint({"UnknownNullness"})
    public void collectInitialPrefetchPositions(int i3, RecyclerView.LayoutManager.LayoutPrefetchRegistry layoutPrefetchRegistry) {
        boolean z2;
        int i4;
        SavedState savedState = this.mPendingSavedState;
        if (savedState == null || !savedState.m39934c()) {
            m39913b0();
            z2 = this.mShouldReverseLayout;
            i4 = this.mPendingScrollPosition;
            if (i4 == -1) {
                i4 = z2 ? i3 - 1 : 0;
            }
        } else {
            SavedState savedState2 = this.mPendingSavedState;
            z2 = savedState2.f46740d;
            i4 = savedState2.f46738b;
        }
        int i5 = z2 ? -1 : 1;
        for (int i6 = 0; i6 < this.mInitialPrefetchItemCount && i4 >= 0 && i4 < i3; i6++) {
            layoutPrefetchRegistry.mo39796a(i4, 0);
            i4 += i5;
        }
    }

    void collectPrefetchPositionsForLayoutState(RecyclerView.State state, LayoutState layoutState, RecyclerView.LayoutManager.LayoutPrefetchRegistry layoutPrefetchRegistry) {
        int i3 = layoutState.f46728d;
        if (i3 < 0 || i3 >= state.m40113b()) {
            return;
        }
        layoutPrefetchRegistry.mo39796a(i3, Math.max(0, layoutState.f46731g));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    @SuppressLint({"UnknownNullness"})
    public int computeHorizontalScrollExtent(RecyclerView.State state) {
        return m39896K(state);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    @SuppressLint({"UnknownNullness"})
    public int computeHorizontalScrollOffset(RecyclerView.State state) {
        return m39897L(state);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    @SuppressLint({"UnknownNullness"})
    public int computeHorizontalScrollRange(RecyclerView.State state) {
        return m39898M(state);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.SmoothScroller.ScrollVectorProvider
    @SuppressLint({"UnknownNullness"})
    public PointF computeScrollVectorForPosition(int i3) {
        if (getChildCount() == 0) {
            return null;
        }
        int i4 = (i3 < getPosition(getChildAt(0))) != this.mShouldReverseLayout ? -1 : 1;
        return this.mOrientation == 0 ? new PointF(i4, 0.0f) : new PointF(0.0f, i4);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    @SuppressLint({"UnknownNullness"})
    public int computeVerticalScrollExtent(RecyclerView.State state) {
        return m39896K(state);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    @SuppressLint({"UnknownNullness"})
    public int computeVerticalScrollOffset(RecyclerView.State state) {
        return m39897L(state);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    @SuppressLint({"UnknownNullness"})
    public int computeVerticalScrollRange(RecyclerView.State state) {
        return m39898M(state);
    }

    int convertFocusDirectionToLayoutDirection(int i3) {
        if (i3 == 1) {
            return (this.mOrientation != 1 && isLayoutRTL()) ? 1 : -1;
        }
        if (i3 == 2) {
            return (this.mOrientation != 1 && isLayoutRTL()) ? -1 : 1;
        }
        if (i3 == 17) {
            return this.mOrientation == 0 ? -1 : Integer.MIN_VALUE;
        }
        if (i3 == 33) {
            return this.mOrientation == 1 ? -1 : Integer.MIN_VALUE;
        }
        if (i3 != 66) {
            return (i3 == 130 && this.mOrientation == 1) ? 1 : Integer.MIN_VALUE;
        }
        return this.mOrientation == 0 ? 1 : Integer.MIN_VALUE;
    }

    LayoutState createLayoutState() {
        return new LayoutState();
    }

    void ensureLayoutState() {
        if (this.mLayoutState == null) {
            this.mLayoutState = createLayoutState();
        }
    }

    int fill(RecyclerView.Recycler recycler, LayoutState layoutState, RecyclerView.State state, boolean z2) {
        int i3 = layoutState.f46727c;
        int i4 = layoutState.f46731g;
        if (i4 != Integer.MIN_VALUE) {
            if (i3 < 0) {
                layoutState.f46731g = i4 + i3;
            }
            m39909X(recycler, layoutState);
        }
        int i5 = layoutState.f46727c + layoutState.f46732h;
        LayoutChunkResult layoutChunkResult = this.mLayoutChunkResult;
        while (true) {
            if ((!layoutState.f46737m && i5 <= 0) || !layoutState.m39931c(state)) {
                break;
            }
            layoutChunkResult.m39927a();
            layoutChunk(recycler, state, layoutState, layoutChunkResult);
            if (!layoutChunkResult.f46722b) {
                layoutState.f46726b += layoutChunkResult.f46721a * layoutState.f46730f;
                if (!layoutChunkResult.f46723c || layoutState.f46736l != null || !state.m40116e()) {
                    int i6 = layoutState.f46727c;
                    int i7 = layoutChunkResult.f46721a;
                    layoutState.f46727c = i6 - i7;
                    i5 -= i7;
                }
                int i8 = layoutState.f46731g;
                if (i8 != Integer.MIN_VALUE) {
                    int i9 = i8 + layoutChunkResult.f46721a;
                    layoutState.f46731g = i9;
                    int i10 = layoutState.f46727c;
                    if (i10 < 0) {
                        layoutState.f46731g = i9 + i10;
                    }
                    m39909X(recycler, layoutState);
                }
                if (z2 && layoutChunkResult.f46724d) {
                    break;
                }
            } else {
                break;
            }
        }
        return i3 - layoutState.f46727c;
    }

    public int findFirstCompletelyVisibleItemPosition() {
        View viewFindOneVisibleChild = findOneVisibleChild(0, getChildCount(), true, false);
        if (viewFindOneVisibleChild == null) {
            return -1;
        }
        return getPosition(viewFindOneVisibleChild);
    }

    View findFirstVisibleChildClosestToEnd(boolean z2, boolean z3) {
        return this.mShouldReverseLayout ? findOneVisibleChild(0, getChildCount(), z2, z3) : findOneVisibleChild(getChildCount() - 1, -1, z2, z3);
    }

    View findFirstVisibleChildClosestToStart(boolean z2, boolean z3) {
        return this.mShouldReverseLayout ? findOneVisibleChild(getChildCount() - 1, -1, z2, z3) : findOneVisibleChild(0, getChildCount(), z2, z3);
    }

    public int findFirstVisibleItemPosition() {
        View viewFindOneVisibleChild = findOneVisibleChild(0, getChildCount(), false, true);
        if (viewFindOneVisibleChild == null) {
            return -1;
        }
        return getPosition(viewFindOneVisibleChild);
    }

    public int findLastCompletelyVisibleItemPosition() {
        View viewFindOneVisibleChild = findOneVisibleChild(getChildCount() - 1, -1, true, false);
        if (viewFindOneVisibleChild == null) {
            return -1;
        }
        return getPosition(viewFindOneVisibleChild);
    }

    public int findLastVisibleItemPosition() {
        View viewFindOneVisibleChild = findOneVisibleChild(getChildCount() - 1, -1, false, true);
        if (viewFindOneVisibleChild == null) {
            return -1;
        }
        return getPosition(viewFindOneVisibleChild);
    }

    View findOnePartiallyOrCompletelyInvisibleChild(int i3, int i4) {
        int i5;
        int i6;
        ensureLayoutState();
        if (i4 <= i3 && i4 >= i3) {
            return getChildAt(i3);
        }
        if (this.mOrientationHelper.mo39973g(getChildAt(i3)) < this.mOrientationHelper.mo39980n()) {
            i5 = 16644;
            i6 = 16388;
        } else {
            i5 = 4161;
            i6 = 4097;
        }
        return this.mOrientation == 0 ? this.mHorizontalBoundCheck.m40271a(i3, i4, i5, i6) : this.mVerticalBoundCheck.m40271a(i3, i4, i5, i6);
    }

    View findOneVisibleChild(int i3, int i4, boolean z2, boolean z3) {
        ensureLayoutState();
        int i5 = z2 ? 24579 : 320;
        int i6 = z3 ? 320 : 0;
        return this.mOrientation == 0 ? this.mHorizontalBoundCheck.m40271a(i3, i4, i5, i6) : this.mVerticalBoundCheck.m40271a(i3, i4, i5, i6);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0073  */
    /* JADX WARN: Code duplicated, block: B:35:0x0077  */
    View findReferenceChild(RecyclerView.Recycler recycler, RecyclerView.State state, boolean z2, boolean z3) {
        int i3;
        int childCount;
        int i4;
        ensureLayoutState();
        int childCount2 = getChildCount();
        if (z3) {
            childCount = getChildCount() - 1;
            i3 = -1;
            i4 = -1;
        } else {
            i3 = childCount2;
            childCount = 0;
            i4 = 1;
        }
        int iM40113b = state.m40113b();
        int iMo39980n = this.mOrientationHelper.mo39980n();
        int iMo39975i = this.mOrientationHelper.mo39975i();
        View view = null;
        View view2 = null;
        View view3 = null;
        while (childCount != i3) {
            View childAt = getChildAt(childCount);
            int position = getPosition(childAt);
            int iMo39973g = this.mOrientationHelper.mo39973g(childAt);
            int iMo39970d = this.mOrientationHelper.mo39970d(childAt);
            if (position >= 0 && position < iM40113b) {
                if (!((RecyclerView.LayoutParams) childAt.getLayoutParams()).m40040e()) {
                    boolean z4 = iMo39970d <= iMo39980n && iMo39973g < iMo39980n;
                    boolean z5 = iMo39973g >= iMo39975i && iMo39970d > iMo39975i;
                    if (!z4 && !z5) {
                        return childAt;
                    }
                    if (z2) {
                        if (z5) {
                            view2 = childAt;
                        } else if (view == null) {
                            view = childAt;
                        }
                    } else if (z4) {
                        view2 = childAt;
                    } else if (view == null) {
                        view = childAt;
                    }
                } else if (view3 == null) {
                    view3 = childAt;
                }
            }
            childCount += i4;
        }
        if (view != null) {
            return view;
        }
        return view2 != null ? view2 : view3;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    @SuppressLint({"UnknownNullness"})
    public View findViewByPosition(int i3) {
        int childCount = getChildCount();
        if (childCount == 0) {
            return null;
        }
        int position = i3 - getPosition(getChildAt(0));
        if (position >= 0 && position < childCount) {
            View childAt = getChildAt(position);
            if (getPosition(childAt) == i3) {
                return childAt;
            }
        }
        return super.findViewByPosition(i3);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    @SuppressLint({"UnknownNullness"})
    public RecyclerView.LayoutParams generateDefaultLayoutParams() {
        return new RecyclerView.LayoutParams(-2, -2);
    }

    @Deprecated
    protected int getExtraLayoutSpace(RecyclerView.State state) {
        if (state.m40115d()) {
            return this.mOrientationHelper.mo39981o();
        }
        return 0;
    }

    public int getInitialPrefetchItemCount() {
        return this.mInitialPrefetchItemCount;
    }

    public int getOrientation() {
        return this.mOrientation;
    }

    public boolean getRecycleChildrenOnDetach() {
        return this.mRecycleChildrenOnDetach;
    }

    public boolean getReverseLayout() {
        return this.mReverseLayout;
    }

    public boolean getStackFromEnd() {
        return this.mStackFromEnd;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean isAutoMeasureEnabled() {
        return true;
    }

    protected boolean isLayoutRTL() {
        return getLayoutDirection() == 1;
    }

    public boolean isSmoothScrollbarEnabled() {
        return this.mSmoothScrollbarEnabled;
    }

    void layoutChunk(RecyclerView.Recycler recycler, RecyclerView.State state, LayoutState layoutState, LayoutChunkResult layoutChunkResult) {
        int i3;
        int i4;
        int i5;
        int paddingLeft;
        int iMo39972f;
        View viewM39932d = layoutState.m39932d(recycler);
        if (viewM39932d == null) {
            layoutChunkResult.f46722b = true;
            return;
        }
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) viewM39932d.getLayoutParams();
        if (layoutState.f46736l == null) {
            if (this.mShouldReverseLayout == (layoutState.f46730f == -1)) {
                addView(viewM39932d);
            } else {
                addView(viewM39932d, 0);
            }
        } else {
            if (this.mShouldReverseLayout == (layoutState.f46730f == -1)) {
                addDisappearingView(viewM39932d);
            } else {
                addDisappearingView(viewM39932d, 0);
            }
        }
        measureChildWithMargins(viewM39932d, 0, 0);
        layoutChunkResult.f46721a = this.mOrientationHelper.mo39971e(viewM39932d);
        if (this.mOrientation == 1) {
            if (isLayoutRTL()) {
                iMo39972f = getWidth() - getPaddingRight();
                paddingLeft = iMo39972f - this.mOrientationHelper.mo39972f(viewM39932d);
            } else {
                paddingLeft = getPaddingLeft();
                iMo39972f = this.mOrientationHelper.mo39972f(viewM39932d) + paddingLeft;
            }
            if (layoutState.f46730f == -1) {
                int i6 = layoutState.f46726b;
                i5 = i6;
                i4 = iMo39972f;
                i3 = i6 - layoutChunkResult.f46721a;
            } else {
                int i7 = layoutState.f46726b;
                i3 = i7;
                i4 = iMo39972f;
                i5 = layoutChunkResult.f46721a + i7;
            }
        } else {
            int paddingTop = getPaddingTop();
            int iMo39972f2 = this.mOrientationHelper.mo39972f(viewM39932d) + paddingTop;
            if (layoutState.f46730f == -1) {
                int i8 = layoutState.f46726b;
                i4 = i8;
                i3 = paddingTop;
                i5 = iMo39972f2;
                paddingLeft = i8 - layoutChunkResult.f46721a;
            } else {
                int i9 = layoutState.f46726b;
                i3 = paddingTop;
                i4 = layoutChunkResult.f46721a + i9;
                i5 = iMo39972f2;
                paddingLeft = i9;
            }
        }
        layoutDecoratedWithMargins(viewM39932d, paddingLeft, i3, i4, i5);
        if (layoutParams.m40040e() || layoutParams.m40039d()) {
            layoutChunkResult.f46723c = true;
        }
        layoutChunkResult.f46724d = viewM39932d.hasFocusable();
    }

    void onAnchorReady(RecyclerView.Recycler recycler, RecyclerView.State state, AnchorInfo anchorInfo, int i3) {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    @SuppressLint({"UnknownNullness"})
    public void onDetachedFromWindow(RecyclerView recyclerView, RecyclerView.Recycler recycler) {
        super.onDetachedFromWindow(recyclerView, recycler);
        if (this.mRecycleChildrenOnDetach) {
            removeAndRecycleAllViews(recycler);
            recycler.m40080c();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    @SuppressLint({"UnknownNullness"})
    public View onFocusSearchFailed(View view, int i3, RecyclerView.Recycler recycler, RecyclerView.State state) {
        int iConvertFocusDirectionToLayoutDirection;
        m39913b0();
        if (getChildCount() == 0 || (iConvertFocusDirectionToLayoutDirection = convertFocusDirectionToLayoutDirection(i3)) == Integer.MIN_VALUE) {
            return null;
        }
        ensureLayoutState();
        m39917f0(iConvertFocusDirectionToLayoutDirection, (int) (this.mOrientationHelper.mo39981o() * MAX_SCROLL_FACTOR), false, state);
        LayoutState layoutState = this.mLayoutState;
        layoutState.f46731g = Integer.MIN_VALUE;
        layoutState.f46725a = false;
        fill(recycler, layoutState, state, true);
        View viewM39902Q = iConvertFocusDirectionToLayoutDirection == -1 ? m39902Q() : m39901P();
        View viewM39906U = iConvertFocusDirectionToLayoutDirection == -1 ? m39906U() : m39905T();
        if (!viewM39906U.hasFocusable()) {
            return viewM39902Q;
        }
        if (viewM39902Q == null) {
            return null;
        }
        return viewM39906U;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    @SuppressLint({"UnknownNullness"})
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        if (getChildCount() > 0) {
            accessibilityEvent.setFromIndex(findFirstVisibleItemPosition());
            accessibilityEvent.setToIndex(findLastVisibleItemPosition());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    @SuppressLint({"UnknownNullness"})
    public void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) {
        int i3;
        int i4;
        int i5;
        int i6;
        int iM39903R;
        int i7;
        View viewFindViewByPosition;
        int iMo39973g;
        int iMo39975i;
        int i8 = -1;
        if (!(this.mPendingSavedState == null && this.mPendingScrollPosition == -1) && state.m40113b() == 0) {
            removeAndRecycleAllViews(recycler);
            return;
        }
        SavedState savedState = this.mPendingSavedState;
        if (savedState != null && savedState.m39934c()) {
            this.mPendingScrollPosition = this.mPendingSavedState.f46738b;
        }
        ensureLayoutState();
        this.mLayoutState.f46725a = false;
        m39913b0();
        View focusedChild = getFocusedChild();
        AnchorInfo anchorInfo = this.mAnchorInfo;
        if (!anchorInfo.f46720e || this.mPendingScrollPosition != -1 || this.mPendingSavedState != null) {
            anchorInfo.m39926e();
            AnchorInfo anchorInfo2 = this.mAnchorInfo;
            anchorInfo2.f46719d = this.mShouldReverseLayout ^ this.mStackFromEnd;
            m39916e0(recycler, state, anchorInfo2);
            this.mAnchorInfo.f46720e = true;
        } else if (focusedChild != null && (this.mOrientationHelper.mo39973g(focusedChild) >= this.mOrientationHelper.mo39975i() || this.mOrientationHelper.mo39970d(focusedChild) <= this.mOrientationHelper.mo39980n())) {
            this.mAnchorInfo.m39924c(focusedChild, getPosition(focusedChild));
        }
        LayoutState layoutState = this.mLayoutState;
        layoutState.f46730f = layoutState.f46735k >= 0 ? 1 : -1;
        int[] iArr = this.mReusableIntPair;
        iArr[0] = 0;
        iArr[1] = 0;
        calculateExtraLayoutSpace(state, iArr);
        int iMax = Math.max(0, this.mReusableIntPair[0]) + this.mOrientationHelper.mo39980n();
        int iMax2 = Math.max(0, this.mReusableIntPair[1]) + this.mOrientationHelper.mo39976j();
        if (state.m40116e() && (i7 = this.mPendingScrollPosition) != -1 && this.mPendingScrollPositionOffset != Integer.MIN_VALUE && (viewFindViewByPosition = findViewByPosition(i7)) != null) {
            if (this.mShouldReverseLayout) {
                iMo39975i = this.mOrientationHelper.mo39975i() - this.mOrientationHelper.mo39970d(viewFindViewByPosition);
                iMo39973g = this.mPendingScrollPositionOffset;
            } else {
                iMo39973g = this.mOrientationHelper.mo39973g(viewFindViewByPosition) - this.mOrientationHelper.mo39980n();
                iMo39975i = this.mPendingScrollPositionOffset;
            }
            int i9 = iMo39975i - iMo39973g;
            if (i9 > 0) {
                iMax += i9;
            } else {
                iMax2 -= i9;
            }
        }
        AnchorInfo anchorInfo3 = this.mAnchorInfo;
        if (!anchorInfo3.f46719d ? !this.mShouldReverseLayout : this.mShouldReverseLayout) {
            i8 = 1;
        }
        onAnchorReady(recycler, state, anchorInfo3, i8);
        detachAndScrapAttachedViews(recycler);
        this.mLayoutState.f46737m = resolveIsInfinite();
        this.mLayoutState.f46734j = state.m40116e();
        this.mLayoutState.f46733i = 0;
        AnchorInfo anchorInfo4 = this.mAnchorInfo;
        if (anchorInfo4.f46719d) {
            m39921j0(anchorInfo4);
            LayoutState layoutState2 = this.mLayoutState;
            layoutState2.f46732h = iMax;
            fill(recycler, layoutState2, state, false);
            LayoutState layoutState3 = this.mLayoutState;
            i4 = layoutState3.f46726b;
            int i10 = layoutState3.f46728d;
            int i11 = layoutState3.f46727c;
            if (i11 > 0) {
                iMax2 += i11;
            }
            m39919h0(this.mAnchorInfo);
            LayoutState layoutState4 = this.mLayoutState;
            layoutState4.f46732h = iMax2;
            layoutState4.f46728d += layoutState4.f46729e;
            fill(recycler, layoutState4, state, false);
            LayoutState layoutState5 = this.mLayoutState;
            i3 = layoutState5.f46726b;
            int i12 = layoutState5.f46727c;
            if (i12 > 0) {
                m39920i0(i10, i4);
                LayoutState layoutState6 = this.mLayoutState;
                layoutState6.f46732h = i12;
                fill(recycler, layoutState6, state, false);
                i4 = this.mLayoutState.f46726b;
            }
        } else {
            m39919h0(anchorInfo4);
            LayoutState layoutState7 = this.mLayoutState;
            layoutState7.f46732h = iMax2;
            fill(recycler, layoutState7, state, false);
            LayoutState layoutState8 = this.mLayoutState;
            i3 = layoutState8.f46726b;
            int i13 = layoutState8.f46728d;
            int i14 = layoutState8.f46727c;
            if (i14 > 0) {
                iMax += i14;
            }
            m39921j0(this.mAnchorInfo);
            LayoutState layoutState9 = this.mLayoutState;
            layoutState9.f46732h = iMax;
            layoutState9.f46728d += layoutState9.f46729e;
            fill(recycler, layoutState9, state, false);
            LayoutState layoutState10 = this.mLayoutState;
            i4 = layoutState10.f46726b;
            int i15 = layoutState10.f46727c;
            if (i15 > 0) {
                m39918g0(i13, i3);
                LayoutState layoutState11 = this.mLayoutState;
                layoutState11.f46732h = i15;
                fill(recycler, layoutState11, state, false);
                i3 = this.mLayoutState.f46726b;
            }
        }
        if (getChildCount() > 0) {
            if (this.mShouldReverseLayout ^ this.mStackFromEnd) {
                int iM39903R2 = m39903R(i3, recycler, state, true);
                i5 = i4 + iM39903R2;
                i6 = i3 + iM39903R2;
                iM39903R = m39904S(i5, recycler, state, false);
            } else {
                int iM39904S = m39904S(i4, recycler, state, true);
                i5 = i4 + iM39904S;
                i6 = i3 + iM39904S;
                iM39903R = m39903R(i6, recycler, state, false);
            }
            i4 = i5 + iM39903R;
            i3 = i6 + iM39903R;
        }
        m39907V(recycler, state, i4, i3);
        if (state.m40116e()) {
            this.mAnchorInfo.m39926e();
        } else {
            this.mOrientationHelper.m39986t();
        }
        this.mLastStackFromEnd = this.mStackFromEnd;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onLayoutCompleted(RecyclerView.State state) {
        super.onLayoutCompleted(state);
        this.mPendingSavedState = null;
        this.mPendingScrollPosition = -1;
        this.mPendingScrollPositionOffset = Integer.MIN_VALUE;
        this.mAnchorInfo.m39926e();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    @SuppressLint({"UnknownNullness"})
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof SavedState) {
            SavedState savedState = (SavedState) parcelable;
            this.mPendingSavedState = savedState;
            if (this.mPendingScrollPosition != -1) {
                savedState.m39935d();
            }
            requestLayout();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    @SuppressLint({"UnknownNullness"})
    public Parcelable onSaveInstanceState() {
        if (this.mPendingSavedState != null) {
            return new SavedState(this.mPendingSavedState);
        }
        SavedState savedState = new SavedState();
        if (getChildCount() > 0) {
            ensureLayoutState();
            boolean z2 = this.mLastStackFromEnd ^ this.mShouldReverseLayout;
            savedState.f46740d = z2;
            if (z2) {
                View viewM39905T = m39905T();
                savedState.f46739c = this.mOrientationHelper.mo39975i() - this.mOrientationHelper.mo39970d(viewM39905T);
                savedState.f46738b = getPosition(viewM39905T);
            } else {
                View viewM39906U = m39906U();
                savedState.f46738b = getPosition(viewM39906U);
                savedState.f46739c = this.mOrientationHelper.mo39973g(viewM39906U) - this.mOrientationHelper.mo39980n();
            }
        } else {
            savedState.m39935d();
        }
        return savedState;
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.ViewDropHandler
    public void prepareForDrop(@NonNull View view, @NonNull View view2, int i3, int i4) {
        assertNotInLayoutOrScroll("Cannot drop a view during a scroll or layout calculation");
        ensureLayoutState();
        m39913b0();
        int position = getPosition(view);
        int position2 = getPosition(view2);
        byte b3 = position < position2 ? (byte) 1 : (byte) -1;
        if (this.mShouldReverseLayout) {
            if (b3 == 1) {
                scrollToPositionWithOffset(position2, this.mOrientationHelper.mo39975i() - (this.mOrientationHelper.mo39973g(view2) + this.mOrientationHelper.mo39971e(view)));
                return;
            } else {
                scrollToPositionWithOffset(position2, this.mOrientationHelper.mo39975i() - this.mOrientationHelper.mo39970d(view2));
                return;
            }
        }
        if (b3 == -1) {
            scrollToPositionWithOffset(position2, this.mOrientationHelper.mo39973g(view2));
        } else {
            scrollToPositionWithOffset(position2, this.mOrientationHelper.mo39970d(view2) - this.mOrientationHelper.mo39971e(view));
        }
    }

    boolean resolveIsInfinite() {
        return this.mOrientationHelper.mo39978l() == 0 && this.mOrientationHelper.mo39974h() == 0;
    }

    int scrollBy(int i3, RecyclerView.Recycler recycler, RecyclerView.State state) {
        if (getChildCount() == 0 || i3 == 0) {
            return 0;
        }
        ensureLayoutState();
        this.mLayoutState.f46725a = true;
        int i4 = i3 > 0 ? 1 : -1;
        int iAbs = Math.abs(i3);
        m39917f0(i4, iAbs, true, state);
        LayoutState layoutState = this.mLayoutState;
        int iFill = layoutState.f46731g + fill(recycler, layoutState, state, false);
        if (iFill < 0) {
            return 0;
        }
        if (iAbs > iFill) {
            i3 = i4 * iFill;
        }
        this.mOrientationHelper.mo39985s(-i3);
        this.mLayoutState.f46735k = i3;
        return i3;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    @SuppressLint({"UnknownNullness"})
    public int scrollHorizontallyBy(int i3, RecyclerView.Recycler recycler, RecyclerView.State state) {
        if (this.mOrientation == 1) {
            return 0;
        }
        return scrollBy(i3, recycler, state);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void scrollToPosition(int i3) {
        this.mPendingScrollPosition = i3;
        this.mPendingScrollPositionOffset = Integer.MIN_VALUE;
        SavedState savedState = this.mPendingSavedState;
        if (savedState != null) {
            savedState.m39935d();
        }
        requestLayout();
    }

    public void scrollToPositionWithOffset(int i3, int i4) {
        this.mPendingScrollPosition = i3;
        this.mPendingScrollPositionOffset = i4;
        SavedState savedState = this.mPendingSavedState;
        if (savedState != null) {
            savedState.m39935d();
        }
        requestLayout();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    @SuppressLint({"UnknownNullness"})
    public int scrollVerticallyBy(int i3, RecyclerView.Recycler recycler, RecyclerView.State state) {
        if (this.mOrientation == 0) {
            return 0;
        }
        return scrollBy(i3, recycler, state);
    }

    public void setInitialPrefetchItemCount(int i3) {
        this.mInitialPrefetchItemCount = i3;
    }

    public void setOrientation(int i3) {
        if (i3 != 0 && i3 != 1) {
            throw new IllegalArgumentException("invalid orientation:" + i3);
        }
        assertNotInLayoutOrScroll(null);
        if (i3 != this.mOrientation || this.mOrientationHelper == null) {
            OrientationHelper orientationHelperM39968b = OrientationHelper.m39968b(this, i3);
            this.mOrientationHelper = orientationHelperM39968b;
            this.mAnchorInfo.f46716a = orientationHelperM39968b;
            this.mOrientation = i3;
            requestLayout();
        }
    }

    public void setRecycleChildrenOnDetach(boolean z2) {
        this.mRecycleChildrenOnDetach = z2;
    }

    public void setReverseLayout(boolean z2) {
        assertNotInLayoutOrScroll(null);
        if (z2 == this.mReverseLayout) {
            return;
        }
        this.mReverseLayout = z2;
        requestLayout();
    }

    public void setSmoothScrollbarEnabled(boolean z2) {
        this.mSmoothScrollbarEnabled = z2;
    }

    public void setStackFromEnd(boolean z2) {
        assertNotInLayoutOrScroll(null);
        if (this.mStackFromEnd == z2) {
            return;
        }
        this.mStackFromEnd = z2;
        requestLayout();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    boolean shouldMeasureTwice() {
        return (getHeightMode() == 1073741824 || getWidthMode() == 1073741824 || !hasFlexibleChildInBothOrientations()) ? false : true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    @SuppressLint({"UnknownNullness"})
    public void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.State state, int i3) {
        LinearSmoothScroller linearSmoothScroller = new LinearSmoothScroller(recyclerView.getContext());
        linearSmoothScroller.setTargetPosition(i3);
        startSmoothScroll(linearSmoothScroller);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean supportsPredictiveItemAnimations() {
        return this.mPendingSavedState == null && this.mLastStackFromEnd == this.mStackFromEnd;
    }

    void validateChildOrder() {
        Log.d(TAG, "validating child count " + getChildCount());
        if (getChildCount() < 1) {
            return;
        }
        int position = getPosition(getChildAt(0));
        int iMo39973g = this.mOrientationHelper.mo39973g(getChildAt(0));
        if (this.mShouldReverseLayout) {
            for (int i3 = 1; i3 < getChildCount(); i3++) {
                View childAt = getChildAt(i3);
                int position2 = getPosition(childAt);
                int iMo39973g2 = this.mOrientationHelper.mo39973g(childAt);
                if (position2 < position) {
                    m39908W();
                    StringBuilder sb = new StringBuilder();
                    sb.append("detected invalid position. loc invalid? ");
                    sb.append(iMo39973g2 < iMo39973g);
                    throw new RuntimeException(sb.toString());
                }
                if (iMo39973g2 > iMo39973g) {
                    m39908W();
                    throw new RuntimeException("detected invalid location");
                }
            }
            return;
        }
        for (int i4 = 1; i4 < getChildCount(); i4++) {
            View childAt2 = getChildAt(i4);
            int position3 = getPosition(childAt2);
            int iMo39973g3 = this.mOrientationHelper.mo39973g(childAt2);
            if (position3 < position) {
                m39908W();
                StringBuilder sb2 = new StringBuilder();
                sb2.append("detected invalid position. loc invalid? ");
                sb2.append(iMo39973g3 < iMo39973g);
                throw new RuntimeException(sb2.toString());
            }
            if (iMo39973g3 < iMo39973g) {
                m39908W();
                throw new RuntimeException("detected invalid location");
            }
        }
    }
}
