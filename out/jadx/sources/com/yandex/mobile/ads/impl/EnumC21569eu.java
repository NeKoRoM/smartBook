package com.yandex.mobile.ads.impl;

import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r4v3 com.yandex.mobile.ads.impl.eu[], still in use, count: 1, list:
  (r4v3 com.yandex.mobile.ads.impl.eu[]) from 0x002f: INVOKE (r4v3 com.yandex.mobile.ads.impl.eu[]) STATIC call: kotlin.enums.EnumEntriesKt.a(java.lang.Enum[]):kotlin.enums.EnumEntries A[MD:(java.lang.Enum[]):kotlin.enums.EnumEntries (m)]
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
/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.eu */
/* JADX INFO: loaded from: classes4.dex */
public final class EnumC21569eu {
    f152126c("Bidding"),
    f152127d("Waterfall"),
    f152128e("None");


    /* JADX INFO: renamed from: b */
    @NotNull
    private final String f152130b;

    static {
        EnumEntriesKt.m151454a(enumC21569euArr);
    }

    private EnumC21569eu(String str) {
        super(str, i);
        this.f152130b = str;
    }

    public static EnumC21569eu valueOf(String str) {
        return (EnumC21569eu) Enum.valueOf(EnumC21569eu.class, str);
    }

    public static EnumC21569eu[] values() {
        return (EnumC21569eu[]) f152129f.clone();
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final String m135986a() {
        return this.f152130b;
    }
}
