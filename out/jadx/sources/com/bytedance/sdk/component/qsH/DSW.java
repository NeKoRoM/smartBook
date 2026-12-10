package com.bytedance.sdk.component.qsH;

import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;

/* JADX INFO: loaded from: classes2.dex */
public class DSW<V> extends FutureTask<V> implements Comparable<DSW<V>> {

    /* JADX INFO: renamed from: Sg */
    private int f64567Sg;
    private int YFl;

    public DSW(Runnable runnable, V v2, int i3, int i4) {
        super(runnable, v2);
        this.YFl = i3 == -1 ? 5 : i3;
        this.f64567Sg = i4;
    }

    public DSW(Callable<V> callable, int i3, int i4) {
        super(callable);
        this.YFl = i3 == -1 ? 5 : i3;
        this.f64567Sg = i4;
    }

    public int YFl() {
        return this.YFl;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: YFl, reason: merged with bridge method [inline-methods] */
    public int compareTo(DSW dsw) {
        if (YFl() < dsw.YFl()) {
            return 1;
        }
        return YFl() > dsw.YFl() ? -1 : 0;
    }
}
