package com.yandex.mobile.ads.impl;

import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r6v2 com.yandex.mobile.ads.impl.n91[], still in use, count: 1, list:
  (r6v2 com.yandex.mobile.ads.impl.n91[]) from 0x0029: INVOKE (r6v2 com.yandex.mobile.ads.impl.n91[]) STATIC call: kotlin.enums.EnumEntriesKt.a(java.lang.Enum[]):kotlin.enums.EnumEntries A[MD:(java.lang.Enum[]):kotlin.enums.EnumEntries (m)]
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
/* JADX INFO: loaded from: classes6.dex */
public final class n91 {
    f155838c("LANDSCAPE"),
    f155839d("PORTRAIT"),
    f155840e("UNDEFINED");


    /* JADX INFO: renamed from: b */
    private final int f155842b;

    static {
        EnumEntriesKt.m151454a(n91VarArr);
    }

    private n91(String str) {
        super(str, i);
        this.f155842b = i;
    }

    public static n91 valueOf(String str) {
        return (n91) Enum.valueOf(n91.class, str);
    }

    public static n91[] values() {
        return (n91[]) f155841f.clone();
    }

    /* JADX INFO: renamed from: a */
    public final int m139082a() {
        return this.f155842b;
    }
}
