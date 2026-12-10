package com.yandex.mobile.ads.impl;

import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.tl */
/* JADX INFO: loaded from: classes8.dex */
public abstract class AbstractRunnableC22507tl implements Runnable {

    /* JADX INFO: renamed from: b */
    @NotNull
    private a f158830b = a.f158831b;

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r4v2 com.yandex.mobile.ads.impl.tl$a[], still in use, count: 1, list:
      (r4v2 com.yandex.mobile.ads.impl.tl$a[]) from 0x001d: INVOKE (r4v2 com.yandex.mobile.ads.impl.tl$a[]) STATIC call: kotlin.enums.EnumEntriesKt.a(java.lang.Enum[]):kotlin.enums.EnumEntries A[MD:(java.lang.Enum[]):kotlin.enums.EnumEntries (m)]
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
    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.tl$a */
    /* JADX INFO: loaded from: classes5.dex */
    public static final class a {
        f158831b,
        f158832c;

        static {
            EnumEntriesKt.m151454a(aVarArr);
        }

        private a() {
            super(str, i);
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) f158833d.clone();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m141126a() {
        this.f158830b = a.f158832c;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m141127b() {
        return this.f158830b == a.f158831b;
    }
}
