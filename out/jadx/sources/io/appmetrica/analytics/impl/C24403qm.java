package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.TempCacheStorage;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p012b.AbstractC3742q;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.qm */
/* JADX INFO: loaded from: classes10.dex */
public final class C24403qm implements TempCacheStorage.Entry {

    /* JADX INFO: renamed from: a */
    public final long f165605a;

    /* JADX INFO: renamed from: b */
    public final String f165606b;

    /* JADX INFO: renamed from: c */
    public final long f165607c;

    /* JADX INFO: renamed from: d */
    public final byte[] f165608d;

    public C24403qm(long j3, @NotNull String str, long j4, @NotNull byte[] bArr) {
        this.f165605a = j3;
        this.f165606b = str;
        this.f165607c = j4;
        this.f165608d = bArr;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!Intrinsics.m151739e(C24403qm.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        if (obj == null) {
            throw new NullPointerException("null cannot be cast to non-null type io.appmetrica.analytics.impl.db.storage.TempCacheEntry");
        }
        C24403qm c24403qm = (C24403qm) obj;
        if (this.f165605a == c24403qm.f165605a && Intrinsics.m151739e(this.f165606b, c24403qm.f165606b) && this.f165607c == c24403qm.f165607c) {
            return Arrays.equals(this.f165608d, c24403qm.f165608d);
        }
        return false;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.TempCacheStorage.Entry
    @NotNull
    public final byte[] getData() {
        return this.f165608d;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.TempCacheStorage.Entry
    public final long getId() {
        return this.f165605a;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.TempCacheStorage.Entry
    @NotNull
    public final String getScope() {
        return this.f165606b;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.TempCacheStorage.Entry
    public final long getTimestamp() {
        return this.f165607c;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f165608d) + ((AbstractC3742q.m42684a(this.f165607c) + ((this.f165606b.hashCode() + (AbstractC3742q.m42684a(this.f165605a) * 31)) * 31)) * 31);
    }

    @NotNull
    public final String toString() {
        return "TempCacheEntry(id=" + this.f165605a + ", scope='" + this.f165606b + "', timestamp=" + this.f165607c + ", data=array[" + this.f165608d.length + "])";
    }
}
