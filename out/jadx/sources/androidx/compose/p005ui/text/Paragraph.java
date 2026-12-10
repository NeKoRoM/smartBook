package androidx.compose.p005ui.text;

import androidx.compose.p005ui.geometry.Rect;
import androidx.compose.p005ui.graphics.Brush;
import androidx.compose.p005ui.graphics.Canvas;
import androidx.compose.p005ui.graphics.Path;
import androidx.compose.p005ui.graphics.Shadow;
import androidx.compose.p005ui.graphics.drawscope.DrawStyle;
import androidx.compose.p005ui.text.style.ResolvedTextDirection;
import androidx.compose.p005ui.text.style.TextDecoration;
import com.json.C13832nb;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0014\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0002H&¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0002H&¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0002H&¢\u0006\u0004\b\u0010\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0002H&¢\u0006\u0004\b\u0011\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0002H&¢\u0006\u0004\b\u0012\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u0002H&¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0017\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u00022\b\b\u0002\u0010\u0016\u001a\u00020\u0015H&¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H&¢\u0006\u0004\b\u0019\u0010\u0014J\u001f\u0010\u001b\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u0015H&¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\b\u001a\u00020\u0002H&¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\u001d2\u0006\u0010\b\u001a\u00020\u0002H&¢\u0006\u0004\b \u0010\u001fJ\u0017\u0010\"\u001a\u00020\u00022\u0006\u0010!\u001a\u00020\rH&¢\u0006\u0004\b\"\u0010#J\u001a\u0010&\u001a\u00020\u00022\u0006\u0010%\u001a\u00020$H&ø\u0001\u0000¢\u0006\u0004\b&\u0010'J*\u0010.\u001a\u00020-2\u0006\u0010(\u001a\u00020\t2\u0006\u0010*\u001a\u00020)2\u0006\u0010,\u001a\u00020+H&ø\u0001\u0000¢\u0006\u0004\b.\u0010/J\u0017\u00100\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0002H&¢\u0006\u0004\b0\u0010\u000bJ,\u00106\u001a\u0002052\u0006\u00101\u001a\u00020-2\u0006\u00103\u001a\u0002022\b\b\u0001\u00104\u001a\u00020\u0002H&ø\u0001\u0000¢\u0006\u0004\b6\u00107J\u001d\u00108\u001a\u00020-2\u0006\u0010\b\u001a\u00020\u0002H&ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b8\u00109JR\u0010F\u001a\u0002052\u0006\u0010;\u001a\u00020:2\b\b\u0002\u0010=\u001a\u00020<2\n\b\u0002\u0010?\u001a\u0004\u0018\u00010>2\n\b\u0002\u0010A\u001a\u0004\u0018\u00010@2\n\b\u0002\u0010C\u001a\u0004\u0018\u00010B2\b\b\u0002\u0010E\u001a\u00020DH&ø\u0001\u0000¢\u0006\u0004\bF\u0010GJZ\u0010K\u001a\u0002052\u0006\u0010;\u001a\u00020:2\u0006\u0010I\u001a\u00020H2\b\b\u0002\u0010J\u001a\u00020\r2\n\b\u0002\u0010?\u001a\u0004\u0018\u00010>2\n\b\u0002\u0010A\u001a\u0004\u0018\u00010@2\n\b\u0002\u0010C\u001a\u0004\u0018\u00010B2\b\b\u0002\u0010E\u001a\u00020DH&ø\u0001\u0000¢\u0006\u0004\bK\u0010LR\u0014\u0010O\u001a\u00020\r8&X¦\u0004¢\u0006\u0006\u001a\u0004\bM\u0010NR\u0014\u0010Q\u001a\u00020\r8&X¦\u0004¢\u0006\u0006\u001a\u0004\bP\u0010NR\u0014\u0010S\u001a\u00020\r8&X¦\u0004¢\u0006\u0006\u001a\u0004\bR\u0010NR\u0014\u0010U\u001a\u00020\r8&X¦\u0004¢\u0006\u0006\u001a\u0004\bT\u0010NR\u0014\u0010W\u001a\u00020\r8&X¦\u0004¢\u0006\u0006\u001a\u0004\bV\u0010NR\u0014\u0010Y\u001a\u00020\r8&X¦\u0004¢\u0006\u0006\u001a\u0004\bX\u0010NR\u0014\u0010\\\u001a\u00020\u00158&X¦\u0004¢\u0006\u0006\u001a\u0004\bZ\u0010[R\u0014\u0010_\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b]\u0010^R\u001c\u0010c\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0`8&X¦\u0004¢\u0006\u0006\u001a\u0004\ba\u0010b\u0082\u0001\u0001dø\u0001\u0002\u0082\u0002\u0011\n\u0005\b¡\u001e0\u0001\n\u0002\b!\n\u0004\b!0\u0001¨\u0006eÀ\u0006\u0003"}, m150671d2 = {"Landroidx/compose/ui/text/Paragraph;", "", "", "start", TtmlNode.END, "Landroidx/compose/ui/graphics/Path;", "t", "(II)Landroidx/compose/ui/graphics/Path;", "offset", "Landroidx/compose/ui/geometry/Rect;", TtmlNode.TAG_P, "(I)Landroidx/compose/ui/geometry/Rect;", "lineIndex", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(I)F", "c", "g", "o", CampaignEx.JSON_KEY_AD_K, "(I)I", "", "visibleEnd", "l", "(IZ)I", "x", "usePrimaryDirection", "u", "(IZ)F", "Landroidx/compose/ui/text/style/ResolvedTextDirection;", "f", "(I)Landroidx/compose/ui/text/style/ResolvedTextDirection;", "z", "vertical", "m", "(F)I", "Landroidx/compose/ui/geometry/Offset;", C14170v8.h.f104147L, "j", "(J)I", "rect", "Landroidx/compose/ui/text/TextGranularity;", "granularity", "Landroidx/compose/ui/text/TextInclusionStrategy;", "inclusionStrategy", "Landroidx/compose/ui/text/TextRange;", "y", "(Landroidx/compose/ui/geometry/Rect;ILandroidx/compose/ui/text/TextInclusionStrategy;)J", "e", "range", "", "array", "arrayStart", "", C13832nb.f102296q, "(J[FI)V", "h", "(I)J", "Landroidx/compose/ui/graphics/Canvas;", "canvas", "Landroidx/compose/ui/graphics/Color;", "color", "Landroidx/compose/ui/graphics/Shadow;", "shadow", "Landroidx/compose/ui/text/style/TextDecoration;", TtmlNode.ATTR_TTS_TEXT_DECORATION, "Landroidx/compose/ui/graphics/drawscope/DrawStyle;", "drawStyle", "Landroidx/compose/ui/graphics/BlendMode;", "blendMode", CampaignEx.JSON_KEY_AD_Q, "(Landroidx/compose/ui/graphics/Canvas;JLandroidx/compose/ui/graphics/Shadow;Landroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/graphics/drawscope/DrawStyle;I)V", "Landroidx/compose/ui/graphics/Brush;", "brush", "alpha", "v", "(Landroidx/compose/ui/graphics/Canvas;Landroidx/compose/ui/graphics/Brush;FLandroidx/compose/ui/graphics/Shadow;Landroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/graphics/drawscope/DrawStyle;I)V", "getWidth", "()F", "width", "getHeight", "height", "a", "minIntrinsicWidth", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "maxIntrinsicWidth", "i", "firstBaseline", "w", "lastBaseline", "s", "()Z", "didExceedMaxLines", "r", "()I", "lineCount", "", "A", "()Ljava/util/List;", "placeholderRects", "Landroidx/compose/ui/text/AndroidParagraph;", "ui-text_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public interface Paragraph {

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    public static final class DefaultImpls {
    }

    /* JADX INFO: renamed from: A */
    List mo21938A();

    /* JADX INFO: renamed from: a */
    float mo21941a();

    /* JADX INFO: renamed from: b */
    float mo21942b(int lineIndex);

    /* JADX INFO: renamed from: c */
    float mo21943c(int lineIndex);

    /* JADX INFO: renamed from: d */
    float mo21944d();

    /* JADX INFO: renamed from: e */
    Rect mo21945e(int offset);

    /* JADX INFO: renamed from: f */
    ResolvedTextDirection mo21946f(int offset);

    /* JADX INFO: renamed from: g */
    float mo21947g(int lineIndex);

    float getHeight();

    float getWidth();

    /* JADX INFO: renamed from: h */
    long mo21948h(int offset);

    /* JADX INFO: renamed from: i */
    float mo21949i();

    /* JADX INFO: renamed from: j */
    int mo21950j(long position);

    /* JADX INFO: renamed from: k */
    int mo21951k(int lineIndex);

    /* JADX INFO: renamed from: l */
    int mo21952l(int lineIndex, boolean visibleEnd);

    /* JADX INFO: renamed from: m */
    int mo21953m(float vertical);

    /* JADX INFO: renamed from: n */
    void mo21954n(long range, float[] array, int arrayStart);

    /* JADX INFO: renamed from: o */
    float mo21955o(int lineIndex);

    /* JADX INFO: renamed from: p */
    Rect mo21956p(int offset);

    /* JADX INFO: renamed from: q */
    void mo21957q(Canvas canvas, long color, Shadow shadow, TextDecoration textDecoration, DrawStyle drawStyle, int blendMode);

    /* JADX INFO: renamed from: r */
    int mo21958r();

    /* JADX INFO: renamed from: s */
    boolean mo21959s();

    /* JADX INFO: renamed from: t */
    Path mo21960t(int start, int end);

    /* JADX INFO: renamed from: u */
    float mo21961u(int offset, boolean usePrimaryDirection);

    /* JADX INFO: renamed from: v */
    void mo21962v(Canvas canvas, Brush brush, float alpha, Shadow shadow, TextDecoration textDecoration, DrawStyle drawStyle, int blendMode);

    /* JADX INFO: renamed from: w */
    float mo21963w();

    /* JADX INFO: renamed from: x */
    int mo21964x(int offset);

    /* JADX INFO: renamed from: y */
    long mo21965y(Rect rect, int granularity, TextInclusionStrategy inclusionStrategy);

    /* JADX INFO: renamed from: z */
    ResolvedTextDirection mo21966z(int offset);
}
