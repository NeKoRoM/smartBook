package androidx.compose.p005ui.text.platform;

import android.text.Spannable;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import androidx.compose.p005ui.text.EmojiSupportMatch;
import androidx.compose.p005ui.text.PlatformParagraphStyle;
import androidx.compose.p005ui.text.PlatformTextStyle;
import androidx.compose.p005ui.text.TextStyle;
import androidx.compose.p005ui.text.platform.extensions.PlaceholderExtensions_androidKt;
import androidx.compose.p005ui.text.platform.extensions.SpannableExtensions_androidKt;
import androidx.compose.p005ui.text.style.LineHeightStyle;
import androidx.compose.p005ui.text.style.TextDecoration;
import androidx.compose.p005ui.text.style.TextIndent;
import androidx.compose.p005ui.unit.Density;
import androidx.compose.p005ui.unit.TextUnitKt;
import androidx.emoji2.text.EmojiCompat;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000[\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\r\n\u0002\b\u0004\n\u0002\b\u0004*\u0001\u001c\u001a\u0087\u0001\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00062\u0012\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u00070\u00062\u0006\u0010\r\u001a\u00020\f2&\u0010\u0014\u001a\"\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u000e2\u0006\u0010\u0016\u001a\u00020\u0015H\u0000¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u0013\u0010\u001a\u001a\u00020\u0015*\u00020\u0004H\u0000¢\u0006\u0004\b\u001a\u0010\u001b\"\u0014\u0010\u001e\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u001d¨\u0006\u001f"}, m150671d2 = {"", "text", "", "contextFontSize", "Landroidx/compose/ui/text/TextStyle;", "contextTextStyle", "", "Landroidx/compose/ui/text/AnnotatedString$Range;", "Landroidx/compose/ui/text/SpanStyle;", "spanStyles", "Landroidx/compose/ui/text/Placeholder;", "placeholders", "Landroidx/compose/ui/unit/Density;", "density", "Lkotlin/Function4;", "Landroidx/compose/ui/text/font/FontFamily;", "Landroidx/compose/ui/text/font/FontWeight;", "Landroidx/compose/ui/text/font/FontStyle;", "Landroidx/compose/ui/text/font/FontSynthesis;", "Landroid/graphics/Typeface;", "resolveTypeface", "", "useEmojiCompat", "", "a", "(Ljava/lang/String;FLandroidx/compose/ui/text/TextStyle;Ljava/util/List;Ljava/util/List;Landroidx/compose/ui/unit/Density;Lkotlin/jvm/functions/Function4;Z)Ljava/lang/CharSequence;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/ui/text/TextStyle;)Z", "androidx/compose/ui/text/platform/AndroidParagraphHelper_androidKt$NoopSpan$1", "Landroidx/compose/ui/text/platform/AndroidParagraphHelper_androidKt$NoopSpan$1;", "NoopSpan", "ui-text_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class AndroidParagraphHelper_androidKt {

    /* JADX INFO: renamed from: a */
    private static final AndroidParagraphHelper_androidKt$NoopSpan$1 f30456a = new CharacterStyle() { // from class: androidx.compose.ui.text.platform.AndroidParagraphHelper_androidKt$NoopSpan$1
        @Override // android.text.style.CharacterStyle
        public void updateDrawState(TextPaint p2) {
        }
    };

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v13, types: [androidx.emoji2.text.EmojiCompat] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v2, types: [int] */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX INFO: renamed from: a */
    public static final CharSequence m23203a(String str, float f3, TextStyle textStyle, List list, List list2, Density density, Function4 function4, boolean z2) {
        CharSequence charSequenceM30434u;
        PlatformParagraphStyle paragraphSyle;
        if (z2 && EmojiCompat.m30420k()) {
            PlatformTextStyle platformStyle = textStyle.getPlatformStyle();
            EmojiSupportMatch emojiSupportMatchM22048d = (platformStyle == null || (paragraphSyle = platformStyle.getParagraphSyle()) == null) ? null : EmojiSupportMatch.m22048d(paragraphSyle.getEmojiSupportMatch());
            charSequenceM30434u = EmojiCompat.m30416c().m30434u(str, 0, str.length(), Integer.MAX_VALUE, emojiSupportMatchM22048d == null ? 0 : EmojiSupportMatch.m22051g(emojiSupportMatchM22048d.getValue(), EmojiSupportMatch.INSTANCE.m22055a()));
            Intrinsics.m151741g(charSequenceM30434u);
        } else {
            charSequenceM30434u = str;
        }
        if (list.isEmpty() && list2.isEmpty() && Intrinsics.m151739e(textStyle.m22412D(), TextIndent.INSTANCE.m23474a()) && TextUnitKt.m23668g(textStyle.m22438s())) {
            return charSequenceM30434u;
        }
        Spannable spannableString = charSequenceM30434u instanceof Spannable ? (Spannable) charSequenceM30434u : new SpannableString(charSequenceM30434u);
        if (Intrinsics.m151739e(textStyle.m22409A(), TextDecoration.INSTANCE.m23436d())) {
            SpannableExtensions_androidKt.m23272u(spannableString, f30456a, 0, str.length());
        }
        if (m23204b(textStyle) && textStyle.m22439t() == null) {
            SpannableExtensions_androidKt.m23269r(spannableString, textStyle.m22438s(), f3, density);
        } else {
            LineHeightStyle lineHeightStyleM22439t = textStyle.m22439t();
            if (lineHeightStyleM22439t == null) {
                lineHeightStyleM22439t = LineHeightStyle.INSTANCE.m23393a();
            }
            SpannableExtensions_androidKt.m23268q(spannableString, textStyle.m22438s(), f3, density, lineHeightStyleM22439t);
        }
        SpannableExtensions_androidKt.m23276y(spannableString, textStyle.m22412D(), f3, density);
        SpannableExtensions_androidKt.m23274w(spannableString, textStyle, list, density, function4);
        PlaceholderExtensions_androidKt.m23251d(spannableString, list2, density);
        return spannableString;
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m23204b(TextStyle textStyle) {
        PlatformParagraphStyle paragraphSyle;
        PlatformTextStyle platformStyle = textStyle.getPlatformStyle();
        if (platformStyle == null || (paragraphSyle = platformStyle.getParagraphSyle()) == null) {
            return false;
        }
        return paragraphSyle.getIncludeFontPadding();
    }
}
