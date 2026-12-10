package com.yandex.mobile.ads.impl;

import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r2v3 com.yandex.mobile.ads.impl.sn1[], still in use, count: 1, list:
  (r2v3 com.yandex.mobile.ads.impl.sn1[]) from 0x0021: INVOKE (r2v3 com.yandex.mobile.ads.impl.sn1[]) STATIC call: kotlin.enums.EnumEntriesKt.a(java.lang.Enum[]):kotlin.enums.EnumEntries A[MD:(java.lang.Enum[]):kotlin.enums.EnumEntries (m)]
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
public final class sn1 {
    f158403c("configuration_failed"),
    f158404d("timeout");


    /* JADX INFO: renamed from: b */
    @NotNull
    private final String f158406b;

    static {
        EnumEntriesKt.m151454a(sn1VarArr);
    }

    private sn1(String str) {
        super(str, i);
        this.f158406b = str;
    }

    public static sn1 valueOf(String str) {
        return (sn1) Enum.valueOf(sn1.class, str);
    }

    public static sn1[] values() {
        return (sn1[]) f158405e.clone();
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final String m140788a() {
        return this.f158406b;
    }
}
