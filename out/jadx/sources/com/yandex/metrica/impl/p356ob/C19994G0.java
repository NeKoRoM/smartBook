package com.yandex.metrica.impl.p356ob;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.G0 */
/* JADX INFO: loaded from: classes11.dex */
public final class C19994G0 {

    /* JADX INFO: renamed from: a */
    private final long f145197a;

    public C19994G0(long j3) {
        this.f145197a = j3;
    }

    /* JADX INFO: renamed from: a */
    public final long m130324a() {
        return this.f145197a;
    }

    public boolean equals(@Nullable Object obj) {
        if (this != obj) {
            return (obj instanceof C19994G0) && this.f145197a == ((C19994G0) obj).f145197a;
        }
        return true;
    }

    public int hashCode() {
        long j3 = this.f145197a;
        return (int) (j3 ^ (j3 >>> 32));
    }

    @NotNull
    public String toString() {
        return "EasyCollectingConfig(firstLaunchDelaySeconds=" + this.f145197a + ")";
    }
}
