package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridView;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import java.util.Arrays;

/* JADX INFO: loaded from: classes14.dex */
public class GridLayoutManager extends LinearLayoutManager {

    /* JADX INFO: renamed from: h */
    boolean f46632h;

    /* JADX INFO: renamed from: i */
    int f46633i;

    /* JADX INFO: renamed from: j */
    int[] f46634j;

    /* JADX INFO: renamed from: k */
    View[] f46635k;

    /* JADX INFO: renamed from: l */
    final SparseIntArray f46636l;

    /* JADX INFO: renamed from: m */
    final SparseIntArray f46637m;

    /* JADX INFO: renamed from: n */
    SpanSizeLookup f46638n;

    /* JADX INFO: renamed from: o */
    final Rect f46639o;

    /* JADX INFO: renamed from: p */
    private boolean f46640p;

    /* JADX INFO: loaded from: classes3.dex */
    public static final class DefaultSpanSizeLookup extends SpanSizeLookup {
        @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
        /* JADX INFO: renamed from: e */
        public int mo39822e(int i3, int i4) {
            return i3 % i4;
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
        /* JADX INFO: renamed from: f */
        public int mo39823f(int i3) {
            return 1;
        }
    }

    public static class LayoutParams extends RecyclerView.LayoutParams {

        /* JADX INFO: renamed from: g */
        int f46641g;

        /* JADX INFO: renamed from: h */
        int f46642h;

        public LayoutParams(int i3, int i4) {
            super(i3, i4);
            this.f46641g = -1;
            this.f46642h = 0;
        }

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f46641g = -1;
            this.f46642h = 0;
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f46641g = -1;
            this.f46642h = 0;
        }

        public LayoutParams(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f46641g = -1;
            this.f46642h = 0;
        }

        /* JADX INFO: renamed from: g */
        public int m39824g() {
            return this.f46641g;
        }

        /* JADX INFO: renamed from: h */
        public int m39825h() {
            return this.f46642h;
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    public static abstract class SpanSizeLookup {

        /* JADX INFO: renamed from: a */
        final SparseIntArray f46643a = new SparseIntArray();

        /* JADX INFO: renamed from: b */
        final SparseIntArray f46644b = new SparseIntArray();

        /* JADX INFO: renamed from: c */
        private boolean f46645c = false;

        /* JADX INFO: renamed from: d */
        private boolean f46646d = false;

        /* JADX INFO: renamed from: a */
        static int m39826a(SparseIntArray sparseIntArray, int i3) {
            int size = sparseIntArray.size() - 1;
            int i4 = 0;
            while (i4 <= size) {
                int i5 = (i4 + size) >>> 1;
                if (sparseIntArray.keyAt(i5) < i3) {
                    i4 = i5 + 1;
                } else {
                    size = i5 - 1;
                }
            }
            int i6 = i4 - 1;
            if (i6 < 0 || i6 >= sparseIntArray.size()) {
                return -1;
            }
            return sparseIntArray.keyAt(i6);
        }

        /* JADX INFO: renamed from: b */
        int m39827b(int i3, int i4) {
            if (!this.f46646d) {
                return m39829d(i3, i4);
            }
            int i5 = this.f46644b.get(i3, -1);
            if (i5 != -1) {
                return i5;
            }
            int iM39829d = m39829d(i3, i4);
            this.f46644b.put(i3, iM39829d);
            return iM39829d;
        }

        /* JADX INFO: renamed from: c */
        int m39828c(int i3, int i4) {
            if (!this.f46645c) {
                return mo39822e(i3, i4);
            }
            int i5 = this.f46643a.get(i3, -1);
            if (i5 != -1) {
                return i5;
            }
            int iMo39822e = mo39822e(i3, i4);
            this.f46643a.put(i3, iMo39822e);
            return iMo39822e;
        }

        /* JADX WARN: Code duplicated, block: B:13:0x002e  */
        /* JADX WARN: Code duplicated, block: B:15:0x0035  */
        /* JADX WARN: Code duplicated, block: B:16:0x0039 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:17:0x003b  */
        /* JADX WARN: Code duplicated, block: B:21:0x0044  */
        /* JADX WARN: Code duplicated, block: B:26:0x003e A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:27:? A[RETURN, SYNTHETIC] */
        /* JADX INFO: renamed from: d */
        public int m39829d(int i3, int i4) {
            int i5;
            int iM39828c;
            int i6;
            int iMo39823f;
            int iMo39823f2;
            int iM39826a;
            if (this.f46646d && (iM39826a = m39826a(this.f46644b, i3)) != -1) {
                i6 = this.f46644b.get(iM39826a);
                i5 = iM39826a + 1;
                iM39828c = m39828c(iM39826a, i4) + mo39823f(iM39826a);
                i6 = iM39828c == i4 ? i6 + 1 : 0;
                iMo39823f = mo39823f(i3);
                while (i5 < i3) {
                    iMo39823f2 = mo39823f(i5);
                    iM39828c += iMo39823f2;
                    if (iM39828c == i4) {
                        i6++;
                        iM39828c = 0;
                    } else if (iM39828c > i4) {
                        i6++;
                        iM39828c = iMo39823f2;
                    }
                    i5++;
                }
                if (iM39828c + iMo39823f > i4) {
                    return i6 + 1;
                }
                return i6;
            }
            i5 = 0;
            iM39828c = 0;
            iMo39823f = mo39823f(i3);
            while (i5 < i3) {
                iMo39823f2 = mo39823f(i5);
                iM39828c += iMo39823f2;
                if (iM39828c == i4) {
                    i6++;
                    iM39828c = 0;
                } else if (iM39828c > i4) {
                    i6++;
                    iM39828c = iMo39823f2;
                }
                i5++;
            }
            if (iM39828c + iMo39823f > i4) {
                return i6 + 1;
            }
            return i6;
        }

        /* JADX WARN: Code duplicated, block: B:12:0x0024  */
        /* JADX WARN: Code duplicated, block: B:14:0x002b  */
        /* JADX WARN: Code duplicated, block: B:15:0x002d A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:16:0x002f  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x002b -> B:17:0x0030). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x002d -> B:17:0x0030). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x002f -> B:17:0x0030). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        /* JADX INFO: renamed from: e */
        public int mo39822e(int r6, int r7) {
            /*
                r5 = this;
                int r0 = r5.mo39823f(r6)
                r1 = 0
                if (r0 != r7) goto L8
                return r1
            L8:
                boolean r2 = r5.f46645c
                if (r2 == 0) goto L20
                android.util.SparseIntArray r2 = r5.f46643a
                int r2 = m39826a(r2, r6)
                if (r2 < 0) goto L20
                android.util.SparseIntArray r3 = r5.f46643a
                int r3 = r3.get(r2)
                int r4 = r5.mo39823f(r2)
                int r3 = r3 + r4
                goto L30
            L20:
                r2 = 0
                r3 = 0
            L22:
                if (r2 >= r6) goto L33
                int r4 = r5.mo39823f(r2)
                int r3 = r3 + r4
                if (r3 != r7) goto L2d
                r3 = 0
                goto L30
            L2d:
                if (r3 <= r7) goto L30
                r3 = r4
            L30:
                int r2 = r2 + 1
                goto L22
            L33:
                int r0 = r0 + r3
                if (r0 > r7) goto L37
                return r3
            L37:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup.mo39822e(int, int):int");
        }

        /* JADX INFO: renamed from: f */
        public abstract int mo39823f(int i3);

        /* JADX INFO: renamed from: g */
        public void m39830g() {
            this.f46644b.clear();
        }

        /* JADX INFO: renamed from: h */
        public void m39831h() {
            this.f46643a.clear();
        }
    }

    public GridLayoutManager(Context context, int i3) {
        super(context);
        this.f46632h = false;
        this.f46633i = -1;
        this.f46636l = new SparseIntArray();
        this.f46637m = new SparseIntArray();
        this.f46638n = new DefaultSpanSizeLookup();
        this.f46639o = new Rect();
        m39818C0(i3);
    }

    public GridLayoutManager(Context context, int i3, int i4, boolean z2) {
        super(context, i4, z2);
        this.f46632h = false;
        this.f46633i = -1;
        this.f46636l = new SparseIntArray();
        this.f46637m = new SparseIntArray();
        this.f46638n = new DefaultSpanSizeLookup();
        this.f46639o = new Rect();
        m39818C0(i3);
    }

    public GridLayoutManager(Context context, AttributeSet attributeSet, int i3, int i4) {
        super(context, attributeSet, i3, i4);
        this.f46632h = false;
        this.f46633i = -1;
        this.f46636l = new SparseIntArray();
        this.f46637m = new SparseIntArray();
        this.f46638n = new DefaultSpanSizeLookup();
        this.f46639o = new Rect();
        m39818C0(RecyclerView.LayoutManager.getProperties(context, attributeSet, i3, i4).f46802b);
    }

    /* JADX INFO: renamed from: A0 */
    private void m39802A0(View view, int i3, boolean z2) {
        int childMeasureSpec;
        int childMeasureSpec2;
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        Rect rect = layoutParams.f46806c;
        int i4 = rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
        int i5 = rect.left + rect.right + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
        int iM39819t0 = m39819t0(layoutParams.f46641g, layoutParams.f46642h);
        if (this.mOrientation == 1) {
            childMeasureSpec2 = RecyclerView.LayoutManager.getChildMeasureSpec(iM39819t0, i3, i5, ((ViewGroup.MarginLayoutParams) layoutParams).width, false);
            childMeasureSpec = RecyclerView.LayoutManager.getChildMeasureSpec(this.mOrientationHelper.mo39981o(), getHeightMode(), i4, ((ViewGroup.MarginLayoutParams) layoutParams).height, true);
        } else {
            int childMeasureSpec3 = RecyclerView.LayoutManager.getChildMeasureSpec(iM39819t0, i3, i4, ((ViewGroup.MarginLayoutParams) layoutParams).height, false);
            int childMeasureSpec4 = RecyclerView.LayoutManager.getChildMeasureSpec(this.mOrientationHelper.mo39981o(), getWidthMode(), i5, ((ViewGroup.MarginLayoutParams) layoutParams).width, true);
            childMeasureSpec = childMeasureSpec3;
            childMeasureSpec2 = childMeasureSpec4;
        }
        m39803B0(view, childMeasureSpec2, childMeasureSpec, z2);
    }

    /* JADX INFO: renamed from: B0 */
    private void m39803B0(View view, int i3, int i4, boolean z2) {
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
        if (z2 ? shouldReMeasureChild(view, i3, i4, layoutParams) : shouldMeasureChild(view, i3, i4, layoutParams)) {
            view.measure(i3, i4);
        }
    }

    /* JADX INFO: renamed from: D0 */
    private void m39804D0() {
        int height;
        int paddingTop;
        if (getOrientation() == 1) {
            height = getWidth() - getPaddingRight();
            paddingTop = getPaddingLeft();
        } else {
            height = getHeight() - getPaddingBottom();
            paddingTop = getPaddingTop();
        }
        m39807m0(height - paddingTop);
    }

    /* JADX INFO: renamed from: k0 */
    private void m39805k0(RecyclerView.Recycler recycler, RecyclerView.State state, int i3, boolean z2) {
        int i4;
        int i5;
        int i6;
        int i7 = 0;
        if (z2) {
            i5 = i3;
            i4 = 0;
            i6 = 1;
        } else {
            i4 = i3 - 1;
            i5 = -1;
            i6 = -1;
        }
        while (i4 != i5) {
            View view = this.f46635k[i4];
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            int iM39816x0 = m39816x0(recycler, state, getPosition(view));
            layoutParams.f46642h = iM39816x0;
            layoutParams.f46641g = i7;
            i7 += iM39816x0;
            i4 += i6;
        }
    }

    /* JADX INFO: renamed from: l0 */
    private void m39806l0() {
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            LayoutParams layoutParams = (LayoutParams) getChildAt(i3).getLayoutParams();
            int iM40038c = layoutParams.m40038c();
            this.f46636l.put(iM40038c, layoutParams.m39825h());
            this.f46637m.put(iM40038c, layoutParams.m39824g());
        }
    }

    /* JADX INFO: renamed from: m0 */
    private void m39807m0(int i3) {
        this.f46634j = m39808n0(this.f46634j, this.f46633i, i3);
    }

    /* JADX INFO: renamed from: n0 */
    static int[] m39808n0(int[] iArr, int i3, int i4) {
        int i5;
        if (iArr == null || iArr.length != i3 + 1 || iArr[iArr.length - 1] != i4) {
            iArr = new int[i3 + 1];
        }
        int i6 = 0;
        iArr[0] = 0;
        int i7 = i4 / i3;
        int i8 = i4 % i3;
        int i9 = 0;
        for (int i10 = 1; i10 <= i3; i10++) {
            i6 += i8;
            if (i6 <= 0 || i3 - i6 >= i8) {
                i5 = i7;
            } else {
                i5 = i7 + 1;
                i6 -= i3;
            }
            i9 += i5;
            iArr[i10] = i9;
        }
        return iArr;
    }

    /* JADX INFO: renamed from: o0 */
    private void m39809o0() {
        this.f46636l.clear();
        this.f46637m.clear();
    }

    /* JADX INFO: renamed from: p0 */
    private int m39810p0(RecyclerView.State state) {
        if (getChildCount() != 0 && state.m40113b() != 0) {
            ensureLayoutState();
            boolean zIsSmoothScrollbarEnabled = isSmoothScrollbarEnabled();
            View viewFindFirstVisibleChildClosestToStart = findFirstVisibleChildClosestToStart(!zIsSmoothScrollbarEnabled, true);
            View viewFindFirstVisibleChildClosestToEnd = findFirstVisibleChildClosestToEnd(!zIsSmoothScrollbarEnabled, true);
            if (viewFindFirstVisibleChildClosestToStart != null && viewFindFirstVisibleChildClosestToEnd != null) {
                int iM39827b = this.f46638n.m39827b(getPosition(viewFindFirstVisibleChildClosestToStart), this.f46633i);
                int iM39827b2 = this.f46638n.m39827b(getPosition(viewFindFirstVisibleChildClosestToEnd), this.f46633i);
                int iMax = this.mShouldReverseLayout ? Math.max(0, ((this.f46638n.m39827b(state.m40113b() - 1, this.f46633i) + 1) - Math.max(iM39827b, iM39827b2)) - 1) : Math.max(0, Math.min(iM39827b, iM39827b2));
                if (zIsSmoothScrollbarEnabled) {
                    return Math.round((iMax * (Math.abs(this.mOrientationHelper.mo39970d(viewFindFirstVisibleChildClosestToEnd) - this.mOrientationHelper.mo39973g(viewFindFirstVisibleChildClosestToStart)) / ((this.f46638n.m39827b(getPosition(viewFindFirstVisibleChildClosestToEnd), this.f46633i) - this.f46638n.m39827b(getPosition(viewFindFirstVisibleChildClosestToStart), this.f46633i)) + 1))) + (this.mOrientationHelper.mo39980n() - this.mOrientationHelper.mo39973g(viewFindFirstVisibleChildClosestToStart)));
                }
                return iMax;
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: q0 */
    private int m39811q0(RecyclerView.State state) {
        if (getChildCount() != 0 && state.m40113b() != 0) {
            ensureLayoutState();
            View viewFindFirstVisibleChildClosestToStart = findFirstVisibleChildClosestToStart(!isSmoothScrollbarEnabled(), true);
            View viewFindFirstVisibleChildClosestToEnd = findFirstVisibleChildClosestToEnd(!isSmoothScrollbarEnabled(), true);
            if (viewFindFirstVisibleChildClosestToStart != null && viewFindFirstVisibleChildClosestToEnd != null) {
                if (!isSmoothScrollbarEnabled()) {
                    return this.f46638n.m39827b(state.m40113b() - 1, this.f46633i) + 1;
                }
                return (int) (((this.mOrientationHelper.mo39970d(viewFindFirstVisibleChildClosestToEnd) - this.mOrientationHelper.mo39973g(viewFindFirstVisibleChildClosestToStart)) / ((this.f46638n.m39827b(getPosition(viewFindFirstVisibleChildClosestToEnd), this.f46633i) - this.f46638n.m39827b(getPosition(viewFindFirstVisibleChildClosestToStart), this.f46633i)) + 1)) * (this.f46638n.m39827b(state.m40113b() - 1, this.f46633i) + 1));
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: r0 */
    private void m39812r0(RecyclerView.Recycler recycler, RecyclerView.State state, LinearLayoutManager.AnchorInfo anchorInfo, int i3) {
        boolean z2 = i3 == 1;
        int iM39815w0 = m39815w0(recycler, state, anchorInfo.f46717b);
        if (z2) {
            while (iM39815w0 > 0) {
                int i4 = anchorInfo.f46717b;
                if (i4 <= 0) {
                    return;
                }
                int i5 = i4 - 1;
                anchorInfo.f46717b = i5;
                iM39815w0 = m39815w0(recycler, state, i5);
            }
            return;
        }
        int iM40113b = state.m40113b() - 1;
        int i6 = anchorInfo.f46717b;
        while (i6 < iM40113b) {
            int i7 = i6 + 1;
            int iM39815w1 = m39815w0(recycler, state, i7);
            if (iM39815w1 <= iM39815w0) {
                break;
            }
            i6 = i7;
            iM39815w0 = iM39815w1;
        }
        anchorInfo.f46717b = i6;
    }

    /* JADX INFO: renamed from: s0 */
    private void m39813s0() {
        View[] viewArr = this.f46635k;
        if (viewArr == null || viewArr.length != this.f46633i) {
            this.f46635k = new View[this.f46633i];
        }
    }

    /* JADX INFO: renamed from: v0 */
    private int m39814v0(RecyclerView.Recycler recycler, RecyclerView.State state, int i3) {
        if (!state.m40116e()) {
            return this.f46638n.m39827b(i3, this.f46633i);
        }
        int iM40083f = recycler.m40083f(i3);
        if (iM40083f != -1) {
            return this.f46638n.m39827b(iM40083f, this.f46633i);
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. " + i3);
        return 0;
    }

    /* JADX INFO: renamed from: w0 */
    private int m39815w0(RecyclerView.Recycler recycler, RecyclerView.State state, int i3) {
        if (!state.m40116e()) {
            return this.f46638n.m39828c(i3, this.f46633i);
        }
        int i4 = this.f46637m.get(i3, -1);
        if (i4 != -1) {
            return i4;
        }
        int iM40083f = recycler.m40083f(i3);
        if (iM40083f != -1) {
            return this.f46638n.m39828c(iM40083f, this.f46633i);
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:" + i3);
        return 0;
    }

    /* JADX INFO: renamed from: x0 */
    private int m39816x0(RecyclerView.Recycler recycler, RecyclerView.State state, int i3) {
        if (!state.m40116e()) {
            return this.f46638n.mo39823f(i3);
        }
        int i4 = this.f46636l.get(i3, -1);
        if (i4 != -1) {
            return i4;
        }
        int iM40083f = recycler.m40083f(i3);
        if (iM40083f != -1) {
            return this.f46638n.mo39823f(iM40083f);
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:" + i3);
        return 1;
    }

    /* JADX INFO: renamed from: z0 */
    private void m39817z0(float f3, int i3) {
        m39807m0(Math.max(Math.round(f3 * this.f46633i), i3));
    }

    /* JADX INFO: renamed from: C0 */
    public void m39818C0(int i3) {
        if (i3 == this.f46633i) {
            return;
        }
        this.f46632h = true;
        if (i3 >= 1) {
            this.f46633i = i3;
            this.f46638n.m39831h();
            requestLayout();
        } else {
            throw new IllegalArgumentException("Span count should be at least 1. Provided " + i3);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean checkLayoutParams(RecyclerView.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    void collectPrefetchPositionsForLayoutState(RecyclerView.State state, LinearLayoutManager.LayoutState layoutState, RecyclerView.LayoutManager.LayoutPrefetchRegistry layoutPrefetchRegistry) {
        int iMo39823f = this.f46633i;
        for (int i3 = 0; i3 < this.f46633i && layoutState.m39931c(state) && iMo39823f > 0; i3++) {
            int i4 = layoutState.f46728d;
            layoutPrefetchRegistry.mo39796a(i4, Math.max(0, layoutState.f46731g));
            iMo39823f -= this.f46638n.mo39823f(i4);
            layoutState.f46728d += layoutState.f46729e;
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeHorizontalScrollOffset(RecyclerView.State state) {
        return this.f46640p ? m39810p0(state) : super.computeHorizontalScrollOffset(state);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeHorizontalScrollRange(RecyclerView.State state) {
        return this.f46640p ? m39811q0(state) : super.computeHorizontalScrollRange(state);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeVerticalScrollOffset(RecyclerView.State state) {
        return this.f46640p ? m39810p0(state) : super.computeVerticalScrollOffset(state);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeVerticalScrollRange(RecyclerView.State state) {
        return this.f46640p ? m39811q0(state) : super.computeVerticalScrollRange(state);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    View findReferenceChild(RecyclerView.Recycler recycler, RecyclerView.State state, boolean z2, boolean z3) {
        int i3;
        int childCount;
        int childCount2 = getChildCount();
        int i4 = 1;
        if (z3) {
            childCount = getChildCount() - 1;
            i3 = -1;
            i4 = -1;
        } else {
            i3 = childCount2;
            childCount = 0;
        }
        int iM40113b = state.m40113b();
        ensureLayoutState();
        int iMo39980n = this.mOrientationHelper.mo39980n();
        int iMo39975i = this.mOrientationHelper.mo39975i();
        View view = null;
        View view2 = null;
        while (childCount != i3) {
            View childAt = getChildAt(childCount);
            int position = getPosition(childAt);
            if (position >= 0 && position < iM40113b && m39815w0(recycler, state, position) == 0) {
                if (((RecyclerView.LayoutParams) childAt.getLayoutParams()).m40040e()) {
                    if (view2 == null) {
                        view2 = childAt;
                    }
                } else {
                    if (this.mOrientationHelper.mo39973g(childAt) < iMo39975i && this.mOrientationHelper.mo39970d(childAt) >= iMo39980n) {
                        return childAt;
                    }
                    if (view == null) {
                        view = childAt;
                    }
                }
            }
            childCount += i4;
        }
        return view != null ? view : view2;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public RecyclerView.LayoutParams generateDefaultLayoutParams() {
        return this.mOrientation == 0 ? new LayoutParams(-2, -1) : new LayoutParams(-1, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public RecyclerView.LayoutParams generateLayoutParams(Context context, AttributeSet attributeSet) {
        return new LayoutParams(context, attributeSet);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public RecyclerView.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new LayoutParams((ViewGroup.MarginLayoutParams) layoutParams) : new LayoutParams(layoutParams);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int getColumnCountForAccessibility(RecyclerView.Recycler recycler, RecyclerView.State state) {
        if (this.mOrientation == 1) {
            return this.f46633i;
        }
        if (state.m40113b() < 1) {
            return 0;
        }
        return m39814v0(recycler, state, state.m40113b() - 1) + 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int getRowCountForAccessibility(RecyclerView.Recycler recycler, RecyclerView.State state) {
        if (this.mOrientation == 0) {
            return this.f46633i;
        }
        if (state.m40113b() < 1) {
            return 0;
        }
        return m39814v0(recycler, state, state.m40113b() - 1) + 1;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    void layoutChunk(RecyclerView.Recycler recycler, RecyclerView.State state, LinearLayoutManager.LayoutState layoutState, LinearLayoutManager.LayoutChunkResult layoutChunkResult) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int iMo39972f;
        int i8;
        int iMo39972f2;
        int iMo39972f3;
        int i9;
        int childMeasureSpec;
        int childMeasureSpec2;
        View viewM39932d;
        int iMo39979m = this.mOrientationHelper.mo39979m();
        boolean z2 = iMo39979m != 1073741824;
        int i10 = getChildCount() > 0 ? this.f46634j[this.f46633i] : 0;
        if (z2) {
            m39804D0();
        }
        boolean z3 = layoutState.f46729e == 1;
        int iM39815w0 = this.f46633i;
        if (!z3) {
            iM39815w0 = m39815w0(recycler, state, layoutState.f46728d) + m39816x0(recycler, state, layoutState.f46728d);
        }
        int i11 = 0;
        while (i11 < this.f46633i && layoutState.m39931c(state) && iM39815w0 > 0) {
            int i12 = layoutState.f46728d;
            int iM39816x0 = m39816x0(recycler, state, i12);
            if (iM39816x0 > this.f46633i) {
                throw new IllegalArgumentException("Item at position " + i12 + " requires " + iM39816x0 + " spans but GridLayoutManager has only " + this.f46633i + " spans.");
            }
            iM39815w0 -= iM39816x0;
            if (iM39815w0 < 0 || (viewM39932d = layoutState.m39932d(recycler)) == null) {
                break;
            }
            this.f46635k[i11] = viewM39932d;
            i11++;
        }
        if (i11 == 0) {
            layoutChunkResult.f46722b = true;
            return;
        }
        m39805k0(recycler, state, i11, z3);
        float f3 = 0.0f;
        int i13 = 0;
        for (int i14 = 0; i14 < i11; i14++) {
            View view = this.f46635k[i14];
            if (layoutState.f46736l == null) {
                if (z3) {
                    addView(view);
                } else {
                    addView(view, 0);
                }
            } else if (z3) {
                addDisappearingView(view);
            } else {
                addDisappearingView(view, 0);
            }
            calculateItemDecorationsForChild(view, this.f46639o);
            m39802A0(view, iMo39979m, false);
            int iMo39971e = this.mOrientationHelper.mo39971e(view);
            if (iMo39971e > i13) {
                i13 = iMo39971e;
            }
            float fMo39972f = (this.mOrientationHelper.mo39972f(view) * 1.0f) / ((LayoutParams) view.getLayoutParams()).f46642h;
            if (fMo39972f > f3) {
                f3 = fMo39972f;
            }
        }
        if (z2) {
            m39817z0(f3, i10);
            i13 = 0;
            for (int i15 = 0; i15 < i11; i15++) {
                View view2 = this.f46635k[i15];
                m39802A0(view2, 1073741824, true);
                int iMo39971e2 = this.mOrientationHelper.mo39971e(view2);
                if (iMo39971e2 > i13) {
                    i13 = iMo39971e2;
                }
            }
        }
        for (int i16 = 0; i16 < i11; i16++) {
            View view3 = this.f46635k[i16];
            if (this.mOrientationHelper.mo39971e(view3) != i13) {
                LayoutParams layoutParams = (LayoutParams) view3.getLayoutParams();
                Rect rect = layoutParams.f46806c;
                int i17 = rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
                int i18 = rect.left + rect.right + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
                int iM39819t0 = m39819t0(layoutParams.f46641g, layoutParams.f46642h);
                if (this.mOrientation == 1) {
                    childMeasureSpec2 = RecyclerView.LayoutManager.getChildMeasureSpec(iM39819t0, 1073741824, i18, ((ViewGroup.MarginLayoutParams) layoutParams).width, false);
                    childMeasureSpec = View.MeasureSpec.makeMeasureSpec(i13 - i17, 1073741824);
                } else {
                    int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i13 - i18, 1073741824);
                    childMeasureSpec = RecyclerView.LayoutManager.getChildMeasureSpec(iM39819t0, 1073741824, i17, ((ViewGroup.MarginLayoutParams) layoutParams).height, false);
                    childMeasureSpec2 = iMakeMeasureSpec;
                }
                m39803B0(view3, childMeasureSpec2, childMeasureSpec, true);
            }
        }
        layoutChunkResult.f46721a = i13;
        if (this.mOrientation == 1) {
            if (layoutState.f46730f == -1) {
                iMo39972f = layoutState.f46726b;
                i9 = iMo39972f - i13;
            } else {
                i9 = layoutState.f46726b;
                iMo39972f = i9 + i13;
            }
            i6 = i9;
            i7 = 0;
            i5 = 0;
        } else {
            if (layoutState.f46730f == -1) {
                i4 = layoutState.f46726b;
                i3 = i4 - i13;
            } else {
                i3 = layoutState.f46726b;
                i4 = i3 + i13;
            }
            i5 = i3;
            i6 = 0;
            i7 = i4;
            iMo39972f = 0;
        }
        int i19 = 0;
        while (i19 < i11) {
            View view4 = this.f46635k[i19];
            LayoutParams layoutParams2 = (LayoutParams) view4.getLayoutParams();
            if (this.mOrientation == 1) {
                if (isLayoutRTL()) {
                    int paddingLeft = getPaddingLeft() + this.f46634j[this.f46633i - layoutParams2.f46641g];
                    iMo39972f2 = paddingLeft;
                    iMo39972f3 = paddingLeft - this.mOrientationHelper.mo39972f(view4);
                } else {
                    int paddingLeft2 = getPaddingLeft() + this.f46634j[layoutParams2.f46641g];
                    iMo39972f3 = paddingLeft2;
                    iMo39972f2 = this.mOrientationHelper.mo39972f(view4) + paddingLeft2;
                }
                i8 = i6;
            } else {
                int paddingTop = getPaddingTop() + this.f46634j[layoutParams2.f46641g];
                i8 = paddingTop;
                iMo39972f2 = i7;
                iMo39972f3 = i5;
                iMo39972f = this.mOrientationHelper.mo39972f(view4) + paddingTop;
            }
            layoutDecoratedWithMargins(view4, iMo39972f3, i8, iMo39972f2, iMo39972f);
            if (layoutParams2.m40040e() || layoutParams2.m40039d()) {
                layoutChunkResult.f46723c = true;
            }
            layoutChunkResult.f46724d |= view4.hasFocusable();
            i19++;
            iMo39972f = iMo39972f;
            i7 = iMo39972f2;
            i5 = iMo39972f3;
            i6 = i8;
        }
        Arrays.fill(this.f46635k, (Object) null);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    void onAnchorReady(RecyclerView.Recycler recycler, RecyclerView.State state, LinearLayoutManager.AnchorInfo anchorInfo, int i3) {
        super.onAnchorReady(recycler, state, anchorInfo, i3);
        m39804D0();
        if (state.m40113b() > 0 && !state.m40116e()) {
            m39812r0(recycler, state, anchorInfo, i3);
        }
        m39813s0();
    }

    /* JADX WARN: Code duplicated, block: B:72:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:73:0x010f  */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00d1, code lost:
    
        if (r13 == (r2 > r15)) goto L47;
     */
    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public View onFocusSearchFailed(View view, int i3, RecyclerView.Recycler recycler, RecyclerView.State state) {
        int childCount;
        int childCount2;
        int i4;
        View view2;
        View view3;
        int i5;
        int i6;
        int i7;
        int i8;
        RecyclerView.Recycler recycler2 = recycler;
        RecyclerView.State state2 = state;
        View viewFindContainingItemView = findContainingItemView(view);
        View view4 = null;
        if (viewFindContainingItemView == null) {
            return null;
        }
        LayoutParams layoutParams = (LayoutParams) viewFindContainingItemView.getLayoutParams();
        int i9 = layoutParams.f46641g;
        int i10 = layoutParams.f46642h + i9;
        if (super.onFocusSearchFailed(view, i3, recycler, state) == null) {
            return null;
        }
        if ((convertFocusDirectionToLayoutDirection(i3) == 1) != this.mShouldReverseLayout) {
            childCount2 = getChildCount() - 1;
            childCount = -1;
            i4 = -1;
        } else {
            childCount = getChildCount();
            childCount2 = 0;
            i4 = 1;
        }
        boolean z2 = this.mOrientation == 1 && isLayoutRTL();
        int iM39814v0 = m39814v0(recycler2, state2, childCount2);
        int i11 = childCount2;
        int iMin = 0;
        int i12 = -1;
        int i13 = -1;
        int iMin2 = 0;
        View view5 = null;
        while (i11 != childCount) {
            int iM39814v1 = m39814v0(recycler2, state2, i11);
            View childAt = getChildAt(i11);
            if (childAt == viewFindContainingItemView) {
                break;
            }
            if (!childAt.hasFocusable() || iM39814v1 == iM39814v0) {
                LayoutParams layoutParams2 = (LayoutParams) childAt.getLayoutParams();
                int i14 = layoutParams2.f46641g;
                view2 = viewFindContainingItemView;
                int i15 = layoutParams2.f46642h + i14;
                if (childAt.hasFocusable() && i14 == i9 && i15 == i10) {
                    return childAt;
                }
                if (!(childAt.hasFocusable() && view4 == null) && (childAt.hasFocusable() || view5 != null)) {
                    view3 = view5;
                    int iMin3 = Math.min(i15, i10) - Math.max(i14, i9);
                    if (!childAt.hasFocusable()) {
                        if (view4 == null) {
                            i5 = iMin;
                            i6 = childCount;
                            if (isViewPartiallyVisible(childAt, false, true)) {
                                i7 = iMin2;
                                if (iMin3 > i7) {
                                    i8 = i13;
                                } else if (iMin3 == i7) {
                                    i8 = i13;
                                    if (z2 == (i14 > i8)) {
                                    }
                                    i11 += i4;
                                    recycler2 = recycler;
                                    state2 = state;
                                    viewFindContainingItemView = view2;
                                    childCount = i6;
                                } else {
                                    i8 = i13;
                                }
                                if (childAt.hasFocusable()) {
                                    i12 = layoutParams2.f46641g;
                                    i13 = i8;
                                    iMin2 = i7;
                                    view5 = view3;
                                    view4 = childAt;
                                    iMin = Math.min(i15, i10) - Math.max(i14, i9);
                                } else {
                                    int i16 = layoutParams2.f46641g;
                                    iMin2 = Math.min(i15, i10) - Math.max(i14, i9);
                                    i13 = i16;
                                    iMin = i5;
                                    view5 = childAt;
                                }
                                i11 += i4;
                                recycler2 = recycler;
                                state2 = state;
                                viewFindContainingItemView = view2;
                                childCount = i6;
                            }
                            i13 = i8;
                            iMin2 = i7;
                            iMin = i5;
                            view5 = view3;
                            i11 += i4;
                            recycler2 = recycler;
                            state2 = state;
                            viewFindContainingItemView = view2;
                            childCount = i6;
                        }
                        i8 = i13;
                        i7 = iMin2;
                        i13 = i8;
                        iMin2 = i7;
                        iMin = i5;
                        view5 = view3;
                        i11 += i4;
                        recycler2 = recycler;
                        state2 = state;
                        viewFindContainingItemView = view2;
                        childCount = i6;
                    } else if (iMin3 <= iMin) {
                        if (iMin3 == iMin) {
                        }
                    }
                } else {
                    view3 = view5;
                }
                i5 = iMin;
                i6 = childCount;
                i8 = i13;
                i7 = iMin2;
                if (childAt.hasFocusable()) {
                    i12 = layoutParams2.f46641g;
                    i13 = i8;
                    iMin2 = i7;
                    view5 = view3;
                    view4 = childAt;
                    iMin = Math.min(i15, i10) - Math.max(i14, i9);
                } else {
                    int i17 = layoutParams2.f46641g;
                    iMin2 = Math.min(i15, i10) - Math.max(i14, i9);
                    i13 = i17;
                    iMin = i5;
                    view5 = childAt;
                }
                i11 += i4;
                recycler2 = recycler;
                state2 = state;
                viewFindContainingItemView = view2;
                childCount = i6;
            } else {
                if (view4 != null) {
                    break;
                }
                view2 = viewFindContainingItemView;
                view3 = view5;
            }
            i5 = iMin;
            i6 = childCount;
            i8 = i13;
            i7 = iMin2;
            i13 = i8;
            iMin2 = i7;
            iMin = i5;
            view5 = view3;
            i11 += i4;
            recycler2 = recycler;
            state2 = state;
            viewFindContainingItemView = view2;
            childCount = i6;
        }
        return view4 != null ? view4 : view5;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onInitializeAccessibilityNodeInfo(RecyclerView.Recycler recycler, RecyclerView.State state, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        super.onInitializeAccessibilityNodeInfo(recycler, state, accessibilityNodeInfoCompat);
        accessibilityNodeInfoCompat.m28383p0(GridView.class.getName());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onInitializeAccessibilityNodeInfoForItem(RecyclerView.Recycler recycler, RecyclerView.State state, View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof LayoutParams)) {
            super.onInitializeAccessibilityNodeInfoForItem(view, accessibilityNodeInfoCompat);
            return;
        }
        LayoutParams layoutParams2 = (LayoutParams) layoutParams;
        int iM39814v0 = m39814v0(recycler, state, layoutParams2.m40038c());
        if (this.mOrientation == 0) {
            accessibilityNodeInfoCompat.m28388s0(AccessibilityNodeInfoCompat.CollectionItemInfoCompat.m28434a(layoutParams2.m39824g(), layoutParams2.m39825h(), iM39814v0, 1, false, false));
        } else {
            accessibilityNodeInfoCompat.m28388s0(AccessibilityNodeInfoCompat.CollectionItemInfoCompat.m28434a(iM39814v0, 1, layoutParams2.m39824g(), layoutParams2.m39825h(), false, false));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onItemsAdded(RecyclerView recyclerView, int i3, int i4) {
        this.f46638n.m39831h();
        this.f46638n.m39830g();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onItemsChanged(RecyclerView recyclerView) {
        this.f46638n.m39831h();
        this.f46638n.m39830g();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onItemsMoved(RecyclerView recyclerView, int i3, int i4, int i5) {
        this.f46638n.m39831h();
        this.f46638n.m39830g();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onItemsRemoved(RecyclerView recyclerView, int i3, int i4) {
        this.f46638n.m39831h();
        this.f46638n.m39830g();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onItemsUpdated(RecyclerView recyclerView, int i3, int i4, Object obj) {
        this.f46638n.m39831h();
        this.f46638n.m39830g();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) {
        if (state.m40116e()) {
            m39806l0();
        }
        super.onLayoutChildren(recycler, state);
        m39809o0();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onLayoutCompleted(RecyclerView.State state) {
        super.onLayoutCompleted(state);
        this.f46632h = false;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int scrollHorizontallyBy(int i3, RecyclerView.Recycler recycler, RecyclerView.State state) {
        m39804D0();
        m39813s0();
        return super.scrollHorizontallyBy(i3, recycler, state);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int scrollVerticallyBy(int i3, RecyclerView.Recycler recycler, RecyclerView.State state) {
        m39804D0();
        m39813s0();
        return super.scrollVerticallyBy(i3, recycler, state);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void setMeasuredDimension(Rect rect, int i3, int i4) {
        int iChooseSize;
        int iChooseSize2;
        if (this.f46634j == null) {
            super.setMeasuredDimension(rect, i3, i4);
        }
        int paddingLeft = getPaddingLeft() + getPaddingRight();
        int paddingTop = getPaddingTop() + getPaddingBottom();
        if (this.mOrientation == 1) {
            iChooseSize2 = RecyclerView.LayoutManager.chooseSize(i4, rect.height() + paddingTop, getMinimumHeight());
            int[] iArr = this.f46634j;
            iChooseSize = RecyclerView.LayoutManager.chooseSize(i3, iArr[iArr.length - 1] + paddingLeft, getMinimumWidth());
        } else {
            iChooseSize = RecyclerView.LayoutManager.chooseSize(i3, rect.width() + paddingLeft, getMinimumWidth());
            int[] iArr2 = this.f46634j;
            iChooseSize2 = RecyclerView.LayoutManager.chooseSize(i4, iArr2[iArr2.length - 1] + paddingTop, getMinimumHeight());
        }
        setMeasuredDimension(iChooseSize, iChooseSize2);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public void setStackFromEnd(boolean z2) {
        if (z2) {
            throw new UnsupportedOperationException("GridLayoutManager does not support stack from end. Consider using reverse layout");
        }
        super.setStackFromEnd(false);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean supportsPredictiveItemAnimations() {
        return this.mPendingSavedState == null && !this.f46632h;
    }

    /* JADX INFO: renamed from: t0 */
    int m39819t0(int i3, int i4) {
        if (this.mOrientation != 1 || !isLayoutRTL()) {
            int[] iArr = this.f46634j;
            return iArr[i4 + i3] - iArr[i3];
        }
        int[] iArr2 = this.f46634j;
        int i5 = this.f46633i;
        return iArr2[i5 - i3] - iArr2[(i5 - i3) - i4];
    }

    /* JADX INFO: renamed from: u0 */
    public int m39820u0() {
        return this.f46633i;
    }

    /* JADX INFO: renamed from: y0 */
    public SpanSizeLookup m39821y0() {
        return this.f46638n;
    }
}
