package com.google.android.flexbox;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.OrientationHelper;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class FlexboxLayoutManager extends RecyclerView.LayoutManager implements FlexContainer, RecyclerView.SmoothScroller.ScrollVectorProvider {

    /* JADX INFO: renamed from: H */
    private static final Rect f81064H = new Rect();

    /* JADX INFO: renamed from: A */
    private int f81065A;

    /* JADX INFO: renamed from: B */
    private boolean f81066B;

    /* JADX INFO: renamed from: C */
    private SparseArray f81067C;

    /* JADX INFO: renamed from: D */
    private final Context f81068D;

    /* JADX INFO: renamed from: E */
    private View f81069E;

    /* JADX INFO: renamed from: F */
    private int f81070F;

    /* JADX INFO: renamed from: G */
    private FlexboxHelper.FlexLinesResult f81071G;

    /* JADX INFO: renamed from: h */
    private int f81072h;

    /* JADX INFO: renamed from: i */
    private int f81073i;

    /* JADX INFO: renamed from: j */
    private int f81074j;

    /* JADX INFO: renamed from: k */
    private int f81075k;

    /* JADX INFO: renamed from: l */
    private int f81076l;

    /* JADX INFO: renamed from: m */
    private boolean f81077m;

    /* JADX INFO: renamed from: n */
    private boolean f81078n;

    /* JADX INFO: renamed from: o */
    private List f81079o;

    /* JADX INFO: renamed from: p */
    private final FlexboxHelper f81080p;

    /* JADX INFO: renamed from: q */
    private RecyclerView.Recycler f81081q;

    /* JADX INFO: renamed from: r */
    private RecyclerView.State f81082r;

    /* JADX INFO: renamed from: s */
    private LayoutState f81083s;

    /* JADX INFO: renamed from: t */
    private AnchorInfo f81084t;

    /* JADX INFO: renamed from: u */
    private OrientationHelper f81085u;

    /* JADX INFO: renamed from: v */
    private OrientationHelper f81086v;

    /* JADX INFO: renamed from: w */
    private SavedState f81087w;

    /* JADX INFO: renamed from: x */
    private int f81088x;

    /* JADX INFO: renamed from: y */
    private int f81089y;

    /* JADX INFO: renamed from: z */
    private int f81090z;

    private class AnchorInfo {

        /* JADX INFO: renamed from: a */
        private int f81091a;

        /* JADX INFO: renamed from: b */
        private int f81092b;

        /* JADX INFO: renamed from: c */
        private int f81093c;

        /* JADX INFO: renamed from: d */
        private int f81094d;

        /* JADX INFO: renamed from: e */
        private boolean f81095e;

        /* JADX INFO: renamed from: f */
        private boolean f81096f;

        /* JADX INFO: renamed from: g */
        private boolean f81097g;

        private AnchorInfo() {
            this.f81094d = 0;
        }

        /* JADX INFO: renamed from: l */
        static /* synthetic */ int m74546l(AnchorInfo anchorInfo, int i3) {
            int i4 = anchorInfo.f81094d + i3;
            anchorInfo.f81094d = i4;
            return i4;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: r */
        public void m74552r() {
            if (FlexboxLayoutManager.this.mo74373D() || !FlexboxLayoutManager.this.f81077m) {
                this.f81093c = this.f81095e ? FlexboxLayoutManager.this.f81085u.mo39975i() : FlexboxLayoutManager.this.f81085u.mo39980n();
            } else {
                this.f81093c = this.f81095e ? FlexboxLayoutManager.this.f81085u.mo39975i() : FlexboxLayoutManager.this.getWidth() - FlexboxLayoutManager.this.f81085u.mo39980n();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: s */
        public void m74553s(View view) {
            OrientationHelper orientationHelper = FlexboxLayoutManager.this.f81073i == 0 ? FlexboxLayoutManager.this.f81086v : FlexboxLayoutManager.this.f81085u;
            if (FlexboxLayoutManager.this.mo74373D() || !FlexboxLayoutManager.this.f81077m) {
                if (this.f81095e) {
                    this.f81093c = orientationHelper.mo39970d(view) + orientationHelper.m39982p();
                } else {
                    this.f81093c = orientationHelper.mo39973g(view);
                }
            } else if (this.f81095e) {
                this.f81093c = orientationHelper.mo39973g(view) + orientationHelper.m39982p();
            } else {
                this.f81093c = orientationHelper.mo39970d(view);
            }
            this.f81091a = FlexboxLayoutManager.this.getPosition(view);
            this.f81097g = false;
            int[] iArr = FlexboxLayoutManager.this.f81080p.f81027c;
            int i3 = this.f81091a;
            if (i3 == -1) {
                i3 = 0;
            }
            int i4 = iArr[i3];
            this.f81092b = i4 != -1 ? i4 : 0;
            if (FlexboxLayoutManager.this.f81079o.size() > this.f81092b) {
                this.f81091a = ((FlexLine) FlexboxLayoutManager.this.f81079o.get(this.f81092b)).f81021o;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: t */
        public void m74554t() {
            this.f81091a = -1;
            this.f81092b = -1;
            this.f81093c = Integer.MIN_VALUE;
            this.f81096f = false;
            this.f81097g = false;
            if (FlexboxLayoutManager.this.mo74373D()) {
                if (FlexboxLayoutManager.this.f81073i == 0) {
                    this.f81095e = FlexboxLayoutManager.this.f81072h == 1;
                    return;
                } else {
                    this.f81095e = FlexboxLayoutManager.this.f81073i == 2;
                    return;
                }
            }
            if (FlexboxLayoutManager.this.f81073i == 0) {
                this.f81095e = FlexboxLayoutManager.this.f81072h == 3;
            } else {
                this.f81095e = FlexboxLayoutManager.this.f81073i == 2;
            }
        }

        public String toString() {
            return "AnchorInfo{mPosition=" + this.f81091a + ", mFlexLinePosition=" + this.f81092b + ", mCoordinate=" + this.f81093c + ", mPerpendicularCoordinate=" + this.f81094d + ", mLayoutFromEnd=" + this.f81095e + ", mValid=" + this.f81096f + ", mAssignedFromSavedState=" + this.f81097g + '}';
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    public static class LayoutParams extends RecyclerView.LayoutParams implements FlexItem {
        public static final Parcelable.Creator<LayoutParams> CREATOR = new Parcelable.Creator<LayoutParams>() { // from class: com.google.android.flexbox.FlexboxLayoutManager.LayoutParams.1
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public LayoutParams createFromParcel(Parcel parcel) {
                return new LayoutParams(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public LayoutParams[] newArray(int i3) {
                return new LayoutParams[i3];
            }
        };

        /* JADX INFO: renamed from: g */
        private float f81099g;

        /* JADX INFO: renamed from: h */
        private float f81100h;

        /* JADX INFO: renamed from: i */
        private int f81101i;

        /* JADX INFO: renamed from: j */
        private float f81102j;

        /* JADX INFO: renamed from: k */
        private int f81103k;

        /* JADX INFO: renamed from: l */
        private int f81104l;

        /* JADX INFO: renamed from: m */
        private int f81105m;

        /* JADX INFO: renamed from: n */
        private int f81106n;

        /* JADX INFO: renamed from: o */
        private boolean f81107o;

        public LayoutParams(int i3, int i4) {
            super(i3, i4);
            this.f81099g = 0.0f;
            this.f81100h = 1.0f;
            this.f81101i = -1;
            this.f81102j = -1.0f;
            this.f81105m = 16777215;
            this.f81106n = 16777215;
        }

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f81099g = 0.0f;
            this.f81100h = 1.0f;
            this.f81101i = -1;
            this.f81102j = -1.0f;
            this.f81105m = 16777215;
            this.f81106n = 16777215;
        }

        protected LayoutParams(Parcel parcel) {
            super(-2, -2);
            this.f81099g = 0.0f;
            this.f81100h = 1.0f;
            this.f81101i = -1;
            this.f81102j = -1.0f;
            this.f81105m = 16777215;
            this.f81106n = 16777215;
            this.f81099g = parcel.readFloat();
            this.f81100h = parcel.readFloat();
            this.f81101i = parcel.readInt();
            this.f81102j = parcel.readFloat();
            this.f81103k = parcel.readInt();
            this.f81104l = parcel.readInt();
            this.f81105m = parcel.readInt();
            this.f81106n = parcel.readInt();
            this.f81107o = parcel.readByte() != 0;
            ((ViewGroup.MarginLayoutParams) this).bottomMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).leftMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).rightMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).topMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).height = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).width = parcel.readInt();
        }

        @Override // com.google.android.flexbox.FlexItem
        /* JADX INFO: renamed from: O1 */
        public int mo74382O1() {
            return ((ViewGroup.MarginLayoutParams) this).leftMargin;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* JADX INFO: renamed from: U0 */
        public int mo74383U0() {
            return this.f81101i;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* JADX INFO: renamed from: W0 */
        public float mo74384W0() {
            return this.f81100h;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* JADX INFO: renamed from: Z */
        public int mo74385Z() {
            return ((ViewGroup.MarginLayoutParams) this).topMargin;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* JADX INFO: renamed from: a2 */
        public int mo74386a2() {
            return ((ViewGroup.MarginLayoutParams) this).rightMargin;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* JADX INFO: renamed from: b2 */
        public int mo74387b2() {
            return this.f81104l;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* JADX INFO: renamed from: f2 */
        public int mo74388f2() {
            return this.f81106n;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int getHeight() {
            return ((ViewGroup.MarginLayoutParams) this).height;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int getOrder() {
            return 1;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int getWidth() {
            return ((ViewGroup.MarginLayoutParams) this).width;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* JADX INFO: renamed from: h1 */
        public void mo74389h1(int i3) {
            this.f81104l = i3;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* JADX INFO: renamed from: j1 */
        public float mo74390j1() {
            return this.f81099g;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* JADX INFO: renamed from: k1 */
        public float mo74391k1() {
            return this.f81102j;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* JADX INFO: renamed from: o1 */
        public boolean mo74392o1() {
            return this.f81107o;
        }

        @Override // com.google.android.flexbox.FlexItem
        public void setMinWidth(int i3) {
            this.f81103k = i3;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* JADX INFO: renamed from: w */
        public int mo74393w() {
            return this.f81105m;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* JADX INFO: renamed from: w0 */
        public int mo74394w0() {
            return ((ViewGroup.MarginLayoutParams) this).bottomMargin;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i3) {
            parcel.writeFloat(this.f81099g);
            parcel.writeFloat(this.f81100h);
            parcel.writeInt(this.f81101i);
            parcel.writeFloat(this.f81102j);
            parcel.writeInt(this.f81103k);
            parcel.writeInt(this.f81104l);
            parcel.writeInt(this.f81105m);
            parcel.writeInt(this.f81106n);
            parcel.writeByte(this.f81107o ? (byte) 1 : (byte) 0);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).bottomMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).leftMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).rightMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).topMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).height);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).width);
        }

        @Override // com.google.android.flexbox.FlexItem
        /* JADX INFO: renamed from: x */
        public int mo74395x() {
            return this.f81103k;
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    private static class LayoutState {

        /* JADX INFO: renamed from: a */
        private int f81108a;

        /* JADX INFO: renamed from: b */
        private boolean f81109b;

        /* JADX INFO: renamed from: c */
        private int f81110c;

        /* JADX INFO: renamed from: d */
        private int f81111d;

        /* JADX INFO: renamed from: e */
        private int f81112e;

        /* JADX INFO: renamed from: f */
        private int f81113f;

        /* JADX INFO: renamed from: g */
        private int f81114g;

        /* JADX INFO: renamed from: h */
        private int f81115h;

        /* JADX INFO: renamed from: i */
        private int f81116i;

        /* JADX INFO: renamed from: j */
        private boolean f81117j;

        private LayoutState() {
            this.f81115h = 1;
            this.f81116i = 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: D */
        public boolean m74560D(RecyclerView.State state, List list) {
            int i3;
            int i4 = this.f81111d;
            return i4 >= 0 && i4 < state.m40113b() && (i3 = this.f81110c) >= 0 && i3 < list.size();
        }

        /* JADX INFO: renamed from: c */
        static /* synthetic */ int m74563c(LayoutState layoutState, int i3) {
            int i4 = layoutState.f81112e + i3;
            layoutState.f81112e = i4;
            return i4;
        }

        /* JADX INFO: renamed from: d */
        static /* synthetic */ int m74564d(LayoutState layoutState, int i3) {
            int i4 = layoutState.f81112e - i3;
            layoutState.f81112e = i4;
            return i4;
        }

        /* JADX INFO: renamed from: i */
        static /* synthetic */ int m74569i(LayoutState layoutState, int i3) {
            int i4 = layoutState.f81108a - i3;
            layoutState.f81108a = i4;
            return i4;
        }

        /* JADX INFO: renamed from: l */
        static /* synthetic */ int m74572l(LayoutState layoutState) {
            int i3 = layoutState.f81110c;
            layoutState.f81110c = i3 + 1;
            return i3;
        }

        /* JADX INFO: renamed from: m */
        static /* synthetic */ int m74573m(LayoutState layoutState) {
            int i3 = layoutState.f81110c;
            layoutState.f81110c = i3 - 1;
            return i3;
        }

        /* JADX INFO: renamed from: n */
        static /* synthetic */ int m74574n(LayoutState layoutState, int i3) {
            int i4 = layoutState.f81110c + i3;
            layoutState.f81110c = i4;
            return i4;
        }

        /* JADX INFO: renamed from: q */
        static /* synthetic */ int m74577q(LayoutState layoutState, int i3) {
            int i4 = layoutState.f81113f + i3;
            layoutState.f81113f = i4;
            return i4;
        }

        /* JADX INFO: renamed from: u */
        static /* synthetic */ int m74581u(LayoutState layoutState, int i3) {
            int i4 = layoutState.f81111d + i3;
            layoutState.f81111d = i4;
            return i4;
        }

        /* JADX INFO: renamed from: v */
        static /* synthetic */ int m74582v(LayoutState layoutState, int i3) {
            int i4 = layoutState.f81111d - i3;
            layoutState.f81111d = i4;
            return i4;
        }

        public String toString() {
            return "LayoutState{mAvailable=" + this.f81108a + ", mFlexLinePosition=" + this.f81110c + ", mPosition=" + this.f81111d + ", mOffset=" + this.f81112e + ", mScrollingOffset=" + this.f81113f + ", mLastScrollDelta=" + this.f81114g + ", mItemDirection=" + this.f81115h + ", mLayoutDirection=" + this.f81116i + '}';
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    private static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.Creator<SavedState>() { // from class: com.google.android.flexbox.FlexboxLayoutManager.SavedState.1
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
        private int f81118b;

        /* JADX INFO: renamed from: c */
        private int f81119c;

        SavedState() {
        }

        private SavedState(Parcel parcel) {
            this.f81118b = parcel.readInt();
            this.f81119c = parcel.readInt();
        }

        private SavedState(SavedState savedState) {
            this.f81118b = savedState.f81118b;
            this.f81119c = savedState.f81119c;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: g */
        public boolean m74593g(int i3) {
            int i4 = this.f81118b;
            return i4 >= 0 && i4 < i3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: h */
        public void m74594h() {
            this.f81118b = -1;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public String toString() {
            return "SavedState{mAnchorPosition=" + this.f81118b + ", mAnchorOffset=" + this.f81119c + '}';
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i3) {
            parcel.writeInt(this.f81118b);
            parcel.writeInt(this.f81119c);
        }
    }

    public FlexboxLayoutManager(Context context) {
        this(context, 0, 1);
    }

    public FlexboxLayoutManager(Context context, int i3, int i4) {
        this.f81076l = -1;
        this.f81079o = new ArrayList();
        this.f81080p = new FlexboxHelper(this);
        this.f81084t = new AnchorInfo();
        this.f81088x = -1;
        this.f81089y = Integer.MIN_VALUE;
        this.f81090z = Integer.MIN_VALUE;
        this.f81065A = Integer.MIN_VALUE;
        this.f81067C = new SparseArray();
        this.f81070F = -1;
        this.f81071G = new FlexboxHelper.FlexLinesResult();
        m74530C0(i3);
        m74531D0(i4);
        m74529B0(4);
        this.f81068D = context;
    }

    public FlexboxLayoutManager(Context context, AttributeSet attributeSet, int i3, int i4) {
        this.f81076l = -1;
        this.f81079o = new ArrayList();
        this.f81080p = new FlexboxHelper(this);
        this.f81084t = new AnchorInfo();
        this.f81088x = -1;
        this.f81089y = Integer.MIN_VALUE;
        this.f81090z = Integer.MIN_VALUE;
        this.f81065A = Integer.MIN_VALUE;
        this.f81067C = new SparseArray();
        this.f81070F = -1;
        this.f81071G = new FlexboxHelper.FlexLinesResult();
        RecyclerView.LayoutManager.Properties properties = RecyclerView.LayoutManager.getProperties(context, attributeSet, i3, i4);
        int i5 = properties.f46801a;
        if (i5 != 0) {
            if (i5 == 1) {
                if (properties.f46803c) {
                    m74530C0(3);
                } else {
                    m74530C0(2);
                }
            }
        } else if (properties.f46803c) {
            m74530C0(1);
        } else {
            m74530C0(0);
        }
        m74531D0(1);
        m74529B0(4);
        this.f81068D = context;
    }

    /* JADX INFO: renamed from: A0 */
    private void m74480A0() {
        int layoutDirection = getLayoutDirection();
        int i3 = this.f81072h;
        if (i3 == 0) {
            this.f81077m = layoutDirection == 1;
            this.f81078n = this.f81073i == 2;
            return;
        }
        if (i3 == 1) {
            this.f81077m = layoutDirection != 1;
            this.f81078n = this.f81073i == 2;
            return;
        }
        if (i3 == 2) {
            boolean z2 = layoutDirection == 1;
            this.f81077m = z2;
            if (this.f81073i == 2) {
                this.f81077m = !z2;
            }
            this.f81078n = false;
            return;
        }
        if (i3 != 3) {
            this.f81077m = false;
            this.f81078n = false;
            return;
        }
        boolean z3 = layoutDirection == 1;
        this.f81077m = z3;
        if (this.f81073i == 2) {
            this.f81077m = !z3;
        }
        this.f81078n = true;
    }

    /* JADX INFO: renamed from: E0 */
    private boolean m74481E0(RecyclerView.State state, AnchorInfo anchorInfo) {
        if (getChildCount() == 0) {
            return false;
        }
        View viewM74507b0 = anchorInfo.f81095e ? m74507b0(state.m40113b()) : m74505Z(state.m40113b());
        if (viewM74507b0 == null) {
            return false;
        }
        anchorInfo.m74553s(viewM74507b0);
        if (state.m40116e() || !supportsPredictiveItemAnimations()) {
            return true;
        }
        if (this.f81085u.mo39973g(viewM74507b0) < this.f81085u.mo39975i() && this.f81085u.mo39970d(viewM74507b0) >= this.f81085u.mo39980n()) {
            return true;
        }
        anchorInfo.f81093c = anchorInfo.f81095e ? this.f81085u.mo39975i() : this.f81085u.mo39980n();
        return true;
    }

    /* JADX INFO: renamed from: F0 */
    private boolean m74482F0(RecyclerView.State state, AnchorInfo anchorInfo, SavedState savedState) {
        int i3;
        View childAt;
        if (!state.m40116e() && (i3 = this.f81088x) != -1) {
            if (i3 >= 0 && i3 < state.m40113b()) {
                anchorInfo.f81091a = this.f81088x;
                anchorInfo.f81092b = this.f81080p.f81027c[anchorInfo.f81091a];
                SavedState savedState2 = this.f81087w;
                if (savedState2 != null && savedState2.m74593g(state.m40113b())) {
                    anchorInfo.f81093c = this.f81085u.mo39980n() + savedState.f81119c;
                    anchorInfo.f81097g = true;
                    anchorInfo.f81092b = -1;
                    return true;
                }
                if (this.f81089y != Integer.MIN_VALUE) {
                    if (mo74373D() || !this.f81077m) {
                        anchorInfo.f81093c = this.f81085u.mo39980n() + this.f81089y;
                    } else {
                        anchorInfo.f81093c = this.f81089y - this.f81085u.mo39976j();
                    }
                    return true;
                }
                View viewFindViewByPosition = findViewByPosition(this.f81088x);
                if (viewFindViewByPosition == null) {
                    if (getChildCount() > 0 && (childAt = getChildAt(0)) != null) {
                        anchorInfo.f81095e = this.f81088x < getPosition(childAt);
                    }
                    anchorInfo.m74552r();
                } else {
                    if (this.f81085u.mo39971e(viewFindViewByPosition) > this.f81085u.mo39981o()) {
                        anchorInfo.m74552r();
                        return true;
                    }
                    if (this.f81085u.mo39973g(viewFindViewByPosition) - this.f81085u.mo39980n() < 0) {
                        anchorInfo.f81093c = this.f81085u.mo39980n();
                        anchorInfo.f81095e = false;
                        return true;
                    }
                    if (this.f81085u.mo39975i() - this.f81085u.mo39970d(viewFindViewByPosition) < 0) {
                        anchorInfo.f81093c = this.f81085u.mo39975i();
                        anchorInfo.f81095e = true;
                        return true;
                    }
                    anchorInfo.f81093c = anchorInfo.f81095e ? this.f81085u.mo39970d(viewFindViewByPosition) + this.f81085u.m39982p() : this.f81085u.mo39973g(viewFindViewByPosition);
                }
                return true;
            }
            this.f81088x = -1;
            this.f81089y = Integer.MIN_VALUE;
        }
        return false;
    }

    /* JADX INFO: renamed from: G0 */
    private void m74483G0(RecyclerView.State state, AnchorInfo anchorInfo) {
        if (m74482F0(state, anchorInfo, this.f81087w) || m74481E0(state, anchorInfo)) {
            return;
        }
        anchorInfo.m74552r();
        anchorInfo.f81091a = 0;
        anchorInfo.f81092b = 0;
    }

    /* JADX INFO: renamed from: H0 */
    private void m74484H0(int i3) {
        if (i3 >= findLastVisibleItemPosition()) {
            return;
        }
        int childCount = getChildCount();
        this.f81080p.m74448t(childCount);
        this.f81080p.m74449u(childCount);
        this.f81080p.m74447s(childCount);
        if (i3 >= this.f81080p.f81027c.length) {
            return;
        }
        this.f81070F = i3;
        View viewM74514i0 = m74514i0();
        if (viewM74514i0 == null) {
            return;
        }
        this.f81088x = getPosition(viewM74514i0);
        if (mo74373D() || !this.f81077m) {
            this.f81089y = this.f81085u.mo39973g(viewM74514i0) - this.f81085u.mo39980n();
        } else {
            this.f81089y = this.f81085u.mo39970d(viewM74514i0) + this.f81085u.mo39976j();
        }
    }

    /* JADX INFO: renamed from: I */
    private static boolean m74485I(int i3, int i4, int i5) {
        int mode = View.MeasureSpec.getMode(i4);
        int size = View.MeasureSpec.getSize(i4);
        if (i5 > 0 && i3 != i5) {
            return false;
        }
        if (mode == Integer.MIN_VALUE) {
            return size >= i3;
        }
        if (mode != 0) {
            return mode == 1073741824 && size == i3;
        }
        return true;
    }

    /* JADX INFO: renamed from: I0 */
    private void m74486I0(int i3) {
        int i4;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getWidth(), getWidthMode());
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getHeight(), getHeightMode());
        int width = getWidth();
        int height = getHeight();
        boolean z2 = false;
        if (mo74373D()) {
            int i5 = this.f81090z;
            if (i5 != Integer.MIN_VALUE && i5 != width) {
                z2 = true;
            }
            i4 = this.f81083s.f81109b ? this.f81068D.getResources().getDisplayMetrics().heightPixels : this.f81083s.f81108a;
        } else {
            int i6 = this.f81065A;
            if (i6 != Integer.MIN_VALUE && i6 != height) {
                z2 = true;
            }
            i4 = this.f81083s.f81109b ? this.f81068D.getResources().getDisplayMetrics().widthPixels : this.f81083s.f81108a;
        }
        int i7 = i4;
        this.f81090z = width;
        this.f81065A = height;
        int i8 = this.f81070F;
        if (i8 == -1 && (this.f81088x != -1 || z2)) {
            if (this.f81084t.f81095e) {
                return;
            }
            this.f81079o.clear();
            this.f81071G.m74452a();
            if (mo74373D()) {
                this.f81080p.m74437e(this.f81071G, iMakeMeasureSpec, iMakeMeasureSpec2, i7, this.f81084t.f81091a, this.f81079o);
            } else {
                this.f81080p.m74440h(this.f81071G, iMakeMeasureSpec, iMakeMeasureSpec2, i7, this.f81084t.f81091a, this.f81079o);
            }
            this.f81079o = this.f81071G.f81030a;
            this.f81080p.m74445p(iMakeMeasureSpec, iMakeMeasureSpec2);
            this.f81080p.m74432X();
            AnchorInfo anchorInfo = this.f81084t;
            anchorInfo.f81092b = this.f81080p.f81027c[anchorInfo.f81091a];
            this.f81083s.f81110c = this.f81084t.f81092b;
            return;
        }
        int iMin = i8 != -1 ? Math.min(i8, this.f81084t.f81091a) : this.f81084t.f81091a;
        this.f81071G.m74452a();
        if (mo74373D()) {
            if (this.f81079o.size() > 0) {
                this.f81080p.m74441j(this.f81079o, iMin);
                this.f81080p.m74434b(this.f81071G, iMakeMeasureSpec, iMakeMeasureSpec2, i7, iMin, this.f81084t.f81091a, this.f81079o);
            } else {
                this.f81080p.m74447s(i3);
                this.f81080p.m74436d(this.f81071G, iMakeMeasureSpec, iMakeMeasureSpec2, i7, 0, this.f81079o);
            }
        } else if (this.f81079o.size() > 0) {
            this.f81080p.m74441j(this.f81079o, iMin);
            this.f81080p.m74434b(this.f81071G, iMakeMeasureSpec2, iMakeMeasureSpec, i7, iMin, this.f81084t.f81091a, this.f81079o);
        } else {
            this.f81080p.m74447s(i3);
            this.f81080p.m74439g(this.f81071G, iMakeMeasureSpec, iMakeMeasureSpec2, i7, 0, this.f81079o);
        }
        this.f81079o = this.f81071G.f81030a;
        this.f81080p.m74446q(iMakeMeasureSpec, iMakeMeasureSpec2, iMin);
        this.f81080p.m74433Y(iMin);
    }

    /* JADX INFO: renamed from: J0 */
    private void m74487J0(int i3, int i4) {
        this.f81083s.f81116i = i3;
        boolean zMo74373D = mo74373D();
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getWidth(), getWidthMode());
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getHeight(), getHeightMode());
        boolean z2 = !zMo74373D && this.f81077m;
        if (i3 == 1) {
            View childAt = getChildAt(getChildCount() - 1);
            if (childAt == null) {
                return;
            }
            this.f81083s.f81112e = this.f81085u.mo39970d(childAt);
            int position = getPosition(childAt);
            View viewM74508c0 = m74508c0(childAt, (FlexLine) this.f81079o.get(this.f81080p.f81027c[position]));
            this.f81083s.f81115h = 1;
            LayoutState layoutState = this.f81083s;
            layoutState.f81111d = position + layoutState.f81115h;
            if (this.f81080p.f81027c.length <= this.f81083s.f81111d) {
                this.f81083s.f81110c = -1;
            } else {
                LayoutState layoutState2 = this.f81083s;
                layoutState2.f81110c = this.f81080p.f81027c[layoutState2.f81111d];
            }
            if (z2) {
                this.f81083s.f81112e = this.f81085u.mo39973g(viewM74508c0);
                this.f81083s.f81113f = (-this.f81085u.mo39973g(viewM74508c0)) + this.f81085u.mo39980n();
                LayoutState layoutState3 = this.f81083s;
                layoutState3.f81113f = Math.max(layoutState3.f81113f, 0);
            } else {
                this.f81083s.f81112e = this.f81085u.mo39970d(viewM74508c0);
                this.f81083s.f81113f = this.f81085u.mo39970d(viewM74508c0) - this.f81085u.mo39975i();
            }
            if ((this.f81083s.f81110c == -1 || this.f81083s.f81110c > this.f81079o.size() - 1) && this.f81083s.f81111d <= getFlexItemCount()) {
                int i5 = i4 - this.f81083s.f81113f;
                this.f81071G.m74452a();
                if (i5 > 0) {
                    if (zMo74373D) {
                        this.f81080p.m74436d(this.f81071G, iMakeMeasureSpec, iMakeMeasureSpec2, i5, this.f81083s.f81111d, this.f81079o);
                    } else {
                        this.f81080p.m74439g(this.f81071G, iMakeMeasureSpec, iMakeMeasureSpec2, i5, this.f81083s.f81111d, this.f81079o);
                    }
                    this.f81080p.m74446q(iMakeMeasureSpec, iMakeMeasureSpec2, this.f81083s.f81111d);
                    this.f81080p.m74433Y(this.f81083s.f81111d);
                }
            }
        } else {
            View childAt2 = getChildAt(0);
            if (childAt2 == null) {
                return;
            }
            this.f81083s.f81112e = this.f81085u.mo39973g(childAt2);
            int position2 = getPosition(childAt2);
            View viewM74506a0 = m74506a0(childAt2, (FlexLine) this.f81079o.get(this.f81080p.f81027c[position2]));
            this.f81083s.f81115h = 1;
            int i6 = this.f81080p.f81027c[position2];
            if (i6 == -1) {
                i6 = 0;
            }
            if (i6 > 0) {
                this.f81083s.f81111d = position2 - ((FlexLine) this.f81079o.get(i6 - 1)).m74397b();
            } else {
                this.f81083s.f81111d = -1;
            }
            this.f81083s.f81110c = i6 > 0 ? i6 - 1 : 0;
            if (z2) {
                this.f81083s.f81112e = this.f81085u.mo39970d(viewM74506a0);
                this.f81083s.f81113f = this.f81085u.mo39970d(viewM74506a0) - this.f81085u.mo39975i();
                LayoutState layoutState4 = this.f81083s;
                layoutState4.f81113f = Math.max(layoutState4.f81113f, 0);
            } else {
                this.f81083s.f81112e = this.f81085u.mo39973g(viewM74506a0);
                this.f81083s.f81113f = (-this.f81085u.mo39973g(viewM74506a0)) + this.f81085u.mo39980n();
            }
        }
        LayoutState layoutState5 = this.f81083s;
        layoutState5.f81108a = i4 - layoutState5.f81113f;
    }

    /* JADX INFO: renamed from: K0 */
    private void m74489K0(AnchorInfo anchorInfo, boolean z2, boolean z3) {
        if (z3) {
            m74528z0();
        } else {
            this.f81083s.f81109b = false;
        }
        if (mo74373D() || !this.f81077m) {
            this.f81083s.f81108a = this.f81085u.mo39975i() - anchorInfo.f81093c;
        } else {
            this.f81083s.f81108a = anchorInfo.f81093c - getPaddingRight();
        }
        this.f81083s.f81111d = anchorInfo.f81091a;
        this.f81083s.f81115h = 1;
        this.f81083s.f81116i = 1;
        this.f81083s.f81112e = anchorInfo.f81093c;
        this.f81083s.f81113f = Integer.MIN_VALUE;
        this.f81083s.f81110c = anchorInfo.f81092b;
        if (!z2 || this.f81079o.size() <= 1 || anchorInfo.f81092b < 0 || anchorInfo.f81092b >= this.f81079o.size() - 1) {
            return;
        }
        FlexLine flexLine = (FlexLine) this.f81079o.get(anchorInfo.f81092b);
        LayoutState.m74572l(this.f81083s);
        LayoutState.m74581u(this.f81083s, flexLine.m74397b());
    }

    /* JADX INFO: renamed from: L0 */
    private void m74491L0(AnchorInfo anchorInfo, boolean z2, boolean z3) {
        if (z3) {
            m74528z0();
        } else {
            this.f81083s.f81109b = false;
        }
        if (mo74373D() || !this.f81077m) {
            this.f81083s.f81108a = anchorInfo.f81093c - this.f81085u.mo39980n();
        } else {
            this.f81083s.f81108a = (this.f81069E.getWidth() - anchorInfo.f81093c) - this.f81085u.mo39980n();
        }
        this.f81083s.f81111d = anchorInfo.f81091a;
        this.f81083s.f81115h = 1;
        this.f81083s.f81116i = -1;
        this.f81083s.f81112e = anchorInfo.f81093c;
        this.f81083s.f81113f = Integer.MIN_VALUE;
        this.f81083s.f81110c = anchorInfo.f81092b;
        if (!z2 || anchorInfo.f81092b <= 0 || this.f81079o.size() <= anchorInfo.f81092b) {
            return;
        }
        FlexLine flexLine = (FlexLine) this.f81079o.get(anchorInfo.f81092b);
        LayoutState.m74573m(this.f81083s);
        LayoutState.m74582v(this.f81083s, flexLine.m74397b());
    }

    /* JADX INFO: renamed from: R */
    private boolean m74497R(View view, int i3) {
        if (mo74373D() || !this.f81077m) {
            return this.f81085u.mo39973g(view) >= this.f81085u.mo39974h() - i3;
        }
        return this.f81085u.mo39970d(view) <= i3;
    }

    /* JADX INFO: renamed from: S */
    private boolean m74498S(View view, int i3) {
        if (mo74373D() || !this.f81077m) {
            return this.f81085u.mo39970d(view) <= i3;
        }
        return this.f81085u.mo39974h() - this.f81085u.mo39973g(view) <= i3;
    }

    /* JADX INFO: renamed from: T */
    private void m74499T() {
        this.f81079o.clear();
        this.f81084t.m74554t();
        this.f81084t.f81094d = 0;
    }

    /* JADX INFO: renamed from: U */
    private int m74500U(RecyclerView.State state) {
        if (getChildCount() == 0) {
            return 0;
        }
        int iM40113b = state.m40113b();
        m74503X();
        View viewM74505Z = m74505Z(iM40113b);
        View viewM74507b0 = m74507b0(iM40113b);
        if (state.m40113b() == 0 || viewM74505Z == null || viewM74507b0 == null) {
            return 0;
        }
        return Math.min(this.f81085u.mo39981o(), this.f81085u.mo39970d(viewM74507b0) - this.f81085u.mo39973g(viewM74505Z));
    }

    /* JADX INFO: renamed from: V */
    private int m74501V(RecyclerView.State state) {
        if (getChildCount() == 0) {
            return 0;
        }
        int iM40113b = state.m40113b();
        View viewM74505Z = m74505Z(iM40113b);
        View viewM74507b0 = m74507b0(iM40113b);
        if (state.m40113b() != 0 && viewM74505Z != null && viewM74507b0 != null) {
            int position = getPosition(viewM74505Z);
            int position2 = getPosition(viewM74507b0);
            int iAbs = Math.abs(this.f81085u.mo39970d(viewM74507b0) - this.f81085u.mo39973g(viewM74505Z));
            int[] iArr = this.f81080p.f81027c;
            int i3 = iArr[position];
            if (i3 != 0 && i3 != -1) {
                return Math.round((i3 * (iAbs / ((iArr[position2] - i3) + 1))) + (this.f81085u.mo39980n() - this.f81085u.mo39973g(viewM74505Z)));
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: W */
    private int m74502W(RecyclerView.State state) {
        if (getChildCount() == 0) {
            return 0;
        }
        int iM40113b = state.m40113b();
        View viewM74505Z = m74505Z(iM40113b);
        View viewM74507b0 = m74507b0(iM40113b);
        if (state.m40113b() == 0 || viewM74505Z == null || viewM74507b0 == null) {
            return 0;
        }
        return (int) ((Math.abs(this.f81085u.mo39970d(viewM74507b0) - this.f81085u.mo39973g(viewM74505Z)) / ((findLastVisibleItemPosition() - findFirstVisibleItemPosition()) + 1)) * state.m40113b());
    }

    /* JADX INFO: renamed from: X */
    private void m74503X() {
        if (this.f81085u != null) {
            return;
        }
        if (mo74373D()) {
            if (this.f81073i == 0) {
                this.f81085u = OrientationHelper.m39967a(this);
                this.f81086v = OrientationHelper.m39969c(this);
                return;
            } else {
                this.f81085u = OrientationHelper.m39969c(this);
                this.f81086v = OrientationHelper.m39967a(this);
                return;
            }
        }
        if (this.f81073i == 0) {
            this.f81085u = OrientationHelper.m39969c(this);
            this.f81086v = OrientationHelper.m39967a(this);
        } else {
            this.f81085u = OrientationHelper.m39967a(this);
            this.f81086v = OrientationHelper.m39969c(this);
        }
    }

    /* JADX INFO: renamed from: Y */
    private int m74504Y(RecyclerView.Recycler recycler, RecyclerView.State state, LayoutState layoutState) {
        if (layoutState.f81113f != Integer.MIN_VALUE) {
            if (layoutState.f81108a < 0) {
                LayoutState.m74577q(layoutState, layoutState.f81108a);
            }
            m74524v0(recycler, layoutState);
        }
        int i3 = layoutState.f81108a;
        int iM74396a = layoutState.f81108a;
        boolean zMo74373D = mo74373D();
        int iM74521s0 = 0;
        while (true) {
            if ((iM74396a <= 0 && !this.f81083s.f81109b) || !layoutState.m74560D(state, this.f81079o)) {
                break;
            }
            FlexLine flexLine = (FlexLine) this.f81079o.get(layoutState.f81110c);
            layoutState.f81111d = flexLine.f81021o;
            iM74521s0 += m74521s0(flexLine, layoutState);
            if (zMo74373D || !this.f81077m) {
                LayoutState.m74563c(layoutState, flexLine.m74396a() * layoutState.f81116i);
            } else {
                LayoutState.m74564d(layoutState, flexLine.m74396a() * layoutState.f81116i);
            }
            iM74396a -= flexLine.m74396a();
        }
        LayoutState.m74569i(layoutState, iM74521s0);
        if (layoutState.f81113f != Integer.MIN_VALUE) {
            LayoutState.m74577q(layoutState, iM74521s0);
            if (layoutState.f81108a < 0) {
                LayoutState.m74577q(layoutState, layoutState.f81108a);
            }
            m74524v0(recycler, layoutState);
        }
        return i3 - layoutState.f81108a;
    }

    /* JADX INFO: renamed from: Z */
    private View m74505Z(int i3) {
        View viewM74510e0 = m74510e0(0, getChildCount(), i3);
        if (viewM74510e0 == null) {
            return null;
        }
        int i4 = this.f81080p.f81027c[getPosition(viewM74510e0)];
        if (i4 == -1) {
            return null;
        }
        return m74506a0(viewM74510e0, (FlexLine) this.f81079o.get(i4));
    }

    /* JADX WARN: Code duplicated, block: B:17:0x003b  */
    /* JADX INFO: renamed from: a0 */
    private View m74506a0(View view, FlexLine flexLine) {
        boolean zMo74373D = mo74373D();
        int i3 = flexLine.f81014h;
        for (int i4 = 1; i4 < i3; i4++) {
            View childAt = getChildAt(i4);
            if (childAt != null && childAt.getVisibility() != 8) {
                if (!this.f81077m || zMo74373D) {
                    if (this.f81085u.mo39973g(view) > this.f81085u.mo39973g(childAt)) {
                        view = childAt;
                    }
                } else if (this.f81085u.mo39970d(view) < this.f81085u.mo39970d(childAt)) {
                    view = childAt;
                }
            }
        }
        return view;
    }

    /* JADX INFO: renamed from: b0 */
    private View m74507b0(int i3) {
        View viewM74510e0 = m74510e0(getChildCount() - 1, -1, i3);
        if (viewM74510e0 == null) {
            return null;
        }
        return m74508c0(viewM74510e0, (FlexLine) this.f81079o.get(this.f81080p.f81027c[getPosition(viewM74510e0)]));
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0047  */
    /* JADX INFO: renamed from: c0 */
    private View m74508c0(View view, FlexLine flexLine) {
        boolean zMo74373D = mo74373D();
        int childCount = (getChildCount() - flexLine.f81014h) - 1;
        for (int childCount2 = getChildCount() - 2; childCount2 > childCount; childCount2--) {
            View childAt = getChildAt(childCount2);
            if (childAt != null && childAt.getVisibility() != 8) {
                if (!this.f81077m || zMo74373D) {
                    if (this.f81085u.mo39970d(view) < this.f81085u.mo39970d(childAt)) {
                        view = childAt;
                    }
                } else if (this.f81085u.mo39973g(view) > this.f81085u.mo39973g(childAt)) {
                    view = childAt;
                }
            }
        }
        return view;
    }

    /* JADX INFO: renamed from: d0 */
    private View m74509d0(int i3, int i4, boolean z2) {
        int i5 = i4 > i3 ? 1 : -1;
        while (i3 != i4) {
            View childAt = getChildAt(i3);
            if (m74520r0(childAt, z2)) {
                return childAt;
            }
            i3 += i5;
        }
        return null;
    }

    /* JADX INFO: renamed from: e0 */
    private View m74510e0(int i3, int i4, int i5) {
        int position;
        m74503X();
        ensureLayoutState();
        int iMo39980n = this.f81085u.mo39980n();
        int iMo39975i = this.f81085u.mo39975i();
        int i6 = i4 > i3 ? 1 : -1;
        View view = null;
        View view2 = null;
        while (i3 != i4) {
            View childAt = getChildAt(i3);
            if (childAt != null && (position = getPosition(childAt)) >= 0 && position < i5) {
                if (((RecyclerView.LayoutParams) childAt.getLayoutParams()).m40040e()) {
                    if (view2 == null) {
                        view2 = childAt;
                    }
                } else {
                    if (this.f81085u.mo39973g(childAt) >= iMo39980n && this.f81085u.mo39970d(childAt) <= iMo39975i) {
                        return childAt;
                    }
                    if (view == null) {
                        view = childAt;
                    }
                }
            }
            i3 += i6;
        }
        return view != null ? view : view2;
    }

    private void ensureLayoutState() {
        if (this.f81083s == null) {
            this.f81083s = new LayoutState();
        }
    }

    /* JADX INFO: renamed from: f0 */
    private int m74511f0(int i3, RecyclerView.Recycler recycler, RecyclerView.State state, boolean z2) {
        int iM74518o0;
        int iMo39975i;
        if (mo74373D() || !this.f81077m) {
            int iMo39975i2 = this.f81085u.mo39975i() - i3;
            if (iMo39975i2 <= 0) {
                return 0;
            }
            iM74518o0 = -m74518o0(-iMo39975i2, recycler, state);
        } else {
            int iMo39980n = i3 - this.f81085u.mo39980n();
            if (iMo39980n <= 0) {
                return 0;
            }
            iM74518o0 = m74518o0(iMo39980n, recycler, state);
        }
        int i4 = i3 + iM74518o0;
        if (!z2 || (iMo39975i = this.f81085u.mo39975i() - i4) <= 0) {
            return iM74518o0;
        }
        this.f81085u.mo39985s(iMo39975i);
        return iMo39975i + iM74518o0;
    }

    /* JADX INFO: renamed from: g0 */
    private int m74512g0(int i3, RecyclerView.Recycler recycler, RecyclerView.State state, boolean z2) {
        int iM74518o0;
        int iMo39980n;
        if (mo74373D() || !this.f81077m) {
            int iMo39980n2 = i3 - this.f81085u.mo39980n();
            if (iMo39980n2 <= 0) {
                return 0;
            }
            iM74518o0 = -m74518o0(iMo39980n2, recycler, state);
        } else {
            int iMo39975i = this.f81085u.mo39975i() - i3;
            if (iMo39975i <= 0) {
                return 0;
            }
            iM74518o0 = m74518o0(-iMo39975i, recycler, state);
        }
        int i4 = i3 + iM74518o0;
        if (!z2 || (iMo39980n = i4 - this.f81085u.mo39980n()) <= 0) {
            return iM74518o0;
        }
        this.f81085u.mo39985s(-iMo39980n);
        return iM74518o0 - iMo39980n;
    }

    /* JADX INFO: renamed from: h0 */
    private int m74513h0(View view) {
        return getDecoratedBottom(view) + ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) view.getLayoutParams())).bottomMargin;
    }

    /* JADX INFO: renamed from: i0 */
    private View m74514i0() {
        return getChildAt(0);
    }

    /* JADX INFO: renamed from: j0 */
    private int m74515j0(View view) {
        return getDecoratedLeft(view) - ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) view.getLayoutParams())).leftMargin;
    }

    /* JADX INFO: renamed from: k0 */
    private int m74516k0(View view) {
        return getDecoratedRight(view) + ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) view.getLayoutParams())).rightMargin;
    }

    /* JADX INFO: renamed from: l0 */
    private int m74517l0(View view) {
        return getDecoratedTop(view) - ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) view.getLayoutParams())).topMargin;
    }

    /* JADX INFO: renamed from: o0 */
    private int m74518o0(int i3, RecyclerView.Recycler recycler, RecyclerView.State state) {
        if (getChildCount() == 0 || i3 == 0) {
            return 0;
        }
        m74503X();
        int i4 = 1;
        this.f81083s.f81117j = true;
        boolean z2 = !mo74373D() && this.f81077m;
        if (!z2 ? i3 <= 0 : i3 >= 0) {
            i4 = -1;
        }
        int iAbs = Math.abs(i3);
        m74487J0(i4, iAbs);
        int iM74504Y = this.f81083s.f81113f + m74504Y(recycler, state, this.f81083s);
        if (iM74504Y < 0) {
            return 0;
        }
        if (z2) {
            if (iAbs > iM74504Y) {
                i3 = (-i4) * iM74504Y;
            }
        } else if (iAbs > iM74504Y) {
            i3 = i4 * iM74504Y;
        }
        this.f81085u.mo39985s(-i3);
        this.f81083s.f81114g = i3;
        return i3;
    }

    /* JADX INFO: renamed from: p0 */
    private int m74519p0(int i3) {
        int iMin;
        if (getChildCount() == 0 || i3 == 0) {
            return 0;
        }
        m74503X();
        boolean zMo74373D = mo74373D();
        View view = this.f81069E;
        int width = zMo74373D ? view.getWidth() : view.getHeight();
        int width2 = zMo74373D ? getWidth() : getHeight();
        if (getLayoutDirection() == 1) {
            int iAbs = Math.abs(i3);
            if (i3 < 0) {
                iMin = Math.min((width2 + this.f81084t.f81094d) - width, iAbs);
            } else {
                if (this.f81084t.f81094d + i3 <= 0) {
                    return i3;
                }
                iMin = this.f81084t.f81094d;
            }
        } else {
            if (i3 > 0) {
                return Math.min((width2 - this.f81084t.f81094d) - width, i3);
            }
            if (this.f81084t.f81094d + i3 >= 0) {
                return i3;
            }
            iMin = this.f81084t.f81094d;
        }
        return -iMin;
    }

    /* JADX INFO: renamed from: r0 */
    private boolean m74520r0(View view, boolean z2) {
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int width = getWidth() - getPaddingRight();
        int height = getHeight() - getPaddingBottom();
        int iM74515j0 = m74515j0(view);
        int iM74517l0 = m74517l0(view);
        int iM74516k0 = m74516k0(view);
        int iM74513h0 = m74513h0(view);
        boolean z3 = paddingLeft <= iM74515j0 && width >= iM74516k0;
        boolean z4 = iM74515j0 >= width || iM74516k0 >= paddingLeft;
        boolean z5 = paddingTop <= iM74517l0 && height >= iM74513h0;
        boolean z6 = iM74517l0 >= height || iM74513h0 >= paddingTop;
        if (z2) {
            return z3 && z5;
        }
        return z4 && z6;
    }

    /* JADX INFO: renamed from: s0 */
    private int m74521s0(FlexLine flexLine, LayoutState layoutState) {
        return mo74373D() ? m74522t0(flexLine, layoutState) : m74523u0(flexLine, layoutState);
    }

    private boolean shouldMeasureChild(View view, int i3, int i4, RecyclerView.LayoutParams layoutParams) {
        return (!view.isLayoutRequested() && isMeasurementCacheEnabled() && m74485I(view.getWidth(), i3, ((ViewGroup.MarginLayoutParams) layoutParams).width) && m74485I(view.getHeight(), i4, ((ViewGroup.MarginLayoutParams) layoutParams).height)) ? false : true;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:43:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:45:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:47:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:50:0x0110  */
    /* JADX WARN: Code duplicated, block: B:53:0x0131  */
    /* JADX WARN: Code duplicated, block: B:54:0x0151  */
    /* JADX WARN: Code duplicated, block: B:61:0x0194 A[SYNTHETIC] */
    /* JADX INFO: renamed from: t0 */
    private int m74522t0(FlexLine flexLine, LayoutState layoutState) {
        float f3;
        float f4;
        float f5;
        float measuredWidth;
        float measuredWidth2;
        float fMax;
        int iM74397b;
        int i3;
        int i4;
        View viewMo74375h;
        int iM74451y;
        int iM74450x;
        LayoutParams layoutParams;
        float leftDecorationWidth;
        float rightDecorationWidth;
        int topDecorationHeight;
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int width = getWidth();
        int i5 = layoutState.f81112e;
        if (layoutState.f81116i == -1) {
            i5 -= flexLine.f81013g;
        }
        int i6 = i5;
        int i7 = layoutState.f81111d;
        int i8 = this.f81074j;
        int i9 = 1;
        if (i8 != 0) {
            if (i8 == 1) {
                int i10 = flexLine.f81011e;
                float f6 = (width - i10) + paddingRight;
                f5 = 0.0f;
                f4 = i10 - paddingLeft;
                f3 = f6;
            } else if (i8 == 2) {
                int i11 = flexLine.f81011e;
                f3 = paddingLeft + ((width - i11) / 2.0f);
                f4 = (width - paddingRight) - ((width - i11) / 2.0f);
            } else if (i8 == 3) {
                f3 = paddingLeft;
                int i12 = flexLine.f81014h;
                f5 = (width - flexLine.f81011e) / (i12 != 1 ? i12 - 1 : 1.0f);
                f4 = width - paddingRight;
            } else if (i8 == 4) {
                int i13 = flexLine.f81014h;
                f5 = i13 != 0 ? (width - flexLine.f81011e) / i13 : 0.0f;
                float f7 = f5 / 2.0f;
                f3 = paddingLeft + f7;
                f4 = (width - paddingRight) - f7;
            } else {
                if (i8 != 5) {
                    throw new IllegalStateException("Invalid justifyContent is set: " + this.f81074j);
                }
                int i14 = flexLine.f81014h;
                f5 = i14 != 0 ? (width - flexLine.f81011e) / (i14 + 1) : 0.0f;
                f3 = paddingLeft + f5;
                f4 = (width - paddingRight) - f5;
            }
            measuredWidth = f3 - this.f81084t.f81094d;
            measuredWidth2 = f4 - this.f81084t.f81094d;
            fMax = Math.max(f5, 0.0f);
            iM74397b = flexLine.m74397b();
            i3 = 0;
            i4 = i7;
            while (i4 < i7 + iM74397b) {
                viewMo74375h = mo74375h(i4);
                if (viewMo74375h != null) {
                    if (layoutState.f81116i == i9) {
                        calculateItemDecorationsForChild(viewMo74375h, f81064H);
                        addView(viewMo74375h);
                    } else {
                        calculateItemDecorationsForChild(viewMo74375h, f81064H);
                        addView(viewMo74375h, i3);
                        i3++;
                    }
                    int i15 = i3;
                    FlexboxHelper flexboxHelper = this.f81080p;
                    long j3 = flexboxHelper.f81028d[i4];
                    iM74451y = flexboxHelper.m74451y(j3);
                    iM74450x = this.f81080p.m74450x(j3);
                    layoutParams = (LayoutParams) viewMo74375h.getLayoutParams();
                    if (shouldMeasureChild(viewMo74375h, iM74451y, iM74450x, layoutParams)) {
                        viewMo74375h.measure(iM74451y, iM74450x);
                    }
                    leftDecorationWidth = measuredWidth + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + getLeftDecorationWidth(viewMo74375h);
                    rightDecorationWidth = measuredWidth2 - (((ViewGroup.MarginLayoutParams) layoutParams).rightMargin + getRightDecorationWidth(viewMo74375h));
                    topDecorationHeight = i6 + getTopDecorationHeight(viewMo74375h);
                    if (this.f81077m) {
                        this.f81080p.m74429Q(viewMo74375h, flexLine, Math.round(rightDecorationWidth) - viewMo74375h.getMeasuredWidth(), topDecorationHeight, Math.round(rightDecorationWidth), topDecorationHeight + viewMo74375h.getMeasuredHeight());
                    } else {
                        this.f81080p.m74429Q(viewMo74375h, flexLine, Math.round(leftDecorationWidth), topDecorationHeight, Math.round(leftDecorationWidth) + viewMo74375h.getMeasuredWidth(), topDecorationHeight + viewMo74375h.getMeasuredHeight());
                    }
                    i3 = i15;
                    measuredWidth = leftDecorationWidth + viewMo74375h.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin + getRightDecorationWidth(viewMo74375h) + fMax;
                    measuredWidth2 = rightDecorationWidth - (((viewMo74375h.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin) + getLeftDecorationWidth(viewMo74375h)) + fMax);
                }
                i4++;
                i9 = 1;
            }
            LayoutState.m74574n(layoutState, this.f81083s.f81116i);
            return flexLine.m74396a();
        }
        f3 = paddingLeft;
        f4 = width - paddingRight;
        f5 = 0.0f;
        measuredWidth = f3 - this.f81084t.f81094d;
        measuredWidth2 = f4 - this.f81084t.f81094d;
        fMax = Math.max(f5, 0.0f);
        iM74397b = flexLine.m74397b();
        i3 = 0;
        i4 = i7;
        while (i4 < i7 + iM74397b) {
            viewMo74375h = mo74375h(i4);
            if (viewMo74375h != null) {
                if (layoutState.f81116i == i9) {
                    calculateItemDecorationsForChild(viewMo74375h, f81064H);
                    addView(viewMo74375h);
                } else {
                    calculateItemDecorationsForChild(viewMo74375h, f81064H);
                    addView(viewMo74375h, i3);
                    i3++;
                }
                int i16 = i3;
                FlexboxHelper flexboxHelper2 = this.f81080p;
                long j4 = flexboxHelper2.f81028d[i4];
                iM74451y = flexboxHelper2.m74451y(j4);
                iM74450x = this.f81080p.m74450x(j4);
                layoutParams = (LayoutParams) viewMo74375h.getLayoutParams();
                if (shouldMeasureChild(viewMo74375h, iM74451y, iM74450x, layoutParams)) {
                    viewMo74375h.measure(iM74451y, iM74450x);
                }
                leftDecorationWidth = measuredWidth + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + getLeftDecorationWidth(viewMo74375h);
                rightDecorationWidth = measuredWidth2 - (((ViewGroup.MarginLayoutParams) layoutParams).rightMargin + getRightDecorationWidth(viewMo74375h));
                topDecorationHeight = i6 + getTopDecorationHeight(viewMo74375h);
                if (this.f81077m) {
                    this.f81080p.m74429Q(viewMo74375h, flexLine, Math.round(rightDecorationWidth) - viewMo74375h.getMeasuredWidth(), topDecorationHeight, Math.round(rightDecorationWidth), topDecorationHeight + viewMo74375h.getMeasuredHeight());
                } else {
                    this.f81080p.m74429Q(viewMo74375h, flexLine, Math.round(leftDecorationWidth), topDecorationHeight, Math.round(leftDecorationWidth) + viewMo74375h.getMeasuredWidth(), topDecorationHeight + viewMo74375h.getMeasuredHeight());
                }
                i3 = i16;
                measuredWidth = leftDecorationWidth + viewMo74375h.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin + getRightDecorationWidth(viewMo74375h) + fMax;
                measuredWidth2 = rightDecorationWidth - (((viewMo74375h.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin) + getLeftDecorationWidth(viewMo74375h)) + fMax);
            }
            i4++;
            i9 = 1;
        }
        LayoutState.m74574n(layoutState, this.f81083s.f81116i);
        return flexLine.m74396a();
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:42:0x00db  */
    /* JADX WARN: Code duplicated, block: B:43:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:45:0x0102  */
    /* JADX WARN: Code duplicated, block: B:48:0x0120  */
    /* JADX WARN: Code duplicated, block: B:50:0x012b  */
    /* JADX WARN: Code duplicated, block: B:53:0x0146  */
    /* JADX WARN: Code duplicated, block: B:55:0x014a  */
    /* JADX WARN: Code duplicated, block: B:56:0x0173  */
    /* JADX WARN: Code duplicated, block: B:57:0x0199  */
    /* JADX WARN: Code duplicated, block: B:59:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:60:0x01c1  */
    /* JADX INFO: renamed from: u0 */
    private int m74523u0(FlexLine flexLine, LayoutState layoutState) {
        float f3;
        float f4;
        float f5;
        float measuredHeight;
        float measuredHeight2;
        float fMax;
        int iM74397b;
        int i3;
        int i4;
        View viewMo74375h;
        float f6;
        int iM74451y;
        int iM74450x;
        LayoutParams layoutParams;
        float topDecorationHeight;
        float bottomDecorationHeight;
        int leftDecorationWidth;
        int rightDecorationWidth;
        boolean z2;
        View view;
        int i5;
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int height = getHeight();
        int i6 = layoutState.f81112e;
        int i7 = layoutState.f81112e;
        if (layoutState.f81116i == -1) {
            int i8 = flexLine.f81013g;
            i6 -= i8;
            i7 += i8;
        }
        int i9 = i6;
        int i10 = i7;
        int i11 = layoutState.f81111d;
        int i12 = this.f81074j;
        if (i12 != 0) {
            if (i12 == 1) {
                int i13 = flexLine.f81011e;
                float f7 = (height - i13) + paddingBottom;
                f5 = 0.0f;
                f4 = i13 - paddingTop;
                f3 = f7;
            } else if (i12 == 2) {
                int i14 = flexLine.f81011e;
                f3 = paddingTop + ((height - i14) / 2.0f);
                f4 = (height - paddingBottom) - ((height - i14) / 2.0f);
            } else if (i12 == 3) {
                f3 = paddingTop;
                int i15 = flexLine.f81014h;
                f5 = (height - flexLine.f81011e) / (i15 != 1 ? i15 - 1 : 1.0f);
                f4 = height - paddingBottom;
            } else if (i12 == 4) {
                int i16 = flexLine.f81014h;
                f5 = i16 != 0 ? (height - flexLine.f81011e) / i16 : 0.0f;
                float f8 = f5 / 2.0f;
                f3 = paddingTop + f8;
                f4 = (height - paddingBottom) - f8;
            } else {
                if (i12 != 5) {
                    throw new IllegalStateException("Invalid justifyContent is set: " + this.f81074j);
                }
                int i17 = flexLine.f81014h;
                f5 = i17 != 0 ? (height - flexLine.f81011e) / (i17 + 1) : 0.0f;
                f3 = paddingTop + f5;
                f4 = (height - paddingBottom) - f5;
            }
            measuredHeight = f3 - this.f81084t.f81094d;
            measuredHeight2 = f4 - this.f81084t.f81094d;
            fMax = Math.max(f5, 0.0f);
            iM74397b = flexLine.m74397b();
            i3 = 0;
            i4 = i11;
            while (i4 < i11 + iM74397b) {
                viewMo74375h = mo74375h(i4);
                if (viewMo74375h == null) {
                    i5 = i4;
                    f6 = fMax;
                } else {
                    FlexboxHelper flexboxHelper = this.f81080p;
                    f6 = fMax;
                    long j3 = flexboxHelper.f81028d[i4];
                    iM74451y = flexboxHelper.m74451y(j3);
                    iM74450x = this.f81080p.m74450x(j3);
                    layoutParams = (LayoutParams) viewMo74375h.getLayoutParams();
                    if (shouldMeasureChild(viewMo74375h, iM74451y, iM74450x, layoutParams)) {
                        viewMo74375h.measure(iM74451y, iM74450x);
                    }
                    topDecorationHeight = measuredHeight + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + getTopDecorationHeight(viewMo74375h);
                    bottomDecorationHeight = measuredHeight2 - (((ViewGroup.MarginLayoutParams) layoutParams).rightMargin + getBottomDecorationHeight(viewMo74375h));
                    if (layoutState.f81116i == 1) {
                        calculateItemDecorationsForChild(viewMo74375h, f81064H);
                        addView(viewMo74375h);
                    } else {
                        calculateItemDecorationsForChild(viewMo74375h, f81064H);
                        addView(viewMo74375h, i3);
                        i3++;
                    }
                    int i18 = i3;
                    leftDecorationWidth = i9 + getLeftDecorationWidth(viewMo74375h);
                    rightDecorationWidth = i10 - getRightDecorationWidth(viewMo74375h);
                    z2 = this.f81077m;
                    if (z2) {
                        view = viewMo74375h;
                        i5 = i4;
                        if (this.f81078n) {
                            this.f81080p.m74430R(view, flexLine, z2, leftDecorationWidth, Math.round(bottomDecorationHeight) - view.getMeasuredHeight(), leftDecorationWidth + view.getMeasuredWidth(), Math.round(bottomDecorationHeight));
                        } else {
                            this.f81080p.m74430R(view, flexLine, z2, leftDecorationWidth, Math.round(topDecorationHeight), leftDecorationWidth + view.getMeasuredWidth(), Math.round(topDecorationHeight) + view.getMeasuredHeight());
                        }
                    } else if (this.f81078n) {
                        view = viewMo74375h;
                        i5 = i4;
                        this.f81080p.m74430R(viewMo74375h, flexLine, z2, rightDecorationWidth - viewMo74375h.getMeasuredWidth(), Math.round(bottomDecorationHeight) - viewMo74375h.getMeasuredHeight(), rightDecorationWidth, Math.round(bottomDecorationHeight));
                    } else {
                        view = viewMo74375h;
                        i5 = i4;
                        this.f81080p.m74430R(view, flexLine, z2, rightDecorationWidth - view.getMeasuredWidth(), Math.round(topDecorationHeight), rightDecorationWidth, Math.round(topDecorationHeight) + view.getMeasuredHeight());
                    }
                    View view2 = view;
                    measuredHeight = topDecorationHeight + view.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + getBottomDecorationHeight(view2) + f6;
                    i3 = i18;
                    measuredHeight2 = bottomDecorationHeight - (((view2.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin) + getTopDecorationHeight(view2)) + f6);
                }
                i4 = i5 + 1;
                fMax = f6;
            }
            LayoutState.m74574n(layoutState, this.f81083s.f81116i);
            return flexLine.m74396a();
        }
        f3 = paddingTop;
        f4 = height - paddingBottom;
        f5 = 0.0f;
        measuredHeight = f3 - this.f81084t.f81094d;
        measuredHeight2 = f4 - this.f81084t.f81094d;
        fMax = Math.max(f5, 0.0f);
        iM74397b = flexLine.m74397b();
        i3 = 0;
        i4 = i11;
        while (i4 < i11 + iM74397b) {
            viewMo74375h = mo74375h(i4);
            if (viewMo74375h == null) {
                i5 = i4;
                f6 = fMax;
            } else {
                FlexboxHelper flexboxHelper2 = this.f81080p;
                f6 = fMax;
                long j4 = flexboxHelper2.f81028d[i4];
                iM74451y = flexboxHelper2.m74451y(j4);
                iM74450x = this.f81080p.m74450x(j4);
                layoutParams = (LayoutParams) viewMo74375h.getLayoutParams();
                if (shouldMeasureChild(viewMo74375h, iM74451y, iM74450x, layoutParams)) {
                    viewMo74375h.measure(iM74451y, iM74450x);
                }
                topDecorationHeight = measuredHeight + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + getTopDecorationHeight(viewMo74375h);
                bottomDecorationHeight = measuredHeight2 - (((ViewGroup.MarginLayoutParams) layoutParams).rightMargin + getBottomDecorationHeight(viewMo74375h));
                if (layoutState.f81116i == 1) {
                    calculateItemDecorationsForChild(viewMo74375h, f81064H);
                    addView(viewMo74375h);
                } else {
                    calculateItemDecorationsForChild(viewMo74375h, f81064H);
                    addView(viewMo74375h, i3);
                    i3++;
                }
                int i19 = i3;
                leftDecorationWidth = i9 + getLeftDecorationWidth(viewMo74375h);
                rightDecorationWidth = i10 - getRightDecorationWidth(viewMo74375h);
                z2 = this.f81077m;
                if (z2) {
                    view = viewMo74375h;
                    i5 = i4;
                    if (this.f81078n) {
                        this.f81080p.m74430R(view, flexLine, z2, leftDecorationWidth, Math.round(bottomDecorationHeight) - view.getMeasuredHeight(), leftDecorationWidth + view.getMeasuredWidth(), Math.round(bottomDecorationHeight));
                    } else {
                        this.f81080p.m74430R(view, flexLine, z2, leftDecorationWidth, Math.round(topDecorationHeight), leftDecorationWidth + view.getMeasuredWidth(), Math.round(topDecorationHeight) + view.getMeasuredHeight());
                    }
                } else if (this.f81078n) {
                    view = viewMo74375h;
                    i5 = i4;
                    this.f81080p.m74430R(viewMo74375h, flexLine, z2, rightDecorationWidth - viewMo74375h.getMeasuredWidth(), Math.round(bottomDecorationHeight) - viewMo74375h.getMeasuredHeight(), rightDecorationWidth, Math.round(bottomDecorationHeight));
                } else {
                    view = viewMo74375h;
                    i5 = i4;
                    this.f81080p.m74430R(view, flexLine, z2, rightDecorationWidth - view.getMeasuredWidth(), Math.round(topDecorationHeight), rightDecorationWidth, Math.round(topDecorationHeight) + view.getMeasuredHeight());
                }
                View view3 = view;
                measuredHeight = topDecorationHeight + view.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + getBottomDecorationHeight(view3) + f6;
                i3 = i19;
                measuredHeight2 = bottomDecorationHeight - (((view3.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin) + getTopDecorationHeight(view3)) + f6);
            }
            i4 = i5 + 1;
            fMax = f6;
        }
        LayoutState.m74574n(layoutState, this.f81083s.f81116i);
        return flexLine.m74396a();
    }

    /* JADX INFO: renamed from: v0 */
    private void m74524v0(RecyclerView.Recycler recycler, LayoutState layoutState) {
        if (layoutState.f81117j) {
            if (layoutState.f81116i == -1) {
                m74526x0(recycler, layoutState);
            } else {
                m74527y0(recycler, layoutState);
            }
        }
    }

    /* JADX INFO: renamed from: w0 */
    private void m74525w0(RecyclerView.Recycler recycler, int i3, int i4) {
        while (i4 >= i3) {
            removeAndRecycleViewAt(i4, recycler);
            i4--;
        }
    }

    /* JADX INFO: renamed from: x0 */
    private void m74526x0(RecyclerView.Recycler recycler, LayoutState layoutState) {
        int childCount;
        int i3;
        View childAt;
        int i4;
        if (layoutState.f81113f < 0 || (childCount = getChildCount()) == 0 || (childAt = getChildAt((i3 = childCount - 1))) == null || (i4 = this.f81080p.f81027c[getPosition(childAt)]) == -1) {
            return;
        }
        FlexLine flexLine = (FlexLine) this.f81079o.get(i4);
        for (int i5 = i3; i5 >= 0; i5--) {
            View childAt2 = getChildAt(i5);
            if (childAt2 != null) {
                if (!m74497R(childAt2, layoutState.f81113f)) {
                    break;
                }
                if (flexLine.f81021o != getPosition(childAt2)) {
                    continue;
                } else if (i4 <= 0) {
                    childCount = i5;
                    break;
                } else {
                    i4 += layoutState.f81116i;
                    flexLine = (FlexLine) this.f81079o.get(i4);
                    childCount = i5;
                }
            }
        }
        m74525w0(recycler, childCount, i3);
    }

    /* JADX INFO: renamed from: y0 */
    private void m74527y0(RecyclerView.Recycler recycler, LayoutState layoutState) {
        int childCount;
        View childAt;
        if (layoutState.f81113f < 0 || (childCount = getChildCount()) == 0 || (childAt = getChildAt(0)) == null) {
            return;
        }
        int i3 = this.f81080p.f81027c[getPosition(childAt)];
        int i4 = -1;
        if (i3 == -1) {
            return;
        }
        FlexLine flexLine = (FlexLine) this.f81079o.get(i3);
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt2 = getChildAt(i5);
            if (childAt2 != null) {
                if (!m74498S(childAt2, layoutState.f81113f)) {
                    break;
                }
                if (flexLine.f81022p != getPosition(childAt2)) {
                    continue;
                } else if (i3 >= this.f81079o.size() - 1) {
                    i4 = i5;
                    break;
                } else {
                    i3 += layoutState.f81116i;
                    flexLine = (FlexLine) this.f81079o.get(i3);
                    i4 = i5;
                }
            }
        }
        m74525w0(recycler, 0, i4);
    }

    /* JADX INFO: renamed from: z0 */
    private void m74528z0() {
        int heightMode = mo74373D() ? getHeightMode() : getWidthMode();
        this.f81083s.f81109b = heightMode == 0 || heightMode == Integer.MIN_VALUE;
    }

    @Override // com.google.android.flexbox.FlexContainer
    /* JADX INFO: renamed from: A */
    public void mo74372A(int i3, View view) {
        this.f81067C.put(i3, view);
    }

    /* JADX INFO: renamed from: B0 */
    public void m74529B0(int i3) {
        int i4 = this.f81075k;
        if (i4 != i3) {
            if (i4 == 4 || i3 == 4) {
                removeAllViews();
                m74499T();
            }
            this.f81075k = i3;
            requestLayout();
        }
    }

    /* JADX INFO: renamed from: C0 */
    public void m74530C0(int i3) {
        if (this.f81072h != i3) {
            removeAllViews();
            this.f81072h = i3;
            this.f81085u = null;
            this.f81086v = null;
            m74499T();
            requestLayout();
        }
    }

    @Override // com.google.android.flexbox.FlexContainer
    /* JADX INFO: renamed from: D */
    public boolean mo74373D() {
        int i3 = this.f81072h;
        return i3 == 0 || i3 == 1;
    }

    /* JADX INFO: renamed from: D0 */
    public void m74531D0(int i3) {
        if (i3 == 2) {
            throw new UnsupportedOperationException("wrap_reverse is not supported in FlexboxLayoutManager");
        }
        int i4 = this.f81073i;
        if (i4 != i3) {
            if (i4 == 0 || i3 == 0) {
                removeAllViews();
                m74499T();
            }
            this.f81073i = i3;
            this.f81085u = null;
            this.f81086v = null;
            requestLayout();
        }
    }

    @Override // com.google.android.flexbox.FlexContainer
    /* JADX INFO: renamed from: c */
    public void mo74374c(View view, int i3, int i4, FlexLine flexLine) {
        calculateItemDecorationsForChild(view, f81064H);
        if (mo74373D()) {
            int leftDecorationWidth = getLeftDecorationWidth(view) + getRightDecorationWidth(view);
            flexLine.f81011e += leftDecorationWidth;
            flexLine.f81012f += leftDecorationWidth;
        } else {
            int topDecorationHeight = getTopDecorationHeight(view) + getBottomDecorationHeight(view);
            flexLine.f81011e += topDecorationHeight;
            flexLine.f81012f += topDecorationHeight;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean canScrollHorizontally() {
        if (this.f81073i == 0) {
            return mo74373D();
        }
        if (mo74373D()) {
            int width = getWidth();
            View view = this.f81069E;
            if (width <= (view != null ? view.getWidth() : 0)) {
                return false;
            }
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean canScrollVertically() {
        if (this.f81073i == 0) {
            return !mo74373D();
        }
        if (mo74373D()) {
            return true;
        }
        int height = getHeight();
        View view = this.f81069E;
        return height > (view != null ? view.getHeight() : 0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean checkLayoutParams(RecyclerView.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeHorizontalScrollExtent(RecyclerView.State state) {
        return m74500U(state);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeHorizontalScrollOffset(RecyclerView.State state) {
        return m74501V(state);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeHorizontalScrollRange(RecyclerView.State state) {
        return m74502W(state);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.SmoothScroller.ScrollVectorProvider
    public PointF computeScrollVectorForPosition(int i3) {
        View childAt;
        if (getChildCount() == 0 || (childAt = getChildAt(0)) == null) {
            return null;
        }
        int i4 = i3 < getPosition(childAt) ? -1 : 1;
        return mo74373D() ? new PointF(0.0f, i4) : new PointF(i4, 0.0f);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeVerticalScrollExtent(RecyclerView.State state) {
        return m74500U(state);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeVerticalScrollOffset(RecyclerView.State state) {
        return m74501V(state);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeVerticalScrollRange(RecyclerView.State state) {
        return m74502W(state);
    }

    public int findFirstVisibleItemPosition() {
        View viewM74509d0 = m74509d0(0, getChildCount(), false);
        if (viewM74509d0 == null) {
            return -1;
        }
        return getPosition(viewM74509d0);
    }

    public int findLastVisibleItemPosition() {
        View viewM74509d0 = m74509d0(getChildCount() - 1, -1, false);
        if (viewM74509d0 == null) {
            return -1;
        }
        return getPosition(viewM74509d0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public RecyclerView.LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-2, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public RecyclerView.LayoutParams generateLayoutParams(Context context, AttributeSet attributeSet) {
        return new LayoutParams(context, attributeSet);
    }

    @Override // com.google.android.flexbox.FlexContainer
    public int getAlignContent() {
        return 5;
    }

    @Override // com.google.android.flexbox.FlexContainer
    public int getAlignItems() {
        return this.f81075k;
    }

    @Override // com.google.android.flexbox.FlexContainer
    public int getFlexDirection() {
        return this.f81072h;
    }

    @Override // com.google.android.flexbox.FlexContainer
    public int getFlexItemCount() {
        return this.f81082r.m40113b();
    }

    @Override // com.google.android.flexbox.FlexContainer
    public List getFlexLinesInternal() {
        return this.f81079o;
    }

    @Override // com.google.android.flexbox.FlexContainer
    public int getFlexWrap() {
        return this.f81073i;
    }

    @Override // com.google.android.flexbox.FlexContainer
    public int getLargestMainSize() {
        if (this.f81079o.size() == 0) {
            return 0;
        }
        int size = this.f81079o.size();
        int iMax = Integer.MIN_VALUE;
        for (int i3 = 0; i3 < size; i3++) {
            iMax = Math.max(iMax, ((FlexLine) this.f81079o.get(i3)).f81011e);
        }
        return iMax;
    }

    @Override // com.google.android.flexbox.FlexContainer
    public int getMaxLine() {
        return this.f81076l;
    }

    @Override // com.google.android.flexbox.FlexContainer
    public int getSumOfCrossSize() {
        int size = this.f81079o.size();
        int i3 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            i3 += ((FlexLine) this.f81079o.get(i4)).f81013g;
        }
        return i3;
    }

    @Override // com.google.android.flexbox.FlexContainer
    /* JADX INFO: renamed from: h */
    public View mo74375h(int i3) {
        View view = (View) this.f81067C.get(i3);
        return view != null ? view : this.f81081q.m40092o(i3);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean isAutoMeasureEnabled() {
        return true;
    }

    @Override // com.google.android.flexbox.FlexContainer
    /* JADX INFO: renamed from: j */
    public int mo74376j(int i3, int i4, int i5) {
        return RecyclerView.LayoutManager.getChildMeasureSpec(getHeight(), getHeightMode(), i4, i5, canScrollVertically());
    }

    @Override // com.google.android.flexbox.FlexContainer
    /* JADX INFO: renamed from: k */
    public int mo74377k(View view) {
        int leftDecorationWidth;
        int rightDecorationWidth;
        if (mo74373D()) {
            leftDecorationWidth = getTopDecorationHeight(view);
            rightDecorationWidth = getBottomDecorationHeight(view);
        } else {
            leftDecorationWidth = getLeftDecorationWidth(view);
            rightDecorationWidth = getRightDecorationWidth(view);
        }
        return leftDecorationWidth + rightDecorationWidth;
    }

    @Override // com.google.android.flexbox.FlexContainer
    /* JADX INFO: renamed from: m */
    public View mo74378m(int i3) {
        return mo74375h(i3);
    }

    /* JADX INFO: renamed from: m0 */
    public List m74532m0() {
        ArrayList arrayList = new ArrayList(this.f81079o.size());
        int size = this.f81079o.size();
        for (int i3 = 0; i3 < size; i3++) {
            FlexLine flexLine = (FlexLine) this.f81079o.get(i3);
            if (flexLine.m74397b() != 0) {
                arrayList.add(flexLine);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: n0 */
    int m74533n0(int i3) {
        return this.f81080p.f81027c[i3];
    }

    @Override // com.google.android.flexbox.FlexContainer
    /* JADX INFO: renamed from: o */
    public int mo74379o(View view, int i3, int i4) {
        int topDecorationHeight;
        int bottomDecorationHeight;
        if (mo74373D()) {
            topDecorationHeight = getLeftDecorationWidth(view);
            bottomDecorationHeight = getRightDecorationWidth(view);
        } else {
            topDecorationHeight = getTopDecorationHeight(view);
            bottomDecorationHeight = getBottomDecorationHeight(view);
        }
        return topDecorationHeight + bottomDecorationHeight;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onAdapterChanged(RecyclerView.Adapter adapter, RecyclerView.Adapter adapter2) {
        removeAllViews();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onAttachedToWindow(RecyclerView recyclerView) {
        super.onAttachedToWindow(recyclerView);
        this.f81069E = (View) recyclerView.getParent();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onDetachedFromWindow(RecyclerView recyclerView, RecyclerView.Recycler recycler) {
        super.onDetachedFromWindow(recyclerView, recycler);
        if (this.f81066B) {
            removeAndRecycleAllViews(recycler);
            recycler.m40080c();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onItemsAdded(RecyclerView recyclerView, int i3, int i4) {
        super.onItemsAdded(recyclerView, i3, i4);
        m74484H0(i3);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onItemsMoved(RecyclerView recyclerView, int i3, int i4, int i5) {
        super.onItemsMoved(recyclerView, i3, i4, i5);
        m74484H0(Math.min(i3, i4));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onItemsRemoved(RecyclerView recyclerView, int i3, int i4) {
        super.onItemsRemoved(recyclerView, i3, i4);
        m74484H0(i3);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onItemsUpdated(RecyclerView recyclerView, int i3, int i4) {
        super.onItemsUpdated(recyclerView, i3, i4);
        m74484H0(i3);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onItemsUpdated(RecyclerView recyclerView, int i3, int i4, Object obj) {
        super.onItemsUpdated(recyclerView, i3, i4, obj);
        m74484H0(i3);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) {
        int i3;
        int i4;
        this.f81081q = recycler;
        this.f81082r = state;
        int iM40113b = state.m40113b();
        if (iM40113b == 0 && state.m40116e()) {
            return;
        }
        m74480A0();
        m74503X();
        ensureLayoutState();
        this.f81080p.m74448t(iM40113b);
        this.f81080p.m74449u(iM40113b);
        this.f81080p.m74447s(iM40113b);
        this.f81083s.f81117j = false;
        SavedState savedState = this.f81087w;
        if (savedState != null && savedState.m74593g(iM40113b)) {
            this.f81088x = this.f81087w.f81118b;
        }
        if (!this.f81084t.f81096f || this.f81088x != -1 || this.f81087w != null) {
            this.f81084t.m74554t();
            m74483G0(state, this.f81084t);
            this.f81084t.f81096f = true;
        }
        detachAndScrapAttachedViews(recycler);
        if (this.f81084t.f81095e) {
            m74491L0(this.f81084t, false, true);
        } else {
            m74489K0(this.f81084t, false, true);
        }
        m74486I0(iM40113b);
        m74504Y(recycler, state, this.f81083s);
        if (this.f81084t.f81095e) {
            i4 = this.f81083s.f81112e;
            m74489K0(this.f81084t, true, false);
            m74504Y(recycler, state, this.f81083s);
            i3 = this.f81083s.f81112e;
        } else {
            i3 = this.f81083s.f81112e;
            m74491L0(this.f81084t, true, false);
            m74504Y(recycler, state, this.f81083s);
            i4 = this.f81083s.f81112e;
        }
        if (getChildCount() > 0) {
            if (this.f81084t.f81095e) {
                m74512g0(i4 + m74511f0(i3, recycler, state, true), recycler, state, false);
            } else {
                m74511f0(i3 + m74512g0(i4, recycler, state, true), recycler, state, false);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onLayoutCompleted(RecyclerView.State state) {
        super.onLayoutCompleted(state);
        this.f81087w = null;
        this.f81088x = -1;
        this.f81089y = Integer.MIN_VALUE;
        this.f81070F = -1;
        this.f81084t.m74554t();
        this.f81067C.clear();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof SavedState) {
            this.f81087w = (SavedState) parcelable;
            requestLayout();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public Parcelable onSaveInstanceState() {
        if (this.f81087w != null) {
            return new SavedState(this.f81087w);
        }
        SavedState savedState = new SavedState();
        if (getChildCount() > 0) {
            View viewM74514i0 = m74514i0();
            savedState.f81118b = getPosition(viewM74514i0);
            savedState.f81119c = this.f81085u.mo39973g(viewM74514i0) - this.f81085u.mo39980n();
        } else {
            savedState.m74594h();
        }
        return savedState;
    }

    /* JADX INFO: renamed from: q0 */
    boolean m74534q0() {
        return this.f81077m;
    }

    @Override // com.google.android.flexbox.FlexContainer
    /* JADX INFO: renamed from: r */
    public int mo74380r(int i3, int i4, int i5) {
        return RecyclerView.LayoutManager.getChildMeasureSpec(getWidth(), getWidthMode(), i4, i5, canScrollHorizontally());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int scrollHorizontallyBy(int i3, RecyclerView.Recycler recycler, RecyclerView.State state) {
        if (!mo74373D() || this.f81073i == 0) {
            int iM74518o0 = m74518o0(i3, recycler, state);
            this.f81067C.clear();
            return iM74518o0;
        }
        int iM74519p0 = m74519p0(i3);
        AnchorInfo.m74546l(this.f81084t, iM74519p0);
        this.f81086v.mo39985s(-iM74519p0);
        return iM74519p0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void scrollToPosition(int i3) {
        this.f81088x = i3;
        this.f81089y = Integer.MIN_VALUE;
        SavedState savedState = this.f81087w;
        if (savedState != null) {
            savedState.m74594h();
        }
        requestLayout();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int scrollVerticallyBy(int i3, RecyclerView.Recycler recycler, RecyclerView.State state) {
        if (mo74373D() || (this.f81073i == 0 && !mo74373D())) {
            int iM74518o0 = m74518o0(i3, recycler, state);
            this.f81067C.clear();
            return iM74518o0;
        }
        int iM74519p0 = m74519p0(i3);
        AnchorInfo.m74546l(this.f81084t, iM74519p0);
        this.f81086v.mo39985s(-iM74519p0);
        return iM74519p0;
    }

    @Override // com.google.android.flexbox.FlexContainer
    public void setFlexLines(List list) {
        this.f81079o = list;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.State state, int i3) {
        LinearSmoothScroller linearSmoothScroller = new LinearSmoothScroller(recyclerView.getContext());
        linearSmoothScroller.setTargetPosition(i3);
        startSmoothScroll(linearSmoothScroller);
    }

    @Override // com.google.android.flexbox.FlexContainer
    /* JADX INFO: renamed from: z */
    public void mo74381z(FlexLine flexLine) {
    }
}
