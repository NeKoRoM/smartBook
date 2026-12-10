package com.yandex.mobile.ads.impl;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.util.NoSuchElementException;
import javax.annotation.CheckForNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.k */
/* JADX INFO: loaded from: classes8.dex */
public abstract class AbstractC21893k<T> extends z02<T> {

    /* JADX INFO: renamed from: b */
    private int f154353b = 2;

    /* JADX INFO: renamed from: c */
    @CheckForNull
    private T f154354c;

    protected AbstractC21893k() {
    }

    @CheckForNull
    /* JADX INFO: renamed from: a */
    protected abstract T mo134081a();

    @CanIgnoreReturnValue
    @CheckForNull
    /* JADX INFO: renamed from: b */
    protected final void m137887b() {
        this.f154353b = 3;
    }

    @Override // java.util.Iterator
    @CanIgnoreReturnValue
    public final boolean hasNext() {
        int i3 = this.f154353b;
        if (i3 == 4) {
            throw new IllegalStateException();
        }
        int iM134737a = C21393c8.m134737a(i3);
        if (iM134737a == 0) {
            return true;
        }
        if (iM134737a == 2) {
            return false;
        }
        this.f154353b = 4;
        this.f154354c = mo134081a();
        if (this.f154353b == 3) {
            return false;
        }
        this.f154353b = 1;
        return true;
    }

    @Override // java.util.Iterator
    @CanIgnoreReturnValue
    public final T next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f154353b = 2;
        T t2 = this.f154354c;
        this.f154354c = null;
        return t2;
    }
}
