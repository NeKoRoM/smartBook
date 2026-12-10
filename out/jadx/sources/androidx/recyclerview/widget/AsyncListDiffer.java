package androidx.recyclerview.widget;

import android.os.Handler;
import android.os.Looper;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
public class AsyncListDiffer<T> {

    /* JADX INFO: renamed from: h */
    private static final Executor f46427h = new MainThreadExecutor();

    /* JADX INFO: renamed from: a */
    private final ListUpdateCallback f46428a;

    /* JADX INFO: renamed from: b */
    final AsyncDifferConfig f46429b;

    /* JADX INFO: renamed from: c */
    Executor f46430c;

    /* JADX INFO: renamed from: e */
    private List f46432e;

    /* JADX INFO: renamed from: g */
    int f46434g;

    /* JADX INFO: renamed from: d */
    private final List f46431d = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: f */
    private List f46433f = Collections.emptyList();

    /* JADX INFO: loaded from: classes9.dex */
    public interface ListListener<T> {
        /* JADX INFO: renamed from: a */
        void mo39599a(List list, List list2);
    }

    /* JADX INFO: loaded from: classes9.dex */
    private static class MainThreadExecutor implements Executor {

        /* JADX INFO: renamed from: b */
        final Handler f46443b = new Handler(Looper.getMainLooper());

        MainThreadExecutor() {
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            this.f46443b.post(runnable);
        }
    }

    public AsyncListDiffer(ListUpdateCallback listUpdateCallback, AsyncDifferConfig asyncDifferConfig) {
        this.f46428a = listUpdateCallback;
        this.f46429b = asyncDifferConfig;
        if (asyncDifferConfig.m39586c() != null) {
            this.f46430c = asyncDifferConfig.m39586c();
        } else {
            this.f46430c = f46427h;
        }
    }

    /* JADX INFO: renamed from: d */
    private void m39588d(List list, Runnable runnable) {
        Iterator it = this.f46431d.iterator();
        while (it.hasNext()) {
            ((ListListener) it.next()).mo39599a(list, this.f46433f);
        }
        if (runnable != null) {
            runnable.run();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m39589a(ListListener listListener) {
        this.f46431d.add(listListener);
    }

    /* JADX INFO: renamed from: b */
    public List m39590b() {
        return this.f46433f;
    }

    /* JADX INFO: renamed from: c */
    void m39591c(List list, DiffUtil.DiffResult diffResult, Runnable runnable) {
        List list2 = this.f46433f;
        this.f46432e = list;
        this.f46433f = Collections.unmodifiableList(list);
        diffResult.m39725b(this.f46428a);
        m39588d(list2, runnable);
    }

    /* JADX INFO: renamed from: e */
    public void m39592e(List list) {
        m39593f(list, null);
    }

    /* JADX INFO: renamed from: f */
    public void m39593f(final List list, final Runnable runnable) {
        final int i3 = this.f46434g + 1;
        this.f46434g = i3;
        final List list2 = this.f46432e;
        if (list == list2) {
            if (runnable != null) {
                runnable.run();
                return;
            }
            return;
        }
        List list3 = this.f46433f;
        if (list == null) {
            int size = list2.size();
            this.f46432e = null;
            this.f46433f = Collections.emptyList();
            this.f46428a.mo39582c(0, size);
            m39588d(list3, runnable);
            return;
        }
        if (list2 != null) {
            this.f46429b.m39584a().execute(new Runnable() { // from class: androidx.recyclerview.widget.AsyncListDiffer.1
                @Override // java.lang.Runnable
                public void run() {
                    final DiffUtil.DiffResult diffResultM39710b = DiffUtil.m39710b(new DiffUtil.Callback() { // from class: androidx.recyclerview.widget.AsyncListDiffer.1.1
                        @Override // androidx.recyclerview.widget.DiffUtil.Callback
                        /* JADX INFO: renamed from: a */
                        public boolean mo39594a(int i4, int i5) {
                            Object obj = list2.get(i4);
                            Object obj2 = list.get(i5);
                            if (obj != null && obj2 != null) {
                                return AsyncListDiffer.this.f46429b.m39585b().areContentsTheSame(obj, obj2);
                            }
                            if (obj == null && obj2 == null) {
                                return true;
                            }
                            throw new AssertionError();
                        }

                        @Override // androidx.recyclerview.widget.DiffUtil.Callback
                        /* JADX INFO: renamed from: b */
                        public boolean mo39595b(int i4, int i5) {
                            Object obj = list2.get(i4);
                            Object obj2 = list.get(i5);
                            if (obj == null || obj2 == null) {
                                return obj == null && obj2 == null;
                            }
                            return AsyncListDiffer.this.f46429b.m39585b().areItemsTheSame(obj, obj2);
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // androidx.recyclerview.widget.DiffUtil.Callback
                        /* JADX INFO: renamed from: c */
                        public Object mo39596c(int i4, int i5) {
                            Object obj = list2.get(i4);
                            Object obj2 = list.get(i5);
                            if (obj == null || obj2 == null) {
                                throw new AssertionError();
                            }
                            return AsyncListDiffer.this.f46429b.m39585b().getChangePayload(obj, obj2);
                        }

                        @Override // androidx.recyclerview.widget.DiffUtil.Callback
                        /* JADX INFO: renamed from: d */
                        public int mo39597d() {
                            return list.size();
                        }

                        @Override // androidx.recyclerview.widget.DiffUtil.Callback
                        /* JADX INFO: renamed from: e */
                        public int mo39598e() {
                            return list2.size();
                        }
                    });
                    AsyncListDiffer.this.f46430c.execute(new Runnable() { // from class: androidx.recyclerview.widget.AsyncListDiffer.1.2
                        @Override // java.lang.Runnable
                        public void run() {
                            RunnableC32921 runnableC32921 = RunnableC32921.this;
                            AsyncListDiffer asyncListDiffer = AsyncListDiffer.this;
                            if (asyncListDiffer.f46434g == i3) {
                                asyncListDiffer.m39591c(list, diffResultM39710b, runnable);
                            }
                        }
                    });
                }
            });
            return;
        }
        this.f46432e = list;
        this.f46433f = Collections.unmodifiableList(list);
        this.f46428a.mo39581b(0, list.size());
        m39588d(list3, runnable);
    }
}
