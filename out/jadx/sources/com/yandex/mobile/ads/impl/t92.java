package com.yandex.mobile.ads.impl;

import com.mbridge.msdk.newreward.player.view.hybrid.util.MRAIDCommunicatorUtil;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r4v3 com.yandex.mobile.ads.impl.t92[], still in use, count: 1, list:
  (r4v3 com.yandex.mobile.ads.impl.t92[]) from 0x002f: INVOKE (r4v3 com.yandex.mobile.ads.impl.t92[]) STATIC call: kotlin.enums.EnumEntriesKt.a(java.lang.Enum[]):kotlin.enums.EnumEntries A[MD:(java.lang.Enum[]):kotlin.enums.EnumEntries (m)]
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
/* JADX INFO: loaded from: classes4.dex */
public final class t92 implements dm0 {
    f158699c("default"),
    f158700d(MRAIDCommunicatorUtil.STATES_LOADING),
    f158701e(MRAIDCommunicatorUtil.STATES_HIDDEN);


    /* JADX INFO: renamed from: b */
    @NotNull
    private final String f158703b;

    static {
        EnumEntriesKt.m151454a(t92VarArr);
    }

    private t92(String str) {
        super(str, i);
        this.f158703b = str;
    }

    public static t92 valueOf(String str) {
        return (t92) Enum.valueOf(t92.class, str);
    }

    public static t92[] values() {
        return (t92[]) f158702f.clone();
    }

    @Override // com.yandex.mobile.ads.impl.dm0
    @NotNull
    /* JADX INFO: renamed from: a */
    public final String mo134789a() {
        String strQuote = JSONObject.quote(this.f158703b);
        StringCompanionObject stringCompanionObject = StringCompanionObject.f175975a;
        return C22666w0.m142272a(new Object[]{strQuote}, 1, "state: %s", "format(...)");
    }
}
