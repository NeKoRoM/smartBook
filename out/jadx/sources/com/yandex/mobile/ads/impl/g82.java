package com.yandex.mobile.ads.impl;

import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r13v3 com.yandex.mobile.ads.impl.g82[], still in use, count: 1, list:
  (r13v3 com.yandex.mobile.ads.impl.g82[]) from 0x0067: INVOKE (r13v3 com.yandex.mobile.ads.impl.g82[]) STATIC call: kotlin.enums.EnumEntriesKt.a(java.lang.Enum[]):kotlin.enums.EnumEntries A[MD:(java.lang.Enum[]):kotlin.enums.EnumEntries (m)]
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
public final class g82 {
    f152717b,
    f152718c,
    f152719d,
    f152720e,
    f152721f,
    f152722g,
    f152723h,
    f152724i;

    static {
        EnumEntriesKt.m151454a(g82VarArr);
    }

    private g82() {
        super(str, i);
    }

    public static g82 valueOf(String str) {
        return (g82) Enum.valueOf(g82.class, str);
    }

    public static g82[] values() {
        return (g82[]) f152725j.clone();
    }
}
