package androidx.compose.p005ui.platform;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.RecordingCanvas;
import android.graphics.RenderNode;
import android.os.Build;
import androidx.annotation.RequiresApi;
import androidx.compose.foundation.AbstractC0611f;
import androidx.compose.p005ui.graphics.AbstractC1562p0;
import androidx.compose.p005ui.graphics.AndroidCanvas;
import androidx.compose.p005ui.graphics.CanvasHolder;
import androidx.compose.p005ui.graphics.CompositingStrategy;
import androidx.compose.p005ui.graphics.Path;
import androidx.compose.p005ui.graphics.RenderEffect;
import androidx.compose.runtime.internal.StabilityInferred;
import com.google.android.gms.ads.RequestConfiguration;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0007\n\u0002\b=\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ/\u0010\u0011\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0016\u0010\u0015J5\u0010\u001e\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\b0\u001bH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010\"\u001a\u00020\b2\u0006\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b\"\u0010#J\u0017\u0010&\u001a\u00020\b2\u0006\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b&\u0010'J\u0017\u0010)\u001a\u00020\u00102\u0006\u0010(\u001a\u00020\u0010H\u0016¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\bH\u0016¢\u0006\u0004\b+\u0010,R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R\u0014\u00103\u001a\u0002018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u00102R\u0018\u00107\u001a\u0004\u0018\u0001048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u001c\u0010;\u001a\u0002088\u0002@\u0002X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b9\u0010:R\u0014\u0010\f\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b<\u0010=R\u0014\u0010\r\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b>\u0010=R\u0014\u0010\u000e\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b?\u0010=R\u0014\u0010\u000f\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b@\u0010=R\u0014\u0010B\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bA\u0010=R\u0014\u0010D\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bC\u0010=R$\u0010K\u001a\u00020E2\u0006\u0010F\u001a\u00020E8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR$\u0010N\u001a\u00020E2\u0006\u0010F\u001a\u00020E8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bL\u0010H\"\u0004\bM\u0010JR$\u0010Q\u001a\u00020E2\u0006\u0010F\u001a\u00020E8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bO\u0010H\"\u0004\bP\u0010JR$\u0010S\u001a\u00020E2\u0006\u0010F\u001a\u00020E8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bR\u0010H\"\u0004\b9\u0010JR$\u0010V\u001a\u00020E2\u0006\u0010F\u001a\u00020E8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bT\u0010H\"\u0004\bU\u0010JR$\u0010Y\u001a\u00020\u000b2\u0006\u0010F\u001a\u00020\u000b8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bW\u0010=\"\u0004\bX\u0010\u0015R$\u0010\\\u001a\u00020\u000b2\u0006\u0010F\u001a\u00020\u000b8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bZ\u0010=\"\u0004\b[\u0010\u0015R$\u0010_\u001a\u00020E2\u0006\u0010F\u001a\u00020E8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b]\u0010H\"\u0004\b^\u0010JR$\u0010b\u001a\u00020E2\u0006\u0010F\u001a\u00020E8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b`\u0010H\"\u0004\ba\u0010JR$\u0010e\u001a\u00020E2\u0006\u0010F\u001a\u00020E8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bc\u0010H\"\u0004\bd\u0010JR$\u0010h\u001a\u00020E2\u0006\u0010F\u001a\u00020E8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bf\u0010H\"\u0004\bg\u0010JR$\u0010k\u001a\u00020E2\u0006\u0010F\u001a\u00020E8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bi\u0010H\"\u0004\bj\u0010JR$\u0010n\u001a\u00020E2\u0006\u0010F\u001a\u00020E8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bl\u0010H\"\u0004\bm\u0010JR$\u0010s\u001a\u00020\u00102\u0006\u0010F\u001a\u00020\u00108V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bo\u0010p\"\u0004\bq\u0010rR$\u0010v\u001a\u00020\u00102\u0006\u0010F\u001a\u00020\u00108V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bt\u0010p\"\u0004\bu\u0010rR$\u0010w\u001a\u00020E2\u0006\u0010F\u001a\u00020E8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b-\u0010H\"\u0004\b5\u0010JR(\u0010|\u001a\u0004\u0018\u0001042\b\u0010F\u001a\u0004\u0018\u0001048V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bx\u0010y\"\u0004\bz\u0010{R*\u0010\u007f\u001a\u0002082\u0006\u0010F\u001a\u0002088V@VX\u0096\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\f\u001a\u0004\b}\u0010=\"\u0004\b~\u0010\u0015R\u0016\u0010\u0081\u0001\u001a\u00020\u00108VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u0080\u0001\u0010p\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0082\u0001"}, m150671d2 = {"Landroidx/compose/ui/platform/RenderNodeApi29;", "Landroidx/compose/ui/platform/DeviceRenderNode;", "Landroidx/compose/ui/platform/AndroidComposeView;", "ownerView", "<init>", "(Landroidx/compose/ui/platform/AndroidComposeView;)V", "Landroid/graphics/Outline;", "outline", "", C13832nb.f102296q, "(Landroid/graphics/Outline;)V", "", TtmlNode.LEFT, "top", TtmlNode.RIGHT, "bottom", "", "B", "(IIII)Z", "offset", "w", "(I)V", "s", "Landroidx/compose/ui/graphics/CanvasHolder;", "canvasHolder", "Landroidx/compose/ui/graphics/Path;", "clipPath", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/Canvas;", "drawBlock", "F", "(Landroidx/compose/ui/graphics/CanvasHolder;Landroidx/compose/ui/graphics/Path;Lkotlin/jvm/functions/Function1;)V", "Landroid/graphics/Matrix;", "matrix", "v", "(Landroid/graphics/Matrix;)V", "Landroid/graphics/Canvas;", "canvas", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroid/graphics/Canvas;)V", "hasOverlappingRendering", "u", "(Z)Z", TtmlNode.TAG_P, "()V", "a", "Landroidx/compose/ui/platform/AndroidComposeView;", "getOwnerView", "()Landroidx/compose/ui/platform/AndroidComposeView;", "Landroid/graphics/RenderNode;", "Landroid/graphics/RenderNode;", "renderNode", "Landroidx/compose/ui/graphics/RenderEffect;", "c", "Landroidx/compose/ui/graphics/RenderEffect;", "internalRenderEffect", "Landroidx/compose/ui/graphics/CompositingStrategy;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "I", "internalCompositingStrategy", "getLeft", "()I", "D", "getRight", "x", "getWidth", "width", "getHeight", "height", "", "value", "getScaleX", "()F", "i", "(F)V", "scaleX", "getScaleY", CampaignEx.JSON_KEY_AD_K, "scaleY", "getTranslationX", "l", "translationX", "getTranslationY", "translationY", "H", "r", "elevation", "getAmbientShadowColor", "E", "ambientShadowColor", "getSpotShadowColor", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "spotShadowColor", "getRotationZ", "h", "rotationZ", "getRotationX", "f", "rotationX", "getRotationY", "g", "rotationY", "getCameraDistance", "e", "cameraDistance", "getPivotX", "y", "pivotX", "getPivotY", "z", "pivotY", "t", "()Z", "A", "(Z)V", "clipToOutline", "C", CampaignEx.JSON_KEY_AD_Q, "clipToBounds", "alpha", "getRenderEffect", "()Landroidx/compose/ui/graphics/RenderEffect;", "j", "(Landroidx/compose/ui/graphics/RenderEffect;)V", "renderEffect", "getCompositingStrategy--NrFUSI", "o", "compositingStrategy", "m", "hasDisplayList", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@RequiresApi
@SourceDebugExtension
public final class RenderNodeApi29 implements DeviceRenderNode {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final AndroidComposeView ownerView;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private RenderEffect internalRenderEffect;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final RenderNode renderNode = AbstractC0611f.m4410a("Compose");

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private int internalCompositingStrategy = CompositingStrategy.INSTANCE.m17883a();

    public RenderNodeApi29(AndroidComposeView androidComposeView) {
        this.ownerView = androidComposeView;
    }

    @Override // androidx.compose.p005ui.platform.DeviceRenderNode
    /* JADX INFO: renamed from: A */
    public void mo21212A(boolean z2) {
        this.renderNode.setClipToOutline(z2);
    }

    @Override // androidx.compose.p005ui.platform.DeviceRenderNode
    /* JADX INFO: renamed from: B */
    public boolean mo21213B(int left, int top, int right, int bottom) {
        return this.renderNode.setPosition(left, top, right, bottom);
    }

    @Override // androidx.compose.p005ui.platform.DeviceRenderNode
    /* JADX INFO: renamed from: C */
    public boolean getClipToBounds() {
        return this.renderNode.getClipToBounds();
    }

    @Override // androidx.compose.p005ui.platform.DeviceRenderNode
    /* JADX INFO: renamed from: D */
    public int getTop() {
        return this.renderNode.getTop();
    }

    @Override // androidx.compose.p005ui.platform.DeviceRenderNode
    /* JADX INFO: renamed from: E */
    public void mo21216E(int i3) {
        this.renderNode.setAmbientShadowColor(i3);
    }

    @Override // androidx.compose.p005ui.platform.DeviceRenderNode
    /* JADX INFO: renamed from: F */
    public void mo21217F(CanvasHolder canvasHolder, Path clipPath, Function1 drawBlock) {
        RecordingCanvas recordingCanvasBeginRecording = this.renderNode.beginRecording();
        Canvas internalCanvas = canvasHolder.getAndroidCanvas().getInternalCanvas();
        canvasHolder.getAndroidCanvas().m17576z(recordingCanvasBeginRecording);
        AndroidCanvas androidCanvas = canvasHolder.getAndroidCanvas();
        if (clipPath != null) {
            androidCanvas.mo17556e();
            AbstractC1562p0.m18739c(androidCanvas, clipPath, 0, 2, null);
        }
        drawBlock.invoke(androidCanvas);
        if (clipPath != null) {
            androidCanvas.mo17567p();
        }
        canvasHolder.getAndroidCanvas().m17576z(internalCanvas);
        this.renderNode.endRecording();
    }

    @Override // androidx.compose.p005ui.platform.DeviceRenderNode
    /* JADX INFO: renamed from: G */
    public void mo21218G(int i3) {
        this.renderNode.setSpotShadowColor(i3);
    }

    @Override // androidx.compose.p005ui.platform.DeviceRenderNode
    /* JADX INFO: renamed from: H */
    public float mo21219H() {
        return this.renderNode.getElevation();
    }

    @Override // androidx.compose.p005ui.platform.DeviceRenderNode
    /* JADX INFO: renamed from: a */
    public float mo21220a() {
        return this.renderNode.getAlpha();
    }

    @Override // androidx.compose.p005ui.platform.DeviceRenderNode
    /* JADX INFO: renamed from: b */
    public void mo21221b(Canvas canvas) {
        canvas.drawRenderNode(this.renderNode);
    }

    @Override // androidx.compose.p005ui.platform.DeviceRenderNode
    /* JADX INFO: renamed from: c */
    public void mo21222c(float f3) {
        this.renderNode.setAlpha(f3);
    }

    @Override // androidx.compose.p005ui.platform.DeviceRenderNode
    /* JADX INFO: renamed from: d */
    public void mo21223d(float f3) {
        this.renderNode.setTranslationY(f3);
    }

    @Override // androidx.compose.p005ui.platform.DeviceRenderNode
    /* JADX INFO: renamed from: e */
    public void mo21224e(float f3) {
        this.renderNode.setCameraDistance(f3);
    }

    @Override // androidx.compose.p005ui.platform.DeviceRenderNode
    /* JADX INFO: renamed from: f */
    public void mo21225f(float f3) {
        this.renderNode.setRotationX(f3);
    }

    @Override // androidx.compose.p005ui.platform.DeviceRenderNode
    /* JADX INFO: renamed from: g */
    public void mo21226g(float f3) {
        this.renderNode.setRotationY(f3);
    }

    @Override // androidx.compose.p005ui.platform.DeviceRenderNode
    public int getHeight() {
        return this.renderNode.getHeight();
    }

    @Override // androidx.compose.p005ui.platform.DeviceRenderNode
    public int getLeft() {
        return this.renderNode.getLeft();
    }

    @Override // androidx.compose.p005ui.platform.DeviceRenderNode
    public int getRight() {
        return this.renderNode.getRight();
    }

    @Override // androidx.compose.p005ui.platform.DeviceRenderNode
    public int getWidth() {
        return this.renderNode.getWidth();
    }

    @Override // androidx.compose.p005ui.platform.DeviceRenderNode
    /* JADX INFO: renamed from: h */
    public void mo21227h(float f3) {
        this.renderNode.setRotationZ(f3);
    }

    @Override // androidx.compose.p005ui.platform.DeviceRenderNode
    /* JADX INFO: renamed from: i */
    public void mo21228i(float f3) {
        this.renderNode.setScaleX(f3);
    }

    @Override // androidx.compose.p005ui.platform.DeviceRenderNode
    /* JADX INFO: renamed from: j */
    public void mo21229j(RenderEffect renderEffect) {
        this.internalRenderEffect = renderEffect;
        if (Build.VERSION.SDK_INT >= 31) {
            RenderNodeApi29VerificationHelper.f29234a.m21364a(this.renderNode, renderEffect);
        }
    }

    @Override // androidx.compose.p005ui.platform.DeviceRenderNode
    /* JADX INFO: renamed from: k */
    public void mo21230k(float f3) {
        this.renderNode.setScaleY(f3);
    }

    @Override // androidx.compose.p005ui.platform.DeviceRenderNode
    /* JADX INFO: renamed from: l */
    public void mo21231l(float f3) {
        this.renderNode.setTranslationX(f3);
    }

    @Override // androidx.compose.p005ui.platform.DeviceRenderNode
    /* JADX INFO: renamed from: m */
    public boolean mo21232m() {
        return this.renderNode.hasDisplayList();
    }

    @Override // androidx.compose.p005ui.platform.DeviceRenderNode
    /* JADX INFO: renamed from: n */
    public void mo21233n(Outline outline) {
        this.renderNode.setOutline(outline);
    }

    @Override // androidx.compose.p005ui.platform.DeviceRenderNode
    /* JADX INFO: renamed from: o */
    public void mo21234o(int i3) {
        RenderNode renderNode = this.renderNode;
        CompositingStrategy.Companion companion = CompositingStrategy.INSTANCE;
        if (CompositingStrategy.m17879f(i3, companion.m17885c())) {
            renderNode.setUseCompositingLayer(true, null);
            renderNode.setHasOverlappingRendering(true);
        } else if (CompositingStrategy.m17879f(i3, companion.m17884b())) {
            renderNode.setUseCompositingLayer(false, null);
            renderNode.setHasOverlappingRendering(false);
        } else {
            renderNode.setUseCompositingLayer(false, null);
            renderNode.setHasOverlappingRendering(true);
        }
        this.internalCompositingStrategy = i3;
    }

    @Override // androidx.compose.p005ui.platform.DeviceRenderNode
    /* JADX INFO: renamed from: p */
    public void mo21235p() {
        this.renderNode.discardDisplayList();
    }

    @Override // androidx.compose.p005ui.platform.DeviceRenderNode
    /* JADX INFO: renamed from: q */
    public void mo21236q(boolean z2) {
        this.renderNode.setClipToBounds(z2);
    }

    @Override // androidx.compose.p005ui.platform.DeviceRenderNode
    /* JADX INFO: renamed from: r */
    public void mo21237r(float f3) {
        this.renderNode.setElevation(f3);
    }

    @Override // androidx.compose.p005ui.platform.DeviceRenderNode
    /* JADX INFO: renamed from: s */
    public void mo21238s(int offset) {
        this.renderNode.offsetTopAndBottom(offset);
    }

    @Override // androidx.compose.p005ui.platform.DeviceRenderNode
    /* JADX INFO: renamed from: t */
    public boolean mo21239t() {
        return this.renderNode.getClipToOutline();
    }

    @Override // androidx.compose.p005ui.platform.DeviceRenderNode
    /* JADX INFO: renamed from: u */
    public boolean mo21240u(boolean hasOverlappingRendering) {
        return this.renderNode.setHasOverlappingRendering(hasOverlappingRendering);
    }

    @Override // androidx.compose.p005ui.platform.DeviceRenderNode
    /* JADX INFO: renamed from: v */
    public void mo21241v(Matrix matrix) {
        this.renderNode.getMatrix(matrix);
    }

    @Override // androidx.compose.p005ui.platform.DeviceRenderNode
    /* JADX INFO: renamed from: w */
    public void mo21242w(int offset) {
        this.renderNode.offsetLeftAndRight(offset);
    }

    @Override // androidx.compose.p005ui.platform.DeviceRenderNode
    /* JADX INFO: renamed from: x */
    public int getBottom() {
        return this.renderNode.getBottom();
    }

    @Override // androidx.compose.p005ui.platform.DeviceRenderNode
    /* JADX INFO: renamed from: y */
    public void mo21244y(float f3) {
        this.renderNode.setPivotX(f3);
    }

    @Override // androidx.compose.p005ui.platform.DeviceRenderNode
    /* JADX INFO: renamed from: z */
    public void mo21245z(float f3) {
        this.renderNode.setPivotY(f3);
    }
}
