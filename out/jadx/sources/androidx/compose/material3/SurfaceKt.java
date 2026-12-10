package androidx.compose.material3;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.selection.SelectableKt;
import androidx.compose.foundation.selection.ToggleableKt;
import androidx.compose.p005ui.Alignment;
import androidx.compose.p005ui.ComposedModifierKt;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.draw.ClipKt;
import androidx.compose.p005ui.graphics.Color;
import androidx.compose.p005ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.p005ui.graphics.RectangleShapeKt;
import androidx.compose.p005ui.graphics.Shape;
import androidx.compose.p005ui.input.pointer.PointerInputScope;
import androidx.compose.p005ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.p005ui.layout.MeasurePolicy;
import androidx.compose.p005ui.node.ComposeUiNode;
import androidx.compose.p005ui.platform.CompositionLocalsKt;
import androidx.compose.p005ui.semantics.SemanticsModifierKt;
import androidx.compose.p005ui.semantics.SemanticsPropertiesKt;
import androidx.compose.p005ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.p005ui.unit.C1840Dp;
import androidx.compose.p005ui.unit.Density;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u001am\u0010\u0010\u001a\u00020\r2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0011\u0010\u000f\u001a\r\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0002\b\u000eH\u0007ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0091\u0001\u0010\u0017\u001a\u00020\r2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\r0\f2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0011\u0010\u000f\u001a\r\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0002\b\u000eH\u0007ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u0099\u0001\u0010\u001a\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u00132\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\r0\f2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0011\u0010\u000f\u001a\r\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0002\b\u000eH\u0007ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u009f\u0001\u0010\u001f\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\u00132\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\r0\u001d2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0011\u0010\u000f\u001a\r\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0002\b\u000eH\u0007ø\u0001\u0000¢\u0006\u0004\b\u001f\u0010 \u001a8\u0010#\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010!\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\t\u001a\u00020\"H\u0003ø\u0001\u0000¢\u0006\u0004\b#\u0010$\u001a\"\u0010&\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010%\u001a\u00020\u0007H\u0003ø\u0001\u0000¢\u0006\u0004\b&\u0010'\"\u001d\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00070(8\u0006¢\u0006\f\n\u0004\b\u0010\u0010)\u001a\u0004\b*\u0010+\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006-"}, m150671d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Landroidx/compose/ui/graphics/Shape;", "shape", "Landroidx/compose/ui/graphics/Color;", "color", "contentColor", "Landroidx/compose/ui/unit/Dp;", "tonalElevation", "shadowElevation", "Landroidx/compose/foundation/BorderStroke;", "border", "Lkotlin/Function0;", "", "Landroidx/compose/runtime/Composable;", "content", "a", "(Landroidx/compose/ui/Modifier;Landroidx/compose/ui/graphics/Shape;JJFFLandroidx/compose/foundation/BorderStroke;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "onClick", "", "enabled", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "interactionSource", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZLandroidx/compose/ui/graphics/Shape;JJFFLandroidx/compose/foundation/BorderStroke;Landroidx/compose/foundation/interaction/MutableInteractionSource;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;III)V", "selected", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZLandroidx/compose/ui/graphics/Shape;JJFFLandroidx/compose/foundation/BorderStroke;Landroidx/compose/foundation/interaction/MutableInteractionSource;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;III)V", "checked", "Lkotlin/Function1;", "onCheckedChange", "c", "(ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;ZLandroidx/compose/ui/graphics/Shape;JJFFLandroidx/compose/foundation/BorderStroke;Landroidx/compose/foundation/interaction/MutableInteractionSource;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;III)V", TtmlNode.ATTR_TTS_BACKGROUND_COLOR, "", "h", "(Landroidx/compose/ui/Modifier;Landroidx/compose/ui/graphics/Shape;JLandroidx/compose/foundation/BorderStroke;F)Landroidx/compose/ui/Modifier;", "elevation", "i", "(JFLandroidx/compose/runtime/Composer;I)J", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "g", "()Landroidx/compose/runtime/ProvidableCompositionLocal;", "LocalAbsoluteTonalElevation", "material3_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class SurfaceKt {

    /* JADX INFO: renamed from: a */
    private static final ProvidableCompositionLocal f20675a = CompositionLocalKt.m15172e(null, new Function0<C1840Dp>() { // from class: androidx.compose.material3.SurfaceKt$LocalAbsoluteTonalElevation$1
        /* JADX INFO: renamed from: b */
        public final float m12949b() {
            return C1840Dp.m23553h(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            return C1840Dp.m23551d(m12949b());
        }
    }, 1, null);

    /* JADX INFO: renamed from: a */
    public static final void m12940a(Modifier modifier, Shape shape, long j3, long j4, float f3, float f4, BorderStroke borderStroke, final Function2 function2, Composer composer, int i3, int i4) {
        Modifier modifier2 = (i4 & 1) != 0 ? Modifier.INSTANCE : modifier;
        Shape shapeM18089a = (i4 & 2) != 0 ? RectangleShapeKt.m18089a() : shape;
        long surface = (i4 & 4) != 0 ? MaterialTheme.f18408a.m12007a(composer, 6).getSurface() : j3;
        long jM11247c = (i4 & 8) != 0 ? ColorSchemeKt.m11247c(surface, composer, (i3 >> 6) & 14) : j4;
        float fM23553h = (i4 & 16) != 0 ? C1840Dp.m23553h(0) : f3;
        float fM23553h2 = (i4 & 32) != 0 ? C1840Dp.m23553h(0) : f4;
        BorderStroke borderStroke2 = (i4 & 64) != 0 ? null : borderStroke;
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-513881741, i3, -1, "androidx.compose.material3.Surface (Surface.kt:102)");
        }
        ProvidableCompositionLocal providableCompositionLocal = f20675a;
        final float fM23553h3 = C1840Dp.m23553h(((C1840Dp) composer.mo14900C(providableCompositionLocal)).getValue() + fM23553h);
        final Modifier modifier3 = modifier2;
        final Shape shape2 = shapeM18089a;
        final long j5 = surface;
        final BorderStroke borderStroke3 = borderStroke2;
        final float f5 = fM23553h2;
        CompositionLocalKt.m15170c(new ProvidedValue[]{ContentColorKt.m11360a().m15383d(Color.m17822h(jM11247c)), providableCompositionLocal.m15383d(C1840Dp.m23551d(fM23553h3))}, ComposableLambdaKt.m16516e(-70914509, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SurfaceKt$Surface$1

            /* JADX INFO: renamed from: androidx.compose.material3.SurfaceKt$Surface$1$3 */
            /* JADX INFO: loaded from: classes12.dex */
            @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/PointerInputScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
            @DebugMetadata(m151440c = "androidx.compose.material3.SurfaceKt$Surface$1$3", m151441f = "Surface.kt", m151442l = {}, m151443m = "invokeSuspend")
            static final class C12803 extends SuspendLambda implements Function2<PointerInputScope, Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: l */
                int f20685l;

                C12803(Continuation continuation) {
                    super(2, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new C12803(continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
                public final Object invoke(PointerInputScope pointerInputScope, Continuation continuation) {
                    return ((C12803) create(pointerInputScope, continuation)).invokeSuspend(Unit.f175455a);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.m151432f();
                    if (this.f20685l != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m150695b(obj);
                    return Unit.f175455a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            /* JADX INFO: renamed from: b */
            public final void m12950b(Composer composer2, int i5) {
                if ((i5 & 3) == 2 && composer2.mo14921b()) {
                    composer2.mo14930k();
                    return;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-70914509, i5, -1, "androidx.compose.material3.Surface.<anonymous> (Surface.kt:108)");
                }
                Modifier modifierM19501d = SuspendingPointerInputFilterKt.m19501d(SemanticsModifierKt.m21747c(SurfaceKt.m12947h(modifier3, shape2, SurfaceKt.m12948i(j5, fM23553h3, composer2, 0), borderStroke3, ((Density) composer2.mo14900C(CompositionLocalsKt.m21159e())).mo4383D1(f5)), false, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.SurfaceKt$Surface$1.2
                    /* JADX INFO: renamed from: b */
                    public final void m12951b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        SemanticsPropertiesKt.m21873Z(semanticsPropertyReceiver, true);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m12951b((SemanticsPropertyReceiver) obj);
                        return Unit.f175455a;
                    }
                }), Unit.f175455a, new C12803(null));
                Function2 function3 = function2;
                MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), true);
                int iM14891a = ComposablesKt.m14891a(composer2, 0);
                CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM19501d);
                ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                Function0 function0M19969a = companion.m19969a();
                if (!(composer2.mo14945z() instanceof Applier)) {
                    ComposablesKt.m14893c();
                }
                composer2.mo14928i();
                if (composer2.mo14943x()) {
                    composer2.mo14915R(function0M19969a);
                } else {
                    composer2.mo14924e();
                }
                Composer composerM15873a = Updater.m15873a(composer2);
                Updater.m15877e(composerM15873a, measurePolicyM5080h, companion.m19971c());
                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion.m19973e());
                Function2 function2M19970b = companion.m19970b();
                if (composerM15873a.mo14943x() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                }
                Updater.m15877e(composerM15873a, modifierM16934e, companion.m19972d());
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                function3.invoke(composer2, 0);
                composer2.mo14926g();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                m12950b((Composer) obj, ((Number) obj2).intValue());
                return Unit.f175455a;
            }
        }, composer, 54), composer, ProvidedValue.f24868i | 48);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m12941b(final boolean z2, final Function0 function0, Modifier modifier, boolean z3, Shape shape, long j3, long j4, float f3, float f4, BorderStroke borderStroke, MutableInteractionSource mutableInteractionSource, final Function2 function2, Composer composer, int i3, int i4, int i5) {
        final Modifier modifier2 = (i5 & 4) != 0 ? Modifier.INSTANCE : modifier;
        final boolean z4 = (i5 & 8) != 0 ? true : z3;
        final Shape shapeM18089a = (i5 & 16) != 0 ? RectangleShapeKt.m18089a() : shape;
        final long surface = (i5 & 32) != 0 ? MaterialTheme.f18408a.m12007a(composer, 6).getSurface() : j3;
        long jM11247c = (i5 & 64) != 0 ? ColorSchemeKt.m11247c(surface, composer, (i3 >> 15) & 14) : j4;
        float fM23553h = (i5 & 128) != 0 ? C1840Dp.m23553h(0) : f3;
        final float fM23553h2 = (i5 & 256) != 0 ? C1840Dp.m23553h(0) : f4;
        final BorderStroke borderStroke2 = (i5 & 512) != 0 ? null : borderStroke;
        final MutableInteractionSource mutableInteractionSource2 = (i5 & 1024) != 0 ? null : mutableInteractionSource;
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(540296512, i3, i4, "androidx.compose.material3.Surface (Surface.kt:306)");
        }
        ProvidableCompositionLocal providableCompositionLocal = f20675a;
        final float fM23553h3 = C1840Dp.m23553h(((C1840Dp) composer.mo14900C(providableCompositionLocal)).getValue() + fM23553h);
        CompositionLocalKt.m15170c(new ProvidedValue[]{ContentColorKt.m11360a().m15383d(Color.m17822h(jM11247c)), providableCompositionLocal.m15383d(C1840Dp.m23551d(fM23553h3))}, ComposableLambdaKt.m16516e(-1164547968, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SurfaceKt$Surface$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            /* JADX INFO: renamed from: b */
            public final void m12954b(Composer composer2, int i6) {
                if ((i6 & 3) == 2 && composer2.mo14921b()) {
                    composer2.mo14930k();
                    return;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1164547968, i6, -1, "androidx.compose.material3.Surface.<anonymous> (Surface.kt:312)");
                }
                Modifier modifierM6836b = SelectableKt.m6836b(SurfaceKt.m12947h(InteractiveComponentSizeKt.m11928b(modifier2), shapeM18089a, SurfaceKt.m12948i(surface, fM23553h3, composer2, 0), borderStroke2, ((Density) composer2.mo14900C(CompositionLocalsKt.m21159e())).mo4383D1(fM23553h2)), z2, mutableInteractionSource2, RippleKt.m12530d(false, 0.0f, 0L, composer2, 0, 7), z4, null, function0, 16, null);
                Function2 function3 = function2;
                MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), true);
                int iM14891a = ComposablesKt.m14891a(composer2, 0);
                CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM6836b);
                ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                Function0 function0M19969a = companion.m19969a();
                if (!(composer2.mo14945z() instanceof Applier)) {
                    ComposablesKt.m14893c();
                }
                composer2.mo14928i();
                if (composer2.mo14943x()) {
                    composer2.mo14915R(function0M19969a);
                } else {
                    composer2.mo14924e();
                }
                Composer composerM15873a = Updater.m15873a(composer2);
                Updater.m15877e(composerM15873a, measurePolicyM5080h, companion.m19971c());
                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion.m19973e());
                Function2 function2M19970b = companion.m19970b();
                if (composerM15873a.mo14943x() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                }
                Updater.m15877e(composerM15873a, modifierM16934e, companion.m19972d());
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                function3.invoke(composer2, 0);
                composer2.mo14926g();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                m12954b((Composer) obj, ((Number) obj2).intValue());
                return Unit.f175455a;
            }
        }, composer, 54), composer, ProvidedValue.f24868i | 48);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m12942c(final boolean z2, final Function1 function1, Modifier modifier, boolean z3, Shape shape, long j3, long j4, float f3, float f4, BorderStroke borderStroke, MutableInteractionSource mutableInteractionSource, final Function2 function2, Composer composer, int i3, int i4, int i5) {
        final Modifier modifier2 = (i5 & 4) != 0 ? Modifier.INSTANCE : modifier;
        final boolean z4 = (i5 & 8) != 0 ? true : z3;
        final Shape shapeM18089a = (i5 & 16) != 0 ? RectangleShapeKt.m18089a() : shape;
        final long surface = (i5 & 32) != 0 ? MaterialTheme.f18408a.m12007a(composer, 6).getSurface() : j3;
        long jM11247c = (i5 & 64) != 0 ? ColorSchemeKt.m11247c(surface, composer, (i3 >> 15) & 14) : j4;
        float fM23553h = (i5 & 128) != 0 ? C1840Dp.m23553h(0) : f3;
        final float fM23553h2 = (i5 & 256) != 0 ? C1840Dp.m23553h(0) : f4;
        final BorderStroke borderStroke2 = (i5 & 512) != 0 ? null : borderStroke;
        final MutableInteractionSource mutableInteractionSource2 = (i5 & 1024) != 0 ? null : mutableInteractionSource;
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-1877401889, i3, i4, "androidx.compose.material3.Surface (Surface.kt:410)");
        }
        ProvidableCompositionLocal providableCompositionLocal = f20675a;
        final float fM23553h3 = C1840Dp.m23553h(((C1840Dp) composer.mo14900C(providableCompositionLocal)).getValue() + fM23553h);
        CompositionLocalKt.m15170c(new ProvidedValue[]{ContentColorKt.m11360a().m15383d(Color.m17822h(jM11247c)), providableCompositionLocal.m15383d(C1840Dp.m23551d(fM23553h3))}, ComposableLambdaKt.m16516e(712720927, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SurfaceKt$Surface$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            /* JADX INFO: renamed from: b */
            public final void m12955b(Composer composer2, int i6) {
                if ((i6 & 3) == 2 && composer2.mo14921b()) {
                    composer2.mo14930k();
                    return;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(712720927, i6, -1, "androidx.compose.material3.Surface.<anonymous> (Surface.kt:416)");
                }
                Modifier modifierM6844b = ToggleableKt.m6844b(SurfaceKt.m12947h(InteractiveComponentSizeKt.m11928b(modifier2), shapeM18089a, SurfaceKt.m12948i(surface, fM23553h3, composer2, 0), borderStroke2, ((Density) composer2.mo14900C(CompositionLocalsKt.m21159e())).mo4383D1(fM23553h2)), z2, mutableInteractionSource2, RippleKt.m12530d(false, 0.0f, 0L, composer2, 0, 7), z4, null, function1, 16, null);
                Function2 function3 = function2;
                MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), true);
                int iM14891a = ComposablesKt.m14891a(composer2, 0);
                CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM6844b);
                ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                Function0 function0M19969a = companion.m19969a();
                if (!(composer2.mo14945z() instanceof Applier)) {
                    ComposablesKt.m14893c();
                }
                composer2.mo14928i();
                if (composer2.mo14943x()) {
                    composer2.mo14915R(function0M19969a);
                } else {
                    composer2.mo14924e();
                }
                Composer composerM15873a = Updater.m15873a(composer2);
                Updater.m15877e(composerM15873a, measurePolicyM5080h, companion.m19971c());
                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion.m19973e());
                Function2 function2M19970b = companion.m19970b();
                if (composerM15873a.mo14943x() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                }
                Updater.m15877e(composerM15873a, modifierM16934e, companion.m19972d());
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                function3.invoke(composer2, 0);
                composer2.mo14926g();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                m12955b((Composer) obj, ((Number) obj2).intValue());
                return Unit.f175455a;
            }
        }, composer, 54), composer, ProvidedValue.f24868i | 48);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
    }

    /* JADX INFO: renamed from: d */
    public static final void m12943d(final Function0 function0, Modifier modifier, boolean z2, Shape shape, long j3, long j4, float f3, float f4, BorderStroke borderStroke, MutableInteractionSource mutableInteractionSource, final Function2 function2, Composer composer, int i3, int i4, int i5) {
        final Modifier modifier2 = (i5 & 2) != 0 ? Modifier.INSTANCE : modifier;
        final boolean z3 = (i5 & 4) != 0 ? true : z2;
        final Shape shapeM18089a = (i5 & 8) != 0 ? RectangleShapeKt.m18089a() : shape;
        final long surface = (i5 & 16) != 0 ? MaterialTheme.f18408a.m12007a(composer, 6).getSurface() : j3;
        long jM11247c = (i5 & 32) != 0 ? ColorSchemeKt.m11247c(surface, composer, (i3 >> 12) & 14) : j4;
        float fM23553h = (i5 & 64) != 0 ? C1840Dp.m23553h(0) : f3;
        final float fM23553h2 = (i5 & 128) != 0 ? C1840Dp.m23553h(0) : f4;
        final BorderStroke borderStroke2 = (i5 & 256) != 0 ? null : borderStroke;
        final MutableInteractionSource mutableInteractionSource2 = (i5 & 512) == 0 ? mutableInteractionSource : null;
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-789752804, i3, i4, "androidx.compose.material3.Surface (Surface.kt:203)");
        }
        ProvidableCompositionLocal providableCompositionLocal = f20675a;
        final float fM23553h3 = C1840Dp.m23553h(((C1840Dp) composer.mo14900C(providableCompositionLocal)).getValue() + fM23553h);
        CompositionLocalKt.m15170c(new ProvidedValue[]{ContentColorKt.m11360a().m15383d(Color.m17822h(jM11247c)), providableCompositionLocal.m15383d(C1840Dp.m23551d(fM23553h3))}, ComposableLambdaKt.m16516e(1279702876, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SurfaceKt$Surface$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            /* JADX INFO: renamed from: b */
            public final void m12953b(Composer composer2, int i6) {
                if ((i6 & 3) == 2 && composer2.mo14921b()) {
                    composer2.mo14930k();
                    return;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1279702876, i6, -1, "androidx.compose.material3.Surface.<anonymous> (Surface.kt:209)");
                }
                Modifier modifierM3945a = ClickableKt.m3945a(SurfaceKt.m12947h(InteractiveComponentSizeKt.m11928b(modifier2), shapeM18089a, SurfaceKt.m12948i(surface, fM23553h3, composer2, 0), borderStroke2, ((Density) composer2.mo14900C(CompositionLocalsKt.m21159e())).mo4383D1(fM23553h2)), mutableInteractionSource2, RippleKt.m12530d(false, 0.0f, 0L, composer2, 0, 7), (24 & 4) != 0 ? true : z3, (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : null, function0);
                Function2 function3 = function2;
                MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), true);
                int iM14891a = ComposablesKt.m14891a(composer2, 0);
                CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM3945a);
                ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                Function0 function0M19969a = companion.m19969a();
                if (!(composer2.mo14945z() instanceof Applier)) {
                    ComposablesKt.m14893c();
                }
                composer2.mo14928i();
                if (composer2.mo14943x()) {
                    composer2.mo14915R(function0M19969a);
                } else {
                    composer2.mo14924e();
                }
                Composer composerM15873a = Updater.m15873a(composer2);
                Updater.m15877e(composerM15873a, measurePolicyM5080h, companion.m19971c());
                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion.m19973e());
                Function2 function2M19970b = companion.m19970b();
                if (composerM15873a.mo14943x() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                }
                Updater.m15877e(composerM15873a, modifierM16934e, companion.m19972d());
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                function3.invoke(composer2, 0);
                composer2.mo14926g();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                m12953b((Composer) obj, ((Number) obj2).intValue());
                return Unit.f175455a;
            }
        }, composer, 54), composer, ProvidedValue.f24868i | 48);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
    }

    /* JADX INFO: renamed from: g */
    public static final ProvidableCompositionLocal m12946g() {
        return f20675a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public static final Modifier m12947h(Modifier modifier, Shape shape, long j3, BorderStroke borderStroke, float f3) {
        Shape shape2;
        Modifier modifierM3907e;
        Modifier modifierMo2732j0 = modifier.mo2732j0(f3 > 0.0f ? GraphicsLayerModifierKt.m17911c(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, f3, 0.0f, 0.0f, 0.0f, 0.0f, 0L, shape, false, null, 0L, 0L, 0, 124895, null) : Modifier.INSTANCE);
        if (borderStroke != null) {
            shape2 = shape;
            modifierM3907e = BorderKt.m3907e(Modifier.INSTANCE, borderStroke, shape2);
        } else {
            shape2 = shape;
            modifierM3907e = Modifier.INSTANCE;
        }
        return ClipKt.m17131a(BackgroundKt.m3851a(modifierMo2732j0.mo2732j0(modifierM3907e), j3, shape2), shape2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static final long m12948i(long j3, float f3, Composer composer, int i3) {
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-2079918090, i3, -1, "androidx.compose.material3.surfaceColorAtElevation (Surface.kt:465)");
        }
        long jM11245a = ColorSchemeKt.m11245a(MaterialTheme.f18408a.m12007a(composer, 6), j3, f3, composer, (i3 << 3) & 1008);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return jM11245a;
    }
}
