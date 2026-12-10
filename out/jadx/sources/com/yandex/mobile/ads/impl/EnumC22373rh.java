package com.yandex.mobile.ads.impl;

import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r8v3 com.yandex.mobile.ads.impl.rh[], still in use, count: 1, list:
  (r8v3 com.yandex.mobile.ads.impl.rh[]) from 0x0043: INVOKE (r8v3 com.yandex.mobile.ads.impl.rh[]) STATIC call: kotlin.enums.EnumEntriesKt.a(java.lang.Enum[]):kotlin.enums.EnumEntries A[MD:(java.lang.Enum[]):kotlin.enums.EnumEntries (m)]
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
/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.rh */
/* JADX INFO: loaded from: classes5.dex */
public final class EnumC22373rh {
    /* JADX INFO: Fake field, exist only in values array */
    EF0("constant"),
    /* JADX INFO: Fake field, exist only in values array */
    EF1("ratio"),
    /* JADX INFO: Fake field, exist only in values array */
    EF2("screen_based"),
    f157747d("screen_orientation_based"),
    /* JADX INFO: Fake field, exist only in values array */
    EF49("mediation");


    /* JADX INFO: renamed from: c */
    @NotNull
    public static final a f157746c;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final String f157749b;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.rh$a */
    @SourceDebugExtension
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(int i3) {
            this();
        }
    }

    static {
        EnumEntriesKt.m151454a(enumC22373rhArr);
        f157746c = new a(0);
    }

    private EnumC22373rh(String str) {
        super(str, i);
        this.f157749b = str;
    }

    public static EnumC22373rh valueOf(String str) {
        return (EnumC22373rh) Enum.valueOf(EnumC22373rh.class, str);
    }

    public static EnumC22373rh[] values() {
        return (EnumC22373rh[]) f157748e.clone();
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final String m140334a() {
        return this.f157749b;
    }
}
