package androidx.compose.p005ui.text.platform;

import androidx.compose.p005ui.text.EmojiSupportMatch;
import androidx.compose.p005ui.text.ParagraphIntrinsics;
import androidx.compose.p005ui.text.PlatformParagraphStyle;
import androidx.compose.p005ui.text.PlatformTextStyle;
import androidx.compose.p005ui.text.TextStyle;
import androidx.compose.p005ui.text.font.FontFamily;
import androidx.compose.p005ui.text.intl.LocaleList;
import androidx.compose.p005ui.text.style.TextDirection;
import androidx.compose.p005ui.unit.Density;
import androidx.core.text.TextUtilsCompat;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u001a&\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0000ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001aW\u0010\u0016\u001a\u00020\u00152\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0012\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\u000b2\u0012\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\f0\u000b2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0000¢\u0006\u0004\b\u0016\u0010\u0017\"\u0018\u0010\u001b\u001a\u00020\u0018*\u00020\t8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001a\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u001c"}, m150671d2 = {"Landroidx/compose/ui/text/style/TextDirection;", "textDirection", "Landroidx/compose/ui/text/intl/LocaleList;", "localeList", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(ILandroidx/compose/ui/text/intl/LocaleList;)I", "", "text", "Landroidx/compose/ui/text/TextStyle;", TtmlNode.TAG_STYLE, "", "Landroidx/compose/ui/text/AnnotatedString$Range;", "Landroidx/compose/ui/text/SpanStyle;", "spanStyles", "Landroidx/compose/ui/text/Placeholder;", "placeholders", "Landroidx/compose/ui/unit/Density;", "density", "Landroidx/compose/ui/text/font/FontFamily$Resolver;", "fontFamilyResolver", "Landroidx/compose/ui/text/ParagraphIntrinsics;", "a", "(Ljava/lang/String;Landroidx/compose/ui/text/TextStyle;Ljava/util/List;Ljava/util/List;Landroidx/compose/ui/unit/Density;Landroidx/compose/ui/text/font/FontFamily$Resolver;)Landroidx/compose/ui/text/ParagraphIntrinsics;", "", "c", "(Landroidx/compose/ui/text/TextStyle;)Z", "hasEmojiCompat", "ui-text_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class AndroidParagraphIntrinsics_androidKt {
    /* JADX INFO: renamed from: a */
    public static final ParagraphIntrinsics m23214a(String str, TextStyle textStyle, List list, List list2, Density density, FontFamily.Resolver resolver) {
        return new AndroidParagraphIntrinsics(str, textStyle, list, list2, resolver, density);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final boolean m23216c(TextStyle textStyle) {
        PlatformParagraphStyle paragraphSyle;
        PlatformTextStyle platformStyle = textStyle.getPlatformStyle();
        EmojiSupportMatch emojiSupportMatchM22048d = (platformStyle == null || (paragraphSyle = platformStyle.getParagraphSyle()) == null) ? null : EmojiSupportMatch.m22048d(paragraphSyle.getEmojiSupportMatch());
        return !(emojiSupportMatchM22048d == null ? false : EmojiSupportMatch.m22051g(emojiSupportMatchM22048d.getValue(), EmojiSupportMatch.INSTANCE.m22057c()));
    }

    /* JADX INFO: renamed from: d */
    public static final int m23217d(int i3, LocaleList localeList) {
        Locale platformLocale;
        TextDirection.Companion companion = TextDirection.INSTANCE;
        if (TextDirection.m23446j(i3, companion.m23451b())) {
            return 2;
        }
        if (!TextDirection.m23446j(i3, companion.m23452c())) {
            if (TextDirection.m23446j(i3, companion.m23453d())) {
                return 0;
            }
            if (TextDirection.m23446j(i3, companion.m23454e())) {
                return 1;
            }
            if (!(TextDirection.m23446j(i3, companion.m23450a()) ? true : TextDirection.m23446j(i3, companion.m23455f()))) {
                throw new IllegalStateException("Invalid TextDirection.");
            }
            if (localeList == null || (platformLocale = localeList.m23188f(0).getPlatformLocale()) == null) {
                platformLocale = Locale.getDefault();
            }
            int iM27605a = TextUtilsCompat.m27605a(platformLocale);
            if (iM27605a == 0 || iM27605a != 1) {
                return 2;
            }
        }
        return 3;
    }
}
