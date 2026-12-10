package io.appmetrica.analytics.impl;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.El */
/* JADX INFO: loaded from: classes11.dex */
public final class C23451El {

    /* JADX INFO: renamed from: a */
    public final int f163208a;

    public C23451El(int i3) {
        this.f163208a = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C23451El) && this.f163208a == ((C23451El) obj).f163208a;
    }

    public final int hashCode() {
        return this.f163208a;
    }

    public final String toString() {
        return "StartupUpdateConfig(intervalSeconds=" + this.f163208a + ')';
    }
}
