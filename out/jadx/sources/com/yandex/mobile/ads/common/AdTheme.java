package com.yandex.mobile.ads.common;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r2v3 com.yandex.mobile.ads.common.AdTheme[], still in use, count: 1, list:
  (r2v3 com.yandex.mobile.ads.common.AdTheme[]) from 0x0021: INVOKE (r2v3 com.yandex.mobile.ads.common.AdTheme[]) STATIC call: kotlin.enums.EnumEntriesKt.a(java.lang.Enum[]):kotlin.enums.EnumEntries A[MD:(java.lang.Enum[]):kotlin.enums.EnumEntries (m), WRAPPED]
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
/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\bj\u0002\b\t¨\u0006\n"}, m150671d2 = {"Lcom/yandex/mobile/ads/common/AdTheme;", "", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "value", "LIGHT", "DARK", "mobileads_externalRelease"}, m150672k = 1, m150673mv = {1, 9, 0})
public final class AdTheme {
    LIGHT("light"),
    DARK("dark");


    /* JADX INFO: renamed from: d */
    private static final /* synthetic */ EnumEntries f149600d;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final String value;

    static {
        f149600d = EnumEntriesKt.m151454a(adThemeArr);
    }

    private AdTheme(String str) {
        super(str, i);
        this.value = str;
    }

    @NotNull
    public static EnumEntries<AdTheme> getEntries() {
        return f149600d;
    }

    public static AdTheme valueOf(String str) {
        return (AdTheme) Enum.valueOf(AdTheme.class, str);
    }

    public static AdTheme[] values() {
        return (AdTheme[]) f149599c.clone();
    }

    @NotNull
    public final String getValue() {
        return this.value;
    }
}
