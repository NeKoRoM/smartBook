package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Preconditions;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes10.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public abstract class AbstractIterator<T> extends UnmodifiableIterator<T> {

    /* JADX INFO: renamed from: b */
    private State f86370b = State.NOT_READY;

    /* JADX INFO: renamed from: c */
    private Object f86371c;

    /* JADX INFO: renamed from: com.google.common.collect.AbstractIterator$1 */
    /* JADX INFO: loaded from: classes13.dex */
    static /* synthetic */ class C110701 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f86372a;

        static {
            int[] iArr = new int[State.values().length];
            f86372a = iArr;
            try {
                iArr[State.DONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f86372a[State.READY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    private enum State {
        READY,
        NOT_READY,
        DONE,
        FAILED
    }

    protected AbstractIterator() {
    }

    /* JADX INFO: renamed from: c */
    private boolean m79610c() {
        this.f86370b = State.FAILED;
        this.f86371c = mo79611a();
        if (this.f86370b == State.DONE) {
            return false;
        }
        this.f86370b = State.READY;
        return true;
    }

    /* JADX INFO: renamed from: a */
    protected abstract Object mo79611a();

    /* JADX INFO: renamed from: b */
    protected final Object m79612b() {
        this.f86370b = State.DONE;
        return null;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        Preconditions.m79309w(this.f86370b != State.FAILED);
        int i3 = C110701.f86372a[this.f86370b.ordinal()];
        if (i3 == 1) {
            return false;
        }
        if (i3 != 2) {
            return m79610c();
        }
        return true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f86370b = State.NOT_READY;
        Object objM80854a = NullnessCasts.m80854a(this.f86371c);
        this.f86371c = null;
        return objM80854a;
    }
}
