package com.yandex.mobile.ads.impl;

import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmName;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r8v3 com.yandex.mobile.ads.impl.ky1[], still in use, count: 1, list:
  (r8v3 com.yandex.mobile.ads.impl.ky1[]) from 0x004b: INVOKE (r8v3 com.yandex.mobile.ads.impl.ky1[]) STATIC call: kotlin.enums.EnumEntriesKt.a(java.lang.Enum[]):kotlin.enums.EnumEntries A[MD:(java.lang.Enum[]):kotlin.enums.EnumEntries (m)]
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
/* JADX INFO: loaded from: classes2.dex */
public final class ky1 {
    f154822d("TLSv1.3"),
    f154823e("TLSv1.2"),
    f154824f("TLSv1.1"),
    f154825g("TLSv1"),
    f154826h("SSLv3");


    /* JADX INFO: renamed from: c */
    @NotNull
    public static final C21960a f154821c;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final String f154828b;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ky1$a */
    /* JADX INFO: loaded from: classes6.dex */
    public static final class C21960a {
        private C21960a() {
        }

        public /* synthetic */ C21960a(int i3) {
            this();
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        @JvmStatic
        @NotNull
        /* JADX INFO: renamed from: a */
        public static ky1 m138338a(@NotNull String javaName) {
            Intrinsics.m151744j(javaName, "javaName");
            int iHashCode = javaName.hashCode();
            if (iHashCode != 79201641) {
                if (iHashCode != 79923350) {
                    switch (iHashCode) {
                        case -503070503:
                            if (javaName.equals("TLSv1.1")) {
                                return ky1.f154824f;
                            }
                            break;
                        case -503070502:
                            if (javaName.equals("TLSv1.2")) {
                                return ky1.f154823e;
                            }
                            break;
                        case -503070501:
                            if (javaName.equals("TLSv1.3")) {
                                return ky1.f154822d;
                            }
                            break;
                    }
                } else if (javaName.equals("TLSv1")) {
                    return ky1.f154825g;
                }
            } else if (javaName.equals("SSLv3")) {
                return ky1.f154826h;
            }
            throw new IllegalArgumentException("Unexpected TLS version: " + javaName);
        }
    }

    static {
        EnumEntriesKt.m151454a(ky1VarArr);
        f154821c = new C21960a(0);
    }

    private ky1(String str) {
        super(str, i);
        this.f154828b = str;
    }

    public static ky1 valueOf(String str) {
        return (ky1) Enum.valueOf(ky1.class, str);
    }

    public static ky1[] values() {
        return (ky1[]) f154827i.clone();
    }

    @JvmName
    @NotNull
    /* JADX INFO: renamed from: a */
    public final String m138337a() {
        return this.f154828b;
    }
}
