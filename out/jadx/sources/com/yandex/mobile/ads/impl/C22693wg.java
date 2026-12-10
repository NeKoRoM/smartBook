package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.wg */
/* JADX INFO: loaded from: classes4.dex */
public final class C22693wg {

    /* JADX INFO: renamed from: a */
    @Nullable
    private final String f160524a;

    /* JADX INFO: renamed from: b */
    @Nullable
    private final String f160525b;

    /* JADX INFO: renamed from: c */
    @Nullable
    private final String f160526c;

    /* JADX INFO: renamed from: d */
    @Nullable
    private final String f160527d;

    public C22693wg(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
        this.f160524a = str;
        this.f160525b = str2;
        this.f160526c = str3;
        this.f160527d = str4;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final String m142427a() {
        return this.f160527d;
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public final String m142428b() {
        return this.f160526c;
    }

    @Nullable
    /* JADX INFO: renamed from: c */
    public final String m142429c() {
        return this.f160525b;
    }

    @Nullable
    /* JADX INFO: renamed from: d */
    public final String m142430d() {
        return this.f160524a;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C22693wg)) {
            return false;
        }
        C22693wg c22693wg = (C22693wg) obj;
        return Intrinsics.m151739e(this.f160524a, c22693wg.f160524a) && Intrinsics.m151739e(this.f160525b, c22693wg.f160525b) && Intrinsics.m151739e(this.f160526c, c22693wg.f160526c) && Intrinsics.m151739e(this.f160527d, c22693wg.f160527d);
    }

    public final int hashCode() {
        String str = this.f160524a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f160525b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f160526c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f160527d;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        return "BackgroundColors(top=" + this.f160524a + ", right=" + this.f160525b + ", left=" + this.f160526c + ", bottom=" + this.f160527d + ")";
    }
}
