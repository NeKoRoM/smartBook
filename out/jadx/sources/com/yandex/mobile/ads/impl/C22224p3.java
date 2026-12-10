package com.yandex.mobile.ads.impl;

import java.util.Arrays;
import java.util.Locale;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.p3 */
/* JADX INFO: loaded from: classes13.dex */
public final class C22224p3 {

    /* JADX INFO: renamed from: a */
    private final int f156563a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final String f156564b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final String f156565c;

    /* JADX INFO: renamed from: d */
    @Nullable
    private final String f156566d;

    @JvmOverloads
    public C22224p3(int i3, @NotNull String description, @NotNull String displayMessage, @Nullable String str) {
        Intrinsics.m151744j(description, "description");
        Intrinsics.m151744j(displayMessage, "displayMessage");
        this.f156563a = i3;
        this.f156564b = description;
        this.f156565c = displayMessage;
        this.f156566d = str;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final String m139729a() {
        return this.f156566d;
    }

    /* JADX INFO: renamed from: b */
    public final int m139730b() {
        return this.f156563a;
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public final String m139731c() {
        return this.f156564b;
    }

    @NotNull
    /* JADX INFO: renamed from: d */
    public final String m139732d() {
        return this.f156565c;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C22224p3)) {
            return false;
        }
        C22224p3 c22224p3 = (C22224p3) obj;
        return this.f156563a == c22224p3.f156563a && Intrinsics.m151739e(this.f156564b, c22224p3.f156564b) && Intrinsics.m151739e(this.f156565c, c22224p3.f156565c) && Intrinsics.m151739e(this.f156566d, c22224p3.f156566d);
    }

    public final int hashCode() {
        int iM139341a = C22159o3.m139341a(this.f156565c, C22159o3.m139341a(this.f156564b, this.f156563a * 31, 31), 31);
        String str = this.f156566d;
        return iM139341a + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public final String toString() {
        StringCompanionObject stringCompanionObject = StringCompanionObject.f175975a;
        String str = String.format(Locale.US, "AdFetchRequestError (code: %d, description: %s, adUnitId: %s, display_message: %s)", Arrays.copyOf(new Object[]{Integer.valueOf(this.f156563a), this.f156564b, this.f156566d, this.f156565c}, 4));
        Intrinsics.m151743i(str, "format(...)");
        return str;
    }
}
