package androidx.compose.material3;

import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.IndicationKt;
import androidx.compose.foundation.interaction.InteractionSource;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.selection.SelectableKt;
import androidx.compose.material3.internal.MappedInteractionSource;
import androidx.compose.material3.internal.ProvideContentColorTextStyleKt;
import androidx.compose.p005ui.Alignment;
import androidx.compose.p005ui.ComposedModifierKt;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.draw.ClipKt;
import androidx.compose.p005ui.geometry.OffsetKt;
import androidx.compose.p005ui.graphics.Color;
import androidx.compose.p005ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.p005ui.graphics.GraphicsLayerScope;
import androidx.compose.p005ui.graphics.Shape;
import androidx.compose.p005ui.layout.AbstractC1627e;
import androidx.compose.p005ui.layout.LayoutIdKt;
import androidx.compose.p005ui.layout.MeasurePolicy;
import androidx.compose.p005ui.layout.MeasureResult;
import androidx.compose.p005ui.layout.MeasureScope;
import androidx.compose.p005ui.layout.OnRemeasuredModifierKt;
import androidx.compose.p005ui.layout.Placeable;
import androidx.compose.p005ui.node.ComposeUiNode;
import androidx.compose.p005ui.platform.CompositionLocalsKt;
import androidx.compose.p005ui.semantics.Role;
import androidx.compose.p005ui.semantics.SemanticsModifierKt;
import androidx.compose.p005ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.p005ui.text.TextStyle;
import androidx.compose.p005ui.unit.C1840Dp;
import androidx.compose.p005ui.unit.ConstraintsKt;
import androidx.compose.p005ui.unit.Density;
import androidx.compose.p005ui.unit.IntSize;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.google.android.gms.drive.DriveFile;
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import okhttp3.internal.http2.Http2;
import okio.Segment;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000z\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\u001aÍ\u0001\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0011\u0010\u0006\u001a\r\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0002\b\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00002\u0013\u0010\u0017\u001a\u000f\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002¢\u0006\u0002\b\u00052\u0013\u0010\u0018\u001a\u000f\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002¢\u0006\u0002\b\u00052\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001bH\u0001ø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u0090\u0001\u0010$\u001a\u00020\u00032\u0006\u0010\u001c\u001a\u00020\u001f2\u0006\u0010!\u001a\u00020 2\u0006\u0010\n\u001a\u00020\t2\u0011\u0010\u0006\u001a\r\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0002\b\u00052\u0006\u0010\u001a\u001a\u00020\u00192\u0013\u0010\u0017\u001a\u000f\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002¢\u0006\u0002\b\u00052\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0\u00022\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u000bH\u0003ø\u0001\u0000¢\u0006\u0004\b$\u0010%\u001a6\u0010.\u001a\u00020-*\u00020&2\u0006\u0010(\u001a\u00020'2\u0006\u0010)\u001a\u00020'2\u0006\u0010*\u001a\u00020'2\u0006\u0010,\u001a\u00020+H\u0002ø\u0001\u0000¢\u0006\u0004\b.\u0010/\u001aV\u00101\u001a\u00020-*\u00020&2\u0006\u00100\u001a\u00020'2\u0006\u0010(\u001a\u00020'2\u0006\u0010)\u001a\u00020'2\u0006\u0010*\u001a\u00020'2\u0006\u0010,\u001a\u00020+2\u0006\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u000bH\u0002ø\u0001\u0000¢\u0006\u0004\b1\u00102\u001aF\u00103\u001a\u00020-*\u00020&2\u0006\u00100\u001a\u00020'2\u0006\u0010(\u001a\u00020'2\u0006\u0010)\u001a\u00020'2\u0006\u0010*\u001a\u00020'2\u0006\u0010,\u001a\u00020+2\u0006\u0010\u0010\u001a\u00020\u000bH\u0002ø\u0001\u0000¢\u0006\u0004\b3\u00104\"\u001a\u00108\u001a\u00020\u000b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001d\u00105\u001a\u0004\b6\u00107\"\u001a\u0010:\u001a\u00020\u000b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b$\u00105\u001a\u0004\b9\u00107\"\u0014\u0010<\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u00105\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006?²\u0006\u000e\u0010>\u001a\u00020=8\n@\nX\u008a\u008e\u0002"}, m150671d2 = {"", "selected", "Lkotlin/Function0;", "", "onClick", "Landroidx/compose/runtime/Composable;", "icon", "Landroidx/compose/ui/text/TextStyle;", "labelTextStyle", "Landroidx/compose/ui/graphics/Shape;", "indicatorShape", "Landroidx/compose/ui/unit/Dp;", "indicatorWidth", "indicatorHorizontalPadding", "indicatorVerticalPadding", "indicatorToLabelVerticalPadding", "startIconToLabelHorizontalPadding", "topIconItemVerticalPadding", "Landroidx/compose/material3/NavigationItemColors;", "colors", "Landroidx/compose/ui/Modifier;", "modifier", "enabled", "label", "badge", "Landroidx/compose/material3/NavigationItemIconPosition;", "iconPosition", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "interactionSource", "a", "(ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/graphics/Shape;FFFFFFLandroidx/compose/material3/NavigationItemColors;Landroidx/compose/ui/Modifier;ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ILandroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/foundation/interaction/InteractionSource;", "Landroidx/compose/ui/graphics/Color;", "indicatorColor", "", "animationProgress", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/foundation/interaction/InteractionSource;JLandroidx/compose/ui/graphics/Shape;Lkotlin/jvm/functions/Function2;ILkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;FFFFFLandroidx/compose/runtime/Composer;II)V", "Landroidx/compose/ui/layout/MeasureScope;", "Landroidx/compose/ui/layout/Placeable;", "iconPlaceable", "indicatorRipplePlaceable", "indicatorPlaceable", "Landroidx/compose/ui/unit/Constraints;", "constraints", "Landroidx/compose/ui/layout/MeasureResult;", "j", "(Landroidx/compose/ui/layout/MeasureScope;Landroidx/compose/ui/layout/Placeable;Landroidx/compose/ui/layout/Placeable;Landroidx/compose/ui/layout/Placeable;J)Landroidx/compose/ui/layout/MeasureResult;", "labelPlaceable", "l", "(Landroidx/compose/ui/layout/MeasureScope;Landroidx/compose/ui/layout/Placeable;Landroidx/compose/ui/layout/Placeable;Landroidx/compose/ui/layout/Placeable;Landroidx/compose/ui/layout/Placeable;JFFF)Landroidx/compose/ui/layout/MeasureResult;", CampaignEx.JSON_KEY_AD_K, "(Landroidx/compose/ui/layout/MeasureScope;Landroidx/compose/ui/layout/Placeable;Landroidx/compose/ui/layout/Placeable;Landroidx/compose/ui/layout/Placeable;Landroidx/compose/ui/layout/Placeable;JF)Landroidx/compose/ui/layout/MeasureResult;", "F", "getNavigationItemMinWidth", "()F", "NavigationItemMinWidth", "getNavigationItemMinHeight", "NavigationItemMinHeight", "c", "IndicatorVerticalOffset", "", "itemWidth", "material3_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class NavigationItemKt {

    /* JADX INFO: renamed from: a */
    private static final float f19016a = NavigationRailKt.m12315l();

    /* JADX INFO: renamed from: b */
    private static final float f19017b = NavigationRailKt.m12314k();

    /* JADX INFO: renamed from: c */
    private static final float f19018c = C1840Dp.m23553h(12);

    /* JADX INFO: renamed from: a */
    public static final void m12271a(final boolean z2, final Function0 function0, final Function2 function2, final TextStyle textStyle, final Shape shape, final float f3, final float f4, final float f5, final float f6, final float f7, final float f8, final NavigationItemColors navigationItemColors, final Modifier modifier, final boolean z3, final Function2 function3, final Function2 function4, final int i3, final MutableInteractionSource mutableInteractionSource, Composer composer, final int i4, final int i5) {
        int i6;
        int i7;
        Composer composer2;
        InteractionSource interactionSource;
        Composer composerMo14944y = composer.mo14944y(547979956);
        if ((i4 & 6) == 0) {
            i6 = i4 | (composerMo14944y.mo14938s(z2) ? 4 : 2);
        } else {
            i6 = i4;
        }
        if ((i4 & 48) == 0) {
            i6 |= composerMo14944y.mo14911N(function0) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            i6 |= composerMo14944y.mo14911N(function2) ? 256 : 128;
        }
        if ((i4 & 3072) == 0) {
            i6 |= composerMo14944y.mo14935p(textStyle) ? C13781a.f101803n : 1024;
        }
        int i8 = i4 & 24576;
        int i9 = Segment.SIZE;
        if (i8 == 0) {
            i6 |= composerMo14944y.mo14935p(shape) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i4 & 196608) == 0) {
            i6 |= composerMo14944y.mo14939t(f3) ? 131072 : 65536;
        }
        if ((i4 & 1572864) == 0) {
            i6 |= composerMo14944y.mo14939t(f4) ? ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES : 524288;
        }
        if ((i4 & 12582912) == 0) {
            i6 |= composerMo14944y.mo14939t(f5) ? 8388608 : 4194304;
        }
        if ((i4 & 100663296) == 0) {
            i6 |= composerMo14944y.mo14939t(f6) ? 67108864 : 33554432;
        }
        if ((i4 & DriveFile.MODE_READ_WRITE) == 0) {
            i6 |= composerMo14944y.mo14939t(f7) ? DriveFile.MODE_WRITE_ONLY : DriveFile.MODE_READ_ONLY;
        }
        int i10 = i6;
        if ((i5 & 6) == 0) {
            i7 = i5 | (composerMo14944y.mo14939t(f8) ? 4 : 2);
        } else {
            i7 = i5;
        }
        if ((i5 & 48) == 0) {
            i7 |= composerMo14944y.mo14935p(navigationItemColors) ? 32 : 16;
        }
        if ((i5 & 384) == 0) {
            i7 |= composerMo14944y.mo14935p(modifier) ? 256 : 128;
        }
        if ((i5 & 3072) == 0) {
            i7 |= composerMo14944y.mo14938s(z3) ? C13781a.f101803n : 1024;
        }
        if ((i5 & 24576) == 0) {
            if (composerMo14944y.mo14911N(function3)) {
                i9 = Http2.INITIAL_MAX_FRAME_SIZE;
            }
            i7 |= i9;
        }
        if ((i5 & 196608) == 0) {
            i7 |= composerMo14944y.mo14911N(function4) ? 131072 : 65536;
        }
        if ((1572864 & i5) == 0) {
            i7 |= composerMo14944y.mo14940u(i3) ? ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES : 524288;
        }
        if ((12582912 & i5) == 0) {
            i7 |= composerMo14944y.mo14935p(mutableInteractionSource) ? 8388608 : 4194304;
        }
        int i11 = i7;
        if ((i10 & 306783379) == 306783378 && (4793491 & i11) == 4793490 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
            composer2 = composerMo14944y;
        } else {
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(547979956, i10, i11, "androidx.compose.material3.NavigationItem (NavigationItem.kt:252)");
            }
            composer2 = composerMo14944y;
            final ComposableLambda composableLambdaM16516e = ComposableLambdaKt.m16516e(-44329638, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationItemKt$NavigationItem$styledIcon$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m12289b(Composer composer3, int i12) {
                    if ((i12 & 3) == 2 && composer3.mo14921b()) {
                        composer3.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-44329638, i12, -1, "androidx.compose.material3.NavigationItem.<anonymous> (NavigationItem.kt:255)");
                    }
                    long jM12261b = navigationItemColors.m12261b(z2, z3);
                    Modifier modifierM21745a = function3 != null ? SemanticsModifierKt.m21745a(Modifier.INSTANCE, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.NavigationItemKt$NavigationItem$styledIcon$1.1
                        /* JADX INFO: renamed from: b */
                        public final void m12290b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m12290b((SemanticsPropertyReceiver) obj);
                            return Unit.f175455a;
                        }
                    }) : Modifier.INSTANCE;
                    Function2 function5 = function2;
                    MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                    int iM14891a = ComposablesKt.m14891a(composer3, 0);
                    CompositionLocalMap compositionLocalMapMo14923d = composer3.mo14923d();
                    Modifier modifierM16934e = ComposedModifierKt.m16934e(composer3, modifierM21745a);
                    ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                    Function0 function0M19969a = companion.m19969a();
                    if (!(composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.m14893c();
                    }
                    composer3.mo14928i();
                    if (composer3.getInserting()) {
                        composer3.mo14915R(function0M19969a);
                    } else {
                        composer3.mo14924e();
                    }
                    Composer composerM15873a = Updater.m15873a(composer3);
                    Updater.m15877e(composerM15873a, measurePolicyM5080h, companion.m19971c());
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion.m19973e());
                    Function2 function2M19970b = companion.m19970b();
                    if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    }
                    Updater.m15877e(composerM15873a, modifierM16934e, companion.m19972d());
                    BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                    CompositionLocalKt.m15169b(ContentColorKt.m11360a().m15383d(Color.m17822h(jM12261b)), function5, composer3, ProvidedValue.f24868i);
                    composer3.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m12289b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            }, composer2, 54);
            composer2.mo14936q(-1735402128);
            if (function4 != null) {
                composableLambdaM16516e = ComposableLambdaKt.m16516e(1836184859, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationItemKt$NavigationItem$iconWithBadge$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12286b(Composer composer3, int i12) {
                        if ((i12 & 3) == 2 && composer3.mo14921b()) {
                            composer3.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1836184859, i12, -1, "androidx.compose.material3.NavigationItem.<anonymous> (NavigationItem.kt:264)");
                        }
                        final Function2 function5 = function4;
                        ComposableLambda composableLambdaM16516e2 = ComposableLambdaKt.m16516e(870803363, true, new Function3<BoxScope, Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationItemKt$NavigationItem$iconWithBadge$1.1
                            {
                                super(3);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12287b(BoxScope boxScope, Composer composer4, int i13) {
                                if ((i13 & 17) == 16 && composer4.mo14921b()) {
                                    composer4.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(870803363, i13, -1, "androidx.compose.material3.NavigationItem.<anonymous>.<anonymous> (NavigationItem.kt:264)");
                                }
                                function5.invoke(composer4, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                m12287b((BoxScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                                return Unit.f175455a;
                            }
                        }, composer3, 54);
                        final Function2 function6 = composableLambdaM16516e;
                        BadgeKt.m10858b(composableLambdaM16516e2, null, ComposableLambdaKt.m16516e(-1365557663, true, new Function3<BoxScope, Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationItemKt$NavigationItem$iconWithBadge$1.2
                            {
                                super(3);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12288b(BoxScope boxScope, Composer composer4, int i13) {
                                if ((i13 & 17) == 16 && composer4.mo14921b()) {
                                    composer4.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1365557663, i13, -1, "androidx.compose.material3.NavigationItem.<anonymous>.<anonymous> (NavigationItem.kt:264)");
                                }
                                function6.invoke(composer4, 6);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                m12288b((BoxScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                                return Unit.f175455a;
                            }
                        }, composer3, 54), composer3, 390, 2);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m12286b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composer2, 54);
            }
            ComposableLambda composableLambda = composableLambdaM16516e;
            composer2.mo14933n();
            composer2.mo14936q(-1735395524);
            ComposableLambda composableLambdaM16516e2 = function3 == null ? null : ComposableLambdaKt.m16516e(-254668050, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationItemKt$NavigationItem$styledLabel$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m12291b(Composer composer3, int i12) {
                    if ((i12 & 3) == 2 && composer3.mo14921b()) {
                        composer3.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-254668050, i12, -1, "androidx.compose.material3.NavigationItem.<anonymous>.<anonymous> (NavigationItem.kt:272)");
                    }
                    ProvideContentColorTextStyleKt.m13848a(navigationItemColors.m12262c(z2, z3), textStyle, function3, composer3, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m12291b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            }, composer2, 54);
            composer2.mo14933n();
            Object objMo14909L = composer2.mo14909L();
            Composer.Companion companion = Composer.INSTANCE;
            if (objMo14909L == companion.m14946a()) {
                objMo14909L = SnapshotIntStateKt.m15798a(0);
                composer2.mo14902E(objMo14909L);
            }
            final MutableIntState mutableIntState = (MutableIntState) objMo14909L;
            Modifier modifierM5455a = SizeKt.m5455a(SelectableKt.m6835a(modifier, z2, mutableInteractionSource, null, z3, Role.m21687h(Role.INSTANCE.m21700g()), function0), f19016a, f19017b);
            Object objMo14909L2 = composer2.mo14909L();
            if (objMo14909L2 == companion.m14946a()) {
                objMo14909L2 = new Function1<IntSize, Unit>() { // from class: androidx.compose.material3.NavigationItemKt$NavigationItem$1$1
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12283b(long j3) {
                        NavigationItemKt.m12274d(mutableIntState, IntSize.m23637g(j3));
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m12283b(((IntSize) obj).getPackedValue());
                        return Unit.f175455a;
                    }
                };
                composer2.mo14902E(objMo14909L2);
            }
            Modifier modifierM19773a = OnRemeasuredModifierKt.m19773a(modifierM5455a, (Function1) objMo14909L2);
            MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16913e(), true);
            int iM14891a = ComposablesKt.m14891a(composer2, 0);
            CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
            Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM19773a);
            ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
            Function0 function0M19969a = companion2.m19969a();
            if (!(composer2.getApplier() instanceof Applier)) {
                ComposablesKt.m14893c();
            }
            composer2.mo14928i();
            if (composer2.getInserting()) {
                composer2.mo14915R(function0M19969a);
            } else {
                composer2.mo14924e();
            }
            Composer composerM15873a = Updater.m15873a(composer2);
            Updater.m15877e(composerM15873a, measurePolicyM5080h, companion2.m19971c());
            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion2.m19973e());
            Function2 function2M19970b = companion2.m19970b();
            if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            }
            Updater.m15877e(composerM15873a, modifierM16934e, companion2.m19972d());
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
            final State stateM3212d = AnimateAsStateKt.m3212d(z2 ? 1.0f : 0.0f, AnimationSpecKt.m3258n(100, 0, null, 6, null), 0.0f, null, null, composer2, 48, 28);
            composer2.mo14936q(-1634400795);
            if (NavigationItemIconPosition.m12266d(i3, NavigationItemIconPosition.INSTANCE.m12270a())) {
                Density density = (Density) composer2.mo14900C(CompositionLocalsKt.m21159e());
                long jM17475a = OffsetKt.m17475a((m12273c(mutableIntState) - density.mo4391b1(f3)) / 2, density.mo4383D1(f19018c));
                Unit unit = Unit.f175455a;
                boolean zMo14941v = composer2.mo14941v(jM17475a) | ((i11 & 29360128) == 8388608);
                Object objMo14909L3 = composer2.mo14909L();
                if (zMo14941v || objMo14909L3 == companion.m14946a()) {
                    objMo14909L3 = new MappedInteractionSource(mutableInteractionSource, jM17475a, null);
                    composer2.mo14902E(objMo14909L3);
                }
                interactionSource = (MappedInteractionSource) objMo14909L3;
            } else {
                interactionSource = null;
            }
            composer2.mo14933n();
            if (interactionSource == null) {
                interactionSource = mutableInteractionSource;
            }
            long selectedIndicatorColor = navigationItemColors.getSelectedIndicatorColor();
            boolean zMo14935p = composer2.mo14935p(stateM3212d);
            Object objMo14909L4 = composer2.mo14909L();
            if (zMo14935p || objMo14909L4 == companion.m14946a()) {
                objMo14909L4 = new Function0<Float>() { // from class: androidx.compose.material3.NavigationItemKt$NavigationItem$2$3$1
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final Float invoke() {
                        return (Float) stateM3212d.getValue();
                    }
                };
                composer2.mo14902E(objMo14909L4);
            }
            int i12 = i10 << 3;
            m12272b(interactionSource, selectedIndicatorColor, shape, composableLambda, i3, composableLambdaM16516e2, (Function0) objMo14909L4, f4, f5, f6, f7, f8, composer2, ((i11 >> 6) & 57344) | ((i10 >> 6) & 896) | (29360128 & i12) | (234881024 & i12) | (i12 & 1879048192), ((i10 >> 27) & 14) | ((i11 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED));
            composer2.mo14926g();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        ScopeUpdateScope scopeUpdateScopeMo14898A = composer2.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationItemKt$NavigationItem$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m12285b(Composer composer3, int i13) {
                    NavigationItemKt.m12271a(z2, function0, function2, textStyle, shape, f3, f4, f5, f6, f7, f8, navigationItemColors, modifier, z3, function3, function4, i3, mutableInteractionSource, composer3, RecomposeScopeImplKt.m15433a(i4 | 1), RecomposeScopeImplKt.m15433a(i5));
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m12285b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final void m12272b(final InteractionSource interactionSource, final long j3, final Shape shape, final Function2 function2, final int i3, final Function2 function3, final Function0 function0, final float f3, final float f4, final float f5, final float f6, final float f7, Composer composer, final int i4, final int i5) {
        int i6;
        int i7;
        Object topIconOrIconOnlyMeasurePolicy;
        Composer composerMo14944y = composer.mo14944y(1757687417);
        if ((i4 & 6) == 0) {
            i6 = (composerMo14944y.mo14935p(interactionSource) ? 4 : 2) | i4;
        } else {
            i6 = i4;
        }
        if ((i4 & 48) == 0) {
            i6 |= composerMo14944y.mo14941v(j3) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            i6 |= composerMo14944y.mo14935p(shape) ? 256 : 128;
        }
        if ((i4 & 3072) == 0) {
            i6 |= composerMo14944y.mo14911N(function2) ? C13781a.f101803n : 1024;
        }
        if ((i4 & 24576) == 0) {
            i6 |= composerMo14944y.mo14940u(i3) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i4) == 0) {
            i6 |= composerMo14944y.mo14911N(function3) ? 131072 : 65536;
        }
        if ((1572864 & i4) == 0) {
            i6 |= composerMo14944y.mo14911N(function0) ? ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES : 524288;
        }
        if ((12582912 & i4) == 0) {
            i6 |= composerMo14944y.mo14939t(f3) ? 8388608 : 4194304;
        }
        if ((i4 & 100663296) == 0) {
            i6 |= composerMo14944y.mo14939t(f4) ? 67108864 : 33554432;
        }
        if ((i4 & DriveFile.MODE_READ_WRITE) == 0) {
            i6 |= composerMo14944y.mo14939t(f5) ? DriveFile.MODE_WRITE_ONLY : DriveFile.MODE_READ_ONLY;
        }
        if ((i5 & 6) == 0) {
            i7 = i5 | (composerMo14944y.mo14939t(f6) ? 4 : 2);
        } else {
            i7 = i5;
        }
        if ((i5 & 48) == 0) {
            i7 |= composerMo14944y.mo14939t(f7) ? 32 : 16;
        }
        if ((i6 & 306783379) == 306783378 && (i7 & 19) == 18 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
            composerMo14944y = composerMo14944y;
        } else {
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(1757687417, i6, i7, "androidx.compose.material3.NavigationItemLayout (NavigationItem.kt:355)");
            }
            if (function3 == null || NavigationItemIconPosition.m12266d(i3, NavigationItemIconPosition.INSTANCE.m12270a())) {
                topIconOrIconOnlyMeasurePolicy = new TopIconOrIconOnlyMeasurePolicy(function3 != null, function0, f3, f4, f5, f7, null);
            } else {
                topIconOrIconOnlyMeasurePolicy = new StartIconMeasurePolicy(function0, f3, f4, f6, null);
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            int iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d = composerMo14944y.mo14923d();
            Modifier modifierM16934e = ComposedModifierKt.m16934e(composerMo14944y, companion);
            ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
            Function0 function0M19969a = companion2.m19969a();
            if (!(composerMo14944y.getApplier() instanceof Applier)) {
                ComposablesKt.m14893c();
            }
            composerMo14944y.mo14928i();
            if (composerMo14944y.getInserting()) {
                composerMo14944y.mo14915R(function0M19969a);
            } else {
                composerMo14944y.mo14924e();
            }
            Composer composerM15873a = Updater.m15873a(composerMo14944y);
            Updater.m15877e(composerM15873a, topIconOrIconOnlyMeasurePolicy, companion2.m19971c());
            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion2.m19973e());
            Function2 function2M19970b = companion2.m19970b();
            if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            }
            Updater.m15877e(composerM15873a, modifierM16934e, companion2.m19972d());
            BoxKt.m5073a(IndicationKt.m4097b(ClipKt.m17131a(LayoutIdKt.m19667b(companion, "indicatorRipple"), shape), interactionSource, RippleKt.m12530d(false, 0.0f, 0L, composerMo14944y, 0, 7)), composerMo14944y, 0);
            Modifier modifierM19667b = LayoutIdKt.m19667b(companion, "indicator");
            boolean z2 = (i6 & 3670016) == 1048576;
            Object objMo14909L = composerMo14944y.mo14909L();
            if (z2 || objMo14909L == Composer.INSTANCE.m14946a()) {
                objMo14909L = new Function1<GraphicsLayerScope, Unit>() { // from class: androidx.compose.material3.NavigationItemKt$NavigationItemLayout$1$1$1
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12292b(GraphicsLayerScope graphicsLayerScope) {
                        graphicsLayerScope.mo17924c(((Number) function0.invoke()).floatValue());
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m12292b((GraphicsLayerScope) obj);
                        return Unit.f175455a;
                    }
                };
                composerMo14944y.mo14902E(objMo14909L);
            }
            BoxKt.m5073a(BackgroundKt.m3851a(GraphicsLayerModifierKt.m17909a(modifierM19667b, (Function1) objMo14909L), j3, shape), composerMo14944y, 0);
            Modifier modifierM19667b2 = LayoutIdKt.m19667b(companion, "icon");
            Alignment.Companion companion3 = Alignment.INSTANCE;
            MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(companion3.m16923o(), false);
            int iM14891a2 = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d2 = composerMo14944y.mo14923d();
            Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composerMo14944y, modifierM19667b2);
            Function0 function0M19969a2 = companion2.m19969a();
            if (!(composerMo14944y.getApplier() instanceof Applier)) {
                ComposablesKt.m14893c();
            }
            composerMo14944y.mo14928i();
            if (composerMo14944y.getInserting()) {
                composerMo14944y.mo14915R(function0M19969a2);
            } else {
                composerMo14944y.mo14924e();
            }
            Composer composerM15873a2 = Updater.m15873a(composerMo14944y);
            Updater.m15877e(composerM15873a2, measurePolicyM5080h, companion2.m19971c());
            Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion2.m19973e());
            Function2 function2M19970b2 = companion2.m19970b();
            if (composerM15873a2.getInserting() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
            }
            Updater.m15877e(composerM15873a2, modifierM16934e2, companion2.m19972d());
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
            function2.invoke(composerMo14944y, Integer.valueOf((i6 >> 9) & 14));
            composerMo14944y.mo14926g();
            composerMo14944y.mo14936q(-776741606);
            if (function3 != null) {
                Modifier modifierM19667b3 = LayoutIdKt.m19667b(companion, "label");
                MeasurePolicy measurePolicyM5080h2 = BoxKt.m5080h(companion3.m16923o(), false);
                int iM14891a3 = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d3 = composerMo14944y.mo14923d();
                Modifier modifierM16934e3 = ComposedModifierKt.m16934e(composerMo14944y, modifierM19667b3);
                Function0 function0M19969a3 = companion2.m19969a();
                if (!(composerMo14944y.getApplier() instanceof Applier)) {
                    ComposablesKt.m14893c();
                }
                composerMo14944y.mo14928i();
                if (composerMo14944y.getInserting()) {
                    composerMo14944y.mo14915R(function0M19969a3);
                } else {
                    composerMo14944y.mo14924e();
                }
                Composer composerM15873a3 = Updater.m15873a(composerMo14944y);
                Updater.m15877e(composerM15873a3, measurePolicyM5080h2, companion2.m19971c());
                Updater.m15877e(composerM15873a3, compositionLocalMapMo14923d3, companion2.m19973e());
                Function2 function2M19970b3 = companion2.m19970b();
                if (composerM15873a3.getInserting() || !Intrinsics.m151739e(composerM15873a3.mo14909L(), Integer.valueOf(iM14891a3))) {
                    composerM15873a3.mo14902E(Integer.valueOf(iM14891a3));
                    composerM15873a3.mo14922c(Integer.valueOf(iM14891a3), function2M19970b3);
                }
                Updater.m15877e(composerM15873a3, modifierM16934e3, companion2.m19972d());
                function3.invoke(composerMo14944y, Integer.valueOf((i6 >> 15) & 14));
                composerMo14944y.mo14926g();
            }
            composerMo14944y.mo14933n();
            composerMo14944y.mo14926g();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        ScopeUpdateScope scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationItemKt$NavigationItemLayout$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m12293b(Composer composer2, int i8) {
                    NavigationItemKt.m12272b(interactionSource, j3, shape, function2, i3, function3, function0, f3, f4, f5, f6, f7, composer2, RecomposeScopeImplKt.m15433a(i4 | 1), RecomposeScopeImplKt.m15433a(i5));
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m12293b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: renamed from: c */
    private static final int m12273c(MutableIntState mutableIntState) {
        return mutableIntState.getIntValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final void m12274d(MutableIntState mutableIntState, int i3) {
        mutableIntState.mo15326a(i3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public static final MeasureResult m12280j(MeasureScope measureScope, final Placeable placeable, final Placeable placeable2, final Placeable placeable3, long j3) {
        int iM23538i = ConstraintsKt.m23538i(j3, placeable2.getWidth());
        int iM23537h = ConstraintsKt.m23537h(j3, placeable2.getHeight());
        final int width = (iM23538i - placeable3.getWidth()) / 2;
        final int height = (iM23537h - placeable3.getHeight()) / 2;
        final int width2 = (iM23538i - placeable.getWidth()) / 2;
        final int height2 = (iM23537h - placeable.getHeight()) / 2;
        final int width3 = (iM23538i - placeable2.getWidth()) / 2;
        final int height3 = (iM23537h - placeable2.getHeight()) / 2;
        return AbstractC1627e.m19872b(measureScope, iM23538i, iM23537h, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.material3.NavigationItemKt$placeIcon$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m12294b(Placeable.PlacementScope placementScope) {
                Placeable.PlacementScope.m19800m(placementScope, placeable3, width, height, 0.0f, 4, null);
                Placeable.PlacementScope.m19800m(placementScope, placeable, width2, height2, 0.0f, 4, null);
                Placeable.PlacementScope.m19800m(placementScope, placeable2, width3, height3, 0.0f, 4, null);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m12294b((Placeable.PlacementScope) obj);
                return Unit.f175455a;
            }
        }, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public static final MeasureResult m12281k(MeasureScope measureScope, final Placeable placeable, final Placeable placeable2, final Placeable placeable3, final Placeable placeable4, long j3, float f3) {
        int iM23538i = ConstraintsKt.m23538i(j3, placeable3.getWidth());
        int iM23537h = ConstraintsKt.m23537h(j3, placeable3.getHeight());
        final int width = (iM23538i - placeable4.getWidth()) / 2;
        final int height = (iM23537h - placeable4.getHeight()) / 2;
        final int height2 = (iM23537h - placeable2.getHeight()) / 2;
        final int height3 = (iM23537h - placeable.getHeight()) / 2;
        final int width2 = (iM23538i - ((placeable2.getWidth() + measureScope.mo4391b1(f3)) + placeable.getWidth())) / 2;
        final int width3 = placeable2.getWidth() + width2 + measureScope.mo4391b1(f3);
        final int width4 = (iM23538i - placeable3.getWidth()) / 2;
        final int height4 = (iM23537h - placeable3.getHeight()) / 2;
        return AbstractC1627e.m19872b(measureScope, iM23538i, iM23537h, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.material3.NavigationItemKt$placeLabelAndStartIcon$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m12295b(Placeable.PlacementScope placementScope) {
                Placeable.PlacementScope.m19800m(placementScope, placeable4, width, height, 0.0f, 4, null);
                Placeable.PlacementScope.m19800m(placementScope, placeable, width3, height3, 0.0f, 4, null);
                Placeable.PlacementScope.m19800m(placementScope, placeable2, width2, height2, 0.0f, 4, null);
                Placeable.PlacementScope.m19800m(placementScope, placeable3, width4, height4, 0.0f, 4, null);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m12295b((Placeable.PlacementScope) obj);
                return Unit.f175455a;
            }
        }, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public static final MeasureResult m12282l(MeasureScope measureScope, final Placeable placeable, final Placeable placeable2, final Placeable placeable3, final Placeable placeable4, long j3, float f3, float f4, float f5) {
        int iM23538i = ConstraintsKt.m23538i(j3, Math.max(placeable.getWidth(), placeable3.getWidth()));
        int iM23537h = ConstraintsKt.m23537h(j3, MathKt.m151831d(placeable3.getHeight() + measureScope.mo4383D1(f3) + placeable.getHeight() + (measureScope.mo4383D1(f5) * 2)));
        final int iMo4391b1 = measureScope.mo4391b1(C1840Dp.m23553h(f5 + f4));
        final int width = (iM23538i - placeable2.getWidth()) / 2;
        final int width2 = (iM23538i - placeable4.getWidth()) / 2;
        final int iMo4391b2 = iMo4391b1 - measureScope.mo4391b1(f4);
        final int width3 = (iM23538i - placeable.getWidth()) / 2;
        final int height = iMo4391b1 + placeable2.getHeight() + measureScope.mo4391b1(C1840Dp.m23553h(f3 + f4));
        final int width4 = (iM23538i - placeable3.getWidth()) / 2;
        return AbstractC1627e.m19872b(measureScope, iM23538i, iM23537h, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.material3.NavigationItemKt$placeLabelAndTopIcon$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m12296b(Placeable.PlacementScope placementScope) {
                Placeable.PlacementScope.m19800m(placementScope, placeable4, width2, iMo4391b2, 0.0f, 4, null);
                Placeable.PlacementScope.m19800m(placementScope, placeable, width3, height, 0.0f, 4, null);
                Placeable.PlacementScope.m19800m(placementScope, placeable2, width, iMo4391b1, 0.0f, 4, null);
                Placeable.PlacementScope.m19800m(placementScope, placeable3, width4, iMo4391b2, 0.0f, 4, null);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m12296b((Placeable.PlacementScope) obj);
                return Unit.f175455a;
            }
        }, 4, null);
    }
}
