package com.yandex.mobile.ads.impl;

import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.jn */
/* JADX INFO: loaded from: classes3.dex */
public final class C21878jn {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final a f154251a;

    /* JADX INFO: renamed from: b */
    @Nullable
    private final String f154252b;

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r4v2 com.yandex.mobile.ads.impl.jn$a[], still in use, count: 1, list:
      (r4v2 com.yandex.mobile.ads.impl.jn$a[]) from 0x001d: INVOKE (r4v2 com.yandex.mobile.ads.impl.jn$a[]) STATIC call: kotlin.enums.EnumEntriesKt.a(java.lang.Enum[]):kotlin.enums.EnumEntries A[MD:(java.lang.Enum[]):kotlin.enums.EnumEntries (m)]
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
    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.jn$a */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class a {
        f154253b,
        f154254c;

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
            return (a[]) f154255d.clone();
        }
    }

    public C21878jn(@NotNull a type, @Nullable String str) {
        Intrinsics.m151744j(type, "type");
        this.f154251a = type;
        this.f154252b = str;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final String m137806a() {
        return this.f154252b;
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final a m137807b() {
        return this.f154251a;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21878jn)) {
            return false;
        }
        C21878jn c21878jn = (C21878jn) obj;
        return this.f154251a == c21878jn.f154251a && Intrinsics.m151739e(this.f154252b, c21878jn.f154252b);
    }

    public final int hashCode() {
        int iHashCode = this.f154251a.hashCode() * 31;
        String str = this.f154252b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public final String toString() {
        return "CloseButtonValue(type=" + this.f154251a + ", text=" + this.f154252b + ")";
    }
}
