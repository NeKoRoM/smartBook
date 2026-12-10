package com.google.common.base;

import com.google.common.annotations.GwtCompatible;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes5.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
abstract class AbstractIterator<T> implements Iterator<T> {

    /* JADX INFO: renamed from: b */
    private State f85914b = State.NOT_READY;

    /* JADX INFO: renamed from: c */
    private Object f85915c;

    /* JADX INFO: renamed from: com.google.common.base.AbstractIterator$1 */
    /* JADX INFO: loaded from: classes9.dex */
    static /* synthetic */ class C110051 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f85916a;

        static {
            int[] iArr = new int[State.values().length];
            f85916a = iArr;
            try {
                iArr[State.DONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f85916a[State.READY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    private enum State {
        READY,
        NOT_READY,
        DONE,
        FAILED
    }

    protected AbstractIterator() {
    }

    /* JADX INFO: renamed from: c */
    private boolean m79161c() {
        this.f85914b = State.FAILED;
        this.f85915c = mo79162a();
        if (this.f85914b == State.DONE) {
            return false;
        }
        this.f85914b = State.READY;
        return true;
    }

    /* JADX INFO: renamed from: a */
    protected abstract Object mo79162a();

    /* JADX INFO: renamed from: b */
    protected final Object m79163b() {
        this.f85914b = State.DONE;
        return null;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        Preconditions.m79309w(this.f85914b != State.FAILED);
        int i3 = C110051.f85916a[this.f85914b.ordinal()];
        if (i3 == 1) {
            return false;
        }
        if (i3 != 2) {
            return m79161c();
        }
        return true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f85914b = State.NOT_READY;
        Object objM79271a = NullnessCasts.m79271a(this.f85915c);
        this.f85915c = null;
        return objM79271a;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
