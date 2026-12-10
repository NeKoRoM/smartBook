package com.yandex.metrica.impl.p356ob;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.L7 */
/* JADX INFO: loaded from: classes4.dex */
public final class C20126L7 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final byte[] f145578a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C20101K7 f145579b;

    public C20126L7(@NotNull byte[] bArr, @NotNull C20101K7 c20101k7) {
        this.f145578a = bArr;
        this.f145579b = c20101k7;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final byte[] m130685a() {
        return this.f145578a;
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final C20101K7 m130686b() {
        return this.f145579b;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20126L7)) {
            return false;
        }
        C20126L7 c20126l7 = (C20126L7) obj;
        return Intrinsics.m151739e(this.f145578a, c20126l7.f145578a) && Intrinsics.m151739e(this.f145579b, c20126l7.f145579b);
    }

    public int hashCode() {
        byte[] bArr = this.f145578a;
        int iHashCode = (bArr != null ? Arrays.hashCode(bArr) : 0) * 31;
        C20101K7 c20101k7 = this.f145579b;
        return iHashCode + (c20101k7 != null ? c20101k7.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "NativeCrashModel(data=" + Arrays.toString(this.f145578a) + ", handlerDescription=" + this.f145579b + ")";
    }
}
