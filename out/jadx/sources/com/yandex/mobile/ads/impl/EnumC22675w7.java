package com.yandex.mobile.ads.impl;

import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r10v2 com.yandex.mobile.ads.impl.w7[], still in use, count: 1, list:
  (r10v2 com.yandex.mobile.ads.impl.w7[]) from 0x0041: INVOKE (r10v2 com.yandex.mobile.ads.impl.w7[]) STATIC call: kotlin.enums.EnumEntriesKt.a(java.lang.Enum[]):kotlin.enums.EnumEntries A[MD:(java.lang.Enum[]):kotlin.enums.EnumEntries (m)]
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
/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.w7 */
/* JADX INFO: loaded from: classes5.dex */
public final class EnumC22675w7 {
    f160427b,
    f160428c,
    f160429d,
    f160430e,
    f160431f;

    static {
        EnumEntriesKt.m151454a(enumC22675w7Arr);
    }

    private EnumC22675w7() {
        super(str, i);
    }

    public static EnumC22675w7 valueOf(String str) {
        return (EnumC22675w7) Enum.valueOf(EnumC22675w7.class, str);
    }

    public static EnumC22675w7[] values() {
        return (EnumC22675w7[]) f160432g.clone();
    }
}
