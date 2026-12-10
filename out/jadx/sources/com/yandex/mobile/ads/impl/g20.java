package com.yandex.mobile.ads.impl;

import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r2v3 com.yandex.mobile.ads.impl.g20[], still in use, count: 1, list:
  (r2v3 com.yandex.mobile.ads.impl.g20[]) from 0x00b7: INVOKE (r2v3 com.yandex.mobile.ads.impl.g20[]) STATIC call: kotlin.enums.EnumEntriesKt.a(java.lang.Enum[]):kotlin.enums.EnumEntries A[MD:(java.lang.Enum[]):kotlin.enums.EnumEntries (m)]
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
/* JADX INFO: loaded from: classes10.dex */
public final class g20 {
    f152615d("NO_ERROR"),
    f152616e("PROTOCOL_ERROR"),
    f152617f("INTERNAL_ERROR"),
    f152618g("FLOW_CONTROL_ERROR"),
    /* JADX INFO: Fake field, exist only in values array */
    EF8("SETTINGS_TIMEOUT"),
    /* JADX INFO: Fake field, exist only in values array */
    EF10("STREAM_CLOSED"),
    /* JADX INFO: Fake field, exist only in values array */
    EF12("FRAME_SIZE_ERROR"),
    f152619h("REFUSED_STREAM"),
    f152620i("CANCEL"),
    /* JADX INFO: Fake field, exist only in values array */
    EF91("COMPRESSION_ERROR"),
    /* JADX INFO: Fake field, exist only in values array */
    EF100("CONNECT_ERROR"),
    /* JADX INFO: Fake field, exist only in values array */
    EF109("ENHANCE_YOUR_CALM"),
    /* JADX INFO: Fake field, exist only in values array */
    EF118("INADEQUATE_SECURITY"),
    /* JADX INFO: Fake field, exist only in values array */
    EF127("HTTP_1_1_REQUIRED");


    /* JADX INFO: renamed from: c */
    @NotNull
    public static final C21644a f152614c;

    /* JADX INFO: renamed from: b */
    private final int f152622b;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.g20$a */
    /* JADX INFO: loaded from: classes8.dex */
    @SourceDebugExtension
    public static final class C21644a {
        private C21644a() {
        }

        public /* synthetic */ C21644a(int i3) {
            this();
        }

        @Nullable
        /* JADX INFO: renamed from: a */
        public static g20 m136539a(int i3) {
            for (g20 g20Var : g20.values()) {
                if (g20Var.m136538a() == i3) {
                    return g20Var;
                }
            }
            return null;
        }
    }

    static {
        EnumEntriesKt.m151454a(g20VarArr);
        f152614c = new C21644a(0);
    }

    private g20(String str) {
        super(str, i);
        this.f152622b = i;
    }

    public static g20 valueOf(String str) {
        return (g20) Enum.valueOf(g20.class, str);
    }

    public static g20[] values() {
        return (g20[]) f152621j.clone();
    }

    /* JADX INFO: renamed from: a */
    public final int m136538a() {
        return this.f152622b;
    }
}
