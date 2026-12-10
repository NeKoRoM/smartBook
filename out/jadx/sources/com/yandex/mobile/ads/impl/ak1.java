package com.yandex.mobile.ads.impl;

import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r8v2 com.yandex.mobile.ads.impl.ak1[], still in use, count: 1, list:
  (r8v2 com.yandex.mobile.ads.impl.ak1[]) from 0x0035: INVOKE (r8v2 com.yandex.mobile.ads.impl.ak1[]) STATIC call: kotlin.enums.EnumEntriesKt.a(java.lang.Enum[]):kotlin.enums.EnumEntries A[MD:(java.lang.Enum[]):kotlin.enums.EnumEntries (m)]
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
/* JADX INFO: loaded from: classes.dex */
public final class ak1 {
    f149974b,
    f149975c,
    f149976d,
    f149977e;

    static {
        EnumEntriesKt.m151454a(ak1VarArr);
    }

    private ak1() {
        super(str, i);
    }

    public static ak1 valueOf(String str) {
        return (ak1) Enum.valueOf(ak1.class, str);
    }

    public static ak1[] values() {
        return (ak1[]) f149978f.clone();
    }
}
