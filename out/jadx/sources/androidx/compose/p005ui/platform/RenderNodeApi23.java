package androidx.compose.p005ui.platform;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.os.Build;
import android.view.DisplayListCanvas;
import android.view.RenderNode;
import androidx.annotation.RequiresApi;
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
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes11.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u0007\n\u0002\b.\b\u0001\u0018\u0000 L2\u00020\u0001:\u0002\u0088\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000f\u001a\u00020\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J/\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u001c\u0010\u001bJ5\u0010$\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u001d2\b\u0010 \u001a\u0004\u0018\u00010\u001f2\u0012\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\u00060!H\u0016¢\u0006\u0004\b$\u0010%J\u0017\u0010(\u001a\u00020\u00062\u0006\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b(\u0010)J\u0017\u0010,\u001a\u00020\u00062\u0006\u0010+\u001a\u00020*H\u0016¢\u0006\u0004\b,\u0010-J\u0017\u0010/\u001a\u00020\u00162\u0006\u0010.\u001a\u00020\u0016H\u0016¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020\u0006H\u0016¢\u0006\u0004\b1\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u00106R\u001c\u00109\u001a\u0002078\u0002@\u0002X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b8\u0010\u0007R\"\u0010\u0012\u001a\u00020\u00118\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b:\u0010\u0007\u001a\u0004\b;\u0010<\"\u0004\b=\u0010\u001bR\"\u0010\u0013\u001a\u00020\u00118\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b>\u0010\u0007\u001a\u0004\b?\u0010<\"\u0004\b@\u0010\u001bR\"\u0010\u0014\u001a\u00020\u00118\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bA\u0010\u0007\u001a\u0004\bB\u0010<\"\u0004\bC\u0010\u001bR\"\u0010\u0015\u001a\u00020\u00118\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bD\u0010\u0007\u001a\u0004\bE\u0010<\"\u0004\bF\u0010\u001bR$\u0010N\u001a\u0004\u0018\u00010G8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR*\u0010V\u001a\u00020\u00162\u0006\u0010O\u001a\u00020\u00168\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010S\"\u0004\bT\u0010UR\u0014\u0010X\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bW\u0010<R\u0014\u0010Z\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bY\u0010<R$\u0010_\u001a\u00020[2\u0006\u0010O\u001a\u00020[8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\\\u0010]\"\u0004\bP\u0010^R$\u0010b\u001a\u00020[2\u0006\u0010O\u001a\u00020[8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b`\u0010]\"\u0004\ba\u0010^R$\u0010e\u001a\u00020[2\u0006\u0010O\u001a\u00020[8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bc\u0010]\"\u0004\bd\u0010^R$\u0010g\u001a\u00020[2\u0006\u0010O\u001a\u00020[8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bf\u0010]\"\u0004\b:\u0010^R$\u0010j\u001a\u00020[2\u0006\u0010O\u001a\u00020[8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bh\u0010]\"\u0004\bi\u0010^R$\u0010m\u001a\u00020\u00112\u0006\u0010O\u001a\u00020\u00118V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bk\u0010<\"\u0004\bl\u0010\u001bR$\u0010p\u001a\u00020\u00112\u0006\u0010O\u001a\u00020\u00118V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bn\u0010<\"\u0004\bo\u0010\u001bR$\u0010r\u001a\u00020[2\u0006\u0010O\u001a\u00020[8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bq\u0010]\"\u0004\bH\u0010^R$\u0010t\u001a\u00020[2\u0006\u0010O\u001a\u00020[8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bs\u0010]\"\u0004\bA\u0010^R$\u0010v\u001a\u00020[2\u0006\u0010O\u001a\u00020[8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bu\u0010]\"\u0004\bD\u0010^R$\u0010x\u001a\u00020[2\u0006\u0010O\u001a\u00020[8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bw\u0010]\"\u0004\b>\u0010^R$\u0010{\u001a\u00020[2\u0006\u0010O\u001a\u00020[8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\by\u0010]\"\u0004\bz\u0010^R$\u0010~\u001a\u00020[2\u0006\u0010O\u001a\u00020[8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b|\u0010]\"\u0004\b}\u0010^R&\u0010\u0081\u0001\u001a\u00020\u00162\u0006\u0010O\u001a\u00020\u00168V@VX\u0096\u000e¢\u0006\r\u001a\u0004\b\u007f\u0010S\"\u0005\b\u0080\u0001\u0010UR%\u0010\u0082\u0001\u001a\u00020[2\u0006\u0010O\u001a\u00020[8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b2\u0010]\"\u0004\b8\u0010^R-\u0010\u0085\u0001\u001a\u0002072\u0006\u0010O\u001a\u0002078V@VX\u0096\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u000e\u001a\u0005\b\u0083\u0001\u0010<\"\u0005\b\u0084\u0001\u0010\u001bR\u0016\u0010\u0087\u0001\u001a\u00020\u00168VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u0086\u0001\u0010S\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0089\u0001"}, m150671d2 = {"Landroidx/compose/ui/platform/RenderNodeApi23;", "Landroidx/compose/ui/platform/DeviceRenderNode;", "Landroidx/compose/ui/platform/AndroidComposeView;", "ownerView", "<init>", "(Landroidx/compose/ui/platform/AndroidComposeView;)V", "", "I", "()V", "Landroid/view/RenderNode;", "renderNode", "N", "(Landroid/view/RenderNode;)V", "Landroid/graphics/Outline;", "outline", C13832nb.f102296q, "(Landroid/graphics/Outline;)V", "", TtmlNode.LEFT, "top", TtmlNode.RIGHT, "bottom", "", "B", "(IIII)Z", "offset", "w", "(I)V", "s", "Landroidx/compose/ui/graphics/CanvasHolder;", "canvasHolder", "Landroidx/compose/ui/graphics/Path;", "clipPath", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/Canvas;", "drawBlock", "F", "(Landroidx/compose/ui/graphics/CanvasHolder;Landroidx/compose/ui/graphics/Path;Lkotlin/jvm/functions/Function1;)V", "Landroid/graphics/Matrix;", "matrix", "v", "(Landroid/graphics/Matrix;)V", "Landroid/graphics/Canvas;", "canvas", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroid/graphics/Canvas;)V", "hasOverlappingRendering", "u", "(Z)Z", TtmlNode.TAG_P, "a", "Landroidx/compose/ui/platform/AndroidComposeView;", "getOwnerView", "()Landroidx/compose/ui/platform/AndroidComposeView;", "Landroid/view/RenderNode;", "Landroidx/compose/ui/graphics/CompositingStrategy;", "c", "internalCompositingStrategy", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "getLeft", "()I", "K", "e", "D", "M", "f", "getRight", "L", "g", "x", "J", "Landroidx/compose/ui/graphics/RenderEffect;", "h", "Landroidx/compose/ui/graphics/RenderEffect;", "getRenderEffect", "()Landroidx/compose/ui/graphics/RenderEffect;", "j", "(Landroidx/compose/ui/graphics/RenderEffect;)V", "renderEffect", "value", "i", "Z", "C", "()Z", CampaignEx.JSON_KEY_AD_Q, "(Z)V", "clipToBounds", "getWidth", "width", "getHeight", "height", "", "getScaleX", "()F", "(F)V", "scaleX", "getScaleY", CampaignEx.JSON_KEY_AD_K, "scaleY", "getTranslationX", "l", "translationX", "getTranslationY", "translationY", "H", "r", "elevation", "getAmbientShadowColor", "E", "ambientShadowColor", "getSpotShadowColor", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "spotShadowColor", "getRotationZ", "rotationZ", "getRotationX", "rotationX", "getRotationY", "rotationY", "getCameraDistance", "cameraDistance", "getPivotX", "y", "pivotX", "getPivotY", "z", "pivotY", "t", "A", "clipToOutline", "alpha", "getCompositingStrategy--NrFUSI", "o", "compositingStrategy", "m", "hasDisplayList", "Companion", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@RequiresApi
@SourceDebugExtension
public final class RenderNodeApi23 implements DeviceRenderNode {

    /* JADX INFO: renamed from: l */
    private static boolean f29219l;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final AndroidComposeView ownerView;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final RenderNode renderNode;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private int internalCompositingStrategy;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private int left;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private int top;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private int right;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private int bottom;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private RenderEffect renderEffect;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private boolean clipToBounds;

    /* JADX INFO: renamed from: k */
    public static final int f29218k = 8;

    /* JADX INFO: renamed from: m */
    private static boolean f29220m = true;

    public RenderNodeApi23(AndroidComposeView androidComposeView) {
        this.ownerView = androidComposeView;
        RenderNode renderNodeCreate = RenderNode.create("Compose", androidComposeView);
        this.renderNode = renderNodeCreate;
        this.internalCompositingStrategy = CompositingStrategy.INSTANCE.m17883a();
        if (f29220m) {
            renderNodeCreate.setScaleX(renderNodeCreate.getScaleX());
            renderNodeCreate.setScaleY(renderNodeCreate.getScaleY());
            renderNodeCreate.setTranslationX(renderNodeCreate.getTranslationX());
            renderNodeCreate.setTranslationY(renderNodeCreate.getTranslationY());
            renderNodeCreate.setElevation(renderNodeCreate.getElevation());
            renderNodeCreate.setRotation(renderNodeCreate.getRotation());
            renderNodeCreate.setRotationX(renderNodeCreate.getRotationX());
            renderNodeCreate.setRotationY(renderNodeCreate.getRotationY());
            renderNodeCreate.setCameraDistance(renderNodeCreate.getCameraDistance());
            renderNodeCreate.setPivotX(renderNodeCreate.getPivotX());
            renderNodeCreate.setPivotY(renderNodeCreate.getPivotY());
            renderNodeCreate.setClipToOutline(renderNodeCreate.getClipToOutline());
            renderNodeCreate.setClipToBounds(false);
            renderNodeCreate.setAlpha(renderNodeCreate.getAlpha());
            renderNodeCreate.isValid();
            renderNodeCreate.setLeftTopRightBottom(0, 0, 0, 0);
            renderNodeCreate.offsetLeftAndRight(0);
            renderNodeCreate.offsetTopAndBottom(0);
            m21359N(renderNodeCreate);
            m21358I();
            renderNodeCreate.setLayerType(0);
            renderNodeCreate.setHasOverlappingRendering(renderNodeCreate.hasOverlappingRendering());
            f29220m = false;
        }
        if (f29219l) {
            throw new NoClassDefFoundError();
        }
    }

    /* JADX INFO: renamed from: I */
    private final void m21358I() {
        if (Build.VERSION.SDK_INT >= 24) {
            RenderNodeVerificationHelper24.f29255a.m21372a(this.renderNode);
        } else {
            RenderNodeVerificationHelper23.f29254a.m21371a(this.renderNode);
        }
    }

    /* JADX INFO: renamed from: N */
    private final void m21359N(RenderNode renderNode) {
        if (Build.VERSION.SDK_INT >= 28) {
            RenderNodeVerificationHelper28 renderNodeVerificationHelper28 = RenderNodeVerificationHelper28.f29256a;
            renderNodeVerificationHelper28.m21375c(renderNode, renderNodeVerificationHelper28.m21373a(renderNode));
            renderNodeVerificationHelper28.m21376d(renderNode, renderNodeVerificationHelper28.m21374b(renderNode));
        }
    }

    @Override // androidx.compose.p005ui.platform.DeviceRenderNode
    /* JADX INFO: renamed from: A */
    public void mo21212A(boolean z2) {
        this.renderNode.setClipToOutline(z2);
    }

    @Override // androidx.compose.p005ui.platform.DeviceRenderNode
    /* JADX INFO: renamed from: B */
    public boolean mo21213B(int left, int top, int right, int bottom) {
        m21361K(left);
        m21363M(top);
        m21362L(right);
        m21360J(bottom);
        return this.renderNode.setLeftTopRightBottom(left, top, right, bottom);
    }

    @Override // androidx.compose.p005ui.platform.DeviceRenderNode
    /* JADX INFO: renamed from: C, reason: from getter */
    public boolean getClipToBounds() {
        return this.clipToBounds;
    }

    @Override // androidx.compose.p005ui.platform.DeviceRenderNode
    /* JADX INFO: renamed from: D, reason: from getter */
    public int getTop() {
        return this.top;
    }

    @Override // androidx.compose.p005ui.platform.DeviceRenderNode
    /* JADX INFO: renamed from: E */
    public void mo21216E(int i3) {
        if (Build.VERSION.SDK_INT >= 28) {
            RenderNodeVerificationHelper28.f29256a.m21375c(this.renderNode, i3);
        }
    }

    @Override // androidx.compose.p005ui.platform.DeviceRenderNode
    /* JADX INFO: renamed from: F */
    public void mo21217F(CanvasHolder canvasHolder, Path clipPath, Function1 drawBlock) {
        DisplayListCanvas displayListCanvasStart = this.renderNode.start(getWidth(), getHeight());
        Canvas internalCanvas = canvasHolder.getAndroidCanvas().getInternalCanvas();
        canvasHolder.getAndroidCanvas().m17576z((Canvas) displayListCanvasStart);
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
        this.renderNode.end(displayListCanvasStart);
    }

    @Override // androidx.compose.p005ui.platform.DeviceRenderNode
    /* JADX INFO: renamed from: G */
    public void mo21218G(int i3) {
        if (Build.VERSION.SDK_INT >= 28) {
            RenderNodeVerificationHelper28.f29256a.m21376d(this.renderNode, i3);
        }
    }

    @Override // androidx.compose.p005ui.platform.DeviceRenderNode
    /* JADX INFO: renamed from: H */
    public float mo21219H() {
        return this.renderNode.getElevation();
    }

    /* JADX INFO: renamed from: J */
    public void m21360J(int i3) {
        this.bottom = i3;
    }

    /* JADX INFO: renamed from: K */
    public void m21361K(int i3) {
        this.left = i3;
    }

    /* JADX INFO: renamed from: L */
    public void m21362L(int i3) {
        this.right = i3;
    }

    /* JADX INFO: renamed from: M */
    public void m21363M(int i3) {
        this.top = i3;
    }

    @Override // androidx.compose.p005ui.platform.DeviceRenderNode
    /* JADX INFO: renamed from: a */
    public float mo21220a() {
        return this.renderNode.getAlpha();
    }

    @Override // androidx.compose.p005ui.platform.DeviceRenderNode
    /* JADX INFO: renamed from: b */
    public void mo21221b(Canvas canvas) {
        Intrinsics.m151742h(canvas, "null cannot be cast to non-null type android.view.DisplayListCanvas");
        ((DisplayListCanvas) canvas).drawRenderNode(this.renderNode);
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
        this.renderNode.setCameraDistance(-f3);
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
        return getBottom() - getTop();
    }

    @Override // androidx.compose.p005ui.platform.DeviceRenderNode
    public int getLeft() {
        return this.left;
    }

    @Override // androidx.compose.p005ui.platform.DeviceRenderNode
    public int getRight() {
        return this.right;
    }

    @Override // androidx.compose.p005ui.platform.DeviceRenderNode
    public int getWidth() {
        return getRight() - getLeft();
    }

    @Override // androidx.compose.p005ui.platform.DeviceRenderNode
    /* JADX INFO: renamed from: h */
    public void mo21227h(float f3) {
        this.renderNode.setRotation(f3);
    }

    @Override // androidx.compose.p005ui.platform.DeviceRenderNode
    /* JADX INFO: renamed from: i */
    public void mo21228i(float f3) {
        this.renderNode.setScaleX(f3);
    }

    @Override // androidx.compose.p005ui.platform.DeviceRenderNode
    /* JADX INFO: renamed from: j */
    public void mo21229j(RenderEffect renderEffect) {
        this.renderEffect = renderEffect;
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
        return this.renderNode.isValid();
    }

    @Override // androidx.compose.p005ui.platform.DeviceRenderNode
    /* JADX INFO: renamed from: n */
    public void mo21233n(Outline outline) {
        this.renderNode.setOutline(outline);
    }

    @Override // androidx.compose.p005ui.platform.DeviceRenderNode
    /* JADX INFO: renamed from: o */
    public void mo21234o(int i3) {
        CompositingStrategy.Companion companion = CompositingStrategy.INSTANCE;
        if (CompositingStrategy.m17879f(i3, companion.m17885c())) {
            this.renderNode.setLayerType(2);
            this.renderNode.setHasOverlappingRendering(true);
        } else if (CompositingStrategy.m17879f(i3, companion.m17884b())) {
            this.renderNode.setLayerType(0);
            this.renderNode.setHasOverlappingRendering(false);
        } else {
            this.renderNode.setLayerType(0);
            this.renderNode.setHasOverlappingRendering(true);
        }
        this.internalCompositingStrategy = i3;
    }

    @Override // androidx.compose.p005ui.platform.DeviceRenderNode
    /* JADX INFO: renamed from: p */
    public void mo21235p() {
        m21358I();
    }

    @Override // androidx.compose.p005ui.platform.DeviceRenderNode
    /* JADX INFO: renamed from: q */
    public void mo21236q(boolean z2) {
        this.clipToBounds = z2;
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
        m21363M(getTop() + offset);
        m21360J(getBottom() + offset);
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
        m21361K(getLeft() + offset);
        m21362L(getRight() + offset);
        this.renderNode.offsetLeftAndRight(offset);
    }

    @Override // androidx.compose.p005ui.platform.DeviceRenderNode
    /* JADX INFO: renamed from: x, reason: from getter */
    public int getBottom() {
        return this.bottom;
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
