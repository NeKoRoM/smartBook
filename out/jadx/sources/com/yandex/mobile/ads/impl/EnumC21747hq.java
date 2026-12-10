package com.yandex.mobile.ads.impl;

import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r14v3 com.yandex.mobile.ads.impl.hq[], still in use, count: 1, list:
  (r14v3 com.yandex.mobile.ads.impl.hq[]) from 0x0078: INVOKE (r14v3 com.yandex.mobile.ads.impl.hq[]) STATIC call: kotlin.enums.EnumEntriesKt.a(java.lang.Enum[]):kotlin.enums.EnumEntries A[MD:(java.lang.Enum[]):kotlin.enums.EnumEntries (m)]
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
/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.hq */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC21747hq {
    f153291d("banner"),
    f153292e("interstitial"),
    f153293f("rewarded"),
    f153294g("native"),
    f153295h("vastvideo"),
    f153296i("instream"),
    f153297j("appopenad"),
    f153298k("feed");


    /* JADX INFO: renamed from: c */
    @NotNull
    public static final a f153290c;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final String f153300b;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.hq$a */
    /* JADX INFO: loaded from: classes6.dex */
    @SourceDebugExtension
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(int i3) {
            this();
        }
    }

    static {
        EnumEntriesKt.m151454a(enumC21747hqArr);
        f153290c = new a(0);
    }

    private EnumC21747hq(String str) {
        super(str, i);
        this.f153300b = str;
    }

    public static EnumC21747hq valueOf(String str) {
        return (EnumC21747hq) Enum.valueOf(EnumC21747hq.class, str);
    }

    public static EnumC21747hq[] values() {
        return (EnumC21747hq[]) f153299l.clone();
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final String m137087a() {
        return this.f153300b;
    }
}
