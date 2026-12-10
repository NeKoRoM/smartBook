package androidx.compose.p005ui.text;

import androidx.compose.p005ui.text.font.AbstractC1816a;
import androidx.compose.p005ui.text.font.Font;
import androidx.compose.p005ui.text.font.FontFamily;
import androidx.compose.p005ui.text.font.FontKt;
import androidx.compose.p005ui.text.platform.Synchronization_jvmKt;
import androidx.compose.p005ui.text.platform.SynchronizedObject;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u0000 \n2\u00020\u0001:\u0001\u000bJ\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0017¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\b¨\u0006\f"}, m150671d2 = {"Landroidx/compose/ui/text/DeprecatedBridgeFontResourceLoader;", "Landroidx/compose/ui/text/font/Font$ResourceLoader;", "Landroidx/compose/ui/text/font/Font;", "font", "", "a", "(Landroidx/compose/ui/text/font/Font;)Ljava/lang/Object;", "Landroidx/compose/ui/text/font/FontFamily$Resolver;", "Landroidx/compose/ui/text/font/FontFamily$Resolver;", "fontFamilyResolver", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Companion", "ui-text_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
final class DeprecatedBridgeFontResourceLoader implements Font.ResourceLoader {

    /* JADX INFO: renamed from: c */
    private static Map f29682c = new LinkedHashMap();

    /* JADX INFO: renamed from: d */
    private static final SynchronizedObject f29683d = Synchronization_jvmKt.m23240a();

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final FontFamily.Resolver fontFamilyResolver;

    @Override // androidx.compose.ui.text.font.Font.ResourceLoader
    /* JADX INFO: renamed from: a */
    public Object mo21095a(Font font) {
        return AbstractC1816a.m22928a(this.fontFamilyResolver, FontKt.m22814a(font), font.getWeight(), font.getCom.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_STYLE java.lang.String(), 0, 8, null).getValue();
    }
}
