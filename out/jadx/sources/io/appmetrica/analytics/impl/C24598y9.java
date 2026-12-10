package io.appmetrica.analytics.impl;

import p012b.AbstractC3742q;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.y9 */
/* JADX INFO: loaded from: classes5.dex */
public final class C24598y9 {

    /* JADX INFO: renamed from: a */
    public final long f165994a;

    public C24598y9(long j3) {
        this.f165994a = j3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C24598y9) && this.f165994a == ((C24598y9) obj).f165994a;
    }

    public final int hashCode() {
        return AbstractC3742q.m42684a(this.f165994a);
    }

    public final String toString() {
        return "ExternalAttributionConfig(collectingInterval=" + this.f165994a + ')';
    }
}
