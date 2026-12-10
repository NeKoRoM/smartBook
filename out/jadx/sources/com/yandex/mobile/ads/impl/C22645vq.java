package com.yandex.mobile.ads.impl;

import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.vq */
/* JADX INFO: loaded from: classes7.dex */
public final class C22645vq {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final a f160148a;

    /* JADX INFO: renamed from: b */
    private final long f160149b;

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r6v2 com.yandex.mobile.ads.impl.vq$a[], still in use, count: 1, list:
      (r6v2 com.yandex.mobile.ads.impl.vq$a[]) from 0x0029: INVOKE (r6v2 com.yandex.mobile.ads.impl.vq$a[]) STATIC call: kotlin.enums.EnumEntriesKt.a(java.lang.Enum[]):kotlin.enums.EnumEntries A[MD:(java.lang.Enum[]):kotlin.enums.EnumEntries (m)]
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
    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.vq$a */
    /* JADX INFO: loaded from: classes5.dex */
    public static final class a {
        f160150b,
        f160151c,
        f160152d;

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
            return (a[]) f160153e.clone();
        }
    }

    public C22645vq(@NotNull a positionType, long j3) {
        Intrinsics.m151744j(positionType, "positionType");
        this.f160148a = positionType;
        this.f160149b = j3;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final a m142182a() {
        return this.f160148a;
    }

    /* JADX INFO: renamed from: b */
    public final long m142183b() {
        return this.f160149b;
    }
}
