package com.yandex.metrica.impl.p356ob;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.K7 */
/* JADX INFO: loaded from: classes.dex */
public final class C20101K7 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final EnumC20201O7 f145532a;

    /* JADX INFO: renamed from: b */
    @Nullable
    private final String f145533b;

    /* JADX WARN: Multi-variable type inference failed */
    public C20101K7() {
        this(null, 0 == true ? 1 : 0, 3);
    }

    public C20101K7(@NotNull EnumC20201O7 enumC20201O7, @Nullable String str) {
        this.f145532a = enumC20201O7;
        this.f145533b = str;
    }

    public /* synthetic */ C20101K7(EnumC20201O7 enumC20201O7, String str, int i3) {
        this((i3 & 1) != 0 ? EnumC20201O7.UNKNOWN : null, null);
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final String m130643a() {
        return this.f145533b;
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final EnumC20201O7 m130644b() {
        return this.f145532a;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20101K7)) {
            return false;
        }
        C20101K7 c20101k7 = (C20101K7) obj;
        return Intrinsics.m151739e(this.f145532a, c20101k7.f145532a) && Intrinsics.m151739e(this.f145533b, c20101k7.f145533b);
    }

    public int hashCode() {
        EnumC20201O7 enumC20201O7 = this.f145532a;
        int iHashCode = (enumC20201O7 != null ? enumC20201O7.hashCode() : 0) * 31;
        String str = this.f145533b;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "NativeCrashHandlerDescription(source=" + this.f145532a + ", handlerVersion=" + this.f145533b + ")";
    }
}
