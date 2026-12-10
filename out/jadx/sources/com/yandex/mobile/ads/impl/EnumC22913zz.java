package com.yandex.mobile.ads.impl;

import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r4v2 com.yandex.mobile.ads.impl.zz[], still in use, count: 1, list:
  (r4v2 com.yandex.mobile.ads.impl.zz[]) from 0x001d: INVOKE (r4v2 com.yandex.mobile.ads.impl.zz[]) STATIC call: kotlin.enums.EnumEntriesKt.a(java.lang.Enum[]):kotlin.enums.EnumEntries A[MD:(java.lang.Enum[]):kotlin.enums.EnumEntries (m)]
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
/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.zz */
/* JADX INFO: loaded from: classes8.dex */
public final class EnumC22913zz {
    f162084b,
    f162085c;

    static {
        EnumEntriesKt.m151454a(enumC22913zzArr);
    }

    private EnumC22913zz() {
        super(str, i);
    }

    public static EnumC22913zz valueOf(String str) {
        return (EnumC22913zz) Enum.valueOf(EnumC22913zz.class, str);
    }

    public static EnumC22913zz[] values() {
        return (EnumC22913zz[]) f162086d.clone();
    }
}
