package androidx.compose.material3;

import androidx.compose.animation.SingleValueAnimationKt;
import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.IndicationKt;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.AbstractC0724e;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.foundation.layout.WindowInsetsPaddingKt;
import androidx.compose.foundation.selection.SelectableGroupKt;
import androidx.compose.foundation.selection.SelectableKt;
import androidx.compose.material3.internal.MappedInteractionSource;
import androidx.compose.material3.internal.ProvideContentColorTextStyleKt;
import androidx.compose.material3.tokens.NavigationBarTokens;
import androidx.compose.p005ui.Alignment;
import androidx.compose.p005ui.ComposedModifierKt;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.draw.ClipKt;
import androidx.compose.p005ui.geometry.OffsetKt;
import androidx.compose.p005ui.graphics.Color;
import androidx.compose.p005ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.p005ui.graphics.GraphicsLayerScope;
import androidx.compose.p005ui.layout.AbstractC1625c;
import androidx.compose.p005ui.layout.AbstractC1627e;
import androidx.compose.p005ui.layout.IntrinsicMeasureScope;
import androidx.compose.p005ui.layout.LayoutIdKt;
import androidx.compose.p005ui.layout.Measurable;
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
import androidx.compose.p005ui.unit.C1840Dp;
import androidx.compose.p005ui.unit.Constraints;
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
import com.json.C13832nb;
import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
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
@Metadata(m150670d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\b\n\u0002\b\u0002\u001ab\u0010\u000f\u001a\u00020\u000b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\u001c\u0010\u000e\u001a\u0018\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t¢\u0006\u0002\b\f¢\u0006\u0002\b\rH\u0007ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0087\u0001\u0010\u001d\u001a\u00020\u000b*\u00020\n2\u0006\u0010\u0012\u001a\u00020\u00112\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00132\u0011\u0010\u0015\u001a\r\u0012\u0004\u0012\u00020\u000b0\u0013¢\u0006\u0002\b\f2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0016\u001a\u00020\u00112\u0015\b\u0002\u0010\u0017\u001a\u000f\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0013¢\u0006\u0002\b\f2\b\b\u0002\u0010\u0018\u001a\u00020\u00112\b\b\u0002\u0010\u001a\u001a\u00020\u00192\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0007¢\u0006\u0004\b\u001d\u0010\u001e\u001as\u0010#\u001a\u00020\u000b2\u0011\u0010\u001f\u001a\r\u0012\u0004\u0012\u00020\u000b0\u0013¢\u0006\u0002\b\f2\u0011\u0010 \u001a\r\u0012\u0004\u0012\u00020\u000b0\u0013¢\u0006\u0002\b\f2\u0011\u0010\u0015\u001a\r\u0012\u0004\u0012\u00020\u000b0\u0013¢\u0006\u0002\b\f2\u0013\u0010\u0017\u001a\u000f\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0013¢\u0006\u0002\b\f2\u0006\u0010\u0018\u001a\u00020\u00112\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0\u0013H\u0003¢\u0006\u0004\b#\u0010$\u001a8\u0010-\u001a\u00020,*\u00020%2\u0006\u0010'\u001a\u00020&2\u0006\u0010(\u001a\u00020&2\b\u0010)\u001a\u0004\u0018\u00010&2\u0006\u0010+\u001a\u00020*H\u0002ø\u0001\u0000¢\u0006\u0004\b-\u0010.\u001aP\u00100\u001a\u00020,*\u00020%2\u0006\u0010/\u001a\u00020&2\u0006\u0010'\u001a\u00020&2\u0006\u0010(\u001a\u00020&2\b\u0010)\u001a\u0004\u0018\u00010&2\u0006\u0010+\u001a\u00020*2\u0006\u0010\u0018\u001a\u00020\u00112\u0006\u0010\"\u001a\u00020!H\u0002ø\u0001\u0000¢\u0006\u0004\b0\u00101\"\u0014\u00103\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u00102\"\u001a\u00106\u001a\u00020\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001d\u00102\u001a\u0004\b4\u00105\"\u001a\u00109\u001a\u00020\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b7\u00102\u001a\u0004\b8\u00105\"\u0014\u0010;\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u00102\"\u001a\u0010=\u001a\u00020\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b#\u00102\u001a\u0004\b<\u00105\"\u0014\u0010?\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u00102\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006D²\u0006\f\u0010@\u001a\u00020\u00028\nX\u008a\u0084\u0002²\u0006\f\u0010A\u001a\u00020\u00028\nX\u008a\u0084\u0002²\u0006\u000e\u0010C\u001a\u00020B8\n@\nX\u008a\u008e\u0002"}, m150671d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Landroidx/compose/ui/graphics/Color;", "containerColor", "contentColor", "Landroidx/compose/ui/unit/Dp;", "tonalElevation", "Landroidx/compose/foundation/layout/WindowInsets;", "windowInsets", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/RowScope;", "", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "content", "a", "(Landroidx/compose/ui/Modifier;JJFLandroidx/compose/foundation/layout/WindowInsets;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "", "selected", "Lkotlin/Function0;", "onClick", "icon", "enabled", "label", "alwaysShowLabel", "Landroidx/compose/material3/NavigationBarItemColors;", "colors", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "interactionSource", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/foundation/layout/RowScope;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/Modifier;ZLkotlin/jvm/functions/Function2;ZLandroidx/compose/material3/NavigationBarItemColors;Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/runtime/Composer;II)V", "indicatorRipple", "indicator", "", "animationProgress", "e", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/ui/layout/MeasureScope;", "Landroidx/compose/ui/layout/Placeable;", "iconPlaceable", "indicatorRipplePlaceable", "indicatorPlaceable", "Landroidx/compose/ui/unit/Constraints;", "constraints", "Landroidx/compose/ui/layout/MeasureResult;", C13832nb.f102296q, "(Landroidx/compose/ui/layout/MeasureScope;Landroidx/compose/ui/layout/Placeable;Landroidx/compose/ui/layout/Placeable;Landroidx/compose/ui/layout/Placeable;J)Landroidx/compose/ui/layout/MeasureResult;", "labelPlaceable", "o", "(Landroidx/compose/ui/layout/MeasureScope;Landroidx/compose/ui/layout/Placeable;Landroidx/compose/ui/layout/Placeable;Landroidx/compose/ui/layout/Placeable;Landroidx/compose/ui/layout/Placeable;JZF)Landroidx/compose/ui/layout/MeasureResult;", "F", "NavigationBarHeight", "m", "()F", "NavigationBarItemHorizontalPadding", "c", "getNavigationBarIndicatorToLabelPadding", "NavigationBarIndicatorToLabelPadding", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "IndicatorHorizontalPadding", "l", "IndicatorVerticalPadding", "f", "IndicatorVerticalOffset", "iconColor", "textColor", "", "itemWidth", "material3_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class NavigationBarKt {

    /* JADX INFO: renamed from: a */
    private static final float f18712a;

    /* JADX INFO: renamed from: b */
    private static final float f18713b;

    /* JADX INFO: renamed from: c */
    private static final float f18714c;

    /* JADX INFO: renamed from: d */
    private static final float f18715d;

    /* JADX INFO: renamed from: e */
    private static final float f18716e;

    /* JADX INFO: renamed from: f */
    private static final float f18717f;

    static {
        NavigationBarTokens navigationBarTokens = NavigationBarTokens.f23577a;
        f18712a = navigationBarTokens.m14371h();
        f18713b = C1840Dp.m23553h(8);
        f18714c = C1840Dp.m23553h(4);
        float f3 = 2;
        f18715d = C1840Dp.m23553h(C1840Dp.m23553h(navigationBarTokens.m14368e() - navigationBarTokens.m14372i()) / f3);
        f18716e = C1840Dp.m23553h(C1840Dp.m23553h(navigationBarTokens.m14366c() - navigationBarTokens.m14372i()) / f3);
        f18717f = C1840Dp.m23553h(12);
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0123  */
    /* JADX WARN: Code duplicated, block: B:105:0x0136  */
    /* JADX WARN: Code duplicated, block: B:108:0x0176  */
    /* JADX WARN: Code duplicated, block: B:112:0x0181  */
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
      0x00ea: PHI (r2v5 androidx.compose.ui.Modifier) = (r2v2 androidx.compose.ui.Modifier), (r2v9 androidx.compose.ui.Modifier) binds: [B:101:0x0121, B:86:0x00e9] A[DONT_GENERATE, DONT_INLINE]
      0x00ea: PHI (r4v20 int) = (r4v15 int), (r4v23 int) binds: [B:101:0x0121, B:86:0x00e9] A[DONT_GENERATE, DONT_INLINE]
      0x00ea: PHI (r5v6 long) = (r5v3 long), (r5v2 long) binds: [B:101:0x0121, B:86:0x00e9] A[DONT_GENERATE, DONT_INLINE]
      0x00ea: PHI (r10v11 long) = (r10v2 long), (r10v1 long) binds: [B:101:0x0121, B:86:0x00e9] A[DONT_GENERATE, DONT_INLINE]
      0x00ea: PHI (r12v8 float) = (r12v3 float), (r12v2 float) binds: [B:101:0x0121, B:86:0x00e9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:89:0x00f2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:90:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:91:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:94:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:97:0x0109  */
    /* JADX WARN: Code duplicated, block: B:99:0x0118  */
    /* JADX INFO: renamed from: a */
    public static final void m12151a(Modifier modifier, long j3, long j4, float f3, WindowInsets windowInsets, final Function3 function3, Composer composer, final int i3, final int i4) {
        Modifier modifier2;
        int i5;
        long jM12143a;
        long jM11246b;
        float fM12144b;
        WindowInsets windowInsets2;
        int i6;
        Modifier modifier3;
        final WindowInsets windowInsetsM12145c;
        float f4;
        int i7;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        int i8;
        Composer composerMo14944y = composer.mo14944y(1596802123);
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
                jM12143a = j3;
                int i10 = composerMo14944y.mo14941v(jM12143a) ? 32 : 16;
                i5 |= i10;
            } else {
                jM12143a = j3;
            }
            i5 |= i10;
        } else {
            jM12143a = j3;
        }
        if ((i3 & 384) == 0) {
            jM11246b = j4;
            i5 |= ((i4 & 4) == 0 && composerMo14944y.mo14941v(jM11246b)) ? 256 : 128;
        } else {
            jM11246b = j4;
        }
        int i11 = i4 & 8;
        if (i11 == 0) {
            if ((i3 & 3072) == 0) {
                fM12144b = f3;
                i5 |= composerMo14944y.mo14939t(fM12144b) ? C13781a.f101803n : 1024;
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
                if (composerMo14944y.mo14911N(function3)) {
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
                        jM12143a = NavigationBarDefaults.f18702a.m12143a(composerMo14944y, 6);
                        i5 &= -113;
                    }
                    if ((i4 & 4) != 0) {
                        jM11246b = ColorSchemeKt.m11246b(MaterialTheme.f18408a.m12007a(composerMo14944y, 6), jM12143a);
                        i5 &= -897;
                    }
                    if (i11 != 0) {
                        fM12144b = NavigationBarDefaults.f18702a.m12144b();
                    }
                    if ((i4 & 16) != 0) {
                        i5 &= -57345;
                        windowInsetsM12145c = NavigationBarDefaults.f18702a.m12145c(composerMo14944y, 6);
                        f4 = fM12144b;
                    }
                    long j5 = jM11246b;
                    i7 = i5;
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1596802123, i7, -1, "androidx.compose.material3.NavigationBar (NavigationBar.kt:116)");
                    }
                    int i12 = (i7 & 14) | 12582912;
                    int i13 = i7 << 3;
                    int i14 = i12 | (i13 & 896) | (i13 & 7168) | (i13 & 57344);
                    WindowInsets windowInsets3 = windowInsetsM12145c;
                    SurfaceKt.m12940a(modifier3, null, jM12143a, j5, f4, 0.0f, null, ComposableLambdaKt.m16516e(105663120, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBar$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12166b(Composer composer2, int i15) {
                            if ((i15 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(105663120, i15, -1, "androidx.compose.material3.NavigationBar.<anonymous> (NavigationBar.kt:123)");
                            }
                            Modifier modifierM6833a = SelectableGroupKt.m6833a(SizeKt.m5456b(WindowInsetsPaddingKt.m5579d(SizeKt.m5462h(Modifier.INSTANCE, 0.0f, 1, null), windowInsetsM12145c), 0.0f, NavigationBarKt.f18712a, 1, null));
                            Arrangement.HorizontalOrVertical horizontalOrVerticalM5034o = Arrangement.f7231a.m5034o(NavigationBarKt.m12163m());
                            Alignment.Vertical verticalM16917i = Alignment.INSTANCE.m16917i();
                            Function3 function4 = function3;
                            MeasurePolicy measurePolicyM5432b = RowKt.m5432b(horizontalOrVerticalM5034o, verticalM16917i, composer2, 54);
                            int iM14891a = ComposablesKt.m14891a(composer2, 0);
                            CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                            Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM6833a);
                            ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                            Function0 function0M19969a = companion.m19969a();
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
                            Updater.m15877e(composerM15873a, measurePolicyM5432b, companion.m19971c());
                            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion.m19973e());
                            Function2 function2M19970b = companion.m19970b();
                            if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                            }
                            Updater.m15877e(composerM15873a, modifierM16934e, companion.m19972d());
                            function4.invoke(RowScopeInstance.f7721a, composer2, 6);
                            composer2.mo14926g();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12166b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, i14, 98);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    windowInsets2 = windowInsets3;
                    jM11246b = j5;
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
                f4 = fM12144b;
                windowInsetsM12145c = windowInsets2;
                long j6 = jM11246b;
                i7 = i5;
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1596802123, i7, -1, "androidx.compose.material3.NavigationBar (NavigationBar.kt:116)");
                }
                int i15 = (i7 & 14) | 12582912;
                int i16 = i7 << 3;
                int i17 = i15 | (i16 & 896) | (i16 & 7168) | (i16 & 57344);
                WindowInsets windowInsets4 = windowInsetsM12145c;
                SurfaceKt.m12940a(modifier3, null, jM12143a, j6, f4, 0.0f, null, ComposableLambdaKt.m16516e(105663120, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBar$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12166b(Composer composer2, int i18) {
                        if ((i18 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(105663120, i18, -1, "androidx.compose.material3.NavigationBar.<anonymous> (NavigationBar.kt:123)");
                        }
                        Modifier modifierM6833a = SelectableGroupKt.m6833a(SizeKt.m5456b(WindowInsetsPaddingKt.m5579d(SizeKt.m5462h(Modifier.INSTANCE, 0.0f, 1, null), windowInsetsM12145c), 0.0f, NavigationBarKt.f18712a, 1, null));
                        Arrangement.HorizontalOrVertical horizontalOrVerticalM5034o = Arrangement.f7231a.m5034o(NavigationBarKt.m12163m());
                        Alignment.Vertical verticalM16917i = Alignment.INSTANCE.m16917i();
                        Function3 function4 = function3;
                        MeasurePolicy measurePolicyM5432b = RowKt.m5432b(horizontalOrVerticalM5034o, verticalM16917i, composer2, 54);
                        int iM14891a = ComposablesKt.m14891a(composer2, 0);
                        CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                        Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM6833a);
                        ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                        Function0 function0M19969a = companion.m19969a();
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
                        Updater.m15877e(composerM15873a, measurePolicyM5432b, companion.m19971c());
                        Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion.m19973e());
                        Function2 function2M19970b = companion.m19970b();
                        if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        }
                        Updater.m15877e(composerM15873a, modifierM16934e, companion.m19972d());
                        function4.invoke(RowScopeInstance.f7721a, composer2, 6);
                        composer2.mo14926g();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m12166b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, i17, 98);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                windowInsets2 = windowInsets4;
                jM11246b = j6;
            } else {
                composerMo14944y.mo14930k();
                modifier3 = modifier2;
                f4 = fM12144b;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier4 = modifier3;
                final long j7 = jM12143a;
                final long j8 = jM11246b;
                final float f5 = f4;
                final WindowInsets windowInsets5 = windowInsets2;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBar$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12167b(Composer composer2, int i18) {
                        NavigationBarKt.m12151a(modifier4, j7, j8, f5, windowInsets5, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m12167b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 3072;
        fM12144b = f3;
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
            if (composerMo14944y.mo14911N(function3)) {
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
                    jM12143a = NavigationBarDefaults.f18702a.m12143a(composerMo14944y, 6);
                    i5 &= -113;
                }
                if ((i4 & 4) != 0) {
                    jM11246b = ColorSchemeKt.m11246b(MaterialTheme.f18408a.m12007a(composerMo14944y, 6), jM12143a);
                    i5 &= -897;
                }
                if (i11 != 0) {
                    fM12144b = NavigationBarDefaults.f18702a.m12144b();
                }
                if ((i4 & 16) != 0) {
                    i5 &= -57345;
                    windowInsetsM12145c = NavigationBarDefaults.f18702a.m12145c(composerMo14944y, 6);
                    f4 = fM12144b;
                } else {
                    f4 = fM12144b;
                    windowInsetsM12145c = windowInsets2;
                }
            } else {
                if (i9 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if ((i4 & 2) != 0) {
                    jM12143a = NavigationBarDefaults.f18702a.m12143a(composerMo14944y, 6);
                    i5 &= -113;
                }
                if ((i4 & 4) != 0) {
                    jM11246b = ColorSchemeKt.m11246b(MaterialTheme.f18408a.m12007a(composerMo14944y, 6), jM12143a);
                    i5 &= -897;
                }
                if (i11 != 0) {
                    fM12144b = NavigationBarDefaults.f18702a.m12144b();
                }
                if ((i4 & 16) != 0) {
                    i5 &= -57345;
                    windowInsetsM12145c = NavigationBarDefaults.f18702a.m12145c(composerMo14944y, 6);
                    f4 = fM12144b;
                } else {
                    f4 = fM12144b;
                    windowInsetsM12145c = windowInsets2;
                }
            }
            long j9 = jM11246b;
            i7 = i5;
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(1596802123, i7, -1, "androidx.compose.material3.NavigationBar (NavigationBar.kt:116)");
            }
            int i18 = (i7 & 14) | 12582912;
            int i19 = i7 << 3;
            int i110 = i18 | (i19 & 896) | (i19 & 7168) | (i19 & 57344);
            WindowInsets windowInsets6 = windowInsetsM12145c;
            SurfaceKt.m12940a(modifier3, null, jM12143a, j9, f4, 0.0f, null, ComposableLambdaKt.m16516e(105663120, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBar$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m12166b(Composer composer2, int i111) {
                    if ((i111 & 3) == 2 && composer2.mo14921b()) {
                        composer2.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(105663120, i111, -1, "androidx.compose.material3.NavigationBar.<anonymous> (NavigationBar.kt:123)");
                    }
                    Modifier modifierM6833a = SelectableGroupKt.m6833a(SizeKt.m5456b(WindowInsetsPaddingKt.m5579d(SizeKt.m5462h(Modifier.INSTANCE, 0.0f, 1, null), windowInsetsM12145c), 0.0f, NavigationBarKt.f18712a, 1, null));
                    Arrangement.HorizontalOrVertical horizontalOrVerticalM5034o = Arrangement.f7231a.m5034o(NavigationBarKt.m12163m());
                    Alignment.Vertical verticalM16917i = Alignment.INSTANCE.m16917i();
                    Function3 function4 = function3;
                    MeasurePolicy measurePolicyM5432b = RowKt.m5432b(horizontalOrVerticalM5034o, verticalM16917i, composer2, 54);
                    int iM14891a = ComposablesKt.m14891a(composer2, 0);
                    CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                    Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM6833a);
                    ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                    Function0 function0M19969a = companion.m19969a();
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
                    Updater.m15877e(composerM15873a, measurePolicyM5432b, companion.m19971c());
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion.m19973e());
                    Function2 function2M19970b = companion.m19970b();
                    if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    }
                    Updater.m15877e(composerM15873a, modifierM16934e, companion.m19972d());
                    function4.invoke(RowScopeInstance.f7721a, composer2, 6);
                    composer2.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m12166b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54), composerMo14944y, i110, 98);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            windowInsets2 = windowInsets6;
            jM11246b = j9;
        } else {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i9 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if ((i4 & 2) != 0) {
                    jM12143a = NavigationBarDefaults.f18702a.m12143a(composerMo14944y, 6);
                    i5 &= -113;
                }
                if ((i4 & 4) != 0) {
                    jM11246b = ColorSchemeKt.m11246b(MaterialTheme.f18408a.m12007a(composerMo14944y, 6), jM12143a);
                    i5 &= -897;
                }
                if (i11 != 0) {
                    fM12144b = NavigationBarDefaults.f18702a.m12144b();
                }
                if ((i4 & 16) != 0) {
                    i5 &= -57345;
                    windowInsetsM12145c = NavigationBarDefaults.f18702a.m12145c(composerMo14944y, 6);
                    f4 = fM12144b;
                } else {
                    f4 = fM12144b;
                    windowInsetsM12145c = windowInsets2;
                }
            } else {
                if (i9 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if ((i4 & 2) != 0) {
                    jM12143a = NavigationBarDefaults.f18702a.m12143a(composerMo14944y, 6);
                    i5 &= -113;
                }
                if ((i4 & 4) != 0) {
                    jM11246b = ColorSchemeKt.m11246b(MaterialTheme.f18408a.m12007a(composerMo14944y, 6), jM12143a);
                    i5 &= -897;
                }
                if (i11 != 0) {
                    fM12144b = NavigationBarDefaults.f18702a.m12144b();
                }
                if ((i4 & 16) != 0) {
                    i5 &= -57345;
                    windowInsetsM12145c = NavigationBarDefaults.f18702a.m12145c(composerMo14944y, 6);
                    f4 = fM12144b;
                } else {
                    f4 = fM12144b;
                    windowInsetsM12145c = windowInsets2;
                }
            }
            long j10 = jM11246b;
            i7 = i5;
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(1596802123, i7, -1, "androidx.compose.material3.NavigationBar (NavigationBar.kt:116)");
            }
            int i111 = (i7 & 14) | 12582912;
            int i112 = i7 << 3;
            int i113 = i111 | (i112 & 896) | (i112 & 7168) | (i112 & 57344);
            WindowInsets windowInsets7 = windowInsetsM12145c;
            SurfaceKt.m12940a(modifier3, null, jM12143a, j10, f4, 0.0f, null, ComposableLambdaKt.m16516e(105663120, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBar$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m12166b(Composer composer2, int i114) {
                    if ((i114 & 3) == 2 && composer2.mo14921b()) {
                        composer2.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(105663120, i114, -1, "androidx.compose.material3.NavigationBar.<anonymous> (NavigationBar.kt:123)");
                    }
                    Modifier modifierM6833a = SelectableGroupKt.m6833a(SizeKt.m5456b(WindowInsetsPaddingKt.m5579d(SizeKt.m5462h(Modifier.INSTANCE, 0.0f, 1, null), windowInsetsM12145c), 0.0f, NavigationBarKt.f18712a, 1, null));
                    Arrangement.HorizontalOrVertical horizontalOrVerticalM5034o = Arrangement.f7231a.m5034o(NavigationBarKt.m12163m());
                    Alignment.Vertical verticalM16917i = Alignment.INSTANCE.m16917i();
                    Function3 function4 = function3;
                    MeasurePolicy measurePolicyM5432b = RowKt.m5432b(horizontalOrVerticalM5034o, verticalM16917i, composer2, 54);
                    int iM14891a = ComposablesKt.m14891a(composer2, 0);
                    CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                    Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM6833a);
                    ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                    Function0 function0M19969a = companion.m19969a();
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
                    Updater.m15877e(composerM15873a, measurePolicyM5432b, companion.m19971c());
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion.m19973e());
                    Function2 function2M19970b = companion.m19970b();
                    if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    }
                    Updater.m15877e(composerM15873a, modifierM16934e, companion.m19972d());
                    function4.invoke(RowScopeInstance.f7721a, composer2, 6);
                    composer2.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m12166b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54), composerMo14944y, i113, 98);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            windowInsets2 = windowInsets7;
            jM11246b = j10;
        }
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            final Modifier modifier5 = modifier3;
            final long j11 = jM12143a;
            final long j12 = jM11246b;
            final float f6 = f4;
            final WindowInsets windowInsets8 = windowInsets2;
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBar$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m12167b(Composer composer2, int i114) {
                    NavigationBarKt.m12151a(modifier5, j11, j12, f6, windowInsets8, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m12167b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0120  */
    /* JADX WARN: Code duplicated, block: B:101:0x0125  */
    /* JADX WARN: Code duplicated, block: B:103:0x012b  */
    /* JADX WARN: Code duplicated, block: B:105:0x0131  */
    /* JADX WARN: Code duplicated, block: B:106:0x0134  */
    /* JADX WARN: Code duplicated, block: B:110:0x0142  */
    /* JADX WARN: Code duplicated, block: B:114:0x0156  */
    /* JADX WARN: Code duplicated, block: B:116:0x0161  */
    /* JADX WARN: Code duplicated, block: B:123:0x0175 A[PHI: r1 r4 r5 r6 r8 r13
      0x0175: PHI (r1v9 androidx.compose.material3.NavigationBarItemColors) = (r1v5 androidx.compose.material3.NavigationBarItemColors), (r1v12 androidx.compose.material3.NavigationBarItemColors) binds: [B:138:0x0199, B:122:0x0171] A[DONT_GENERATE, DONT_INLINE]
      0x0175: PHI (r4v19 androidx.compose.ui.Modifier) = (r4v7 androidx.compose.ui.Modifier), (r4v21 androidx.compose.ui.Modifier) binds: [B:138:0x0199, B:122:0x0171] A[DONT_GENERATE, DONT_INLINE]
      0x0175: PHI (r5v7 boolean) = (r5v3 boolean), (r5v2 boolean) binds: [B:138:0x0199, B:122:0x0171] A[DONT_GENERATE, DONT_INLINE]
      0x0175: PHI (r6v22 kotlin.jvm.functions.Function2) = (r6v3 kotlin.jvm.functions.Function2), (r6v2 kotlin.jvm.functions.Function2) binds: [B:138:0x0199, B:122:0x0171] A[DONT_GENERATE, DONT_INLINE]
      0x0175: PHI (r8v29 boolean) = (r8v3 boolean), (r8v2 boolean) binds: [B:138:0x0199, B:122:0x0171] A[DONT_GENERATE, DONT_INLINE]
      0x0175: PHI (r13v50 int) = (r13v24 int), (r13v51 int) binds: [B:138:0x0199, B:122:0x0171] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:124:0x0179 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:125:0x017b  */
    /* JADX WARN: Code duplicated, block: B:126:0x017e  */
    /* JADX WARN: Code duplicated, block: B:128:0x0182  */
    /* JADX WARN: Code duplicated, block: B:130:0x0185  */
    /* JADX WARN: Code duplicated, block: B:133:0x018a  */
    /* JADX WARN: Code duplicated, block: B:136:0x018e  */
    /* JADX WARN: Code duplicated, block: B:137:0x0197  */
    /* JADX WARN: Code duplicated, block: B:139:0x019b  */
    /* JADX WARN: Code duplicated, block: B:142:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:145:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:147:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:149:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:152:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:153:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:156:0x0217  */
    /* JADX WARN: Code duplicated, block: B:159:0x026e  */
    /* JADX WARN: Code duplicated, block: B:162:0x02a2  */
    /* JADX WARN: Code duplicated, block: B:165:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:166:0x02b2  */
    /* JADX WARN: Code duplicated, block: B:169:0x02d1  */
    /* JADX WARN: Code duplicated, block: B:171:0x02df  */
    /* JADX WARN: Code duplicated, block: B:174:0x02f8  */
    /* JADX WARN: Code duplicated, block: B:175:0x02fd  */
    /* JADX WARN: Code duplicated, block: B:178:0x0352  */
    /* JADX WARN: Code duplicated, block: B:180:0x0358  */
    /* JADX WARN: Code duplicated, block: B:183:0x0387  */
    /* JADX WARN: Code duplicated, block: B:185:0x038d  */
    /* JADX WARN: Code duplicated, block: B:188:0x03b7  */
    /* JADX WARN: Code duplicated, block: B:192:0x03c8  */
    /* JADX WARN: Code duplicated, block: B:194:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x006e  */
    /* JADX WARN: Code duplicated, block: B:38:0x0073  */
    /* JADX WARN: Code duplicated, block: B:40:0x0077  */
    /* JADX WARN: Code duplicated, block: B:42:0x007f  */
    /* JADX WARN: Code duplicated, block: B:43:0x0082  */
    /* JADX WARN: Code duplicated, block: B:47:0x008a  */
    /* JADX WARN: Code duplicated, block: B:49:0x008f  */
    /* JADX WARN: Code duplicated, block: B:51:0x0093  */
    /* JADX WARN: Code duplicated, block: B:53:0x009b  */
    /* JADX WARN: Code duplicated, block: B:54:0x009e  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:59:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:61:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:64:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:68:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:71:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:73:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:74:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:78:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:79:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:81:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:83:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:84:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:88:0x0100  */
    /* JADX WARN: Code duplicated, block: B:90:0x0104  */
    /* JADX WARN: Code duplicated, block: B:93:0x010f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:97:0x0118  */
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
    public static final void m12152b(final RowScope rowScope, final boolean z2, final Function0 function0, final Function2 function2, Modifier modifier, boolean z3, Function2 function3, boolean z4, NavigationBarItemColors navigationBarItemColors, MutableInteractionSource mutableInteractionSource, Composer composer, final int i3, final int i4) {
        int i5;
        int i6;
        int i7;
        Modifier modifier2;
        int i8;
        int i9;
        final boolean z5;
        int i10;
        int i11;
        final Function2 function4;
        int i12;
        int i13;
        boolean z6;
        int i14;
        int i15;
        int i16;
        Modifier modifier3;
        final NavigationBarItemColors navigationBarItemColorsM12149a;
        int i17;
        MutableInteractionSource mutableInteractionSource2;
        MutableInteractionSource mutableInteractionSource3;
        MutableInteractionSource mutableInteractionSource4;
        ComposableLambda composableLambdaM16516e;
        Object objMo14909L;
        Composer.Companion companion;
        final MutableIntState mutableIntState;
        Object objMo14909L2;
        int iM14891a;
        Function0 function0M19969a;
        Composer composerM15873a;
        Function2 function2M19970b;
        float f3;
        final State stateM3212d;
        long jM17475a;
        boolean zMo14935p;
        Object objMo14909L3;
        boolean zMo14935p2;
        Object objMo14909L4;
        NavigationBarItemColors navigationBarItemColors2;
        final boolean z7;
        final Modifier modifier4;
        final Function2 function5;
        final boolean z8;
        Object objMo14909L5;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        Composer composerMo14944y = composer.mo14944y(-663510974);
        if ((Integer.MIN_VALUE & i4) != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = (composerMo14944y.mo14935p(rowScope) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        if ((i4 & 1) != 0) {
            i5 |= 48;
        } else if ((i3 & 48) == 0) {
            i5 |= composerMo14944y.mo14938s(z2) ? 32 : 16;
        }
        if ((i4 & 2) == 0) {
            if ((i3 & 384) == 0) {
                i5 |= composerMo14944y.mo14911N(function0) ? 256 : 128;
            }
            if ((4 & i4) != 0) {
                if ((i3 & 3072) == 0) {
                    if (composerMo14944y.mo14911N(function2)) {
                        i6 = C13781a.f101803n;
                    } else {
                        i6 = 1024;
                    }
                    i5 |= i6;
                }
                i7 = i4 & 8;
                if (i7 != 0) {
                    if ((i3 & 24576) == 0) {
                        modifier2 = modifier;
                        if (composerMo14944y.mo14935p(modifier2)) {
                            i8 = Http2.INITIAL_MAX_FRAME_SIZE;
                        } else {
                            i8 = Segment.SIZE;
                        }
                        i5 |= i8;
                    }
                    i9 = 16 & i4;
                    if (i9 != 0) {
                        i5 |= 196608;
                        z5 = z3;
                    } else {
                        z5 = z3;
                        if ((i3 & 196608) == 0) {
                            if (composerMo14944y.mo14938s(z5)) {
                                i10 = 131072;
                            } else {
                                i10 = 65536;
                            }
                            i5 |= i10;
                        }
                    }
                    i11 = 32 & i4;
                    if (i11 != 0) {
                        i5 |= 1572864;
                        function4 = function3;
                    } else {
                        function4 = function3;
                        if ((i3 & 1572864) == 0) {
                            if (composerMo14944y.mo14911N(function4)) {
                                i12 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                            } else {
                                i12 = 524288;
                            }
                            i5 |= i12;
                        }
                    }
                    i13 = i4 & 64;
                    if (i13 != 0) {
                        i5 |= 12582912;
                        z6 = z4;
                    } else {
                        z6 = z4;
                        if ((i3 & 12582912) == 0) {
                            if (composerMo14944y.mo14938s(z6)) {
                                i14 = 8388608;
                            } else {
                                i14 = 4194304;
                            }
                            i5 |= i14;
                        }
                    }
                    if ((i3 & 100663296) != 0) {
                        i5 |= ((i4 & 128) == 0 || !composerMo14944y.mo14935p(navigationBarItemColors)) ? 33554432 : 67108864;
                    }
                    i15 = 256 & i4;
                    if (i15 != 0) {
                        i5 |= DriveFile.MODE_READ_WRITE;
                    } else if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                        if (composerMo14944y.mo14935p(mutableInteractionSource)) {
                            i16 = DriveFile.MODE_WRITE_ONLY;
                        } else {
                            i16 = DriveFile.MODE_READ_ONLY;
                        }
                        i5 |= i16;
                    }
                    if ((i5 & 306783379) == 306783378 || !composerMo14944y.mo14921b()) {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0 || composerMo14944y.mo14931l()) {
                            if (i7 != 0) {
                                modifier3 = Modifier.INSTANCE;
                            } else {
                                modifier3 = modifier;
                            }
                            if (i9 != 0) {
                                z5 = true;
                            }
                            if (i11 != 0) {
                                function4 = null;
                            }
                            if (i13 != 0) {
                                z6 = true;
                            }
                            if ((128 & i4) != 0) {
                                navigationBarItemColorsM12149a = NavigationBarItemDefaults.f18711a.m12149a(composerMo14944y, 6);
                                i5 &= -234881025;
                            } else {
                                navigationBarItemColorsM12149a = navigationBarItemColors;
                            }
                            if (i15 != 0) {
                                i17 = i5;
                                mutableInteractionSource2 = null;
                            }
                            composerMo14944y.mo14903F();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-663510974, i17, -1, "androidx.compose.material3.NavigationBarItem (NavigationBar.kt:181)");
                            }
                            composerMo14944y.mo14936q(-103235253);
                            if (mutableInteractionSource2 == null) {
                                objMo14909L5 = composerMo14944y.mo14909L();
                                if (objMo14909L5 == Composer.INSTANCE.m14946a()) {
                                    objMo14909L5 = InteractionSourceKt.m4968a();
                                    composerMo14944y.mo14902E(objMo14909L5);
                                }
                                mutableInteractionSource3 = (MutableInteractionSource) objMo14909L5;
                            } else {
                                mutableInteractionSource3 = mutableInteractionSource2;
                            }
                            composerMo14944y.mo14933n();
                            final NavigationBarItemColors navigationBarItemColors3 = navigationBarItemColorsM12149a;
                            final boolean z9 = z5;
                            final Function2 function6 = function4;
                            final boolean z10 = z6;
                            mutableInteractionSource4 = mutableInteractionSource2;
                            ComposableLambda composableLambdaM16516e2 = ComposableLambdaKt.m16516e(-1419576100, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$styledIcon$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: c */
                                private static final long m12174c(State state) {
                                    return ((Color) state.getValue()).getValue();
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12175b(Composer composer2, int i18) {
                                    if ((i18 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-1419576100, i18, -1, "androidx.compose.material3.NavigationBarItem.<anonymous> (NavigationBar.kt:186)");
                                    }
                                    State stateM3128a = SingleValueAnimationKt.m3128a(navigationBarItemColors3.m12147b(z2, z9), AnimationSpecKt.m3258n(100, 0, null, 6, null), null, null, composer2, 48, 12);
                                    Modifier modifierM21745a = (function6 == null || !(z10 || z2)) ? Modifier.INSTANCE : SemanticsModifierKt.m21745a(Modifier.INSTANCE, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$styledIcon$1.1
                                        /* JADX INFO: renamed from: b */
                                        public final void m12176b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                            m12176b((SemanticsPropertyReceiver) obj);
                                            return Unit.f175455a;
                                        }
                                    });
                                    Function2 function7 = function2;
                                    MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                                    int iM14891a2 = ComposablesKt.m14891a(composer2, 0);
                                    CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                                    Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM21745a);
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
                                    Updater.m15877e(composerM15873a2, measurePolicyM5080h, companion2.m19971c());
                                    Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d, companion2.m19973e());
                                    Function2 function2M19970b2 = companion2.m19970b();
                                    if (composerM15873a2.getInserting() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                                        composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                                        composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                                    }
                                    Updater.m15877e(composerM15873a2, modifierM16934e, companion2.m19972d());
                                    BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                                    CompositionLocalKt.m15169b(ContentColorKt.m11360a().m15383d(Color.m17822h(m12174c(stateM3128a))), function7, composer2, ProvidedValue.f24868i);
                                    composer2.mo14926g();
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m12175b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54);
                            composerMo14944y.mo14936q(-103209106);
                            if (function4 == null) {
                                composableLambdaM16516e = null;
                            } else {
                                composableLambdaM16516e = ComposableLambdaKt.m16516e(1644987592, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$styledLabel$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: c */
                                    private static final long m12177c(State state) {
                                        return ((Color) state.getValue()).getValue();
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m12178b(Composer composer2, int i18) {
                                        if ((i18 & 3) == 2 && composer2.mo14921b()) {
                                            composer2.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(1644987592, i18, -1, "androidx.compose.material3.NavigationBarItem.<anonymous>.<anonymous> (NavigationBar.kt:201)");
                                        }
                                        ProvideContentColorTextStyleKt.m13848a(m12177c(SingleValueAnimationKt.m3128a(navigationBarItemColorsM12149a.m12148c(z2, z5), AnimationSpecKt.m3258n(100, 0, null, 6, null), null, null, composer2, 48, 12)), TypographyKt.m13460c(NavigationBarTokens.f23577a.m14375l(), composer2, 6), function4, composer2, 0);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m12178b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composerMo14944y, 54);
                            }
                            composerMo14944y.mo14933n();
                            objMo14909L = composerMo14944y.mo14909L();
                            companion = Composer.INSTANCE;
                            if (objMo14909L == companion.m14946a()) {
                                objMo14909L = SnapshotIntStateKt.m15798a(0);
                                composerMo14944y.mo14902E(objMo14909L);
                            }
                            mutableIntState = (MutableIntState) objMo14909L;
                            Modifier modifier5 = modifier3;
                            Function2 function7 = function4;
                            boolean z11 = z5;
                            Modifier modifierM5683a = AbstractC0724e.m5683a(rowScope, SizeKt.m5456b(SelectableKt.m6835a(modifier3, z2, mutableInteractionSource3, null, z5, Role.m21687h(Role.INSTANCE.m21700g()), function0), 0.0f, f18712a, 1, null), 1.0f, false, 2, null);
                            objMo14909L2 = composerMo14944y.mo14909L();
                            if (objMo14909L2 == companion.m14946a()) {
                                objMo14909L2 = new Function1<IntSize, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$1$1
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m12168b(long j3) {
                                        NavigationBarKt.m12154d(mutableIntState, IntSize.m23637g(j3));
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m12168b(((IntSize) obj).getPackedValue());
                                        return Unit.f175455a;
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L2);
                            }
                            Modifier modifierM19773a = OnRemeasuredModifierKt.m19773a(modifierM5683a, (Function1) objMo14909L2);
                            MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16913e(), true);
                            iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                            CompositionLocalMap compositionLocalMapMo14923d = composerMo14944y.mo14923d();
                            Modifier modifierM16934e = ComposedModifierKt.m16934e(composerMo14944y, modifierM19773a);
                            ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                            function0M19969a = companion2.m19969a();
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
                            Updater.m15877e(composerM15873a, measurePolicyM5080h, companion2.m19971c());
                            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion2.m19973e());
                            function2M19970b = companion2.m19970b();
                            if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                            }
                            Updater.m15877e(composerM15873a, modifierM16934e, companion2.m19972d());
                            BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                            if (z2) {
                                f3 = 1.0f;
                            } else {
                                f3 = 0.0f;
                            }
                            stateM3212d = AnimateAsStateKt.m3212d(f3, AnimationSpecKt.m3258n(100, 0, null, 6, null), 0.0f, null, null, composerMo14944y, 48, 28);
                            Density density = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                            jM17475a = OffsetKt.m17475a((m12153c(mutableIntState) - density.mo4391b1(NavigationBarTokens.f23577a.m14368e())) / 2, density.mo4383D1(f18717f));
                            Unit unit = Unit.f175455a;
                            zMo14935p = composerMo14944y.mo14935p(mutableInteractionSource3) | composerMo14944y.mo14941v(jM17475a);
                            objMo14909L3 = composerMo14944y.mo14909L();
                            if (zMo14935p || objMo14909L3 == companion.m14946a()) {
                                objMo14909L3 = new MappedInteractionSource(mutableInteractionSource3, jM17475a, null);
                                composerMo14944y.mo14902E(objMo14909L3);
                            }
                            final MappedInteractionSource mappedInteractionSource = (MappedInteractionSource) objMo14909L3;
                            ComposableLambda composableLambdaM16516e3 = ComposableLambdaKt.m16516e(691730997, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$2$indicatorRipple$1
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12172b(Composer composer2, int i18) {
                                    if ((i18 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(691730997, i18, -1, "androidx.compose.material3.NavigationBarItem.<anonymous>.<anonymous> (NavigationBar.kt:257)");
                                    }
                                    BoxKt.m5073a(IndicationKt.m4097b(ClipKt.m17131a(LayoutIdKt.m19667b(Modifier.INSTANCE, "indicatorRipple"), ShapesKt.m12687e(NavigationBarTokens.f23577a.m14367d(), composer2, 6)), mappedInteractionSource, RippleKt.m12530d(false, 0.0f, 0L, composer2, 0, 7)), composer2, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m12172b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54);
                            ComposableLambda composableLambdaM16516e4 = ComposableLambdaKt.m16516e(-474426875, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$2$indicator$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12170b(Composer composer2, int i18) {
                                    if ((i18 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-474426875, i18, -1, "androidx.compose.material3.NavigationBarItem.<anonymous>.<anonymous> (NavigationBar.kt:265)");
                                    }
                                    Modifier modifierM19667b = LayoutIdKt.m19667b(Modifier.INSTANCE, "indicator");
                                    boolean zMo14935p3 = composer2.mo14935p(stateM3212d);
                                    final State state = stateM3212d;
                                    Object objMo14909L6 = composer2.mo14909L();
                                    if (zMo14935p3 || objMo14909L6 == Composer.INSTANCE.m14946a()) {
                                        objMo14909L6 = new Function1<GraphicsLayerScope, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$2$indicator$1$1$1
                                            {
                                                super(1);
                                            }

                                            /* JADX INFO: renamed from: b */
                                            public final void m12171b(GraphicsLayerScope graphicsLayerScope) {
                                                graphicsLayerScope.mo17924c(((Number) state.getValue()).floatValue());
                                            }

                                            @Override // kotlin.jvm.functions.Function1
                                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                                m12171b((GraphicsLayerScope) obj);
                                                return Unit.f175455a;
                                            }
                                        };
                                        composer2.mo14902E(objMo14909L6);
                                    }
                                    BoxKt.m5073a(BackgroundKt.m3851a(GraphicsLayerModifierKt.m17909a(modifierM19667b, (Function1) objMo14909L6), navigationBarItemColorsM12149a.getSelectedIndicatorColor(), ShapesKt.m12687e(NavigationBarTokens.f23577a.m14367d(), composer2, 6)), composer2, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m12170b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54);
                            zMo14935p2 = composerMo14944y.mo14935p(stateM3212d);
                            objMo14909L4 = composerMo14944y.mo14909L();
                            if (zMo14935p2 || objMo14909L4 == companion.m14946a()) {
                                objMo14909L4 = new Function0<Float>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$2$2$1
                                    {
                                        super(0);
                                    }

                                    @Override // kotlin.jvm.functions.Function0
                                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                    public final Float invoke() {
                                        return (Float) stateM3212d.getValue();
                                    }
                                };
                                composerMo14944y.mo14902E(objMo14909L4);
                            }
                            m12155e(composableLambdaM16516e3, composableLambdaM16516e4, composableLambdaM16516e2, composableLambdaM16516e, z6, (Function0) objMo14909L4, composerMo14944y, ((i17 >> 9) & 57344) | 438);
                            composerMo14944y.mo14926g();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                            navigationBarItemColors2 = navigationBarItemColorsM12149a;
                            z7 = z6;
                            modifier4 = modifier5;
                            function5 = function7;
                            z8 = z11;
                        } else {
                            composerMo14944y.mo14930k();
                            if ((128 & i4) != 0) {
                                i5 &= -234881025;
                            }
                            modifier3 = modifier;
                            navigationBarItemColorsM12149a = navigationBarItemColors;
                        }
                        mutableInteractionSource2 = mutableInteractionSource;
                        i17 = i5;
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-663510974, i17, -1, "androidx.compose.material3.NavigationBarItem (NavigationBar.kt:181)");
                        }
                        composerMo14944y.mo14936q(-103235253);
                        if (mutableInteractionSource2 == null) {
                            objMo14909L5 = composerMo14944y.mo14909L();
                            if (objMo14909L5 == Composer.INSTANCE.m14946a()) {
                                objMo14909L5 = InteractionSourceKt.m4968a();
                                composerMo14944y.mo14902E(objMo14909L5);
                            }
                            mutableInteractionSource3 = (MutableInteractionSource) objMo14909L5;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource2;
                        }
                        composerMo14944y.mo14933n();
                        final NavigationBarItemColors navigationBarItemColors4 = navigationBarItemColorsM12149a;
                        final boolean z12 = z5;
                        final Function2 function8 = function4;
                        final boolean z13 = z6;
                        mutableInteractionSource4 = mutableInteractionSource2;
                        ComposableLambda composableLambdaM16516e5 = ComposableLambdaKt.m16516e(-1419576100, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$styledIcon$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: c */
                            private static final long m12174c(State state) {
                                return ((Color) state.getValue()).getValue();
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12175b(Composer composer2, int i18) {
                                if ((i18 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1419576100, i18, -1, "androidx.compose.material3.NavigationBarItem.<anonymous> (NavigationBar.kt:186)");
                                }
                                State stateM3128a = SingleValueAnimationKt.m3128a(navigationBarItemColors4.m12147b(z2, z12), AnimationSpecKt.m3258n(100, 0, null, 6, null), null, null, composer2, 48, 12);
                                Modifier modifierM21745a = (function8 == null || !(z13 || z2)) ? Modifier.INSTANCE : SemanticsModifierKt.m21745a(Modifier.INSTANCE, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$styledIcon$1.1
                                    /* JADX INFO: renamed from: b */
                                    public final void m12176b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m12176b((SemanticsPropertyReceiver) obj);
                                        return Unit.f175455a;
                                    }
                                });
                                Function2 function9 = function2;
                                MeasurePolicy measurePolicyM5080h2 = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                                int iM14891a2 = ComposablesKt.m14891a(composer2, 0);
                                CompositionLocalMap compositionLocalMapMo14923d2 = composer2.mo14923d();
                                Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composer2, modifierM21745a);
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
                                Updater.m15877e(composerM15873a2, measurePolicyM5080h2, companion3.m19971c());
                                Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion3.m19973e());
                                Function2 function2M19970b2 = companion3.m19970b();
                                if (composerM15873a2.getInserting() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                                    composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                                    composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                                }
                                Updater.m15877e(composerM15873a2, modifierM16934e2, companion3.m19972d());
                                BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.f7298a;
                                CompositionLocalKt.m15169b(ContentColorKt.m11360a().m15383d(Color.m17822h(m12174c(stateM3128a))), function9, composer2, ProvidedValue.f24868i);
                                composer2.mo14926g();
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m12175b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54);
                        composerMo14944y.mo14936q(-103209106);
                        if (function4 == null) {
                            composableLambdaM16516e = null;
                        } else {
                            composableLambdaM16516e = ComposableLambdaKt.m16516e(1644987592, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$styledLabel$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: c */
                                private static final long m12177c(State state) {
                                    return ((Color) state.getValue()).getValue();
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12178b(Composer composer2, int i18) {
                                    if ((i18 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(1644987592, i18, -1, "androidx.compose.material3.NavigationBarItem.<anonymous>.<anonymous> (NavigationBar.kt:201)");
                                    }
                                    ProvideContentColorTextStyleKt.m13848a(m12177c(SingleValueAnimationKt.m3128a(navigationBarItemColorsM12149a.m12148c(z2, z5), AnimationSpecKt.m3258n(100, 0, null, 6, null), null, null, composer2, 48, 12)), TypographyKt.m13460c(NavigationBarTokens.f23577a.m14375l(), composer2, 6), function4, composer2, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m12178b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54);
                        }
                        composerMo14944y.mo14933n();
                        objMo14909L = composerMo14944y.mo14909L();
                        companion = Composer.INSTANCE;
                        if (objMo14909L == companion.m14946a()) {
                            objMo14909L = SnapshotIntStateKt.m15798a(0);
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        mutableIntState = (MutableIntState) objMo14909L;
                        Modifier modifier6 = modifier3;
                        Function2 function9 = function4;
                        boolean z14 = z5;
                        Modifier modifierM5683a2 = AbstractC0724e.m5683a(rowScope, SizeKt.m5456b(SelectableKt.m6835a(modifier3, z2, mutableInteractionSource3, null, z5, Role.m21687h(Role.INSTANCE.m21700g()), function0), 0.0f, f18712a, 1, null), 1.0f, false, 2, null);
                        objMo14909L2 = composerMo14944y.mo14909L();
                        if (objMo14909L2 == companion.m14946a()) {
                            objMo14909L2 = new Function1<IntSize, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$1$1
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12168b(long j3) {
                                    NavigationBarKt.m12154d(mutableIntState, IntSize.m23637g(j3));
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m12168b(((IntSize) obj).getPackedValue());
                                    return Unit.f175455a;
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L2);
                        }
                        Modifier modifierM19773a2 = OnRemeasuredModifierKt.m19773a(modifierM5683a2, (Function1) objMo14909L2);
                        MeasurePolicy measurePolicyM5080h2 = BoxKt.m5080h(Alignment.INSTANCE.m16913e(), true);
                        iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                        CompositionLocalMap compositionLocalMapMo14923d2 = composerMo14944y.mo14923d();
                        Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composerMo14944y, modifierM19773a2);
                        ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
                        function0M19969a = companion3.m19969a();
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
                        Updater.m15877e(composerM15873a, measurePolicyM5080h2, companion3.m19971c());
                        Updater.m15877e(composerM15873a, compositionLocalMapMo14923d2, companion3.m19973e());
                        function2M19970b = companion3.m19970b();
                        if (composerM15873a.getInserting()) {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        } else {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        }
                        Updater.m15877e(composerM15873a, modifierM16934e2, companion3.m19972d());
                        BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.f7298a;
                        if (z2) {
                            f3 = 1.0f;
                        } else {
                            f3 = 0.0f;
                        }
                        stateM3212d = AnimateAsStateKt.m3212d(f3, AnimationSpecKt.m3258n(100, 0, null, 6, null), 0.0f, null, null, composerMo14944y, 48, 28);
                        Density density2 = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                        jM17475a = OffsetKt.m17475a((m12153c(mutableIntState) - density2.mo4391b1(NavigationBarTokens.f23577a.m14368e())) / 2, density2.mo4383D1(f18717f));
                        Unit unit2 = Unit.f175455a;
                        zMo14935p = composerMo14944y.mo14935p(mutableInteractionSource3) | composerMo14944y.mo14941v(jM17475a);
                        objMo14909L3 = composerMo14944y.mo14909L();
                        if (zMo14935p) {
                            objMo14909L3 = new MappedInteractionSource(mutableInteractionSource3, jM17475a, null);
                            composerMo14944y.mo14902E(objMo14909L3);
                        } else {
                            objMo14909L3 = new MappedInteractionSource(mutableInteractionSource3, jM17475a, null);
                            composerMo14944y.mo14902E(objMo14909L3);
                        }
                        final MappedInteractionSource mappedInteractionSource2 = (MappedInteractionSource) objMo14909L3;
                        ComposableLambda composableLambdaM16516e6 = ComposableLambdaKt.m16516e(691730997, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$2$indicatorRipple$1
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12172b(Composer composer2, int i18) {
                                if ((i18 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(691730997, i18, -1, "androidx.compose.material3.NavigationBarItem.<anonymous>.<anonymous> (NavigationBar.kt:257)");
                                }
                                BoxKt.m5073a(IndicationKt.m4097b(ClipKt.m17131a(LayoutIdKt.m19667b(Modifier.INSTANCE, "indicatorRipple"), ShapesKt.m12687e(NavigationBarTokens.f23577a.m14367d(), composer2, 6)), mappedInteractionSource2, RippleKt.m12530d(false, 0.0f, 0L, composer2, 0, 7)), composer2, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m12172b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54);
                        ComposableLambda composableLambdaM16516e7 = ComposableLambdaKt.m16516e(-474426875, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$2$indicator$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12170b(Composer composer2, int i18) {
                                if ((i18 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-474426875, i18, -1, "androidx.compose.material3.NavigationBarItem.<anonymous>.<anonymous> (NavigationBar.kt:265)");
                                }
                                Modifier modifierM19667b = LayoutIdKt.m19667b(Modifier.INSTANCE, "indicator");
                                boolean zMo14935p3 = composer2.mo14935p(stateM3212d);
                                final State state = stateM3212d;
                                Object objMo14909L6 = composer2.mo14909L();
                                if (zMo14935p3 || objMo14909L6 == Composer.INSTANCE.m14946a()) {
                                    objMo14909L6 = new Function1<GraphicsLayerScope, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$2$indicator$1$1$1
                                        {
                                            super(1);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m12171b(GraphicsLayerScope graphicsLayerScope) {
                                            graphicsLayerScope.mo17924c(((Number) state.getValue()).floatValue());
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                            m12171b((GraphicsLayerScope) obj);
                                            return Unit.f175455a;
                                        }
                                    };
                                    composer2.mo14902E(objMo14909L6);
                                }
                                BoxKt.m5073a(BackgroundKt.m3851a(GraphicsLayerModifierKt.m17909a(modifierM19667b, (Function1) objMo14909L6), navigationBarItemColorsM12149a.getSelectedIndicatorColor(), ShapesKt.m12687e(NavigationBarTokens.f23577a.m14367d(), composer2, 6)), composer2, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m12170b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54);
                        zMo14935p2 = composerMo14944y.mo14935p(stateM3212d);
                        objMo14909L4 = composerMo14944y.mo14909L();
                        if (zMo14935p2) {
                            objMo14909L4 = new Function0<Float>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$2$2$1
                                {
                                    super(0);
                                }

                                @Override // kotlin.jvm.functions.Function0
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final Float invoke() {
                                    return (Float) stateM3212d.getValue();
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L4);
                        } else {
                            objMo14909L4 = new Function0<Float>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$2$2$1
                                {
                                    super(0);
                                }

                                @Override // kotlin.jvm.functions.Function0
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final Float invoke() {
                                    return (Float) stateM3212d.getValue();
                                }
                            };
                            composerMo14944y.mo14902E(objMo14909L4);
                        }
                        m12155e(composableLambdaM16516e6, composableLambdaM16516e7, composableLambdaM16516e5, composableLambdaM16516e, z6, (Function0) objMo14909L4, composerMo14944y, ((i17 >> 9) & 57344) | 438);
                        composerMo14944y.mo14926g();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        navigationBarItemColors2 = navigationBarItemColorsM12149a;
                        z7 = z6;
                        modifier4 = modifier6;
                        function5 = function9;
                        z8 = z14;
                    } else {
                        composerMo14944y.mo14930k();
                        navigationBarItemColors2 = navigationBarItemColors;
                        mutableInteractionSource4 = mutableInteractionSource;
                        function5 = function4;
                        z8 = z5;
                        z7 = z6;
                        modifier4 = modifier2;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        final NavigationBarItemColors navigationBarItemColors5 = navigationBarItemColors2;
                        final MutableInteractionSource mutableInteractionSource5 = mutableInteractionSource4;
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12173b(Composer composer2, int i18) {
                                NavigationBarKt.m12152b(rowScope, z2, function0, function2, modifier4, z8, function5, z7, navigationBarItemColors5, mutableInteractionSource5, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m12173b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= 24576;
                modifier2 = modifier;
                i9 = 16 & i4;
                if (i9 != 0) {
                    i5 |= 196608;
                    z5 = z3;
                } else {
                    z5 = z3;
                    if ((i3 & 196608) == 0) {
                        if (composerMo14944y.mo14938s(z5)) {
                            i10 = 131072;
                        } else {
                            i10 = 65536;
                        }
                        i5 |= i10;
                    }
                }
                i11 = 32 & i4;
                if (i11 != 0) {
                    i5 |= 1572864;
                    function4 = function3;
                } else {
                    function4 = function3;
                    if ((i3 & 1572864) == 0) {
                        if (composerMo14944y.mo14911N(function4)) {
                            i12 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                        } else {
                            i12 = 524288;
                        }
                        i5 |= i12;
                    }
                }
                i13 = i4 & 64;
                if (i13 != 0) {
                    i5 |= 12582912;
                    z6 = z4;
                } else {
                    z6 = z4;
                    if ((i3 & 12582912) == 0) {
                        if (composerMo14944y.mo14938s(z6)) {
                            i14 = 8388608;
                        } else {
                            i14 = 4194304;
                        }
                        i5 |= i14;
                    }
                }
                if ((i3 & 100663296) != 0) {
                    i5 |= ((i4 & 128) == 0 || !composerMo14944y.mo14935p(navigationBarItemColors)) ? 33554432 : 67108864;
                }
                i15 = 256 & i4;
                if (i15 != 0) {
                    i5 |= DriveFile.MODE_READ_WRITE;
                } else if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                    if (composerMo14944y.mo14935p(mutableInteractionSource)) {
                        i16 = DriveFile.MODE_WRITE_ONLY;
                    } else {
                        i16 = DriveFile.MODE_READ_ONLY;
                    }
                    i5 |= i16;
                }
                if ((i5 & 306783379) == 306783378) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i7 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier;
                        }
                        if (i9 != 0) {
                            z5 = true;
                        }
                        if (i11 != 0) {
                            function4 = null;
                        }
                        if (i13 != 0) {
                            z6 = true;
                        }
                        if ((128 & i4) != 0) {
                            navigationBarItemColorsM12149a = NavigationBarItemDefaults.f18711a.m12149a(composerMo14944y, 6);
                            i5 &= -234881025;
                        } else {
                            navigationBarItemColorsM12149a = navigationBarItemColors;
                        }
                        if (i15 != 0) {
                            i17 = i5;
                            mutableInteractionSource2 = null;
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                            i17 = i5;
                        }
                    } else {
                        if (i7 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier;
                        }
                        if (i9 != 0) {
                            z5 = true;
                        }
                        if (i11 != 0) {
                            function4 = null;
                        }
                        if (i13 != 0) {
                            z6 = true;
                        }
                        if ((128 & i4) != 0) {
                            navigationBarItemColorsM12149a = NavigationBarItemDefaults.f18711a.m12149a(composerMo14944y, 6);
                            i5 &= -234881025;
                        } else {
                            navigationBarItemColorsM12149a = navigationBarItemColors;
                        }
                        if (i15 != 0) {
                            i17 = i5;
                            mutableInteractionSource2 = null;
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                            i17 = i5;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-663510974, i17, -1, "androidx.compose.material3.NavigationBarItem (NavigationBar.kt:181)");
                    }
                    composerMo14944y.mo14936q(-103235253);
                    if (mutableInteractionSource2 == null) {
                        objMo14909L5 = composerMo14944y.mo14909L();
                        if (objMo14909L5 == Composer.INSTANCE.m14946a()) {
                            objMo14909L5 = InteractionSourceKt.m4968a();
                            composerMo14944y.mo14902E(objMo14909L5);
                        }
                        mutableInteractionSource3 = (MutableInteractionSource) objMo14909L5;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                    composerMo14944y.mo14933n();
                    final NavigationBarItemColors navigationBarItemColors6 = navigationBarItemColorsM12149a;
                    final boolean z15 = z5;
                    final Function2 function10 = function4;
                    final boolean z16 = z6;
                    mutableInteractionSource4 = mutableInteractionSource2;
                    ComposableLambda composableLambdaM16516e8 = ComposableLambdaKt.m16516e(-1419576100, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$styledIcon$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: c */
                        private static final long m12174c(State state) {
                            return ((Color) state.getValue()).getValue();
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12175b(Composer composer2, int i18) {
                            if ((i18 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1419576100, i18, -1, "androidx.compose.material3.NavigationBarItem.<anonymous> (NavigationBar.kt:186)");
                            }
                            State stateM3128a = SingleValueAnimationKt.m3128a(navigationBarItemColors6.m12147b(z2, z15), AnimationSpecKt.m3258n(100, 0, null, 6, null), null, null, composer2, 48, 12);
                            Modifier modifierM21745a = (function10 == null || !(z16 || z2)) ? Modifier.INSTANCE : SemanticsModifierKt.m21745a(Modifier.INSTANCE, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$styledIcon$1.1
                                /* JADX INFO: renamed from: b */
                                public final void m12176b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m12176b((SemanticsPropertyReceiver) obj);
                                    return Unit.f175455a;
                                }
                            });
                            Function2 function11 = function2;
                            MeasurePolicy measurePolicyM5080h3 = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                            int iM14891a2 = ComposablesKt.m14891a(composer2, 0);
                            CompositionLocalMap compositionLocalMapMo14923d3 = composer2.mo14923d();
                            Modifier modifierM16934e3 = ComposedModifierKt.m16934e(composer2, modifierM21745a);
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
                            Updater.m15877e(composerM15873a2, measurePolicyM5080h3, companion4.m19971c());
                            Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d3, companion4.m19973e());
                            Function2 function2M19970b2 = companion4.m19970b();
                            if (composerM15873a2.getInserting() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                                composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                                composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                            }
                            Updater.m15877e(composerM15873a2, modifierM16934e3, companion4.m19972d());
                            BoxScopeInstance boxScopeInstance3 = BoxScopeInstance.f7298a;
                            CompositionLocalKt.m15169b(ContentColorKt.m11360a().m15383d(Color.m17822h(m12174c(stateM3128a))), function11, composer2, ProvidedValue.f24868i);
                            composer2.mo14926g();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12175b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54);
                    composerMo14944y.mo14936q(-103209106);
                    if (function4 == null) {
                        composableLambdaM16516e = null;
                    } else {
                        composableLambdaM16516e = ComposableLambdaKt.m16516e(1644987592, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$styledLabel$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: c */
                            private static final long m12177c(State state) {
                                return ((Color) state.getValue()).getValue();
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12178b(Composer composer2, int i18) {
                                if ((i18 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(1644987592, i18, -1, "androidx.compose.material3.NavigationBarItem.<anonymous>.<anonymous> (NavigationBar.kt:201)");
                                }
                                ProvideContentColorTextStyleKt.m13848a(m12177c(SingleValueAnimationKt.m3128a(navigationBarItemColorsM12149a.m12148c(z2, z5), AnimationSpecKt.m3258n(100, 0, null, 6, null), null, null, composer2, 48, 12)), TypographyKt.m13460c(NavigationBarTokens.f23577a.m14375l(), composer2, 6), function4, composer2, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m12178b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54);
                    }
                    composerMo14944y.mo14933n();
                    objMo14909L = composerMo14944y.mo14909L();
                    companion = Composer.INSTANCE;
                    if (objMo14909L == companion.m14946a()) {
                        objMo14909L = SnapshotIntStateKt.m15798a(0);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    mutableIntState = (MutableIntState) objMo14909L;
                    Modifier modifier7 = modifier3;
                    Function2 function11 = function4;
                    boolean z17 = z5;
                    Modifier modifierM5683a3 = AbstractC0724e.m5683a(rowScope, SizeKt.m5456b(SelectableKt.m6835a(modifier3, z2, mutableInteractionSource3, null, z5, Role.m21687h(Role.INSTANCE.m21700g()), function0), 0.0f, f18712a, 1, null), 1.0f, false, 2, null);
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (objMo14909L2 == companion.m14946a()) {
                        objMo14909L2 = new Function1<IntSize, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$1$1
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12168b(long j3) {
                                NavigationBarKt.m12154d(mutableIntState, IntSize.m23637g(j3));
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m12168b(((IntSize) obj).getPackedValue());
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    Modifier modifierM19773a3 = OnRemeasuredModifierKt.m19773a(modifierM5683a3, (Function1) objMo14909L2);
                    MeasurePolicy measurePolicyM5080h3 = BoxKt.m5080h(Alignment.INSTANCE.m16913e(), true);
                    iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                    CompositionLocalMap compositionLocalMapMo14923d3 = composerMo14944y.mo14923d();
                    Modifier modifierM16934e3 = ComposedModifierKt.m16934e(composerMo14944y, modifierM19773a3);
                    ComposeUiNode.Companion companion4 = ComposeUiNode.INSTANCE;
                    function0M19969a = companion4.m19969a();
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
                    Updater.m15877e(composerM15873a, measurePolicyM5080h3, companion4.m19971c());
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d3, companion4.m19973e());
                    function2M19970b = companion4.m19970b();
                    if (composerM15873a.getInserting()) {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    } else {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    }
                    Updater.m15877e(composerM15873a, modifierM16934e3, companion4.m19972d());
                    BoxScopeInstance boxScopeInstance3 = BoxScopeInstance.f7298a;
                    if (z2) {
                        f3 = 1.0f;
                    } else {
                        f3 = 0.0f;
                    }
                    stateM3212d = AnimateAsStateKt.m3212d(f3, AnimationSpecKt.m3258n(100, 0, null, 6, null), 0.0f, null, null, composerMo14944y, 48, 28);
                    Density density3 = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                    jM17475a = OffsetKt.m17475a((m12153c(mutableIntState) - density3.mo4391b1(NavigationBarTokens.f23577a.m14368e())) / 2, density3.mo4383D1(f18717f));
                    Unit unit3 = Unit.f175455a;
                    zMo14935p = composerMo14944y.mo14935p(mutableInteractionSource3) | composerMo14944y.mo14941v(jM17475a);
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (zMo14935p) {
                        objMo14909L3 = new MappedInteractionSource(mutableInteractionSource3, jM17475a, null);
                        composerMo14944y.mo14902E(objMo14909L3);
                    } else {
                        objMo14909L3 = new MappedInteractionSource(mutableInteractionSource3, jM17475a, null);
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    final MappedInteractionSource mappedInteractionSource3 = (MappedInteractionSource) objMo14909L3;
                    ComposableLambda composableLambdaM16516e9 = ComposableLambdaKt.m16516e(691730997, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$2$indicatorRipple$1
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12172b(Composer composer2, int i18) {
                            if ((i18 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(691730997, i18, -1, "androidx.compose.material3.NavigationBarItem.<anonymous>.<anonymous> (NavigationBar.kt:257)");
                            }
                            BoxKt.m5073a(IndicationKt.m4097b(ClipKt.m17131a(LayoutIdKt.m19667b(Modifier.INSTANCE, "indicatorRipple"), ShapesKt.m12687e(NavigationBarTokens.f23577a.m14367d(), composer2, 6)), mappedInteractionSource3, RippleKt.m12530d(false, 0.0f, 0L, composer2, 0, 7)), composer2, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12172b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54);
                    ComposableLambda composableLambdaM16516e10 = ComposableLambdaKt.m16516e(-474426875, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$2$indicator$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12170b(Composer composer2, int i18) {
                            if ((i18 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-474426875, i18, -1, "androidx.compose.material3.NavigationBarItem.<anonymous>.<anonymous> (NavigationBar.kt:265)");
                            }
                            Modifier modifierM19667b = LayoutIdKt.m19667b(Modifier.INSTANCE, "indicator");
                            boolean zMo14935p3 = composer2.mo14935p(stateM3212d);
                            final State state = stateM3212d;
                            Object objMo14909L6 = composer2.mo14909L();
                            if (zMo14935p3 || objMo14909L6 == Composer.INSTANCE.m14946a()) {
                                objMo14909L6 = new Function1<GraphicsLayerScope, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$2$indicator$1$1$1
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m12171b(GraphicsLayerScope graphicsLayerScope) {
                                        graphicsLayerScope.mo17924c(((Number) state.getValue()).floatValue());
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m12171b((GraphicsLayerScope) obj);
                                        return Unit.f175455a;
                                    }
                                };
                                composer2.mo14902E(objMo14909L6);
                            }
                            BoxKt.m5073a(BackgroundKt.m3851a(GraphicsLayerModifierKt.m17909a(modifierM19667b, (Function1) objMo14909L6), navigationBarItemColorsM12149a.getSelectedIndicatorColor(), ShapesKt.m12687e(NavigationBarTokens.f23577a.m14367d(), composer2, 6)), composer2, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12170b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54);
                    zMo14935p2 = composerMo14944y.mo14935p(stateM3212d);
                    objMo14909L4 = composerMo14944y.mo14909L();
                    if (zMo14935p2) {
                        objMo14909L4 = new Function0<Float>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$2$2$1
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Float invoke() {
                                return (Float) stateM3212d.getValue();
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L4);
                    } else {
                        objMo14909L4 = new Function0<Float>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$2$2$1
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Float invoke() {
                                return (Float) stateM3212d.getValue();
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L4);
                    }
                    m12155e(composableLambdaM16516e9, composableLambdaM16516e10, composableLambdaM16516e8, composableLambdaM16516e, z6, (Function0) objMo14909L4, composerMo14944y, ((i17 >> 9) & 57344) | 438);
                    composerMo14944y.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    navigationBarItemColors2 = navigationBarItemColorsM12149a;
                    z7 = z6;
                    modifier4 = modifier7;
                    function5 = function11;
                    z8 = z17;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i7 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier;
                        }
                        if (i9 != 0) {
                            z5 = true;
                        }
                        if (i11 != 0) {
                            function4 = null;
                        }
                        if (i13 != 0) {
                            z6 = true;
                        }
                        if ((128 & i4) != 0) {
                            navigationBarItemColorsM12149a = NavigationBarItemDefaults.f18711a.m12149a(composerMo14944y, 6);
                            i5 &= -234881025;
                        } else {
                            navigationBarItemColorsM12149a = navigationBarItemColors;
                        }
                        if (i15 != 0) {
                            i17 = i5;
                            mutableInteractionSource2 = null;
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                            i17 = i5;
                        }
                    } else {
                        if (i7 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier;
                        }
                        if (i9 != 0) {
                            z5 = true;
                        }
                        if (i11 != 0) {
                            function4 = null;
                        }
                        if (i13 != 0) {
                            z6 = true;
                        }
                        if ((128 & i4) != 0) {
                            navigationBarItemColorsM12149a = NavigationBarItemDefaults.f18711a.m12149a(composerMo14944y, 6);
                            i5 &= -234881025;
                        } else {
                            navigationBarItemColorsM12149a = navigationBarItemColors;
                        }
                        if (i15 != 0) {
                            i17 = i5;
                            mutableInteractionSource2 = null;
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                            i17 = i5;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-663510974, i17, -1, "androidx.compose.material3.NavigationBarItem (NavigationBar.kt:181)");
                    }
                    composerMo14944y.mo14936q(-103235253);
                    if (mutableInteractionSource2 == null) {
                        objMo14909L5 = composerMo14944y.mo14909L();
                        if (objMo14909L5 == Composer.INSTANCE.m14946a()) {
                            objMo14909L5 = InteractionSourceKt.m4968a();
                            composerMo14944y.mo14902E(objMo14909L5);
                        }
                        mutableInteractionSource3 = (MutableInteractionSource) objMo14909L5;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                    composerMo14944y.mo14933n();
                    final NavigationBarItemColors navigationBarItemColors7 = navigationBarItemColorsM12149a;
                    final boolean z18 = z5;
                    final Function2 function12 = function4;
                    final boolean z19 = z6;
                    mutableInteractionSource4 = mutableInteractionSource2;
                    ComposableLambda composableLambdaM16516e11 = ComposableLambdaKt.m16516e(-1419576100, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$styledIcon$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: c */
                        private static final long m12174c(State state) {
                            return ((Color) state.getValue()).getValue();
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12175b(Composer composer2, int i18) {
                            if ((i18 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1419576100, i18, -1, "androidx.compose.material3.NavigationBarItem.<anonymous> (NavigationBar.kt:186)");
                            }
                            State stateM3128a = SingleValueAnimationKt.m3128a(navigationBarItemColors7.m12147b(z2, z18), AnimationSpecKt.m3258n(100, 0, null, 6, null), null, null, composer2, 48, 12);
                            Modifier modifierM21745a = (function12 == null || !(z19 || z2)) ? Modifier.INSTANCE : SemanticsModifierKt.m21745a(Modifier.INSTANCE, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$styledIcon$1.1
                                /* JADX INFO: renamed from: b */
                                public final void m12176b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m12176b((SemanticsPropertyReceiver) obj);
                                    return Unit.f175455a;
                                }
                            });
                            Function2 function13 = function2;
                            MeasurePolicy measurePolicyM5080h4 = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                            int iM14891a2 = ComposablesKt.m14891a(composer2, 0);
                            CompositionLocalMap compositionLocalMapMo14923d4 = composer2.mo14923d();
                            Modifier modifierM16934e4 = ComposedModifierKt.m16934e(composer2, modifierM21745a);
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
                            Updater.m15877e(composerM15873a2, measurePolicyM5080h4, companion5.m19971c());
                            Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d4, companion5.m19973e());
                            Function2 function2M19970b2 = companion5.m19970b();
                            if (composerM15873a2.getInserting() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                                composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                                composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                            }
                            Updater.m15877e(composerM15873a2, modifierM16934e4, companion5.m19972d());
                            BoxScopeInstance boxScopeInstance4 = BoxScopeInstance.f7298a;
                            CompositionLocalKt.m15169b(ContentColorKt.m11360a().m15383d(Color.m17822h(m12174c(stateM3128a))), function13, composer2, ProvidedValue.f24868i);
                            composer2.mo14926g();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12175b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54);
                    composerMo14944y.mo14936q(-103209106);
                    if (function4 == null) {
                        composableLambdaM16516e = null;
                    } else {
                        composableLambdaM16516e = ComposableLambdaKt.m16516e(1644987592, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$styledLabel$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: c */
                            private static final long m12177c(State state) {
                                return ((Color) state.getValue()).getValue();
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12178b(Composer composer2, int i18) {
                                if ((i18 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(1644987592, i18, -1, "androidx.compose.material3.NavigationBarItem.<anonymous>.<anonymous> (NavigationBar.kt:201)");
                                }
                                ProvideContentColorTextStyleKt.m13848a(m12177c(SingleValueAnimationKt.m3128a(navigationBarItemColorsM12149a.m12148c(z2, z5), AnimationSpecKt.m3258n(100, 0, null, 6, null), null, null, composer2, 48, 12)), TypographyKt.m13460c(NavigationBarTokens.f23577a.m14375l(), composer2, 6), function4, composer2, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m12178b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54);
                    }
                    composerMo14944y.mo14933n();
                    objMo14909L = composerMo14944y.mo14909L();
                    companion = Composer.INSTANCE;
                    if (objMo14909L == companion.m14946a()) {
                        objMo14909L = SnapshotIntStateKt.m15798a(0);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    mutableIntState = (MutableIntState) objMo14909L;
                    Modifier modifier8 = modifier3;
                    Function2 function13 = function4;
                    boolean z110 = z5;
                    Modifier modifierM5683a4 = AbstractC0724e.m5683a(rowScope, SizeKt.m5456b(SelectableKt.m6835a(modifier3, z2, mutableInteractionSource3, null, z5, Role.m21687h(Role.INSTANCE.m21700g()), function0), 0.0f, f18712a, 1, null), 1.0f, false, 2, null);
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (objMo14909L2 == companion.m14946a()) {
                        objMo14909L2 = new Function1<IntSize, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$1$1
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12168b(long j3) {
                                NavigationBarKt.m12154d(mutableIntState, IntSize.m23637g(j3));
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m12168b(((IntSize) obj).getPackedValue());
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    Modifier modifierM19773a4 = OnRemeasuredModifierKt.m19773a(modifierM5683a4, (Function1) objMo14909L2);
                    MeasurePolicy measurePolicyM5080h4 = BoxKt.m5080h(Alignment.INSTANCE.m16913e(), true);
                    iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                    CompositionLocalMap compositionLocalMapMo14923d4 = composerMo14944y.mo14923d();
                    Modifier modifierM16934e4 = ComposedModifierKt.m16934e(composerMo14944y, modifierM19773a4);
                    ComposeUiNode.Companion companion5 = ComposeUiNode.INSTANCE;
                    function0M19969a = companion5.m19969a();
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
                    Updater.m15877e(composerM15873a, measurePolicyM5080h4, companion5.m19971c());
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d4, companion5.m19973e());
                    function2M19970b = companion5.m19970b();
                    if (composerM15873a.getInserting()) {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    } else {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    }
                    Updater.m15877e(composerM15873a, modifierM16934e4, companion5.m19972d());
                    BoxScopeInstance boxScopeInstance4 = BoxScopeInstance.f7298a;
                    if (z2) {
                        f3 = 1.0f;
                    } else {
                        f3 = 0.0f;
                    }
                    stateM3212d = AnimateAsStateKt.m3212d(f3, AnimationSpecKt.m3258n(100, 0, null, 6, null), 0.0f, null, null, composerMo14944y, 48, 28);
                    Density density4 = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                    jM17475a = OffsetKt.m17475a((m12153c(mutableIntState) - density4.mo4391b1(NavigationBarTokens.f23577a.m14368e())) / 2, density4.mo4383D1(f18717f));
                    Unit unit4 = Unit.f175455a;
                    zMo14935p = composerMo14944y.mo14935p(mutableInteractionSource3) | composerMo14944y.mo14941v(jM17475a);
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (zMo14935p) {
                        objMo14909L3 = new MappedInteractionSource(mutableInteractionSource3, jM17475a, null);
                        composerMo14944y.mo14902E(objMo14909L3);
                    } else {
                        objMo14909L3 = new MappedInteractionSource(mutableInteractionSource3, jM17475a, null);
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    final MappedInteractionSource mappedInteractionSource4 = (MappedInteractionSource) objMo14909L3;
                    ComposableLambda composableLambdaM16516e12 = ComposableLambdaKt.m16516e(691730997, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$2$indicatorRipple$1
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12172b(Composer composer2, int i18) {
                            if ((i18 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(691730997, i18, -1, "androidx.compose.material3.NavigationBarItem.<anonymous>.<anonymous> (NavigationBar.kt:257)");
                            }
                            BoxKt.m5073a(IndicationKt.m4097b(ClipKt.m17131a(LayoutIdKt.m19667b(Modifier.INSTANCE, "indicatorRipple"), ShapesKt.m12687e(NavigationBarTokens.f23577a.m14367d(), composer2, 6)), mappedInteractionSource4, RippleKt.m12530d(false, 0.0f, 0L, composer2, 0, 7)), composer2, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12172b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54);
                    ComposableLambda composableLambdaM16516e13 = ComposableLambdaKt.m16516e(-474426875, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$2$indicator$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12170b(Composer composer2, int i18) {
                            if ((i18 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-474426875, i18, -1, "androidx.compose.material3.NavigationBarItem.<anonymous>.<anonymous> (NavigationBar.kt:265)");
                            }
                            Modifier modifierM19667b = LayoutIdKt.m19667b(Modifier.INSTANCE, "indicator");
                            boolean zMo14935p3 = composer2.mo14935p(stateM3212d);
                            final State state = stateM3212d;
                            Object objMo14909L6 = composer2.mo14909L();
                            if (zMo14935p3 || objMo14909L6 == Composer.INSTANCE.m14946a()) {
                                objMo14909L6 = new Function1<GraphicsLayerScope, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$2$indicator$1$1$1
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m12171b(GraphicsLayerScope graphicsLayerScope) {
                                        graphicsLayerScope.mo17924c(((Number) state.getValue()).floatValue());
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m12171b((GraphicsLayerScope) obj);
                                        return Unit.f175455a;
                                    }
                                };
                                composer2.mo14902E(objMo14909L6);
                            }
                            BoxKt.m5073a(BackgroundKt.m3851a(GraphicsLayerModifierKt.m17909a(modifierM19667b, (Function1) objMo14909L6), navigationBarItemColorsM12149a.getSelectedIndicatorColor(), ShapesKt.m12687e(NavigationBarTokens.f23577a.m14367d(), composer2, 6)), composer2, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12170b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54);
                    zMo14935p2 = composerMo14944y.mo14935p(stateM3212d);
                    objMo14909L4 = composerMo14944y.mo14909L();
                    if (zMo14935p2) {
                        objMo14909L4 = new Function0<Float>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$2$2$1
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Float invoke() {
                                return (Float) stateM3212d.getValue();
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L4);
                    } else {
                        objMo14909L4 = new Function0<Float>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$2$2$1
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Float invoke() {
                                return (Float) stateM3212d.getValue();
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L4);
                    }
                    m12155e(composableLambdaM16516e12, composableLambdaM16516e13, composableLambdaM16516e11, composableLambdaM16516e, z6, (Function0) objMo14909L4, composerMo14944y, ((i17 >> 9) & 57344) | 438);
                    composerMo14944y.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    navigationBarItemColors2 = navigationBarItemColorsM12149a;
                    z7 = z6;
                    modifier4 = modifier8;
                    function5 = function13;
                    z8 = z110;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final NavigationBarItemColors navigationBarItemColors8 = navigationBarItemColors2;
                    final MutableInteractionSource mutableInteractionSource6 = mutableInteractionSource4;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12173b(Composer composer2, int i18) {
                            NavigationBarKt.m12152b(rowScope, z2, function0, function2, modifier4, z8, function5, z7, navigationBarItemColors8, mutableInteractionSource6, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12173b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 3072;
            i7 = i4 & 8;
            if (i7 != 0) {
                if ((i3 & 24576) == 0) {
                    modifier2 = modifier;
                    if (composerMo14944y.mo14935p(modifier2)) {
                        i8 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i8 = Segment.SIZE;
                    }
                    i5 |= i8;
                }
                i9 = 16 & i4;
                if (i9 != 0) {
                    i5 |= 196608;
                    z5 = z3;
                } else {
                    z5 = z3;
                    if ((i3 & 196608) == 0) {
                        if (composerMo14944y.mo14938s(z5)) {
                            i10 = 131072;
                        } else {
                            i10 = 65536;
                        }
                        i5 |= i10;
                    }
                }
                i11 = 32 & i4;
                if (i11 != 0) {
                    i5 |= 1572864;
                    function4 = function3;
                } else {
                    function4 = function3;
                    if ((i3 & 1572864) == 0) {
                        if (composerMo14944y.mo14911N(function4)) {
                            i12 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                        } else {
                            i12 = 524288;
                        }
                        i5 |= i12;
                    }
                }
                i13 = i4 & 64;
                if (i13 != 0) {
                    i5 |= 12582912;
                    z6 = z4;
                } else {
                    z6 = z4;
                    if ((i3 & 12582912) == 0) {
                        if (composerMo14944y.mo14938s(z6)) {
                            i14 = 8388608;
                        } else {
                            i14 = 4194304;
                        }
                        i5 |= i14;
                    }
                }
                if ((i3 & 100663296) != 0) {
                    i5 |= ((i4 & 128) == 0 || !composerMo14944y.mo14935p(navigationBarItemColors)) ? 33554432 : 67108864;
                }
                i15 = 256 & i4;
                if (i15 != 0) {
                    i5 |= DriveFile.MODE_READ_WRITE;
                } else if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                    if (composerMo14944y.mo14935p(mutableInteractionSource)) {
                        i16 = DriveFile.MODE_WRITE_ONLY;
                    } else {
                        i16 = DriveFile.MODE_READ_ONLY;
                    }
                    i5 |= i16;
                }
                if ((i5 & 306783379) == 306783378) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i7 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier;
                        }
                        if (i9 != 0) {
                            z5 = true;
                        }
                        if (i11 != 0) {
                            function4 = null;
                        }
                        if (i13 != 0) {
                            z6 = true;
                        }
                        if ((128 & i4) != 0) {
                            navigationBarItemColorsM12149a = NavigationBarItemDefaults.f18711a.m12149a(composerMo14944y, 6);
                            i5 &= -234881025;
                        } else {
                            navigationBarItemColorsM12149a = navigationBarItemColors;
                        }
                        if (i15 != 0) {
                            i17 = i5;
                            mutableInteractionSource2 = null;
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                            i17 = i5;
                        }
                    } else {
                        if (i7 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier;
                        }
                        if (i9 != 0) {
                            z5 = true;
                        }
                        if (i11 != 0) {
                            function4 = null;
                        }
                        if (i13 != 0) {
                            z6 = true;
                        }
                        if ((128 & i4) != 0) {
                            navigationBarItemColorsM12149a = NavigationBarItemDefaults.f18711a.m12149a(composerMo14944y, 6);
                            i5 &= -234881025;
                        } else {
                            navigationBarItemColorsM12149a = navigationBarItemColors;
                        }
                        if (i15 != 0) {
                            i17 = i5;
                            mutableInteractionSource2 = null;
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                            i17 = i5;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-663510974, i17, -1, "androidx.compose.material3.NavigationBarItem (NavigationBar.kt:181)");
                    }
                    composerMo14944y.mo14936q(-103235253);
                    if (mutableInteractionSource2 == null) {
                        objMo14909L5 = composerMo14944y.mo14909L();
                        if (objMo14909L5 == Composer.INSTANCE.m14946a()) {
                            objMo14909L5 = InteractionSourceKt.m4968a();
                            composerMo14944y.mo14902E(objMo14909L5);
                        }
                        mutableInteractionSource3 = (MutableInteractionSource) objMo14909L5;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                    composerMo14944y.mo14933n();
                    final NavigationBarItemColors navigationBarItemColors9 = navigationBarItemColorsM12149a;
                    final boolean z111 = z5;
                    final Function2 function14 = function4;
                    final boolean z112 = z6;
                    mutableInteractionSource4 = mutableInteractionSource2;
                    ComposableLambda composableLambdaM16516e14 = ComposableLambdaKt.m16516e(-1419576100, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$styledIcon$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: c */
                        private static final long m12174c(State state) {
                            return ((Color) state.getValue()).getValue();
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12175b(Composer composer2, int i18) {
                            if ((i18 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1419576100, i18, -1, "androidx.compose.material3.NavigationBarItem.<anonymous> (NavigationBar.kt:186)");
                            }
                            State stateM3128a = SingleValueAnimationKt.m3128a(navigationBarItemColors9.m12147b(z2, z111), AnimationSpecKt.m3258n(100, 0, null, 6, null), null, null, composer2, 48, 12);
                            Modifier modifierM21745a = (function14 == null || !(z112 || z2)) ? Modifier.INSTANCE : SemanticsModifierKt.m21745a(Modifier.INSTANCE, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$styledIcon$1.1
                                /* JADX INFO: renamed from: b */
                                public final void m12176b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m12176b((SemanticsPropertyReceiver) obj);
                                    return Unit.f175455a;
                                }
                            });
                            Function2 function15 = function2;
                            MeasurePolicy measurePolicyM5080h5 = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                            int iM14891a2 = ComposablesKt.m14891a(composer2, 0);
                            CompositionLocalMap compositionLocalMapMo14923d5 = composer2.mo14923d();
                            Modifier modifierM16934e5 = ComposedModifierKt.m16934e(composer2, modifierM21745a);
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
                            Updater.m15877e(composerM15873a2, measurePolicyM5080h5, companion6.m19971c());
                            Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d5, companion6.m19973e());
                            Function2 function2M19970b2 = companion6.m19970b();
                            if (composerM15873a2.getInserting() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                                composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                                composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                            }
                            Updater.m15877e(composerM15873a2, modifierM16934e5, companion6.m19972d());
                            BoxScopeInstance boxScopeInstance5 = BoxScopeInstance.f7298a;
                            CompositionLocalKt.m15169b(ContentColorKt.m11360a().m15383d(Color.m17822h(m12174c(stateM3128a))), function15, composer2, ProvidedValue.f24868i);
                            composer2.mo14926g();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12175b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54);
                    composerMo14944y.mo14936q(-103209106);
                    if (function4 == null) {
                        composableLambdaM16516e = null;
                    } else {
                        composableLambdaM16516e = ComposableLambdaKt.m16516e(1644987592, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$styledLabel$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: c */
                            private static final long m12177c(State state) {
                                return ((Color) state.getValue()).getValue();
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12178b(Composer composer2, int i18) {
                                if ((i18 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(1644987592, i18, -1, "androidx.compose.material3.NavigationBarItem.<anonymous>.<anonymous> (NavigationBar.kt:201)");
                                }
                                ProvideContentColorTextStyleKt.m13848a(m12177c(SingleValueAnimationKt.m3128a(navigationBarItemColorsM12149a.m12148c(z2, z5), AnimationSpecKt.m3258n(100, 0, null, 6, null), null, null, composer2, 48, 12)), TypographyKt.m13460c(NavigationBarTokens.f23577a.m14375l(), composer2, 6), function4, composer2, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m12178b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54);
                    }
                    composerMo14944y.mo14933n();
                    objMo14909L = composerMo14944y.mo14909L();
                    companion = Composer.INSTANCE;
                    if (objMo14909L == companion.m14946a()) {
                        objMo14909L = SnapshotIntStateKt.m15798a(0);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    mutableIntState = (MutableIntState) objMo14909L;
                    Modifier modifier9 = modifier3;
                    Function2 function15 = function4;
                    boolean z113 = z5;
                    Modifier modifierM5683a5 = AbstractC0724e.m5683a(rowScope, SizeKt.m5456b(SelectableKt.m6835a(modifier3, z2, mutableInteractionSource3, null, z5, Role.m21687h(Role.INSTANCE.m21700g()), function0), 0.0f, f18712a, 1, null), 1.0f, false, 2, null);
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (objMo14909L2 == companion.m14946a()) {
                        objMo14909L2 = new Function1<IntSize, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$1$1
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12168b(long j3) {
                                NavigationBarKt.m12154d(mutableIntState, IntSize.m23637g(j3));
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m12168b(((IntSize) obj).getPackedValue());
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    Modifier modifierM19773a5 = OnRemeasuredModifierKt.m19773a(modifierM5683a5, (Function1) objMo14909L2);
                    MeasurePolicy measurePolicyM5080h5 = BoxKt.m5080h(Alignment.INSTANCE.m16913e(), true);
                    iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                    CompositionLocalMap compositionLocalMapMo14923d5 = composerMo14944y.mo14923d();
                    Modifier modifierM16934e5 = ComposedModifierKt.m16934e(composerMo14944y, modifierM19773a5);
                    ComposeUiNode.Companion companion6 = ComposeUiNode.INSTANCE;
                    function0M19969a = companion6.m19969a();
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
                    Updater.m15877e(composerM15873a, measurePolicyM5080h5, companion6.m19971c());
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d5, companion6.m19973e());
                    function2M19970b = companion6.m19970b();
                    if (composerM15873a.getInserting()) {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    } else {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    }
                    Updater.m15877e(composerM15873a, modifierM16934e5, companion6.m19972d());
                    BoxScopeInstance boxScopeInstance5 = BoxScopeInstance.f7298a;
                    if (z2) {
                        f3 = 1.0f;
                    } else {
                        f3 = 0.0f;
                    }
                    stateM3212d = AnimateAsStateKt.m3212d(f3, AnimationSpecKt.m3258n(100, 0, null, 6, null), 0.0f, null, null, composerMo14944y, 48, 28);
                    Density density5 = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                    jM17475a = OffsetKt.m17475a((m12153c(mutableIntState) - density5.mo4391b1(NavigationBarTokens.f23577a.m14368e())) / 2, density5.mo4383D1(f18717f));
                    Unit unit5 = Unit.f175455a;
                    zMo14935p = composerMo14944y.mo14935p(mutableInteractionSource3) | composerMo14944y.mo14941v(jM17475a);
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (zMo14935p) {
                        objMo14909L3 = new MappedInteractionSource(mutableInteractionSource3, jM17475a, null);
                        composerMo14944y.mo14902E(objMo14909L3);
                    } else {
                        objMo14909L3 = new MappedInteractionSource(mutableInteractionSource3, jM17475a, null);
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    final MappedInteractionSource mappedInteractionSource5 = (MappedInteractionSource) objMo14909L3;
                    ComposableLambda composableLambdaM16516e15 = ComposableLambdaKt.m16516e(691730997, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$2$indicatorRipple$1
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12172b(Composer composer2, int i18) {
                            if ((i18 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(691730997, i18, -1, "androidx.compose.material3.NavigationBarItem.<anonymous>.<anonymous> (NavigationBar.kt:257)");
                            }
                            BoxKt.m5073a(IndicationKt.m4097b(ClipKt.m17131a(LayoutIdKt.m19667b(Modifier.INSTANCE, "indicatorRipple"), ShapesKt.m12687e(NavigationBarTokens.f23577a.m14367d(), composer2, 6)), mappedInteractionSource5, RippleKt.m12530d(false, 0.0f, 0L, composer2, 0, 7)), composer2, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12172b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54);
                    ComposableLambda composableLambdaM16516e16 = ComposableLambdaKt.m16516e(-474426875, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$2$indicator$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12170b(Composer composer2, int i18) {
                            if ((i18 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-474426875, i18, -1, "androidx.compose.material3.NavigationBarItem.<anonymous>.<anonymous> (NavigationBar.kt:265)");
                            }
                            Modifier modifierM19667b = LayoutIdKt.m19667b(Modifier.INSTANCE, "indicator");
                            boolean zMo14935p3 = composer2.mo14935p(stateM3212d);
                            final State state = stateM3212d;
                            Object objMo14909L6 = composer2.mo14909L();
                            if (zMo14935p3 || objMo14909L6 == Composer.INSTANCE.m14946a()) {
                                objMo14909L6 = new Function1<GraphicsLayerScope, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$2$indicator$1$1$1
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m12171b(GraphicsLayerScope graphicsLayerScope) {
                                        graphicsLayerScope.mo17924c(((Number) state.getValue()).floatValue());
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m12171b((GraphicsLayerScope) obj);
                                        return Unit.f175455a;
                                    }
                                };
                                composer2.mo14902E(objMo14909L6);
                            }
                            BoxKt.m5073a(BackgroundKt.m3851a(GraphicsLayerModifierKt.m17909a(modifierM19667b, (Function1) objMo14909L6), navigationBarItemColorsM12149a.getSelectedIndicatorColor(), ShapesKt.m12687e(NavigationBarTokens.f23577a.m14367d(), composer2, 6)), composer2, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12170b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54);
                    zMo14935p2 = composerMo14944y.mo14935p(stateM3212d);
                    objMo14909L4 = composerMo14944y.mo14909L();
                    if (zMo14935p2) {
                        objMo14909L4 = new Function0<Float>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$2$2$1
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Float invoke() {
                                return (Float) stateM3212d.getValue();
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L4);
                    } else {
                        objMo14909L4 = new Function0<Float>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$2$2$1
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Float invoke() {
                                return (Float) stateM3212d.getValue();
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L4);
                    }
                    m12155e(composableLambdaM16516e15, composableLambdaM16516e16, composableLambdaM16516e14, composableLambdaM16516e, z6, (Function0) objMo14909L4, composerMo14944y, ((i17 >> 9) & 57344) | 438);
                    composerMo14944y.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    navigationBarItemColors2 = navigationBarItemColorsM12149a;
                    z7 = z6;
                    modifier4 = modifier9;
                    function5 = function15;
                    z8 = z113;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i7 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier;
                        }
                        if (i9 != 0) {
                            z5 = true;
                        }
                        if (i11 != 0) {
                            function4 = null;
                        }
                        if (i13 != 0) {
                            z6 = true;
                        }
                        if ((128 & i4) != 0) {
                            navigationBarItemColorsM12149a = NavigationBarItemDefaults.f18711a.m12149a(composerMo14944y, 6);
                            i5 &= -234881025;
                        } else {
                            navigationBarItemColorsM12149a = navigationBarItemColors;
                        }
                        if (i15 != 0) {
                            i17 = i5;
                            mutableInteractionSource2 = null;
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                            i17 = i5;
                        }
                    } else {
                        if (i7 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier;
                        }
                        if (i9 != 0) {
                            z5 = true;
                        }
                        if (i11 != 0) {
                            function4 = null;
                        }
                        if (i13 != 0) {
                            z6 = true;
                        }
                        if ((128 & i4) != 0) {
                            navigationBarItemColorsM12149a = NavigationBarItemDefaults.f18711a.m12149a(composerMo14944y, 6);
                            i5 &= -234881025;
                        } else {
                            navigationBarItemColorsM12149a = navigationBarItemColors;
                        }
                        if (i15 != 0) {
                            i17 = i5;
                            mutableInteractionSource2 = null;
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                            i17 = i5;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-663510974, i17, -1, "androidx.compose.material3.NavigationBarItem (NavigationBar.kt:181)");
                    }
                    composerMo14944y.mo14936q(-103235253);
                    if (mutableInteractionSource2 == null) {
                        objMo14909L5 = composerMo14944y.mo14909L();
                        if (objMo14909L5 == Composer.INSTANCE.m14946a()) {
                            objMo14909L5 = InteractionSourceKt.m4968a();
                            composerMo14944y.mo14902E(objMo14909L5);
                        }
                        mutableInteractionSource3 = (MutableInteractionSource) objMo14909L5;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                    composerMo14944y.mo14933n();
                    final NavigationBarItemColors navigationBarItemColors10 = navigationBarItemColorsM12149a;
                    final boolean z114 = z5;
                    final Function2 function16 = function4;
                    final boolean z115 = z6;
                    mutableInteractionSource4 = mutableInteractionSource2;
                    ComposableLambda composableLambdaM16516e17 = ComposableLambdaKt.m16516e(-1419576100, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$styledIcon$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: c */
                        private static final long m12174c(State state) {
                            return ((Color) state.getValue()).getValue();
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12175b(Composer composer2, int i18) {
                            if ((i18 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1419576100, i18, -1, "androidx.compose.material3.NavigationBarItem.<anonymous> (NavigationBar.kt:186)");
                            }
                            State stateM3128a = SingleValueAnimationKt.m3128a(navigationBarItemColors10.m12147b(z2, z114), AnimationSpecKt.m3258n(100, 0, null, 6, null), null, null, composer2, 48, 12);
                            Modifier modifierM21745a = (function16 == null || !(z115 || z2)) ? Modifier.INSTANCE : SemanticsModifierKt.m21745a(Modifier.INSTANCE, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$styledIcon$1.1
                                /* JADX INFO: renamed from: b */
                                public final void m12176b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m12176b((SemanticsPropertyReceiver) obj);
                                    return Unit.f175455a;
                                }
                            });
                            Function2 function17 = function2;
                            MeasurePolicy measurePolicyM5080h6 = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                            int iM14891a2 = ComposablesKt.m14891a(composer2, 0);
                            CompositionLocalMap compositionLocalMapMo14923d6 = composer2.mo14923d();
                            Modifier modifierM16934e6 = ComposedModifierKt.m16934e(composer2, modifierM21745a);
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
                            Updater.m15877e(composerM15873a2, measurePolicyM5080h6, companion7.m19971c());
                            Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d6, companion7.m19973e());
                            Function2 function2M19970b2 = companion7.m19970b();
                            if (composerM15873a2.getInserting() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                                composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                                composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                            }
                            Updater.m15877e(composerM15873a2, modifierM16934e6, companion7.m19972d());
                            BoxScopeInstance boxScopeInstance6 = BoxScopeInstance.f7298a;
                            CompositionLocalKt.m15169b(ContentColorKt.m11360a().m15383d(Color.m17822h(m12174c(stateM3128a))), function17, composer2, ProvidedValue.f24868i);
                            composer2.mo14926g();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12175b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54);
                    composerMo14944y.mo14936q(-103209106);
                    if (function4 == null) {
                        composableLambdaM16516e = null;
                    } else {
                        composableLambdaM16516e = ComposableLambdaKt.m16516e(1644987592, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$styledLabel$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: c */
                            private static final long m12177c(State state) {
                                return ((Color) state.getValue()).getValue();
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12178b(Composer composer2, int i18) {
                                if ((i18 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(1644987592, i18, -1, "androidx.compose.material3.NavigationBarItem.<anonymous>.<anonymous> (NavigationBar.kt:201)");
                                }
                                ProvideContentColorTextStyleKt.m13848a(m12177c(SingleValueAnimationKt.m3128a(navigationBarItemColorsM12149a.m12148c(z2, z5), AnimationSpecKt.m3258n(100, 0, null, 6, null), null, null, composer2, 48, 12)), TypographyKt.m13460c(NavigationBarTokens.f23577a.m14375l(), composer2, 6), function4, composer2, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m12178b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54);
                    }
                    composerMo14944y.mo14933n();
                    objMo14909L = composerMo14944y.mo14909L();
                    companion = Composer.INSTANCE;
                    if (objMo14909L == companion.m14946a()) {
                        objMo14909L = SnapshotIntStateKt.m15798a(0);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    mutableIntState = (MutableIntState) objMo14909L;
                    Modifier modifier10 = modifier3;
                    Function2 function17 = function4;
                    boolean z116 = z5;
                    Modifier modifierM5683a6 = AbstractC0724e.m5683a(rowScope, SizeKt.m5456b(SelectableKt.m6835a(modifier3, z2, mutableInteractionSource3, null, z5, Role.m21687h(Role.INSTANCE.m21700g()), function0), 0.0f, f18712a, 1, null), 1.0f, false, 2, null);
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (objMo14909L2 == companion.m14946a()) {
                        objMo14909L2 = new Function1<IntSize, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$1$1
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12168b(long j3) {
                                NavigationBarKt.m12154d(mutableIntState, IntSize.m23637g(j3));
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m12168b(((IntSize) obj).getPackedValue());
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    Modifier modifierM19773a6 = OnRemeasuredModifierKt.m19773a(modifierM5683a6, (Function1) objMo14909L2);
                    MeasurePolicy measurePolicyM5080h6 = BoxKt.m5080h(Alignment.INSTANCE.m16913e(), true);
                    iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                    CompositionLocalMap compositionLocalMapMo14923d6 = composerMo14944y.mo14923d();
                    Modifier modifierM16934e6 = ComposedModifierKt.m16934e(composerMo14944y, modifierM19773a6);
                    ComposeUiNode.Companion companion7 = ComposeUiNode.INSTANCE;
                    function0M19969a = companion7.m19969a();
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
                    Updater.m15877e(composerM15873a, measurePolicyM5080h6, companion7.m19971c());
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d6, companion7.m19973e());
                    function2M19970b = companion7.m19970b();
                    if (composerM15873a.getInserting()) {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    } else {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    }
                    Updater.m15877e(composerM15873a, modifierM16934e6, companion7.m19972d());
                    BoxScopeInstance boxScopeInstance6 = BoxScopeInstance.f7298a;
                    if (z2) {
                        f3 = 1.0f;
                    } else {
                        f3 = 0.0f;
                    }
                    stateM3212d = AnimateAsStateKt.m3212d(f3, AnimationSpecKt.m3258n(100, 0, null, 6, null), 0.0f, null, null, composerMo14944y, 48, 28);
                    Density density6 = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                    jM17475a = OffsetKt.m17475a((m12153c(mutableIntState) - density6.mo4391b1(NavigationBarTokens.f23577a.m14368e())) / 2, density6.mo4383D1(f18717f));
                    Unit unit6 = Unit.f175455a;
                    zMo14935p = composerMo14944y.mo14935p(mutableInteractionSource3) | composerMo14944y.mo14941v(jM17475a);
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (zMo14935p) {
                        objMo14909L3 = new MappedInteractionSource(mutableInteractionSource3, jM17475a, null);
                        composerMo14944y.mo14902E(objMo14909L3);
                    } else {
                        objMo14909L3 = new MappedInteractionSource(mutableInteractionSource3, jM17475a, null);
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    final MappedInteractionSource mappedInteractionSource6 = (MappedInteractionSource) objMo14909L3;
                    ComposableLambda composableLambdaM16516e18 = ComposableLambdaKt.m16516e(691730997, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$2$indicatorRipple$1
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12172b(Composer composer2, int i18) {
                            if ((i18 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(691730997, i18, -1, "androidx.compose.material3.NavigationBarItem.<anonymous>.<anonymous> (NavigationBar.kt:257)");
                            }
                            BoxKt.m5073a(IndicationKt.m4097b(ClipKt.m17131a(LayoutIdKt.m19667b(Modifier.INSTANCE, "indicatorRipple"), ShapesKt.m12687e(NavigationBarTokens.f23577a.m14367d(), composer2, 6)), mappedInteractionSource6, RippleKt.m12530d(false, 0.0f, 0L, composer2, 0, 7)), composer2, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12172b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54);
                    ComposableLambda composableLambdaM16516e19 = ComposableLambdaKt.m16516e(-474426875, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$2$indicator$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12170b(Composer composer2, int i18) {
                            if ((i18 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-474426875, i18, -1, "androidx.compose.material3.NavigationBarItem.<anonymous>.<anonymous> (NavigationBar.kt:265)");
                            }
                            Modifier modifierM19667b = LayoutIdKt.m19667b(Modifier.INSTANCE, "indicator");
                            boolean zMo14935p3 = composer2.mo14935p(stateM3212d);
                            final State state = stateM3212d;
                            Object objMo14909L6 = composer2.mo14909L();
                            if (zMo14935p3 || objMo14909L6 == Composer.INSTANCE.m14946a()) {
                                objMo14909L6 = new Function1<GraphicsLayerScope, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$2$indicator$1$1$1
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m12171b(GraphicsLayerScope graphicsLayerScope) {
                                        graphicsLayerScope.mo17924c(((Number) state.getValue()).floatValue());
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m12171b((GraphicsLayerScope) obj);
                                        return Unit.f175455a;
                                    }
                                };
                                composer2.mo14902E(objMo14909L6);
                            }
                            BoxKt.m5073a(BackgroundKt.m3851a(GraphicsLayerModifierKt.m17909a(modifierM19667b, (Function1) objMo14909L6), navigationBarItemColorsM12149a.getSelectedIndicatorColor(), ShapesKt.m12687e(NavigationBarTokens.f23577a.m14367d(), composer2, 6)), composer2, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12170b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54);
                    zMo14935p2 = composerMo14944y.mo14935p(stateM3212d);
                    objMo14909L4 = composerMo14944y.mo14909L();
                    if (zMo14935p2) {
                        objMo14909L4 = new Function0<Float>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$2$2$1
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Float invoke() {
                                return (Float) stateM3212d.getValue();
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L4);
                    } else {
                        objMo14909L4 = new Function0<Float>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$2$2$1
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Float invoke() {
                                return (Float) stateM3212d.getValue();
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L4);
                    }
                    m12155e(composableLambdaM16516e18, composableLambdaM16516e19, composableLambdaM16516e17, composableLambdaM16516e, z6, (Function0) objMo14909L4, composerMo14944y, ((i17 >> 9) & 57344) | 438);
                    composerMo14944y.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    navigationBarItemColors2 = navigationBarItemColorsM12149a;
                    z7 = z6;
                    modifier4 = modifier10;
                    function5 = function17;
                    z8 = z116;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final NavigationBarItemColors navigationBarItemColors11 = navigationBarItemColors2;
                    final MutableInteractionSource mutableInteractionSource7 = mutableInteractionSource4;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12173b(Composer composer2, int i18) {
                            NavigationBarKt.m12152b(rowScope, z2, function0, function2, modifier4, z8, function5, z7, navigationBarItemColors11, mutableInteractionSource7, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12173b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 24576;
            modifier2 = modifier;
            i9 = 16 & i4;
            if (i9 != 0) {
                i5 |= 196608;
                z5 = z3;
            } else {
                z5 = z3;
                if ((i3 & 196608) == 0) {
                    if (composerMo14944y.mo14938s(z5)) {
                        i10 = 131072;
                    } else {
                        i10 = 65536;
                    }
                    i5 |= i10;
                }
            }
            i11 = 32 & i4;
            if (i11 != 0) {
                i5 |= 1572864;
                function4 = function3;
            } else {
                function4 = function3;
                if ((i3 & 1572864) == 0) {
                    if (composerMo14944y.mo14911N(function4)) {
                        i12 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i12 = 524288;
                    }
                    i5 |= i12;
                }
            }
            i13 = i4 & 64;
            if (i13 != 0) {
                i5 |= 12582912;
                z6 = z4;
            } else {
                z6 = z4;
                if ((i3 & 12582912) == 0) {
                    if (composerMo14944y.mo14938s(z6)) {
                        i14 = 8388608;
                    } else {
                        i14 = 4194304;
                    }
                    i5 |= i14;
                }
            }
            if ((i3 & 100663296) != 0) {
                i5 |= ((i4 & 128) == 0 || !composerMo14944y.mo14935p(navigationBarItemColors)) ? 33554432 : 67108864;
            }
            i15 = 256 & i4;
            if (i15 != 0) {
                i5 |= DriveFile.MODE_READ_WRITE;
            } else if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                if (composerMo14944y.mo14935p(mutableInteractionSource)) {
                    i16 = DriveFile.MODE_WRITE_ONLY;
                } else {
                    i16 = DriveFile.MODE_READ_ONLY;
                }
                i5 |= i16;
            }
            if ((i5 & 306783379) == 306783378) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i7 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier;
                    }
                    if (i9 != 0) {
                        z5 = true;
                    }
                    if (i11 != 0) {
                        function4 = null;
                    }
                    if (i13 != 0) {
                        z6 = true;
                    }
                    if ((128 & i4) != 0) {
                        navigationBarItemColorsM12149a = NavigationBarItemDefaults.f18711a.m12149a(composerMo14944y, 6);
                        i5 &= -234881025;
                    } else {
                        navigationBarItemColorsM12149a = navigationBarItemColors;
                    }
                    if (i15 != 0) {
                        i17 = i5;
                        mutableInteractionSource2 = null;
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                        i17 = i5;
                    }
                } else {
                    if (i7 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier;
                    }
                    if (i9 != 0) {
                        z5 = true;
                    }
                    if (i11 != 0) {
                        function4 = null;
                    }
                    if (i13 != 0) {
                        z6 = true;
                    }
                    if ((128 & i4) != 0) {
                        navigationBarItemColorsM12149a = NavigationBarItemDefaults.f18711a.m12149a(composerMo14944y, 6);
                        i5 &= -234881025;
                    } else {
                        navigationBarItemColorsM12149a = navigationBarItemColors;
                    }
                    if (i15 != 0) {
                        i17 = i5;
                        mutableInteractionSource2 = null;
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                        i17 = i5;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-663510974, i17, -1, "androidx.compose.material3.NavigationBarItem (NavigationBar.kt:181)");
                }
                composerMo14944y.mo14936q(-103235253);
                if (mutableInteractionSource2 == null) {
                    objMo14909L5 = composerMo14944y.mo14909L();
                    if (objMo14909L5 == Composer.INSTANCE.m14946a()) {
                        objMo14909L5 = InteractionSourceKt.m4968a();
                        composerMo14944y.mo14902E(objMo14909L5);
                    }
                    mutableInteractionSource3 = (MutableInteractionSource) objMo14909L5;
                } else {
                    mutableInteractionSource3 = mutableInteractionSource2;
                }
                composerMo14944y.mo14933n();
                final NavigationBarItemColors navigationBarItemColors12 = navigationBarItemColorsM12149a;
                final boolean z117 = z5;
                final Function2 function18 = function4;
                final boolean z118 = z6;
                mutableInteractionSource4 = mutableInteractionSource2;
                ComposableLambda composableLambdaM16516e110 = ComposableLambdaKt.m16516e(-1419576100, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$styledIcon$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: c */
                    private static final long m12174c(State state) {
                        return ((Color) state.getValue()).getValue();
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12175b(Composer composer2, int i18) {
                        if ((i18 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1419576100, i18, -1, "androidx.compose.material3.NavigationBarItem.<anonymous> (NavigationBar.kt:186)");
                        }
                        State stateM3128a = SingleValueAnimationKt.m3128a(navigationBarItemColors12.m12147b(z2, z117), AnimationSpecKt.m3258n(100, 0, null, 6, null), null, null, composer2, 48, 12);
                        Modifier modifierM21745a = (function18 == null || !(z118 || z2)) ? Modifier.INSTANCE : SemanticsModifierKt.m21745a(Modifier.INSTANCE, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$styledIcon$1.1
                            /* JADX INFO: renamed from: b */
                            public final void m12176b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m12176b((SemanticsPropertyReceiver) obj);
                                return Unit.f175455a;
                            }
                        });
                        Function2 function19 = function2;
                        MeasurePolicy measurePolicyM5080h7 = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                        int iM14891a2 = ComposablesKt.m14891a(composer2, 0);
                        CompositionLocalMap compositionLocalMapMo14923d7 = composer2.mo14923d();
                        Modifier modifierM16934e7 = ComposedModifierKt.m16934e(composer2, modifierM21745a);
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
                        Updater.m15877e(composerM15873a2, measurePolicyM5080h7, companion8.m19971c());
                        Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d7, companion8.m19973e());
                        Function2 function2M19970b2 = companion8.m19970b();
                        if (composerM15873a2.getInserting() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                            composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                            composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                        }
                        Updater.m15877e(composerM15873a2, modifierM16934e7, companion8.m19972d());
                        BoxScopeInstance boxScopeInstance7 = BoxScopeInstance.f7298a;
                        CompositionLocalKt.m15169b(ContentColorKt.m11360a().m15383d(Color.m17822h(m12174c(stateM3128a))), function19, composer2, ProvidedValue.f24868i);
                        composer2.mo14926g();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m12175b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54);
                composerMo14944y.mo14936q(-103209106);
                if (function4 == null) {
                    composableLambdaM16516e = null;
                } else {
                    composableLambdaM16516e = ComposableLambdaKt.m16516e(1644987592, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$styledLabel$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: c */
                        private static final long m12177c(State state) {
                            return ((Color) state.getValue()).getValue();
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12178b(Composer composer2, int i18) {
                            if ((i18 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(1644987592, i18, -1, "androidx.compose.material3.NavigationBarItem.<anonymous>.<anonymous> (NavigationBar.kt:201)");
                            }
                            ProvideContentColorTextStyleKt.m13848a(m12177c(SingleValueAnimationKt.m3128a(navigationBarItemColorsM12149a.m12148c(z2, z5), AnimationSpecKt.m3258n(100, 0, null, 6, null), null, null, composer2, 48, 12)), TypographyKt.m13460c(NavigationBarTokens.f23577a.m14375l(), composer2, 6), function4, composer2, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12178b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54);
                }
                composerMo14944y.mo14933n();
                objMo14909L = composerMo14944y.mo14909L();
                companion = Composer.INSTANCE;
                if (objMo14909L == companion.m14946a()) {
                    objMo14909L = SnapshotIntStateKt.m15798a(0);
                    composerMo14944y.mo14902E(objMo14909L);
                }
                mutableIntState = (MutableIntState) objMo14909L;
                Modifier modifier11 = modifier3;
                Function2 function19 = function4;
                boolean z119 = z5;
                Modifier modifierM5683a7 = AbstractC0724e.m5683a(rowScope, SizeKt.m5456b(SelectableKt.m6835a(modifier3, z2, mutableInteractionSource3, null, z5, Role.m21687h(Role.INSTANCE.m21700g()), function0), 0.0f, f18712a, 1, null), 1.0f, false, 2, null);
                objMo14909L2 = composerMo14944y.mo14909L();
                if (objMo14909L2 == companion.m14946a()) {
                    objMo14909L2 = new Function1<IntSize, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$1$1
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12168b(long j3) {
                            NavigationBarKt.m12154d(mutableIntState, IntSize.m23637g(j3));
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m12168b(((IntSize) obj).getPackedValue());
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                Modifier modifierM19773a7 = OnRemeasuredModifierKt.m19773a(modifierM5683a7, (Function1) objMo14909L2);
                MeasurePolicy measurePolicyM5080h7 = BoxKt.m5080h(Alignment.INSTANCE.m16913e(), true);
                iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d7 = composerMo14944y.mo14923d();
                Modifier modifierM16934e7 = ComposedModifierKt.m16934e(composerMo14944y, modifierM19773a7);
                ComposeUiNode.Companion companion8 = ComposeUiNode.INSTANCE;
                function0M19969a = companion8.m19969a();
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
                Updater.m15877e(composerM15873a, measurePolicyM5080h7, companion8.m19971c());
                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d7, companion8.m19973e());
                function2M19970b = companion8.m19970b();
                if (composerM15873a.getInserting()) {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                } else {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                }
                Updater.m15877e(composerM15873a, modifierM16934e7, companion8.m19972d());
                BoxScopeInstance boxScopeInstance7 = BoxScopeInstance.f7298a;
                if (z2) {
                    f3 = 1.0f;
                } else {
                    f3 = 0.0f;
                }
                stateM3212d = AnimateAsStateKt.m3212d(f3, AnimationSpecKt.m3258n(100, 0, null, 6, null), 0.0f, null, null, composerMo14944y, 48, 28);
                Density density7 = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                jM17475a = OffsetKt.m17475a((m12153c(mutableIntState) - density7.mo4391b1(NavigationBarTokens.f23577a.m14368e())) / 2, density7.mo4383D1(f18717f));
                Unit unit7 = Unit.f175455a;
                zMo14935p = composerMo14944y.mo14935p(mutableInteractionSource3) | composerMo14944y.mo14941v(jM17475a);
                objMo14909L3 = composerMo14944y.mo14909L();
                if (zMo14935p) {
                    objMo14909L3 = new MappedInteractionSource(mutableInteractionSource3, jM17475a, null);
                    composerMo14944y.mo14902E(objMo14909L3);
                } else {
                    objMo14909L3 = new MappedInteractionSource(mutableInteractionSource3, jM17475a, null);
                    composerMo14944y.mo14902E(objMo14909L3);
                }
                final MappedInteractionSource mappedInteractionSource7 = (MappedInteractionSource) objMo14909L3;
                ComposableLambda composableLambdaM16516e111 = ComposableLambdaKt.m16516e(691730997, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$2$indicatorRipple$1
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12172b(Composer composer2, int i18) {
                        if ((i18 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(691730997, i18, -1, "androidx.compose.material3.NavigationBarItem.<anonymous>.<anonymous> (NavigationBar.kt:257)");
                        }
                        BoxKt.m5073a(IndicationKt.m4097b(ClipKt.m17131a(LayoutIdKt.m19667b(Modifier.INSTANCE, "indicatorRipple"), ShapesKt.m12687e(NavigationBarTokens.f23577a.m14367d(), composer2, 6)), mappedInteractionSource7, RippleKt.m12530d(false, 0.0f, 0L, composer2, 0, 7)), composer2, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m12172b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54);
                ComposableLambda composableLambdaM16516e112 = ComposableLambdaKt.m16516e(-474426875, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$2$indicator$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12170b(Composer composer2, int i18) {
                        if ((i18 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-474426875, i18, -1, "androidx.compose.material3.NavigationBarItem.<anonymous>.<anonymous> (NavigationBar.kt:265)");
                        }
                        Modifier modifierM19667b = LayoutIdKt.m19667b(Modifier.INSTANCE, "indicator");
                        boolean zMo14935p3 = composer2.mo14935p(stateM3212d);
                        final State state = stateM3212d;
                        Object objMo14909L6 = composer2.mo14909L();
                        if (zMo14935p3 || objMo14909L6 == Composer.INSTANCE.m14946a()) {
                            objMo14909L6 = new Function1<GraphicsLayerScope, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$2$indicator$1$1$1
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12171b(GraphicsLayerScope graphicsLayerScope) {
                                    graphicsLayerScope.mo17924c(((Number) state.getValue()).floatValue());
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m12171b((GraphicsLayerScope) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composer2.mo14902E(objMo14909L6);
                        }
                        BoxKt.m5073a(BackgroundKt.m3851a(GraphicsLayerModifierKt.m17909a(modifierM19667b, (Function1) objMo14909L6), navigationBarItemColorsM12149a.getSelectedIndicatorColor(), ShapesKt.m12687e(NavigationBarTokens.f23577a.m14367d(), composer2, 6)), composer2, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m12170b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54);
                zMo14935p2 = composerMo14944y.mo14935p(stateM3212d);
                objMo14909L4 = composerMo14944y.mo14909L();
                if (zMo14935p2) {
                    objMo14909L4 = new Function0<Float>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$2$2$1
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Float invoke() {
                            return (Float) stateM3212d.getValue();
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L4);
                } else {
                    objMo14909L4 = new Function0<Float>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$2$2$1
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Float invoke() {
                            return (Float) stateM3212d.getValue();
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L4);
                }
                m12155e(composableLambdaM16516e111, composableLambdaM16516e112, composableLambdaM16516e110, composableLambdaM16516e, z6, (Function0) objMo14909L4, composerMo14944y, ((i17 >> 9) & 57344) | 438);
                composerMo14944y.mo14926g();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                navigationBarItemColors2 = navigationBarItemColorsM12149a;
                z7 = z6;
                modifier4 = modifier11;
                function5 = function19;
                z8 = z119;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i7 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier;
                    }
                    if (i9 != 0) {
                        z5 = true;
                    }
                    if (i11 != 0) {
                        function4 = null;
                    }
                    if (i13 != 0) {
                        z6 = true;
                    }
                    if ((128 & i4) != 0) {
                        navigationBarItemColorsM12149a = NavigationBarItemDefaults.f18711a.m12149a(composerMo14944y, 6);
                        i5 &= -234881025;
                    } else {
                        navigationBarItemColorsM12149a = navigationBarItemColors;
                    }
                    if (i15 != 0) {
                        i17 = i5;
                        mutableInteractionSource2 = null;
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                        i17 = i5;
                    }
                } else {
                    if (i7 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier;
                    }
                    if (i9 != 0) {
                        z5 = true;
                    }
                    if (i11 != 0) {
                        function4 = null;
                    }
                    if (i13 != 0) {
                        z6 = true;
                    }
                    if ((128 & i4) != 0) {
                        navigationBarItemColorsM12149a = NavigationBarItemDefaults.f18711a.m12149a(composerMo14944y, 6);
                        i5 &= -234881025;
                    } else {
                        navigationBarItemColorsM12149a = navigationBarItemColors;
                    }
                    if (i15 != 0) {
                        i17 = i5;
                        mutableInteractionSource2 = null;
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                        i17 = i5;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-663510974, i17, -1, "androidx.compose.material3.NavigationBarItem (NavigationBar.kt:181)");
                }
                composerMo14944y.mo14936q(-103235253);
                if (mutableInteractionSource2 == null) {
                    objMo14909L5 = composerMo14944y.mo14909L();
                    if (objMo14909L5 == Composer.INSTANCE.m14946a()) {
                        objMo14909L5 = InteractionSourceKt.m4968a();
                        composerMo14944y.mo14902E(objMo14909L5);
                    }
                    mutableInteractionSource3 = (MutableInteractionSource) objMo14909L5;
                } else {
                    mutableInteractionSource3 = mutableInteractionSource2;
                }
                composerMo14944y.mo14933n();
                final NavigationBarItemColors navigationBarItemColors13 = navigationBarItemColorsM12149a;
                final boolean z1110 = z5;
                final Function2 function110 = function4;
                final boolean z1111 = z6;
                mutableInteractionSource4 = mutableInteractionSource2;
                ComposableLambda composableLambdaM16516e113 = ComposableLambdaKt.m16516e(-1419576100, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$styledIcon$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: c */
                    private static final long m12174c(State state) {
                        return ((Color) state.getValue()).getValue();
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12175b(Composer composer2, int i18) {
                        if ((i18 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1419576100, i18, -1, "androidx.compose.material3.NavigationBarItem.<anonymous> (NavigationBar.kt:186)");
                        }
                        State stateM3128a = SingleValueAnimationKt.m3128a(navigationBarItemColors13.m12147b(z2, z1110), AnimationSpecKt.m3258n(100, 0, null, 6, null), null, null, composer2, 48, 12);
                        Modifier modifierM21745a = (function110 == null || !(z1111 || z2)) ? Modifier.INSTANCE : SemanticsModifierKt.m21745a(Modifier.INSTANCE, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$styledIcon$1.1
                            /* JADX INFO: renamed from: b */
                            public final void m12176b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m12176b((SemanticsPropertyReceiver) obj);
                                return Unit.f175455a;
                            }
                        });
                        Function2 function111 = function2;
                        MeasurePolicy measurePolicyM5080h8 = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                        int iM14891a2 = ComposablesKt.m14891a(composer2, 0);
                        CompositionLocalMap compositionLocalMapMo14923d8 = composer2.mo14923d();
                        Modifier modifierM16934e8 = ComposedModifierKt.m16934e(composer2, modifierM21745a);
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
                        Updater.m15877e(composerM15873a2, measurePolicyM5080h8, companion9.m19971c());
                        Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d8, companion9.m19973e());
                        Function2 function2M19970b2 = companion9.m19970b();
                        if (composerM15873a2.getInserting() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                            composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                            composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                        }
                        Updater.m15877e(composerM15873a2, modifierM16934e8, companion9.m19972d());
                        BoxScopeInstance boxScopeInstance8 = BoxScopeInstance.f7298a;
                        CompositionLocalKt.m15169b(ContentColorKt.m11360a().m15383d(Color.m17822h(m12174c(stateM3128a))), function111, composer2, ProvidedValue.f24868i);
                        composer2.mo14926g();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m12175b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54);
                composerMo14944y.mo14936q(-103209106);
                if (function4 == null) {
                    composableLambdaM16516e = null;
                } else {
                    composableLambdaM16516e = ComposableLambdaKt.m16516e(1644987592, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$styledLabel$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: c */
                        private static final long m12177c(State state) {
                            return ((Color) state.getValue()).getValue();
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12178b(Composer composer2, int i18) {
                            if ((i18 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(1644987592, i18, -1, "androidx.compose.material3.NavigationBarItem.<anonymous>.<anonymous> (NavigationBar.kt:201)");
                            }
                            ProvideContentColorTextStyleKt.m13848a(m12177c(SingleValueAnimationKt.m3128a(navigationBarItemColorsM12149a.m12148c(z2, z5), AnimationSpecKt.m3258n(100, 0, null, 6, null), null, null, composer2, 48, 12)), TypographyKt.m13460c(NavigationBarTokens.f23577a.m14375l(), composer2, 6), function4, composer2, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12178b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54);
                }
                composerMo14944y.mo14933n();
                objMo14909L = composerMo14944y.mo14909L();
                companion = Composer.INSTANCE;
                if (objMo14909L == companion.m14946a()) {
                    objMo14909L = SnapshotIntStateKt.m15798a(0);
                    composerMo14944y.mo14902E(objMo14909L);
                }
                mutableIntState = (MutableIntState) objMo14909L;
                Modifier modifier12 = modifier3;
                Function2 function111 = function4;
                boolean z1112 = z5;
                Modifier modifierM5683a8 = AbstractC0724e.m5683a(rowScope, SizeKt.m5456b(SelectableKt.m6835a(modifier3, z2, mutableInteractionSource3, null, z5, Role.m21687h(Role.INSTANCE.m21700g()), function0), 0.0f, f18712a, 1, null), 1.0f, false, 2, null);
                objMo14909L2 = composerMo14944y.mo14909L();
                if (objMo14909L2 == companion.m14946a()) {
                    objMo14909L2 = new Function1<IntSize, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$1$1
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12168b(long j3) {
                            NavigationBarKt.m12154d(mutableIntState, IntSize.m23637g(j3));
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m12168b(((IntSize) obj).getPackedValue());
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                Modifier modifierM19773a8 = OnRemeasuredModifierKt.m19773a(modifierM5683a8, (Function1) objMo14909L2);
                MeasurePolicy measurePolicyM5080h8 = BoxKt.m5080h(Alignment.INSTANCE.m16913e(), true);
                iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d8 = composerMo14944y.mo14923d();
                Modifier modifierM16934e8 = ComposedModifierKt.m16934e(composerMo14944y, modifierM19773a8);
                ComposeUiNode.Companion companion9 = ComposeUiNode.INSTANCE;
                function0M19969a = companion9.m19969a();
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
                Updater.m15877e(composerM15873a, measurePolicyM5080h8, companion9.m19971c());
                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d8, companion9.m19973e());
                function2M19970b = companion9.m19970b();
                if (composerM15873a.getInserting()) {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                } else {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                }
                Updater.m15877e(composerM15873a, modifierM16934e8, companion9.m19972d());
                BoxScopeInstance boxScopeInstance8 = BoxScopeInstance.f7298a;
                if (z2) {
                    f3 = 1.0f;
                } else {
                    f3 = 0.0f;
                }
                stateM3212d = AnimateAsStateKt.m3212d(f3, AnimationSpecKt.m3258n(100, 0, null, 6, null), 0.0f, null, null, composerMo14944y, 48, 28);
                Density density8 = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                jM17475a = OffsetKt.m17475a((m12153c(mutableIntState) - density8.mo4391b1(NavigationBarTokens.f23577a.m14368e())) / 2, density8.mo4383D1(f18717f));
                Unit unit8 = Unit.f175455a;
                zMo14935p = composerMo14944y.mo14935p(mutableInteractionSource3) | composerMo14944y.mo14941v(jM17475a);
                objMo14909L3 = composerMo14944y.mo14909L();
                if (zMo14935p) {
                    objMo14909L3 = new MappedInteractionSource(mutableInteractionSource3, jM17475a, null);
                    composerMo14944y.mo14902E(objMo14909L3);
                } else {
                    objMo14909L3 = new MappedInteractionSource(mutableInteractionSource3, jM17475a, null);
                    composerMo14944y.mo14902E(objMo14909L3);
                }
                final MappedInteractionSource mappedInteractionSource8 = (MappedInteractionSource) objMo14909L3;
                ComposableLambda composableLambdaM16516e114 = ComposableLambdaKt.m16516e(691730997, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$2$indicatorRipple$1
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12172b(Composer composer2, int i18) {
                        if ((i18 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(691730997, i18, -1, "androidx.compose.material3.NavigationBarItem.<anonymous>.<anonymous> (NavigationBar.kt:257)");
                        }
                        BoxKt.m5073a(IndicationKt.m4097b(ClipKt.m17131a(LayoutIdKt.m19667b(Modifier.INSTANCE, "indicatorRipple"), ShapesKt.m12687e(NavigationBarTokens.f23577a.m14367d(), composer2, 6)), mappedInteractionSource8, RippleKt.m12530d(false, 0.0f, 0L, composer2, 0, 7)), composer2, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m12172b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54);
                ComposableLambda composableLambdaM16516e115 = ComposableLambdaKt.m16516e(-474426875, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$2$indicator$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12170b(Composer composer2, int i18) {
                        if ((i18 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-474426875, i18, -1, "androidx.compose.material3.NavigationBarItem.<anonymous>.<anonymous> (NavigationBar.kt:265)");
                        }
                        Modifier modifierM19667b = LayoutIdKt.m19667b(Modifier.INSTANCE, "indicator");
                        boolean zMo14935p3 = composer2.mo14935p(stateM3212d);
                        final State state = stateM3212d;
                        Object objMo14909L6 = composer2.mo14909L();
                        if (zMo14935p3 || objMo14909L6 == Composer.INSTANCE.m14946a()) {
                            objMo14909L6 = new Function1<GraphicsLayerScope, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$2$indicator$1$1$1
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12171b(GraphicsLayerScope graphicsLayerScope) {
                                    graphicsLayerScope.mo17924c(((Number) state.getValue()).floatValue());
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m12171b((GraphicsLayerScope) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composer2.mo14902E(objMo14909L6);
                        }
                        BoxKt.m5073a(BackgroundKt.m3851a(GraphicsLayerModifierKt.m17909a(modifierM19667b, (Function1) objMo14909L6), navigationBarItemColorsM12149a.getSelectedIndicatorColor(), ShapesKt.m12687e(NavigationBarTokens.f23577a.m14367d(), composer2, 6)), composer2, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m12170b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54);
                zMo14935p2 = composerMo14944y.mo14935p(stateM3212d);
                objMo14909L4 = composerMo14944y.mo14909L();
                if (zMo14935p2) {
                    objMo14909L4 = new Function0<Float>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$2$2$1
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Float invoke() {
                            return (Float) stateM3212d.getValue();
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L4);
                } else {
                    objMo14909L4 = new Function0<Float>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$2$2$1
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Float invoke() {
                            return (Float) stateM3212d.getValue();
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L4);
                }
                m12155e(composableLambdaM16516e114, composableLambdaM16516e115, composableLambdaM16516e113, composableLambdaM16516e, z6, (Function0) objMo14909L4, composerMo14944y, ((i17 >> 9) & 57344) | 438);
                composerMo14944y.mo14926g();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                navigationBarItemColors2 = navigationBarItemColorsM12149a;
                z7 = z6;
                modifier4 = modifier12;
                function5 = function111;
                z8 = z1112;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final NavigationBarItemColors navigationBarItemColors14 = navigationBarItemColors2;
                final MutableInteractionSource mutableInteractionSource8 = mutableInteractionSource4;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12173b(Composer composer2, int i18) {
                        NavigationBarKt.m12152b(rowScope, z2, function0, function2, modifier4, z8, function5, z7, navigationBarItemColors14, mutableInteractionSource8, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m12173b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 384;
        if ((4 & i4) != 0) {
            if ((i3 & 3072) == 0) {
                if (composerMo14944y.mo14911N(function2)) {
                    i6 = C13781a.f101803n;
                } else {
                    i6 = 1024;
                }
                i5 |= i6;
            }
            i7 = i4 & 8;
            if (i7 != 0) {
                if ((i3 & 24576) == 0) {
                    modifier2 = modifier;
                    if (composerMo14944y.mo14935p(modifier2)) {
                        i8 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i8 = Segment.SIZE;
                    }
                    i5 |= i8;
                }
                i9 = 16 & i4;
                if (i9 != 0) {
                    i5 |= 196608;
                    z5 = z3;
                } else {
                    z5 = z3;
                    if ((i3 & 196608) == 0) {
                        if (composerMo14944y.mo14938s(z5)) {
                            i10 = 131072;
                        } else {
                            i10 = 65536;
                        }
                        i5 |= i10;
                    }
                }
                i11 = 32 & i4;
                if (i11 != 0) {
                    i5 |= 1572864;
                    function4 = function3;
                } else {
                    function4 = function3;
                    if ((i3 & 1572864) == 0) {
                        if (composerMo14944y.mo14911N(function4)) {
                            i12 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                        } else {
                            i12 = 524288;
                        }
                        i5 |= i12;
                    }
                }
                i13 = i4 & 64;
                if (i13 != 0) {
                    i5 |= 12582912;
                    z6 = z4;
                } else {
                    z6 = z4;
                    if ((i3 & 12582912) == 0) {
                        if (composerMo14944y.mo14938s(z6)) {
                            i14 = 8388608;
                        } else {
                            i14 = 4194304;
                        }
                        i5 |= i14;
                    }
                }
                if ((i3 & 100663296) != 0) {
                    i5 |= ((i4 & 128) == 0 || !composerMo14944y.mo14935p(navigationBarItemColors)) ? 33554432 : 67108864;
                }
                i15 = 256 & i4;
                if (i15 != 0) {
                    i5 |= DriveFile.MODE_READ_WRITE;
                } else if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                    if (composerMo14944y.mo14935p(mutableInteractionSource)) {
                        i16 = DriveFile.MODE_WRITE_ONLY;
                    } else {
                        i16 = DriveFile.MODE_READ_ONLY;
                    }
                    i5 |= i16;
                }
                if ((i5 & 306783379) == 306783378) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i7 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier;
                        }
                        if (i9 != 0) {
                            z5 = true;
                        }
                        if (i11 != 0) {
                            function4 = null;
                        }
                        if (i13 != 0) {
                            z6 = true;
                        }
                        if ((128 & i4) != 0) {
                            navigationBarItemColorsM12149a = NavigationBarItemDefaults.f18711a.m12149a(composerMo14944y, 6);
                            i5 &= -234881025;
                        } else {
                            navigationBarItemColorsM12149a = navigationBarItemColors;
                        }
                        if (i15 != 0) {
                            i17 = i5;
                            mutableInteractionSource2 = null;
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                            i17 = i5;
                        }
                    } else {
                        if (i7 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier;
                        }
                        if (i9 != 0) {
                            z5 = true;
                        }
                        if (i11 != 0) {
                            function4 = null;
                        }
                        if (i13 != 0) {
                            z6 = true;
                        }
                        if ((128 & i4) != 0) {
                            navigationBarItemColorsM12149a = NavigationBarItemDefaults.f18711a.m12149a(composerMo14944y, 6);
                            i5 &= -234881025;
                        } else {
                            navigationBarItemColorsM12149a = navigationBarItemColors;
                        }
                        if (i15 != 0) {
                            i17 = i5;
                            mutableInteractionSource2 = null;
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                            i17 = i5;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-663510974, i17, -1, "androidx.compose.material3.NavigationBarItem (NavigationBar.kt:181)");
                    }
                    composerMo14944y.mo14936q(-103235253);
                    if (mutableInteractionSource2 == null) {
                        objMo14909L5 = composerMo14944y.mo14909L();
                        if (objMo14909L5 == Composer.INSTANCE.m14946a()) {
                            objMo14909L5 = InteractionSourceKt.m4968a();
                            composerMo14944y.mo14902E(objMo14909L5);
                        }
                        mutableInteractionSource3 = (MutableInteractionSource) objMo14909L5;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                    composerMo14944y.mo14933n();
                    final NavigationBarItemColors navigationBarItemColors15 = navigationBarItemColorsM12149a;
                    final boolean z1113 = z5;
                    final Function2 function112 = function4;
                    final boolean z1114 = z6;
                    mutableInteractionSource4 = mutableInteractionSource2;
                    ComposableLambda composableLambdaM16516e116 = ComposableLambdaKt.m16516e(-1419576100, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$styledIcon$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: c */
                        private static final long m12174c(State state) {
                            return ((Color) state.getValue()).getValue();
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12175b(Composer composer2, int i18) {
                            if ((i18 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1419576100, i18, -1, "androidx.compose.material3.NavigationBarItem.<anonymous> (NavigationBar.kt:186)");
                            }
                            State stateM3128a = SingleValueAnimationKt.m3128a(navigationBarItemColors15.m12147b(z2, z1113), AnimationSpecKt.m3258n(100, 0, null, 6, null), null, null, composer2, 48, 12);
                            Modifier modifierM21745a = (function112 == null || !(z1114 || z2)) ? Modifier.INSTANCE : SemanticsModifierKt.m21745a(Modifier.INSTANCE, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$styledIcon$1.1
                                /* JADX INFO: renamed from: b */
                                public final void m12176b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m12176b((SemanticsPropertyReceiver) obj);
                                    return Unit.f175455a;
                                }
                            });
                            Function2 function113 = function2;
                            MeasurePolicy measurePolicyM5080h9 = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                            int iM14891a2 = ComposablesKt.m14891a(composer2, 0);
                            CompositionLocalMap compositionLocalMapMo14923d9 = composer2.mo14923d();
                            Modifier modifierM16934e9 = ComposedModifierKt.m16934e(composer2, modifierM21745a);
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
                            Updater.m15877e(composerM15873a2, measurePolicyM5080h9, companion10.m19971c());
                            Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d9, companion10.m19973e());
                            Function2 function2M19970b2 = companion10.m19970b();
                            if (composerM15873a2.getInserting() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                                composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                                composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                            }
                            Updater.m15877e(composerM15873a2, modifierM16934e9, companion10.m19972d());
                            BoxScopeInstance boxScopeInstance9 = BoxScopeInstance.f7298a;
                            CompositionLocalKt.m15169b(ContentColorKt.m11360a().m15383d(Color.m17822h(m12174c(stateM3128a))), function113, composer2, ProvidedValue.f24868i);
                            composer2.mo14926g();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12175b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54);
                    composerMo14944y.mo14936q(-103209106);
                    if (function4 == null) {
                        composableLambdaM16516e = null;
                    } else {
                        composableLambdaM16516e = ComposableLambdaKt.m16516e(1644987592, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$styledLabel$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: c */
                            private static final long m12177c(State state) {
                                return ((Color) state.getValue()).getValue();
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12178b(Composer composer2, int i18) {
                                if ((i18 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(1644987592, i18, -1, "androidx.compose.material3.NavigationBarItem.<anonymous>.<anonymous> (NavigationBar.kt:201)");
                                }
                                ProvideContentColorTextStyleKt.m13848a(m12177c(SingleValueAnimationKt.m3128a(navigationBarItemColorsM12149a.m12148c(z2, z5), AnimationSpecKt.m3258n(100, 0, null, 6, null), null, null, composer2, 48, 12)), TypographyKt.m13460c(NavigationBarTokens.f23577a.m14375l(), composer2, 6), function4, composer2, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m12178b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54);
                    }
                    composerMo14944y.mo14933n();
                    objMo14909L = composerMo14944y.mo14909L();
                    companion = Composer.INSTANCE;
                    if (objMo14909L == companion.m14946a()) {
                        objMo14909L = SnapshotIntStateKt.m15798a(0);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    mutableIntState = (MutableIntState) objMo14909L;
                    Modifier modifier13 = modifier3;
                    Function2 function113 = function4;
                    boolean z1115 = z5;
                    Modifier modifierM5683a9 = AbstractC0724e.m5683a(rowScope, SizeKt.m5456b(SelectableKt.m6835a(modifier3, z2, mutableInteractionSource3, null, z5, Role.m21687h(Role.INSTANCE.m21700g()), function0), 0.0f, f18712a, 1, null), 1.0f, false, 2, null);
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (objMo14909L2 == companion.m14946a()) {
                        objMo14909L2 = new Function1<IntSize, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$1$1
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12168b(long j3) {
                                NavigationBarKt.m12154d(mutableIntState, IntSize.m23637g(j3));
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m12168b(((IntSize) obj).getPackedValue());
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    Modifier modifierM19773a9 = OnRemeasuredModifierKt.m19773a(modifierM5683a9, (Function1) objMo14909L2);
                    MeasurePolicy measurePolicyM5080h9 = BoxKt.m5080h(Alignment.INSTANCE.m16913e(), true);
                    iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                    CompositionLocalMap compositionLocalMapMo14923d9 = composerMo14944y.mo14923d();
                    Modifier modifierM16934e9 = ComposedModifierKt.m16934e(composerMo14944y, modifierM19773a9);
                    ComposeUiNode.Companion companion10 = ComposeUiNode.INSTANCE;
                    function0M19969a = companion10.m19969a();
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
                    Updater.m15877e(composerM15873a, measurePolicyM5080h9, companion10.m19971c());
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d9, companion10.m19973e());
                    function2M19970b = companion10.m19970b();
                    if (composerM15873a.getInserting()) {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    } else {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    }
                    Updater.m15877e(composerM15873a, modifierM16934e9, companion10.m19972d());
                    BoxScopeInstance boxScopeInstance9 = BoxScopeInstance.f7298a;
                    if (z2) {
                        f3 = 1.0f;
                    } else {
                        f3 = 0.0f;
                    }
                    stateM3212d = AnimateAsStateKt.m3212d(f3, AnimationSpecKt.m3258n(100, 0, null, 6, null), 0.0f, null, null, composerMo14944y, 48, 28);
                    Density density9 = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                    jM17475a = OffsetKt.m17475a((m12153c(mutableIntState) - density9.mo4391b1(NavigationBarTokens.f23577a.m14368e())) / 2, density9.mo4383D1(f18717f));
                    Unit unit9 = Unit.f175455a;
                    zMo14935p = composerMo14944y.mo14935p(mutableInteractionSource3) | composerMo14944y.mo14941v(jM17475a);
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (zMo14935p) {
                        objMo14909L3 = new MappedInteractionSource(mutableInteractionSource3, jM17475a, null);
                        composerMo14944y.mo14902E(objMo14909L3);
                    } else {
                        objMo14909L3 = new MappedInteractionSource(mutableInteractionSource3, jM17475a, null);
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    final MappedInteractionSource mappedInteractionSource9 = (MappedInteractionSource) objMo14909L3;
                    ComposableLambda composableLambdaM16516e117 = ComposableLambdaKt.m16516e(691730997, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$2$indicatorRipple$1
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12172b(Composer composer2, int i18) {
                            if ((i18 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(691730997, i18, -1, "androidx.compose.material3.NavigationBarItem.<anonymous>.<anonymous> (NavigationBar.kt:257)");
                            }
                            BoxKt.m5073a(IndicationKt.m4097b(ClipKt.m17131a(LayoutIdKt.m19667b(Modifier.INSTANCE, "indicatorRipple"), ShapesKt.m12687e(NavigationBarTokens.f23577a.m14367d(), composer2, 6)), mappedInteractionSource9, RippleKt.m12530d(false, 0.0f, 0L, composer2, 0, 7)), composer2, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12172b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54);
                    ComposableLambda composableLambdaM16516e118 = ComposableLambdaKt.m16516e(-474426875, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$2$indicator$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12170b(Composer composer2, int i18) {
                            if ((i18 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-474426875, i18, -1, "androidx.compose.material3.NavigationBarItem.<anonymous>.<anonymous> (NavigationBar.kt:265)");
                            }
                            Modifier modifierM19667b = LayoutIdKt.m19667b(Modifier.INSTANCE, "indicator");
                            boolean zMo14935p3 = composer2.mo14935p(stateM3212d);
                            final State state = stateM3212d;
                            Object objMo14909L6 = composer2.mo14909L();
                            if (zMo14935p3 || objMo14909L6 == Composer.INSTANCE.m14946a()) {
                                objMo14909L6 = new Function1<GraphicsLayerScope, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$2$indicator$1$1$1
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m12171b(GraphicsLayerScope graphicsLayerScope) {
                                        graphicsLayerScope.mo17924c(((Number) state.getValue()).floatValue());
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m12171b((GraphicsLayerScope) obj);
                                        return Unit.f175455a;
                                    }
                                };
                                composer2.mo14902E(objMo14909L6);
                            }
                            BoxKt.m5073a(BackgroundKt.m3851a(GraphicsLayerModifierKt.m17909a(modifierM19667b, (Function1) objMo14909L6), navigationBarItemColorsM12149a.getSelectedIndicatorColor(), ShapesKt.m12687e(NavigationBarTokens.f23577a.m14367d(), composer2, 6)), composer2, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12170b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54);
                    zMo14935p2 = composerMo14944y.mo14935p(stateM3212d);
                    objMo14909L4 = composerMo14944y.mo14909L();
                    if (zMo14935p2) {
                        objMo14909L4 = new Function0<Float>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$2$2$1
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Float invoke() {
                                return (Float) stateM3212d.getValue();
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L4);
                    } else {
                        objMo14909L4 = new Function0<Float>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$2$2$1
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Float invoke() {
                                return (Float) stateM3212d.getValue();
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L4);
                    }
                    m12155e(composableLambdaM16516e117, composableLambdaM16516e118, composableLambdaM16516e116, composableLambdaM16516e, z6, (Function0) objMo14909L4, composerMo14944y, ((i17 >> 9) & 57344) | 438);
                    composerMo14944y.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    navigationBarItemColors2 = navigationBarItemColorsM12149a;
                    z7 = z6;
                    modifier4 = modifier13;
                    function5 = function113;
                    z8 = z1115;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i7 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier;
                        }
                        if (i9 != 0) {
                            z5 = true;
                        }
                        if (i11 != 0) {
                            function4 = null;
                        }
                        if (i13 != 0) {
                            z6 = true;
                        }
                        if ((128 & i4) != 0) {
                            navigationBarItemColorsM12149a = NavigationBarItemDefaults.f18711a.m12149a(composerMo14944y, 6);
                            i5 &= -234881025;
                        } else {
                            navigationBarItemColorsM12149a = navigationBarItemColors;
                        }
                        if (i15 != 0) {
                            i17 = i5;
                            mutableInteractionSource2 = null;
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                            i17 = i5;
                        }
                    } else {
                        if (i7 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier;
                        }
                        if (i9 != 0) {
                            z5 = true;
                        }
                        if (i11 != 0) {
                            function4 = null;
                        }
                        if (i13 != 0) {
                            z6 = true;
                        }
                        if ((128 & i4) != 0) {
                            navigationBarItemColorsM12149a = NavigationBarItemDefaults.f18711a.m12149a(composerMo14944y, 6);
                            i5 &= -234881025;
                        } else {
                            navigationBarItemColorsM12149a = navigationBarItemColors;
                        }
                        if (i15 != 0) {
                            i17 = i5;
                            mutableInteractionSource2 = null;
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                            i17 = i5;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-663510974, i17, -1, "androidx.compose.material3.NavigationBarItem (NavigationBar.kt:181)");
                    }
                    composerMo14944y.mo14936q(-103235253);
                    if (mutableInteractionSource2 == null) {
                        objMo14909L5 = composerMo14944y.mo14909L();
                        if (objMo14909L5 == Composer.INSTANCE.m14946a()) {
                            objMo14909L5 = InteractionSourceKt.m4968a();
                            composerMo14944y.mo14902E(objMo14909L5);
                        }
                        mutableInteractionSource3 = (MutableInteractionSource) objMo14909L5;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                    composerMo14944y.mo14933n();
                    final NavigationBarItemColors navigationBarItemColors16 = navigationBarItemColorsM12149a;
                    final boolean z1116 = z5;
                    final Function2 function114 = function4;
                    final boolean z1117 = z6;
                    mutableInteractionSource4 = mutableInteractionSource2;
                    ComposableLambda composableLambdaM16516e119 = ComposableLambdaKt.m16516e(-1419576100, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$styledIcon$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: c */
                        private static final long m12174c(State state) {
                            return ((Color) state.getValue()).getValue();
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12175b(Composer composer2, int i18) {
                            if ((i18 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1419576100, i18, -1, "androidx.compose.material3.NavigationBarItem.<anonymous> (NavigationBar.kt:186)");
                            }
                            State stateM3128a = SingleValueAnimationKt.m3128a(navigationBarItemColors16.m12147b(z2, z1116), AnimationSpecKt.m3258n(100, 0, null, 6, null), null, null, composer2, 48, 12);
                            Modifier modifierM21745a = (function114 == null || !(z1117 || z2)) ? Modifier.INSTANCE : SemanticsModifierKt.m21745a(Modifier.INSTANCE, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$styledIcon$1.1
                                /* JADX INFO: renamed from: b */
                                public final void m12176b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m12176b((SemanticsPropertyReceiver) obj);
                                    return Unit.f175455a;
                                }
                            });
                            Function2 function115 = function2;
                            MeasurePolicy measurePolicyM5080h10 = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                            int iM14891a2 = ComposablesKt.m14891a(composer2, 0);
                            CompositionLocalMap compositionLocalMapMo14923d10 = composer2.mo14923d();
                            Modifier modifierM16934e10 = ComposedModifierKt.m16934e(composer2, modifierM21745a);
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
                            Updater.m15877e(composerM15873a2, measurePolicyM5080h10, companion11.m19971c());
                            Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d10, companion11.m19973e());
                            Function2 function2M19970b2 = companion11.m19970b();
                            if (composerM15873a2.getInserting() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                                composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                                composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                            }
                            Updater.m15877e(composerM15873a2, modifierM16934e10, companion11.m19972d());
                            BoxScopeInstance boxScopeInstance10 = BoxScopeInstance.f7298a;
                            CompositionLocalKt.m15169b(ContentColorKt.m11360a().m15383d(Color.m17822h(m12174c(stateM3128a))), function115, composer2, ProvidedValue.f24868i);
                            composer2.mo14926g();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12175b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54);
                    composerMo14944y.mo14936q(-103209106);
                    if (function4 == null) {
                        composableLambdaM16516e = null;
                    } else {
                        composableLambdaM16516e = ComposableLambdaKt.m16516e(1644987592, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$styledLabel$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: c */
                            private static final long m12177c(State state) {
                                return ((Color) state.getValue()).getValue();
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12178b(Composer composer2, int i18) {
                                if ((i18 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(1644987592, i18, -1, "androidx.compose.material3.NavigationBarItem.<anonymous>.<anonymous> (NavigationBar.kt:201)");
                                }
                                ProvideContentColorTextStyleKt.m13848a(m12177c(SingleValueAnimationKt.m3128a(navigationBarItemColorsM12149a.m12148c(z2, z5), AnimationSpecKt.m3258n(100, 0, null, 6, null), null, null, composer2, 48, 12)), TypographyKt.m13460c(NavigationBarTokens.f23577a.m14375l(), composer2, 6), function4, composer2, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m12178b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54);
                    }
                    composerMo14944y.mo14933n();
                    objMo14909L = composerMo14944y.mo14909L();
                    companion = Composer.INSTANCE;
                    if (objMo14909L == companion.m14946a()) {
                        objMo14909L = SnapshotIntStateKt.m15798a(0);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    mutableIntState = (MutableIntState) objMo14909L;
                    Modifier modifier14 = modifier3;
                    Function2 function115 = function4;
                    boolean z1118 = z5;
                    Modifier modifierM5683a10 = AbstractC0724e.m5683a(rowScope, SizeKt.m5456b(SelectableKt.m6835a(modifier3, z2, mutableInteractionSource3, null, z5, Role.m21687h(Role.INSTANCE.m21700g()), function0), 0.0f, f18712a, 1, null), 1.0f, false, 2, null);
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (objMo14909L2 == companion.m14946a()) {
                        objMo14909L2 = new Function1<IntSize, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$1$1
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12168b(long j3) {
                                NavigationBarKt.m12154d(mutableIntState, IntSize.m23637g(j3));
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m12168b(((IntSize) obj).getPackedValue());
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    Modifier modifierM19773a10 = OnRemeasuredModifierKt.m19773a(modifierM5683a10, (Function1) objMo14909L2);
                    MeasurePolicy measurePolicyM5080h10 = BoxKt.m5080h(Alignment.INSTANCE.m16913e(), true);
                    iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                    CompositionLocalMap compositionLocalMapMo14923d10 = composerMo14944y.mo14923d();
                    Modifier modifierM16934e10 = ComposedModifierKt.m16934e(composerMo14944y, modifierM19773a10);
                    ComposeUiNode.Companion companion11 = ComposeUiNode.INSTANCE;
                    function0M19969a = companion11.m19969a();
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
                    Updater.m15877e(composerM15873a, measurePolicyM5080h10, companion11.m19971c());
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d10, companion11.m19973e());
                    function2M19970b = companion11.m19970b();
                    if (composerM15873a.getInserting()) {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    } else {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    }
                    Updater.m15877e(composerM15873a, modifierM16934e10, companion11.m19972d());
                    BoxScopeInstance boxScopeInstance10 = BoxScopeInstance.f7298a;
                    if (z2) {
                        f3 = 1.0f;
                    } else {
                        f3 = 0.0f;
                    }
                    stateM3212d = AnimateAsStateKt.m3212d(f3, AnimationSpecKt.m3258n(100, 0, null, 6, null), 0.0f, null, null, composerMo14944y, 48, 28);
                    Density density10 = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                    jM17475a = OffsetKt.m17475a((m12153c(mutableIntState) - density10.mo4391b1(NavigationBarTokens.f23577a.m14368e())) / 2, density10.mo4383D1(f18717f));
                    Unit unit10 = Unit.f175455a;
                    zMo14935p = composerMo14944y.mo14935p(mutableInteractionSource3) | composerMo14944y.mo14941v(jM17475a);
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (zMo14935p) {
                        objMo14909L3 = new MappedInteractionSource(mutableInteractionSource3, jM17475a, null);
                        composerMo14944y.mo14902E(objMo14909L3);
                    } else {
                        objMo14909L3 = new MappedInteractionSource(mutableInteractionSource3, jM17475a, null);
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    final MappedInteractionSource mappedInteractionSource10 = (MappedInteractionSource) objMo14909L3;
                    ComposableLambda composableLambdaM16516e1110 = ComposableLambdaKt.m16516e(691730997, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$2$indicatorRipple$1
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12172b(Composer composer2, int i18) {
                            if ((i18 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(691730997, i18, -1, "androidx.compose.material3.NavigationBarItem.<anonymous>.<anonymous> (NavigationBar.kt:257)");
                            }
                            BoxKt.m5073a(IndicationKt.m4097b(ClipKt.m17131a(LayoutIdKt.m19667b(Modifier.INSTANCE, "indicatorRipple"), ShapesKt.m12687e(NavigationBarTokens.f23577a.m14367d(), composer2, 6)), mappedInteractionSource10, RippleKt.m12530d(false, 0.0f, 0L, composer2, 0, 7)), composer2, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12172b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54);
                    ComposableLambda composableLambdaM16516e1111 = ComposableLambdaKt.m16516e(-474426875, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$2$indicator$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12170b(Composer composer2, int i18) {
                            if ((i18 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-474426875, i18, -1, "androidx.compose.material3.NavigationBarItem.<anonymous>.<anonymous> (NavigationBar.kt:265)");
                            }
                            Modifier modifierM19667b = LayoutIdKt.m19667b(Modifier.INSTANCE, "indicator");
                            boolean zMo14935p3 = composer2.mo14935p(stateM3212d);
                            final State state = stateM3212d;
                            Object objMo14909L6 = composer2.mo14909L();
                            if (zMo14935p3 || objMo14909L6 == Composer.INSTANCE.m14946a()) {
                                objMo14909L6 = new Function1<GraphicsLayerScope, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$2$indicator$1$1$1
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m12171b(GraphicsLayerScope graphicsLayerScope) {
                                        graphicsLayerScope.mo17924c(((Number) state.getValue()).floatValue());
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m12171b((GraphicsLayerScope) obj);
                                        return Unit.f175455a;
                                    }
                                };
                                composer2.mo14902E(objMo14909L6);
                            }
                            BoxKt.m5073a(BackgroundKt.m3851a(GraphicsLayerModifierKt.m17909a(modifierM19667b, (Function1) objMo14909L6), navigationBarItemColorsM12149a.getSelectedIndicatorColor(), ShapesKt.m12687e(NavigationBarTokens.f23577a.m14367d(), composer2, 6)), composer2, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12170b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54);
                    zMo14935p2 = composerMo14944y.mo14935p(stateM3212d);
                    objMo14909L4 = composerMo14944y.mo14909L();
                    if (zMo14935p2) {
                        objMo14909L4 = new Function0<Float>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$2$2$1
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Float invoke() {
                                return (Float) stateM3212d.getValue();
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L4);
                    } else {
                        objMo14909L4 = new Function0<Float>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$2$2$1
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Float invoke() {
                                return (Float) stateM3212d.getValue();
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L4);
                    }
                    m12155e(composableLambdaM16516e1110, composableLambdaM16516e1111, composableLambdaM16516e119, composableLambdaM16516e, z6, (Function0) objMo14909L4, composerMo14944y, ((i17 >> 9) & 57344) | 438);
                    composerMo14944y.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    navigationBarItemColors2 = navigationBarItemColorsM12149a;
                    z7 = z6;
                    modifier4 = modifier14;
                    function5 = function115;
                    z8 = z1118;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final NavigationBarItemColors navigationBarItemColors17 = navigationBarItemColors2;
                    final MutableInteractionSource mutableInteractionSource9 = mutableInteractionSource4;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12173b(Composer composer2, int i18) {
                            NavigationBarKt.m12152b(rowScope, z2, function0, function2, modifier4, z8, function5, z7, navigationBarItemColors17, mutableInteractionSource9, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12173b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 24576;
            modifier2 = modifier;
            i9 = 16 & i4;
            if (i9 != 0) {
                i5 |= 196608;
                z5 = z3;
            } else {
                z5 = z3;
                if ((i3 & 196608) == 0) {
                    if (composerMo14944y.mo14938s(z5)) {
                        i10 = 131072;
                    } else {
                        i10 = 65536;
                    }
                    i5 |= i10;
                }
            }
            i11 = 32 & i4;
            if (i11 != 0) {
                i5 |= 1572864;
                function4 = function3;
            } else {
                function4 = function3;
                if ((i3 & 1572864) == 0) {
                    if (composerMo14944y.mo14911N(function4)) {
                        i12 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i12 = 524288;
                    }
                    i5 |= i12;
                }
            }
            i13 = i4 & 64;
            if (i13 != 0) {
                i5 |= 12582912;
                z6 = z4;
            } else {
                z6 = z4;
                if ((i3 & 12582912) == 0) {
                    if (composerMo14944y.mo14938s(z6)) {
                        i14 = 8388608;
                    } else {
                        i14 = 4194304;
                    }
                    i5 |= i14;
                }
            }
            if ((i3 & 100663296) != 0) {
                i5 |= ((i4 & 128) == 0 || !composerMo14944y.mo14935p(navigationBarItemColors)) ? 33554432 : 67108864;
            }
            i15 = 256 & i4;
            if (i15 != 0) {
                i5 |= DriveFile.MODE_READ_WRITE;
            } else if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                if (composerMo14944y.mo14935p(mutableInteractionSource)) {
                    i16 = DriveFile.MODE_WRITE_ONLY;
                } else {
                    i16 = DriveFile.MODE_READ_ONLY;
                }
                i5 |= i16;
            }
            if ((i5 & 306783379) == 306783378) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i7 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier;
                    }
                    if (i9 != 0) {
                        z5 = true;
                    }
                    if (i11 != 0) {
                        function4 = null;
                    }
                    if (i13 != 0) {
                        z6 = true;
                    }
                    if ((128 & i4) != 0) {
                        navigationBarItemColorsM12149a = NavigationBarItemDefaults.f18711a.m12149a(composerMo14944y, 6);
                        i5 &= -234881025;
                    } else {
                        navigationBarItemColorsM12149a = navigationBarItemColors;
                    }
                    if (i15 != 0) {
                        i17 = i5;
                        mutableInteractionSource2 = null;
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                        i17 = i5;
                    }
                } else {
                    if (i7 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier;
                    }
                    if (i9 != 0) {
                        z5 = true;
                    }
                    if (i11 != 0) {
                        function4 = null;
                    }
                    if (i13 != 0) {
                        z6 = true;
                    }
                    if ((128 & i4) != 0) {
                        navigationBarItemColorsM12149a = NavigationBarItemDefaults.f18711a.m12149a(composerMo14944y, 6);
                        i5 &= -234881025;
                    } else {
                        navigationBarItemColorsM12149a = navigationBarItemColors;
                    }
                    if (i15 != 0) {
                        i17 = i5;
                        mutableInteractionSource2 = null;
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                        i17 = i5;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-663510974, i17, -1, "androidx.compose.material3.NavigationBarItem (NavigationBar.kt:181)");
                }
                composerMo14944y.mo14936q(-103235253);
                if (mutableInteractionSource2 == null) {
                    objMo14909L5 = composerMo14944y.mo14909L();
                    if (objMo14909L5 == Composer.INSTANCE.m14946a()) {
                        objMo14909L5 = InteractionSourceKt.m4968a();
                        composerMo14944y.mo14902E(objMo14909L5);
                    }
                    mutableInteractionSource3 = (MutableInteractionSource) objMo14909L5;
                } else {
                    mutableInteractionSource3 = mutableInteractionSource2;
                }
                composerMo14944y.mo14933n();
                final NavigationBarItemColors navigationBarItemColors18 = navigationBarItemColorsM12149a;
                final boolean z1119 = z5;
                final Function2 function116 = function4;
                final boolean z11110 = z6;
                mutableInteractionSource4 = mutableInteractionSource2;
                ComposableLambda composableLambdaM16516e1112 = ComposableLambdaKt.m16516e(-1419576100, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$styledIcon$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: c */
                    private static final long m12174c(State state) {
                        return ((Color) state.getValue()).getValue();
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12175b(Composer composer2, int i18) {
                        if ((i18 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1419576100, i18, -1, "androidx.compose.material3.NavigationBarItem.<anonymous> (NavigationBar.kt:186)");
                        }
                        State stateM3128a = SingleValueAnimationKt.m3128a(navigationBarItemColors18.m12147b(z2, z1119), AnimationSpecKt.m3258n(100, 0, null, 6, null), null, null, composer2, 48, 12);
                        Modifier modifierM21745a = (function116 == null || !(z11110 || z2)) ? Modifier.INSTANCE : SemanticsModifierKt.m21745a(Modifier.INSTANCE, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$styledIcon$1.1
                            /* JADX INFO: renamed from: b */
                            public final void m12176b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m12176b((SemanticsPropertyReceiver) obj);
                                return Unit.f175455a;
                            }
                        });
                        Function2 function117 = function2;
                        MeasurePolicy measurePolicyM5080h11 = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                        int iM14891a2 = ComposablesKt.m14891a(composer2, 0);
                        CompositionLocalMap compositionLocalMapMo14923d11 = composer2.mo14923d();
                        Modifier modifierM16934e11 = ComposedModifierKt.m16934e(composer2, modifierM21745a);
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
                        Updater.m15877e(composerM15873a2, measurePolicyM5080h11, companion12.m19971c());
                        Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d11, companion12.m19973e());
                        Function2 function2M19970b2 = companion12.m19970b();
                        if (composerM15873a2.getInserting() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                            composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                            composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                        }
                        Updater.m15877e(composerM15873a2, modifierM16934e11, companion12.m19972d());
                        BoxScopeInstance boxScopeInstance11 = BoxScopeInstance.f7298a;
                        CompositionLocalKt.m15169b(ContentColorKt.m11360a().m15383d(Color.m17822h(m12174c(stateM3128a))), function117, composer2, ProvidedValue.f24868i);
                        composer2.mo14926g();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m12175b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54);
                composerMo14944y.mo14936q(-103209106);
                if (function4 == null) {
                    composableLambdaM16516e = null;
                } else {
                    composableLambdaM16516e = ComposableLambdaKt.m16516e(1644987592, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$styledLabel$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: c */
                        private static final long m12177c(State state) {
                            return ((Color) state.getValue()).getValue();
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12178b(Composer composer2, int i18) {
                            if ((i18 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(1644987592, i18, -1, "androidx.compose.material3.NavigationBarItem.<anonymous>.<anonymous> (NavigationBar.kt:201)");
                            }
                            ProvideContentColorTextStyleKt.m13848a(m12177c(SingleValueAnimationKt.m3128a(navigationBarItemColorsM12149a.m12148c(z2, z5), AnimationSpecKt.m3258n(100, 0, null, 6, null), null, null, composer2, 48, 12)), TypographyKt.m13460c(NavigationBarTokens.f23577a.m14375l(), composer2, 6), function4, composer2, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12178b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54);
                }
                composerMo14944y.mo14933n();
                objMo14909L = composerMo14944y.mo14909L();
                companion = Composer.INSTANCE;
                if (objMo14909L == companion.m14946a()) {
                    objMo14909L = SnapshotIntStateKt.m15798a(0);
                    composerMo14944y.mo14902E(objMo14909L);
                }
                mutableIntState = (MutableIntState) objMo14909L;
                Modifier modifier15 = modifier3;
                Function2 function117 = function4;
                boolean z11111 = z5;
                Modifier modifierM5683a11 = AbstractC0724e.m5683a(rowScope, SizeKt.m5456b(SelectableKt.m6835a(modifier3, z2, mutableInteractionSource3, null, z5, Role.m21687h(Role.INSTANCE.m21700g()), function0), 0.0f, f18712a, 1, null), 1.0f, false, 2, null);
                objMo14909L2 = composerMo14944y.mo14909L();
                if (objMo14909L2 == companion.m14946a()) {
                    objMo14909L2 = new Function1<IntSize, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$1$1
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12168b(long j3) {
                            NavigationBarKt.m12154d(mutableIntState, IntSize.m23637g(j3));
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m12168b(((IntSize) obj).getPackedValue());
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                Modifier modifierM19773a11 = OnRemeasuredModifierKt.m19773a(modifierM5683a11, (Function1) objMo14909L2);
                MeasurePolicy measurePolicyM5080h11 = BoxKt.m5080h(Alignment.INSTANCE.m16913e(), true);
                iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d11 = composerMo14944y.mo14923d();
                Modifier modifierM16934e11 = ComposedModifierKt.m16934e(composerMo14944y, modifierM19773a11);
                ComposeUiNode.Companion companion12 = ComposeUiNode.INSTANCE;
                function0M19969a = companion12.m19969a();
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
                Updater.m15877e(composerM15873a, measurePolicyM5080h11, companion12.m19971c());
                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d11, companion12.m19973e());
                function2M19970b = companion12.m19970b();
                if (composerM15873a.getInserting()) {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                } else {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                }
                Updater.m15877e(composerM15873a, modifierM16934e11, companion12.m19972d());
                BoxScopeInstance boxScopeInstance11 = BoxScopeInstance.f7298a;
                if (z2) {
                    f3 = 1.0f;
                } else {
                    f3 = 0.0f;
                }
                stateM3212d = AnimateAsStateKt.m3212d(f3, AnimationSpecKt.m3258n(100, 0, null, 6, null), 0.0f, null, null, composerMo14944y, 48, 28);
                Density density11 = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                jM17475a = OffsetKt.m17475a((m12153c(mutableIntState) - density11.mo4391b1(NavigationBarTokens.f23577a.m14368e())) / 2, density11.mo4383D1(f18717f));
                Unit unit11 = Unit.f175455a;
                zMo14935p = composerMo14944y.mo14935p(mutableInteractionSource3) | composerMo14944y.mo14941v(jM17475a);
                objMo14909L3 = composerMo14944y.mo14909L();
                if (zMo14935p) {
                    objMo14909L3 = new MappedInteractionSource(mutableInteractionSource3, jM17475a, null);
                    composerMo14944y.mo14902E(objMo14909L3);
                } else {
                    objMo14909L3 = new MappedInteractionSource(mutableInteractionSource3, jM17475a, null);
                    composerMo14944y.mo14902E(objMo14909L3);
                }
                final MappedInteractionSource mappedInteractionSource11 = (MappedInteractionSource) objMo14909L3;
                ComposableLambda composableLambdaM16516e1113 = ComposableLambdaKt.m16516e(691730997, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$2$indicatorRipple$1
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12172b(Composer composer2, int i18) {
                        if ((i18 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(691730997, i18, -1, "androidx.compose.material3.NavigationBarItem.<anonymous>.<anonymous> (NavigationBar.kt:257)");
                        }
                        BoxKt.m5073a(IndicationKt.m4097b(ClipKt.m17131a(LayoutIdKt.m19667b(Modifier.INSTANCE, "indicatorRipple"), ShapesKt.m12687e(NavigationBarTokens.f23577a.m14367d(), composer2, 6)), mappedInteractionSource11, RippleKt.m12530d(false, 0.0f, 0L, composer2, 0, 7)), composer2, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m12172b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54);
                ComposableLambda composableLambdaM16516e1114 = ComposableLambdaKt.m16516e(-474426875, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$2$indicator$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12170b(Composer composer2, int i18) {
                        if ((i18 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-474426875, i18, -1, "androidx.compose.material3.NavigationBarItem.<anonymous>.<anonymous> (NavigationBar.kt:265)");
                        }
                        Modifier modifierM19667b = LayoutIdKt.m19667b(Modifier.INSTANCE, "indicator");
                        boolean zMo14935p3 = composer2.mo14935p(stateM3212d);
                        final State state = stateM3212d;
                        Object objMo14909L6 = composer2.mo14909L();
                        if (zMo14935p3 || objMo14909L6 == Composer.INSTANCE.m14946a()) {
                            objMo14909L6 = new Function1<GraphicsLayerScope, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$2$indicator$1$1$1
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12171b(GraphicsLayerScope graphicsLayerScope) {
                                    graphicsLayerScope.mo17924c(((Number) state.getValue()).floatValue());
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m12171b((GraphicsLayerScope) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composer2.mo14902E(objMo14909L6);
                        }
                        BoxKt.m5073a(BackgroundKt.m3851a(GraphicsLayerModifierKt.m17909a(modifierM19667b, (Function1) objMo14909L6), navigationBarItemColorsM12149a.getSelectedIndicatorColor(), ShapesKt.m12687e(NavigationBarTokens.f23577a.m14367d(), composer2, 6)), composer2, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m12170b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54);
                zMo14935p2 = composerMo14944y.mo14935p(stateM3212d);
                objMo14909L4 = composerMo14944y.mo14909L();
                if (zMo14935p2) {
                    objMo14909L4 = new Function0<Float>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$2$2$1
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Float invoke() {
                            return (Float) stateM3212d.getValue();
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L4);
                } else {
                    objMo14909L4 = new Function0<Float>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$2$2$1
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Float invoke() {
                            return (Float) stateM3212d.getValue();
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L4);
                }
                m12155e(composableLambdaM16516e1113, composableLambdaM16516e1114, composableLambdaM16516e1112, composableLambdaM16516e, z6, (Function0) objMo14909L4, composerMo14944y, ((i17 >> 9) & 57344) | 438);
                composerMo14944y.mo14926g();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                navigationBarItemColors2 = navigationBarItemColorsM12149a;
                z7 = z6;
                modifier4 = modifier15;
                function5 = function117;
                z8 = z11111;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i7 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier;
                    }
                    if (i9 != 0) {
                        z5 = true;
                    }
                    if (i11 != 0) {
                        function4 = null;
                    }
                    if (i13 != 0) {
                        z6 = true;
                    }
                    if ((128 & i4) != 0) {
                        navigationBarItemColorsM12149a = NavigationBarItemDefaults.f18711a.m12149a(composerMo14944y, 6);
                        i5 &= -234881025;
                    } else {
                        navigationBarItemColorsM12149a = navigationBarItemColors;
                    }
                    if (i15 != 0) {
                        i17 = i5;
                        mutableInteractionSource2 = null;
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                        i17 = i5;
                    }
                } else {
                    if (i7 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier;
                    }
                    if (i9 != 0) {
                        z5 = true;
                    }
                    if (i11 != 0) {
                        function4 = null;
                    }
                    if (i13 != 0) {
                        z6 = true;
                    }
                    if ((128 & i4) != 0) {
                        navigationBarItemColorsM12149a = NavigationBarItemDefaults.f18711a.m12149a(composerMo14944y, 6);
                        i5 &= -234881025;
                    } else {
                        navigationBarItemColorsM12149a = navigationBarItemColors;
                    }
                    if (i15 != 0) {
                        i17 = i5;
                        mutableInteractionSource2 = null;
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                        i17 = i5;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-663510974, i17, -1, "androidx.compose.material3.NavigationBarItem (NavigationBar.kt:181)");
                }
                composerMo14944y.mo14936q(-103235253);
                if (mutableInteractionSource2 == null) {
                    objMo14909L5 = composerMo14944y.mo14909L();
                    if (objMo14909L5 == Composer.INSTANCE.m14946a()) {
                        objMo14909L5 = InteractionSourceKt.m4968a();
                        composerMo14944y.mo14902E(objMo14909L5);
                    }
                    mutableInteractionSource3 = (MutableInteractionSource) objMo14909L5;
                } else {
                    mutableInteractionSource3 = mutableInteractionSource2;
                }
                composerMo14944y.mo14933n();
                final NavigationBarItemColors navigationBarItemColors19 = navigationBarItemColorsM12149a;
                final boolean z11112 = z5;
                final Function2 function118 = function4;
                final boolean z11113 = z6;
                mutableInteractionSource4 = mutableInteractionSource2;
                ComposableLambda composableLambdaM16516e1115 = ComposableLambdaKt.m16516e(-1419576100, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$styledIcon$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: c */
                    private static final long m12174c(State state) {
                        return ((Color) state.getValue()).getValue();
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12175b(Composer composer2, int i18) {
                        if ((i18 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1419576100, i18, -1, "androidx.compose.material3.NavigationBarItem.<anonymous> (NavigationBar.kt:186)");
                        }
                        State stateM3128a = SingleValueAnimationKt.m3128a(navigationBarItemColors19.m12147b(z2, z11112), AnimationSpecKt.m3258n(100, 0, null, 6, null), null, null, composer2, 48, 12);
                        Modifier modifierM21745a = (function118 == null || !(z11113 || z2)) ? Modifier.INSTANCE : SemanticsModifierKt.m21745a(Modifier.INSTANCE, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$styledIcon$1.1
                            /* JADX INFO: renamed from: b */
                            public final void m12176b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m12176b((SemanticsPropertyReceiver) obj);
                                return Unit.f175455a;
                            }
                        });
                        Function2 function119 = function2;
                        MeasurePolicy measurePolicyM5080h12 = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                        int iM14891a2 = ComposablesKt.m14891a(composer2, 0);
                        CompositionLocalMap compositionLocalMapMo14923d12 = composer2.mo14923d();
                        Modifier modifierM16934e12 = ComposedModifierKt.m16934e(composer2, modifierM21745a);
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
                        Updater.m15877e(composerM15873a2, measurePolicyM5080h12, companion13.m19971c());
                        Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d12, companion13.m19973e());
                        Function2 function2M19970b2 = companion13.m19970b();
                        if (composerM15873a2.getInserting() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                            composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                            composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                        }
                        Updater.m15877e(composerM15873a2, modifierM16934e12, companion13.m19972d());
                        BoxScopeInstance boxScopeInstance12 = BoxScopeInstance.f7298a;
                        CompositionLocalKt.m15169b(ContentColorKt.m11360a().m15383d(Color.m17822h(m12174c(stateM3128a))), function119, composer2, ProvidedValue.f24868i);
                        composer2.mo14926g();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m12175b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54);
                composerMo14944y.mo14936q(-103209106);
                if (function4 == null) {
                    composableLambdaM16516e = null;
                } else {
                    composableLambdaM16516e = ComposableLambdaKt.m16516e(1644987592, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$styledLabel$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: c */
                        private static final long m12177c(State state) {
                            return ((Color) state.getValue()).getValue();
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12178b(Composer composer2, int i18) {
                            if ((i18 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(1644987592, i18, -1, "androidx.compose.material3.NavigationBarItem.<anonymous>.<anonymous> (NavigationBar.kt:201)");
                            }
                            ProvideContentColorTextStyleKt.m13848a(m12177c(SingleValueAnimationKt.m3128a(navigationBarItemColorsM12149a.m12148c(z2, z5), AnimationSpecKt.m3258n(100, 0, null, 6, null), null, null, composer2, 48, 12)), TypographyKt.m13460c(NavigationBarTokens.f23577a.m14375l(), composer2, 6), function4, composer2, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12178b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54);
                }
                composerMo14944y.mo14933n();
                objMo14909L = composerMo14944y.mo14909L();
                companion = Composer.INSTANCE;
                if (objMo14909L == companion.m14946a()) {
                    objMo14909L = SnapshotIntStateKt.m15798a(0);
                    composerMo14944y.mo14902E(objMo14909L);
                }
                mutableIntState = (MutableIntState) objMo14909L;
                Modifier modifier16 = modifier3;
                Function2 function119 = function4;
                boolean z11114 = z5;
                Modifier modifierM5683a12 = AbstractC0724e.m5683a(rowScope, SizeKt.m5456b(SelectableKt.m6835a(modifier3, z2, mutableInteractionSource3, null, z5, Role.m21687h(Role.INSTANCE.m21700g()), function0), 0.0f, f18712a, 1, null), 1.0f, false, 2, null);
                objMo14909L2 = composerMo14944y.mo14909L();
                if (objMo14909L2 == companion.m14946a()) {
                    objMo14909L2 = new Function1<IntSize, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$1$1
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12168b(long j3) {
                            NavigationBarKt.m12154d(mutableIntState, IntSize.m23637g(j3));
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m12168b(((IntSize) obj).getPackedValue());
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                Modifier modifierM19773a12 = OnRemeasuredModifierKt.m19773a(modifierM5683a12, (Function1) objMo14909L2);
                MeasurePolicy measurePolicyM5080h12 = BoxKt.m5080h(Alignment.INSTANCE.m16913e(), true);
                iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d12 = composerMo14944y.mo14923d();
                Modifier modifierM16934e12 = ComposedModifierKt.m16934e(composerMo14944y, modifierM19773a12);
                ComposeUiNode.Companion companion13 = ComposeUiNode.INSTANCE;
                function0M19969a = companion13.m19969a();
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
                Updater.m15877e(composerM15873a, measurePolicyM5080h12, companion13.m19971c());
                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d12, companion13.m19973e());
                function2M19970b = companion13.m19970b();
                if (composerM15873a.getInserting()) {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                } else {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                }
                Updater.m15877e(composerM15873a, modifierM16934e12, companion13.m19972d());
                BoxScopeInstance boxScopeInstance12 = BoxScopeInstance.f7298a;
                if (z2) {
                    f3 = 1.0f;
                } else {
                    f3 = 0.0f;
                }
                stateM3212d = AnimateAsStateKt.m3212d(f3, AnimationSpecKt.m3258n(100, 0, null, 6, null), 0.0f, null, null, composerMo14944y, 48, 28);
                Density density12 = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                jM17475a = OffsetKt.m17475a((m12153c(mutableIntState) - density12.mo4391b1(NavigationBarTokens.f23577a.m14368e())) / 2, density12.mo4383D1(f18717f));
                Unit unit12 = Unit.f175455a;
                zMo14935p = composerMo14944y.mo14935p(mutableInteractionSource3) | composerMo14944y.mo14941v(jM17475a);
                objMo14909L3 = composerMo14944y.mo14909L();
                if (zMo14935p) {
                    objMo14909L3 = new MappedInteractionSource(mutableInteractionSource3, jM17475a, null);
                    composerMo14944y.mo14902E(objMo14909L3);
                } else {
                    objMo14909L3 = new MappedInteractionSource(mutableInteractionSource3, jM17475a, null);
                    composerMo14944y.mo14902E(objMo14909L3);
                }
                final MappedInteractionSource mappedInteractionSource12 = (MappedInteractionSource) objMo14909L3;
                ComposableLambda composableLambdaM16516e1116 = ComposableLambdaKt.m16516e(691730997, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$2$indicatorRipple$1
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12172b(Composer composer2, int i18) {
                        if ((i18 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(691730997, i18, -1, "androidx.compose.material3.NavigationBarItem.<anonymous>.<anonymous> (NavigationBar.kt:257)");
                        }
                        BoxKt.m5073a(IndicationKt.m4097b(ClipKt.m17131a(LayoutIdKt.m19667b(Modifier.INSTANCE, "indicatorRipple"), ShapesKt.m12687e(NavigationBarTokens.f23577a.m14367d(), composer2, 6)), mappedInteractionSource12, RippleKt.m12530d(false, 0.0f, 0L, composer2, 0, 7)), composer2, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m12172b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54);
                ComposableLambda composableLambdaM16516e1117 = ComposableLambdaKt.m16516e(-474426875, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$2$indicator$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12170b(Composer composer2, int i18) {
                        if ((i18 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-474426875, i18, -1, "androidx.compose.material3.NavigationBarItem.<anonymous>.<anonymous> (NavigationBar.kt:265)");
                        }
                        Modifier modifierM19667b = LayoutIdKt.m19667b(Modifier.INSTANCE, "indicator");
                        boolean zMo14935p3 = composer2.mo14935p(stateM3212d);
                        final State state = stateM3212d;
                        Object objMo14909L6 = composer2.mo14909L();
                        if (zMo14935p3 || objMo14909L6 == Composer.INSTANCE.m14946a()) {
                            objMo14909L6 = new Function1<GraphicsLayerScope, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$2$indicator$1$1$1
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12171b(GraphicsLayerScope graphicsLayerScope) {
                                    graphicsLayerScope.mo17924c(((Number) state.getValue()).floatValue());
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m12171b((GraphicsLayerScope) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composer2.mo14902E(objMo14909L6);
                        }
                        BoxKt.m5073a(BackgroundKt.m3851a(GraphicsLayerModifierKt.m17909a(modifierM19667b, (Function1) objMo14909L6), navigationBarItemColorsM12149a.getSelectedIndicatorColor(), ShapesKt.m12687e(NavigationBarTokens.f23577a.m14367d(), composer2, 6)), composer2, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m12170b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54);
                zMo14935p2 = composerMo14944y.mo14935p(stateM3212d);
                objMo14909L4 = composerMo14944y.mo14909L();
                if (zMo14935p2) {
                    objMo14909L4 = new Function0<Float>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$2$2$1
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Float invoke() {
                            return (Float) stateM3212d.getValue();
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L4);
                } else {
                    objMo14909L4 = new Function0<Float>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$2$2$1
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Float invoke() {
                            return (Float) stateM3212d.getValue();
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L4);
                }
                m12155e(composableLambdaM16516e1116, composableLambdaM16516e1117, composableLambdaM16516e1115, composableLambdaM16516e, z6, (Function0) objMo14909L4, composerMo14944y, ((i17 >> 9) & 57344) | 438);
                composerMo14944y.mo14926g();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                navigationBarItemColors2 = navigationBarItemColorsM12149a;
                z7 = z6;
                modifier4 = modifier16;
                function5 = function119;
                z8 = z11114;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final NavigationBarItemColors navigationBarItemColors110 = navigationBarItemColors2;
                final MutableInteractionSource mutableInteractionSource10 = mutableInteractionSource4;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12173b(Composer composer2, int i18) {
                        NavigationBarKt.m12152b(rowScope, z2, function0, function2, modifier4, z8, function5, z7, navigationBarItemColors110, mutableInteractionSource10, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m12173b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 3072;
        i7 = i4 & 8;
        if (i7 != 0) {
            if ((i3 & 24576) == 0) {
                modifier2 = modifier;
                if (composerMo14944y.mo14935p(modifier2)) {
                    i8 = Http2.INITIAL_MAX_FRAME_SIZE;
                } else {
                    i8 = Segment.SIZE;
                }
                i5 |= i8;
            }
            i9 = 16 & i4;
            if (i9 != 0) {
                i5 |= 196608;
                z5 = z3;
            } else {
                z5 = z3;
                if ((i3 & 196608) == 0) {
                    if (composerMo14944y.mo14938s(z5)) {
                        i10 = 131072;
                    } else {
                        i10 = 65536;
                    }
                    i5 |= i10;
                }
            }
            i11 = 32 & i4;
            if (i11 != 0) {
                i5 |= 1572864;
                function4 = function3;
            } else {
                function4 = function3;
                if ((i3 & 1572864) == 0) {
                    if (composerMo14944y.mo14911N(function4)) {
                        i12 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i12 = 524288;
                    }
                    i5 |= i12;
                }
            }
            i13 = i4 & 64;
            if (i13 != 0) {
                i5 |= 12582912;
                z6 = z4;
            } else {
                z6 = z4;
                if ((i3 & 12582912) == 0) {
                    if (composerMo14944y.mo14938s(z6)) {
                        i14 = 8388608;
                    } else {
                        i14 = 4194304;
                    }
                    i5 |= i14;
                }
            }
            if ((i3 & 100663296) != 0) {
                i5 |= ((i4 & 128) == 0 || !composerMo14944y.mo14935p(navigationBarItemColors)) ? 33554432 : 67108864;
            }
            i15 = 256 & i4;
            if (i15 != 0) {
                i5 |= DriveFile.MODE_READ_WRITE;
            } else if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                if (composerMo14944y.mo14935p(mutableInteractionSource)) {
                    i16 = DriveFile.MODE_WRITE_ONLY;
                } else {
                    i16 = DriveFile.MODE_READ_ONLY;
                }
                i5 |= i16;
            }
            if ((i5 & 306783379) == 306783378) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i7 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier;
                    }
                    if (i9 != 0) {
                        z5 = true;
                    }
                    if (i11 != 0) {
                        function4 = null;
                    }
                    if (i13 != 0) {
                        z6 = true;
                    }
                    if ((128 & i4) != 0) {
                        navigationBarItemColorsM12149a = NavigationBarItemDefaults.f18711a.m12149a(composerMo14944y, 6);
                        i5 &= -234881025;
                    } else {
                        navigationBarItemColorsM12149a = navigationBarItemColors;
                    }
                    if (i15 != 0) {
                        i17 = i5;
                        mutableInteractionSource2 = null;
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                        i17 = i5;
                    }
                } else {
                    if (i7 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier;
                    }
                    if (i9 != 0) {
                        z5 = true;
                    }
                    if (i11 != 0) {
                        function4 = null;
                    }
                    if (i13 != 0) {
                        z6 = true;
                    }
                    if ((128 & i4) != 0) {
                        navigationBarItemColorsM12149a = NavigationBarItemDefaults.f18711a.m12149a(composerMo14944y, 6);
                        i5 &= -234881025;
                    } else {
                        navigationBarItemColorsM12149a = navigationBarItemColors;
                    }
                    if (i15 != 0) {
                        i17 = i5;
                        mutableInteractionSource2 = null;
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                        i17 = i5;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-663510974, i17, -1, "androidx.compose.material3.NavigationBarItem (NavigationBar.kt:181)");
                }
                composerMo14944y.mo14936q(-103235253);
                if (mutableInteractionSource2 == null) {
                    objMo14909L5 = composerMo14944y.mo14909L();
                    if (objMo14909L5 == Composer.INSTANCE.m14946a()) {
                        objMo14909L5 = InteractionSourceKt.m4968a();
                        composerMo14944y.mo14902E(objMo14909L5);
                    }
                    mutableInteractionSource3 = (MutableInteractionSource) objMo14909L5;
                } else {
                    mutableInteractionSource3 = mutableInteractionSource2;
                }
                composerMo14944y.mo14933n();
                final NavigationBarItemColors navigationBarItemColors111 = navigationBarItemColorsM12149a;
                final boolean z11115 = z5;
                final Function2 function1110 = function4;
                final boolean z11116 = z6;
                mutableInteractionSource4 = mutableInteractionSource2;
                ComposableLambda composableLambdaM16516e1118 = ComposableLambdaKt.m16516e(-1419576100, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$styledIcon$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: c */
                    private static final long m12174c(State state) {
                        return ((Color) state.getValue()).getValue();
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12175b(Composer composer2, int i18) {
                        if ((i18 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1419576100, i18, -1, "androidx.compose.material3.NavigationBarItem.<anonymous> (NavigationBar.kt:186)");
                        }
                        State stateM3128a = SingleValueAnimationKt.m3128a(navigationBarItemColors111.m12147b(z2, z11115), AnimationSpecKt.m3258n(100, 0, null, 6, null), null, null, composer2, 48, 12);
                        Modifier modifierM21745a = (function1110 == null || !(z11116 || z2)) ? Modifier.INSTANCE : SemanticsModifierKt.m21745a(Modifier.INSTANCE, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$styledIcon$1.1
                            /* JADX INFO: renamed from: b */
                            public final void m12176b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m12176b((SemanticsPropertyReceiver) obj);
                                return Unit.f175455a;
                            }
                        });
                        Function2 function1111 = function2;
                        MeasurePolicy measurePolicyM5080h13 = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                        int iM14891a2 = ComposablesKt.m14891a(composer2, 0);
                        CompositionLocalMap compositionLocalMapMo14923d13 = composer2.mo14923d();
                        Modifier modifierM16934e13 = ComposedModifierKt.m16934e(composer2, modifierM21745a);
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
                        Updater.m15877e(composerM15873a2, measurePolicyM5080h13, companion14.m19971c());
                        Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d13, companion14.m19973e());
                        Function2 function2M19970b2 = companion14.m19970b();
                        if (composerM15873a2.getInserting() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                            composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                            composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                        }
                        Updater.m15877e(composerM15873a2, modifierM16934e13, companion14.m19972d());
                        BoxScopeInstance boxScopeInstance13 = BoxScopeInstance.f7298a;
                        CompositionLocalKt.m15169b(ContentColorKt.m11360a().m15383d(Color.m17822h(m12174c(stateM3128a))), function1111, composer2, ProvidedValue.f24868i);
                        composer2.mo14926g();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m12175b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54);
                composerMo14944y.mo14936q(-103209106);
                if (function4 == null) {
                    composableLambdaM16516e = null;
                } else {
                    composableLambdaM16516e = ComposableLambdaKt.m16516e(1644987592, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$styledLabel$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: c */
                        private static final long m12177c(State state) {
                            return ((Color) state.getValue()).getValue();
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12178b(Composer composer2, int i18) {
                            if ((i18 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(1644987592, i18, -1, "androidx.compose.material3.NavigationBarItem.<anonymous>.<anonymous> (NavigationBar.kt:201)");
                            }
                            ProvideContentColorTextStyleKt.m13848a(m12177c(SingleValueAnimationKt.m3128a(navigationBarItemColorsM12149a.m12148c(z2, z5), AnimationSpecKt.m3258n(100, 0, null, 6, null), null, null, composer2, 48, 12)), TypographyKt.m13460c(NavigationBarTokens.f23577a.m14375l(), composer2, 6), function4, composer2, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12178b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54);
                }
                composerMo14944y.mo14933n();
                objMo14909L = composerMo14944y.mo14909L();
                companion = Composer.INSTANCE;
                if (objMo14909L == companion.m14946a()) {
                    objMo14909L = SnapshotIntStateKt.m15798a(0);
                    composerMo14944y.mo14902E(objMo14909L);
                }
                mutableIntState = (MutableIntState) objMo14909L;
                Modifier modifier17 = modifier3;
                Function2 function1111 = function4;
                boolean z11117 = z5;
                Modifier modifierM5683a13 = AbstractC0724e.m5683a(rowScope, SizeKt.m5456b(SelectableKt.m6835a(modifier3, z2, mutableInteractionSource3, null, z5, Role.m21687h(Role.INSTANCE.m21700g()), function0), 0.0f, f18712a, 1, null), 1.0f, false, 2, null);
                objMo14909L2 = composerMo14944y.mo14909L();
                if (objMo14909L2 == companion.m14946a()) {
                    objMo14909L2 = new Function1<IntSize, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$1$1
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12168b(long j3) {
                            NavigationBarKt.m12154d(mutableIntState, IntSize.m23637g(j3));
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m12168b(((IntSize) obj).getPackedValue());
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                Modifier modifierM19773a13 = OnRemeasuredModifierKt.m19773a(modifierM5683a13, (Function1) objMo14909L2);
                MeasurePolicy measurePolicyM5080h13 = BoxKt.m5080h(Alignment.INSTANCE.m16913e(), true);
                iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d13 = composerMo14944y.mo14923d();
                Modifier modifierM16934e13 = ComposedModifierKt.m16934e(composerMo14944y, modifierM19773a13);
                ComposeUiNode.Companion companion14 = ComposeUiNode.INSTANCE;
                function0M19969a = companion14.m19969a();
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
                Updater.m15877e(composerM15873a, measurePolicyM5080h13, companion14.m19971c());
                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d13, companion14.m19973e());
                function2M19970b = companion14.m19970b();
                if (composerM15873a.getInserting()) {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                } else {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                }
                Updater.m15877e(composerM15873a, modifierM16934e13, companion14.m19972d());
                BoxScopeInstance boxScopeInstance13 = BoxScopeInstance.f7298a;
                if (z2) {
                    f3 = 1.0f;
                } else {
                    f3 = 0.0f;
                }
                stateM3212d = AnimateAsStateKt.m3212d(f3, AnimationSpecKt.m3258n(100, 0, null, 6, null), 0.0f, null, null, composerMo14944y, 48, 28);
                Density density13 = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                jM17475a = OffsetKt.m17475a((m12153c(mutableIntState) - density13.mo4391b1(NavigationBarTokens.f23577a.m14368e())) / 2, density13.mo4383D1(f18717f));
                Unit unit13 = Unit.f175455a;
                zMo14935p = composerMo14944y.mo14935p(mutableInteractionSource3) | composerMo14944y.mo14941v(jM17475a);
                objMo14909L3 = composerMo14944y.mo14909L();
                if (zMo14935p) {
                    objMo14909L3 = new MappedInteractionSource(mutableInteractionSource3, jM17475a, null);
                    composerMo14944y.mo14902E(objMo14909L3);
                } else {
                    objMo14909L3 = new MappedInteractionSource(mutableInteractionSource3, jM17475a, null);
                    composerMo14944y.mo14902E(objMo14909L3);
                }
                final MappedInteractionSource mappedInteractionSource13 = (MappedInteractionSource) objMo14909L3;
                ComposableLambda composableLambdaM16516e1119 = ComposableLambdaKt.m16516e(691730997, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$2$indicatorRipple$1
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12172b(Composer composer2, int i18) {
                        if ((i18 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(691730997, i18, -1, "androidx.compose.material3.NavigationBarItem.<anonymous>.<anonymous> (NavigationBar.kt:257)");
                        }
                        BoxKt.m5073a(IndicationKt.m4097b(ClipKt.m17131a(LayoutIdKt.m19667b(Modifier.INSTANCE, "indicatorRipple"), ShapesKt.m12687e(NavigationBarTokens.f23577a.m14367d(), composer2, 6)), mappedInteractionSource13, RippleKt.m12530d(false, 0.0f, 0L, composer2, 0, 7)), composer2, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m12172b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54);
                ComposableLambda composableLambdaM16516e11110 = ComposableLambdaKt.m16516e(-474426875, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$2$indicator$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12170b(Composer composer2, int i18) {
                        if ((i18 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-474426875, i18, -1, "androidx.compose.material3.NavigationBarItem.<anonymous>.<anonymous> (NavigationBar.kt:265)");
                        }
                        Modifier modifierM19667b = LayoutIdKt.m19667b(Modifier.INSTANCE, "indicator");
                        boolean zMo14935p3 = composer2.mo14935p(stateM3212d);
                        final State state = stateM3212d;
                        Object objMo14909L6 = composer2.mo14909L();
                        if (zMo14935p3 || objMo14909L6 == Composer.INSTANCE.m14946a()) {
                            objMo14909L6 = new Function1<GraphicsLayerScope, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$2$indicator$1$1$1
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12171b(GraphicsLayerScope graphicsLayerScope) {
                                    graphicsLayerScope.mo17924c(((Number) state.getValue()).floatValue());
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m12171b((GraphicsLayerScope) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composer2.mo14902E(objMo14909L6);
                        }
                        BoxKt.m5073a(BackgroundKt.m3851a(GraphicsLayerModifierKt.m17909a(modifierM19667b, (Function1) objMo14909L6), navigationBarItemColorsM12149a.getSelectedIndicatorColor(), ShapesKt.m12687e(NavigationBarTokens.f23577a.m14367d(), composer2, 6)), composer2, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m12170b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54);
                zMo14935p2 = composerMo14944y.mo14935p(stateM3212d);
                objMo14909L4 = composerMo14944y.mo14909L();
                if (zMo14935p2) {
                    objMo14909L4 = new Function0<Float>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$2$2$1
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Float invoke() {
                            return (Float) stateM3212d.getValue();
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L4);
                } else {
                    objMo14909L4 = new Function0<Float>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$2$2$1
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Float invoke() {
                            return (Float) stateM3212d.getValue();
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L4);
                }
                m12155e(composableLambdaM16516e1119, composableLambdaM16516e11110, composableLambdaM16516e1118, composableLambdaM16516e, z6, (Function0) objMo14909L4, composerMo14944y, ((i17 >> 9) & 57344) | 438);
                composerMo14944y.mo14926g();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                navigationBarItemColors2 = navigationBarItemColorsM12149a;
                z7 = z6;
                modifier4 = modifier17;
                function5 = function1111;
                z8 = z11117;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i7 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier;
                    }
                    if (i9 != 0) {
                        z5 = true;
                    }
                    if (i11 != 0) {
                        function4 = null;
                    }
                    if (i13 != 0) {
                        z6 = true;
                    }
                    if ((128 & i4) != 0) {
                        navigationBarItemColorsM12149a = NavigationBarItemDefaults.f18711a.m12149a(composerMo14944y, 6);
                        i5 &= -234881025;
                    } else {
                        navigationBarItemColorsM12149a = navigationBarItemColors;
                    }
                    if (i15 != 0) {
                        i17 = i5;
                        mutableInteractionSource2 = null;
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                        i17 = i5;
                    }
                } else {
                    if (i7 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier;
                    }
                    if (i9 != 0) {
                        z5 = true;
                    }
                    if (i11 != 0) {
                        function4 = null;
                    }
                    if (i13 != 0) {
                        z6 = true;
                    }
                    if ((128 & i4) != 0) {
                        navigationBarItemColorsM12149a = NavigationBarItemDefaults.f18711a.m12149a(composerMo14944y, 6);
                        i5 &= -234881025;
                    } else {
                        navigationBarItemColorsM12149a = navigationBarItemColors;
                    }
                    if (i15 != 0) {
                        i17 = i5;
                        mutableInteractionSource2 = null;
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                        i17 = i5;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-663510974, i17, -1, "androidx.compose.material3.NavigationBarItem (NavigationBar.kt:181)");
                }
                composerMo14944y.mo14936q(-103235253);
                if (mutableInteractionSource2 == null) {
                    objMo14909L5 = composerMo14944y.mo14909L();
                    if (objMo14909L5 == Composer.INSTANCE.m14946a()) {
                        objMo14909L5 = InteractionSourceKt.m4968a();
                        composerMo14944y.mo14902E(objMo14909L5);
                    }
                    mutableInteractionSource3 = (MutableInteractionSource) objMo14909L5;
                } else {
                    mutableInteractionSource3 = mutableInteractionSource2;
                }
                composerMo14944y.mo14933n();
                final NavigationBarItemColors navigationBarItemColors112 = navigationBarItemColorsM12149a;
                final boolean z11118 = z5;
                final Function2 function1112 = function4;
                final boolean z11119 = z6;
                mutableInteractionSource4 = mutableInteractionSource2;
                ComposableLambda composableLambdaM16516e11111 = ComposableLambdaKt.m16516e(-1419576100, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$styledIcon$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: c */
                    private static final long m12174c(State state) {
                        return ((Color) state.getValue()).getValue();
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12175b(Composer composer2, int i18) {
                        if ((i18 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1419576100, i18, -1, "androidx.compose.material3.NavigationBarItem.<anonymous> (NavigationBar.kt:186)");
                        }
                        State stateM3128a = SingleValueAnimationKt.m3128a(navigationBarItemColors112.m12147b(z2, z11118), AnimationSpecKt.m3258n(100, 0, null, 6, null), null, null, composer2, 48, 12);
                        Modifier modifierM21745a = (function1112 == null || !(z11119 || z2)) ? Modifier.INSTANCE : SemanticsModifierKt.m21745a(Modifier.INSTANCE, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$styledIcon$1.1
                            /* JADX INFO: renamed from: b */
                            public final void m12176b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m12176b((SemanticsPropertyReceiver) obj);
                                return Unit.f175455a;
                            }
                        });
                        Function2 function1113 = function2;
                        MeasurePolicy measurePolicyM5080h14 = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                        int iM14891a2 = ComposablesKt.m14891a(composer2, 0);
                        CompositionLocalMap compositionLocalMapMo14923d14 = composer2.mo14923d();
                        Modifier modifierM16934e14 = ComposedModifierKt.m16934e(composer2, modifierM21745a);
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
                        Updater.m15877e(composerM15873a2, measurePolicyM5080h14, companion15.m19971c());
                        Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d14, companion15.m19973e());
                        Function2 function2M19970b2 = companion15.m19970b();
                        if (composerM15873a2.getInserting() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                            composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                            composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                        }
                        Updater.m15877e(composerM15873a2, modifierM16934e14, companion15.m19972d());
                        BoxScopeInstance boxScopeInstance14 = BoxScopeInstance.f7298a;
                        CompositionLocalKt.m15169b(ContentColorKt.m11360a().m15383d(Color.m17822h(m12174c(stateM3128a))), function1113, composer2, ProvidedValue.f24868i);
                        composer2.mo14926g();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m12175b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54);
                composerMo14944y.mo14936q(-103209106);
                if (function4 == null) {
                    composableLambdaM16516e = null;
                } else {
                    composableLambdaM16516e = ComposableLambdaKt.m16516e(1644987592, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$styledLabel$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: c */
                        private static final long m12177c(State state) {
                            return ((Color) state.getValue()).getValue();
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12178b(Composer composer2, int i18) {
                            if ((i18 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(1644987592, i18, -1, "androidx.compose.material3.NavigationBarItem.<anonymous>.<anonymous> (NavigationBar.kt:201)");
                            }
                            ProvideContentColorTextStyleKt.m13848a(m12177c(SingleValueAnimationKt.m3128a(navigationBarItemColorsM12149a.m12148c(z2, z5), AnimationSpecKt.m3258n(100, 0, null, 6, null), null, null, composer2, 48, 12)), TypographyKt.m13460c(NavigationBarTokens.f23577a.m14375l(), composer2, 6), function4, composer2, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12178b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54);
                }
                composerMo14944y.mo14933n();
                objMo14909L = composerMo14944y.mo14909L();
                companion = Composer.INSTANCE;
                if (objMo14909L == companion.m14946a()) {
                    objMo14909L = SnapshotIntStateKt.m15798a(0);
                    composerMo14944y.mo14902E(objMo14909L);
                }
                mutableIntState = (MutableIntState) objMo14909L;
                Modifier modifier18 = modifier3;
                Function2 function1113 = function4;
                boolean z111110 = z5;
                Modifier modifierM5683a14 = AbstractC0724e.m5683a(rowScope, SizeKt.m5456b(SelectableKt.m6835a(modifier3, z2, mutableInteractionSource3, null, z5, Role.m21687h(Role.INSTANCE.m21700g()), function0), 0.0f, f18712a, 1, null), 1.0f, false, 2, null);
                objMo14909L2 = composerMo14944y.mo14909L();
                if (objMo14909L2 == companion.m14946a()) {
                    objMo14909L2 = new Function1<IntSize, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$1$1
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12168b(long j3) {
                            NavigationBarKt.m12154d(mutableIntState, IntSize.m23637g(j3));
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m12168b(((IntSize) obj).getPackedValue());
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                Modifier modifierM19773a14 = OnRemeasuredModifierKt.m19773a(modifierM5683a14, (Function1) objMo14909L2);
                MeasurePolicy measurePolicyM5080h14 = BoxKt.m5080h(Alignment.INSTANCE.m16913e(), true);
                iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d14 = composerMo14944y.mo14923d();
                Modifier modifierM16934e14 = ComposedModifierKt.m16934e(composerMo14944y, modifierM19773a14);
                ComposeUiNode.Companion companion15 = ComposeUiNode.INSTANCE;
                function0M19969a = companion15.m19969a();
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
                Updater.m15877e(composerM15873a, measurePolicyM5080h14, companion15.m19971c());
                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d14, companion15.m19973e());
                function2M19970b = companion15.m19970b();
                if (composerM15873a.getInserting()) {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                } else {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                }
                Updater.m15877e(composerM15873a, modifierM16934e14, companion15.m19972d());
                BoxScopeInstance boxScopeInstance14 = BoxScopeInstance.f7298a;
                if (z2) {
                    f3 = 1.0f;
                } else {
                    f3 = 0.0f;
                }
                stateM3212d = AnimateAsStateKt.m3212d(f3, AnimationSpecKt.m3258n(100, 0, null, 6, null), 0.0f, null, null, composerMo14944y, 48, 28);
                Density density14 = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                jM17475a = OffsetKt.m17475a((m12153c(mutableIntState) - density14.mo4391b1(NavigationBarTokens.f23577a.m14368e())) / 2, density14.mo4383D1(f18717f));
                Unit unit14 = Unit.f175455a;
                zMo14935p = composerMo14944y.mo14935p(mutableInteractionSource3) | composerMo14944y.mo14941v(jM17475a);
                objMo14909L3 = composerMo14944y.mo14909L();
                if (zMo14935p) {
                    objMo14909L3 = new MappedInteractionSource(mutableInteractionSource3, jM17475a, null);
                    composerMo14944y.mo14902E(objMo14909L3);
                } else {
                    objMo14909L3 = new MappedInteractionSource(mutableInteractionSource3, jM17475a, null);
                    composerMo14944y.mo14902E(objMo14909L3);
                }
                final MappedInteractionSource mappedInteractionSource14 = (MappedInteractionSource) objMo14909L3;
                ComposableLambda composableLambdaM16516e11112 = ComposableLambdaKt.m16516e(691730997, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$2$indicatorRipple$1
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12172b(Composer composer2, int i18) {
                        if ((i18 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(691730997, i18, -1, "androidx.compose.material3.NavigationBarItem.<anonymous>.<anonymous> (NavigationBar.kt:257)");
                        }
                        BoxKt.m5073a(IndicationKt.m4097b(ClipKt.m17131a(LayoutIdKt.m19667b(Modifier.INSTANCE, "indicatorRipple"), ShapesKt.m12687e(NavigationBarTokens.f23577a.m14367d(), composer2, 6)), mappedInteractionSource14, RippleKt.m12530d(false, 0.0f, 0L, composer2, 0, 7)), composer2, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m12172b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54);
                ComposableLambda composableLambdaM16516e11113 = ComposableLambdaKt.m16516e(-474426875, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$2$indicator$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12170b(Composer composer2, int i18) {
                        if ((i18 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-474426875, i18, -1, "androidx.compose.material3.NavigationBarItem.<anonymous>.<anonymous> (NavigationBar.kt:265)");
                        }
                        Modifier modifierM19667b = LayoutIdKt.m19667b(Modifier.INSTANCE, "indicator");
                        boolean zMo14935p3 = composer2.mo14935p(stateM3212d);
                        final State state = stateM3212d;
                        Object objMo14909L6 = composer2.mo14909L();
                        if (zMo14935p3 || objMo14909L6 == Composer.INSTANCE.m14946a()) {
                            objMo14909L6 = new Function1<GraphicsLayerScope, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$2$indicator$1$1$1
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12171b(GraphicsLayerScope graphicsLayerScope) {
                                    graphicsLayerScope.mo17924c(((Number) state.getValue()).floatValue());
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m12171b((GraphicsLayerScope) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composer2.mo14902E(objMo14909L6);
                        }
                        BoxKt.m5073a(BackgroundKt.m3851a(GraphicsLayerModifierKt.m17909a(modifierM19667b, (Function1) objMo14909L6), navigationBarItemColorsM12149a.getSelectedIndicatorColor(), ShapesKt.m12687e(NavigationBarTokens.f23577a.m14367d(), composer2, 6)), composer2, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m12170b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54);
                zMo14935p2 = composerMo14944y.mo14935p(stateM3212d);
                objMo14909L4 = composerMo14944y.mo14909L();
                if (zMo14935p2) {
                    objMo14909L4 = new Function0<Float>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$2$2$1
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Float invoke() {
                            return (Float) stateM3212d.getValue();
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L4);
                } else {
                    objMo14909L4 = new Function0<Float>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$2$2$1
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Float invoke() {
                            return (Float) stateM3212d.getValue();
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L4);
                }
                m12155e(composableLambdaM16516e11112, composableLambdaM16516e11113, composableLambdaM16516e11111, composableLambdaM16516e, z6, (Function0) objMo14909L4, composerMo14944y, ((i17 >> 9) & 57344) | 438);
                composerMo14944y.mo14926g();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                navigationBarItemColors2 = navigationBarItemColorsM12149a;
                z7 = z6;
                modifier4 = modifier18;
                function5 = function1113;
                z8 = z111110;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final NavigationBarItemColors navigationBarItemColors113 = navigationBarItemColors2;
                final MutableInteractionSource mutableInteractionSource11 = mutableInteractionSource4;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12173b(Composer composer2, int i18) {
                        NavigationBarKt.m12152b(rowScope, z2, function0, function2, modifier4, z8, function5, z7, navigationBarItemColors113, mutableInteractionSource11, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m12173b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 24576;
        modifier2 = modifier;
        i9 = 16 & i4;
        if (i9 != 0) {
            i5 |= 196608;
            z5 = z3;
        } else {
            z5 = z3;
            if ((i3 & 196608) == 0) {
                if (composerMo14944y.mo14938s(z5)) {
                    i10 = 131072;
                } else {
                    i10 = 65536;
                }
                i5 |= i10;
            }
        }
        i11 = 32 & i4;
        if (i11 != 0) {
            i5 |= 1572864;
            function4 = function3;
        } else {
            function4 = function3;
            if ((i3 & 1572864) == 0) {
                if (composerMo14944y.mo14911N(function4)) {
                    i12 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                } else {
                    i12 = 524288;
                }
                i5 |= i12;
            }
        }
        i13 = i4 & 64;
        if (i13 != 0) {
            i5 |= 12582912;
            z6 = z4;
        } else {
            z6 = z4;
            if ((i3 & 12582912) == 0) {
                if (composerMo14944y.mo14938s(z6)) {
                    i14 = 8388608;
                } else {
                    i14 = 4194304;
                }
                i5 |= i14;
            }
        }
        if ((i3 & 100663296) != 0) {
            i5 |= ((i4 & 128) == 0 || !composerMo14944y.mo14935p(navigationBarItemColors)) ? 33554432 : 67108864;
        }
        i15 = 256 & i4;
        if (i15 != 0) {
            i5 |= DriveFile.MODE_READ_WRITE;
        } else if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
            if (composerMo14944y.mo14935p(mutableInteractionSource)) {
                i16 = DriveFile.MODE_WRITE_ONLY;
            } else {
                i16 = DriveFile.MODE_READ_ONLY;
            }
            i5 |= i16;
        }
        if ((i5 & 306783379) == 306783378) {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i7 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier;
                }
                if (i9 != 0) {
                    z5 = true;
                }
                if (i11 != 0) {
                    function4 = null;
                }
                if (i13 != 0) {
                    z6 = true;
                }
                if ((128 & i4) != 0) {
                    navigationBarItemColorsM12149a = NavigationBarItemDefaults.f18711a.m12149a(composerMo14944y, 6);
                    i5 &= -234881025;
                } else {
                    navigationBarItemColorsM12149a = navigationBarItemColors;
                }
                if (i15 != 0) {
                    i17 = i5;
                    mutableInteractionSource2 = null;
                } else {
                    mutableInteractionSource2 = mutableInteractionSource;
                    i17 = i5;
                }
            } else {
                if (i7 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier;
                }
                if (i9 != 0) {
                    z5 = true;
                }
                if (i11 != 0) {
                    function4 = null;
                }
                if (i13 != 0) {
                    z6 = true;
                }
                if ((128 & i4) != 0) {
                    navigationBarItemColorsM12149a = NavigationBarItemDefaults.f18711a.m12149a(composerMo14944y, 6);
                    i5 &= -234881025;
                } else {
                    navigationBarItemColorsM12149a = navigationBarItemColors;
                }
                if (i15 != 0) {
                    i17 = i5;
                    mutableInteractionSource2 = null;
                } else {
                    mutableInteractionSource2 = mutableInteractionSource;
                    i17 = i5;
                }
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-663510974, i17, -1, "androidx.compose.material3.NavigationBarItem (NavigationBar.kt:181)");
            }
            composerMo14944y.mo14936q(-103235253);
            if (mutableInteractionSource2 == null) {
                objMo14909L5 = composerMo14944y.mo14909L();
                if (objMo14909L5 == Composer.INSTANCE.m14946a()) {
                    objMo14909L5 = InteractionSourceKt.m4968a();
                    composerMo14944y.mo14902E(objMo14909L5);
                }
                mutableInteractionSource3 = (MutableInteractionSource) objMo14909L5;
            } else {
                mutableInteractionSource3 = mutableInteractionSource2;
            }
            composerMo14944y.mo14933n();
            final NavigationBarItemColors navigationBarItemColors114 = navigationBarItemColorsM12149a;
            final boolean z111111 = z5;
            final Function2 function1114 = function4;
            final boolean z111112 = z6;
            mutableInteractionSource4 = mutableInteractionSource2;
            ComposableLambda composableLambdaM16516e11114 = ComposableLambdaKt.m16516e(-1419576100, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$styledIcon$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: c */
                private static final long m12174c(State state) {
                    return ((Color) state.getValue()).getValue();
                }

                /* JADX INFO: renamed from: b */
                public final void m12175b(Composer composer2, int i18) {
                    if ((i18 & 3) == 2 && composer2.mo14921b()) {
                        composer2.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1419576100, i18, -1, "androidx.compose.material3.NavigationBarItem.<anonymous> (NavigationBar.kt:186)");
                    }
                    State stateM3128a = SingleValueAnimationKt.m3128a(navigationBarItemColors114.m12147b(z2, z111111), AnimationSpecKt.m3258n(100, 0, null, 6, null), null, null, composer2, 48, 12);
                    Modifier modifierM21745a = (function1114 == null || !(z111112 || z2)) ? Modifier.INSTANCE : SemanticsModifierKt.m21745a(Modifier.INSTANCE, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$styledIcon$1.1
                        /* JADX INFO: renamed from: b */
                        public final void m12176b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m12176b((SemanticsPropertyReceiver) obj);
                            return Unit.f175455a;
                        }
                    });
                    Function2 function1115 = function2;
                    MeasurePolicy measurePolicyM5080h15 = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                    int iM14891a2 = ComposablesKt.m14891a(composer2, 0);
                    CompositionLocalMap compositionLocalMapMo14923d15 = composer2.mo14923d();
                    Modifier modifierM16934e15 = ComposedModifierKt.m16934e(composer2, modifierM21745a);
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
                    Updater.m15877e(composerM15873a2, measurePolicyM5080h15, companion16.m19971c());
                    Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d15, companion16.m19973e());
                    Function2 function2M19970b2 = companion16.m19970b();
                    if (composerM15873a2.getInserting() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                        composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                        composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                    }
                    Updater.m15877e(composerM15873a2, modifierM16934e15, companion16.m19972d());
                    BoxScopeInstance boxScopeInstance15 = BoxScopeInstance.f7298a;
                    CompositionLocalKt.m15169b(ContentColorKt.m11360a().m15383d(Color.m17822h(m12174c(stateM3128a))), function1115, composer2, ProvidedValue.f24868i);
                    composer2.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m12175b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54);
            composerMo14944y.mo14936q(-103209106);
            if (function4 == null) {
                composableLambdaM16516e = null;
            } else {
                composableLambdaM16516e = ComposableLambdaKt.m16516e(1644987592, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$styledLabel$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: c */
                    private static final long m12177c(State state) {
                        return ((Color) state.getValue()).getValue();
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12178b(Composer composer2, int i18) {
                        if ((i18 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1644987592, i18, -1, "androidx.compose.material3.NavigationBarItem.<anonymous>.<anonymous> (NavigationBar.kt:201)");
                        }
                        ProvideContentColorTextStyleKt.m13848a(m12177c(SingleValueAnimationKt.m3128a(navigationBarItemColorsM12149a.m12148c(z2, z5), AnimationSpecKt.m3258n(100, 0, null, 6, null), null, null, composer2, 48, 12)), TypographyKt.m13460c(NavigationBarTokens.f23577a.m14375l(), composer2, 6), function4, composer2, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m12178b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54);
            }
            composerMo14944y.mo14933n();
            objMo14909L = composerMo14944y.mo14909L();
            companion = Composer.INSTANCE;
            if (objMo14909L == companion.m14946a()) {
                objMo14909L = SnapshotIntStateKt.m15798a(0);
                composerMo14944y.mo14902E(objMo14909L);
            }
            mutableIntState = (MutableIntState) objMo14909L;
            Modifier modifier19 = modifier3;
            Function2 function1115 = function4;
            boolean z111113 = z5;
            Modifier modifierM5683a15 = AbstractC0724e.m5683a(rowScope, SizeKt.m5456b(SelectableKt.m6835a(modifier3, z2, mutableInteractionSource3, null, z5, Role.m21687h(Role.INSTANCE.m21700g()), function0), 0.0f, f18712a, 1, null), 1.0f, false, 2, null);
            objMo14909L2 = composerMo14944y.mo14909L();
            if (objMo14909L2 == companion.m14946a()) {
                objMo14909L2 = new Function1<IntSize, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$1$1
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12168b(long j3) {
                        NavigationBarKt.m12154d(mutableIntState, IntSize.m23637g(j3));
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m12168b(((IntSize) obj).getPackedValue());
                        return Unit.f175455a;
                    }
                };
                composerMo14944y.mo14902E(objMo14909L2);
            }
            Modifier modifierM19773a15 = OnRemeasuredModifierKt.m19773a(modifierM5683a15, (Function1) objMo14909L2);
            MeasurePolicy measurePolicyM5080h15 = BoxKt.m5080h(Alignment.INSTANCE.m16913e(), true);
            iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d15 = composerMo14944y.mo14923d();
            Modifier modifierM16934e15 = ComposedModifierKt.m16934e(composerMo14944y, modifierM19773a15);
            ComposeUiNode.Companion companion16 = ComposeUiNode.INSTANCE;
            function0M19969a = companion16.m19969a();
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
            Updater.m15877e(composerM15873a, measurePolicyM5080h15, companion16.m19971c());
            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d15, companion16.m19973e());
            function2M19970b = companion16.m19970b();
            if (composerM15873a.getInserting()) {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            } else {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            }
            Updater.m15877e(composerM15873a, modifierM16934e15, companion16.m19972d());
            BoxScopeInstance boxScopeInstance15 = BoxScopeInstance.f7298a;
            if (z2) {
                f3 = 1.0f;
            } else {
                f3 = 0.0f;
            }
            stateM3212d = AnimateAsStateKt.m3212d(f3, AnimationSpecKt.m3258n(100, 0, null, 6, null), 0.0f, null, null, composerMo14944y, 48, 28);
            Density density15 = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
            jM17475a = OffsetKt.m17475a((m12153c(mutableIntState) - density15.mo4391b1(NavigationBarTokens.f23577a.m14368e())) / 2, density15.mo4383D1(f18717f));
            Unit unit15 = Unit.f175455a;
            zMo14935p = composerMo14944y.mo14935p(mutableInteractionSource3) | composerMo14944y.mo14941v(jM17475a);
            objMo14909L3 = composerMo14944y.mo14909L();
            if (zMo14935p) {
                objMo14909L3 = new MappedInteractionSource(mutableInteractionSource3, jM17475a, null);
                composerMo14944y.mo14902E(objMo14909L3);
            } else {
                objMo14909L3 = new MappedInteractionSource(mutableInteractionSource3, jM17475a, null);
                composerMo14944y.mo14902E(objMo14909L3);
            }
            final MappedInteractionSource mappedInteractionSource15 = (MappedInteractionSource) objMo14909L3;
            ComposableLambda composableLambdaM16516e11115 = ComposableLambdaKt.m16516e(691730997, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$2$indicatorRipple$1
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m12172b(Composer composer2, int i18) {
                    if ((i18 & 3) == 2 && composer2.mo14921b()) {
                        composer2.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(691730997, i18, -1, "androidx.compose.material3.NavigationBarItem.<anonymous>.<anonymous> (NavigationBar.kt:257)");
                    }
                    BoxKt.m5073a(IndicationKt.m4097b(ClipKt.m17131a(LayoutIdKt.m19667b(Modifier.INSTANCE, "indicatorRipple"), ShapesKt.m12687e(NavigationBarTokens.f23577a.m14367d(), composer2, 6)), mappedInteractionSource15, RippleKt.m12530d(false, 0.0f, 0L, composer2, 0, 7)), composer2, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m12172b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54);
            ComposableLambda composableLambdaM16516e11116 = ComposableLambdaKt.m16516e(-474426875, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$2$indicator$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m12170b(Composer composer2, int i18) {
                    if ((i18 & 3) == 2 && composer2.mo14921b()) {
                        composer2.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-474426875, i18, -1, "androidx.compose.material3.NavigationBarItem.<anonymous>.<anonymous> (NavigationBar.kt:265)");
                    }
                    Modifier modifierM19667b = LayoutIdKt.m19667b(Modifier.INSTANCE, "indicator");
                    boolean zMo14935p3 = composer2.mo14935p(stateM3212d);
                    final State state = stateM3212d;
                    Object objMo14909L6 = composer2.mo14909L();
                    if (zMo14935p3 || objMo14909L6 == Composer.INSTANCE.m14946a()) {
                        objMo14909L6 = new Function1<GraphicsLayerScope, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$2$indicator$1$1$1
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12171b(GraphicsLayerScope graphicsLayerScope) {
                                graphicsLayerScope.mo17924c(((Number) state.getValue()).floatValue());
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m12171b((GraphicsLayerScope) obj);
                                return Unit.f175455a;
                            }
                        };
                        composer2.mo14902E(objMo14909L6);
                    }
                    BoxKt.m5073a(BackgroundKt.m3851a(GraphicsLayerModifierKt.m17909a(modifierM19667b, (Function1) objMo14909L6), navigationBarItemColorsM12149a.getSelectedIndicatorColor(), ShapesKt.m12687e(NavigationBarTokens.f23577a.m14367d(), composer2, 6)), composer2, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m12170b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54);
            zMo14935p2 = composerMo14944y.mo14935p(stateM3212d);
            objMo14909L4 = composerMo14944y.mo14909L();
            if (zMo14935p2) {
                objMo14909L4 = new Function0<Float>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$2$2$1
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final Float invoke() {
                        return (Float) stateM3212d.getValue();
                    }
                };
                composerMo14944y.mo14902E(objMo14909L4);
            } else {
                objMo14909L4 = new Function0<Float>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$2$2$1
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final Float invoke() {
                        return (Float) stateM3212d.getValue();
                    }
                };
                composerMo14944y.mo14902E(objMo14909L4);
            }
            m12155e(composableLambdaM16516e11115, composableLambdaM16516e11116, composableLambdaM16516e11114, composableLambdaM16516e, z6, (Function0) objMo14909L4, composerMo14944y, ((i17 >> 9) & 57344) | 438);
            composerMo14944y.mo14926g();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            navigationBarItemColors2 = navigationBarItemColorsM12149a;
            z7 = z6;
            modifier4 = modifier19;
            function5 = function1115;
            z8 = z111113;
        } else {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i7 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier;
                }
                if (i9 != 0) {
                    z5 = true;
                }
                if (i11 != 0) {
                    function4 = null;
                }
                if (i13 != 0) {
                    z6 = true;
                }
                if ((128 & i4) != 0) {
                    navigationBarItemColorsM12149a = NavigationBarItemDefaults.f18711a.m12149a(composerMo14944y, 6);
                    i5 &= -234881025;
                } else {
                    navigationBarItemColorsM12149a = navigationBarItemColors;
                }
                if (i15 != 0) {
                    i17 = i5;
                    mutableInteractionSource2 = null;
                } else {
                    mutableInteractionSource2 = mutableInteractionSource;
                    i17 = i5;
                }
            } else {
                if (i7 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier;
                }
                if (i9 != 0) {
                    z5 = true;
                }
                if (i11 != 0) {
                    function4 = null;
                }
                if (i13 != 0) {
                    z6 = true;
                }
                if ((128 & i4) != 0) {
                    navigationBarItemColorsM12149a = NavigationBarItemDefaults.f18711a.m12149a(composerMo14944y, 6);
                    i5 &= -234881025;
                } else {
                    navigationBarItemColorsM12149a = navigationBarItemColors;
                }
                if (i15 != 0) {
                    i17 = i5;
                    mutableInteractionSource2 = null;
                } else {
                    mutableInteractionSource2 = mutableInteractionSource;
                    i17 = i5;
                }
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-663510974, i17, -1, "androidx.compose.material3.NavigationBarItem (NavigationBar.kt:181)");
            }
            composerMo14944y.mo14936q(-103235253);
            if (mutableInteractionSource2 == null) {
                objMo14909L5 = composerMo14944y.mo14909L();
                if (objMo14909L5 == Composer.INSTANCE.m14946a()) {
                    objMo14909L5 = InteractionSourceKt.m4968a();
                    composerMo14944y.mo14902E(objMo14909L5);
                }
                mutableInteractionSource3 = (MutableInteractionSource) objMo14909L5;
            } else {
                mutableInteractionSource3 = mutableInteractionSource2;
            }
            composerMo14944y.mo14933n();
            final NavigationBarItemColors navigationBarItemColors115 = navigationBarItemColorsM12149a;
            final boolean z111114 = z5;
            final Function2 function1116 = function4;
            final boolean z111115 = z6;
            mutableInteractionSource4 = mutableInteractionSource2;
            ComposableLambda composableLambdaM16516e11117 = ComposableLambdaKt.m16516e(-1419576100, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$styledIcon$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: c */
                private static final long m12174c(State state) {
                    return ((Color) state.getValue()).getValue();
                }

                /* JADX INFO: renamed from: b */
                public final void m12175b(Composer composer2, int i18) {
                    if ((i18 & 3) == 2 && composer2.mo14921b()) {
                        composer2.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1419576100, i18, -1, "androidx.compose.material3.NavigationBarItem.<anonymous> (NavigationBar.kt:186)");
                    }
                    State stateM3128a = SingleValueAnimationKt.m3128a(navigationBarItemColors115.m12147b(z2, z111114), AnimationSpecKt.m3258n(100, 0, null, 6, null), null, null, composer2, 48, 12);
                    Modifier modifierM21745a = (function1116 == null || !(z111115 || z2)) ? Modifier.INSTANCE : SemanticsModifierKt.m21745a(Modifier.INSTANCE, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$styledIcon$1.1
                        /* JADX INFO: renamed from: b */
                        public final void m12176b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m12176b((SemanticsPropertyReceiver) obj);
                            return Unit.f175455a;
                        }
                    });
                    Function2 function1117 = function2;
                    MeasurePolicy measurePolicyM5080h16 = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                    int iM14891a2 = ComposablesKt.m14891a(composer2, 0);
                    CompositionLocalMap compositionLocalMapMo14923d16 = composer2.mo14923d();
                    Modifier modifierM16934e16 = ComposedModifierKt.m16934e(composer2, modifierM21745a);
                    ComposeUiNode.Companion companion17 = ComposeUiNode.INSTANCE;
                    Function0 function0M19969a2 = companion17.m19969a();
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
                    Updater.m15877e(composerM15873a2, measurePolicyM5080h16, companion17.m19971c());
                    Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d16, companion17.m19973e());
                    Function2 function2M19970b2 = companion17.m19970b();
                    if (composerM15873a2.getInserting() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                        composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                        composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                    }
                    Updater.m15877e(composerM15873a2, modifierM16934e16, companion17.m19972d());
                    BoxScopeInstance boxScopeInstance16 = BoxScopeInstance.f7298a;
                    CompositionLocalKt.m15169b(ContentColorKt.m11360a().m15383d(Color.m17822h(m12174c(stateM3128a))), function1117, composer2, ProvidedValue.f24868i);
                    composer2.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m12175b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54);
            composerMo14944y.mo14936q(-103209106);
            if (function4 == null) {
                composableLambdaM16516e = null;
            } else {
                composableLambdaM16516e = ComposableLambdaKt.m16516e(1644987592, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$styledLabel$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: c */
                    private static final long m12177c(State state) {
                        return ((Color) state.getValue()).getValue();
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12178b(Composer composer2, int i18) {
                        if ((i18 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1644987592, i18, -1, "androidx.compose.material3.NavigationBarItem.<anonymous>.<anonymous> (NavigationBar.kt:201)");
                        }
                        ProvideContentColorTextStyleKt.m13848a(m12177c(SingleValueAnimationKt.m3128a(navigationBarItemColorsM12149a.m12148c(z2, z5), AnimationSpecKt.m3258n(100, 0, null, 6, null), null, null, composer2, 48, 12)), TypographyKt.m13460c(NavigationBarTokens.f23577a.m14375l(), composer2, 6), function4, composer2, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m12178b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54);
            }
            composerMo14944y.mo14933n();
            objMo14909L = composerMo14944y.mo14909L();
            companion = Composer.INSTANCE;
            if (objMo14909L == companion.m14946a()) {
                objMo14909L = SnapshotIntStateKt.m15798a(0);
                composerMo14944y.mo14902E(objMo14909L);
            }
            mutableIntState = (MutableIntState) objMo14909L;
            Modifier modifier110 = modifier3;
            Function2 function1117 = function4;
            boolean z111116 = z5;
            Modifier modifierM5683a16 = AbstractC0724e.m5683a(rowScope, SizeKt.m5456b(SelectableKt.m6835a(modifier3, z2, mutableInteractionSource3, null, z5, Role.m21687h(Role.INSTANCE.m21700g()), function0), 0.0f, f18712a, 1, null), 1.0f, false, 2, null);
            objMo14909L2 = composerMo14944y.mo14909L();
            if (objMo14909L2 == companion.m14946a()) {
                objMo14909L2 = new Function1<IntSize, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$1$1
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12168b(long j3) {
                        NavigationBarKt.m12154d(mutableIntState, IntSize.m23637g(j3));
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m12168b(((IntSize) obj).getPackedValue());
                        return Unit.f175455a;
                    }
                };
                composerMo14944y.mo14902E(objMo14909L2);
            }
            Modifier modifierM19773a16 = OnRemeasuredModifierKt.m19773a(modifierM5683a16, (Function1) objMo14909L2);
            MeasurePolicy measurePolicyM5080h16 = BoxKt.m5080h(Alignment.INSTANCE.m16913e(), true);
            iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d16 = composerMo14944y.mo14923d();
            Modifier modifierM16934e16 = ComposedModifierKt.m16934e(composerMo14944y, modifierM19773a16);
            ComposeUiNode.Companion companion17 = ComposeUiNode.INSTANCE;
            function0M19969a = companion17.m19969a();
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
            Updater.m15877e(composerM15873a, measurePolicyM5080h16, companion17.m19971c());
            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d16, companion17.m19973e());
            function2M19970b = companion17.m19970b();
            if (composerM15873a.getInserting()) {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            } else {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            }
            Updater.m15877e(composerM15873a, modifierM16934e16, companion17.m19972d());
            BoxScopeInstance boxScopeInstance16 = BoxScopeInstance.f7298a;
            if (z2) {
                f3 = 1.0f;
            } else {
                f3 = 0.0f;
            }
            stateM3212d = AnimateAsStateKt.m3212d(f3, AnimationSpecKt.m3258n(100, 0, null, 6, null), 0.0f, null, null, composerMo14944y, 48, 28);
            Density density16 = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
            jM17475a = OffsetKt.m17475a((m12153c(mutableIntState) - density16.mo4391b1(NavigationBarTokens.f23577a.m14368e())) / 2, density16.mo4383D1(f18717f));
            Unit unit16 = Unit.f175455a;
            zMo14935p = composerMo14944y.mo14935p(mutableInteractionSource3) | composerMo14944y.mo14941v(jM17475a);
            objMo14909L3 = composerMo14944y.mo14909L();
            if (zMo14935p) {
                objMo14909L3 = new MappedInteractionSource(mutableInteractionSource3, jM17475a, null);
                composerMo14944y.mo14902E(objMo14909L3);
            } else {
                objMo14909L3 = new MappedInteractionSource(mutableInteractionSource3, jM17475a, null);
                composerMo14944y.mo14902E(objMo14909L3);
            }
            final MappedInteractionSource mappedInteractionSource16 = (MappedInteractionSource) objMo14909L3;
            ComposableLambda composableLambdaM16516e11118 = ComposableLambdaKt.m16516e(691730997, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$2$indicatorRipple$1
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m12172b(Composer composer2, int i18) {
                    if ((i18 & 3) == 2 && composer2.mo14921b()) {
                        composer2.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(691730997, i18, -1, "androidx.compose.material3.NavigationBarItem.<anonymous>.<anonymous> (NavigationBar.kt:257)");
                    }
                    BoxKt.m5073a(IndicationKt.m4097b(ClipKt.m17131a(LayoutIdKt.m19667b(Modifier.INSTANCE, "indicatorRipple"), ShapesKt.m12687e(NavigationBarTokens.f23577a.m14367d(), composer2, 6)), mappedInteractionSource16, RippleKt.m12530d(false, 0.0f, 0L, composer2, 0, 7)), composer2, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m12172b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54);
            ComposableLambda composableLambdaM16516e11119 = ComposableLambdaKt.m16516e(-474426875, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$2$indicator$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m12170b(Composer composer2, int i18) {
                    if ((i18 & 3) == 2 && composer2.mo14921b()) {
                        composer2.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-474426875, i18, -1, "androidx.compose.material3.NavigationBarItem.<anonymous>.<anonymous> (NavigationBar.kt:265)");
                    }
                    Modifier modifierM19667b = LayoutIdKt.m19667b(Modifier.INSTANCE, "indicator");
                    boolean zMo14935p3 = composer2.mo14935p(stateM3212d);
                    final State state = stateM3212d;
                    Object objMo14909L6 = composer2.mo14909L();
                    if (zMo14935p3 || objMo14909L6 == Composer.INSTANCE.m14946a()) {
                        objMo14909L6 = new Function1<GraphicsLayerScope, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$2$indicator$1$1$1
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12171b(GraphicsLayerScope graphicsLayerScope) {
                                graphicsLayerScope.mo17924c(((Number) state.getValue()).floatValue());
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m12171b((GraphicsLayerScope) obj);
                                return Unit.f175455a;
                            }
                        };
                        composer2.mo14902E(objMo14909L6);
                    }
                    BoxKt.m5073a(BackgroundKt.m3851a(GraphicsLayerModifierKt.m17909a(modifierM19667b, (Function1) objMo14909L6), navigationBarItemColorsM12149a.getSelectedIndicatorColor(), ShapesKt.m12687e(NavigationBarTokens.f23577a.m14367d(), composer2, 6)), composer2, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m12170b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54);
            zMo14935p2 = composerMo14944y.mo14935p(stateM3212d);
            objMo14909L4 = composerMo14944y.mo14909L();
            if (zMo14935p2) {
                objMo14909L4 = new Function0<Float>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$2$2$1
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final Float invoke() {
                        return (Float) stateM3212d.getValue();
                    }
                };
                composerMo14944y.mo14902E(objMo14909L4);
            } else {
                objMo14909L4 = new Function0<Float>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$2$2$1
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final Float invoke() {
                        return (Float) stateM3212d.getValue();
                    }
                };
                composerMo14944y.mo14902E(objMo14909L4);
            }
            m12155e(composableLambdaM16516e11118, composableLambdaM16516e11119, composableLambdaM16516e11117, composableLambdaM16516e, z6, (Function0) objMo14909L4, composerMo14944y, ((i17 >> 9) & 57344) | 438);
            composerMo14944y.mo14926g();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            navigationBarItemColors2 = navigationBarItemColorsM12149a;
            z7 = z6;
            modifier4 = modifier110;
            function5 = function1117;
            z8 = z111116;
        }
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            final NavigationBarItemColors navigationBarItemColors116 = navigationBarItemColors2;
            final MutableInteractionSource mutableInteractionSource12 = mutableInteractionSource4;
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItem$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m12173b(Composer composer2, int i18) {
                    NavigationBarKt.m12152b(rowScope, z2, function0, function2, modifier4, z8, function5, z7, navigationBarItemColors116, mutableInteractionSource12, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m12173b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: renamed from: c */
    private static final int m12153c(MutableIntState mutableIntState) {
        return mutableIntState.getIntValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final void m12154d(MutableIntState mutableIntState, int i3) {
        mutableIntState.mo15326a(i3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static final void m12155e(final Function2 function2, final Function2 function3, final Function2 function4, final Function2 function5, final boolean z2, final Function0 function0, Composer composer, final int i3) {
        int i4;
        int i5;
        boolean z3;
        Composer composerMo14944y = composer.mo14944y(-1427075886);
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
                ComposerKt.m15078S(-1427075886, i4, -1, "androidx.compose.material3.NavigationBarItemLayout (NavigationBar.kt:516)");
            }
            int i6 = 458752 & i4;
            int i7 = 57344 & i4;
            boolean z4 = (i6 == 131072) | ((i4 & 7168) == 2048) | (i7 == 16384);
            Object objMo14909L = composerMo14944y.mo14909L();
            if (z4 || objMo14909L == Composer.INSTANCE.m14946a()) {
                objMo14909L = new MeasurePolicy() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItemLayout$2$1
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
                                int width = placeableMo19637f1.getWidth() + measureScope.mo4391b1(C1840Dp.m23553h(NavigationBarKt.f18715d * f3));
                                int iD = MathKt.m151831d(width * fFloatValue);
                                int height = placeableMo19637f1.getHeight() + measureScope.mo4391b1(C1840Dp.m23553h(NavigationBarKt.m12162l() * f3));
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
                                            return NavigationBarKt.m12164n(measureScope, placeableMo19637f1, placeableMo19637f2, placeableMo19637f3, j3);
                                        }
                                        Intrinsics.m151741g(placeableMo19637f0);
                                        return NavigationBarKt.m12165o(measureScope, placeableMo19637f0, placeableMo19637f1, placeableMo19637f2, placeableMo19637f3, j3, z2, fFloatValue);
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
            composerMo14944y.mo14936q(1087198243);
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
                    objMo14909L2 = new Function1<GraphicsLayerScope, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItemLayout$1$2$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12179b(GraphicsLayerScope graphicsLayerScope) {
                            graphicsLayerScope.mo17924c(z2 ? 1.0f : ((Number) function0.invoke()).floatValue());
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m12179b((GraphicsLayerScope) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                Modifier modifierM5393k = PaddingKt.m5393k(GraphicsLayerModifierKt.m17909a(modifierM19667b2, (Function1) objMo14909L2), C1840Dp.m23553h(f18713b / 2), 0.0f, 2, null);
                MeasurePolicy measurePolicyM5080h2 = BoxKt.m5080h(companion3.m16923o(), false);
                int iM14891a3 = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d3 = composerMo14944y.mo14923d();
                Modifier modifierM16934e3 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5393k);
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
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$NavigationBarItemLayout$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m12180b(Composer composer2, int i8) {
                    NavigationBarKt.m12155e(function2, function3, function4, function5, z2, function0, composer2, RecomposeScopeImplKt.m15433a(i3 | 1));
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m12180b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: renamed from: l */
    public static final float m12162l() {
        return f18716e;
    }

    /* JADX INFO: renamed from: m */
    public static final float m12163m() {
        return f18713b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public static final MeasureResult m12164n(MeasureScope measureScope, final Placeable placeable, final Placeable placeable2, final Placeable placeable3, long j3) {
        final int iM23518l = Constraints.m23518l(j3);
        final int iM23537h = ConstraintsKt.m23537h(j3, measureScope.mo4391b1(f18712a));
        final int width = (iM23518l - placeable.getWidth()) / 2;
        final int height = (iM23537h - placeable.getHeight()) / 2;
        final int width2 = (iM23518l - placeable2.getWidth()) / 2;
        final int height2 = (iM23537h - placeable2.getHeight()) / 2;
        return AbstractC1627e.m19872b(measureScope, iM23518l, iM23537h, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$placeIcon$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m12181b(Placeable.PlacementScope placementScope) {
                Placeable placeable4 = placeable3;
                if (placeable4 != null) {
                    Placeable.PlacementScope.m19800m(placementScope, placeable4, (iM23518l - placeable4.getWidth()) / 2, (iM23537h - placeable4.getHeight()) / 2, 0.0f, 4, null);
                }
                Placeable.PlacementScope.m19800m(placementScope, placeable, width, height, 0.0f, 4, null);
                Placeable.PlacementScope.m19800m(placementScope, placeable2, width2, height2, 0.0f, 4, null);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m12181b((Placeable.PlacementScope) obj);
                return Unit.f175455a;
            }
        }, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public static final MeasureResult m12165o(final MeasureScope measureScope, final Placeable placeable, final Placeable placeable2, final Placeable placeable3, final Placeable placeable4, long j3, final boolean z2, final float f3) {
        float height = placeable2.getHeight();
        float f4 = f18716e;
        float fMo4383D1 = height + measureScope.mo4383D1(f4);
        float f5 = f18714c;
        float fMo4383D2 = fMo4383D1 + measureScope.mo4383D1(f5) + placeable.getHeight();
        float f6 = 2;
        final float fC = RangesKt.m151902c((Constraints.m23519m(j3) - fMo4383D2) / f6, measureScope.mo4383D1(f4));
        float f7 = fMo4383D2 + (fC * f6);
        final float height2 = ((z2 ? fC : (f7 - placeable2.getHeight()) / f6) - fC) * (1 - f3);
        final float height3 = placeable2.getHeight() + fC + measureScope.mo4383D1(f4) + measureScope.mo4383D1(f5);
        final int iM23518l = Constraints.m23518l(j3);
        final int width = (iM23518l - placeable.getWidth()) / 2;
        final int width2 = (iM23518l - placeable2.getWidth()) / 2;
        final int width3 = (iM23518l - placeable3.getWidth()) / 2;
        final float fMo4383D3 = fC - measureScope.mo4383D1(f4);
        return AbstractC1627e.m19872b(measureScope, iM23518l, MathKt.m151831d(f7), null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.material3.NavigationBarKt$placeLabelAndIcon$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m12182b(Placeable.PlacementScope placementScope) {
                Placeable placeable5 = placeable4;
                if (placeable5 != null) {
                    Placeable.PlacementScope.m19800m(placementScope, placeable5, (iM23518l - placeable5.getWidth()) / 2, MathKt.m151831d((fC - measureScope.mo4391b1(NavigationBarKt.m12162l())) + height2), 0.0f, 4, null);
                }
                if (z2 || f3 != 0.0f) {
                    Placeable.PlacementScope.m19800m(placementScope, placeable, width, MathKt.m151831d(height3 + height2), 0.0f, 4, null);
                }
                Placeable.PlacementScope.m19800m(placementScope, placeable2, width2, MathKt.m151831d(fC + height2), 0.0f, 4, null);
                Placeable.PlacementScope.m19800m(placementScope, placeable3, width3, MathKt.m151831d(fMo4383D3 + height2), 0.0f, 4, null);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m12182b((Placeable.PlacementScope) obj);
                return Unit.f175455a;
            }
        }, 4, null);
    }
}
