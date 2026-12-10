package com.arkivanov.decompose.extensions.compose.stack.animation.predictiveback;

import androidx.compose.animation.core.Animatable;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.geometry.Size;
import androidx.compose.p005ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.p005ui.graphics.GraphicsLayerScope;
import androidx.compose.p005ui.graphics.Shape;
import androidx.compose.p005ui.util.MathHelpersKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import androidx.core.app.NotificationCompat;
import com.arkivanov.decompose.ExperimentalDecomposeApi;
import com.arkivanov.essenty.backhandler.BackEvent;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScopeKt;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0003\u0018\u0000 C2\u00020\u0001:\u0001DJK\u0010\r\u001a\u00020\f*\u00020\u000226\u0010\u000b\u001a2\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u0003H\u0002¢\u0006\u0004\b\r\u0010\u000eJK\u0010\u000f\u001a\u00020\f*\u00020\u000226\u0010\u000b\u001a2\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u0003H\u0002¢\u0006\u0004\b\u000f\u0010\u000eJf\u0010\u0016\u001a\u00020\f2T\u0010\u0015\u001a+\u0012'\b\u0001\u0012#\b\u0001\u0012\u0004\u0012\u00020\u0011\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u0003¢\u0006\u0002\b\u00140\u0010\"#\b\u0001\u0012\u0004\u0012\u00020\u0011\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u0003¢\u0006\u0002\b\u0014H\u0082@¢\u0006\u0004\b\u0016\u0010\u0017J\u0013\u0010\u0018\u001a\u00020\u0004*\u00020\u0004H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0013\u0010\u001a\u001a\u00020\u0004*\u00020\u0004H\u0002¢\u0006\u0004\b\u001a\u0010\u0019J\u0018\u0010\u001d\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\u001bH\u0096@¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\fH\u0096@¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\fH\u0096@¢\u0006\u0004\b!\u0010 RF\u0010#\u001a4\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n\u0018\u00010\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\"RF\u0010$\u001a4\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n\u0018\u00010\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R \u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020&0%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010'R\u001b\u0010-\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R \u0010/\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020&0%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010'R\u001b\u00102\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b0\u0010*\u001a\u0004\b1\u0010,R \u00104\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020&0%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u0010'R\u001b\u00107\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b5\u0010*\u001a\u0004\b6\u0010,R+\u0010\t\u001a\u00020\b2\u0006\u00108\u001a\u00020\b8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R\u0014\u0010A\u001a\u00020?8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b.\u0010@R\u0014\u0010B\u001a\u00020?8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b)\u0010@¨\u0006E"}, m150671d2 = {"Lcom/arkivanov/decompose/extensions/compose/stack/animation/predictiveback/AndroidPredictiveBackAnimatable;", "Lcom/arkivanov/decompose/extensions/compose/stack/animation/predictiveback/PredictiveBackAnimatable;", "Landroidx/compose/ui/graphics/GraphicsLayerScope;", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "name", NotificationCompat.CATEGORY_PROGRESS, "Lcom/arkivanov/essenty/backhandler/BackEvent$SwipeEdge;", "edge", "Landroidx/compose/ui/graphics/Shape;", "layoutShape", "", "x", "(Landroidx/compose/ui/graphics/GraphicsLayerScope;Lkotlin/jvm/functions/Function2;)V", "w", "", "Lkotlinx/coroutines/CoroutineScope;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "actions", "o", "([Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", CampaignEx.JSON_KEY_AD_Q, "(F)F", TtmlNode.TAG_P, "Lcom/arkivanov/essenty/backhandler/BackEvent;", NotificationCompat.CATEGORY_EVENT, "a", "(Lcom/arkivanov/essenty/backhandler/BackEvent;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "c", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lkotlin/jvm/functions/Function2;", "exitShape", "enterShape", "Landroidx/compose/animation/core/Animatable;", "Landroidx/compose/animation/core/AnimationVector1D;", "Landroidx/compose/animation/core/Animatable;", "exitProgressAnimatable", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Landroidx/compose/runtime/State;", "t", "()F", "exitProgress", "e", "enterProgressAnimatable", "f", "s", "enterProgress", "g", "finishProgressAnimatable", "h", "u", "finishProgress", "<set-?>", "i", "Landroidx/compose/runtime/MutableState;", "r", "()Lcom/arkivanov/essenty/backhandler/BackEvent$SwipeEdge;", "v", "(Lcom/arkivanov/essenty/backhandler/BackEvent$SwipeEdge;)V", "Landroidx/compose/ui/Modifier;", "()Landroidx/compose/ui/Modifier;", "exitModifier", "enterModifier", "j", "Companion", "extensions-compose_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
@ExperimentalDecomposeApi
@SourceDebugExtension
final class AndroidPredictiveBackAnimatable implements PredictiveBackAnimatable {

    /* JADX INFO: renamed from: j */
    private static final Companion f61340j = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Function2 exitShape;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Function2 enterShape;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Animatable exitProgressAnimatable;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final State exitProgress;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final Animatable enterProgressAnimatable;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final State enterProgress;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final Animatable finishProgressAnimatable;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final State finishProgress;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final MutableState edge;

    @Metadata(m150670d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, m150671d2 = {"Lcom/arkivanov/decompose/extensions/compose/stack/animation/predictiveback/AndroidPredictiveBackAnimatable$Companion;", "", "()V", "PROGRESS_THRESHOLD", "", "extensions-compose_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
    private static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: o */
    private final Object m54757o(Function2[] function2Arr, Continuation continuation) {
        Object objM158413g = CoroutineScopeKt.m158413g(new AndroidPredictiveBackAnimatable$awaitAll$2(function2Arr, null), continuation);
        return objM158413g == IntrinsicsKt.m151432f() ? objM158413g : Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public final float m54758p(float f3) {
        if (f3 < 0.05f) {
            return 0.0f;
        }
        return MathHelpersKt.m23731b(0.4f, 1.0f, (f3 - 0.05f) / 0.95f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q */
    public final float m54759q(float f3) {
        if (f3 < 0.05f) {
            return f3;
        }
        return 1.0f;
    }

    /* JADX INFO: renamed from: r */
    private final BackEvent.SwipeEdge m54760r() {
        return (BackEvent.SwipeEdge) this.edge.getValue();
    }

    /* JADX INFO: renamed from: s */
    private final float m54761s() {
        return ((Number) this.enterProgress.getValue()).floatValue();
    }

    /* JADX INFO: renamed from: t */
    private final float m54762t() {
        return ((Number) this.exitProgress.getValue()).floatValue();
    }

    /* JADX INFO: renamed from: u */
    private final float m54763u() {
        return ((Number) this.finishProgress.getValue()).floatValue();
    }

    /* JADX INFO: renamed from: v */
    private final void m54764v(BackEvent.SwipeEdge swipeEdge) {
        this.edge.setValue(swipeEdge);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: w */
    public final void m54765w(GraphicsLayerScope graphicsLayerScope, Function2 function2) {
        float fM23731b = MathHelpersKt.m23731b(m54761s(), 1.0f, m54763u());
        graphicsLayerScope.mo17924c(fM23731b);
        graphicsLayerScope.mo17931i(MathHelpersKt.m23731b(MathHelpersKt.m23731b(0.95f, 0.9f, m54761s()), 1.0f, m54763u()));
        graphicsLayerScope.mo17933k(graphicsLayerScope.mo17919J());
        graphicsLayerScope.mo17934l(MathHelpersKt.m23731b((-Size.m17537i(graphicsLayerScope.mo17923b())) * 0.15f, 0.0f, fM23731b));
        graphicsLayerScope.mo17914B0((Shape) function2.invoke(Float.valueOf(m54763u()), m54760r()));
        graphicsLayerScope.mo17937s(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: x */
    public final void m54766x(GraphicsLayerScope graphicsLayerScope, Function2 function2) {
        graphicsLayerScope.mo17924c(1.0f - m54762t());
        graphicsLayerScope.mo17931i(1.0f - (m54762t() * 0.1f));
        graphicsLayerScope.mo17933k(graphicsLayerScope.mo17919J());
        graphicsLayerScope.mo17934l(Size.m17537i(graphicsLayerScope.mo17923b()) * 0.5f * m54762t());
        graphicsLayerScope.mo17914B0((Shape) function2.invoke(Float.valueOf(m54762t()), m54760r()));
        graphicsLayerScope.mo17937s(true);
    }

    @Override // com.arkivanov.decompose.extensions.compose.stack.animation.predictiveback.PredictiveBackAnimatable
    /* JADX INFO: renamed from: a */
    public Object mo54767a(BackEvent backEvent, Continuation continuation) {
        m54764v(backEvent.getSwipeEdge());
        Object objM54757o = m54757o(new Function2[]{new AndroidPredictiveBackAnimatable$animate$2(this, backEvent, null), new AndroidPredictiveBackAnimatable$animate$3(this, backEvent, null)}, continuation);
        return objM54757o == IntrinsicsKt.m151432f() ? objM54757o : Unit.f175455a;
    }

    @Override // com.arkivanov.decompose.extensions.compose.stack.animation.predictiveback.PredictiveBackAnimatable
    /* JADX INFO: renamed from: b */
    public Object mo54768b(Continuation continuation) {
        Object objM54757o = m54757o(new Function2[]{new AndroidPredictiveBackAnimatable$cancel$2(this, null), new AndroidPredictiveBackAnimatable$cancel$3(this, null)}, continuation);
        return objM54757o == IntrinsicsKt.m151432f() ? objM54757o : Unit.f175455a;
    }

    @Override // com.arkivanov.decompose.extensions.compose.stack.animation.predictiveback.PredictiveBackAnimatable
    /* JADX INFO: renamed from: c */
    public Object mo54769c(Continuation continuation) {
        Object objM54757o = m54757o(new Function2[]{new AndroidPredictiveBackAnimatable$finish$2(this, null), new AndroidPredictiveBackAnimatable$finish$3(this, null)}, continuation);
        return objM54757o == IntrinsicsKt.m151432f() ? objM54757o : Unit.f175455a;
    }

    @Override // com.arkivanov.decompose.extensions.compose.stack.animation.predictiveback.PredictiveBackAnimatable
    /* JADX INFO: renamed from: d */
    public Modifier mo54770d() {
        return this.enterShape == null ? LayoutCorners_androidKt.m54809h(Modifier.INSTANCE, new Function2<Modifier, LayoutCorners, Modifier>() { // from class: com.arkivanov.decompose.extensions.compose.stack.animation.predictiveback.AndroidPredictiveBackAnimatable$enterModifier$1
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Modifier invoke(Modifier withLayoutCorners, final LayoutCorners corners) {
                Intrinsics.m151744j(withLayoutCorners, "$this$withLayoutCorners");
                Intrinsics.m151744j(corners, "corners");
                final AndroidPredictiveBackAnimatable androidPredictiveBackAnimatable = this.f61363g;
                return GraphicsLayerModifierKt.m17909a(withLayoutCorners, new Function1<GraphicsLayerScope, Unit>() { // from class: com.arkivanov.decompose.extensions.compose.stack.animation.predictiveback.AndroidPredictiveBackAnimatable$enterModifier$1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m54773b(GraphicsLayerScope graphicsLayer) {
                        Intrinsics.m151744j(graphicsLayer, "$this$graphicsLayer");
                        AndroidPredictiveBackAnimatable androidPredictiveBackAnimatable2 = androidPredictiveBackAnimatable;
                        final LayoutCorners layoutCorners = corners;
                        androidPredictiveBackAnimatable2.m54765w(graphicsLayer, new Function2<Float, BackEvent.SwipeEdge, Shape>() { // from class: com.arkivanov.decompose.extensions.compose.stack.animation.predictiveback.AndroidPredictiveBackAnimatable.enterModifier.1.1.1
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final Shape m54774b(float f3, BackEvent.SwipeEdge swipeEdge) {
                                Intrinsics.m151744j(swipeEdge, "<anonymous parameter 1>");
                                return LayoutCornersKt.m54801b(layoutCorners, 1.0f - f3);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                return m54774b(((Number) obj).floatValue(), (BackEvent.SwipeEdge) obj2);
                            }
                        });
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m54773b((GraphicsLayerScope) obj);
                        return Unit.f175455a;
                    }
                });
            }
        }) : GraphicsLayerModifierKt.m17909a(Modifier.INSTANCE, new Function1<GraphicsLayerScope, Unit>() { // from class: com.arkivanov.decompose.extensions.compose.stack.animation.predictiveback.AndroidPredictiveBackAnimatable$enterModifier$2
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m54775b(GraphicsLayerScope graphicsLayer) {
                Intrinsics.m151744j(graphicsLayer, "$this$graphicsLayer");
                AndroidPredictiveBackAnimatable androidPredictiveBackAnimatable = this.f61367g;
                androidPredictiveBackAnimatable.m54765w(graphicsLayer, androidPredictiveBackAnimatable.enterShape);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m54775b((GraphicsLayerScope) obj);
                return Unit.f175455a;
            }
        });
    }

    @Override // com.arkivanov.decompose.extensions.compose.stack.animation.predictiveback.PredictiveBackAnimatable
    /* JADX INFO: renamed from: e */
    public Modifier mo54771e() {
        return this.exitShape == null ? LayoutCorners_androidKt.m54809h(Modifier.INSTANCE, new Function2<Modifier, LayoutCorners, Modifier>() { // from class: com.arkivanov.decompose.extensions.compose.stack.animation.predictiveback.AndroidPredictiveBackAnimatable$exitModifier$1
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Modifier invoke(Modifier withLayoutCorners, final LayoutCorners corners) {
                Intrinsics.m151744j(withLayoutCorners, "$this$withLayoutCorners");
                Intrinsics.m151744j(corners, "corners");
                final AndroidPredictiveBackAnimatable androidPredictiveBackAnimatable = this.f61369g;
                return GraphicsLayerModifierKt.m17909a(withLayoutCorners, new Function1<GraphicsLayerScope, Unit>() { // from class: com.arkivanov.decompose.extensions.compose.stack.animation.predictiveback.AndroidPredictiveBackAnimatable$exitModifier$1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m54778b(GraphicsLayerScope graphicsLayer) {
                        Intrinsics.m151744j(graphicsLayer, "$this$graphicsLayer");
                        AndroidPredictiveBackAnimatable androidPredictiveBackAnimatable2 = androidPredictiveBackAnimatable;
                        final LayoutCorners layoutCorners = corners;
                        androidPredictiveBackAnimatable2.m54766x(graphicsLayer, new Function2<Float, BackEvent.SwipeEdge, Shape>() { // from class: com.arkivanov.decompose.extensions.compose.stack.animation.predictiveback.AndroidPredictiveBackAnimatable.exitModifier.1.1.1
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final Shape m54779b(float f3, BackEvent.SwipeEdge swipeEdge) {
                                Intrinsics.m151744j(swipeEdge, "<anonymous parameter 1>");
                                return LayoutCornersKt.m54801b(layoutCorners, f3);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                return m54779b(((Number) obj).floatValue(), (BackEvent.SwipeEdge) obj2);
                            }
                        });
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m54778b((GraphicsLayerScope) obj);
                        return Unit.f175455a;
                    }
                });
            }
        }) : GraphicsLayerModifierKt.m17909a(Modifier.INSTANCE, new Function1<GraphicsLayerScope, Unit>() { // from class: com.arkivanov.decompose.extensions.compose.stack.animation.predictiveback.AndroidPredictiveBackAnimatable$exitModifier$2
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m54780b(GraphicsLayerScope graphicsLayer) {
                Intrinsics.m151744j(graphicsLayer, "$this$graphicsLayer");
                AndroidPredictiveBackAnimatable androidPredictiveBackAnimatable = this.f61373g;
                androidPredictiveBackAnimatable.m54766x(graphicsLayer, androidPredictiveBackAnimatable.exitShape);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m54780b((GraphicsLayerScope) obj);
                return Unit.f175455a;
            }
        });
    }
}
