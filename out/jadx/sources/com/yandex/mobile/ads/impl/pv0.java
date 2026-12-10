package com.yandex.mobile.ads.impl;

import com.json.C13293am;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r13v3 com.yandex.mobile.ads.impl.pv0[], still in use, count: 1, list:
  (r13v3 com.yandex.mobile.ads.impl.pv0[]) from 0x0067: INVOKE (r13v3 com.yandex.mobile.ads.impl.pv0[]) STATIC call: kotlin.enums.EnumEntriesKt.a(java.lang.Enum[]):kotlin.enums.EnumEntries A[MD:(java.lang.Enum[]):kotlin.enums.EnumEntries (m)]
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
public final class pv0 {
    f156973d(C13293am.f99294a),
    f156974e(C13293am.f99295b),
    f156975f("PUT"),
    f156976g("DELETE"),
    f156977h("HEAD"),
    f156978i("OPTIONS"),
    f156979j("TRACE"),
    f156980k("PATCH");


    /* JADX INFO: renamed from: c */
    @NotNull
    public static final C22274a f156972c;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final String f156982b;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.pv0$a */
    /* JADX INFO: loaded from: classes4.dex */
    public static final class C22274a {
        private C22274a() {
        }

        public /* synthetic */ C22274a(int i3) {
            this();
        }
    }

    static {
        EnumEntriesKt.m151454a(pv0VarArr);
        f156972c = new C22274a(0);
    }

    private pv0(String str) {
        super(str, i);
        this.f156982b = str;
    }

    public static pv0 valueOf(String str) {
        return (pv0) Enum.valueOf(pv0.class, str);
    }

    public static pv0[] values() {
        return (pv0[]) f156981l.clone();
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final String m139907a() {
        return this.f156982b;
    }
}
