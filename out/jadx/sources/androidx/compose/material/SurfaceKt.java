package androidx.compose.material;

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
import androidx.compose.p005ui.draw.ShadowKt;
import androidx.compose.p005ui.graphics.Color;
import androidx.compose.p005ui.graphics.RectangleShapeKt;
import androidx.compose.p005ui.graphics.Shape;
import androidx.compose.p005ui.input.pointer.PointerInputScope;
import androidx.compose.p005ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.p005ui.layout.MeasurePolicy;
import androidx.compose.p005ui.node.ComposeUiNode;
import androidx.compose.p005ui.semantics.SemanticsModifierKt;
import androidx.compose.p005ui.semantics.SemanticsPropertiesKt;
import androidx.compose.p005ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.p005ui.unit.C1840Dp;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.google.android.gms.drive.DriveFile;
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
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
import okhttp3.internal.http2.Http2;
import okio.Segment;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\u001ac\u0010\u000f\u001a\u00020\f2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\u0011\u0010\u000e\u001a\r\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0002\b\rH\u0007ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0087\u0001\u0010\u0016\u001a\u00020\f2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0011\u0010\u000e\u001a\r\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0002\b\rH\u0007ø\u0001\u0000¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u008f\u0001\u0010\u0019\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u00122\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0011\u0010\u000e\u001a\r\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0002\b\rH\u0007ø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u0095\u0001\u0010\u001e\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\u00122\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\f0\u001c2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0011\u0010\u000e\u001a\r\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0002\b\rH\u0007ø\u0001\u0000¢\u0006\u0004\b\u001e\u0010\u001f\u001a8\u0010!\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010 \u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\tH\u0002ø\u0001\u0000¢\u0006\u0004\b!\u0010\"\u001a,\u0010&\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010$\u001a\u0004\u0018\u00010#2\u0006\u0010%\u001a\u00020\tH\u0003ø\u0001\u0000¢\u0006\u0004\b&\u0010'\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006("}, m150671d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Landroidx/compose/ui/graphics/Shape;", "shape", "Landroidx/compose/ui/graphics/Color;", "color", "contentColor", "Landroidx/compose/foundation/BorderStroke;", "border", "Landroidx/compose/ui/unit/Dp;", "elevation", "Lkotlin/Function0;", "", "Landroidx/compose/runtime/Composable;", "content", "a", "(Landroidx/compose/ui/Modifier;Landroidx/compose/ui/graphics/Shape;JJLandroidx/compose/foundation/BorderStroke;FLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "onClick", "", "enabled", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "interactionSource", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZLandroidx/compose/ui/graphics/Shape;JJLandroidx/compose/foundation/BorderStroke;FLandroidx/compose/foundation/interaction/MutableInteractionSource;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "selected", "c", "(ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZLandroidx/compose/ui/graphics/Shape;JJLandroidx/compose/foundation/BorderStroke;FLandroidx/compose/foundation/interaction/MutableInteractionSource;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;III)V", "checked", "Lkotlin/Function1;", "onCheckedChange", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;ZLandroidx/compose/ui/graphics/Shape;JJLandroidx/compose/foundation/BorderStroke;FLandroidx/compose/foundation/interaction/MutableInteractionSource;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;III)V", TtmlNode.ATTR_TTS_BACKGROUND_COLOR, "g", "(Landroidx/compose/ui/Modifier;Landroidx/compose/ui/graphics/Shape;JLandroidx/compose/foundation/BorderStroke;F)Landroidx/compose/ui/Modifier;", "Landroidx/compose/material/ElevationOverlay;", "elevationOverlay", "absoluteElevation", "h", "(JLandroidx/compose/material/ElevationOverlay;FLandroidx/compose/runtime/Composer;I)J", "material_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class SurfaceKt {
    /* JADX WARN: Code duplicated, block: B:100:0x0139  */
    /* JADX WARN: Code duplicated, block: B:103:0x013f  */
    /* JADX WARN: Code duplicated, block: B:104:0x014b  */
    /* JADX WARN: Code duplicated, block: B:106:0x014f  */
    /* JADX WARN: Code duplicated, block: B:108:0x0153  */
    /* JADX WARN: Code duplicated, block: B:110:0x015d  */
    /* JADX WARN: Code duplicated, block: B:113:0x0169  */
    /* JADX WARN: Code duplicated, block: B:116:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:120:0x01de  */
    /* JADX WARN: Code duplicated, block: B:122:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0050  */
    /* JADX WARN: Code duplicated, block: B:31:0x005f  */
    /* JADX WARN: Code duplicated, block: B:33:0x0064  */
    /* JADX WARN: Code duplicated, block: B:36:0x006a  */
    /* JADX WARN: Code duplicated, block: B:41:0x0079  */
    /* JADX WARN: Code duplicated, block: B:43:0x007e  */
    /* JADX WARN: Code duplicated, block: B:46:0x0084  */
    /* JADX WARN: Code duplicated, block: B:48:0x0089  */
    /* JADX WARN: Code duplicated, block: B:50:0x008d  */
    /* JADX WARN: Code duplicated, block: B:52:0x0095  */
    /* JADX WARN: Code duplicated, block: B:53:0x0098  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:60:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:67:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:68:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:70:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:72:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:73:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:77:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:81:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:83:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:93:0x011a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:94:0x011c  */
    /* JADX WARN: Code duplicated, block: B:96:0x0121  */
    /* JADX WARN: Code duplicated, block: B:99:0x012b  */
    /* JADX INFO: renamed from: a */
    public static final void m10177a(Modifier modifier, Shape shape, long j3, long j4, BorderStroke borderStroke, float f3, final Function2 function2, Composer composer, final int i3, final int i4) {
        Modifier modifier2;
        int i5;
        Shape shapeM18089a;
        long j5;
        int i6;
        BorderStroke borderStroke2;
        int i7;
        int i8;
        int i9;
        int i10;
        long jM9420n;
        long jM9434b;
        float fM23553h;
        long j6;
        float f4;
        final long j7;
        final Shape shape2;
        final long j8;
        final Modifier modifier3;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        int i11;
        int i12;
        Composer composerMo14944y = composer.mo14944y(1412203386);
        int i13 = i4 & 1;
        if (i13 != 0) {
            i5 = i3 | 6;
            modifier2 = modifier;
        } else if ((i3 & 6) == 0) {
            modifier2 = modifier;
            i5 = (composerMo14944y.mo14935p(modifier2) ? 4 : 2) | i3;
        } else {
            modifier2 = modifier;
            i5 = i3;
        }
        int i14 = i4 & 2;
        if (i14 == 0) {
            if ((i3 & 48) == 0) {
                shapeM18089a = shape;
                i5 |= composerMo14944y.mo14935p(shapeM18089a) ? 32 : 16;
            }
            if ((i3 & 384) == 0) {
                j5 = j3;
                if ((i4 & 4) == 0 || !composerMo14944y.mo14941v(j5)) {
                    i12 = 128;
                } else {
                    i12 = 256;
                }
                i5 |= i12;
            } else {
                j5 = j3;
            }
            if ((i3 & 3072) != 0) {
                if ((i4 & 8) == 0 || !composerMo14944y.mo14941v(j4)) {
                    i11 = 1024;
                } else {
                    i11 = C13781a.f101803n;
                }
                i5 |= i11;
            }
            i6 = i4 & 16;
            if (i6 != 0) {
                if ((i3 & 24576) == 0) {
                    borderStroke2 = borderStroke;
                    if (composerMo14944y.mo14935p(borderStroke2)) {
                        i7 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i7 = Segment.SIZE;
                    }
                    i5 |= i7;
                }
                i8 = i4 & 32;
                if (i8 != 0) {
                    i5 |= 196608;
                } else if ((i3 & 196608) == 0) {
                    if (composerMo14944y.mo14939t(f3)) {
                        i9 = 131072;
                    } else {
                        i9 = 65536;
                    }
                    i5 |= i9;
                }
                if ((i4 & 64) != 0) {
                    i5 |= 1572864;
                } else if ((i3 & 1572864) == 0) {
                    if (composerMo14944y.mo14911N(function2)) {
                        i10 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i10 = 524288;
                    }
                    i5 |= i10;
                }
                if ((i5 & 599187) == 599186 || !composerMo14944y.mo14921b()) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0 || composerMo14944y.mo14931l()) {
                        if (i13 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i14 != 0) {
                            shapeM18089a = RectangleShapeKt.m18089a();
                        }
                        if ((i4 & 4) != 0) {
                            jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                            i5 &= -897;
                        } else {
                            jM9420n = j5;
                        }
                        if ((i4 & 8) != 0) {
                            jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 6) & 14);
                            i5 &= -7169;
                        } else {
                            jM9434b = j4;
                        }
                        if (i6 != 0) {
                            borderStroke2 = null;
                        }
                        if (i8 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        } else {
                            fM23553h = f3;
                        }
                        j6 = jM9434b;
                    } else {
                        composerMo14944y.mo14930k();
                        if ((i4 & 4) != 0) {
                            i5 &= -897;
                        }
                        if ((i4 & 8) != 0) {
                            i5 &= -7169;
                        }
                        j6 = j4;
                        fM23553h = f3;
                        jM9420n = j5;
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1412203386, i5, -1, "androidx.compose.material.Surface (Surface.kt:108)");
                    }
                    final float fM23553h2 = C1840Dp.m23553h(((C1840Dp) composerMo14944y.mo14900C(ElevationOverlayKt.m9637c())).getValue() + fM23553h);
                    final Modifier modifier4 = modifier2;
                    final Shape shape3 = shapeM18089a;
                    final long j9 = jM9420n;
                    final BorderStroke borderStroke3 = borderStroke2;
                    final float f5 = fM23553h;
                    CompositionLocalKt.m15170c(new ProvidedValue[]{ContentColorKt.m9483a().m15383d(Color.m17822h(j6)), ElevationOverlayKt.m9637c().m15383d(C1840Dp.m23551d(fM23553h2))}, ComposableLambdaKt.m16516e(-1822160838, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.SurfaceKt$Surface$1

                        /* JADX INFO: renamed from: androidx.compose.material.SurfaceKt$Surface$1$2 */
                        /* JADX INFO: loaded from: classes11.dex */
                        @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/PointerInputScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                        @DebugMetadata(m151440c = "androidx.compose.material.SurfaceKt$Surface$1$2", m151441f = "Surface.kt", m151442l = {}, m151443m = "invokeSuspend")
                        static final class C11072 extends SuspendLambda implements Function2<PointerInputScope, Continuation<? super Unit>, Object> {

                            /* JADX INFO: renamed from: l */
                            int f14489l;

                            C11072(Continuation continuation) {
                                super(2, continuation);
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Continuation create(Object obj, Continuation continuation) {
                                return new C11072(continuation);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
                            public final Object invoke(PointerInputScope pointerInputScope, Continuation continuation) {
                                return ((C11072) create(pointerInputScope, continuation)).invokeSuspend(Unit.f175455a);
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object obj) {
                                IntrinsicsKt.m151432f();
                                if (this.f14489l != 0) {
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
                        public final void m10185b(Composer composer2, int i15) {
                            if ((i15 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1822160838, i15, -1, "androidx.compose.material.Surface.<anonymous> (Surface.kt:114)");
                            }
                            Modifier modifierM19501d = SuspendingPointerInputFilterKt.m19501d(SemanticsModifierKt.m21747c(SurfaceKt.m10183g(modifier4, shape3, SurfaceKt.m10184h(j9, (ElevationOverlay) composer2.mo14900C(ElevationOverlayKt.m9638d()), fM23553h2, composer2, 0), borderStroke3, f5), false, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.SurfaceKt$Surface$1.1
                                /* JADX INFO: renamed from: b */
                                public final void m10186b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                    SemanticsPropertiesKt.m21873Z(semanticsPropertyReceiver, true);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m10186b((SemanticsPropertyReceiver) obj);
                                    return Unit.f175455a;
                                }
                            }), Unit.f175455a, new C11072(null));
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
                            m10185b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, ProvidedValue.f24868i | 48);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    f4 = fM23553h;
                    j7 = jM9420n;
                    shape2 = shapeM18089a;
                    j8 = j6;
                    modifier3 = modifier2;
                } else {
                    composerMo14944y.mo14930k();
                    f4 = f3;
                    j7 = j5;
                    modifier3 = modifier2;
                    shape2 = shapeM18089a;
                    j8 = j4;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final BorderStroke borderStroke4 = borderStroke2;
                    final float f6 = f4;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.SurfaceKt$Surface$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m10188b(Composer composer2, int i15) {
                            SurfaceKt.m10177a(modifier3, shape2, j7, j8, borderStroke4, f6, function2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m10188b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 24576;
            borderStroke2 = borderStroke;
            i8 = i4 & 32;
            if (i8 != 0) {
                i5 |= 196608;
            } else if ((i3 & 196608) == 0) {
                if (composerMo14944y.mo14939t(f3)) {
                    i9 = 131072;
                } else {
                    i9 = 65536;
                }
                i5 |= i9;
            }
            if ((i4 & 64) != 0) {
                i5 |= 1572864;
            } else if ((i3 & 1572864) == 0) {
                if (composerMo14944y.mo14911N(function2)) {
                    i10 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                } else {
                    i10 = 524288;
                }
                i5 |= i10;
            }
            if ((i5 & 599187) == 599186) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i13 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i14 != 0) {
                        shapeM18089a = RectangleShapeKt.m18089a();
                    }
                    if ((i4 & 4) != 0) {
                        jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                        i5 &= -897;
                    } else {
                        jM9420n = j5;
                    }
                    if ((i4 & 8) != 0) {
                        jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 6) & 14);
                        i5 &= -7169;
                    } else {
                        jM9434b = j4;
                    }
                    if (i6 != 0) {
                        borderStroke2 = null;
                    }
                    if (i8 != 0) {
                        fM23553h = C1840Dp.m23553h(0);
                    } else {
                        fM23553h = f3;
                    }
                    j6 = jM9434b;
                } else {
                    if (i13 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i14 != 0) {
                        shapeM18089a = RectangleShapeKt.m18089a();
                    }
                    if ((i4 & 4) != 0) {
                        jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                        i5 &= -897;
                    } else {
                        jM9420n = j5;
                    }
                    if ((i4 & 8) != 0) {
                        jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 6) & 14);
                        i5 &= -7169;
                    } else {
                        jM9434b = j4;
                    }
                    if (i6 != 0) {
                        borderStroke2 = null;
                    }
                    if (i8 != 0) {
                        fM23553h = C1840Dp.m23553h(0);
                    } else {
                        fM23553h = f3;
                    }
                    j6 = jM9434b;
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1412203386, i5, -1, "androidx.compose.material.Surface (Surface.kt:108)");
                }
                final float fM23553h3 = C1840Dp.m23553h(((C1840Dp) composerMo14944y.mo14900C(ElevationOverlayKt.m9637c())).getValue() + fM23553h);
                final Modifier modifier5 = modifier2;
                final Shape shape4 = shapeM18089a;
                final long j10 = jM9420n;
                final BorderStroke borderStroke5 = borderStroke2;
                final float f7 = fM23553h;
                CompositionLocalKt.m15170c(new ProvidedValue[]{ContentColorKt.m9483a().m15383d(Color.m17822h(j6)), ElevationOverlayKt.m9637c().m15383d(C1840Dp.m23551d(fM23553h3))}, ComposableLambdaKt.m16516e(-1822160838, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.SurfaceKt$Surface$1

                    /* JADX INFO: renamed from: androidx.compose.material.SurfaceKt$Surface$1$2 */
                    /* JADX INFO: loaded from: classes11.dex */
                    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/PointerInputScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                    @DebugMetadata(m151440c = "androidx.compose.material.SurfaceKt$Surface$1$2", m151441f = "Surface.kt", m151442l = {}, m151443m = "invokeSuspend")
                    static final class C11072 extends SuspendLambda implements Function2<PointerInputScope, Continuation<? super Unit>, Object> {

                        /* JADX INFO: renamed from: l */
                        int f14489l;

                        C11072(Continuation continuation) {
                            super(2, continuation);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Continuation create(Object obj, Continuation continuation) {
                            return new C11072(continuation);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
                        public final Object invoke(PointerInputScope pointerInputScope, Continuation continuation) {
                            return ((C11072) create(pointerInputScope, continuation)).invokeSuspend(Unit.f175455a);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object obj) {
                            IntrinsicsKt.m151432f();
                            if (this.f14489l != 0) {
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
                    public final void m10185b(Composer composer2, int i15) {
                        if ((i15 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1822160838, i15, -1, "androidx.compose.material.Surface.<anonymous> (Surface.kt:114)");
                        }
                        Modifier modifierM19501d = SuspendingPointerInputFilterKt.m19501d(SemanticsModifierKt.m21747c(SurfaceKt.m10183g(modifier5, shape4, SurfaceKt.m10184h(j10, (ElevationOverlay) composer2.mo14900C(ElevationOverlayKt.m9638d()), fM23553h3, composer2, 0), borderStroke5, f7), false, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.SurfaceKt$Surface$1.1
                            /* JADX INFO: renamed from: b */
                            public final void m10186b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                SemanticsPropertiesKt.m21873Z(semanticsPropertyReceiver, true);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m10186b((SemanticsPropertyReceiver) obj);
                                return Unit.f175455a;
                            }
                        }), Unit.f175455a, new C11072(null));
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
                        m10185b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, ProvidedValue.f24868i | 48);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                f4 = fM23553h;
                j7 = jM9420n;
                shape2 = shapeM18089a;
                j8 = j6;
                modifier3 = modifier2;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i13 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i14 != 0) {
                        shapeM18089a = RectangleShapeKt.m18089a();
                    }
                    if ((i4 & 4) != 0) {
                        jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                        i5 &= -897;
                    } else {
                        jM9420n = j5;
                    }
                    if ((i4 & 8) != 0) {
                        jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 6) & 14);
                        i5 &= -7169;
                    } else {
                        jM9434b = j4;
                    }
                    if (i6 != 0) {
                        borderStroke2 = null;
                    }
                    if (i8 != 0) {
                        fM23553h = C1840Dp.m23553h(0);
                    } else {
                        fM23553h = f3;
                    }
                    j6 = jM9434b;
                } else {
                    if (i13 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i14 != 0) {
                        shapeM18089a = RectangleShapeKt.m18089a();
                    }
                    if ((i4 & 4) != 0) {
                        jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                        i5 &= -897;
                    } else {
                        jM9420n = j5;
                    }
                    if ((i4 & 8) != 0) {
                        jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 6) & 14);
                        i5 &= -7169;
                    } else {
                        jM9434b = j4;
                    }
                    if (i6 != 0) {
                        borderStroke2 = null;
                    }
                    if (i8 != 0) {
                        fM23553h = C1840Dp.m23553h(0);
                    } else {
                        fM23553h = f3;
                    }
                    j6 = jM9434b;
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1412203386, i5, -1, "androidx.compose.material.Surface (Surface.kt:108)");
                }
                final float fM23553h4 = C1840Dp.m23553h(((C1840Dp) composerMo14944y.mo14900C(ElevationOverlayKt.m9637c())).getValue() + fM23553h);
                final Modifier modifier6 = modifier2;
                final Shape shape5 = shapeM18089a;
                final long j11 = jM9420n;
                final BorderStroke borderStroke6 = borderStroke2;
                final float f8 = fM23553h;
                CompositionLocalKt.m15170c(new ProvidedValue[]{ContentColorKt.m9483a().m15383d(Color.m17822h(j6)), ElevationOverlayKt.m9637c().m15383d(C1840Dp.m23551d(fM23553h4))}, ComposableLambdaKt.m16516e(-1822160838, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.SurfaceKt$Surface$1

                    /* JADX INFO: renamed from: androidx.compose.material.SurfaceKt$Surface$1$2 */
                    /* JADX INFO: loaded from: classes11.dex */
                    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/PointerInputScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                    @DebugMetadata(m151440c = "androidx.compose.material.SurfaceKt$Surface$1$2", m151441f = "Surface.kt", m151442l = {}, m151443m = "invokeSuspend")
                    static final class C11072 extends SuspendLambda implements Function2<PointerInputScope, Continuation<? super Unit>, Object> {

                        /* JADX INFO: renamed from: l */
                        int f14489l;

                        C11072(Continuation continuation) {
                            super(2, continuation);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Continuation create(Object obj, Continuation continuation) {
                            return new C11072(continuation);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
                        public final Object invoke(PointerInputScope pointerInputScope, Continuation continuation) {
                            return ((C11072) create(pointerInputScope, continuation)).invokeSuspend(Unit.f175455a);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object obj) {
                            IntrinsicsKt.m151432f();
                            if (this.f14489l != 0) {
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
                    public final void m10185b(Composer composer2, int i15) {
                        if ((i15 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1822160838, i15, -1, "androidx.compose.material.Surface.<anonymous> (Surface.kt:114)");
                        }
                        Modifier modifierM19501d = SuspendingPointerInputFilterKt.m19501d(SemanticsModifierKt.m21747c(SurfaceKt.m10183g(modifier6, shape5, SurfaceKt.m10184h(j11, (ElevationOverlay) composer2.mo14900C(ElevationOverlayKt.m9638d()), fM23553h4, composer2, 0), borderStroke6, f8), false, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.SurfaceKt$Surface$1.1
                            /* JADX INFO: renamed from: b */
                            public final void m10186b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                SemanticsPropertiesKt.m21873Z(semanticsPropertyReceiver, true);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m10186b((SemanticsPropertyReceiver) obj);
                                return Unit.f175455a;
                            }
                        }), Unit.f175455a, new C11072(null));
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
                        m10185b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, ProvidedValue.f24868i | 48);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                f4 = fM23553h;
                j7 = jM9420n;
                shape2 = shapeM18089a;
                j8 = j6;
                modifier3 = modifier2;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final BorderStroke borderStroke7 = borderStroke2;
                final float f9 = f4;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.SurfaceKt$Surface$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m10188b(Composer composer2, int i15) {
                        SurfaceKt.m10177a(modifier3, shape2, j7, j8, borderStroke7, f9, function2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m10188b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 48;
        shapeM18089a = shape;
        if ((i3 & 384) == 0) {
            j5 = j3;
            if ((i4 & 4) == 0) {
                i12 = 128;
            } else {
                i12 = 128;
            }
            i5 |= i12;
        } else {
            j5 = j3;
        }
        if ((i3 & 3072) != 0) {
            if ((i4 & 8) == 0) {
                i11 = 1024;
            } else {
                i11 = 1024;
            }
            i5 |= i11;
        }
        i6 = i4 & 16;
        if (i6 != 0) {
            if ((i3 & 24576) == 0) {
                borderStroke2 = borderStroke;
                if (composerMo14944y.mo14935p(borderStroke2)) {
                    i7 = Http2.INITIAL_MAX_FRAME_SIZE;
                } else {
                    i7 = Segment.SIZE;
                }
                i5 |= i7;
            }
            i8 = i4 & 32;
            if (i8 != 0) {
                i5 |= 196608;
            } else if ((i3 & 196608) == 0) {
                if (composerMo14944y.mo14939t(f3)) {
                    i9 = 131072;
                } else {
                    i9 = 65536;
                }
                i5 |= i9;
            }
            if ((i4 & 64) != 0) {
                i5 |= 1572864;
            } else if ((i3 & 1572864) == 0) {
                if (composerMo14944y.mo14911N(function2)) {
                    i10 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                } else {
                    i10 = 524288;
                }
                i5 |= i10;
            }
            if ((i5 & 599187) == 599186) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i13 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i14 != 0) {
                        shapeM18089a = RectangleShapeKt.m18089a();
                    }
                    if ((i4 & 4) != 0) {
                        jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                        i5 &= -897;
                    } else {
                        jM9420n = j5;
                    }
                    if ((i4 & 8) != 0) {
                        jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 6) & 14);
                        i5 &= -7169;
                    } else {
                        jM9434b = j4;
                    }
                    if (i6 != 0) {
                        borderStroke2 = null;
                    }
                    if (i8 != 0) {
                        fM23553h = C1840Dp.m23553h(0);
                    } else {
                        fM23553h = f3;
                    }
                    j6 = jM9434b;
                } else {
                    if (i13 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i14 != 0) {
                        shapeM18089a = RectangleShapeKt.m18089a();
                    }
                    if ((i4 & 4) != 0) {
                        jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                        i5 &= -897;
                    } else {
                        jM9420n = j5;
                    }
                    if ((i4 & 8) != 0) {
                        jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 6) & 14);
                        i5 &= -7169;
                    } else {
                        jM9434b = j4;
                    }
                    if (i6 != 0) {
                        borderStroke2 = null;
                    }
                    if (i8 != 0) {
                        fM23553h = C1840Dp.m23553h(0);
                    } else {
                        fM23553h = f3;
                    }
                    j6 = jM9434b;
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1412203386, i5, -1, "androidx.compose.material.Surface (Surface.kt:108)");
                }
                final float fM23553h5 = C1840Dp.m23553h(((C1840Dp) composerMo14944y.mo14900C(ElevationOverlayKt.m9637c())).getValue() + fM23553h);
                final Modifier modifier7 = modifier2;
                final Shape shape6 = shapeM18089a;
                final long j12 = jM9420n;
                final BorderStroke borderStroke8 = borderStroke2;
                final float f10 = fM23553h;
                CompositionLocalKt.m15170c(new ProvidedValue[]{ContentColorKt.m9483a().m15383d(Color.m17822h(j6)), ElevationOverlayKt.m9637c().m15383d(C1840Dp.m23551d(fM23553h5))}, ComposableLambdaKt.m16516e(-1822160838, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.SurfaceKt$Surface$1

                    /* JADX INFO: renamed from: androidx.compose.material.SurfaceKt$Surface$1$2 */
                    /* JADX INFO: loaded from: classes11.dex */
                    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/PointerInputScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                    @DebugMetadata(m151440c = "androidx.compose.material.SurfaceKt$Surface$1$2", m151441f = "Surface.kt", m151442l = {}, m151443m = "invokeSuspend")
                    static final class C11072 extends SuspendLambda implements Function2<PointerInputScope, Continuation<? super Unit>, Object> {

                        /* JADX INFO: renamed from: l */
                        int f14489l;

                        C11072(Continuation continuation) {
                            super(2, continuation);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Continuation create(Object obj, Continuation continuation) {
                            return new C11072(continuation);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
                        public final Object invoke(PointerInputScope pointerInputScope, Continuation continuation) {
                            return ((C11072) create(pointerInputScope, continuation)).invokeSuspend(Unit.f175455a);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object obj) {
                            IntrinsicsKt.m151432f();
                            if (this.f14489l != 0) {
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
                    public final void m10185b(Composer composer2, int i15) {
                        if ((i15 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1822160838, i15, -1, "androidx.compose.material.Surface.<anonymous> (Surface.kt:114)");
                        }
                        Modifier modifierM19501d = SuspendingPointerInputFilterKt.m19501d(SemanticsModifierKt.m21747c(SurfaceKt.m10183g(modifier7, shape6, SurfaceKt.m10184h(j12, (ElevationOverlay) composer2.mo14900C(ElevationOverlayKt.m9638d()), fM23553h5, composer2, 0), borderStroke8, f10), false, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.SurfaceKt$Surface$1.1
                            /* JADX INFO: renamed from: b */
                            public final void m10186b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                SemanticsPropertiesKt.m21873Z(semanticsPropertyReceiver, true);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m10186b((SemanticsPropertyReceiver) obj);
                                return Unit.f175455a;
                            }
                        }), Unit.f175455a, new C11072(null));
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
                        m10185b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, ProvidedValue.f24868i | 48);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                f4 = fM23553h;
                j7 = jM9420n;
                shape2 = shapeM18089a;
                j8 = j6;
                modifier3 = modifier2;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i13 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i14 != 0) {
                        shapeM18089a = RectangleShapeKt.m18089a();
                    }
                    if ((i4 & 4) != 0) {
                        jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                        i5 &= -897;
                    } else {
                        jM9420n = j5;
                    }
                    if ((i4 & 8) != 0) {
                        jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 6) & 14);
                        i5 &= -7169;
                    } else {
                        jM9434b = j4;
                    }
                    if (i6 != 0) {
                        borderStroke2 = null;
                    }
                    if (i8 != 0) {
                        fM23553h = C1840Dp.m23553h(0);
                    } else {
                        fM23553h = f3;
                    }
                    j6 = jM9434b;
                } else {
                    if (i13 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i14 != 0) {
                        shapeM18089a = RectangleShapeKt.m18089a();
                    }
                    if ((i4 & 4) != 0) {
                        jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                        i5 &= -897;
                    } else {
                        jM9420n = j5;
                    }
                    if ((i4 & 8) != 0) {
                        jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 6) & 14);
                        i5 &= -7169;
                    } else {
                        jM9434b = j4;
                    }
                    if (i6 != 0) {
                        borderStroke2 = null;
                    }
                    if (i8 != 0) {
                        fM23553h = C1840Dp.m23553h(0);
                    } else {
                        fM23553h = f3;
                    }
                    j6 = jM9434b;
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1412203386, i5, -1, "androidx.compose.material.Surface (Surface.kt:108)");
                }
                final float fM23553h6 = C1840Dp.m23553h(((C1840Dp) composerMo14944y.mo14900C(ElevationOverlayKt.m9637c())).getValue() + fM23553h);
                final Modifier modifier8 = modifier2;
                final Shape shape7 = shapeM18089a;
                final long j13 = jM9420n;
                final BorderStroke borderStroke9 = borderStroke2;
                final float f11 = fM23553h;
                CompositionLocalKt.m15170c(new ProvidedValue[]{ContentColorKt.m9483a().m15383d(Color.m17822h(j6)), ElevationOverlayKt.m9637c().m15383d(C1840Dp.m23551d(fM23553h6))}, ComposableLambdaKt.m16516e(-1822160838, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.SurfaceKt$Surface$1

                    /* JADX INFO: renamed from: androidx.compose.material.SurfaceKt$Surface$1$2 */
                    /* JADX INFO: loaded from: classes11.dex */
                    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/PointerInputScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                    @DebugMetadata(m151440c = "androidx.compose.material.SurfaceKt$Surface$1$2", m151441f = "Surface.kt", m151442l = {}, m151443m = "invokeSuspend")
                    static final class C11072 extends SuspendLambda implements Function2<PointerInputScope, Continuation<? super Unit>, Object> {

                        /* JADX INFO: renamed from: l */
                        int f14489l;

                        C11072(Continuation continuation) {
                            super(2, continuation);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Continuation create(Object obj, Continuation continuation) {
                            return new C11072(continuation);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
                        public final Object invoke(PointerInputScope pointerInputScope, Continuation continuation) {
                            return ((C11072) create(pointerInputScope, continuation)).invokeSuspend(Unit.f175455a);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object obj) {
                            IntrinsicsKt.m151432f();
                            if (this.f14489l != 0) {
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
                    public final void m10185b(Composer composer2, int i15) {
                        if ((i15 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1822160838, i15, -1, "androidx.compose.material.Surface.<anonymous> (Surface.kt:114)");
                        }
                        Modifier modifierM19501d = SuspendingPointerInputFilterKt.m19501d(SemanticsModifierKt.m21747c(SurfaceKt.m10183g(modifier8, shape7, SurfaceKt.m10184h(j13, (ElevationOverlay) composer2.mo14900C(ElevationOverlayKt.m9638d()), fM23553h6, composer2, 0), borderStroke9, f11), false, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.SurfaceKt$Surface$1.1
                            /* JADX INFO: renamed from: b */
                            public final void m10186b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                SemanticsPropertiesKt.m21873Z(semanticsPropertyReceiver, true);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m10186b((SemanticsPropertyReceiver) obj);
                                return Unit.f175455a;
                            }
                        }), Unit.f175455a, new C11072(null));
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
                        m10185b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, ProvidedValue.f24868i | 48);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                f4 = fM23553h;
                j7 = jM9420n;
                shape2 = shapeM18089a;
                j8 = j6;
                modifier3 = modifier2;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final BorderStroke borderStroke10 = borderStroke2;
                final float f12 = f4;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.SurfaceKt$Surface$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m10188b(Composer composer2, int i15) {
                        SurfaceKt.m10177a(modifier3, shape2, j7, j8, borderStroke10, f12, function2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m10188b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 24576;
        borderStroke2 = borderStroke;
        i8 = i4 & 32;
        if (i8 != 0) {
            i5 |= 196608;
        } else if ((i3 & 196608) == 0) {
            if (composerMo14944y.mo14939t(f3)) {
                i9 = 131072;
            } else {
                i9 = 65536;
            }
            i5 |= i9;
        }
        if ((i4 & 64) != 0) {
            i5 |= 1572864;
        } else if ((i3 & 1572864) == 0) {
            if (composerMo14944y.mo14911N(function2)) {
                i10 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
            } else {
                i10 = 524288;
            }
            i5 |= i10;
        }
        if ((i5 & 599187) == 599186) {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i13 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i14 != 0) {
                    shapeM18089a = RectangleShapeKt.m18089a();
                }
                if ((i4 & 4) != 0) {
                    jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                    i5 &= -897;
                } else {
                    jM9420n = j5;
                }
                if ((i4 & 8) != 0) {
                    jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 6) & 14);
                    i5 &= -7169;
                } else {
                    jM9434b = j4;
                }
                if (i6 != 0) {
                    borderStroke2 = null;
                }
                if (i8 != 0) {
                    fM23553h = C1840Dp.m23553h(0);
                } else {
                    fM23553h = f3;
                }
                j6 = jM9434b;
            } else {
                if (i13 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i14 != 0) {
                    shapeM18089a = RectangleShapeKt.m18089a();
                }
                if ((i4 & 4) != 0) {
                    jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                    i5 &= -897;
                } else {
                    jM9420n = j5;
                }
                if ((i4 & 8) != 0) {
                    jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 6) & 14);
                    i5 &= -7169;
                } else {
                    jM9434b = j4;
                }
                if (i6 != 0) {
                    borderStroke2 = null;
                }
                if (i8 != 0) {
                    fM23553h = C1840Dp.m23553h(0);
                } else {
                    fM23553h = f3;
                }
                j6 = jM9434b;
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(1412203386, i5, -1, "androidx.compose.material.Surface (Surface.kt:108)");
            }
            final float fM23553h7 = C1840Dp.m23553h(((C1840Dp) composerMo14944y.mo14900C(ElevationOverlayKt.m9637c())).getValue() + fM23553h);
            final Modifier modifier9 = modifier2;
            final Shape shape8 = shapeM18089a;
            final long j14 = jM9420n;
            final BorderStroke borderStroke11 = borderStroke2;
            final float f13 = fM23553h;
            CompositionLocalKt.m15170c(new ProvidedValue[]{ContentColorKt.m9483a().m15383d(Color.m17822h(j6)), ElevationOverlayKt.m9637c().m15383d(C1840Dp.m23551d(fM23553h7))}, ComposableLambdaKt.m16516e(-1822160838, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.SurfaceKt$Surface$1

                /* JADX INFO: renamed from: androidx.compose.material.SurfaceKt$Surface$1$2 */
                /* JADX INFO: loaded from: classes11.dex */
                @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/PointerInputScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                @DebugMetadata(m151440c = "androidx.compose.material.SurfaceKt$Surface$1$2", m151441f = "Surface.kt", m151442l = {}, m151443m = "invokeSuspend")
                static final class C11072 extends SuspendLambda implements Function2<PointerInputScope, Continuation<? super Unit>, Object> {

                    /* JADX INFO: renamed from: l */
                    int f14489l;

                    C11072(Continuation continuation) {
                        super(2, continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation create(Object obj, Continuation continuation) {
                        return new C11072(continuation);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
                    public final Object invoke(PointerInputScope pointerInputScope, Continuation continuation) {
                        return ((C11072) create(pointerInputScope, continuation)).invokeSuspend(Unit.f175455a);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        IntrinsicsKt.m151432f();
                        if (this.f14489l != 0) {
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
                public final void m10185b(Composer composer2, int i15) {
                    if ((i15 & 3) == 2 && composer2.mo14921b()) {
                        composer2.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1822160838, i15, -1, "androidx.compose.material.Surface.<anonymous> (Surface.kt:114)");
                    }
                    Modifier modifierM19501d = SuspendingPointerInputFilterKt.m19501d(SemanticsModifierKt.m21747c(SurfaceKt.m10183g(modifier9, shape8, SurfaceKt.m10184h(j14, (ElevationOverlay) composer2.mo14900C(ElevationOverlayKt.m9638d()), fM23553h7, composer2, 0), borderStroke11, f13), false, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.SurfaceKt$Surface$1.1
                        /* JADX INFO: renamed from: b */
                        public final void m10186b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            SemanticsPropertiesKt.m21873Z(semanticsPropertyReceiver, true);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m10186b((SemanticsPropertyReceiver) obj);
                            return Unit.f175455a;
                        }
                    }), Unit.f175455a, new C11072(null));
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
                    m10185b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54), composerMo14944y, ProvidedValue.f24868i | 48);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            f4 = fM23553h;
            j7 = jM9420n;
            shape2 = shapeM18089a;
            j8 = j6;
            modifier3 = modifier2;
        } else {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i13 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i14 != 0) {
                    shapeM18089a = RectangleShapeKt.m18089a();
                }
                if ((i4 & 4) != 0) {
                    jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                    i5 &= -897;
                } else {
                    jM9420n = j5;
                }
                if ((i4 & 8) != 0) {
                    jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 6) & 14);
                    i5 &= -7169;
                } else {
                    jM9434b = j4;
                }
                if (i6 != 0) {
                    borderStroke2 = null;
                }
                if (i8 != 0) {
                    fM23553h = C1840Dp.m23553h(0);
                } else {
                    fM23553h = f3;
                }
                j6 = jM9434b;
            } else {
                if (i13 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i14 != 0) {
                    shapeM18089a = RectangleShapeKt.m18089a();
                }
                if ((i4 & 4) != 0) {
                    jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                    i5 &= -897;
                } else {
                    jM9420n = j5;
                }
                if ((i4 & 8) != 0) {
                    jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 6) & 14);
                    i5 &= -7169;
                } else {
                    jM9434b = j4;
                }
                if (i6 != 0) {
                    borderStroke2 = null;
                }
                if (i8 != 0) {
                    fM23553h = C1840Dp.m23553h(0);
                } else {
                    fM23553h = f3;
                }
                j6 = jM9434b;
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(1412203386, i5, -1, "androidx.compose.material.Surface (Surface.kt:108)");
            }
            final float fM23553h8 = C1840Dp.m23553h(((C1840Dp) composerMo14944y.mo14900C(ElevationOverlayKt.m9637c())).getValue() + fM23553h);
            final Modifier modifier10 = modifier2;
            final Shape shape9 = shapeM18089a;
            final long j15 = jM9420n;
            final BorderStroke borderStroke12 = borderStroke2;
            final float f14 = fM23553h;
            CompositionLocalKt.m15170c(new ProvidedValue[]{ContentColorKt.m9483a().m15383d(Color.m17822h(j6)), ElevationOverlayKt.m9637c().m15383d(C1840Dp.m23551d(fM23553h8))}, ComposableLambdaKt.m16516e(-1822160838, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.SurfaceKt$Surface$1

                /* JADX INFO: renamed from: androidx.compose.material.SurfaceKt$Surface$1$2 */
                /* JADX INFO: loaded from: classes11.dex */
                @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/PointerInputScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                @DebugMetadata(m151440c = "androidx.compose.material.SurfaceKt$Surface$1$2", m151441f = "Surface.kt", m151442l = {}, m151443m = "invokeSuspend")
                static final class C11072 extends SuspendLambda implements Function2<PointerInputScope, Continuation<? super Unit>, Object> {

                    /* JADX INFO: renamed from: l */
                    int f14489l;

                    C11072(Continuation continuation) {
                        super(2, continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation create(Object obj, Continuation continuation) {
                        return new C11072(continuation);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
                    public final Object invoke(PointerInputScope pointerInputScope, Continuation continuation) {
                        return ((C11072) create(pointerInputScope, continuation)).invokeSuspend(Unit.f175455a);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        IntrinsicsKt.m151432f();
                        if (this.f14489l != 0) {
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
                public final void m10185b(Composer composer2, int i15) {
                    if ((i15 & 3) == 2 && composer2.mo14921b()) {
                        composer2.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1822160838, i15, -1, "androidx.compose.material.Surface.<anonymous> (Surface.kt:114)");
                    }
                    Modifier modifierM19501d = SuspendingPointerInputFilterKt.m19501d(SemanticsModifierKt.m21747c(SurfaceKt.m10183g(modifier10, shape9, SurfaceKt.m10184h(j15, (ElevationOverlay) composer2.mo14900C(ElevationOverlayKt.m9638d()), fM23553h8, composer2, 0), borderStroke12, f14), false, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.SurfaceKt$Surface$1.1
                        /* JADX INFO: renamed from: b */
                        public final void m10186b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            SemanticsPropertiesKt.m21873Z(semanticsPropertyReceiver, true);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m10186b((SemanticsPropertyReceiver) obj);
                            return Unit.f175455a;
                        }
                    }), Unit.f175455a, new C11072(null));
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
                    m10185b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54), composerMo14944y, ProvidedValue.f24868i | 48);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            f4 = fM23553h;
            j7 = jM9420n;
            shape2 = shapeM18089a;
            j8 = j6;
            modifier3 = modifier2;
        }
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            final BorderStroke borderStroke13 = borderStroke2;
            final float f15 = f4;
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.SurfaceKt$Surface$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m10188b(Composer composer2, int i15) {
                    SurfaceKt.m10177a(modifier3, shape2, j7, j8, borderStroke13, f15, function2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m10188b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0125  */
    /* JADX WARN: Code duplicated, block: B:103:0x012d  */
    /* JADX WARN: Code duplicated, block: B:104:0x0130  */
    /* JADX WARN: Code duplicated, block: B:108:0x013e  */
    /* JADX WARN: Code duplicated, block: B:113:0x0158  */
    /* JADX WARN: Code duplicated, block: B:115:0x0166  */
    /* JADX WARN: Code duplicated, block: B:125:0x0186 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:126:0x0188  */
    /* JADX WARN: Code duplicated, block: B:127:0x018b  */
    /* JADX WARN: Code duplicated, block: B:129:0x018f  */
    /* JADX WARN: Code duplicated, block: B:130:0x0191  */
    /* JADX WARN: Code duplicated, block: B:132:0x0195  */
    /* JADX WARN: Code duplicated, block: B:134:0x019c  */
    /* JADX WARN: Code duplicated, block: B:137:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:140:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:143:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:145:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:146:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:148:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:150:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:153:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:156:0x024f  */
    /* JADX WARN: Code duplicated, block: B:160:0x025e  */
    /* JADX WARN: Code duplicated, block: B:162:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x0072  */
    /* JADX WARN: Code duplicated, block: B:38:0x0077  */
    /* JADX WARN: Code duplicated, block: B:40:0x007b  */
    /* JADX WARN: Code duplicated, block: B:42:0x0083  */
    /* JADX WARN: Code duplicated, block: B:43:0x0086  */
    /* JADX WARN: Code duplicated, block: B:47:0x008e  */
    /* JADX WARN: Code duplicated, block: B:49:0x0094  */
    /* JADX WARN: Code duplicated, block: B:52:0x009d  */
    /* JADX WARN: Code duplicated, block: B:54:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:59:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:64:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:67:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:68:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:70:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:72:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:73:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:77:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:78:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:80:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:82:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:83:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:87:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:88:0x0103  */
    /* JADX WARN: Code duplicated, block: B:90:0x0109  */
    /* JADX WARN: Code duplicated, block: B:92:0x010f  */
    /* JADX WARN: Code duplicated, block: B:93:0x0112  */
    /* JADX WARN: Code duplicated, block: B:97:0x011c  */
    /* JADX WARN: Code duplicated, block: B:99:0x0121  */
    /* JADX INFO: renamed from: b */
    public static final void m10178b(final Function0 function0, Modifier modifier, boolean z2, Shape shape, long j3, long j4, BorderStroke borderStroke, float f3, MutableInteractionSource mutableInteractionSource, final Function2 function2, Composer composer, final int i3, final int i4) {
        int i5;
        int i6;
        int i7;
        long jM9420n;
        final long jM9434b;
        int i8;
        BorderStroke borderStroke2;
        int i9;
        int i10;
        float f4;
        int i11;
        int i12;
        int i13;
        int i14;
        Modifier modifier2;
        final boolean z3;
        Shape shapeM18089a;
        float fM23553h;
        MutableInteractionSource mutableInteractionSource2;
        Modifier modifier3;
        Shape shape2;
        final Shape shape3;
        MutableInteractionSource mutableInteractionSource3;
        final Modifier modifier4;
        final long j5;
        final BorderStroke borderStroke3;
        final float f5;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        int i15;
        int i16;
        Composer composerMo14944y = composer.mo14944y(1560876237);
        if ((i4 & 1) != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = (composerMo14944y.mo14911N(function0) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        int i17 = i4 & 2;
        if (i17 != 0) {
            i5 |= 48;
        } else if ((i3 & 48) == 0) {
            i5 |= composerMo14944y.mo14935p(modifier) ? 32 : 16;
        }
        int i18 = 4 & i4;
        if (i18 == 0) {
            if ((i3 & 384) == 0) {
                i5 |= composerMo14944y.mo14938s(z2) ? 256 : 128;
            }
            i6 = i4 & 8;
            if (i6 != 0) {
                if ((i3 & 3072) == 0) {
                    if (composerMo14944y.mo14935p(shape)) {
                        i7 = C13781a.f101803n;
                    } else {
                        i7 = 1024;
                    }
                    i5 |= i7;
                }
                if ((i3 & 24576) == 0) {
                    jM9420n = j3;
                    if ((i4 & 16) == 0 || !composerMo14944y.mo14941v(jM9420n)) {
                        i16 = Segment.SIZE;
                    } else {
                        i16 = Http2.INITIAL_MAX_FRAME_SIZE;
                    }
                    i5 |= i16;
                } else {
                    jM9420n = j3;
                }
                if ((196608 & i3) == 0) {
                    jM9434b = j4;
                    if ((i4 & 32) == 0 || !composerMo14944y.mo14941v(jM9434b)) {
                        i15 = 65536;
                    } else {
                        i15 = 131072;
                    }
                    i5 |= i15;
                } else {
                    jM9434b = j4;
                }
                i8 = i4 & 64;
                if (i8 != 0) {
                    i5 |= 1572864;
                    borderStroke2 = borderStroke;
                } else {
                    borderStroke2 = borderStroke;
                    if ((i3 & 1572864) == 0) {
                        if (composerMo14944y.mo14935p(borderStroke2)) {
                            i9 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                        } else {
                            i9 = 524288;
                        }
                        i5 |= i9;
                    }
                }
                i10 = 128 & i4;
                if (i10 != 0) {
                    i5 |= 12582912;
                    f4 = f3;
                } else {
                    f4 = f3;
                    if ((i3 & 12582912) == 0) {
                        if (composerMo14944y.mo14939t(f4)) {
                            i11 = 8388608;
                        } else {
                            i11 = 4194304;
                        }
                        i5 |= i11;
                    }
                }
                i12 = 256 & i4;
                if (i12 != 0) {
                    i5 |= 100663296;
                } else if ((i3 & 100663296) == 0) {
                    if (composerMo14944y.mo14935p(mutableInteractionSource)) {
                        i13 = 67108864;
                    } else {
                        i13 = 33554432;
                    }
                    i5 |= i13;
                }
                if ((i4 & 512) != 0) {
                    if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                        if (composerMo14944y.mo14911N(function2)) {
                            i14 = DriveFile.MODE_WRITE_ONLY;
                        } else {
                            i14 = DriveFile.MODE_READ_ONLY;
                        }
                        i5 |= i14;
                    }
                    if ((i5 & 306783379) == 306783378 || !composerMo14944y.mo14921b()) {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0 || composerMo14944y.mo14931l()) {
                            if (i17 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i18 != 0) {
                                z3 = true;
                            } else {
                                z3 = z2;
                            }
                            if (i6 != 0) {
                                shapeM18089a = RectangleShapeKt.m18089a();
                            } else {
                                shapeM18089a = shape;
                            }
                            if ((i4 & 16) != 0) {
                                jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                                i5 &= -57345;
                            }
                            if ((32 & i4) != 0) {
                                jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 12) & 14);
                                i5 = (-458753) & i5;
                            }
                            if (i8 != 0) {
                                borderStroke2 = null;
                            }
                            if (i10 != 0) {
                                fM23553h = C1840Dp.m23553h(0);
                            } else {
                                fM23553h = f4;
                            }
                            if (i12 != 0) {
                                mutableInteractionSource2 = null;
                            } else {
                                mutableInteractionSource2 = mutableInteractionSource;
                            }
                            f4 = fM23553h;
                            modifier3 = modifier2;
                            shape2 = shapeM18089a;
                        } else {
                            composerMo14944y.mo14930k();
                            if ((16 & i4) != 0) {
                                i5 &= -57345;
                            }
                            if ((32 & i4) != 0) {
                                i5 &= -458753;
                            }
                            modifier3 = modifier;
                            z3 = z2;
                            shape2 = shape;
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1560876237, i5, -1, "androidx.compose.material.Surface (Surface.kt:218)");
                        }
                        final float fM23553h2 = C1840Dp.m23553h(((C1840Dp) composerMo14944y.mo14900C(ElevationOverlayKt.m9637c())).getValue() + f4);
                        final Modifier modifier5 = modifier3;
                        final Shape shape4 = shape2;
                        final long j6 = jM9420n;
                        final BorderStroke borderStroke4 = borderStroke2;
                        final float f6 = f4;
                        final MutableInteractionSource mutableInteractionSource4 = mutableInteractionSource2;
                        final boolean z4 = z3;
                        Modifier modifier6 = modifier3;
                        CompositionLocalKt.m15170c(new ProvidedValue[]{ContentColorKt.m9483a().m15383d(Color.m17822h(jM9434b)), ElevationOverlayKt.m9637c().m15383d(C1840Dp.m23551d(fM23553h2))}, ComposableLambdaKt.m16516e(2031491085, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.SurfaceKt$Surface$3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m10189b(Composer composer2, int i19) {
                                if ((i19 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(2031491085, i19, -1, "androidx.compose.material.Surface.<anonymous> (Surface.kt:224)");
                                }
                                Modifier modifierM3945a = ClickableKt.m3945a(SurfaceKt.m10183g(InteractiveComponentSizeKt.m9728c(modifier5), shape4, SurfaceKt.m10184h(j6, (ElevationOverlay) composer2.mo14900C(ElevationOverlayKt.m9638d()), fM23553h2, composer2, 0), borderStroke4, f6), mutableInteractionSource4, RippleKt.m9987f(false, 0.0f, 0L, composer2, 0, 7), (24 & 4) != 0 ? true : z4, (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : null, function0);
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
                                m10189b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, ProvidedValue.f24868i | 48);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        shape3 = shape2;
                        mutableInteractionSource3 = mutableInteractionSource2;
                        modifier4 = modifier6;
                    } else {
                        composerMo14944y.mo14930k();
                        modifier4 = modifier;
                        z3 = z2;
                        shape3 = shape;
                        mutableInteractionSource3 = mutableInteractionSource;
                    }
                    j5 = jM9420n;
                    borderStroke3 = borderStroke2;
                    f5 = f4;
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        final MutableInteractionSource mutableInteractionSource5 = mutableInteractionSource3;
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.SurfaceKt$Surface$4
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m10190b(Composer composer2, int i19) {
                                SurfaceKt.m10178b(function0, modifier4, z3, shape3, j5, jM9434b, borderStroke3, f5, mutableInteractionSource5, function2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m10190b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= DriveFile.MODE_READ_WRITE;
                if ((i5 & 306783379) == 306783378) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i18 != 0) {
                            z3 = true;
                        } else {
                            z3 = z2;
                        }
                        if (i6 != 0) {
                            shapeM18089a = RectangleShapeKt.m18089a();
                        } else {
                            shapeM18089a = shape;
                        }
                        if ((i4 & 16) != 0) {
                            jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                            i5 &= -57345;
                        }
                        if ((32 & i4) != 0) {
                            jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 12) & 14);
                            i5 = (-458753) & i5;
                        }
                        if (i8 != 0) {
                            borderStroke2 = null;
                        }
                        if (i10 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        } else {
                            fM23553h = f4;
                        }
                        if (i12 != 0) {
                            mutableInteractionSource2 = null;
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                        f4 = fM23553h;
                        modifier3 = modifier2;
                        shape2 = shapeM18089a;
                    } else {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i18 != 0) {
                            z3 = true;
                        } else {
                            z3 = z2;
                        }
                        if (i6 != 0) {
                            shapeM18089a = RectangleShapeKt.m18089a();
                        } else {
                            shapeM18089a = shape;
                        }
                        if ((i4 & 16) != 0) {
                            jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                            i5 &= -57345;
                        }
                        if ((32 & i4) != 0) {
                            jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 12) & 14);
                            i5 = (-458753) & i5;
                        }
                        if (i8 != 0) {
                            borderStroke2 = null;
                        }
                        if (i10 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        } else {
                            fM23553h = f4;
                        }
                        if (i12 != 0) {
                            mutableInteractionSource2 = null;
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                        f4 = fM23553h;
                        modifier3 = modifier2;
                        shape2 = shapeM18089a;
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1560876237, i5, -1, "androidx.compose.material.Surface (Surface.kt:218)");
                    }
                    final float fM23553h3 = C1840Dp.m23553h(((C1840Dp) composerMo14944y.mo14900C(ElevationOverlayKt.m9637c())).getValue() + f4);
                    final Modifier modifier7 = modifier3;
                    final Shape shape5 = shape2;
                    final long j7 = jM9420n;
                    final BorderStroke borderStroke5 = borderStroke2;
                    final float f7 = f4;
                    final MutableInteractionSource mutableInteractionSource6 = mutableInteractionSource2;
                    final boolean z5 = z3;
                    Modifier modifier8 = modifier3;
                    CompositionLocalKt.m15170c(new ProvidedValue[]{ContentColorKt.m9483a().m15383d(Color.m17822h(jM9434b)), ElevationOverlayKt.m9637c().m15383d(C1840Dp.m23551d(fM23553h3))}, ComposableLambdaKt.m16516e(2031491085, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.SurfaceKt$Surface$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m10189b(Composer composer2, int i19) {
                            if ((i19 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(2031491085, i19, -1, "androidx.compose.material.Surface.<anonymous> (Surface.kt:224)");
                            }
                            Modifier modifierM3945a = ClickableKt.m3945a(SurfaceKt.m10183g(InteractiveComponentSizeKt.m9728c(modifier7), shape5, SurfaceKt.m10184h(j7, (ElevationOverlay) composer2.mo14900C(ElevationOverlayKt.m9638d()), fM23553h3, composer2, 0), borderStroke5, f7), mutableInteractionSource6, RippleKt.m9987f(false, 0.0f, 0L, composer2, 0, 7), (24 & 4) != 0 ? true : z5, (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : null, function0);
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
                            m10189b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, ProvidedValue.f24868i | 48);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    shape3 = shape2;
                    mutableInteractionSource3 = mutableInteractionSource2;
                    modifier4 = modifier8;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i18 != 0) {
                            z3 = true;
                        } else {
                            z3 = z2;
                        }
                        if (i6 != 0) {
                            shapeM18089a = RectangleShapeKt.m18089a();
                        } else {
                            shapeM18089a = shape;
                        }
                        if ((i4 & 16) != 0) {
                            jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                            i5 &= -57345;
                        }
                        if ((32 & i4) != 0) {
                            jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 12) & 14);
                            i5 = (-458753) & i5;
                        }
                        if (i8 != 0) {
                            borderStroke2 = null;
                        }
                        if (i10 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        } else {
                            fM23553h = f4;
                        }
                        if (i12 != 0) {
                            mutableInteractionSource2 = null;
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                        f4 = fM23553h;
                        modifier3 = modifier2;
                        shape2 = shapeM18089a;
                    } else {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i18 != 0) {
                            z3 = true;
                        } else {
                            z3 = z2;
                        }
                        if (i6 != 0) {
                            shapeM18089a = RectangleShapeKt.m18089a();
                        } else {
                            shapeM18089a = shape;
                        }
                        if ((i4 & 16) != 0) {
                            jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                            i5 &= -57345;
                        }
                        if ((32 & i4) != 0) {
                            jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 12) & 14);
                            i5 = (-458753) & i5;
                        }
                        if (i8 != 0) {
                            borderStroke2 = null;
                        }
                        if (i10 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        } else {
                            fM23553h = f4;
                        }
                        if (i12 != 0) {
                            mutableInteractionSource2 = null;
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                        f4 = fM23553h;
                        modifier3 = modifier2;
                        shape2 = shapeM18089a;
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1560876237, i5, -1, "androidx.compose.material.Surface (Surface.kt:218)");
                    }
                    final float fM23553h4 = C1840Dp.m23553h(((C1840Dp) composerMo14944y.mo14900C(ElevationOverlayKt.m9637c())).getValue() + f4);
                    final Modifier modifier9 = modifier3;
                    final Shape shape6 = shape2;
                    final long j8 = jM9420n;
                    final BorderStroke borderStroke6 = borderStroke2;
                    final float f8 = f4;
                    final MutableInteractionSource mutableInteractionSource7 = mutableInteractionSource2;
                    final boolean z6 = z3;
                    Modifier modifier10 = modifier3;
                    CompositionLocalKt.m15170c(new ProvidedValue[]{ContentColorKt.m9483a().m15383d(Color.m17822h(jM9434b)), ElevationOverlayKt.m9637c().m15383d(C1840Dp.m23551d(fM23553h4))}, ComposableLambdaKt.m16516e(2031491085, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.SurfaceKt$Surface$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m10189b(Composer composer2, int i19) {
                            if ((i19 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(2031491085, i19, -1, "androidx.compose.material.Surface.<anonymous> (Surface.kt:224)");
                            }
                            Modifier modifierM3945a = ClickableKt.m3945a(SurfaceKt.m10183g(InteractiveComponentSizeKt.m9728c(modifier9), shape6, SurfaceKt.m10184h(j8, (ElevationOverlay) composer2.mo14900C(ElevationOverlayKt.m9638d()), fM23553h4, composer2, 0), borderStroke6, f8), mutableInteractionSource7, RippleKt.m9987f(false, 0.0f, 0L, composer2, 0, 7), (24 & 4) != 0 ? true : z6, (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : null, function0);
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
                            m10189b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, ProvidedValue.f24868i | 48);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    shape3 = shape2;
                    mutableInteractionSource3 = mutableInteractionSource2;
                    modifier4 = modifier10;
                }
                j5 = jM9420n;
                borderStroke3 = borderStroke2;
                f5 = f4;
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final MutableInteractionSource mutableInteractionSource8 = mutableInteractionSource3;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.SurfaceKt$Surface$4
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m10190b(Composer composer2, int i19) {
                            SurfaceKt.m10178b(function0, modifier4, z3, shape3, j5, jM9434b, borderStroke3, f5, mutableInteractionSource8, function2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m10190b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 3072;
            if ((i3 & 24576) == 0) {
                jM9420n = j3;
                if ((i4 & 16) == 0) {
                    i16 = Segment.SIZE;
                } else {
                    i16 = Segment.SIZE;
                }
                i5 |= i16;
            } else {
                jM9420n = j3;
            }
            if ((196608 & i3) == 0) {
                jM9434b = j4;
                if ((i4 & 32) == 0) {
                    i15 = 65536;
                } else {
                    i15 = 65536;
                }
                i5 |= i15;
            } else {
                jM9434b = j4;
            }
            i8 = i4 & 64;
            if (i8 != 0) {
                i5 |= 1572864;
                borderStroke2 = borderStroke;
            } else {
                borderStroke2 = borderStroke;
                if ((i3 & 1572864) == 0) {
                    if (composerMo14944y.mo14935p(borderStroke2)) {
                        i9 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i9 = 524288;
                    }
                    i5 |= i9;
                }
            }
            i10 = 128 & i4;
            if (i10 != 0) {
                i5 |= 12582912;
                f4 = f3;
            } else {
                f4 = f3;
                if ((i3 & 12582912) == 0) {
                    if (composerMo14944y.mo14939t(f4)) {
                        i11 = 8388608;
                    } else {
                        i11 = 4194304;
                    }
                    i5 |= i11;
                }
            }
            i12 = 256 & i4;
            if (i12 != 0) {
                i5 |= 100663296;
            } else if ((i3 & 100663296) == 0) {
                if (composerMo14944y.mo14935p(mutableInteractionSource)) {
                    i13 = 67108864;
                } else {
                    i13 = 33554432;
                }
                i5 |= i13;
            }
            if ((i4 & 512) != 0) {
                if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                    if (composerMo14944y.mo14911N(function2)) {
                        i14 = DriveFile.MODE_WRITE_ONLY;
                    } else {
                        i14 = DriveFile.MODE_READ_ONLY;
                    }
                    i5 |= i14;
                }
                if ((i5 & 306783379) == 306783378) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i18 != 0) {
                            z3 = true;
                        } else {
                            z3 = z2;
                        }
                        if (i6 != 0) {
                            shapeM18089a = RectangleShapeKt.m18089a();
                        } else {
                            shapeM18089a = shape;
                        }
                        if ((i4 & 16) != 0) {
                            jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                            i5 &= -57345;
                        }
                        if ((32 & i4) != 0) {
                            jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 12) & 14);
                            i5 = (-458753) & i5;
                        }
                        if (i8 != 0) {
                            borderStroke2 = null;
                        }
                        if (i10 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        } else {
                            fM23553h = f4;
                        }
                        if (i12 != 0) {
                            mutableInteractionSource2 = null;
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                        f4 = fM23553h;
                        modifier3 = modifier2;
                        shape2 = shapeM18089a;
                    } else {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i18 != 0) {
                            z3 = true;
                        } else {
                            z3 = z2;
                        }
                        if (i6 != 0) {
                            shapeM18089a = RectangleShapeKt.m18089a();
                        } else {
                            shapeM18089a = shape;
                        }
                        if ((i4 & 16) != 0) {
                            jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                            i5 &= -57345;
                        }
                        if ((32 & i4) != 0) {
                            jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 12) & 14);
                            i5 = (-458753) & i5;
                        }
                        if (i8 != 0) {
                            borderStroke2 = null;
                        }
                        if (i10 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        } else {
                            fM23553h = f4;
                        }
                        if (i12 != 0) {
                            mutableInteractionSource2 = null;
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                        f4 = fM23553h;
                        modifier3 = modifier2;
                        shape2 = shapeM18089a;
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1560876237, i5, -1, "androidx.compose.material.Surface (Surface.kt:218)");
                    }
                    final float fM23553h5 = C1840Dp.m23553h(((C1840Dp) composerMo14944y.mo14900C(ElevationOverlayKt.m9637c())).getValue() + f4);
                    final Modifier modifier11 = modifier3;
                    final Shape shape7 = shape2;
                    final long j9 = jM9420n;
                    final BorderStroke borderStroke7 = borderStroke2;
                    final float f9 = f4;
                    final MutableInteractionSource mutableInteractionSource9 = mutableInteractionSource2;
                    final boolean z7 = z3;
                    Modifier modifier12 = modifier3;
                    CompositionLocalKt.m15170c(new ProvidedValue[]{ContentColorKt.m9483a().m15383d(Color.m17822h(jM9434b)), ElevationOverlayKt.m9637c().m15383d(C1840Dp.m23551d(fM23553h5))}, ComposableLambdaKt.m16516e(2031491085, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.SurfaceKt$Surface$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m10189b(Composer composer2, int i19) {
                            if ((i19 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(2031491085, i19, -1, "androidx.compose.material.Surface.<anonymous> (Surface.kt:224)");
                            }
                            Modifier modifierM3945a = ClickableKt.m3945a(SurfaceKt.m10183g(InteractiveComponentSizeKt.m9728c(modifier11), shape7, SurfaceKt.m10184h(j9, (ElevationOverlay) composer2.mo14900C(ElevationOverlayKt.m9638d()), fM23553h5, composer2, 0), borderStroke7, f9), mutableInteractionSource9, RippleKt.m9987f(false, 0.0f, 0L, composer2, 0, 7), (24 & 4) != 0 ? true : z7, (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : null, function0);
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
                            m10189b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, ProvidedValue.f24868i | 48);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    shape3 = shape2;
                    mutableInteractionSource3 = mutableInteractionSource2;
                    modifier4 = modifier12;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i18 != 0) {
                            z3 = true;
                        } else {
                            z3 = z2;
                        }
                        if (i6 != 0) {
                            shapeM18089a = RectangleShapeKt.m18089a();
                        } else {
                            shapeM18089a = shape;
                        }
                        if ((i4 & 16) != 0) {
                            jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                            i5 &= -57345;
                        }
                        if ((32 & i4) != 0) {
                            jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 12) & 14);
                            i5 = (-458753) & i5;
                        }
                        if (i8 != 0) {
                            borderStroke2 = null;
                        }
                        if (i10 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        } else {
                            fM23553h = f4;
                        }
                        if (i12 != 0) {
                            mutableInteractionSource2 = null;
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                        f4 = fM23553h;
                        modifier3 = modifier2;
                        shape2 = shapeM18089a;
                    } else {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i18 != 0) {
                            z3 = true;
                        } else {
                            z3 = z2;
                        }
                        if (i6 != 0) {
                            shapeM18089a = RectangleShapeKt.m18089a();
                        } else {
                            shapeM18089a = shape;
                        }
                        if ((i4 & 16) != 0) {
                            jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                            i5 &= -57345;
                        }
                        if ((32 & i4) != 0) {
                            jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 12) & 14);
                            i5 = (-458753) & i5;
                        }
                        if (i8 != 0) {
                            borderStroke2 = null;
                        }
                        if (i10 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        } else {
                            fM23553h = f4;
                        }
                        if (i12 != 0) {
                            mutableInteractionSource2 = null;
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                        f4 = fM23553h;
                        modifier3 = modifier2;
                        shape2 = shapeM18089a;
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1560876237, i5, -1, "androidx.compose.material.Surface (Surface.kt:218)");
                    }
                    final float fM23553h6 = C1840Dp.m23553h(((C1840Dp) composerMo14944y.mo14900C(ElevationOverlayKt.m9637c())).getValue() + f4);
                    final Modifier modifier13 = modifier3;
                    final Shape shape8 = shape2;
                    final long j10 = jM9420n;
                    final BorderStroke borderStroke8 = borderStroke2;
                    final float f10 = f4;
                    final MutableInteractionSource mutableInteractionSource10 = mutableInteractionSource2;
                    final boolean z8 = z3;
                    Modifier modifier14 = modifier3;
                    CompositionLocalKt.m15170c(new ProvidedValue[]{ContentColorKt.m9483a().m15383d(Color.m17822h(jM9434b)), ElevationOverlayKt.m9637c().m15383d(C1840Dp.m23551d(fM23553h6))}, ComposableLambdaKt.m16516e(2031491085, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.SurfaceKt$Surface$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m10189b(Composer composer2, int i19) {
                            if ((i19 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(2031491085, i19, -1, "androidx.compose.material.Surface.<anonymous> (Surface.kt:224)");
                            }
                            Modifier modifierM3945a = ClickableKt.m3945a(SurfaceKt.m10183g(InteractiveComponentSizeKt.m9728c(modifier13), shape8, SurfaceKt.m10184h(j10, (ElevationOverlay) composer2.mo14900C(ElevationOverlayKt.m9638d()), fM23553h6, composer2, 0), borderStroke8, f10), mutableInteractionSource10, RippleKt.m9987f(false, 0.0f, 0L, composer2, 0, 7), (24 & 4) != 0 ? true : z8, (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : null, function0);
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
                            m10189b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, ProvidedValue.f24868i | 48);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    shape3 = shape2;
                    mutableInteractionSource3 = mutableInteractionSource2;
                    modifier4 = modifier14;
                }
                j5 = jM9420n;
                borderStroke3 = borderStroke2;
                f5 = f4;
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final MutableInteractionSource mutableInteractionSource11 = mutableInteractionSource3;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.SurfaceKt$Surface$4
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m10190b(Composer composer2, int i19) {
                            SurfaceKt.m10178b(function0, modifier4, z3, shape3, j5, jM9434b, borderStroke3, f5, mutableInteractionSource11, function2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m10190b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= DriveFile.MODE_READ_WRITE;
            if ((i5 & 306783379) == 306783378) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i17 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i18 != 0) {
                        z3 = true;
                    } else {
                        z3 = z2;
                    }
                    if (i6 != 0) {
                        shapeM18089a = RectangleShapeKt.m18089a();
                    } else {
                        shapeM18089a = shape;
                    }
                    if ((i4 & 16) != 0) {
                        jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                        i5 &= -57345;
                    }
                    if ((32 & i4) != 0) {
                        jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 12) & 14);
                        i5 = (-458753) & i5;
                    }
                    if (i8 != 0) {
                        borderStroke2 = null;
                    }
                    if (i10 != 0) {
                        fM23553h = C1840Dp.m23553h(0);
                    } else {
                        fM23553h = f4;
                    }
                    if (i12 != 0) {
                        mutableInteractionSource2 = null;
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                    f4 = fM23553h;
                    modifier3 = modifier2;
                    shape2 = shapeM18089a;
                } else {
                    if (i17 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i18 != 0) {
                        z3 = true;
                    } else {
                        z3 = z2;
                    }
                    if (i6 != 0) {
                        shapeM18089a = RectangleShapeKt.m18089a();
                    } else {
                        shapeM18089a = shape;
                    }
                    if ((i4 & 16) != 0) {
                        jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                        i5 &= -57345;
                    }
                    if ((32 & i4) != 0) {
                        jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 12) & 14);
                        i5 = (-458753) & i5;
                    }
                    if (i8 != 0) {
                        borderStroke2 = null;
                    }
                    if (i10 != 0) {
                        fM23553h = C1840Dp.m23553h(0);
                    } else {
                        fM23553h = f4;
                    }
                    if (i12 != 0) {
                        mutableInteractionSource2 = null;
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                    f4 = fM23553h;
                    modifier3 = modifier2;
                    shape2 = shapeM18089a;
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1560876237, i5, -1, "androidx.compose.material.Surface (Surface.kt:218)");
                }
                final float fM23553h7 = C1840Dp.m23553h(((C1840Dp) composerMo14944y.mo14900C(ElevationOverlayKt.m9637c())).getValue() + f4);
                final Modifier modifier15 = modifier3;
                final Shape shape9 = shape2;
                final long j11 = jM9420n;
                final BorderStroke borderStroke9 = borderStroke2;
                final float f11 = f4;
                final MutableInteractionSource mutableInteractionSource12 = mutableInteractionSource2;
                final boolean z9 = z3;
                Modifier modifier16 = modifier3;
                CompositionLocalKt.m15170c(new ProvidedValue[]{ContentColorKt.m9483a().m15383d(Color.m17822h(jM9434b)), ElevationOverlayKt.m9637c().m15383d(C1840Dp.m23551d(fM23553h7))}, ComposableLambdaKt.m16516e(2031491085, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.SurfaceKt$Surface$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m10189b(Composer composer2, int i19) {
                        if ((i19 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(2031491085, i19, -1, "androidx.compose.material.Surface.<anonymous> (Surface.kt:224)");
                        }
                        Modifier modifierM3945a = ClickableKt.m3945a(SurfaceKt.m10183g(InteractiveComponentSizeKt.m9728c(modifier15), shape9, SurfaceKt.m10184h(j11, (ElevationOverlay) composer2.mo14900C(ElevationOverlayKt.m9638d()), fM23553h7, composer2, 0), borderStroke9, f11), mutableInteractionSource12, RippleKt.m9987f(false, 0.0f, 0L, composer2, 0, 7), (24 & 4) != 0 ? true : z9, (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : null, function0);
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
                        m10189b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, ProvidedValue.f24868i | 48);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                shape3 = shape2;
                mutableInteractionSource3 = mutableInteractionSource2;
                modifier4 = modifier16;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i17 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i18 != 0) {
                        z3 = true;
                    } else {
                        z3 = z2;
                    }
                    if (i6 != 0) {
                        shapeM18089a = RectangleShapeKt.m18089a();
                    } else {
                        shapeM18089a = shape;
                    }
                    if ((i4 & 16) != 0) {
                        jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                        i5 &= -57345;
                    }
                    if ((32 & i4) != 0) {
                        jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 12) & 14);
                        i5 = (-458753) & i5;
                    }
                    if (i8 != 0) {
                        borderStroke2 = null;
                    }
                    if (i10 != 0) {
                        fM23553h = C1840Dp.m23553h(0);
                    } else {
                        fM23553h = f4;
                    }
                    if (i12 != 0) {
                        mutableInteractionSource2 = null;
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                    f4 = fM23553h;
                    modifier3 = modifier2;
                    shape2 = shapeM18089a;
                } else {
                    if (i17 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i18 != 0) {
                        z3 = true;
                    } else {
                        z3 = z2;
                    }
                    if (i6 != 0) {
                        shapeM18089a = RectangleShapeKt.m18089a();
                    } else {
                        shapeM18089a = shape;
                    }
                    if ((i4 & 16) != 0) {
                        jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                        i5 &= -57345;
                    }
                    if ((32 & i4) != 0) {
                        jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 12) & 14);
                        i5 = (-458753) & i5;
                    }
                    if (i8 != 0) {
                        borderStroke2 = null;
                    }
                    if (i10 != 0) {
                        fM23553h = C1840Dp.m23553h(0);
                    } else {
                        fM23553h = f4;
                    }
                    if (i12 != 0) {
                        mutableInteractionSource2 = null;
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                    f4 = fM23553h;
                    modifier3 = modifier2;
                    shape2 = shapeM18089a;
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1560876237, i5, -1, "androidx.compose.material.Surface (Surface.kt:218)");
                }
                final float fM23553h8 = C1840Dp.m23553h(((C1840Dp) composerMo14944y.mo14900C(ElevationOverlayKt.m9637c())).getValue() + f4);
                final Modifier modifier17 = modifier3;
                final Shape shape10 = shape2;
                final long j12 = jM9420n;
                final BorderStroke borderStroke10 = borderStroke2;
                final float f12 = f4;
                final MutableInteractionSource mutableInteractionSource13 = mutableInteractionSource2;
                final boolean z10 = z3;
                Modifier modifier18 = modifier3;
                CompositionLocalKt.m15170c(new ProvidedValue[]{ContentColorKt.m9483a().m15383d(Color.m17822h(jM9434b)), ElevationOverlayKt.m9637c().m15383d(C1840Dp.m23551d(fM23553h8))}, ComposableLambdaKt.m16516e(2031491085, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.SurfaceKt$Surface$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m10189b(Composer composer2, int i19) {
                        if ((i19 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(2031491085, i19, -1, "androidx.compose.material.Surface.<anonymous> (Surface.kt:224)");
                        }
                        Modifier modifierM3945a = ClickableKt.m3945a(SurfaceKt.m10183g(InteractiveComponentSizeKt.m9728c(modifier17), shape10, SurfaceKt.m10184h(j12, (ElevationOverlay) composer2.mo14900C(ElevationOverlayKt.m9638d()), fM23553h8, composer2, 0), borderStroke10, f12), mutableInteractionSource13, RippleKt.m9987f(false, 0.0f, 0L, composer2, 0, 7), (24 & 4) != 0 ? true : z10, (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : null, function0);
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
                        m10189b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, ProvidedValue.f24868i | 48);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                shape3 = shape2;
                mutableInteractionSource3 = mutableInteractionSource2;
                modifier4 = modifier18;
            }
            j5 = jM9420n;
            borderStroke3 = borderStroke2;
            f5 = f4;
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final MutableInteractionSource mutableInteractionSource14 = mutableInteractionSource3;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.SurfaceKt$Surface$4
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m10190b(Composer composer2, int i19) {
                        SurfaceKt.m10178b(function0, modifier4, z3, shape3, j5, jM9434b, borderStroke3, f5, mutableInteractionSource14, function2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m10190b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 384;
        i6 = i4 & 8;
        if (i6 != 0) {
            if ((i3 & 3072) == 0) {
                if (composerMo14944y.mo14935p(shape)) {
                    i7 = C13781a.f101803n;
                } else {
                    i7 = 1024;
                }
                i5 |= i7;
            }
            if ((i3 & 24576) == 0) {
                jM9420n = j3;
                if ((i4 & 16) == 0) {
                    i16 = Segment.SIZE;
                } else {
                    i16 = Segment.SIZE;
                }
                i5 |= i16;
            } else {
                jM9420n = j3;
            }
            if ((196608 & i3) == 0) {
                jM9434b = j4;
                if ((i4 & 32) == 0) {
                    i15 = 65536;
                } else {
                    i15 = 65536;
                }
                i5 |= i15;
            } else {
                jM9434b = j4;
            }
            i8 = i4 & 64;
            if (i8 != 0) {
                i5 |= 1572864;
                borderStroke2 = borderStroke;
            } else {
                borderStroke2 = borderStroke;
                if ((i3 & 1572864) == 0) {
                    if (composerMo14944y.mo14935p(borderStroke2)) {
                        i9 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i9 = 524288;
                    }
                    i5 |= i9;
                }
            }
            i10 = 128 & i4;
            if (i10 != 0) {
                i5 |= 12582912;
                f4 = f3;
            } else {
                f4 = f3;
                if ((i3 & 12582912) == 0) {
                    if (composerMo14944y.mo14939t(f4)) {
                        i11 = 8388608;
                    } else {
                        i11 = 4194304;
                    }
                    i5 |= i11;
                }
            }
            i12 = 256 & i4;
            if (i12 != 0) {
                i5 |= 100663296;
            } else if ((i3 & 100663296) == 0) {
                if (composerMo14944y.mo14935p(mutableInteractionSource)) {
                    i13 = 67108864;
                } else {
                    i13 = 33554432;
                }
                i5 |= i13;
            }
            if ((i4 & 512) != 0) {
                if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                    if (composerMo14944y.mo14911N(function2)) {
                        i14 = DriveFile.MODE_WRITE_ONLY;
                    } else {
                        i14 = DriveFile.MODE_READ_ONLY;
                    }
                    i5 |= i14;
                }
                if ((i5 & 306783379) == 306783378) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i18 != 0) {
                            z3 = true;
                        } else {
                            z3 = z2;
                        }
                        if (i6 != 0) {
                            shapeM18089a = RectangleShapeKt.m18089a();
                        } else {
                            shapeM18089a = shape;
                        }
                        if ((i4 & 16) != 0) {
                            jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                            i5 &= -57345;
                        }
                        if ((32 & i4) != 0) {
                            jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 12) & 14);
                            i5 = (-458753) & i5;
                        }
                        if (i8 != 0) {
                            borderStroke2 = null;
                        }
                        if (i10 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        } else {
                            fM23553h = f4;
                        }
                        if (i12 != 0) {
                            mutableInteractionSource2 = null;
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                        f4 = fM23553h;
                        modifier3 = modifier2;
                        shape2 = shapeM18089a;
                    } else {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i18 != 0) {
                            z3 = true;
                        } else {
                            z3 = z2;
                        }
                        if (i6 != 0) {
                            shapeM18089a = RectangleShapeKt.m18089a();
                        } else {
                            shapeM18089a = shape;
                        }
                        if ((i4 & 16) != 0) {
                            jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                            i5 &= -57345;
                        }
                        if ((32 & i4) != 0) {
                            jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 12) & 14);
                            i5 = (-458753) & i5;
                        }
                        if (i8 != 0) {
                            borderStroke2 = null;
                        }
                        if (i10 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        } else {
                            fM23553h = f4;
                        }
                        if (i12 != 0) {
                            mutableInteractionSource2 = null;
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                        f4 = fM23553h;
                        modifier3 = modifier2;
                        shape2 = shapeM18089a;
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1560876237, i5, -1, "androidx.compose.material.Surface (Surface.kt:218)");
                    }
                    final float fM23553h9 = C1840Dp.m23553h(((C1840Dp) composerMo14944y.mo14900C(ElevationOverlayKt.m9637c())).getValue() + f4);
                    final Modifier modifier19 = modifier3;
                    final Shape shape11 = shape2;
                    final long j13 = jM9420n;
                    final BorderStroke borderStroke11 = borderStroke2;
                    final float f13 = f4;
                    final MutableInteractionSource mutableInteractionSource15 = mutableInteractionSource2;
                    final boolean z11 = z3;
                    Modifier modifier110 = modifier3;
                    CompositionLocalKt.m15170c(new ProvidedValue[]{ContentColorKt.m9483a().m15383d(Color.m17822h(jM9434b)), ElevationOverlayKt.m9637c().m15383d(C1840Dp.m23551d(fM23553h9))}, ComposableLambdaKt.m16516e(2031491085, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.SurfaceKt$Surface$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m10189b(Composer composer2, int i19) {
                            if ((i19 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(2031491085, i19, -1, "androidx.compose.material.Surface.<anonymous> (Surface.kt:224)");
                            }
                            Modifier modifierM3945a = ClickableKt.m3945a(SurfaceKt.m10183g(InteractiveComponentSizeKt.m9728c(modifier19), shape11, SurfaceKt.m10184h(j13, (ElevationOverlay) composer2.mo14900C(ElevationOverlayKt.m9638d()), fM23553h9, composer2, 0), borderStroke11, f13), mutableInteractionSource15, RippleKt.m9987f(false, 0.0f, 0L, composer2, 0, 7), (24 & 4) != 0 ? true : z11, (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : null, function0);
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
                            m10189b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, ProvidedValue.f24868i | 48);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    shape3 = shape2;
                    mutableInteractionSource3 = mutableInteractionSource2;
                    modifier4 = modifier110;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i18 != 0) {
                            z3 = true;
                        } else {
                            z3 = z2;
                        }
                        if (i6 != 0) {
                            shapeM18089a = RectangleShapeKt.m18089a();
                        } else {
                            shapeM18089a = shape;
                        }
                        if ((i4 & 16) != 0) {
                            jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                            i5 &= -57345;
                        }
                        if ((32 & i4) != 0) {
                            jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 12) & 14);
                            i5 = (-458753) & i5;
                        }
                        if (i8 != 0) {
                            borderStroke2 = null;
                        }
                        if (i10 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        } else {
                            fM23553h = f4;
                        }
                        if (i12 != 0) {
                            mutableInteractionSource2 = null;
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                        f4 = fM23553h;
                        modifier3 = modifier2;
                        shape2 = shapeM18089a;
                    } else {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i18 != 0) {
                            z3 = true;
                        } else {
                            z3 = z2;
                        }
                        if (i6 != 0) {
                            shapeM18089a = RectangleShapeKt.m18089a();
                        } else {
                            shapeM18089a = shape;
                        }
                        if ((i4 & 16) != 0) {
                            jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                            i5 &= -57345;
                        }
                        if ((32 & i4) != 0) {
                            jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 12) & 14);
                            i5 = (-458753) & i5;
                        }
                        if (i8 != 0) {
                            borderStroke2 = null;
                        }
                        if (i10 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        } else {
                            fM23553h = f4;
                        }
                        if (i12 != 0) {
                            mutableInteractionSource2 = null;
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                        f4 = fM23553h;
                        modifier3 = modifier2;
                        shape2 = shapeM18089a;
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1560876237, i5, -1, "androidx.compose.material.Surface (Surface.kt:218)");
                    }
                    final float fM23553h10 = C1840Dp.m23553h(((C1840Dp) composerMo14944y.mo14900C(ElevationOverlayKt.m9637c())).getValue() + f4);
                    final Modifier modifier111 = modifier3;
                    final Shape shape12 = shape2;
                    final long j14 = jM9420n;
                    final BorderStroke borderStroke12 = borderStroke2;
                    final float f14 = f4;
                    final MutableInteractionSource mutableInteractionSource16 = mutableInteractionSource2;
                    final boolean z12 = z3;
                    Modifier modifier112 = modifier3;
                    CompositionLocalKt.m15170c(new ProvidedValue[]{ContentColorKt.m9483a().m15383d(Color.m17822h(jM9434b)), ElevationOverlayKt.m9637c().m15383d(C1840Dp.m23551d(fM23553h10))}, ComposableLambdaKt.m16516e(2031491085, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.SurfaceKt$Surface$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m10189b(Composer composer2, int i19) {
                            if ((i19 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(2031491085, i19, -1, "androidx.compose.material.Surface.<anonymous> (Surface.kt:224)");
                            }
                            Modifier modifierM3945a = ClickableKt.m3945a(SurfaceKt.m10183g(InteractiveComponentSizeKt.m9728c(modifier111), shape12, SurfaceKt.m10184h(j14, (ElevationOverlay) composer2.mo14900C(ElevationOverlayKt.m9638d()), fM23553h10, composer2, 0), borderStroke12, f14), mutableInteractionSource16, RippleKt.m9987f(false, 0.0f, 0L, composer2, 0, 7), (24 & 4) != 0 ? true : z12, (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : null, function0);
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
                            m10189b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, ProvidedValue.f24868i | 48);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    shape3 = shape2;
                    mutableInteractionSource3 = mutableInteractionSource2;
                    modifier4 = modifier112;
                }
                j5 = jM9420n;
                borderStroke3 = borderStroke2;
                f5 = f4;
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final MutableInteractionSource mutableInteractionSource17 = mutableInteractionSource3;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.SurfaceKt$Surface$4
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m10190b(Composer composer2, int i19) {
                            SurfaceKt.m10178b(function0, modifier4, z3, shape3, j5, jM9434b, borderStroke3, f5, mutableInteractionSource17, function2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m10190b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= DriveFile.MODE_READ_WRITE;
            if ((i5 & 306783379) == 306783378) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i17 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i18 != 0) {
                        z3 = true;
                    } else {
                        z3 = z2;
                    }
                    if (i6 != 0) {
                        shapeM18089a = RectangleShapeKt.m18089a();
                    } else {
                        shapeM18089a = shape;
                    }
                    if ((i4 & 16) != 0) {
                        jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                        i5 &= -57345;
                    }
                    if ((32 & i4) != 0) {
                        jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 12) & 14);
                        i5 = (-458753) & i5;
                    }
                    if (i8 != 0) {
                        borderStroke2 = null;
                    }
                    if (i10 != 0) {
                        fM23553h = C1840Dp.m23553h(0);
                    } else {
                        fM23553h = f4;
                    }
                    if (i12 != 0) {
                        mutableInteractionSource2 = null;
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                    f4 = fM23553h;
                    modifier3 = modifier2;
                    shape2 = shapeM18089a;
                } else {
                    if (i17 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i18 != 0) {
                        z3 = true;
                    } else {
                        z3 = z2;
                    }
                    if (i6 != 0) {
                        shapeM18089a = RectangleShapeKt.m18089a();
                    } else {
                        shapeM18089a = shape;
                    }
                    if ((i4 & 16) != 0) {
                        jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                        i5 &= -57345;
                    }
                    if ((32 & i4) != 0) {
                        jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 12) & 14);
                        i5 = (-458753) & i5;
                    }
                    if (i8 != 0) {
                        borderStroke2 = null;
                    }
                    if (i10 != 0) {
                        fM23553h = C1840Dp.m23553h(0);
                    } else {
                        fM23553h = f4;
                    }
                    if (i12 != 0) {
                        mutableInteractionSource2 = null;
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                    f4 = fM23553h;
                    modifier3 = modifier2;
                    shape2 = shapeM18089a;
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1560876237, i5, -1, "androidx.compose.material.Surface (Surface.kt:218)");
                }
                final float fM23553h11 = C1840Dp.m23553h(((C1840Dp) composerMo14944y.mo14900C(ElevationOverlayKt.m9637c())).getValue() + f4);
                final Modifier modifier113 = modifier3;
                final Shape shape13 = shape2;
                final long j15 = jM9420n;
                final BorderStroke borderStroke13 = borderStroke2;
                final float f15 = f4;
                final MutableInteractionSource mutableInteractionSource18 = mutableInteractionSource2;
                final boolean z13 = z3;
                Modifier modifier114 = modifier3;
                CompositionLocalKt.m15170c(new ProvidedValue[]{ContentColorKt.m9483a().m15383d(Color.m17822h(jM9434b)), ElevationOverlayKt.m9637c().m15383d(C1840Dp.m23551d(fM23553h11))}, ComposableLambdaKt.m16516e(2031491085, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.SurfaceKt$Surface$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m10189b(Composer composer2, int i19) {
                        if ((i19 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(2031491085, i19, -1, "androidx.compose.material.Surface.<anonymous> (Surface.kt:224)");
                        }
                        Modifier modifierM3945a = ClickableKt.m3945a(SurfaceKt.m10183g(InteractiveComponentSizeKt.m9728c(modifier113), shape13, SurfaceKt.m10184h(j15, (ElevationOverlay) composer2.mo14900C(ElevationOverlayKt.m9638d()), fM23553h11, composer2, 0), borderStroke13, f15), mutableInteractionSource18, RippleKt.m9987f(false, 0.0f, 0L, composer2, 0, 7), (24 & 4) != 0 ? true : z13, (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : null, function0);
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
                        m10189b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, ProvidedValue.f24868i | 48);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                shape3 = shape2;
                mutableInteractionSource3 = mutableInteractionSource2;
                modifier4 = modifier114;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i17 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i18 != 0) {
                        z3 = true;
                    } else {
                        z3 = z2;
                    }
                    if (i6 != 0) {
                        shapeM18089a = RectangleShapeKt.m18089a();
                    } else {
                        shapeM18089a = shape;
                    }
                    if ((i4 & 16) != 0) {
                        jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                        i5 &= -57345;
                    }
                    if ((32 & i4) != 0) {
                        jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 12) & 14);
                        i5 = (-458753) & i5;
                    }
                    if (i8 != 0) {
                        borderStroke2 = null;
                    }
                    if (i10 != 0) {
                        fM23553h = C1840Dp.m23553h(0);
                    } else {
                        fM23553h = f4;
                    }
                    if (i12 != 0) {
                        mutableInteractionSource2 = null;
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                    f4 = fM23553h;
                    modifier3 = modifier2;
                    shape2 = shapeM18089a;
                } else {
                    if (i17 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i18 != 0) {
                        z3 = true;
                    } else {
                        z3 = z2;
                    }
                    if (i6 != 0) {
                        shapeM18089a = RectangleShapeKt.m18089a();
                    } else {
                        shapeM18089a = shape;
                    }
                    if ((i4 & 16) != 0) {
                        jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                        i5 &= -57345;
                    }
                    if ((32 & i4) != 0) {
                        jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 12) & 14);
                        i5 = (-458753) & i5;
                    }
                    if (i8 != 0) {
                        borderStroke2 = null;
                    }
                    if (i10 != 0) {
                        fM23553h = C1840Dp.m23553h(0);
                    } else {
                        fM23553h = f4;
                    }
                    if (i12 != 0) {
                        mutableInteractionSource2 = null;
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                    f4 = fM23553h;
                    modifier3 = modifier2;
                    shape2 = shapeM18089a;
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1560876237, i5, -1, "androidx.compose.material.Surface (Surface.kt:218)");
                }
                final float fM23553h12 = C1840Dp.m23553h(((C1840Dp) composerMo14944y.mo14900C(ElevationOverlayKt.m9637c())).getValue() + f4);
                final Modifier modifier115 = modifier3;
                final Shape shape14 = shape2;
                final long j16 = jM9420n;
                final BorderStroke borderStroke14 = borderStroke2;
                final float f16 = f4;
                final MutableInteractionSource mutableInteractionSource19 = mutableInteractionSource2;
                final boolean z14 = z3;
                Modifier modifier116 = modifier3;
                CompositionLocalKt.m15170c(new ProvidedValue[]{ContentColorKt.m9483a().m15383d(Color.m17822h(jM9434b)), ElevationOverlayKt.m9637c().m15383d(C1840Dp.m23551d(fM23553h12))}, ComposableLambdaKt.m16516e(2031491085, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.SurfaceKt$Surface$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m10189b(Composer composer2, int i19) {
                        if ((i19 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(2031491085, i19, -1, "androidx.compose.material.Surface.<anonymous> (Surface.kt:224)");
                        }
                        Modifier modifierM3945a = ClickableKt.m3945a(SurfaceKt.m10183g(InteractiveComponentSizeKt.m9728c(modifier115), shape14, SurfaceKt.m10184h(j16, (ElevationOverlay) composer2.mo14900C(ElevationOverlayKt.m9638d()), fM23553h12, composer2, 0), borderStroke14, f16), mutableInteractionSource19, RippleKt.m9987f(false, 0.0f, 0L, composer2, 0, 7), (24 & 4) != 0 ? true : z14, (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : null, function0);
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
                        m10189b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, ProvidedValue.f24868i | 48);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                shape3 = shape2;
                mutableInteractionSource3 = mutableInteractionSource2;
                modifier4 = modifier116;
            }
            j5 = jM9420n;
            borderStroke3 = borderStroke2;
            f5 = f4;
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final MutableInteractionSource mutableInteractionSource110 = mutableInteractionSource3;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.SurfaceKt$Surface$4
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m10190b(Composer composer2, int i19) {
                        SurfaceKt.m10178b(function0, modifier4, z3, shape3, j5, jM9434b, borderStroke3, f5, mutableInteractionSource110, function2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m10190b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 3072;
        if ((i3 & 24576) == 0) {
            jM9420n = j3;
            if ((i4 & 16) == 0) {
                i16 = Segment.SIZE;
            } else {
                i16 = Segment.SIZE;
            }
            i5 |= i16;
        } else {
            jM9420n = j3;
        }
        if ((196608 & i3) == 0) {
            jM9434b = j4;
            if ((i4 & 32) == 0) {
                i15 = 65536;
            } else {
                i15 = 65536;
            }
            i5 |= i15;
        } else {
            jM9434b = j4;
        }
        i8 = i4 & 64;
        if (i8 != 0) {
            i5 |= 1572864;
            borderStroke2 = borderStroke;
        } else {
            borderStroke2 = borderStroke;
            if ((i3 & 1572864) == 0) {
                if (composerMo14944y.mo14935p(borderStroke2)) {
                    i9 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                } else {
                    i9 = 524288;
                }
                i5 |= i9;
            }
        }
        i10 = 128 & i4;
        if (i10 != 0) {
            i5 |= 12582912;
            f4 = f3;
        } else {
            f4 = f3;
            if ((i3 & 12582912) == 0) {
                if (composerMo14944y.mo14939t(f4)) {
                    i11 = 8388608;
                } else {
                    i11 = 4194304;
                }
                i5 |= i11;
            }
        }
        i12 = 256 & i4;
        if (i12 != 0) {
            i5 |= 100663296;
        } else if ((i3 & 100663296) == 0) {
            if (composerMo14944y.mo14935p(mutableInteractionSource)) {
                i13 = 67108864;
            } else {
                i13 = 33554432;
            }
            i5 |= i13;
        }
        if ((i4 & 512) != 0) {
            if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                if (composerMo14944y.mo14911N(function2)) {
                    i14 = DriveFile.MODE_WRITE_ONLY;
                } else {
                    i14 = DriveFile.MODE_READ_ONLY;
                }
                i5 |= i14;
            }
            if ((i5 & 306783379) == 306783378) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i17 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i18 != 0) {
                        z3 = true;
                    } else {
                        z3 = z2;
                    }
                    if (i6 != 0) {
                        shapeM18089a = RectangleShapeKt.m18089a();
                    } else {
                        shapeM18089a = shape;
                    }
                    if ((i4 & 16) != 0) {
                        jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                        i5 &= -57345;
                    }
                    if ((32 & i4) != 0) {
                        jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 12) & 14);
                        i5 = (-458753) & i5;
                    }
                    if (i8 != 0) {
                        borderStroke2 = null;
                    }
                    if (i10 != 0) {
                        fM23553h = C1840Dp.m23553h(0);
                    } else {
                        fM23553h = f4;
                    }
                    if (i12 != 0) {
                        mutableInteractionSource2 = null;
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                    f4 = fM23553h;
                    modifier3 = modifier2;
                    shape2 = shapeM18089a;
                } else {
                    if (i17 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i18 != 0) {
                        z3 = true;
                    } else {
                        z3 = z2;
                    }
                    if (i6 != 0) {
                        shapeM18089a = RectangleShapeKt.m18089a();
                    } else {
                        shapeM18089a = shape;
                    }
                    if ((i4 & 16) != 0) {
                        jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                        i5 &= -57345;
                    }
                    if ((32 & i4) != 0) {
                        jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 12) & 14);
                        i5 = (-458753) & i5;
                    }
                    if (i8 != 0) {
                        borderStroke2 = null;
                    }
                    if (i10 != 0) {
                        fM23553h = C1840Dp.m23553h(0);
                    } else {
                        fM23553h = f4;
                    }
                    if (i12 != 0) {
                        mutableInteractionSource2 = null;
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                    f4 = fM23553h;
                    modifier3 = modifier2;
                    shape2 = shapeM18089a;
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1560876237, i5, -1, "androidx.compose.material.Surface (Surface.kt:218)");
                }
                final float fM23553h13 = C1840Dp.m23553h(((C1840Dp) composerMo14944y.mo14900C(ElevationOverlayKt.m9637c())).getValue() + f4);
                final Modifier modifier117 = modifier3;
                final Shape shape15 = shape2;
                final long j17 = jM9420n;
                final BorderStroke borderStroke15 = borderStroke2;
                final float f17 = f4;
                final MutableInteractionSource mutableInteractionSource111 = mutableInteractionSource2;
                final boolean z15 = z3;
                Modifier modifier118 = modifier3;
                CompositionLocalKt.m15170c(new ProvidedValue[]{ContentColorKt.m9483a().m15383d(Color.m17822h(jM9434b)), ElevationOverlayKt.m9637c().m15383d(C1840Dp.m23551d(fM23553h13))}, ComposableLambdaKt.m16516e(2031491085, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.SurfaceKt$Surface$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m10189b(Composer composer2, int i19) {
                        if ((i19 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(2031491085, i19, -1, "androidx.compose.material.Surface.<anonymous> (Surface.kt:224)");
                        }
                        Modifier modifierM3945a = ClickableKt.m3945a(SurfaceKt.m10183g(InteractiveComponentSizeKt.m9728c(modifier117), shape15, SurfaceKt.m10184h(j17, (ElevationOverlay) composer2.mo14900C(ElevationOverlayKt.m9638d()), fM23553h13, composer2, 0), borderStroke15, f17), mutableInteractionSource111, RippleKt.m9987f(false, 0.0f, 0L, composer2, 0, 7), (24 & 4) != 0 ? true : z15, (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : null, function0);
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
                        m10189b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, ProvidedValue.f24868i | 48);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                shape3 = shape2;
                mutableInteractionSource3 = mutableInteractionSource2;
                modifier4 = modifier118;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i17 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i18 != 0) {
                        z3 = true;
                    } else {
                        z3 = z2;
                    }
                    if (i6 != 0) {
                        shapeM18089a = RectangleShapeKt.m18089a();
                    } else {
                        shapeM18089a = shape;
                    }
                    if ((i4 & 16) != 0) {
                        jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                        i5 &= -57345;
                    }
                    if ((32 & i4) != 0) {
                        jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 12) & 14);
                        i5 = (-458753) & i5;
                    }
                    if (i8 != 0) {
                        borderStroke2 = null;
                    }
                    if (i10 != 0) {
                        fM23553h = C1840Dp.m23553h(0);
                    } else {
                        fM23553h = f4;
                    }
                    if (i12 != 0) {
                        mutableInteractionSource2 = null;
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                    f4 = fM23553h;
                    modifier3 = modifier2;
                    shape2 = shapeM18089a;
                } else {
                    if (i17 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i18 != 0) {
                        z3 = true;
                    } else {
                        z3 = z2;
                    }
                    if (i6 != 0) {
                        shapeM18089a = RectangleShapeKt.m18089a();
                    } else {
                        shapeM18089a = shape;
                    }
                    if ((i4 & 16) != 0) {
                        jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                        i5 &= -57345;
                    }
                    if ((32 & i4) != 0) {
                        jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 12) & 14);
                        i5 = (-458753) & i5;
                    }
                    if (i8 != 0) {
                        borderStroke2 = null;
                    }
                    if (i10 != 0) {
                        fM23553h = C1840Dp.m23553h(0);
                    } else {
                        fM23553h = f4;
                    }
                    if (i12 != 0) {
                        mutableInteractionSource2 = null;
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                    f4 = fM23553h;
                    modifier3 = modifier2;
                    shape2 = shapeM18089a;
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1560876237, i5, -1, "androidx.compose.material.Surface (Surface.kt:218)");
                }
                final float fM23553h14 = C1840Dp.m23553h(((C1840Dp) composerMo14944y.mo14900C(ElevationOverlayKt.m9637c())).getValue() + f4);
                final Modifier modifier119 = modifier3;
                final Shape shape16 = shape2;
                final long j18 = jM9420n;
                final BorderStroke borderStroke16 = borderStroke2;
                final float f18 = f4;
                final MutableInteractionSource mutableInteractionSource112 = mutableInteractionSource2;
                final boolean z16 = z3;
                Modifier modifier1110 = modifier3;
                CompositionLocalKt.m15170c(new ProvidedValue[]{ContentColorKt.m9483a().m15383d(Color.m17822h(jM9434b)), ElevationOverlayKt.m9637c().m15383d(C1840Dp.m23551d(fM23553h14))}, ComposableLambdaKt.m16516e(2031491085, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.SurfaceKt$Surface$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m10189b(Composer composer2, int i19) {
                        if ((i19 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(2031491085, i19, -1, "androidx.compose.material.Surface.<anonymous> (Surface.kt:224)");
                        }
                        Modifier modifierM3945a = ClickableKt.m3945a(SurfaceKt.m10183g(InteractiveComponentSizeKt.m9728c(modifier119), shape16, SurfaceKt.m10184h(j18, (ElevationOverlay) composer2.mo14900C(ElevationOverlayKt.m9638d()), fM23553h14, composer2, 0), borderStroke16, f18), mutableInteractionSource112, RippleKt.m9987f(false, 0.0f, 0L, composer2, 0, 7), (24 & 4) != 0 ? true : z16, (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : null, function0);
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
                        m10189b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, ProvidedValue.f24868i | 48);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                shape3 = shape2;
                mutableInteractionSource3 = mutableInteractionSource2;
                modifier4 = modifier1110;
            }
            j5 = jM9420n;
            borderStroke3 = borderStroke2;
            f5 = f4;
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final MutableInteractionSource mutableInteractionSource113 = mutableInteractionSource3;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.SurfaceKt$Surface$4
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m10190b(Composer composer2, int i19) {
                        SurfaceKt.m10178b(function0, modifier4, z3, shape3, j5, jM9434b, borderStroke3, f5, mutableInteractionSource113, function2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m10190b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= DriveFile.MODE_READ_WRITE;
        if ((i5 & 306783379) == 306783378) {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i17 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if (i18 != 0) {
                    z3 = true;
                } else {
                    z3 = z2;
                }
                if (i6 != 0) {
                    shapeM18089a = RectangleShapeKt.m18089a();
                } else {
                    shapeM18089a = shape;
                }
                if ((i4 & 16) != 0) {
                    jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                    i5 &= -57345;
                }
                if ((32 & i4) != 0) {
                    jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 12) & 14);
                    i5 = (-458753) & i5;
                }
                if (i8 != 0) {
                    borderStroke2 = null;
                }
                if (i10 != 0) {
                    fM23553h = C1840Dp.m23553h(0);
                } else {
                    fM23553h = f4;
                }
                if (i12 != 0) {
                    mutableInteractionSource2 = null;
                } else {
                    mutableInteractionSource2 = mutableInteractionSource;
                }
                f4 = fM23553h;
                modifier3 = modifier2;
                shape2 = shapeM18089a;
            } else {
                if (i17 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if (i18 != 0) {
                    z3 = true;
                } else {
                    z3 = z2;
                }
                if (i6 != 0) {
                    shapeM18089a = RectangleShapeKt.m18089a();
                } else {
                    shapeM18089a = shape;
                }
                if ((i4 & 16) != 0) {
                    jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                    i5 &= -57345;
                }
                if ((32 & i4) != 0) {
                    jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 12) & 14);
                    i5 = (-458753) & i5;
                }
                if (i8 != 0) {
                    borderStroke2 = null;
                }
                if (i10 != 0) {
                    fM23553h = C1840Dp.m23553h(0);
                } else {
                    fM23553h = f4;
                }
                if (i12 != 0) {
                    mutableInteractionSource2 = null;
                } else {
                    mutableInteractionSource2 = mutableInteractionSource;
                }
                f4 = fM23553h;
                modifier3 = modifier2;
                shape2 = shapeM18089a;
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(1560876237, i5, -1, "androidx.compose.material.Surface (Surface.kt:218)");
            }
            final float fM23553h15 = C1840Dp.m23553h(((C1840Dp) composerMo14944y.mo14900C(ElevationOverlayKt.m9637c())).getValue() + f4);
            final Modifier modifier1111 = modifier3;
            final Shape shape17 = shape2;
            final long j19 = jM9420n;
            final BorderStroke borderStroke17 = borderStroke2;
            final float f19 = f4;
            final MutableInteractionSource mutableInteractionSource114 = mutableInteractionSource2;
            final boolean z17 = z3;
            Modifier modifier1112 = modifier3;
            CompositionLocalKt.m15170c(new ProvidedValue[]{ContentColorKt.m9483a().m15383d(Color.m17822h(jM9434b)), ElevationOverlayKt.m9637c().m15383d(C1840Dp.m23551d(fM23553h15))}, ComposableLambdaKt.m16516e(2031491085, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.SurfaceKt$Surface$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m10189b(Composer composer2, int i19) {
                    if ((i19 & 3) == 2 && composer2.mo14921b()) {
                        composer2.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(2031491085, i19, -1, "androidx.compose.material.Surface.<anonymous> (Surface.kt:224)");
                    }
                    Modifier modifierM3945a = ClickableKt.m3945a(SurfaceKt.m10183g(InteractiveComponentSizeKt.m9728c(modifier1111), shape17, SurfaceKt.m10184h(j19, (ElevationOverlay) composer2.mo14900C(ElevationOverlayKt.m9638d()), fM23553h15, composer2, 0), borderStroke17, f19), mutableInteractionSource114, RippleKt.m9987f(false, 0.0f, 0L, composer2, 0, 7), (24 & 4) != 0 ? true : z17, (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : null, function0);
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
                    m10189b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54), composerMo14944y, ProvidedValue.f24868i | 48);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            shape3 = shape2;
            mutableInteractionSource3 = mutableInteractionSource2;
            modifier4 = modifier1112;
        } else {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i17 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if (i18 != 0) {
                    z3 = true;
                } else {
                    z3 = z2;
                }
                if (i6 != 0) {
                    shapeM18089a = RectangleShapeKt.m18089a();
                } else {
                    shapeM18089a = shape;
                }
                if ((i4 & 16) != 0) {
                    jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                    i5 &= -57345;
                }
                if ((32 & i4) != 0) {
                    jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 12) & 14);
                    i5 = (-458753) & i5;
                }
                if (i8 != 0) {
                    borderStroke2 = null;
                }
                if (i10 != 0) {
                    fM23553h = C1840Dp.m23553h(0);
                } else {
                    fM23553h = f4;
                }
                if (i12 != 0) {
                    mutableInteractionSource2 = null;
                } else {
                    mutableInteractionSource2 = mutableInteractionSource;
                }
                f4 = fM23553h;
                modifier3 = modifier2;
                shape2 = shapeM18089a;
            } else {
                if (i17 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if (i18 != 0) {
                    z3 = true;
                } else {
                    z3 = z2;
                }
                if (i6 != 0) {
                    shapeM18089a = RectangleShapeKt.m18089a();
                } else {
                    shapeM18089a = shape;
                }
                if ((i4 & 16) != 0) {
                    jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                    i5 &= -57345;
                }
                if ((32 & i4) != 0) {
                    jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 12) & 14);
                    i5 = (-458753) & i5;
                }
                if (i8 != 0) {
                    borderStroke2 = null;
                }
                if (i10 != 0) {
                    fM23553h = C1840Dp.m23553h(0);
                } else {
                    fM23553h = f4;
                }
                if (i12 != 0) {
                    mutableInteractionSource2 = null;
                } else {
                    mutableInteractionSource2 = mutableInteractionSource;
                }
                f4 = fM23553h;
                modifier3 = modifier2;
                shape2 = shapeM18089a;
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(1560876237, i5, -1, "androidx.compose.material.Surface (Surface.kt:218)");
            }
            final float fM23553h16 = C1840Dp.m23553h(((C1840Dp) composerMo14944y.mo14900C(ElevationOverlayKt.m9637c())).getValue() + f4);
            final Modifier modifier1113 = modifier3;
            final Shape shape18 = shape2;
            final long j110 = jM9420n;
            final BorderStroke borderStroke18 = borderStroke2;
            final float f110 = f4;
            final MutableInteractionSource mutableInteractionSource115 = mutableInteractionSource2;
            final boolean z18 = z3;
            Modifier modifier1114 = modifier3;
            CompositionLocalKt.m15170c(new ProvidedValue[]{ContentColorKt.m9483a().m15383d(Color.m17822h(jM9434b)), ElevationOverlayKt.m9637c().m15383d(C1840Dp.m23551d(fM23553h16))}, ComposableLambdaKt.m16516e(2031491085, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.SurfaceKt$Surface$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m10189b(Composer composer2, int i19) {
                    if ((i19 & 3) == 2 && composer2.mo14921b()) {
                        composer2.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(2031491085, i19, -1, "androidx.compose.material.Surface.<anonymous> (Surface.kt:224)");
                    }
                    Modifier modifierM3945a = ClickableKt.m3945a(SurfaceKt.m10183g(InteractiveComponentSizeKt.m9728c(modifier1113), shape18, SurfaceKt.m10184h(j110, (ElevationOverlay) composer2.mo14900C(ElevationOverlayKt.m9638d()), fM23553h16, composer2, 0), borderStroke18, f110), mutableInteractionSource115, RippleKt.m9987f(false, 0.0f, 0L, composer2, 0, 7), (24 & 4) != 0 ? true : z18, (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : null, function0);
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
                    m10189b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54), composerMo14944y, ProvidedValue.f24868i | 48);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            shape3 = shape2;
            mutableInteractionSource3 = mutableInteractionSource2;
            modifier4 = modifier1114;
        }
        j5 = jM9420n;
        borderStroke3 = borderStroke2;
        f5 = f4;
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            final MutableInteractionSource mutableInteractionSource116 = mutableInteractionSource3;
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.SurfaceKt$Surface$4
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m10190b(Composer composer2, int i19) {
                    SurfaceKt.m10178b(function0, modifier4, z3, shape3, j5, jM9434b, borderStroke3, f5, mutableInteractionSource116, function2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m10190b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x012a  */
    /* JADX WARN: Code duplicated, block: B:103:0x0130  */
    /* JADX WARN: Code duplicated, block: B:105:0x0136  */
    /* JADX WARN: Code duplicated, block: B:106:0x0139  */
    /* JADX WARN: Code duplicated, block: B:110:0x0140  */
    /* JADX WARN: Code duplicated, block: B:111:0x0148  */
    /* JADX WARN: Code duplicated, block: B:113:0x014f  */
    /* JADX WARN: Code duplicated, block: B:115:0x0155  */
    /* JADX WARN: Code duplicated, block: B:116:0x0158  */
    /* JADX WARN: Code duplicated, block: B:118:0x015f  */
    /* JADX WARN: Code duplicated, block: B:121:0x016b  */
    /* JADX WARN: Code duplicated, block: B:127:0x0188  */
    /* JADX WARN: Code duplicated, block: B:129:0x0196  */
    /* JADX WARN: Code duplicated, block: B:140:0x01b8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:141:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:142:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:144:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:145:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:147:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:150:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:151:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:154:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:155:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:158:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:160:0x0202  */
    /* JADX WARN: Code duplicated, block: B:161:0x0209  */
    /* JADX WARN: Code duplicated, block: B:163:0x020d  */
    /* JADX WARN: Code duplicated, block: B:164:0x0216  */
    /* JADX WARN: Code duplicated, block: B:167:0x0227  */
    /* JADX WARN: Code duplicated, block: B:170:0x0297  */
    /* JADX WARN: Code duplicated, block: B:174:0x02a7  */
    /* JADX WARN: Code duplicated, block: B:176:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x0071  */
    /* JADX WARN: Code duplicated, block: B:38:0x0076  */
    /* JADX WARN: Code duplicated, block: B:40:0x007a  */
    /* JADX WARN: Code duplicated, block: B:42:0x0082  */
    /* JADX WARN: Code duplicated, block: B:43:0x0085  */
    /* JADX WARN: Code duplicated, block: B:47:0x008c  */
    /* JADX WARN: Code duplicated, block: B:49:0x0091  */
    /* JADX WARN: Code duplicated, block: B:51:0x0095  */
    /* JADX WARN: Code duplicated, block: B:53:0x009d  */
    /* JADX WARN: Code duplicated, block: B:54:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:58:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:60:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:65:0x00be  */
    /* JADX WARN: Code duplicated, block: B:68:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:70:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:73:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:75:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:78:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:80:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:82:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:84:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:85:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:89:0x0105  */
    /* JADX WARN: Code duplicated, block: B:90:0x010a  */
    /* JADX WARN: Code duplicated, block: B:92:0x0110  */
    /* JADX WARN: Code duplicated, block: B:94:0x0116  */
    /* JADX WARN: Code duplicated, block: B:95:0x0119  */
    /* JADX WARN: Code duplicated, block: B:99:0x0123  */
    /* JADX INFO: renamed from: c */
    public static final void m10179c(final boolean z2, final Function0 function0, Modifier modifier, boolean z3, Shape shape, long j3, long j4, BorderStroke borderStroke, float f3, MutableInteractionSource mutableInteractionSource, final Function2 function2, Composer composer, final int i3, final int i4, final int i5) {
        int i6;
        Modifier modifier2;
        int i7;
        int i8;
        int i9;
        Shape shapeM18089a;
        int i10;
        int i11;
        BorderStroke borderStroke2;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        Modifier modifier3;
        boolean z4;
        long jM9420n;
        long jM9434b;
        float fM23553h;
        float f4;
        boolean z5;
        int i19;
        long j5;
        MutableInteractionSource mutableInteractionSource2;
        final Modifier modifier4;
        final float f5;
        final long j6;
        final Shape shape2;
        final boolean z6;
        long j7;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        int i20;
        int i21;
        Composer composerMo14944y = composer.mo14944y(262027249);
        if ((i5 & 1) != 0) {
            i6 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i6 = (composerMo14944y.mo14938s(z2) ? 4 : 2) | i3;
        } else {
            i6 = i3;
        }
        if ((i5 & 2) != 0) {
            i6 |= 48;
        } else if ((i3 & 48) == 0) {
            i6 |= composerMo14944y.mo14911N(function0) ? 32 : 16;
        }
        int i22 = i5 & 4;
        if (i22 == 0) {
            if ((i3 & 384) == 0) {
                modifier2 = modifier;
                i6 |= composerMo14944y.mo14935p(modifier2) ? 256 : 128;
            }
            i7 = i5 & 8;
            if (i7 != 0) {
                if ((i3 & 3072) == 0) {
                    if (composerMo14944y.mo14938s(z3)) {
                        i8 = C13781a.f101803n;
                    } else {
                        i8 = 1024;
                    }
                    i6 |= i8;
                }
                i9 = 16 & i5;
                if (i9 != 0) {
                    if ((i3 & 24576) == 0) {
                        shapeM18089a = shape;
                        if (composerMo14944y.mo14935p(shapeM18089a)) {
                            i10 = Http2.INITIAL_MAX_FRAME_SIZE;
                        } else {
                            i10 = Segment.SIZE;
                        }
                        i6 |= i10;
                    }
                    if ((i3 & 196608) != 0) {
                        if ((i5 & 32) == 0 || !composerMo14944y.mo14941v(j3)) {
                            i21 = 65536;
                        } else {
                            i21 = 131072;
                        }
                        i6 |= i21;
                    }
                    if ((i3 & 1572864) != 0) {
                        if ((i5 & 64) == 0 || !composerMo14944y.mo14941v(j4)) {
                            i20 = 524288;
                        } else {
                            i20 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                        }
                        i6 |= i20;
                    }
                    i11 = 128 & i5;
                    if (i11 != 0) {
                        i6 |= 12582912;
                        borderStroke2 = borderStroke;
                    } else {
                        borderStroke2 = borderStroke;
                        if ((i3 & 12582912) == 0) {
                            if (composerMo14944y.mo14935p(borderStroke2)) {
                                i12 = 8388608;
                            } else {
                                i12 = 4194304;
                            }
                            i6 |= i12;
                        }
                    }
                    i13 = 256 & i5;
                    if (i13 != 0) {
                        i6 |= 100663296;
                    } else if ((i3 & 100663296) == 0) {
                        if (composerMo14944y.mo14939t(f3)) {
                            i14 = 67108864;
                        } else {
                            i14 = 33554432;
                        }
                        i6 |= i14;
                    }
                    i15 = i5 & 512;
                    if (i15 != 0) {
                        i6 |= DriveFile.MODE_READ_WRITE;
                    } else if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                        if (composerMo14944y.mo14935p(mutableInteractionSource)) {
                            i16 = DriveFile.MODE_WRITE_ONLY;
                        } else {
                            i16 = DriveFile.MODE_READ_ONLY;
                        }
                        i6 |= i16;
                    }
                    if ((1024 & i5) != 0) {
                        i17 = i4 | 6;
                    } else if ((i4 & 6) == 0) {
                        if (composerMo14944y.mo14911N(function2)) {
                            i18 = 4;
                        } else {
                            i18 = 2;
                        }
                        i17 = i4 | i18;
                    } else {
                        i17 = i4;
                    }
                    if ((i6 & 306783379) != 306783378 && (i17 & 3) == 2 && composerMo14944y.mo14921b()) {
                        composerMo14944y.mo14930k();
                        z6 = z3;
                        j6 = j3;
                        mutableInteractionSource2 = mutableInteractionSource;
                        shape2 = shapeM18089a;
                        modifier4 = modifier2;
                        j7 = j4;
                        f5 = f3;
                    } else {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0 || composerMo14944y.mo14931l()) {
                            if (i22 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i7 != 0) {
                                z4 = true;
                            } else {
                                z4 = z3;
                            }
                            if (i9 != 0) {
                                shapeM18089a = RectangleShapeKt.m18089a();
                            }
                            if ((i5 & 32) != 0) {
                                i6 &= -458753;
                                jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                            } else {
                                jM9420n = j3;
                            }
                            if ((i5 & 64) != 0) {
                                jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i6 >> 15) & 14);
                                i6 = (-3670017) & i6;
                            } else {
                                jM9434b = j4;
                            }
                            if (i11 != 0) {
                                borderStroke2 = null;
                            }
                            if (i13 != 0) {
                                fM23553h = C1840Dp.m23553h(0);
                            } else {
                                fM23553h = f3;
                            }
                            if (i15 != 0) {
                                z5 = z4;
                                i19 = i6;
                                modifier2 = modifier3;
                                mutableInteractionSource2 = null;
                                f4 = fM23553h;
                                j5 = jM9434b;
                            } else {
                                f4 = fM23553h;
                                z5 = z4;
                                i19 = i6;
                                j5 = jM9434b;
                                modifier2 = modifier3;
                            }
                            composerMo14944y.mo14903F();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(262027249, i19, i17, "androidx.compose.material.Surface (Surface.kt:332)");
                            }
                            final float fM23553h2 = C1840Dp.m23553h(((C1840Dp) composerMo14944y.mo14900C(ElevationOverlayKt.m9637c())).getValue() + f4);
                            final Modifier modifier5 = modifier2;
                            final Shape shape3 = shapeM18089a;
                            final long j8 = jM9420n;
                            final BorderStroke borderStroke3 = borderStroke2;
                            final float f6 = f4;
                            final MutableInteractionSource mutableInteractionSource3 = mutableInteractionSource2;
                            final boolean z7 = z5;
                            boolean z8 = z5;
                            CompositionLocalKt.m15170c(new ProvidedValue[]{ContentColorKt.m9483a().m15383d(Color.m17822h(j5)), ElevationOverlayKt.m9637c().m15383d(C1840Dp.m23551d(fM23553h2))}, ComposableLambdaKt.m16516e(-1391199439, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.SurfaceKt$Surface$5
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m10191b(Composer composer2, int i23) {
                                    if ((i23 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-1391199439, i23, -1, "androidx.compose.material.Surface.<anonymous> (Surface.kt:338)");
                                    }
                                    Modifier modifierM6836b = SelectableKt.m6836b(SurfaceKt.m10183g(InteractiveComponentSizeKt.m9728c(modifier5), shape3, SurfaceKt.m10184h(j8, (ElevationOverlay) composer2.mo14900C(ElevationOverlayKt.m9638d()), fM23553h2, composer2, 0), borderStroke3, f6), z2, mutableInteractionSource3, RippleKt.m9987f(false, 0.0f, 0L, composer2, 0, 7), z7, null, function0, 16, null);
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
                                    m10191b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54), composerMo14944y, ProvidedValue.f24868i | 48);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                            modifier4 = modifier2;
                            f5 = f4;
                            j6 = jM9420n;
                            shape2 = shapeM18089a;
                            z6 = z8;
                            j7 = j5;
                        } else {
                            composerMo14944y.mo14930k();
                            if ((32 & i5) != 0) {
                                i6 &= -458753;
                            }
                            if ((i5 & 64) != 0) {
                                i6 &= -3670017;
                            }
                            z5 = z3;
                            jM9420n = j3;
                            j5 = j4;
                            f4 = f3;
                            i19 = i6;
                        }
                        mutableInteractionSource2 = mutableInteractionSource;
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(262027249, i19, i17, "androidx.compose.material.Surface (Surface.kt:332)");
                        }
                        final float fM23553h3 = C1840Dp.m23553h(((C1840Dp) composerMo14944y.mo14900C(ElevationOverlayKt.m9637c())).getValue() + f4);
                        final Modifier modifier6 = modifier2;
                        final Shape shape4 = shapeM18089a;
                        final long j9 = jM9420n;
                        final BorderStroke borderStroke4 = borderStroke2;
                        final float f7 = f4;
                        final MutableInteractionSource mutableInteractionSource4 = mutableInteractionSource2;
                        final boolean z9 = z5;
                        boolean z10 = z5;
                        CompositionLocalKt.m15170c(new ProvidedValue[]{ContentColorKt.m9483a().m15383d(Color.m17822h(j5)), ElevationOverlayKt.m9637c().m15383d(C1840Dp.m23551d(fM23553h3))}, ComposableLambdaKt.m16516e(-1391199439, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.SurfaceKt$Surface$5
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m10191b(Composer composer2, int i23) {
                                if ((i23 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1391199439, i23, -1, "androidx.compose.material.Surface.<anonymous> (Surface.kt:338)");
                                }
                                Modifier modifierM6836b = SelectableKt.m6836b(SurfaceKt.m10183g(InteractiveComponentSizeKt.m9728c(modifier6), shape4, SurfaceKt.m10184h(j9, (ElevationOverlay) composer2.mo14900C(ElevationOverlayKt.m9638d()), fM23553h3, composer2, 0), borderStroke4, f7), z2, mutableInteractionSource4, RippleKt.m9987f(false, 0.0f, 0L, composer2, 0, 7), z9, null, function0, 16, null);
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
                                m10191b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, ProvidedValue.f24868i | 48);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier4 = modifier2;
                        f5 = f4;
                        j6 = jM9420n;
                        shape2 = shapeM18089a;
                        z6 = z10;
                        j7 = j5;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        final long j10 = j7;
                        final BorderStroke borderStroke5 = borderStroke2;
                        final MutableInteractionSource mutableInteractionSource5 = mutableInteractionSource2;
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.SurfaceKt$Surface$6
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m10192b(Composer composer2, int i23) {
                                SurfaceKt.m10179c(z2, function0, modifier4, z6, shape2, j6, j10, borderStroke5, f5, mutableInteractionSource5, function2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m10192b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i6 |= 24576;
                shapeM18089a = shape;
                if ((i3 & 196608) != 0) {
                    if ((i5 & 32) == 0) {
                        i21 = 65536;
                    } else {
                        i21 = 65536;
                    }
                    i6 |= i21;
                }
                if ((i3 & 1572864) != 0) {
                    if ((i5 & 64) == 0) {
                        i20 = 524288;
                    } else {
                        i20 = 524288;
                    }
                    i6 |= i20;
                }
                i11 = 128 & i5;
                if (i11 != 0) {
                    i6 |= 12582912;
                    borderStroke2 = borderStroke;
                } else {
                    borderStroke2 = borderStroke;
                    if ((i3 & 12582912) == 0) {
                        if (composerMo14944y.mo14935p(borderStroke2)) {
                            i12 = 8388608;
                        } else {
                            i12 = 4194304;
                        }
                        i6 |= i12;
                    }
                }
                i13 = 256 & i5;
                if (i13 != 0) {
                    i6 |= 100663296;
                } else if ((i3 & 100663296) == 0) {
                    if (composerMo14944y.mo14939t(f3)) {
                        i14 = 67108864;
                    } else {
                        i14 = 33554432;
                    }
                    i6 |= i14;
                }
                i15 = i5 & 512;
                if (i15 != 0) {
                    i6 |= DriveFile.MODE_READ_WRITE;
                } else if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                    if (composerMo14944y.mo14935p(mutableInteractionSource)) {
                        i16 = DriveFile.MODE_WRITE_ONLY;
                    } else {
                        i16 = DriveFile.MODE_READ_ONLY;
                    }
                    i6 |= i16;
                }
                if ((1024 & i5) != 0) {
                    i17 = i4 | 6;
                } else if ((i4 & 6) == 0) {
                    if (composerMo14944y.mo14911N(function2)) {
                        i18 = 4;
                    } else {
                        i18 = 2;
                    }
                    i17 = i4 | i18;
                } else {
                    i17 = i4;
                }
                if ((i6 & 306783379) != 306783378) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i22 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i7 != 0) {
                            z4 = true;
                        } else {
                            z4 = z3;
                        }
                        if (i9 != 0) {
                            shapeM18089a = RectangleShapeKt.m18089a();
                        }
                        if ((i5 & 32) != 0) {
                            i6 &= -458753;
                            jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                        } else {
                            jM9420n = j3;
                        }
                        if ((i5 & 64) != 0) {
                            jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i6 >> 15) & 14);
                            i6 = (-3670017) & i6;
                        } else {
                            jM9434b = j4;
                        }
                        if (i11 != 0) {
                            borderStroke2 = null;
                        }
                        if (i13 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        } else {
                            fM23553h = f3;
                        }
                        if (i15 != 0) {
                            z5 = z4;
                            i19 = i6;
                            modifier2 = modifier3;
                            mutableInteractionSource2 = null;
                            f4 = fM23553h;
                            j5 = jM9434b;
                        } else {
                            f4 = fM23553h;
                            z5 = z4;
                            i19 = i6;
                            j5 = jM9434b;
                            modifier2 = modifier3;
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                    } else {
                        if (i22 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i7 != 0) {
                            z4 = true;
                        } else {
                            z4 = z3;
                        }
                        if (i9 != 0) {
                            shapeM18089a = RectangleShapeKt.m18089a();
                        }
                        if ((i5 & 32) != 0) {
                            i6 &= -458753;
                            jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                        } else {
                            jM9420n = j3;
                        }
                        if ((i5 & 64) != 0) {
                            jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i6 >> 15) & 14);
                            i6 = (-3670017) & i6;
                        } else {
                            jM9434b = j4;
                        }
                        if (i11 != 0) {
                            borderStroke2 = null;
                        }
                        if (i13 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        } else {
                            fM23553h = f3;
                        }
                        if (i15 != 0) {
                            z5 = z4;
                            i19 = i6;
                            modifier2 = modifier3;
                            mutableInteractionSource2 = null;
                            f4 = fM23553h;
                            j5 = jM9434b;
                        } else {
                            f4 = fM23553h;
                            z5 = z4;
                            i19 = i6;
                            j5 = jM9434b;
                            modifier2 = modifier3;
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(262027249, i19, i17, "androidx.compose.material.Surface (Surface.kt:332)");
                    }
                    final float fM23553h4 = C1840Dp.m23553h(((C1840Dp) composerMo14944y.mo14900C(ElevationOverlayKt.m9637c())).getValue() + f4);
                    final Modifier modifier7 = modifier2;
                    final Shape shape5 = shapeM18089a;
                    final long j11 = jM9420n;
                    final BorderStroke borderStroke6 = borderStroke2;
                    final float f8 = f4;
                    final MutableInteractionSource mutableInteractionSource6 = mutableInteractionSource2;
                    final boolean z11 = z5;
                    boolean z12 = z5;
                    CompositionLocalKt.m15170c(new ProvidedValue[]{ContentColorKt.m9483a().m15383d(Color.m17822h(j5)), ElevationOverlayKt.m9637c().m15383d(C1840Dp.m23551d(fM23553h4))}, ComposableLambdaKt.m16516e(-1391199439, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.SurfaceKt$Surface$5
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m10191b(Composer composer2, int i23) {
                            if ((i23 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1391199439, i23, -1, "androidx.compose.material.Surface.<anonymous> (Surface.kt:338)");
                            }
                            Modifier modifierM6836b = SelectableKt.m6836b(SurfaceKt.m10183g(InteractiveComponentSizeKt.m9728c(modifier7), shape5, SurfaceKt.m10184h(j11, (ElevationOverlay) composer2.mo14900C(ElevationOverlayKt.m9638d()), fM23553h4, composer2, 0), borderStroke6, f8), z2, mutableInteractionSource6, RippleKt.m9987f(false, 0.0f, 0L, composer2, 0, 7), z11, null, function0, 16, null);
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
                            m10191b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, ProvidedValue.f24868i | 48);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier2;
                    f5 = f4;
                    j6 = jM9420n;
                    shape2 = shapeM18089a;
                    z6 = z12;
                    j7 = j5;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i22 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i7 != 0) {
                            z4 = true;
                        } else {
                            z4 = z3;
                        }
                        if (i9 != 0) {
                            shapeM18089a = RectangleShapeKt.m18089a();
                        }
                        if ((i5 & 32) != 0) {
                            i6 &= -458753;
                            jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                        } else {
                            jM9420n = j3;
                        }
                        if ((i5 & 64) != 0) {
                            jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i6 >> 15) & 14);
                            i6 = (-3670017) & i6;
                        } else {
                            jM9434b = j4;
                        }
                        if (i11 != 0) {
                            borderStroke2 = null;
                        }
                        if (i13 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        } else {
                            fM23553h = f3;
                        }
                        if (i15 != 0) {
                            z5 = z4;
                            i19 = i6;
                            modifier2 = modifier3;
                            mutableInteractionSource2 = null;
                            f4 = fM23553h;
                            j5 = jM9434b;
                        } else {
                            f4 = fM23553h;
                            z5 = z4;
                            i19 = i6;
                            j5 = jM9434b;
                            modifier2 = modifier3;
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                    } else {
                        if (i22 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i7 != 0) {
                            z4 = true;
                        } else {
                            z4 = z3;
                        }
                        if (i9 != 0) {
                            shapeM18089a = RectangleShapeKt.m18089a();
                        }
                        if ((i5 & 32) != 0) {
                            i6 &= -458753;
                            jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                        } else {
                            jM9420n = j3;
                        }
                        if ((i5 & 64) != 0) {
                            jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i6 >> 15) & 14);
                            i6 = (-3670017) & i6;
                        } else {
                            jM9434b = j4;
                        }
                        if (i11 != 0) {
                            borderStroke2 = null;
                        }
                        if (i13 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        } else {
                            fM23553h = f3;
                        }
                        if (i15 != 0) {
                            z5 = z4;
                            i19 = i6;
                            modifier2 = modifier3;
                            mutableInteractionSource2 = null;
                            f4 = fM23553h;
                            j5 = jM9434b;
                        } else {
                            f4 = fM23553h;
                            z5 = z4;
                            i19 = i6;
                            j5 = jM9434b;
                            modifier2 = modifier3;
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(262027249, i19, i17, "androidx.compose.material.Surface (Surface.kt:332)");
                    }
                    final float fM23553h5 = C1840Dp.m23553h(((C1840Dp) composerMo14944y.mo14900C(ElevationOverlayKt.m9637c())).getValue() + f4);
                    final Modifier modifier8 = modifier2;
                    final Shape shape6 = shapeM18089a;
                    final long j12 = jM9420n;
                    final BorderStroke borderStroke7 = borderStroke2;
                    final float f9 = f4;
                    final MutableInteractionSource mutableInteractionSource7 = mutableInteractionSource2;
                    final boolean z13 = z5;
                    boolean z14 = z5;
                    CompositionLocalKt.m15170c(new ProvidedValue[]{ContentColorKt.m9483a().m15383d(Color.m17822h(j5)), ElevationOverlayKt.m9637c().m15383d(C1840Dp.m23551d(fM23553h5))}, ComposableLambdaKt.m16516e(-1391199439, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.SurfaceKt$Surface$5
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m10191b(Composer composer2, int i23) {
                            if ((i23 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1391199439, i23, -1, "androidx.compose.material.Surface.<anonymous> (Surface.kt:338)");
                            }
                            Modifier modifierM6836b = SelectableKt.m6836b(SurfaceKt.m10183g(InteractiveComponentSizeKt.m9728c(modifier8), shape6, SurfaceKt.m10184h(j12, (ElevationOverlay) composer2.mo14900C(ElevationOverlayKt.m9638d()), fM23553h5, composer2, 0), borderStroke7, f9), z2, mutableInteractionSource7, RippleKt.m9987f(false, 0.0f, 0L, composer2, 0, 7), z13, null, function0, 16, null);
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
                            m10191b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, ProvidedValue.f24868i | 48);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier2;
                    f5 = f4;
                    j6 = jM9420n;
                    shape2 = shapeM18089a;
                    z6 = z14;
                    j7 = j5;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final long j13 = j7;
                    final BorderStroke borderStroke8 = borderStroke2;
                    final MutableInteractionSource mutableInteractionSource8 = mutableInteractionSource2;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.SurfaceKt$Surface$6
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m10192b(Composer composer2, int i23) {
                            SurfaceKt.m10179c(z2, function0, modifier4, z6, shape2, j6, j13, borderStroke8, f5, mutableInteractionSource8, function2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m10192b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i6 |= 3072;
            i9 = 16 & i5;
            if (i9 != 0) {
                if ((i3 & 24576) == 0) {
                    shapeM18089a = shape;
                    if (composerMo14944y.mo14935p(shapeM18089a)) {
                        i10 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i10 = Segment.SIZE;
                    }
                    i6 |= i10;
                }
                if ((i3 & 196608) != 0) {
                    if ((i5 & 32) == 0) {
                        i21 = 65536;
                    } else {
                        i21 = 65536;
                    }
                    i6 |= i21;
                }
                if ((i3 & 1572864) != 0) {
                    if ((i5 & 64) == 0) {
                        i20 = 524288;
                    } else {
                        i20 = 524288;
                    }
                    i6 |= i20;
                }
                i11 = 128 & i5;
                if (i11 != 0) {
                    i6 |= 12582912;
                    borderStroke2 = borderStroke;
                } else {
                    borderStroke2 = borderStroke;
                    if ((i3 & 12582912) == 0) {
                        if (composerMo14944y.mo14935p(borderStroke2)) {
                            i12 = 8388608;
                        } else {
                            i12 = 4194304;
                        }
                        i6 |= i12;
                    }
                }
                i13 = 256 & i5;
                if (i13 != 0) {
                    i6 |= 100663296;
                } else if ((i3 & 100663296) == 0) {
                    if (composerMo14944y.mo14939t(f3)) {
                        i14 = 67108864;
                    } else {
                        i14 = 33554432;
                    }
                    i6 |= i14;
                }
                i15 = i5 & 512;
                if (i15 != 0) {
                    i6 |= DriveFile.MODE_READ_WRITE;
                } else if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                    if (composerMo14944y.mo14935p(mutableInteractionSource)) {
                        i16 = DriveFile.MODE_WRITE_ONLY;
                    } else {
                        i16 = DriveFile.MODE_READ_ONLY;
                    }
                    i6 |= i16;
                }
                if ((1024 & i5) != 0) {
                    i17 = i4 | 6;
                } else if ((i4 & 6) == 0) {
                    if (composerMo14944y.mo14911N(function2)) {
                        i18 = 4;
                    } else {
                        i18 = 2;
                    }
                    i17 = i4 | i18;
                } else {
                    i17 = i4;
                }
                if ((i6 & 306783379) != 306783378) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i22 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i7 != 0) {
                            z4 = true;
                        } else {
                            z4 = z3;
                        }
                        if (i9 != 0) {
                            shapeM18089a = RectangleShapeKt.m18089a();
                        }
                        if ((i5 & 32) != 0) {
                            i6 &= -458753;
                            jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                        } else {
                            jM9420n = j3;
                        }
                        if ((i5 & 64) != 0) {
                            jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i6 >> 15) & 14);
                            i6 = (-3670017) & i6;
                        } else {
                            jM9434b = j4;
                        }
                        if (i11 != 0) {
                            borderStroke2 = null;
                        }
                        if (i13 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        } else {
                            fM23553h = f3;
                        }
                        if (i15 != 0) {
                            z5 = z4;
                            i19 = i6;
                            modifier2 = modifier3;
                            mutableInteractionSource2 = null;
                            f4 = fM23553h;
                            j5 = jM9434b;
                        } else {
                            f4 = fM23553h;
                            z5 = z4;
                            i19 = i6;
                            j5 = jM9434b;
                            modifier2 = modifier3;
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                    } else {
                        if (i22 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i7 != 0) {
                            z4 = true;
                        } else {
                            z4 = z3;
                        }
                        if (i9 != 0) {
                            shapeM18089a = RectangleShapeKt.m18089a();
                        }
                        if ((i5 & 32) != 0) {
                            i6 &= -458753;
                            jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                        } else {
                            jM9420n = j3;
                        }
                        if ((i5 & 64) != 0) {
                            jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i6 >> 15) & 14);
                            i6 = (-3670017) & i6;
                        } else {
                            jM9434b = j4;
                        }
                        if (i11 != 0) {
                            borderStroke2 = null;
                        }
                        if (i13 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        } else {
                            fM23553h = f3;
                        }
                        if (i15 != 0) {
                            z5 = z4;
                            i19 = i6;
                            modifier2 = modifier3;
                            mutableInteractionSource2 = null;
                            f4 = fM23553h;
                            j5 = jM9434b;
                        } else {
                            f4 = fM23553h;
                            z5 = z4;
                            i19 = i6;
                            j5 = jM9434b;
                            modifier2 = modifier3;
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(262027249, i19, i17, "androidx.compose.material.Surface (Surface.kt:332)");
                    }
                    final float fM23553h6 = C1840Dp.m23553h(((C1840Dp) composerMo14944y.mo14900C(ElevationOverlayKt.m9637c())).getValue() + f4);
                    final Modifier modifier9 = modifier2;
                    final Shape shape7 = shapeM18089a;
                    final long j14 = jM9420n;
                    final BorderStroke borderStroke9 = borderStroke2;
                    final float f10 = f4;
                    final MutableInteractionSource mutableInteractionSource9 = mutableInteractionSource2;
                    final boolean z15 = z5;
                    boolean z16 = z5;
                    CompositionLocalKt.m15170c(new ProvidedValue[]{ContentColorKt.m9483a().m15383d(Color.m17822h(j5)), ElevationOverlayKt.m9637c().m15383d(C1840Dp.m23551d(fM23553h6))}, ComposableLambdaKt.m16516e(-1391199439, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.SurfaceKt$Surface$5
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m10191b(Composer composer2, int i23) {
                            if ((i23 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1391199439, i23, -1, "androidx.compose.material.Surface.<anonymous> (Surface.kt:338)");
                            }
                            Modifier modifierM6836b = SelectableKt.m6836b(SurfaceKt.m10183g(InteractiveComponentSizeKt.m9728c(modifier9), shape7, SurfaceKt.m10184h(j14, (ElevationOverlay) composer2.mo14900C(ElevationOverlayKt.m9638d()), fM23553h6, composer2, 0), borderStroke9, f10), z2, mutableInteractionSource9, RippleKt.m9987f(false, 0.0f, 0L, composer2, 0, 7), z15, null, function0, 16, null);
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
                            m10191b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, ProvidedValue.f24868i | 48);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier2;
                    f5 = f4;
                    j6 = jM9420n;
                    shape2 = shapeM18089a;
                    z6 = z16;
                    j7 = j5;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i22 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i7 != 0) {
                            z4 = true;
                        } else {
                            z4 = z3;
                        }
                        if (i9 != 0) {
                            shapeM18089a = RectangleShapeKt.m18089a();
                        }
                        if ((i5 & 32) != 0) {
                            i6 &= -458753;
                            jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                        } else {
                            jM9420n = j3;
                        }
                        if ((i5 & 64) != 0) {
                            jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i6 >> 15) & 14);
                            i6 = (-3670017) & i6;
                        } else {
                            jM9434b = j4;
                        }
                        if (i11 != 0) {
                            borderStroke2 = null;
                        }
                        if (i13 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        } else {
                            fM23553h = f3;
                        }
                        if (i15 != 0) {
                            z5 = z4;
                            i19 = i6;
                            modifier2 = modifier3;
                            mutableInteractionSource2 = null;
                            f4 = fM23553h;
                            j5 = jM9434b;
                        } else {
                            f4 = fM23553h;
                            z5 = z4;
                            i19 = i6;
                            j5 = jM9434b;
                            modifier2 = modifier3;
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                    } else {
                        if (i22 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i7 != 0) {
                            z4 = true;
                        } else {
                            z4 = z3;
                        }
                        if (i9 != 0) {
                            shapeM18089a = RectangleShapeKt.m18089a();
                        }
                        if ((i5 & 32) != 0) {
                            i6 &= -458753;
                            jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                        } else {
                            jM9420n = j3;
                        }
                        if ((i5 & 64) != 0) {
                            jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i6 >> 15) & 14);
                            i6 = (-3670017) & i6;
                        } else {
                            jM9434b = j4;
                        }
                        if (i11 != 0) {
                            borderStroke2 = null;
                        }
                        if (i13 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        } else {
                            fM23553h = f3;
                        }
                        if (i15 != 0) {
                            z5 = z4;
                            i19 = i6;
                            modifier2 = modifier3;
                            mutableInteractionSource2 = null;
                            f4 = fM23553h;
                            j5 = jM9434b;
                        } else {
                            f4 = fM23553h;
                            z5 = z4;
                            i19 = i6;
                            j5 = jM9434b;
                            modifier2 = modifier3;
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(262027249, i19, i17, "androidx.compose.material.Surface (Surface.kt:332)");
                    }
                    final float fM23553h7 = C1840Dp.m23553h(((C1840Dp) composerMo14944y.mo14900C(ElevationOverlayKt.m9637c())).getValue() + f4);
                    final Modifier modifier10 = modifier2;
                    final Shape shape8 = shapeM18089a;
                    final long j15 = jM9420n;
                    final BorderStroke borderStroke10 = borderStroke2;
                    final float f11 = f4;
                    final MutableInteractionSource mutableInteractionSource10 = mutableInteractionSource2;
                    final boolean z17 = z5;
                    boolean z18 = z5;
                    CompositionLocalKt.m15170c(new ProvidedValue[]{ContentColorKt.m9483a().m15383d(Color.m17822h(j5)), ElevationOverlayKt.m9637c().m15383d(C1840Dp.m23551d(fM23553h7))}, ComposableLambdaKt.m16516e(-1391199439, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.SurfaceKt$Surface$5
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m10191b(Composer composer2, int i23) {
                            if ((i23 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1391199439, i23, -1, "androidx.compose.material.Surface.<anonymous> (Surface.kt:338)");
                            }
                            Modifier modifierM6836b = SelectableKt.m6836b(SurfaceKt.m10183g(InteractiveComponentSizeKt.m9728c(modifier10), shape8, SurfaceKt.m10184h(j15, (ElevationOverlay) composer2.mo14900C(ElevationOverlayKt.m9638d()), fM23553h7, composer2, 0), borderStroke10, f11), z2, mutableInteractionSource10, RippleKt.m9987f(false, 0.0f, 0L, composer2, 0, 7), z17, null, function0, 16, null);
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
                            m10191b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, ProvidedValue.f24868i | 48);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier2;
                    f5 = f4;
                    j6 = jM9420n;
                    shape2 = shapeM18089a;
                    z6 = z18;
                    j7 = j5;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final long j16 = j7;
                    final BorderStroke borderStroke11 = borderStroke2;
                    final MutableInteractionSource mutableInteractionSource11 = mutableInteractionSource2;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.SurfaceKt$Surface$6
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m10192b(Composer composer2, int i23) {
                            SurfaceKt.m10179c(z2, function0, modifier4, z6, shape2, j6, j16, borderStroke11, f5, mutableInteractionSource11, function2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m10192b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i6 |= 24576;
            shapeM18089a = shape;
            if ((i3 & 196608) != 0) {
                if ((i5 & 32) == 0) {
                    i21 = 65536;
                } else {
                    i21 = 65536;
                }
                i6 |= i21;
            }
            if ((i3 & 1572864) != 0) {
                if ((i5 & 64) == 0) {
                    i20 = 524288;
                } else {
                    i20 = 524288;
                }
                i6 |= i20;
            }
            i11 = 128 & i5;
            if (i11 != 0) {
                i6 |= 12582912;
                borderStroke2 = borderStroke;
            } else {
                borderStroke2 = borderStroke;
                if ((i3 & 12582912) == 0) {
                    if (composerMo14944y.mo14935p(borderStroke2)) {
                        i12 = 8388608;
                    } else {
                        i12 = 4194304;
                    }
                    i6 |= i12;
                }
            }
            i13 = 256 & i5;
            if (i13 != 0) {
                i6 |= 100663296;
            } else if ((i3 & 100663296) == 0) {
                if (composerMo14944y.mo14939t(f3)) {
                    i14 = 67108864;
                } else {
                    i14 = 33554432;
                }
                i6 |= i14;
            }
            i15 = i5 & 512;
            if (i15 != 0) {
                i6 |= DriveFile.MODE_READ_WRITE;
            } else if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                if (composerMo14944y.mo14935p(mutableInteractionSource)) {
                    i16 = DriveFile.MODE_WRITE_ONLY;
                } else {
                    i16 = DriveFile.MODE_READ_ONLY;
                }
                i6 |= i16;
            }
            if ((1024 & i5) != 0) {
                i17 = i4 | 6;
            } else if ((i4 & 6) == 0) {
                if (composerMo14944y.mo14911N(function2)) {
                    i18 = 4;
                } else {
                    i18 = 2;
                }
                i17 = i4 | i18;
            } else {
                i17 = i4;
            }
            if ((i6 & 306783379) != 306783378) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i22 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i7 != 0) {
                        z4 = true;
                    } else {
                        z4 = z3;
                    }
                    if (i9 != 0) {
                        shapeM18089a = RectangleShapeKt.m18089a();
                    }
                    if ((i5 & 32) != 0) {
                        i6 &= -458753;
                        jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                    } else {
                        jM9420n = j3;
                    }
                    if ((i5 & 64) != 0) {
                        jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i6 >> 15) & 14);
                        i6 = (-3670017) & i6;
                    } else {
                        jM9434b = j4;
                    }
                    if (i11 != 0) {
                        borderStroke2 = null;
                    }
                    if (i13 != 0) {
                        fM23553h = C1840Dp.m23553h(0);
                    } else {
                        fM23553h = f3;
                    }
                    if (i15 != 0) {
                        z5 = z4;
                        i19 = i6;
                        modifier2 = modifier3;
                        mutableInteractionSource2 = null;
                        f4 = fM23553h;
                        j5 = jM9434b;
                    } else {
                        f4 = fM23553h;
                        z5 = z4;
                        i19 = i6;
                        j5 = jM9434b;
                        modifier2 = modifier3;
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                } else {
                    if (i22 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i7 != 0) {
                        z4 = true;
                    } else {
                        z4 = z3;
                    }
                    if (i9 != 0) {
                        shapeM18089a = RectangleShapeKt.m18089a();
                    }
                    if ((i5 & 32) != 0) {
                        i6 &= -458753;
                        jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                    } else {
                        jM9420n = j3;
                    }
                    if ((i5 & 64) != 0) {
                        jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i6 >> 15) & 14);
                        i6 = (-3670017) & i6;
                    } else {
                        jM9434b = j4;
                    }
                    if (i11 != 0) {
                        borderStroke2 = null;
                    }
                    if (i13 != 0) {
                        fM23553h = C1840Dp.m23553h(0);
                    } else {
                        fM23553h = f3;
                    }
                    if (i15 != 0) {
                        z5 = z4;
                        i19 = i6;
                        modifier2 = modifier3;
                        mutableInteractionSource2 = null;
                        f4 = fM23553h;
                        j5 = jM9434b;
                    } else {
                        f4 = fM23553h;
                        z5 = z4;
                        i19 = i6;
                        j5 = jM9434b;
                        modifier2 = modifier3;
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(262027249, i19, i17, "androidx.compose.material.Surface (Surface.kt:332)");
                }
                final float fM23553h8 = C1840Dp.m23553h(((C1840Dp) composerMo14944y.mo14900C(ElevationOverlayKt.m9637c())).getValue() + f4);
                final Modifier modifier11 = modifier2;
                final Shape shape9 = shapeM18089a;
                final long j17 = jM9420n;
                final BorderStroke borderStroke12 = borderStroke2;
                final float f12 = f4;
                final MutableInteractionSource mutableInteractionSource12 = mutableInteractionSource2;
                final boolean z19 = z5;
                boolean z110 = z5;
                CompositionLocalKt.m15170c(new ProvidedValue[]{ContentColorKt.m9483a().m15383d(Color.m17822h(j5)), ElevationOverlayKt.m9637c().m15383d(C1840Dp.m23551d(fM23553h8))}, ComposableLambdaKt.m16516e(-1391199439, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.SurfaceKt$Surface$5
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m10191b(Composer composer2, int i23) {
                        if ((i23 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1391199439, i23, -1, "androidx.compose.material.Surface.<anonymous> (Surface.kt:338)");
                        }
                        Modifier modifierM6836b = SelectableKt.m6836b(SurfaceKt.m10183g(InteractiveComponentSizeKt.m9728c(modifier11), shape9, SurfaceKt.m10184h(j17, (ElevationOverlay) composer2.mo14900C(ElevationOverlayKt.m9638d()), fM23553h8, composer2, 0), borderStroke12, f12), z2, mutableInteractionSource12, RippleKt.m9987f(false, 0.0f, 0L, composer2, 0, 7), z19, null, function0, 16, null);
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
                        m10191b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, ProvidedValue.f24868i | 48);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier4 = modifier2;
                f5 = f4;
                j6 = jM9420n;
                shape2 = shapeM18089a;
                z6 = z110;
                j7 = j5;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i22 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i7 != 0) {
                        z4 = true;
                    } else {
                        z4 = z3;
                    }
                    if (i9 != 0) {
                        shapeM18089a = RectangleShapeKt.m18089a();
                    }
                    if ((i5 & 32) != 0) {
                        i6 &= -458753;
                        jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                    } else {
                        jM9420n = j3;
                    }
                    if ((i5 & 64) != 0) {
                        jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i6 >> 15) & 14);
                        i6 = (-3670017) & i6;
                    } else {
                        jM9434b = j4;
                    }
                    if (i11 != 0) {
                        borderStroke2 = null;
                    }
                    if (i13 != 0) {
                        fM23553h = C1840Dp.m23553h(0);
                    } else {
                        fM23553h = f3;
                    }
                    if (i15 != 0) {
                        z5 = z4;
                        i19 = i6;
                        modifier2 = modifier3;
                        mutableInteractionSource2 = null;
                        f4 = fM23553h;
                        j5 = jM9434b;
                    } else {
                        f4 = fM23553h;
                        z5 = z4;
                        i19 = i6;
                        j5 = jM9434b;
                        modifier2 = modifier3;
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                } else {
                    if (i22 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i7 != 0) {
                        z4 = true;
                    } else {
                        z4 = z3;
                    }
                    if (i9 != 0) {
                        shapeM18089a = RectangleShapeKt.m18089a();
                    }
                    if ((i5 & 32) != 0) {
                        i6 &= -458753;
                        jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                    } else {
                        jM9420n = j3;
                    }
                    if ((i5 & 64) != 0) {
                        jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i6 >> 15) & 14);
                        i6 = (-3670017) & i6;
                    } else {
                        jM9434b = j4;
                    }
                    if (i11 != 0) {
                        borderStroke2 = null;
                    }
                    if (i13 != 0) {
                        fM23553h = C1840Dp.m23553h(0);
                    } else {
                        fM23553h = f3;
                    }
                    if (i15 != 0) {
                        z5 = z4;
                        i19 = i6;
                        modifier2 = modifier3;
                        mutableInteractionSource2 = null;
                        f4 = fM23553h;
                        j5 = jM9434b;
                    } else {
                        f4 = fM23553h;
                        z5 = z4;
                        i19 = i6;
                        j5 = jM9434b;
                        modifier2 = modifier3;
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(262027249, i19, i17, "androidx.compose.material.Surface (Surface.kt:332)");
                }
                final float fM23553h9 = C1840Dp.m23553h(((C1840Dp) composerMo14944y.mo14900C(ElevationOverlayKt.m9637c())).getValue() + f4);
                final Modifier modifier12 = modifier2;
                final Shape shape10 = shapeM18089a;
                final long j18 = jM9420n;
                final BorderStroke borderStroke13 = borderStroke2;
                final float f13 = f4;
                final MutableInteractionSource mutableInteractionSource13 = mutableInteractionSource2;
                final boolean z111 = z5;
                boolean z112 = z5;
                CompositionLocalKt.m15170c(new ProvidedValue[]{ContentColorKt.m9483a().m15383d(Color.m17822h(j5)), ElevationOverlayKt.m9637c().m15383d(C1840Dp.m23551d(fM23553h9))}, ComposableLambdaKt.m16516e(-1391199439, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.SurfaceKt$Surface$5
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m10191b(Composer composer2, int i23) {
                        if ((i23 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1391199439, i23, -1, "androidx.compose.material.Surface.<anonymous> (Surface.kt:338)");
                        }
                        Modifier modifierM6836b = SelectableKt.m6836b(SurfaceKt.m10183g(InteractiveComponentSizeKt.m9728c(modifier12), shape10, SurfaceKt.m10184h(j18, (ElevationOverlay) composer2.mo14900C(ElevationOverlayKt.m9638d()), fM23553h9, composer2, 0), borderStroke13, f13), z2, mutableInteractionSource13, RippleKt.m9987f(false, 0.0f, 0L, composer2, 0, 7), z111, null, function0, 16, null);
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
                        m10191b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, ProvidedValue.f24868i | 48);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier4 = modifier2;
                f5 = f4;
                j6 = jM9420n;
                shape2 = shapeM18089a;
                z6 = z112;
                j7 = j5;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final long j19 = j7;
                final BorderStroke borderStroke14 = borderStroke2;
                final MutableInteractionSource mutableInteractionSource14 = mutableInteractionSource2;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.SurfaceKt$Surface$6
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m10192b(Composer composer2, int i23) {
                        SurfaceKt.m10179c(z2, function0, modifier4, z6, shape2, j6, j19, borderStroke14, f5, mutableInteractionSource14, function2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m10192b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i6 |= 384;
        modifier2 = modifier;
        i7 = i5 & 8;
        if (i7 != 0) {
            if ((i3 & 3072) == 0) {
                if (composerMo14944y.mo14938s(z3)) {
                    i8 = C13781a.f101803n;
                } else {
                    i8 = 1024;
                }
                i6 |= i8;
            }
            i9 = 16 & i5;
            if (i9 != 0) {
                if ((i3 & 24576) == 0) {
                    shapeM18089a = shape;
                    if (composerMo14944y.mo14935p(shapeM18089a)) {
                        i10 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i10 = Segment.SIZE;
                    }
                    i6 |= i10;
                }
                if ((i3 & 196608) != 0) {
                    if ((i5 & 32) == 0) {
                        i21 = 65536;
                    } else {
                        i21 = 65536;
                    }
                    i6 |= i21;
                }
                if ((i3 & 1572864) != 0) {
                    if ((i5 & 64) == 0) {
                        i20 = 524288;
                    } else {
                        i20 = 524288;
                    }
                    i6 |= i20;
                }
                i11 = 128 & i5;
                if (i11 != 0) {
                    i6 |= 12582912;
                    borderStroke2 = borderStroke;
                } else {
                    borderStroke2 = borderStroke;
                    if ((i3 & 12582912) == 0) {
                        if (composerMo14944y.mo14935p(borderStroke2)) {
                            i12 = 8388608;
                        } else {
                            i12 = 4194304;
                        }
                        i6 |= i12;
                    }
                }
                i13 = 256 & i5;
                if (i13 != 0) {
                    i6 |= 100663296;
                } else if ((i3 & 100663296) == 0) {
                    if (composerMo14944y.mo14939t(f3)) {
                        i14 = 67108864;
                    } else {
                        i14 = 33554432;
                    }
                    i6 |= i14;
                }
                i15 = i5 & 512;
                if (i15 != 0) {
                    i6 |= DriveFile.MODE_READ_WRITE;
                } else if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                    if (composerMo14944y.mo14935p(mutableInteractionSource)) {
                        i16 = DriveFile.MODE_WRITE_ONLY;
                    } else {
                        i16 = DriveFile.MODE_READ_ONLY;
                    }
                    i6 |= i16;
                }
                if ((1024 & i5) != 0) {
                    i17 = i4 | 6;
                } else if ((i4 & 6) == 0) {
                    if (composerMo14944y.mo14911N(function2)) {
                        i18 = 4;
                    } else {
                        i18 = 2;
                    }
                    i17 = i4 | i18;
                } else {
                    i17 = i4;
                }
                if ((i6 & 306783379) != 306783378) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i22 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i7 != 0) {
                            z4 = true;
                        } else {
                            z4 = z3;
                        }
                        if (i9 != 0) {
                            shapeM18089a = RectangleShapeKt.m18089a();
                        }
                        if ((i5 & 32) != 0) {
                            i6 &= -458753;
                            jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                        } else {
                            jM9420n = j3;
                        }
                        if ((i5 & 64) != 0) {
                            jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i6 >> 15) & 14);
                            i6 = (-3670017) & i6;
                        } else {
                            jM9434b = j4;
                        }
                        if (i11 != 0) {
                            borderStroke2 = null;
                        }
                        if (i13 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        } else {
                            fM23553h = f3;
                        }
                        if (i15 != 0) {
                            z5 = z4;
                            i19 = i6;
                            modifier2 = modifier3;
                            mutableInteractionSource2 = null;
                            f4 = fM23553h;
                            j5 = jM9434b;
                        } else {
                            f4 = fM23553h;
                            z5 = z4;
                            i19 = i6;
                            j5 = jM9434b;
                            modifier2 = modifier3;
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                    } else {
                        if (i22 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i7 != 0) {
                            z4 = true;
                        } else {
                            z4 = z3;
                        }
                        if (i9 != 0) {
                            shapeM18089a = RectangleShapeKt.m18089a();
                        }
                        if ((i5 & 32) != 0) {
                            i6 &= -458753;
                            jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                        } else {
                            jM9420n = j3;
                        }
                        if ((i5 & 64) != 0) {
                            jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i6 >> 15) & 14);
                            i6 = (-3670017) & i6;
                        } else {
                            jM9434b = j4;
                        }
                        if (i11 != 0) {
                            borderStroke2 = null;
                        }
                        if (i13 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        } else {
                            fM23553h = f3;
                        }
                        if (i15 != 0) {
                            z5 = z4;
                            i19 = i6;
                            modifier2 = modifier3;
                            mutableInteractionSource2 = null;
                            f4 = fM23553h;
                            j5 = jM9434b;
                        } else {
                            f4 = fM23553h;
                            z5 = z4;
                            i19 = i6;
                            j5 = jM9434b;
                            modifier2 = modifier3;
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(262027249, i19, i17, "androidx.compose.material.Surface (Surface.kt:332)");
                    }
                    final float fM23553h10 = C1840Dp.m23553h(((C1840Dp) composerMo14944y.mo14900C(ElevationOverlayKt.m9637c())).getValue() + f4);
                    final Modifier modifier13 = modifier2;
                    final Shape shape11 = shapeM18089a;
                    final long j110 = jM9420n;
                    final BorderStroke borderStroke15 = borderStroke2;
                    final float f14 = f4;
                    final MutableInteractionSource mutableInteractionSource15 = mutableInteractionSource2;
                    final boolean z113 = z5;
                    boolean z114 = z5;
                    CompositionLocalKt.m15170c(new ProvidedValue[]{ContentColorKt.m9483a().m15383d(Color.m17822h(j5)), ElevationOverlayKt.m9637c().m15383d(C1840Dp.m23551d(fM23553h10))}, ComposableLambdaKt.m16516e(-1391199439, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.SurfaceKt$Surface$5
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m10191b(Composer composer2, int i23) {
                            if ((i23 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1391199439, i23, -1, "androidx.compose.material.Surface.<anonymous> (Surface.kt:338)");
                            }
                            Modifier modifierM6836b = SelectableKt.m6836b(SurfaceKt.m10183g(InteractiveComponentSizeKt.m9728c(modifier13), shape11, SurfaceKt.m10184h(j110, (ElevationOverlay) composer2.mo14900C(ElevationOverlayKt.m9638d()), fM23553h10, composer2, 0), borderStroke15, f14), z2, mutableInteractionSource15, RippleKt.m9987f(false, 0.0f, 0L, composer2, 0, 7), z113, null, function0, 16, null);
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
                            m10191b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, ProvidedValue.f24868i | 48);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier2;
                    f5 = f4;
                    j6 = jM9420n;
                    shape2 = shapeM18089a;
                    z6 = z114;
                    j7 = j5;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i22 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i7 != 0) {
                            z4 = true;
                        } else {
                            z4 = z3;
                        }
                        if (i9 != 0) {
                            shapeM18089a = RectangleShapeKt.m18089a();
                        }
                        if ((i5 & 32) != 0) {
                            i6 &= -458753;
                            jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                        } else {
                            jM9420n = j3;
                        }
                        if ((i5 & 64) != 0) {
                            jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i6 >> 15) & 14);
                            i6 = (-3670017) & i6;
                        } else {
                            jM9434b = j4;
                        }
                        if (i11 != 0) {
                            borderStroke2 = null;
                        }
                        if (i13 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        } else {
                            fM23553h = f3;
                        }
                        if (i15 != 0) {
                            z5 = z4;
                            i19 = i6;
                            modifier2 = modifier3;
                            mutableInteractionSource2 = null;
                            f4 = fM23553h;
                            j5 = jM9434b;
                        } else {
                            f4 = fM23553h;
                            z5 = z4;
                            i19 = i6;
                            j5 = jM9434b;
                            modifier2 = modifier3;
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                    } else {
                        if (i22 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i7 != 0) {
                            z4 = true;
                        } else {
                            z4 = z3;
                        }
                        if (i9 != 0) {
                            shapeM18089a = RectangleShapeKt.m18089a();
                        }
                        if ((i5 & 32) != 0) {
                            i6 &= -458753;
                            jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                        } else {
                            jM9420n = j3;
                        }
                        if ((i5 & 64) != 0) {
                            jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i6 >> 15) & 14);
                            i6 = (-3670017) & i6;
                        } else {
                            jM9434b = j4;
                        }
                        if (i11 != 0) {
                            borderStroke2 = null;
                        }
                        if (i13 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        } else {
                            fM23553h = f3;
                        }
                        if (i15 != 0) {
                            z5 = z4;
                            i19 = i6;
                            modifier2 = modifier3;
                            mutableInteractionSource2 = null;
                            f4 = fM23553h;
                            j5 = jM9434b;
                        } else {
                            f4 = fM23553h;
                            z5 = z4;
                            i19 = i6;
                            j5 = jM9434b;
                            modifier2 = modifier3;
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(262027249, i19, i17, "androidx.compose.material.Surface (Surface.kt:332)");
                    }
                    final float fM23553h11 = C1840Dp.m23553h(((C1840Dp) composerMo14944y.mo14900C(ElevationOverlayKt.m9637c())).getValue() + f4);
                    final Modifier modifier14 = modifier2;
                    final Shape shape12 = shapeM18089a;
                    final long j111 = jM9420n;
                    final BorderStroke borderStroke16 = borderStroke2;
                    final float f15 = f4;
                    final MutableInteractionSource mutableInteractionSource16 = mutableInteractionSource2;
                    final boolean z115 = z5;
                    boolean z116 = z5;
                    CompositionLocalKt.m15170c(new ProvidedValue[]{ContentColorKt.m9483a().m15383d(Color.m17822h(j5)), ElevationOverlayKt.m9637c().m15383d(C1840Dp.m23551d(fM23553h11))}, ComposableLambdaKt.m16516e(-1391199439, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.SurfaceKt$Surface$5
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m10191b(Composer composer2, int i23) {
                            if ((i23 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1391199439, i23, -1, "androidx.compose.material.Surface.<anonymous> (Surface.kt:338)");
                            }
                            Modifier modifierM6836b = SelectableKt.m6836b(SurfaceKt.m10183g(InteractiveComponentSizeKt.m9728c(modifier14), shape12, SurfaceKt.m10184h(j111, (ElevationOverlay) composer2.mo14900C(ElevationOverlayKt.m9638d()), fM23553h11, composer2, 0), borderStroke16, f15), z2, mutableInteractionSource16, RippleKt.m9987f(false, 0.0f, 0L, composer2, 0, 7), z115, null, function0, 16, null);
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
                            m10191b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, ProvidedValue.f24868i | 48);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier2;
                    f5 = f4;
                    j6 = jM9420n;
                    shape2 = shapeM18089a;
                    z6 = z116;
                    j7 = j5;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final long j112 = j7;
                    final BorderStroke borderStroke17 = borderStroke2;
                    final MutableInteractionSource mutableInteractionSource17 = mutableInteractionSource2;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.SurfaceKt$Surface$6
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m10192b(Composer composer2, int i23) {
                            SurfaceKt.m10179c(z2, function0, modifier4, z6, shape2, j6, j112, borderStroke17, f5, mutableInteractionSource17, function2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m10192b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i6 |= 24576;
            shapeM18089a = shape;
            if ((i3 & 196608) != 0) {
                if ((i5 & 32) == 0) {
                    i21 = 65536;
                } else {
                    i21 = 65536;
                }
                i6 |= i21;
            }
            if ((i3 & 1572864) != 0) {
                if ((i5 & 64) == 0) {
                    i20 = 524288;
                } else {
                    i20 = 524288;
                }
                i6 |= i20;
            }
            i11 = 128 & i5;
            if (i11 != 0) {
                i6 |= 12582912;
                borderStroke2 = borderStroke;
            } else {
                borderStroke2 = borderStroke;
                if ((i3 & 12582912) == 0) {
                    if (composerMo14944y.mo14935p(borderStroke2)) {
                        i12 = 8388608;
                    } else {
                        i12 = 4194304;
                    }
                    i6 |= i12;
                }
            }
            i13 = 256 & i5;
            if (i13 != 0) {
                i6 |= 100663296;
            } else if ((i3 & 100663296) == 0) {
                if (composerMo14944y.mo14939t(f3)) {
                    i14 = 67108864;
                } else {
                    i14 = 33554432;
                }
                i6 |= i14;
            }
            i15 = i5 & 512;
            if (i15 != 0) {
                i6 |= DriveFile.MODE_READ_WRITE;
            } else if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                if (composerMo14944y.mo14935p(mutableInteractionSource)) {
                    i16 = DriveFile.MODE_WRITE_ONLY;
                } else {
                    i16 = DriveFile.MODE_READ_ONLY;
                }
                i6 |= i16;
            }
            if ((1024 & i5) != 0) {
                i17 = i4 | 6;
            } else if ((i4 & 6) == 0) {
                if (composerMo14944y.mo14911N(function2)) {
                    i18 = 4;
                } else {
                    i18 = 2;
                }
                i17 = i4 | i18;
            } else {
                i17 = i4;
            }
            if ((i6 & 306783379) != 306783378) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i22 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i7 != 0) {
                        z4 = true;
                    } else {
                        z4 = z3;
                    }
                    if (i9 != 0) {
                        shapeM18089a = RectangleShapeKt.m18089a();
                    }
                    if ((i5 & 32) != 0) {
                        i6 &= -458753;
                        jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                    } else {
                        jM9420n = j3;
                    }
                    if ((i5 & 64) != 0) {
                        jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i6 >> 15) & 14);
                        i6 = (-3670017) & i6;
                    } else {
                        jM9434b = j4;
                    }
                    if (i11 != 0) {
                        borderStroke2 = null;
                    }
                    if (i13 != 0) {
                        fM23553h = C1840Dp.m23553h(0);
                    } else {
                        fM23553h = f3;
                    }
                    if (i15 != 0) {
                        z5 = z4;
                        i19 = i6;
                        modifier2 = modifier3;
                        mutableInteractionSource2 = null;
                        f4 = fM23553h;
                        j5 = jM9434b;
                    } else {
                        f4 = fM23553h;
                        z5 = z4;
                        i19 = i6;
                        j5 = jM9434b;
                        modifier2 = modifier3;
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                } else {
                    if (i22 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i7 != 0) {
                        z4 = true;
                    } else {
                        z4 = z3;
                    }
                    if (i9 != 0) {
                        shapeM18089a = RectangleShapeKt.m18089a();
                    }
                    if ((i5 & 32) != 0) {
                        i6 &= -458753;
                        jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                    } else {
                        jM9420n = j3;
                    }
                    if ((i5 & 64) != 0) {
                        jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i6 >> 15) & 14);
                        i6 = (-3670017) & i6;
                    } else {
                        jM9434b = j4;
                    }
                    if (i11 != 0) {
                        borderStroke2 = null;
                    }
                    if (i13 != 0) {
                        fM23553h = C1840Dp.m23553h(0);
                    } else {
                        fM23553h = f3;
                    }
                    if (i15 != 0) {
                        z5 = z4;
                        i19 = i6;
                        modifier2 = modifier3;
                        mutableInteractionSource2 = null;
                        f4 = fM23553h;
                        j5 = jM9434b;
                    } else {
                        f4 = fM23553h;
                        z5 = z4;
                        i19 = i6;
                        j5 = jM9434b;
                        modifier2 = modifier3;
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(262027249, i19, i17, "androidx.compose.material.Surface (Surface.kt:332)");
                }
                final float fM23553h12 = C1840Dp.m23553h(((C1840Dp) composerMo14944y.mo14900C(ElevationOverlayKt.m9637c())).getValue() + f4);
                final Modifier modifier15 = modifier2;
                final Shape shape13 = shapeM18089a;
                final long j113 = jM9420n;
                final BorderStroke borderStroke18 = borderStroke2;
                final float f16 = f4;
                final MutableInteractionSource mutableInteractionSource18 = mutableInteractionSource2;
                final boolean z117 = z5;
                boolean z118 = z5;
                CompositionLocalKt.m15170c(new ProvidedValue[]{ContentColorKt.m9483a().m15383d(Color.m17822h(j5)), ElevationOverlayKt.m9637c().m15383d(C1840Dp.m23551d(fM23553h12))}, ComposableLambdaKt.m16516e(-1391199439, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.SurfaceKt$Surface$5
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m10191b(Composer composer2, int i23) {
                        if ((i23 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1391199439, i23, -1, "androidx.compose.material.Surface.<anonymous> (Surface.kt:338)");
                        }
                        Modifier modifierM6836b = SelectableKt.m6836b(SurfaceKt.m10183g(InteractiveComponentSizeKt.m9728c(modifier15), shape13, SurfaceKt.m10184h(j113, (ElevationOverlay) composer2.mo14900C(ElevationOverlayKt.m9638d()), fM23553h12, composer2, 0), borderStroke18, f16), z2, mutableInteractionSource18, RippleKt.m9987f(false, 0.0f, 0L, composer2, 0, 7), z117, null, function0, 16, null);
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
                        m10191b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, ProvidedValue.f24868i | 48);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier4 = modifier2;
                f5 = f4;
                j6 = jM9420n;
                shape2 = shapeM18089a;
                z6 = z118;
                j7 = j5;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i22 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i7 != 0) {
                        z4 = true;
                    } else {
                        z4 = z3;
                    }
                    if (i9 != 0) {
                        shapeM18089a = RectangleShapeKt.m18089a();
                    }
                    if ((i5 & 32) != 0) {
                        i6 &= -458753;
                        jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                    } else {
                        jM9420n = j3;
                    }
                    if ((i5 & 64) != 0) {
                        jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i6 >> 15) & 14);
                        i6 = (-3670017) & i6;
                    } else {
                        jM9434b = j4;
                    }
                    if (i11 != 0) {
                        borderStroke2 = null;
                    }
                    if (i13 != 0) {
                        fM23553h = C1840Dp.m23553h(0);
                    } else {
                        fM23553h = f3;
                    }
                    if (i15 != 0) {
                        z5 = z4;
                        i19 = i6;
                        modifier2 = modifier3;
                        mutableInteractionSource2 = null;
                        f4 = fM23553h;
                        j5 = jM9434b;
                    } else {
                        f4 = fM23553h;
                        z5 = z4;
                        i19 = i6;
                        j5 = jM9434b;
                        modifier2 = modifier3;
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                } else {
                    if (i22 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i7 != 0) {
                        z4 = true;
                    } else {
                        z4 = z3;
                    }
                    if (i9 != 0) {
                        shapeM18089a = RectangleShapeKt.m18089a();
                    }
                    if ((i5 & 32) != 0) {
                        i6 &= -458753;
                        jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                    } else {
                        jM9420n = j3;
                    }
                    if ((i5 & 64) != 0) {
                        jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i6 >> 15) & 14);
                        i6 = (-3670017) & i6;
                    } else {
                        jM9434b = j4;
                    }
                    if (i11 != 0) {
                        borderStroke2 = null;
                    }
                    if (i13 != 0) {
                        fM23553h = C1840Dp.m23553h(0);
                    } else {
                        fM23553h = f3;
                    }
                    if (i15 != 0) {
                        z5 = z4;
                        i19 = i6;
                        modifier2 = modifier3;
                        mutableInteractionSource2 = null;
                        f4 = fM23553h;
                        j5 = jM9434b;
                    } else {
                        f4 = fM23553h;
                        z5 = z4;
                        i19 = i6;
                        j5 = jM9434b;
                        modifier2 = modifier3;
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(262027249, i19, i17, "androidx.compose.material.Surface (Surface.kt:332)");
                }
                final float fM23553h13 = C1840Dp.m23553h(((C1840Dp) composerMo14944y.mo14900C(ElevationOverlayKt.m9637c())).getValue() + f4);
                final Modifier modifier16 = modifier2;
                final Shape shape14 = shapeM18089a;
                final long j114 = jM9420n;
                final BorderStroke borderStroke19 = borderStroke2;
                final float f17 = f4;
                final MutableInteractionSource mutableInteractionSource19 = mutableInteractionSource2;
                final boolean z119 = z5;
                boolean z1110 = z5;
                CompositionLocalKt.m15170c(new ProvidedValue[]{ContentColorKt.m9483a().m15383d(Color.m17822h(j5)), ElevationOverlayKt.m9637c().m15383d(C1840Dp.m23551d(fM23553h13))}, ComposableLambdaKt.m16516e(-1391199439, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.SurfaceKt$Surface$5
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m10191b(Composer composer2, int i23) {
                        if ((i23 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1391199439, i23, -1, "androidx.compose.material.Surface.<anonymous> (Surface.kt:338)");
                        }
                        Modifier modifierM6836b = SelectableKt.m6836b(SurfaceKt.m10183g(InteractiveComponentSizeKt.m9728c(modifier16), shape14, SurfaceKt.m10184h(j114, (ElevationOverlay) composer2.mo14900C(ElevationOverlayKt.m9638d()), fM23553h13, composer2, 0), borderStroke19, f17), z2, mutableInteractionSource19, RippleKt.m9987f(false, 0.0f, 0L, composer2, 0, 7), z119, null, function0, 16, null);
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
                        m10191b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, ProvidedValue.f24868i | 48);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier4 = modifier2;
                f5 = f4;
                j6 = jM9420n;
                shape2 = shapeM18089a;
                z6 = z1110;
                j7 = j5;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final long j115 = j7;
                final BorderStroke borderStroke110 = borderStroke2;
                final MutableInteractionSource mutableInteractionSource110 = mutableInteractionSource2;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.SurfaceKt$Surface$6
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m10192b(Composer composer2, int i23) {
                        SurfaceKt.m10179c(z2, function0, modifier4, z6, shape2, j6, j115, borderStroke110, f5, mutableInteractionSource110, function2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m10192b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i6 |= 3072;
        i9 = 16 & i5;
        if (i9 != 0) {
            if ((i3 & 24576) == 0) {
                shapeM18089a = shape;
                if (composerMo14944y.mo14935p(shapeM18089a)) {
                    i10 = Http2.INITIAL_MAX_FRAME_SIZE;
                } else {
                    i10 = Segment.SIZE;
                }
                i6 |= i10;
            }
            if ((i3 & 196608) != 0) {
                if ((i5 & 32) == 0) {
                    i21 = 65536;
                } else {
                    i21 = 65536;
                }
                i6 |= i21;
            }
            if ((i3 & 1572864) != 0) {
                if ((i5 & 64) == 0) {
                    i20 = 524288;
                } else {
                    i20 = 524288;
                }
                i6 |= i20;
            }
            i11 = 128 & i5;
            if (i11 != 0) {
                i6 |= 12582912;
                borderStroke2 = borderStroke;
            } else {
                borderStroke2 = borderStroke;
                if ((i3 & 12582912) == 0) {
                    if (composerMo14944y.mo14935p(borderStroke2)) {
                        i12 = 8388608;
                    } else {
                        i12 = 4194304;
                    }
                    i6 |= i12;
                }
            }
            i13 = 256 & i5;
            if (i13 != 0) {
                i6 |= 100663296;
            } else if ((i3 & 100663296) == 0) {
                if (composerMo14944y.mo14939t(f3)) {
                    i14 = 67108864;
                } else {
                    i14 = 33554432;
                }
                i6 |= i14;
            }
            i15 = i5 & 512;
            if (i15 != 0) {
                i6 |= DriveFile.MODE_READ_WRITE;
            } else if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                if (composerMo14944y.mo14935p(mutableInteractionSource)) {
                    i16 = DriveFile.MODE_WRITE_ONLY;
                } else {
                    i16 = DriveFile.MODE_READ_ONLY;
                }
                i6 |= i16;
            }
            if ((1024 & i5) != 0) {
                i17 = i4 | 6;
            } else if ((i4 & 6) == 0) {
                if (composerMo14944y.mo14911N(function2)) {
                    i18 = 4;
                } else {
                    i18 = 2;
                }
                i17 = i4 | i18;
            } else {
                i17 = i4;
            }
            if ((i6 & 306783379) != 306783378) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i22 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i7 != 0) {
                        z4 = true;
                    } else {
                        z4 = z3;
                    }
                    if (i9 != 0) {
                        shapeM18089a = RectangleShapeKt.m18089a();
                    }
                    if ((i5 & 32) != 0) {
                        i6 &= -458753;
                        jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                    } else {
                        jM9420n = j3;
                    }
                    if ((i5 & 64) != 0) {
                        jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i6 >> 15) & 14);
                        i6 = (-3670017) & i6;
                    } else {
                        jM9434b = j4;
                    }
                    if (i11 != 0) {
                        borderStroke2 = null;
                    }
                    if (i13 != 0) {
                        fM23553h = C1840Dp.m23553h(0);
                    } else {
                        fM23553h = f3;
                    }
                    if (i15 != 0) {
                        z5 = z4;
                        i19 = i6;
                        modifier2 = modifier3;
                        mutableInteractionSource2 = null;
                        f4 = fM23553h;
                        j5 = jM9434b;
                    } else {
                        f4 = fM23553h;
                        z5 = z4;
                        i19 = i6;
                        j5 = jM9434b;
                        modifier2 = modifier3;
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                } else {
                    if (i22 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i7 != 0) {
                        z4 = true;
                    } else {
                        z4 = z3;
                    }
                    if (i9 != 0) {
                        shapeM18089a = RectangleShapeKt.m18089a();
                    }
                    if ((i5 & 32) != 0) {
                        i6 &= -458753;
                        jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                    } else {
                        jM9420n = j3;
                    }
                    if ((i5 & 64) != 0) {
                        jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i6 >> 15) & 14);
                        i6 = (-3670017) & i6;
                    } else {
                        jM9434b = j4;
                    }
                    if (i11 != 0) {
                        borderStroke2 = null;
                    }
                    if (i13 != 0) {
                        fM23553h = C1840Dp.m23553h(0);
                    } else {
                        fM23553h = f3;
                    }
                    if (i15 != 0) {
                        z5 = z4;
                        i19 = i6;
                        modifier2 = modifier3;
                        mutableInteractionSource2 = null;
                        f4 = fM23553h;
                        j5 = jM9434b;
                    } else {
                        f4 = fM23553h;
                        z5 = z4;
                        i19 = i6;
                        j5 = jM9434b;
                        modifier2 = modifier3;
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(262027249, i19, i17, "androidx.compose.material.Surface (Surface.kt:332)");
                }
                final float fM23553h14 = C1840Dp.m23553h(((C1840Dp) composerMo14944y.mo14900C(ElevationOverlayKt.m9637c())).getValue() + f4);
                final Modifier modifier17 = modifier2;
                final Shape shape15 = shapeM18089a;
                final long j116 = jM9420n;
                final BorderStroke borderStroke111 = borderStroke2;
                final float f18 = f4;
                final MutableInteractionSource mutableInteractionSource111 = mutableInteractionSource2;
                final boolean z1111 = z5;
                boolean z1112 = z5;
                CompositionLocalKt.m15170c(new ProvidedValue[]{ContentColorKt.m9483a().m15383d(Color.m17822h(j5)), ElevationOverlayKt.m9637c().m15383d(C1840Dp.m23551d(fM23553h14))}, ComposableLambdaKt.m16516e(-1391199439, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.SurfaceKt$Surface$5
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m10191b(Composer composer2, int i23) {
                        if ((i23 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1391199439, i23, -1, "androidx.compose.material.Surface.<anonymous> (Surface.kt:338)");
                        }
                        Modifier modifierM6836b = SelectableKt.m6836b(SurfaceKt.m10183g(InteractiveComponentSizeKt.m9728c(modifier17), shape15, SurfaceKt.m10184h(j116, (ElevationOverlay) composer2.mo14900C(ElevationOverlayKt.m9638d()), fM23553h14, composer2, 0), borderStroke111, f18), z2, mutableInteractionSource111, RippleKt.m9987f(false, 0.0f, 0L, composer2, 0, 7), z1111, null, function0, 16, null);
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
                        m10191b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, ProvidedValue.f24868i | 48);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier4 = modifier2;
                f5 = f4;
                j6 = jM9420n;
                shape2 = shapeM18089a;
                z6 = z1112;
                j7 = j5;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i22 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i7 != 0) {
                        z4 = true;
                    } else {
                        z4 = z3;
                    }
                    if (i9 != 0) {
                        shapeM18089a = RectangleShapeKt.m18089a();
                    }
                    if ((i5 & 32) != 0) {
                        i6 &= -458753;
                        jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                    } else {
                        jM9420n = j3;
                    }
                    if ((i5 & 64) != 0) {
                        jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i6 >> 15) & 14);
                        i6 = (-3670017) & i6;
                    } else {
                        jM9434b = j4;
                    }
                    if (i11 != 0) {
                        borderStroke2 = null;
                    }
                    if (i13 != 0) {
                        fM23553h = C1840Dp.m23553h(0);
                    } else {
                        fM23553h = f3;
                    }
                    if (i15 != 0) {
                        z5 = z4;
                        i19 = i6;
                        modifier2 = modifier3;
                        mutableInteractionSource2 = null;
                        f4 = fM23553h;
                        j5 = jM9434b;
                    } else {
                        f4 = fM23553h;
                        z5 = z4;
                        i19 = i6;
                        j5 = jM9434b;
                        modifier2 = modifier3;
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                } else {
                    if (i22 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i7 != 0) {
                        z4 = true;
                    } else {
                        z4 = z3;
                    }
                    if (i9 != 0) {
                        shapeM18089a = RectangleShapeKt.m18089a();
                    }
                    if ((i5 & 32) != 0) {
                        i6 &= -458753;
                        jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                    } else {
                        jM9420n = j3;
                    }
                    if ((i5 & 64) != 0) {
                        jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i6 >> 15) & 14);
                        i6 = (-3670017) & i6;
                    } else {
                        jM9434b = j4;
                    }
                    if (i11 != 0) {
                        borderStroke2 = null;
                    }
                    if (i13 != 0) {
                        fM23553h = C1840Dp.m23553h(0);
                    } else {
                        fM23553h = f3;
                    }
                    if (i15 != 0) {
                        z5 = z4;
                        i19 = i6;
                        modifier2 = modifier3;
                        mutableInteractionSource2 = null;
                        f4 = fM23553h;
                        j5 = jM9434b;
                    } else {
                        f4 = fM23553h;
                        z5 = z4;
                        i19 = i6;
                        j5 = jM9434b;
                        modifier2 = modifier3;
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(262027249, i19, i17, "androidx.compose.material.Surface (Surface.kt:332)");
                }
                final float fM23553h15 = C1840Dp.m23553h(((C1840Dp) composerMo14944y.mo14900C(ElevationOverlayKt.m9637c())).getValue() + f4);
                final Modifier modifier18 = modifier2;
                final Shape shape16 = shapeM18089a;
                final long j117 = jM9420n;
                final BorderStroke borderStroke112 = borderStroke2;
                final float f19 = f4;
                final MutableInteractionSource mutableInteractionSource112 = mutableInteractionSource2;
                final boolean z1113 = z5;
                boolean z1114 = z5;
                CompositionLocalKt.m15170c(new ProvidedValue[]{ContentColorKt.m9483a().m15383d(Color.m17822h(j5)), ElevationOverlayKt.m9637c().m15383d(C1840Dp.m23551d(fM23553h15))}, ComposableLambdaKt.m16516e(-1391199439, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.SurfaceKt$Surface$5
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m10191b(Composer composer2, int i23) {
                        if ((i23 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1391199439, i23, -1, "androidx.compose.material.Surface.<anonymous> (Surface.kt:338)");
                        }
                        Modifier modifierM6836b = SelectableKt.m6836b(SurfaceKt.m10183g(InteractiveComponentSizeKt.m9728c(modifier18), shape16, SurfaceKt.m10184h(j117, (ElevationOverlay) composer2.mo14900C(ElevationOverlayKt.m9638d()), fM23553h15, composer2, 0), borderStroke112, f19), z2, mutableInteractionSource112, RippleKt.m9987f(false, 0.0f, 0L, composer2, 0, 7), z1113, null, function0, 16, null);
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
                        m10191b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, ProvidedValue.f24868i | 48);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier4 = modifier2;
                f5 = f4;
                j6 = jM9420n;
                shape2 = shapeM18089a;
                z6 = z1114;
                j7 = j5;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final long j118 = j7;
                final BorderStroke borderStroke113 = borderStroke2;
                final MutableInteractionSource mutableInteractionSource113 = mutableInteractionSource2;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.SurfaceKt$Surface$6
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m10192b(Composer composer2, int i23) {
                        SurfaceKt.m10179c(z2, function0, modifier4, z6, shape2, j6, j118, borderStroke113, f5, mutableInteractionSource113, function2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m10192b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i6 |= 24576;
        shapeM18089a = shape;
        if ((i3 & 196608) != 0) {
            if ((i5 & 32) == 0) {
                i21 = 65536;
            } else {
                i21 = 65536;
            }
            i6 |= i21;
        }
        if ((i3 & 1572864) != 0) {
            if ((i5 & 64) == 0) {
                i20 = 524288;
            } else {
                i20 = 524288;
            }
            i6 |= i20;
        }
        i11 = 128 & i5;
        if (i11 != 0) {
            i6 |= 12582912;
            borderStroke2 = borderStroke;
        } else {
            borderStroke2 = borderStroke;
            if ((i3 & 12582912) == 0) {
                if (composerMo14944y.mo14935p(borderStroke2)) {
                    i12 = 8388608;
                } else {
                    i12 = 4194304;
                }
                i6 |= i12;
            }
        }
        i13 = 256 & i5;
        if (i13 != 0) {
            i6 |= 100663296;
        } else if ((i3 & 100663296) == 0) {
            if (composerMo14944y.mo14939t(f3)) {
                i14 = 67108864;
            } else {
                i14 = 33554432;
            }
            i6 |= i14;
        }
        i15 = i5 & 512;
        if (i15 != 0) {
            i6 |= DriveFile.MODE_READ_WRITE;
        } else if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
            if (composerMo14944y.mo14935p(mutableInteractionSource)) {
                i16 = DriveFile.MODE_WRITE_ONLY;
            } else {
                i16 = DriveFile.MODE_READ_ONLY;
            }
            i6 |= i16;
        }
        if ((1024 & i5) != 0) {
            i17 = i4 | 6;
        } else if ((i4 & 6) == 0) {
            if (composerMo14944y.mo14911N(function2)) {
                i18 = 4;
            } else {
                i18 = 2;
            }
            i17 = i4 | i18;
        } else {
            i17 = i4;
        }
        if ((i6 & 306783379) != 306783378) {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i22 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i7 != 0) {
                    z4 = true;
                } else {
                    z4 = z3;
                }
                if (i9 != 0) {
                    shapeM18089a = RectangleShapeKt.m18089a();
                }
                if ((i5 & 32) != 0) {
                    i6 &= -458753;
                    jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                } else {
                    jM9420n = j3;
                }
                if ((i5 & 64) != 0) {
                    jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i6 >> 15) & 14);
                    i6 = (-3670017) & i6;
                } else {
                    jM9434b = j4;
                }
                if (i11 != 0) {
                    borderStroke2 = null;
                }
                if (i13 != 0) {
                    fM23553h = C1840Dp.m23553h(0);
                } else {
                    fM23553h = f3;
                }
                if (i15 != 0) {
                    z5 = z4;
                    i19 = i6;
                    modifier2 = modifier3;
                    mutableInteractionSource2 = null;
                    f4 = fM23553h;
                    j5 = jM9434b;
                } else {
                    f4 = fM23553h;
                    z5 = z4;
                    i19 = i6;
                    j5 = jM9434b;
                    modifier2 = modifier3;
                    mutableInteractionSource2 = mutableInteractionSource;
                }
            } else {
                if (i22 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i7 != 0) {
                    z4 = true;
                } else {
                    z4 = z3;
                }
                if (i9 != 0) {
                    shapeM18089a = RectangleShapeKt.m18089a();
                }
                if ((i5 & 32) != 0) {
                    i6 &= -458753;
                    jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                } else {
                    jM9420n = j3;
                }
                if ((i5 & 64) != 0) {
                    jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i6 >> 15) & 14);
                    i6 = (-3670017) & i6;
                } else {
                    jM9434b = j4;
                }
                if (i11 != 0) {
                    borderStroke2 = null;
                }
                if (i13 != 0) {
                    fM23553h = C1840Dp.m23553h(0);
                } else {
                    fM23553h = f3;
                }
                if (i15 != 0) {
                    z5 = z4;
                    i19 = i6;
                    modifier2 = modifier3;
                    mutableInteractionSource2 = null;
                    f4 = fM23553h;
                    j5 = jM9434b;
                } else {
                    f4 = fM23553h;
                    z5 = z4;
                    i19 = i6;
                    j5 = jM9434b;
                    modifier2 = modifier3;
                    mutableInteractionSource2 = mutableInteractionSource;
                }
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(262027249, i19, i17, "androidx.compose.material.Surface (Surface.kt:332)");
            }
            final float fM23553h16 = C1840Dp.m23553h(((C1840Dp) composerMo14944y.mo14900C(ElevationOverlayKt.m9637c())).getValue() + f4);
            final Modifier modifier19 = modifier2;
            final Shape shape17 = shapeM18089a;
            final long j119 = jM9420n;
            final BorderStroke borderStroke114 = borderStroke2;
            final float f110 = f4;
            final MutableInteractionSource mutableInteractionSource114 = mutableInteractionSource2;
            final boolean z1115 = z5;
            boolean z1116 = z5;
            CompositionLocalKt.m15170c(new ProvidedValue[]{ContentColorKt.m9483a().m15383d(Color.m17822h(j5)), ElevationOverlayKt.m9637c().m15383d(C1840Dp.m23551d(fM23553h16))}, ComposableLambdaKt.m16516e(-1391199439, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.SurfaceKt$Surface$5
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m10191b(Composer composer2, int i23) {
                    if ((i23 & 3) == 2 && composer2.mo14921b()) {
                        composer2.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1391199439, i23, -1, "androidx.compose.material.Surface.<anonymous> (Surface.kt:338)");
                    }
                    Modifier modifierM6836b = SelectableKt.m6836b(SurfaceKt.m10183g(InteractiveComponentSizeKt.m9728c(modifier19), shape17, SurfaceKt.m10184h(j119, (ElevationOverlay) composer2.mo14900C(ElevationOverlayKt.m9638d()), fM23553h16, composer2, 0), borderStroke114, f110), z2, mutableInteractionSource114, RippleKt.m9987f(false, 0.0f, 0L, composer2, 0, 7), z1115, null, function0, 16, null);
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
                    m10191b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54), composerMo14944y, ProvidedValue.f24868i | 48);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            modifier4 = modifier2;
            f5 = f4;
            j6 = jM9420n;
            shape2 = shapeM18089a;
            z6 = z1116;
            j7 = j5;
        } else {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i22 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i7 != 0) {
                    z4 = true;
                } else {
                    z4 = z3;
                }
                if (i9 != 0) {
                    shapeM18089a = RectangleShapeKt.m18089a();
                }
                if ((i5 & 32) != 0) {
                    i6 &= -458753;
                    jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                } else {
                    jM9420n = j3;
                }
                if ((i5 & 64) != 0) {
                    jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i6 >> 15) & 14);
                    i6 = (-3670017) & i6;
                } else {
                    jM9434b = j4;
                }
                if (i11 != 0) {
                    borderStroke2 = null;
                }
                if (i13 != 0) {
                    fM23553h = C1840Dp.m23553h(0);
                } else {
                    fM23553h = f3;
                }
                if (i15 != 0) {
                    z5 = z4;
                    i19 = i6;
                    modifier2 = modifier3;
                    mutableInteractionSource2 = null;
                    f4 = fM23553h;
                    j5 = jM9434b;
                } else {
                    f4 = fM23553h;
                    z5 = z4;
                    i19 = i6;
                    j5 = jM9434b;
                    modifier2 = modifier3;
                    mutableInteractionSource2 = mutableInteractionSource;
                }
            } else {
                if (i22 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i7 != 0) {
                    z4 = true;
                } else {
                    z4 = z3;
                }
                if (i9 != 0) {
                    shapeM18089a = RectangleShapeKt.m18089a();
                }
                if ((i5 & 32) != 0) {
                    i6 &= -458753;
                    jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                } else {
                    jM9420n = j3;
                }
                if ((i5 & 64) != 0) {
                    jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i6 >> 15) & 14);
                    i6 = (-3670017) & i6;
                } else {
                    jM9434b = j4;
                }
                if (i11 != 0) {
                    borderStroke2 = null;
                }
                if (i13 != 0) {
                    fM23553h = C1840Dp.m23553h(0);
                } else {
                    fM23553h = f3;
                }
                if (i15 != 0) {
                    z5 = z4;
                    i19 = i6;
                    modifier2 = modifier3;
                    mutableInteractionSource2 = null;
                    f4 = fM23553h;
                    j5 = jM9434b;
                } else {
                    f4 = fM23553h;
                    z5 = z4;
                    i19 = i6;
                    j5 = jM9434b;
                    modifier2 = modifier3;
                    mutableInteractionSource2 = mutableInteractionSource;
                }
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(262027249, i19, i17, "androidx.compose.material.Surface (Surface.kt:332)");
            }
            final float fM23553h17 = C1840Dp.m23553h(((C1840Dp) composerMo14944y.mo14900C(ElevationOverlayKt.m9637c())).getValue() + f4);
            final Modifier modifier110 = modifier2;
            final Shape shape18 = shapeM18089a;
            final long j1110 = jM9420n;
            final BorderStroke borderStroke115 = borderStroke2;
            final float f111 = f4;
            final MutableInteractionSource mutableInteractionSource115 = mutableInteractionSource2;
            final boolean z1117 = z5;
            boolean z1118 = z5;
            CompositionLocalKt.m15170c(new ProvidedValue[]{ContentColorKt.m9483a().m15383d(Color.m17822h(j5)), ElevationOverlayKt.m9637c().m15383d(C1840Dp.m23551d(fM23553h17))}, ComposableLambdaKt.m16516e(-1391199439, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.SurfaceKt$Surface$5
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m10191b(Composer composer2, int i23) {
                    if ((i23 & 3) == 2 && composer2.mo14921b()) {
                        composer2.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1391199439, i23, -1, "androidx.compose.material.Surface.<anonymous> (Surface.kt:338)");
                    }
                    Modifier modifierM6836b = SelectableKt.m6836b(SurfaceKt.m10183g(InteractiveComponentSizeKt.m9728c(modifier110), shape18, SurfaceKt.m10184h(j1110, (ElevationOverlay) composer2.mo14900C(ElevationOverlayKt.m9638d()), fM23553h17, composer2, 0), borderStroke115, f111), z2, mutableInteractionSource115, RippleKt.m9987f(false, 0.0f, 0L, composer2, 0, 7), z1117, null, function0, 16, null);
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
                    m10191b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54), composerMo14944y, ProvidedValue.f24868i | 48);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            modifier4 = modifier2;
            f5 = f4;
            j6 = jM9420n;
            shape2 = shapeM18089a;
            z6 = z1118;
            j7 = j5;
        }
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            final long j1111 = j7;
            final BorderStroke borderStroke116 = borderStroke2;
            final MutableInteractionSource mutableInteractionSource116 = mutableInteractionSource2;
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.SurfaceKt$Surface$6
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m10192b(Composer composer2, int i23) {
                    SurfaceKt.m10179c(z2, function0, modifier4, z6, shape2, j6, j1111, borderStroke116, f5, mutableInteractionSource116, function2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m10192b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x012a  */
    /* JADX WARN: Code duplicated, block: B:103:0x0130  */
    /* JADX WARN: Code duplicated, block: B:105:0x0136  */
    /* JADX WARN: Code duplicated, block: B:106:0x0139  */
    /* JADX WARN: Code duplicated, block: B:110:0x0140  */
    /* JADX WARN: Code duplicated, block: B:111:0x0148  */
    /* JADX WARN: Code duplicated, block: B:113:0x014f  */
    /* JADX WARN: Code duplicated, block: B:115:0x0155  */
    /* JADX WARN: Code duplicated, block: B:116:0x0158  */
    /* JADX WARN: Code duplicated, block: B:118:0x015f  */
    /* JADX WARN: Code duplicated, block: B:121:0x016b  */
    /* JADX WARN: Code duplicated, block: B:127:0x0188  */
    /* JADX WARN: Code duplicated, block: B:129:0x0196  */
    /* JADX WARN: Code duplicated, block: B:140:0x01b8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:141:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:142:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:144:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:145:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:147:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:150:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:151:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:154:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:155:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:158:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:160:0x0202  */
    /* JADX WARN: Code duplicated, block: B:161:0x0209  */
    /* JADX WARN: Code duplicated, block: B:163:0x020d  */
    /* JADX WARN: Code duplicated, block: B:164:0x0216  */
    /* JADX WARN: Code duplicated, block: B:167:0x0227  */
    /* JADX WARN: Code duplicated, block: B:170:0x0297  */
    /* JADX WARN: Code duplicated, block: B:174:0x02a7  */
    /* JADX WARN: Code duplicated, block: B:176:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x0071  */
    /* JADX WARN: Code duplicated, block: B:38:0x0076  */
    /* JADX WARN: Code duplicated, block: B:40:0x007a  */
    /* JADX WARN: Code duplicated, block: B:42:0x0082  */
    /* JADX WARN: Code duplicated, block: B:43:0x0085  */
    /* JADX WARN: Code duplicated, block: B:47:0x008c  */
    /* JADX WARN: Code duplicated, block: B:49:0x0091  */
    /* JADX WARN: Code duplicated, block: B:51:0x0095  */
    /* JADX WARN: Code duplicated, block: B:53:0x009d  */
    /* JADX WARN: Code duplicated, block: B:54:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:58:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:60:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:65:0x00be  */
    /* JADX WARN: Code duplicated, block: B:68:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:70:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:73:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:75:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:78:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:80:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:82:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:84:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:85:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:89:0x0105  */
    /* JADX WARN: Code duplicated, block: B:90:0x010a  */
    /* JADX WARN: Code duplicated, block: B:92:0x0110  */
    /* JADX WARN: Code duplicated, block: B:94:0x0116  */
    /* JADX WARN: Code duplicated, block: B:95:0x0119  */
    /* JADX WARN: Code duplicated, block: B:99:0x0123  */
    /* JADX INFO: renamed from: d */
    public static final void m10180d(final boolean z2, final Function1 function1, Modifier modifier, boolean z3, Shape shape, long j3, long j4, BorderStroke borderStroke, float f3, MutableInteractionSource mutableInteractionSource, final Function2 function2, Composer composer, final int i3, final int i4, final int i5) {
        int i6;
        Modifier modifier2;
        int i7;
        int i8;
        int i9;
        Shape shapeM18089a;
        int i10;
        int i11;
        BorderStroke borderStroke2;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        Modifier modifier3;
        boolean z4;
        long jM9420n;
        long jM9434b;
        float fM23553h;
        float f4;
        boolean z5;
        int i19;
        long j5;
        MutableInteractionSource mutableInteractionSource2;
        final Modifier modifier4;
        final float f5;
        final long j6;
        final Shape shape2;
        final boolean z6;
        long j7;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        int i20;
        int i21;
        Composer composerMo14944y = composer.mo14944y(1341569296);
        if ((i5 & 1) != 0) {
            i6 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i6 = (composerMo14944y.mo14938s(z2) ? 4 : 2) | i3;
        } else {
            i6 = i3;
        }
        if ((i5 & 2) != 0) {
            i6 |= 48;
        } else if ((i3 & 48) == 0) {
            i6 |= composerMo14944y.mo14911N(function1) ? 32 : 16;
        }
        int i22 = i5 & 4;
        if (i22 == 0) {
            if ((i3 & 384) == 0) {
                modifier2 = modifier;
                i6 |= composerMo14944y.mo14935p(modifier2) ? 256 : 128;
            }
            i7 = i5 & 8;
            if (i7 != 0) {
                if ((i3 & 3072) == 0) {
                    if (composerMo14944y.mo14938s(z3)) {
                        i8 = C13781a.f101803n;
                    } else {
                        i8 = 1024;
                    }
                    i6 |= i8;
                }
                i9 = 16 & i5;
                if (i9 != 0) {
                    if ((i3 & 24576) == 0) {
                        shapeM18089a = shape;
                        if (composerMo14944y.mo14935p(shapeM18089a)) {
                            i10 = Http2.INITIAL_MAX_FRAME_SIZE;
                        } else {
                            i10 = Segment.SIZE;
                        }
                        i6 |= i10;
                    }
                    if ((i3 & 196608) != 0) {
                        if ((i5 & 32) == 0 || !composerMo14944y.mo14941v(j3)) {
                            i21 = 65536;
                        } else {
                            i21 = 131072;
                        }
                        i6 |= i21;
                    }
                    if ((i3 & 1572864) != 0) {
                        if ((i5 & 64) == 0 || !composerMo14944y.mo14941v(j4)) {
                            i20 = 524288;
                        } else {
                            i20 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                        }
                        i6 |= i20;
                    }
                    i11 = 128 & i5;
                    if (i11 != 0) {
                        i6 |= 12582912;
                        borderStroke2 = borderStroke;
                    } else {
                        borderStroke2 = borderStroke;
                        if ((i3 & 12582912) == 0) {
                            if (composerMo14944y.mo14935p(borderStroke2)) {
                                i12 = 8388608;
                            } else {
                                i12 = 4194304;
                            }
                            i6 |= i12;
                        }
                    }
                    i13 = 256 & i5;
                    if (i13 != 0) {
                        i6 |= 100663296;
                    } else if ((i3 & 100663296) == 0) {
                        if (composerMo14944y.mo14939t(f3)) {
                            i14 = 67108864;
                        } else {
                            i14 = 33554432;
                        }
                        i6 |= i14;
                    }
                    i15 = i5 & 512;
                    if (i15 != 0) {
                        i6 |= DriveFile.MODE_READ_WRITE;
                    } else if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                        if (composerMo14944y.mo14935p(mutableInteractionSource)) {
                            i16 = DriveFile.MODE_WRITE_ONLY;
                        } else {
                            i16 = DriveFile.MODE_READ_ONLY;
                        }
                        i6 |= i16;
                    }
                    if ((1024 & i5) != 0) {
                        i17 = i4 | 6;
                    } else if ((i4 & 6) == 0) {
                        if (composerMo14944y.mo14911N(function2)) {
                            i18 = 4;
                        } else {
                            i18 = 2;
                        }
                        i17 = i4 | i18;
                    } else {
                        i17 = i4;
                    }
                    if ((i6 & 306783379) != 306783378 && (i17 & 3) == 2 && composerMo14944y.mo14921b()) {
                        composerMo14944y.mo14930k();
                        z6 = z3;
                        j6 = j3;
                        mutableInteractionSource2 = mutableInteractionSource;
                        shape2 = shapeM18089a;
                        modifier4 = modifier2;
                        j7 = j4;
                        f5 = f3;
                    } else {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0 || composerMo14944y.mo14931l()) {
                            if (i22 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i7 != 0) {
                                z4 = true;
                            } else {
                                z4 = z3;
                            }
                            if (i9 != 0) {
                                shapeM18089a = RectangleShapeKt.m18089a();
                            }
                            if ((i5 & 32) != 0) {
                                i6 &= -458753;
                                jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                            } else {
                                jM9420n = j3;
                            }
                            if ((i5 & 64) != 0) {
                                jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i6 >> 15) & 14);
                                i6 = (-3670017) & i6;
                            } else {
                                jM9434b = j4;
                            }
                            if (i11 != 0) {
                                borderStroke2 = null;
                            }
                            if (i13 != 0) {
                                fM23553h = C1840Dp.m23553h(0);
                            } else {
                                fM23553h = f3;
                            }
                            if (i15 != 0) {
                                z5 = z4;
                                i19 = i6;
                                modifier2 = modifier3;
                                mutableInteractionSource2 = null;
                                f4 = fM23553h;
                                j5 = jM9434b;
                            } else {
                                f4 = fM23553h;
                                z5 = z4;
                                i19 = i6;
                                j5 = jM9434b;
                                modifier2 = modifier3;
                            }
                            composerMo14944y.mo14903F();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(1341569296, i19, i17, "androidx.compose.material.Surface (Surface.kt:447)");
                            }
                            final float fM23553h2 = C1840Dp.m23553h(((C1840Dp) composerMo14944y.mo14900C(ElevationOverlayKt.m9637c())).getValue() + f4);
                            final Modifier modifier5 = modifier2;
                            final Shape shape3 = shapeM18089a;
                            final long j8 = jM9420n;
                            final BorderStroke borderStroke3 = borderStroke2;
                            final float f6 = f4;
                            final MutableInteractionSource mutableInteractionSource3 = mutableInteractionSource2;
                            final boolean z7 = z5;
                            boolean z8 = z5;
                            CompositionLocalKt.m15170c(new ProvidedValue[]{ContentColorKt.m9483a().m15383d(Color.m17822h(j5)), ElevationOverlayKt.m9637c().m15383d(C1840Dp.m23551d(fM23553h2))}, ComposableLambdaKt.m16516e(-311657392, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.SurfaceKt$Surface$7
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m10193b(Composer composer2, int i23) {
                                    if ((i23 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-311657392, i23, -1, "androidx.compose.material.Surface.<anonymous> (Surface.kt:453)");
                                    }
                                    Modifier modifierM6844b = ToggleableKt.m6844b(SurfaceKt.m10183g(InteractiveComponentSizeKt.m9728c(modifier5), shape3, SurfaceKt.m10184h(j8, (ElevationOverlay) composer2.mo14900C(ElevationOverlayKt.m9638d()), fM23553h2, composer2, 0), borderStroke3, f6), z2, mutableInteractionSource3, RippleKt.m9987f(false, 0.0f, 0L, composer2, 0, 7), z7, null, function1, 16, null);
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
                                    m10193b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54), composerMo14944y, ProvidedValue.f24868i | 48);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                            modifier4 = modifier2;
                            f5 = f4;
                            j6 = jM9420n;
                            shape2 = shapeM18089a;
                            z6 = z8;
                            j7 = j5;
                        } else {
                            composerMo14944y.mo14930k();
                            if ((32 & i5) != 0) {
                                i6 &= -458753;
                            }
                            if ((i5 & 64) != 0) {
                                i6 &= -3670017;
                            }
                            z5 = z3;
                            jM9420n = j3;
                            j5 = j4;
                            f4 = f3;
                            i19 = i6;
                        }
                        mutableInteractionSource2 = mutableInteractionSource;
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1341569296, i19, i17, "androidx.compose.material.Surface (Surface.kt:447)");
                        }
                        final float fM23553h3 = C1840Dp.m23553h(((C1840Dp) composerMo14944y.mo14900C(ElevationOverlayKt.m9637c())).getValue() + f4);
                        final Modifier modifier6 = modifier2;
                        final Shape shape4 = shapeM18089a;
                        final long j9 = jM9420n;
                        final BorderStroke borderStroke4 = borderStroke2;
                        final float f7 = f4;
                        final MutableInteractionSource mutableInteractionSource4 = mutableInteractionSource2;
                        final boolean z9 = z5;
                        boolean z10 = z5;
                        CompositionLocalKt.m15170c(new ProvidedValue[]{ContentColorKt.m9483a().m15383d(Color.m17822h(j5)), ElevationOverlayKt.m9637c().m15383d(C1840Dp.m23551d(fM23553h3))}, ComposableLambdaKt.m16516e(-311657392, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.SurfaceKt$Surface$7
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m10193b(Composer composer2, int i23) {
                                if ((i23 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-311657392, i23, -1, "androidx.compose.material.Surface.<anonymous> (Surface.kt:453)");
                                }
                                Modifier modifierM6844b = ToggleableKt.m6844b(SurfaceKt.m10183g(InteractiveComponentSizeKt.m9728c(modifier6), shape4, SurfaceKt.m10184h(j9, (ElevationOverlay) composer2.mo14900C(ElevationOverlayKt.m9638d()), fM23553h3, composer2, 0), borderStroke4, f7), z2, mutableInteractionSource4, RippleKt.m9987f(false, 0.0f, 0L, composer2, 0, 7), z9, null, function1, 16, null);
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
                                m10193b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, ProvidedValue.f24868i | 48);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier4 = modifier2;
                        f5 = f4;
                        j6 = jM9420n;
                        shape2 = shapeM18089a;
                        z6 = z10;
                        j7 = j5;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        final long j10 = j7;
                        final BorderStroke borderStroke5 = borderStroke2;
                        final MutableInteractionSource mutableInteractionSource5 = mutableInteractionSource2;
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.SurfaceKt$Surface$8
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m10194b(Composer composer2, int i23) {
                                SurfaceKt.m10180d(z2, function1, modifier4, z6, shape2, j6, j10, borderStroke5, f5, mutableInteractionSource5, function2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m10194b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i6 |= 24576;
                shapeM18089a = shape;
                if ((i3 & 196608) != 0) {
                    if ((i5 & 32) == 0) {
                        i21 = 65536;
                    } else {
                        i21 = 65536;
                    }
                    i6 |= i21;
                }
                if ((i3 & 1572864) != 0) {
                    if ((i5 & 64) == 0) {
                        i20 = 524288;
                    } else {
                        i20 = 524288;
                    }
                    i6 |= i20;
                }
                i11 = 128 & i5;
                if (i11 != 0) {
                    i6 |= 12582912;
                    borderStroke2 = borderStroke;
                } else {
                    borderStroke2 = borderStroke;
                    if ((i3 & 12582912) == 0) {
                        if (composerMo14944y.mo14935p(borderStroke2)) {
                            i12 = 8388608;
                        } else {
                            i12 = 4194304;
                        }
                        i6 |= i12;
                    }
                }
                i13 = 256 & i5;
                if (i13 != 0) {
                    i6 |= 100663296;
                } else if ((i3 & 100663296) == 0) {
                    if (composerMo14944y.mo14939t(f3)) {
                        i14 = 67108864;
                    } else {
                        i14 = 33554432;
                    }
                    i6 |= i14;
                }
                i15 = i5 & 512;
                if (i15 != 0) {
                    i6 |= DriveFile.MODE_READ_WRITE;
                } else if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                    if (composerMo14944y.mo14935p(mutableInteractionSource)) {
                        i16 = DriveFile.MODE_WRITE_ONLY;
                    } else {
                        i16 = DriveFile.MODE_READ_ONLY;
                    }
                    i6 |= i16;
                }
                if ((1024 & i5) != 0) {
                    i17 = i4 | 6;
                } else if ((i4 & 6) == 0) {
                    if (composerMo14944y.mo14911N(function2)) {
                        i18 = 4;
                    } else {
                        i18 = 2;
                    }
                    i17 = i4 | i18;
                } else {
                    i17 = i4;
                }
                if ((i6 & 306783379) != 306783378) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i22 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i7 != 0) {
                            z4 = true;
                        } else {
                            z4 = z3;
                        }
                        if (i9 != 0) {
                            shapeM18089a = RectangleShapeKt.m18089a();
                        }
                        if ((i5 & 32) != 0) {
                            i6 &= -458753;
                            jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                        } else {
                            jM9420n = j3;
                        }
                        if ((i5 & 64) != 0) {
                            jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i6 >> 15) & 14);
                            i6 = (-3670017) & i6;
                        } else {
                            jM9434b = j4;
                        }
                        if (i11 != 0) {
                            borderStroke2 = null;
                        }
                        if (i13 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        } else {
                            fM23553h = f3;
                        }
                        if (i15 != 0) {
                            z5 = z4;
                            i19 = i6;
                            modifier2 = modifier3;
                            mutableInteractionSource2 = null;
                            f4 = fM23553h;
                            j5 = jM9434b;
                        } else {
                            f4 = fM23553h;
                            z5 = z4;
                            i19 = i6;
                            j5 = jM9434b;
                            modifier2 = modifier3;
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                    } else {
                        if (i22 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i7 != 0) {
                            z4 = true;
                        } else {
                            z4 = z3;
                        }
                        if (i9 != 0) {
                            shapeM18089a = RectangleShapeKt.m18089a();
                        }
                        if ((i5 & 32) != 0) {
                            i6 &= -458753;
                            jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                        } else {
                            jM9420n = j3;
                        }
                        if ((i5 & 64) != 0) {
                            jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i6 >> 15) & 14);
                            i6 = (-3670017) & i6;
                        } else {
                            jM9434b = j4;
                        }
                        if (i11 != 0) {
                            borderStroke2 = null;
                        }
                        if (i13 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        } else {
                            fM23553h = f3;
                        }
                        if (i15 != 0) {
                            z5 = z4;
                            i19 = i6;
                            modifier2 = modifier3;
                            mutableInteractionSource2 = null;
                            f4 = fM23553h;
                            j5 = jM9434b;
                        } else {
                            f4 = fM23553h;
                            z5 = z4;
                            i19 = i6;
                            j5 = jM9434b;
                            modifier2 = modifier3;
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1341569296, i19, i17, "androidx.compose.material.Surface (Surface.kt:447)");
                    }
                    final float fM23553h4 = C1840Dp.m23553h(((C1840Dp) composerMo14944y.mo14900C(ElevationOverlayKt.m9637c())).getValue() + f4);
                    final Modifier modifier7 = modifier2;
                    final Shape shape5 = shapeM18089a;
                    final long j11 = jM9420n;
                    final BorderStroke borderStroke6 = borderStroke2;
                    final float f8 = f4;
                    final MutableInteractionSource mutableInteractionSource6 = mutableInteractionSource2;
                    final boolean z11 = z5;
                    boolean z12 = z5;
                    CompositionLocalKt.m15170c(new ProvidedValue[]{ContentColorKt.m9483a().m15383d(Color.m17822h(j5)), ElevationOverlayKt.m9637c().m15383d(C1840Dp.m23551d(fM23553h4))}, ComposableLambdaKt.m16516e(-311657392, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.SurfaceKt$Surface$7
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m10193b(Composer composer2, int i23) {
                            if ((i23 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-311657392, i23, -1, "androidx.compose.material.Surface.<anonymous> (Surface.kt:453)");
                            }
                            Modifier modifierM6844b = ToggleableKt.m6844b(SurfaceKt.m10183g(InteractiveComponentSizeKt.m9728c(modifier7), shape5, SurfaceKt.m10184h(j11, (ElevationOverlay) composer2.mo14900C(ElevationOverlayKt.m9638d()), fM23553h4, composer2, 0), borderStroke6, f8), z2, mutableInteractionSource6, RippleKt.m9987f(false, 0.0f, 0L, composer2, 0, 7), z11, null, function1, 16, null);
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
                            m10193b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, ProvidedValue.f24868i | 48);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier2;
                    f5 = f4;
                    j6 = jM9420n;
                    shape2 = shapeM18089a;
                    z6 = z12;
                    j7 = j5;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i22 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i7 != 0) {
                            z4 = true;
                        } else {
                            z4 = z3;
                        }
                        if (i9 != 0) {
                            shapeM18089a = RectangleShapeKt.m18089a();
                        }
                        if ((i5 & 32) != 0) {
                            i6 &= -458753;
                            jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                        } else {
                            jM9420n = j3;
                        }
                        if ((i5 & 64) != 0) {
                            jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i6 >> 15) & 14);
                            i6 = (-3670017) & i6;
                        } else {
                            jM9434b = j4;
                        }
                        if (i11 != 0) {
                            borderStroke2 = null;
                        }
                        if (i13 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        } else {
                            fM23553h = f3;
                        }
                        if (i15 != 0) {
                            z5 = z4;
                            i19 = i6;
                            modifier2 = modifier3;
                            mutableInteractionSource2 = null;
                            f4 = fM23553h;
                            j5 = jM9434b;
                        } else {
                            f4 = fM23553h;
                            z5 = z4;
                            i19 = i6;
                            j5 = jM9434b;
                            modifier2 = modifier3;
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                    } else {
                        if (i22 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i7 != 0) {
                            z4 = true;
                        } else {
                            z4 = z3;
                        }
                        if (i9 != 0) {
                            shapeM18089a = RectangleShapeKt.m18089a();
                        }
                        if ((i5 & 32) != 0) {
                            i6 &= -458753;
                            jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                        } else {
                            jM9420n = j3;
                        }
                        if ((i5 & 64) != 0) {
                            jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i6 >> 15) & 14);
                            i6 = (-3670017) & i6;
                        } else {
                            jM9434b = j4;
                        }
                        if (i11 != 0) {
                            borderStroke2 = null;
                        }
                        if (i13 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        } else {
                            fM23553h = f3;
                        }
                        if (i15 != 0) {
                            z5 = z4;
                            i19 = i6;
                            modifier2 = modifier3;
                            mutableInteractionSource2 = null;
                            f4 = fM23553h;
                            j5 = jM9434b;
                        } else {
                            f4 = fM23553h;
                            z5 = z4;
                            i19 = i6;
                            j5 = jM9434b;
                            modifier2 = modifier3;
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1341569296, i19, i17, "androidx.compose.material.Surface (Surface.kt:447)");
                    }
                    final float fM23553h5 = C1840Dp.m23553h(((C1840Dp) composerMo14944y.mo14900C(ElevationOverlayKt.m9637c())).getValue() + f4);
                    final Modifier modifier8 = modifier2;
                    final Shape shape6 = shapeM18089a;
                    final long j12 = jM9420n;
                    final BorderStroke borderStroke7 = borderStroke2;
                    final float f9 = f4;
                    final MutableInteractionSource mutableInteractionSource7 = mutableInteractionSource2;
                    final boolean z13 = z5;
                    boolean z14 = z5;
                    CompositionLocalKt.m15170c(new ProvidedValue[]{ContentColorKt.m9483a().m15383d(Color.m17822h(j5)), ElevationOverlayKt.m9637c().m15383d(C1840Dp.m23551d(fM23553h5))}, ComposableLambdaKt.m16516e(-311657392, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.SurfaceKt$Surface$7
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m10193b(Composer composer2, int i23) {
                            if ((i23 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-311657392, i23, -1, "androidx.compose.material.Surface.<anonymous> (Surface.kt:453)");
                            }
                            Modifier modifierM6844b = ToggleableKt.m6844b(SurfaceKt.m10183g(InteractiveComponentSizeKt.m9728c(modifier8), shape6, SurfaceKt.m10184h(j12, (ElevationOverlay) composer2.mo14900C(ElevationOverlayKt.m9638d()), fM23553h5, composer2, 0), borderStroke7, f9), z2, mutableInteractionSource7, RippleKt.m9987f(false, 0.0f, 0L, composer2, 0, 7), z13, null, function1, 16, null);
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
                            m10193b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, ProvidedValue.f24868i | 48);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier2;
                    f5 = f4;
                    j6 = jM9420n;
                    shape2 = shapeM18089a;
                    z6 = z14;
                    j7 = j5;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final long j13 = j7;
                    final BorderStroke borderStroke8 = borderStroke2;
                    final MutableInteractionSource mutableInteractionSource8 = mutableInteractionSource2;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.SurfaceKt$Surface$8
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m10194b(Composer composer2, int i23) {
                            SurfaceKt.m10180d(z2, function1, modifier4, z6, shape2, j6, j13, borderStroke8, f5, mutableInteractionSource8, function2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m10194b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i6 |= 3072;
            i9 = 16 & i5;
            if (i9 != 0) {
                if ((i3 & 24576) == 0) {
                    shapeM18089a = shape;
                    if (composerMo14944y.mo14935p(shapeM18089a)) {
                        i10 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i10 = Segment.SIZE;
                    }
                    i6 |= i10;
                }
                if ((i3 & 196608) != 0) {
                    if ((i5 & 32) == 0) {
                        i21 = 65536;
                    } else {
                        i21 = 65536;
                    }
                    i6 |= i21;
                }
                if ((i3 & 1572864) != 0) {
                    if ((i5 & 64) == 0) {
                        i20 = 524288;
                    } else {
                        i20 = 524288;
                    }
                    i6 |= i20;
                }
                i11 = 128 & i5;
                if (i11 != 0) {
                    i6 |= 12582912;
                    borderStroke2 = borderStroke;
                } else {
                    borderStroke2 = borderStroke;
                    if ((i3 & 12582912) == 0) {
                        if (composerMo14944y.mo14935p(borderStroke2)) {
                            i12 = 8388608;
                        } else {
                            i12 = 4194304;
                        }
                        i6 |= i12;
                    }
                }
                i13 = 256 & i5;
                if (i13 != 0) {
                    i6 |= 100663296;
                } else if ((i3 & 100663296) == 0) {
                    if (composerMo14944y.mo14939t(f3)) {
                        i14 = 67108864;
                    } else {
                        i14 = 33554432;
                    }
                    i6 |= i14;
                }
                i15 = i5 & 512;
                if (i15 != 0) {
                    i6 |= DriveFile.MODE_READ_WRITE;
                } else if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                    if (composerMo14944y.mo14935p(mutableInteractionSource)) {
                        i16 = DriveFile.MODE_WRITE_ONLY;
                    } else {
                        i16 = DriveFile.MODE_READ_ONLY;
                    }
                    i6 |= i16;
                }
                if ((1024 & i5) != 0) {
                    i17 = i4 | 6;
                } else if ((i4 & 6) == 0) {
                    if (composerMo14944y.mo14911N(function2)) {
                        i18 = 4;
                    } else {
                        i18 = 2;
                    }
                    i17 = i4 | i18;
                } else {
                    i17 = i4;
                }
                if ((i6 & 306783379) != 306783378) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i22 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i7 != 0) {
                            z4 = true;
                        } else {
                            z4 = z3;
                        }
                        if (i9 != 0) {
                            shapeM18089a = RectangleShapeKt.m18089a();
                        }
                        if ((i5 & 32) != 0) {
                            i6 &= -458753;
                            jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                        } else {
                            jM9420n = j3;
                        }
                        if ((i5 & 64) != 0) {
                            jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i6 >> 15) & 14);
                            i6 = (-3670017) & i6;
                        } else {
                            jM9434b = j4;
                        }
                        if (i11 != 0) {
                            borderStroke2 = null;
                        }
                        if (i13 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        } else {
                            fM23553h = f3;
                        }
                        if (i15 != 0) {
                            z5 = z4;
                            i19 = i6;
                            modifier2 = modifier3;
                            mutableInteractionSource2 = null;
                            f4 = fM23553h;
                            j5 = jM9434b;
                        } else {
                            f4 = fM23553h;
                            z5 = z4;
                            i19 = i6;
                            j5 = jM9434b;
                            modifier2 = modifier3;
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                    } else {
                        if (i22 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i7 != 0) {
                            z4 = true;
                        } else {
                            z4 = z3;
                        }
                        if (i9 != 0) {
                            shapeM18089a = RectangleShapeKt.m18089a();
                        }
                        if ((i5 & 32) != 0) {
                            i6 &= -458753;
                            jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                        } else {
                            jM9420n = j3;
                        }
                        if ((i5 & 64) != 0) {
                            jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i6 >> 15) & 14);
                            i6 = (-3670017) & i6;
                        } else {
                            jM9434b = j4;
                        }
                        if (i11 != 0) {
                            borderStroke2 = null;
                        }
                        if (i13 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        } else {
                            fM23553h = f3;
                        }
                        if (i15 != 0) {
                            z5 = z4;
                            i19 = i6;
                            modifier2 = modifier3;
                            mutableInteractionSource2 = null;
                            f4 = fM23553h;
                            j5 = jM9434b;
                        } else {
                            f4 = fM23553h;
                            z5 = z4;
                            i19 = i6;
                            j5 = jM9434b;
                            modifier2 = modifier3;
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1341569296, i19, i17, "androidx.compose.material.Surface (Surface.kt:447)");
                    }
                    final float fM23553h6 = C1840Dp.m23553h(((C1840Dp) composerMo14944y.mo14900C(ElevationOverlayKt.m9637c())).getValue() + f4);
                    final Modifier modifier9 = modifier2;
                    final Shape shape7 = shapeM18089a;
                    final long j14 = jM9420n;
                    final BorderStroke borderStroke9 = borderStroke2;
                    final float f10 = f4;
                    final MutableInteractionSource mutableInteractionSource9 = mutableInteractionSource2;
                    final boolean z15 = z5;
                    boolean z16 = z5;
                    CompositionLocalKt.m15170c(new ProvidedValue[]{ContentColorKt.m9483a().m15383d(Color.m17822h(j5)), ElevationOverlayKt.m9637c().m15383d(C1840Dp.m23551d(fM23553h6))}, ComposableLambdaKt.m16516e(-311657392, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.SurfaceKt$Surface$7
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m10193b(Composer composer2, int i23) {
                            if ((i23 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-311657392, i23, -1, "androidx.compose.material.Surface.<anonymous> (Surface.kt:453)");
                            }
                            Modifier modifierM6844b = ToggleableKt.m6844b(SurfaceKt.m10183g(InteractiveComponentSizeKt.m9728c(modifier9), shape7, SurfaceKt.m10184h(j14, (ElevationOverlay) composer2.mo14900C(ElevationOverlayKt.m9638d()), fM23553h6, composer2, 0), borderStroke9, f10), z2, mutableInteractionSource9, RippleKt.m9987f(false, 0.0f, 0L, composer2, 0, 7), z15, null, function1, 16, null);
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
                            m10193b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, ProvidedValue.f24868i | 48);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier2;
                    f5 = f4;
                    j6 = jM9420n;
                    shape2 = shapeM18089a;
                    z6 = z16;
                    j7 = j5;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i22 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i7 != 0) {
                            z4 = true;
                        } else {
                            z4 = z3;
                        }
                        if (i9 != 0) {
                            shapeM18089a = RectangleShapeKt.m18089a();
                        }
                        if ((i5 & 32) != 0) {
                            i6 &= -458753;
                            jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                        } else {
                            jM9420n = j3;
                        }
                        if ((i5 & 64) != 0) {
                            jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i6 >> 15) & 14);
                            i6 = (-3670017) & i6;
                        } else {
                            jM9434b = j4;
                        }
                        if (i11 != 0) {
                            borderStroke2 = null;
                        }
                        if (i13 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        } else {
                            fM23553h = f3;
                        }
                        if (i15 != 0) {
                            z5 = z4;
                            i19 = i6;
                            modifier2 = modifier3;
                            mutableInteractionSource2 = null;
                            f4 = fM23553h;
                            j5 = jM9434b;
                        } else {
                            f4 = fM23553h;
                            z5 = z4;
                            i19 = i6;
                            j5 = jM9434b;
                            modifier2 = modifier3;
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                    } else {
                        if (i22 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i7 != 0) {
                            z4 = true;
                        } else {
                            z4 = z3;
                        }
                        if (i9 != 0) {
                            shapeM18089a = RectangleShapeKt.m18089a();
                        }
                        if ((i5 & 32) != 0) {
                            i6 &= -458753;
                            jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                        } else {
                            jM9420n = j3;
                        }
                        if ((i5 & 64) != 0) {
                            jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i6 >> 15) & 14);
                            i6 = (-3670017) & i6;
                        } else {
                            jM9434b = j4;
                        }
                        if (i11 != 0) {
                            borderStroke2 = null;
                        }
                        if (i13 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        } else {
                            fM23553h = f3;
                        }
                        if (i15 != 0) {
                            z5 = z4;
                            i19 = i6;
                            modifier2 = modifier3;
                            mutableInteractionSource2 = null;
                            f4 = fM23553h;
                            j5 = jM9434b;
                        } else {
                            f4 = fM23553h;
                            z5 = z4;
                            i19 = i6;
                            j5 = jM9434b;
                            modifier2 = modifier3;
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1341569296, i19, i17, "androidx.compose.material.Surface (Surface.kt:447)");
                    }
                    final float fM23553h7 = C1840Dp.m23553h(((C1840Dp) composerMo14944y.mo14900C(ElevationOverlayKt.m9637c())).getValue() + f4);
                    final Modifier modifier10 = modifier2;
                    final Shape shape8 = shapeM18089a;
                    final long j15 = jM9420n;
                    final BorderStroke borderStroke10 = borderStroke2;
                    final float f11 = f4;
                    final MutableInteractionSource mutableInteractionSource10 = mutableInteractionSource2;
                    final boolean z17 = z5;
                    boolean z18 = z5;
                    CompositionLocalKt.m15170c(new ProvidedValue[]{ContentColorKt.m9483a().m15383d(Color.m17822h(j5)), ElevationOverlayKt.m9637c().m15383d(C1840Dp.m23551d(fM23553h7))}, ComposableLambdaKt.m16516e(-311657392, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.SurfaceKt$Surface$7
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m10193b(Composer composer2, int i23) {
                            if ((i23 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-311657392, i23, -1, "androidx.compose.material.Surface.<anonymous> (Surface.kt:453)");
                            }
                            Modifier modifierM6844b = ToggleableKt.m6844b(SurfaceKt.m10183g(InteractiveComponentSizeKt.m9728c(modifier10), shape8, SurfaceKt.m10184h(j15, (ElevationOverlay) composer2.mo14900C(ElevationOverlayKt.m9638d()), fM23553h7, composer2, 0), borderStroke10, f11), z2, mutableInteractionSource10, RippleKt.m9987f(false, 0.0f, 0L, composer2, 0, 7), z17, null, function1, 16, null);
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
                            m10193b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, ProvidedValue.f24868i | 48);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier2;
                    f5 = f4;
                    j6 = jM9420n;
                    shape2 = shapeM18089a;
                    z6 = z18;
                    j7 = j5;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final long j16 = j7;
                    final BorderStroke borderStroke11 = borderStroke2;
                    final MutableInteractionSource mutableInteractionSource11 = mutableInteractionSource2;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.SurfaceKt$Surface$8
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m10194b(Composer composer2, int i23) {
                            SurfaceKt.m10180d(z2, function1, modifier4, z6, shape2, j6, j16, borderStroke11, f5, mutableInteractionSource11, function2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m10194b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i6 |= 24576;
            shapeM18089a = shape;
            if ((i3 & 196608) != 0) {
                if ((i5 & 32) == 0) {
                    i21 = 65536;
                } else {
                    i21 = 65536;
                }
                i6 |= i21;
            }
            if ((i3 & 1572864) != 0) {
                if ((i5 & 64) == 0) {
                    i20 = 524288;
                } else {
                    i20 = 524288;
                }
                i6 |= i20;
            }
            i11 = 128 & i5;
            if (i11 != 0) {
                i6 |= 12582912;
                borderStroke2 = borderStroke;
            } else {
                borderStroke2 = borderStroke;
                if ((i3 & 12582912) == 0) {
                    if (composerMo14944y.mo14935p(borderStroke2)) {
                        i12 = 8388608;
                    } else {
                        i12 = 4194304;
                    }
                    i6 |= i12;
                }
            }
            i13 = 256 & i5;
            if (i13 != 0) {
                i6 |= 100663296;
            } else if ((i3 & 100663296) == 0) {
                if (composerMo14944y.mo14939t(f3)) {
                    i14 = 67108864;
                } else {
                    i14 = 33554432;
                }
                i6 |= i14;
            }
            i15 = i5 & 512;
            if (i15 != 0) {
                i6 |= DriveFile.MODE_READ_WRITE;
            } else if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                if (composerMo14944y.mo14935p(mutableInteractionSource)) {
                    i16 = DriveFile.MODE_WRITE_ONLY;
                } else {
                    i16 = DriveFile.MODE_READ_ONLY;
                }
                i6 |= i16;
            }
            if ((1024 & i5) != 0) {
                i17 = i4 | 6;
            } else if ((i4 & 6) == 0) {
                if (composerMo14944y.mo14911N(function2)) {
                    i18 = 4;
                } else {
                    i18 = 2;
                }
                i17 = i4 | i18;
            } else {
                i17 = i4;
            }
            if ((i6 & 306783379) != 306783378) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i22 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i7 != 0) {
                        z4 = true;
                    } else {
                        z4 = z3;
                    }
                    if (i9 != 0) {
                        shapeM18089a = RectangleShapeKt.m18089a();
                    }
                    if ((i5 & 32) != 0) {
                        i6 &= -458753;
                        jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                    } else {
                        jM9420n = j3;
                    }
                    if ((i5 & 64) != 0) {
                        jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i6 >> 15) & 14);
                        i6 = (-3670017) & i6;
                    } else {
                        jM9434b = j4;
                    }
                    if (i11 != 0) {
                        borderStroke2 = null;
                    }
                    if (i13 != 0) {
                        fM23553h = C1840Dp.m23553h(0);
                    } else {
                        fM23553h = f3;
                    }
                    if (i15 != 0) {
                        z5 = z4;
                        i19 = i6;
                        modifier2 = modifier3;
                        mutableInteractionSource2 = null;
                        f4 = fM23553h;
                        j5 = jM9434b;
                    } else {
                        f4 = fM23553h;
                        z5 = z4;
                        i19 = i6;
                        j5 = jM9434b;
                        modifier2 = modifier3;
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                } else {
                    if (i22 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i7 != 0) {
                        z4 = true;
                    } else {
                        z4 = z3;
                    }
                    if (i9 != 0) {
                        shapeM18089a = RectangleShapeKt.m18089a();
                    }
                    if ((i5 & 32) != 0) {
                        i6 &= -458753;
                        jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                    } else {
                        jM9420n = j3;
                    }
                    if ((i5 & 64) != 0) {
                        jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i6 >> 15) & 14);
                        i6 = (-3670017) & i6;
                    } else {
                        jM9434b = j4;
                    }
                    if (i11 != 0) {
                        borderStroke2 = null;
                    }
                    if (i13 != 0) {
                        fM23553h = C1840Dp.m23553h(0);
                    } else {
                        fM23553h = f3;
                    }
                    if (i15 != 0) {
                        z5 = z4;
                        i19 = i6;
                        modifier2 = modifier3;
                        mutableInteractionSource2 = null;
                        f4 = fM23553h;
                        j5 = jM9434b;
                    } else {
                        f4 = fM23553h;
                        z5 = z4;
                        i19 = i6;
                        j5 = jM9434b;
                        modifier2 = modifier3;
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1341569296, i19, i17, "androidx.compose.material.Surface (Surface.kt:447)");
                }
                final float fM23553h8 = C1840Dp.m23553h(((C1840Dp) composerMo14944y.mo14900C(ElevationOverlayKt.m9637c())).getValue() + f4);
                final Modifier modifier11 = modifier2;
                final Shape shape9 = shapeM18089a;
                final long j17 = jM9420n;
                final BorderStroke borderStroke12 = borderStroke2;
                final float f12 = f4;
                final MutableInteractionSource mutableInteractionSource12 = mutableInteractionSource2;
                final boolean z19 = z5;
                boolean z110 = z5;
                CompositionLocalKt.m15170c(new ProvidedValue[]{ContentColorKt.m9483a().m15383d(Color.m17822h(j5)), ElevationOverlayKt.m9637c().m15383d(C1840Dp.m23551d(fM23553h8))}, ComposableLambdaKt.m16516e(-311657392, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.SurfaceKt$Surface$7
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m10193b(Composer composer2, int i23) {
                        if ((i23 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-311657392, i23, -1, "androidx.compose.material.Surface.<anonymous> (Surface.kt:453)");
                        }
                        Modifier modifierM6844b = ToggleableKt.m6844b(SurfaceKt.m10183g(InteractiveComponentSizeKt.m9728c(modifier11), shape9, SurfaceKt.m10184h(j17, (ElevationOverlay) composer2.mo14900C(ElevationOverlayKt.m9638d()), fM23553h8, composer2, 0), borderStroke12, f12), z2, mutableInteractionSource12, RippleKt.m9987f(false, 0.0f, 0L, composer2, 0, 7), z19, null, function1, 16, null);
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
                        m10193b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, ProvidedValue.f24868i | 48);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier4 = modifier2;
                f5 = f4;
                j6 = jM9420n;
                shape2 = shapeM18089a;
                z6 = z110;
                j7 = j5;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i22 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i7 != 0) {
                        z4 = true;
                    } else {
                        z4 = z3;
                    }
                    if (i9 != 0) {
                        shapeM18089a = RectangleShapeKt.m18089a();
                    }
                    if ((i5 & 32) != 0) {
                        i6 &= -458753;
                        jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                    } else {
                        jM9420n = j3;
                    }
                    if ((i5 & 64) != 0) {
                        jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i6 >> 15) & 14);
                        i6 = (-3670017) & i6;
                    } else {
                        jM9434b = j4;
                    }
                    if (i11 != 0) {
                        borderStroke2 = null;
                    }
                    if (i13 != 0) {
                        fM23553h = C1840Dp.m23553h(0);
                    } else {
                        fM23553h = f3;
                    }
                    if (i15 != 0) {
                        z5 = z4;
                        i19 = i6;
                        modifier2 = modifier3;
                        mutableInteractionSource2 = null;
                        f4 = fM23553h;
                        j5 = jM9434b;
                    } else {
                        f4 = fM23553h;
                        z5 = z4;
                        i19 = i6;
                        j5 = jM9434b;
                        modifier2 = modifier3;
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                } else {
                    if (i22 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i7 != 0) {
                        z4 = true;
                    } else {
                        z4 = z3;
                    }
                    if (i9 != 0) {
                        shapeM18089a = RectangleShapeKt.m18089a();
                    }
                    if ((i5 & 32) != 0) {
                        i6 &= -458753;
                        jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                    } else {
                        jM9420n = j3;
                    }
                    if ((i5 & 64) != 0) {
                        jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i6 >> 15) & 14);
                        i6 = (-3670017) & i6;
                    } else {
                        jM9434b = j4;
                    }
                    if (i11 != 0) {
                        borderStroke2 = null;
                    }
                    if (i13 != 0) {
                        fM23553h = C1840Dp.m23553h(0);
                    } else {
                        fM23553h = f3;
                    }
                    if (i15 != 0) {
                        z5 = z4;
                        i19 = i6;
                        modifier2 = modifier3;
                        mutableInteractionSource2 = null;
                        f4 = fM23553h;
                        j5 = jM9434b;
                    } else {
                        f4 = fM23553h;
                        z5 = z4;
                        i19 = i6;
                        j5 = jM9434b;
                        modifier2 = modifier3;
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1341569296, i19, i17, "androidx.compose.material.Surface (Surface.kt:447)");
                }
                final float fM23553h9 = C1840Dp.m23553h(((C1840Dp) composerMo14944y.mo14900C(ElevationOverlayKt.m9637c())).getValue() + f4);
                final Modifier modifier12 = modifier2;
                final Shape shape10 = shapeM18089a;
                final long j18 = jM9420n;
                final BorderStroke borderStroke13 = borderStroke2;
                final float f13 = f4;
                final MutableInteractionSource mutableInteractionSource13 = mutableInteractionSource2;
                final boolean z111 = z5;
                boolean z112 = z5;
                CompositionLocalKt.m15170c(new ProvidedValue[]{ContentColorKt.m9483a().m15383d(Color.m17822h(j5)), ElevationOverlayKt.m9637c().m15383d(C1840Dp.m23551d(fM23553h9))}, ComposableLambdaKt.m16516e(-311657392, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.SurfaceKt$Surface$7
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m10193b(Composer composer2, int i23) {
                        if ((i23 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-311657392, i23, -1, "androidx.compose.material.Surface.<anonymous> (Surface.kt:453)");
                        }
                        Modifier modifierM6844b = ToggleableKt.m6844b(SurfaceKt.m10183g(InteractiveComponentSizeKt.m9728c(modifier12), shape10, SurfaceKt.m10184h(j18, (ElevationOverlay) composer2.mo14900C(ElevationOverlayKt.m9638d()), fM23553h9, composer2, 0), borderStroke13, f13), z2, mutableInteractionSource13, RippleKt.m9987f(false, 0.0f, 0L, composer2, 0, 7), z111, null, function1, 16, null);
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
                        m10193b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, ProvidedValue.f24868i | 48);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier4 = modifier2;
                f5 = f4;
                j6 = jM9420n;
                shape2 = shapeM18089a;
                z6 = z112;
                j7 = j5;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final long j19 = j7;
                final BorderStroke borderStroke14 = borderStroke2;
                final MutableInteractionSource mutableInteractionSource14 = mutableInteractionSource2;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.SurfaceKt$Surface$8
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m10194b(Composer composer2, int i23) {
                        SurfaceKt.m10180d(z2, function1, modifier4, z6, shape2, j6, j19, borderStroke14, f5, mutableInteractionSource14, function2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m10194b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i6 |= 384;
        modifier2 = modifier;
        i7 = i5 & 8;
        if (i7 != 0) {
            if ((i3 & 3072) == 0) {
                if (composerMo14944y.mo14938s(z3)) {
                    i8 = C13781a.f101803n;
                } else {
                    i8 = 1024;
                }
                i6 |= i8;
            }
            i9 = 16 & i5;
            if (i9 != 0) {
                if ((i3 & 24576) == 0) {
                    shapeM18089a = shape;
                    if (composerMo14944y.mo14935p(shapeM18089a)) {
                        i10 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i10 = Segment.SIZE;
                    }
                    i6 |= i10;
                }
                if ((i3 & 196608) != 0) {
                    if ((i5 & 32) == 0) {
                        i21 = 65536;
                    } else {
                        i21 = 65536;
                    }
                    i6 |= i21;
                }
                if ((i3 & 1572864) != 0) {
                    if ((i5 & 64) == 0) {
                        i20 = 524288;
                    } else {
                        i20 = 524288;
                    }
                    i6 |= i20;
                }
                i11 = 128 & i5;
                if (i11 != 0) {
                    i6 |= 12582912;
                    borderStroke2 = borderStroke;
                } else {
                    borderStroke2 = borderStroke;
                    if ((i3 & 12582912) == 0) {
                        if (composerMo14944y.mo14935p(borderStroke2)) {
                            i12 = 8388608;
                        } else {
                            i12 = 4194304;
                        }
                        i6 |= i12;
                    }
                }
                i13 = 256 & i5;
                if (i13 != 0) {
                    i6 |= 100663296;
                } else if ((i3 & 100663296) == 0) {
                    if (composerMo14944y.mo14939t(f3)) {
                        i14 = 67108864;
                    } else {
                        i14 = 33554432;
                    }
                    i6 |= i14;
                }
                i15 = i5 & 512;
                if (i15 != 0) {
                    i6 |= DriveFile.MODE_READ_WRITE;
                } else if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                    if (composerMo14944y.mo14935p(mutableInteractionSource)) {
                        i16 = DriveFile.MODE_WRITE_ONLY;
                    } else {
                        i16 = DriveFile.MODE_READ_ONLY;
                    }
                    i6 |= i16;
                }
                if ((1024 & i5) != 0) {
                    i17 = i4 | 6;
                } else if ((i4 & 6) == 0) {
                    if (composerMo14944y.mo14911N(function2)) {
                        i18 = 4;
                    } else {
                        i18 = 2;
                    }
                    i17 = i4 | i18;
                } else {
                    i17 = i4;
                }
                if ((i6 & 306783379) != 306783378) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i22 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i7 != 0) {
                            z4 = true;
                        } else {
                            z4 = z3;
                        }
                        if (i9 != 0) {
                            shapeM18089a = RectangleShapeKt.m18089a();
                        }
                        if ((i5 & 32) != 0) {
                            i6 &= -458753;
                            jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                        } else {
                            jM9420n = j3;
                        }
                        if ((i5 & 64) != 0) {
                            jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i6 >> 15) & 14);
                            i6 = (-3670017) & i6;
                        } else {
                            jM9434b = j4;
                        }
                        if (i11 != 0) {
                            borderStroke2 = null;
                        }
                        if (i13 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        } else {
                            fM23553h = f3;
                        }
                        if (i15 != 0) {
                            z5 = z4;
                            i19 = i6;
                            modifier2 = modifier3;
                            mutableInteractionSource2 = null;
                            f4 = fM23553h;
                            j5 = jM9434b;
                        } else {
                            f4 = fM23553h;
                            z5 = z4;
                            i19 = i6;
                            j5 = jM9434b;
                            modifier2 = modifier3;
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                    } else {
                        if (i22 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i7 != 0) {
                            z4 = true;
                        } else {
                            z4 = z3;
                        }
                        if (i9 != 0) {
                            shapeM18089a = RectangleShapeKt.m18089a();
                        }
                        if ((i5 & 32) != 0) {
                            i6 &= -458753;
                            jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                        } else {
                            jM9420n = j3;
                        }
                        if ((i5 & 64) != 0) {
                            jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i6 >> 15) & 14);
                            i6 = (-3670017) & i6;
                        } else {
                            jM9434b = j4;
                        }
                        if (i11 != 0) {
                            borderStroke2 = null;
                        }
                        if (i13 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        } else {
                            fM23553h = f3;
                        }
                        if (i15 != 0) {
                            z5 = z4;
                            i19 = i6;
                            modifier2 = modifier3;
                            mutableInteractionSource2 = null;
                            f4 = fM23553h;
                            j5 = jM9434b;
                        } else {
                            f4 = fM23553h;
                            z5 = z4;
                            i19 = i6;
                            j5 = jM9434b;
                            modifier2 = modifier3;
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1341569296, i19, i17, "androidx.compose.material.Surface (Surface.kt:447)");
                    }
                    final float fM23553h10 = C1840Dp.m23553h(((C1840Dp) composerMo14944y.mo14900C(ElevationOverlayKt.m9637c())).getValue() + f4);
                    final Modifier modifier13 = modifier2;
                    final Shape shape11 = shapeM18089a;
                    final long j110 = jM9420n;
                    final BorderStroke borderStroke15 = borderStroke2;
                    final float f14 = f4;
                    final MutableInteractionSource mutableInteractionSource15 = mutableInteractionSource2;
                    final boolean z113 = z5;
                    boolean z114 = z5;
                    CompositionLocalKt.m15170c(new ProvidedValue[]{ContentColorKt.m9483a().m15383d(Color.m17822h(j5)), ElevationOverlayKt.m9637c().m15383d(C1840Dp.m23551d(fM23553h10))}, ComposableLambdaKt.m16516e(-311657392, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.SurfaceKt$Surface$7
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m10193b(Composer composer2, int i23) {
                            if ((i23 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-311657392, i23, -1, "androidx.compose.material.Surface.<anonymous> (Surface.kt:453)");
                            }
                            Modifier modifierM6844b = ToggleableKt.m6844b(SurfaceKt.m10183g(InteractiveComponentSizeKt.m9728c(modifier13), shape11, SurfaceKt.m10184h(j110, (ElevationOverlay) composer2.mo14900C(ElevationOverlayKt.m9638d()), fM23553h10, composer2, 0), borderStroke15, f14), z2, mutableInteractionSource15, RippleKt.m9987f(false, 0.0f, 0L, composer2, 0, 7), z113, null, function1, 16, null);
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
                            m10193b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, ProvidedValue.f24868i | 48);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier2;
                    f5 = f4;
                    j6 = jM9420n;
                    shape2 = shapeM18089a;
                    z6 = z114;
                    j7 = j5;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i22 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i7 != 0) {
                            z4 = true;
                        } else {
                            z4 = z3;
                        }
                        if (i9 != 0) {
                            shapeM18089a = RectangleShapeKt.m18089a();
                        }
                        if ((i5 & 32) != 0) {
                            i6 &= -458753;
                            jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                        } else {
                            jM9420n = j3;
                        }
                        if ((i5 & 64) != 0) {
                            jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i6 >> 15) & 14);
                            i6 = (-3670017) & i6;
                        } else {
                            jM9434b = j4;
                        }
                        if (i11 != 0) {
                            borderStroke2 = null;
                        }
                        if (i13 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        } else {
                            fM23553h = f3;
                        }
                        if (i15 != 0) {
                            z5 = z4;
                            i19 = i6;
                            modifier2 = modifier3;
                            mutableInteractionSource2 = null;
                            f4 = fM23553h;
                            j5 = jM9434b;
                        } else {
                            f4 = fM23553h;
                            z5 = z4;
                            i19 = i6;
                            j5 = jM9434b;
                            modifier2 = modifier3;
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                    } else {
                        if (i22 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i7 != 0) {
                            z4 = true;
                        } else {
                            z4 = z3;
                        }
                        if (i9 != 0) {
                            shapeM18089a = RectangleShapeKt.m18089a();
                        }
                        if ((i5 & 32) != 0) {
                            i6 &= -458753;
                            jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                        } else {
                            jM9420n = j3;
                        }
                        if ((i5 & 64) != 0) {
                            jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i6 >> 15) & 14);
                            i6 = (-3670017) & i6;
                        } else {
                            jM9434b = j4;
                        }
                        if (i11 != 0) {
                            borderStroke2 = null;
                        }
                        if (i13 != 0) {
                            fM23553h = C1840Dp.m23553h(0);
                        } else {
                            fM23553h = f3;
                        }
                        if (i15 != 0) {
                            z5 = z4;
                            i19 = i6;
                            modifier2 = modifier3;
                            mutableInteractionSource2 = null;
                            f4 = fM23553h;
                            j5 = jM9434b;
                        } else {
                            f4 = fM23553h;
                            z5 = z4;
                            i19 = i6;
                            j5 = jM9434b;
                            modifier2 = modifier3;
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1341569296, i19, i17, "androidx.compose.material.Surface (Surface.kt:447)");
                    }
                    final float fM23553h11 = C1840Dp.m23553h(((C1840Dp) composerMo14944y.mo14900C(ElevationOverlayKt.m9637c())).getValue() + f4);
                    final Modifier modifier14 = modifier2;
                    final Shape shape12 = shapeM18089a;
                    final long j111 = jM9420n;
                    final BorderStroke borderStroke16 = borderStroke2;
                    final float f15 = f4;
                    final MutableInteractionSource mutableInteractionSource16 = mutableInteractionSource2;
                    final boolean z115 = z5;
                    boolean z116 = z5;
                    CompositionLocalKt.m15170c(new ProvidedValue[]{ContentColorKt.m9483a().m15383d(Color.m17822h(j5)), ElevationOverlayKt.m9637c().m15383d(C1840Dp.m23551d(fM23553h11))}, ComposableLambdaKt.m16516e(-311657392, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.SurfaceKt$Surface$7
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m10193b(Composer composer2, int i23) {
                            if ((i23 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-311657392, i23, -1, "androidx.compose.material.Surface.<anonymous> (Surface.kt:453)");
                            }
                            Modifier modifierM6844b = ToggleableKt.m6844b(SurfaceKt.m10183g(InteractiveComponentSizeKt.m9728c(modifier14), shape12, SurfaceKt.m10184h(j111, (ElevationOverlay) composer2.mo14900C(ElevationOverlayKt.m9638d()), fM23553h11, composer2, 0), borderStroke16, f15), z2, mutableInteractionSource16, RippleKt.m9987f(false, 0.0f, 0L, composer2, 0, 7), z115, null, function1, 16, null);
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
                            m10193b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, ProvidedValue.f24868i | 48);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier2;
                    f5 = f4;
                    j6 = jM9420n;
                    shape2 = shapeM18089a;
                    z6 = z116;
                    j7 = j5;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final long j112 = j7;
                    final BorderStroke borderStroke17 = borderStroke2;
                    final MutableInteractionSource mutableInteractionSource17 = mutableInteractionSource2;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.SurfaceKt$Surface$8
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m10194b(Composer composer2, int i23) {
                            SurfaceKt.m10180d(z2, function1, modifier4, z6, shape2, j6, j112, borderStroke17, f5, mutableInteractionSource17, function2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m10194b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i6 |= 24576;
            shapeM18089a = shape;
            if ((i3 & 196608) != 0) {
                if ((i5 & 32) == 0) {
                    i21 = 65536;
                } else {
                    i21 = 65536;
                }
                i6 |= i21;
            }
            if ((i3 & 1572864) != 0) {
                if ((i5 & 64) == 0) {
                    i20 = 524288;
                } else {
                    i20 = 524288;
                }
                i6 |= i20;
            }
            i11 = 128 & i5;
            if (i11 != 0) {
                i6 |= 12582912;
                borderStroke2 = borderStroke;
            } else {
                borderStroke2 = borderStroke;
                if ((i3 & 12582912) == 0) {
                    if (composerMo14944y.mo14935p(borderStroke2)) {
                        i12 = 8388608;
                    } else {
                        i12 = 4194304;
                    }
                    i6 |= i12;
                }
            }
            i13 = 256 & i5;
            if (i13 != 0) {
                i6 |= 100663296;
            } else if ((i3 & 100663296) == 0) {
                if (composerMo14944y.mo14939t(f3)) {
                    i14 = 67108864;
                } else {
                    i14 = 33554432;
                }
                i6 |= i14;
            }
            i15 = i5 & 512;
            if (i15 != 0) {
                i6 |= DriveFile.MODE_READ_WRITE;
            } else if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                if (composerMo14944y.mo14935p(mutableInteractionSource)) {
                    i16 = DriveFile.MODE_WRITE_ONLY;
                } else {
                    i16 = DriveFile.MODE_READ_ONLY;
                }
                i6 |= i16;
            }
            if ((1024 & i5) != 0) {
                i17 = i4 | 6;
            } else if ((i4 & 6) == 0) {
                if (composerMo14944y.mo14911N(function2)) {
                    i18 = 4;
                } else {
                    i18 = 2;
                }
                i17 = i4 | i18;
            } else {
                i17 = i4;
            }
            if ((i6 & 306783379) != 306783378) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i22 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i7 != 0) {
                        z4 = true;
                    } else {
                        z4 = z3;
                    }
                    if (i9 != 0) {
                        shapeM18089a = RectangleShapeKt.m18089a();
                    }
                    if ((i5 & 32) != 0) {
                        i6 &= -458753;
                        jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                    } else {
                        jM9420n = j3;
                    }
                    if ((i5 & 64) != 0) {
                        jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i6 >> 15) & 14);
                        i6 = (-3670017) & i6;
                    } else {
                        jM9434b = j4;
                    }
                    if (i11 != 0) {
                        borderStroke2 = null;
                    }
                    if (i13 != 0) {
                        fM23553h = C1840Dp.m23553h(0);
                    } else {
                        fM23553h = f3;
                    }
                    if (i15 != 0) {
                        z5 = z4;
                        i19 = i6;
                        modifier2 = modifier3;
                        mutableInteractionSource2 = null;
                        f4 = fM23553h;
                        j5 = jM9434b;
                    } else {
                        f4 = fM23553h;
                        z5 = z4;
                        i19 = i6;
                        j5 = jM9434b;
                        modifier2 = modifier3;
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                } else {
                    if (i22 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i7 != 0) {
                        z4 = true;
                    } else {
                        z4 = z3;
                    }
                    if (i9 != 0) {
                        shapeM18089a = RectangleShapeKt.m18089a();
                    }
                    if ((i5 & 32) != 0) {
                        i6 &= -458753;
                        jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                    } else {
                        jM9420n = j3;
                    }
                    if ((i5 & 64) != 0) {
                        jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i6 >> 15) & 14);
                        i6 = (-3670017) & i6;
                    } else {
                        jM9434b = j4;
                    }
                    if (i11 != 0) {
                        borderStroke2 = null;
                    }
                    if (i13 != 0) {
                        fM23553h = C1840Dp.m23553h(0);
                    } else {
                        fM23553h = f3;
                    }
                    if (i15 != 0) {
                        z5 = z4;
                        i19 = i6;
                        modifier2 = modifier3;
                        mutableInteractionSource2 = null;
                        f4 = fM23553h;
                        j5 = jM9434b;
                    } else {
                        f4 = fM23553h;
                        z5 = z4;
                        i19 = i6;
                        j5 = jM9434b;
                        modifier2 = modifier3;
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1341569296, i19, i17, "androidx.compose.material.Surface (Surface.kt:447)");
                }
                final float fM23553h12 = C1840Dp.m23553h(((C1840Dp) composerMo14944y.mo14900C(ElevationOverlayKt.m9637c())).getValue() + f4);
                final Modifier modifier15 = modifier2;
                final Shape shape13 = shapeM18089a;
                final long j113 = jM9420n;
                final BorderStroke borderStroke18 = borderStroke2;
                final float f16 = f4;
                final MutableInteractionSource mutableInteractionSource18 = mutableInteractionSource2;
                final boolean z117 = z5;
                boolean z118 = z5;
                CompositionLocalKt.m15170c(new ProvidedValue[]{ContentColorKt.m9483a().m15383d(Color.m17822h(j5)), ElevationOverlayKt.m9637c().m15383d(C1840Dp.m23551d(fM23553h12))}, ComposableLambdaKt.m16516e(-311657392, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.SurfaceKt$Surface$7
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m10193b(Composer composer2, int i23) {
                        if ((i23 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-311657392, i23, -1, "androidx.compose.material.Surface.<anonymous> (Surface.kt:453)");
                        }
                        Modifier modifierM6844b = ToggleableKt.m6844b(SurfaceKt.m10183g(InteractiveComponentSizeKt.m9728c(modifier15), shape13, SurfaceKt.m10184h(j113, (ElevationOverlay) composer2.mo14900C(ElevationOverlayKt.m9638d()), fM23553h12, composer2, 0), borderStroke18, f16), z2, mutableInteractionSource18, RippleKt.m9987f(false, 0.0f, 0L, composer2, 0, 7), z117, null, function1, 16, null);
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
                        m10193b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, ProvidedValue.f24868i | 48);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier4 = modifier2;
                f5 = f4;
                j6 = jM9420n;
                shape2 = shapeM18089a;
                z6 = z118;
                j7 = j5;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i22 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i7 != 0) {
                        z4 = true;
                    } else {
                        z4 = z3;
                    }
                    if (i9 != 0) {
                        shapeM18089a = RectangleShapeKt.m18089a();
                    }
                    if ((i5 & 32) != 0) {
                        i6 &= -458753;
                        jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                    } else {
                        jM9420n = j3;
                    }
                    if ((i5 & 64) != 0) {
                        jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i6 >> 15) & 14);
                        i6 = (-3670017) & i6;
                    } else {
                        jM9434b = j4;
                    }
                    if (i11 != 0) {
                        borderStroke2 = null;
                    }
                    if (i13 != 0) {
                        fM23553h = C1840Dp.m23553h(0);
                    } else {
                        fM23553h = f3;
                    }
                    if (i15 != 0) {
                        z5 = z4;
                        i19 = i6;
                        modifier2 = modifier3;
                        mutableInteractionSource2 = null;
                        f4 = fM23553h;
                        j5 = jM9434b;
                    } else {
                        f4 = fM23553h;
                        z5 = z4;
                        i19 = i6;
                        j5 = jM9434b;
                        modifier2 = modifier3;
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                } else {
                    if (i22 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i7 != 0) {
                        z4 = true;
                    } else {
                        z4 = z3;
                    }
                    if (i9 != 0) {
                        shapeM18089a = RectangleShapeKt.m18089a();
                    }
                    if ((i5 & 32) != 0) {
                        i6 &= -458753;
                        jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                    } else {
                        jM9420n = j3;
                    }
                    if ((i5 & 64) != 0) {
                        jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i6 >> 15) & 14);
                        i6 = (-3670017) & i6;
                    } else {
                        jM9434b = j4;
                    }
                    if (i11 != 0) {
                        borderStroke2 = null;
                    }
                    if (i13 != 0) {
                        fM23553h = C1840Dp.m23553h(0);
                    } else {
                        fM23553h = f3;
                    }
                    if (i15 != 0) {
                        z5 = z4;
                        i19 = i6;
                        modifier2 = modifier3;
                        mutableInteractionSource2 = null;
                        f4 = fM23553h;
                        j5 = jM9434b;
                    } else {
                        f4 = fM23553h;
                        z5 = z4;
                        i19 = i6;
                        j5 = jM9434b;
                        modifier2 = modifier3;
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1341569296, i19, i17, "androidx.compose.material.Surface (Surface.kt:447)");
                }
                final float fM23553h13 = C1840Dp.m23553h(((C1840Dp) composerMo14944y.mo14900C(ElevationOverlayKt.m9637c())).getValue() + f4);
                final Modifier modifier16 = modifier2;
                final Shape shape14 = shapeM18089a;
                final long j114 = jM9420n;
                final BorderStroke borderStroke19 = borderStroke2;
                final float f17 = f4;
                final MutableInteractionSource mutableInteractionSource19 = mutableInteractionSource2;
                final boolean z119 = z5;
                boolean z1110 = z5;
                CompositionLocalKt.m15170c(new ProvidedValue[]{ContentColorKt.m9483a().m15383d(Color.m17822h(j5)), ElevationOverlayKt.m9637c().m15383d(C1840Dp.m23551d(fM23553h13))}, ComposableLambdaKt.m16516e(-311657392, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.SurfaceKt$Surface$7
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m10193b(Composer composer2, int i23) {
                        if ((i23 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-311657392, i23, -1, "androidx.compose.material.Surface.<anonymous> (Surface.kt:453)");
                        }
                        Modifier modifierM6844b = ToggleableKt.m6844b(SurfaceKt.m10183g(InteractiveComponentSizeKt.m9728c(modifier16), shape14, SurfaceKt.m10184h(j114, (ElevationOverlay) composer2.mo14900C(ElevationOverlayKt.m9638d()), fM23553h13, composer2, 0), borderStroke19, f17), z2, mutableInteractionSource19, RippleKt.m9987f(false, 0.0f, 0L, composer2, 0, 7), z119, null, function1, 16, null);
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
                        m10193b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, ProvidedValue.f24868i | 48);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier4 = modifier2;
                f5 = f4;
                j6 = jM9420n;
                shape2 = shapeM18089a;
                z6 = z1110;
                j7 = j5;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final long j115 = j7;
                final BorderStroke borderStroke110 = borderStroke2;
                final MutableInteractionSource mutableInteractionSource110 = mutableInteractionSource2;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.SurfaceKt$Surface$8
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m10194b(Composer composer2, int i23) {
                        SurfaceKt.m10180d(z2, function1, modifier4, z6, shape2, j6, j115, borderStroke110, f5, mutableInteractionSource110, function2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m10194b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i6 |= 3072;
        i9 = 16 & i5;
        if (i9 != 0) {
            if ((i3 & 24576) == 0) {
                shapeM18089a = shape;
                if (composerMo14944y.mo14935p(shapeM18089a)) {
                    i10 = Http2.INITIAL_MAX_FRAME_SIZE;
                } else {
                    i10 = Segment.SIZE;
                }
                i6 |= i10;
            }
            if ((i3 & 196608) != 0) {
                if ((i5 & 32) == 0) {
                    i21 = 65536;
                } else {
                    i21 = 65536;
                }
                i6 |= i21;
            }
            if ((i3 & 1572864) != 0) {
                if ((i5 & 64) == 0) {
                    i20 = 524288;
                } else {
                    i20 = 524288;
                }
                i6 |= i20;
            }
            i11 = 128 & i5;
            if (i11 != 0) {
                i6 |= 12582912;
                borderStroke2 = borderStroke;
            } else {
                borderStroke2 = borderStroke;
                if ((i3 & 12582912) == 0) {
                    if (composerMo14944y.mo14935p(borderStroke2)) {
                        i12 = 8388608;
                    } else {
                        i12 = 4194304;
                    }
                    i6 |= i12;
                }
            }
            i13 = 256 & i5;
            if (i13 != 0) {
                i6 |= 100663296;
            } else if ((i3 & 100663296) == 0) {
                if (composerMo14944y.mo14939t(f3)) {
                    i14 = 67108864;
                } else {
                    i14 = 33554432;
                }
                i6 |= i14;
            }
            i15 = i5 & 512;
            if (i15 != 0) {
                i6 |= DriveFile.MODE_READ_WRITE;
            } else if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                if (composerMo14944y.mo14935p(mutableInteractionSource)) {
                    i16 = DriveFile.MODE_WRITE_ONLY;
                } else {
                    i16 = DriveFile.MODE_READ_ONLY;
                }
                i6 |= i16;
            }
            if ((1024 & i5) != 0) {
                i17 = i4 | 6;
            } else if ((i4 & 6) == 0) {
                if (composerMo14944y.mo14911N(function2)) {
                    i18 = 4;
                } else {
                    i18 = 2;
                }
                i17 = i4 | i18;
            } else {
                i17 = i4;
            }
            if ((i6 & 306783379) != 306783378) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i22 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i7 != 0) {
                        z4 = true;
                    } else {
                        z4 = z3;
                    }
                    if (i9 != 0) {
                        shapeM18089a = RectangleShapeKt.m18089a();
                    }
                    if ((i5 & 32) != 0) {
                        i6 &= -458753;
                        jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                    } else {
                        jM9420n = j3;
                    }
                    if ((i5 & 64) != 0) {
                        jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i6 >> 15) & 14);
                        i6 = (-3670017) & i6;
                    } else {
                        jM9434b = j4;
                    }
                    if (i11 != 0) {
                        borderStroke2 = null;
                    }
                    if (i13 != 0) {
                        fM23553h = C1840Dp.m23553h(0);
                    } else {
                        fM23553h = f3;
                    }
                    if (i15 != 0) {
                        z5 = z4;
                        i19 = i6;
                        modifier2 = modifier3;
                        mutableInteractionSource2 = null;
                        f4 = fM23553h;
                        j5 = jM9434b;
                    } else {
                        f4 = fM23553h;
                        z5 = z4;
                        i19 = i6;
                        j5 = jM9434b;
                        modifier2 = modifier3;
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                } else {
                    if (i22 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i7 != 0) {
                        z4 = true;
                    } else {
                        z4 = z3;
                    }
                    if (i9 != 0) {
                        shapeM18089a = RectangleShapeKt.m18089a();
                    }
                    if ((i5 & 32) != 0) {
                        i6 &= -458753;
                        jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                    } else {
                        jM9420n = j3;
                    }
                    if ((i5 & 64) != 0) {
                        jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i6 >> 15) & 14);
                        i6 = (-3670017) & i6;
                    } else {
                        jM9434b = j4;
                    }
                    if (i11 != 0) {
                        borderStroke2 = null;
                    }
                    if (i13 != 0) {
                        fM23553h = C1840Dp.m23553h(0);
                    } else {
                        fM23553h = f3;
                    }
                    if (i15 != 0) {
                        z5 = z4;
                        i19 = i6;
                        modifier2 = modifier3;
                        mutableInteractionSource2 = null;
                        f4 = fM23553h;
                        j5 = jM9434b;
                    } else {
                        f4 = fM23553h;
                        z5 = z4;
                        i19 = i6;
                        j5 = jM9434b;
                        modifier2 = modifier3;
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1341569296, i19, i17, "androidx.compose.material.Surface (Surface.kt:447)");
                }
                final float fM23553h14 = C1840Dp.m23553h(((C1840Dp) composerMo14944y.mo14900C(ElevationOverlayKt.m9637c())).getValue() + f4);
                final Modifier modifier17 = modifier2;
                final Shape shape15 = shapeM18089a;
                final long j116 = jM9420n;
                final BorderStroke borderStroke111 = borderStroke2;
                final float f18 = f4;
                final MutableInteractionSource mutableInteractionSource111 = mutableInteractionSource2;
                final boolean z1111 = z5;
                boolean z1112 = z5;
                CompositionLocalKt.m15170c(new ProvidedValue[]{ContentColorKt.m9483a().m15383d(Color.m17822h(j5)), ElevationOverlayKt.m9637c().m15383d(C1840Dp.m23551d(fM23553h14))}, ComposableLambdaKt.m16516e(-311657392, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.SurfaceKt$Surface$7
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m10193b(Composer composer2, int i23) {
                        if ((i23 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-311657392, i23, -1, "androidx.compose.material.Surface.<anonymous> (Surface.kt:453)");
                        }
                        Modifier modifierM6844b = ToggleableKt.m6844b(SurfaceKt.m10183g(InteractiveComponentSizeKt.m9728c(modifier17), shape15, SurfaceKt.m10184h(j116, (ElevationOverlay) composer2.mo14900C(ElevationOverlayKt.m9638d()), fM23553h14, composer2, 0), borderStroke111, f18), z2, mutableInteractionSource111, RippleKt.m9987f(false, 0.0f, 0L, composer2, 0, 7), z1111, null, function1, 16, null);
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
                        m10193b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, ProvidedValue.f24868i | 48);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier4 = modifier2;
                f5 = f4;
                j6 = jM9420n;
                shape2 = shapeM18089a;
                z6 = z1112;
                j7 = j5;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i22 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i7 != 0) {
                        z4 = true;
                    } else {
                        z4 = z3;
                    }
                    if (i9 != 0) {
                        shapeM18089a = RectangleShapeKt.m18089a();
                    }
                    if ((i5 & 32) != 0) {
                        i6 &= -458753;
                        jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                    } else {
                        jM9420n = j3;
                    }
                    if ((i5 & 64) != 0) {
                        jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i6 >> 15) & 14);
                        i6 = (-3670017) & i6;
                    } else {
                        jM9434b = j4;
                    }
                    if (i11 != 0) {
                        borderStroke2 = null;
                    }
                    if (i13 != 0) {
                        fM23553h = C1840Dp.m23553h(0);
                    } else {
                        fM23553h = f3;
                    }
                    if (i15 != 0) {
                        z5 = z4;
                        i19 = i6;
                        modifier2 = modifier3;
                        mutableInteractionSource2 = null;
                        f4 = fM23553h;
                        j5 = jM9434b;
                    } else {
                        f4 = fM23553h;
                        z5 = z4;
                        i19 = i6;
                        j5 = jM9434b;
                        modifier2 = modifier3;
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                } else {
                    if (i22 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i7 != 0) {
                        z4 = true;
                    } else {
                        z4 = z3;
                    }
                    if (i9 != 0) {
                        shapeM18089a = RectangleShapeKt.m18089a();
                    }
                    if ((i5 & 32) != 0) {
                        i6 &= -458753;
                        jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                    } else {
                        jM9420n = j3;
                    }
                    if ((i5 & 64) != 0) {
                        jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i6 >> 15) & 14);
                        i6 = (-3670017) & i6;
                    } else {
                        jM9434b = j4;
                    }
                    if (i11 != 0) {
                        borderStroke2 = null;
                    }
                    if (i13 != 0) {
                        fM23553h = C1840Dp.m23553h(0);
                    } else {
                        fM23553h = f3;
                    }
                    if (i15 != 0) {
                        z5 = z4;
                        i19 = i6;
                        modifier2 = modifier3;
                        mutableInteractionSource2 = null;
                        f4 = fM23553h;
                        j5 = jM9434b;
                    } else {
                        f4 = fM23553h;
                        z5 = z4;
                        i19 = i6;
                        j5 = jM9434b;
                        modifier2 = modifier3;
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1341569296, i19, i17, "androidx.compose.material.Surface (Surface.kt:447)");
                }
                final float fM23553h15 = C1840Dp.m23553h(((C1840Dp) composerMo14944y.mo14900C(ElevationOverlayKt.m9637c())).getValue() + f4);
                final Modifier modifier18 = modifier2;
                final Shape shape16 = shapeM18089a;
                final long j117 = jM9420n;
                final BorderStroke borderStroke112 = borderStroke2;
                final float f19 = f4;
                final MutableInteractionSource mutableInteractionSource112 = mutableInteractionSource2;
                final boolean z1113 = z5;
                boolean z1114 = z5;
                CompositionLocalKt.m15170c(new ProvidedValue[]{ContentColorKt.m9483a().m15383d(Color.m17822h(j5)), ElevationOverlayKt.m9637c().m15383d(C1840Dp.m23551d(fM23553h15))}, ComposableLambdaKt.m16516e(-311657392, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.SurfaceKt$Surface$7
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m10193b(Composer composer2, int i23) {
                        if ((i23 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-311657392, i23, -1, "androidx.compose.material.Surface.<anonymous> (Surface.kt:453)");
                        }
                        Modifier modifierM6844b = ToggleableKt.m6844b(SurfaceKt.m10183g(InteractiveComponentSizeKt.m9728c(modifier18), shape16, SurfaceKt.m10184h(j117, (ElevationOverlay) composer2.mo14900C(ElevationOverlayKt.m9638d()), fM23553h15, composer2, 0), borderStroke112, f19), z2, mutableInteractionSource112, RippleKt.m9987f(false, 0.0f, 0L, composer2, 0, 7), z1113, null, function1, 16, null);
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
                        m10193b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, ProvidedValue.f24868i | 48);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier4 = modifier2;
                f5 = f4;
                j6 = jM9420n;
                shape2 = shapeM18089a;
                z6 = z1114;
                j7 = j5;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final long j118 = j7;
                final BorderStroke borderStroke113 = borderStroke2;
                final MutableInteractionSource mutableInteractionSource113 = mutableInteractionSource2;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.SurfaceKt$Surface$8
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m10194b(Composer composer2, int i23) {
                        SurfaceKt.m10180d(z2, function1, modifier4, z6, shape2, j6, j118, borderStroke113, f5, mutableInteractionSource113, function2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m10194b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i6 |= 24576;
        shapeM18089a = shape;
        if ((i3 & 196608) != 0) {
            if ((i5 & 32) == 0) {
                i21 = 65536;
            } else {
                i21 = 65536;
            }
            i6 |= i21;
        }
        if ((i3 & 1572864) != 0) {
            if ((i5 & 64) == 0) {
                i20 = 524288;
            } else {
                i20 = 524288;
            }
            i6 |= i20;
        }
        i11 = 128 & i5;
        if (i11 != 0) {
            i6 |= 12582912;
            borderStroke2 = borderStroke;
        } else {
            borderStroke2 = borderStroke;
            if ((i3 & 12582912) == 0) {
                if (composerMo14944y.mo14935p(borderStroke2)) {
                    i12 = 8388608;
                } else {
                    i12 = 4194304;
                }
                i6 |= i12;
            }
        }
        i13 = 256 & i5;
        if (i13 != 0) {
            i6 |= 100663296;
        } else if ((i3 & 100663296) == 0) {
            if (composerMo14944y.mo14939t(f3)) {
                i14 = 67108864;
            } else {
                i14 = 33554432;
            }
            i6 |= i14;
        }
        i15 = i5 & 512;
        if (i15 != 0) {
            i6 |= DriveFile.MODE_READ_WRITE;
        } else if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
            if (composerMo14944y.mo14935p(mutableInteractionSource)) {
                i16 = DriveFile.MODE_WRITE_ONLY;
            } else {
                i16 = DriveFile.MODE_READ_ONLY;
            }
            i6 |= i16;
        }
        if ((1024 & i5) != 0) {
            i17 = i4 | 6;
        } else if ((i4 & 6) == 0) {
            if (composerMo14944y.mo14911N(function2)) {
                i18 = 4;
            } else {
                i18 = 2;
            }
            i17 = i4 | i18;
        } else {
            i17 = i4;
        }
        if ((i6 & 306783379) != 306783378) {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i22 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i7 != 0) {
                    z4 = true;
                } else {
                    z4 = z3;
                }
                if (i9 != 0) {
                    shapeM18089a = RectangleShapeKt.m18089a();
                }
                if ((i5 & 32) != 0) {
                    i6 &= -458753;
                    jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                } else {
                    jM9420n = j3;
                }
                if ((i5 & 64) != 0) {
                    jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i6 >> 15) & 14);
                    i6 = (-3670017) & i6;
                } else {
                    jM9434b = j4;
                }
                if (i11 != 0) {
                    borderStroke2 = null;
                }
                if (i13 != 0) {
                    fM23553h = C1840Dp.m23553h(0);
                } else {
                    fM23553h = f3;
                }
                if (i15 != 0) {
                    z5 = z4;
                    i19 = i6;
                    modifier2 = modifier3;
                    mutableInteractionSource2 = null;
                    f4 = fM23553h;
                    j5 = jM9434b;
                } else {
                    f4 = fM23553h;
                    z5 = z4;
                    i19 = i6;
                    j5 = jM9434b;
                    modifier2 = modifier3;
                    mutableInteractionSource2 = mutableInteractionSource;
                }
            } else {
                if (i22 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i7 != 0) {
                    z4 = true;
                } else {
                    z4 = z3;
                }
                if (i9 != 0) {
                    shapeM18089a = RectangleShapeKt.m18089a();
                }
                if ((i5 & 32) != 0) {
                    i6 &= -458753;
                    jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                } else {
                    jM9420n = j3;
                }
                if ((i5 & 64) != 0) {
                    jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i6 >> 15) & 14);
                    i6 = (-3670017) & i6;
                } else {
                    jM9434b = j4;
                }
                if (i11 != 0) {
                    borderStroke2 = null;
                }
                if (i13 != 0) {
                    fM23553h = C1840Dp.m23553h(0);
                } else {
                    fM23553h = f3;
                }
                if (i15 != 0) {
                    z5 = z4;
                    i19 = i6;
                    modifier2 = modifier3;
                    mutableInteractionSource2 = null;
                    f4 = fM23553h;
                    j5 = jM9434b;
                } else {
                    f4 = fM23553h;
                    z5 = z4;
                    i19 = i6;
                    j5 = jM9434b;
                    modifier2 = modifier3;
                    mutableInteractionSource2 = mutableInteractionSource;
                }
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(1341569296, i19, i17, "androidx.compose.material.Surface (Surface.kt:447)");
            }
            final float fM23553h16 = C1840Dp.m23553h(((C1840Dp) composerMo14944y.mo14900C(ElevationOverlayKt.m9637c())).getValue() + f4);
            final Modifier modifier19 = modifier2;
            final Shape shape17 = shapeM18089a;
            final long j119 = jM9420n;
            final BorderStroke borderStroke114 = borderStroke2;
            final float f110 = f4;
            final MutableInteractionSource mutableInteractionSource114 = mutableInteractionSource2;
            final boolean z1115 = z5;
            boolean z1116 = z5;
            CompositionLocalKt.m15170c(new ProvidedValue[]{ContentColorKt.m9483a().m15383d(Color.m17822h(j5)), ElevationOverlayKt.m9637c().m15383d(C1840Dp.m23551d(fM23553h16))}, ComposableLambdaKt.m16516e(-311657392, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.SurfaceKt$Surface$7
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m10193b(Composer composer2, int i23) {
                    if ((i23 & 3) == 2 && composer2.mo14921b()) {
                        composer2.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-311657392, i23, -1, "androidx.compose.material.Surface.<anonymous> (Surface.kt:453)");
                    }
                    Modifier modifierM6844b = ToggleableKt.m6844b(SurfaceKt.m10183g(InteractiveComponentSizeKt.m9728c(modifier19), shape17, SurfaceKt.m10184h(j119, (ElevationOverlay) composer2.mo14900C(ElevationOverlayKt.m9638d()), fM23553h16, composer2, 0), borderStroke114, f110), z2, mutableInteractionSource114, RippleKt.m9987f(false, 0.0f, 0L, composer2, 0, 7), z1115, null, function1, 16, null);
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
                    m10193b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54), composerMo14944y, ProvidedValue.f24868i | 48);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            modifier4 = modifier2;
            f5 = f4;
            j6 = jM9420n;
            shape2 = shapeM18089a;
            z6 = z1116;
            j7 = j5;
        } else {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i22 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i7 != 0) {
                    z4 = true;
                } else {
                    z4 = z3;
                }
                if (i9 != 0) {
                    shapeM18089a = RectangleShapeKt.m18089a();
                }
                if ((i5 & 32) != 0) {
                    i6 &= -458753;
                    jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                } else {
                    jM9420n = j3;
                }
                if ((i5 & 64) != 0) {
                    jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i6 >> 15) & 14);
                    i6 = (-3670017) & i6;
                } else {
                    jM9434b = j4;
                }
                if (i11 != 0) {
                    borderStroke2 = null;
                }
                if (i13 != 0) {
                    fM23553h = C1840Dp.m23553h(0);
                } else {
                    fM23553h = f3;
                }
                if (i15 != 0) {
                    z5 = z4;
                    i19 = i6;
                    modifier2 = modifier3;
                    mutableInteractionSource2 = null;
                    f4 = fM23553h;
                    j5 = jM9434b;
                } else {
                    f4 = fM23553h;
                    z5 = z4;
                    i19 = i6;
                    j5 = jM9434b;
                    modifier2 = modifier3;
                    mutableInteractionSource2 = mutableInteractionSource;
                }
            } else {
                if (i22 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i7 != 0) {
                    z4 = true;
                } else {
                    z4 = z3;
                }
                if (i9 != 0) {
                    shapeM18089a = RectangleShapeKt.m18089a();
                }
                if ((i5 & 32) != 0) {
                    i6 &= -458753;
                    jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                } else {
                    jM9420n = j3;
                }
                if ((i5 & 64) != 0) {
                    jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i6 >> 15) & 14);
                    i6 = (-3670017) & i6;
                } else {
                    jM9434b = j4;
                }
                if (i11 != 0) {
                    borderStroke2 = null;
                }
                if (i13 != 0) {
                    fM23553h = C1840Dp.m23553h(0);
                } else {
                    fM23553h = f3;
                }
                if (i15 != 0) {
                    z5 = z4;
                    i19 = i6;
                    modifier2 = modifier3;
                    mutableInteractionSource2 = null;
                    f4 = fM23553h;
                    j5 = jM9434b;
                } else {
                    f4 = fM23553h;
                    z5 = z4;
                    i19 = i6;
                    j5 = jM9434b;
                    modifier2 = modifier3;
                    mutableInteractionSource2 = mutableInteractionSource;
                }
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(1341569296, i19, i17, "androidx.compose.material.Surface (Surface.kt:447)");
            }
            final float fM23553h17 = C1840Dp.m23553h(((C1840Dp) composerMo14944y.mo14900C(ElevationOverlayKt.m9637c())).getValue() + f4);
            final Modifier modifier110 = modifier2;
            final Shape shape18 = shapeM18089a;
            final long j1110 = jM9420n;
            final BorderStroke borderStroke115 = borderStroke2;
            final float f111 = f4;
            final MutableInteractionSource mutableInteractionSource115 = mutableInteractionSource2;
            final boolean z1117 = z5;
            boolean z1118 = z5;
            CompositionLocalKt.m15170c(new ProvidedValue[]{ContentColorKt.m9483a().m15383d(Color.m17822h(j5)), ElevationOverlayKt.m9637c().m15383d(C1840Dp.m23551d(fM23553h17))}, ComposableLambdaKt.m16516e(-311657392, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.SurfaceKt$Surface$7
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m10193b(Composer composer2, int i23) {
                    if ((i23 & 3) == 2 && composer2.mo14921b()) {
                        composer2.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-311657392, i23, -1, "androidx.compose.material.Surface.<anonymous> (Surface.kt:453)");
                    }
                    Modifier modifierM6844b = ToggleableKt.m6844b(SurfaceKt.m10183g(InteractiveComponentSizeKt.m9728c(modifier110), shape18, SurfaceKt.m10184h(j1110, (ElevationOverlay) composer2.mo14900C(ElevationOverlayKt.m9638d()), fM23553h17, composer2, 0), borderStroke115, f111), z2, mutableInteractionSource115, RippleKt.m9987f(false, 0.0f, 0L, composer2, 0, 7), z1117, null, function1, 16, null);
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
                    m10193b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54), composerMo14944y, ProvidedValue.f24868i | 48);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            modifier4 = modifier2;
            f5 = f4;
            j6 = jM9420n;
            shape2 = shapeM18089a;
            z6 = z1118;
            j7 = j5;
        }
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            final long j1111 = j7;
            final BorderStroke borderStroke116 = borderStroke2;
            final MutableInteractionSource mutableInteractionSource116 = mutableInteractionSource2;
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.SurfaceKt$Surface$8
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m10194b(Composer composer2, int i23) {
                    SurfaceKt.m10180d(z2, function1, modifier4, z6, shape2, j6, j1111, borderStroke116, f5, mutableInteractionSource116, function2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m10194b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static final Modifier m10183g(Modifier modifier, Shape shape, long j3, BorderStroke borderStroke, float f3) {
        return ClipKt.m17131a(BackgroundKt.m3851a(ShadowKt.m17183b(modifier, f3, shape, false, 0L, 0L, 24, null).mo2732j0(borderStroke != null ? BorderKt.m3907e(Modifier.INSTANCE, borderStroke, shape) : Modifier.INSTANCE), j3, shape), shape);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public static final long m10184h(long j3, ElevationOverlay elevationOverlay, float f3, Composer composer, int i3) {
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(1561611256, i3, -1, "androidx.compose.material.surfaceColorAtElevation (Surface.kt:495)");
        }
        if (!Color.m17828n(j3, MaterialTheme.f13391a.m9756a(composer, 6).m9420n()) || elevationOverlay == null) {
            composer.mo14936q(1082239839);
            composer.mo14933n();
        } else {
            composer.mo14936q(1082171732);
            j3 = elevationOverlay.mo9489a(j3, f3, composer, (i3 & 14) | ((i3 >> 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ((i3 << 3) & 896));
            composer.mo14933n();
        }
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return j3;
    }
}
