package com.yandex.mobile.ads.impl;

import java.io.IOException;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r10v3 com.yandex.mobile.ads.impl.fg1[], still in use, count: 1, list:
  (r10v3 com.yandex.mobile.ads.impl.fg1[]) from 0x0059: INVOKE (r10v3 com.yandex.mobile.ads.impl.fg1[]) STATIC call: kotlin.enums.EnumEntriesKt.a(java.lang.Enum[]):kotlin.enums.EnumEntries A[MD:(java.lang.Enum[]):kotlin.enums.EnumEntries (m)]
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
/* JADX INFO: loaded from: classes6.dex */
public final class fg1 {
    f152391d("http/1.0"),
    f152392e("http/1.1"),
    f152393f("spdy/3.1"),
    f152394g("h2"),
    f152395h("h2_prior_knowledge"),
    f152396i("quic");


    /* JADX INFO: renamed from: c */
    @NotNull
    public static final C21606a f152390c;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final String f152398b;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.fg1$a */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class C21606a {
        private C21606a() {
        }

        public /* synthetic */ C21606a(int i3) {
            this();
        }

        @JvmStatic
        @NotNull
        /* JADX INFO: renamed from: a */
        public static fg1 m136174a(@NotNull String protocol) throws IOException {
            Intrinsics.m151744j(protocol, "protocol");
            fg1 fg1Var = fg1.f152391d;
            if (!Intrinsics.m151739e(protocol, fg1Var.f152398b)) {
                fg1Var = fg1.f152392e;
                if (!Intrinsics.m151739e(protocol, fg1Var.f152398b)) {
                    fg1Var = fg1.f152395h;
                    if (!Intrinsics.m151739e(protocol, fg1Var.f152398b)) {
                        fg1Var = fg1.f152394g;
                        if (!Intrinsics.m151739e(protocol, fg1Var.f152398b)) {
                            fg1Var = fg1.f152393f;
                            if (!Intrinsics.m151739e(protocol, fg1Var.f152398b)) {
                                fg1Var = fg1.f152396i;
                                if (!Intrinsics.m151739e(protocol, fg1Var.f152398b)) {
                                    throw new IOException("Unexpected protocol: " + protocol);
                                }
                            }
                        }
                    }
                }
            }
            return fg1Var;
        }
    }

    static {
        EnumEntriesKt.m151454a(fg1VarArr);
        f152390c = new C21606a(0);
    }

    private fg1(String str) {
        super(str, i);
        this.f152398b = str;
    }

    public static fg1 valueOf(String str) {
        return (fg1) Enum.valueOf(fg1.class, str);
    }

    public static fg1[] values() {
        return (fg1[]) f152397j.clone();
    }

    @Override // java.lang.Enum
    @NotNull
    public final String toString() {
        return this.f152398b;
    }
}
