package com.arkivanov.decompose.extensions.compose.stack.animation.predictiveback;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimatableKt;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.draw.DrawModifierKt;
import androidx.compose.p005ui.geometry.Size;
import androidx.compose.p005ui.graphics.Color;
import androidx.compose.p005ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.p005ui.graphics.GraphicsLayerScope;
import androidx.compose.p005ui.graphics.Shape;
import androidx.compose.p005ui.graphics.TransformOriginKt;
import androidx.compose.p005ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.p005ui.graphics.drawscope.DrawScope;
import androidx.compose.p005ui.unit.C1840Dp;
import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.PrimitiveSnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.core.app.NotificationCompat;
import com.arkivanov.decompose.ExperimentalDecomposeApi;
import com.arkivanov.essenty.backhandler.BackEvent;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScopeKt;
import okhttp3.internal.p420ws.WebSocketProtocol;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012:\b\u0002\u0010\f\u001a4\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0013\u0012\u00110\t¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0004¢\u0006\u0004\b\r\u0010\u000eJ\u001b\u0010\u0012\u001a\u00020\u0011*\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0018\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0002H\u0096@¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0011H\u0096@¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0011H\u0096@¢\u0006\u0004\b\u0019\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u001aRF\u0010\f\u001a4\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0013\u0012\u00110\t¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001bR \u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u001d0\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u001eR\u001b\u0010$\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R \u0010&\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u001d0\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010\u001eR\u001b\u0010\b\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b'\u0010!\u001a\u0004\b(\u0010#R+\u0010\n\u001a\u00020\t2\u0006\u0010)\u001a\u00020\t8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R+\u00105\u001a\u00020\u00052\u0006\u0010)\u001a\u00020\u00058B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u0010#\"\u0004\b3\u00104R\u0014\u00108\u001a\u0002068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b%\u00107R\u0014\u00109\u001a\u0002068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b \u00107¨\u0006:"}, m150671d2 = {"Lcom/arkivanov/decompose/extensions/compose/stack/animation/predictiveback/MaterialPredictiveBackAnimatable;", "Lcom/arkivanov/decompose/extensions/compose/stack/animation/predictiveback/PredictiveBackAnimatable;", "Lcom/arkivanov/essenty/backhandler/BackEvent;", "initialEvent", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "name", NotificationCompat.CATEGORY_PROGRESS, "Lcom/arkivanov/essenty/backhandler/BackEvent$SwipeEdge;", "edge", "Landroidx/compose/ui/graphics/Shape;", "exitShape", "<init>", "(Lcom/arkivanov/essenty/backhandler/BackEvent;Lkotlin/jvm/functions/Function2;)V", "Landroidx/compose/ui/graphics/GraphicsLayerScope;", "layoutShape", "", "s", "(Landroidx/compose/ui/graphics/GraphicsLayerScope;Landroidx/compose/ui/graphics/Shape;)V", NotificationCompat.CATEGORY_EVENT, "a", "(Lcom/arkivanov/essenty/backhandler/BackEvent;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "c", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/arkivanov/essenty/backhandler/BackEvent;", "Lkotlin/jvm/functions/Function2;", "Landroidx/compose/animation/core/Animatable;", "Landroidx/compose/animation/core/AnimationVector1D;", "Landroidx/compose/animation/core/Animatable;", "finishProgressAnimatable", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Landroidx/compose/runtime/State;", C13832nb.f102296q, "()F", "finishProgress", "e", "progressAnimatable", "f", "o", "<set-?>", "g", "Landroidx/compose/runtime/MutableState;", "m", "()Lcom/arkivanov/essenty/backhandler/BackEvent$SwipeEdge;", CampaignEx.JSON_KEY_AD_Q, "(Lcom/arkivanov/essenty/backhandler/BackEvent$SwipeEdge;)V", "h", "Landroidx/compose/runtime/MutableFloatState;", TtmlNode.TAG_P, "r", "(F)V", "touchY", "Landroidx/compose/ui/Modifier;", "()Landroidx/compose/ui/Modifier;", "exitModifier", "enterModifier", "extensions-compose_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
@ExperimentalDecomposeApi
@SourceDebugExtension
final class MaterialPredictiveBackAnimatable implements PredictiveBackAnimatable {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final BackEvent initialEvent;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Function2 exitShape;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Animatable finishProgressAnimatable;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final State finishProgress;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final Animatable progressAnimatable;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final State progress;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final MutableState edge;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final MutableFloatState touchY;

    /* JADX INFO: loaded from: classes7.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 9, 0}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f61424a;

        static {
            int[] iArr = new int[BackEvent.SwipeEdge.values().length];
            try {
                iArr[BackEvent.SwipeEdge.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[BackEvent.SwipeEdge.RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[BackEvent.SwipeEdge.UNKNOWN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f61424a = iArr;
        }
    }

    public MaterialPredictiveBackAnimatable(BackEvent initialEvent, Function2 function2) {
        Intrinsics.m151744j(initialEvent, "initialEvent");
        this.initialEvent = initialEvent;
        this.exitShape = function2;
        this.finishProgressAnimatable = AnimatableKt.m3200b(1.0f, 0.0f, 2, null);
        this.finishProgress = SnapshotStateKt.m15822e(new Function0<Float>() { // from class: com.arkivanov.decompose.extensions.compose.stack.animation.predictiveback.MaterialPredictiveBackAnimatable$finishProgress$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Float invoke() {
                return (Float) this.f61441g.finishProgressAnimatable.m3192m();
            }
        });
        this.progressAnimatable = AnimatableKt.m3200b(initialEvent.getProgress(), 0.0f, 2, null);
        this.progress = SnapshotStateKt.m15822e(new Function0<Float>() { // from class: com.arkivanov.decompose.extensions.compose.stack.animation.predictiveback.MaterialPredictiveBackAnimatable$progress$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Float invoke() {
                return (Float) this.f61442g.progressAnimatable.m3192m();
            }
        });
        this.edge = SnapshotStateKt__SnapshotStateKt.m15856e(initialEvent.getSwipeEdge(), null, 2, null);
        this.touchY = PrimitiveSnapshotStateKt.m15370a(initialEvent.getTouchY());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public final BackEvent.SwipeEdge m54822m() {
        return (BackEvent.SwipeEdge) this.edge.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public final float m54823n() {
        return ((Number) this.finishProgress.getValue()).floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public final float m54824o() {
        return ((Number) this.progress.getValue()).floatValue();
    }

    /* JADX INFO: renamed from: p */
    private final float m54825p() {
        return this.touchY.mo15227c();
    }

    /* JADX INFO: renamed from: q */
    private final void m54826q(BackEvent.SwipeEdge swipeEdge) {
        this.edge.setValue(swipeEdge);
    }

    /* JADX INFO: renamed from: r */
    private final void m54827r(float f3) {
        this.touchY.mo15325o(f3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: s */
    public final void m54828s(GraphicsLayerScope graphicsLayerScope, Shape shape) {
        float f3;
        BackEvent.SwipeEdge swipeEdgeM54822m = m54822m();
        int[] iArr = WhenMappings.f61424a;
        int i3 = iArr[swipeEdgeM54822m.ordinal()];
        float fMo4383D1 = 0.0f;
        if (i3 == 1) {
            f3 = 1.0f;
        } else if (i3 == 2) {
            f3 = 0.0f;
        } else {
            if (i3 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            f3 = 0.5f;
        }
        graphicsLayerScope.mo17926d0(TransformOriginKt.m18219a(f3, 0.5f));
        float fM54824o = 1.0f - (m54824o() / 10.0f);
        graphicsLayerScope.mo17931i(fM54824o);
        graphicsLayerScope.mo17933k(fM54824o);
        int i4 = iArr[m54822m().ordinal()];
        if (i4 == 1) {
            fMo4383D1 = -graphicsLayerScope.mo4383D1(C1840Dp.m23553h(8));
        } else if (i4 == 2) {
            fMo4383D1 = graphicsLayerScope.mo4383D1(C1840Dp.m23553h(8));
        } else if (i4 != 3) {
            throw new NoWhenBranchMatchedException();
        }
        graphicsLayerScope.mo17934l(fMo4383D1 * m54824o());
        graphicsLayerScope.mo17925d(((Size.m17535g(graphicsLayerScope.getSize()) / 20.0f) - graphicsLayerScope.mo4383D1(C1840Dp.m23553h(8))) * ((m54825p() - this.initialEvent.getTouchY()) / Size.m17535g(graphicsLayerScope.getSize())) * RangesKt.m151906g(m54824o() * 3.0f, 1.0f));
        graphicsLayerScope.mo17924c(m54823n());
        graphicsLayerScope.mo17914B0(shape);
        graphicsLayerScope.mo17937s(true);
    }

    @Override // com.arkivanov.decompose.extensions.compose.stack.animation.predictiveback.PredictiveBackAnimatable
    /* JADX INFO: renamed from: a */
    public Object mo54767a(BackEvent backEvent, Continuation continuation) {
        m54826q(backEvent.getSwipeEdge());
        m54827r(backEvent.getTouchY());
        Object objM3181f = Animatable.m3181f(this.progressAnimatable, Boxing.m151436d(backEvent.getProgress()), null, null, null, continuation, 14, null);
        return objM3181f == IntrinsicsKt.m151432f() ? objM3181f : Unit.f175455a;
    }

    @Override // com.arkivanov.decompose.extensions.compose.stack.animation.predictiveback.PredictiveBackAnimatable
    /* JADX INFO: renamed from: b */
    public Object mo54768b(Continuation continuation) {
        Object objM3181f = Animatable.m3181f(this.progressAnimatable, Boxing.m151436d(0.0f), null, null, null, continuation, 14, null);
        return objM3181f == IntrinsicsKt.m151432f() ? objM3181f : Unit.f175455a;
    }

    @Override // com.arkivanov.decompose.extensions.compose.stack.animation.predictiveback.PredictiveBackAnimatable
    /* JADX INFO: renamed from: c */
    public Object mo54769c(Continuation continuation) {
        Object objM158413g = CoroutineScopeKt.m158413g(new MaterialPredictiveBackAnimatable$finish$2(this, ((Number) this.progressAnimatable.m3192m()).floatValue(), RangesKt.m151906g(((Number) this.progressAnimatable.m3193n()).floatValue(), 1.0f) / 1.0f, null), continuation);
        return objM158413g == IntrinsicsKt.m151432f() ? objM158413g : Unit.f175455a;
    }

    @Override // com.arkivanov.decompose.extensions.compose.stack.animation.predictiveback.PredictiveBackAnimatable
    /* JADX INFO: renamed from: d */
    public Modifier mo54770d() {
        return DrawModifierKt.m17140d(Modifier.INSTANCE, new Function1<ContentDrawScope, Unit>() { // from class: com.arkivanov.decompose.extensions.compose.stack.animation.predictiveback.MaterialPredictiveBackAnimatable$enterModifier$1
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m54829b(ContentDrawScope drawWithContent) {
                Intrinsics.m151744j(drawWithContent, "$this$drawWithContent");
                drawWithContent.mo18457J0();
                DrawScope.CC.m18473o(drawWithContent, Color.m17826l(Color.INSTANCE.m17837a(), this.f61425g.m54823n() * 0.25f, 0.0f, 0.0f, 0.0f, 14, null), 0L, 0L, 0.0f, null, null, 0, WebSocketProtocol.PAYLOAD_SHORT, null);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m54829b((ContentDrawScope) obj);
                return Unit.f175455a;
            }
        });
    }

    @Override // com.arkivanov.decompose.extensions.compose.stack.animation.predictiveback.PredictiveBackAnimatable
    /* JADX INFO: renamed from: e */
    public Modifier mo54771e() {
        return this.exitShape == null ? LayoutCorners_androidKt.m54809h(Modifier.INSTANCE, new Function2<Modifier, LayoutCorners, Modifier>() { // from class: com.arkivanov.decompose.extensions.compose.stack.animation.predictiveback.MaterialPredictiveBackAnimatable$exitModifier$1
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Modifier invoke(Modifier withLayoutCorners, final LayoutCorners corners) {
                Intrinsics.m151744j(withLayoutCorners, "$this$withLayoutCorners");
                Intrinsics.m151744j(corners, "corners");
                final MaterialPredictiveBackAnimatable materialPredictiveBackAnimatable = this.f61426g;
                return GraphicsLayerModifierKt.m17909a(withLayoutCorners, new Function1<GraphicsLayerScope, Unit>() { // from class: com.arkivanov.decompose.extensions.compose.stack.animation.predictiveback.MaterialPredictiveBackAnimatable$exitModifier$1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m54831b(GraphicsLayerScope graphicsLayer) {
                        Intrinsics.m151744j(graphicsLayer, "$this$graphicsLayer");
                        MaterialPredictiveBackAnimatable materialPredictiveBackAnimatable2 = materialPredictiveBackAnimatable;
                        materialPredictiveBackAnimatable2.m54828s(graphicsLayer, LayoutCornersKt.m54801b(corners, materialPredictiveBackAnimatable2.m54824o()));
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m54831b((GraphicsLayerScope) obj);
                        return Unit.f175455a;
                    }
                });
            }
        }) : GraphicsLayerModifierKt.m17909a(Modifier.INSTANCE, new Function1<GraphicsLayerScope, Unit>() { // from class: com.arkivanov.decompose.extensions.compose.stack.animation.predictiveback.MaterialPredictiveBackAnimatable$exitModifier$2
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m54832b(GraphicsLayerScope graphicsLayer) {
                Intrinsics.m151744j(graphicsLayer, "$this$graphicsLayer");
                MaterialPredictiveBackAnimatable materialPredictiveBackAnimatable = this.f61429g;
                materialPredictiveBackAnimatable.m54828s(graphicsLayer, (Shape) materialPredictiveBackAnimatable.exitShape.invoke(Float.valueOf(this.f61429g.m54824o()), this.f61429g.m54822m()));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m54832b((GraphicsLayerScope) obj);
                return Unit.f175455a;
            }
        });
    }
}
