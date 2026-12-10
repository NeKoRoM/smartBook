package androidx.compose.material3;

import androidx.compose.animation.SingleValueAnimationKt;
import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.IndicationKt;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.foundation.layout.WindowInsetsPaddingKt;
import androidx.compose.foundation.selection.SelectableGroupKt;
import androidx.compose.foundation.selection.SelectableKt;
import androidx.compose.material3.internal.MappedInteractionSource;
import androidx.compose.material3.internal.ProvideContentColorTextStyleKt;
import androidx.compose.material3.tokens.NavigationRailTokens;
import androidx.compose.p005ui.Alignment;
import androidx.compose.p005ui.ComposedModifierKt;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.draw.ClipKt;
import androidx.compose.p005ui.geometry.OffsetKt;
import androidx.compose.p005ui.graphics.Color;
import androidx.compose.p005ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.p005ui.graphics.GraphicsLayerScope;
import androidx.compose.p005ui.graphics.Shape;
import androidx.compose.p005ui.layout.AbstractC1625c;
import androidx.compose.p005ui.layout.AbstractC1627e;
import androidx.compose.p005ui.layout.IntrinsicMeasureScope;
import androidx.compose.p005ui.layout.LayoutIdKt;
import androidx.compose.p005ui.layout.Measurable;
import androidx.compose.p005ui.layout.MeasurePolicy;
import androidx.compose.p005ui.layout.MeasureResult;
import androidx.compose.p005ui.layout.MeasureScope;
import androidx.compose.p005ui.layout.Placeable;
import androidx.compose.p005ui.node.ComposeUiNode;
import androidx.compose.p005ui.platform.CompositionLocalsKt;
import androidx.compose.p005ui.semantics.Role;
import androidx.compose.p005ui.semantics.SemanticsModifierKt;
import androidx.compose.p005ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.p005ui.unit.C1840Dp;
import androidx.compose.p005ui.unit.Constraints;
import androidx.compose.p005ui.unit.ConstraintsKt;
import androidx.compose.p005ui.unit.Density;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.json.C13832nb;
import com.json.mediationsdk.metadata.C13781a;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import okhttp3.internal.http2.Http2;
import okio.Segment;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0016\u001az\u0010\u000e\u001a\u00020\u00072\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022 \b\u0002\u0010\n\u001a\u001a\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005¢\u0006\u0002\b\b¢\u0006\u0002\b\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\u001c\u0010\r\u001a\u0018\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0002\b\b¢\u0006\u0002\b\tH\u0007ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0083\u0001\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00102\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00070\u00122\u0011\u0010\u0014\u001a\r\u0012\u0004\u0012\u00020\u00070\u0012¢\u0006\u0002\b\b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0015\u001a\u00020\u00102\u0015\b\u0002\u0010\u0016\u001a\u000f\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0012¢\u0006\u0002\b\b2\b\b\u0002\u0010\u0017\u001a\u00020\u00102\b\b\u0002\u0010\u0019\u001a\u00020\u00182\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0007¢\u0006\u0004\b\u001c\u0010\u001d\u001as\u0010\"\u001a\u00020\u00072\u0011\u0010\u001e\u001a\r\u0012\u0004\u0012\u00020\u00070\u0012¢\u0006\u0002\b\b2\u0011\u0010\u001f\u001a\r\u0012\u0004\u0012\u00020\u00070\u0012¢\u0006\u0002\b\b2\u0011\u0010\u0014\u001a\r\u0012\u0004\u0012\u00020\u00070\u0012¢\u0006\u0002\b\b2\u0013\u0010\u0016\u001a\u000f\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0012¢\u0006\u0002\b\b2\u0006\u0010\u0017\u001a\u00020\u00102\f\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u0012H\u0003¢\u0006\u0004\b\"\u0010#\u001a8\u0010,\u001a\u00020+*\u00020$2\u0006\u0010&\u001a\u00020%2\u0006\u0010'\u001a\u00020%2\b\u0010(\u001a\u0004\u0018\u00010%2\u0006\u0010*\u001a\u00020)H\u0002ø\u0001\u0000¢\u0006\u0004\b,\u0010-\u001aP\u0010/\u001a\u00020+*\u00020$2\u0006\u0010.\u001a\u00020%2\u0006\u0010&\u001a\u00020%2\u0006\u0010'\u001a\u00020%2\b\u0010(\u001a\u0004\u0018\u00010%2\u0006\u0010*\u001a\u00020)2\u0006\u0010\u0017\u001a\u00020\u00102\u0006\u0010!\u001a\u00020 H\u0002ø\u0001\u0000¢\u0006\u0004\b/\u00100\"\u001a\u00105\u001a\u0002018\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000e\u00102\u001a\u0004\b3\u00104\"\u0014\u00106\u001a\u0002018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u00102\"\u001a\u00108\u001a\u0002018\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\"\u00102\u001a\u0004\b7\u00104\"\u001a\u0010;\u001a\u0002018\u0000X\u0080\u0004¢\u0006\f\n\u0004\b9\u00102\u001a\u0004\b:\u00104\"\u001a\u0010>\u001a\u0002018\u0000X\u0080\u0004¢\u0006\f\n\u0004\b<\u00102\u001a\u0004\b=\u00104\"\u0014\u0010@\u001a\u0002018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u00102\"\u0014\u0010B\u001a\u0002018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u00102\"\u0014\u0010D\u001a\u0002018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u00102\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006G²\u0006\f\u0010E\u001a\u00020\u00028\nX\u008a\u0084\u0002²\u0006\f\u0010F\u001a\u00020\u00028\nX\u008a\u0084\u0002"}, m150671d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Landroidx/compose/ui/graphics/Color;", "containerColor", "contentColor", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/ColumnScope;", "", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "header", "Landroidx/compose/foundation/layout/WindowInsets;", "windowInsets", "content", "a", "(Landroidx/compose/ui/Modifier;JJLkotlin/jvm/functions/Function3;Landroidx/compose/foundation/layout/WindowInsets;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "", "selected", "Lkotlin/Function0;", "onClick", "icon", "enabled", "label", "alwaysShowLabel", "Landroidx/compose/material3/NavigationRailItemColors;", "colors", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "interactionSource", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/Modifier;ZLkotlin/jvm/functions/Function2;ZLandroidx/compose/material3/NavigationRailItemColors;Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/runtime/Composer;II)V", "indicatorRipple", "indicator", "", "animationProgress", "c", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/ui/layout/MeasureScope;", "Landroidx/compose/ui/layout/Placeable;", "iconPlaceable", "indicatorRipplePlaceable", "indicatorPlaceable", "Landroidx/compose/ui/unit/Constraints;", "constraints", "Landroidx/compose/ui/layout/MeasureResult;", C13832nb.f102296q, "(Landroidx/compose/ui/layout/MeasureScope;Landroidx/compose/ui/layout/Placeable;Landroidx/compose/ui/layout/Placeable;Landroidx/compose/ui/layout/Placeable;J)Landroidx/compose/ui/layout/MeasureResult;", "labelPlaceable", "o", "(Landroidx/compose/ui/layout/MeasureScope;Landroidx/compose/ui/layout/Placeable;Landroidx/compose/ui/layout/Placeable;Landroidx/compose/ui/layout/Placeable;Landroidx/compose/ui/layout/Placeable;JZF)Landroidx/compose/ui/layout/MeasureResult;", "Landroidx/compose/ui/unit/Dp;", "F", "m", "()F", "NavigationRailVerticalPadding", "NavigationRailHeaderPadding", "l", "NavigationRailItemWidth", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, CampaignEx.JSON_KEY_AD_K, "NavigationRailItemHeight", "e", "getNavigationRailItemVerticalPadding", "NavigationRailItemVerticalPadding", "f", "IndicatorHorizontalPadding", "g", "IndicatorVerticalPaddingWithLabel", "h", "IndicatorVerticalPaddingNoLabel", "iconColor", "textColor", "material3_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class NavigationRailKt {

    /* JADX INFO: renamed from: a */
    private static final float f19113a;

    /* JADX INFO: renamed from: b */
    private static final float f19114b = C1840Dp.m23553h(8);

    /* JADX INFO: renamed from: c */
    private static final float f19115c;

    /* JADX INFO: renamed from: d */
    private static final float f19116d;

    /* JADX INFO: renamed from: e */
    private static final float f19117e;

    /* JADX INFO: renamed from: f */
    private static final float f19118f;

    /* JADX INFO: renamed from: g */
    private static final float f19119g;

    /* JADX INFO: renamed from: h */
    private static final float f19120h;

    static {
        float f3 = 4;
        f19113a = C1840Dp.m23553h(f3);
        NavigationRailTokens navigationRailTokens = NavigationRailTokens.f23647a;
        f19115c = navigationRailTokens.m14395h();
        f19116d = navigationRailTokens.m14400m();
        f19117e = C1840Dp.m23553h(f3);
        float f4 = 2;
        f19118f = C1840Dp.m23553h(C1840Dp.m23553h(navigationRailTokens.m14392e() - navigationRailTokens.m14396i()) / f4);
        f19119g = C1840Dp.m23553h(C1840Dp.m23553h(navigationRailTokens.m14390c() - navigationRailTokens.m14396i()) / f4);
        f19120h = C1840Dp.m23553h(C1840Dp.m23553h(navigationRailTokens.m14400m() - navigationRailTokens.m14396i()) / f4);
    }

    /* JADX WARN: Code duplicated, block: B:102:0x011c  */
    /* JADX WARN: Code duplicated, block: B:105:0x012f  */
    /* JADX WARN: Code duplicated, block: B:108:0x016a  */
    /* JADX WARN: Code duplicated, block: B:112:0x0175  */
    /* JADX WARN: Code duplicated, block: B:114:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:0x007e  */
    /* JADX WARN: Code duplicated, block: B:49:0x0082  */
    /* JADX WARN: Code duplicated, block: B:51:0x008a  */
    /* JADX WARN: Code duplicated, block: B:52:0x008d  */
    /* JADX WARN: Code duplicated, block: B:55:0x0093  */
    /* JADX WARN: Code duplicated, block: B:58:0x009b  */
    /* JADX WARN: Code duplicated, block: B:59:0x009d  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:64:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:74:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:87:0x00ea A[PHI: r2 r4 r5 r10 r12
      0x00ea: PHI (r2v5 androidx.compose.ui.Modifier) = (r2v2 androidx.compose.ui.Modifier), (r2v9 androidx.compose.ui.Modifier) binds: [B:101:0x011a, B:86:0x00e9] A[DONT_GENERATE, DONT_INLINE]
      0x00ea: PHI (r4v20 int) = (r4v15 int), (r4v23 int) binds: [B:101:0x011a, B:86:0x00e9] A[DONT_GENERATE, DONT_INLINE]
      0x00ea: PHI (r5v6 long) = (r5v3 long), (r5v2 long) binds: [B:101:0x011a, B:86:0x00e9] A[DONT_GENERATE, DONT_INLINE]
      0x00ea: PHI (r10v11 long) = (r10v2 long), (r10v1 long) binds: [B:101:0x011a, B:86:0x00e9] A[DONT_GENERATE, DONT_INLINE]
      0x00ea: PHI (r12v8 kotlin.jvm.functions.Function3) = (r12v3 kotlin.jvm.functions.Function3), (r12v2 kotlin.jvm.functions.Function3) binds: [B:101:0x011a, B:86:0x00e9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:89:0x00f2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:90:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:91:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:94:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:97:0x0109  */
    /* JADX WARN: Code duplicated, block: B:99:0x0116  */
    /* JADX INFO: renamed from: a */
    public static final void m12304a(Modifier modifier, long j3, long j4, Function3 function3, WindowInsets windowInsets, final Function3 function4, Composer composer, final int i3, final int i4) {
        Modifier modifier2;
        int i5;
        long jM12297a;
        long jM11247c;
        Function3 function5;
        WindowInsets windowInsets2;
        int i6;
        Modifier modifier3;
        final WindowInsets windowInsetsM12298b;
        final Function3 function6;
        int i7;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        int i8;
        Composer composerMo14944y = composer.mo14944y(118552648);
        int i9 = i4 & 1;
        if (i9 != 0) {
            i5 = i3 | 6;
            modifier2 = modifier;
        } else if ((i3 & 6) == 0) {
            modifier2 = modifier;
            i5 = (composerMo14944y.mo14935p(modifier2) ? 4 : 2) | i3;
        } else {
            modifier2 = modifier;
            i5 = i3;
        }
        if ((i3 & 48) == 0) {
            if ((i4 & 2) == 0) {
                jM12297a = j3;
                int i10 = composerMo14944y.mo14941v(jM12297a) ? 32 : 16;
                i5 |= i10;
            } else {
                jM12297a = j3;
            }
            i5 |= i10;
        } else {
            jM12297a = j3;
        }
        if ((i3 & 384) == 0) {
            jM11247c = j4;
            i5 |= ((i4 & 4) == 0 && composerMo14944y.mo14941v(jM11247c)) ? 256 : 128;
        } else {
            jM11247c = j4;
        }
        int i11 = i4 & 8;
        if (i11 == 0) {
            if ((i3 & 3072) == 0) {
                function5 = function3;
                i5 |= composerMo14944y.mo14911N(function5) ? C13781a.f101803n : 1024;
            }
            if ((i3 & 24576) == 0) {
                if ((i4 & 16) == 0) {
                    windowInsets2 = windowInsets;
                    if (composerMo14944y.mo14935p(windowInsets2)) {
                        i8 = Http2.INITIAL_MAX_FRAME_SIZE;
                    }
                    i5 |= i8;
                } else {
                    windowInsets2 = windowInsets;
                }
                i8 = Segment.SIZE;
                i5 |= i8;
            } else {
                windowInsets2 = windowInsets;
            }
            if ((i4 & 32) != 0) {
                i5 |= 196608;
            } else if ((i3 & 196608) == 0) {
                if (composerMo14944y.mo14911N(function4)) {
                    i6 = 131072;
                } else {
                    i6 = 65536;
                }
                i5 |= i6;
            }
            if ((74899 & i5) == 74898 || !composerMo14944y.mo14921b()) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0 || composerMo14944y.mo14931l()) {
                    if (i9 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i4 & 2) != 0) {
                        jM12297a = NavigationRailDefaults.f19104a.m12297a(composerMo14944y, 6);
                        i5 &= -113;
                    }
                    if ((i4 & 4) != 0) {
                        jM11247c = ColorSchemeKt.m11247c(jM12297a, composerMo14944y, (i5 >> 3) & 14);
                        i5 &= -897;
                    }
                    if (i11 != 0) {
                        function5 = null;
                    }
                    if ((i4 & 16) != 0) {
                        i5 &= -57345;
                        windowInsetsM12298b = NavigationRailDefaults.f19104a.m12298b(composerMo14944y, 6);
                        function6 = function5;
                    }
                    long j5 = jM11247c;
                    i7 = i5;
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(118552648, i7, -1, "androidx.compose.material3.NavigationRail (NavigationRail.kt:118)");
                    }
                    int i12 = (i7 & 14) | 12582912;
                    int i13 = i7 << 3;
                    int i14 = i12 | (i13 & 896) | (i13 & 7168);
                    WindowInsets windowInsets3 = windowInsetsM12298b;
                    SurfaceKt.m12940a(modifier3, null, jM12297a, j5, 0.0f, 0.0f, null, ComposableLambdaKt.m16516e(-2092683357, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRail$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12319b(Composer composer2, int i15) {
                            if ((i15 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-2092683357, i15, -1, "androidx.compose.material3.NavigationRail.<anonymous> (NavigationRail.kt:124)");
                            }
                            Modifier.Companion companion = Modifier.INSTANCE;
                            Modifier modifierM6833a = SelectableGroupKt.m6833a(PaddingKt.m5393k(SizeKt.m5448A(WindowInsetsPaddingKt.m5579d(SizeKt.m5458d(companion, 0.0f, 1, null), windowInsetsM12298b), NavigationRailTokens.f23647a.m14395h(), 0.0f, 2, null), 0.0f, NavigationRailKt.m12316m(), 1, null));
                            Alignment.Horizontal horizontalM16915g = Alignment.INSTANCE.m16915g();
                            Arrangement.HorizontalOrVertical horizontalOrVerticalM5034o = Arrangement.f7231a.m5034o(NavigationRailKt.m12316m());
                            Function3 function7 = function6;
                            Function3 function8 = function4;
                            MeasurePolicy measurePolicyM5098a = ColumnKt.m5098a(horizontalOrVerticalM5034o, horizontalM16915g, composer2, 54);
                            int iM14891a = ComposablesKt.m14891a(composer2, 0);
                            CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                            Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM6833a);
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
                            Updater.m15877e(composerM15873a, measurePolicyM5098a, companion2.m19971c());
                            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion2.m19973e());
                            Function2 function2M19970b = companion2.m19970b();
                            if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                            }
                            Updater.m15877e(composerM15873a, modifierM16934e, companion2.m19972d());
                            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.f7322a;
                            composer2.mo14936q(722845512);
                            if (function7 != null) {
                                function7.invoke(columnScopeInstance, composer2, 6);
                                SpacerKt.m5502a(SizeKt.m5463i(companion, NavigationRailKt.f19114b), composer2, 6);
                            }
                            composer2.mo14933n();
                            function8.invoke(columnScopeInstance, composer2, 6);
                            composer2.mo14926g();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12319b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, i14, IronSourceConstants.FIRST_INSTANCE_RESULT);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    windowInsets2 = windowInsets3;
                    jM11247c = j5;
                } else {
                    composerMo14944y.mo14930k();
                    if ((i4 & 2) != 0) {
                        i5 &= -113;
                    }
                    if ((i4 & 4) != 0) {
                        i5 &= -897;
                    }
                    if ((i4 & 16) != 0) {
                        i5 &= -57345;
                    }
                    modifier3 = modifier2;
                }
                function6 = function5;
                windowInsetsM12298b = windowInsets2;
                long j6 = jM11247c;
                i7 = i5;
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(118552648, i7, -1, "androidx.compose.material3.NavigationRail (NavigationRail.kt:118)");
                }
                int i15 = (i7 & 14) | 12582912;
                int i16 = i7 << 3;
                int i17 = i15 | (i16 & 896) | (i16 & 7168);
                WindowInsets windowInsets4 = windowInsetsM12298b;
                SurfaceKt.m12940a(modifier3, null, jM12297a, j6, 0.0f, 0.0f, null, ComposableLambdaKt.m16516e(-2092683357, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRail$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12319b(Composer composer2, int i18) {
                        if ((i18 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-2092683357, i18, -1, "androidx.compose.material3.NavigationRail.<anonymous> (NavigationRail.kt:124)");
                        }
                        Modifier.Companion companion = Modifier.INSTANCE;
                        Modifier modifierM6833a = SelectableGroupKt.m6833a(PaddingKt.m5393k(SizeKt.m5448A(WindowInsetsPaddingKt.m5579d(SizeKt.m5458d(companion, 0.0f, 1, null), windowInsetsM12298b), NavigationRailTokens.f23647a.m14395h(), 0.0f, 2, null), 0.0f, NavigationRailKt.m12316m(), 1, null));
                        Alignment.Horizontal horizontalM16915g = Alignment.INSTANCE.m16915g();
                        Arrangement.HorizontalOrVertical horizontalOrVerticalM5034o = Arrangement.f7231a.m5034o(NavigationRailKt.m12316m());
                        Function3 function7 = function6;
                        Function3 function8 = function4;
                        MeasurePolicy measurePolicyM5098a = ColumnKt.m5098a(horizontalOrVerticalM5034o, horizontalM16915g, composer2, 54);
                        int iM14891a = ComposablesKt.m14891a(composer2, 0);
                        CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                        Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM6833a);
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
                        Updater.m15877e(composerM15873a, measurePolicyM5098a, companion2.m19971c());
                        Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion2.m19973e());
                        Function2 function2M19970b = companion2.m19970b();
                        if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        }
                        Updater.m15877e(composerM15873a, modifierM16934e, companion2.m19972d());
                        ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.f7322a;
                        composer2.mo14936q(722845512);
                        if (function7 != null) {
                            function7.invoke(columnScopeInstance, composer2, 6);
                            SpacerKt.m5502a(SizeKt.m5463i(companion, NavigationRailKt.f19114b), composer2, 6);
                        }
                        composer2.mo14933n();
                        function8.invoke(columnScopeInstance, composer2, 6);
                        composer2.mo14926g();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m12319b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, i17, IronSourceConstants.FIRST_INSTANCE_RESULT);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                windowInsets2 = windowInsets4;
                jM11247c = j6;
            } else {
                composerMo14944y.mo14930k();
                modifier3 = modifier2;
                function6 = function5;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier4 = modifier3;
                final long j7 = jM12297a;
                final long j8 = jM11247c;
                final Function3 function7 = function6;
                final WindowInsets windowInsets5 = windowInsets2;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRail$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12320b(Composer composer2, int i18) {
                        NavigationRailKt.m12304a(modifier4, j7, j8, function7, windowInsets5, function4, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m12320b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 3072;
        function5 = function3;
        if ((i3 & 24576) == 0) {
            if ((i4 & 16) == 0) {
                windowInsets2 = windowInsets;
                if (composerMo14944y.mo14935p(windowInsets2)) {
                    i8 = Http2.INITIAL_MAX_FRAME_SIZE;
                }
                i5 |= i8;
            } else {
                windowInsets2 = windowInsets;
            }
            i8 = Segment.SIZE;
            i5 |= i8;
        } else {
            windowInsets2 = windowInsets;
        }
        if ((i4 & 32) != 0) {
            i5 |= 196608;
        } else if ((i3 & 196608) == 0) {
            if (composerMo14944y.mo14911N(function4)) {
                i6 = 131072;
            } else {
                i6 = 65536;
            }
            i5 |= i6;
        }
        if ((74899 & i5) == 74898) {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i9 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if ((i4 & 2) != 0) {
                    jM12297a = NavigationRailDefaults.f19104a.m12297a(composerMo14944y, 6);
                    i5 &= -113;
                }
                if ((i4 & 4) != 0) {
                    jM11247c = ColorSchemeKt.m11247c(jM12297a, composerMo14944y, (i5 >> 3) & 14);
                    i5 &= -897;
                }
                if (i11 != 0) {
                    function5 = null;
                }
                if ((i4 & 16) != 0) {
                    i5 &= -57345;
                    windowInsetsM12298b = NavigationRailDefaults.f19104a.m12298b(composerMo14944y, 6);
                    function6 = function5;
                } else {
                    function6 = function5;
                    windowInsetsM12298b = windowInsets2;
                }
            } else {
                if (i9 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if ((i4 & 2) != 0) {
                    jM12297a = NavigationRailDefaults.f19104a.m12297a(composerMo14944y, 6);
                    i5 &= -113;
                }
                if ((i4 & 4) != 0) {
                    jM11247c = ColorSchemeKt.m11247c(jM12297a, composerMo14944y, (i5 >> 3) & 14);
                    i5 &= -897;
                }
                if (i11 != 0) {
                    function5 = null;
                }
                if ((i4 & 16) != 0) {
                    i5 &= -57345;
                    windowInsetsM12298b = NavigationRailDefaults.f19104a.m12298b(composerMo14944y, 6);
                    function6 = function5;
                } else {
                    function6 = function5;
                    windowInsetsM12298b = windowInsets2;
                }
            }
            long j9 = jM11247c;
            i7 = i5;
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(118552648, i7, -1, "androidx.compose.material3.NavigationRail (NavigationRail.kt:118)");
            }
            int i18 = (i7 & 14) | 12582912;
            int i19 = i7 << 3;
            int i110 = i18 | (i19 & 896) | (i19 & 7168);
            WindowInsets windowInsets6 = windowInsetsM12298b;
            SurfaceKt.m12940a(modifier3, null, jM12297a, j9, 0.0f, 0.0f, null, ComposableLambdaKt.m16516e(-2092683357, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRail$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m12319b(Composer composer2, int i111) {
                    if ((i111 & 3) == 2 && composer2.mo14921b()) {
                        composer2.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-2092683357, i111, -1, "androidx.compose.material3.NavigationRail.<anonymous> (NavigationRail.kt:124)");
                    }
                    Modifier.Companion companion = Modifier.INSTANCE;
                    Modifier modifierM6833a = SelectableGroupKt.m6833a(PaddingKt.m5393k(SizeKt.m5448A(WindowInsetsPaddingKt.m5579d(SizeKt.m5458d(companion, 0.0f, 1, null), windowInsetsM12298b), NavigationRailTokens.f23647a.m14395h(), 0.0f, 2, null), 0.0f, NavigationRailKt.m12316m(), 1, null));
                    Alignment.Horizontal horizontalM16915g = Alignment.INSTANCE.m16915g();
                    Arrangement.HorizontalOrVertical horizontalOrVerticalM5034o = Arrangement.f7231a.m5034o(NavigationRailKt.m12316m());
                    Function3 function8 = function6;
                    Function3 function9 = function4;
                    MeasurePolicy measurePolicyM5098a = ColumnKt.m5098a(horizontalOrVerticalM5034o, horizontalM16915g, composer2, 54);
                    int iM14891a = ComposablesKt.m14891a(composer2, 0);
                    CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                    Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM6833a);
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
                    Updater.m15877e(composerM15873a, measurePolicyM5098a, companion2.m19971c());
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion2.m19973e());
                    Function2 function2M19970b = companion2.m19970b();
                    if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    }
                    Updater.m15877e(composerM15873a, modifierM16934e, companion2.m19972d());
                    ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.f7322a;
                    composer2.mo14936q(722845512);
                    if (function8 != null) {
                        function8.invoke(columnScopeInstance, composer2, 6);
                        SpacerKt.m5502a(SizeKt.m5463i(companion, NavigationRailKt.f19114b), composer2, 6);
                    }
                    composer2.mo14933n();
                    function9.invoke(columnScopeInstance, composer2, 6);
                    composer2.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m12319b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54), composerMo14944y, i110, IronSourceConstants.FIRST_INSTANCE_RESULT);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            windowInsets2 = windowInsets6;
            jM11247c = j9;
        } else {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i9 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if ((i4 & 2) != 0) {
                    jM12297a = NavigationRailDefaults.f19104a.m12297a(composerMo14944y, 6);
                    i5 &= -113;
                }
                if ((i4 & 4) != 0) {
                    jM11247c = ColorSchemeKt.m11247c(jM12297a, composerMo14944y, (i5 >> 3) & 14);
                    i5 &= -897;
                }
                if (i11 != 0) {
                    function5 = null;
                }
                if ((i4 & 16) != 0) {
                    i5 &= -57345;
                    windowInsetsM12298b = NavigationRailDefaults.f19104a.m12298b(composerMo14944y, 6);
                    function6 = function5;
                } else {
                    function6 = function5;
                    windowInsetsM12298b = windowInsets2;
                }
            } else {
                if (i9 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if ((i4 & 2) != 0) {
                    jM12297a = NavigationRailDefaults.f19104a.m12297a(composerMo14944y, 6);
                    i5 &= -113;
                }
                if ((i4 & 4) != 0) {
                    jM11247c = ColorSchemeKt.m11247c(jM12297a, composerMo14944y, (i5 >> 3) & 14);
                    i5 &= -897;
                }
                if (i11 != 0) {
                    function5 = null;
                }
                if ((i4 & 16) != 0) {
                    i5 &= -57345;
                    windowInsetsM12298b = NavigationRailDefaults.f19104a.m12298b(composerMo14944y, 6);
                    function6 = function5;
                } else {
                    function6 = function5;
                    windowInsetsM12298b = windowInsets2;
                }
            }
            long j10 = jM11247c;
            i7 = i5;
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(118552648, i7, -1, "androidx.compose.material3.NavigationRail (NavigationRail.kt:118)");
            }
            int i111 = (i7 & 14) | 12582912;
            int i112 = i7 << 3;
            int i113 = i111 | (i112 & 896) | (i112 & 7168);
            WindowInsets windowInsets7 = windowInsetsM12298b;
            SurfaceKt.m12940a(modifier3, null, jM12297a, j10, 0.0f, 0.0f, null, ComposableLambdaKt.m16516e(-2092683357, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRail$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m12319b(Composer composer2, int i114) {
                    if ((i114 & 3) == 2 && composer2.mo14921b()) {
                        composer2.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-2092683357, i114, -1, "androidx.compose.material3.NavigationRail.<anonymous> (NavigationRail.kt:124)");
                    }
                    Modifier.Companion companion = Modifier.INSTANCE;
                    Modifier modifierM6833a = SelectableGroupKt.m6833a(PaddingKt.m5393k(SizeKt.m5448A(WindowInsetsPaddingKt.m5579d(SizeKt.m5458d(companion, 0.0f, 1, null), windowInsetsM12298b), NavigationRailTokens.f23647a.m14395h(), 0.0f, 2, null), 0.0f, NavigationRailKt.m12316m(), 1, null));
                    Alignment.Horizontal horizontalM16915g = Alignment.INSTANCE.m16915g();
                    Arrangement.HorizontalOrVertical horizontalOrVerticalM5034o = Arrangement.f7231a.m5034o(NavigationRailKt.m12316m());
                    Function3 function8 = function6;
                    Function3 function9 = function4;
                    MeasurePolicy measurePolicyM5098a = ColumnKt.m5098a(horizontalOrVerticalM5034o, horizontalM16915g, composer2, 54);
                    int iM14891a = ComposablesKt.m14891a(composer2, 0);
                    CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                    Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM6833a);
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
                    Updater.m15877e(composerM15873a, measurePolicyM5098a, companion2.m19971c());
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion2.m19973e());
                    Function2 function2M19970b = companion2.m19970b();
                    if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    }
                    Updater.m15877e(composerM15873a, modifierM16934e, companion2.m19972d());
                    ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.f7322a;
                    composer2.mo14936q(722845512);
                    if (function8 != null) {
                        function8.invoke(columnScopeInstance, composer2, 6);
                        SpacerKt.m5502a(SizeKt.m5463i(companion, NavigationRailKt.f19114b), composer2, 6);
                    }
                    composer2.mo14933n();
                    function9.invoke(columnScopeInstance, composer2, 6);
                    composer2.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m12319b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54), composerMo14944y, i113, IronSourceConstants.FIRST_INSTANCE_RESULT);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            windowInsets2 = windowInsets7;
            jM11247c = j10;
        }
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            final Modifier modifier5 = modifier3;
            final long j11 = jM12297a;
            final long j12 = jM11247c;
            final Function3 function8 = function6;
            final WindowInsets windowInsets8 = windowInsets2;
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRail$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m12320b(Composer composer2, int i114) {
                    NavigationRailKt.m12304a(modifier5, j11, j12, function8, windowInsets8, function4, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m12320b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x011f  */
    /* JADX WARN: Code duplicated, block: B:104:0x0133  */
    /* JADX WARN: Code duplicated, block: B:106:0x013e  */
    /* JADX WARN: Code duplicated, block: B:113:0x0152 A[PHI: r2 r4 r5 r7 r9 r12
      0x0152: PHI (r2v9 androidx.compose.material3.NavigationRailItemColors) = (r2v5 androidx.compose.material3.NavigationRailItemColors), (r2v12 androidx.compose.material3.NavigationRailItemColors) binds: [B:128:0x0176, B:112:0x014e] A[DONT_GENERATE, DONT_INLINE]
      0x0152: PHI (r4v33 androidx.compose.ui.Modifier) = (r4v7 androidx.compose.ui.Modifier), (r4v35 androidx.compose.ui.Modifier) binds: [B:128:0x0176, B:112:0x014e] A[DONT_GENERATE, DONT_INLINE]
      0x0152: PHI (r5v7 kotlin.jvm.functions.Function2) = (r5v3 kotlin.jvm.functions.Function2), (r5v2 kotlin.jvm.functions.Function2) binds: [B:128:0x0176, B:112:0x014e] A[DONT_GENERATE, DONT_INLINE]
      0x0152: PHI (r7v8 boolean) = (r7v4 boolean), (r7v3 boolean) binds: [B:128:0x0176, B:112:0x014e] A[DONT_GENERATE, DONT_INLINE]
      0x0152: PHI (r9v7 boolean) = (r9v3 boolean), (r9v2 boolean) binds: [B:128:0x0176, B:112:0x014e] A[DONT_GENERATE, DONT_INLINE]
      0x0152: PHI (r12v46 int) = (r12v24 int), (r12v47 int) binds: [B:128:0x0176, B:112:0x014e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:114:0x0156 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:115:0x0158  */
    /* JADX WARN: Code duplicated, block: B:116:0x015b  */
    /* JADX WARN: Code duplicated, block: B:118:0x015f  */
    /* JADX WARN: Code duplicated, block: B:120:0x0162  */
    /* JADX WARN: Code duplicated, block: B:123:0x0167  */
    /* JADX WARN: Code duplicated, block: B:126:0x016b  */
    /* JADX WARN: Code duplicated, block: B:127:0x0174  */
    /* JADX WARN: Code duplicated, block: B:129:0x0178  */
    /* JADX WARN: Code duplicated, block: B:132:0x0183  */
    /* JADX WARN: Code duplicated, block: B:135:0x0194  */
    /* JADX WARN: Code duplicated, block: B:137:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:139:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:142:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:143:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:146:0x023e  */
    /* JADX WARN: Code duplicated, block: B:149:0x024a  */
    /* JADX WARN: Code duplicated, block: B:150:0x024e  */
    /* JADX WARN: Code duplicated, block: B:153:0x026d  */
    /* JADX WARN: Code duplicated, block: B:155:0x027b  */
    /* JADX WARN: Code duplicated, block: B:158:0x0294  */
    /* JADX WARN: Code duplicated, block: B:159:0x0299  */
    /* JADX WARN: Code duplicated, block: B:162:0x02ea  */
    /* JADX WARN: Code duplicated, block: B:164:0x02f2  */
    /* JADX WARN: Code duplicated, block: B:167:0x02ff  */
    /* JADX WARN: Code duplicated, block: B:168:0x0312  */
    /* JADX WARN: Code duplicated, block: B:171:0x0349  */
    /* JADX WARN: Code duplicated, block: B:173:0x0351  */
    /* JADX WARN: Code duplicated, block: B:176:0x037c  */
    /* JADX WARN: Code duplicated, block: B:180:0x038d  */
    /* JADX WARN: Code duplicated, block: B:182:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x0069  */
    /* JADX WARN: Code duplicated, block: B:38:0x006e  */
    /* JADX WARN: Code duplicated, block: B:40:0x0072  */
    /* JADX WARN: Code duplicated, block: B:42:0x007a  */
    /* JADX WARN: Code duplicated, block: B:43:0x007d  */
    /* JADX WARN: Code duplicated, block: B:47:0x0084  */
    /* JADX WARN: Code duplicated, block: B:49:0x0089  */
    /* JADX WARN: Code duplicated, block: B:51:0x008d  */
    /* JADX WARN: Code duplicated, block: B:53:0x0095  */
    /* JADX WARN: Code duplicated, block: B:54:0x0098  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:61:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:68:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:71:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:73:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:74:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:78:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:80:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:83:0x00ec A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:87:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:90:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:91:0x0102  */
    /* JADX WARN: Code duplicated, block: B:93:0x0108  */
    /* JADX WARN: Code duplicated, block: B:95:0x010e  */
    /* JADX WARN: Code duplicated, block: B:96:0x0111  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: b */
    public static final void m12305b(final boolean z2, final Function0 function0, final Function2 function2, Modifier modifier, boolean z3, Function2 function3, boolean z4, NavigationRailItemColors navigationRailItemColors, MutableInteractionSource mutableInteractionSource, Composer composer, final int i3, final int i4) {
        int i5;
        int i6;
        Modifier modifier2;
        int i7;
        int i8;
        final boolean z5;
        int i9;
        int i10;
        final Function2 function4;
        int i11;
        int i12;
        boolean z6;
        int i13;
        int i14;
        int i15;
        Modifier modifier3;
        final NavigationRailItemColors navigationRailItemColorsM12302a;
        int i16;
        MutableInteractionSource mutableInteractionSource2;
        MutableInteractionSource mutableInteractionSource3;
        ComposableLambda composableLambdaM16516e;
        int iM14891a;
        Function0 function0M19969a;
        Composer composerM15873a;
        Function2 function2M19970b;
        float f3;
        final State stateM3212d;
        NavigationRailTokens navigationRailTokens;
        long jM17475a;
        boolean zMo14935p;
        Object objMo14909L;
        final Shape shapeM12687e;
        boolean zMo14935p2;
        Object objMo14909L2;
        MutableInteractionSource mutableInteractionSource4;
        final Modifier modifier4;
        final Function2 function5;
        final boolean z7;
        final boolean z8;
        NavigationRailItemColors navigationRailItemColors2;
        Object objMo14909L3;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        Composer composerMo14944y = composer.mo14944y(-1533971045);
        if ((i4 & 1) != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = (composerMo14944y.mo14938s(z2) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        if ((i4 & 2) != 0) {
            i5 |= 48;
        } else if ((i3 & 48) == 0) {
            i5 |= composerMo14944y.mo14911N(function0) ? 32 : 16;
        }
        if ((4 & i4) == 0) {
            if ((i3 & 384) == 0) {
                i5 |= composerMo14944y.mo14911N(function2) ? 256 : 128;
            }
            i6 = i4 & 8;
            if (i6 != 0) {
                if ((i3 & 3072) == 0) {
                    modifier2 = modifier;
                    if (composerMo14944y.mo14935p(modifier2)) {
                        i7 = C13781a.f101803n;
                    } else {
                        i7 = 1024;
                    }
                    i5 |= i7;
                }
                i8 = 16 & i4;
                if (i8 != 0) {
                    if ((i3 & 24576) == 0) {
                        z5 = z3;
                        if (composerMo14944y.mo14938s(z5)) {
                            i9 = Http2.INITIAL_MAX_FRAME_SIZE;
                        } else {
                            i9 = Segment.SIZE;
                        }
                        i5 |= i9;
                    }
                    i10 = 32 & i4;
                    if (i10 != 0) {
                        i5 |= 196608;
                        function4 = function3;
                    } else {
                        function4 = function3;
                        if ((i3 & 196608) == 0) {
                            if (composerMo14944y.mo14911N(function4)) {
                                i11 = 131072;
                            } else {
                                i11 = 65536;
                            }
                            i5 |= i11;
                        }
                    }
                    i12 = i4 & 64;
                    if (i12 != 0) {
                        i5 |= 1572864;
                        z6 = z4;
                    } else {
                        z6 = z4;
                        if ((i3 & 1572864) == 0) {
                            if (composerMo14944y.mo14938s(z6)) {
                                i13 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                            } else {
                                i13 = 524288;
                            }
                            i5 |= i13;
                        }
                    }
                    if ((i3 & 12582912) != 0) {
                        i5 |= ((i4 & 128) == 0 || !composerMo14944y.mo14935p(navigationRailItemColors)) ? 4194304 : 8388608;
                    }
                    i14 = 256 & i4;
                    if (i14 != 0) {
                        i5 |= 100663296;
                    } else if ((i3 & 100663296) == 0) {
                        if (composerMo14944y.mo14935p(mutableInteractionSource)) {
                            i15 = 67108864;
                        } else {
                            i15 = 33554432;
                        }
                        i5 |= i15;
                    }
                    if ((i5 & 38347923) == 38347922 || !composerMo14944y.mo14921b()) {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0 || composerMo14944y.mo14931l()) {
                            if (i6 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier;
                            }
                            if (i8 != 0) {
                                z5 = true;
                            }
                            if (i10 != 0) {
                                function4 = null;
                            }
                            if (i12 != 0) {
                                z6 = true;
                            }
                            if ((128 & i4) != 0) {
                                navigationRailItemColorsM12302a = NavigationRailItemDefaults.f19112a.m12302a(composerMo14944y, 6);
                                i5 &= -29360129;
                            } else {
                                navigationRailItemColorsM12302a = navigationRailItemColors;
                            }
                            if (i14 != 0) {
                                i16 = i5;
                                mutableInteractionSource2 = null;
                            }
                            composerMo14944y.mo14903F();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1533971045, i16, -1, "androidx.compose.material3.NavigationRailItem (NavigationRail.kt:181)");
                            }
                            composerMo14944y.mo14936q(-782588008);
                            if (mutableInteractionSource2 == null) {
                                objMo14909L3 = composerMo14944y.mo14909L();
                                if (objMo14909L3 == Composer.INSTANCE.m14946a()) {
                                    objMo14909L3 = InteractionSourceKt.m4968a();
                                    composerMo14944y.mo14902E(objMo14909L3);
                                }
                                mutableInteractionSource3 = (MutableInteractionSource) objMo14909L3;
                            } else {
                                mutableInteractionSource3 = mutableInteractionSource2;
                            }
                            composerMo14944y.mo14933n();
                            final NavigationRailItemColors navigationRailItemColors3 = navigationRailItemColorsM12302a;
                            final boolean z9 = z5;
                            final Function2 function6 = function4;
                            final boolean z10 = z6;
                            ComposableLambda composableLambdaM16516e2 = ComposableLambdaKt.m16516e(-1023357515, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$styledIcon$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: c */
                                private static final long m12326c(State state) {
                                    return ((Color) state.getValue()).getValue();
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12327b(Composer composer2, int i17) {
                                    if ((i17 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-1023357515, i17, -1, "androidx.compose.material3.NavigationRailItem.<anonymous> (NavigationRail.kt:186)");
                                    }
                                    State stateM3128a = SingleValueAnimationKt.m3128a(navigationRailItemColors3.m12300b(z2, z9), AnimationSpecKt.m3258n(IronSourceConstants.REWARDED_VIDEO_DAILY_CAPPED, 0, null, 6, null), null, null, composer2, 48, 12);
                                    Modifier modifierM21745a = (function6 == null || !(z10 || z2)) ? Modifier.INSTANCE : SemanticsModifierKt.m21745a(Modifier.INSTANCE, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$styledIcon$1.1
                                        /* JADX INFO: renamed from: b */
                                        public final void m12328b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                            m12328b((SemanticsPropertyReceiver) obj);
                                            return Unit.f175455a;
                                        }
                                    });
                                    Function2 function7 = function2;
                                    MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                                    int iM14891a2 = ComposablesKt.m14891a(composer2, 0);
                                    CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                                    Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM21745a);
                                    ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                                    Function0 function0M19969a2 = companion.m19969a();
                                    if (!(composer2.getApplier() instanceof Applier)) {
                                        ComposablesKt.m14893c();
                                    }
                                    composer2.mo14928i();
                                    if (composer2.getInserting()) {
                                        composer2.mo14915R(function0M19969a2);
                                    } else {
                                        composer2.mo14924e();
                                    }
                                    Composer composerM15873a2 = Updater.m15873a(composer2);
                                    Updater.m15877e(composerM15873a2, measurePolicyM5080h, companion.m19971c());
                                    Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d, companion.m19973e());
                                    Function2 function2M19970b2 = companion.m19970b();
                                    if (composerM15873a2.getInserting() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                                        composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                                        composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                                    }
                                    Updater.m15877e(composerM15873a2, modifierM16934e, companion.m19972d());
                                    BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                                    CompositionLocalKt.m15169b(ContentColorKt.m11360a().m15383d(Color.m17822h(m12326c(stateM3128a))), function7, composer2, ProvidedValue.f24868i);
                                    composer2.mo14926g();
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m12327b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54);
                            composerMo14944y.mo14936q(-782561860);
                            if (function4 == null) {
                                composableLambdaM16516e = null;
                            } else {
                                composableLambdaM16516e = ComposableLambdaKt.m16516e(-105269599, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$styledLabel$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: c */
                                    private static final long m12329c(State state) {
                                        return ((Color) state.getValue()).getValue();
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m12330b(Composer composer2, int i17) {
                                        if ((i17 & 3) == 2 && composer2.mo14921b()) {
                                            composer2.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(-105269599, i17, -1, "androidx.compose.material3.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:201)");
                                        }
                                        ProvideContentColorTextStyleKt.m13848a(m12329c(SingleValueAnimationKt.m3128a(navigationRailItemColorsM12302a.m12301c(z2, z5), AnimationSpecKt.m3258n(IronSourceConstants.REWARDED_VIDEO_DAILY_CAPPED, 0, null, 6, null), null, null, composer2, 48, 12)), TypographyKt.m13460c(NavigationRailTokens.f23647a.m14399l(), composer2, 6), function4, composer2, 0);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m12330b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composerMo14944y, 54);
                            }
                            composerMo14944y.mo14933n();
                            MutableInteractionSource mutableInteractionSource5 = mutableInteractionSource2;
                            Modifier modifierM5456b = SizeKt.m5456b(SelectableKt.m6835a(modifier3, z2, mutableInteractionSource3, null, z5, Role.m21687h(Role.INSTANCE.m21700g()), function0), 0.0f, f19116d, 1, null);
                            float f4 = f19115c;
                            Modifier modifierM5448A = SizeKt.m5448A(modifierM5456b, f4, 0.0f, 2, null);
                            MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16913e(), true);
                            iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                            CompositionLocalMap compositionLocalMapMo14923d = composerMo14944y.mo14923d();
                            Modifier modifierM16934e = ComposedModifierKt.m16934e(composerMo14944y, modifierM5448A);
                            ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                            function0M19969a = companion.m19969a();
                            Modifier modifier5 = modifier3;
                            if (!(composerMo14944y.getApplier() instanceof Applier)) {
                                ComposablesKt.m14893c();
                            }
                            composerMo14944y.mo14928i();
                            if (composerMo14944y.getInserting()) {
                                composerMo14944y.mo14915R(function0M19969a);
                            } else {
                                composerMo14944y.mo14924e();
                            }
                            composerM15873a = Updater.m15873a(composerMo14944y);
                            Updater.m15877e(composerM15873a, measurePolicyM5080h, companion.m19971c());
                            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion.m19973e());
                            function2M19970b = companion.m19970b();
                            if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                            }
                            Updater.m15877e(composerM15873a, modifierM16934e, companion.m19972d());
                            BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                            if (z2) {
                                f3 = 1.0f;
                            } else {
                                f3 = 0.0f;
                            }
                            stateM3212d = AnimateAsStateKt.m3212d(f3, AnimationSpecKt.m3258n(IronSourceConstants.REWARDED_VIDEO_DAILY_CAPPED, 0, null, 6, null), 0.0f, null, null, composerMo14944y, 48, 28);
                            Density density = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                            int iMo4391b1 = density.mo4391b1(f4);
                            navigationRailTokens = NavigationRailTokens.f23647a;
                            jM17475a = OffsetKt.m17475a((iMo4391b1 - density.mo4391b1(navigationRailTokens.m14392e())) / 2, 0.0f);
                            Unit unit = Unit.f175455a;
                            zMo14935p = composerMo14944y.mo14935p(mutableInteractionSource3) | composerMo14944y.mo14941v(jM17475a);
                            objMo14909L = composerMo14944y.mo14909L();
                            if (zMo14935p || objMo14909L == Composer.INSTANCE.m14946a()) {
                                objMo14909L = new MappedInteractionSource(mutableInteractionSource3, jM17475a, null);
                                composerMo14944y.mo14902E(objMo14909L);
                            }
                            final MappedInteractionSource mappedInteractionSource = (MappedInteractionSource) objMo14909L;
                            if (function4 != null) {
                                composerMo14944y.mo14936q(585295320);
                                shapeM12687e = ShapesKt.m12687e(navigationRailTokens.m14391d(), composerMo14944y, 6);
                                composerMo14944y.mo14933n();
                            } else {
                                composerMo14944y.mo14936q(585379857);
                                shapeM12687e = ShapesKt.m12687e(navigationRailTokens.m14401n(), composerMo14944y, 6);
                                composerMo14944y.mo14933n();
                            }
                            ComposableLambda composableLambdaM16516e3 = ComposableLambdaKt.m16516e(211026382, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$1$indicatorRipple$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12324b(Composer composer2, int i17) {
                                    if ((i17 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(211026382, i17, -1, "androidx.compose.material3.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:261)");
                                    }
                                    BoxKt.m5073a(IndicationKt.m4097b(ClipKt.m17131a(LayoutIdKt.m19667b(Modifier.INSTANCE, "indicatorRipple"), shapeM12687e), mappedInteractionSource, RippleKt.m12530d(false, 0.0f, 0L, composer2, 0, 7)), composer2, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m12324b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54);
                            ComposableLambda composableLambdaM16516e4 = ComposableLambdaKt.m16516e(-1862011490, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$1$indicator$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12322b(Composer composer2, int i17) {
                                    if ((i17 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-1862011490, i17, -1, "androidx.compose.material3.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:269)");
                                    }
                                    Modifier modifierM19667b = LayoutIdKt.m19667b(Modifier.INSTANCE, "indicator");
                                    boolean zMo14935p3 = composer2.mo14935p(stateM3212d);
                                    final State state = stateM3212d;
                                    Object objMo14909L4 = composer2.mo14909L();
                                    if (zMo14935p3 || objMo14909L4 == Composer.INSTANCE.m14946a()) {
                                        objMo14909L4 = new Function1<GraphicsLayerScope, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$1$indicator$1$1$1
                                            {
                                                super(1);
                                            }

                                            /* JADX INFO: renamed from: b */
                                            public final void m12323b(GraphicsLayerScope graphicsLayerScope) {
                                                graphicsLayerScope.mo17924c(((Number) state.getValue()).floatValue());
                                            }

                                            @Override // kotlin.jvm.functions.Function1
                                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                                m12323b((GraphicsLayerScope) obj);
                                                return Unit.f175455a;
                                            }
                                        };
                                        composer2.mo14902E(objMo14909L4);
                                    }
                                    BoxKt.m5073a(BackgroundKt.m3851a(GraphicsLayerModifierKt.m17909a(modifierM19667b, (Function1) objMo14909L4), navigationRailItemColorsM12302a.getSelectedIndicatorColor(), shapeM12687e), composer2, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m12322b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54);
                            zMo14935p2 = composerMo14944y.mo14935p(stateM3212d);
                            objMo14909L2 = composerMo14944y.mo14909L();
                            if (zMo14935p2 || objMo14909L2 == Composer.INSTANCE.m14946a()) {
                                objMo14909L2 = new Function0<Float>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$1$2$1
                                    {
                                        super(0);
                                    }

                                    @Override // kotlin.jvm.functions.Function0
                                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                    public final Float invoke() {
                                        return (Float) stateM3212d.getValue();
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L2);
                            }
                            m12306c(composableLambdaM16516e3, composableLambdaM16516e4, composableLambdaM16516e2, composableLambdaM16516e, z6, (Function0) objMo14909L2, composerMo14944y, (57344 & (i16 >> 6)) | 438);
                            composerMo14944y.mo14926g();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                            mutableInteractionSource4 = mutableInteractionSource5;
                            modifier4 = modifier5;
                            function5 = function4;
                            z7 = z5;
                            z8 = z6;
                            navigationRailItemColors2 = navigationRailItemColorsM12302a;
                        } else {
                            composerMo14944y.mo14930k();
                            if ((128 & i4) != 0) {
                                i5 &= -29360129;
                            }
                            modifier3 = modifier;
                            navigationRailItemColorsM12302a = navigationRailItemColors;
                        }
                        mutableInteractionSource2 = mutableInteractionSource;
                        i16 = i5;
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1533971045, i16, -1, "androidx.compose.material3.NavigationRailItem (NavigationRail.kt:181)");
                        }
                        composerMo14944y.mo14936q(-782588008);
                        if (mutableInteractionSource2 == null) {
                            objMo14909L3 = composerMo14944y.mo14909L();
                            if (objMo14909L3 == Composer.INSTANCE.m14946a()) {
                                objMo14909L3 = InteractionSourceKt.m4968a();
                                composerMo14944y.mo14902E(objMo14909L3);
                            }
                            mutableInteractionSource3 = (MutableInteractionSource) objMo14909L3;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource2;
                        }
                        composerMo14944y.mo14933n();
                        final NavigationRailItemColors navigationRailItemColors4 = navigationRailItemColorsM12302a;
                        final boolean z11 = z5;
                        final Function2 function7 = function4;
                        final boolean z12 = z6;
                        ComposableLambda composableLambdaM16516e5 = ComposableLambdaKt.m16516e(-1023357515, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$styledIcon$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: c */
                            private static final long m12326c(State state) {
                                return ((Color) state.getValue()).getValue();
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12327b(Composer composer2, int i17) {
                                if ((i17 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1023357515, i17, -1, "androidx.compose.material3.NavigationRailItem.<anonymous> (NavigationRail.kt:186)");
                                }
                                State stateM3128a = SingleValueAnimationKt.m3128a(navigationRailItemColors4.m12300b(z2, z11), AnimationSpecKt.m3258n(IronSourceConstants.REWARDED_VIDEO_DAILY_CAPPED, 0, null, 6, null), null, null, composer2, 48, 12);
                                Modifier modifierM21745a = (function7 == null || !(z12 || z2)) ? Modifier.INSTANCE : SemanticsModifierKt.m21745a(Modifier.INSTANCE, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$styledIcon$1.1
                                    /* JADX INFO: renamed from: b */
                                    public final void m12328b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m12328b((SemanticsPropertyReceiver) obj);
                                        return Unit.f175455a;
                                    }
                                });
                                Function2 function8 = function2;
                                MeasurePolicy measurePolicyM5080h2 = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                                int iM14891a2 = ComposablesKt.m14891a(composer2, 0);
                                CompositionLocalMap compositionLocalMapMo14923d2 = composer2.mo14923d();
                                Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composer2, modifierM21745a);
                                ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                                Function0 function0M19969a2 = companion2.m19969a();
                                if (!(composer2.getApplier() instanceof Applier)) {
                                    ComposablesKt.m14893c();
                                }
                                composer2.mo14928i();
                                if (composer2.getInserting()) {
                                    composer2.mo14915R(function0M19969a2);
                                } else {
                                    composer2.mo14924e();
                                }
                                Composer composerM15873a2 = Updater.m15873a(composer2);
                                Updater.m15877e(composerM15873a2, measurePolicyM5080h2, companion2.m19971c());
                                Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion2.m19973e());
                                Function2 function2M19970b2 = companion2.m19970b();
                                if (composerM15873a2.getInserting() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                                    composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                                    composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                                }
                                Updater.m15877e(composerM15873a2, modifierM16934e2, companion2.m19972d());
                                BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.f7298a;
                                CompositionLocalKt.m15169b(ContentColorKt.m11360a().m15383d(Color.m17822h(m12326c(stateM3128a))), function8, composer2, ProvidedValue.f24868i);
                                composer2.mo14926g();
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m12327b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54);
                        composerMo14944y.mo14936q(-782561860);
                        if (function4 == null) {
                            composableLambdaM16516e = null;
                        } else {
                            composableLambdaM16516e = ComposableLambdaKt.m16516e(-105269599, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$styledLabel$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: c */
                                private static final long m12329c(State state) {
                                    return ((Color) state.getValue()).getValue();
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12330b(Composer composer2, int i17) {
                                    if ((i17 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-105269599, i17, -1, "androidx.compose.material3.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:201)");
                                    }
                                    ProvideContentColorTextStyleKt.m13848a(m12329c(SingleValueAnimationKt.m3128a(navigationRailItemColorsM12302a.m12301c(z2, z5), AnimationSpecKt.m3258n(IronSourceConstants.REWARDED_VIDEO_DAILY_CAPPED, 0, null, 6, null), null, null, composer2, 48, 12)), TypographyKt.m13460c(NavigationRailTokens.f23647a.m14399l(), composer2, 6), function4, composer2, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m12330b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54);
                        }
                        composerMo14944y.mo14933n();
                        MutableInteractionSource mutableInteractionSource6 = mutableInteractionSource2;
                        Modifier modifierM5456b2 = SizeKt.m5456b(SelectableKt.m6835a(modifier3, z2, mutableInteractionSource3, null, z5, Role.m21687h(Role.INSTANCE.m21700g()), function0), 0.0f, f19116d, 1, null);
                        float f5 = f19115c;
                        Modifier modifierM5448A2 = SizeKt.m5448A(modifierM5456b2, f5, 0.0f, 2, null);
                        MeasurePolicy measurePolicyM5080h2 = BoxKt.m5080h(Alignment.INSTANCE.m16913e(), true);
                        iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                        CompositionLocalMap compositionLocalMapMo14923d2 = composerMo14944y.mo14923d();
                        Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5448A2);
                        ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                        function0M19969a = companion2.m19969a();
                        Modifier modifier6 = modifier3;
                        if (!(composerMo14944y.getApplier() instanceof Applier)) {
                            ComposablesKt.m14893c();
                        }
                        composerMo14944y.mo14928i();
                        if (composerMo14944y.getInserting()) {
                            composerMo14944y.mo14915R(function0M19969a);
                        } else {
                            composerMo14944y.mo14924e();
                        }
                        composerM15873a = Updater.m15873a(composerMo14944y);
                        Updater.m15877e(composerM15873a, measurePolicyM5080h2, companion2.m19971c());
                        Updater.m15877e(composerM15873a, compositionLocalMapMo14923d2, companion2.m19973e());
                        function2M19970b = companion2.m19970b();
                        if (composerM15873a.getInserting()) {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        } else {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        }
                        Updater.m15877e(composerM15873a, modifierM16934e2, companion2.m19972d());
                        BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.f7298a;
                        if (z2) {
                            f3 = 1.0f;
                        } else {
                            f3 = 0.0f;
                        }
                        stateM3212d = AnimateAsStateKt.m3212d(f3, AnimationSpecKt.m3258n(IronSourceConstants.REWARDED_VIDEO_DAILY_CAPPED, 0, null, 6, null), 0.0f, null, null, composerMo14944y, 48, 28);
                        Density density2 = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                        int iMo4391b2 = density2.mo4391b1(f5);
                        navigationRailTokens = NavigationRailTokens.f23647a;
                        jM17475a = OffsetKt.m17475a((iMo4391b2 - density2.mo4391b1(navigationRailTokens.m14392e())) / 2, 0.0f);
                        Unit unit2 = Unit.f175455a;
                        zMo14935p = composerMo14944y.mo14935p(mutableInteractionSource3) | composerMo14944y.mo14941v(jM17475a);
                        objMo14909L = composerMo14944y.mo14909L();
                        if (zMo14935p) {
                            objMo14909L = new MappedInteractionSource(mutableInteractionSource3, jM17475a, null);
                            composerMo14944y.mo14902E(objMo14909L);
                        } else {
                            objMo14909L = new MappedInteractionSource(mutableInteractionSource3, jM17475a, null);
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        final MappedInteractionSource mappedInteractionSource2 = (MappedInteractionSource) objMo14909L;
                        if (function4 != null) {
                            composerMo14944y.mo14936q(585295320);
                            shapeM12687e = ShapesKt.m12687e(navigationRailTokens.m14391d(), composerMo14944y, 6);
                            composerMo14944y.mo14933n();
                        } else {
                            composerMo14944y.mo14936q(585379857);
                            shapeM12687e = ShapesKt.m12687e(navigationRailTokens.m14401n(), composerMo14944y, 6);
                            composerMo14944y.mo14933n();
                        }
                        ComposableLambda composableLambdaM16516e6 = ComposableLambdaKt.m16516e(211026382, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$1$indicatorRipple$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12324b(Composer composer2, int i17) {
                                if ((i17 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(211026382, i17, -1, "androidx.compose.material3.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:261)");
                                }
                                BoxKt.m5073a(IndicationKt.m4097b(ClipKt.m17131a(LayoutIdKt.m19667b(Modifier.INSTANCE, "indicatorRipple"), shapeM12687e), mappedInteractionSource2, RippleKt.m12530d(false, 0.0f, 0L, composer2, 0, 7)), composer2, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m12324b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54);
                        ComposableLambda composableLambdaM16516e7 = ComposableLambdaKt.m16516e(-1862011490, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$1$indicator$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12322b(Composer composer2, int i17) {
                                if ((i17 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1862011490, i17, -1, "androidx.compose.material3.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:269)");
                                }
                                Modifier modifierM19667b = LayoutIdKt.m19667b(Modifier.INSTANCE, "indicator");
                                boolean zMo14935p3 = composer2.mo14935p(stateM3212d);
                                final State state = stateM3212d;
                                Object objMo14909L4 = composer2.mo14909L();
                                if (zMo14935p3 || objMo14909L4 == Composer.INSTANCE.m14946a()) {
                                    objMo14909L4 = new Function1<GraphicsLayerScope, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$1$indicator$1$1$1
                                        {
                                            super(1);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m12323b(GraphicsLayerScope graphicsLayerScope) {
                                            graphicsLayerScope.mo17924c(((Number) state.getValue()).floatValue());
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                            m12323b((GraphicsLayerScope) obj);
                                            return Unit.f175455a;
                                        }
                                    };
                                    composer2.mo14902E(objMo14909L4);
                                }
                                BoxKt.m5073a(BackgroundKt.m3851a(GraphicsLayerModifierKt.m17909a(modifierM19667b, (Function1) objMo14909L4), navigationRailItemColorsM12302a.getSelectedIndicatorColor(), shapeM12687e), composer2, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m12322b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54);
                        zMo14935p2 = composerMo14944y.mo14935p(stateM3212d);
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (zMo14935p2) {
                            objMo14909L2 = new Function0<Float>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$1$2$1
                                {
                                    super(0);
                                }

                                @Override // kotlin.jvm.functions.Function0
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final Float invoke() {
                                    return (Float) stateM3212d.getValue();
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L2);
                        } else {
                            objMo14909L2 = new Function0<Float>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$1$2$1
                                {
                                    super(0);
                                }

                                @Override // kotlin.jvm.functions.Function0
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final Float invoke() {
                                    return (Float) stateM3212d.getValue();
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L2);
                        }
                        m12306c(composableLambdaM16516e6, composableLambdaM16516e7, composableLambdaM16516e5, composableLambdaM16516e, z6, (Function0) objMo14909L2, composerMo14944y, (57344 & (i16 >> 6)) | 438);
                        composerMo14944y.mo14926g();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        mutableInteractionSource4 = mutableInteractionSource6;
                        modifier4 = modifier6;
                        function5 = function4;
                        z7 = z5;
                        z8 = z6;
                        navigationRailItemColors2 = navigationRailItemColorsM12302a;
                    } else {
                        composerMo14944y.mo14930k();
                        mutableInteractionSource4 = mutableInteractionSource;
                        function5 = function4;
                        z7 = z5;
                        z8 = z6;
                        modifier4 = modifier2;
                        navigationRailItemColors2 = navigationRailItemColors;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        final NavigationRailItemColors navigationRailItemColors5 = navigationRailItemColors2;
                        final MutableInteractionSource mutableInteractionSource7 = mutableInteractionSource4;
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12325b(Composer composer2, int i17) {
                                NavigationRailKt.m12305b(z2, function0, function2, modifier4, z7, function5, z8, navigationRailItemColors5, mutableInteractionSource7, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m12325b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= 24576;
                z5 = z3;
                i10 = 32 & i4;
                if (i10 != 0) {
                    i5 |= 196608;
                    function4 = function3;
                } else {
                    function4 = function3;
                    if ((i3 & 196608) == 0) {
                        if (composerMo14944y.mo14911N(function4)) {
                            i11 = 131072;
                        } else {
                            i11 = 65536;
                        }
                        i5 |= i11;
                    }
                }
                i12 = i4 & 64;
                if (i12 != 0) {
                    i5 |= 1572864;
                    z6 = z4;
                } else {
                    z6 = z4;
                    if ((i3 & 1572864) == 0) {
                        if (composerMo14944y.mo14938s(z6)) {
                            i13 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                        } else {
                            i13 = 524288;
                        }
                        i5 |= i13;
                    }
                }
                if ((i3 & 12582912) != 0) {
                    i5 |= ((i4 & 128) == 0 || !composerMo14944y.mo14935p(navigationRailItemColors)) ? 4194304 : 8388608;
                }
                i14 = 256 & i4;
                if (i14 != 0) {
                    i5 |= 100663296;
                } else if ((i3 & 100663296) == 0) {
                    if (composerMo14944y.mo14935p(mutableInteractionSource)) {
                        i15 = 67108864;
                    } else {
                        i15 = 33554432;
                    }
                    i5 |= i15;
                }
                if ((i5 & 38347923) == 38347922) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i6 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier;
                        }
                        if (i8 != 0) {
                            z5 = true;
                        }
                        if (i10 != 0) {
                            function4 = null;
                        }
                        if (i12 != 0) {
                            z6 = true;
                        }
                        if ((128 & i4) != 0) {
                            navigationRailItemColorsM12302a = NavigationRailItemDefaults.f19112a.m12302a(composerMo14944y, 6);
                            i5 &= -29360129;
                        } else {
                            navigationRailItemColorsM12302a = navigationRailItemColors;
                        }
                        if (i14 != 0) {
                            i16 = i5;
                            mutableInteractionSource2 = null;
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                            i16 = i5;
                        }
                    } else {
                        if (i6 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier;
                        }
                        if (i8 != 0) {
                            z5 = true;
                        }
                        if (i10 != 0) {
                            function4 = null;
                        }
                        if (i12 != 0) {
                            z6 = true;
                        }
                        if ((128 & i4) != 0) {
                            navigationRailItemColorsM12302a = NavigationRailItemDefaults.f19112a.m12302a(composerMo14944y, 6);
                            i5 &= -29360129;
                        } else {
                            navigationRailItemColorsM12302a = navigationRailItemColors;
                        }
                        if (i14 != 0) {
                            i16 = i5;
                            mutableInteractionSource2 = null;
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                            i16 = i5;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1533971045, i16, -1, "androidx.compose.material3.NavigationRailItem (NavigationRail.kt:181)");
                    }
                    composerMo14944y.mo14936q(-782588008);
                    if (mutableInteractionSource2 == null) {
                        objMo14909L3 = composerMo14944y.mo14909L();
                        if (objMo14909L3 == Composer.INSTANCE.m14946a()) {
                            objMo14909L3 = InteractionSourceKt.m4968a();
                            composerMo14944y.mo14902E(objMo14909L3);
                        }
                        mutableInteractionSource3 = (MutableInteractionSource) objMo14909L3;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                    composerMo14944y.mo14933n();
                    final NavigationRailItemColors navigationRailItemColors6 = navigationRailItemColorsM12302a;
                    final boolean z13 = z5;
                    final Function2 function8 = function4;
                    final boolean z14 = z6;
                    ComposableLambda composableLambdaM16516e8 = ComposableLambdaKt.m16516e(-1023357515, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$styledIcon$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: c */
                        private static final long m12326c(State state) {
                            return ((Color) state.getValue()).getValue();
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12327b(Composer composer2, int i17) {
                            if ((i17 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1023357515, i17, -1, "androidx.compose.material3.NavigationRailItem.<anonymous> (NavigationRail.kt:186)");
                            }
                            State stateM3128a = SingleValueAnimationKt.m3128a(navigationRailItemColors6.m12300b(z2, z13), AnimationSpecKt.m3258n(IronSourceConstants.REWARDED_VIDEO_DAILY_CAPPED, 0, null, 6, null), null, null, composer2, 48, 12);
                            Modifier modifierM21745a = (function8 == null || !(z14 || z2)) ? Modifier.INSTANCE : SemanticsModifierKt.m21745a(Modifier.INSTANCE, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$styledIcon$1.1
                                /* JADX INFO: renamed from: b */
                                public final void m12328b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m12328b((SemanticsPropertyReceiver) obj);
                                    return Unit.f175455a;
                                }
                            });
                            Function2 function9 = function2;
                            MeasurePolicy measurePolicyM5080h3 = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                            int iM14891a2 = ComposablesKt.m14891a(composer2, 0);
                            CompositionLocalMap compositionLocalMapMo14923d3 = composer2.mo14923d();
                            Modifier modifierM16934e3 = ComposedModifierKt.m16934e(composer2, modifierM21745a);
                            ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
                            Function0 function0M19969a2 = companion3.m19969a();
                            if (!(composer2.getApplier() instanceof Applier)) {
                                ComposablesKt.m14893c();
                            }
                            composer2.mo14928i();
                            if (composer2.getInserting()) {
                                composer2.mo14915R(function0M19969a2);
                            } else {
                                composer2.mo14924e();
                            }
                            Composer composerM15873a2 = Updater.m15873a(composer2);
                            Updater.m15877e(composerM15873a2, measurePolicyM5080h3, companion3.m19971c());
                            Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d3, companion3.m19973e());
                            Function2 function2M19970b2 = companion3.m19970b();
                            if (composerM15873a2.getInserting() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                                composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                                composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                            }
                            Updater.m15877e(composerM15873a2, modifierM16934e3, companion3.m19972d());
                            BoxScopeInstance boxScopeInstance3 = BoxScopeInstance.f7298a;
                            CompositionLocalKt.m15169b(ContentColorKt.m11360a().m15383d(Color.m17822h(m12326c(stateM3128a))), function9, composer2, ProvidedValue.f24868i);
                            composer2.mo14926g();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12327b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54);
                    composerMo14944y.mo14936q(-782561860);
                    if (function4 == null) {
                        composableLambdaM16516e = null;
                    } else {
                        composableLambdaM16516e = ComposableLambdaKt.m16516e(-105269599, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$styledLabel$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: c */
                            private static final long m12329c(State state) {
                                return ((Color) state.getValue()).getValue();
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12330b(Composer composer2, int i17) {
                                if ((i17 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-105269599, i17, -1, "androidx.compose.material3.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:201)");
                                }
                                ProvideContentColorTextStyleKt.m13848a(m12329c(SingleValueAnimationKt.m3128a(navigationRailItemColorsM12302a.m12301c(z2, z5), AnimationSpecKt.m3258n(IronSourceConstants.REWARDED_VIDEO_DAILY_CAPPED, 0, null, 6, null), null, null, composer2, 48, 12)), TypographyKt.m13460c(NavigationRailTokens.f23647a.m14399l(), composer2, 6), function4, composer2, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m12330b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54);
                    }
                    composerMo14944y.mo14933n();
                    MutableInteractionSource mutableInteractionSource8 = mutableInteractionSource2;
                    Modifier modifierM5456b3 = SizeKt.m5456b(SelectableKt.m6835a(modifier3, z2, mutableInteractionSource3, null, z5, Role.m21687h(Role.INSTANCE.m21700g()), function0), 0.0f, f19116d, 1, null);
                    float f6 = f19115c;
                    Modifier modifierM5448A3 = SizeKt.m5448A(modifierM5456b3, f6, 0.0f, 2, null);
                    MeasurePolicy measurePolicyM5080h3 = BoxKt.m5080h(Alignment.INSTANCE.m16913e(), true);
                    iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                    CompositionLocalMap compositionLocalMapMo14923d3 = composerMo14944y.mo14923d();
                    Modifier modifierM16934e3 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5448A3);
                    ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
                    function0M19969a = companion3.m19969a();
                    Modifier modifier7 = modifier3;
                    if (!(composerMo14944y.getApplier() instanceof Applier)) {
                        ComposablesKt.m14893c();
                    }
                    composerMo14944y.mo14928i();
                    if (composerMo14944y.getInserting()) {
                        composerMo14944y.mo14915R(function0M19969a);
                    } else {
                        composerMo14944y.mo14924e();
                    }
                    composerM15873a = Updater.m15873a(composerMo14944y);
                    Updater.m15877e(composerM15873a, measurePolicyM5080h3, companion3.m19971c());
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d3, companion3.m19973e());
                    function2M19970b = companion3.m19970b();
                    if (composerM15873a.getInserting()) {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    } else {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    }
                    Updater.m15877e(composerM15873a, modifierM16934e3, companion3.m19972d());
                    BoxScopeInstance boxScopeInstance3 = BoxScopeInstance.f7298a;
                    if (z2) {
                        f3 = 1.0f;
                    } else {
                        f3 = 0.0f;
                    }
                    stateM3212d = AnimateAsStateKt.m3212d(f3, AnimationSpecKt.m3258n(IronSourceConstants.REWARDED_VIDEO_DAILY_CAPPED, 0, null, 6, null), 0.0f, null, null, composerMo14944y, 48, 28);
                    Density density3 = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                    int iMo4391b3 = density3.mo4391b1(f6);
                    navigationRailTokens = NavigationRailTokens.f23647a;
                    jM17475a = OffsetKt.m17475a((iMo4391b3 - density3.mo4391b1(navigationRailTokens.m14392e())) / 2, 0.0f);
                    Unit unit3 = Unit.f175455a;
                    zMo14935p = composerMo14944y.mo14935p(mutableInteractionSource3) | composerMo14944y.mo14941v(jM17475a);
                    objMo14909L = composerMo14944y.mo14909L();
                    if (zMo14935p) {
                        objMo14909L = new MappedInteractionSource(mutableInteractionSource3, jM17475a, null);
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = new MappedInteractionSource(mutableInteractionSource3, jM17475a, null);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    final MappedInteractionSource mappedInteractionSource3 = (MappedInteractionSource) objMo14909L;
                    if (function4 != null) {
                        composerMo14944y.mo14936q(585295320);
                        shapeM12687e = ShapesKt.m12687e(navigationRailTokens.m14391d(), composerMo14944y, 6);
                        composerMo14944y.mo14933n();
                    } else {
                        composerMo14944y.mo14936q(585379857);
                        shapeM12687e = ShapesKt.m12687e(navigationRailTokens.m14401n(), composerMo14944y, 6);
                        composerMo14944y.mo14933n();
                    }
                    ComposableLambda composableLambdaM16516e9 = ComposableLambdaKt.m16516e(211026382, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$1$indicatorRipple$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12324b(Composer composer2, int i17) {
                            if ((i17 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(211026382, i17, -1, "androidx.compose.material3.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:261)");
                            }
                            BoxKt.m5073a(IndicationKt.m4097b(ClipKt.m17131a(LayoutIdKt.m19667b(Modifier.INSTANCE, "indicatorRipple"), shapeM12687e), mappedInteractionSource3, RippleKt.m12530d(false, 0.0f, 0L, composer2, 0, 7)), composer2, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12324b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54);
                    ComposableLambda composableLambdaM16516e10 = ComposableLambdaKt.m16516e(-1862011490, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$1$indicator$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12322b(Composer composer2, int i17) {
                            if ((i17 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1862011490, i17, -1, "androidx.compose.material3.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:269)");
                            }
                            Modifier modifierM19667b = LayoutIdKt.m19667b(Modifier.INSTANCE, "indicator");
                            boolean zMo14935p3 = composer2.mo14935p(stateM3212d);
                            final State state = stateM3212d;
                            Object objMo14909L4 = composer2.mo14909L();
                            if (zMo14935p3 || objMo14909L4 == Composer.INSTANCE.m14946a()) {
                                objMo14909L4 = new Function1<GraphicsLayerScope, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$1$indicator$1$1$1
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m12323b(GraphicsLayerScope graphicsLayerScope) {
                                        graphicsLayerScope.mo17924c(((Number) state.getValue()).floatValue());
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m12323b((GraphicsLayerScope) obj);
                                        return Unit.f175455a;
                                    }
                                };
                                composer2.mo14902E(objMo14909L4);
                            }
                            BoxKt.m5073a(BackgroundKt.m3851a(GraphicsLayerModifierKt.m17909a(modifierM19667b, (Function1) objMo14909L4), navigationRailItemColorsM12302a.getSelectedIndicatorColor(), shapeM12687e), composer2, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12322b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54);
                    zMo14935p2 = composerMo14944y.mo14935p(stateM3212d);
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (zMo14935p2) {
                        objMo14909L2 = new Function0<Float>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$1$2$1
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Float invoke() {
                                return (Float) stateM3212d.getValue();
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    } else {
                        objMo14909L2 = new Function0<Float>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$1$2$1
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Float invoke() {
                                return (Float) stateM3212d.getValue();
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    m12306c(composableLambdaM16516e9, composableLambdaM16516e10, composableLambdaM16516e8, composableLambdaM16516e, z6, (Function0) objMo14909L2, composerMo14944y, (57344 & (i16 >> 6)) | 438);
                    composerMo14944y.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    mutableInteractionSource4 = mutableInteractionSource8;
                    modifier4 = modifier7;
                    function5 = function4;
                    z7 = z5;
                    z8 = z6;
                    navigationRailItemColors2 = navigationRailItemColorsM12302a;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i6 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier;
                        }
                        if (i8 != 0) {
                            z5 = true;
                        }
                        if (i10 != 0) {
                            function4 = null;
                        }
                        if (i12 != 0) {
                            z6 = true;
                        }
                        if ((128 & i4) != 0) {
                            navigationRailItemColorsM12302a = NavigationRailItemDefaults.f19112a.m12302a(composerMo14944y, 6);
                            i5 &= -29360129;
                        } else {
                            navigationRailItemColorsM12302a = navigationRailItemColors;
                        }
                        if (i14 != 0) {
                            i16 = i5;
                            mutableInteractionSource2 = null;
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                            i16 = i5;
                        }
                    } else {
                        if (i6 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier;
                        }
                        if (i8 != 0) {
                            z5 = true;
                        }
                        if (i10 != 0) {
                            function4 = null;
                        }
                        if (i12 != 0) {
                            z6 = true;
                        }
                        if ((128 & i4) != 0) {
                            navigationRailItemColorsM12302a = NavigationRailItemDefaults.f19112a.m12302a(composerMo14944y, 6);
                            i5 &= -29360129;
                        } else {
                            navigationRailItemColorsM12302a = navigationRailItemColors;
                        }
                        if (i14 != 0) {
                            i16 = i5;
                            mutableInteractionSource2 = null;
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                            i16 = i5;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1533971045, i16, -1, "androidx.compose.material3.NavigationRailItem (NavigationRail.kt:181)");
                    }
                    composerMo14944y.mo14936q(-782588008);
                    if (mutableInteractionSource2 == null) {
                        objMo14909L3 = composerMo14944y.mo14909L();
                        if (objMo14909L3 == Composer.INSTANCE.m14946a()) {
                            objMo14909L3 = InteractionSourceKt.m4968a();
                            composerMo14944y.mo14902E(objMo14909L3);
                        }
                        mutableInteractionSource3 = (MutableInteractionSource) objMo14909L3;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                    composerMo14944y.mo14933n();
                    final NavigationRailItemColors navigationRailItemColors7 = navigationRailItemColorsM12302a;
                    final boolean z15 = z5;
                    final Function2 function9 = function4;
                    final boolean z16 = z6;
                    ComposableLambda composableLambdaM16516e11 = ComposableLambdaKt.m16516e(-1023357515, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$styledIcon$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: c */
                        private static final long m12326c(State state) {
                            return ((Color) state.getValue()).getValue();
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12327b(Composer composer2, int i17) {
                            if ((i17 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1023357515, i17, -1, "androidx.compose.material3.NavigationRailItem.<anonymous> (NavigationRail.kt:186)");
                            }
                            State stateM3128a = SingleValueAnimationKt.m3128a(navigationRailItemColors7.m12300b(z2, z15), AnimationSpecKt.m3258n(IronSourceConstants.REWARDED_VIDEO_DAILY_CAPPED, 0, null, 6, null), null, null, composer2, 48, 12);
                            Modifier modifierM21745a = (function9 == null || !(z16 || z2)) ? Modifier.INSTANCE : SemanticsModifierKt.m21745a(Modifier.INSTANCE, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$styledIcon$1.1
                                /* JADX INFO: renamed from: b */
                                public final void m12328b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m12328b((SemanticsPropertyReceiver) obj);
                                    return Unit.f175455a;
                                }
                            });
                            Function2 function10 = function2;
                            MeasurePolicy measurePolicyM5080h4 = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                            int iM14891a2 = ComposablesKt.m14891a(composer2, 0);
                            CompositionLocalMap compositionLocalMapMo14923d4 = composer2.mo14923d();
                            Modifier modifierM16934e4 = ComposedModifierKt.m16934e(composer2, modifierM21745a);
                            ComposeUiNode.Companion companion4 = ComposeUiNode.INSTANCE;
                            Function0 function0M19969a2 = companion4.m19969a();
                            if (!(composer2.getApplier() instanceof Applier)) {
                                ComposablesKt.m14893c();
                            }
                            composer2.mo14928i();
                            if (composer2.getInserting()) {
                                composer2.mo14915R(function0M19969a2);
                            } else {
                                composer2.mo14924e();
                            }
                            Composer composerM15873a2 = Updater.m15873a(composer2);
                            Updater.m15877e(composerM15873a2, measurePolicyM5080h4, companion4.m19971c());
                            Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d4, companion4.m19973e());
                            Function2 function2M19970b2 = companion4.m19970b();
                            if (composerM15873a2.getInserting() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                                composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                                composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                            }
                            Updater.m15877e(composerM15873a2, modifierM16934e4, companion4.m19972d());
                            BoxScopeInstance boxScopeInstance4 = BoxScopeInstance.f7298a;
                            CompositionLocalKt.m15169b(ContentColorKt.m11360a().m15383d(Color.m17822h(m12326c(stateM3128a))), function10, composer2, ProvidedValue.f24868i);
                            composer2.mo14926g();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12327b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54);
                    composerMo14944y.mo14936q(-782561860);
                    if (function4 == null) {
                        composableLambdaM16516e = null;
                    } else {
                        composableLambdaM16516e = ComposableLambdaKt.m16516e(-105269599, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$styledLabel$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: c */
                            private static final long m12329c(State state) {
                                return ((Color) state.getValue()).getValue();
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12330b(Composer composer2, int i17) {
                                if ((i17 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-105269599, i17, -1, "androidx.compose.material3.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:201)");
                                }
                                ProvideContentColorTextStyleKt.m13848a(m12329c(SingleValueAnimationKt.m3128a(navigationRailItemColorsM12302a.m12301c(z2, z5), AnimationSpecKt.m3258n(IronSourceConstants.REWARDED_VIDEO_DAILY_CAPPED, 0, null, 6, null), null, null, composer2, 48, 12)), TypographyKt.m13460c(NavigationRailTokens.f23647a.m14399l(), composer2, 6), function4, composer2, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m12330b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54);
                    }
                    composerMo14944y.mo14933n();
                    MutableInteractionSource mutableInteractionSource9 = mutableInteractionSource2;
                    Modifier modifierM5456b4 = SizeKt.m5456b(SelectableKt.m6835a(modifier3, z2, mutableInteractionSource3, null, z5, Role.m21687h(Role.INSTANCE.m21700g()), function0), 0.0f, f19116d, 1, null);
                    float f7 = f19115c;
                    Modifier modifierM5448A4 = SizeKt.m5448A(modifierM5456b4, f7, 0.0f, 2, null);
                    MeasurePolicy measurePolicyM5080h4 = BoxKt.m5080h(Alignment.INSTANCE.m16913e(), true);
                    iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                    CompositionLocalMap compositionLocalMapMo14923d4 = composerMo14944y.mo14923d();
                    Modifier modifierM16934e4 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5448A4);
                    ComposeUiNode.Companion companion4 = ComposeUiNode.INSTANCE;
                    function0M19969a = companion4.m19969a();
                    Modifier modifier8 = modifier3;
                    if (!(composerMo14944y.getApplier() instanceof Applier)) {
                        ComposablesKt.m14893c();
                    }
                    composerMo14944y.mo14928i();
                    if (composerMo14944y.getInserting()) {
                        composerMo14944y.mo14915R(function0M19969a);
                    } else {
                        composerMo14944y.mo14924e();
                    }
                    composerM15873a = Updater.m15873a(composerMo14944y);
                    Updater.m15877e(composerM15873a, measurePolicyM5080h4, companion4.m19971c());
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d4, companion4.m19973e());
                    function2M19970b = companion4.m19970b();
                    if (composerM15873a.getInserting()) {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    } else {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    }
                    Updater.m15877e(composerM15873a, modifierM16934e4, companion4.m19972d());
                    BoxScopeInstance boxScopeInstance4 = BoxScopeInstance.f7298a;
                    if (z2) {
                        f3 = 1.0f;
                    } else {
                        f3 = 0.0f;
                    }
                    stateM3212d = AnimateAsStateKt.m3212d(f3, AnimationSpecKt.m3258n(IronSourceConstants.REWARDED_VIDEO_DAILY_CAPPED, 0, null, 6, null), 0.0f, null, null, composerMo14944y, 48, 28);
                    Density density4 = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                    int iMo4391b4 = density4.mo4391b1(f7);
                    navigationRailTokens = NavigationRailTokens.f23647a;
                    jM17475a = OffsetKt.m17475a((iMo4391b4 - density4.mo4391b1(navigationRailTokens.m14392e())) / 2, 0.0f);
                    Unit unit4 = Unit.f175455a;
                    zMo14935p = composerMo14944y.mo14935p(mutableInteractionSource3) | composerMo14944y.mo14941v(jM17475a);
                    objMo14909L = composerMo14944y.mo14909L();
                    if (zMo14935p) {
                        objMo14909L = new MappedInteractionSource(mutableInteractionSource3, jM17475a, null);
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = new MappedInteractionSource(mutableInteractionSource3, jM17475a, null);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    final MappedInteractionSource mappedInteractionSource4 = (MappedInteractionSource) objMo14909L;
                    if (function4 != null) {
                        composerMo14944y.mo14936q(585295320);
                        shapeM12687e = ShapesKt.m12687e(navigationRailTokens.m14391d(), composerMo14944y, 6);
                        composerMo14944y.mo14933n();
                    } else {
                        composerMo14944y.mo14936q(585379857);
                        shapeM12687e = ShapesKt.m12687e(navigationRailTokens.m14401n(), composerMo14944y, 6);
                        composerMo14944y.mo14933n();
                    }
                    ComposableLambda composableLambdaM16516e12 = ComposableLambdaKt.m16516e(211026382, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$1$indicatorRipple$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12324b(Composer composer2, int i17) {
                            if ((i17 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(211026382, i17, -1, "androidx.compose.material3.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:261)");
                            }
                            BoxKt.m5073a(IndicationKt.m4097b(ClipKt.m17131a(LayoutIdKt.m19667b(Modifier.INSTANCE, "indicatorRipple"), shapeM12687e), mappedInteractionSource4, RippleKt.m12530d(false, 0.0f, 0L, composer2, 0, 7)), composer2, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12324b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54);
                    ComposableLambda composableLambdaM16516e13 = ComposableLambdaKt.m16516e(-1862011490, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$1$indicator$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12322b(Composer composer2, int i17) {
                            if ((i17 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1862011490, i17, -1, "androidx.compose.material3.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:269)");
                            }
                            Modifier modifierM19667b = LayoutIdKt.m19667b(Modifier.INSTANCE, "indicator");
                            boolean zMo14935p3 = composer2.mo14935p(stateM3212d);
                            final State state = stateM3212d;
                            Object objMo14909L4 = composer2.mo14909L();
                            if (zMo14935p3 || objMo14909L4 == Composer.INSTANCE.m14946a()) {
                                objMo14909L4 = new Function1<GraphicsLayerScope, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$1$indicator$1$1$1
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m12323b(GraphicsLayerScope graphicsLayerScope) {
                                        graphicsLayerScope.mo17924c(((Number) state.getValue()).floatValue());
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m12323b((GraphicsLayerScope) obj);
                                        return Unit.f175455a;
                                    }
                                };
                                composer2.mo14902E(objMo14909L4);
                            }
                            BoxKt.m5073a(BackgroundKt.m3851a(GraphicsLayerModifierKt.m17909a(modifierM19667b, (Function1) objMo14909L4), navigationRailItemColorsM12302a.getSelectedIndicatorColor(), shapeM12687e), composer2, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12322b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54);
                    zMo14935p2 = composerMo14944y.mo14935p(stateM3212d);
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (zMo14935p2) {
                        objMo14909L2 = new Function0<Float>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$1$2$1
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Float invoke() {
                                return (Float) stateM3212d.getValue();
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    } else {
                        objMo14909L2 = new Function0<Float>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$1$2$1
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Float invoke() {
                                return (Float) stateM3212d.getValue();
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    m12306c(composableLambdaM16516e12, composableLambdaM16516e13, composableLambdaM16516e11, composableLambdaM16516e, z6, (Function0) objMo14909L2, composerMo14944y, (57344 & (i16 >> 6)) | 438);
                    composerMo14944y.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    mutableInteractionSource4 = mutableInteractionSource9;
                    modifier4 = modifier8;
                    function5 = function4;
                    z7 = z5;
                    z8 = z6;
                    navigationRailItemColors2 = navigationRailItemColorsM12302a;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final NavigationRailItemColors navigationRailItemColors8 = navigationRailItemColors2;
                    final MutableInteractionSource mutableInteractionSource10 = mutableInteractionSource4;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12325b(Composer composer2, int i17) {
                            NavigationRailKt.m12305b(z2, function0, function2, modifier4, z7, function5, z8, navigationRailItemColors8, mutableInteractionSource10, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12325b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 3072;
            modifier2 = modifier;
            i8 = 16 & i4;
            if (i8 != 0) {
                if ((i3 & 24576) == 0) {
                    z5 = z3;
                    if (composerMo14944y.mo14938s(z5)) {
                        i9 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i9 = Segment.SIZE;
                    }
                    i5 |= i9;
                }
                i10 = 32 & i4;
                if (i10 != 0) {
                    i5 |= 196608;
                    function4 = function3;
                } else {
                    function4 = function3;
                    if ((i3 & 196608) == 0) {
                        if (composerMo14944y.mo14911N(function4)) {
                            i11 = 131072;
                        } else {
                            i11 = 65536;
                        }
                        i5 |= i11;
                    }
                }
                i12 = i4 & 64;
                if (i12 != 0) {
                    i5 |= 1572864;
                    z6 = z4;
                } else {
                    z6 = z4;
                    if ((i3 & 1572864) == 0) {
                        if (composerMo14944y.mo14938s(z6)) {
                            i13 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                        } else {
                            i13 = 524288;
                        }
                        i5 |= i13;
                    }
                }
                if ((i3 & 12582912) != 0) {
                    i5 |= ((i4 & 128) == 0 || !composerMo14944y.mo14935p(navigationRailItemColors)) ? 4194304 : 8388608;
                }
                i14 = 256 & i4;
                if (i14 != 0) {
                    i5 |= 100663296;
                } else if ((i3 & 100663296) == 0) {
                    if (composerMo14944y.mo14935p(mutableInteractionSource)) {
                        i15 = 67108864;
                    } else {
                        i15 = 33554432;
                    }
                    i5 |= i15;
                }
                if ((i5 & 38347923) == 38347922) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i6 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier;
                        }
                        if (i8 != 0) {
                            z5 = true;
                        }
                        if (i10 != 0) {
                            function4 = null;
                        }
                        if (i12 != 0) {
                            z6 = true;
                        }
                        if ((128 & i4) != 0) {
                            navigationRailItemColorsM12302a = NavigationRailItemDefaults.f19112a.m12302a(composerMo14944y, 6);
                            i5 &= -29360129;
                        } else {
                            navigationRailItemColorsM12302a = navigationRailItemColors;
                        }
                        if (i14 != 0) {
                            i16 = i5;
                            mutableInteractionSource2 = null;
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                            i16 = i5;
                        }
                    } else {
                        if (i6 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier;
                        }
                        if (i8 != 0) {
                            z5 = true;
                        }
                        if (i10 != 0) {
                            function4 = null;
                        }
                        if (i12 != 0) {
                            z6 = true;
                        }
                        if ((128 & i4) != 0) {
                            navigationRailItemColorsM12302a = NavigationRailItemDefaults.f19112a.m12302a(composerMo14944y, 6);
                            i5 &= -29360129;
                        } else {
                            navigationRailItemColorsM12302a = navigationRailItemColors;
                        }
                        if (i14 != 0) {
                            i16 = i5;
                            mutableInteractionSource2 = null;
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                            i16 = i5;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1533971045, i16, -1, "androidx.compose.material3.NavigationRailItem (NavigationRail.kt:181)");
                    }
                    composerMo14944y.mo14936q(-782588008);
                    if (mutableInteractionSource2 == null) {
                        objMo14909L3 = composerMo14944y.mo14909L();
                        if (objMo14909L3 == Composer.INSTANCE.m14946a()) {
                            objMo14909L3 = InteractionSourceKt.m4968a();
                            composerMo14944y.mo14902E(objMo14909L3);
                        }
                        mutableInteractionSource3 = (MutableInteractionSource) objMo14909L3;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                    composerMo14944y.mo14933n();
                    final NavigationRailItemColors navigationRailItemColors9 = navigationRailItemColorsM12302a;
                    final boolean z17 = z5;
                    final Function2 function10 = function4;
                    final boolean z18 = z6;
                    ComposableLambda composableLambdaM16516e14 = ComposableLambdaKt.m16516e(-1023357515, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$styledIcon$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: c */
                        private static final long m12326c(State state) {
                            return ((Color) state.getValue()).getValue();
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12327b(Composer composer2, int i17) {
                            if ((i17 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1023357515, i17, -1, "androidx.compose.material3.NavigationRailItem.<anonymous> (NavigationRail.kt:186)");
                            }
                            State stateM3128a = SingleValueAnimationKt.m3128a(navigationRailItemColors9.m12300b(z2, z17), AnimationSpecKt.m3258n(IronSourceConstants.REWARDED_VIDEO_DAILY_CAPPED, 0, null, 6, null), null, null, composer2, 48, 12);
                            Modifier modifierM21745a = (function10 == null || !(z18 || z2)) ? Modifier.INSTANCE : SemanticsModifierKt.m21745a(Modifier.INSTANCE, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$styledIcon$1.1
                                /* JADX INFO: renamed from: b */
                                public final void m12328b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m12328b((SemanticsPropertyReceiver) obj);
                                    return Unit.f175455a;
                                }
                            });
                            Function2 function11 = function2;
                            MeasurePolicy measurePolicyM5080h5 = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                            int iM14891a2 = ComposablesKt.m14891a(composer2, 0);
                            CompositionLocalMap compositionLocalMapMo14923d5 = composer2.mo14923d();
                            Modifier modifierM16934e5 = ComposedModifierKt.m16934e(composer2, modifierM21745a);
                            ComposeUiNode.Companion companion5 = ComposeUiNode.INSTANCE;
                            Function0 function0M19969a2 = companion5.m19969a();
                            if (!(composer2.getApplier() instanceof Applier)) {
                                ComposablesKt.m14893c();
                            }
                            composer2.mo14928i();
                            if (composer2.getInserting()) {
                                composer2.mo14915R(function0M19969a2);
                            } else {
                                composer2.mo14924e();
                            }
                            Composer composerM15873a2 = Updater.m15873a(composer2);
                            Updater.m15877e(composerM15873a2, measurePolicyM5080h5, companion5.m19971c());
                            Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d5, companion5.m19973e());
                            Function2 function2M19970b2 = companion5.m19970b();
                            if (composerM15873a2.getInserting() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                                composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                                composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                            }
                            Updater.m15877e(composerM15873a2, modifierM16934e5, companion5.m19972d());
                            BoxScopeInstance boxScopeInstance5 = BoxScopeInstance.f7298a;
                            CompositionLocalKt.m15169b(ContentColorKt.m11360a().m15383d(Color.m17822h(m12326c(stateM3128a))), function11, composer2, ProvidedValue.f24868i);
                            composer2.mo14926g();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12327b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54);
                    composerMo14944y.mo14936q(-782561860);
                    if (function4 == null) {
                        composableLambdaM16516e = null;
                    } else {
                        composableLambdaM16516e = ComposableLambdaKt.m16516e(-105269599, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$styledLabel$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: c */
                            private static final long m12329c(State state) {
                                return ((Color) state.getValue()).getValue();
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12330b(Composer composer2, int i17) {
                                if ((i17 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-105269599, i17, -1, "androidx.compose.material3.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:201)");
                                }
                                ProvideContentColorTextStyleKt.m13848a(m12329c(SingleValueAnimationKt.m3128a(navigationRailItemColorsM12302a.m12301c(z2, z5), AnimationSpecKt.m3258n(IronSourceConstants.REWARDED_VIDEO_DAILY_CAPPED, 0, null, 6, null), null, null, composer2, 48, 12)), TypographyKt.m13460c(NavigationRailTokens.f23647a.m14399l(), composer2, 6), function4, composer2, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m12330b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54);
                    }
                    composerMo14944y.mo14933n();
                    MutableInteractionSource mutableInteractionSource11 = mutableInteractionSource2;
                    Modifier modifierM5456b5 = SizeKt.m5456b(SelectableKt.m6835a(modifier3, z2, mutableInteractionSource3, null, z5, Role.m21687h(Role.INSTANCE.m21700g()), function0), 0.0f, f19116d, 1, null);
                    float f8 = f19115c;
                    Modifier modifierM5448A5 = SizeKt.m5448A(modifierM5456b5, f8, 0.0f, 2, null);
                    MeasurePolicy measurePolicyM5080h5 = BoxKt.m5080h(Alignment.INSTANCE.m16913e(), true);
                    iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                    CompositionLocalMap compositionLocalMapMo14923d5 = composerMo14944y.mo14923d();
                    Modifier modifierM16934e5 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5448A5);
                    ComposeUiNode.Companion companion5 = ComposeUiNode.INSTANCE;
                    function0M19969a = companion5.m19969a();
                    Modifier modifier9 = modifier3;
                    if (!(composerMo14944y.getApplier() instanceof Applier)) {
                        ComposablesKt.m14893c();
                    }
                    composerMo14944y.mo14928i();
                    if (composerMo14944y.getInserting()) {
                        composerMo14944y.mo14915R(function0M19969a);
                    } else {
                        composerMo14944y.mo14924e();
                    }
                    composerM15873a = Updater.m15873a(composerMo14944y);
                    Updater.m15877e(composerM15873a, measurePolicyM5080h5, companion5.m19971c());
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d5, companion5.m19973e());
                    function2M19970b = companion5.m19970b();
                    if (composerM15873a.getInserting()) {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    } else {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    }
                    Updater.m15877e(composerM15873a, modifierM16934e5, companion5.m19972d());
                    BoxScopeInstance boxScopeInstance5 = BoxScopeInstance.f7298a;
                    if (z2) {
                        f3 = 1.0f;
                    } else {
                        f3 = 0.0f;
                    }
                    stateM3212d = AnimateAsStateKt.m3212d(f3, AnimationSpecKt.m3258n(IronSourceConstants.REWARDED_VIDEO_DAILY_CAPPED, 0, null, 6, null), 0.0f, null, null, composerMo14944y, 48, 28);
                    Density density5 = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                    int iMo4391b5 = density5.mo4391b1(f8);
                    navigationRailTokens = NavigationRailTokens.f23647a;
                    jM17475a = OffsetKt.m17475a((iMo4391b5 - density5.mo4391b1(navigationRailTokens.m14392e())) / 2, 0.0f);
                    Unit unit5 = Unit.f175455a;
                    zMo14935p = composerMo14944y.mo14935p(mutableInteractionSource3) | composerMo14944y.mo14941v(jM17475a);
                    objMo14909L = composerMo14944y.mo14909L();
                    if (zMo14935p) {
                        objMo14909L = new MappedInteractionSource(mutableInteractionSource3, jM17475a, null);
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = new MappedInteractionSource(mutableInteractionSource3, jM17475a, null);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    final MappedInteractionSource mappedInteractionSource5 = (MappedInteractionSource) objMo14909L;
                    if (function4 != null) {
                        composerMo14944y.mo14936q(585295320);
                        shapeM12687e = ShapesKt.m12687e(navigationRailTokens.m14391d(), composerMo14944y, 6);
                        composerMo14944y.mo14933n();
                    } else {
                        composerMo14944y.mo14936q(585379857);
                        shapeM12687e = ShapesKt.m12687e(navigationRailTokens.m14401n(), composerMo14944y, 6);
                        composerMo14944y.mo14933n();
                    }
                    ComposableLambda composableLambdaM16516e15 = ComposableLambdaKt.m16516e(211026382, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$1$indicatorRipple$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12324b(Composer composer2, int i17) {
                            if ((i17 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(211026382, i17, -1, "androidx.compose.material3.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:261)");
                            }
                            BoxKt.m5073a(IndicationKt.m4097b(ClipKt.m17131a(LayoutIdKt.m19667b(Modifier.INSTANCE, "indicatorRipple"), shapeM12687e), mappedInteractionSource5, RippleKt.m12530d(false, 0.0f, 0L, composer2, 0, 7)), composer2, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12324b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54);
                    ComposableLambda composableLambdaM16516e16 = ComposableLambdaKt.m16516e(-1862011490, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$1$indicator$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12322b(Composer composer2, int i17) {
                            if ((i17 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1862011490, i17, -1, "androidx.compose.material3.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:269)");
                            }
                            Modifier modifierM19667b = LayoutIdKt.m19667b(Modifier.INSTANCE, "indicator");
                            boolean zMo14935p3 = composer2.mo14935p(stateM3212d);
                            final State state = stateM3212d;
                            Object objMo14909L4 = composer2.mo14909L();
                            if (zMo14935p3 || objMo14909L4 == Composer.INSTANCE.m14946a()) {
                                objMo14909L4 = new Function1<GraphicsLayerScope, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$1$indicator$1$1$1
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m12323b(GraphicsLayerScope graphicsLayerScope) {
                                        graphicsLayerScope.mo17924c(((Number) state.getValue()).floatValue());
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m12323b((GraphicsLayerScope) obj);
                                        return Unit.f175455a;
                                    }
                                };
                                composer2.mo14902E(objMo14909L4);
                            }
                            BoxKt.m5073a(BackgroundKt.m3851a(GraphicsLayerModifierKt.m17909a(modifierM19667b, (Function1) objMo14909L4), navigationRailItemColorsM12302a.getSelectedIndicatorColor(), shapeM12687e), composer2, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12322b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54);
                    zMo14935p2 = composerMo14944y.mo14935p(stateM3212d);
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (zMo14935p2) {
                        objMo14909L2 = new Function0<Float>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$1$2$1
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Float invoke() {
                                return (Float) stateM3212d.getValue();
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    } else {
                        objMo14909L2 = new Function0<Float>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$1$2$1
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Float invoke() {
                                return (Float) stateM3212d.getValue();
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    m12306c(composableLambdaM16516e15, composableLambdaM16516e16, composableLambdaM16516e14, composableLambdaM16516e, z6, (Function0) objMo14909L2, composerMo14944y, (57344 & (i16 >> 6)) | 438);
                    composerMo14944y.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    mutableInteractionSource4 = mutableInteractionSource11;
                    modifier4 = modifier9;
                    function5 = function4;
                    z7 = z5;
                    z8 = z6;
                    navigationRailItemColors2 = navigationRailItemColorsM12302a;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i6 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier;
                        }
                        if (i8 != 0) {
                            z5 = true;
                        }
                        if (i10 != 0) {
                            function4 = null;
                        }
                        if (i12 != 0) {
                            z6 = true;
                        }
                        if ((128 & i4) != 0) {
                            navigationRailItemColorsM12302a = NavigationRailItemDefaults.f19112a.m12302a(composerMo14944y, 6);
                            i5 &= -29360129;
                        } else {
                            navigationRailItemColorsM12302a = navigationRailItemColors;
                        }
                        if (i14 != 0) {
                            i16 = i5;
                            mutableInteractionSource2 = null;
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                            i16 = i5;
                        }
                    } else {
                        if (i6 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier;
                        }
                        if (i8 != 0) {
                            z5 = true;
                        }
                        if (i10 != 0) {
                            function4 = null;
                        }
                        if (i12 != 0) {
                            z6 = true;
                        }
                        if ((128 & i4) != 0) {
                            navigationRailItemColorsM12302a = NavigationRailItemDefaults.f19112a.m12302a(composerMo14944y, 6);
                            i5 &= -29360129;
                        } else {
                            navigationRailItemColorsM12302a = navigationRailItemColors;
                        }
                        if (i14 != 0) {
                            i16 = i5;
                            mutableInteractionSource2 = null;
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                            i16 = i5;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1533971045, i16, -1, "androidx.compose.material3.NavigationRailItem (NavigationRail.kt:181)");
                    }
                    composerMo14944y.mo14936q(-782588008);
                    if (mutableInteractionSource2 == null) {
                        objMo14909L3 = composerMo14944y.mo14909L();
                        if (objMo14909L3 == Composer.INSTANCE.m14946a()) {
                            objMo14909L3 = InteractionSourceKt.m4968a();
                            composerMo14944y.mo14902E(objMo14909L3);
                        }
                        mutableInteractionSource3 = (MutableInteractionSource) objMo14909L3;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                    composerMo14944y.mo14933n();
                    final NavigationRailItemColors navigationRailItemColors10 = navigationRailItemColorsM12302a;
                    final boolean z19 = z5;
                    final Function2 function11 = function4;
                    final boolean z110 = z6;
                    ComposableLambda composableLambdaM16516e17 = ComposableLambdaKt.m16516e(-1023357515, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$styledIcon$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: c */
                        private static final long m12326c(State state) {
                            return ((Color) state.getValue()).getValue();
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12327b(Composer composer2, int i17) {
                            if ((i17 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1023357515, i17, -1, "androidx.compose.material3.NavigationRailItem.<anonymous> (NavigationRail.kt:186)");
                            }
                            State stateM3128a = SingleValueAnimationKt.m3128a(navigationRailItemColors10.m12300b(z2, z19), AnimationSpecKt.m3258n(IronSourceConstants.REWARDED_VIDEO_DAILY_CAPPED, 0, null, 6, null), null, null, composer2, 48, 12);
                            Modifier modifierM21745a = (function11 == null || !(z110 || z2)) ? Modifier.INSTANCE : SemanticsModifierKt.m21745a(Modifier.INSTANCE, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$styledIcon$1.1
                                /* JADX INFO: renamed from: b */
                                public final void m12328b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m12328b((SemanticsPropertyReceiver) obj);
                                    return Unit.f175455a;
                                }
                            });
                            Function2 function12 = function2;
                            MeasurePolicy measurePolicyM5080h6 = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                            int iM14891a2 = ComposablesKt.m14891a(composer2, 0);
                            CompositionLocalMap compositionLocalMapMo14923d6 = composer2.mo14923d();
                            Modifier modifierM16934e6 = ComposedModifierKt.m16934e(composer2, modifierM21745a);
                            ComposeUiNode.Companion companion6 = ComposeUiNode.INSTANCE;
                            Function0 function0M19969a2 = companion6.m19969a();
                            if (!(composer2.getApplier() instanceof Applier)) {
                                ComposablesKt.m14893c();
                            }
                            composer2.mo14928i();
                            if (composer2.getInserting()) {
                                composer2.mo14915R(function0M19969a2);
                            } else {
                                composer2.mo14924e();
                            }
                            Composer composerM15873a2 = Updater.m15873a(composer2);
                            Updater.m15877e(composerM15873a2, measurePolicyM5080h6, companion6.m19971c());
                            Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d6, companion6.m19973e());
                            Function2 function2M19970b2 = companion6.m19970b();
                            if (composerM15873a2.getInserting() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                                composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                                composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                            }
                            Updater.m15877e(composerM15873a2, modifierM16934e6, companion6.m19972d());
                            BoxScopeInstance boxScopeInstance6 = BoxScopeInstance.f7298a;
                            CompositionLocalKt.m15169b(ContentColorKt.m11360a().m15383d(Color.m17822h(m12326c(stateM3128a))), function12, composer2, ProvidedValue.f24868i);
                            composer2.mo14926g();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12327b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54);
                    composerMo14944y.mo14936q(-782561860);
                    if (function4 == null) {
                        composableLambdaM16516e = null;
                    } else {
                        composableLambdaM16516e = ComposableLambdaKt.m16516e(-105269599, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$styledLabel$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: c */
                            private static final long m12329c(State state) {
                                return ((Color) state.getValue()).getValue();
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12330b(Composer composer2, int i17) {
                                if ((i17 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-105269599, i17, -1, "androidx.compose.material3.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:201)");
                                }
                                ProvideContentColorTextStyleKt.m13848a(m12329c(SingleValueAnimationKt.m3128a(navigationRailItemColorsM12302a.m12301c(z2, z5), AnimationSpecKt.m3258n(IronSourceConstants.REWARDED_VIDEO_DAILY_CAPPED, 0, null, 6, null), null, null, composer2, 48, 12)), TypographyKt.m13460c(NavigationRailTokens.f23647a.m14399l(), composer2, 6), function4, composer2, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m12330b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54);
                    }
                    composerMo14944y.mo14933n();
                    MutableInteractionSource mutableInteractionSource12 = mutableInteractionSource2;
                    Modifier modifierM5456b6 = SizeKt.m5456b(SelectableKt.m6835a(modifier3, z2, mutableInteractionSource3, null, z5, Role.m21687h(Role.INSTANCE.m21700g()), function0), 0.0f, f19116d, 1, null);
                    float f9 = f19115c;
                    Modifier modifierM5448A6 = SizeKt.m5448A(modifierM5456b6, f9, 0.0f, 2, null);
                    MeasurePolicy measurePolicyM5080h6 = BoxKt.m5080h(Alignment.INSTANCE.m16913e(), true);
                    iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                    CompositionLocalMap compositionLocalMapMo14923d6 = composerMo14944y.mo14923d();
                    Modifier modifierM16934e6 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5448A6);
                    ComposeUiNode.Companion companion6 = ComposeUiNode.INSTANCE;
                    function0M19969a = companion6.m19969a();
                    Modifier modifier10 = modifier3;
                    if (!(composerMo14944y.getApplier() instanceof Applier)) {
                        ComposablesKt.m14893c();
                    }
                    composerMo14944y.mo14928i();
                    if (composerMo14944y.getInserting()) {
                        composerMo14944y.mo14915R(function0M19969a);
                    } else {
                        composerMo14944y.mo14924e();
                    }
                    composerM15873a = Updater.m15873a(composerMo14944y);
                    Updater.m15877e(composerM15873a, measurePolicyM5080h6, companion6.m19971c());
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d6, companion6.m19973e());
                    function2M19970b = companion6.m19970b();
                    if (composerM15873a.getInserting()) {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    } else {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    }
                    Updater.m15877e(composerM15873a, modifierM16934e6, companion6.m19972d());
                    BoxScopeInstance boxScopeInstance6 = BoxScopeInstance.f7298a;
                    if (z2) {
                        f3 = 1.0f;
                    } else {
                        f3 = 0.0f;
                    }
                    stateM3212d = AnimateAsStateKt.m3212d(f3, AnimationSpecKt.m3258n(IronSourceConstants.REWARDED_VIDEO_DAILY_CAPPED, 0, null, 6, null), 0.0f, null, null, composerMo14944y, 48, 28);
                    Density density6 = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                    int iMo4391b6 = density6.mo4391b1(f9);
                    navigationRailTokens = NavigationRailTokens.f23647a;
                    jM17475a = OffsetKt.m17475a((iMo4391b6 - density6.mo4391b1(navigationRailTokens.m14392e())) / 2, 0.0f);
                    Unit unit6 = Unit.f175455a;
                    zMo14935p = composerMo14944y.mo14935p(mutableInteractionSource3) | composerMo14944y.mo14941v(jM17475a);
                    objMo14909L = composerMo14944y.mo14909L();
                    if (zMo14935p) {
                        objMo14909L = new MappedInteractionSource(mutableInteractionSource3, jM17475a, null);
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = new MappedInteractionSource(mutableInteractionSource3, jM17475a, null);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    final MappedInteractionSource mappedInteractionSource6 = (MappedInteractionSource) objMo14909L;
                    if (function4 != null) {
                        composerMo14944y.mo14936q(585295320);
                        shapeM12687e = ShapesKt.m12687e(navigationRailTokens.m14391d(), composerMo14944y, 6);
                        composerMo14944y.mo14933n();
                    } else {
                        composerMo14944y.mo14936q(585379857);
                        shapeM12687e = ShapesKt.m12687e(navigationRailTokens.m14401n(), composerMo14944y, 6);
                        composerMo14944y.mo14933n();
                    }
                    ComposableLambda composableLambdaM16516e18 = ComposableLambdaKt.m16516e(211026382, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$1$indicatorRipple$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12324b(Composer composer2, int i17) {
                            if ((i17 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(211026382, i17, -1, "androidx.compose.material3.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:261)");
                            }
                            BoxKt.m5073a(IndicationKt.m4097b(ClipKt.m17131a(LayoutIdKt.m19667b(Modifier.INSTANCE, "indicatorRipple"), shapeM12687e), mappedInteractionSource6, RippleKt.m12530d(false, 0.0f, 0L, composer2, 0, 7)), composer2, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12324b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54);
                    ComposableLambda composableLambdaM16516e19 = ComposableLambdaKt.m16516e(-1862011490, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$1$indicator$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12322b(Composer composer2, int i17) {
                            if ((i17 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1862011490, i17, -1, "androidx.compose.material3.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:269)");
                            }
                            Modifier modifierM19667b = LayoutIdKt.m19667b(Modifier.INSTANCE, "indicator");
                            boolean zMo14935p3 = composer2.mo14935p(stateM3212d);
                            final State state = stateM3212d;
                            Object objMo14909L4 = composer2.mo14909L();
                            if (zMo14935p3 || objMo14909L4 == Composer.INSTANCE.m14946a()) {
                                objMo14909L4 = new Function1<GraphicsLayerScope, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$1$indicator$1$1$1
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m12323b(GraphicsLayerScope graphicsLayerScope) {
                                        graphicsLayerScope.mo17924c(((Number) state.getValue()).floatValue());
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m12323b((GraphicsLayerScope) obj);
                                        return Unit.f175455a;
                                    }
                                };
                                composer2.mo14902E(objMo14909L4);
                            }
                            BoxKt.m5073a(BackgroundKt.m3851a(GraphicsLayerModifierKt.m17909a(modifierM19667b, (Function1) objMo14909L4), navigationRailItemColorsM12302a.getSelectedIndicatorColor(), shapeM12687e), composer2, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12322b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54);
                    zMo14935p2 = composerMo14944y.mo14935p(stateM3212d);
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (zMo14935p2) {
                        objMo14909L2 = new Function0<Float>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$1$2$1
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Float invoke() {
                                return (Float) stateM3212d.getValue();
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    } else {
                        objMo14909L2 = new Function0<Float>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$1$2$1
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Float invoke() {
                                return (Float) stateM3212d.getValue();
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    m12306c(composableLambdaM16516e18, composableLambdaM16516e19, composableLambdaM16516e17, composableLambdaM16516e, z6, (Function0) objMo14909L2, composerMo14944y, (57344 & (i16 >> 6)) | 438);
                    composerMo14944y.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    mutableInteractionSource4 = mutableInteractionSource12;
                    modifier4 = modifier10;
                    function5 = function4;
                    z7 = z5;
                    z8 = z6;
                    navigationRailItemColors2 = navigationRailItemColorsM12302a;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final NavigationRailItemColors navigationRailItemColors11 = navigationRailItemColors2;
                    final MutableInteractionSource mutableInteractionSource13 = mutableInteractionSource4;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12325b(Composer composer2, int i17) {
                            NavigationRailKt.m12305b(z2, function0, function2, modifier4, z7, function5, z8, navigationRailItemColors11, mutableInteractionSource13, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12325b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 24576;
            z5 = z3;
            i10 = 32 & i4;
            if (i10 != 0) {
                i5 |= 196608;
                function4 = function3;
            } else {
                function4 = function3;
                if ((i3 & 196608) == 0) {
                    if (composerMo14944y.mo14911N(function4)) {
                        i11 = 131072;
                    } else {
                        i11 = 65536;
                    }
                    i5 |= i11;
                }
            }
            i12 = i4 & 64;
            if (i12 != 0) {
                i5 |= 1572864;
                z6 = z4;
            } else {
                z6 = z4;
                if ((i3 & 1572864) == 0) {
                    if (composerMo14944y.mo14938s(z6)) {
                        i13 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i13 = 524288;
                    }
                    i5 |= i13;
                }
            }
            if ((i3 & 12582912) != 0) {
                i5 |= ((i4 & 128) == 0 || !composerMo14944y.mo14935p(navigationRailItemColors)) ? 4194304 : 8388608;
            }
            i14 = 256 & i4;
            if (i14 != 0) {
                i5 |= 100663296;
            } else if ((i3 & 100663296) == 0) {
                if (composerMo14944y.mo14935p(mutableInteractionSource)) {
                    i15 = 67108864;
                } else {
                    i15 = 33554432;
                }
                i5 |= i15;
            }
            if ((i5 & 38347923) == 38347922) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i6 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier;
                    }
                    if (i8 != 0) {
                        z5 = true;
                    }
                    if (i10 != 0) {
                        function4 = null;
                    }
                    if (i12 != 0) {
                        z6 = true;
                    }
                    if ((128 & i4) != 0) {
                        navigationRailItemColorsM12302a = NavigationRailItemDefaults.f19112a.m12302a(composerMo14944y, 6);
                        i5 &= -29360129;
                    } else {
                        navigationRailItemColorsM12302a = navigationRailItemColors;
                    }
                    if (i14 != 0) {
                        i16 = i5;
                        mutableInteractionSource2 = null;
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                        i16 = i5;
                    }
                } else {
                    if (i6 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier;
                    }
                    if (i8 != 0) {
                        z5 = true;
                    }
                    if (i10 != 0) {
                        function4 = null;
                    }
                    if (i12 != 0) {
                        z6 = true;
                    }
                    if ((128 & i4) != 0) {
                        navigationRailItemColorsM12302a = NavigationRailItemDefaults.f19112a.m12302a(composerMo14944y, 6);
                        i5 &= -29360129;
                    } else {
                        navigationRailItemColorsM12302a = navigationRailItemColors;
                    }
                    if (i14 != 0) {
                        i16 = i5;
                        mutableInteractionSource2 = null;
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                        i16 = i5;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1533971045, i16, -1, "androidx.compose.material3.NavigationRailItem (NavigationRail.kt:181)");
                }
                composerMo14944y.mo14936q(-782588008);
                if (mutableInteractionSource2 == null) {
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (objMo14909L3 == Composer.INSTANCE.m14946a()) {
                        objMo14909L3 = InteractionSourceKt.m4968a();
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    mutableInteractionSource3 = (MutableInteractionSource) objMo14909L3;
                } else {
                    mutableInteractionSource3 = mutableInteractionSource2;
                }
                composerMo14944y.mo14933n();
                final NavigationRailItemColors navigationRailItemColors12 = navigationRailItemColorsM12302a;
                final boolean z111 = z5;
                final Function2 function12 = function4;
                final boolean z112 = z6;
                ComposableLambda composableLambdaM16516e110 = ComposableLambdaKt.m16516e(-1023357515, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$styledIcon$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: c */
                    private static final long m12326c(State state) {
                        return ((Color) state.getValue()).getValue();
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12327b(Composer composer2, int i17) {
                        if ((i17 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1023357515, i17, -1, "androidx.compose.material3.NavigationRailItem.<anonymous> (NavigationRail.kt:186)");
                        }
                        State stateM3128a = SingleValueAnimationKt.m3128a(navigationRailItemColors12.m12300b(z2, z111), AnimationSpecKt.m3258n(IronSourceConstants.REWARDED_VIDEO_DAILY_CAPPED, 0, null, 6, null), null, null, composer2, 48, 12);
                        Modifier modifierM21745a = (function12 == null || !(z112 || z2)) ? Modifier.INSTANCE : SemanticsModifierKt.m21745a(Modifier.INSTANCE, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$styledIcon$1.1
                            /* JADX INFO: renamed from: b */
                            public final void m12328b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m12328b((SemanticsPropertyReceiver) obj);
                                return Unit.f175455a;
                            }
                        });
                        Function2 function13 = function2;
                        MeasurePolicy measurePolicyM5080h7 = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                        int iM14891a2 = ComposablesKt.m14891a(composer2, 0);
                        CompositionLocalMap compositionLocalMapMo14923d7 = composer2.mo14923d();
                        Modifier modifierM16934e7 = ComposedModifierKt.m16934e(composer2, modifierM21745a);
                        ComposeUiNode.Companion companion7 = ComposeUiNode.INSTANCE;
                        Function0 function0M19969a2 = companion7.m19969a();
                        if (!(composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.m14893c();
                        }
                        composer2.mo14928i();
                        if (composer2.getInserting()) {
                            composer2.mo14915R(function0M19969a2);
                        } else {
                            composer2.mo14924e();
                        }
                        Composer composerM15873a2 = Updater.m15873a(composer2);
                        Updater.m15877e(composerM15873a2, measurePolicyM5080h7, companion7.m19971c());
                        Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d7, companion7.m19973e());
                        Function2 function2M19970b2 = companion7.m19970b();
                        if (composerM15873a2.getInserting() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                            composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                            composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                        }
                        Updater.m15877e(composerM15873a2, modifierM16934e7, companion7.m19972d());
                        BoxScopeInstance boxScopeInstance7 = BoxScopeInstance.f7298a;
                        CompositionLocalKt.m15169b(ContentColorKt.m11360a().m15383d(Color.m17822h(m12326c(stateM3128a))), function13, composer2, ProvidedValue.f24868i);
                        composer2.mo14926g();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m12327b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54);
                composerMo14944y.mo14936q(-782561860);
                if (function4 == null) {
                    composableLambdaM16516e = null;
                } else {
                    composableLambdaM16516e = ComposableLambdaKt.m16516e(-105269599, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$styledLabel$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: c */
                        private static final long m12329c(State state) {
                            return ((Color) state.getValue()).getValue();
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12330b(Composer composer2, int i17) {
                            if ((i17 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-105269599, i17, -1, "androidx.compose.material3.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:201)");
                            }
                            ProvideContentColorTextStyleKt.m13848a(m12329c(SingleValueAnimationKt.m3128a(navigationRailItemColorsM12302a.m12301c(z2, z5), AnimationSpecKt.m3258n(IronSourceConstants.REWARDED_VIDEO_DAILY_CAPPED, 0, null, 6, null), null, null, composer2, 48, 12)), TypographyKt.m13460c(NavigationRailTokens.f23647a.m14399l(), composer2, 6), function4, composer2, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12330b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54);
                }
                composerMo14944y.mo14933n();
                MutableInteractionSource mutableInteractionSource14 = mutableInteractionSource2;
                Modifier modifierM5456b7 = SizeKt.m5456b(SelectableKt.m6835a(modifier3, z2, mutableInteractionSource3, null, z5, Role.m21687h(Role.INSTANCE.m21700g()), function0), 0.0f, f19116d, 1, null);
                float f10 = f19115c;
                Modifier modifierM5448A7 = SizeKt.m5448A(modifierM5456b7, f10, 0.0f, 2, null);
                MeasurePolicy measurePolicyM5080h7 = BoxKt.m5080h(Alignment.INSTANCE.m16913e(), true);
                iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d7 = composerMo14944y.mo14923d();
                Modifier modifierM16934e7 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5448A7);
                ComposeUiNode.Companion companion7 = ComposeUiNode.INSTANCE;
                function0M19969a = companion7.m19969a();
                Modifier modifier11 = modifier3;
                if (!(composerMo14944y.getApplier() instanceof Applier)) {
                    ComposablesKt.m14893c();
                }
                composerMo14944y.mo14928i();
                if (composerMo14944y.getInserting()) {
                    composerMo14944y.mo14915R(function0M19969a);
                } else {
                    composerMo14944y.mo14924e();
                }
                composerM15873a = Updater.m15873a(composerMo14944y);
                Updater.m15877e(composerM15873a, measurePolicyM5080h7, companion7.m19971c());
                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d7, companion7.m19973e());
                function2M19970b = companion7.m19970b();
                if (composerM15873a.getInserting()) {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                } else {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                }
                Updater.m15877e(composerM15873a, modifierM16934e7, companion7.m19972d());
                BoxScopeInstance boxScopeInstance7 = BoxScopeInstance.f7298a;
                if (z2) {
                    f3 = 1.0f;
                } else {
                    f3 = 0.0f;
                }
                stateM3212d = AnimateAsStateKt.m3212d(f3, AnimationSpecKt.m3258n(IronSourceConstants.REWARDED_VIDEO_DAILY_CAPPED, 0, null, 6, null), 0.0f, null, null, composerMo14944y, 48, 28);
                Density density7 = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                int iMo4391b7 = density7.mo4391b1(f10);
                navigationRailTokens = NavigationRailTokens.f23647a;
                jM17475a = OffsetKt.m17475a((iMo4391b7 - density7.mo4391b1(navigationRailTokens.m14392e())) / 2, 0.0f);
                Unit unit7 = Unit.f175455a;
                zMo14935p = composerMo14944y.mo14935p(mutableInteractionSource3) | composerMo14944y.mo14941v(jM17475a);
                objMo14909L = composerMo14944y.mo14909L();
                if (zMo14935p) {
                    objMo14909L = new MappedInteractionSource(mutableInteractionSource3, jM17475a, null);
                    composerMo14944y.mo14902E(objMo14909L);
                } else {
                    objMo14909L = new MappedInteractionSource(mutableInteractionSource3, jM17475a, null);
                    composerMo14944y.mo14902E(objMo14909L);
                }
                final MappedInteractionSource mappedInteractionSource7 = (MappedInteractionSource) objMo14909L;
                if (function4 != null) {
                    composerMo14944y.mo14936q(585295320);
                    shapeM12687e = ShapesKt.m12687e(navigationRailTokens.m14391d(), composerMo14944y, 6);
                    composerMo14944y.mo14933n();
                } else {
                    composerMo14944y.mo14936q(585379857);
                    shapeM12687e = ShapesKt.m12687e(navigationRailTokens.m14401n(), composerMo14944y, 6);
                    composerMo14944y.mo14933n();
                }
                ComposableLambda composableLambdaM16516e111 = ComposableLambdaKt.m16516e(211026382, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$1$indicatorRipple$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12324b(Composer composer2, int i17) {
                        if ((i17 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(211026382, i17, -1, "androidx.compose.material3.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:261)");
                        }
                        BoxKt.m5073a(IndicationKt.m4097b(ClipKt.m17131a(LayoutIdKt.m19667b(Modifier.INSTANCE, "indicatorRipple"), shapeM12687e), mappedInteractionSource7, RippleKt.m12530d(false, 0.0f, 0L, composer2, 0, 7)), composer2, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m12324b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54);
                ComposableLambda composableLambdaM16516e112 = ComposableLambdaKt.m16516e(-1862011490, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$1$indicator$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12322b(Composer composer2, int i17) {
                        if ((i17 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1862011490, i17, -1, "androidx.compose.material3.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:269)");
                        }
                        Modifier modifierM19667b = LayoutIdKt.m19667b(Modifier.INSTANCE, "indicator");
                        boolean zMo14935p3 = composer2.mo14935p(stateM3212d);
                        final State state = stateM3212d;
                        Object objMo14909L4 = composer2.mo14909L();
                        if (zMo14935p3 || objMo14909L4 == Composer.INSTANCE.m14946a()) {
                            objMo14909L4 = new Function1<GraphicsLayerScope, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$1$indicator$1$1$1
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12323b(GraphicsLayerScope graphicsLayerScope) {
                                    graphicsLayerScope.mo17924c(((Number) state.getValue()).floatValue());
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m12323b((GraphicsLayerScope) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composer2.mo14902E(objMo14909L4);
                        }
                        BoxKt.m5073a(BackgroundKt.m3851a(GraphicsLayerModifierKt.m17909a(modifierM19667b, (Function1) objMo14909L4), navigationRailItemColorsM12302a.getSelectedIndicatorColor(), shapeM12687e), composer2, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m12322b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54);
                zMo14935p2 = composerMo14944y.mo14935p(stateM3212d);
                objMo14909L2 = composerMo14944y.mo14909L();
                if (zMo14935p2) {
                    objMo14909L2 = new Function0<Float>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$1$2$1
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Float invoke() {
                            return (Float) stateM3212d.getValue();
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                } else {
                    objMo14909L2 = new Function0<Float>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$1$2$1
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Float invoke() {
                            return (Float) stateM3212d.getValue();
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                m12306c(composableLambdaM16516e111, composableLambdaM16516e112, composableLambdaM16516e110, composableLambdaM16516e, z6, (Function0) objMo14909L2, composerMo14944y, (57344 & (i16 >> 6)) | 438);
                composerMo14944y.mo14926g();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                mutableInteractionSource4 = mutableInteractionSource14;
                modifier4 = modifier11;
                function5 = function4;
                z7 = z5;
                z8 = z6;
                navigationRailItemColors2 = navigationRailItemColorsM12302a;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i6 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier;
                    }
                    if (i8 != 0) {
                        z5 = true;
                    }
                    if (i10 != 0) {
                        function4 = null;
                    }
                    if (i12 != 0) {
                        z6 = true;
                    }
                    if ((128 & i4) != 0) {
                        navigationRailItemColorsM12302a = NavigationRailItemDefaults.f19112a.m12302a(composerMo14944y, 6);
                        i5 &= -29360129;
                    } else {
                        navigationRailItemColorsM12302a = navigationRailItemColors;
                    }
                    if (i14 != 0) {
                        i16 = i5;
                        mutableInteractionSource2 = null;
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                        i16 = i5;
                    }
                } else {
                    if (i6 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier;
                    }
                    if (i8 != 0) {
                        z5 = true;
                    }
                    if (i10 != 0) {
                        function4 = null;
                    }
                    if (i12 != 0) {
                        z6 = true;
                    }
                    if ((128 & i4) != 0) {
                        navigationRailItemColorsM12302a = NavigationRailItemDefaults.f19112a.m12302a(composerMo14944y, 6);
                        i5 &= -29360129;
                    } else {
                        navigationRailItemColorsM12302a = navigationRailItemColors;
                    }
                    if (i14 != 0) {
                        i16 = i5;
                        mutableInteractionSource2 = null;
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                        i16 = i5;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1533971045, i16, -1, "androidx.compose.material3.NavigationRailItem (NavigationRail.kt:181)");
                }
                composerMo14944y.mo14936q(-782588008);
                if (mutableInteractionSource2 == null) {
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (objMo14909L3 == Composer.INSTANCE.m14946a()) {
                        objMo14909L3 = InteractionSourceKt.m4968a();
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    mutableInteractionSource3 = (MutableInteractionSource) objMo14909L3;
                } else {
                    mutableInteractionSource3 = mutableInteractionSource2;
                }
                composerMo14944y.mo14933n();
                final NavigationRailItemColors navigationRailItemColors13 = navigationRailItemColorsM12302a;
                final boolean z113 = z5;
                final Function2 function13 = function4;
                final boolean z114 = z6;
                ComposableLambda composableLambdaM16516e113 = ComposableLambdaKt.m16516e(-1023357515, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$styledIcon$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: c */
                    private static final long m12326c(State state) {
                        return ((Color) state.getValue()).getValue();
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12327b(Composer composer2, int i17) {
                        if ((i17 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1023357515, i17, -1, "androidx.compose.material3.NavigationRailItem.<anonymous> (NavigationRail.kt:186)");
                        }
                        State stateM3128a = SingleValueAnimationKt.m3128a(navigationRailItemColors13.m12300b(z2, z113), AnimationSpecKt.m3258n(IronSourceConstants.REWARDED_VIDEO_DAILY_CAPPED, 0, null, 6, null), null, null, composer2, 48, 12);
                        Modifier modifierM21745a = (function13 == null || !(z114 || z2)) ? Modifier.INSTANCE : SemanticsModifierKt.m21745a(Modifier.INSTANCE, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$styledIcon$1.1
                            /* JADX INFO: renamed from: b */
                            public final void m12328b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m12328b((SemanticsPropertyReceiver) obj);
                                return Unit.f175455a;
                            }
                        });
                        Function2 function14 = function2;
                        MeasurePolicy measurePolicyM5080h8 = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                        int iM14891a2 = ComposablesKt.m14891a(composer2, 0);
                        CompositionLocalMap compositionLocalMapMo14923d8 = composer2.mo14923d();
                        Modifier modifierM16934e8 = ComposedModifierKt.m16934e(composer2, modifierM21745a);
                        ComposeUiNode.Companion companion8 = ComposeUiNode.INSTANCE;
                        Function0 function0M19969a2 = companion8.m19969a();
                        if (!(composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.m14893c();
                        }
                        composer2.mo14928i();
                        if (composer2.getInserting()) {
                            composer2.mo14915R(function0M19969a2);
                        } else {
                            composer2.mo14924e();
                        }
                        Composer composerM15873a2 = Updater.m15873a(composer2);
                        Updater.m15877e(composerM15873a2, measurePolicyM5080h8, companion8.m19971c());
                        Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d8, companion8.m19973e());
                        Function2 function2M19970b2 = companion8.m19970b();
                        if (composerM15873a2.getInserting() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                            composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                            composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                        }
                        Updater.m15877e(composerM15873a2, modifierM16934e8, companion8.m19972d());
                        BoxScopeInstance boxScopeInstance8 = BoxScopeInstance.f7298a;
                        CompositionLocalKt.m15169b(ContentColorKt.m11360a().m15383d(Color.m17822h(m12326c(stateM3128a))), function14, composer2, ProvidedValue.f24868i);
                        composer2.mo14926g();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m12327b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54);
                composerMo14944y.mo14936q(-782561860);
                if (function4 == null) {
                    composableLambdaM16516e = null;
                } else {
                    composableLambdaM16516e = ComposableLambdaKt.m16516e(-105269599, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$styledLabel$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: c */
                        private static final long m12329c(State state) {
                            return ((Color) state.getValue()).getValue();
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12330b(Composer composer2, int i17) {
                            if ((i17 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-105269599, i17, -1, "androidx.compose.material3.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:201)");
                            }
                            ProvideContentColorTextStyleKt.m13848a(m12329c(SingleValueAnimationKt.m3128a(navigationRailItemColorsM12302a.m12301c(z2, z5), AnimationSpecKt.m3258n(IronSourceConstants.REWARDED_VIDEO_DAILY_CAPPED, 0, null, 6, null), null, null, composer2, 48, 12)), TypographyKt.m13460c(NavigationRailTokens.f23647a.m14399l(), composer2, 6), function4, composer2, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12330b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54);
                }
                composerMo14944y.mo14933n();
                MutableInteractionSource mutableInteractionSource15 = mutableInteractionSource2;
                Modifier modifierM5456b8 = SizeKt.m5456b(SelectableKt.m6835a(modifier3, z2, mutableInteractionSource3, null, z5, Role.m21687h(Role.INSTANCE.m21700g()), function0), 0.0f, f19116d, 1, null);
                float f11 = f19115c;
                Modifier modifierM5448A8 = SizeKt.m5448A(modifierM5456b8, f11, 0.0f, 2, null);
                MeasurePolicy measurePolicyM5080h8 = BoxKt.m5080h(Alignment.INSTANCE.m16913e(), true);
                iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d8 = composerMo14944y.mo14923d();
                Modifier modifierM16934e8 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5448A8);
                ComposeUiNode.Companion companion8 = ComposeUiNode.INSTANCE;
                function0M19969a = companion8.m19969a();
                Modifier modifier12 = modifier3;
                if (!(composerMo14944y.getApplier() instanceof Applier)) {
                    ComposablesKt.m14893c();
                }
                composerMo14944y.mo14928i();
                if (composerMo14944y.getInserting()) {
                    composerMo14944y.mo14915R(function0M19969a);
                } else {
                    composerMo14944y.mo14924e();
                }
                composerM15873a = Updater.m15873a(composerMo14944y);
                Updater.m15877e(composerM15873a, measurePolicyM5080h8, companion8.m19971c());
                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d8, companion8.m19973e());
                function2M19970b = companion8.m19970b();
                if (composerM15873a.getInserting()) {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                } else {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                }
                Updater.m15877e(composerM15873a, modifierM16934e8, companion8.m19972d());
                BoxScopeInstance boxScopeInstance8 = BoxScopeInstance.f7298a;
                if (z2) {
                    f3 = 1.0f;
                } else {
                    f3 = 0.0f;
                }
                stateM3212d = AnimateAsStateKt.m3212d(f3, AnimationSpecKt.m3258n(IronSourceConstants.REWARDED_VIDEO_DAILY_CAPPED, 0, null, 6, null), 0.0f, null, null, composerMo14944y, 48, 28);
                Density density8 = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                int iMo4391b8 = density8.mo4391b1(f11);
                navigationRailTokens = NavigationRailTokens.f23647a;
                jM17475a = OffsetKt.m17475a((iMo4391b8 - density8.mo4391b1(navigationRailTokens.m14392e())) / 2, 0.0f);
                Unit unit8 = Unit.f175455a;
                zMo14935p = composerMo14944y.mo14935p(mutableInteractionSource3) | composerMo14944y.mo14941v(jM17475a);
                objMo14909L = composerMo14944y.mo14909L();
                if (zMo14935p) {
                    objMo14909L = new MappedInteractionSource(mutableInteractionSource3, jM17475a, null);
                    composerMo14944y.mo14902E(objMo14909L);
                } else {
                    objMo14909L = new MappedInteractionSource(mutableInteractionSource3, jM17475a, null);
                    composerMo14944y.mo14902E(objMo14909L);
                }
                final MappedInteractionSource mappedInteractionSource8 = (MappedInteractionSource) objMo14909L;
                if (function4 != null) {
                    composerMo14944y.mo14936q(585295320);
                    shapeM12687e = ShapesKt.m12687e(navigationRailTokens.m14391d(), composerMo14944y, 6);
                    composerMo14944y.mo14933n();
                } else {
                    composerMo14944y.mo14936q(585379857);
                    shapeM12687e = ShapesKt.m12687e(navigationRailTokens.m14401n(), composerMo14944y, 6);
                    composerMo14944y.mo14933n();
                }
                ComposableLambda composableLambdaM16516e114 = ComposableLambdaKt.m16516e(211026382, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$1$indicatorRipple$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12324b(Composer composer2, int i17) {
                        if ((i17 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(211026382, i17, -1, "androidx.compose.material3.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:261)");
                        }
                        BoxKt.m5073a(IndicationKt.m4097b(ClipKt.m17131a(LayoutIdKt.m19667b(Modifier.INSTANCE, "indicatorRipple"), shapeM12687e), mappedInteractionSource8, RippleKt.m12530d(false, 0.0f, 0L, composer2, 0, 7)), composer2, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m12324b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54);
                ComposableLambda composableLambdaM16516e115 = ComposableLambdaKt.m16516e(-1862011490, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$1$indicator$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12322b(Composer composer2, int i17) {
                        if ((i17 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1862011490, i17, -1, "androidx.compose.material3.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:269)");
                        }
                        Modifier modifierM19667b = LayoutIdKt.m19667b(Modifier.INSTANCE, "indicator");
                        boolean zMo14935p3 = composer2.mo14935p(stateM3212d);
                        final State state = stateM3212d;
                        Object objMo14909L4 = composer2.mo14909L();
                        if (zMo14935p3 || objMo14909L4 == Composer.INSTANCE.m14946a()) {
                            objMo14909L4 = new Function1<GraphicsLayerScope, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$1$indicator$1$1$1
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12323b(GraphicsLayerScope graphicsLayerScope) {
                                    graphicsLayerScope.mo17924c(((Number) state.getValue()).floatValue());
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m12323b((GraphicsLayerScope) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composer2.mo14902E(objMo14909L4);
                        }
                        BoxKt.m5073a(BackgroundKt.m3851a(GraphicsLayerModifierKt.m17909a(modifierM19667b, (Function1) objMo14909L4), navigationRailItemColorsM12302a.getSelectedIndicatorColor(), shapeM12687e), composer2, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m12322b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54);
                zMo14935p2 = composerMo14944y.mo14935p(stateM3212d);
                objMo14909L2 = composerMo14944y.mo14909L();
                if (zMo14935p2) {
                    objMo14909L2 = new Function0<Float>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$1$2$1
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Float invoke() {
                            return (Float) stateM3212d.getValue();
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                } else {
                    objMo14909L2 = new Function0<Float>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$1$2$1
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Float invoke() {
                            return (Float) stateM3212d.getValue();
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                m12306c(composableLambdaM16516e114, composableLambdaM16516e115, composableLambdaM16516e113, composableLambdaM16516e, z6, (Function0) objMo14909L2, composerMo14944y, (57344 & (i16 >> 6)) | 438);
                composerMo14944y.mo14926g();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                mutableInteractionSource4 = mutableInteractionSource15;
                modifier4 = modifier12;
                function5 = function4;
                z7 = z5;
                z8 = z6;
                navigationRailItemColors2 = navigationRailItemColorsM12302a;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final NavigationRailItemColors navigationRailItemColors14 = navigationRailItemColors2;
                final MutableInteractionSource mutableInteractionSource16 = mutableInteractionSource4;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12325b(Composer composer2, int i17) {
                        NavigationRailKt.m12305b(z2, function0, function2, modifier4, z7, function5, z8, navigationRailItemColors14, mutableInteractionSource16, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m12325b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 384;
        i6 = i4 & 8;
        if (i6 != 0) {
            if ((i3 & 3072) == 0) {
                modifier2 = modifier;
                if (composerMo14944y.mo14935p(modifier2)) {
                    i7 = C13781a.f101803n;
                } else {
                    i7 = 1024;
                }
                i5 |= i7;
            }
            i8 = 16 & i4;
            if (i8 != 0) {
                if ((i3 & 24576) == 0) {
                    z5 = z3;
                    if (composerMo14944y.mo14938s(z5)) {
                        i9 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i9 = Segment.SIZE;
                    }
                    i5 |= i9;
                }
                i10 = 32 & i4;
                if (i10 != 0) {
                    i5 |= 196608;
                    function4 = function3;
                } else {
                    function4 = function3;
                    if ((i3 & 196608) == 0) {
                        if (composerMo14944y.mo14911N(function4)) {
                            i11 = 131072;
                        } else {
                            i11 = 65536;
                        }
                        i5 |= i11;
                    }
                }
                i12 = i4 & 64;
                if (i12 != 0) {
                    i5 |= 1572864;
                    z6 = z4;
                } else {
                    z6 = z4;
                    if ((i3 & 1572864) == 0) {
                        if (composerMo14944y.mo14938s(z6)) {
                            i13 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                        } else {
                            i13 = 524288;
                        }
                        i5 |= i13;
                    }
                }
                if ((i3 & 12582912) != 0) {
                    i5 |= ((i4 & 128) == 0 || !composerMo14944y.mo14935p(navigationRailItemColors)) ? 4194304 : 8388608;
                }
                i14 = 256 & i4;
                if (i14 != 0) {
                    i5 |= 100663296;
                } else if ((i3 & 100663296) == 0) {
                    if (composerMo14944y.mo14935p(mutableInteractionSource)) {
                        i15 = 67108864;
                    } else {
                        i15 = 33554432;
                    }
                    i5 |= i15;
                }
                if ((i5 & 38347923) == 38347922) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i6 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier;
                        }
                        if (i8 != 0) {
                            z5 = true;
                        }
                        if (i10 != 0) {
                            function4 = null;
                        }
                        if (i12 != 0) {
                            z6 = true;
                        }
                        if ((128 & i4) != 0) {
                            navigationRailItemColorsM12302a = NavigationRailItemDefaults.f19112a.m12302a(composerMo14944y, 6);
                            i5 &= -29360129;
                        } else {
                            navigationRailItemColorsM12302a = navigationRailItemColors;
                        }
                        if (i14 != 0) {
                            i16 = i5;
                            mutableInteractionSource2 = null;
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                            i16 = i5;
                        }
                    } else {
                        if (i6 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier;
                        }
                        if (i8 != 0) {
                            z5 = true;
                        }
                        if (i10 != 0) {
                            function4 = null;
                        }
                        if (i12 != 0) {
                            z6 = true;
                        }
                        if ((128 & i4) != 0) {
                            navigationRailItemColorsM12302a = NavigationRailItemDefaults.f19112a.m12302a(composerMo14944y, 6);
                            i5 &= -29360129;
                        } else {
                            navigationRailItemColorsM12302a = navigationRailItemColors;
                        }
                        if (i14 != 0) {
                            i16 = i5;
                            mutableInteractionSource2 = null;
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                            i16 = i5;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1533971045, i16, -1, "androidx.compose.material3.NavigationRailItem (NavigationRail.kt:181)");
                    }
                    composerMo14944y.mo14936q(-782588008);
                    if (mutableInteractionSource2 == null) {
                        objMo14909L3 = composerMo14944y.mo14909L();
                        if (objMo14909L3 == Composer.INSTANCE.m14946a()) {
                            objMo14909L3 = InteractionSourceKt.m4968a();
                            composerMo14944y.mo14902E(objMo14909L3);
                        }
                        mutableInteractionSource3 = (MutableInteractionSource) objMo14909L3;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                    composerMo14944y.mo14933n();
                    final NavigationRailItemColors navigationRailItemColors15 = navigationRailItemColorsM12302a;
                    final boolean z115 = z5;
                    final Function2 function14 = function4;
                    final boolean z116 = z6;
                    ComposableLambda composableLambdaM16516e116 = ComposableLambdaKt.m16516e(-1023357515, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$styledIcon$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: c */
                        private static final long m12326c(State state) {
                            return ((Color) state.getValue()).getValue();
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12327b(Composer composer2, int i17) {
                            if ((i17 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1023357515, i17, -1, "androidx.compose.material3.NavigationRailItem.<anonymous> (NavigationRail.kt:186)");
                            }
                            State stateM3128a = SingleValueAnimationKt.m3128a(navigationRailItemColors15.m12300b(z2, z115), AnimationSpecKt.m3258n(IronSourceConstants.REWARDED_VIDEO_DAILY_CAPPED, 0, null, 6, null), null, null, composer2, 48, 12);
                            Modifier modifierM21745a = (function14 == null || !(z116 || z2)) ? Modifier.INSTANCE : SemanticsModifierKt.m21745a(Modifier.INSTANCE, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$styledIcon$1.1
                                /* JADX INFO: renamed from: b */
                                public final void m12328b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m12328b((SemanticsPropertyReceiver) obj);
                                    return Unit.f175455a;
                                }
                            });
                            Function2 function15 = function2;
                            MeasurePolicy measurePolicyM5080h9 = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                            int iM14891a2 = ComposablesKt.m14891a(composer2, 0);
                            CompositionLocalMap compositionLocalMapMo14923d9 = composer2.mo14923d();
                            Modifier modifierM16934e9 = ComposedModifierKt.m16934e(composer2, modifierM21745a);
                            ComposeUiNode.Companion companion9 = ComposeUiNode.INSTANCE;
                            Function0 function0M19969a2 = companion9.m19969a();
                            if (!(composer2.getApplier() instanceof Applier)) {
                                ComposablesKt.m14893c();
                            }
                            composer2.mo14928i();
                            if (composer2.getInserting()) {
                                composer2.mo14915R(function0M19969a2);
                            } else {
                                composer2.mo14924e();
                            }
                            Composer composerM15873a2 = Updater.m15873a(composer2);
                            Updater.m15877e(composerM15873a2, measurePolicyM5080h9, companion9.m19971c());
                            Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d9, companion9.m19973e());
                            Function2 function2M19970b2 = companion9.m19970b();
                            if (composerM15873a2.getInserting() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                                composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                                composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                            }
                            Updater.m15877e(composerM15873a2, modifierM16934e9, companion9.m19972d());
                            BoxScopeInstance boxScopeInstance9 = BoxScopeInstance.f7298a;
                            CompositionLocalKt.m15169b(ContentColorKt.m11360a().m15383d(Color.m17822h(m12326c(stateM3128a))), function15, composer2, ProvidedValue.f24868i);
                            composer2.mo14926g();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12327b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54);
                    composerMo14944y.mo14936q(-782561860);
                    if (function4 == null) {
                        composableLambdaM16516e = null;
                    } else {
                        composableLambdaM16516e = ComposableLambdaKt.m16516e(-105269599, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$styledLabel$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: c */
                            private static final long m12329c(State state) {
                                return ((Color) state.getValue()).getValue();
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12330b(Composer composer2, int i17) {
                                if ((i17 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-105269599, i17, -1, "androidx.compose.material3.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:201)");
                                }
                                ProvideContentColorTextStyleKt.m13848a(m12329c(SingleValueAnimationKt.m3128a(navigationRailItemColorsM12302a.m12301c(z2, z5), AnimationSpecKt.m3258n(IronSourceConstants.REWARDED_VIDEO_DAILY_CAPPED, 0, null, 6, null), null, null, composer2, 48, 12)), TypographyKt.m13460c(NavigationRailTokens.f23647a.m14399l(), composer2, 6), function4, composer2, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m12330b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54);
                    }
                    composerMo14944y.mo14933n();
                    MutableInteractionSource mutableInteractionSource17 = mutableInteractionSource2;
                    Modifier modifierM5456b9 = SizeKt.m5456b(SelectableKt.m6835a(modifier3, z2, mutableInteractionSource3, null, z5, Role.m21687h(Role.INSTANCE.m21700g()), function0), 0.0f, f19116d, 1, null);
                    float f12 = f19115c;
                    Modifier modifierM5448A9 = SizeKt.m5448A(modifierM5456b9, f12, 0.0f, 2, null);
                    MeasurePolicy measurePolicyM5080h9 = BoxKt.m5080h(Alignment.INSTANCE.m16913e(), true);
                    iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                    CompositionLocalMap compositionLocalMapMo14923d9 = composerMo14944y.mo14923d();
                    Modifier modifierM16934e9 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5448A9);
                    ComposeUiNode.Companion companion9 = ComposeUiNode.INSTANCE;
                    function0M19969a = companion9.m19969a();
                    Modifier modifier13 = modifier3;
                    if (!(composerMo14944y.getApplier() instanceof Applier)) {
                        ComposablesKt.m14893c();
                    }
                    composerMo14944y.mo14928i();
                    if (composerMo14944y.getInserting()) {
                        composerMo14944y.mo14915R(function0M19969a);
                    } else {
                        composerMo14944y.mo14924e();
                    }
                    composerM15873a = Updater.m15873a(composerMo14944y);
                    Updater.m15877e(composerM15873a, measurePolicyM5080h9, companion9.m19971c());
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d9, companion9.m19973e());
                    function2M19970b = companion9.m19970b();
                    if (composerM15873a.getInserting()) {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    } else {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    }
                    Updater.m15877e(composerM15873a, modifierM16934e9, companion9.m19972d());
                    BoxScopeInstance boxScopeInstance9 = BoxScopeInstance.f7298a;
                    if (z2) {
                        f3 = 1.0f;
                    } else {
                        f3 = 0.0f;
                    }
                    stateM3212d = AnimateAsStateKt.m3212d(f3, AnimationSpecKt.m3258n(IronSourceConstants.REWARDED_VIDEO_DAILY_CAPPED, 0, null, 6, null), 0.0f, null, null, composerMo14944y, 48, 28);
                    Density density9 = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                    int iMo4391b9 = density9.mo4391b1(f12);
                    navigationRailTokens = NavigationRailTokens.f23647a;
                    jM17475a = OffsetKt.m17475a((iMo4391b9 - density9.mo4391b1(navigationRailTokens.m14392e())) / 2, 0.0f);
                    Unit unit9 = Unit.f175455a;
                    zMo14935p = composerMo14944y.mo14935p(mutableInteractionSource3) | composerMo14944y.mo14941v(jM17475a);
                    objMo14909L = composerMo14944y.mo14909L();
                    if (zMo14935p) {
                        objMo14909L = new MappedInteractionSource(mutableInteractionSource3, jM17475a, null);
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = new MappedInteractionSource(mutableInteractionSource3, jM17475a, null);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    final MappedInteractionSource mappedInteractionSource9 = (MappedInteractionSource) objMo14909L;
                    if (function4 != null) {
                        composerMo14944y.mo14936q(585295320);
                        shapeM12687e = ShapesKt.m12687e(navigationRailTokens.m14391d(), composerMo14944y, 6);
                        composerMo14944y.mo14933n();
                    } else {
                        composerMo14944y.mo14936q(585379857);
                        shapeM12687e = ShapesKt.m12687e(navigationRailTokens.m14401n(), composerMo14944y, 6);
                        composerMo14944y.mo14933n();
                    }
                    ComposableLambda composableLambdaM16516e117 = ComposableLambdaKt.m16516e(211026382, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$1$indicatorRipple$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12324b(Composer composer2, int i17) {
                            if ((i17 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(211026382, i17, -1, "androidx.compose.material3.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:261)");
                            }
                            BoxKt.m5073a(IndicationKt.m4097b(ClipKt.m17131a(LayoutIdKt.m19667b(Modifier.INSTANCE, "indicatorRipple"), shapeM12687e), mappedInteractionSource9, RippleKt.m12530d(false, 0.0f, 0L, composer2, 0, 7)), composer2, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12324b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54);
                    ComposableLambda composableLambdaM16516e118 = ComposableLambdaKt.m16516e(-1862011490, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$1$indicator$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12322b(Composer composer2, int i17) {
                            if ((i17 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1862011490, i17, -1, "androidx.compose.material3.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:269)");
                            }
                            Modifier modifierM19667b = LayoutIdKt.m19667b(Modifier.INSTANCE, "indicator");
                            boolean zMo14935p3 = composer2.mo14935p(stateM3212d);
                            final State state = stateM3212d;
                            Object objMo14909L4 = composer2.mo14909L();
                            if (zMo14935p3 || objMo14909L4 == Composer.INSTANCE.m14946a()) {
                                objMo14909L4 = new Function1<GraphicsLayerScope, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$1$indicator$1$1$1
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m12323b(GraphicsLayerScope graphicsLayerScope) {
                                        graphicsLayerScope.mo17924c(((Number) state.getValue()).floatValue());
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m12323b((GraphicsLayerScope) obj);
                                        return Unit.f175455a;
                                    }
                                };
                                composer2.mo14902E(objMo14909L4);
                            }
                            BoxKt.m5073a(BackgroundKt.m3851a(GraphicsLayerModifierKt.m17909a(modifierM19667b, (Function1) objMo14909L4), navigationRailItemColorsM12302a.getSelectedIndicatorColor(), shapeM12687e), composer2, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12322b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54);
                    zMo14935p2 = composerMo14944y.mo14935p(stateM3212d);
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (zMo14935p2) {
                        objMo14909L2 = new Function0<Float>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$1$2$1
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Float invoke() {
                                return (Float) stateM3212d.getValue();
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    } else {
                        objMo14909L2 = new Function0<Float>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$1$2$1
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Float invoke() {
                                return (Float) stateM3212d.getValue();
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    m12306c(composableLambdaM16516e117, composableLambdaM16516e118, composableLambdaM16516e116, composableLambdaM16516e, z6, (Function0) objMo14909L2, composerMo14944y, (57344 & (i16 >> 6)) | 438);
                    composerMo14944y.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    mutableInteractionSource4 = mutableInteractionSource17;
                    modifier4 = modifier13;
                    function5 = function4;
                    z7 = z5;
                    z8 = z6;
                    navigationRailItemColors2 = navigationRailItemColorsM12302a;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i6 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier;
                        }
                        if (i8 != 0) {
                            z5 = true;
                        }
                        if (i10 != 0) {
                            function4 = null;
                        }
                        if (i12 != 0) {
                            z6 = true;
                        }
                        if ((128 & i4) != 0) {
                            navigationRailItemColorsM12302a = NavigationRailItemDefaults.f19112a.m12302a(composerMo14944y, 6);
                            i5 &= -29360129;
                        } else {
                            navigationRailItemColorsM12302a = navigationRailItemColors;
                        }
                        if (i14 != 0) {
                            i16 = i5;
                            mutableInteractionSource2 = null;
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                            i16 = i5;
                        }
                    } else {
                        if (i6 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier;
                        }
                        if (i8 != 0) {
                            z5 = true;
                        }
                        if (i10 != 0) {
                            function4 = null;
                        }
                        if (i12 != 0) {
                            z6 = true;
                        }
                        if ((128 & i4) != 0) {
                            navigationRailItemColorsM12302a = NavigationRailItemDefaults.f19112a.m12302a(composerMo14944y, 6);
                            i5 &= -29360129;
                        } else {
                            navigationRailItemColorsM12302a = navigationRailItemColors;
                        }
                        if (i14 != 0) {
                            i16 = i5;
                            mutableInteractionSource2 = null;
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                            i16 = i5;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1533971045, i16, -1, "androidx.compose.material3.NavigationRailItem (NavigationRail.kt:181)");
                    }
                    composerMo14944y.mo14936q(-782588008);
                    if (mutableInteractionSource2 == null) {
                        objMo14909L3 = composerMo14944y.mo14909L();
                        if (objMo14909L3 == Composer.INSTANCE.m14946a()) {
                            objMo14909L3 = InteractionSourceKt.m4968a();
                            composerMo14944y.mo14902E(objMo14909L3);
                        }
                        mutableInteractionSource3 = (MutableInteractionSource) objMo14909L3;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                    composerMo14944y.mo14933n();
                    final NavigationRailItemColors navigationRailItemColors16 = navigationRailItemColorsM12302a;
                    final boolean z117 = z5;
                    final Function2 function15 = function4;
                    final boolean z118 = z6;
                    ComposableLambda composableLambdaM16516e119 = ComposableLambdaKt.m16516e(-1023357515, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$styledIcon$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: c */
                        private static final long m12326c(State state) {
                            return ((Color) state.getValue()).getValue();
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12327b(Composer composer2, int i17) {
                            if ((i17 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1023357515, i17, -1, "androidx.compose.material3.NavigationRailItem.<anonymous> (NavigationRail.kt:186)");
                            }
                            State stateM3128a = SingleValueAnimationKt.m3128a(navigationRailItemColors16.m12300b(z2, z117), AnimationSpecKt.m3258n(IronSourceConstants.REWARDED_VIDEO_DAILY_CAPPED, 0, null, 6, null), null, null, composer2, 48, 12);
                            Modifier modifierM21745a = (function15 == null || !(z118 || z2)) ? Modifier.INSTANCE : SemanticsModifierKt.m21745a(Modifier.INSTANCE, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$styledIcon$1.1
                                /* JADX INFO: renamed from: b */
                                public final void m12328b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m12328b((SemanticsPropertyReceiver) obj);
                                    return Unit.f175455a;
                                }
                            });
                            Function2 function16 = function2;
                            MeasurePolicy measurePolicyM5080h10 = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                            int iM14891a2 = ComposablesKt.m14891a(composer2, 0);
                            CompositionLocalMap compositionLocalMapMo14923d10 = composer2.mo14923d();
                            Modifier modifierM16934e10 = ComposedModifierKt.m16934e(composer2, modifierM21745a);
                            ComposeUiNode.Companion companion10 = ComposeUiNode.INSTANCE;
                            Function0 function0M19969a2 = companion10.m19969a();
                            if (!(composer2.getApplier() instanceof Applier)) {
                                ComposablesKt.m14893c();
                            }
                            composer2.mo14928i();
                            if (composer2.getInserting()) {
                                composer2.mo14915R(function0M19969a2);
                            } else {
                                composer2.mo14924e();
                            }
                            Composer composerM15873a2 = Updater.m15873a(composer2);
                            Updater.m15877e(composerM15873a2, measurePolicyM5080h10, companion10.m19971c());
                            Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d10, companion10.m19973e());
                            Function2 function2M19970b2 = companion10.m19970b();
                            if (composerM15873a2.getInserting() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                                composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                                composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                            }
                            Updater.m15877e(composerM15873a2, modifierM16934e10, companion10.m19972d());
                            BoxScopeInstance boxScopeInstance10 = BoxScopeInstance.f7298a;
                            CompositionLocalKt.m15169b(ContentColorKt.m11360a().m15383d(Color.m17822h(m12326c(stateM3128a))), function16, composer2, ProvidedValue.f24868i);
                            composer2.mo14926g();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12327b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54);
                    composerMo14944y.mo14936q(-782561860);
                    if (function4 == null) {
                        composableLambdaM16516e = null;
                    } else {
                        composableLambdaM16516e = ComposableLambdaKt.m16516e(-105269599, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$styledLabel$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: c */
                            private static final long m12329c(State state) {
                                return ((Color) state.getValue()).getValue();
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12330b(Composer composer2, int i17) {
                                if ((i17 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-105269599, i17, -1, "androidx.compose.material3.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:201)");
                                }
                                ProvideContentColorTextStyleKt.m13848a(m12329c(SingleValueAnimationKt.m3128a(navigationRailItemColorsM12302a.m12301c(z2, z5), AnimationSpecKt.m3258n(IronSourceConstants.REWARDED_VIDEO_DAILY_CAPPED, 0, null, 6, null), null, null, composer2, 48, 12)), TypographyKt.m13460c(NavigationRailTokens.f23647a.m14399l(), composer2, 6), function4, composer2, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m12330b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54);
                    }
                    composerMo14944y.mo14933n();
                    MutableInteractionSource mutableInteractionSource18 = mutableInteractionSource2;
                    Modifier modifierM5456b10 = SizeKt.m5456b(SelectableKt.m6835a(modifier3, z2, mutableInteractionSource3, null, z5, Role.m21687h(Role.INSTANCE.m21700g()), function0), 0.0f, f19116d, 1, null);
                    float f13 = f19115c;
                    Modifier modifierM5448A10 = SizeKt.m5448A(modifierM5456b10, f13, 0.0f, 2, null);
                    MeasurePolicy measurePolicyM5080h10 = BoxKt.m5080h(Alignment.INSTANCE.m16913e(), true);
                    iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                    CompositionLocalMap compositionLocalMapMo14923d10 = composerMo14944y.mo14923d();
                    Modifier modifierM16934e10 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5448A10);
                    ComposeUiNode.Companion companion10 = ComposeUiNode.INSTANCE;
                    function0M19969a = companion10.m19969a();
                    Modifier modifier14 = modifier3;
                    if (!(composerMo14944y.getApplier() instanceof Applier)) {
                        ComposablesKt.m14893c();
                    }
                    composerMo14944y.mo14928i();
                    if (composerMo14944y.getInserting()) {
                        composerMo14944y.mo14915R(function0M19969a);
                    } else {
                        composerMo14944y.mo14924e();
                    }
                    composerM15873a = Updater.m15873a(composerMo14944y);
                    Updater.m15877e(composerM15873a, measurePolicyM5080h10, companion10.m19971c());
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d10, companion10.m19973e());
                    function2M19970b = companion10.m19970b();
                    if (composerM15873a.getInserting()) {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    } else {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    }
                    Updater.m15877e(composerM15873a, modifierM16934e10, companion10.m19972d());
                    BoxScopeInstance boxScopeInstance10 = BoxScopeInstance.f7298a;
                    if (z2) {
                        f3 = 1.0f;
                    } else {
                        f3 = 0.0f;
                    }
                    stateM3212d = AnimateAsStateKt.m3212d(f3, AnimationSpecKt.m3258n(IronSourceConstants.REWARDED_VIDEO_DAILY_CAPPED, 0, null, 6, null), 0.0f, null, null, composerMo14944y, 48, 28);
                    Density density10 = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                    int iMo4391b10 = density10.mo4391b1(f13);
                    navigationRailTokens = NavigationRailTokens.f23647a;
                    jM17475a = OffsetKt.m17475a((iMo4391b10 - density10.mo4391b1(navigationRailTokens.m14392e())) / 2, 0.0f);
                    Unit unit10 = Unit.f175455a;
                    zMo14935p = composerMo14944y.mo14935p(mutableInteractionSource3) | composerMo14944y.mo14941v(jM17475a);
                    objMo14909L = composerMo14944y.mo14909L();
                    if (zMo14935p) {
                        objMo14909L = new MappedInteractionSource(mutableInteractionSource3, jM17475a, null);
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = new MappedInteractionSource(mutableInteractionSource3, jM17475a, null);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    final MappedInteractionSource mappedInteractionSource10 = (MappedInteractionSource) objMo14909L;
                    if (function4 != null) {
                        composerMo14944y.mo14936q(585295320);
                        shapeM12687e = ShapesKt.m12687e(navigationRailTokens.m14391d(), composerMo14944y, 6);
                        composerMo14944y.mo14933n();
                    } else {
                        composerMo14944y.mo14936q(585379857);
                        shapeM12687e = ShapesKt.m12687e(navigationRailTokens.m14401n(), composerMo14944y, 6);
                        composerMo14944y.mo14933n();
                    }
                    ComposableLambda composableLambdaM16516e1110 = ComposableLambdaKt.m16516e(211026382, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$1$indicatorRipple$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12324b(Composer composer2, int i17) {
                            if ((i17 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(211026382, i17, -1, "androidx.compose.material3.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:261)");
                            }
                            BoxKt.m5073a(IndicationKt.m4097b(ClipKt.m17131a(LayoutIdKt.m19667b(Modifier.INSTANCE, "indicatorRipple"), shapeM12687e), mappedInteractionSource10, RippleKt.m12530d(false, 0.0f, 0L, composer2, 0, 7)), composer2, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12324b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54);
                    ComposableLambda composableLambdaM16516e1111 = ComposableLambdaKt.m16516e(-1862011490, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$1$indicator$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12322b(Composer composer2, int i17) {
                            if ((i17 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1862011490, i17, -1, "androidx.compose.material3.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:269)");
                            }
                            Modifier modifierM19667b = LayoutIdKt.m19667b(Modifier.INSTANCE, "indicator");
                            boolean zMo14935p3 = composer2.mo14935p(stateM3212d);
                            final State state = stateM3212d;
                            Object objMo14909L4 = composer2.mo14909L();
                            if (zMo14935p3 || objMo14909L4 == Composer.INSTANCE.m14946a()) {
                                objMo14909L4 = new Function1<GraphicsLayerScope, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$1$indicator$1$1$1
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m12323b(GraphicsLayerScope graphicsLayerScope) {
                                        graphicsLayerScope.mo17924c(((Number) state.getValue()).floatValue());
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m12323b((GraphicsLayerScope) obj);
                                        return Unit.f175455a;
                                    }
                                };
                                composer2.mo14902E(objMo14909L4);
                            }
                            BoxKt.m5073a(BackgroundKt.m3851a(GraphicsLayerModifierKt.m17909a(modifierM19667b, (Function1) objMo14909L4), navigationRailItemColorsM12302a.getSelectedIndicatorColor(), shapeM12687e), composer2, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12322b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54);
                    zMo14935p2 = composerMo14944y.mo14935p(stateM3212d);
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (zMo14935p2) {
                        objMo14909L2 = new Function0<Float>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$1$2$1
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Float invoke() {
                                return (Float) stateM3212d.getValue();
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    } else {
                        objMo14909L2 = new Function0<Float>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$1$2$1
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Float invoke() {
                                return (Float) stateM3212d.getValue();
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    m12306c(composableLambdaM16516e1110, composableLambdaM16516e1111, composableLambdaM16516e119, composableLambdaM16516e, z6, (Function0) objMo14909L2, composerMo14944y, (57344 & (i16 >> 6)) | 438);
                    composerMo14944y.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    mutableInteractionSource4 = mutableInteractionSource18;
                    modifier4 = modifier14;
                    function5 = function4;
                    z7 = z5;
                    z8 = z6;
                    navigationRailItemColors2 = navigationRailItemColorsM12302a;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final NavigationRailItemColors navigationRailItemColors17 = navigationRailItemColors2;
                    final MutableInteractionSource mutableInteractionSource19 = mutableInteractionSource4;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12325b(Composer composer2, int i17) {
                            NavigationRailKt.m12305b(z2, function0, function2, modifier4, z7, function5, z8, navigationRailItemColors17, mutableInteractionSource19, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12325b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 24576;
            z5 = z3;
            i10 = 32 & i4;
            if (i10 != 0) {
                i5 |= 196608;
                function4 = function3;
            } else {
                function4 = function3;
                if ((i3 & 196608) == 0) {
                    if (composerMo14944y.mo14911N(function4)) {
                        i11 = 131072;
                    } else {
                        i11 = 65536;
                    }
                    i5 |= i11;
                }
            }
            i12 = i4 & 64;
            if (i12 != 0) {
                i5 |= 1572864;
                z6 = z4;
            } else {
                z6 = z4;
                if ((i3 & 1572864) == 0) {
                    if (composerMo14944y.mo14938s(z6)) {
                        i13 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i13 = 524288;
                    }
                    i5 |= i13;
                }
            }
            if ((i3 & 12582912) != 0) {
                i5 |= ((i4 & 128) == 0 || !composerMo14944y.mo14935p(navigationRailItemColors)) ? 4194304 : 8388608;
            }
            i14 = 256 & i4;
            if (i14 != 0) {
                i5 |= 100663296;
            } else if ((i3 & 100663296) == 0) {
                if (composerMo14944y.mo14935p(mutableInteractionSource)) {
                    i15 = 67108864;
                } else {
                    i15 = 33554432;
                }
                i5 |= i15;
            }
            if ((i5 & 38347923) == 38347922) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i6 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier;
                    }
                    if (i8 != 0) {
                        z5 = true;
                    }
                    if (i10 != 0) {
                        function4 = null;
                    }
                    if (i12 != 0) {
                        z6 = true;
                    }
                    if ((128 & i4) != 0) {
                        navigationRailItemColorsM12302a = NavigationRailItemDefaults.f19112a.m12302a(composerMo14944y, 6);
                        i5 &= -29360129;
                    } else {
                        navigationRailItemColorsM12302a = navigationRailItemColors;
                    }
                    if (i14 != 0) {
                        i16 = i5;
                        mutableInteractionSource2 = null;
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                        i16 = i5;
                    }
                } else {
                    if (i6 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier;
                    }
                    if (i8 != 0) {
                        z5 = true;
                    }
                    if (i10 != 0) {
                        function4 = null;
                    }
                    if (i12 != 0) {
                        z6 = true;
                    }
                    if ((128 & i4) != 0) {
                        navigationRailItemColorsM12302a = NavigationRailItemDefaults.f19112a.m12302a(composerMo14944y, 6);
                        i5 &= -29360129;
                    } else {
                        navigationRailItemColorsM12302a = navigationRailItemColors;
                    }
                    if (i14 != 0) {
                        i16 = i5;
                        mutableInteractionSource2 = null;
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                        i16 = i5;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1533971045, i16, -1, "androidx.compose.material3.NavigationRailItem (NavigationRail.kt:181)");
                }
                composerMo14944y.mo14936q(-782588008);
                if (mutableInteractionSource2 == null) {
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (objMo14909L3 == Composer.INSTANCE.m14946a()) {
                        objMo14909L3 = InteractionSourceKt.m4968a();
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    mutableInteractionSource3 = (MutableInteractionSource) objMo14909L3;
                } else {
                    mutableInteractionSource3 = mutableInteractionSource2;
                }
                composerMo14944y.mo14933n();
                final NavigationRailItemColors navigationRailItemColors18 = navigationRailItemColorsM12302a;
                final boolean z119 = z5;
                final Function2 function16 = function4;
                final boolean z1110 = z6;
                ComposableLambda composableLambdaM16516e1112 = ComposableLambdaKt.m16516e(-1023357515, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$styledIcon$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: c */
                    private static final long m12326c(State state) {
                        return ((Color) state.getValue()).getValue();
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12327b(Composer composer2, int i17) {
                        if ((i17 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1023357515, i17, -1, "androidx.compose.material3.NavigationRailItem.<anonymous> (NavigationRail.kt:186)");
                        }
                        State stateM3128a = SingleValueAnimationKt.m3128a(navigationRailItemColors18.m12300b(z2, z119), AnimationSpecKt.m3258n(IronSourceConstants.REWARDED_VIDEO_DAILY_CAPPED, 0, null, 6, null), null, null, composer2, 48, 12);
                        Modifier modifierM21745a = (function16 == null || !(z1110 || z2)) ? Modifier.INSTANCE : SemanticsModifierKt.m21745a(Modifier.INSTANCE, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$styledIcon$1.1
                            /* JADX INFO: renamed from: b */
                            public final void m12328b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m12328b((SemanticsPropertyReceiver) obj);
                                return Unit.f175455a;
                            }
                        });
                        Function2 function17 = function2;
                        MeasurePolicy measurePolicyM5080h11 = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                        int iM14891a2 = ComposablesKt.m14891a(composer2, 0);
                        CompositionLocalMap compositionLocalMapMo14923d11 = composer2.mo14923d();
                        Modifier modifierM16934e11 = ComposedModifierKt.m16934e(composer2, modifierM21745a);
                        ComposeUiNode.Companion companion11 = ComposeUiNode.INSTANCE;
                        Function0 function0M19969a2 = companion11.m19969a();
                        if (!(composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.m14893c();
                        }
                        composer2.mo14928i();
                        if (composer2.getInserting()) {
                            composer2.mo14915R(function0M19969a2);
                        } else {
                            composer2.mo14924e();
                        }
                        Composer composerM15873a2 = Updater.m15873a(composer2);
                        Updater.m15877e(composerM15873a2, measurePolicyM5080h11, companion11.m19971c());
                        Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d11, companion11.m19973e());
                        Function2 function2M19970b2 = companion11.m19970b();
                        if (composerM15873a2.getInserting() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                            composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                            composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                        }
                        Updater.m15877e(composerM15873a2, modifierM16934e11, companion11.m19972d());
                        BoxScopeInstance boxScopeInstance11 = BoxScopeInstance.f7298a;
                        CompositionLocalKt.m15169b(ContentColorKt.m11360a().m15383d(Color.m17822h(m12326c(stateM3128a))), function17, composer2, ProvidedValue.f24868i);
                        composer2.mo14926g();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m12327b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54);
                composerMo14944y.mo14936q(-782561860);
                if (function4 == null) {
                    composableLambdaM16516e = null;
                } else {
                    composableLambdaM16516e = ComposableLambdaKt.m16516e(-105269599, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$styledLabel$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: c */
                        private static final long m12329c(State state) {
                            return ((Color) state.getValue()).getValue();
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12330b(Composer composer2, int i17) {
                            if ((i17 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-105269599, i17, -1, "androidx.compose.material3.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:201)");
                            }
                            ProvideContentColorTextStyleKt.m13848a(m12329c(SingleValueAnimationKt.m3128a(navigationRailItemColorsM12302a.m12301c(z2, z5), AnimationSpecKt.m3258n(IronSourceConstants.REWARDED_VIDEO_DAILY_CAPPED, 0, null, 6, null), null, null, composer2, 48, 12)), TypographyKt.m13460c(NavigationRailTokens.f23647a.m14399l(), composer2, 6), function4, composer2, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12330b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54);
                }
                composerMo14944y.mo14933n();
                MutableInteractionSource mutableInteractionSource110 = mutableInteractionSource2;
                Modifier modifierM5456b11 = SizeKt.m5456b(SelectableKt.m6835a(modifier3, z2, mutableInteractionSource3, null, z5, Role.m21687h(Role.INSTANCE.m21700g()), function0), 0.0f, f19116d, 1, null);
                float f14 = f19115c;
                Modifier modifierM5448A11 = SizeKt.m5448A(modifierM5456b11, f14, 0.0f, 2, null);
                MeasurePolicy measurePolicyM5080h11 = BoxKt.m5080h(Alignment.INSTANCE.m16913e(), true);
                iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d11 = composerMo14944y.mo14923d();
                Modifier modifierM16934e11 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5448A11);
                ComposeUiNode.Companion companion11 = ComposeUiNode.INSTANCE;
                function0M19969a = companion11.m19969a();
                Modifier modifier15 = modifier3;
                if (!(composerMo14944y.getApplier() instanceof Applier)) {
                    ComposablesKt.m14893c();
                }
                composerMo14944y.mo14928i();
                if (composerMo14944y.getInserting()) {
                    composerMo14944y.mo14915R(function0M19969a);
                } else {
                    composerMo14944y.mo14924e();
                }
                composerM15873a = Updater.m15873a(composerMo14944y);
                Updater.m15877e(composerM15873a, measurePolicyM5080h11, companion11.m19971c());
                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d11, companion11.m19973e());
                function2M19970b = companion11.m19970b();
                if (composerM15873a.getInserting()) {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                } else {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                }
                Updater.m15877e(composerM15873a, modifierM16934e11, companion11.m19972d());
                BoxScopeInstance boxScopeInstance11 = BoxScopeInstance.f7298a;
                if (z2) {
                    f3 = 1.0f;
                } else {
                    f3 = 0.0f;
                }
                stateM3212d = AnimateAsStateKt.m3212d(f3, AnimationSpecKt.m3258n(IronSourceConstants.REWARDED_VIDEO_DAILY_CAPPED, 0, null, 6, null), 0.0f, null, null, composerMo14944y, 48, 28);
                Density density11 = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                int iMo4391b11 = density11.mo4391b1(f14);
                navigationRailTokens = NavigationRailTokens.f23647a;
                jM17475a = OffsetKt.m17475a((iMo4391b11 - density11.mo4391b1(navigationRailTokens.m14392e())) / 2, 0.0f);
                Unit unit11 = Unit.f175455a;
                zMo14935p = composerMo14944y.mo14935p(mutableInteractionSource3) | composerMo14944y.mo14941v(jM17475a);
                objMo14909L = composerMo14944y.mo14909L();
                if (zMo14935p) {
                    objMo14909L = new MappedInteractionSource(mutableInteractionSource3, jM17475a, null);
                    composerMo14944y.mo14902E(objMo14909L);
                } else {
                    objMo14909L = new MappedInteractionSource(mutableInteractionSource3, jM17475a, null);
                    composerMo14944y.mo14902E(objMo14909L);
                }
                final MappedInteractionSource mappedInteractionSource11 = (MappedInteractionSource) objMo14909L;
                if (function4 != null) {
                    composerMo14944y.mo14936q(585295320);
                    shapeM12687e = ShapesKt.m12687e(navigationRailTokens.m14391d(), composerMo14944y, 6);
                    composerMo14944y.mo14933n();
                } else {
                    composerMo14944y.mo14936q(585379857);
                    shapeM12687e = ShapesKt.m12687e(navigationRailTokens.m14401n(), composerMo14944y, 6);
                    composerMo14944y.mo14933n();
                }
                ComposableLambda composableLambdaM16516e1113 = ComposableLambdaKt.m16516e(211026382, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$1$indicatorRipple$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12324b(Composer composer2, int i17) {
                        if ((i17 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(211026382, i17, -1, "androidx.compose.material3.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:261)");
                        }
                        BoxKt.m5073a(IndicationKt.m4097b(ClipKt.m17131a(LayoutIdKt.m19667b(Modifier.INSTANCE, "indicatorRipple"), shapeM12687e), mappedInteractionSource11, RippleKt.m12530d(false, 0.0f, 0L, composer2, 0, 7)), composer2, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m12324b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54);
                ComposableLambda composableLambdaM16516e1114 = ComposableLambdaKt.m16516e(-1862011490, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$1$indicator$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12322b(Composer composer2, int i17) {
                        if ((i17 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1862011490, i17, -1, "androidx.compose.material3.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:269)");
                        }
                        Modifier modifierM19667b = LayoutIdKt.m19667b(Modifier.INSTANCE, "indicator");
                        boolean zMo14935p3 = composer2.mo14935p(stateM3212d);
                        final State state = stateM3212d;
                        Object objMo14909L4 = composer2.mo14909L();
                        if (zMo14935p3 || objMo14909L4 == Composer.INSTANCE.m14946a()) {
                            objMo14909L4 = new Function1<GraphicsLayerScope, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$1$indicator$1$1$1
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12323b(GraphicsLayerScope graphicsLayerScope) {
                                    graphicsLayerScope.mo17924c(((Number) state.getValue()).floatValue());
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m12323b((GraphicsLayerScope) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composer2.mo14902E(objMo14909L4);
                        }
                        BoxKt.m5073a(BackgroundKt.m3851a(GraphicsLayerModifierKt.m17909a(modifierM19667b, (Function1) objMo14909L4), navigationRailItemColorsM12302a.getSelectedIndicatorColor(), shapeM12687e), composer2, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m12322b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54);
                zMo14935p2 = composerMo14944y.mo14935p(stateM3212d);
                objMo14909L2 = composerMo14944y.mo14909L();
                if (zMo14935p2) {
                    objMo14909L2 = new Function0<Float>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$1$2$1
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Float invoke() {
                            return (Float) stateM3212d.getValue();
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                } else {
                    objMo14909L2 = new Function0<Float>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$1$2$1
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Float invoke() {
                            return (Float) stateM3212d.getValue();
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                m12306c(composableLambdaM16516e1113, composableLambdaM16516e1114, composableLambdaM16516e1112, composableLambdaM16516e, z6, (Function0) objMo14909L2, composerMo14944y, (57344 & (i16 >> 6)) | 438);
                composerMo14944y.mo14926g();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                mutableInteractionSource4 = mutableInteractionSource110;
                modifier4 = modifier15;
                function5 = function4;
                z7 = z5;
                z8 = z6;
                navigationRailItemColors2 = navigationRailItemColorsM12302a;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i6 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier;
                    }
                    if (i8 != 0) {
                        z5 = true;
                    }
                    if (i10 != 0) {
                        function4 = null;
                    }
                    if (i12 != 0) {
                        z6 = true;
                    }
                    if ((128 & i4) != 0) {
                        navigationRailItemColorsM12302a = NavigationRailItemDefaults.f19112a.m12302a(composerMo14944y, 6);
                        i5 &= -29360129;
                    } else {
                        navigationRailItemColorsM12302a = navigationRailItemColors;
                    }
                    if (i14 != 0) {
                        i16 = i5;
                        mutableInteractionSource2 = null;
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                        i16 = i5;
                    }
                } else {
                    if (i6 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier;
                    }
                    if (i8 != 0) {
                        z5 = true;
                    }
                    if (i10 != 0) {
                        function4 = null;
                    }
                    if (i12 != 0) {
                        z6 = true;
                    }
                    if ((128 & i4) != 0) {
                        navigationRailItemColorsM12302a = NavigationRailItemDefaults.f19112a.m12302a(composerMo14944y, 6);
                        i5 &= -29360129;
                    } else {
                        navigationRailItemColorsM12302a = navigationRailItemColors;
                    }
                    if (i14 != 0) {
                        i16 = i5;
                        mutableInteractionSource2 = null;
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                        i16 = i5;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1533971045, i16, -1, "androidx.compose.material3.NavigationRailItem (NavigationRail.kt:181)");
                }
                composerMo14944y.mo14936q(-782588008);
                if (mutableInteractionSource2 == null) {
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (objMo14909L3 == Composer.INSTANCE.m14946a()) {
                        objMo14909L3 = InteractionSourceKt.m4968a();
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    mutableInteractionSource3 = (MutableInteractionSource) objMo14909L3;
                } else {
                    mutableInteractionSource3 = mutableInteractionSource2;
                }
                composerMo14944y.mo14933n();
                final NavigationRailItemColors navigationRailItemColors19 = navigationRailItemColorsM12302a;
                final boolean z1111 = z5;
                final Function2 function17 = function4;
                final boolean z1112 = z6;
                ComposableLambda composableLambdaM16516e1115 = ComposableLambdaKt.m16516e(-1023357515, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$styledIcon$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: c */
                    private static final long m12326c(State state) {
                        return ((Color) state.getValue()).getValue();
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12327b(Composer composer2, int i17) {
                        if ((i17 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1023357515, i17, -1, "androidx.compose.material3.NavigationRailItem.<anonymous> (NavigationRail.kt:186)");
                        }
                        State stateM3128a = SingleValueAnimationKt.m3128a(navigationRailItemColors19.m12300b(z2, z1111), AnimationSpecKt.m3258n(IronSourceConstants.REWARDED_VIDEO_DAILY_CAPPED, 0, null, 6, null), null, null, composer2, 48, 12);
                        Modifier modifierM21745a = (function17 == null || !(z1112 || z2)) ? Modifier.INSTANCE : SemanticsModifierKt.m21745a(Modifier.INSTANCE, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$styledIcon$1.1
                            /* JADX INFO: renamed from: b */
                            public final void m12328b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m12328b((SemanticsPropertyReceiver) obj);
                                return Unit.f175455a;
                            }
                        });
                        Function2 function18 = function2;
                        MeasurePolicy measurePolicyM5080h12 = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                        int iM14891a2 = ComposablesKt.m14891a(composer2, 0);
                        CompositionLocalMap compositionLocalMapMo14923d12 = composer2.mo14923d();
                        Modifier modifierM16934e12 = ComposedModifierKt.m16934e(composer2, modifierM21745a);
                        ComposeUiNode.Companion companion12 = ComposeUiNode.INSTANCE;
                        Function0 function0M19969a2 = companion12.m19969a();
                        if (!(composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.m14893c();
                        }
                        composer2.mo14928i();
                        if (composer2.getInserting()) {
                            composer2.mo14915R(function0M19969a2);
                        } else {
                            composer2.mo14924e();
                        }
                        Composer composerM15873a2 = Updater.m15873a(composer2);
                        Updater.m15877e(composerM15873a2, measurePolicyM5080h12, companion12.m19971c());
                        Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d12, companion12.m19973e());
                        Function2 function2M19970b2 = companion12.m19970b();
                        if (composerM15873a2.getInserting() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                            composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                            composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                        }
                        Updater.m15877e(composerM15873a2, modifierM16934e12, companion12.m19972d());
                        BoxScopeInstance boxScopeInstance12 = BoxScopeInstance.f7298a;
                        CompositionLocalKt.m15169b(ContentColorKt.m11360a().m15383d(Color.m17822h(m12326c(stateM3128a))), function18, composer2, ProvidedValue.f24868i);
                        composer2.mo14926g();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m12327b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54);
                composerMo14944y.mo14936q(-782561860);
                if (function4 == null) {
                    composableLambdaM16516e = null;
                } else {
                    composableLambdaM16516e = ComposableLambdaKt.m16516e(-105269599, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$styledLabel$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: c */
                        private static final long m12329c(State state) {
                            return ((Color) state.getValue()).getValue();
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12330b(Composer composer2, int i17) {
                            if ((i17 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-105269599, i17, -1, "androidx.compose.material3.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:201)");
                            }
                            ProvideContentColorTextStyleKt.m13848a(m12329c(SingleValueAnimationKt.m3128a(navigationRailItemColorsM12302a.m12301c(z2, z5), AnimationSpecKt.m3258n(IronSourceConstants.REWARDED_VIDEO_DAILY_CAPPED, 0, null, 6, null), null, null, composer2, 48, 12)), TypographyKt.m13460c(NavigationRailTokens.f23647a.m14399l(), composer2, 6), function4, composer2, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12330b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54);
                }
                composerMo14944y.mo14933n();
                MutableInteractionSource mutableInteractionSource111 = mutableInteractionSource2;
                Modifier modifierM5456b12 = SizeKt.m5456b(SelectableKt.m6835a(modifier3, z2, mutableInteractionSource3, null, z5, Role.m21687h(Role.INSTANCE.m21700g()), function0), 0.0f, f19116d, 1, null);
                float f15 = f19115c;
                Modifier modifierM5448A12 = SizeKt.m5448A(modifierM5456b12, f15, 0.0f, 2, null);
                MeasurePolicy measurePolicyM5080h12 = BoxKt.m5080h(Alignment.INSTANCE.m16913e(), true);
                iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d12 = composerMo14944y.mo14923d();
                Modifier modifierM16934e12 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5448A12);
                ComposeUiNode.Companion companion12 = ComposeUiNode.INSTANCE;
                function0M19969a = companion12.m19969a();
                Modifier modifier16 = modifier3;
                if (!(composerMo14944y.getApplier() instanceof Applier)) {
                    ComposablesKt.m14893c();
                }
                composerMo14944y.mo14928i();
                if (composerMo14944y.getInserting()) {
                    composerMo14944y.mo14915R(function0M19969a);
                } else {
                    composerMo14944y.mo14924e();
                }
                composerM15873a = Updater.m15873a(composerMo14944y);
                Updater.m15877e(composerM15873a, measurePolicyM5080h12, companion12.m19971c());
                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d12, companion12.m19973e());
                function2M19970b = companion12.m19970b();
                if (composerM15873a.getInserting()) {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                } else {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                }
                Updater.m15877e(composerM15873a, modifierM16934e12, companion12.m19972d());
                BoxScopeInstance boxScopeInstance12 = BoxScopeInstance.f7298a;
                if (z2) {
                    f3 = 1.0f;
                } else {
                    f3 = 0.0f;
                }
                stateM3212d = AnimateAsStateKt.m3212d(f3, AnimationSpecKt.m3258n(IronSourceConstants.REWARDED_VIDEO_DAILY_CAPPED, 0, null, 6, null), 0.0f, null, null, composerMo14944y, 48, 28);
                Density density12 = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                int iMo4391b12 = density12.mo4391b1(f15);
                navigationRailTokens = NavigationRailTokens.f23647a;
                jM17475a = OffsetKt.m17475a((iMo4391b12 - density12.mo4391b1(navigationRailTokens.m14392e())) / 2, 0.0f);
                Unit unit12 = Unit.f175455a;
                zMo14935p = composerMo14944y.mo14935p(mutableInteractionSource3) | composerMo14944y.mo14941v(jM17475a);
                objMo14909L = composerMo14944y.mo14909L();
                if (zMo14935p) {
                    objMo14909L = new MappedInteractionSource(mutableInteractionSource3, jM17475a, null);
                    composerMo14944y.mo14902E(objMo14909L);
                } else {
                    objMo14909L = new MappedInteractionSource(mutableInteractionSource3, jM17475a, null);
                    composerMo14944y.mo14902E(objMo14909L);
                }
                final MappedInteractionSource mappedInteractionSource12 = (MappedInteractionSource) objMo14909L;
                if (function4 != null) {
                    composerMo14944y.mo14936q(585295320);
                    shapeM12687e = ShapesKt.m12687e(navigationRailTokens.m14391d(), composerMo14944y, 6);
                    composerMo14944y.mo14933n();
                } else {
                    composerMo14944y.mo14936q(585379857);
                    shapeM12687e = ShapesKt.m12687e(navigationRailTokens.m14401n(), composerMo14944y, 6);
                    composerMo14944y.mo14933n();
                }
                ComposableLambda composableLambdaM16516e1116 = ComposableLambdaKt.m16516e(211026382, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$1$indicatorRipple$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12324b(Composer composer2, int i17) {
                        if ((i17 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(211026382, i17, -1, "androidx.compose.material3.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:261)");
                        }
                        BoxKt.m5073a(IndicationKt.m4097b(ClipKt.m17131a(LayoutIdKt.m19667b(Modifier.INSTANCE, "indicatorRipple"), shapeM12687e), mappedInteractionSource12, RippleKt.m12530d(false, 0.0f, 0L, composer2, 0, 7)), composer2, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m12324b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54);
                ComposableLambda composableLambdaM16516e1117 = ComposableLambdaKt.m16516e(-1862011490, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$1$indicator$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12322b(Composer composer2, int i17) {
                        if ((i17 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1862011490, i17, -1, "androidx.compose.material3.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:269)");
                        }
                        Modifier modifierM19667b = LayoutIdKt.m19667b(Modifier.INSTANCE, "indicator");
                        boolean zMo14935p3 = composer2.mo14935p(stateM3212d);
                        final State state = stateM3212d;
                        Object objMo14909L4 = composer2.mo14909L();
                        if (zMo14935p3 || objMo14909L4 == Composer.INSTANCE.m14946a()) {
                            objMo14909L4 = new Function1<GraphicsLayerScope, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$1$indicator$1$1$1
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12323b(GraphicsLayerScope graphicsLayerScope) {
                                    graphicsLayerScope.mo17924c(((Number) state.getValue()).floatValue());
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m12323b((GraphicsLayerScope) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composer2.mo14902E(objMo14909L4);
                        }
                        BoxKt.m5073a(BackgroundKt.m3851a(GraphicsLayerModifierKt.m17909a(modifierM19667b, (Function1) objMo14909L4), navigationRailItemColorsM12302a.getSelectedIndicatorColor(), shapeM12687e), composer2, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m12322b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54);
                zMo14935p2 = composerMo14944y.mo14935p(stateM3212d);
                objMo14909L2 = composerMo14944y.mo14909L();
                if (zMo14935p2) {
                    objMo14909L2 = new Function0<Float>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$1$2$1
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Float invoke() {
                            return (Float) stateM3212d.getValue();
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                } else {
                    objMo14909L2 = new Function0<Float>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$1$2$1
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Float invoke() {
                            return (Float) stateM3212d.getValue();
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                m12306c(composableLambdaM16516e1116, composableLambdaM16516e1117, composableLambdaM16516e1115, composableLambdaM16516e, z6, (Function0) objMo14909L2, composerMo14944y, (57344 & (i16 >> 6)) | 438);
                composerMo14944y.mo14926g();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                mutableInteractionSource4 = mutableInteractionSource111;
                modifier4 = modifier16;
                function5 = function4;
                z7 = z5;
                z8 = z6;
                navigationRailItemColors2 = navigationRailItemColorsM12302a;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final NavigationRailItemColors navigationRailItemColors110 = navigationRailItemColors2;
                final MutableInteractionSource mutableInteractionSource112 = mutableInteractionSource4;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12325b(Composer composer2, int i17) {
                        NavigationRailKt.m12305b(z2, function0, function2, modifier4, z7, function5, z8, navigationRailItemColors110, mutableInteractionSource112, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m12325b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 3072;
        modifier2 = modifier;
        i8 = 16 & i4;
        if (i8 != 0) {
            if ((i3 & 24576) == 0) {
                z5 = z3;
                if (composerMo14944y.mo14938s(z5)) {
                    i9 = Http2.INITIAL_MAX_FRAME_SIZE;
                } else {
                    i9 = Segment.SIZE;
                }
                i5 |= i9;
            }
            i10 = 32 & i4;
            if (i10 != 0) {
                i5 |= 196608;
                function4 = function3;
            } else {
                function4 = function3;
                if ((i3 & 196608) == 0) {
                    if (composerMo14944y.mo14911N(function4)) {
                        i11 = 131072;
                    } else {
                        i11 = 65536;
                    }
                    i5 |= i11;
                }
            }
            i12 = i4 & 64;
            if (i12 != 0) {
                i5 |= 1572864;
                z6 = z4;
            } else {
                z6 = z4;
                if ((i3 & 1572864) == 0) {
                    if (composerMo14944y.mo14938s(z6)) {
                        i13 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i13 = 524288;
                    }
                    i5 |= i13;
                }
            }
            if ((i3 & 12582912) != 0) {
                i5 |= ((i4 & 128) == 0 || !composerMo14944y.mo14935p(navigationRailItemColors)) ? 4194304 : 8388608;
            }
            i14 = 256 & i4;
            if (i14 != 0) {
                i5 |= 100663296;
            } else if ((i3 & 100663296) == 0) {
                if (composerMo14944y.mo14935p(mutableInteractionSource)) {
                    i15 = 67108864;
                } else {
                    i15 = 33554432;
                }
                i5 |= i15;
            }
            if ((i5 & 38347923) == 38347922) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i6 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier;
                    }
                    if (i8 != 0) {
                        z5 = true;
                    }
                    if (i10 != 0) {
                        function4 = null;
                    }
                    if (i12 != 0) {
                        z6 = true;
                    }
                    if ((128 & i4) != 0) {
                        navigationRailItemColorsM12302a = NavigationRailItemDefaults.f19112a.m12302a(composerMo14944y, 6);
                        i5 &= -29360129;
                    } else {
                        navigationRailItemColorsM12302a = navigationRailItemColors;
                    }
                    if (i14 != 0) {
                        i16 = i5;
                        mutableInteractionSource2 = null;
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                        i16 = i5;
                    }
                } else {
                    if (i6 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier;
                    }
                    if (i8 != 0) {
                        z5 = true;
                    }
                    if (i10 != 0) {
                        function4 = null;
                    }
                    if (i12 != 0) {
                        z6 = true;
                    }
                    if ((128 & i4) != 0) {
                        navigationRailItemColorsM12302a = NavigationRailItemDefaults.f19112a.m12302a(composerMo14944y, 6);
                        i5 &= -29360129;
                    } else {
                        navigationRailItemColorsM12302a = navigationRailItemColors;
                    }
                    if (i14 != 0) {
                        i16 = i5;
                        mutableInteractionSource2 = null;
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                        i16 = i5;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1533971045, i16, -1, "androidx.compose.material3.NavigationRailItem (NavigationRail.kt:181)");
                }
                composerMo14944y.mo14936q(-782588008);
                if (mutableInteractionSource2 == null) {
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (objMo14909L3 == Composer.INSTANCE.m14946a()) {
                        objMo14909L3 = InteractionSourceKt.m4968a();
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    mutableInteractionSource3 = (MutableInteractionSource) objMo14909L3;
                } else {
                    mutableInteractionSource3 = mutableInteractionSource2;
                }
                composerMo14944y.mo14933n();
                final NavigationRailItemColors navigationRailItemColors111 = navigationRailItemColorsM12302a;
                final boolean z1113 = z5;
                final Function2 function18 = function4;
                final boolean z1114 = z6;
                ComposableLambda composableLambdaM16516e1118 = ComposableLambdaKt.m16516e(-1023357515, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$styledIcon$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: c */
                    private static final long m12326c(State state) {
                        return ((Color) state.getValue()).getValue();
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12327b(Composer composer2, int i17) {
                        if ((i17 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1023357515, i17, -1, "androidx.compose.material3.NavigationRailItem.<anonymous> (NavigationRail.kt:186)");
                        }
                        State stateM3128a = SingleValueAnimationKt.m3128a(navigationRailItemColors111.m12300b(z2, z1113), AnimationSpecKt.m3258n(IronSourceConstants.REWARDED_VIDEO_DAILY_CAPPED, 0, null, 6, null), null, null, composer2, 48, 12);
                        Modifier modifierM21745a = (function18 == null || !(z1114 || z2)) ? Modifier.INSTANCE : SemanticsModifierKt.m21745a(Modifier.INSTANCE, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$styledIcon$1.1
                            /* JADX INFO: renamed from: b */
                            public final void m12328b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m12328b((SemanticsPropertyReceiver) obj);
                                return Unit.f175455a;
                            }
                        });
                        Function2 function19 = function2;
                        MeasurePolicy measurePolicyM5080h13 = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                        int iM14891a2 = ComposablesKt.m14891a(composer2, 0);
                        CompositionLocalMap compositionLocalMapMo14923d13 = composer2.mo14923d();
                        Modifier modifierM16934e13 = ComposedModifierKt.m16934e(composer2, modifierM21745a);
                        ComposeUiNode.Companion companion13 = ComposeUiNode.INSTANCE;
                        Function0 function0M19969a2 = companion13.m19969a();
                        if (!(composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.m14893c();
                        }
                        composer2.mo14928i();
                        if (composer2.getInserting()) {
                            composer2.mo14915R(function0M19969a2);
                        } else {
                            composer2.mo14924e();
                        }
                        Composer composerM15873a2 = Updater.m15873a(composer2);
                        Updater.m15877e(composerM15873a2, measurePolicyM5080h13, companion13.m19971c());
                        Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d13, companion13.m19973e());
                        Function2 function2M19970b2 = companion13.m19970b();
                        if (composerM15873a2.getInserting() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                            composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                            composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                        }
                        Updater.m15877e(composerM15873a2, modifierM16934e13, companion13.m19972d());
                        BoxScopeInstance boxScopeInstance13 = BoxScopeInstance.f7298a;
                        CompositionLocalKt.m15169b(ContentColorKt.m11360a().m15383d(Color.m17822h(m12326c(stateM3128a))), function19, composer2, ProvidedValue.f24868i);
                        composer2.mo14926g();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m12327b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54);
                composerMo14944y.mo14936q(-782561860);
                if (function4 == null) {
                    composableLambdaM16516e = null;
                } else {
                    composableLambdaM16516e = ComposableLambdaKt.m16516e(-105269599, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$styledLabel$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: c */
                        private static final long m12329c(State state) {
                            return ((Color) state.getValue()).getValue();
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12330b(Composer composer2, int i17) {
                            if ((i17 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-105269599, i17, -1, "androidx.compose.material3.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:201)");
                            }
                            ProvideContentColorTextStyleKt.m13848a(m12329c(SingleValueAnimationKt.m3128a(navigationRailItemColorsM12302a.m12301c(z2, z5), AnimationSpecKt.m3258n(IronSourceConstants.REWARDED_VIDEO_DAILY_CAPPED, 0, null, 6, null), null, null, composer2, 48, 12)), TypographyKt.m13460c(NavigationRailTokens.f23647a.m14399l(), composer2, 6), function4, composer2, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12330b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54);
                }
                composerMo14944y.mo14933n();
                MutableInteractionSource mutableInteractionSource113 = mutableInteractionSource2;
                Modifier modifierM5456b13 = SizeKt.m5456b(SelectableKt.m6835a(modifier3, z2, mutableInteractionSource3, null, z5, Role.m21687h(Role.INSTANCE.m21700g()), function0), 0.0f, f19116d, 1, null);
                float f16 = f19115c;
                Modifier modifierM5448A13 = SizeKt.m5448A(modifierM5456b13, f16, 0.0f, 2, null);
                MeasurePolicy measurePolicyM5080h13 = BoxKt.m5080h(Alignment.INSTANCE.m16913e(), true);
                iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d13 = composerMo14944y.mo14923d();
                Modifier modifierM16934e13 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5448A13);
                ComposeUiNode.Companion companion13 = ComposeUiNode.INSTANCE;
                function0M19969a = companion13.m19969a();
                Modifier modifier17 = modifier3;
                if (!(composerMo14944y.getApplier() instanceof Applier)) {
                    ComposablesKt.m14893c();
                }
                composerMo14944y.mo14928i();
                if (composerMo14944y.getInserting()) {
                    composerMo14944y.mo14915R(function0M19969a);
                } else {
                    composerMo14944y.mo14924e();
                }
                composerM15873a = Updater.m15873a(composerMo14944y);
                Updater.m15877e(composerM15873a, measurePolicyM5080h13, companion13.m19971c());
                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d13, companion13.m19973e());
                function2M19970b = companion13.m19970b();
                if (composerM15873a.getInserting()) {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                } else {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                }
                Updater.m15877e(composerM15873a, modifierM16934e13, companion13.m19972d());
                BoxScopeInstance boxScopeInstance13 = BoxScopeInstance.f7298a;
                if (z2) {
                    f3 = 1.0f;
                } else {
                    f3 = 0.0f;
                }
                stateM3212d = AnimateAsStateKt.m3212d(f3, AnimationSpecKt.m3258n(IronSourceConstants.REWARDED_VIDEO_DAILY_CAPPED, 0, null, 6, null), 0.0f, null, null, composerMo14944y, 48, 28);
                Density density13 = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                int iMo4391b13 = density13.mo4391b1(f16);
                navigationRailTokens = NavigationRailTokens.f23647a;
                jM17475a = OffsetKt.m17475a((iMo4391b13 - density13.mo4391b1(navigationRailTokens.m14392e())) / 2, 0.0f);
                Unit unit13 = Unit.f175455a;
                zMo14935p = composerMo14944y.mo14935p(mutableInteractionSource3) | composerMo14944y.mo14941v(jM17475a);
                objMo14909L = composerMo14944y.mo14909L();
                if (zMo14935p) {
                    objMo14909L = new MappedInteractionSource(mutableInteractionSource3, jM17475a, null);
                    composerMo14944y.mo14902E(objMo14909L);
                } else {
                    objMo14909L = new MappedInteractionSource(mutableInteractionSource3, jM17475a, null);
                    composerMo14944y.mo14902E(objMo14909L);
                }
                final MappedInteractionSource mappedInteractionSource13 = (MappedInteractionSource) objMo14909L;
                if (function4 != null) {
                    composerMo14944y.mo14936q(585295320);
                    shapeM12687e = ShapesKt.m12687e(navigationRailTokens.m14391d(), composerMo14944y, 6);
                    composerMo14944y.mo14933n();
                } else {
                    composerMo14944y.mo14936q(585379857);
                    shapeM12687e = ShapesKt.m12687e(navigationRailTokens.m14401n(), composerMo14944y, 6);
                    composerMo14944y.mo14933n();
                }
                ComposableLambda composableLambdaM16516e1119 = ComposableLambdaKt.m16516e(211026382, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$1$indicatorRipple$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12324b(Composer composer2, int i17) {
                        if ((i17 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(211026382, i17, -1, "androidx.compose.material3.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:261)");
                        }
                        BoxKt.m5073a(IndicationKt.m4097b(ClipKt.m17131a(LayoutIdKt.m19667b(Modifier.INSTANCE, "indicatorRipple"), shapeM12687e), mappedInteractionSource13, RippleKt.m12530d(false, 0.0f, 0L, composer2, 0, 7)), composer2, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m12324b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54);
                ComposableLambda composableLambdaM16516e11110 = ComposableLambdaKt.m16516e(-1862011490, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$1$indicator$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12322b(Composer composer2, int i17) {
                        if ((i17 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1862011490, i17, -1, "androidx.compose.material3.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:269)");
                        }
                        Modifier modifierM19667b = LayoutIdKt.m19667b(Modifier.INSTANCE, "indicator");
                        boolean zMo14935p3 = composer2.mo14935p(stateM3212d);
                        final State state = stateM3212d;
                        Object objMo14909L4 = composer2.mo14909L();
                        if (zMo14935p3 || objMo14909L4 == Composer.INSTANCE.m14946a()) {
                            objMo14909L4 = new Function1<GraphicsLayerScope, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$1$indicator$1$1$1
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12323b(GraphicsLayerScope graphicsLayerScope) {
                                    graphicsLayerScope.mo17924c(((Number) state.getValue()).floatValue());
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m12323b((GraphicsLayerScope) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composer2.mo14902E(objMo14909L4);
                        }
                        BoxKt.m5073a(BackgroundKt.m3851a(GraphicsLayerModifierKt.m17909a(modifierM19667b, (Function1) objMo14909L4), navigationRailItemColorsM12302a.getSelectedIndicatorColor(), shapeM12687e), composer2, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m12322b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54);
                zMo14935p2 = composerMo14944y.mo14935p(stateM3212d);
                objMo14909L2 = composerMo14944y.mo14909L();
                if (zMo14935p2) {
                    objMo14909L2 = new Function0<Float>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$1$2$1
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Float invoke() {
                            return (Float) stateM3212d.getValue();
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                } else {
                    objMo14909L2 = new Function0<Float>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$1$2$1
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Float invoke() {
                            return (Float) stateM3212d.getValue();
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                m12306c(composableLambdaM16516e1119, composableLambdaM16516e11110, composableLambdaM16516e1118, composableLambdaM16516e, z6, (Function0) objMo14909L2, composerMo14944y, (57344 & (i16 >> 6)) | 438);
                composerMo14944y.mo14926g();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                mutableInteractionSource4 = mutableInteractionSource113;
                modifier4 = modifier17;
                function5 = function4;
                z7 = z5;
                z8 = z6;
                navigationRailItemColors2 = navigationRailItemColorsM12302a;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i6 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier;
                    }
                    if (i8 != 0) {
                        z5 = true;
                    }
                    if (i10 != 0) {
                        function4 = null;
                    }
                    if (i12 != 0) {
                        z6 = true;
                    }
                    if ((128 & i4) != 0) {
                        navigationRailItemColorsM12302a = NavigationRailItemDefaults.f19112a.m12302a(composerMo14944y, 6);
                        i5 &= -29360129;
                    } else {
                        navigationRailItemColorsM12302a = navigationRailItemColors;
                    }
                    if (i14 != 0) {
                        i16 = i5;
                        mutableInteractionSource2 = null;
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                        i16 = i5;
                    }
                } else {
                    if (i6 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier;
                    }
                    if (i8 != 0) {
                        z5 = true;
                    }
                    if (i10 != 0) {
                        function4 = null;
                    }
                    if (i12 != 0) {
                        z6 = true;
                    }
                    if ((128 & i4) != 0) {
                        navigationRailItemColorsM12302a = NavigationRailItemDefaults.f19112a.m12302a(composerMo14944y, 6);
                        i5 &= -29360129;
                    } else {
                        navigationRailItemColorsM12302a = navigationRailItemColors;
                    }
                    if (i14 != 0) {
                        i16 = i5;
                        mutableInteractionSource2 = null;
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                        i16 = i5;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1533971045, i16, -1, "androidx.compose.material3.NavigationRailItem (NavigationRail.kt:181)");
                }
                composerMo14944y.mo14936q(-782588008);
                if (mutableInteractionSource2 == null) {
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (objMo14909L3 == Composer.INSTANCE.m14946a()) {
                        objMo14909L3 = InteractionSourceKt.m4968a();
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    mutableInteractionSource3 = (MutableInteractionSource) objMo14909L3;
                } else {
                    mutableInteractionSource3 = mutableInteractionSource2;
                }
                composerMo14944y.mo14933n();
                final NavigationRailItemColors navigationRailItemColors112 = navigationRailItemColorsM12302a;
                final boolean z1115 = z5;
                final Function2 function19 = function4;
                final boolean z1116 = z6;
                ComposableLambda composableLambdaM16516e11111 = ComposableLambdaKt.m16516e(-1023357515, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$styledIcon$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: c */
                    private static final long m12326c(State state) {
                        return ((Color) state.getValue()).getValue();
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12327b(Composer composer2, int i17) {
                        if ((i17 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1023357515, i17, -1, "androidx.compose.material3.NavigationRailItem.<anonymous> (NavigationRail.kt:186)");
                        }
                        State stateM3128a = SingleValueAnimationKt.m3128a(navigationRailItemColors112.m12300b(z2, z1115), AnimationSpecKt.m3258n(IronSourceConstants.REWARDED_VIDEO_DAILY_CAPPED, 0, null, 6, null), null, null, composer2, 48, 12);
                        Modifier modifierM21745a = (function19 == null || !(z1116 || z2)) ? Modifier.INSTANCE : SemanticsModifierKt.m21745a(Modifier.INSTANCE, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$styledIcon$1.1
                            /* JADX INFO: renamed from: b */
                            public final void m12328b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m12328b((SemanticsPropertyReceiver) obj);
                                return Unit.f175455a;
                            }
                        });
                        Function2 function110 = function2;
                        MeasurePolicy measurePolicyM5080h14 = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                        int iM14891a2 = ComposablesKt.m14891a(composer2, 0);
                        CompositionLocalMap compositionLocalMapMo14923d14 = composer2.mo14923d();
                        Modifier modifierM16934e14 = ComposedModifierKt.m16934e(composer2, modifierM21745a);
                        ComposeUiNode.Companion companion14 = ComposeUiNode.INSTANCE;
                        Function0 function0M19969a2 = companion14.m19969a();
                        if (!(composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.m14893c();
                        }
                        composer2.mo14928i();
                        if (composer2.getInserting()) {
                            composer2.mo14915R(function0M19969a2);
                        } else {
                            composer2.mo14924e();
                        }
                        Composer composerM15873a2 = Updater.m15873a(composer2);
                        Updater.m15877e(composerM15873a2, measurePolicyM5080h14, companion14.m19971c());
                        Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d14, companion14.m19973e());
                        Function2 function2M19970b2 = companion14.m19970b();
                        if (composerM15873a2.getInserting() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                            composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                            composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                        }
                        Updater.m15877e(composerM15873a2, modifierM16934e14, companion14.m19972d());
                        BoxScopeInstance boxScopeInstance14 = BoxScopeInstance.f7298a;
                        CompositionLocalKt.m15169b(ContentColorKt.m11360a().m15383d(Color.m17822h(m12326c(stateM3128a))), function110, composer2, ProvidedValue.f24868i);
                        composer2.mo14926g();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m12327b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54);
                composerMo14944y.mo14936q(-782561860);
                if (function4 == null) {
                    composableLambdaM16516e = null;
                } else {
                    composableLambdaM16516e = ComposableLambdaKt.m16516e(-105269599, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$styledLabel$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: c */
                        private static final long m12329c(State state) {
                            return ((Color) state.getValue()).getValue();
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12330b(Composer composer2, int i17) {
                            if ((i17 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-105269599, i17, -1, "androidx.compose.material3.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:201)");
                            }
                            ProvideContentColorTextStyleKt.m13848a(m12329c(SingleValueAnimationKt.m3128a(navigationRailItemColorsM12302a.m12301c(z2, z5), AnimationSpecKt.m3258n(IronSourceConstants.REWARDED_VIDEO_DAILY_CAPPED, 0, null, 6, null), null, null, composer2, 48, 12)), TypographyKt.m13460c(NavigationRailTokens.f23647a.m14399l(), composer2, 6), function4, composer2, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12330b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54);
                }
                composerMo14944y.mo14933n();
                MutableInteractionSource mutableInteractionSource114 = mutableInteractionSource2;
                Modifier modifierM5456b14 = SizeKt.m5456b(SelectableKt.m6835a(modifier3, z2, mutableInteractionSource3, null, z5, Role.m21687h(Role.INSTANCE.m21700g()), function0), 0.0f, f19116d, 1, null);
                float f17 = f19115c;
                Modifier modifierM5448A14 = SizeKt.m5448A(modifierM5456b14, f17, 0.0f, 2, null);
                MeasurePolicy measurePolicyM5080h14 = BoxKt.m5080h(Alignment.INSTANCE.m16913e(), true);
                iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d14 = composerMo14944y.mo14923d();
                Modifier modifierM16934e14 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5448A14);
                ComposeUiNode.Companion companion14 = ComposeUiNode.INSTANCE;
                function0M19969a = companion14.m19969a();
                Modifier modifier18 = modifier3;
                if (!(composerMo14944y.getApplier() instanceof Applier)) {
                    ComposablesKt.m14893c();
                }
                composerMo14944y.mo14928i();
                if (composerMo14944y.getInserting()) {
                    composerMo14944y.mo14915R(function0M19969a);
                } else {
                    composerMo14944y.mo14924e();
                }
                composerM15873a = Updater.m15873a(composerMo14944y);
                Updater.m15877e(composerM15873a, measurePolicyM5080h14, companion14.m19971c());
                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d14, companion14.m19973e());
                function2M19970b = companion14.m19970b();
                if (composerM15873a.getInserting()) {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                } else {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                }
                Updater.m15877e(composerM15873a, modifierM16934e14, companion14.m19972d());
                BoxScopeInstance boxScopeInstance14 = BoxScopeInstance.f7298a;
                if (z2) {
                    f3 = 1.0f;
                } else {
                    f3 = 0.0f;
                }
                stateM3212d = AnimateAsStateKt.m3212d(f3, AnimationSpecKt.m3258n(IronSourceConstants.REWARDED_VIDEO_DAILY_CAPPED, 0, null, 6, null), 0.0f, null, null, composerMo14944y, 48, 28);
                Density density14 = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                int iMo4391b14 = density14.mo4391b1(f17);
                navigationRailTokens = NavigationRailTokens.f23647a;
                jM17475a = OffsetKt.m17475a((iMo4391b14 - density14.mo4391b1(navigationRailTokens.m14392e())) / 2, 0.0f);
                Unit unit14 = Unit.f175455a;
                zMo14935p = composerMo14944y.mo14935p(mutableInteractionSource3) | composerMo14944y.mo14941v(jM17475a);
                objMo14909L = composerMo14944y.mo14909L();
                if (zMo14935p) {
                    objMo14909L = new MappedInteractionSource(mutableInteractionSource3, jM17475a, null);
                    composerMo14944y.mo14902E(objMo14909L);
                } else {
                    objMo14909L = new MappedInteractionSource(mutableInteractionSource3, jM17475a, null);
                    composerMo14944y.mo14902E(objMo14909L);
                }
                final MappedInteractionSource mappedInteractionSource14 = (MappedInteractionSource) objMo14909L;
                if (function4 != null) {
                    composerMo14944y.mo14936q(585295320);
                    shapeM12687e = ShapesKt.m12687e(navigationRailTokens.m14391d(), composerMo14944y, 6);
                    composerMo14944y.mo14933n();
                } else {
                    composerMo14944y.mo14936q(585379857);
                    shapeM12687e = ShapesKt.m12687e(navigationRailTokens.m14401n(), composerMo14944y, 6);
                    composerMo14944y.mo14933n();
                }
                ComposableLambda composableLambdaM16516e11112 = ComposableLambdaKt.m16516e(211026382, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$1$indicatorRipple$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12324b(Composer composer2, int i17) {
                        if ((i17 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(211026382, i17, -1, "androidx.compose.material3.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:261)");
                        }
                        BoxKt.m5073a(IndicationKt.m4097b(ClipKt.m17131a(LayoutIdKt.m19667b(Modifier.INSTANCE, "indicatorRipple"), shapeM12687e), mappedInteractionSource14, RippleKt.m12530d(false, 0.0f, 0L, composer2, 0, 7)), composer2, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m12324b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54);
                ComposableLambda composableLambdaM16516e11113 = ComposableLambdaKt.m16516e(-1862011490, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$1$indicator$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12322b(Composer composer2, int i17) {
                        if ((i17 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1862011490, i17, -1, "androidx.compose.material3.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:269)");
                        }
                        Modifier modifierM19667b = LayoutIdKt.m19667b(Modifier.INSTANCE, "indicator");
                        boolean zMo14935p3 = composer2.mo14935p(stateM3212d);
                        final State state = stateM3212d;
                        Object objMo14909L4 = composer2.mo14909L();
                        if (zMo14935p3 || objMo14909L4 == Composer.INSTANCE.m14946a()) {
                            objMo14909L4 = new Function1<GraphicsLayerScope, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$1$indicator$1$1$1
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12323b(GraphicsLayerScope graphicsLayerScope) {
                                    graphicsLayerScope.mo17924c(((Number) state.getValue()).floatValue());
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m12323b((GraphicsLayerScope) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composer2.mo14902E(objMo14909L4);
                        }
                        BoxKt.m5073a(BackgroundKt.m3851a(GraphicsLayerModifierKt.m17909a(modifierM19667b, (Function1) objMo14909L4), navigationRailItemColorsM12302a.getSelectedIndicatorColor(), shapeM12687e), composer2, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m12322b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54);
                zMo14935p2 = composerMo14944y.mo14935p(stateM3212d);
                objMo14909L2 = composerMo14944y.mo14909L();
                if (zMo14935p2) {
                    objMo14909L2 = new Function0<Float>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$1$2$1
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Float invoke() {
                            return (Float) stateM3212d.getValue();
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                } else {
                    objMo14909L2 = new Function0<Float>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$1$2$1
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Float invoke() {
                            return (Float) stateM3212d.getValue();
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                m12306c(composableLambdaM16516e11112, composableLambdaM16516e11113, composableLambdaM16516e11111, composableLambdaM16516e, z6, (Function0) objMo14909L2, composerMo14944y, (57344 & (i16 >> 6)) | 438);
                composerMo14944y.mo14926g();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                mutableInteractionSource4 = mutableInteractionSource114;
                modifier4 = modifier18;
                function5 = function4;
                z7 = z5;
                z8 = z6;
                navigationRailItemColors2 = navigationRailItemColorsM12302a;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final NavigationRailItemColors navigationRailItemColors113 = navigationRailItemColors2;
                final MutableInteractionSource mutableInteractionSource115 = mutableInteractionSource4;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12325b(Composer composer2, int i17) {
                        NavigationRailKt.m12305b(z2, function0, function2, modifier4, z7, function5, z8, navigationRailItemColors113, mutableInteractionSource115, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m12325b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 24576;
        z5 = z3;
        i10 = 32 & i4;
        if (i10 != 0) {
            i5 |= 196608;
            function4 = function3;
        } else {
            function4 = function3;
            if ((i3 & 196608) == 0) {
                if (composerMo14944y.mo14911N(function4)) {
                    i11 = 131072;
                } else {
                    i11 = 65536;
                }
                i5 |= i11;
            }
        }
        i12 = i4 & 64;
        if (i12 != 0) {
            i5 |= 1572864;
            z6 = z4;
        } else {
            z6 = z4;
            if ((i3 & 1572864) == 0) {
                if (composerMo14944y.mo14938s(z6)) {
                    i13 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                } else {
                    i13 = 524288;
                }
                i5 |= i13;
            }
        }
        if ((i3 & 12582912) != 0) {
            i5 |= ((i4 & 128) == 0 || !composerMo14944y.mo14935p(navigationRailItemColors)) ? 4194304 : 8388608;
        }
        i14 = 256 & i4;
        if (i14 != 0) {
            i5 |= 100663296;
        } else if ((i3 & 100663296) == 0) {
            if (composerMo14944y.mo14935p(mutableInteractionSource)) {
                i15 = 67108864;
            } else {
                i15 = 33554432;
            }
            i5 |= i15;
        }
        if ((i5 & 38347923) == 38347922) {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i6 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier;
                }
                if (i8 != 0) {
                    z5 = true;
                }
                if (i10 != 0) {
                    function4 = null;
                }
                if (i12 != 0) {
                    z6 = true;
                }
                if ((128 & i4) != 0) {
                    navigationRailItemColorsM12302a = NavigationRailItemDefaults.f19112a.m12302a(composerMo14944y, 6);
                    i5 &= -29360129;
                } else {
                    navigationRailItemColorsM12302a = navigationRailItemColors;
                }
                if (i14 != 0) {
                    i16 = i5;
                    mutableInteractionSource2 = null;
                } else {
                    mutableInteractionSource2 = mutableInteractionSource;
                    i16 = i5;
                }
            } else {
                if (i6 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier;
                }
                if (i8 != 0) {
                    z5 = true;
                }
                if (i10 != 0) {
                    function4 = null;
                }
                if (i12 != 0) {
                    z6 = true;
                }
                if ((128 & i4) != 0) {
                    navigationRailItemColorsM12302a = NavigationRailItemDefaults.f19112a.m12302a(composerMo14944y, 6);
                    i5 &= -29360129;
                } else {
                    navigationRailItemColorsM12302a = navigationRailItemColors;
                }
                if (i14 != 0) {
                    i16 = i5;
                    mutableInteractionSource2 = null;
                } else {
                    mutableInteractionSource2 = mutableInteractionSource;
                    i16 = i5;
                }
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-1533971045, i16, -1, "androidx.compose.material3.NavigationRailItem (NavigationRail.kt:181)");
            }
            composerMo14944y.mo14936q(-782588008);
            if (mutableInteractionSource2 == null) {
                objMo14909L3 = composerMo14944y.mo14909L();
                if (objMo14909L3 == Composer.INSTANCE.m14946a()) {
                    objMo14909L3 = InteractionSourceKt.m4968a();
                    composerMo14944y.mo14902E(objMo14909L3);
                }
                mutableInteractionSource3 = (MutableInteractionSource) objMo14909L3;
            } else {
                mutableInteractionSource3 = mutableInteractionSource2;
            }
            composerMo14944y.mo14933n();
            final NavigationRailItemColors navigationRailItemColors114 = navigationRailItemColorsM12302a;
            final boolean z1117 = z5;
            final Function2 function110 = function4;
            final boolean z1118 = z6;
            ComposableLambda composableLambdaM16516e11114 = ComposableLambdaKt.m16516e(-1023357515, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$styledIcon$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: c */
                private static final long m12326c(State state) {
                    return ((Color) state.getValue()).getValue();
                }

                /* JADX INFO: renamed from: b */
                public final void m12327b(Composer composer2, int i17) {
                    if ((i17 & 3) == 2 && composer2.mo14921b()) {
                        composer2.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1023357515, i17, -1, "androidx.compose.material3.NavigationRailItem.<anonymous> (NavigationRail.kt:186)");
                    }
                    State stateM3128a = SingleValueAnimationKt.m3128a(navigationRailItemColors114.m12300b(z2, z1117), AnimationSpecKt.m3258n(IronSourceConstants.REWARDED_VIDEO_DAILY_CAPPED, 0, null, 6, null), null, null, composer2, 48, 12);
                    Modifier modifierM21745a = (function110 == null || !(z1118 || z2)) ? Modifier.INSTANCE : SemanticsModifierKt.m21745a(Modifier.INSTANCE, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$styledIcon$1.1
                        /* JADX INFO: renamed from: b */
                        public final void m12328b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m12328b((SemanticsPropertyReceiver) obj);
                            return Unit.f175455a;
                        }
                    });
                    Function2 function111 = function2;
                    MeasurePolicy measurePolicyM5080h15 = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                    int iM14891a2 = ComposablesKt.m14891a(composer2, 0);
                    CompositionLocalMap compositionLocalMapMo14923d15 = composer2.mo14923d();
                    Modifier modifierM16934e15 = ComposedModifierKt.m16934e(composer2, modifierM21745a);
                    ComposeUiNode.Companion companion15 = ComposeUiNode.INSTANCE;
                    Function0 function0M19969a2 = companion15.m19969a();
                    if (!(composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.m14893c();
                    }
                    composer2.mo14928i();
                    if (composer2.getInserting()) {
                        composer2.mo14915R(function0M19969a2);
                    } else {
                        composer2.mo14924e();
                    }
                    Composer composerM15873a2 = Updater.m15873a(composer2);
                    Updater.m15877e(composerM15873a2, measurePolicyM5080h15, companion15.m19971c());
                    Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d15, companion15.m19973e());
                    Function2 function2M19970b2 = companion15.m19970b();
                    if (composerM15873a2.getInserting() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                        composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                        composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                    }
                    Updater.m15877e(composerM15873a2, modifierM16934e15, companion15.m19972d());
                    BoxScopeInstance boxScopeInstance15 = BoxScopeInstance.f7298a;
                    CompositionLocalKt.m15169b(ContentColorKt.m11360a().m15383d(Color.m17822h(m12326c(stateM3128a))), function111, composer2, ProvidedValue.f24868i);
                    composer2.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m12327b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54);
            composerMo14944y.mo14936q(-782561860);
            if (function4 == null) {
                composableLambdaM16516e = null;
            } else {
                composableLambdaM16516e = ComposableLambdaKt.m16516e(-105269599, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$styledLabel$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: c */
                    private static final long m12329c(State state) {
                        return ((Color) state.getValue()).getValue();
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12330b(Composer composer2, int i17) {
                        if ((i17 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-105269599, i17, -1, "androidx.compose.material3.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:201)");
                        }
                        ProvideContentColorTextStyleKt.m13848a(m12329c(SingleValueAnimationKt.m3128a(navigationRailItemColorsM12302a.m12301c(z2, z5), AnimationSpecKt.m3258n(IronSourceConstants.REWARDED_VIDEO_DAILY_CAPPED, 0, null, 6, null), null, null, composer2, 48, 12)), TypographyKt.m13460c(NavigationRailTokens.f23647a.m14399l(), composer2, 6), function4, composer2, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m12330b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54);
            }
            composerMo14944y.mo14933n();
            MutableInteractionSource mutableInteractionSource116 = mutableInteractionSource2;
            Modifier modifierM5456b15 = SizeKt.m5456b(SelectableKt.m6835a(modifier3, z2, mutableInteractionSource3, null, z5, Role.m21687h(Role.INSTANCE.m21700g()), function0), 0.0f, f19116d, 1, null);
            float f18 = f19115c;
            Modifier modifierM5448A15 = SizeKt.m5448A(modifierM5456b15, f18, 0.0f, 2, null);
            MeasurePolicy measurePolicyM5080h15 = BoxKt.m5080h(Alignment.INSTANCE.m16913e(), true);
            iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d15 = composerMo14944y.mo14923d();
            Modifier modifierM16934e15 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5448A15);
            ComposeUiNode.Companion companion15 = ComposeUiNode.INSTANCE;
            function0M19969a = companion15.m19969a();
            Modifier modifier19 = modifier3;
            if (!(composerMo14944y.getApplier() instanceof Applier)) {
                ComposablesKt.m14893c();
            }
            composerMo14944y.mo14928i();
            if (composerMo14944y.getInserting()) {
                composerMo14944y.mo14915R(function0M19969a);
            } else {
                composerMo14944y.mo14924e();
            }
            composerM15873a = Updater.m15873a(composerMo14944y);
            Updater.m15877e(composerM15873a, measurePolicyM5080h15, companion15.m19971c());
            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d15, companion15.m19973e());
            function2M19970b = companion15.m19970b();
            if (composerM15873a.getInserting()) {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            } else {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            }
            Updater.m15877e(composerM15873a, modifierM16934e15, companion15.m19972d());
            BoxScopeInstance boxScopeInstance15 = BoxScopeInstance.f7298a;
            if (z2) {
                f3 = 1.0f;
            } else {
                f3 = 0.0f;
            }
            stateM3212d = AnimateAsStateKt.m3212d(f3, AnimationSpecKt.m3258n(IronSourceConstants.REWARDED_VIDEO_DAILY_CAPPED, 0, null, 6, null), 0.0f, null, null, composerMo14944y, 48, 28);
            Density density15 = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
            int iMo4391b15 = density15.mo4391b1(f18);
            navigationRailTokens = NavigationRailTokens.f23647a;
            jM17475a = OffsetKt.m17475a((iMo4391b15 - density15.mo4391b1(navigationRailTokens.m14392e())) / 2, 0.0f);
            Unit unit15 = Unit.f175455a;
            zMo14935p = composerMo14944y.mo14935p(mutableInteractionSource3) | composerMo14944y.mo14941v(jM17475a);
            objMo14909L = composerMo14944y.mo14909L();
            if (zMo14935p) {
                objMo14909L = new MappedInteractionSource(mutableInteractionSource3, jM17475a, null);
                composerMo14944y.mo14902E(objMo14909L);
            } else {
                objMo14909L = new MappedInteractionSource(mutableInteractionSource3, jM17475a, null);
                composerMo14944y.mo14902E(objMo14909L);
            }
            final MappedInteractionSource mappedInteractionSource15 = (MappedInteractionSource) objMo14909L;
            if (function4 != null) {
                composerMo14944y.mo14936q(585295320);
                shapeM12687e = ShapesKt.m12687e(navigationRailTokens.m14391d(), composerMo14944y, 6);
                composerMo14944y.mo14933n();
            } else {
                composerMo14944y.mo14936q(585379857);
                shapeM12687e = ShapesKt.m12687e(navigationRailTokens.m14401n(), composerMo14944y, 6);
                composerMo14944y.mo14933n();
            }
            ComposableLambda composableLambdaM16516e11115 = ComposableLambdaKt.m16516e(211026382, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$1$indicatorRipple$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m12324b(Composer composer2, int i17) {
                    if ((i17 & 3) == 2 && composer2.mo14921b()) {
                        composer2.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(211026382, i17, -1, "androidx.compose.material3.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:261)");
                    }
                    BoxKt.m5073a(IndicationKt.m4097b(ClipKt.m17131a(LayoutIdKt.m19667b(Modifier.INSTANCE, "indicatorRipple"), shapeM12687e), mappedInteractionSource15, RippleKt.m12530d(false, 0.0f, 0L, composer2, 0, 7)), composer2, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m12324b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54);
            ComposableLambda composableLambdaM16516e11116 = ComposableLambdaKt.m16516e(-1862011490, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$1$indicator$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m12322b(Composer composer2, int i17) {
                    if ((i17 & 3) == 2 && composer2.mo14921b()) {
                        composer2.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1862011490, i17, -1, "androidx.compose.material3.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:269)");
                    }
                    Modifier modifierM19667b = LayoutIdKt.m19667b(Modifier.INSTANCE, "indicator");
                    boolean zMo14935p3 = composer2.mo14935p(stateM3212d);
                    final State state = stateM3212d;
                    Object objMo14909L4 = composer2.mo14909L();
                    if (zMo14935p3 || objMo14909L4 == Composer.INSTANCE.m14946a()) {
                        objMo14909L4 = new Function1<GraphicsLayerScope, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$1$indicator$1$1$1
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12323b(GraphicsLayerScope graphicsLayerScope) {
                                graphicsLayerScope.mo17924c(((Number) state.getValue()).floatValue());
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m12323b((GraphicsLayerScope) obj);
                                return Unit.f175455a;
                            }
                        };
                        composer2.mo14902E(objMo14909L4);
                    }
                    BoxKt.m5073a(BackgroundKt.m3851a(GraphicsLayerModifierKt.m17909a(modifierM19667b, (Function1) objMo14909L4), navigationRailItemColorsM12302a.getSelectedIndicatorColor(), shapeM12687e), composer2, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m12322b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54);
            zMo14935p2 = composerMo14944y.mo14935p(stateM3212d);
            objMo14909L2 = composerMo14944y.mo14909L();
            if (zMo14935p2) {
                objMo14909L2 = new Function0<Float>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$1$2$1
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final Float invoke() {
                        return (Float) stateM3212d.getValue();
                    }
                };
                composerMo14944y.mo14902E(objMo14909L2);
            } else {
                objMo14909L2 = new Function0<Float>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$1$2$1
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final Float invoke() {
                        return (Float) stateM3212d.getValue();
                    }
                };
                composerMo14944y.mo14902E(objMo14909L2);
            }
            m12306c(composableLambdaM16516e11115, composableLambdaM16516e11116, composableLambdaM16516e11114, composableLambdaM16516e, z6, (Function0) objMo14909L2, composerMo14944y, (57344 & (i16 >> 6)) | 438);
            composerMo14944y.mo14926g();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            mutableInteractionSource4 = mutableInteractionSource116;
            modifier4 = modifier19;
            function5 = function4;
            z7 = z5;
            z8 = z6;
            navigationRailItemColors2 = navigationRailItemColorsM12302a;
        } else {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i6 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier;
                }
                if (i8 != 0) {
                    z5 = true;
                }
                if (i10 != 0) {
                    function4 = null;
                }
                if (i12 != 0) {
                    z6 = true;
                }
                if ((128 & i4) != 0) {
                    navigationRailItemColorsM12302a = NavigationRailItemDefaults.f19112a.m12302a(composerMo14944y, 6);
                    i5 &= -29360129;
                } else {
                    navigationRailItemColorsM12302a = navigationRailItemColors;
                }
                if (i14 != 0) {
                    i16 = i5;
                    mutableInteractionSource2 = null;
                } else {
                    mutableInteractionSource2 = mutableInteractionSource;
                    i16 = i5;
                }
            } else {
                if (i6 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier;
                }
                if (i8 != 0) {
                    z5 = true;
                }
                if (i10 != 0) {
                    function4 = null;
                }
                if (i12 != 0) {
                    z6 = true;
                }
                if ((128 & i4) != 0) {
                    navigationRailItemColorsM12302a = NavigationRailItemDefaults.f19112a.m12302a(composerMo14944y, 6);
                    i5 &= -29360129;
                } else {
                    navigationRailItemColorsM12302a = navigationRailItemColors;
                }
                if (i14 != 0) {
                    i16 = i5;
                    mutableInteractionSource2 = null;
                } else {
                    mutableInteractionSource2 = mutableInteractionSource;
                    i16 = i5;
                }
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-1533971045, i16, -1, "androidx.compose.material3.NavigationRailItem (NavigationRail.kt:181)");
            }
            composerMo14944y.mo14936q(-782588008);
            if (mutableInteractionSource2 == null) {
                objMo14909L3 = composerMo14944y.mo14909L();
                if (objMo14909L3 == Composer.INSTANCE.m14946a()) {
                    objMo14909L3 = InteractionSourceKt.m4968a();
                    composerMo14944y.mo14902E(objMo14909L3);
                }
                mutableInteractionSource3 = (MutableInteractionSource) objMo14909L3;
            } else {
                mutableInteractionSource3 = mutableInteractionSource2;
            }
            composerMo14944y.mo14933n();
            final NavigationRailItemColors navigationRailItemColors115 = navigationRailItemColorsM12302a;
            final boolean z1119 = z5;
            final Function2 function111 = function4;
            final boolean z11110 = z6;
            ComposableLambda composableLambdaM16516e11117 = ComposableLambdaKt.m16516e(-1023357515, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$styledIcon$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: c */
                private static final long m12326c(State state) {
                    return ((Color) state.getValue()).getValue();
                }

                /* JADX INFO: renamed from: b */
                public final void m12327b(Composer composer2, int i17) {
                    if ((i17 & 3) == 2 && composer2.mo14921b()) {
                        composer2.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1023357515, i17, -1, "androidx.compose.material3.NavigationRailItem.<anonymous> (NavigationRail.kt:186)");
                    }
                    State stateM3128a = SingleValueAnimationKt.m3128a(navigationRailItemColors115.m12300b(z2, z1119), AnimationSpecKt.m3258n(IronSourceConstants.REWARDED_VIDEO_DAILY_CAPPED, 0, null, 6, null), null, null, composer2, 48, 12);
                    Modifier modifierM21745a = (function111 == null || !(z11110 || z2)) ? Modifier.INSTANCE : SemanticsModifierKt.m21745a(Modifier.INSTANCE, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$styledIcon$1.1
                        /* JADX INFO: renamed from: b */
                        public final void m12328b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m12328b((SemanticsPropertyReceiver) obj);
                            return Unit.f175455a;
                        }
                    });
                    Function2 function112 = function2;
                    MeasurePolicy measurePolicyM5080h16 = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                    int iM14891a2 = ComposablesKt.m14891a(composer2, 0);
                    CompositionLocalMap compositionLocalMapMo14923d16 = composer2.mo14923d();
                    Modifier modifierM16934e16 = ComposedModifierKt.m16934e(composer2, modifierM21745a);
                    ComposeUiNode.Companion companion16 = ComposeUiNode.INSTANCE;
                    Function0 function0M19969a2 = companion16.m19969a();
                    if (!(composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.m14893c();
                    }
                    composer2.mo14928i();
                    if (composer2.getInserting()) {
                        composer2.mo14915R(function0M19969a2);
                    } else {
                        composer2.mo14924e();
                    }
                    Composer composerM15873a2 = Updater.m15873a(composer2);
                    Updater.m15877e(composerM15873a2, measurePolicyM5080h16, companion16.m19971c());
                    Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d16, companion16.m19973e());
                    Function2 function2M19970b2 = companion16.m19970b();
                    if (composerM15873a2.getInserting() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                        composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                        composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                    }
                    Updater.m15877e(composerM15873a2, modifierM16934e16, companion16.m19972d());
                    BoxScopeInstance boxScopeInstance16 = BoxScopeInstance.f7298a;
                    CompositionLocalKt.m15169b(ContentColorKt.m11360a().m15383d(Color.m17822h(m12326c(stateM3128a))), function112, composer2, ProvidedValue.f24868i);
                    composer2.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m12327b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54);
            composerMo14944y.mo14936q(-782561860);
            if (function4 == null) {
                composableLambdaM16516e = null;
            } else {
                composableLambdaM16516e = ComposableLambdaKt.m16516e(-105269599, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$styledLabel$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: c */
                    private static final long m12329c(State state) {
                        return ((Color) state.getValue()).getValue();
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12330b(Composer composer2, int i17) {
                        if ((i17 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-105269599, i17, -1, "androidx.compose.material3.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:201)");
                        }
                        ProvideContentColorTextStyleKt.m13848a(m12329c(SingleValueAnimationKt.m3128a(navigationRailItemColorsM12302a.m12301c(z2, z5), AnimationSpecKt.m3258n(IronSourceConstants.REWARDED_VIDEO_DAILY_CAPPED, 0, null, 6, null), null, null, composer2, 48, 12)), TypographyKt.m13460c(NavigationRailTokens.f23647a.m14399l(), composer2, 6), function4, composer2, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m12330b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54);
            }
            composerMo14944y.mo14933n();
            MutableInteractionSource mutableInteractionSource117 = mutableInteractionSource2;
            Modifier modifierM5456b16 = SizeKt.m5456b(SelectableKt.m6835a(modifier3, z2, mutableInteractionSource3, null, z5, Role.m21687h(Role.INSTANCE.m21700g()), function0), 0.0f, f19116d, 1, null);
            float f19 = f19115c;
            Modifier modifierM5448A16 = SizeKt.m5448A(modifierM5456b16, f19, 0.0f, 2, null);
            MeasurePolicy measurePolicyM5080h16 = BoxKt.m5080h(Alignment.INSTANCE.m16913e(), true);
            iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d16 = composerMo14944y.mo14923d();
            Modifier modifierM16934e16 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5448A16);
            ComposeUiNode.Companion companion16 = ComposeUiNode.INSTANCE;
            function0M19969a = companion16.m19969a();
            Modifier modifier110 = modifier3;
            if (!(composerMo14944y.getApplier() instanceof Applier)) {
                ComposablesKt.m14893c();
            }
            composerMo14944y.mo14928i();
            if (composerMo14944y.getInserting()) {
                composerMo14944y.mo14915R(function0M19969a);
            } else {
                composerMo14944y.mo14924e();
            }
            composerM15873a = Updater.m15873a(composerMo14944y);
            Updater.m15877e(composerM15873a, measurePolicyM5080h16, companion16.m19971c());
            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d16, companion16.m19973e());
            function2M19970b = companion16.m19970b();
            if (composerM15873a.getInserting()) {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            } else {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            }
            Updater.m15877e(composerM15873a, modifierM16934e16, companion16.m19972d());
            BoxScopeInstance boxScopeInstance16 = BoxScopeInstance.f7298a;
            if (z2) {
                f3 = 1.0f;
            } else {
                f3 = 0.0f;
            }
            stateM3212d = AnimateAsStateKt.m3212d(f3, AnimationSpecKt.m3258n(IronSourceConstants.REWARDED_VIDEO_DAILY_CAPPED, 0, null, 6, null), 0.0f, null, null, composerMo14944y, 48, 28);
            Density density16 = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
            int iMo4391b16 = density16.mo4391b1(f19);
            navigationRailTokens = NavigationRailTokens.f23647a;
            jM17475a = OffsetKt.m17475a((iMo4391b16 - density16.mo4391b1(navigationRailTokens.m14392e())) / 2, 0.0f);
            Unit unit16 = Unit.f175455a;
            zMo14935p = composerMo14944y.mo14935p(mutableInteractionSource3) | composerMo14944y.mo14941v(jM17475a);
            objMo14909L = composerMo14944y.mo14909L();
            if (zMo14935p) {
                objMo14909L = new MappedInteractionSource(mutableInteractionSource3, jM17475a, null);
                composerMo14944y.mo14902E(objMo14909L);
            } else {
                objMo14909L = new MappedInteractionSource(mutableInteractionSource3, jM17475a, null);
                composerMo14944y.mo14902E(objMo14909L);
            }
            final MappedInteractionSource mappedInteractionSource16 = (MappedInteractionSource) objMo14909L;
            if (function4 != null) {
                composerMo14944y.mo14936q(585295320);
                shapeM12687e = ShapesKt.m12687e(navigationRailTokens.m14391d(), composerMo14944y, 6);
                composerMo14944y.mo14933n();
            } else {
                composerMo14944y.mo14936q(585379857);
                shapeM12687e = ShapesKt.m12687e(navigationRailTokens.m14401n(), composerMo14944y, 6);
                composerMo14944y.mo14933n();
            }
            ComposableLambda composableLambdaM16516e11118 = ComposableLambdaKt.m16516e(211026382, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$1$indicatorRipple$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m12324b(Composer composer2, int i17) {
                    if ((i17 & 3) == 2 && composer2.mo14921b()) {
                        composer2.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(211026382, i17, -1, "androidx.compose.material3.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:261)");
                    }
                    BoxKt.m5073a(IndicationKt.m4097b(ClipKt.m17131a(LayoutIdKt.m19667b(Modifier.INSTANCE, "indicatorRipple"), shapeM12687e), mappedInteractionSource16, RippleKt.m12530d(false, 0.0f, 0L, composer2, 0, 7)), composer2, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m12324b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54);
            ComposableLambda composableLambdaM16516e11119 = ComposableLambdaKt.m16516e(-1862011490, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$1$indicator$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m12322b(Composer composer2, int i17) {
                    if ((i17 & 3) == 2 && composer2.mo14921b()) {
                        composer2.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1862011490, i17, -1, "androidx.compose.material3.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:269)");
                    }
                    Modifier modifierM19667b = LayoutIdKt.m19667b(Modifier.INSTANCE, "indicator");
                    boolean zMo14935p3 = composer2.mo14935p(stateM3212d);
                    final State state = stateM3212d;
                    Object objMo14909L4 = composer2.mo14909L();
                    if (zMo14935p3 || objMo14909L4 == Composer.INSTANCE.m14946a()) {
                        objMo14909L4 = new Function1<GraphicsLayerScope, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$1$indicator$1$1$1
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12323b(GraphicsLayerScope graphicsLayerScope) {
                                graphicsLayerScope.mo17924c(((Number) state.getValue()).floatValue());
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m12323b((GraphicsLayerScope) obj);
                                return Unit.f175455a;
                            }
                        };
                        composer2.mo14902E(objMo14909L4);
                    }
                    BoxKt.m5073a(BackgroundKt.m3851a(GraphicsLayerModifierKt.m17909a(modifierM19667b, (Function1) objMo14909L4), navigationRailItemColorsM12302a.getSelectedIndicatorColor(), shapeM12687e), composer2, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m12322b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54);
            zMo14935p2 = composerMo14944y.mo14935p(stateM3212d);
            objMo14909L2 = composerMo14944y.mo14909L();
            if (zMo14935p2) {
                objMo14909L2 = new Function0<Float>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$1$2$1
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final Float invoke() {
                        return (Float) stateM3212d.getValue();
                    }
                };
                composerMo14944y.mo14902E(objMo14909L2);
            } else {
                objMo14909L2 = new Function0<Float>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$1$2$1
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final Float invoke() {
                        return (Float) stateM3212d.getValue();
                    }
                };
                composerMo14944y.mo14902E(objMo14909L2);
            }
            m12306c(composableLambdaM16516e11118, composableLambdaM16516e11119, composableLambdaM16516e11117, composableLambdaM16516e, z6, (Function0) objMo14909L2, composerMo14944y, (57344 & (i16 >> 6)) | 438);
            composerMo14944y.mo14926g();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            mutableInteractionSource4 = mutableInteractionSource117;
            modifier4 = modifier110;
            function5 = function4;
            z7 = z5;
            z8 = z6;
            navigationRailItemColors2 = navigationRailItemColorsM12302a;
        }
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            final NavigationRailItemColors navigationRailItemColors116 = navigationRailItemColors2;
            final MutableInteractionSource mutableInteractionSource118 = mutableInteractionSource4;
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m12325b(Composer composer2, int i17) {
                    NavigationRailKt.m12305b(z2, function0, function2, modifier4, z7, function5, z8, navigationRailItemColors116, mutableInteractionSource118, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m12325b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final void m12306c(final Function2 function2, final Function2 function3, final Function2 function4, final Function2 function5, final boolean z2, final Function0 function0, Composer composer, final int i3) {
        int i4;
        int i5;
        boolean z3;
        Composer composerMo14944y = composer.mo14944y(1498399348);
        if ((i3 & 6) == 0) {
            i4 = (composerMo14944y.mo14911N(function2) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= composerMo14944y.mo14911N(function3) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= composerMo14944y.mo14911N(function4) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i4 |= composerMo14944y.mo14911N(function5) ? C13781a.f101803n : 1024;
        }
        if ((i3 & 24576) == 0) {
            i4 |= composerMo14944y.mo14938s(z2) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i3) == 0) {
            i4 |= composerMo14944y.mo14911N(function0) ? 131072 : 65536;
        }
        if ((74899 & i4) == 74898 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
        } else {
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(1498399348, i4, -1, "androidx.compose.material3.NavigationRailItemLayout (NavigationRail.kt:514)");
            }
            int i6 = 458752 & i4;
            int i7 = 57344 & i4;
            boolean z4 = ((i4 & 7168) == 2048) | (i6 == 131072) | (i7 == 16384);
            Object objMo14909L = composerMo14944y.mo14909L();
            if (z4 || objMo14909L == Composer.INSTANCE.m14946a()) {
                objMo14909L = new MeasurePolicy() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItemLayout$2$1
                    @Override // androidx.compose.p005ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: a */
                    public final MeasureResult mo2693a(MeasureScope measureScope, List list, long j3) {
                        Object obj;
                        Placeable placeableMo19637f0;
                        float fFloatValue = ((Number) function0.invoke()).floatValue();
                        long jM23510d = Constraints.m23510d(j3, 0, 0, 0, 0, 10, null);
                        int size = list.size();
                        for (int i8 = 0; i8 < size; i8++) {
                            Measurable measurable = (Measurable) list.get(i8);
                            if (Intrinsics.m151739e(LayoutIdKt.m19666a(measurable), "icon")) {
                                Placeable placeableMo19637f1 = measurable.mo19637f0(jM23510d);
                                float f3 = 2;
                                int width = placeableMo19637f1.getWidth() + measureScope.mo4391b1(C1840Dp.m23553h(NavigationRailKt.f19118f * f3));
                                int iD = MathKt.m151831d(width * fFloatValue);
                                int height = placeableMo19637f1.getHeight() + measureScope.mo4391b1(C1840Dp.m23553h((function5 == null ? NavigationRailKt.f19120h : NavigationRailKt.f19119g) * f3));
                                int size2 = list.size();
                                for (int i9 = 0; i9 < size2; i9++) {
                                    Measurable measurable2 = (Measurable) list.get(i9);
                                    if (Intrinsics.m151739e(LayoutIdKt.m19666a(measurable2), "indicatorRipple")) {
                                        Placeable placeableMo19637f2 = measurable2.mo19637f0(Constraints.INSTANCE.m23527c(width, height));
                                        int size3 = list.size();
                                        int i10 = 0;
                                        while (true) {
                                            if (i10 >= size3) {
                                                obj = null;
                                                break;
                                            }
                                            obj = list.get(i10);
                                            if (Intrinsics.m151739e(LayoutIdKt.m19666a((Measurable) obj), "indicator")) {
                                                break;
                                            }
                                            i10++;
                                        }
                                        Measurable measurable3 = (Measurable) obj;
                                        Placeable placeableMo19637f3 = measurable3 != null ? measurable3.mo19637f0(Constraints.INSTANCE.m23527c(iD, height)) : null;
                                        if (function5 != null) {
                                            int size4 = list.size();
                                            int i11 = 0;
                                            while (true) {
                                                if (i11 >= size4) {
                                                    throw new NoSuchElementException("Collection contains no element matching the predicate.");
                                                }
                                                Measurable measurable4 = (Measurable) list.get(i11);
                                                if (Intrinsics.m151739e(LayoutIdKt.m19666a(measurable4), "label")) {
                                                    placeableMo19637f0 = measurable4.mo19637f0(jM23510d);
                                                    break;
                                                }
                                                i11++;
                                            }
                                        } else {
                                            placeableMo19637f0 = null;
                                        }
                                        if (function5 == null) {
                                            return NavigationRailKt.m12317n(measureScope, placeableMo19637f1, placeableMo19637f2, placeableMo19637f3, j3);
                                        }
                                        Intrinsics.m151741g(placeableMo19637f0);
                                        return NavigationRailKt.m12318o(measureScope, placeableMo19637f0, placeableMo19637f1, placeableMo19637f2, placeableMo19637f3, j3, z2, fFloatValue);
                                    }
                                }
                                throw new NoSuchElementException("Collection contains no element matching the predicate.");
                            }
                        }
                        throw new NoSuchElementException("Collection contains no element matching the predicate.");
                    }

                    @Override // androidx.compose.p005ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: b */
                    public /* synthetic */ int mo2694b(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i8) {
                        return AbstractC1625c.m19868c(this, intrinsicMeasureScope, list, i8);
                    }

                    @Override // androidx.compose.p005ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: c */
                    public /* synthetic */ int mo2695c(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i8) {
                        return AbstractC1625c.m19869d(this, intrinsicMeasureScope, list, i8);
                    }

                    @Override // androidx.compose.p005ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: d */
                    public /* synthetic */ int mo2696d(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i8) {
                        return AbstractC1625c.m19866a(this, intrinsicMeasureScope, list, i8);
                    }

                    @Override // androidx.compose.p005ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: g */
                    public /* synthetic */ int mo2698g(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i8) {
                        return AbstractC1625c.m19867b(this, intrinsicMeasureScope, list, i8);
                    }
                };
                composerMo14944y.mo14902E(objMo14909L);
            }
            MeasurePolicy measurePolicy = (MeasurePolicy) objMo14909L;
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
            Updater.m15877e(composerM15873a, measurePolicy, companion2.m19971c());
            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion2.m19973e());
            Function2 function2M19970b = companion2.m19970b();
            if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            }
            Updater.m15877e(composerM15873a, modifierM16934e, companion2.m19972d());
            function2.invoke(composerMo14944y, Integer.valueOf(i4 & 14));
            function3.invoke(composerMo14944y, Integer.valueOf((i4 >> 3) & 14));
            Modifier modifierM19667b = LayoutIdKt.m19667b(companion, "icon");
            Alignment.Companion companion3 = Alignment.INSTANCE;
            MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(companion3.m16923o(), false);
            int iM14891a2 = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d2 = composerMo14944y.mo14923d();
            Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composerMo14944y, modifierM19667b);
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
            function4.invoke(composerMo14944y, Integer.valueOf((i4 >> 6) & 14));
            composerMo14944y.mo14926g();
            composerMo14944y.mo14936q(2145400941);
            if (function5 != null) {
                Modifier modifierM19667b2 = LayoutIdKt.m19667b(companion, "label");
                if (i7 == 16384) {
                    i5 = 131072;
                    z3 = true;
                } else {
                    i5 = 131072;
                    z3 = false;
                }
                boolean z5 = z3 | (i6 == i5);
                Object objMo14909L2 = composerMo14944y.mo14909L();
                if (z5 || objMo14909L2 == Composer.INSTANCE.m14946a()) {
                    objMo14909L2 = new Function1<GraphicsLayerScope, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItemLayout$1$2$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12331b(GraphicsLayerScope graphicsLayerScope) {
                            graphicsLayerScope.mo17924c(z2 ? 1.0f : ((Number) function0.invoke()).floatValue());
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m12331b((GraphicsLayerScope) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                Modifier modifierM17909a = GraphicsLayerModifierKt.m17909a(modifierM19667b2, (Function1) objMo14909L2);
                MeasurePolicy measurePolicyM5080h2 = BoxKt.m5080h(companion3.m16923o(), false);
                int iM14891a3 = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d3 = composerMo14944y.mo14923d();
                Modifier modifierM16934e3 = ComposedModifierKt.m16934e(composerMo14944y, modifierM17909a);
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
                function5.invoke(composerMo14944y, Integer.valueOf((i4 >> 9) & 14));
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
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItemLayout$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m12332b(Composer composer2, int i8) {
                    NavigationRailKt.m12306c(function2, function3, function4, function5, z2, function0, composer2, RecomposeScopeImplKt.m15433a(i3 | 1));
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m12332b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: renamed from: k */
    public static final float m12314k() {
        return f19116d;
    }

    /* JADX INFO: renamed from: l */
    public static final float m12315l() {
        return f19115c;
    }

    /* JADX INFO: renamed from: m */
    public static final float m12316m() {
        return f19113a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public static final MeasureResult m12317n(MeasureScope measureScope, final Placeable placeable, final Placeable placeable2, final Placeable placeable3, long j3) {
        final int iM23538i = ConstraintsKt.m23538i(j3, Math.max(placeable.getWidth(), Math.max(placeable2.getWidth(), placeable3 != null ? placeable3.getWidth() : 0)));
        final int iM23537h = ConstraintsKt.m23537h(j3, measureScope.mo4391b1(f19116d));
        final int width = (iM23538i - placeable.getWidth()) / 2;
        final int height = (iM23537h - placeable.getHeight()) / 2;
        final int width2 = (iM23538i - placeable2.getWidth()) / 2;
        final int height2 = (iM23537h - placeable2.getHeight()) / 2;
        return AbstractC1627e.m19872b(measureScope, iM23538i, iM23537h, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$placeIcon$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m12333b(Placeable.PlacementScope placementScope) {
                Placeable placeable4 = placeable3;
                if (placeable4 != null) {
                    Placeable.PlacementScope.m19800m(placementScope, placeable4, (iM23538i - placeable4.getWidth()) / 2, (iM23537h - placeable4.getHeight()) / 2, 0.0f, 4, null);
                }
                Placeable.PlacementScope.m19800m(placementScope, placeable, width, height, 0.0f, 4, null);
                Placeable.PlacementScope.m19800m(placementScope, placeable2, width2, height2, 0.0f, 4, null);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m12333b((Placeable.PlacementScope) obj);
                return Unit.f175455a;
            }
        }, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public static final MeasureResult m12318o(final MeasureScope measureScope, final Placeable placeable, final Placeable placeable2, final Placeable placeable3, final Placeable placeable4, long j3, final boolean z2, final float f3) {
        float height = placeable2.getHeight();
        float f4 = f19119g;
        float fMo4383D1 = height + measureScope.mo4383D1(f4);
        float f5 = f19117e;
        float fMo4383D2 = fMo4383D1 + measureScope.mo4383D1(f5) + placeable.getHeight();
        float f6 = 2;
        final float fC = RangesKt.m151902c((Constraints.m23519m(j3) - fMo4383D2) / f6, measureScope.mo4383D1(f4));
        float f7 = fMo4383D2 + (fC * f6);
        final float height2 = ((z2 ? fC : (f7 - placeable2.getHeight()) / f6) - fC) * (1 - f3);
        final float height3 = placeable2.getHeight() + fC + measureScope.mo4383D1(f4) + measureScope.mo4383D1(f5);
        final int iM23538i = ConstraintsKt.m23538i(j3, Math.max(placeable2.getWidth(), Math.max(placeable.getWidth(), placeable4 != null ? placeable4.getWidth() : 0)));
        final int width = (iM23538i - placeable.getWidth()) / 2;
        final int width2 = (iM23538i - placeable2.getWidth()) / 2;
        final int width3 = (iM23538i - placeable3.getWidth()) / 2;
        final float fMo4383D3 = fC - measureScope.mo4383D1(f4);
        return AbstractC1627e.m19872b(measureScope, iM23538i, MathKt.m151831d(f7), null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.material3.NavigationRailKt$placeLabelAndIcon$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m12334b(Placeable.PlacementScope placementScope) {
                Placeable placeable5 = placeable4;
                if (placeable5 != null) {
                    int i3 = iM23538i;
                    float f8 = fC;
                    MeasureScope measureScope2 = measureScope;
                    Placeable.PlacementScope.m19800m(placementScope, placeable5, (i3 - placeable5.getWidth()) / 2, MathKt.m151831d((f8 - measureScope2.mo4383D1(NavigationRailKt.f19119g)) + height2), 0.0f, 4, null);
                }
                if (z2 || f3 != 0.0f) {
                    Placeable.PlacementScope.m19800m(placementScope, placeable, width, MathKt.m151831d(height3 + height2), 0.0f, 4, null);
                }
                Placeable.PlacementScope.m19800m(placementScope, placeable2, width2, MathKt.m151831d(fC + height2), 0.0f, 4, null);
                Placeable.PlacementScope.m19800m(placementScope, placeable3, width3, MathKt.m151831d(fMo4383D3 + height2), 0.0f, 4, null);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m12334b((Placeable.PlacementScope) obj);
                return Unit.f175455a;
            }
        }, 4, null);
    }
}
