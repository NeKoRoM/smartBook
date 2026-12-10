package com.applovin.exoplayer2.common.base;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: com.applovin.exoplayer2.common.base.b */
/* JADX INFO: loaded from: classes9.dex */
abstract class AbstractC4092b implements Iterator {

    /* JADX INFO: renamed from: a */
    private b f52573a = b.NOT_READY;

    /* JADX INFO: renamed from: b */
    private Object f52574b;

    /* JADX INFO: renamed from: com.applovin.exoplayer2.common.base.b$a */
    /* JADX INFO: loaded from: classes12.dex */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f52575a;

        static {
            int[] iArr = new int[b.values().length];
            f52575a = iArr;
            try {
                iArr[b.READY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f52575a[b.DONE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: renamed from: com.applovin.exoplayer2.common.base.b$b */
    /* JADX INFO: loaded from: classes14.dex */
    private enum b {
        READY,
        NOT_READY,
        DONE,
        FAILED
    }

    protected AbstractC4092b() {
    }

    /* JADX INFO: renamed from: c */
    private boolean m45513c() {
        this.f52573a = b.FAILED;
        this.f52574b = mo45495a();
        if (this.f52573a == b.DONE) {
            return false;
        }
        this.f52573a = b.READY;
        return true;
    }

    /* JADX INFO: renamed from: a */
    protected abstract Object mo45495a();

    /* JADX INFO: renamed from: b */
    protected final Object m45514b() {
        this.f52573a = b.DONE;
        return null;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        Preconditions.checkState(this.f52573a != b.FAILED);
        int i3 = a.f52575a[this.f52573a.ordinal()];
        if (i3 == 1) {
            return true;
        }
        if (i3 != 2) {
            return m45513c();
        }
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f52573a = b.NOT_READY;
        Object obj = this.f52574b;
        this.f52574b = null;
        return obj;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
