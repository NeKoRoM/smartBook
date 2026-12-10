package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import androidx.core.os.TraceCompat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes10.dex */
final class GapWorker implements Runnable {

    /* JADX INFO: renamed from: g */
    static final ThreadLocal f46617g = new ThreadLocal();

    /* JADX INFO: renamed from: h */
    static Comparator f46618h = new Comparator<Task>() { // from class: androidx.recyclerview.widget.GapWorker.1
        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(Task task, Task task2) {
            RecyclerView recyclerView = task.f46630d;
            if ((recyclerView == null) != (task2.f46630d == null)) {
                return recyclerView == null ? 1 : -1;
            }
            boolean z2 = task.f46627a;
            if (z2 != task2.f46627a) {
                return z2 ? -1 : 1;
            }
            int i3 = task2.f46628b - task.f46628b;
            if (i3 != 0) {
                return i3;
            }
            int i4 = task.f46629c - task2.f46629c;
            if (i4 != 0) {
                return i4;
            }
            return 0;
        }
    };

    /* JADX INFO: renamed from: c */
    long f46620c;

    /* JADX INFO: renamed from: d */
    long f46621d;

    /* JADX INFO: renamed from: b */
    ArrayList f46619b = new ArrayList();

    /* JADX INFO: renamed from: f */
    private ArrayList f46622f = new ArrayList();

    /* JADX INFO: loaded from: classes13.dex */
    @SuppressLint({"VisibleForTests"})
    static class LayoutPrefetchRegistryImpl implements RecyclerView.LayoutManager.LayoutPrefetchRegistry {

        /* JADX INFO: renamed from: a */
        int f46623a;

        /* JADX INFO: renamed from: b */
        int f46624b;

        /* JADX INFO: renamed from: c */
        int[] f46625c;

        /* JADX INFO: renamed from: d */
        int f46626d;

        LayoutPrefetchRegistryImpl() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager.LayoutPrefetchRegistry
        /* JADX INFO: renamed from: a */
        public void mo39796a(int i3, int i4) {
            if (i3 < 0) {
                throw new IllegalArgumentException("Layout positions must be non-negative");
            }
            if (i4 < 0) {
                throw new IllegalArgumentException("Pixel distance must be non-negative");
            }
            int i5 = this.f46626d;
            int i6 = i5 * 2;
            int[] iArr = this.f46625c;
            if (iArr == null) {
                int[] iArr2 = new int[4];
                this.f46625c = iArr2;
                Arrays.fill(iArr2, -1);
            } else if (i6 >= iArr.length) {
                int[] iArr3 = new int[i5 * 4];
                this.f46625c = iArr3;
                System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
            }
            int[] iArr4 = this.f46625c;
            iArr4[i6] = i3;
            iArr4[i6 + 1] = i4;
            this.f46626d++;
        }

        /* JADX INFO: renamed from: b */
        void m39797b() {
            int[] iArr = this.f46625c;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            this.f46626d = 0;
        }

        /* JADX INFO: renamed from: c */
        void m39798c(RecyclerView recyclerView, boolean z2) {
            this.f46626d = 0;
            int[] iArr = this.f46625c;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            RecyclerView.LayoutManager layoutManager = recyclerView.mLayout;
            if (recyclerView.mAdapter == null || layoutManager == null || !layoutManager.isItemPrefetchEnabled()) {
                return;
            }
            if (z2) {
                if (!recyclerView.mAdapterHelper.m39562p()) {
                    layoutManager.collectInitialPrefetchPositions(recyclerView.mAdapter.getItemCount(), this);
                }
            } else if (!recyclerView.hasPendingAdapterUpdates()) {
                layoutManager.collectAdjacentPrefetchPositions(this.f46623a, this.f46624b, recyclerView.mState, this);
            }
            int i3 = this.f46626d;
            if (i3 > layoutManager.mPrefetchMaxCountObserved) {
                layoutManager.mPrefetchMaxCountObserved = i3;
                layoutManager.mPrefetchMaxObservedInInitialPrefetch = z2;
                recyclerView.mRecycler.m40076P();
            }
        }

        /* JADX INFO: renamed from: d */
        boolean m39799d(int i3) {
            if (this.f46625c != null) {
                int i4 = this.f46626d * 2;
                for (int i5 = 0; i5 < i4; i5 += 2) {
                    if (this.f46625c[i5] == i3) {
                        return true;
                    }
                }
            }
            return false;
        }

        /* JADX INFO: renamed from: e */
        void m39800e(int i3, int i4) {
            this.f46623a = i3;
            this.f46624b = i4;
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    static class Task {

        /* JADX INFO: renamed from: a */
        public boolean f46627a;

        /* JADX INFO: renamed from: b */
        public int f46628b;

        /* JADX INFO: renamed from: c */
        public int f46629c;

        /* JADX INFO: renamed from: d */
        public RecyclerView f46630d;

        /* JADX INFO: renamed from: e */
        public int f46631e;

        Task() {
        }

        /* JADX INFO: renamed from: a */
        public void m39801a() {
            this.f46627a = false;
            this.f46628b = 0;
            this.f46629c = 0;
            this.f46630d = null;
            this.f46631e = 0;
        }
    }

    GapWorker() {
    }

    /* JADX INFO: renamed from: b */
    private void m39785b() {
        Task task;
        int size = this.f46619b.size();
        int i3 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            RecyclerView recyclerView = (RecyclerView) this.f46619b.get(i4);
            if (recyclerView.getWindowVisibility() == 0) {
                recyclerView.mPrefetchRegistry.m39798c(recyclerView, false);
                i3 += recyclerView.mPrefetchRegistry.f46626d;
            }
        }
        this.f46622f.ensureCapacity(i3);
        int i5 = 0;
        for (int i6 = 0; i6 < size; i6++) {
            RecyclerView recyclerView2 = (RecyclerView) this.f46619b.get(i6);
            if (recyclerView2.getWindowVisibility() == 0) {
                LayoutPrefetchRegistryImpl layoutPrefetchRegistryImpl = recyclerView2.mPrefetchRegistry;
                int iAbs = Math.abs(layoutPrefetchRegistryImpl.f46623a) + Math.abs(layoutPrefetchRegistryImpl.f46624b);
                for (int i7 = 0; i7 < layoutPrefetchRegistryImpl.f46626d * 2; i7 += 2) {
                    if (i5 >= this.f46622f.size()) {
                        task = new Task();
                        this.f46622f.add(task);
                    } else {
                        task = (Task) this.f46622f.get(i5);
                    }
                    int[] iArr = layoutPrefetchRegistryImpl.f46625c;
                    int i8 = iArr[i7 + 1];
                    task.f46627a = i8 <= iAbs;
                    task.f46628b = iAbs;
                    task.f46629c = i8;
                    task.f46630d = recyclerView2;
                    task.f46631e = iArr[i7];
                    i5++;
                }
            }
        }
        Collections.sort(this.f46622f, f46618h);
    }

    /* JADX INFO: renamed from: c */
    private void m39786c(Task task, long j3) {
        RecyclerView.ViewHolder viewHolderM39790i = m39790i(task.f46630d, task.f46631e, task.f46627a ? Long.MAX_VALUE : j3);
        if (viewHolderM39790i == null || viewHolderM39790i.mNestedRecyclerView == null || !viewHolderM39790i.isBound() || viewHolderM39790i.isInvalid()) {
            return;
        }
        m39789h(viewHolderM39790i.mNestedRecyclerView.get(), j3);
    }

    /* JADX INFO: renamed from: d */
    private void m39787d(long j3) {
        for (int i3 = 0; i3 < this.f46622f.size(); i3++) {
            Task task = (Task) this.f46622f.get(i3);
            if (task.f46630d == null) {
                return;
            }
            m39786c(task, j3);
            task.m39801a();
        }
    }

    /* JADX INFO: renamed from: e */
    static boolean m39788e(RecyclerView recyclerView, int i3) {
        int iM39637j = recyclerView.mChildHelper.m39637j();
        for (int i4 = 0; i4 < iM39637j; i4++) {
            RecyclerView.ViewHolder childViewHolderInt = RecyclerView.getChildViewHolderInt(recyclerView.mChildHelper.m39636i(i4));
            if (childViewHolderInt.mPosition == i3 && !childViewHolderInt.isInvalid()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: h */
    private void m39789h(RecyclerView recyclerView, long j3) {
        if (recyclerView == null) {
            return;
        }
        if (recyclerView.mDataSetHasChangedAfterLayout && recyclerView.mChildHelper.m39637j() != 0) {
            recyclerView.removeAndRecycleViews();
        }
        LayoutPrefetchRegistryImpl layoutPrefetchRegistryImpl = recyclerView.mPrefetchRegistry;
        layoutPrefetchRegistryImpl.m39798c(recyclerView, true);
        if (layoutPrefetchRegistryImpl.f46626d != 0) {
            try {
                TraceCompat.m27476a("RV Nested Prefetch");
                recyclerView.mState.m40117f(recyclerView.mAdapter);
                for (int i3 = 0; i3 < layoutPrefetchRegistryImpl.f46626d * 2; i3 += 2) {
                    m39790i(recyclerView, layoutPrefetchRegistryImpl.f46625c[i3], j3);
                }
                TraceCompat.m27477b();
            } catch (Throwable th) {
                TraceCompat.m27477b();
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: i */
    private RecyclerView.ViewHolder m39790i(RecyclerView recyclerView, int i3, long j3) {
        if (m39788e(recyclerView, i3)) {
            return null;
        }
        RecyclerView.Recycler recycler = recyclerView.mRecycler;
        try {
            recyclerView.onEnterLayoutOrScroll();
            RecyclerView.ViewHolder viewHolderM40074N = recycler.m40074N(i3, false, j3);
            if (viewHolderM40074N != null) {
                if (!viewHolderM40074N.isBound() || viewHolderM40074N.isInvalid()) {
                    recycler.m40079a(viewHolderM40074N, false);
                } else {
                    recycler.m40068G(viewHolderM40074N.itemView);
                }
            }
            return viewHolderM40074N;
        } finally {
            recyclerView.onExitLayoutOrScroll(false);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m39791a(RecyclerView recyclerView) {
        if (RecyclerView.sDebugAssertionsEnabled && this.f46619b.contains(recyclerView)) {
            throw new IllegalStateException("RecyclerView already present in worker list!");
        }
        this.f46619b.add(recyclerView);
    }

    /* JADX INFO: renamed from: f */
    void m39792f(RecyclerView recyclerView, int i3, int i4) {
        if (recyclerView.isAttachedToWindow()) {
            if (RecyclerView.sDebugAssertionsEnabled && !this.f46619b.contains(recyclerView)) {
                throw new IllegalStateException("attempting to post unregistered view!");
            }
            if (this.f46620c == 0) {
                this.f46620c = recyclerView.getNanoTime();
                recyclerView.post(this);
            }
        }
        recyclerView.mPrefetchRegistry.m39800e(i3, i4);
    }

    /* JADX INFO: renamed from: g */
    void m39793g(long j3) {
        m39785b();
        m39787d(j3);
    }

    /* JADX INFO: renamed from: j */
    public void m39794j(RecyclerView recyclerView) {
        boolean zRemove = this.f46619b.remove(recyclerView);
        if (RecyclerView.sDebugAssertionsEnabled && !zRemove) {
            throw new IllegalStateException("RecyclerView removal failed!");
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            TraceCompat.m27476a("RV Prefetch");
            if (!this.f46619b.isEmpty()) {
                int size = this.f46619b.size();
                long jMax = 0;
                for (int i3 = 0; i3 < size; i3++) {
                    RecyclerView recyclerView = (RecyclerView) this.f46619b.get(i3);
                    if (recyclerView.getWindowVisibility() == 0) {
                        jMax = Math.max(recyclerView.getDrawingTime(), jMax);
                    }
                }
                if (jMax != 0) {
                    m39793g(TimeUnit.MILLISECONDS.toNanos(jMax) + this.f46621d);
                }
            }
        } finally {
            this.f46620c = 0L;
            TraceCompat.m27477b();
        }
    }
}
