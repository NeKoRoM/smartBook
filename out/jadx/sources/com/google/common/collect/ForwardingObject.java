package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;

/* JADX INFO: loaded from: classes7.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public abstract class ForwardingObject {
    protected ForwardingObject() {
    }

    /* JADX INFO: renamed from: A */
    protected abstract Object mo79608I();

    public String toString() {
        return mo79608I().toString();
    }
}
