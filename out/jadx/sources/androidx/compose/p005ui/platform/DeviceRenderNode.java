package androidx.compose.p005ui.platform;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import androidx.compose.p005ui.graphics.CanvasHolder;
import androidx.compose.p005ui.graphics.Path;
import androidx.compose.p005ui.graphics.RenderEffect;
import com.google.android.gms.ads.RequestConfiguration;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u0007\n\u0002\b4\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\b`\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J/\u0010\r\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u0007H&¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0007H&¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0007H&¢\u0006\u0004\b\u0012\u0010\u0011J5\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00040\u0017H&¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u001cH&¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010\"\u001a\u00020\u00042\u0006\u0010!\u001a\u00020 H&¢\u0006\u0004\b\"\u0010#J\u0017\u0010%\u001a\u00020\f2\u0006\u0010$\u001a\u00020\fH&¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u0004H&¢\u0006\u0004\b'\u0010(R\u0014\u0010\b\u001a\u00020\u00078&X¦\u0004¢\u0006\u0006\u001a\u0004\b)\u0010*R\u0014\u0010\t\u001a\u00020\u00078&X¦\u0004¢\u0006\u0006\u001a\u0004\b+\u0010*R\u0014\u0010\n\u001a\u00020\u00078&X¦\u0004¢\u0006\u0006\u001a\u0004\b,\u0010*R\u0014\u0010\u000b\u001a\u00020\u00078&X¦\u0004¢\u0006\u0006\u001a\u0004\b-\u0010*R\u0014\u0010/\u001a\u00020\u00078&X¦\u0004¢\u0006\u0006\u001a\u0004\b.\u0010*R\u0014\u00101\u001a\u00020\u00078&X¦\u0004¢\u0006\u0006\u001a\u0004\b0\u0010*R\u001c\u00107\u001a\u0002028&@&X¦\u000e¢\u0006\f\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\u001c\u0010:\u001a\u0002028&@&X¦\u000e¢\u0006\f\u001a\u0004\b8\u00104\"\u0004\b9\u00106R\u001c\u0010=\u001a\u0002028&@&X¦\u000e¢\u0006\f\u001a\u0004\b;\u00104\"\u0004\b<\u00106R\u001c\u0010@\u001a\u0002028&@&X¦\u000e¢\u0006\f\u001a\u0004\b>\u00104\"\u0004\b?\u00106R\u001c\u0010C\u001a\u0002028&@&X¦\u000e¢\u0006\f\u001a\u0004\bA\u00104\"\u0004\bB\u00106R\u001c\u0010F\u001a\u00020\u00078&@&X¦\u000e¢\u0006\f\u001a\u0004\bD\u0010*\"\u0004\bE\u0010\u0011R\u001c\u0010I\u001a\u00020\u00078&@&X¦\u000e¢\u0006\f\u001a\u0004\bG\u0010*\"\u0004\bH\u0010\u0011R\u001c\u0010L\u001a\u0002028&@&X¦\u000e¢\u0006\f\u001a\u0004\bJ\u00104\"\u0004\bK\u00106R\u001c\u0010O\u001a\u0002028&@&X¦\u000e¢\u0006\f\u001a\u0004\bM\u00104\"\u0004\bN\u00106R\u001c\u0010R\u001a\u0002028&@&X¦\u000e¢\u0006\f\u001a\u0004\bP\u00104\"\u0004\bQ\u00106R\u001c\u0010U\u001a\u0002028&@&X¦\u000e¢\u0006\f\u001a\u0004\bS\u00104\"\u0004\bT\u00106R\u001c\u0010X\u001a\u0002028&@&X¦\u000e¢\u0006\f\u001a\u0004\bV\u00104\"\u0004\bW\u00106R\u001c\u0010[\u001a\u0002028&@&X¦\u000e¢\u0006\f\u001a\u0004\bY\u00104\"\u0004\bZ\u00106R\u001c\u0010`\u001a\u00020\f8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\\\u0010]\"\u0004\b^\u0010_R\u001c\u0010c\u001a\u00020\f8&@&X¦\u000e¢\u0006\f\u001a\u0004\ba\u0010]\"\u0004\bb\u0010_R\u001c\u0010f\u001a\u0002028&@&X¦\u000e¢\u0006\f\u001a\u0004\bd\u00104\"\u0004\be\u00106R\u001e\u0010l\u001a\u0004\u0018\u00010g8&@&X¦\u000e¢\u0006\f\u001a\u0004\bh\u0010i\"\u0004\bj\u0010kR\u0014\u0010n\u001a\u00020\f8&X¦\u0004¢\u0006\u0006\u001a\u0004\bm\u0010]R\"\u0010r\u001a\u00020o8&@&X¦\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\f\u001a\u0004\bp\u0010*\"\u0004\bq\u0010\u0011ø\u0001\u0002\u0082\u0002\u0011\n\u0005\b¡\u001e0\u0001\n\u0002\b!\n\u0004\b!0\u0001¨\u0006sÀ\u0006\u0001"}, m150671d2 = {"Landroidx/compose/ui/platform/DeviceRenderNode;", "", "Landroid/graphics/Outline;", "outline", "", C13832nb.f102296q, "(Landroid/graphics/Outline;)V", "", TtmlNode.LEFT, "top", TtmlNode.RIGHT, "bottom", "", "B", "(IIII)Z", "offset", "w", "(I)V", "s", "Landroidx/compose/ui/graphics/CanvasHolder;", "canvasHolder", "Landroidx/compose/ui/graphics/Path;", "clipPath", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/Canvas;", "drawBlock", "F", "(Landroidx/compose/ui/graphics/CanvasHolder;Landroidx/compose/ui/graphics/Path;Lkotlin/jvm/functions/Function1;)V", "Landroid/graphics/Matrix;", "matrix", "v", "(Landroid/graphics/Matrix;)V", "Landroid/graphics/Canvas;", "canvas", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroid/graphics/Canvas;)V", "hasOverlappingRendering", "u", "(Z)Z", TtmlNode.TAG_P, "()V", "getLeft", "()I", "D", "getRight", "x", "getWidth", "width", "getHeight", "height", "", "getScaleX", "()F", "i", "(F)V", "scaleX", "getScaleY", CampaignEx.JSON_KEY_AD_K, "scaleY", "getTranslationX", "l", "translationX", "getTranslationY", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "translationY", "H", "r", "elevation", "getAmbientShadowColor", "E", "ambientShadowColor", "getSpotShadowColor", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "spotShadowColor", "getRotationZ", "h", "rotationZ", "getRotationX", "f", "rotationX", "getRotationY", "g", "rotationY", "getCameraDistance", "e", "cameraDistance", "getPivotX", "y", "pivotX", "getPivotY", "z", "pivotY", "t", "()Z", "A", "(Z)V", "clipToOutline", "C", CampaignEx.JSON_KEY_AD_Q, "clipToBounds", "a", "c", "alpha", "Landroidx/compose/ui/graphics/RenderEffect;", "getRenderEffect", "()Landroidx/compose/ui/graphics/RenderEffect;", "j", "(Landroidx/compose/ui/graphics/RenderEffect;)V", "renderEffect", "m", "hasDisplayList", "Landroidx/compose/ui/graphics/CompositingStrategy;", "getCompositingStrategy--NrFUSI", "o", "compositingStrategy", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public interface DeviceRenderNode {
    /* JADX INFO: renamed from: A */
    void mo21212A(boolean z2);

    /* JADX INFO: renamed from: B */
    boolean mo21213B(int left, int top, int right, int bottom);

    /* JADX INFO: renamed from: C */
    boolean mo21214C();

    /* JADX INFO: renamed from: D */
    int mo21215D();

    /* JADX INFO: renamed from: E */
    void mo21216E(int i3);

    /* JADX INFO: renamed from: F */
    void mo21217F(CanvasHolder canvasHolder, Path clipPath, Function1 drawBlock);

    /* JADX INFO: renamed from: G */
    void mo21218G(int i3);

    /* JADX INFO: renamed from: H */
    float mo21219H();

    /* JADX INFO: renamed from: a */
    float mo21220a();

    /* JADX INFO: renamed from: b */
    void mo21221b(Canvas canvas);

    /* JADX INFO: renamed from: c */
    void mo21222c(float f3);

    /* JADX INFO: renamed from: d */
    void mo21223d(float f3);

    /* JADX INFO: renamed from: e */
    void mo21224e(float f3);

    /* JADX INFO: renamed from: f */
    void mo21225f(float f3);

    /* JADX INFO: renamed from: g */
    void mo21226g(float f3);

    int getHeight();

    int getLeft();

    int getRight();

    int getWidth();

    /* JADX INFO: renamed from: h */
    void mo21227h(float f3);

    /* JADX INFO: renamed from: i */
    void mo21228i(float f3);

    /* JADX INFO: renamed from: j */
    void mo21229j(RenderEffect renderEffect);

    /* JADX INFO: renamed from: k */
    void mo21230k(float f3);

    /* JADX INFO: renamed from: l */
    void mo21231l(float f3);

    /* JADX INFO: renamed from: m */
    boolean mo21232m();

    /* JADX INFO: renamed from: n */
    void mo21233n(Outline outline);

    /* JADX INFO: renamed from: o */
    void mo21234o(int i3);

    /* JADX INFO: renamed from: p */
    void mo21235p();

    /* JADX INFO: renamed from: q */
    void mo21236q(boolean z2);

    /* JADX INFO: renamed from: r */
    void mo21237r(float f3);

    /* JADX INFO: renamed from: s */
    void mo21238s(int offset);

    /* JADX INFO: renamed from: t */
    boolean mo21239t();

    /* JADX INFO: renamed from: u */
    boolean mo21240u(boolean hasOverlappingRendering);

    /* JADX INFO: renamed from: v */
    void mo21241v(Matrix matrix);

    /* JADX INFO: renamed from: w */
    void mo21242w(int offset);

    /* JADX INFO: renamed from: x */
    int mo21243x();

    /* JADX INFO: renamed from: y */
    void mo21244y(float f3);

    /* JADX INFO: renamed from: z */
    void mo21245z(float f3);
}
