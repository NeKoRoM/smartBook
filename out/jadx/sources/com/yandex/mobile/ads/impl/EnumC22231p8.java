package com.yandex.mobile.ads.impl;

import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r6v2 com.yandex.mobile.ads.impl.p8[], still in use, count: 1, list:
  (r6v2 com.yandex.mobile.ads.impl.p8[]) from 0x0029: INVOKE (r6v2 com.yandex.mobile.ads.impl.p8[]) STATIC call: kotlin.enums.EnumEntriesKt.a(java.lang.Enum[]):kotlin.enums.EnumEntries A[MD:(java.lang.Enum[]):kotlin.enums.EnumEntries (m)]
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
/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.p8 */
/* JADX INFO: loaded from: classes5.dex */
public final class EnumC22231p8 {
    f156622b,
    f156623c,
    f156624d;

    static {
        EnumEntriesKt.m151454a(enumC22231p8Arr);
    }

    private EnumC22231p8() {
        super(str, i);
    }

    public static EnumC22231p8 valueOf(String str) {
        return (EnumC22231p8) Enum.valueOf(EnumC22231p8.class, str);
    }

    public static EnumC22231p8[] values() {
        return (EnumC22231p8[]) f156625e.clone();
    }
}
