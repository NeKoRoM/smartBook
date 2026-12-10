package com.yandex.mobile.ads.impl;

import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r4v3 com.yandex.mobile.ads.impl.p41[], still in use, count: 1, list:
  (r4v3 com.yandex.mobile.ads.impl.p41[]) from 0x002f: INVOKE (r4v3 com.yandex.mobile.ads.impl.p41[]) STATIC call: kotlin.enums.EnumEntriesKt.a(java.lang.Enum[]):kotlin.enums.EnumEntries A[MD:(java.lang.Enum[]):kotlin.enums.EnumEntries (m)]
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
/* JADX INFO: loaded from: classes12.dex */
public final class p41 {
    f156587c("ad"),
    f156588d("bulk"),
    f156589e("ad_unit");


    /* JADX INFO: renamed from: b */
    @NotNull
    private final String f156591b;

    static {
        EnumEntriesKt.m151454a(p41VarArr);
    }

    private p41(String str) {
        super(str, i);
        this.f156591b = str;
    }

    public static p41 valueOf(String str) {
        return (p41) Enum.valueOf(p41.class, str);
    }

    public static p41[] values() {
        return (p41[]) f156590f.clone();
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final String m139742a() {
        return this.f156591b;
    }
}
