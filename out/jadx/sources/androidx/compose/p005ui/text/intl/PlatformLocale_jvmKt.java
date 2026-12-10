package androidx.compose.p005ui.text.intl;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.Locale;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\u001a\u0017\u0010\u0003\u001a\u00020\u0002*\u00060\u0000j\u0002`\u0001H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\"\u001c\u0010\u0006\u001a\u00020\u0002*\u00060\u0000j\u0002`\u00018@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0004*\n\u0010\u0007\"\u00020\u00002\u00020\u0000¨\u0006\b"}, m150671d2 = {"Ljava/util/Locale;", "Landroidx/compose/ui/text/intl/PlatformLocale;", "", "a", "(Ljava/util/Locale;)Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, TtmlNode.TAG_REGION, "PlatformLocale", "ui-text_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class PlatformLocale_jvmKt {
    /* JADX INFO: renamed from: a */
    public static final String m23194a(Locale locale) {
        return locale.toLanguageTag();
    }

    /* JADX INFO: renamed from: b */
    public static final String m23195b(Locale locale) {
        return locale.getCountry();
    }
}
