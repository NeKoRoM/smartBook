package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.modulesapi.internal.service.RemoteConfigMetaInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p012b.AbstractC3742q;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.bg */
/* JADX INFO: loaded from: classes6.dex */
public final class C24000bg implements RemoteConfigMetaInfo {

    /* JADX INFO: renamed from: a */
    public final long f164426a;

    /* JADX INFO: renamed from: b */
    public final long f164427b;

    public C24000bg(long j3, long j4) {
        this.f164426a = j3;
        this.f164427b = j4;
    }

    /* JADX INFO: renamed from: a */
    public static C24000bg m144943a(C24000bg c24000bg, long j3, long j4, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            j3 = c24000bg.f164426a;
        }
        if ((i3 & 2) != 0) {
            j4 = c24000bg.f164427b;
        }
        c24000bg.getClass();
        return new C24000bg(j3, j4);
    }

    /* JADX INFO: renamed from: a */
    public final long m144944a() {
        return this.f164426a;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final C24000bg m144945a(long j3, long j4) {
        return new C24000bg(j3, j4);
    }

    /* JADX INFO: renamed from: b */
    public final long m144946b() {
        return this.f164427b;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C24000bg)) {
            return false;
        }
        C24000bg c24000bg = (C24000bg) obj;
        return this.f164426a == c24000bg.f164426a && this.f164427b == c24000bg.f164427b;
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.service.RemoteConfigMetaInfo
    public final long getFirstSendTime() {
        return this.f164426a;
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.service.RemoteConfigMetaInfo
    public final long getLastUpdateTime() {
        return this.f164427b;
    }

    public final int hashCode() {
        return AbstractC3742q.m42684a(this.f164427b) + (AbstractC3742q.m42684a(this.f164426a) * 31);
    }

    @NotNull
    public final String toString() {
        return "RemoteConfigMetaInfoModel(firstSendTime=" + this.f164426a + ", lastUpdateTime=" + this.f164427b + ')';
    }
}
