package com.yandex.mobile.ads.impl;

import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.pr */
/* JADX INFO: loaded from: classes2.dex */
public final class C22266pr {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final a f156837a;

    /* JADX INFO: renamed from: b */
    @Nullable
    private final String f156838b;

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r4v2 com.yandex.mobile.ads.impl.pr$a[], still in use, count: 1, list:
      (r4v2 com.yandex.mobile.ads.impl.pr$a[]) from 0x001d: INVOKE (r4v2 com.yandex.mobile.ads.impl.pr$a[]) STATIC call: kotlin.enums.EnumEntriesKt.a(java.lang.Enum[]):kotlin.enums.EnumEntries A[MD:(java.lang.Enum[]):kotlin.enums.EnumEntries (m)]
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
    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.pr$a */
    /* JADX INFO: loaded from: classes12.dex */
    public static final class a {
        f156839b,
        f156840c;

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
            return (a[]) f156841d.clone();
        }
    }

    public C22266pr(@NotNull a type, @Nullable String str) {
        Intrinsics.m151744j(type, "type");
        this.f156837a = type;
        this.f156838b = str;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C22266pr)) {
            return false;
        }
        C22266pr c22266pr = (C22266pr) obj;
        return this.f156837a == c22266pr.f156837a && Intrinsics.m151739e(this.f156838b, c22266pr.f156838b);
    }

    public final int hashCode() {
        int iHashCode = this.f156837a.hashCode() * 31;
        String str = this.f156838b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public final String toString() {
        return "CoreNativeCloseButton(type=" + this.f156837a + ", text=" + this.f156838b + ")";
    }
}
