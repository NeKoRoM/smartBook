package com.yandex.mobile.ads.impl;

import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r2v3 com.yandex.mobile.ads.impl.ct1[], still in use, count: 1, list:
  (r2v3 com.yandex.mobile.ads.impl.ct1[]) from 0x001d: INVOKE (r2v3 com.yandex.mobile.ads.impl.ct1[]) STATIC call: kotlin.enums.EnumEntriesKt.a(java.lang.Enum[]):kotlin.enums.EnumEntries A[MD:(java.lang.Enum[]):kotlin.enums.EnumEntries (m)]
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
public final class ct1 {
    /* JADX INFO: Fake field, exist only in values array */
    EF7("visible"),
    /* JADX INFO: Fake field, exist only in values array */
    EF17("delayed");


    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ int f151139d = 0;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final String f151140b;

    static {
        EnumEntriesKt.m151454a(ct1VarArr);
    }

    private ct1(String str) {
        super(str, i);
        this.f151140b = str;
    }

    public static ct1 valueOf(String str) {
        return (ct1) Enum.valueOf(ct1.class, str);
    }

    public static ct1[] values() {
        return (ct1[]) f151138c.clone();
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final String m135073a() {
        return this.f151140b;
    }
}
