package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;

/* JADX INFO: loaded from: classes.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public enum BoundType {
    OPEN(false),
    CLOSED(true);


    /* JADX INFO: renamed from: b */
    final boolean f86468b;

    BoundType(boolean z2) {
        this.f86468b = z2;
    }

    /* JADX INFO: renamed from: b */
    static BoundType m79761b(boolean z2) {
        return z2 ? CLOSED : OPEN;
    }
}
