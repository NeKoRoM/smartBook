package com.yandex.mobile.ads.impl;

import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r9v3 com.yandex.mobile.ads.impl.u52[], still in use, count: 1, list:
  (r9v3 com.yandex.mobile.ads.impl.u52[]) from 0x0086: INVOKE (r9v3 com.yandex.mobile.ads.impl.u52[]) STATIC call: kotlin.enums.EnumEntriesKt.a(java.lang.Enum[]):kotlin.enums.EnumEntries A[MD:(java.lang.Enum[]):kotlin.enums.EnumEntries (m)]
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
/* JADX INFO: loaded from: classes7.dex */
public final class u52 {
    f159123b,
    f159124c,
    f159125d,
    f159126e,
    f159127f,
    f159128g,
    f159129h,
    f159130i,
    f159131j,
    f159132k;

    static {
        EnumEntriesKt.m151454a(u52VarArr);
    }

    private u52() {
        super(str, i);
    }

    public static u52 valueOf(String str) {
        return (u52) Enum.valueOf(u52.class, str);
    }

    public static u52[] values() {
        return (u52[]) f159133l.clone();
    }
}
