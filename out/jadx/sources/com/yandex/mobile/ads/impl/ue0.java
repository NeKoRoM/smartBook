package com.yandex.mobile.ads.impl;

import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r4v2 com.yandex.mobile.ads.impl.ue0[], still in use, count: 1, list:
  (r4v2 com.yandex.mobile.ads.impl.ue0[]) from 0x001b: INVOKE (r4v2 com.yandex.mobile.ads.impl.ue0[]) STATIC call: kotlin.enums.EnumEntriesKt.a(java.lang.Enum[]):kotlin.enums.EnumEntries A[MD:(java.lang.Enum[]):kotlin.enums.EnumEntries (m)]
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
/* JADX INFO: loaded from: classes13.dex */
public final class ue0 {
    f159186b,
    /* JADX INFO: Fake field, exist only in values array */
    EF15;

    static {
        EnumEntriesKt.m151454a(ue0VarArr);
    }

    private ue0() {
        super(str, i);
    }

    public static ue0 valueOf(String str) {
        return (ue0) Enum.valueOf(ue0.class, str);
    }

    public static ue0[] values() {
        return (ue0[]) f159187c.clone();
    }
}
