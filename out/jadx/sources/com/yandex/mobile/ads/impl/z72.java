package com.yandex.mobile.ads.impl;

import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r6v2 com.yandex.mobile.ads.impl.z72[], still in use, count: 1, list:
  (r6v2 com.yandex.mobile.ads.impl.z72[]) from 0x0025: INVOKE (r6v2 com.yandex.mobile.ads.impl.z72[]) STATIC call: kotlin.enums.EnumEntriesKt.a(java.lang.Enum[]):kotlin.enums.EnumEntries A[MD:(java.lang.Enum[]):kotlin.enums.EnumEntries (m)]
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
/* JADX INFO: loaded from: classes10.dex */
public final class z72 {
    /* JADX INFO: Fake field, exist only in values array */
    EF0,
    f161844b,
    /* JADX INFO: Fake field, exist only in values array */
    EF23;

    static {
        EnumEntriesKt.m151454a(z72VarArr);
    }

    private z72() {
        super(str, i);
    }

    public static z72 valueOf(String str) {
        return (z72) Enum.valueOf(z72.class, str);
    }

    public static z72[] values() {
        return (z72[]) f161845c.clone();
    }
}
