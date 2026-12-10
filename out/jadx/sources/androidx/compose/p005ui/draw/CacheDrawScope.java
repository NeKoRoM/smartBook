package androidx.compose.p005ui.draw;

import androidx.compose.p005ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.p005ui.unit.AbstractC1841a;
import androidx.compose.p005ui.unit.AbstractC1842b;
import androidx.compose.p005ui.unit.Density;
import androidx.compose.p005ui.unit.LayoutDirection;
import androidx.compose.runtime.internal.StabilityInferred;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes14.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0000¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\n\u001a\u00020\t2\u0017\u0010\b\u001a\u0013\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0002\b\u0007¢\u0006\u0004\b\n\u0010\u000bJ&\u0010\r\u001a\u00020\t2\u0017\u0010\b\u001a\u0013\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0002\b\u0007¢\u0006\u0004\b\r\u0010\u000bR\"\u0010\u0015\u001a\u00020\u000e8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R$\u0010\u001c\u001a\u0004\u0018\u00010\t8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR$\u0010#\u001a\u0004\u0018\u00010\f8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R*\u0010,\u001a\n\u0012\u0004\u0012\u00020%\u0018\u00010$8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\u0017\u0010/\u001a\u00020-8Fø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u000f\u0010.R\u0011\u00103\u001a\u0002008F¢\u0006\u0006\u001a\u0004\b1\u00102R\u0014\u00107\u001a\u0002048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b5\u00106R\u0014\u00109\u001a\u0002048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b8\u00106\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006:"}, m150671d2 = {"Landroidx/compose/ui/draw/CacheDrawScope;", "Landroidx/compose/ui/unit/Density;", "<init>", "()V", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "", "Lkotlin/ExtensionFunctionType;", "block", "Landroidx/compose/ui/draw/DrawResult;", TtmlNode.TAG_P, "(Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/draw/DrawResult;", "Landroidx/compose/ui/graphics/drawscope/ContentDrawScope;", CampaignEx.JSON_KEY_AD_Q, "Landroidx/compose/ui/draw/BuildDrawCacheParams;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/compose/ui/draw/BuildDrawCacheParams;", "getCacheParams$ui_release", "()Landroidx/compose/ui/draw/BuildDrawCacheParams;", "t", "(Landroidx/compose/ui/draw/BuildDrawCacheParams;)V", "cacheParams", "c", "Landroidx/compose/ui/draw/DrawResult;", C13832nb.f102296q, "()Landroidx/compose/ui/draw/DrawResult;", "x", "(Landroidx/compose/ui/draw/DrawResult;)V", "drawResult", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Landroidx/compose/ui/graphics/drawscope/ContentDrawScope;", "m", "()Landroidx/compose/ui/graphics/drawscope/ContentDrawScope;", "v", "(Landroidx/compose/ui/graphics/drawscope/ContentDrawScope;)V", "contentDrawScope", "Lkotlin/Function0;", "Landroidx/compose/ui/graphics/GraphicsContext;", "f", "Lkotlin/jvm/functions/Function0;", "getGraphicsContextProvider$ui_release", "()Lkotlin/jvm/functions/Function0;", "y", "(Lkotlin/jvm/functions/Function0;)V", "graphicsContextProvider", "Landroidx/compose/ui/geometry/Size;", "()J", "size", "Landroidx/compose/ui/unit/LayoutDirection;", "getLayoutDirection", "()Landroidx/compose/ui/unit/LayoutDirection;", "layoutDirection", "", "getDensity", "()F", "density", "C1", "fontScale", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class CacheDrawScope implements Density {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private BuildDrawCacheParams cacheParams = EmptyBuildDrawCacheParams.f26211b;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private DrawResult drawResult;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private ContentDrawScope contentDrawScope;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private Function0 graphicsContextProvider;

    @Override // androidx.compose.p005ui.unit.FontScaling
    /* JADX INFO: renamed from: C1 */
    public float getFontScale() {
        return this.cacheParams.getDensity().getFontScale();
    }

    @Override // androidx.compose.p005ui.unit.Density
    /* JADX INFO: renamed from: D1 */
    public /* synthetic */ float mo4383D1(float f3) {
        return AbstractC1841a.m23707g(this, f3);
    }

    @Override // androidx.compose.p005ui.unit.Density
    /* JADX INFO: renamed from: G0 */
    public /* synthetic */ long mo4384G0(long j3) {
        return AbstractC1841a.m23708h(this, j3);
    }

    @Override // androidx.compose.p005ui.unit.Density
    /* JADX INFO: renamed from: H1 */
    public /* synthetic */ int mo4385H1(long j3) {
        return AbstractC1841a.m23701a(this, j3);
    }

    @Override // androidx.compose.p005ui.unit.FontScaling
    /* JADX INFO: renamed from: O0 */
    public /* synthetic */ long mo4386O0(float f3) {
        return AbstractC1842b.m23711b(this, f3);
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

    /* JADX INFO: renamed from: b */
    public final long m17120b() {
        return this.cacheParams.mo17113b();
    }

    @Override // androidx.compose.p005ui.unit.Density
    /* JADX INFO: renamed from: b1 */
    public /* synthetic */ int mo4391b1(float f3) {
        return AbstractC1841a.m23702b(this, f3);
    }

    @Override // androidx.compose.p005ui.unit.Density
    /* JADX INFO: renamed from: f1 */
    public /* synthetic */ float mo4392f1(long j3) {
        return AbstractC1841a.m23706f(this, j3);
    }

    @Override // androidx.compose.p005ui.unit.Density
    public float getDensity() {
        return this.cacheParams.getDensity().getDensity();
    }

    public final LayoutDirection getLayoutDirection() {
        return this.cacheParams.getLayoutDirection();
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final ContentDrawScope getContentDrawScope() {
        return this.contentDrawScope;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final DrawResult getDrawResult() {
        return this.drawResult;
    }

    /* JADX INFO: renamed from: p */
    public final DrawResult m17123p(final Function1 block) {
        return m17124q(new Function1<ContentDrawScope, Unit>() { // from class: androidx.compose.ui.draw.CacheDrawScope$onDrawBehind$1
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m17129b(ContentDrawScope contentDrawScope) {
                block.invoke(contentDrawScope);
                contentDrawScope.mo18457J0();
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m17129b((ContentDrawScope) obj);
                return Unit.f175455a;
            }
        });
    }

    /* JADX INFO: renamed from: q */
    public final DrawResult m17124q(Function1 block) {
        DrawResult drawResult = new DrawResult(block);
        this.drawResult = drawResult;
        return drawResult;
    }

    /* JADX INFO: renamed from: t */
    public final void m17125t(BuildDrawCacheParams buildDrawCacheParams) {
        this.cacheParams = buildDrawCacheParams;
    }

    /* JADX INFO: renamed from: v */
    public final void m17126v(ContentDrawScope contentDrawScope) {
        this.contentDrawScope = contentDrawScope;
    }

    @Override // androidx.compose.p005ui.unit.Density
    /* JADX INFO: renamed from: w */
    public /* synthetic */ float mo4394w(int i3) {
        return AbstractC1841a.m23704d(this, i3);
    }

    /* JADX INFO: renamed from: x */
    public final void m17127x(DrawResult drawResult) {
        this.drawResult = drawResult;
    }

    /* JADX INFO: renamed from: y */
    public final void m17128y(Function0 function0) {
        this.graphicsContextProvider = function0;
    }

    @Override // androidx.compose.p005ui.unit.Density
    /* JADX INFO: renamed from: z0 */
    public /* synthetic */ float mo4395z0(float f3) {
        return AbstractC1841a.m23703c(this, f3);
    }
}
