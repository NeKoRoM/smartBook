package androidx.compose.p005ui.graphics.layer;

import android.graphics.Matrix;
import android.graphics.Outline;
import androidx.compose.p005ui.graphics.Canvas;
import androidx.compose.p005ui.graphics.Color;
import androidx.compose.p005ui.graphics.ColorFilter;
import androidx.compose.p005ui.graphics.RenderEffect;
import androidx.compose.p005ui.graphics.drawscope.DrawScope;
import androidx.compose.p005ui.unit.Density;
import androidx.compose.p005ui.unit.LayoutDirection;
import com.google.android.gms.ads.RequestConfiguration;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import okhttp3.internal.p420ws.WebSocketProtocol;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\b`\u0018\u0000 /2\u00020\u0001:\u0001oJ*\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H&ø\u0001\u0000¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\f\u001a\u00020\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\nH&¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0004\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000eH&¢\u0006\u0004\b\u0004\u0010\u0010J@\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0017\u0010\u001a\u001a\u0013\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00070\u0017¢\u0006\u0002\b\u0019H&¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0007H&¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH&¢\u0006\u0004\b \u0010!R\"\u0010'\u001a\u00020\"8&@&X¦\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\f\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\"\u0010-\u001a\u00020(8&@&X¦\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\f\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\u001c\u00103\u001a\u00020.8&@&X¦\u000e¢\u0006\f\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\"\u00107\u001a\u0002048&@&X¦\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\f\u001a\u0004\b5\u0010$\"\u0004\b6\u0010&R\u001e\u0010=\u001a\u0004\u0018\u0001088&@&X¦\u000e¢\u0006\f\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\u001c\u0010@\u001a\u00020.8&@&X¦\u000e¢\u0006\f\u001a\u0004\b>\u00100\"\u0004\b?\u00102R\u001c\u0010C\u001a\u00020.8&@&X¦\u000e¢\u0006\f\u001a\u0004\bA\u00100\"\u0004\bB\u00102R\u001c\u0010F\u001a\u00020.8&@&X¦\u000e¢\u0006\f\u001a\u0004\bD\u00100\"\u0004\bE\u00102R\u001c\u0010I\u001a\u00020.8&@&X¦\u000e¢\u0006\f\u001a\u0004\bG\u00100\"\u0004\bH\u00102R\u001c\u0010K\u001a\u00020.8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0003\u00100\"\u0004\bJ\u00102R\"\u0010O\u001a\u00020L8&@&X¦\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\f\u001a\u0004\bM\u0010*\"\u0004\bN\u0010,R\"\u0010R\u001a\u00020L8&@&X¦\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\f\u001a\u0004\bP\u0010*\"\u0004\bQ\u0010,R\u001c\u0010U\u001a\u00020.8&@&X¦\u000e¢\u0006\f\u001a\u0004\bS\u00100\"\u0004\bT\u00102R\u001c\u0010X\u001a\u00020.8&@&X¦\u000e¢\u0006\f\u001a\u0004\bV\u00100\"\u0004\bW\u00102R\u001c\u0010[\u001a\u00020.8&@&X¦\u000e¢\u0006\f\u001a\u0004\bY\u00100\"\u0004\bZ\u00102R\u001c\u0010^\u001a\u00020.8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\\\u00100\"\u0004\b]\u00102R\u001c\u0010d\u001a\u00020_8&@&X¦\u000e¢\u0006\f\u001a\u0004\b`\u0010a\"\u0004\bb\u0010cR\u001e\u0010j\u001a\u0004\u0018\u00010e8&@&X¦\u000e¢\u0006\f\u001a\u0004\bf\u0010g\"\u0004\bh\u0010iR\u001c\u0010k\u001a\u00020_8&@&X¦\u000e¢\u0006\f\u001a\u0004\bk\u0010a\"\u0004\bl\u0010cR\u0014\u0010n\u001a\u00020_8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bm\u0010aø\u0001\u0002\u0082\u0002\u0011\n\u0005\b¡\u001e0\u0001\n\u0002\b!\n\u0004\b!0\u0001¨\u0006pÀ\u0006\u0001"}, m150671d2 = {"Landroidx/compose/ui/graphics/layer/GraphicsLayerImpl;", "", "", "x", "y", "Landroidx/compose/ui/unit/IntSize;", "size", "", "D", "(IIJ)V", "Landroid/graphics/Outline;", "outline", C13832nb.f102296q, "(Landroid/graphics/Outline;)V", "Landroidx/compose/ui/graphics/Canvas;", "canvas", "(Landroidx/compose/ui/graphics/Canvas;)V", "Landroidx/compose/ui/unit/Density;", "density", "Landroidx/compose/ui/unit/LayoutDirection;", "layoutDirection", "Landroidx/compose/ui/graphics/layer/GraphicsLayer;", "layer", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "Lkotlin/ExtensionFunctionType;", "block", "B", "(Landroidx/compose/ui/unit/Density;Landroidx/compose/ui/unit/LayoutDirection;Landroidx/compose/ui/graphics/layer/GraphicsLayer;Lkotlin/jvm/functions/Function1;)V", TtmlNode.TAG_P, "()V", "Landroid/graphics/Matrix;", "w", "()Landroid/graphics/Matrix;", "Landroidx/compose/ui/graphics/layer/CompositingStrategy;", "C", "()I", "O", "(I)V", "compositingStrategy", "Landroidx/compose/ui/geometry/Offset;", "getPivotOffset-F1C5BW0", "()J", "M", "(J)V", "pivotOffset", "", "a", "()F", "c", "(F)V", "alpha", "Landroidx/compose/ui/graphics/BlendMode;", CampaignEx.JSON_KEY_AD_Q, "setBlendMode-s9anfk8", "blendMode", "Landroidx/compose/ui/graphics/ColorFilter;", "o", "()Landroidx/compose/ui/graphics/ColorFilter;", "setColorFilter", "(Landroidx/compose/ui/graphics/ColorFilter;)V", "colorFilter", "J", "i", "scaleX", "N", CampaignEx.JSON_KEY_AD_K, "scaleY", "A", "l", "translationX", "z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "translationY", "u", "shadowElevation", "Landroidx/compose/ui/graphics/Color;", "I", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "ambientShadowColor", "v", "H", "spotShadowColor", "L", "f", "rotationX", "E", "g", "rotationY", "F", "h", "rotationZ", "r", "e", "cameraDistance", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Z", "s", "(Z)V", "clip", "Landroidx/compose/ui/graphics/RenderEffect;", "t", "()Landroidx/compose/ui/graphics/RenderEffect;", "j", "(Landroidx/compose/ui/graphics/RenderEffect;)V", "renderEffect", "isInvalidated", "K", "m", "hasDisplayList", "Companion", "ui-graphics_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public interface GraphicsLayerImpl {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.f26921a;

    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R(\u0010\f\u001a\u0013\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0002\b\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, m150671d2 = {"Landroidx/compose/ui/graphics/layer/GraphicsLayerImpl$Companion;", "", "<init>", "()V", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "", "Lkotlin/ExtensionFunctionType;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lkotlin/jvm/functions/Function1;", "a", "()Lkotlin/jvm/functions/Function1;", "DefaultDrawBlock", "ui-graphics_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ Companion f26921a = new Companion();

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private static final Function1 DefaultDrawBlock = new Function1<DrawScope, Unit>() { // from class: androidx.compose.ui.graphics.layer.GraphicsLayerImpl$Companion$DefaultDrawBlock$1
            /* JADX INFO: renamed from: b */
            public final void m18642b(DrawScope drawScope) {
                DrawScope.CC.m18473o(drawScope, Color.INSTANCE.m17841e(), 0L, 0L, 0.0f, null, null, 0, WebSocketProtocol.PAYLOAD_SHORT, null);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m18642b((DrawScope) obj);
                return Unit.f175455a;
            }
        };

        private Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final Function1 m18641a() {
            return DefaultDrawBlock;
        }
    }

    /* JADX INFO: renamed from: A */
    float mo18600A();

    /* JADX INFO: renamed from: B */
    void mo18601B(Density density, LayoutDirection layoutDirection, GraphicsLayer layer, Function1 block);

    /* JADX INFO: renamed from: C */
    int mo18602C();

    /* JADX INFO: renamed from: D */
    void mo18603D(int x2, int y2, long size);

    /* JADX INFO: renamed from: E */
    float mo18604E();

    /* JADX INFO: renamed from: F */
    float mo18605F();

    /* JADX INFO: renamed from: G */
    void mo18606G(long j3);

    /* JADX INFO: renamed from: H */
    void mo18607H(long j3);

    /* JADX INFO: renamed from: I */
    long mo18608I();

    /* JADX INFO: renamed from: J */
    float mo18609J();

    /* JADX INFO: renamed from: K */
    void mo18610K(boolean z2);

    /* JADX INFO: renamed from: L */
    float mo18611L();

    /* JADX INFO: renamed from: M */
    void mo18612M(long j3);

    /* JADX INFO: renamed from: N */
    float mo18613N();

    /* JADX INFO: renamed from: O */
    void mo18614O(int i3);

    /* JADX INFO: renamed from: a */
    float mo18615a();

    /* JADX INFO: renamed from: b */
    boolean mo18616b();

    /* JADX INFO: renamed from: c */
    void mo18617c(float f3);

    /* JADX INFO: renamed from: d */
    void mo18618d(float f3);

    /* JADX INFO: renamed from: e */
    void mo18619e(float f3);

    /* JADX INFO: renamed from: f */
    void mo18620f(float f3);

    /* JADX INFO: renamed from: g */
    void mo18621g(float f3);

    /* JADX INFO: renamed from: h */
    void mo18622h(float f3);

    /* JADX INFO: renamed from: i */
    void mo18623i(float f3);

    /* JADX INFO: renamed from: j */
    void mo18624j(RenderEffect renderEffect);

    /* JADX INFO: renamed from: k */
    void mo18625k(float f3);

    /* JADX INFO: renamed from: l */
    void mo18626l(float f3);

    /* JADX INFO: renamed from: m */
    boolean mo18627m();

    /* JADX INFO: renamed from: n */
    void mo18628n(Outline outline);

    /* JADX INFO: renamed from: o */
    ColorFilter mo18629o();

    /* JADX INFO: renamed from: p */
    void mo18630p();

    /* JADX INFO: renamed from: q */
    int mo18631q();

    /* JADX INFO: renamed from: r */
    float mo18632r();

    /* JADX INFO: renamed from: s */
    void mo18633s(boolean z2);

    /* JADX INFO: renamed from: t */
    RenderEffect mo18634t();

    /* JADX INFO: renamed from: u */
    void mo18635u(float f3);

    /* JADX INFO: renamed from: v */
    long mo18636v();

    /* JADX INFO: renamed from: w */
    Matrix mo18637w();

    /* JADX INFO: renamed from: x */
    float mo18638x();

    /* JADX INFO: renamed from: y */
    void mo18639y(Canvas canvas);

    /* JADX INFO: renamed from: z */
    float mo18640z();
}
