package io.appmetrica.analytics.networktasks.impl;

import io.appmetrica.analytics.networktasks.internal.NetworkTask;

/* JADX INFO: renamed from: io.appmetrica.analytics.networktasks.impl.d */
/* JADX INFO: loaded from: classes3.dex */
public final class C24686d {

    /* JADX INFO: renamed from: a */
    public final NetworkTask f166233a;

    /* JADX INFO: renamed from: b */
    public final String f166234b;

    public C24686d(NetworkTask networkTask) {
        this.f166233a = networkTask;
        this.f166234b = networkTask.description();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C24686d.class != obj.getClass()) {
            return false;
        }
        return this.f166234b.equals(((C24686d) obj).f166234b);
    }

    public final int hashCode() {
        return this.f166234b.hashCode();
    }
}
