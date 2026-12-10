package io.appmetrica.analytics.impl;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.I3 */
/* JADX INFO: loaded from: classes10.dex */
public final class C23529I3 implements InterfaceC23725Q7 {

    /* JADX INFO: renamed from: a */
    public final Map f163364a;

    /* JADX INFO: renamed from: b */
    public final EnumC23701P7 f163365b;

    public C23529I3(@Nullable Map<String, String> map, @NotNull EnumC23701P7 enumC23701P7) {
        this.f163364a = map;
        this.f163365b = enumC23701P7;
    }

    /* JADX INFO: renamed from: a */
    public static C23529I3 m144231a(C23529I3 c23529i3, Map map, EnumC23701P7 enumC23701P7, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            map = c23529i3.f163364a;
        }
        if ((i3 & 2) != 0) {
            enumC23701P7 = c23529i3.f163365b;
        }
        c23529i3.getClass();
        return new C23529I3(map, enumC23701P7);
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final C23529I3 m144232a(@Nullable Map<String, String> map, @NotNull EnumC23701P7 enumC23701P7) {
        return new C23529I3(map, enumC23701P7);
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC23725Q7
    @NotNull
    /* JADX INFO: renamed from: a */
    public final EnumC23701P7 mo144221a() {
        return this.f163365b;
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public final Map<String, String> m144233b() {
        return this.f163364a;
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public final EnumC23701P7 m144234c() {
        return this.f163365b;
    }

    @Nullable
    /* JADX INFO: renamed from: d */
    public final Map<String, String> m144235d() {
        return this.f163364a;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C23529I3)) {
            return false;
        }
        C23529I3 c23529i3 = (C23529I3) obj;
        return Intrinsics.m151739e(this.f163364a, c23529i3.f163364a) && this.f163365b == c23529i3.f163365b;
    }

    public final int hashCode() {
        Map map = this.f163364a;
        return this.f163365b.hashCode() + ((map == null ? 0 : map.hashCode()) * 31);
    }

    @NotNull
    public final String toString() {
        return "Candidate(clids=" + this.f163364a + ", source=" + this.f163365b + ')';
    }
}
