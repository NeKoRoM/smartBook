package com.yandex.mobile.ads.impl;

import java.util.List;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.mv */
/* JADX INFO: loaded from: classes13.dex */
public final class C22092mv {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final a f155715a;

    /* JADX INFO: renamed from: b */
    @Nullable
    private final List<String> f155716b;

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r6v2 com.yandex.mobile.ads.impl.mv$a[], still in use, count: 1, list:
      (r6v2 com.yandex.mobile.ads.impl.mv$a[]) from 0x0029: INVOKE (r6v2 com.yandex.mobile.ads.impl.mv$a[]) STATIC call: kotlin.enums.EnumEntriesKt.a(java.lang.Enum[]):kotlin.enums.EnumEntries A[MD:(java.lang.Enum[]):kotlin.enums.EnumEntries (m)]
    	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
    	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
    	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
    	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
    	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.mv$a */
    /* JADX INFO: loaded from: classes4.dex */
    public static final class a {
        f155717b,
        f155718c,
        f155719d;

        static {
            EnumEntriesKt.m151454a(aVarArr);
        }

        private a() {
            super(str, i);
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) f155720e.clone();
        }
    }

    public C22092mv(@NotNull a status, @Nullable List<String> list) {
        Intrinsics.m151744j(status, "status");
        this.f155715a = status;
        this.f155716b = list;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final List<String> m138990a() {
        return this.f155716b;
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final a m138991b() {
        return this.f155715a;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C22092mv)) {
            return false;
        }
        C22092mv c22092mv = (C22092mv) obj;
        return this.f155715a == c22092mv.f155715a && Intrinsics.m151739e(this.f155716b, c22092mv.f155716b);
    }

    public final int hashCode() {
        int iHashCode = this.f155715a.hashCode() * 31;
        List<String> list = this.f155716b;
        return iHashCode + (list == null ? 0 : list.hashCode());
    }

    @NotNull
    public final String toString() {
        return "DebugPanelSdkIntegrationStatusData(status=" + this.f155715a + ", messages=" + this.f155716b + ")";
    }
}
