package com.yandex.mobile.ads.impl;

import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r2v3 com.yandex.mobile.ads.impl.fj0[], still in use, count: 1, list:
  (r2v3 com.yandex.mobile.ads.impl.fj0[]) from 0x001d: INVOKE (r2v3 com.yandex.mobile.ads.impl.fj0[]) STATIC call: kotlin.enums.EnumEntriesKt.a(java.lang.Enum[]):kotlin.enums.EnumEntries A[MD:(java.lang.Enum[]):kotlin.enums.EnumEntries (m)]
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
/* JADX INFO: loaded from: classes7.dex */
public final class fj0 {
    f152428d("design_v1"),
    /* JADX INFO: Fake field, exist only in values array */
    EF17("instream_design_v2");


    /* JADX INFO: renamed from: c */
    @NotNull
    public static final C21613a f152427c;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final String f152430b;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.fj0$a */
    /* JADX INFO: loaded from: classes12.dex */
    @SourceDebugExtension
    public static final class C21613a {
        private C21613a() {
        }

        public /* synthetic */ C21613a(int i3) {
            this();
        }
    }

    static {
        EnumEntriesKt.m151454a(fj0VarArr);
        f152427c = new C21613a(0);
    }

    private fj0(String str) {
        super(str, i);
        this.f152430b = str;
    }

    public static fj0 valueOf(String str) {
        return (fj0) Enum.valueOf(fj0.class, str);
    }

    public static fj0[] values() {
        return (fj0[]) f152429e.clone();
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final String m136203b() {
        return this.f152430b;
    }
}
