package com.yandex.mobile.ads.impl;

import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r10v2 com.yandex.mobile.ads.impl.c5[], still in use, count: 1, list:
  (r10v2 com.yandex.mobile.ads.impl.c5[]) from 0x0041: INVOKE (r10v2 com.yandex.mobile.ads.impl.c5[]) STATIC call: kotlin.enums.EnumEntriesKt.a(java.lang.Enum[]):kotlin.enums.EnumEntries A[MD:(java.lang.Enum[]):kotlin.enums.EnumEntries (m)]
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
/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.c5 */
/* JADX INFO: loaded from: classes7.dex */
public final class EnumC21388c5 {
    f150768b,
    f150769c,
    f150770d,
    f150771e,
    f150772f;

    static {
        EnumEntriesKt.m151454a(enumC21388c5Arr);
    }

    private EnumC21388c5() {
        super(str, i);
    }

    public static EnumC21388c5 valueOf(String str) {
        return (EnumC21388c5) Enum.valueOf(EnumC21388c5.class, str);
    }

    public static EnumC21388c5[] values() {
        return (EnumC21388c5[]) f150773g.clone();
    }
}
