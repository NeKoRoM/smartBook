package com.yandex.mobile.ads.impl;

import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r2v3 com.yandex.mobile.ads.impl.h6[], still in use, count: 1, list:
  (r2v3 com.yandex.mobile.ads.impl.h6[]) from 0x001f: INVOKE (r2v3 com.yandex.mobile.ads.impl.h6[]) STATIC call: kotlin.enums.EnumEntriesKt.a(java.lang.Enum[]):kotlin.enums.EnumEntries A[MD:(java.lang.Enum[]):kotlin.enums.EnumEntries (m)]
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
/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.h6 */
/* JADX INFO: loaded from: classes14.dex */
public final class EnumC21717h6 {
    /* JADX INFO: Fake field, exist only in values array */
    EF0("automatic"),
    f153085c("manual");


    /* JADX INFO: renamed from: b */
    @NotNull
    private final String f153087b;

    static {
        EnumEntriesKt.m151454a(enumC21717h6Arr);
    }

    private EnumC21717h6(String str) {
        super(str, i);
        this.f153087b = str;
    }

    public static EnumC21717h6 valueOf(String str) {
        return (EnumC21717h6) Enum.valueOf(EnumC21717h6.class, str);
    }

    public static EnumC21717h6[] values() {
        return (EnumC21717h6[]) f153086d.clone();
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final String m136905a() {
        return this.f153087b;
    }
}
