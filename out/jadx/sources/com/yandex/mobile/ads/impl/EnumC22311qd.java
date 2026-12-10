package com.yandex.mobile.ads.impl;

import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r6v2 com.yandex.mobile.ads.impl.qd[], still in use, count: 1, list:
  (r6v2 com.yandex.mobile.ads.impl.qd[]) from 0x0029: INVOKE (r6v2 com.yandex.mobile.ads.impl.qd[]) STATIC call: kotlin.enums.EnumEntriesKt.a(java.lang.Enum[]):kotlin.enums.EnumEntries A[MD:(java.lang.Enum[]):kotlin.enums.EnumEntries (m)]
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
/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.qd */
/* JADX INFO: loaded from: classes4.dex */
public final class EnumC22311qd {
    f157259b,
    f157260c,
    f157261d;

    static {
        EnumEntriesKt.m151454a(enumC22311qdArr);
    }

    private EnumC22311qd() {
        super(str, i);
    }

    public static EnumC22311qd valueOf(String str) {
        return (EnumC22311qd) Enum.valueOf(EnumC22311qd.class, str);
    }

    public static EnumC22311qd[] values() {
        return (EnumC22311qd[]) f157262e.clone();
    }
}
