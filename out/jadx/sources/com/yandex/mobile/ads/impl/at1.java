package com.yandex.mobile.ads.impl;

import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r2v3 com.yandex.mobile.ads.impl.at1[], still in use, count: 1, list:
  (r2v3 com.yandex.mobile.ads.impl.at1[]) from 0x001f: INVOKE (r2v3 com.yandex.mobile.ads.impl.at1[]) STATIC call: kotlin.enums.EnumEntriesKt.a(java.lang.Enum[]):kotlin.enums.EnumEntries A[MD:(java.lang.Enum[]):kotlin.enums.EnumEntries (m)]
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
/* JADX INFO: loaded from: classes8.dex */
public final class at1 {
    /* JADX INFO: Fake field, exist only in values array */
    EF0("next"),
    f150068c("last");


    /* JADX INFO: renamed from: b */
    @NotNull
    private final String f150070b;

    static {
        EnumEntriesKt.m151454a(at1VarArr);
    }

    private at1(String str) {
        super(str, i);
        this.f150070b = str;
    }

    public static at1 valueOf(String str) {
        return (at1) Enum.valueOf(at1.class, str);
    }

    public static at1[] values() {
        return (at1[]) f150069d.clone();
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final String m134090a() {
        return this.f150070b;
    }
}
