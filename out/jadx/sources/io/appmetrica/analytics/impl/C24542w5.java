package io.appmetrica.analytics.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.w5 */
/* JADX INFO: loaded from: classes14.dex */
public final class C24542w5 implements InterfaceC23367Bc {

    /* JADX INFO: renamed from: a */
    public final String f165896a;

    public C24542w5(@NotNull String str) {
        this.f165896a = str;
    }

    /* JADX INFO: renamed from: a */
    public static C24542w5 m145925a(C24542w5 c24542w5, String str, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = c24542w5.f165896a;
        }
        c24542w5.getClass();
        return new C24542w5(str);
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final C24542w5 m145926a(@NotNull String str) {
        return new C24542w5(str);
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC23367Bc
    @NotNull
    /* JADX INFO: renamed from: a */
    public final String mo143982a() {
        return this.f165896a;
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final String m145927b() {
        return this.f165896a;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C24542w5) && Intrinsics.m151739e(this.f165896a, ((C24542w5) obj).f165896a);
    }

    public final int hashCode() {
        return this.f165896a.hashCode();
    }

    @NotNull
    public final String toString() {
        return "ConstantModuleEntryPointProvider(className=" + this.f165896a + ')';
    }
}
