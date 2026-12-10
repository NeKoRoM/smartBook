package androidx.compose.p005ui.graphics;

import androidx.compose.p005ui.geometry.Size;
import androidx.compose.p005ui.unit.AbstractC1841a;
import androidx.compose.p005ui.unit.AbstractC1842b;
import androidx.compose.p005ui.unit.Density;
import androidx.compose.p005ui.unit.DensityKt;
import androidx.compose.p005ui.unit.LayoutDirection;
import androidx.compose.runtime.internal.StabilityInferred;
import com.google.android.gms.ads.RequestConfiguration;
import com.json.C13832nb;
import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.http2.Http2;
import okio.Segment;

/* JADX INFO: loaded from: classes14.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0006\u0010\u0003R\"\u0010\u000e\u001a\u00020\u00078\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR*\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R*\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0012\u001a\u0004\b\u0019\u0010\u0014\"\u0004\b\u001a\u0010\u0016R*\u0010\u001e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u0012\u001a\u0004\b\u001d\u0010\u0014\"\u0004\b\u0011\u0010\u0016R*\u0010\"\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010\u0012\u001a\u0004\b \u0010\u0014\"\u0004\b!\u0010\u0016R*\u0010%\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b#\u0010\u0012\u001a\u0004\b$\u0010\u0014\"\u0004\b\u0018\u0010\u0016R*\u0010(\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0012\u001a\u0004\b&\u0010\u0014\"\u0004\b'\u0010\u0016R0\u0010/\u001a\u00020)2\u0006\u0010\u0010\u001a\u00020)8\u0016@VX\u0096\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b*\u0010\u0013\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R0\u00101\u001a\u00020)2\u0006\u0010\u0010\u001a\u00020)8\u0016@VX\u0096\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b\u001a\u0010\u0013\u001a\u0004\b\t\u0010,\"\u0004\b0\u0010.R*\u00103\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b!\u0010\u0012\u001a\u0004\b2\u0010\u0014\"\u0004\b\u001c\u0010\u0016R*\u00105\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u0012\u001a\u0004\b4\u0010\u0014\"\u0004\b\u001f\u0010\u0016R*\u00106\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b+\u0010\u0012\u001a\u0004\b\u0012\u0010\u0014\"\u0004\b#\u0010\u0016R*\u0010:\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b7\u0010\u0012\u001a\u0004\b8\u0010\u0014\"\u0004\b9\u0010\u0016R0\u0010?\u001a\u00020;2\u0006\u0010\u0010\u001a\u00020;8\u0016@VX\u0096\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b<\u0010\u0013\u001a\u0004\b=\u0010,\"\u0004\b>\u0010.R*\u0010G\u001a\u00020@2\u0006\u0010\u0010\u001a\u00020@8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\bA\u0010B\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR*\u0010M\u001a\u00020H2\u0006\u0010\u0010\u001a\u00020H8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b8\u0010I\u001a\u0004\b<\u0010J\"\u0004\bK\u0010LR0\u0010O\u001a\u00020N2\u0006\u0010\u0010\u001a\u00020N8\u0016@VX\u0096\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\bK\u0010\t\u001a\u0004\bA\u0010\u000b\"\u0004\b7\u0010\rR(\u0010S\u001a\u00020P8\u0016@\u0016X\u0096\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\bQ\u0010\u0013\u001a\u0004\b\b\u0010,\"\u0004\bR\u0010.R\"\u0010Y\u001a\u00020T8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b'\u0010U\u001a\u0004\bQ\u0010V\"\u0004\bW\u0010XR\"\u0010`\u001a\u00020Z8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b[\u0010\\\u001a\u0004\b[\u0010]\"\u0004\b^\u0010_R.\u0010g\u001a\u0004\u0018\u00010a2\b\u0010\u0010\u001a\u0004\u0018\u00010a8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\bb\u0010c\u001a\u0004\bd\u0010e\"\u0004\b*\u0010fR.\u0010o\u001a\u0004\u0018\u00010h2\b\u0010i\u001a\u0004\u0018\u00010h8\u0000@AX\u0080\u000e¢\u0006\u0012\n\u0004\b\n\u0010j\u001a\u0004\bk\u0010l\"\u0004\bm\u0010nR\u0014\u0010q\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bp\u0010\u0014R\u0014\u0010s\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\br\u0010\u0014\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006t"}, m150671d2 = {"Landroidx/compose/ui/graphics/ReusableGraphicsLayerScope;", "Landroidx/compose/ui/graphics/GraphicsLayerScope;", "<init>", "()V", "", "K", "Q", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "I", "x", "()I", "setMutatedFields$ui_release", "(I)V", "mutatedFields", "", "value", "c", "F", "J", "()F", "i", "(F)V", "scaleX", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "N", CampaignEx.JSON_KEY_AD_K, "scaleY", "f", "m", "alpha", "g", "A", "l", "translationX", "h", "z", "translationY", "C", "u", "shadowElevation", "Landroidx/compose/ui/graphics/Color;", "j", C13832nb.f102296q, "()J", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "(J)V", "ambientShadowColor", "H", "spotShadowColor", "L", "rotationX", "E", "rotationY", "rotationZ", "o", "r", "e", "cameraDistance", "Landroidx/compose/ui/graphics/TransformOrigin;", TtmlNode.TAG_P, "a1", "d0", "transformOrigin", "Landroidx/compose/ui/graphics/Shape;", CampaignEx.JSON_KEY_AD_Q, "Landroidx/compose/ui/graphics/Shape;", "D", "()Landroidx/compose/ui/graphics/Shape;", "B0", "(Landroidx/compose/ui/graphics/Shape;)V", "shape", "", "Z", "()Z", "s", "(Z)V", "clip", "Landroidx/compose/ui/graphics/CompositingStrategy;", "compositingStrategy", "Landroidx/compose/ui/geometry/Size;", "t", "P", "size", "Landroidx/compose/ui/unit/Density;", "Landroidx/compose/ui/unit/Density;", "()Landroidx/compose/ui/unit/Density;", "M", "(Landroidx/compose/ui/unit/Density;)V", "graphicsDensity", "Landroidx/compose/ui/unit/LayoutDirection;", "v", "Landroidx/compose/ui/unit/LayoutDirection;", "()Landroidx/compose/ui/unit/LayoutDirection;", "O", "(Landroidx/compose/ui/unit/LayoutDirection;)V", "layoutDirection", "Landroidx/compose/ui/graphics/RenderEffect;", "w", "Landroidx/compose/ui/graphics/RenderEffect;", "B", "()Landroidx/compose/ui/graphics/RenderEffect;", "(Landroidx/compose/ui/graphics/RenderEffect;)V", "renderEffect", "Landroidx/compose/ui/graphics/Outline;", "<set-?>", "Landroidx/compose/ui/graphics/Outline;", "y", "()Landroidx/compose/ui/graphics/Outline;", "setOutline$ui_release", "(Landroidx/compose/ui/graphics/Outline;)V", "outline", "getDensity", "density", "C1", "fontScale", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class ReusableGraphicsLayerScope implements GraphicsLayerScope {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private int mutatedFields;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private float translationX;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private float translationY;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private float shadowElevation;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private float rotationX;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private float rotationY;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private float rotationZ;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private boolean clip;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    private RenderEffect renderEffect;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    private Outline outline;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private float scaleX = 1.0f;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private float scaleY = 1.0f;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private float alpha = 1.0f;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private long ambientShadowColor = GraphicsLayerScopeKt.m17940a();

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private long spotShadowColor = GraphicsLayerScopeKt.m17940a();

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private float cameraDistance = 8.0f;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private long transformOrigin = TransformOrigin.INSTANCE.m18218a();

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private Shape shape = RectangleShapeKt.m18089a();

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private int compositingStrategy = CompositingStrategy.INSTANCE.m17883a();

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private long size = Size.INSTANCE.m17542a();

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    private Density graphicsDensity = DensityKt.m23547b(1.0f, 0.0f, 2, null);

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    private LayoutDirection layoutDirection = LayoutDirection.Ltr;

    @Override // androidx.compose.p005ui.graphics.GraphicsLayerScope
    /* JADX INFO: renamed from: A, reason: from getter */
    public float getTranslationX() {
        return this.translationX;
    }

    /* JADX INFO: renamed from: B, reason: from getter */
    public RenderEffect getRenderEffect() {
        return this.renderEffect;
    }

    @Override // androidx.compose.p005ui.graphics.GraphicsLayerScope
    /* JADX INFO: renamed from: B0 */
    public void mo17914B0(Shape shape) {
        if (Intrinsics.m151739e(this.shape, shape)) {
            return;
        }
        this.mutatedFields |= Segment.SIZE;
        this.shape = shape;
    }

    /* JADX INFO: renamed from: C, reason: from getter */
    public float getShadowElevation() {
        return this.shadowElevation;
    }

    @Override // androidx.compose.p005ui.unit.FontScaling
    /* JADX INFO: renamed from: C1 */
    public float getFontScale() {
        return this.graphicsDensity.getFontScale();
    }

    /* JADX INFO: renamed from: D, reason: from getter */
    public Shape getShape() {
        return this.shape;
    }

    @Override // androidx.compose.p005ui.unit.Density
    /* JADX INFO: renamed from: D1 */
    public /* synthetic */ float mo4383D1(float f3) {
        return AbstractC1841a.m23707g(this, f3);
    }

    @Override // androidx.compose.p005ui.graphics.GraphicsLayerScope
    /* JADX INFO: renamed from: E, reason: from getter */
    public float getRotationY() {
        return this.rotationY;
    }

    @Override // androidx.compose.p005ui.graphics.GraphicsLayerScope
    /* JADX INFO: renamed from: F, reason: from getter */
    public float getRotationZ() {
        return this.rotationZ;
    }

    @Override // androidx.compose.p005ui.graphics.GraphicsLayerScope
    /* JADX INFO: renamed from: G */
    public void mo17917G(long j3) {
        if (Color.m17828n(this.ambientShadowColor, j3)) {
            return;
        }
        this.mutatedFields |= 64;
        this.ambientShadowColor = j3;
    }

    @Override // androidx.compose.p005ui.unit.Density
    /* JADX INFO: renamed from: G0 */
    public /* synthetic */ long mo4384G0(long j3) {
        return AbstractC1841a.m23708h(this, j3);
    }

    @Override // androidx.compose.p005ui.graphics.GraphicsLayerScope
    /* JADX INFO: renamed from: H */
    public void mo17918H(long j3) {
        if (Color.m17828n(this.spotShadowColor, j3)) {
            return;
        }
        this.mutatedFields |= 128;
        this.spotShadowColor = j3;
    }

    @Override // androidx.compose.p005ui.unit.Density
    /* JADX INFO: renamed from: H1 */
    public /* synthetic */ int mo4385H1(long j3) {
        return AbstractC1841a.m23701a(this, j3);
    }

    /* JADX INFO: renamed from: I, reason: from getter */
    public long getSpotShadowColor() {
        return this.spotShadowColor;
    }

    @Override // androidx.compose.p005ui.graphics.GraphicsLayerScope
    /* JADX INFO: renamed from: J, reason: from getter */
    public float getScaleX() {
        return this.scaleX;
    }

    /* JADX INFO: renamed from: K */
    public final void m18099K() {
        mo17931i(1.0f);
        mo17933k(1.0f);
        mo17924c(1.0f);
        mo17934l(0.0f);
        mo17925d(0.0f);
        mo17938u(0.0f);
        mo17917G(GraphicsLayerScopeKt.m17940a());
        mo17918H(GraphicsLayerScopeKt.m17940a());
        mo17928f(0.0f);
        mo17929g(0.0f);
        mo17930h(0.0f);
        mo17927e(8.0f);
        mo17926d0(TransformOrigin.INSTANCE.m18218a());
        mo17914B0(RectangleShapeKt.m18089a());
        mo17937s(false);
        mo17932j(null);
        mo17935o(CompositingStrategy.INSTANCE.m17883a());
        m18102P(Size.INSTANCE.m17542a());
        this.outline = null;
        this.mutatedFields = 0;
    }

    @Override // androidx.compose.p005ui.graphics.GraphicsLayerScope
    /* JADX INFO: renamed from: L, reason: from getter */
    public float getRotationX() {
        return this.rotationX;
    }

    /* JADX INFO: renamed from: M */
    public final void m18100M(Density density) {
        this.graphicsDensity = density;
    }

    @Override // androidx.compose.p005ui.graphics.GraphicsLayerScope
    /* JADX INFO: renamed from: N, reason: from getter */
    public float getScaleY() {
        return this.scaleY;
    }

    /* JADX INFO: renamed from: O */
    public final void m18101O(LayoutDirection layoutDirection) {
        this.layoutDirection = layoutDirection;
    }

    @Override // androidx.compose.p005ui.unit.FontScaling
    /* JADX INFO: renamed from: O0 */
    public /* synthetic */ long mo4386O0(float f3) {
        return AbstractC1842b.m23711b(this, f3);
    }

    /* JADX INFO: renamed from: P */
    public void m18102P(long j3) {
        this.size = j3;
    }

    /* JADX INFO: renamed from: Q */
    public final void m18103Q() {
        this.outline = getShape().mo3980a(getSize(), this.layoutDirection, this.graphicsDensity);
    }

    @Override // androidx.compose.p005ui.unit.Density
    /* JADX INFO: renamed from: R */
    public /* synthetic */ long mo4388R(long j3) {
        return AbstractC1841a.m23705e(this, j3);
    }

    @Override // androidx.compose.p005ui.unit.FontScaling
    /* JADX INFO: renamed from: S */
    public /* synthetic */ float mo4389S(long j3) {
        return AbstractC1842b.m23710a(this, j3);
    }

    @Override // androidx.compose.p005ui.unit.Density
    /* JADX INFO: renamed from: U */
    public /* synthetic */ long mo4390U(float f3) {
        return AbstractC1841a.m23709i(this, f3);
    }

    @Override // androidx.compose.p005ui.graphics.GraphicsLayerScope
    /* JADX INFO: renamed from: a1, reason: from getter */
    public long getTransformOrigin() {
        return this.transformOrigin;
    }

    @Override // androidx.compose.p005ui.graphics.GraphicsLayerScope
    /* JADX INFO: renamed from: b, reason: from getter */
    public long getSize() {
        return this.size;
    }

    @Override // androidx.compose.p005ui.unit.Density
    /* JADX INFO: renamed from: b1 */
    public /* synthetic */ int mo4391b1(float f3) {
        return AbstractC1841a.m23702b(this, f3);
    }

    @Override // androidx.compose.p005ui.graphics.GraphicsLayerScope
    /* JADX INFO: renamed from: c */
    public void mo17924c(float f3) {
        if (this.alpha == f3) {
            return;
        }
        this.mutatedFields |= 4;
        this.alpha = f3;
    }

    @Override // androidx.compose.p005ui.graphics.GraphicsLayerScope
    /* JADX INFO: renamed from: d */
    public void mo17925d(float f3) {
        if (this.translationY == f3) {
            return;
        }
        this.mutatedFields |= 16;
        this.translationY = f3;
    }

    @Override // androidx.compose.p005ui.graphics.GraphicsLayerScope
    /* JADX INFO: renamed from: d0 */
    public void mo17926d0(long j3) {
        if (TransformOrigin.m18212e(this.transformOrigin, j3)) {
            return;
        }
        this.mutatedFields |= 4096;
        this.transformOrigin = j3;
    }

    @Override // androidx.compose.p005ui.graphics.GraphicsLayerScope
    /* JADX INFO: renamed from: e */
    public void mo17927e(float f3) {
        if (this.cameraDistance == f3) {
            return;
        }
        this.mutatedFields |= C13781a.f101803n;
        this.cameraDistance = f3;
    }

    @Override // androidx.compose.p005ui.graphics.GraphicsLayerScope
    /* JADX INFO: renamed from: f */
    public void mo17928f(float f3) {
        if (this.rotationX == f3) {
            return;
        }
        this.mutatedFields |= 256;
        this.rotationX = f3;
    }

    @Override // androidx.compose.p005ui.unit.Density
    /* JADX INFO: renamed from: f1 */
    public /* synthetic */ float mo4392f1(long j3) {
        return AbstractC1841a.m23706f(this, j3);
    }

    @Override // androidx.compose.p005ui.graphics.GraphicsLayerScope
    /* JADX INFO: renamed from: g */
    public void mo17929g(float f3) {
        if (this.rotationY == f3) {
            return;
        }
        this.mutatedFields |= 512;
        this.rotationY = f3;
    }

    @Override // androidx.compose.p005ui.unit.Density
    public float getDensity() {
        return this.graphicsDensity.getDensity();
    }

    @Override // androidx.compose.p005ui.graphics.GraphicsLayerScope
    /* JADX INFO: renamed from: h */
    public void mo17930h(float f3) {
        if (this.rotationZ == f3) {
            return;
        }
        this.mutatedFields |= 1024;
        this.rotationZ = f3;
    }

    @Override // androidx.compose.p005ui.graphics.GraphicsLayerScope
    /* JADX INFO: renamed from: i */
    public void mo17931i(float f3) {
        if (this.scaleX == f3) {
            return;
        }
        this.mutatedFields |= 1;
        this.scaleX = f3;
    }

    @Override // androidx.compose.p005ui.graphics.GraphicsLayerScope
    /* JADX INFO: renamed from: j */
    public void mo17932j(RenderEffect renderEffect) {
        if (Intrinsics.m151739e(this.renderEffect, renderEffect)) {
            return;
        }
        this.mutatedFields |= 131072;
        this.renderEffect = renderEffect;
    }

    @Override // androidx.compose.p005ui.graphics.GraphicsLayerScope
    /* JADX INFO: renamed from: k */
    public void mo17933k(float f3) {
        if (this.scaleY == f3) {
            return;
        }
        this.mutatedFields |= 2;
        this.scaleY = f3;
    }

    @Override // androidx.compose.p005ui.graphics.GraphicsLayerScope
    /* JADX INFO: renamed from: l */
    public void mo17934l(float f3) {
        if (this.translationX == f3) {
            return;
        }
        this.mutatedFields |= 8;
        this.translationX = f3;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public float getAlpha() {
        return this.alpha;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public long getAmbientShadowColor() {
        return this.ambientShadowColor;
    }

    @Override // androidx.compose.p005ui.graphics.GraphicsLayerScope
    /* JADX INFO: renamed from: o */
    public void mo17935o(int i3) {
        if (CompositingStrategy.m17879f(this.compositingStrategy, i3)) {
            return;
        }
        this.mutatedFields |= 32768;
        this.compositingStrategy = i3;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public boolean getClip() {
        return this.clip;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public int getCompositingStrategy() {
        return this.compositingStrategy;
    }

    @Override // androidx.compose.p005ui.graphics.GraphicsLayerScope
    /* JADX INFO: renamed from: r, reason: from getter */
    public float getCameraDistance() {
        return this.cameraDistance;
    }

    @Override // androidx.compose.p005ui.graphics.GraphicsLayerScope
    /* JADX INFO: renamed from: s */
    public void mo17937s(boolean z2) {
        if (this.clip != z2) {
            this.mutatedFields |= Http2.INITIAL_MAX_FRAME_SIZE;
            this.clip = z2;
        }
    }

    /* JADX INFO: renamed from: t, reason: from getter */
    public final Density getGraphicsDensity() {
        return this.graphicsDensity;
    }

    @Override // androidx.compose.p005ui.graphics.GraphicsLayerScope
    /* JADX INFO: renamed from: u */
    public void mo17938u(float f3) {
        if (this.shadowElevation == f3) {
            return;
        }
        this.mutatedFields |= 32;
        this.shadowElevation = f3;
    }

    /* JADX INFO: renamed from: v, reason: from getter */
    public final LayoutDirection getLayoutDirection() {
        return this.layoutDirection;
    }

    @Override // androidx.compose.p005ui.unit.Density
    /* JADX INFO: renamed from: w */
    public /* synthetic */ float mo4394w(int i3) {
        return AbstractC1841a.m23704d(this, i3);
    }

    /* JADX INFO: renamed from: x, reason: from getter */
    public final int getMutatedFields() {
        return this.mutatedFields;
    }

    /* JADX INFO: renamed from: y, reason: from getter */
    public final Outline getOutline() {
        return this.outline;
    }

    @Override // androidx.compose.p005ui.graphics.GraphicsLayerScope
    /* JADX INFO: renamed from: z, reason: from getter */
    public float getTranslationY() {
        return this.translationY;
    }

    @Override // androidx.compose.p005ui.unit.Density
    /* JADX INFO: renamed from: z0 */
    public /* synthetic */ float mo4395z0(float f3) {
        return AbstractC1841a.m23703c(this, f3);
    }
}
