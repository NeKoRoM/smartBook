package androidx.compose.p005ui.graphics;

import androidx.compose.p005ui.layout.PlacementScopeMarker;
import androidx.compose.p005ui.unit.Density;
import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u00020\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0003\u0010\u0004\"\u0004\b\u0005\u0010\u0006R\u001c\u0010\n\u001a\u00020\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b\b\u0010\u0004\"\u0004\b\t\u0010\u0006R\u001c\u0010\r\u001a\u00020\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u000b\u0010\u0004\"\u0004\b\f\u0010\u0006R\u001c\u0010\u0010\u001a\u00020\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u000e\u0010\u0004\"\u0004\b\u000f\u0010\u0006R\u001c\u0010\u0013\u001a\u00020\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0011\u0010\u0004\"\u0004\b\u0012\u0010\u0006R\u001c\u0010\u0016\u001a\u00020\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0014\u0010\u0004\"\u0004\b\u0015\u0010\u0006R*\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00178V@VX\u0096\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\f\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR*\u0010\u001d\u001a\u00020\u00172\u0006\u0010\u001d\u001a\u00020\u00178V@VX\u0096\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\f\u001a\u0004\b\u001e\u0010\u001a\"\u0004\b\u001f\u0010\u001cR\u001c\u0010\"\u001a\u00020\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b \u0010\u0004\"\u0004\b!\u0010\u0006R\u001c\u0010%\u001a\u00020\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b#\u0010\u0004\"\u0004\b$\u0010\u0006R\u001c\u0010(\u001a\u00020\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b&\u0010\u0004\"\u0004\b'\u0010\u0006R\u001c\u0010+\u001a\u00020\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b)\u0010\u0004\"\u0004\b*\u0010\u0006R\"\u0010/\u001a\u00020,8&@&X¦\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\f\u001a\u0004\b-\u0010\u001a\"\u0004\b.\u0010\u001cR\u001c\u00105\u001a\u0002008&@&X¦\u000e¢\u0006\f\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\"\u0010=\u001a\u0002068f@&X¦\u000e¢\u0006\u0012\u0012\u0004\b;\u0010<\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R(\u0010D\u001a\u0004\u0018\u00010>2\b\u0010?\u001a\u0004\u0018\u00010>8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR*\u0010F\u001a\u00020E2\u0006\u0010F\u001a\u00020E8V@VX\u0096\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\f\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR\u001a\u0010M\u001a\u00020K8VX\u0096\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\bL\u0010\u001aø\u0001\u0002\u0082\u0002\u0011\n\u0005\b¡\u001e0\u0001\n\u0002\b!\n\u0004\b!0\u0001¨\u0006NÀ\u0006\u0003"}, m150671d2 = {"Landroidx/compose/ui/graphics/GraphicsLayerScope;", "Landroidx/compose/ui/unit/Density;", "", "J", "()F", "i", "(F)V", "scaleX", "N", CampaignEx.JSON_KEY_AD_K, "scaleY", "getAlpha", "c", "alpha", "A", "l", "translationX", "z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "translationY", "getShadowElevation", "u", "shadowElevation", "Landroidx/compose/ui/graphics/Color;", "ambientShadowColor", "getAmbientShadowColor-0d7_KjU", "()J", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "(J)V", "spotShadowColor", "getSpotShadowColor-0d7_KjU", "H", "L", "f", "rotationX", "E", "g", "rotationY", "F", "h", "rotationZ", "r", "e", "cameraDistance", "Landroidx/compose/ui/graphics/TransformOrigin;", "a1", "d0", "transformOrigin", "Landroidx/compose/ui/graphics/Shape;", "getShape", "()Landroidx/compose/ui/graphics/Shape;", "B0", "(Landroidx/compose/ui/graphics/Shape;)V", "shape", "", "getClip", "()Z", "s", "(Z)V", "getClip$annotations", "()V", "clip", "Landroidx/compose/ui/graphics/RenderEffect;", "<anonymous parameter 0>", "getRenderEffect", "()Landroidx/compose/ui/graphics/RenderEffect;", "j", "(Landroidx/compose/ui/graphics/RenderEffect;)V", "renderEffect", "Landroidx/compose/ui/graphics/CompositingStrategy;", "compositingStrategy", "getCompositingStrategy--NrFUSI", "()I", "o", "(I)V", "Landroidx/compose/ui/geometry/Size;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "size", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@PlacementScopeMarker
public interface GraphicsLayerScope extends Density {

    /* JADX INFO: loaded from: classes.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    public static final class DefaultImpls {
    }

    /* JADX INFO: renamed from: A */
    float mo17913A();

    /* JADX INFO: renamed from: B0 */
    void mo17914B0(Shape shape);

    /* JADX INFO: renamed from: E */
    float mo17915E();

    /* JADX INFO: renamed from: F */
    float mo17916F();

    /* JADX INFO: renamed from: G */
    void mo17917G(long j3);

    /* JADX INFO: renamed from: H */
    void mo17918H(long j3);

    /* JADX INFO: renamed from: J */
    float mo17919J();

    /* JADX INFO: renamed from: L */
    float mo17920L();

    /* JADX INFO: renamed from: N */
    float mo17921N();

    /* JADX INFO: renamed from: a1 */
    long mo17922a1();

    /* JADX INFO: renamed from: b */
    long mo17923b();

    /* JADX INFO: renamed from: c */
    void mo17924c(float f3);

    /* JADX INFO: renamed from: d */
    void mo17925d(float f3);

    /* JADX INFO: renamed from: d0 */
    void mo17926d0(long j3);

    /* JADX INFO: renamed from: e */
    void mo17927e(float f3);

    /* JADX INFO: renamed from: f */
    void mo17928f(float f3);

    /* JADX INFO: renamed from: g */
    void mo17929g(float f3);

    /* JADX INFO: renamed from: h */
    void mo17930h(float f3);

    /* JADX INFO: renamed from: i */
    void mo17931i(float f3);

    /* JADX INFO: renamed from: j */
    void mo17932j(RenderEffect renderEffect);

    /* JADX INFO: renamed from: k */
    void mo17933k(float f3);

    /* JADX INFO: renamed from: l */
    void mo17934l(float f3);

    /* JADX INFO: renamed from: o */
    void mo17935o(int i3);

    /* JADX INFO: renamed from: r */
    float mo17936r();

    /* JADX INFO: renamed from: s */
    void mo17937s(boolean z2);

    /* JADX INFO: renamed from: u */
    void mo17938u(float f3);

    /* JADX INFO: renamed from: z */
    float mo17939z();
}
