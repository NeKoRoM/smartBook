package com.yandex.mobile.ads.impl;

import androidx.core.app.NotificationCompat;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r2v3 com.yandex.mobile.ads.impl.s41[], still in use, count: 1, list:
  (r2v3 com.yandex.mobile.ads.impl.s41[]) from 0x0021: INVOKE (r2v3 com.yandex.mobile.ads.impl.s41[]) STATIC call: kotlin.enums.EnumEntriesKt.a(java.lang.Enum[]):kotlin.enums.EnumEntries A[MD:(java.lang.Enum[]):kotlin.enums.EnumEntries (m)]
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
public final class s41 {
    f158193c("ad"),
    f158194d(NotificationCompat.CATEGORY_PROMO);


    /* JADX INFO: renamed from: b */
    @NotNull
    private final String f158196b;

    static {
        EnumEntriesKt.m151454a(s41VarArr);
    }

    private s41(String str) {
        super(str, i);
        this.f158196b = str;
    }

    public static s41 valueOf(String str) {
        return (s41) Enum.valueOf(s41.class, str);
    }

    public static s41[] values() {
        return (s41[]) f158195e.clone();
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final String m140617a() {
        return this.f158196b;
    }
}
