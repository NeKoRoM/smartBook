package com.yandex.mobile.ads.impl;

import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r8v2 com.yandex.mobile.ads.impl.o2[], still in use, count: 1, list:
  (r8v2 com.yandex.mobile.ads.impl.o2[]) from 0x0035: INVOKE (r8v2 com.yandex.mobile.ads.impl.o2[]) STATIC call: kotlin.enums.EnumEntriesKt.a(java.lang.Enum[]):kotlin.enums.EnumEntries A[MD:(java.lang.Enum[]):kotlin.enums.EnumEntries (m)]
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
/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.o2 */
/* JADX INFO: loaded from: classes5.dex */
public final class EnumC22158o2 {
    f156133b,
    f156134c,
    f156135d,
    f156136e;

    static {
        EnumEntriesKt.m151454a(enumC22158o2Arr);
    }

    private EnumC22158o2() {
        super(str, i);
    }

    public static EnumC22158o2 valueOf(String str) {
        return (EnumC22158o2) Enum.valueOf(EnumC22158o2.class, str);
    }

    public static EnumC22158o2[] values() {
        return (EnumC22158o2[]) f156137f.clone();
    }
}
