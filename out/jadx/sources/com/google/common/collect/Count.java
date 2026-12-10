package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import java.io.Serializable;

/* JADX INFO: loaded from: classes3.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
final class Count implements Serializable {

    /* JADX INFO: renamed from: b */
    private int f86546b;

    public boolean equals(Object obj) {
        return (obj instanceof Count) && ((Count) obj).f86546b == this.f86546b;
    }

    public int hashCode() {
        return this.f86546b;
    }

    public String toString() {
        return Integer.toString(this.f86546b);
    }
}
