package com.yandex.mobile.ads.impl;

import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class c52 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final EnumC21389a f150776a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final Throwable f150777b;

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r3v21 com.yandex.mobile.ads.impl.c52$a[], still in use, count: 1, list:
      (r3v21 com.yandex.mobile.ads.impl.c52$a[]) from 0x01e9: INVOKE (r3v21 com.yandex.mobile.ads.impl.c52$a[]) STATIC call: kotlin.enums.EnumEntriesKt.a(java.lang.Enum[]):kotlin.enums.EnumEntries A[MD:(java.lang.Enum[]):kotlin.enums.EnumEntries (m)]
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
    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.c52$a */
    /* JADX INFO: loaded from: classes12.dex */
    public static final class EnumC21389a {
        f150785b,
        f150786c,
        f150787d,
        f150788e,
        f150789f,
        f150790g,
        f150791h,
        f150792i,
        f150793j,
        f150794k,
        f150795l,
        f150796m,
        f150797n,
        f150798o,
        f150799p,
        f150800q,
        f150801r,
        f150802s,
        f150803t,
        f150804u,
        f150805v,
        f150806w,
        f150807x,
        f150808y,
        f150809z,
        f150778A,
        f150779B,
        f150780C,
        f150781D,
        f150782E,
        f150783F;

        static {
            EnumEntriesKt.m151454a(enumC21389aArr);
        }

        private EnumC21389a() {
            super(str, i);
        }

        public static EnumC21389a valueOf(String str) {
            return (EnumC21389a) Enum.valueOf(EnumC21389a.class, str);
        }

        public static EnumC21389a[] values() {
            return (EnumC21389a[]) f150784G.clone();
        }
    }

    public c52(@NotNull EnumC21389a reason, @NotNull Throwable underlyingError) {
        Intrinsics.m151744j(reason, "reason");
        Intrinsics.m151744j(underlyingError, "underlyingError");
        this.f150776a = reason;
        this.f150777b = underlyingError;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final EnumC21389a m134714a() {
        return this.f150776a;
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final Throwable m134715b() {
        return this.f150777b;
    }
}
