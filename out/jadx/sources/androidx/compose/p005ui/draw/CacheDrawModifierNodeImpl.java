package androidx.compose.p005ui.draw;

import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.graphics.GraphicsContext;
import androidx.compose.p005ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.p005ui.internal.InlineClassHelperKt;
import androidx.compose.p005ui.node.DelegatableNodeKt;
import androidx.compose.p005ui.node.DrawModifierNodeKt;
import androidx.compose.p005ui.node.NodeKind;
import androidx.compose.p005ui.node.ObserverModifierNode;
import androidx.compose.p005ui.node.ObserverModifierNodeKt;
import androidx.compose.p005ui.unit.Density;
import androidx.compose.p005ui.unit.IntSizeKt;
import androidx.compose.p005ui.unit.LayoutDirection;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B(\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0017\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0002\b\t¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0015\u0010\u0013J\u000f\u0010\u0016\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0016\u0010\u0013J\u0013\u0010\u0017\u001a\u00020\u0011*\u00020\rH\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001e\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0018\u0010\"\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!RL\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0002\b\t2\u0017\u0010#\u001a\u0013\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0002\b\t8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u0014\u0010-\u001a\u00020*8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b+\u0010,R\u0014\u00101\u001a\u00020.8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b/\u00100R\u001a\u00105\u001a\u0002028VX\u0096\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b3\u00104R\u0011\u00109\u001a\u0002068F¢\u0006\u0006\u001a\u0004\b7\u00108\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006:"}, m150671d2 = {"Landroidx/compose/ui/draw/CacheDrawModifierNodeImpl;", "Landroidx/compose/ui/Modifier$Node;", "Landroidx/compose/ui/draw/CacheDrawModifierNode;", "Landroidx/compose/ui/node/ObserverModifierNode;", "Landroidx/compose/ui/draw/BuildDrawCacheParams;", "Landroidx/compose/ui/draw/CacheDrawScope;", "cacheDrawScope", "Lkotlin/Function1;", "Landroidx/compose/ui/draw/DrawResult;", "Lkotlin/ExtensionFunctionType;", "block", "<init>", "(Landroidx/compose/ui/draw/CacheDrawScope;Lkotlin/jvm/functions/Function1;)V", "Landroidx/compose/ui/graphics/drawscope/ContentDrawScope;", "contentDrawScope", "t2", "(Landroidx/compose/ui/graphics/drawscope/ContentDrawScope;)Landroidx/compose/ui/draw/DrawResult;", "", "c2", "()V", "w0", "Y0", "m1", "t", "(Landroidx/compose/ui/graphics/drawscope/ContentDrawScope;)V", TtmlNode.TAG_P, "Landroidx/compose/ui/draw/CacheDrawScope;", "", CampaignEx.JSON_KEY_AD_Q, "Z", "isCacheValid", "Landroidx/compose/ui/draw/ScopedGraphicsContext;", "r", "Landroidx/compose/ui/draw/ScopedGraphicsContext;", "cachedGraphicsContext", "value", "s", "Lkotlin/jvm/functions/Function1;", "r2", "()Lkotlin/jvm/functions/Function1;", "u2", "(Lkotlin/jvm/functions/Function1;)V", "Landroidx/compose/ui/unit/Density;", "getDensity", "()Landroidx/compose/ui/unit/Density;", "density", "Landroidx/compose/ui/unit/LayoutDirection;", "getLayoutDirection", "()Landroidx/compose/ui/unit/LayoutDirection;", "layoutDirection", "Landroidx/compose/ui/geometry/Size;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()J", "size", "Landroidx/compose/ui/graphics/GraphicsContext;", "s2", "()Landroidx/compose/ui/graphics/GraphicsContext;", "graphicsContext", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
final class CacheDrawModifierNodeImpl extends Modifier.Node implements CacheDrawModifierNode, ObserverModifierNode, BuildDrawCacheParams {

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private final CacheDrawScope cacheDrawScope;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private boolean isCacheValid;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private ScopedGraphicsContext cachedGraphicsContext;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private Function1 block;

    public CacheDrawModifierNodeImpl(CacheDrawScope cacheDrawScope, Function1 function1) {
        this.cacheDrawScope = cacheDrawScope;
        this.block = function1;
        cacheDrawScope.m17125t(this);
        cacheDrawScope.m17128y(new Function0<GraphicsContext>() { // from class: androidx.compose.ui.draw.CacheDrawModifierNodeImpl.1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final GraphicsContext invoke() {
                return CacheDrawModifierNodeImpl.this.m17117s2();
            }
        });
    }

    /* JADX INFO: renamed from: t2 */
    private final DrawResult m17115t2(ContentDrawScope contentDrawScope) {
        if (!this.isCacheValid) {
            final CacheDrawScope cacheDrawScope = this.cacheDrawScope;
            cacheDrawScope.m17127x(null);
            cacheDrawScope.m17126v(contentDrawScope);
            ObserverModifierNodeKt.m20657a(this, new Function0<Unit>() { // from class: androidx.compose.ui.draw.CacheDrawModifierNodeImpl$getOrBuildCachedDrawBlock$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Object invoke() {
                    m168237invoke();
                    return Unit.f175455a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m168237invoke() {
                    this.f26193g.getBlock().invoke(cacheDrawScope);
                }
            });
            if (cacheDrawScope.getDrawResult() == null) {
                InlineClassHelperKt.m19570c("DrawResult not defined, did you forget to call onDraw?");
                throw new KotlinNothingValueException();
            }
            this.isCacheValid = true;
        }
        DrawResult drawResultM17122n = this.cacheDrawScope.getDrawResult();
        Intrinsics.m151741g(drawResultM17122n);
        return drawResultM17122n;
    }

    @Override // androidx.compose.p005ui.node.ObserverModifierNode
    /* JADX INFO: renamed from: Y0 */
    public void mo3859Y0() {
        mo17114m1();
    }

    @Override // androidx.compose.p005ui.draw.BuildDrawCacheParams
    /* JADX INFO: renamed from: b */
    public long mo17113b() {
        return IntSizeKt.m23646e(DelegatableNodeKt.m19991h(this, NodeKind.m20631a(128)).mo19651a());
    }

    @Override // androidx.compose.ui.Modifier.Node
    /* JADX INFO: renamed from: c2 */
    public void mo2965c2() {
        super.mo2965c2();
        ScopedGraphicsContext scopedGraphicsContext = this.cachedGraphicsContext;
        if (scopedGraphicsContext != null) {
            scopedGraphicsContext.m17171d();
        }
    }

    @Override // androidx.compose.p005ui.draw.BuildDrawCacheParams
    public Density getDensity() {
        return DelegatableNodeKt.m19992i(this);
    }

    @Override // androidx.compose.p005ui.draw.BuildDrawCacheParams
    public LayoutDirection getLayoutDirection() {
        return DelegatableNodeKt.m19995l(this);
    }

    @Override // androidx.compose.p005ui.draw.CacheDrawModifierNode
    /* JADX INFO: renamed from: m1 */
    public void mo17114m1() {
        ScopedGraphicsContext scopedGraphicsContext = this.cachedGraphicsContext;
        if (scopedGraphicsContext != null) {
            scopedGraphicsContext.m17171d();
        }
        this.isCacheValid = false;
        this.cacheDrawScope.m17127x(null);
        DrawModifierNodeKt.m20034a(this);
    }

    /* JADX INFO: renamed from: r2, reason: from getter */
    public final Function1 getBlock() {
        return this.block;
    }

    /* JADX INFO: renamed from: s2 */
    public final GraphicsContext m17117s2() {
        ScopedGraphicsContext scopedGraphicsContext = this.cachedGraphicsContext;
        if (scopedGraphicsContext == null) {
            scopedGraphicsContext = new ScopedGraphicsContext();
            this.cachedGraphicsContext = scopedGraphicsContext;
        }
        if (scopedGraphicsContext.getGraphicsContext() == null) {
            scopedGraphicsContext.m17172e(DelegatableNodeKt.m19993j(this));
        }
        return scopedGraphicsContext;
    }

    @Override // androidx.compose.p005ui.node.DrawModifierNode
    /* JADX INFO: renamed from: t */
    public void mo2969t(ContentDrawScope contentDrawScope) {
        m17115t2(contentDrawScope).getBlock().invoke(contentDrawScope);
    }

    /* JADX INFO: renamed from: u2 */
    public final void m17118u2(Function1 function1) {
        this.block = function1;
        mo17114m1();
    }

    @Override // androidx.compose.p005ui.node.DrawModifierNode
    /* JADX INFO: renamed from: w0 */
    public void mo2973w0() {
        mo17114m1();
    }
}
