package com.yandex.mobile.ads.impl;

import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r14v2 com.yandex.mobile.ads.impl.li0[], still in use, count: 1, list:
  (r14v2 com.yandex.mobile.ads.impl.li0[]) from 0x0059: INVOKE (r14v2 com.yandex.mobile.ads.impl.li0[]) STATIC call: kotlin.enums.EnumEntriesKt.a(java.lang.Enum[]):kotlin.enums.EnumEntries A[MD:(java.lang.Enum[]):kotlin.enums.EnumEntries (m)]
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
/* JADX INFO: loaded from: classes4.dex */
public final class li0 {
    f155133b,
    f155134c,
    f155135d,
    f155136e,
    f155137f,
    f155138g,
    f155139h;

    static {
        EnumEntriesKt.m151454a(li0VarArr);
    }

    private li0() {
        super(str, i);
    }

    public static li0 valueOf(String str) {
        return (li0) Enum.valueOf(li0.class, str);
    }

    public static li0[] values() {
        return (li0[]) f155140i.clone();
    }
}
