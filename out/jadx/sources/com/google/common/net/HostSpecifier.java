package com.google.common.net;

import com.google.common.annotations.GwtIncompatible;

/* JADX INFO: loaded from: classes12.dex */
@GwtIncompatible
@ElementTypesAreNonnullByDefault
public final class HostSpecifier {

    /* JADX INFO: renamed from: a */
    private final String f87913a;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof HostSpecifier) {
            return this.f87913a.equals(((HostSpecifier) obj).f87913a);
        }
        return false;
    }

    public int hashCode() {
        return this.f87913a.hashCode();
    }

    public String toString() {
        return this.f87913a;
    }
}
