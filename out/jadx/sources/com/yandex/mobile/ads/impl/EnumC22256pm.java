package com.yandex.mobile.ads.impl;

import com.json.C14170v8;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r2v3 com.yandex.mobile.ads.impl.pm[], still in use, count: 1, list:
  (r2v3 com.yandex.mobile.ads.impl.pm[]) from 0x001f: INVOKE (r2v3 com.yandex.mobile.ads.impl.pm[]) STATIC call: kotlin.enums.EnumEntriesKt.a(java.lang.Enum[]):kotlin.enums.EnumEntries A[MD:(java.lang.Enum[]):kotlin.enums.EnumEntries (m)]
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
/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.pm */
/* JADX INFO: loaded from: classes7.dex */
public final class EnumC22256pm {
    /* JADX INFO: Fake field, exist only in values array */
    EF0("browser"),
    f156790d(C14170v8.h.f104145K);


    /* JADX INFO: renamed from: c */
    @NotNull
    public static final a f156789c;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final String f156792b;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.pm$a */
    /* JADX INFO: loaded from: classes8.dex */
    @SourceDebugExtension
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(int i3) {
            this();
        }
    }

    static {
        EnumEntriesKt.m151454a(enumC22256pmArr);
        f156789c = new a(0);
    }

    private EnumC22256pm(String str) {
        super(str, i);
        this.f156792b = str;
    }

    public static EnumC22256pm valueOf(String str) {
        return (EnumC22256pm) Enum.valueOf(EnumC22256pm.class, str);
    }

    public static EnumC22256pm[] values() {
        return (EnumC22256pm[]) f156791e.clone();
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final String m139837a() {
        return this.f156792b;
    }
}
