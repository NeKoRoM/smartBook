package com.yandex.mobile.ads.impl;

import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public interface y41 {

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r6v2 com.yandex.mobile.ads.impl.y41$a[], still in use, count: 1, list:
      (r6v2 com.yandex.mobile.ads.impl.y41$a[]) from 0x0029: INVOKE (r6v2 com.yandex.mobile.ads.impl.y41$a[]) STATIC call: kotlin.enums.EnumEntriesKt.a(java.lang.Enum[]):kotlin.enums.EnumEntries A[MD:(java.lang.Enum[]):kotlin.enums.EnumEntries (m)]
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
    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.y41$a */
    /* JADX INFO: loaded from: classes12.dex */
    public static final class EnumC22810a {
        f161280b,
        f161281c,
        f161282d;

        static {
            EnumEntriesKt.m151454a(enumC22810aArr);
        }

        private EnumC22810a() {
            super(str, i);
        }

        public static EnumC22810a valueOf(String str) {
            return (EnumC22810a) Enum.valueOf(EnumC22810a.class, str);
        }

        public static EnumC22810a[] values() {
            return (EnumC22810a[]) f161283e.clone();
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.y41$b */
    /* JADX INFO: loaded from: classes14.dex */
    public interface InterfaceC22811b {
        @Nullable
        EnumC22810a getType();
    }

    @NotNull
    InterfaceC22811b getSizeConstraintType();

    float getValue();
}
