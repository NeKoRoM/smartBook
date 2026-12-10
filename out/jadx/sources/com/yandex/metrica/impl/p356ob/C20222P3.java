package com.yandex.metrica.impl.p356ob;

import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.P3 */
/* JADX INFO: loaded from: classes4.dex */
public final class C20222P3 implements InterfaceC19894C0<a, a> {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final a f145882a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final List<a> f145883b;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.P3$a */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class a implements InterfaceC19969F0 {

        /* JADX INFO: renamed from: a */
        @Nullable
        private final Map<String, String> f145884a;

        /* JADX INFO: renamed from: b */
        @NotNull
        private final EnumC19944E0 f145885b;

        public a(@Nullable Map<String, String> map, @NotNull EnumC19944E0 enumC19944E0) {
            this.f145884a = map;
            this.f145885b = enumC19944E0;
        }

        @Override // com.yandex.metrica.impl.p356ob.InterfaceC19969F0
        @NotNull
        /* JADX INFO: renamed from: a */
        public EnumC19944E0 mo130228a() {
            return this.f145885b;
        }

        @Nullable
        /* JADX INFO: renamed from: b */
        public final Map<String, String> m130935b() {
            return this.f145884a;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.m151739e(this.f145884a, aVar.f145884a) && Intrinsics.m151739e(this.f145885b, aVar.f145885b);
        }

        public int hashCode() {
            Map<String, String> map = this.f145884a;
            int iHashCode = (map != null ? map.hashCode() : 0) * 31;
            EnumC19944E0 enumC19944E0 = this.f145885b;
            return iHashCode + (enumC19944E0 != null ? enumC19944E0.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Candidate(clids=" + this.f145884a + ", source=" + this.f145885b + ")";
        }
    }

    public C20222P3(@NotNull a aVar, @NotNull List<a> list) {
        this.f145882a = aVar;
        this.f145883b = list;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC19894C0
    @NotNull
    /* JADX INFO: renamed from: a */
    public List<a> mo130108a() {
        return this.f145883b;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC19894C0
    /* JADX INFO: renamed from: b */
    public a mo130109b() {
        return this.f145882a;
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public a m130934c() {
        return this.f145882a;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20222P3)) {
            return false;
        }
        C20222P3 c20222p3 = (C20222P3) obj;
        return Intrinsics.m151739e(this.f145882a, c20222p3.f145882a) && Intrinsics.m151739e(this.f145883b, c20222p3.f145883b);
    }

    public int hashCode() {
        a aVar = this.f145882a;
        int iHashCode = (aVar != null ? aVar.hashCode() : 0) * 31;
        List<a> list = this.f145883b;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ClidsInfo(chosen=" + this.f145882a + ", candidates=" + this.f145883b + ")";
    }
}
