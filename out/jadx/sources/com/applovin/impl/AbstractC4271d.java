package com.applovin.impl;

import com.applovin.exoplayer2.common.base.Preconditions;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: com.applovin.impl.d */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC4271d extends AbstractC4841pp {

    /* JADX INFO: renamed from: a */
    private b f53764a = b.NOT_READY;

    /* JADX INFO: renamed from: b */
    private Object f53765b;

    /* JADX INFO: renamed from: com.applovin.impl.d$a */
    /* JADX INFO: loaded from: classes12.dex */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f53766a;

        static {
            int[] iArr = new int[b.values().length];
            f53766a = iArr;
            try {
                iArr[b.DONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f53766a[b.READY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.d$b */
    /* JADX INFO: loaded from: classes7.dex */
    private enum b {
        READY,
        NOT_READY,
        DONE,
        FAILED
    }

    protected AbstractC4271d() {
    }

    /* JADX INFO: renamed from: c */
    private boolean m47029c() {
        this.f53764a = b.FAILED;
        this.f53765b = mo47030a();
        if (this.f53764a == b.DONE) {
            return false;
        }
        this.f53764a = b.READY;
        return true;
    }

    /* JADX INFO: renamed from: a */
    protected abstract Object mo47030a();

    /* JADX INFO: renamed from: b */
    protected final Object m47031b() {
        this.f53764a = b.DONE;
        return null;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        Preconditions.checkState(this.f53764a != b.FAILED);
        int i3 = a.f53766a[this.f53764a.ordinal()];
        if (i3 == 1) {
            return false;
        }
        if (i3 != 2) {
            return m47029c();
        }
        return true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f53764a = b.NOT_READY;
        Object obj = this.f53765b;
        this.f53765b = null;
        return obj;
    }
}
