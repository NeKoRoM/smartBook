package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.annotation.RestrictTo;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class StaggeredGridLayoutManager extends RecyclerView.LayoutManager implements RecyclerView.SmoothScroller.ScrollVectorProvider {

    /* JADX INFO: renamed from: D */
    private int[] f46875D;

    /* JADX INFO: renamed from: i */
    Span[] f46878i;

    /* JADX INFO: renamed from: j */
    OrientationHelper f46879j;

    /* JADX INFO: renamed from: k */
    OrientationHelper f46880k;

    /* JADX INFO: renamed from: l */
    private int f46881l;

    /* JADX INFO: renamed from: m */
    private int f46882m;

    /* JADX INFO: renamed from: n */
    private final LayoutState f46883n;

    /* JADX INFO: renamed from: q */
    private BitSet f46886q;

    /* JADX INFO: renamed from: v */
    private boolean f46891v;

    /* JADX INFO: renamed from: w */
    private boolean f46892w;

    /* JADX INFO: renamed from: x */
    private SavedState f46893x;

    /* JADX INFO: renamed from: y */
    private int f46894y;

    /* JADX INFO: renamed from: h */
    private int f46877h = -1;

    /* JADX INFO: renamed from: o */
    boolean f46884o = false;

    /* JADX INFO: renamed from: p */
    boolean f46885p = false;

    /* JADX INFO: renamed from: r */
    int f46887r = -1;

    /* JADX INFO: renamed from: s */
    int f46888s = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: t */
    LazySpanLookup f46889t = new LazySpanLookup();

    /* JADX INFO: renamed from: u */
    private int f46890u = 2;

    /* JADX INFO: renamed from: z */
    private final Rect f46895z = new Rect();

    /* JADX INFO: renamed from: A */
    private final AnchorInfo f46872A = new AnchorInfo();

    /* JADX INFO: renamed from: B */
    private boolean f46873B = false;

    /* JADX INFO: renamed from: C */
    private boolean f46874C = true;

    /* JADX INFO: renamed from: E */
    private final Runnable f46876E = new Runnable() { // from class: androidx.recyclerview.widget.StaggeredGridLayoutManager.1
        @Override // java.lang.Runnable
        public void run() {
            StaggeredGridLayoutManager.this.m40200Q();
        }
    };

    class AnchorInfo {

        /* JADX INFO: renamed from: a */
        int f46897a;

        /* JADX INFO: renamed from: b */
        int f46898b;

        /* JADX INFO: renamed from: c */
        boolean f46899c;

        /* JADX INFO: renamed from: d */
        boolean f46900d;

        /* JADX INFO: renamed from: e */
        boolean f46901e;

        /* JADX INFO: renamed from: f */
        int[] f46902f;

        AnchorInfo() {
            m40215c();
        }

        /* JADX INFO: renamed from: a */
        void m40213a() {
            this.f46898b = this.f46899c ? StaggeredGridLayoutManager.this.f46879j.mo39975i() : StaggeredGridLayoutManager.this.f46879j.mo39980n();
        }

        /* JADX INFO: renamed from: b */
        void m40214b(int i3) {
            if (this.f46899c) {
                this.f46898b = StaggeredGridLayoutManager.this.f46879j.mo39975i() - i3;
            } else {
                this.f46898b = StaggeredGridLayoutManager.this.f46879j.mo39980n() + i3;
            }
        }

        /* JADX INFO: renamed from: c */
        void m40215c() {
            this.f46897a = -1;
            this.f46898b = Integer.MIN_VALUE;
            this.f46899c = false;
            this.f46900d = false;
            this.f46901e = false;
            int[] iArr = this.f46902f;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
        }

        /* JADX INFO: renamed from: d */
        void m40216d(Span[] spanArr) {
            int length = spanArr.length;
            int[] iArr = this.f46902f;
            if (iArr == null || iArr.length < length) {
                this.f46902f = new int[StaggeredGridLayoutManager.this.f46878i.length];
            }
            for (int i3 = 0; i3 < length; i3++) {
                this.f46902f[i3] = spanArr[i3].m40259t(Integer.MIN_VALUE);
            }
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    public static class LayoutParams extends RecyclerView.LayoutParams {

        /* JADX INFO: renamed from: g */
        Span f46904g;

        /* JADX INFO: renamed from: h */
        boolean f46905h;

        public LayoutParams(int i3, int i4) {
            super(i3, i4);
        }

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }

        public LayoutParams(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
        }

        /* JADX INFO: renamed from: g */
        public boolean m40217g() {
            return this.f46905h;
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    static class LazySpanLookup {

        /* JADX INFO: renamed from: a */
        int[] f46906a;

        /* JADX INFO: renamed from: b */
        List f46907b;

        /* JADX INFO: loaded from: classes12.dex */
        @SuppressLint({"BanParcelableUsage"})
        static class FullSpanItem implements Parcelable {
            public static final Parcelable.Creator<FullSpanItem> CREATOR = new Parcelable.Creator<FullSpanItem>() { // from class: androidx.recyclerview.widget.StaggeredGridLayoutManager.LazySpanLookup.FullSpanItem.1
                @Override // android.os.Parcelable.Creator
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public FullSpanItem createFromParcel(Parcel parcel) {
                    return new FullSpanItem(parcel);
                }

                @Override // android.os.Parcelable.Creator
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public FullSpanItem[] newArray(int i3) {
                    return new FullSpanItem[i3];
                }
            };

            /* JADX INFO: renamed from: b */
            int f46908b;

            /* JADX INFO: renamed from: c */
            int f46909c;

            /* JADX INFO: renamed from: d */
            int[] f46910d;

            /* JADX INFO: renamed from: f */
            boolean f46911f;

            FullSpanItem() {
            }

            FullSpanItem(Parcel parcel) {
                this.f46908b = parcel.readInt();
                this.f46909c = parcel.readInt();
                this.f46911f = parcel.readInt() == 1;
                int i3 = parcel.readInt();
                if (i3 > 0) {
                    int[] iArr = new int[i3];
                    this.f46910d = iArr;
                    parcel.readIntArray(iArr);
                }
            }

            /* JADX INFO: renamed from: a */
            int m40233a(int i3) {
                int[] iArr = this.f46910d;
                if (iArr == null) {
                    return 0;
                }
                return iArr[i3];
            }

            @Override // android.os.Parcelable
            public int describeContents() {
                return 0;
            }

            public String toString() {
                return "FullSpanItem{mPosition=" + this.f46908b + ", mGapDir=" + this.f46909c + ", mHasUnwantedGapAfter=" + this.f46911f + ", mGapPerSpan=" + Arrays.toString(this.f46910d) + '}';
            }

            @Override // android.os.Parcelable
            public void writeToParcel(Parcel parcel, int i3) {
                parcel.writeInt(this.f46908b);
                parcel.writeInt(this.f46909c);
                parcel.writeInt(this.f46911f ? 1 : 0);
                int[] iArr = this.f46910d;
                if (iArr == null || iArr.length <= 0) {
                    parcel.writeInt(0);
                } else {
                    parcel.writeInt(iArr.length);
                    parcel.writeIntArray(this.f46910d);
                }
            }
        }

        LazySpanLookup() {
        }

        /* JADX INFO: renamed from: i */
        private int m40218i(int i3) {
            if (this.f46907b == null) {
                return -1;
            }
            FullSpanItem fullSpanItemM40226f = m40226f(i3);
            if (fullSpanItemM40226f != null) {
                this.f46907b.remove(fullSpanItemM40226f);
            }
            int size = this.f46907b.size();
            int i4 = 0;
            while (true) {
                if (i4 >= size) {
                    i4 = -1;
                    break;
                }
                if (((FullSpanItem) this.f46907b.get(i4)).f46908b >= i3) {
                    break;
                }
                i4++;
            }
            if (i4 == -1) {
                return -1;
            }
            FullSpanItem fullSpanItem = (FullSpanItem) this.f46907b.get(i4);
            this.f46907b.remove(i4);
            return fullSpanItem.f46908b;
        }

        /* JADX INFO: renamed from: l */
        private void m40219l(int i3, int i4) {
            List list = this.f46907b;
            if (list == null) {
                return;
            }
            for (int size = list.size() - 1; size >= 0; size--) {
                FullSpanItem fullSpanItem = (FullSpanItem) this.f46907b.get(size);
                int i5 = fullSpanItem.f46908b;
                if (i5 >= i3) {
                    fullSpanItem.f46908b = i5 + i4;
                }
            }
        }

        /* JADX INFO: renamed from: m */
        private void m40220m(int i3, int i4) {
            List list = this.f46907b;
            if (list == null) {
                return;
            }
            int i5 = i3 + i4;
            for (int size = list.size() - 1; size >= 0; size--) {
                FullSpanItem fullSpanItem = (FullSpanItem) this.f46907b.get(size);
                int i6 = fullSpanItem.f46908b;
                if (i6 >= i3) {
                    if (i6 < i5) {
                        this.f46907b.remove(size);
                    } else {
                        fullSpanItem.f46908b = i6 - i4;
                    }
                }
            }
        }

        /* JADX INFO: renamed from: a */
        public void m40221a(FullSpanItem fullSpanItem) {
            if (this.f46907b == null) {
                this.f46907b = new ArrayList();
            }
            int size = this.f46907b.size();
            for (int i3 = 0; i3 < size; i3++) {
                FullSpanItem fullSpanItem2 = (FullSpanItem) this.f46907b.get(i3);
                if (fullSpanItem2.f46908b == fullSpanItem.f46908b) {
                    this.f46907b.remove(i3);
                }
                if (fullSpanItem2.f46908b >= fullSpanItem.f46908b) {
                    this.f46907b.add(i3, fullSpanItem);
                    return;
                }
            }
            this.f46907b.add(fullSpanItem);
        }

        /* JADX INFO: renamed from: b */
        void m40222b() {
            int[] iArr = this.f46906a;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            this.f46907b = null;
        }

        /* JADX INFO: renamed from: c */
        void m40223c(int i3) {
            int[] iArr = this.f46906a;
            if (iArr == null) {
                int[] iArr2 = new int[Math.max(i3, 10) + 1];
                this.f46906a = iArr2;
                Arrays.fill(iArr2, -1);
            } else if (i3 >= iArr.length) {
                int[] iArr3 = new int[m40232o(i3)];
                this.f46906a = iArr3;
                System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
                int[] iArr4 = this.f46906a;
                Arrays.fill(iArr4, iArr.length, iArr4.length, -1);
            }
        }

        /* JADX INFO: renamed from: d */
        int m40224d(int i3) {
            List list = this.f46907b;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    if (((FullSpanItem) this.f46907b.get(size)).f46908b >= i3) {
                        this.f46907b.remove(size);
                    }
                }
            }
            return m40228h(i3);
        }

        /* JADX INFO: renamed from: e */
        public FullSpanItem m40225e(int i3, int i4, int i5, boolean z2) {
            List list = this.f46907b;
            if (list == null) {
                return null;
            }
            int size = list.size();
            for (int i6 = 0; i6 < size; i6++) {
                FullSpanItem fullSpanItem = (FullSpanItem) this.f46907b.get(i6);
                int i7 = fullSpanItem.f46908b;
                if (i7 >= i4) {
                    return null;
                }
                if (i7 >= i3 && (i5 == 0 || fullSpanItem.f46909c == i5 || (z2 && fullSpanItem.f46911f))) {
                    return fullSpanItem;
                }
            }
            return null;
        }

        /* JADX INFO: renamed from: f */
        public FullSpanItem m40226f(int i3) {
            List list = this.f46907b;
            if (list == null) {
                return null;
            }
            for (int size = list.size() - 1; size >= 0; size--) {
                FullSpanItem fullSpanItem = (FullSpanItem) this.f46907b.get(size);
                if (fullSpanItem.f46908b == i3) {
                    return fullSpanItem;
                }
            }
            return null;
        }

        /* JADX INFO: renamed from: g */
        int m40227g(int i3) {
            int[] iArr = this.f46906a;
            if (iArr == null || i3 >= iArr.length) {
                return -1;
            }
            return iArr[i3];
        }

        /* JADX INFO: renamed from: h */
        int m40228h(int i3) {
            int[] iArr = this.f46906a;
            if (iArr == null || i3 >= iArr.length) {
                return -1;
            }
            int iM40218i = m40218i(i3);
            if (iM40218i == -1) {
                int[] iArr2 = this.f46906a;
                Arrays.fill(iArr2, i3, iArr2.length, -1);
                return this.f46906a.length;
            }
            int iMin = Math.min(iM40218i + 1, this.f46906a.length);
            Arrays.fill(this.f46906a, i3, iMin, -1);
            return iMin;
        }

        /* JADX INFO: renamed from: j */
        void m40229j(int i3, int i4) {
            int[] iArr = this.f46906a;
            if (iArr == null || i3 >= iArr.length) {
                return;
            }
            int i5 = i3 + i4;
            m40223c(i5);
            int[] iArr2 = this.f46906a;
            System.arraycopy(iArr2, i3, iArr2, i5, (iArr2.length - i3) - i4);
            Arrays.fill(this.f46906a, i3, i5, -1);
            m40219l(i3, i4);
        }

        /* JADX INFO: renamed from: k */
        void m40230k(int i3, int i4) {
            int[] iArr = this.f46906a;
            if (iArr == null || i3 >= iArr.length) {
                return;
            }
            int i5 = i3 + i4;
            m40223c(i5);
            int[] iArr2 = this.f46906a;
            System.arraycopy(iArr2, i5, iArr2, i3, (iArr2.length - i3) - i4);
            int[] iArr3 = this.f46906a;
            Arrays.fill(iArr3, iArr3.length - i4, iArr3.length, -1);
            m40220m(i3, i4);
        }

        /* JADX INFO: renamed from: n */
        void m40231n(int i3, Span span) {
            m40223c(i3);
            this.f46906a[i3] = span.f46926e;
        }

        /* JADX INFO: renamed from: o */
        int m40232o(int i3) {
            int length = this.f46906a.length;
            while (length <= i3) {
                length *= 2;
            }
            return length;
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    @SuppressLint({"BanParcelableUsage"})
    @RestrictTo
    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.Creator<SavedState>() { // from class: androidx.recyclerview.widget.StaggeredGridLayoutManager.SavedState.1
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
        int f46912b;

        /* JADX INFO: renamed from: c */
        int f46913c;

        /* JADX INFO: renamed from: d */
        int f46914d;

        /* JADX INFO: renamed from: f */
        int[] f46915f;

        /* JADX INFO: renamed from: g */
        int f46916g;

        /* JADX INFO: renamed from: h */
        int[] f46917h;

        /* JADX INFO: renamed from: i */
        List f46918i;

        /* JADX INFO: renamed from: j */
        boolean f46919j;

        /* JADX INFO: renamed from: k */
        boolean f46920k;

        /* JADX INFO: renamed from: l */
        boolean f46921l;

        public SavedState() {
        }

        SavedState(Parcel parcel) {
            this.f46912b = parcel.readInt();
            this.f46913c = parcel.readInt();
            int i3 = parcel.readInt();
            this.f46914d = i3;
            if (i3 > 0) {
                int[] iArr = new int[i3];
                this.f46915f = iArr;
                parcel.readIntArray(iArr);
            }
            int i4 = parcel.readInt();
            this.f46916g = i4;
            if (i4 > 0) {
                int[] iArr2 = new int[i4];
                this.f46917h = iArr2;
                parcel.readIntArray(iArr2);
            }
            this.f46919j = parcel.readInt() == 1;
            this.f46920k = parcel.readInt() == 1;
            this.f46921l = parcel.readInt() == 1;
            this.f46918i = parcel.readArrayList(LazySpanLookup.FullSpanItem.class.getClassLoader());
        }

        public SavedState(SavedState savedState) {
            this.f46914d = savedState.f46914d;
            this.f46912b = savedState.f46912b;
            this.f46913c = savedState.f46913c;
            this.f46915f = savedState.f46915f;
            this.f46916g = savedState.f46916g;
            this.f46917h = savedState.f46917h;
            this.f46919j = savedState.f46919j;
            this.f46920k = savedState.f46920k;
            this.f46921l = savedState.f46921l;
            this.f46918i = savedState.f46918i;
        }

        /* JADX INFO: renamed from: c */
        void m40236c() {
            this.f46915f = null;
            this.f46914d = 0;
            this.f46912b = -1;
            this.f46913c = -1;
        }

        /* JADX INFO: renamed from: d */
        void m40237d() {
            this.f46915f = null;
            this.f46914d = 0;
            this.f46916g = 0;
            this.f46917h = null;
            this.f46918i = null;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i3) {
            parcel.writeInt(this.f46912b);
            parcel.writeInt(this.f46913c);
            parcel.writeInt(this.f46914d);
            if (this.f46914d > 0) {
                parcel.writeIntArray(this.f46915f);
            }
            parcel.writeInt(this.f46916g);
            if (this.f46916g > 0) {
                parcel.writeIntArray(this.f46917h);
            }
            parcel.writeInt(this.f46919j ? 1 : 0);
            parcel.writeInt(this.f46920k ? 1 : 0);
            parcel.writeInt(this.f46921l ? 1 : 0);
            parcel.writeList(this.f46918i);
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    class Span {

        /* JADX INFO: renamed from: a */
        ArrayList f46922a = new ArrayList();

        /* JADX INFO: renamed from: b */
        int f46923b = Integer.MIN_VALUE;

        /* JADX INFO: renamed from: c */
        int f46924c = Integer.MIN_VALUE;

        /* JADX INFO: renamed from: d */
        int f46925d = 0;

        /* JADX INFO: renamed from: e */
        final int f46926e;

        Span(int i3) {
            this.f46926e = i3;
        }

        /* JADX INFO: renamed from: a */
        void m40240a(View view) {
            LayoutParams layoutParamsM40257r = m40257r(view);
            layoutParamsM40257r.f46904g = this;
            this.f46922a.add(view);
            this.f46924c = Integer.MIN_VALUE;
            if (this.f46922a.size() == 1) {
                this.f46923b = Integer.MIN_VALUE;
            }
            if (layoutParamsM40257r.m40040e() || layoutParamsM40257r.m40039d()) {
                this.f46925d += StaggeredGridLayoutManager.this.f46879j.mo39971e(view);
            }
        }

        /* JADX INFO: renamed from: b */
        void m40241b(boolean z2, int i3) {
            int iM40255p = z2 ? m40255p(Integer.MIN_VALUE) : m40259t(Integer.MIN_VALUE);
            m40244e();
            if (iM40255p == Integer.MIN_VALUE) {
                return;
            }
            if (!z2 || iM40255p >= StaggeredGridLayoutManager.this.f46879j.mo39975i()) {
                if (z2 || iM40255p <= StaggeredGridLayoutManager.this.f46879j.mo39980n()) {
                    if (i3 != Integer.MIN_VALUE) {
                        iM40255p += i3;
                    }
                    this.f46924c = iM40255p;
                    this.f46923b = iM40255p;
                }
            }
        }

        /* JADX INFO: renamed from: c */
        void m40242c() {
            LazySpanLookup.FullSpanItem fullSpanItemM40226f;
            ArrayList arrayList = this.f46922a;
            View view = (View) arrayList.get(arrayList.size() - 1);
            LayoutParams layoutParamsM40257r = m40257r(view);
            this.f46924c = StaggeredGridLayoutManager.this.f46879j.mo39970d(view);
            if (layoutParamsM40257r.f46905h && (fullSpanItemM40226f = StaggeredGridLayoutManager.this.f46889t.m40226f(layoutParamsM40257r.m40038c())) != null && fullSpanItemM40226f.f46909c == 1) {
                this.f46924c += fullSpanItemM40226f.m40233a(this.f46926e);
            }
        }

        /* JADX INFO: renamed from: d */
        void m40243d() {
            LazySpanLookup.FullSpanItem fullSpanItemM40226f;
            View view = (View) this.f46922a.get(0);
            LayoutParams layoutParamsM40257r = m40257r(view);
            this.f46923b = StaggeredGridLayoutManager.this.f46879j.mo39973g(view);
            if (layoutParamsM40257r.f46905h && (fullSpanItemM40226f = StaggeredGridLayoutManager.this.f46889t.m40226f(layoutParamsM40257r.m40038c())) != null && fullSpanItemM40226f.f46909c == -1) {
                this.f46923b -= fullSpanItemM40226f.m40233a(this.f46926e);
            }
        }

        /* JADX INFO: renamed from: e */
        void m40244e() {
            this.f46922a.clear();
            m40260u();
            this.f46925d = 0;
        }

        /* JADX INFO: renamed from: f */
        public int m40245f() {
            return StaggeredGridLayoutManager.this.f46884o ? m40252m(this.f46922a.size() - 1, -1, true) : m40252m(0, this.f46922a.size(), true);
        }

        /* JADX INFO: renamed from: g */
        public int m40246g() {
            return StaggeredGridLayoutManager.this.f46884o ? m40251l(this.f46922a.size() - 1, -1, true) : m40251l(0, this.f46922a.size(), true);
        }

        /* JADX INFO: renamed from: h */
        public int m40247h() {
            return StaggeredGridLayoutManager.this.f46884o ? m40252m(this.f46922a.size() - 1, -1, false) : m40252m(0, this.f46922a.size(), false);
        }

        /* JADX INFO: renamed from: i */
        public int m40248i() {
            return StaggeredGridLayoutManager.this.f46884o ? m40251l(0, this.f46922a.size(), true) : m40251l(this.f46922a.size() - 1, -1, true);
        }

        /* JADX INFO: renamed from: j */
        public int m40249j() {
            return StaggeredGridLayoutManager.this.f46884o ? m40252m(0, this.f46922a.size(), false) : m40252m(this.f46922a.size() - 1, -1, false);
        }

        /* JADX INFO: renamed from: k */
        int m40250k(int i3, int i4, boolean z2, boolean z3, boolean z4) {
            int iMo39980n = StaggeredGridLayoutManager.this.f46879j.mo39980n();
            int iMo39975i = StaggeredGridLayoutManager.this.f46879j.mo39975i();
            int i5 = i4 > i3 ? 1 : -1;
            while (i3 != i4) {
                View view = (View) this.f46922a.get(i3);
                int iMo39973g = StaggeredGridLayoutManager.this.f46879j.mo39973g(view);
                int iMo39970d = StaggeredGridLayoutManager.this.f46879j.mo39970d(view);
                boolean z5 = false;
                boolean z6 = !z4 ? iMo39973g >= iMo39975i : iMo39973g > iMo39975i;
                if (!z4 ? iMo39970d > iMo39980n : iMo39970d >= iMo39980n) {
                    z5 = true;
                }
                if (z6 && z5) {
                    if (z2 && z3) {
                        if (iMo39973g >= iMo39980n && iMo39970d <= iMo39975i) {
                            return StaggeredGridLayoutManager.this.getPosition(view);
                        }
                    } else {
                        if (z3) {
                            return StaggeredGridLayoutManager.this.getPosition(view);
                        }
                        if (iMo39973g < iMo39980n || iMo39970d > iMo39975i) {
                            return StaggeredGridLayoutManager.this.getPosition(view);
                        }
                    }
                }
                i3 += i5;
            }
            return -1;
        }

        /* JADX INFO: renamed from: l */
        int m40251l(int i3, int i4, boolean z2) {
            return m40250k(i3, i4, false, false, z2);
        }

        /* JADX INFO: renamed from: m */
        int m40252m(int i3, int i4, boolean z2) {
            return m40250k(i3, i4, z2, true, false);
        }

        /* JADX INFO: renamed from: n */
        public int m40253n() {
            return this.f46925d;
        }

        /* JADX INFO: renamed from: o */
        int m40254o() {
            int i3 = this.f46924c;
            if (i3 != Integer.MIN_VALUE) {
                return i3;
            }
            m40242c();
            return this.f46924c;
        }

        /* JADX INFO: renamed from: p */
        int m40255p(int i3) {
            int i4 = this.f46924c;
            if (i4 != Integer.MIN_VALUE) {
                return i4;
            }
            if (this.f46922a.size() == 0) {
                return i3;
            }
            m40242c();
            return this.f46924c;
        }

        /* JADX INFO: renamed from: q */
        public View m40256q(int i3, int i4) {
            View view = null;
            if (i4 != -1) {
                int size = this.f46922a.size() - 1;
                while (size >= 0) {
                    View view2 = (View) this.f46922a.get(size);
                    StaggeredGridLayoutManager staggeredGridLayoutManager = StaggeredGridLayoutManager.this;
                    if (staggeredGridLayoutManager.f46884o && staggeredGridLayoutManager.getPosition(view2) >= i3) {
                        break;
                    }
                    StaggeredGridLayoutManager staggeredGridLayoutManager2 = StaggeredGridLayoutManager.this;
                    if ((!staggeredGridLayoutManager2.f46884o && staggeredGridLayoutManager2.getPosition(view2) <= i3) || !view2.hasFocusable()) {
                        break;
                    }
                    size--;
                    view = view2;
                }
            } else {
                int size2 = this.f46922a.size();
                int i5 = 0;
                while (i5 < size2) {
                    View view3 = (View) this.f46922a.get(i5);
                    StaggeredGridLayoutManager staggeredGridLayoutManager3 = StaggeredGridLayoutManager.this;
                    if (staggeredGridLayoutManager3.f46884o && staggeredGridLayoutManager3.getPosition(view3) <= i3) {
                        break;
                    }
                    StaggeredGridLayoutManager staggeredGridLayoutManager4 = StaggeredGridLayoutManager.this;
                    if ((!staggeredGridLayoutManager4.f46884o && staggeredGridLayoutManager4.getPosition(view3) >= i3) || !view3.hasFocusable()) {
                        break;
                    }
                    i5++;
                    view = view3;
                }
            }
            return view;
        }

        /* JADX INFO: renamed from: r */
        LayoutParams m40257r(View view) {
            return (LayoutParams) view.getLayoutParams();
        }

        /* JADX INFO: renamed from: s */
        int m40258s() {
            int i3 = this.f46923b;
            if (i3 != Integer.MIN_VALUE) {
                return i3;
            }
            m40243d();
            return this.f46923b;
        }

        /* JADX INFO: renamed from: t */
        int m40259t(int i3) {
            int i4 = this.f46923b;
            if (i4 != Integer.MIN_VALUE) {
                return i4;
            }
            if (this.f46922a.size() == 0) {
                return i3;
            }
            m40243d();
            return this.f46923b;
        }

        /* JADX INFO: renamed from: u */
        void m40260u() {
            this.f46923b = Integer.MIN_VALUE;
            this.f46924c = Integer.MIN_VALUE;
        }

        /* JADX INFO: renamed from: v */
        void m40261v(int i3) {
            int i4 = this.f46923b;
            if (i4 != Integer.MIN_VALUE) {
                this.f46923b = i4 + i3;
            }
            int i5 = this.f46924c;
            if (i5 != Integer.MIN_VALUE) {
                this.f46924c = i5 + i3;
            }
        }

        /* JADX INFO: renamed from: w */
        void m40262w() {
            int size = this.f46922a.size();
            View view = (View) this.f46922a.remove(size - 1);
            LayoutParams layoutParamsM40257r = m40257r(view);
            layoutParamsM40257r.f46904g = null;
            if (layoutParamsM40257r.m40040e() || layoutParamsM40257r.m40039d()) {
                this.f46925d -= StaggeredGridLayoutManager.this.f46879j.mo39971e(view);
            }
            if (size == 1) {
                this.f46923b = Integer.MIN_VALUE;
            }
            this.f46924c = Integer.MIN_VALUE;
        }

        /* JADX INFO: renamed from: x */
        void m40263x() {
            View view = (View) this.f46922a.remove(0);
            LayoutParams layoutParamsM40257r = m40257r(view);
            layoutParamsM40257r.f46904g = null;
            if (this.f46922a.size() == 0) {
                this.f46924c = Integer.MIN_VALUE;
            }
            if (layoutParamsM40257r.m40040e() || layoutParamsM40257r.m40039d()) {
                this.f46925d -= StaggeredGridLayoutManager.this.f46879j.mo39971e(view);
            }
            this.f46923b = Integer.MIN_VALUE;
        }

        /* JADX INFO: renamed from: y */
        void m40264y(View view) {
            LayoutParams layoutParamsM40257r = m40257r(view);
            layoutParamsM40257r.f46904g = this;
            this.f46922a.add(0, view);
            this.f46923b = Integer.MIN_VALUE;
            if (this.f46922a.size() == 1) {
                this.f46924c = Integer.MIN_VALUE;
            }
            if (layoutParamsM40257r.m40040e() || layoutParamsM40257r.m40039d()) {
                this.f46925d += StaggeredGridLayoutManager.this.f46879j.mo39971e(view);
            }
        }

        /* JADX INFO: renamed from: z */
        void m40265z(int i3) {
            this.f46923b = i3;
            this.f46924c = i3;
        }
    }

    public StaggeredGridLayoutManager(int i3, int i4) {
        this.f46881l = i4;
        m40194G0(i3);
        this.f46883n = new LayoutState();
        m40177X();
    }

    public StaggeredGridLayoutManager(Context context, AttributeSet attributeSet, int i3, int i4) {
        RecyclerView.LayoutManager.Properties properties = RecyclerView.LayoutManager.getProperties(context, attributeSet, i3, i4);
        setOrientation(properties.f46801a);
        m40194G0(properties.f46802b);
        setReverseLayout(properties.f46803c);
        this.f46883n = new LayoutState();
        m40177X();
    }

    /* JADX INFO: renamed from: A0 */
    private void m40156A0(RecyclerView.Recycler recycler, LayoutState layoutState) {
        int iMin;
        if (!layoutState.f46707a || layoutState.f46715i) {
            return;
        }
        if (layoutState.f46708b == 0) {
            if (layoutState.f46711e == -1) {
                m40157B0(recycler, layoutState.f46713g);
                return;
            } else {
                m40158C0(recycler, layoutState.f46712f);
                return;
            }
        }
        if (layoutState.f46711e == -1) {
            int i3 = layoutState.f46712f;
            int iM40184m0 = i3 - m40184m0(i3);
            m40157B0(recycler, iM40184m0 < 0 ? layoutState.f46713g : layoutState.f46713g - Math.min(iM40184m0, layoutState.f46708b));
        } else {
            int iM40185n0 = m40185n0(layoutState.f46713g) - layoutState.f46713g;
            if (iM40185n0 < 0) {
                iMin = layoutState.f46712f;
            } else {
                iMin = Math.min(iM40185n0, layoutState.f46708b) + layoutState.f46712f;
            }
            m40158C0(recycler, iMin);
        }
    }

    /* JADX INFO: renamed from: B0 */
    private void m40157B0(RecyclerView.Recycler recycler, int i3) {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            if (this.f46879j.mo39973g(childAt) < i3 || this.f46879j.mo39984r(childAt) < i3) {
                return;
            }
            LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
            if (layoutParams.f46905h) {
                for (int i4 = 0; i4 < this.f46877h; i4++) {
                    if (this.f46878i[i4].f46922a.size() == 1) {
                        return;
                    }
                }
                for (int i5 = 0; i5 < this.f46877h; i5++) {
                    this.f46878i[i5].m40262w();
                }
            } else if (layoutParams.f46904g.f46922a.size() == 1) {
                return;
            } else {
                layoutParams.f46904g.m40262w();
            }
            removeAndRecycleView(childAt, recycler);
        }
    }

    /* JADX INFO: renamed from: C0 */
    private void m40158C0(RecyclerView.Recycler recycler, int i3) {
        while (getChildCount() > 0) {
            View childAt = getChildAt(0);
            if (this.f46879j.mo39970d(childAt) > i3 || this.f46879j.mo39983q(childAt) > i3) {
                return;
            }
            LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
            if (layoutParams.f46905h) {
                for (int i4 = 0; i4 < this.f46877h; i4++) {
                    if (this.f46878i[i4].f46922a.size() == 1) {
                        return;
                    }
                }
                for (int i5 = 0; i5 < this.f46877h; i5++) {
                    this.f46878i[i5].m40263x();
                }
            } else if (layoutParams.f46904g.f46922a.size() == 1) {
                return;
            } else {
                layoutParams.f46904g.m40263x();
            }
            removeAndRecycleView(childAt, recycler);
        }
    }

    /* JADX INFO: renamed from: D0 */
    private void m40159D0() {
        if (this.f46880k.mo39978l() == 1073741824) {
            return;
        }
        int childCount = getChildCount();
        float fMax = 0.0f;
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            float fMo39971e = this.f46880k.mo39971e(childAt);
            if (fMo39971e >= fMax) {
                if (((LayoutParams) childAt.getLayoutParams()).m40217g()) {
                    fMo39971e = (fMo39971e * 1.0f) / this.f46877h;
                }
                fMax = Math.max(fMax, fMo39971e);
            }
        }
        int i4 = this.f46882m;
        int iRound = Math.round(fMax * this.f46877h);
        if (this.f46880k.mo39978l() == Integer.MIN_VALUE) {
            iRound = Math.min(iRound, this.f46880k.mo39981o());
        }
        m40198M0(iRound);
        if (this.f46882m == i4) {
            return;
        }
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt2 = getChildAt(i5);
            LayoutParams layoutParams = (LayoutParams) childAt2.getLayoutParams();
            if (!layoutParams.f46905h) {
                if (isLayoutRTL() && this.f46881l == 1) {
                    int i6 = this.f46877h;
                    int i7 = layoutParams.f46904g.f46926e;
                    childAt2.offsetLeftAndRight(((-((i6 - 1) - i7)) * this.f46882m) - ((-((i6 - 1) - i7)) * i4));
                } else {
                    int i8 = layoutParams.f46904g.f46926e;
                    int i9 = this.f46882m * i8;
                    int i10 = i8 * i4;
                    if (this.f46881l == 1) {
                        childAt2.offsetLeftAndRight(i9 - i10);
                    } else {
                        childAt2.offsetTopAndBottom(i9 - i10);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: E0 */
    private void m40160E0() {
        if (this.f46881l == 1 || !isLayoutRTL()) {
            this.f46885p = this.f46884o;
        } else {
            this.f46885p = !this.f46884o;
        }
    }

    /* JADX INFO: renamed from: F0 */
    private void m40161F0(int i3) {
        LayoutState layoutState = this.f46883n;
        layoutState.f46711e = i3;
        layoutState.f46710d = this.f46885p != (i3 == -1) ? -1 : 1;
    }

    /* JADX INFO: renamed from: H0 */
    private void m40162H0(int i3, int i4) {
        for (int i5 = 0; i5 < this.f46877h; i5++) {
            if (!this.f46878i[i5].f46922a.isEmpty()) {
                m40167N0(this.f46878i[i5], i3, i4);
            }
        }
    }

    /* JADX INFO: renamed from: I0 */
    private boolean m40163I0(RecyclerView.State state, AnchorInfo anchorInfo) {
        anchorInfo.f46897a = this.f46891v ? m40180f0(state.m40113b()) : m40179a0(state.m40113b());
        anchorInfo.f46898b = Integer.MIN_VALUE;
        return true;
    }

    /* JADX INFO: renamed from: K */
    private void m40164K(View view) {
        for (int i3 = this.f46877h - 1; i3 >= 0; i3--) {
            this.f46878i[i3].m40240a(view);
        }
    }

    /* JADX INFO: renamed from: L */
    private void m40165L(AnchorInfo anchorInfo) {
        SavedState savedState = this.f46893x;
        int i3 = savedState.f46914d;
        if (i3 > 0) {
            if (i3 == this.f46877h) {
                for (int i4 = 0; i4 < this.f46877h; i4++) {
                    this.f46878i[i4].m40244e();
                    SavedState savedState2 = this.f46893x;
                    int iMo39975i = savedState2.f46915f[i4];
                    if (iMo39975i != Integer.MIN_VALUE) {
                        iMo39975i += savedState2.f46920k ? this.f46879j.mo39975i() : this.f46879j.mo39980n();
                    }
                    this.f46878i[i4].m40265z(iMo39975i);
                }
            } else {
                savedState.m40237d();
                SavedState savedState3 = this.f46893x;
                savedState3.f46912b = savedState3.f46913c;
            }
        }
        SavedState savedState4 = this.f46893x;
        this.f46892w = savedState4.f46921l;
        setReverseLayout(savedState4.f46919j);
        m40160E0();
        SavedState savedState5 = this.f46893x;
        int i5 = savedState5.f46912b;
        if (i5 != -1) {
            this.f46887r = i5;
            anchorInfo.f46899c = savedState5.f46920k;
        } else {
            anchorInfo.f46899c = this.f46885p;
        }
        if (savedState5.f46916g > 1) {
            LazySpanLookup lazySpanLookup = this.f46889t;
            lazySpanLookup.f46906a = savedState5.f46917h;
            lazySpanLookup.f46907b = savedState5.f46918i;
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0037  */
    /* JADX WARN: Code duplicated, block: B:18:0x004e  */
    /* JADX INFO: renamed from: L0 */
    private void m40166L0(int i3, RecyclerView.State state) {
        int iMo39981o;
        int iMo39981o2;
        int iM40114c;
        LayoutState layoutState = this.f46883n;
        boolean z2 = false;
        layoutState.f46708b = 0;
        layoutState.f46709c = i3;
        if (isSmoothScrolling() && (iM40114c = state.m40114c()) != -1) {
            if (this.f46885p == (iM40114c < i3)) {
                iMo39981o = this.f46879j.mo39981o();
            } else {
                iMo39981o2 = this.f46879j.mo39981o();
                iMo39981o = 0;
            }
            if (getClipToPadding()) {
                this.f46883n.f46712f = this.f46879j.mo39980n() - iMo39981o2;
                this.f46883n.f46713g = this.f46879j.mo39975i() + iMo39981o;
            } else {
                this.f46883n.f46713g = this.f46879j.mo39974h() + iMo39981o;
                this.f46883n.f46712f = -iMo39981o2;
            }
            LayoutState layoutState2 = this.f46883n;
            layoutState2.f46714h = false;
            layoutState2.f46707a = true;
            if (this.f46879j.mo39978l() == 0 && this.f46879j.mo39974h() == 0) {
                z2 = true;
            }
            layoutState2.f46715i = z2;
        }
        iMo39981o = 0;
        iMo39981o2 = 0;
        if (getClipToPadding()) {
            this.f46883n.f46712f = this.f46879j.mo39980n() - iMo39981o2;
            this.f46883n.f46713g = this.f46879j.mo39975i() + iMo39981o;
        } else {
            this.f46883n.f46713g = this.f46879j.mo39974h() + iMo39981o;
            this.f46883n.f46712f = -iMo39981o2;
        }
        LayoutState layoutState3 = this.f46883n;
        layoutState3.f46714h = false;
        layoutState3.f46707a = true;
        if (this.f46879j.mo39978l() == 0) {
            z2 = true;
        }
        layoutState3.f46715i = z2;
    }

    /* JADX INFO: renamed from: N0 */
    private void m40167N0(Span span, int i3, int i4) {
        int iM40253n = span.m40253n();
        if (i3 == -1) {
            if (span.m40258s() + iM40253n <= i4) {
                this.f46886q.set(span.f46926e, false);
            }
        } else if (span.m40254o() - iM40253n >= i4) {
            this.f46886q.set(span.f46926e, false);
        }
    }

    /* JADX INFO: renamed from: O */
    private void m40168O(View view, LayoutParams layoutParams, LayoutState layoutState) {
        if (layoutState.f46711e == 1) {
            if (layoutParams.f46905h) {
                m40164K(view);
                return;
            } else {
                layoutParams.f46904g.m40240a(view);
                return;
            }
        }
        if (layoutParams.f46905h) {
            m40193z0(view);
        } else {
            layoutParams.f46904g.m40264y(view);
        }
    }

    /* JADX INFO: renamed from: O0 */
    private int m40169O0(int i3, int i4, int i5) {
        if (i4 == 0 && i5 == 0) {
            return i3;
        }
        int mode = View.MeasureSpec.getMode(i3);
        return (mode == Integer.MIN_VALUE || mode == 1073741824) ? View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i3) - i4) - i5), mode) : i3;
    }

    /* JADX INFO: renamed from: P */
    private int m40170P(int i3) {
        if (getChildCount() == 0) {
            return this.f46885p ? 1 : -1;
        }
        return (i3 < m40207j0()) != this.f46885p ? -1 : 1;
    }

    /* JADX INFO: renamed from: R */
    private boolean m40171R(Span span) {
        if (this.f46885p) {
            if (span.m40254o() < this.f46879j.mo39975i()) {
                ArrayList arrayList = span.f46922a;
                return !span.m40257r((View) arrayList.get(arrayList.size() - 1)).f46905h;
            }
        } else if (span.m40258s() > this.f46879j.mo39980n()) {
            return !span.m40257r((View) span.f46922a.get(0)).f46905h;
        }
        return false;
    }

    /* JADX INFO: renamed from: S */
    private int m40172S(RecyclerView.State state) {
        if (getChildCount() == 0) {
            return 0;
        }
        return ScrollbarHelper.m40131a(state, this.f46879j, m40203c0(!this.f46874C), m40202b0(!this.f46874C), this, this.f46874C);
    }

    /* JADX INFO: renamed from: T */
    private int m40173T(RecyclerView.State state) {
        if (getChildCount() == 0) {
            return 0;
        }
        return ScrollbarHelper.m40132b(state, this.f46879j, m40203c0(!this.f46874C), m40202b0(!this.f46874C), this, this.f46874C, this.f46885p);
    }

    /* JADX INFO: renamed from: U */
    private int m40174U(RecyclerView.State state) {
        if (getChildCount() == 0) {
            return 0;
        }
        return ScrollbarHelper.m40133c(state, this.f46879j, m40203c0(!this.f46874C), m40202b0(!this.f46874C), this, this.f46874C);
    }

    /* JADX INFO: renamed from: V */
    private LazySpanLookup.FullSpanItem m40175V(int i3) {
        LazySpanLookup.FullSpanItem fullSpanItem = new LazySpanLookup.FullSpanItem();
        fullSpanItem.f46910d = new int[this.f46877h];
        for (int i4 = 0; i4 < this.f46877h; i4++) {
            fullSpanItem.f46910d[i4] = i3 - this.f46878i[i4].m40255p(i3);
        }
        return fullSpanItem;
    }

    /* JADX INFO: renamed from: W */
    private LazySpanLookup.FullSpanItem m40176W(int i3) {
        LazySpanLookup.FullSpanItem fullSpanItem = new LazySpanLookup.FullSpanItem();
        fullSpanItem.f46910d = new int[this.f46877h];
        for (int i4 = 0; i4 < this.f46877h; i4++) {
            fullSpanItem.f46910d[i4] = this.f46878i[i4].m40259t(i3) - i3;
        }
        return fullSpanItem;
    }

    /* JADX INFO: renamed from: X */
    private void m40177X() {
        this.f46879j = OrientationHelper.m39968b(this, this.f46881l);
        this.f46880k = OrientationHelper.m39968b(this, 1 - this.f46881l);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX INFO: renamed from: Y */
    private int m40178Y(RecyclerView.Recycler recycler, LayoutState layoutState, RecyclerView.State state) {
        int i3;
        int iM40183l0;
        Span spanM40187p0;
        int iMo39971e;
        int i4;
        int iMo39971e2;
        int iMo39971e3;
        ?? r9 = 0;
        this.f46886q.set(0, this.f46877h, true);
        if (this.f46883n.f46715i) {
            i3 = layoutState.f46711e == 1 ? Integer.MAX_VALUE : Integer.MIN_VALUE;
        } else {
            i3 = layoutState.f46711e == 1 ? layoutState.f46713g + layoutState.f46708b : layoutState.f46712f - layoutState.f46708b;
        }
        m40162H0(layoutState.f46711e, i3);
        int iMo39975i = this.f46885p ? this.f46879j.mo39975i() : this.f46879j.mo39980n();
        boolean z2 = false;
        while (layoutState.m39894a(state) && (this.f46883n.f46715i || !this.f46886q.isEmpty())) {
            View viewM39895b = layoutState.m39895b(recycler);
            LayoutParams layoutParams = (LayoutParams) viewM39895b.getLayoutParams();
            int iM40038c = layoutParams.m40038c();
            int iM40227g = this.f46889t.m40227g(iM40038c);
            boolean z3 = iM40227g == -1;
            if (z3) {
                spanM40187p0 = layoutParams.f46905h ? this.f46878i[r9] : m40187p0(layoutState);
                this.f46889t.m40231n(iM40038c, spanM40187p0);
            } else {
                spanM40187p0 = this.f46878i[iM40227g];
            }
            Span span = spanM40187p0;
            layoutParams.f46904g = span;
            if (layoutState.f46711e == 1) {
                addView(viewM39895b);
            } else {
                addView(viewM39895b, r9);
            }
            m40190v0(viewM39895b, layoutParams, r9);
            if (layoutState.f46711e == 1) {
                int iM40183l1 = layoutParams.f46905h ? m40183l0(iMo39975i) : span.m40255p(iMo39975i);
                int iMo39971e4 = this.f46879j.mo39971e(viewM39895b) + iM40183l1;
                if (z3 && layoutParams.f46905h) {
                    LazySpanLookup.FullSpanItem fullSpanItemM40175V = m40175V(iM40183l1);
                    fullSpanItemM40175V.f46909c = -1;
                    fullSpanItemM40175V.f46908b = iM40038c;
                    this.f46889t.m40221a(fullSpanItemM40175V);
                }
                i4 = iMo39971e4;
                iMo39971e = iM40183l1;
            } else {
                int iM40186o0 = layoutParams.f46905h ? m40186o0(iMo39975i) : span.m40259t(iMo39975i);
                iMo39971e = iM40186o0 - this.f46879j.mo39971e(viewM39895b);
                if (z3 && layoutParams.f46905h) {
                    LazySpanLookup.FullSpanItem fullSpanItemM40176W = m40176W(iM40186o0);
                    fullSpanItemM40176W.f46909c = 1;
                    fullSpanItemM40176W.f46908b = iM40038c;
                    this.f46889t.m40221a(fullSpanItemM40176W);
                }
                i4 = iM40186o0;
            }
            if (layoutParams.f46905h && layoutState.f46710d == -1) {
                if (z3) {
                    this.f46873B = true;
                } else {
                    if (!(layoutState.f46711e == 1 ? m40197M() : m40199N())) {
                        LazySpanLookup.FullSpanItem fullSpanItemM40226f = this.f46889t.m40226f(iM40038c);
                        if (fullSpanItemM40226f != null) {
                            fullSpanItemM40226f.f46911f = true;
                        }
                        this.f46873B = true;
                    }
                }
            }
            m40168O(viewM39895b, layoutParams, layoutState);
            if (isLayoutRTL() && this.f46881l == 1) {
                int iMo39975i2 = layoutParams.f46905h ? this.f46880k.mo39975i() : this.f46880k.mo39975i() - (((this.f46877h - 1) - span.f46926e) * this.f46882m);
                iMo39971e3 = iMo39975i2;
                iMo39971e2 = iMo39975i2 - this.f46880k.mo39971e(viewM39895b);
            } else {
                int iMo39980n = layoutParams.f46905h ? this.f46880k.mo39980n() : (span.f46926e * this.f46882m) + this.f46880k.mo39980n();
                iMo39971e2 = iMo39980n;
                iMo39971e3 = this.f46880k.mo39971e(viewM39895b) + iMo39980n;
            }
            if (this.f46881l == 1) {
                layoutDecoratedWithMargins(viewM39895b, iMo39971e2, iMo39971e, iMo39971e3, i4);
            } else {
                layoutDecoratedWithMargins(viewM39895b, iMo39971e, iMo39971e2, i4, iMo39971e3);
            }
            if (layoutParams.f46905h) {
                m40162H0(this.f46883n.f46711e, i3);
            } else {
                m40167N0(span, this.f46883n.f46711e, i3);
            }
            m40156A0(recycler, this.f46883n);
            if (this.f46883n.f46714h && viewM39895b.hasFocusable()) {
                if (layoutParams.f46905h) {
                    this.f46886q.clear();
                } else {
                    this.f46886q.set(span.f46926e, false);
                }
            }
            z2 = true;
            r9 = 0;
        }
        if (!z2) {
            m40156A0(recycler, this.f46883n);
        }
        if (this.f46883n.f46711e == -1) {
            iM40183l0 = this.f46879j.mo39980n() - m40186o0(this.f46879j.mo39980n());
        } else {
            iM40183l0 = m40183l0(this.f46879j.mo39975i()) - this.f46879j.mo39975i();
        }
        if (iM40183l0 > 0) {
            return Math.min(layoutState.f46708b, iM40183l0);
        }
        return 0;
    }

    /* JADX INFO: renamed from: a0 */
    private int m40179a0(int i3) {
        int childCount = getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            int position = getPosition(getChildAt(i4));
            if (position >= 0 && position < i3) {
                return position;
            }
        }
        return 0;
    }

    private int convertFocusDirectionToLayoutDirection(int i3) {
        if (i3 == 1) {
            return (this.f46881l != 1 && isLayoutRTL()) ? 1 : -1;
        }
        if (i3 == 2) {
            return (this.f46881l != 1 && isLayoutRTL()) ? -1 : 1;
        }
        if (i3 == 17) {
            return this.f46881l == 0 ? -1 : Integer.MIN_VALUE;
        }
        if (i3 == 33) {
            return this.f46881l == 1 ? -1 : Integer.MIN_VALUE;
        }
        if (i3 != 66) {
            return (i3 == 130 && this.f46881l == 1) ? 1 : Integer.MIN_VALUE;
        }
        return this.f46881l == 0 ? 1 : Integer.MIN_VALUE;
    }

    /* JADX INFO: renamed from: f0 */
    private int m40180f0(int i3) {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            int position = getPosition(getChildAt(childCount));
            if (position >= 0 && position < i3) {
                return position;
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: h0 */
    private void m40181h0(RecyclerView.Recycler recycler, RecyclerView.State state, boolean z2) {
        int iMo39975i;
        int iM40183l0 = m40183l0(Integer.MIN_VALUE);
        if (iM40183l0 != Integer.MIN_VALUE && (iMo39975i = this.f46879j.mo39975i() - iM40183l0) > 0) {
            int i3 = iMo39975i - (-scrollBy(-iMo39975i, recycler, state));
            if (!z2 || i3 <= 0) {
                return;
            }
            this.f46879j.mo39985s(i3);
        }
    }

    /* JADX INFO: renamed from: i0 */
    private void m40182i0(RecyclerView.Recycler recycler, RecyclerView.State state, boolean z2) {
        int iMo39980n;
        int iM40186o0 = m40186o0(Integer.MAX_VALUE);
        if (iM40186o0 != Integer.MAX_VALUE && (iMo39980n = iM40186o0 - this.f46879j.mo39980n()) > 0) {
            int iScrollBy = iMo39980n - scrollBy(iMo39980n, recycler, state);
            if (!z2 || iScrollBy <= 0) {
                return;
            }
            this.f46879j.mo39985s(-iScrollBy);
        }
    }

    /* JADX INFO: renamed from: l0 */
    private int m40183l0(int i3) {
        int iM40255p = this.f46878i[0].m40255p(i3);
        for (int i4 = 1; i4 < this.f46877h; i4++) {
            int iM40255p2 = this.f46878i[i4].m40255p(i3);
            if (iM40255p2 > iM40255p) {
                iM40255p = iM40255p2;
            }
        }
        return iM40255p;
    }

    /* JADX INFO: renamed from: m0 */
    private int m40184m0(int i3) {
        int iM40259t = this.f46878i[0].m40259t(i3);
        for (int i4 = 1; i4 < this.f46877h; i4++) {
            int iM40259t2 = this.f46878i[i4].m40259t(i3);
            if (iM40259t2 > iM40259t) {
                iM40259t = iM40259t2;
            }
        }
        return iM40259t;
    }

    /* JADX INFO: renamed from: n0 */
    private int m40185n0(int i3) {
        int iM40255p = this.f46878i[0].m40255p(i3);
        for (int i4 = 1; i4 < this.f46877h; i4++) {
            int iM40255p2 = this.f46878i[i4].m40255p(i3);
            if (iM40255p2 < iM40255p) {
                iM40255p = iM40255p2;
            }
        }
        return iM40255p;
    }

    /* JADX INFO: renamed from: o0 */
    private int m40186o0(int i3) {
        int iM40259t = this.f46878i[0].m40259t(i3);
        for (int i4 = 1; i4 < this.f46877h; i4++) {
            int iM40259t2 = this.f46878i[i4].m40259t(i3);
            if (iM40259t2 < iM40259t) {
                iM40259t = iM40259t2;
            }
        }
        return iM40259t;
    }

    /* JADX INFO: renamed from: p0 */
    private Span m40187p0(LayoutState layoutState) {
        int i3;
        int i4;
        int i5;
        if (m40192x0(layoutState.f46711e)) {
            i4 = this.f46877h - 1;
            i3 = -1;
            i5 = -1;
        } else {
            i3 = this.f46877h;
            i4 = 0;
            i5 = 1;
        }
        Span span = null;
        if (layoutState.f46711e == 1) {
            int iMo39980n = this.f46879j.mo39980n();
            int i6 = Integer.MAX_VALUE;
            while (i4 != i3) {
                Span span2 = this.f46878i[i4];
                int iM40255p = span2.m40255p(iMo39980n);
                if (iM40255p < i6) {
                    span = span2;
                    i6 = iM40255p;
                }
                i4 += i5;
            }
            return span;
        }
        int iMo39975i = this.f46879j.mo39975i();
        int i7 = Integer.MIN_VALUE;
        while (i4 != i3) {
            Span span3 = this.f46878i[i4];
            int iM40259t = span3.m40259t(iMo39975i);
            if (iM40259t > i7) {
                span = span3;
                i7 = iM40259t;
            }
            i4 += i5;
        }
        return span;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0026  */
    /* JADX WARN: Code duplicated, block: B:17:0x0029 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:19:0x002c  */
    /* JADX WARN: Code duplicated, block: B:20:0x0037  */
    /* JADX WARN: Code duplicated, block: B:21:0x003d  */
    /* JADX WARN: Code duplicated, block: B:23:0x0044 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:24:0x0045  */
    /* JADX WARN: Code duplicated, block: B:26:0x0049  */
    /* JADX WARN: Code duplicated, block: B:27:0x004e  */
    /* JADX WARN: Code duplicated, block: B:29:0x0054  */
    /* JADX WARN: Code duplicated, block: B:31:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: r0 */
    private void m40188r0(int i3, int i4, int i5) {
        int i6;
        int i7;
        int iM40208k0;
        int iM40208k1 = this.f46885p ? m40208k0() : m40207j0();
        if (i5 == 8) {
            if (i3 < i4) {
                i6 = i4 + 1;
            } else {
                i6 = i3 + 1;
                i7 = i4;
            }
            this.f46889t.m40228h(i7);
            if (i5 != 1) {
                this.f46889t.m40229j(i3, i4);
            } else if (i5 != 2) {
                this.f46889t.m40230k(i3, i4);
            } else if (i5 == 8) {
                this.f46889t.m40230k(i3, 1);
                this.f46889t.m40229j(i4, 1);
            }
            if (i6 <= iM40208k1) {
                return;
            }
            if (this.f46885p) {
                iM40208k0 = m40207j0();
            } else {
                iM40208k0 = m40208k0();
            }
            if (i7 <= iM40208k0) {
                requestLayout();
            }
        }
        i6 = i3 + i4;
        i7 = i3;
        this.f46889t.m40228h(i7);
        if (i5 != 1) {
            this.f46889t.m40229j(i3, i4);
        } else if (i5 != 2) {
            this.f46889t.m40230k(i3, i4);
        } else if (i5 == 8) {
            this.f46889t.m40230k(i3, 1);
            this.f46889t.m40229j(i4, 1);
        }
        if (i6 <= iM40208k1) {
            return;
        }
        if (this.f46885p) {
            iM40208k0 = m40207j0();
        } else {
            iM40208k0 = m40208k0();
        }
        if (i7 <= iM40208k0) {
            requestLayout();
        }
    }

    /* JADX INFO: renamed from: u0 */
    private void m40189u0(View view, int i3, int i4, boolean z2) {
        calculateItemDecorationsForChild(view, this.f46895z);
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        int i5 = ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin;
        Rect rect = this.f46895z;
        int iM40169O0 = m40169O0(i3, i5 + rect.left, ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin + rect.right);
        int i6 = ((ViewGroup.MarginLayoutParams) layoutParams).topMargin;
        Rect rect2 = this.f46895z;
        int iM40169O1 = m40169O0(i4, i6 + rect2.top, ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin + rect2.bottom);
        if (z2 ? shouldReMeasureChild(view, iM40169O0, iM40169O1, layoutParams) : shouldMeasureChild(view, iM40169O0, iM40169O1, layoutParams)) {
            view.measure(iM40169O0, iM40169O1);
        }
    }

    /* JADX INFO: renamed from: v0 */
    private void m40190v0(View view, LayoutParams layoutParams, boolean z2) {
        if (layoutParams.f46905h) {
            if (this.f46881l == 1) {
                m40189u0(view, this.f46894y, RecyclerView.LayoutManager.getChildMeasureSpec(getHeight(), getHeightMode(), getPaddingTop() + getPaddingBottom(), ((ViewGroup.MarginLayoutParams) layoutParams).height, true), z2);
                return;
            } else {
                m40189u0(view, RecyclerView.LayoutManager.getChildMeasureSpec(getWidth(), getWidthMode(), getPaddingLeft() + getPaddingRight(), ((ViewGroup.MarginLayoutParams) layoutParams).width, true), this.f46894y, z2);
                return;
            }
        }
        if (this.f46881l == 1) {
            m40189u0(view, RecyclerView.LayoutManager.getChildMeasureSpec(this.f46882m, getWidthMode(), 0, ((ViewGroup.MarginLayoutParams) layoutParams).width, false), RecyclerView.LayoutManager.getChildMeasureSpec(getHeight(), getHeightMode(), getPaddingTop() + getPaddingBottom(), ((ViewGroup.MarginLayoutParams) layoutParams).height, true), z2);
        } else {
            m40189u0(view, RecyclerView.LayoutManager.getChildMeasureSpec(getWidth(), getWidthMode(), getPaddingLeft() + getPaddingRight(), ((ViewGroup.MarginLayoutParams) layoutParams).width, true), RecyclerView.LayoutManager.getChildMeasureSpec(this.f46882m, getHeightMode(), 0, ((ViewGroup.MarginLayoutParams) layoutParams).height, false), z2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:86:0x0155  */
    /* JADX INFO: renamed from: w0 */
    private void m40191w0(RecyclerView.Recycler recycler, RecyclerView.State state, boolean z2) {
        boolean z3;
        SavedState savedState;
        AnchorInfo anchorInfo = this.f46872A;
        if (!(this.f46893x == null && this.f46887r == -1) && state.m40113b() == 0) {
            removeAndRecycleAllViews(recycler);
            anchorInfo.m40215c();
            return;
        }
        boolean z4 = (anchorInfo.f46901e && this.f46887r == -1 && this.f46893x == null) ? false : true;
        if (z4) {
            anchorInfo.m40215c();
            if (this.f46893x != null) {
                m40165L(anchorInfo);
            } else {
                m40160E0();
                anchorInfo.f46899c = this.f46885p;
            }
            m40196K0(state, anchorInfo);
            anchorInfo.f46901e = true;
        }
        if (this.f46893x == null && this.f46887r == -1 && (anchorInfo.f46899c != this.f46891v || isLayoutRTL() != this.f46892w)) {
            this.f46889t.m40222b();
            anchorInfo.f46900d = true;
        }
        if (getChildCount() > 0 && ((savedState = this.f46893x) == null || savedState.f46914d < 1)) {
            if (anchorInfo.f46900d) {
                for (int i3 = 0; i3 < this.f46877h; i3++) {
                    this.f46878i[i3].m40244e();
                    int i4 = anchorInfo.f46898b;
                    if (i4 != Integer.MIN_VALUE) {
                        this.f46878i[i3].m40265z(i4);
                    }
                }
            } else if (z4 || this.f46872A.f46902f == null) {
                for (int i5 = 0; i5 < this.f46877h; i5++) {
                    this.f46878i[i5].m40241b(this.f46885p, anchorInfo.f46898b);
                }
                this.f46872A.m40216d(this.f46878i);
            } else {
                for (int i6 = 0; i6 < this.f46877h; i6++) {
                    Span span = this.f46878i[i6];
                    span.m40244e();
                    span.m40265z(this.f46872A.f46902f[i6]);
                }
            }
        }
        detachAndScrapAttachedViews(recycler);
        this.f46883n.f46707a = false;
        this.f46873B = false;
        m40198M0(this.f46880k.mo39981o());
        m40166L0(anchorInfo.f46897a, state);
        if (anchorInfo.f46899c) {
            m40161F0(-1);
            m40178Y(recycler, this.f46883n, state);
            m40161F0(1);
            LayoutState layoutState = this.f46883n;
            layoutState.f46709c = anchorInfo.f46897a + layoutState.f46710d;
            m40178Y(recycler, layoutState, state);
        } else {
            m40161F0(1);
            m40178Y(recycler, this.f46883n, state);
            m40161F0(-1);
            LayoutState layoutState2 = this.f46883n;
            layoutState2.f46709c = anchorInfo.f46897a + layoutState2.f46710d;
            m40178Y(recycler, layoutState2, state);
        }
        m40159D0();
        if (getChildCount() > 0) {
            if (this.f46885p) {
                m40181h0(recycler, state, true);
                m40182i0(recycler, state, false);
            } else {
                m40182i0(recycler, state, true);
                m40181h0(recycler, state, false);
            }
        }
        if (z2 && !state.m40116e() && this.f46890u != 0 && getChildCount() > 0 && (this.f46873B || m40210s0() != null)) {
            removeCallbacks(this.f46876E);
            z3 = m40200Q();
        }
        if (state.m40116e()) {
            this.f46872A.m40215c();
        }
        this.f46891v = anchorInfo.f46899c;
        this.f46892w = isLayoutRTL();
        if (z3) {
            this.f46872A.m40215c();
            m40191w0(recycler, state, false);
        }
    }

    /* JADX INFO: renamed from: x0 */
    private boolean m40192x0(int i3) {
        if (this.f46881l == 0) {
            return (i3 == -1) != this.f46885p;
        }
        return ((i3 == -1) == this.f46885p) == isLayoutRTL();
    }

    /* JADX INFO: renamed from: z0 */
    private void m40193z0(View view) {
        for (int i3 = this.f46877h - 1; i3 >= 0; i3--) {
            this.f46878i[i3].m40264y(view);
        }
    }

    /* JADX INFO: renamed from: G0 */
    public void m40194G0(int i3) {
        assertNotInLayoutOrScroll(null);
        if (i3 != this.f46877h) {
            m40211t0();
            this.f46877h = i3;
            this.f46886q = new BitSet(this.f46877h);
            this.f46878i = new Span[this.f46877h];
            for (int i4 = 0; i4 < this.f46877h; i4++) {
                this.f46878i[i4] = new Span(i4);
            }
            requestLayout();
        }
    }

    /* JADX INFO: renamed from: J0 */
    boolean m40195J0(RecyclerView.State state, AnchorInfo anchorInfo) {
        int i3;
        if (!state.m40116e() && (i3 = this.f46887r) != -1) {
            if (i3 >= 0 && i3 < state.m40113b()) {
                SavedState savedState = this.f46893x;
                if (savedState == null || savedState.f46912b == -1 || savedState.f46914d < 1) {
                    View viewFindViewByPosition = findViewByPosition(this.f46887r);
                    if (viewFindViewByPosition != null) {
                        anchorInfo.f46897a = this.f46885p ? m40208k0() : m40207j0();
                        if (this.f46888s != Integer.MIN_VALUE) {
                            if (anchorInfo.f46899c) {
                                anchorInfo.f46898b = (this.f46879j.mo39975i() - this.f46888s) - this.f46879j.mo39970d(viewFindViewByPosition);
                            } else {
                                anchorInfo.f46898b = (this.f46879j.mo39980n() + this.f46888s) - this.f46879j.mo39973g(viewFindViewByPosition);
                            }
                            return true;
                        }
                        if (this.f46879j.mo39971e(viewFindViewByPosition) > this.f46879j.mo39981o()) {
                            anchorInfo.f46898b = anchorInfo.f46899c ? this.f46879j.mo39975i() : this.f46879j.mo39980n();
                            return true;
                        }
                        int iMo39973g = this.f46879j.mo39973g(viewFindViewByPosition) - this.f46879j.mo39980n();
                        if (iMo39973g < 0) {
                            anchorInfo.f46898b = -iMo39973g;
                            return true;
                        }
                        int iMo39975i = this.f46879j.mo39975i() - this.f46879j.mo39970d(viewFindViewByPosition);
                        if (iMo39975i < 0) {
                            anchorInfo.f46898b = iMo39975i;
                            return true;
                        }
                        anchorInfo.f46898b = Integer.MIN_VALUE;
                    } else {
                        int i4 = this.f46887r;
                        anchorInfo.f46897a = i4;
                        int i5 = this.f46888s;
                        if (i5 == Integer.MIN_VALUE) {
                            anchorInfo.f46899c = m40170P(i4) == 1;
                            anchorInfo.m40213a();
                        } else {
                            anchorInfo.m40214b(i5);
                        }
                        anchorInfo.f46900d = true;
                    }
                } else {
                    anchorInfo.f46898b = Integer.MIN_VALUE;
                    anchorInfo.f46897a = this.f46887r;
                }
                return true;
            }
            this.f46887r = -1;
            this.f46888s = Integer.MIN_VALUE;
        }
        return false;
    }

    /* JADX INFO: renamed from: K0 */
    void m40196K0(RecyclerView.State state, AnchorInfo anchorInfo) {
        if (m40195J0(state, anchorInfo) || m40163I0(state, anchorInfo)) {
            return;
        }
        anchorInfo.m40213a();
        anchorInfo.f46897a = 0;
    }

    /* JADX INFO: renamed from: M */
    boolean m40197M() {
        int iM40255p = this.f46878i[0].m40255p(Integer.MIN_VALUE);
        for (int i3 = 1; i3 < this.f46877h; i3++) {
            if (this.f46878i[i3].m40255p(Integer.MIN_VALUE) != iM40255p) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: M0 */
    void m40198M0(int i3) {
        this.f46882m = i3 / this.f46877h;
        this.f46894y = View.MeasureSpec.makeMeasureSpec(i3, this.f46880k.mo39978l());
    }

    /* JADX INFO: renamed from: N */
    boolean m40199N() {
        int iM40259t = this.f46878i[0].m40259t(Integer.MIN_VALUE);
        for (int i3 = 1; i3 < this.f46877h; i3++) {
            if (this.f46878i[i3].m40259t(Integer.MIN_VALUE) != iM40259t) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: Q */
    boolean m40200Q() {
        int iM40207j0;
        int iM40208k0;
        if (getChildCount() == 0 || this.f46890u == 0 || !isAttachedToWindow()) {
            return false;
        }
        if (this.f46885p) {
            iM40207j0 = m40208k0();
            iM40208k0 = m40207j0();
        } else {
            iM40207j0 = m40207j0();
            iM40208k0 = m40208k0();
        }
        if (iM40207j0 == 0 && m40210s0() != null) {
            this.f46889t.m40222b();
            requestSimpleAnimationsInNextLayout();
            requestLayout();
            return true;
        }
        if (!this.f46873B) {
            return false;
        }
        int i3 = this.f46885p ? -1 : 1;
        int i4 = iM40208k0 + 1;
        LazySpanLookup.FullSpanItem fullSpanItemM40225e = this.f46889t.m40225e(iM40207j0, i4, i3, true);
        if (fullSpanItemM40225e == null) {
            this.f46873B = false;
            this.f46889t.m40224d(i4);
            return false;
        }
        LazySpanLookup.FullSpanItem fullSpanItemM40225e2 = this.f46889t.m40225e(iM40207j0, fullSpanItemM40225e.f46908b, i3 * (-1), true);
        if (fullSpanItemM40225e2 == null) {
            this.f46889t.m40224d(fullSpanItemM40225e.f46908b);
        } else {
            this.f46889t.m40224d(fullSpanItemM40225e2.f46908b + 1);
        }
        requestSimpleAnimationsInNextLayout();
        requestLayout();
        return true;
    }

    /* JADX INFO: renamed from: Z */
    public int[] m40201Z(int[] iArr) {
        if (iArr == null) {
            iArr = new int[this.f46877h];
        } else if (iArr.length < this.f46877h) {
            throw new IllegalArgumentException("Provided int[]'s size must be more than or equal to span count. Expected:" + this.f46877h + ", array size:" + iArr.length);
        }
        for (int i3 = 0; i3 < this.f46877h; i3++) {
            iArr[i3] = this.f46878i[i3].m40245f();
        }
        return iArr;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void assertNotInLayoutOrScroll(String str) {
        if (this.f46893x == null) {
            super.assertNotInLayoutOrScroll(str);
        }
    }

    /* JADX INFO: renamed from: b0 */
    View m40202b0(boolean z2) {
        int iMo39980n = this.f46879j.mo39980n();
        int iMo39975i = this.f46879j.mo39975i();
        View view = null;
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            int iMo39973g = this.f46879j.mo39973g(childAt);
            int iMo39970d = this.f46879j.mo39970d(childAt);
            if (iMo39970d > iMo39980n && iMo39973g < iMo39975i) {
                if (iMo39970d <= iMo39975i || !z2) {
                    return childAt;
                }
                if (view == null) {
                    view = childAt;
                }
            }
        }
        return view;
    }

    /* JADX INFO: renamed from: c0 */
    View m40203c0(boolean z2) {
        int iMo39980n = this.f46879j.mo39980n();
        int iMo39975i = this.f46879j.mo39975i();
        int childCount = getChildCount();
        View view = null;
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            int iMo39973g = this.f46879j.mo39973g(childAt);
            if (this.f46879j.mo39970d(childAt) > iMo39980n && iMo39973g < iMo39975i) {
                if (iMo39973g >= iMo39980n || !z2) {
                    return childAt;
                }
                if (view == null) {
                    view = childAt;
                }
            }
        }
        return view;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean canScrollHorizontally() {
        return this.f46881l == 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean canScrollVertically() {
        return this.f46881l == 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean checkLayoutParams(RecyclerView.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void collectAdjacentPrefetchPositions(int i3, int i4, RecyclerView.State state, RecyclerView.LayoutManager.LayoutPrefetchRegistry layoutPrefetchRegistry) {
        int iM40255p;
        int iM40259t;
        if (this.f46881l != 0) {
            i3 = i4;
        }
        if (getChildCount() == 0 || i3 == 0) {
            return;
        }
        m40212y0(i3, state);
        int[] iArr = this.f46875D;
        if (iArr == null || iArr.length < this.f46877h) {
            this.f46875D = new int[this.f46877h];
        }
        int i5 = 0;
        for (int i6 = 0; i6 < this.f46877h; i6++) {
            LayoutState layoutState = this.f46883n;
            if (layoutState.f46710d == -1) {
                iM40255p = layoutState.f46712f;
                iM40259t = this.f46878i[i6].m40259t(iM40255p);
            } else {
                iM40255p = this.f46878i[i6].m40255p(layoutState.f46713g);
                iM40259t = this.f46883n.f46713g;
            }
            int i7 = iM40255p - iM40259t;
            if (i7 >= 0) {
                this.f46875D[i5] = i7;
                i5++;
            }
        }
        Arrays.sort(this.f46875D, 0, i5);
        for (int i8 = 0; i8 < i5 && this.f46883n.m39894a(state); i8++) {
            layoutPrefetchRegistry.mo39796a(this.f46883n.f46709c, this.f46875D[i8]);
            LayoutState layoutState2 = this.f46883n;
            layoutState2.f46709c += layoutState2.f46710d;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeHorizontalScrollExtent(RecyclerView.State state) {
        return m40172S(state);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeHorizontalScrollOffset(RecyclerView.State state) {
        return m40173T(state);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeHorizontalScrollRange(RecyclerView.State state) {
        return m40174U(state);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.SmoothScroller.ScrollVectorProvider
    public PointF computeScrollVectorForPosition(int i3) {
        int iM40170P = m40170P(i3);
        PointF pointF = new PointF();
        if (iM40170P == 0) {
            return null;
        }
        if (this.f46881l == 0) {
            pointF.x = iM40170P;
            pointF.y = 0.0f;
        } else {
            pointF.x = 0.0f;
            pointF.y = iM40170P;
        }
        return pointF;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeVerticalScrollExtent(RecyclerView.State state) {
        return m40172S(state);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeVerticalScrollOffset(RecyclerView.State state) {
        return m40173T(state);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeVerticalScrollRange(RecyclerView.State state) {
        return m40174U(state);
    }

    /* JADX INFO: renamed from: d0 */
    int m40204d0() {
        View viewM40202b0 = this.f46885p ? m40202b0(true) : m40203c0(true);
        if (viewM40202b0 == null) {
            return -1;
        }
        return getPosition(viewM40202b0);
    }

    /* JADX INFO: renamed from: e0 */
    public int[] m40205e0(int[] iArr) {
        if (iArr == null) {
            iArr = new int[this.f46877h];
        } else if (iArr.length < this.f46877h) {
            throw new IllegalArgumentException("Provided int[]'s size must be more than or equal to span count. Expected:" + this.f46877h + ", array size:" + iArr.length);
        }
        for (int i3 = 0; i3 < this.f46877h; i3++) {
            iArr[i3] = this.f46878i[i3].m40247h();
        }
        return iArr;
    }

    /* JADX INFO: renamed from: g0 */
    public int[] m40206g0(int[] iArr) {
        if (iArr == null) {
            iArr = new int[this.f46877h];
        } else if (iArr.length < this.f46877h) {
            throw new IllegalArgumentException("Provided int[]'s size must be more than or equal to span count. Expected:" + this.f46877h + ", array size:" + iArr.length);
        }
        for (int i3 = 0; i3 < this.f46877h; i3++) {
            iArr[i3] = this.f46878i[i3].m40249j();
        }
        return iArr;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public RecyclerView.LayoutParams generateDefaultLayoutParams() {
        return this.f46881l == 0 ? new LayoutParams(-2, -1) : new LayoutParams(-1, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public RecyclerView.LayoutParams generateLayoutParams(Context context, AttributeSet attributeSet) {
        return new LayoutParams(context, attributeSet);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public RecyclerView.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new LayoutParams((ViewGroup.MarginLayoutParams) layoutParams) : new LayoutParams(layoutParams);
    }

    public int getOrientation() {
        return this.f46881l;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean isAutoMeasureEnabled() {
        return this.f46890u != 0;
    }

    boolean isLayoutRTL() {
        return getLayoutDirection() == 1;
    }

    /* JADX INFO: renamed from: j0 */
    int m40207j0() {
        if (getChildCount() == 0) {
            return 0;
        }
        return getPosition(getChildAt(0));
    }

    /* JADX INFO: renamed from: k0 */
    int m40208k0() {
        int childCount = getChildCount();
        if (childCount == 0) {
            return 0;
        }
        return getPosition(getChildAt(childCount - 1));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void offsetChildrenHorizontal(int i3) {
        super.offsetChildrenHorizontal(i3);
        for (int i4 = 0; i4 < this.f46877h; i4++) {
            this.f46878i[i4].m40261v(i3);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void offsetChildrenVertical(int i3) {
        super.offsetChildrenVertical(i3);
        for (int i4 = 0; i4 < this.f46877h; i4++) {
            this.f46878i[i4].m40261v(i3);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onAdapterChanged(RecyclerView.Adapter adapter, RecyclerView.Adapter adapter2) {
        this.f46889t.m40222b();
        for (int i3 = 0; i3 < this.f46877h; i3++) {
            this.f46878i[i3].m40244e();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onDetachedFromWindow(RecyclerView recyclerView, RecyclerView.Recycler recycler) {
        super.onDetachedFromWindow(recyclerView, recycler);
        removeCallbacks(this.f46876E);
        for (int i3 = 0; i3 < this.f46877h; i3++) {
            this.f46878i[i3].m40244e();
        }
        recyclerView.requestLayout();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public View onFocusSearchFailed(View view, int i3, RecyclerView.Recycler recycler, RecyclerView.State state) {
        View viewFindContainingItemView;
        View viewM40256q;
        if (getChildCount() == 0 || (viewFindContainingItemView = findContainingItemView(view)) == null) {
            return null;
        }
        m40160E0();
        int iConvertFocusDirectionToLayoutDirection = convertFocusDirectionToLayoutDirection(i3);
        if (iConvertFocusDirectionToLayoutDirection == Integer.MIN_VALUE) {
            return null;
        }
        LayoutParams layoutParams = (LayoutParams) viewFindContainingItemView.getLayoutParams();
        boolean z2 = layoutParams.f46905h;
        Span span = layoutParams.f46904g;
        int iM40208k0 = iConvertFocusDirectionToLayoutDirection == 1 ? m40208k0() : m40207j0();
        m40166L0(iM40208k0, state);
        m40161F0(iConvertFocusDirectionToLayoutDirection);
        LayoutState layoutState = this.f46883n;
        layoutState.f46709c = layoutState.f46710d + iM40208k0;
        layoutState.f46708b = (int) (this.f46879j.mo39981o() * 0.33333334f);
        LayoutState layoutState2 = this.f46883n;
        layoutState2.f46714h = true;
        layoutState2.f46707a = false;
        m40178Y(recycler, layoutState2, state);
        this.f46891v = this.f46885p;
        if (!z2 && (viewM40256q = span.m40256q(iM40208k0, iConvertFocusDirectionToLayoutDirection)) != null && viewM40256q != viewFindContainingItemView) {
            return viewM40256q;
        }
        if (m40192x0(iConvertFocusDirectionToLayoutDirection)) {
            for (int i4 = this.f46877h - 1; i4 >= 0; i4--) {
                View viewM40256q2 = this.f46878i[i4].m40256q(iM40208k0, iConvertFocusDirectionToLayoutDirection);
                if (viewM40256q2 != null && viewM40256q2 != viewFindContainingItemView) {
                    return viewM40256q2;
                }
            }
        } else {
            for (int i5 = 0; i5 < this.f46877h; i5++) {
                View viewM40256q3 = this.f46878i[i5].m40256q(iM40208k0, iConvertFocusDirectionToLayoutDirection);
                if (viewM40256q3 != null && viewM40256q3 != viewFindContainingItemView) {
                    return viewM40256q3;
                }
            }
        }
        boolean z3 = (this.f46884o ^ true) == (iConvertFocusDirectionToLayoutDirection == -1);
        if (!z2) {
            View viewFindViewByPosition = findViewByPosition(z3 ? span.m40246g() : span.m40248i());
            if (viewFindViewByPosition != null && viewFindViewByPosition != viewFindContainingItemView) {
                return viewFindViewByPosition;
            }
        }
        if (m40192x0(iConvertFocusDirectionToLayoutDirection)) {
            for (int i6 = this.f46877h - 1; i6 >= 0; i6--) {
                if (i6 != span.f46926e) {
                    View viewFindViewByPosition2 = findViewByPosition(z3 ? this.f46878i[i6].m40246g() : this.f46878i[i6].m40248i());
                    if (viewFindViewByPosition2 != null && viewFindViewByPosition2 != viewFindContainingItemView) {
                        return viewFindViewByPosition2;
                    }
                }
            }
        } else {
            for (int i7 = 0; i7 < this.f46877h; i7++) {
                View viewFindViewByPosition3 = findViewByPosition(z3 ? this.f46878i[i7].m40246g() : this.f46878i[i7].m40248i());
                if (viewFindViewByPosition3 != null && viewFindViewByPosition3 != viewFindContainingItemView) {
                    return viewFindViewByPosition3;
                }
            }
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        if (getChildCount() > 0) {
            View viewM40203c0 = m40203c0(false);
            View viewM40202b0 = m40202b0(false);
            if (viewM40203c0 == null || viewM40202b0 == null) {
                return;
            }
            int position = getPosition(viewM40203c0);
            int position2 = getPosition(viewM40202b0);
            if (position < position2) {
                accessibilityEvent.setFromIndex(position);
                accessibilityEvent.setToIndex(position2);
            } else {
                accessibilityEvent.setFromIndex(position2);
                accessibilityEvent.setToIndex(position);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onItemsAdded(RecyclerView recyclerView, int i3, int i4) {
        m40188r0(i3, i4, 1);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onItemsChanged(RecyclerView recyclerView) {
        this.f46889t.m40222b();
        requestLayout();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onItemsMoved(RecyclerView recyclerView, int i3, int i4, int i5) {
        m40188r0(i3, i4, 8);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onItemsRemoved(RecyclerView recyclerView, int i3, int i4) {
        m40188r0(i3, i4, 2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onItemsUpdated(RecyclerView recyclerView, int i3, int i4, Object obj) {
        m40188r0(i3, i4, 4);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) {
        m40191w0(recycler, state, true);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onLayoutCompleted(RecyclerView.State state) {
        super.onLayoutCompleted(state);
        this.f46887r = -1;
        this.f46888s = Integer.MIN_VALUE;
        this.f46893x = null;
        this.f46872A.m40215c();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof SavedState) {
            SavedState savedState = (SavedState) parcelable;
            this.f46893x = savedState;
            if (this.f46887r != -1) {
                savedState.m40236c();
                this.f46893x.m40237d();
            }
            requestLayout();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public Parcelable onSaveInstanceState() {
        int iM40259t;
        int iMo39980n;
        int[] iArr;
        if (this.f46893x != null) {
            return new SavedState(this.f46893x);
        }
        SavedState savedState = new SavedState();
        savedState.f46919j = this.f46884o;
        savedState.f46920k = this.f46891v;
        savedState.f46921l = this.f46892w;
        LazySpanLookup lazySpanLookup = this.f46889t;
        if (lazySpanLookup == null || (iArr = lazySpanLookup.f46906a) == null) {
            savedState.f46916g = 0;
        } else {
            savedState.f46917h = iArr;
            savedState.f46916g = iArr.length;
            savedState.f46918i = lazySpanLookup.f46907b;
        }
        if (getChildCount() > 0) {
            savedState.f46912b = this.f46891v ? m40208k0() : m40207j0();
            savedState.f46913c = m40204d0();
            int i3 = this.f46877h;
            savedState.f46914d = i3;
            savedState.f46915f = new int[i3];
            for (int i4 = 0; i4 < this.f46877h; i4++) {
                if (this.f46891v) {
                    iM40259t = this.f46878i[i4].m40255p(Integer.MIN_VALUE);
                    if (iM40259t != Integer.MIN_VALUE) {
                        iMo39980n = this.f46879j.mo39975i();
                        iM40259t -= iMo39980n;
                    }
                } else {
                    iM40259t = this.f46878i[i4].m40259t(Integer.MIN_VALUE);
                    if (iM40259t != Integer.MIN_VALUE) {
                        iMo39980n = this.f46879j.mo39980n();
                        iM40259t -= iMo39980n;
                    }
                }
                savedState.f46915f[i4] = iM40259t;
            }
        } else {
            savedState.f46912b = -1;
            savedState.f46913c = -1;
            savedState.f46914d = 0;
        }
        return savedState;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onScrollStateChanged(int i3) {
        if (i3 == 0) {
            m40200Q();
        }
    }

    /* JADX INFO: renamed from: q0 */
    public int m40209q0() {
        return this.f46877h;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0086  */
    /* JADX WARN: Code duplicated, block: B:39:0x0097  */
    /* JADX WARN: Code duplicated, block: B:40:0x0099  */
    /* JADX WARN: Code duplicated, block: B:42:0x009c  */
    /* JADX WARN: Code duplicated, block: B:43:0x009e  */
    /* JADX WARN: Code duplicated, block: B:53:0x00a1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:57:0x00a2 A[SYNTHETIC] */
    /* JADX INFO: renamed from: s0 */
    View m40210s0() {
        int i3;
        boolean z2;
        boolean z3;
        int childCount = getChildCount();
        int i4 = childCount - 1;
        BitSet bitSet = new BitSet(this.f46877h);
        bitSet.set(0, this.f46877h, true);
        byte b3 = (this.f46881l == 1 && isLayoutRTL()) ? (byte) 1 : (byte) -1;
        if (this.f46885p) {
            childCount = -1;
        } else {
            i4 = 0;
        }
        int i5 = i4 < childCount ? 1 : -1;
        while (i4 != childCount) {
            View childAt = getChildAt(i4);
            LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
            if (bitSet.get(layoutParams.f46904g.f46926e)) {
                if (m40171R(layoutParams.f46904g)) {
                    return childAt;
                }
                bitSet.clear(layoutParams.f46904g.f46926e);
            }
            if (!layoutParams.f46905h && (i3 = i4 + i5) != childCount) {
                View childAt2 = getChildAt(i3);
                if (this.f46885p) {
                    int iMo39970d = this.f46879j.mo39970d(childAt);
                    int iMo39970d2 = this.f46879j.mo39970d(childAt2);
                    if (iMo39970d < iMo39970d2) {
                        return childAt;
                    }
                    if (iMo39970d == iMo39970d2) {
                        if (layoutParams.f46904g.f46926e - ((LayoutParams) childAt2.getLayoutParams()).f46904g.f46926e < 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (b3 < 0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (z2 != z3) {
                            return childAt;
                        }
                    } else {
                        continue;
                    }
                } else {
                    int iMo39973g = this.f46879j.mo39973g(childAt);
                    int iMo39973g2 = this.f46879j.mo39973g(childAt2);
                    if (iMo39973g > iMo39973g2) {
                        return childAt;
                    }
                    if (iMo39973g == iMo39973g2) {
                        if (layoutParams.f46904g.f46926e - ((LayoutParams) childAt2.getLayoutParams()).f46904g.f46926e < 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (b3 < 0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (z2 != z3) {
                            return childAt;
                        }
                    } else {
                        continue;
                    }
                }
            }
            i4 += i5;
        }
        return null;
    }

    int scrollBy(int i3, RecyclerView.Recycler recycler, RecyclerView.State state) {
        if (getChildCount() == 0 || i3 == 0) {
            return 0;
        }
        m40212y0(i3, state);
        int iM40178Y = m40178Y(recycler, this.f46883n, state);
        if (this.f46883n.f46708b >= iM40178Y) {
            i3 = i3 < 0 ? -iM40178Y : iM40178Y;
        }
        this.f46879j.mo39985s(-i3);
        this.f46891v = this.f46885p;
        LayoutState layoutState = this.f46883n;
        layoutState.f46708b = 0;
        m40156A0(recycler, layoutState);
        return i3;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int scrollHorizontallyBy(int i3, RecyclerView.Recycler recycler, RecyclerView.State state) {
        return scrollBy(i3, recycler, state);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void scrollToPosition(int i3) {
        SavedState savedState = this.f46893x;
        if (savedState != null && savedState.f46912b != i3) {
            savedState.m40236c();
        }
        this.f46887r = i3;
        this.f46888s = Integer.MIN_VALUE;
        requestLayout();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int scrollVerticallyBy(int i3, RecyclerView.Recycler recycler, RecyclerView.State state) {
        return scrollBy(i3, recycler, state);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void setMeasuredDimension(Rect rect, int i3, int i4) {
        int iChooseSize;
        int iChooseSize2;
        int paddingLeft = getPaddingLeft() + getPaddingRight();
        int paddingTop = getPaddingTop() + getPaddingBottom();
        if (this.f46881l == 1) {
            iChooseSize2 = RecyclerView.LayoutManager.chooseSize(i4, rect.height() + paddingTop, getMinimumHeight());
            iChooseSize = RecyclerView.LayoutManager.chooseSize(i3, (this.f46882m * this.f46877h) + paddingLeft, getMinimumWidth());
        } else {
            iChooseSize = RecyclerView.LayoutManager.chooseSize(i3, rect.width() + paddingLeft, getMinimumWidth());
            iChooseSize2 = RecyclerView.LayoutManager.chooseSize(i4, (this.f46882m * this.f46877h) + paddingTop, getMinimumHeight());
        }
        setMeasuredDimension(iChooseSize, iChooseSize2);
    }

    public void setOrientation(int i3) {
        if (i3 != 0 && i3 != 1) {
            throw new IllegalArgumentException("invalid orientation.");
        }
        assertNotInLayoutOrScroll(null);
        if (i3 == this.f46881l) {
            return;
        }
        this.f46881l = i3;
        OrientationHelper orientationHelper = this.f46879j;
        this.f46879j = this.f46880k;
        this.f46880k = orientationHelper;
        requestLayout();
    }

    public void setReverseLayout(boolean z2) {
        assertNotInLayoutOrScroll(null);
        SavedState savedState = this.f46893x;
        if (savedState != null && savedState.f46919j != z2) {
            savedState.f46919j = z2;
        }
        this.f46884o = z2;
        requestLayout();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.State state, int i3) {
        LinearSmoothScroller linearSmoothScroller = new LinearSmoothScroller(recyclerView.getContext());
        linearSmoothScroller.setTargetPosition(i3);
        startSmoothScroll(linearSmoothScroller);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean supportsPredictiveItemAnimations() {
        return this.f46893x == null;
    }

    /* JADX INFO: renamed from: t0 */
    public void m40211t0() {
        this.f46889t.m40222b();
        requestLayout();
    }

    /* JADX INFO: renamed from: y0 */
    void m40212y0(int i3, RecyclerView.State state) {
        int iM40207j0;
        int i4;
        if (i3 > 0) {
            iM40207j0 = m40208k0();
            i4 = 1;
        } else {
            iM40207j0 = m40207j0();
            i4 = -1;
        }
        this.f46883n.f46707a = true;
        m40166L0(iM40207j0, state);
        m40161F0(i4);
        LayoutState layoutState = this.f46883n;
        layoutState.f46709c = iM40207j0 + layoutState.f46710d;
        layoutState.f46708b = Math.abs(i3);
    }
}
