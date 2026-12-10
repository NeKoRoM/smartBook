package com.yandex.mobile.ads.impl;

import com.unity3d.ads.core.data.datasource.AndroidTcfDataSource;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r10v4 com.yandex.mobile.ads.impl.wn[], still in use, count: 1, list:
  (r10v4 com.yandex.mobile.ads.impl.wn[]) from 0x0058: INVOKE (r10v4 com.yandex.mobile.ads.impl.wn[]) STATIC call: kotlin.enums.EnumEntriesKt.a(java.lang.Enum[]):kotlin.enums.EnumEntries A[MD:(java.lang.Enum[]):kotlin.enums.EnumEntries (m)]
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
/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.wn */
/* JADX INFO: loaded from: classes13.dex */
public final class EnumC22704wn {
    /* JADX INFO: Fake field, exist only in values array */
    EF9("IABConsent_ConsentString", AndroidTcfDataSource.TCF_TCSTRING_KEY),
    /* JADX INFO: Fake field, exist only in values array */
    EF21("IABConsent_SubjectToGDPR", "IABTCF_gdprApplies"),
    /* JADX INFO: Fake field, exist only in values array */
    EF33("IABConsent_CMPPresent", "IABTCF_CmpSdkID"),
    /* JADX INFO: Fake field, exist only in values array */
    EF45("IABConsent_ParsedPurposeConsents", "IABTCF_PurposeConsents"),
    /* JADX INFO: Fake field, exist only in values array */
    EF57("IABConsent_ParsedVendorConsents", "IABTCF_VendorConsents"),
    /* JADX INFO: Fake field, exist only in values array */
    EF68(null, "IABTCF_AddtlConsent");


    /* JADX INFO: renamed from: d */
    @NotNull
    public static final a f160586d;

    /* JADX INFO: renamed from: b */
    @Nullable
    private final String f160588b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final String f160589c;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.wn$a */
    @SourceDebugExtension
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(int i3) {
            this();
        }
    }

    static {
        EnumEntriesKt.m151454a(enumC22704wnArr);
        f160586d = new a(0);
    }

    private EnumC22704wn(String str, String str2) {
        super(str, i);
        this.f160588b = str;
        this.f160589c = str2;
    }

    public static EnumC22704wn valueOf(String str) {
        return (EnumC22704wn) Enum.valueOf(EnumC22704wn.class, str);
    }

    public static EnumC22704wn[] values() {
        return (EnumC22704wn[]) f160587e.clone();
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final String m142467a() {
        return this.f160588b;
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final String m142468b() {
        return this.f160589c;
    }
}
