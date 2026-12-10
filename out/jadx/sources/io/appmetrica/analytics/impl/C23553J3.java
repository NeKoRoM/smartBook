package io.appmetrica.analytics.impl;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.J3 */
/* JADX INFO: loaded from: classes14.dex */
public final class C23553J3 implements InterfaceC23653N7 {

    /* JADX INFO: renamed from: a */
    public final C23529I3 f163427a;

    /* JADX INFO: renamed from: b */
    public final List f163428b;

    public C23553J3(@NotNull C23529I3 c23529i3, @NotNull List<C23529I3> list) {
        this.f163427a = c23529i3;
        this.f163428b = list;
    }

    /* JADX INFO: renamed from: a */
    public static C23553J3 m144271a(C23553J3 c23553j3, C23529I3 c23529i3, List list, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            c23529i3 = c23553j3.f163427a;
        }
        if ((i3 & 2) != 0) {
            list = c23553j3.f163428b;
        }
        c23553j3.getClass();
        return new C23553J3(c23529i3, list);
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final C23553J3 m144272a(@NotNull C23529I3 c23529i3, @NotNull List<C23529I3> list) {
        return new C23553J3(c23529i3, list);
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC23653N7
    @NotNull
    /* JADX INFO: renamed from: a */
    public final List<C23529I3> mo144273a() {
        return this.f163428b;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC23653N7
    /* JADX INFO: renamed from: b */
    public final Object mo144274b() {
        return this.f163427a;
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public final C23529I3 m144275c() {
        return this.f163427a;
    }

    @NotNull
    /* JADX INFO: renamed from: d */
    public final List<C23529I3> m144276d() {
        return this.f163428b;
    }

    @NotNull
    /* JADX INFO: renamed from: e */
    public final C23529I3 m144277e() {
        return this.f163427a;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C23553J3)) {
            return false;
        }
        C23553J3 c23553j3 = (C23553J3) obj;
        return Intrinsics.m151739e(this.f163427a, c23553j3.f163427a) && Intrinsics.m151739e(this.f163428b, c23553j3.f163428b);
    }

    public final int hashCode() {
        return this.f163428b.hashCode() + (this.f163427a.hashCode() * 31);
    }

    @NotNull
    public final String toString() {
        return "ClidsInfo(chosen=" + this.f163427a + ", candidates=" + this.f163428b + ')';
    }
}
