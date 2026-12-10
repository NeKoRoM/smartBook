package com.yandex.mobile.ads.impl;

import java.util.Locale;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class g32 extends RuntimeException {

    /* JADX INFO: renamed from: b */
    @NotNull
    private final f32 f152649b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final EnumC21647a f152650c;

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r6v1 com.yandex.mobile.ads.impl.g32$a[], still in use, count: 1, list:
      (r6v1 com.yandex.mobile.ads.impl.g32$a[]) from 0x0027: INVOKE (r6v1 com.yandex.mobile.ads.impl.g32$a[]) STATIC call: kotlin.enums.EnumEntriesKt.a(java.lang.Enum[]):kotlin.enums.EnumEntries A[MD:(java.lang.Enum[]):kotlin.enums.EnumEntries (m)]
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
    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.g32$a */
    /* JADX INFO: loaded from: classes14.dex */
    public static final class EnumC21647a {
        /* JADX INFO: Fake field, exist only in values array */
        EF0("VERIFICATION_REJECTED"),
        f152651c("VERIFICATION_NOT_SUPPORTED"),
        f152652d("ERROR_RESOURCE_LOAD");


        /* JADX INFO: renamed from: b */
        private final int f152654b;

        static {
            EnumEntriesKt.m151454a(enumC21647aArr);
        }

        private EnumC21647a(String str) {
            super(str, i);
            this.f152654b = i;
        }

        public static EnumC21647a valueOf(String str) {
            return (EnumC21647a) Enum.valueOf(EnumC21647a.class, str);
        }

        public static EnumC21647a[] values() {
            return (EnumC21647a[]) f152653e.clone();
        }

        /* JADX INFO: renamed from: a */
        public final int m136584a() {
            return this.f152654b;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public g32(@NotNull f32 verification, @NotNull EnumC21647a reason) {
        Intrinsics.m151744j(verification, "verification");
        Intrinsics.m151744j(reason, "reason");
        String strName = reason.name();
        Locale US = Locale.US;
        Intrinsics.m151743i(US, "US");
        String lowerCase = strName.toLowerCase(US);
        Intrinsics.m151743i(lowerCase, "toLowerCase(...)");
        super("Verification not executed with reason = " + lowerCase);
        this.f152649b = verification;
        this.f152650c = reason;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final EnumC21647a m136582a() {
        return this.f152650c;
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final f32 m136583b() {
        return this.f152649b;
    }
}
