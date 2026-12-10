package androidx.compose.p005ui.text;

import android.graphics.Paint;
import android.graphics.RectF;
import android.text.Spanned;
import android.text.TextUtils;
import androidx.compose.p005ui.geometry.Offset;
import androidx.compose.p005ui.geometry.Rect;
import androidx.compose.p005ui.geometry.SizeKt;
import androidx.compose.p005ui.graphics.AndroidCanvas_androidKt;
import androidx.compose.p005ui.graphics.AndroidPath_androidKt;
import androidx.compose.p005ui.graphics.Brush;
import androidx.compose.p005ui.graphics.Canvas;
import androidx.compose.p005ui.graphics.Path;
import androidx.compose.p005ui.graphics.RectHelper_androidKt;
import androidx.compose.p005ui.graphics.Shadow;
import androidx.compose.p005ui.graphics.drawscope.DrawStyle;
import androidx.compose.p005ui.text.android.TextLayout;
import androidx.compose.p005ui.text.android.selection.WordBoundary_androidKt;
import androidx.compose.p005ui.text.android.selection.WordIterator;
import androidx.compose.p005ui.text.android.style.PlaceholderSpan;
import androidx.compose.p005ui.text.platform.AndroidParagraphHelper_androidKt;
import androidx.compose.p005ui.text.platform.AndroidParagraphIntrinsics;
import androidx.compose.p005ui.text.platform.AndroidTextPaint;
import androidx.compose.p005ui.text.platform.style.ShaderBrushSpan;
import androidx.compose.p005ui.text.style.LineBreak;
import androidx.compose.p005ui.text.style.ResolvedTextDirection;
import androidx.compose.p005ui.text.style.TextAlign;
import androidx.compose.p005ui.text.style.TextDecoration;
import androidx.compose.p005ui.unit.Constraints;
import androidx.compose.runtime.internal.StabilityInferred;
import com.google.android.gms.ads.RequestConfiguration;
import com.json.C13832nb;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000Ö\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0014\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\r\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001b\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r*\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0014\u001a\u00020\u0006*\u00020\u00112\n\u0010\u0013\u001a\u0006\u0012\u0002\b\u00030\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJQ\u0010#\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u00042\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u00042\u0006\u0010!\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020\u0004H\u0002¢\u0006\u0004\b#\u0010$J\u0017\u0010'\u001a\u00020\u00042\u0006\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b'\u0010(J\u001a\u0010+\u001a\u00020\u00042\u0006\u0010*\u001a\u00020)H\u0016ø\u0001\u0000¢\u0006\u0004\b+\u0010,J*\u00104\u001a\u0002032\u0006\u0010.\u001a\u00020-2\u0006\u00100\u001a\u00020/2\u0006\u00102\u001a\u000201H\u0016ø\u0001\u0000¢\u0006\u0004\b4\u00105J\u0017\u00107\u001a\u00020-2\u0006\u00106\u001a\u00020\u0004H\u0016¢\u0006\u0004\b7\u00108J,\u0010=\u001a\u00020\u00182\u0006\u00109\u001a\u0002032\u0006\u0010;\u001a\u00020:2\b\b\u0001\u0010<\u001a\u00020\u0004H\u0016ø\u0001\u0000¢\u0006\u0004\b=\u0010>J\u001f\u0010B\u001a\u00020A2\u0006\u0010?\u001a\u00020\u00042\u0006\u0010@\u001a\u00020\u0004H\u0016¢\u0006\u0004\bB\u0010CJ\u0017\u0010D\u001a\u00020-2\u0006\u00106\u001a\u00020\u0004H\u0016¢\u0006\u0004\bD\u00108J\u001d\u0010E\u001a\u0002032\u0006\u00106\u001a\u00020\u0004H\u0016ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\bE\u0010FJ\u0017\u0010H\u001a\u00020%2\u0006\u0010G\u001a\u00020\u0004H\u0016¢\u0006\u0004\bH\u0010IJ\u0017\u0010J\u001a\u00020%2\u0006\u0010G\u001a\u00020\u0004H\u0016¢\u0006\u0004\bJ\u0010IJ\u0017\u0010K\u001a\u00020%2\u0006\u0010G\u001a\u00020\u0004H\u0016¢\u0006\u0004\bK\u0010IJ\u0017\u0010L\u001a\u00020%2\u0006\u0010G\u001a\u00020\u0004H\u0016¢\u0006\u0004\bL\u0010IJ\u0017\u0010M\u001a\u00020%2\u0006\u0010G\u001a\u00020\u0004H\u0016¢\u0006\u0004\bM\u0010IJ\u0017\u0010N\u001a\u00020\u00042\u0006\u0010G\u001a\u00020\u0004H\u0016¢\u0006\u0004\bN\u0010OJ\u001f\u0010Q\u001a\u00020\u00042\u0006\u0010G\u001a\u00020\u00042\u0006\u0010P\u001a\u00020\u0006H\u0016¢\u0006\u0004\bQ\u0010RJ\u0017\u0010S\u001a\u00020\u00042\u0006\u00106\u001a\u00020\u0004H\u0016¢\u0006\u0004\bS\u0010OJ\u001f\u0010U\u001a\u00020%2\u0006\u00106\u001a\u00020\u00042\u0006\u0010T\u001a\u00020\u0006H\u0016¢\u0006\u0004\bU\u0010VJ\u0017\u0010X\u001a\u00020W2\u0006\u00106\u001a\u00020\u0004H\u0016¢\u0006\u0004\bX\u0010YJ\u0017\u0010Z\u001a\u00020W2\u0006\u00106\u001a\u00020\u0004H\u0016¢\u0006\u0004\bZ\u0010YJH\u0010e\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\\\u001a\u00020[2\b\u0010^\u001a\u0004\u0018\u00010]2\b\u0010`\u001a\u0004\u0018\u00010_2\b\u0010b\u001a\u0004\u0018\u00010a2\u0006\u0010d\u001a\u00020cH\u0016ø\u0001\u0000¢\u0006\u0004\be\u0010fJP\u0010j\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010h\u001a\u00020g2\u0006\u0010i\u001a\u00020%2\b\u0010^\u001a\u0004\u0018\u00010]2\b\u0010`\u001a\u0004\u0018\u00010_2\b\u0010b\u001a\u0004\u0018\u00010a2\u0006\u0010d\u001a\u00020cH\u0016ø\u0001\u0000¢\u0006\u0004\bj\u0010kR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bl\u0010m\u001a\u0004\bn\u0010oR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bH\u0010p\u001a\u0004\bq\u0010rR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\bJ\u0010s\u001a\u0004\bt\u0010uR\u001d\u0010\t\u001a\u00020\b8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\bv\u0010w\u001a\u0004\bx\u0010yR\u0014\u0010{\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u0010zR#\u0010\u0082\u0001\u001a\u00020|8\u0000X\u0081\u0004¢\u0006\u0014\n\u0004\bX\u0010}\u0012\u0006\b\u0080\u0001\u0010\u0081\u0001\u001a\u0004\b~\u0010\u007fR'\u0010\u0087\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010-0\u0083\u00018\u0016X\u0096\u0004¢\u0006\u000f\n\u0005\bK\u0010\u0084\u0001\u001a\u0006\b\u0085\u0001\u0010\u0086\u0001R\u0017\u0010\u008a\u0001\u001a\u00020%8VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u0088\u0001\u0010\u0089\u0001R\u0017\u0010\u008c\u0001\u001a\u00020%8VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u008b\u0001\u0010\u0089\u0001R\u0016\u0010\u008d\u0001\u001a\u00020%8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bv\u0010\u0089\u0001R\u0016\u0010\u008e\u0001\u001a\u00020%8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bl\u0010\u0089\u0001R\u0017\u0010\u0090\u0001\u001a\u00020%8VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u008f\u0001\u0010\u0089\u0001R\u0017\u0010\u0092\u0001\u001a\u00020%8VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u0091\u0001\u0010\u0089\u0001R\u0016\u0010\u0094\u0001\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u0093\u0001\u0010uR\u0016\u0010\u0096\u0001\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u0095\u0001\u0010rR \u0010\u009b\u0001\u001a\u00030\u0097\u00018@X\u0081\u0004¢\u0006\u0010\u0012\u0006\b\u009a\u0001\u0010\u0081\u0001\u001a\u0006\b\u0098\u0001\u0010\u0099\u0001\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u009c\u0001"}, m150671d2 = {"Landroidx/compose/ui/text/AndroidParagraph;", "Landroidx/compose/ui/text/Paragraph;", "Landroidx/compose/ui/text/platform/AndroidParagraphIntrinsics;", "paragraphIntrinsics", "", "maxLines", "", "ellipsis", "Landroidx/compose/ui/unit/Constraints;", "constraints", "<init>", "(Landroidx/compose/ui/text/platform/AndroidParagraphIntrinsics;IZJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/compose/ui/text/android/TextLayout;", "", "Landroidx/compose/ui/text/platform/style/ShaderBrushSpan;", "D", "(Landroidx/compose/ui/text/android/TextLayout;)[Landroidx/compose/ui/text/platform/style/ShaderBrushSpan;", "Landroid/text/Spanned;", "Ljava/lang/Class;", "clazz", "F", "(Landroid/text/Spanned;Ljava/lang/Class;)Z", "Landroidx/compose/ui/graphics/Canvas;", "canvas", "", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "(Landroidx/compose/ui/graphics/Canvas;)V", "alignment", "justificationMode", "Landroid/text/TextUtils$TruncateAt;", "ellipsize", "hyphens", "breakStrategy", "lineBreakStyle", "lineBreakWordStyle", "B", "(IILandroid/text/TextUtils$TruncateAt;IIIII)Landroidx/compose/ui/text/android/TextLayout;", "", "vertical", "m", "(F)I", "Landroidx/compose/ui/geometry/Offset;", C14170v8.h.f104147L, "j", "(J)I", "Landroidx/compose/ui/geometry/Rect;", "rect", "Landroidx/compose/ui/text/TextGranularity;", "granularity", "Landroidx/compose/ui/text/TextInclusionStrategy;", "inclusionStrategy", "Landroidx/compose/ui/text/TextRange;", "y", "(Landroidx/compose/ui/geometry/Rect;ILandroidx/compose/ui/text/TextInclusionStrategy;)J", "offset", "e", "(I)Landroidx/compose/ui/geometry/Rect;", "range", "", "array", "arrayStart", C13832nb.f102296q, "(J[FI)V", "start", TtmlNode.END, "Landroidx/compose/ui/graphics/Path;", "t", "(II)Landroidx/compose/ui/graphics/Path;", TtmlNode.TAG_P, "h", "(I)J", "lineIndex", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(I)F", "c", "g", "C", "o", CampaignEx.JSON_KEY_AD_K, "(I)I", "visibleEnd", "l", "(IZ)I", "x", "usePrimaryDirection", "u", "(IZ)F", "Landroidx/compose/ui/text/style/ResolvedTextDirection;", "f", "(I)Landroidx/compose/ui/text/style/ResolvedTextDirection;", "z", "Landroidx/compose/ui/graphics/Color;", "color", "Landroidx/compose/ui/graphics/Shadow;", "shadow", "Landroidx/compose/ui/text/style/TextDecoration;", TtmlNode.ATTR_TTS_TEXT_DECORATION, "Landroidx/compose/ui/graphics/drawscope/DrawStyle;", "drawStyle", "Landroidx/compose/ui/graphics/BlendMode;", "blendMode", CampaignEx.JSON_KEY_AD_Q, "(Landroidx/compose/ui/graphics/Canvas;JLandroidx/compose/ui/graphics/Shadow;Landroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/graphics/drawscope/DrawStyle;I)V", "Landroidx/compose/ui/graphics/Brush;", "brush", "alpha", "v", "(Landroidx/compose/ui/graphics/Canvas;Landroidx/compose/ui/graphics/Brush;FLandroidx/compose/ui/graphics/Shadow;Landroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/graphics/drawscope/DrawStyle;I)V", "a", "Landroidx/compose/ui/text/platform/AndroidParagraphIntrinsics;", "getParagraphIntrinsics", "()Landroidx/compose/ui/text/platform/AndroidParagraphIntrinsics;", "I", "getMaxLines", "()I", "Z", "getEllipsis", "()Z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "J", "getConstraints-msEJaDk", "()J", "Landroidx/compose/ui/text/android/TextLayout;", TtmlNode.TAG_LAYOUT, "", "Ljava/lang/CharSequence;", "getCharSequence$ui_text_release", "()Ljava/lang/CharSequence;", "getCharSequence$ui_text_release$annotations", "()V", "charSequence", "", "Ljava/util/List;", "A", "()Ljava/util/List;", "placeholderRects", "getWidth", "()F", "width", "getHeight", "height", "maxIntrinsicWidth", "minIntrinsicWidth", "i", "firstBaseline", "w", "lastBaseline", "s", "didExceedMaxLines", "r", "lineCount", "Landroidx/compose/ui/text/platform/AndroidTextPaint;", "E", "()Landroidx/compose/ui/text/platform/AndroidTextPaint;", "getTextPaint$ui_text_release$annotations", "textPaint", "ui-text_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class AndroidParagraph implements Paragraph {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final AndroidParagraphIntrinsics paragraphIntrinsics;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final int maxLines;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final boolean ellipsis;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final long constraints;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final TextLayout layout;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final CharSequence charSequence;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final List placeholderRects;

    /* JADX INFO: loaded from: classes10.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f29642a;

        static {
            int[] iArr = new int[ResolvedTextDirection.values().length];
            try {
                iArr[ResolvedTextDirection.Ltr.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ResolvedTextDirection.Rtl.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f29642a = iArr;
        }
    }

    private AndroidParagraph(AndroidParagraphIntrinsics androidParagraphIntrinsics, int i3, boolean z2, long j3) {
        List listN;
        Rect rect;
        float fMo21961u;
        float fM22586k;
        int iM22704b;
        float fM22598w;
        float fM22704b;
        float fM22586k2;
        this.paragraphIntrinsics = androidParagraphIntrinsics;
        this.maxLines = i3;
        this.ellipsis = z2;
        this.constraints = j3;
        if (Constraints.m23519m(j3) != 0 || Constraints.m23520n(j3) != 0) {
            throw new IllegalArgumentException("Setting Constraints.minWidth and Constraints.minHeight is not supported, these should be the default zero values instead.");
        }
        if (i3 < 1) {
            throw new IllegalArgumentException("maxLines should be greater than 0");
        }
        TextStyle textStyleM23210i = androidParagraphIntrinsics.getStyle();
        this.charSequence = AndroidParagraph_androidKt.m21979l(textStyleM23210i, z2) ? AndroidParagraph_androidKt.m21977j(androidParagraphIntrinsics.getCharSequence()) : androidParagraphIntrinsics.getCharSequence();
        int iM21980m = AndroidParagraph_androidKt.m21980m(textStyleM23210i.m22445z());
        boolean zM23417k = TextAlign.m23417k(textStyleM23210i.m22445z(), TextAlign.INSTANCE.m23423c());
        int iM21982o = AndroidParagraph_androidKt.m21982o(textStyleM23210i.m22441v().getHyphens());
        int iM21981n = AndroidParagraph_androidKt.m21981n(LineBreak.m23328g(textStyleM23210i.m22437r()));
        int iM21983p = AndroidParagraph_androidKt.m21983p(LineBreak.m23329h(textStyleM23210i.m22437r()));
        int iM21984q = AndroidParagraph_androidKt.m21984q(LineBreak.m23330i(textStyleM23210i.m22437r()));
        TextUtils.TruncateAt truncateAt = z2 ? TextUtils.TruncateAt.END : null;
        TextLayout textLayoutM21934B = m21934B(iM21980m, zM23417k ? 1 : 0, truncateAt, i3, iM21982o, iM21981n, iM21983p, iM21984q);
        if (!z2 || textLayoutM21934B.m22583f() <= Constraints.m23517k(j3) || i3 <= 1) {
            this.layout = textLayoutM21934B;
        } else {
            int iM21978k = AndroidParagraph_androidKt.m21978k(textLayoutM21934B, Constraints.m23517k(j3));
            if (iM21978k >= 0 && iM21978k != i3) {
                textLayoutM21934B = m21934B(iM21980m, zM23417k ? 1 : 0, truncateAt, RangesKt.m151903d(iM21978k, 1), iM21982o, iM21981n, iM21983p, iM21984q);
            }
            this.layout = textLayoutM21934B;
        }
        m21940E().m23226e(textStyleM23210i.m22426g(), SizeKt.m17544a(getWidth(), getHeight()), textStyleM23210i.m22423d());
        ShaderBrushSpan[] shaderBrushSpanArrM21935D = m21935D(this.layout);
        if (shaderBrushSpanArrM21935D != null) {
            Iterator itM151696a = ArrayIteratorKt.m151696a(shaderBrushSpanArrM21935D);
            while (itM151696a.hasNext()) {
                ((ShaderBrushSpan) itM151696a.next()).m23291c(SizeKt.m17544a(getWidth(), getHeight()));
            }
        }
        CharSequence charSequence = this.charSequence;
        if (charSequence instanceof Spanned) {
            Spanned spanned = (Spanned) charSequence;
            Object[] spans = spanned.getSpans(0, charSequence.length(), PlaceholderSpan.class);
            ArrayList arrayList = new ArrayList(spans.length);
            for (Object obj : spans) {
                PlaceholderSpan placeholderSpan = (PlaceholderSpan) obj;
                int spanStart = spanned.getSpanStart(placeholderSpan);
                int spanEnd = spanned.getSpanEnd(placeholderSpan);
                int iM22592q = this.layout.m22592q(spanStart);
                boolean z3 = iM22592q >= this.maxLines;
                boolean z4 = this.layout.m22589n(iM22592q) > 0 && spanEnd > this.layout.m22590o(iM22592q);
                boolean z5 = spanEnd > this.layout.m22591p(iM22592q);
                if (z4 || z5 || z3) {
                    rect = null;
                } else {
                    int i4 = WhenMappings.f29642a[mo21966z(spanStart).ordinal()];
                    if (i4 == 1) {
                        fMo21961u = mo21961u(spanStart, true);
                    } else {
                        if (i4 != 2) {
                            throw new NoWhenBranchMatchedException();
                        }
                        fMo21961u = mo21961u(spanStart, true) - placeholderSpan.m22706d();
                    }
                    float fM22706d = placeholderSpan.m22706d() + fMo21961u;
                    TextLayout textLayout = this.layout;
                    switch (placeholderSpan.getVerticalAlign()) {
                        case 0:
                            fM22586k = textLayout.m22586k(iM22592q);
                            iM22704b = placeholderSpan.m22704b();
                            fM22598w = fM22586k - iM22704b;
                            rect = new Rect(fMo21961u, fM22598w, fM22706d, placeholderSpan.m22704b() + fM22598w);
                            break;
                        case 1:
                            fM22598w = textLayout.m22598w(iM22592q);
                            rect = new Rect(fMo21961u, fM22598w, fM22706d, placeholderSpan.m22704b() + fM22598w);
                            break;
                        case 2:
                            fM22586k = textLayout.m22587l(iM22592q);
                            iM22704b = placeholderSpan.m22704b();
                            fM22598w = fM22586k - iM22704b;
                            rect = new Rect(fMo21961u, fM22598w, fM22706d, placeholderSpan.m22704b() + fM22598w);
                            break;
                        case 3:
                            fM22598w = ((textLayout.m22598w(iM22592q) + textLayout.m22587l(iM22592q)) - placeholderSpan.m22704b()) / 2;
                            rect = new Rect(fMo21961u, fM22598w, fM22706d, placeholderSpan.m22704b() + fM22598w);
                            break;
                        case 4:
                            fM22704b = placeholderSpan.m22703a().ascent;
                            fM22586k2 = textLayout.m22586k(iM22592q);
                            fM22598w = fM22704b + fM22586k2;
                            rect = new Rect(fMo21961u, fM22598w, fM22706d, placeholderSpan.m22704b() + fM22598w);
                            break;
                        case 5:
                            fM22598w = (placeholderSpan.m22703a().descent + textLayout.m22586k(iM22592q)) - placeholderSpan.m22704b();
                            rect = new Rect(fMo21961u, fM22598w, fM22706d, placeholderSpan.m22704b() + fM22598w);
                            break;
                        case 6:
                            Paint.FontMetricsInt fontMetricsIntM22703a = placeholderSpan.m22703a();
                            fM22704b = ((fontMetricsIntM22703a.ascent + fontMetricsIntM22703a.descent) - placeholderSpan.m22704b()) / 2;
                            fM22586k2 = textLayout.m22586k(iM22592q);
                            fM22598w = fM22704b + fM22586k2;
                            rect = new Rect(fMo21961u, fM22598w, fM22706d, placeholderSpan.m22704b() + fM22598w);
                            break;
                        default:
                            throw new IllegalStateException("unexpected verticalAlignment");
                    }
                }
                arrayList.add(rect);
            }
            listN = arrayList;
        } else {
            listN = CollectionsKt.m151042n();
        }
        this.placeholderRects = listN;
    }

    public /* synthetic */ AndroidParagraph(AndroidParagraphIntrinsics androidParagraphIntrinsics, int i3, boolean z2, long j3, DefaultConstructorMarker defaultConstructorMarker) {
        this(androidParagraphIntrinsics, i3, z2, j3);
    }

    /* JADX INFO: renamed from: B */
    private final TextLayout m21934B(int alignment, int justificationMode, TextUtils.TruncateAt ellipsize, int maxLines, int hyphens, int breakStrategy, int lineBreakStyle, int lineBreakWordStyle) {
        return new TextLayout(this.charSequence, getWidth(), m21940E(), alignment, ellipsize, this.paragraphIntrinsics.getTextDirectionHeuristic(), 1.0f, 0.0f, AndroidParagraphHelper_androidKt.m23204b(this.paragraphIntrinsics.getStyle()), true, maxLines, breakStrategy, lineBreakStyle, lineBreakWordStyle, hyphens, justificationMode, null, null, this.paragraphIntrinsics.getLayoutIntrinsics(), 196736, null);
    }

    /* JADX INFO: renamed from: D */
    private final ShaderBrushSpan[] m21935D(TextLayout textLayout) {
        if (!(textLayout.m22572G() instanceof Spanned)) {
            return null;
        }
        CharSequence charSequenceM22572G = textLayout.m22572G();
        Intrinsics.m151742h(charSequenceM22572G, "null cannot be cast to non-null type android.text.Spanned");
        if (!m21936F((Spanned) charSequenceM22572G, ShaderBrushSpan.class)) {
            return null;
        }
        CharSequence charSequenceM22572G2 = textLayout.m22572G();
        Intrinsics.m151742h(charSequenceM22572G2, "null cannot be cast to non-null type android.text.Spanned");
        return (ShaderBrushSpan[]) ((Spanned) charSequenceM22572G2).getSpans(0, textLayout.m22572G().length(), ShaderBrushSpan.class);
    }

    /* JADX INFO: renamed from: F */
    private final boolean m21936F(Spanned spanned, Class cls) {
        return spanned.nextSpanTransition(-1, spanned.length(), cls) != spanned.length();
    }

    /* JADX INFO: renamed from: G */
    private final void m21937G(Canvas canvas) {
        android.graphics.Canvas canvasM17580d = AndroidCanvas_androidKt.m17580d(canvas);
        if (mo21959s()) {
            canvasM17580d.save();
            canvasM17580d.clipRect(0.0f, 0.0f, getWidth(), getHeight());
        }
        this.layout.m22577L(canvasM17580d);
        if (mo21959s()) {
            canvasM17580d.restore();
        }
    }

    @Override // androidx.compose.p005ui.text.Paragraph
    /* JADX INFO: renamed from: A, reason: from getter */
    public List getPlaceholderRects() {
        return this.placeholderRects;
    }

    /* JADX INFO: renamed from: C */
    public float m21939C(int lineIndex) {
        return this.layout.m22586k(lineIndex);
    }

    /* JADX INFO: renamed from: E */
    public final AndroidTextPaint m21940E() {
        return this.paragraphIntrinsics.getTextPaint();
    }

    @Override // androidx.compose.p005ui.text.Paragraph
    /* JADX INFO: renamed from: a */
    public float mo21941a() {
        return this.paragraphIntrinsics.mo22105a();
    }

    @Override // androidx.compose.p005ui.text.Paragraph
    /* JADX INFO: renamed from: b */
    public float mo21942b(int lineIndex) {
        return this.layout.m22595t(lineIndex);
    }

    @Override // androidx.compose.p005ui.text.Paragraph
    /* JADX INFO: renamed from: c */
    public float mo21943c(int lineIndex) {
        return this.layout.m22596u(lineIndex);
    }

    @Override // androidx.compose.p005ui.text.Paragraph
    /* JADX INFO: renamed from: d */
    public float mo21944d() {
        return this.paragraphIntrinsics.mo22107d();
    }

    @Override // androidx.compose.p005ui.text.Paragraph
    /* JADX INFO: renamed from: e */
    public Rect mo21945e(int offset) {
        if (offset >= 0 && offset < this.charSequence.length()) {
            RectF rectFM22580c = this.layout.m22580c(offset);
            return new Rect(rectFM22580c.left, rectFM22580c.top, rectFM22580c.right, rectFM22580c.bottom);
        }
        throw new IllegalArgumentException(("offset(" + offset + ") is out of bounds [0," + this.charSequence.length() + ')').toString());
    }

    @Override // androidx.compose.p005ui.text.Paragraph
    /* JADX INFO: renamed from: f */
    public ResolvedTextDirection mo21946f(int offset) {
        return this.layout.m22601z(this.layout.m22592q(offset)) == 1 ? ResolvedTextDirection.Ltr : ResolvedTextDirection.Rtl;
    }

    @Override // androidx.compose.p005ui.text.Paragraph
    /* JADX INFO: renamed from: g */
    public float mo21947g(int lineIndex) {
        return this.layout.m22598w(lineIndex);
    }

    @Override // androidx.compose.p005ui.text.Paragraph
    public float getHeight() {
        return this.layout.m22583f();
    }

    @Override // androidx.compose.p005ui.text.Paragraph
    public float getWidth() {
        return Constraints.m23518l(this.constraints);
    }

    @Override // androidx.compose.p005ui.text.Paragraph
    /* JADX INFO: renamed from: h */
    public long mo21948h(int offset) {
        WordIterator wordIteratorM22574I = this.layout.m22574I();
        return TextRangeKt.m22402b(WordBoundary_androidKt.m22675b(wordIteratorM22574I, offset), WordBoundary_androidKt.m22674a(wordIteratorM22574I, offset));
    }

    @Override // androidx.compose.p005ui.text.Paragraph
    /* JADX INFO: renamed from: i */
    public float mo21949i() {
        return m21939C(0);
    }

    @Override // androidx.compose.p005ui.text.Paragraph
    /* JADX INFO: renamed from: j */
    public int mo21950j(long position) {
        return this.layout.m22600y(this.layout.m22593r((int) Offset.m17463n(position)), Offset.m17462m(position));
    }

    @Override // androidx.compose.p005ui.text.Paragraph
    /* JADX INFO: renamed from: k */
    public int mo21951k(int lineIndex) {
        return this.layout.m22597v(lineIndex);
    }

    @Override // androidx.compose.p005ui.text.Paragraph
    /* JADX INFO: renamed from: l */
    public int mo21952l(int lineIndex, boolean visibleEnd) {
        return visibleEnd ? this.layout.m22599x(lineIndex) : this.layout.m22591p(lineIndex);
    }

    @Override // androidx.compose.p005ui.text.Paragraph
    /* JADX INFO: renamed from: m */
    public int mo21953m(float vertical) {
        return this.layout.m22593r((int) vertical);
    }

    @Override // androidx.compose.p005ui.text.Paragraph
    /* JADX INFO: renamed from: n */
    public void mo21954n(long range, float[] array, int arrayStart) {
        this.layout.m22578a(TextRange.m22393l(range), TextRange.m22392k(range), array, arrayStart);
    }

    @Override // androidx.compose.p005ui.text.Paragraph
    /* JADX INFO: renamed from: o */
    public float mo21955o(int lineIndex) {
        return this.layout.m22587l(lineIndex);
    }

    @Override // androidx.compose.p005ui.text.Paragraph
    /* JADX INFO: renamed from: p */
    public Rect mo21956p(int offset) {
        if (offset >= 0 && offset <= this.charSequence.length()) {
            float fM22564B = TextLayout.m22564B(this.layout, offset, false, 2, null);
            int iM22592q = this.layout.m22592q(offset);
            return new Rect(fM22564B, this.layout.m22598w(iM22592q), fM22564B, this.layout.m22587l(iM22592q));
        }
        throw new IllegalArgumentException(("offset(" + offset + ") is out of bounds [0," + this.charSequence.length() + ']').toString());
    }

    @Override // androidx.compose.p005ui.text.Paragraph
    /* JADX INFO: renamed from: q */
    public void mo21957q(Canvas canvas, long color, Shadow shadow, TextDecoration textDecoration, DrawStyle drawStyle, int blendMode) {
        int backingBlendMode = m21940E().getBackingBlendMode();
        AndroidTextPaint androidTextPaintM21940E = m21940E();
        androidTextPaintM21940E.m23227f(color);
        androidTextPaintM21940E.m23229h(shadow);
        androidTextPaintM21940E.m23230i(textDecoration);
        androidTextPaintM21940E.m23228g(drawStyle);
        androidTextPaintM21940E.m23225d(blendMode);
        m21937G(canvas);
        m21940E().m23225d(backingBlendMode);
    }

    @Override // androidx.compose.p005ui.text.Paragraph
    /* JADX INFO: renamed from: r */
    public int mo21958r() {
        return this.layout.getLineCount();
    }

    @Override // androidx.compose.p005ui.text.Paragraph
    /* JADX INFO: renamed from: s */
    public boolean mo21959s() {
        return this.layout.getDidExceedMaxLines();
    }

    @Override // androidx.compose.p005ui.text.Paragraph
    /* JADX INFO: renamed from: t */
    public Path mo21960t(int start, int end) {
        if (start >= 0 && start <= end && end <= this.charSequence.length()) {
            android.graphics.Path path = new android.graphics.Path();
            this.layout.m22571F(start, end, path);
            return AndroidPath_androidKt.m17688c(path);
        }
        throw new IllegalArgumentException(("start(" + start + ") or end(" + end + ") is out of range [0.." + this.charSequence.length() + "], or start > end!").toString());
    }

    @Override // androidx.compose.p005ui.text.Paragraph
    /* JADX INFO: renamed from: u */
    public float mo21961u(int offset, boolean usePrimaryDirection) {
        return usePrimaryDirection ? TextLayout.m22564B(this.layout, offset, false, 2, null) : TextLayout.m22565E(this.layout, offset, false, 2, null);
    }

    @Override // androidx.compose.p005ui.text.Paragraph
    /* JADX INFO: renamed from: v */
    public void mo21962v(Canvas canvas, Brush brush, float alpha, Shadow shadow, TextDecoration textDecoration, DrawStyle drawStyle, int blendMode) {
        int backingBlendMode = m21940E().getBackingBlendMode();
        AndroidTextPaint androidTextPaintM21940E = m21940E();
        androidTextPaintM21940E.m23226e(brush, SizeKt.m17544a(getWidth(), getHeight()), alpha);
        androidTextPaintM21940E.m23229h(shadow);
        androidTextPaintM21940E.m23230i(textDecoration);
        androidTextPaintM21940E.m23228g(drawStyle);
        androidTextPaintM21940E.m23225d(blendMode);
        m21937G(canvas);
        m21940E().m23225d(backingBlendMode);
    }

    @Override // androidx.compose.p005ui.text.Paragraph
    /* JADX INFO: renamed from: w */
    public float mo21963w() {
        return m21939C(mo21958r() - 1);
    }

    @Override // androidx.compose.p005ui.text.Paragraph
    /* JADX INFO: renamed from: x */
    public int mo21964x(int offset) {
        return this.layout.m22592q(offset);
    }

    @Override // androidx.compose.p005ui.text.Paragraph
    /* JADX INFO: renamed from: y */
    public long mo21965y(Rect rect, int granularity, final TextInclusionStrategy inclusionStrategy) {
        int[] iArrM22569C = this.layout.m22569C(RectHelper_androidKt.m18085c(rect), AndroidParagraph_androidKt.m21985r(granularity), new Function2<RectF, RectF, Boolean>() { // from class: androidx.compose.ui.text.AndroidParagraph$getRangeForRect$range$1
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(RectF rectF, RectF rectF2) {
                return Boolean.valueOf(inclusionStrategy.mo22323a(RectHelper_androidKt.m18088f(rectF), RectHelper_androidKt.m18088f(rectF2)));
            }
        });
        return iArrM22569C == null ? TextRange.INSTANCE.m22400a() : TextRangeKt.m22402b(iArrM22569C[0], iArrM22569C[1]);
    }

    @Override // androidx.compose.p005ui.text.Paragraph
    /* JADX INFO: renamed from: z */
    public ResolvedTextDirection mo21966z(int offset) {
        return this.layout.m22576K(offset) ? ResolvedTextDirection.Rtl : ResolvedTextDirection.Ltr;
    }
}
