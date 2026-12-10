package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.id */
/* JADX INFO: loaded from: classes10.dex */
public final class C21785id {

    /* JADX INFO: renamed from: a */
    @Nullable
    private final String f153726a;

    /* JADX INFO: renamed from: b */
    @Nullable
    private final String f153727b;

    /* JADX INFO: renamed from: c */
    @Nullable
    private final String f153728c;

    public C21785id(@Nullable String str, @Nullable String str2, @Nullable String str3) {
        this.f153726a = str;
        this.f153727b = str2;
        this.f153728c = str3;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final String m137425a() {
        return this.f153726a;
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public final String m137426b() {
        return this.f153727b;
    }

    @Nullable
    /* JADX INFO: renamed from: c */
    public final String m137427c() {
        return this.f153728c;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21785id)) {
            return false;
        }
        C21785id c21785id = (C21785id) obj;
        return Intrinsics.m151739e(this.f153726a, c21785id.f153726a) && Intrinsics.m151739e(this.f153727b, c21785id.f153727b) && Intrinsics.m151739e(this.f153728c, c21785id.f153728c);
    }

    public final int hashCode() {
        String str = this.f153726a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f153727b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f153728c;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        return "AppMetricaIdentifiers(adGetUrl=" + this.f153726a + ", deviceId=" + this.f153727b + ", uuid=" + this.f153728c + ")";
    }
}
