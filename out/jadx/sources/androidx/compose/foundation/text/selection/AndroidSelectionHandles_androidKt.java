package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.text.Handle;
import androidx.compose.p005ui.AbsoluteAlignment;
import androidx.compose.p005ui.Alignment;
import androidx.compose.p005ui.ComposedModifierKt;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.draw.CacheDrawScope;
import androidx.compose.p005ui.draw.DrawModifierKt;
import androidx.compose.p005ui.draw.DrawResult;
import androidx.compose.p005ui.geometry.Offset;
import androidx.compose.p005ui.geometry.OffsetKt;
import androidx.compose.p005ui.geometry.Size;
import androidx.compose.p005ui.graphics.BlendMode;
import androidx.compose.p005ui.graphics.Canvas;
import androidx.compose.p005ui.graphics.CanvasKt;
import androidx.compose.p005ui.graphics.Color;
import androidx.compose.p005ui.graphics.ColorFilter;
import androidx.compose.p005ui.graphics.ColorKt;
import androidx.compose.p005ui.graphics.ImageBitmap;
import androidx.compose.p005ui.graphics.ImageBitmapConfig;
import androidx.compose.p005ui.graphics.ImageBitmapKt;
import androidx.compose.p005ui.graphics.drawscope.CanvasDrawScope;
import androidx.compose.p005ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.p005ui.graphics.drawscope.DrawContext;
import androidx.compose.p005ui.graphics.drawscope.DrawScope;
import androidx.compose.p005ui.layout.MeasurePolicy;
import androidx.compose.p005ui.node.ComposeUiNode;
import androidx.compose.p005ui.platform.CompositionLocalsKt;
import androidx.compose.p005ui.platform.ViewConfiguration;
import androidx.compose.p005ui.semantics.SemanticsModifierKt;
import androidx.compose.p005ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.p005ui.text.style.ResolvedTextDirection;
import androidx.compose.p005ui.unit.Density;
import androidx.compose.p005ui.unit.DpSize;
import androidx.compose.p005ui.unit.LayoutDirection;
import androidx.compose.p005ui.window.AndroidPopup_androidKt;
import androidx.compose.p005ui.window.PopupProperties;
import androidx.compose.p005ui.window.SecureFlagPolicy;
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
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.http2.Http2;
import okio.Segment;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aD\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0001ø\u0001\u0000¢\u0006\u0004\b\f\u0010\r\u001a-\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0011\u0010\u0012\u001a)\u0010\u0013\u001a\u00020\t*\u00020\t2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u001b\u0010\u0019\u001a\u00020\u0018*\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0016H\u0000¢\u0006\u0004\b\u0019\u0010\u001a\u001a2\u0010 \u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u001c2\u0011\u0010\u001f\u001a\r\u0012\u0004\u0012\u00020\u000b0\u000e¢\u0006\u0002\b\u001eH\u0001¢\u0006\u0004\b \u0010!\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\""}, m150671d2 = {"Landroidx/compose/foundation/text/selection/OffsetProvider;", "offsetProvider", "", "isStartHandle", "Landroidx/compose/ui/text/style/ResolvedTextDirection;", "direction", "handlesCrossed", "Landroidx/compose/ui/unit/DpSize;", "minTouchTargetSize", "Landroidx/compose/ui/Modifier;", "modifier", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/foundation/text/selection/OffsetProvider;ZLandroidx/compose/ui/text/style/ResolvedTextDirection;ZJLandroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "Lkotlin/Function0;", "iconVisible", "isLeft", "c", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;ZLandroidx/compose/runtime/Composer;I)V", "e", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Z)Landroidx/compose/ui/Modifier;", "Landroidx/compose/ui/draw/CacheDrawScope;", "", "radius", "Landroidx/compose/ui/graphics/ImageBitmap;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroidx/compose/ui/draw/CacheDrawScope;F)Landroidx/compose/ui/graphics/ImageBitmap;", "positionProvider", "Landroidx/compose/ui/Alignment;", "handleReferencePoint", "Landroidx/compose/runtime/Composable;", "content", "a", "(Landroidx/compose/foundation/text/selection/OffsetProvider;Landroidx/compose/ui/Alignment;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "foundation_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class AndroidSelectionHandles_androidKt {
    /* JADX INFO: renamed from: a */
    public static final void m8518a(final OffsetProvider offsetProvider, final Alignment alignment, final Function2 function2, Composer composer, final int i3) {
        int i4;
        Composer composerMo14944y = composer.mo14944y(476043083);
        if ((i3 & 6) == 0) {
            i4 = ((i3 & 8) == 0 ? composerMo14944y.mo14935p(offsetProvider) : composerMo14944y.mo14911N(offsetProvider) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= composerMo14944y.mo14935p(alignment) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= composerMo14944y.mo14911N(function2) ? 256 : 128;
        }
        if ((i4 & 147) == 146 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
        } else {
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(476043083, i4, -1, "androidx.compose.foundation.text.selection.HandlePopup (AndroidSelectionHandles.android.kt:247)");
            }
            boolean z2 = false;
            boolean z3 = (i4 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32;
            if ((i4 & 14) == 4 || ((i4 & 8) != 0 && composerMo14944y.mo14935p(offsetProvider))) {
                z2 = true;
            }
            boolean z4 = z3 | z2;
            Object objMo14909L = composerMo14944y.mo14909L();
            if (z4 || objMo14909L == Composer.INSTANCE.m14946a()) {
                objMo14909L = new HandlePositionProvider(alignment, offsetProvider);
                composerMo14944y.mo14902E(objMo14909L);
            }
            AndroidPopup_androidKt.m23823a((HandlePositionProvider) objMo14909L, null, new PopupProperties(false, false, false, (SecureFlagPolicy) null, true, false, 15, (DefaultConstructorMarker) null), function2, composerMo14944y, ((i4 << 3) & 7168) | 384, 2);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        ScopeUpdateScope scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.selection.AndroidSelectionHandles_androidKt$HandlePopup$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m8523b(Composer composer2, int i5) {
                    AndroidSelectionHandles_androidKt.m8518a(offsetProvider, alignment, function2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1));
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m8523b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m8519b(final OffsetProvider offsetProvider, final boolean z2, final ResolvedTextDirection resolvedTextDirection, final boolean z3, long j3, final Modifier modifier, Composer composer, final int i3, final int i4) {
        int i5;
        final long jM23590a;
        Composer composerMo14944y = composer.mo14944y(-843755800);
        if ((i4 & 1) != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = ((i3 & 8) == 0 ? composerMo14944y.mo14935p(offsetProvider) : composerMo14944y.mo14911N(offsetProvider) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        if ((i4 & 2) != 0) {
            i5 |= 48;
        } else if ((i3 & 48) == 0) {
            i5 |= composerMo14944y.mo14938s(z2) ? 32 : 16;
        }
        if ((i4 & 4) != 0) {
            i5 |= 384;
        } else if ((i3 & 384) == 0) {
            i5 |= composerMo14944y.mo14935p(resolvedTextDirection) ? 256 : 128;
        }
        if ((i4 & 8) != 0) {
            i5 |= 3072;
        } else if ((i3 & 3072) == 0) {
            i5 |= composerMo14944y.mo14938s(z3) ? C13781a.f101803n : 1024;
        }
        if ((i3 & 24576) == 0) {
            jM23590a = j3;
            i5 |= ((i4 & 16) == 0 && composerMo14944y.mo14941v(jM23590a)) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        } else {
            jM23590a = j3;
        }
        if ((i4 & 32) != 0) {
            i5 |= 196608;
        } else if ((i3 & 196608) == 0) {
            i5 |= composerMo14944y.mo14935p(modifier) ? 131072 : 65536;
        }
        if ((74899 & i5) == 74898 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
        } else {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0 && !composerMo14944y.mo14931l()) {
                composerMo14944y.mo14930k();
                if ((i4 & 16) != 0) {
                    i5 &= -57345;
                }
            } else if ((i4 & 16) != 0) {
                jM23590a = DpSize.INSTANCE.m23590a();
                i5 &= -57345;
            }
            final long j4 = jM23590a;
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-843755800, i5, -1, "androidx.compose.foundation.text.selection.SelectionHandle (AndroidSelectionHandles.android.kt:64)");
            }
            final boolean zM8751f = SelectionHandlesKt.m8751f(z2, resolvedTextDirection, z3);
            AbsoluteAlignment absoluteAlignment = AbsoluteAlignment.f25885a;
            Alignment alignmentM16905d = zM8751f ? absoluteAlignment.m16905d() : absoluteAlignment.m16904c();
            int i6 = i5 & 14;
            boolean zMo14938s = ((i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) | (i6 == 4 || ((i5 & 8) != 0 && composerMo14944y.mo14911N(offsetProvider))) | composerMo14944y.mo14938s(zM8751f);
            Object objMo14909L = composerMo14944y.mo14909L();
            if (zMo14938s || objMo14909L == Composer.INSTANCE.m14946a()) {
                objMo14909L = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.foundation.text.selection.AndroidSelectionHandles_androidKt$SelectionHandle$semanticsModifier$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m8527b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        long jMo6951a = offsetProvider.mo6951a();
                        semanticsPropertyReceiver.mo21731a(SelectionHandlesKt.m8749d(), new SelectionHandleInfo(z2 ? Handle.SelectionStart : Handle.SelectionEnd, jMo6951a, zM8751f ? SelectionHandleAnchor.Left : SelectionHandleAnchor.Right, OffsetKt.m17477c(jMo6951a), null));
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m8527b((SemanticsPropertyReceiver) obj);
                        return Unit.f175455a;
                    }
                };
                composerMo14944y.mo14902E(objMo14909L);
            }
            final Modifier modifierM21748d = SemanticsModifierKt.m21748d(modifier, false, (Function1) objMo14909L, 1, null);
            final ViewConfiguration viewConfiguration = (ViewConfiguration) composerMo14944y.mo14900C(CompositionLocalsKt.m21172r());
            m8518a(offsetProvider, alignmentM16905d, ComposableLambdaKt.m16516e(280174801, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.selection.AndroidSelectionHandles_androidKt$SelectionHandle$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m8524b(Composer composer2, int i7) {
                    if ((i7 & 3) == 2 && composer2.mo14921b()) {
                        composer2.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(280174801, i7, -1, "androidx.compose.foundation.text.selection.SelectionHandle.<anonymous> (AndroidSelectionHandles.android.kt:82)");
                    }
                    ProvidedValue providedValueM15383d = CompositionLocalsKt.m21172r().m15383d(viewConfiguration);
                    final long j5 = j4;
                    final boolean z4 = zM8751f;
                    final Modifier modifier2 = modifierM21748d;
                    final OffsetProvider offsetProvider2 = offsetProvider;
                    CompositionLocalKt.m15169b(providedValueM15383d, ComposableLambdaKt.m16516e(-1426434671, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.selection.AndroidSelectionHandles_androidKt$SelectionHandle$1.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m8525b(Composer composer3, int i8) {
                            if ((i8 & 3) == 2 && composer3.mo14921b()) {
                                composer3.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1426434671, i8, -1, "androidx.compose.foundation.text.selection.SelectionHandle.<anonymous>.<anonymous> (AndroidSelectionHandles.android.kt:83)");
                            }
                            if (j5 != 9205357640488583168L) {
                                composer3.mo14936q(-837727128);
                                Arrangement.Horizontal horizontalM5037b = z4 ? Arrangement.Absolute.f7240a.m5037b() : Arrangement.Absolute.f7240a.m5036a();
                                Modifier modifierM5472r = SizeKt.m5472r(modifier2, DpSize.m23586j(j5), DpSize.m23585i(j5), 0.0f, 0.0f, 12, null);
                                final OffsetProvider offsetProvider3 = offsetProvider2;
                                boolean z5 = z4;
                                MeasurePolicy measurePolicyM5432b = RowKt.m5432b(horizontalM5037b, Alignment.INSTANCE.m16920l(), composer3, 0);
                                int iM14891a = ComposablesKt.m14891a(composer3, 0);
                                CompositionLocalMap compositionLocalMapMo14923d = composer3.mo14923d();
                                Modifier modifierM16934e = ComposedModifierKt.m16934e(composer3, modifierM5472r);
                                ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                                Function0 function0M19969a = companion.m19969a();
                                if (!(composer3.mo14945z() instanceof Applier)) {
                                    ComposablesKt.m14893c();
                                }
                                composer3.mo14928i();
                                if (composer3.mo14943x()) {
                                    composer3.mo14915R(function0M19969a);
                                } else {
                                    composer3.mo14924e();
                                }
                                Composer composerM15873a = Updater.m15873a(composer3);
                                Updater.m15877e(composerM15873a, measurePolicyM5432b, companion.m19971c());
                                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion.m19973e());
                                Function2 function2M19970b = companion.m19970b();
                                if (composerM15873a.mo14943x() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                                }
                                Updater.m15877e(composerM15873a, modifierM16934e, companion.m19972d());
                                RowScopeInstance rowScopeInstance = RowScopeInstance.f7721a;
                                Modifier.Companion companion2 = Modifier.INSTANCE;
                                boolean zMo14911N = composer3.mo14911N(offsetProvider3);
                                Object objMo14909L2 = composer3.mo14909L();
                                if (zMo14911N || objMo14909L2 == Composer.INSTANCE.m14946a()) {
                                    objMo14909L2 = new Function0<Boolean>() { // from class: androidx.compose.foundation.text.selection.AndroidSelectionHandles_androidKt$SelectionHandle$1$1$1$1$1
                                        {
                                            super(0);
                                        }

                                        @Override // kotlin.jvm.functions.Function0
                                        public final Boolean invoke() {
                                            return Boolean.valueOf(OffsetKt.m17477c(offsetProvider3.mo6951a()));
                                        }
                                    };
                                    composer3.mo14902E(objMo14909L2);
                                }
                                AndroidSelectionHandles_androidKt.m8520c(companion2, (Function0) objMo14909L2, z5, composer3, 6);
                                composer3.mo14926g();
                                composer3.mo14933n();
                            } else {
                                composer3.mo14936q(-836867312);
                                Modifier modifier3 = modifier2;
                                boolean zMo14911N2 = composer3.mo14911N(offsetProvider2);
                                final OffsetProvider offsetProvider4 = offsetProvider2;
                                Object objMo14909L3 = composer3.mo14909L();
                                if (zMo14911N2 || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                                    objMo14909L3 = new Function0<Boolean>() { // from class: androidx.compose.foundation.text.selection.AndroidSelectionHandles_androidKt$SelectionHandle$1$1$2$1
                                        {
                                            super(0);
                                        }

                                        @Override // kotlin.jvm.functions.Function0
                                        public final Boolean invoke() {
                                            return Boolean.valueOf(OffsetKt.m17477c(offsetProvider4.mo6951a()));
                                        }
                                    };
                                    composer3.mo14902E(objMo14909L3);
                                }
                                AndroidSelectionHandles_androidKt.m8520c(modifier3, (Function0) objMo14909L3, z4, composer3, 0);
                                composer3.mo14933n();
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m8525b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composer2, 54), composer2, ProvidedValue.f24868i | 48);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m8524b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54), composerMo14944y, i6 | 384);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            jM23590a = j4;
        }
        ScopeUpdateScope scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.selection.AndroidSelectionHandles_androidKt$SelectionHandle$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m8526b(Composer composer2, int i7) {
                    AndroidSelectionHandles_androidKt.m8519b(offsetProvider, z2, resolvedTextDirection, z3, jM23590a, modifier, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m8526b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m8520c(final Modifier modifier, final Function0 function0, final boolean z2, Composer composer, final int i3) {
        int i4;
        Composer composerMo14944y = composer.mo14944y(2111672474);
        if ((i3 & 6) == 0) {
            i4 = (composerMo14944y.mo14935p(modifier) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= composerMo14944y.mo14911N(function0) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= composerMo14944y.mo14938s(z2) ? 256 : 128;
        }
        if ((i4 & 147) == 146 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
        } else {
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(2111672474, i4, -1, "androidx.compose.foundation.text.selection.SelectionHandleIcon (AndroidSelectionHandles.android.kt:122)");
            }
            SpacerKt.m5502a(m8522e(SizeKt.m5476v(modifier, SelectionHandlesKt.m8748c(), SelectionHandlesKt.m8747b()), function0, z2), composerMo14944y, 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        ScopeUpdateScope scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.selection.AndroidSelectionHandles_androidKt$SelectionHandleIcon$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m8528b(Composer composer2, int i5) {
                    AndroidSelectionHandles_androidKt.m8520c(modifier, function0, z2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1));
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m8528b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: renamed from: d */
    public static final ImageBitmap m8521d(CacheDrawScope cacheDrawScope, float f3) {
        int iCeil = ((int) Math.ceil(f3)) * 2;
        HandleImageCache handleImageCache = HandleImageCache.f11555a;
        ImageBitmap imageBitmapM8592c = handleImageCache.m8592c();
        Canvas canvasM8590a = handleImageCache.m8590a();
        CanvasDrawScope canvasDrawScopeM8591b = handleImageCache.m8591b();
        if (imageBitmapM8592c == null || canvasM8590a == null || iCeil > imageBitmapM8592c.getWidth() || iCeil > imageBitmapM8592c.getHeight()) {
            imageBitmapM8592c = ImageBitmapKt.m17959b(iCeil, iCeil, ImageBitmapConfig.INSTANCE.m17953a(), false, null, 24, null);
            handleImageCache.m8595f(imageBitmapM8592c);
            canvasM8590a = CanvasKt.m17802a(imageBitmapM8592c);
            handleImageCache.m8593d(canvasM8590a);
        }
        ImageBitmap imageBitmap = imageBitmapM8592c;
        Canvas canvas = canvasM8590a;
        if (canvasDrawScopeM8591b == null) {
            canvasDrawScopeM8591b = new CanvasDrawScope();
            handleImageCache.m8594e(canvasDrawScopeM8591b);
        }
        CanvasDrawScope canvasDrawScope = canvasDrawScopeM8591b;
        LayoutDirection layoutDirection = cacheDrawScope.getLayoutDirection();
        long jM17544a = androidx.compose.p005ui.geometry.SizeKt.m17544a(imageBitmap.getWidth(), imageBitmap.getHeight());
        CanvasDrawScope.DrawParams drawParams = canvasDrawScope.getDrawParams();
        Density density = drawParams.getDensity();
        LayoutDirection layoutDirection2 = drawParams.getLayoutDirection();
        Canvas canvas2 = drawParams.getCanvas();
        long size = drawParams.getSize();
        CanvasDrawScope.DrawParams drawParams2 = canvasDrawScope.getDrawParams();
        drawParams2.m18435j(cacheDrawScope);
        drawParams2.m18436k(layoutDirection);
        drawParams2.m18434i(canvas);
        drawParams2.m18437l(jM17544a);
        canvas.mo17556e();
        DrawScope.CC.m18473o(canvasDrawScope, Color.INSTANCE.m17837a(), 0L, canvasDrawScope.mo18415b(), 0.0f, null, null, BlendMode.INSTANCE.m17757a(), 58, null);
        DrawScope.CC.m18473o(canvasDrawScope, ColorKt.m17850d(4278190080L), Offset.INSTANCE.m17474c(), androidx.compose.p005ui.geometry.SizeKt.m17544a(f3, f3), 0.0f, null, null, 0, 120, null);
        DrawScope.CC.m18464f(canvasDrawScope, ColorKt.m17850d(4278190080L), f3, OffsetKt.m17475a(f3, f3), 0.0f, null, null, 0, 120, null);
        canvas.mo17567p();
        CanvasDrawScope.DrawParams drawParams3 = canvasDrawScope.getDrawParams();
        drawParams3.m18435j(density);
        drawParams3.m18436k(layoutDirection2);
        drawParams3.m18434i(canvas2);
        drawParams3.m18437l(size);
        return imageBitmap;
    }

    /* JADX INFO: renamed from: e */
    public static final Modifier m8522e(Modifier modifier, final Function0 function0, final boolean z2) {
        return ComposedModifierKt.m16932c(modifier, null, new Function3<Modifier, Composer, Integer, Modifier>() { // from class: androidx.compose.foundation.text.selection.AndroidSelectionHandles_androidKt$drawSelectionHandle$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(3);
            }

            /* JADX INFO: renamed from: b */
            public final Modifier m8529b(Modifier modifier2, Composer composer, int i3) {
                composer.mo14936q(-196777734);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-196777734, i3, -1, "androidx.compose.foundation.text.selection.drawSelectionHandle.<anonymous> (AndroidSelectionHandles.android.kt:134)");
                }
                final long selectionHandleColor = ((SelectionColors) composer.mo14900C(TextSelectionColorsKt.m9024b())).getSelectionHandleColor();
                boolean zMo14941v = composer.mo14941v(selectionHandleColor) | composer.mo14935p(function0) | composer.mo14938s(z2);
                final Function0 function1 = function0;
                final boolean z3 = z2;
                Object objMo14909L = composer.mo14909L();
                if (zMo14941v || objMo14909L == Composer.INSTANCE.m14946a()) {
                    objMo14909L = new Function1<CacheDrawScope, DrawResult>() { // from class: androidx.compose.foundation.text.selection.AndroidSelectionHandles_androidKt$drawSelectionHandle$1$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final DrawResult invoke(CacheDrawScope cacheDrawScope) {
                            final ImageBitmap imageBitmapM8521d = AndroidSelectionHandles_androidKt.m8521d(cacheDrawScope, Size.m17537i(cacheDrawScope.m17120b()) / 2.0f);
                            final ColorFilter colorFilterM17845b = ColorFilter.Companion.m17845b(ColorFilter.INSTANCE, selectionHandleColor, 0, 2, null);
                            final Function0 function2 = function1;
                            final boolean z4 = z3;
                            return cacheDrawScope.m17124q(new Function1<ContentDrawScope, Unit>() { // from class: androidx.compose.foundation.text.selection.AndroidSelectionHandles_androidKt$drawSelectionHandle$1$1$1.1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m8531b(ContentDrawScope contentDrawScope) {
                                    contentDrawScope.mo18457J0();
                                    if (((Boolean) function2.invoke()).booleanValue()) {
                                        if (!z4) {
                                            DrawScope.CC.m18466h(contentDrawScope, imageBitmapM8521d, 0L, 0.0f, null, colorFilterM17845b, 0, 46, null);
                                            return;
                                        }
                                        ImageBitmap imageBitmap = imageBitmapM8521d;
                                        ColorFilter colorFilter = colorFilterM17845b;
                                        long jMo18411E0 = contentDrawScope.mo18411E0();
                                        DrawContext drawContext = contentDrawScope.getDrawContext();
                                        long jMo18439b = drawContext.mo18439b();
                                        drawContext.mo18442e().mo17556e();
                                        try {
                                            drawContext.getTransform().mo18453e(-1.0f, 1.0f, jMo18411E0);
                                            DrawScope.CC.m18466h(contentDrawScope, imageBitmap, 0L, 0.0f, null, colorFilter, 0, 46, null);
                                        } finally {
                                            drawContext.mo18442e().mo17567p();
                                            drawContext.mo18443f(jMo18439b);
                                        }
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m8531b((ContentDrawScope) obj);
                                    return Unit.f175455a;
                                }
                            });
                        }
                    };
                    composer.mo14902E(objMo14909L);
                }
                Modifier modifierM17139c = DrawModifierKt.m17139c(modifier2, (Function1) objMo14909L);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                composer.mo14933n();
                return modifierM17139c;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                return m8529b((Modifier) obj, (Composer) obj2, ((Number) obj3).intValue());
            }
        }, 1, null);
    }
}
