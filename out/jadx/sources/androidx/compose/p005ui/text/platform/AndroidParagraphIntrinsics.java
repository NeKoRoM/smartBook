package androidx.compose.p005ui.text.platform;

import android.graphics.Typeface;
import androidx.compose.p005ui.text.AnnotatedString;
import androidx.compose.p005ui.text.ParagraphIntrinsics;
import androidx.compose.p005ui.text.SpanStyle;
import androidx.compose.p005ui.text.TextStyle;
import androidx.compose.p005ui.text.android.LayoutIntrinsics;
import androidx.compose.p005ui.text.font.FontFamily;
import androidx.compose.p005ui.text.font.FontStyle;
import androidx.compose.p005ui.text.font.FontSynthesis;
import androidx.compose.p005ui.text.font.FontWeight;
import androidx.compose.p005ui.text.font.TypefaceResult;
import androidx.compose.p005ui.text.platform.extensions.TextPaintExtensions_androidKt;
import androidx.compose.p005ui.unit.Density;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.StabilityInferred;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\r\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0012\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006\u0012\u0012\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u00070\u0006\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R#\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR#\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u00070\u00068\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001b\u001a\u0004\b\u001f\u0010\u001dR\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u001a\u0010,\u001a\u00020(8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\"\u0010)\u001a\u0004\b*\u0010+R\u001a\u00101\u001a\u00020-8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b$\u00100R\u001a\u00105\u001a\u0002028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0018\u00103\u001a\u0004\b.\u00104R\u0018\u00109\u001a\u0004\u0018\u0001068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u0014\u0010<\u001a\u00020:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010;R\u001a\u0010A\u001a\u00020=8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b>\u0010?\u001a\u0004\b7\u0010@R\u0014\u0010D\u001a\u00020B8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010CR\u0014\u0010E\u001a\u00020B8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010CR\u0014\u0010G\u001a\u00020:8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010F¨\u0006H"}, m150671d2 = {"Landroidx/compose/ui/text/platform/AndroidParagraphIntrinsics;", "Landroidx/compose/ui/text/ParagraphIntrinsics;", "", "text", "Landroidx/compose/ui/text/TextStyle;", TtmlNode.TAG_STYLE, "", "Landroidx/compose/ui/text/AnnotatedString$Range;", "Landroidx/compose/ui/text/SpanStyle;", "spanStyles", "Landroidx/compose/ui/text/Placeholder;", "placeholders", "Landroidx/compose/ui/text/font/FontFamily$Resolver;", "fontFamilyResolver", "Landroidx/compose/ui/unit/Density;", "density", "<init>", "(Ljava/lang/String;Landroidx/compose/ui/text/TextStyle;Ljava/util/List;Ljava/util/List;Landroidx/compose/ui/text/font/FontFamily$Resolver;Landroidx/compose/ui/unit/Density;)V", "a", "Ljava/lang/String;", "getText", "()Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/compose/ui/text/TextStyle;", "i", "()Landroidx/compose/ui/text/TextStyle;", "c", "Ljava/util/List;", "getSpanStyles", "()Ljava/util/List;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "getPlaceholders", "e", "Landroidx/compose/ui/text/font/FontFamily$Resolver;", "g", "()Landroidx/compose/ui/text/font/FontFamily$Resolver;", "f", "Landroidx/compose/ui/unit/Density;", "getDensity", "()Landroidx/compose/ui/unit/Density;", "Landroidx/compose/ui/text/platform/AndroidTextPaint;", "Landroidx/compose/ui/text/platform/AndroidTextPaint;", CampaignEx.JSON_KEY_AD_K, "()Landroidx/compose/ui/text/platform/AndroidTextPaint;", "textPaint", "", "h", "Ljava/lang/CharSequence;", "()Ljava/lang/CharSequence;", "charSequence", "Landroidx/compose/ui/text/android/LayoutIntrinsics;", "Landroidx/compose/ui/text/android/LayoutIntrinsics;", "()Landroidx/compose/ui/text/android/LayoutIntrinsics;", "layoutIntrinsics", "Landroidx/compose/ui/text/platform/TypefaceDirtyTrackerLinkedList;", "j", "Landroidx/compose/ui/text/platform/TypefaceDirtyTrackerLinkedList;", "resolvedTypefaces", "", "Z", "emojiCompatProcessed", "", "l", "I", "()I", "textDirectionHeuristic", "", "()F", "maxIntrinsicWidth", "minIntrinsicWidth", "()Z", "hasStaleResolvedFonts", "ui-text_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class AndroidParagraphIntrinsics implements ParagraphIntrinsics {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final String text;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final TextStyle style;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final List spanStyles;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final List placeholders;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final FontFamily.Resolver fontFamilyResolver;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final Density density;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final AndroidTextPaint textPaint;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final CharSequence charSequence;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final LayoutIntrinsics layoutIntrinsics;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private TypefaceDirtyTrackerLinkedList resolvedTypefaces;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final boolean emojiCompatProcessed;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final int textDirectionHeuristic;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v3, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.util.List] */
    public AndroidParagraphIntrinsics(String str, TextStyle textStyle, List list, List list2, FontFamily.Resolver resolver, Density density) {
        this.text = str;
        this.style = textStyle;
        this.spanStyles = list;
        this.placeholders = list2;
        this.fontFamilyResolver = resolver;
        this.density = density;
        AndroidTextPaint androidTextPaint = new AndroidTextPaint(1, density.getDensity());
        this.textPaint = androidTextPaint;
        this.emojiCompatProcessed = !AndroidParagraphIntrinsics_androidKt.m23216c(textStyle) ? false : ((Boolean) EmojiCompatStatus.f30491a.mo23236a().getValue()).booleanValue();
        this.textDirectionHeuristic = AndroidParagraphIntrinsics_androidKt.m23217d(textStyle.m22410B(), textStyle.m22440u());
        Function4<FontFamily, FontWeight, FontStyle, FontSynthesis, Typeface> function4 = new Function4<FontFamily, FontWeight, FontStyle, FontSynthesis, Typeface>() { // from class: androidx.compose.ui.text.platform.AndroidParagraphIntrinsics$resolveTypeface$1
            {
                super(4);
            }

            /* JADX INFO: renamed from: b */
            public final Typeface m23213b(FontFamily fontFamily, FontWeight fontWeight, int i3, int i4) {
                State stateMo22797a = this.f30469g.getFontFamilyResolver().mo22797a(fontFamily, fontWeight, i3, i4);
                if (stateMo22797a instanceof TypefaceResult.Immutable) {
                    Object value = stateMo22797a.getValue();
                    Intrinsics.m151742h(value, "null cannot be cast to non-null type android.graphics.Typeface");
                    return (Typeface) value;
                }
                TypefaceDirtyTrackerLinkedList typefaceDirtyTrackerLinkedList = new TypefaceDirtyTrackerLinkedList(stateMo22797a, this.f30469g.resolvedTypefaces);
                this.f30469g.resolvedTypefaces = typefaceDirtyTrackerLinkedList;
                return typefaceDirtyTrackerLinkedList.m23241a();
            }

            @Override // kotlin.jvm.functions.Function4
            /* JADX INFO: renamed from: z */
            public /* bridge */ /* synthetic */ Object mo2346z(Object obj, Object obj2, Object obj3, Object obj4) {
                return m23213b((FontFamily) obj, (FontWeight) obj2, ((FontStyle) obj3).getValue(), ((FontSynthesis) obj4).getValue());
            }
        };
        TextPaintExtensions_androidKt.m23282e(androidTextPaint, textStyle.m22413E());
        SpanStyle spanStyleM23278a = TextPaintExtensions_androidKt.m23278a(androidTextPaint, textStyle.getSpanStyle(), function4, density, !((Collection) list).isEmpty());
        if (spanStyleM23278a != null) {
            int size = list.size() + 1;
            list = new ArrayList(size);
            int i3 = 0;
            while (i3 < size) {
                list.add(i3 == 0 ? new AnnotatedString.Range(spanStyleM23278a, 0, this.text.length()) : (AnnotatedString.Range) this.spanStyles.get(i3 - 1));
                i3++;
            }
        }
        CharSequence charSequenceM23203a = AndroidParagraphHelper_androidKt.m23203a(this.text, this.textPaint.getTextSize(), this.style, list, this.placeholders, this.density, function4, this.emojiCompatProcessed);
        this.charSequence = charSequenceM23203a;
        this.layoutIntrinsics = new LayoutIntrinsics(charSequenceM23203a, this.textPaint, this.textDirectionHeuristic);
    }

    @Override // androidx.compose.p005ui.text.ParagraphIntrinsics
    /* JADX INFO: renamed from: a */
    public float mo22105a() {
        return this.layoutIntrinsics.m22513c();
    }

    @Override // androidx.compose.p005ui.text.ParagraphIntrinsics
    /* JADX INFO: renamed from: b */
    public boolean mo22106b() {
        TypefaceDirtyTrackerLinkedList typefaceDirtyTrackerLinkedList = this.resolvedTypefaces;
        return (typefaceDirtyTrackerLinkedList != null ? typefaceDirtyTrackerLinkedList.m23242b() : false) || (!this.emojiCompatProcessed && AndroidParagraphIntrinsics_androidKt.m23216c(this.style) && ((Boolean) EmojiCompatStatus.f30491a.mo23236a().getValue()).booleanValue());
    }

    @Override // androidx.compose.p005ui.text.ParagraphIntrinsics
    /* JADX INFO: renamed from: d */
    public float mo22107d() {
        return this.layoutIntrinsics.m22512b();
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final CharSequence getCharSequence() {
        return this.charSequence;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final FontFamily.Resolver getFontFamilyResolver() {
        return this.fontFamilyResolver;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final LayoutIntrinsics getLayoutIntrinsics() {
        return this.layoutIntrinsics;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final TextStyle getStyle() {
        return this.style;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final int getTextDirectionHeuristic() {
        return this.textDirectionHeuristic;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final AndroidTextPaint getTextPaint() {
        return this.textPaint;
    }
}
