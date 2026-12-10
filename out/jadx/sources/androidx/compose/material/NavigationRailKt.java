package androidx.compose.material;

import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.animation.core.TweenSpec;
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
import androidx.compose.foundation.layout.WindowInsetsKt;
import androidx.compose.foundation.layout.WindowInsetsPaddingKt;
import androidx.compose.foundation.selection.SelectableGroupKt;
import androidx.compose.foundation.selection.SelectableKt;
import androidx.compose.p005ui.Alignment;
import androidx.compose.p005ui.ComposedModifierKt;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.draw.AlphaKt;
import androidx.compose.p005ui.graphics.Color;
import androidx.compose.p005ui.graphics.ColorKt;
import androidx.compose.p005ui.layout.AbstractC1625c;
import androidx.compose.p005ui.layout.AbstractC1627e;
import androidx.compose.p005ui.layout.AlignmentLineKt;
import androidx.compose.p005ui.layout.IntrinsicMeasureScope;
import androidx.compose.p005ui.layout.LayoutIdKt;
import androidx.compose.p005ui.layout.Measurable;
import androidx.compose.p005ui.layout.MeasurePolicy;
import androidx.compose.p005ui.layout.MeasureResult;
import androidx.compose.p005ui.layout.MeasureScope;
import androidx.compose.p005ui.layout.Placeable;
import androidx.compose.p005ui.node.ComposeUiNode;
import androidx.compose.p005ui.semantics.Role;
import androidx.compose.p005ui.text.TextStyle;
import androidx.compose.p005ui.text.style.TextAlign;
import androidx.compose.p005ui.unit.C1840Dp;
import androidx.compose.p005ui.unit.Constraints;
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
import com.google.android.gms.drive.DriveFile;
import com.json.C13832nb;
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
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
import okhttp3.internal.http2.Http2;
import okio.Segment;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000f\u001a\u0082\u0001\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072 \b\u0002\u0010\u000e\u001a\u001a\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\t¢\u0006\u0002\b\f¢\u0006\u0002\b\r2\u001c\u0010\u000f\u001a\u0018\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t¢\u0006\u0002\b\f¢\u0006\u0002\b\rH\u0007ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001az\u0010\u0012\u001a\u00020\u000b2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072 \b\u0002\u0010\u000e\u001a\u001a\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\t¢\u0006\u0002\b\f¢\u0006\u0002\b\r2\u001c\u0010\u000f\u001a\u0018\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t¢\u0006\u0002\b\f¢\u0006\u0002\b\rH\u0007ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0090\u0001\u0010 \u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u00142\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00162\u0011\u0010\u0018\u001a\r\u0012\u0004\u0012\u00020\u000b0\u0016¢\u0006\u0002\b\f2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0019\u001a\u00020\u00142\u0015\b\u0002\u0010\u001a\u001a\u000f\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0016¢\u0006\u0002\b\f2\b\b\u0002\u0010\u001b\u001a\u00020\u00142\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\b\b\u0002\u0010\u001e\u001a\u00020\u00042\b\b\u0002\u0010\u001f\u001a\u00020\u0004H\u0007ø\u0001\u0000¢\u0006\u0004\b \u0010!\u001aR\u0010(\u001a\u00020\u000b2\u0006\u0010\"\u001a\u00020\u00042\u0006\u0010#\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00142&\u0010\u000f\u001a\"\u0012\u0013\u0012\u00110$¢\u0006\f\b%\u0012\b\b&\u0012\u0004\b\b('\u0012\u0004\u0012\u00020\u000b0\t¢\u0006\u0002\b\fH\u0003ø\u0001\u0000¢\u0006\u0004\b(\u0010)\u001aA\u0010+\u001a\u00020\u000b2\u0011\u0010\u0018\u001a\r\u0012\u0004\u0012\u00020\u000b0\u0016¢\u0006\u0002\b\f2\u0013\u0010\u001a\u001a\u000f\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0016¢\u0006\u0002\b\f2\b\b\u0001\u0010*\u001a\u00020$H\u0003¢\u0006\u0004\b+\u0010,\u001a&\u00103\u001a\u000202*\u00020-2\u0006\u0010/\u001a\u00020.2\u0006\u00101\u001a\u000200H\u0002ø\u0001\u0000¢\u0006\u0004\b3\u00104\u001a8\u00106\u001a\u000202*\u00020-2\u0006\u00105\u001a\u00020.2\u0006\u0010/\u001a\u00020.2\u0006\u00101\u001a\u0002002\b\b\u0001\u0010*\u001a\u00020$H\u0002ø\u0001\u0000¢\u0006\u0004\b6\u00107\"\u001a\u0010:\u001a\b\u0012\u0004\u0012\u00020$088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u00109\"\u0014\u0010<\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010;\"\u0014\u0010=\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010;\"\u0014\u0010>\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010;\"\u0014\u0010?\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010;\"\u0014\u0010A\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010;\"\u0014\u0010C\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010;\"\u0014\u0010F\u001a\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010E\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006G²\u0006\f\u0010'\u001a\u00020$8\nX\u008a\u0084\u0002"}, m150671d2 = {"Landroidx/compose/foundation/layout/WindowInsets;", "windowInsets", "Landroidx/compose/ui/Modifier;", "modifier", "Landroidx/compose/ui/graphics/Color;", TtmlNode.ATTR_TTS_BACKGROUND_COLOR, "contentColor", "Landroidx/compose/ui/unit/Dp;", "elevation", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/ColumnScope;", "", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "header", "content", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/foundation/layout/WindowInsets;Landroidx/compose/ui/Modifier;JJFLkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "a", "(Landroidx/compose/ui/Modifier;JJFLkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "", "selected", "Lkotlin/Function0;", "onClick", "icon", "enabled", "label", "alwaysShowLabel", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "interactionSource", "selectedContentColor", "unselectedContentColor", "c", "(ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/Modifier;ZLkotlin/jvm/functions/Function2;ZLandroidx/compose/foundation/interaction/MutableInteractionSource;JJLandroidx/compose/runtime/Composer;II)V", "activeColor", "inactiveColor", "", "Lkotlin/ParameterName;", "name", "animationProgress", "e", "(JJZLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;I)V", "iconPositionAnimationProgress", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;FLandroidx/compose/runtime/Composer;I)V", "Landroidx/compose/ui/layout/MeasureScope;", "Landroidx/compose/ui/layout/Placeable;", "iconPlaceable", "Landroidx/compose/ui/unit/Constraints;", "constraints", "Landroidx/compose/ui/layout/MeasureResult;", C13832nb.f102296q, "(Landroidx/compose/ui/layout/MeasureScope;Landroidx/compose/ui/layout/Placeable;J)Landroidx/compose/ui/layout/MeasureResult;", "labelPlaceable", "o", "(Landroidx/compose/ui/layout/MeasureScope;Landroidx/compose/ui/layout/Placeable;Landroidx/compose/ui/layout/Placeable;JF)Landroidx/compose/ui/layout/MeasureResult;", "Landroidx/compose/animation/core/TweenSpec;", "Landroidx/compose/animation/core/TweenSpec;", "NavigationRailAnimationSpec", "F", "NavigationRailItemSize", "NavigationRailItemCompactSize", "NavigationRailPadding", "HeaderPadding", "f", "ItemLabelBaselineBottomOffset", "g", "ItemIconTopOffset", "h", "Landroidx/compose/foundation/layout/WindowInsets;", "ZeroInsets", "material_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class NavigationRailKt {

    /* JADX INFO: renamed from: d */
    private static final float f13544d;

    /* JADX INFO: renamed from: e */
    private static final float f13545e;

    /* JADX INFO: renamed from: a */
    private static final TweenSpec f13541a = new TweenSpec(300, 0, EasingKt.m3362d(), 2, null);

    /* JADX INFO: renamed from: b */
    private static final float f13542b = C1840Dp.m23553h(72);

    /* JADX INFO: renamed from: c */
    private static final float f13543c = C1840Dp.m23553h(56);

    /* JADX INFO: renamed from: f */
    private static final float f13546f = C1840Dp.m23553h(16);

    /* JADX INFO: renamed from: g */
    private static final float f13547g = C1840Dp.m23553h(14);

    /* JADX INFO: renamed from: h */
    private static final WindowInsets f13548h = WindowInsetsKt.m5553c(C1840Dp.m23553h(0), 0.0f, 0.0f, 0.0f, 14, null);

    static {
        float f3 = 8;
        f13544d = C1840Dp.m23553h(f3);
        f13545e = C1840Dp.m23553h(f3);
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0125  */
    /* JADX WARN: Code duplicated, block: B:105:0x015f  */
    /* JADX WARN: Code duplicated, block: B:109:0x016b  */
    /* JADX WARN: Code duplicated, block: B:111:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:48:0x007e  */
    /* JADX WARN: Code duplicated, block: B:50:0x0083  */
    /* JADX WARN: Code duplicated, block: B:52:0x0087  */
    /* JADX WARN: Code duplicated, block: B:54:0x008f  */
    /* JADX WARN: Code duplicated, block: B:55:0x0092  */
    /* JADX WARN: Code duplicated, block: B:59:0x009b  */
    /* JADX WARN: Code duplicated, block: B:61:0x009f  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:65:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:66:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:70:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:74:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:76:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:86:0x00e5 A[PHI: r0 r4 r5 r7 r11
      0x00e5: PHI (r0v7 androidx.compose.ui.Modifier) = (r0v4 androidx.compose.ui.Modifier), (r0v11 androidx.compose.ui.Modifier) binds: [B:98:0x0117, B:85:0x00e4] A[DONT_GENERATE, DONT_INLINE]
      0x00e5: PHI (r4v23 int) = (r4v16 int), (r4v25 int) binds: [B:98:0x0117, B:85:0x00e4] A[DONT_GENERATE, DONT_INLINE]
      0x00e5: PHI (r5v6 long) = (r5v3 long), (r5v2 long) binds: [B:98:0x0117, B:85:0x00e4] A[DONT_GENERATE, DONT_INLINE]
      0x00e5: PHI (r7v6 long) = (r7v3 long), (r7v2 long) binds: [B:98:0x0117, B:85:0x00e4] A[DONT_GENERATE, DONT_INLINE]
      0x00e5: PHI (r11v14 float) = (r11v3 float), (r11v2 float) binds: [B:98:0x0117, B:85:0x00e4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:87:0x00e8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:88:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:89:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:92:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:95:0x0103  */
    /* JADX WARN: Code duplicated, block: B:97:0x0110  */
    /* JADX WARN: Code duplicated, block: B:99:0x0119  */
    /* JADX INFO: renamed from: a */
    public static final void m9837a(Modifier modifier, long j3, long j4, float f3, Function3 function3, final Function3 function4, Composer composer, final int i3, final int i4) {
        Modifier modifier2;
        int i5;
        long jM9420n;
        long j5;
        float fM9836a;
        int i6;
        Function3 function5;
        int i7;
        int i8;
        Modifier modifier3;
        Function3 function6;
        float f4;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        Composer composerMo14944y = composer.mo14944y(1790971523);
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
                jM9420n = j3;
                int i10 = composerMo14944y.mo14941v(jM9420n) ? 32 : 16;
                i5 |= i10;
            } else {
                jM9420n = j3;
            }
            i5 |= i10;
        } else {
            jM9420n = j3;
        }
        if ((i3 & 384) == 0) {
            if ((i4 & 4) == 0) {
                j5 = j4;
                int i11 = composerMo14944y.mo14941v(j5) ? 256 : 128;
                i5 |= i11;
            } else {
                j5 = j4;
            }
            i5 |= i11;
        } else {
            j5 = j4;
        }
        int i12 = i4 & 8;
        if (i12 == 0) {
            if ((i3 & 3072) == 0) {
                fM9836a = f3;
                i5 |= composerMo14944y.mo14939t(fM9836a) ? C13781a.f101803n : 1024;
            }
            i6 = i4 & 16;
            if (i6 != 0) {
                if ((i3 & 24576) == 0) {
                    function5 = function3;
                    if (composerMo14944y.mo14911N(function5)) {
                        i7 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i7 = Segment.SIZE;
                    }
                    i5 |= i7;
                }
                if ((i4 & 32) != 0) {
                    if ((i3 & 196608) == 0) {
                        if (composerMo14944y.mo14911N(function4)) {
                            i8 = 131072;
                        } else {
                            i8 = 65536;
                        }
                        i5 |= i8;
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
                                i5 &= -113;
                                jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                            }
                            if ((i4 & 4) != 0) {
                                long jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 3) & 14);
                                i5 &= -897;
                                j5 = jM9434b;
                            }
                            if (i12 != 0) {
                                fM9836a = NavigationRailDefaults.f13539a.m9836a();
                            }
                            if (i6 != 0) {
                                function6 = null;
                                f4 = fM9836a;
                            }
                            composerMo14944y.mo14903F();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(1790971523, i5, -1, "androidx.compose.material.NavigationRail (NavigationRail.kt:173)");
                            }
                            int i13 = i5 << 3;
                            m9838b(f13548h, modifier3, jM9420n, j5, f4, function6, function4, composerMo14944y, (i13 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6 | (i13 & 896) | (i13 & 7168) | (57344 & i13) | (458752 & i13) | (i13 & 3670016), 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                            fM9836a = f4;
                            function5 = function6;
                            modifier2 = modifier3;
                        } else {
                            composerMo14944y.mo14930k();
                            if ((i4 & 2) != 0) {
                                i5 &= -113;
                            }
                            if ((i4 & 4) != 0) {
                                i5 &= -897;
                            }
                            modifier3 = modifier2;
                        }
                        f4 = fM9836a;
                        function6 = function5;
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1790971523, i5, -1, "androidx.compose.material.NavigationRail (NavigationRail.kt:173)");
                        }
                        int i14 = i5 << 3;
                        m9838b(f13548h, modifier3, jM9420n, j5, f4, function6, function4, composerMo14944y, (i14 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6 | (i14 & 896) | (i14 & 7168) | (57344 & i14) | (458752 & i14) | (i14 & 3670016), 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        fM9836a = f4;
                        function5 = function6;
                        modifier2 = modifier3;
                    } else {
                        composerMo14944y.mo14930k();
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        final Modifier modifier4 = modifier2;
                        final long j6 = jM9420n;
                        final long j7 = j5;
                        final float f5 = fM9836a;
                        final Function3 function7 = function5;
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.NavigationRailKt$NavigationRail$3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9854b(Composer composer2, int i15) {
                                NavigationRailKt.m9837a(modifier4, j6, j7, f5, function7, function4, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9854b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= 196608;
                if ((74899 & i5) == 74898) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i9 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if ((i4 & 2) != 0) {
                            i5 &= -113;
                            jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                        }
                        if ((i4 & 4) != 0) {
                            long jM9434b2 = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 3) & 14);
                            i5 &= -897;
                            j5 = jM9434b2;
                        }
                        if (i12 != 0) {
                            fM9836a = NavigationRailDefaults.f13539a.m9836a();
                        }
                        if (i6 != 0) {
                            function6 = null;
                            f4 = fM9836a;
                        } else {
                            f4 = fM9836a;
                            function6 = function5;
                        }
                    } else {
                        if (i9 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if ((i4 & 2) != 0) {
                            i5 &= -113;
                            jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                        }
                        if ((i4 & 4) != 0) {
                            long jM9434b3 = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 3) & 14);
                            i5 &= -897;
                            j5 = jM9434b3;
                        }
                        if (i12 != 0) {
                            fM9836a = NavigationRailDefaults.f13539a.m9836a();
                        }
                        if (i6 != 0) {
                            function6 = null;
                            f4 = fM9836a;
                        } else {
                            f4 = fM9836a;
                            function6 = function5;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1790971523, i5, -1, "androidx.compose.material.NavigationRail (NavigationRail.kt:173)");
                    }
                    int i15 = i5 << 3;
                    m9838b(f13548h, modifier3, jM9420n, j5, f4, function6, function4, composerMo14944y, (i15 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6 | (i15 & 896) | (i15 & 7168) | (57344 & i15) | (458752 & i15) | (i15 & 3670016), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    fM9836a = f4;
                    function5 = function6;
                    modifier2 = modifier3;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i9 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if ((i4 & 2) != 0) {
                            i5 &= -113;
                            jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                        }
                        if ((i4 & 4) != 0) {
                            long jM9434b4 = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 3) & 14);
                            i5 &= -897;
                            j5 = jM9434b4;
                        }
                        if (i12 != 0) {
                            fM9836a = NavigationRailDefaults.f13539a.m9836a();
                        }
                        if (i6 != 0) {
                            function6 = null;
                            f4 = fM9836a;
                        } else {
                            f4 = fM9836a;
                            function6 = function5;
                        }
                    } else {
                        if (i9 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if ((i4 & 2) != 0) {
                            i5 &= -113;
                            jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                        }
                        if ((i4 & 4) != 0) {
                            long jM9434b5 = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 3) & 14);
                            i5 &= -897;
                            j5 = jM9434b5;
                        }
                        if (i12 != 0) {
                            fM9836a = NavigationRailDefaults.f13539a.m9836a();
                        }
                        if (i6 != 0) {
                            function6 = null;
                            f4 = fM9836a;
                        } else {
                            f4 = fM9836a;
                            function6 = function5;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1790971523, i5, -1, "androidx.compose.material.NavigationRail (NavigationRail.kt:173)");
                    }
                    int i16 = i5 << 3;
                    m9838b(f13548h, modifier3, jM9420n, j5, f4, function6, function4, composerMo14944y, (i16 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6 | (i16 & 896) | (i16 & 7168) | (57344 & i16) | (458752 & i16) | (i16 & 3670016), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    fM9836a = f4;
                    function5 = function6;
                    modifier2 = modifier3;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier5 = modifier2;
                    final long j8 = jM9420n;
                    final long j9 = j5;
                    final float f6 = fM9836a;
                    final Function3 function8 = function5;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.NavigationRailKt$NavigationRail$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9854b(Composer composer2, int i17) {
                            NavigationRailKt.m9837a(modifier5, j8, j9, f6, function8, function4, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9854b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 24576;
            function5 = function3;
            if ((i4 & 32) != 0) {
                if ((i3 & 196608) == 0) {
                    if (composerMo14944y.mo14911N(function4)) {
                        i8 = 131072;
                    } else {
                        i8 = 65536;
                    }
                    i5 |= i8;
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
                            i5 &= -113;
                            jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                        }
                        if ((i4 & 4) != 0) {
                            long jM9434b6 = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 3) & 14);
                            i5 &= -897;
                            j5 = jM9434b6;
                        }
                        if (i12 != 0) {
                            fM9836a = NavigationRailDefaults.f13539a.m9836a();
                        }
                        if (i6 != 0) {
                            function6 = null;
                            f4 = fM9836a;
                        } else {
                            f4 = fM9836a;
                            function6 = function5;
                        }
                    } else {
                        if (i9 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if ((i4 & 2) != 0) {
                            i5 &= -113;
                            jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                        }
                        if ((i4 & 4) != 0) {
                            long jM9434b7 = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 3) & 14);
                            i5 &= -897;
                            j5 = jM9434b7;
                        }
                        if (i12 != 0) {
                            fM9836a = NavigationRailDefaults.f13539a.m9836a();
                        }
                        if (i6 != 0) {
                            function6 = null;
                            f4 = fM9836a;
                        } else {
                            f4 = fM9836a;
                            function6 = function5;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1790971523, i5, -1, "androidx.compose.material.NavigationRail (NavigationRail.kt:173)");
                    }
                    int i17 = i5 << 3;
                    m9838b(f13548h, modifier3, jM9420n, j5, f4, function6, function4, composerMo14944y, (i17 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6 | (i17 & 896) | (i17 & 7168) | (57344 & i17) | (458752 & i17) | (i17 & 3670016), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    fM9836a = f4;
                    function5 = function6;
                    modifier2 = modifier3;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i9 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if ((i4 & 2) != 0) {
                            i5 &= -113;
                            jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                        }
                        if ((i4 & 4) != 0) {
                            long jM9434b8 = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 3) & 14);
                            i5 &= -897;
                            j5 = jM9434b8;
                        }
                        if (i12 != 0) {
                            fM9836a = NavigationRailDefaults.f13539a.m9836a();
                        }
                        if (i6 != 0) {
                            function6 = null;
                            f4 = fM9836a;
                        } else {
                            f4 = fM9836a;
                            function6 = function5;
                        }
                    } else {
                        if (i9 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if ((i4 & 2) != 0) {
                            i5 &= -113;
                            jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                        }
                        if ((i4 & 4) != 0) {
                            long jM9434b9 = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 3) & 14);
                            i5 &= -897;
                            j5 = jM9434b9;
                        }
                        if (i12 != 0) {
                            fM9836a = NavigationRailDefaults.f13539a.m9836a();
                        }
                        if (i6 != 0) {
                            function6 = null;
                            f4 = fM9836a;
                        } else {
                            f4 = fM9836a;
                            function6 = function5;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1790971523, i5, -1, "androidx.compose.material.NavigationRail (NavigationRail.kt:173)");
                    }
                    int i18 = i5 << 3;
                    m9838b(f13548h, modifier3, jM9420n, j5, f4, function6, function4, composerMo14944y, (i18 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6 | (i18 & 896) | (i18 & 7168) | (57344 & i18) | (458752 & i18) | (i18 & 3670016), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    fM9836a = f4;
                    function5 = function6;
                    modifier2 = modifier3;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier6 = modifier2;
                    final long j10 = jM9420n;
                    final long j11 = j5;
                    final float f7 = fM9836a;
                    final Function3 function9 = function5;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.NavigationRailKt$NavigationRail$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9854b(Composer composer2, int i19) {
                            NavigationRailKt.m9837a(modifier6, j10, j11, f7, function9, function4, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9854b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 196608;
            if ((74899 & i5) == 74898) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i9 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i4 & 2) != 0) {
                        i5 &= -113;
                        jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                    }
                    if ((i4 & 4) != 0) {
                        long jM9434b10 = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 3) & 14);
                        i5 &= -897;
                        j5 = jM9434b10;
                    }
                    if (i12 != 0) {
                        fM9836a = NavigationRailDefaults.f13539a.m9836a();
                    }
                    if (i6 != 0) {
                        function6 = null;
                        f4 = fM9836a;
                    } else {
                        f4 = fM9836a;
                        function6 = function5;
                    }
                } else {
                    if (i9 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i4 & 2) != 0) {
                        i5 &= -113;
                        jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                    }
                    if ((i4 & 4) != 0) {
                        long jM9434b11 = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 3) & 14);
                        i5 &= -897;
                        j5 = jM9434b11;
                    }
                    if (i12 != 0) {
                        fM9836a = NavigationRailDefaults.f13539a.m9836a();
                    }
                    if (i6 != 0) {
                        function6 = null;
                        f4 = fM9836a;
                    } else {
                        f4 = fM9836a;
                        function6 = function5;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1790971523, i5, -1, "androidx.compose.material.NavigationRail (NavigationRail.kt:173)");
                }
                int i19 = i5 << 3;
                m9838b(f13548h, modifier3, jM9420n, j5, f4, function6, function4, composerMo14944y, (i19 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6 | (i19 & 896) | (i19 & 7168) | (57344 & i19) | (458752 & i19) | (i19 & 3670016), 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                fM9836a = f4;
                function5 = function6;
                modifier2 = modifier3;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i9 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i4 & 2) != 0) {
                        i5 &= -113;
                        jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                    }
                    if ((i4 & 4) != 0) {
                        long jM9434b12 = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 3) & 14);
                        i5 &= -897;
                        j5 = jM9434b12;
                    }
                    if (i12 != 0) {
                        fM9836a = NavigationRailDefaults.f13539a.m9836a();
                    }
                    if (i6 != 0) {
                        function6 = null;
                        f4 = fM9836a;
                    } else {
                        f4 = fM9836a;
                        function6 = function5;
                    }
                } else {
                    if (i9 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i4 & 2) != 0) {
                        i5 &= -113;
                        jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                    }
                    if ((i4 & 4) != 0) {
                        long jM9434b13 = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 3) & 14);
                        i5 &= -897;
                        j5 = jM9434b13;
                    }
                    if (i12 != 0) {
                        fM9836a = NavigationRailDefaults.f13539a.m9836a();
                    }
                    if (i6 != 0) {
                        function6 = null;
                        f4 = fM9836a;
                    } else {
                        f4 = fM9836a;
                        function6 = function5;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1790971523, i5, -1, "androidx.compose.material.NavigationRail (NavigationRail.kt:173)");
                }
                int i110 = i5 << 3;
                m9838b(f13548h, modifier3, jM9420n, j5, f4, function6, function4, composerMo14944y, (i110 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6 | (i110 & 896) | (i110 & 7168) | (57344 & i110) | (458752 & i110) | (i110 & 3670016), 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                fM9836a = f4;
                function5 = function6;
                modifier2 = modifier3;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier7 = modifier2;
                final long j12 = jM9420n;
                final long j13 = j5;
                final float f8 = fM9836a;
                final Function3 function10 = function5;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.NavigationRailKt$NavigationRail$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9854b(Composer composer2, int i111) {
                        NavigationRailKt.m9837a(modifier7, j12, j13, f8, function10, function4, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9854b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 3072;
        fM9836a = f3;
        i6 = i4 & 16;
        if (i6 != 0) {
            if ((i3 & 24576) == 0) {
                function5 = function3;
                if (composerMo14944y.mo14911N(function5)) {
                    i7 = Http2.INITIAL_MAX_FRAME_SIZE;
                } else {
                    i7 = Segment.SIZE;
                }
                i5 |= i7;
            }
            if ((i4 & 32) != 0) {
                if ((i3 & 196608) == 0) {
                    if (composerMo14944y.mo14911N(function4)) {
                        i8 = 131072;
                    } else {
                        i8 = 65536;
                    }
                    i5 |= i8;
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
                            i5 &= -113;
                            jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                        }
                        if ((i4 & 4) != 0) {
                            long jM9434b14 = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 3) & 14);
                            i5 &= -897;
                            j5 = jM9434b14;
                        }
                        if (i12 != 0) {
                            fM9836a = NavigationRailDefaults.f13539a.m9836a();
                        }
                        if (i6 != 0) {
                            function6 = null;
                            f4 = fM9836a;
                        } else {
                            f4 = fM9836a;
                            function6 = function5;
                        }
                    } else {
                        if (i9 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if ((i4 & 2) != 0) {
                            i5 &= -113;
                            jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                        }
                        if ((i4 & 4) != 0) {
                            long jM9434b15 = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 3) & 14);
                            i5 &= -897;
                            j5 = jM9434b15;
                        }
                        if (i12 != 0) {
                            fM9836a = NavigationRailDefaults.f13539a.m9836a();
                        }
                        if (i6 != 0) {
                            function6 = null;
                            f4 = fM9836a;
                        } else {
                            f4 = fM9836a;
                            function6 = function5;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1790971523, i5, -1, "androidx.compose.material.NavigationRail (NavigationRail.kt:173)");
                    }
                    int i111 = i5 << 3;
                    m9838b(f13548h, modifier3, jM9420n, j5, f4, function6, function4, composerMo14944y, (i111 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6 | (i111 & 896) | (i111 & 7168) | (57344 & i111) | (458752 & i111) | (i111 & 3670016), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    fM9836a = f4;
                    function5 = function6;
                    modifier2 = modifier3;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i9 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if ((i4 & 2) != 0) {
                            i5 &= -113;
                            jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                        }
                        if ((i4 & 4) != 0) {
                            long jM9434b16 = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 3) & 14);
                            i5 &= -897;
                            j5 = jM9434b16;
                        }
                        if (i12 != 0) {
                            fM9836a = NavigationRailDefaults.f13539a.m9836a();
                        }
                        if (i6 != 0) {
                            function6 = null;
                            f4 = fM9836a;
                        } else {
                            f4 = fM9836a;
                            function6 = function5;
                        }
                    } else {
                        if (i9 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if ((i4 & 2) != 0) {
                            i5 &= -113;
                            jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                        }
                        if ((i4 & 4) != 0) {
                            long jM9434b17 = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 3) & 14);
                            i5 &= -897;
                            j5 = jM9434b17;
                        }
                        if (i12 != 0) {
                            fM9836a = NavigationRailDefaults.f13539a.m9836a();
                        }
                        if (i6 != 0) {
                            function6 = null;
                            f4 = fM9836a;
                        } else {
                            f4 = fM9836a;
                            function6 = function5;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1790971523, i5, -1, "androidx.compose.material.NavigationRail (NavigationRail.kt:173)");
                    }
                    int i112 = i5 << 3;
                    m9838b(f13548h, modifier3, jM9420n, j5, f4, function6, function4, composerMo14944y, (i112 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6 | (i112 & 896) | (i112 & 7168) | (57344 & i112) | (458752 & i112) | (i112 & 3670016), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    fM9836a = f4;
                    function5 = function6;
                    modifier2 = modifier3;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier8 = modifier2;
                    final long j14 = jM9420n;
                    final long j15 = j5;
                    final float f9 = fM9836a;
                    final Function3 function11 = function5;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.NavigationRailKt$NavigationRail$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9854b(Composer composer2, int i113) {
                            NavigationRailKt.m9837a(modifier8, j14, j15, f9, function11, function4, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9854b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 196608;
            if ((74899 & i5) == 74898) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i9 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i4 & 2) != 0) {
                        i5 &= -113;
                        jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                    }
                    if ((i4 & 4) != 0) {
                        long jM9434b18 = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 3) & 14);
                        i5 &= -897;
                        j5 = jM9434b18;
                    }
                    if (i12 != 0) {
                        fM9836a = NavigationRailDefaults.f13539a.m9836a();
                    }
                    if (i6 != 0) {
                        function6 = null;
                        f4 = fM9836a;
                    } else {
                        f4 = fM9836a;
                        function6 = function5;
                    }
                } else {
                    if (i9 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i4 & 2) != 0) {
                        i5 &= -113;
                        jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                    }
                    if ((i4 & 4) != 0) {
                        long jM9434b19 = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 3) & 14);
                        i5 &= -897;
                        j5 = jM9434b19;
                    }
                    if (i12 != 0) {
                        fM9836a = NavigationRailDefaults.f13539a.m9836a();
                    }
                    if (i6 != 0) {
                        function6 = null;
                        f4 = fM9836a;
                    } else {
                        f4 = fM9836a;
                        function6 = function5;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1790971523, i5, -1, "androidx.compose.material.NavigationRail (NavigationRail.kt:173)");
                }
                int i113 = i5 << 3;
                m9838b(f13548h, modifier3, jM9420n, j5, f4, function6, function4, composerMo14944y, (i113 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6 | (i113 & 896) | (i113 & 7168) | (57344 & i113) | (458752 & i113) | (i113 & 3670016), 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                fM9836a = f4;
                function5 = function6;
                modifier2 = modifier3;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i9 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i4 & 2) != 0) {
                        i5 &= -113;
                        jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                    }
                    if ((i4 & 4) != 0) {
                        long jM9434b110 = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 3) & 14);
                        i5 &= -897;
                        j5 = jM9434b110;
                    }
                    if (i12 != 0) {
                        fM9836a = NavigationRailDefaults.f13539a.m9836a();
                    }
                    if (i6 != 0) {
                        function6 = null;
                        f4 = fM9836a;
                    } else {
                        f4 = fM9836a;
                        function6 = function5;
                    }
                } else {
                    if (i9 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i4 & 2) != 0) {
                        i5 &= -113;
                        jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                    }
                    if ((i4 & 4) != 0) {
                        long jM9434b111 = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 3) & 14);
                        i5 &= -897;
                        j5 = jM9434b111;
                    }
                    if (i12 != 0) {
                        fM9836a = NavigationRailDefaults.f13539a.m9836a();
                    }
                    if (i6 != 0) {
                        function6 = null;
                        f4 = fM9836a;
                    } else {
                        f4 = fM9836a;
                        function6 = function5;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1790971523, i5, -1, "androidx.compose.material.NavigationRail (NavigationRail.kt:173)");
                }
                int i114 = i5 << 3;
                m9838b(f13548h, modifier3, jM9420n, j5, f4, function6, function4, composerMo14944y, (i114 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6 | (i114 & 896) | (i114 & 7168) | (57344 & i114) | (458752 & i114) | (i114 & 3670016), 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                fM9836a = f4;
                function5 = function6;
                modifier2 = modifier3;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier9 = modifier2;
                final long j16 = jM9420n;
                final long j17 = j5;
                final float f10 = fM9836a;
                final Function3 function12 = function5;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.NavigationRailKt$NavigationRail$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9854b(Composer composer2, int i115) {
                        NavigationRailKt.m9837a(modifier9, j16, j17, f10, function12, function4, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9854b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 24576;
        function5 = function3;
        if ((i4 & 32) != 0) {
            if ((i3 & 196608) == 0) {
                if (composerMo14944y.mo14911N(function4)) {
                    i8 = 131072;
                } else {
                    i8 = 65536;
                }
                i5 |= i8;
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
                        i5 &= -113;
                        jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                    }
                    if ((i4 & 4) != 0) {
                        long jM9434b112 = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 3) & 14);
                        i5 &= -897;
                        j5 = jM9434b112;
                    }
                    if (i12 != 0) {
                        fM9836a = NavigationRailDefaults.f13539a.m9836a();
                    }
                    if (i6 != 0) {
                        function6 = null;
                        f4 = fM9836a;
                    } else {
                        f4 = fM9836a;
                        function6 = function5;
                    }
                } else {
                    if (i9 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i4 & 2) != 0) {
                        i5 &= -113;
                        jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                    }
                    if ((i4 & 4) != 0) {
                        long jM9434b113 = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 3) & 14);
                        i5 &= -897;
                        j5 = jM9434b113;
                    }
                    if (i12 != 0) {
                        fM9836a = NavigationRailDefaults.f13539a.m9836a();
                    }
                    if (i6 != 0) {
                        function6 = null;
                        f4 = fM9836a;
                    } else {
                        f4 = fM9836a;
                        function6 = function5;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1790971523, i5, -1, "androidx.compose.material.NavigationRail (NavigationRail.kt:173)");
                }
                int i115 = i5 << 3;
                m9838b(f13548h, modifier3, jM9420n, j5, f4, function6, function4, composerMo14944y, (i115 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6 | (i115 & 896) | (i115 & 7168) | (57344 & i115) | (458752 & i115) | (i115 & 3670016), 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                fM9836a = f4;
                function5 = function6;
                modifier2 = modifier3;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i9 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i4 & 2) != 0) {
                        i5 &= -113;
                        jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                    }
                    if ((i4 & 4) != 0) {
                        long jM9434b114 = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 3) & 14);
                        i5 &= -897;
                        j5 = jM9434b114;
                    }
                    if (i12 != 0) {
                        fM9836a = NavigationRailDefaults.f13539a.m9836a();
                    }
                    if (i6 != 0) {
                        function6 = null;
                        f4 = fM9836a;
                    } else {
                        f4 = fM9836a;
                        function6 = function5;
                    }
                } else {
                    if (i9 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i4 & 2) != 0) {
                        i5 &= -113;
                        jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                    }
                    if ((i4 & 4) != 0) {
                        long jM9434b115 = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 3) & 14);
                        i5 &= -897;
                        j5 = jM9434b115;
                    }
                    if (i12 != 0) {
                        fM9836a = NavigationRailDefaults.f13539a.m9836a();
                    }
                    if (i6 != 0) {
                        function6 = null;
                        f4 = fM9836a;
                    } else {
                        f4 = fM9836a;
                        function6 = function5;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1790971523, i5, -1, "androidx.compose.material.NavigationRail (NavigationRail.kt:173)");
                }
                int i116 = i5 << 3;
                m9838b(f13548h, modifier3, jM9420n, j5, f4, function6, function4, composerMo14944y, (i116 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6 | (i116 & 896) | (i116 & 7168) | (57344 & i116) | (458752 & i116) | (i116 & 3670016), 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                fM9836a = f4;
                function5 = function6;
                modifier2 = modifier3;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier10 = modifier2;
                final long j18 = jM9420n;
                final long j19 = j5;
                final float f11 = fM9836a;
                final Function3 function13 = function5;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.NavigationRailKt$NavigationRail$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9854b(Composer composer2, int i117) {
                        NavigationRailKt.m9837a(modifier10, j18, j19, f11, function13, function4, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9854b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 196608;
        if ((74899 & i5) == 74898) {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i9 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if ((i4 & 2) != 0) {
                    i5 &= -113;
                    jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                }
                if ((i4 & 4) != 0) {
                    long jM9434b116 = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 3) & 14);
                    i5 &= -897;
                    j5 = jM9434b116;
                }
                if (i12 != 0) {
                    fM9836a = NavigationRailDefaults.f13539a.m9836a();
                }
                if (i6 != 0) {
                    function6 = null;
                    f4 = fM9836a;
                } else {
                    f4 = fM9836a;
                    function6 = function5;
                }
            } else {
                if (i9 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if ((i4 & 2) != 0) {
                    i5 &= -113;
                    jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                }
                if ((i4 & 4) != 0) {
                    long jM9434b117 = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 3) & 14);
                    i5 &= -897;
                    j5 = jM9434b117;
                }
                if (i12 != 0) {
                    fM9836a = NavigationRailDefaults.f13539a.m9836a();
                }
                if (i6 != 0) {
                    function6 = null;
                    f4 = fM9836a;
                } else {
                    f4 = fM9836a;
                    function6 = function5;
                }
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(1790971523, i5, -1, "androidx.compose.material.NavigationRail (NavigationRail.kt:173)");
            }
            int i117 = i5 << 3;
            m9838b(f13548h, modifier3, jM9420n, j5, f4, function6, function4, composerMo14944y, (i117 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6 | (i117 & 896) | (i117 & 7168) | (57344 & i117) | (458752 & i117) | (i117 & 3670016), 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            fM9836a = f4;
            function5 = function6;
            modifier2 = modifier3;
        } else {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i9 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if ((i4 & 2) != 0) {
                    i5 &= -113;
                    jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                }
                if ((i4 & 4) != 0) {
                    long jM9434b118 = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 3) & 14);
                    i5 &= -897;
                    j5 = jM9434b118;
                }
                if (i12 != 0) {
                    fM9836a = NavigationRailDefaults.f13539a.m9836a();
                }
                if (i6 != 0) {
                    function6 = null;
                    f4 = fM9836a;
                } else {
                    f4 = fM9836a;
                    function6 = function5;
                }
            } else {
                if (i9 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if ((i4 & 2) != 0) {
                    i5 &= -113;
                    jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                }
                if ((i4 & 4) != 0) {
                    long jM9434b119 = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 3) & 14);
                    i5 &= -897;
                    j5 = jM9434b119;
                }
                if (i12 != 0) {
                    fM9836a = NavigationRailDefaults.f13539a.m9836a();
                }
                if (i6 != 0) {
                    function6 = null;
                    f4 = fM9836a;
                } else {
                    f4 = fM9836a;
                    function6 = function5;
                }
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(1790971523, i5, -1, "androidx.compose.material.NavigationRail (NavigationRail.kt:173)");
            }
            int i118 = i5 << 3;
            m9838b(f13548h, modifier3, jM9420n, j5, f4, function6, function4, composerMo14944y, (i118 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6 | (i118 & 896) | (i118 & 7168) | (57344 & i118) | (458752 & i118) | (i118 & 3670016), 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            fM9836a = f4;
            function5 = function6;
            modifier2 = modifier3;
        }
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            final Modifier modifier11 = modifier2;
            final long j110 = jM9420n;
            final long j111 = j5;
            final float f12 = fM9836a;
            final Function3 function14 = function5;
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.NavigationRailKt$NavigationRail$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m9854b(Composer composer2, int i119) {
                    NavigationRailKt.m9837a(modifier11, j110, j111, f12, function14, function4, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m9854b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0111  */
    /* JADX WARN: Code duplicated, block: B:102:0x011f  */
    /* JADX WARN: Code duplicated, block: B:105:0x0124  */
    /* JADX WARN: Code duplicated, block: B:106:0x012f  */
    /* JADX WARN: Code duplicated, block: B:108:0x0132  */
    /* JADX WARN: Code duplicated, block: B:109:0x0139  */
    /* JADX WARN: Code duplicated, block: B:111:0x013c  */
    /* JADX WARN: Code duplicated, block: B:114:0x014b  */
    /* JADX WARN: Code duplicated, block: B:117:0x018b  */
    /* JADX WARN: Code duplicated, block: B:121:0x0196  */
    /* JADX WARN: Code duplicated, block: B:123:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0045  */
    /* JADX WARN: Code duplicated, block: B:28:0x0049  */
    /* JADX WARN: Code duplicated, block: B:30:0x0051  */
    /* JADX WARN: Code duplicated, block: B:31:0x0054  */
    /* JADX WARN: Code duplicated, block: B:34:0x005a  */
    /* JADX WARN: Code duplicated, block: B:37:0x0060  */
    /* JADX WARN: Code duplicated, block: B:42:0x006f  */
    /* JADX WARN: Code duplicated, block: B:44:0x0073  */
    /* JADX WARN: Code duplicated, block: B:47:0x0079  */
    /* JADX WARN: Code duplicated, block: B:49:0x007e  */
    /* JADX WARN: Code duplicated, block: B:51:0x0082  */
    /* JADX WARN: Code duplicated, block: B:53:0x008a  */
    /* JADX WARN: Code duplicated, block: B:54:0x008d  */
    /* JADX WARN: Code duplicated, block: B:58:0x0096  */
    /* JADX WARN: Code duplicated, block: B:60:0x009a  */
    /* JADX WARN: Code duplicated, block: B:62:0x009d  */
    /* JADX WARN: Code duplicated, block: B:64:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:65:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:69:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:70:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:72:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:74:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:75:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:79:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:83:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:85:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:95:0x0103 A[PHI: r0 r3 r4 r6 r8
      0x0103: PHI (r0v7 androidx.compose.ui.Modifier) = (r0v4 androidx.compose.ui.Modifier), (r0v11 androidx.compose.ui.Modifier) binds: [B:110:0x013a, B:94:0x00fe] A[DONT_GENERATE, DONT_INLINE]
      0x0103: PHI (r3v26 int) = (r3v20 int), (r3v29 int) binds: [B:110:0x013a, B:94:0x00fe] A[DONT_GENERATE, DONT_INLINE]
      0x0103: PHI (r4v8 long) = (r4v3 long), (r4v9 long) binds: [B:110:0x013a, B:94:0x00fe] A[DONT_GENERATE, DONT_INLINE]
      0x0103: PHI (r6v14 long) = (r6v9 long), (r6v15 long) binds: [B:110:0x013a, B:94:0x00fe] A[DONT_GENERATE, DONT_INLINE]
      0x0103: PHI (r8v7 float) = (r8v3 float), (r8v8 float) binds: [B:110:0x013a, B:94:0x00fe] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:96:0x0106 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:97:0x0108  */
    /* JADX WARN: Code duplicated, block: B:98:0x010b  */
    /* JADX INFO: renamed from: b */
    public static final void m9838b(final WindowInsets windowInsets, Modifier modifier, long j3, long j4, float f3, Function3 function3, final Function3 function4, Composer composer, final int i3, final int i4) {
        int i5;
        long j5;
        long j6;
        int i6;
        float f4;
        int i7;
        int i8;
        Function3 function5;
        int i9;
        int i10;
        Modifier modifier2;
        long jM9420n;
        long jM9434b;
        float fM9836a;
        int i11;
        final Function3 function6;
        Modifier modifier3;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        int i12;
        Composer composerMo14944y = composer.mo14944y(-1389243291);
        if ((i4 & 1) != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = (composerMo14944y.mo14935p(windowInsets) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        int i13 = i4 & 2;
        if (i13 == 0) {
            if ((i3 & 48) == 0) {
                i5 |= composerMo14944y.mo14935p(modifier) ? 32 : 16;
            }
            if ((i3 & 384) == 0) {
                if ((i4 & 4) == 0) {
                    j5 = j3;
                    int i14 = composerMo14944y.mo14941v(j5) ? 256 : 128;
                    i5 |= i14;
                } else {
                    j5 = j3;
                }
                i5 |= i14;
            } else {
                j5 = j3;
            }
            if ((i3 & 3072) == 0) {
                j6 = j4;
                if ((i4 & 8) == 0 || !composerMo14944y.mo14941v(j6)) {
                    i12 = 1024;
                } else {
                    i12 = C13781a.f101803n;
                }
                i5 |= i12;
            } else {
                j6 = j4;
            }
            i6 = i4 & 16;
            if (i6 != 0) {
                if ((i3 & 24576) == 0) {
                    f4 = f3;
                    if (composerMo14944y.mo14939t(f4)) {
                        i7 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i7 = Segment.SIZE;
                    }
                    i5 |= i7;
                }
                i8 = i4 & 32;
                if (i8 != 0) {
                    if ((196608 & i3) == 0) {
                        function5 = function3;
                        if (composerMo14944y.mo14911N(function5)) {
                            i9 = 131072;
                        } else {
                            i9 = 65536;
                        }
                        i5 |= i9;
                    }
                    if ((i4 & 64) != 0) {
                        i5 |= 1572864;
                    } else if ((i3 & 1572864) == 0) {
                        if (composerMo14944y.mo14911N(function4)) {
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
                            } else {
                                modifier2 = modifier;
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
                                jM9434b = j6;
                            }
                            if (i6 != 0) {
                                fM9836a = NavigationRailDefaults.f13539a.m9836a();
                            } else {
                                fM9836a = f4;
                            }
                            if (i8 != 0) {
                                i11 = i5;
                                function6 = null;
                            }
                            composerMo14944y.mo14903F();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1389243291, i11, -1, "androidx.compose.material.NavigationRail (NavigationRail.kt:108)");
                            }
                            SurfaceKt.m10177a(modifier2, null, jM9420n, jM9434b, null, fM9836a, ComposableLambdaKt.m16516e(-245908831, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.NavigationRailKt$NavigationRail$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m9852b(Composer composer2, int i15) {
                                    if ((i15 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-245908831, i15, -1, "androidx.compose.material.NavigationRail.<anonymous> (NavigationRail.kt:115)");
                                    }
                                    Modifier.Companion companion = Modifier.INSTANCE;
                                    Modifier modifierM6833a = SelectableGroupKt.m6833a(PaddingKt.m5393k(WindowInsetsPaddingKt.m5579d(SizeKt.m5458d(companion, 0.0f, 1, null), windowInsets), 0.0f, NavigationRailKt.f13544d, 1, null));
                                    Alignment.Horizontal horizontalM16915g = Alignment.INSTANCE.m16915g();
                                    Function3 function7 = function6;
                                    Function3 function8 = function4;
                                    MeasurePolicy measurePolicyM5098a = ColumnKt.m5098a(Arrangement.f7231a.m5027h(), horizontalM16915g, composer2, 48);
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
                                    if (function7 != null) {
                                        composer2.mo14936q(-1453929415);
                                        function7.invoke(columnScopeInstance, composer2, 6);
                                        SpacerKt.m5502a(SizeKt.m5463i(companion, NavigationRailKt.f13545e), composer2, 6);
                                        composer2.mo14933n();
                                    } else {
                                        composer2.mo14936q(-1453838120);
                                        composer2.mo14933n();
                                    }
                                    function8.invoke(columnScopeInstance, composer2, 6);
                                    composer2.mo14926g();
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m9852b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54), composerMo14944y, ((i11 >> 3) & 14) | 1572864 | (i11 & 896) | (i11 & 7168) | ((i11 << 3) & 458752), 18);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                            function5 = function6;
                            modifier3 = modifier2;
                        } else {
                            composerMo14944y.mo14930k();
                            if ((i4 & 4) != 0) {
                                i5 &= -897;
                            }
                            if ((i4 & 8) != 0) {
                                i5 &= -7169;
                            }
                            modifier2 = modifier;
                            jM9420n = j5;
                            jM9434b = j6;
                            fM9836a = f4;
                        }
                        i11 = i5;
                        function6 = function5;
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1389243291, i11, -1, "androidx.compose.material.NavigationRail (NavigationRail.kt:108)");
                        }
                        SurfaceKt.m10177a(modifier2, null, jM9420n, jM9434b, null, fM9836a, ComposableLambdaKt.m16516e(-245908831, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.NavigationRailKt$NavigationRail$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9852b(Composer composer2, int i15) {
                                if ((i15 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-245908831, i15, -1, "androidx.compose.material.NavigationRail.<anonymous> (NavigationRail.kt:115)");
                                }
                                Modifier.Companion companion = Modifier.INSTANCE;
                                Modifier modifierM6833a = SelectableGroupKt.m6833a(PaddingKt.m5393k(WindowInsetsPaddingKt.m5579d(SizeKt.m5458d(companion, 0.0f, 1, null), windowInsets), 0.0f, NavigationRailKt.f13544d, 1, null));
                                Alignment.Horizontal horizontalM16915g = Alignment.INSTANCE.m16915g();
                                Function3 function7 = function6;
                                Function3 function8 = function4;
                                MeasurePolicy measurePolicyM5098a = ColumnKt.m5098a(Arrangement.f7231a.m5027h(), horizontalM16915g, composer2, 48);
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
                                if (function7 != null) {
                                    composer2.mo14936q(-1453929415);
                                    function7.invoke(columnScopeInstance, composer2, 6);
                                    SpacerKt.m5502a(SizeKt.m5463i(companion, NavigationRailKt.f13545e), composer2, 6);
                                    composer2.mo14933n();
                                } else {
                                    composer2.mo14936q(-1453838120);
                                    composer2.mo14933n();
                                }
                                function8.invoke(columnScopeInstance, composer2, 6);
                                composer2.mo14926g();
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9852b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, ((i11 >> 3) & 14) | 1572864 | (i11 & 896) | (i11 & 7168) | ((i11 << 3) & 458752), 18);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        function5 = function6;
                        modifier3 = modifier2;
                    } else {
                        composerMo14944y.mo14930k();
                        modifier3 = modifier;
                        jM9420n = j5;
                        jM9434b = j6;
                        fM9836a = f4;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        final Modifier modifier4 = modifier3;
                        final long j7 = jM9420n;
                        final long j8 = jM9434b;
                        final float f5 = fM9836a;
                        final Function3 function7 = function5;
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.NavigationRailKt$NavigationRail$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9853b(Composer composer2, int i15) {
                                NavigationRailKt.m9838b(windowInsets, modifier4, j7, j8, f5, function7, function4, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9853b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= 196608;
                function5 = function3;
                if ((i4 & 64) != 0) {
                    i5 |= 1572864;
                } else if ((i3 & 1572864) == 0) {
                    if (composerMo14944y.mo14911N(function4)) {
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
                        } else {
                            modifier2 = modifier;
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
                            jM9434b = j6;
                        }
                        if (i6 != 0) {
                            fM9836a = NavigationRailDefaults.f13539a.m9836a();
                        } else {
                            fM9836a = f4;
                        }
                        if (i8 != 0) {
                            i11 = i5;
                            function6 = null;
                        } else {
                            i11 = i5;
                            function6 = function5;
                        }
                    } else {
                        if (i13 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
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
                            jM9434b = j6;
                        }
                        if (i6 != 0) {
                            fM9836a = NavigationRailDefaults.f13539a.m9836a();
                        } else {
                            fM9836a = f4;
                        }
                        if (i8 != 0) {
                            i11 = i5;
                            function6 = null;
                        } else {
                            i11 = i5;
                            function6 = function5;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1389243291, i11, -1, "androidx.compose.material.NavigationRail (NavigationRail.kt:108)");
                    }
                    SurfaceKt.m10177a(modifier2, null, jM9420n, jM9434b, null, fM9836a, ComposableLambdaKt.m16516e(-245908831, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.NavigationRailKt$NavigationRail$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9852b(Composer composer2, int i15) {
                            if ((i15 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-245908831, i15, -1, "androidx.compose.material.NavigationRail.<anonymous> (NavigationRail.kt:115)");
                            }
                            Modifier.Companion companion = Modifier.INSTANCE;
                            Modifier modifierM6833a = SelectableGroupKt.m6833a(PaddingKt.m5393k(WindowInsetsPaddingKt.m5579d(SizeKt.m5458d(companion, 0.0f, 1, null), windowInsets), 0.0f, NavigationRailKt.f13544d, 1, null));
                            Alignment.Horizontal horizontalM16915g = Alignment.INSTANCE.m16915g();
                            Function3 function8 = function6;
                            Function3 function9 = function4;
                            MeasurePolicy measurePolicyM5098a = ColumnKt.m5098a(Arrangement.f7231a.m5027h(), horizontalM16915g, composer2, 48);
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
                            if (function8 != null) {
                                composer2.mo14936q(-1453929415);
                                function8.invoke(columnScopeInstance, composer2, 6);
                                SpacerKt.m5502a(SizeKt.m5463i(companion, NavigationRailKt.f13545e), composer2, 6);
                                composer2.mo14933n();
                            } else {
                                composer2.mo14936q(-1453838120);
                                composer2.mo14933n();
                            }
                            function9.invoke(columnScopeInstance, composer2, 6);
                            composer2.mo14926g();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9852b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, ((i11 >> 3) & 14) | 1572864 | (i11 & 896) | (i11 & 7168) | ((i11 << 3) & 458752), 18);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    function5 = function6;
                    modifier3 = modifier2;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i13 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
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
                            jM9434b = j6;
                        }
                        if (i6 != 0) {
                            fM9836a = NavigationRailDefaults.f13539a.m9836a();
                        } else {
                            fM9836a = f4;
                        }
                        if (i8 != 0) {
                            i11 = i5;
                            function6 = null;
                        } else {
                            i11 = i5;
                            function6 = function5;
                        }
                    } else {
                        if (i13 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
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
                            jM9434b = j6;
                        }
                        if (i6 != 0) {
                            fM9836a = NavigationRailDefaults.f13539a.m9836a();
                        } else {
                            fM9836a = f4;
                        }
                        if (i8 != 0) {
                            i11 = i5;
                            function6 = null;
                        } else {
                            i11 = i5;
                            function6 = function5;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1389243291, i11, -1, "androidx.compose.material.NavigationRail (NavigationRail.kt:108)");
                    }
                    SurfaceKt.m10177a(modifier2, null, jM9420n, jM9434b, null, fM9836a, ComposableLambdaKt.m16516e(-245908831, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.NavigationRailKt$NavigationRail$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9852b(Composer composer2, int i15) {
                            if ((i15 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-245908831, i15, -1, "androidx.compose.material.NavigationRail.<anonymous> (NavigationRail.kt:115)");
                            }
                            Modifier.Companion companion = Modifier.INSTANCE;
                            Modifier modifierM6833a = SelectableGroupKt.m6833a(PaddingKt.m5393k(WindowInsetsPaddingKt.m5579d(SizeKt.m5458d(companion, 0.0f, 1, null), windowInsets), 0.0f, NavigationRailKt.f13544d, 1, null));
                            Alignment.Horizontal horizontalM16915g = Alignment.INSTANCE.m16915g();
                            Function3 function8 = function6;
                            Function3 function9 = function4;
                            MeasurePolicy measurePolicyM5098a = ColumnKt.m5098a(Arrangement.f7231a.m5027h(), horizontalM16915g, composer2, 48);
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
                            if (function8 != null) {
                                composer2.mo14936q(-1453929415);
                                function8.invoke(columnScopeInstance, composer2, 6);
                                SpacerKt.m5502a(SizeKt.m5463i(companion, NavigationRailKt.f13545e), composer2, 6);
                                composer2.mo14933n();
                            } else {
                                composer2.mo14936q(-1453838120);
                                composer2.mo14933n();
                            }
                            function9.invoke(columnScopeInstance, composer2, 6);
                            composer2.mo14926g();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9852b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, ((i11 >> 3) & 14) | 1572864 | (i11 & 896) | (i11 & 7168) | ((i11 << 3) & 458752), 18);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    function5 = function6;
                    modifier3 = modifier2;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier5 = modifier3;
                    final long j9 = jM9420n;
                    final long j10 = jM9434b;
                    final float f6 = fM9836a;
                    final Function3 function8 = function5;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.NavigationRailKt$NavigationRail$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9853b(Composer composer2, int i15) {
                            NavigationRailKt.m9838b(windowInsets, modifier5, j9, j10, f6, function8, function4, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9853b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 24576;
            f4 = f3;
            i8 = i4 & 32;
            if (i8 != 0) {
                if ((196608 & i3) == 0) {
                    function5 = function3;
                    if (composerMo14944y.mo14911N(function5)) {
                        i9 = 131072;
                    } else {
                        i9 = 65536;
                    }
                    i5 |= i9;
                }
                if ((i4 & 64) != 0) {
                    i5 |= 1572864;
                } else if ((i3 & 1572864) == 0) {
                    if (composerMo14944y.mo14911N(function4)) {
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
                        } else {
                            modifier2 = modifier;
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
                            jM9434b = j6;
                        }
                        if (i6 != 0) {
                            fM9836a = NavigationRailDefaults.f13539a.m9836a();
                        } else {
                            fM9836a = f4;
                        }
                        if (i8 != 0) {
                            i11 = i5;
                            function6 = null;
                        } else {
                            i11 = i5;
                            function6 = function5;
                        }
                    } else {
                        if (i13 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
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
                            jM9434b = j6;
                        }
                        if (i6 != 0) {
                            fM9836a = NavigationRailDefaults.f13539a.m9836a();
                        } else {
                            fM9836a = f4;
                        }
                        if (i8 != 0) {
                            i11 = i5;
                            function6 = null;
                        } else {
                            i11 = i5;
                            function6 = function5;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1389243291, i11, -1, "androidx.compose.material.NavigationRail (NavigationRail.kt:108)");
                    }
                    SurfaceKt.m10177a(modifier2, null, jM9420n, jM9434b, null, fM9836a, ComposableLambdaKt.m16516e(-245908831, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.NavigationRailKt$NavigationRail$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9852b(Composer composer2, int i15) {
                            if ((i15 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-245908831, i15, -1, "androidx.compose.material.NavigationRail.<anonymous> (NavigationRail.kt:115)");
                            }
                            Modifier.Companion companion = Modifier.INSTANCE;
                            Modifier modifierM6833a = SelectableGroupKt.m6833a(PaddingKt.m5393k(WindowInsetsPaddingKt.m5579d(SizeKt.m5458d(companion, 0.0f, 1, null), windowInsets), 0.0f, NavigationRailKt.f13544d, 1, null));
                            Alignment.Horizontal horizontalM16915g = Alignment.INSTANCE.m16915g();
                            Function3 function9 = function6;
                            Function3 function10 = function4;
                            MeasurePolicy measurePolicyM5098a = ColumnKt.m5098a(Arrangement.f7231a.m5027h(), horizontalM16915g, composer2, 48);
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
                            if (function9 != null) {
                                composer2.mo14936q(-1453929415);
                                function9.invoke(columnScopeInstance, composer2, 6);
                                SpacerKt.m5502a(SizeKt.m5463i(companion, NavigationRailKt.f13545e), composer2, 6);
                                composer2.mo14933n();
                            } else {
                                composer2.mo14936q(-1453838120);
                                composer2.mo14933n();
                            }
                            function10.invoke(columnScopeInstance, composer2, 6);
                            composer2.mo14926g();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9852b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, ((i11 >> 3) & 14) | 1572864 | (i11 & 896) | (i11 & 7168) | ((i11 << 3) & 458752), 18);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    function5 = function6;
                    modifier3 = modifier2;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i13 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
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
                            jM9434b = j6;
                        }
                        if (i6 != 0) {
                            fM9836a = NavigationRailDefaults.f13539a.m9836a();
                        } else {
                            fM9836a = f4;
                        }
                        if (i8 != 0) {
                            i11 = i5;
                            function6 = null;
                        } else {
                            i11 = i5;
                            function6 = function5;
                        }
                    } else {
                        if (i13 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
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
                            jM9434b = j6;
                        }
                        if (i6 != 0) {
                            fM9836a = NavigationRailDefaults.f13539a.m9836a();
                        } else {
                            fM9836a = f4;
                        }
                        if (i8 != 0) {
                            i11 = i5;
                            function6 = null;
                        } else {
                            i11 = i5;
                            function6 = function5;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1389243291, i11, -1, "androidx.compose.material.NavigationRail (NavigationRail.kt:108)");
                    }
                    SurfaceKt.m10177a(modifier2, null, jM9420n, jM9434b, null, fM9836a, ComposableLambdaKt.m16516e(-245908831, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.NavigationRailKt$NavigationRail$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9852b(Composer composer2, int i15) {
                            if ((i15 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-245908831, i15, -1, "androidx.compose.material.NavigationRail.<anonymous> (NavigationRail.kt:115)");
                            }
                            Modifier.Companion companion = Modifier.INSTANCE;
                            Modifier modifierM6833a = SelectableGroupKt.m6833a(PaddingKt.m5393k(WindowInsetsPaddingKt.m5579d(SizeKt.m5458d(companion, 0.0f, 1, null), windowInsets), 0.0f, NavigationRailKt.f13544d, 1, null));
                            Alignment.Horizontal horizontalM16915g = Alignment.INSTANCE.m16915g();
                            Function3 function9 = function6;
                            Function3 function10 = function4;
                            MeasurePolicy measurePolicyM5098a = ColumnKt.m5098a(Arrangement.f7231a.m5027h(), horizontalM16915g, composer2, 48);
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
                            if (function9 != null) {
                                composer2.mo14936q(-1453929415);
                                function9.invoke(columnScopeInstance, composer2, 6);
                                SpacerKt.m5502a(SizeKt.m5463i(companion, NavigationRailKt.f13545e), composer2, 6);
                                composer2.mo14933n();
                            } else {
                                composer2.mo14936q(-1453838120);
                                composer2.mo14933n();
                            }
                            function10.invoke(columnScopeInstance, composer2, 6);
                            composer2.mo14926g();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9852b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, ((i11 >> 3) & 14) | 1572864 | (i11 & 896) | (i11 & 7168) | ((i11 << 3) & 458752), 18);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    function5 = function6;
                    modifier3 = modifier2;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier6 = modifier3;
                    final long j11 = jM9420n;
                    final long j12 = jM9434b;
                    final float f7 = fM9836a;
                    final Function3 function9 = function5;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.NavigationRailKt$NavigationRail$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9853b(Composer composer2, int i15) {
                            NavigationRailKt.m9838b(windowInsets, modifier6, j11, j12, f7, function9, function4, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9853b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 196608;
            function5 = function3;
            if ((i4 & 64) != 0) {
                i5 |= 1572864;
            } else if ((i3 & 1572864) == 0) {
                if (composerMo14944y.mo14911N(function4)) {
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
                    } else {
                        modifier2 = modifier;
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
                        jM9434b = j6;
                    }
                    if (i6 != 0) {
                        fM9836a = NavigationRailDefaults.f13539a.m9836a();
                    } else {
                        fM9836a = f4;
                    }
                    if (i8 != 0) {
                        i11 = i5;
                        function6 = null;
                    } else {
                        i11 = i5;
                        function6 = function5;
                    }
                } else {
                    if (i13 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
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
                        jM9434b = j6;
                    }
                    if (i6 != 0) {
                        fM9836a = NavigationRailDefaults.f13539a.m9836a();
                    } else {
                        fM9836a = f4;
                    }
                    if (i8 != 0) {
                        i11 = i5;
                        function6 = null;
                    } else {
                        i11 = i5;
                        function6 = function5;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1389243291, i11, -1, "androidx.compose.material.NavigationRail (NavigationRail.kt:108)");
                }
                SurfaceKt.m10177a(modifier2, null, jM9420n, jM9434b, null, fM9836a, ComposableLambdaKt.m16516e(-245908831, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.NavigationRailKt$NavigationRail$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9852b(Composer composer2, int i15) {
                        if ((i15 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-245908831, i15, -1, "androidx.compose.material.NavigationRail.<anonymous> (NavigationRail.kt:115)");
                        }
                        Modifier.Companion companion = Modifier.INSTANCE;
                        Modifier modifierM6833a = SelectableGroupKt.m6833a(PaddingKt.m5393k(WindowInsetsPaddingKt.m5579d(SizeKt.m5458d(companion, 0.0f, 1, null), windowInsets), 0.0f, NavigationRailKt.f13544d, 1, null));
                        Alignment.Horizontal horizontalM16915g = Alignment.INSTANCE.m16915g();
                        Function3 function10 = function6;
                        Function3 function11 = function4;
                        MeasurePolicy measurePolicyM5098a = ColumnKt.m5098a(Arrangement.f7231a.m5027h(), horizontalM16915g, composer2, 48);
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
                        if (function10 != null) {
                            composer2.mo14936q(-1453929415);
                            function10.invoke(columnScopeInstance, composer2, 6);
                            SpacerKt.m5502a(SizeKt.m5463i(companion, NavigationRailKt.f13545e), composer2, 6);
                            composer2.mo14933n();
                        } else {
                            composer2.mo14936q(-1453838120);
                            composer2.mo14933n();
                        }
                        function11.invoke(columnScopeInstance, composer2, 6);
                        composer2.mo14926g();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9852b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, ((i11 >> 3) & 14) | 1572864 | (i11 & 896) | (i11 & 7168) | ((i11 << 3) & 458752), 18);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                function5 = function6;
                modifier3 = modifier2;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i13 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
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
                        jM9434b = j6;
                    }
                    if (i6 != 0) {
                        fM9836a = NavigationRailDefaults.f13539a.m9836a();
                    } else {
                        fM9836a = f4;
                    }
                    if (i8 != 0) {
                        i11 = i5;
                        function6 = null;
                    } else {
                        i11 = i5;
                        function6 = function5;
                    }
                } else {
                    if (i13 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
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
                        jM9434b = j6;
                    }
                    if (i6 != 0) {
                        fM9836a = NavigationRailDefaults.f13539a.m9836a();
                    } else {
                        fM9836a = f4;
                    }
                    if (i8 != 0) {
                        i11 = i5;
                        function6 = null;
                    } else {
                        i11 = i5;
                        function6 = function5;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1389243291, i11, -1, "androidx.compose.material.NavigationRail (NavigationRail.kt:108)");
                }
                SurfaceKt.m10177a(modifier2, null, jM9420n, jM9434b, null, fM9836a, ComposableLambdaKt.m16516e(-245908831, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.NavigationRailKt$NavigationRail$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9852b(Composer composer2, int i15) {
                        if ((i15 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-245908831, i15, -1, "androidx.compose.material.NavigationRail.<anonymous> (NavigationRail.kt:115)");
                        }
                        Modifier.Companion companion = Modifier.INSTANCE;
                        Modifier modifierM6833a = SelectableGroupKt.m6833a(PaddingKt.m5393k(WindowInsetsPaddingKt.m5579d(SizeKt.m5458d(companion, 0.0f, 1, null), windowInsets), 0.0f, NavigationRailKt.f13544d, 1, null));
                        Alignment.Horizontal horizontalM16915g = Alignment.INSTANCE.m16915g();
                        Function3 function10 = function6;
                        Function3 function11 = function4;
                        MeasurePolicy measurePolicyM5098a = ColumnKt.m5098a(Arrangement.f7231a.m5027h(), horizontalM16915g, composer2, 48);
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
                        if (function10 != null) {
                            composer2.mo14936q(-1453929415);
                            function10.invoke(columnScopeInstance, composer2, 6);
                            SpacerKt.m5502a(SizeKt.m5463i(companion, NavigationRailKt.f13545e), composer2, 6);
                            composer2.mo14933n();
                        } else {
                            composer2.mo14936q(-1453838120);
                            composer2.mo14933n();
                        }
                        function11.invoke(columnScopeInstance, composer2, 6);
                        composer2.mo14926g();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9852b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, ((i11 >> 3) & 14) | 1572864 | (i11 & 896) | (i11 & 7168) | ((i11 << 3) & 458752), 18);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                function5 = function6;
                modifier3 = modifier2;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier7 = modifier3;
                final long j13 = jM9420n;
                final long j14 = jM9434b;
                final float f8 = fM9836a;
                final Function3 function10 = function5;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.NavigationRailKt$NavigationRail$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9853b(Composer composer2, int i15) {
                        NavigationRailKt.m9838b(windowInsets, modifier7, j13, j14, f8, function10, function4, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9853b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 48;
        if ((i3 & 384) == 0) {
            if ((i4 & 4) == 0) {
                j5 = j3;
                if (composerMo14944y.mo14941v(j5)) {
                }
                i5 |= i14;
            } else {
                j5 = j3;
            }
            i5 |= i14;
        } else {
            j5 = j3;
        }
        if ((i3 & 3072) == 0) {
            j6 = j4;
            if ((i4 & 8) == 0) {
                i12 = 1024;
            } else {
                i12 = 1024;
            }
            i5 |= i12;
        } else {
            j6 = j4;
        }
        i6 = i4 & 16;
        if (i6 != 0) {
            if ((i3 & 24576) == 0) {
                f4 = f3;
                if (composerMo14944y.mo14939t(f4)) {
                    i7 = Http2.INITIAL_MAX_FRAME_SIZE;
                } else {
                    i7 = Segment.SIZE;
                }
                i5 |= i7;
            }
            i8 = i4 & 32;
            if (i8 != 0) {
                if ((196608 & i3) == 0) {
                    function5 = function3;
                    if (composerMo14944y.mo14911N(function5)) {
                        i9 = 131072;
                    } else {
                        i9 = 65536;
                    }
                    i5 |= i9;
                }
                if ((i4 & 64) != 0) {
                    i5 |= 1572864;
                } else if ((i3 & 1572864) == 0) {
                    if (composerMo14944y.mo14911N(function4)) {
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
                        } else {
                            modifier2 = modifier;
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
                            jM9434b = j6;
                        }
                        if (i6 != 0) {
                            fM9836a = NavigationRailDefaults.f13539a.m9836a();
                        } else {
                            fM9836a = f4;
                        }
                        if (i8 != 0) {
                            i11 = i5;
                            function6 = null;
                        } else {
                            i11 = i5;
                            function6 = function5;
                        }
                    } else {
                        if (i13 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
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
                            jM9434b = j6;
                        }
                        if (i6 != 0) {
                            fM9836a = NavigationRailDefaults.f13539a.m9836a();
                        } else {
                            fM9836a = f4;
                        }
                        if (i8 != 0) {
                            i11 = i5;
                            function6 = null;
                        } else {
                            i11 = i5;
                            function6 = function5;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1389243291, i11, -1, "androidx.compose.material.NavigationRail (NavigationRail.kt:108)");
                    }
                    SurfaceKt.m10177a(modifier2, null, jM9420n, jM9434b, null, fM9836a, ComposableLambdaKt.m16516e(-245908831, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.NavigationRailKt$NavigationRail$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9852b(Composer composer2, int i15) {
                            if ((i15 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-245908831, i15, -1, "androidx.compose.material.NavigationRail.<anonymous> (NavigationRail.kt:115)");
                            }
                            Modifier.Companion companion = Modifier.INSTANCE;
                            Modifier modifierM6833a = SelectableGroupKt.m6833a(PaddingKt.m5393k(WindowInsetsPaddingKt.m5579d(SizeKt.m5458d(companion, 0.0f, 1, null), windowInsets), 0.0f, NavigationRailKt.f13544d, 1, null));
                            Alignment.Horizontal horizontalM16915g = Alignment.INSTANCE.m16915g();
                            Function3 function11 = function6;
                            Function3 function12 = function4;
                            MeasurePolicy measurePolicyM5098a = ColumnKt.m5098a(Arrangement.f7231a.m5027h(), horizontalM16915g, composer2, 48);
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
                            if (function11 != null) {
                                composer2.mo14936q(-1453929415);
                                function11.invoke(columnScopeInstance, composer2, 6);
                                SpacerKt.m5502a(SizeKt.m5463i(companion, NavigationRailKt.f13545e), composer2, 6);
                                composer2.mo14933n();
                            } else {
                                composer2.mo14936q(-1453838120);
                                composer2.mo14933n();
                            }
                            function12.invoke(columnScopeInstance, composer2, 6);
                            composer2.mo14926g();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9852b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, ((i11 >> 3) & 14) | 1572864 | (i11 & 896) | (i11 & 7168) | ((i11 << 3) & 458752), 18);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    function5 = function6;
                    modifier3 = modifier2;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i13 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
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
                            jM9434b = j6;
                        }
                        if (i6 != 0) {
                            fM9836a = NavigationRailDefaults.f13539a.m9836a();
                        } else {
                            fM9836a = f4;
                        }
                        if (i8 != 0) {
                            i11 = i5;
                            function6 = null;
                        } else {
                            i11 = i5;
                            function6 = function5;
                        }
                    } else {
                        if (i13 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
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
                            jM9434b = j6;
                        }
                        if (i6 != 0) {
                            fM9836a = NavigationRailDefaults.f13539a.m9836a();
                        } else {
                            fM9836a = f4;
                        }
                        if (i8 != 0) {
                            i11 = i5;
                            function6 = null;
                        } else {
                            i11 = i5;
                            function6 = function5;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1389243291, i11, -1, "androidx.compose.material.NavigationRail (NavigationRail.kt:108)");
                    }
                    SurfaceKt.m10177a(modifier2, null, jM9420n, jM9434b, null, fM9836a, ComposableLambdaKt.m16516e(-245908831, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.NavigationRailKt$NavigationRail$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9852b(Composer composer2, int i15) {
                            if ((i15 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-245908831, i15, -1, "androidx.compose.material.NavigationRail.<anonymous> (NavigationRail.kt:115)");
                            }
                            Modifier.Companion companion = Modifier.INSTANCE;
                            Modifier modifierM6833a = SelectableGroupKt.m6833a(PaddingKt.m5393k(WindowInsetsPaddingKt.m5579d(SizeKt.m5458d(companion, 0.0f, 1, null), windowInsets), 0.0f, NavigationRailKt.f13544d, 1, null));
                            Alignment.Horizontal horizontalM16915g = Alignment.INSTANCE.m16915g();
                            Function3 function11 = function6;
                            Function3 function12 = function4;
                            MeasurePolicy measurePolicyM5098a = ColumnKt.m5098a(Arrangement.f7231a.m5027h(), horizontalM16915g, composer2, 48);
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
                            if (function11 != null) {
                                composer2.mo14936q(-1453929415);
                                function11.invoke(columnScopeInstance, composer2, 6);
                                SpacerKt.m5502a(SizeKt.m5463i(companion, NavigationRailKt.f13545e), composer2, 6);
                                composer2.mo14933n();
                            } else {
                                composer2.mo14936q(-1453838120);
                                composer2.mo14933n();
                            }
                            function12.invoke(columnScopeInstance, composer2, 6);
                            composer2.mo14926g();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9852b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, ((i11 >> 3) & 14) | 1572864 | (i11 & 896) | (i11 & 7168) | ((i11 << 3) & 458752), 18);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    function5 = function6;
                    modifier3 = modifier2;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier8 = modifier3;
                    final long j15 = jM9420n;
                    final long j16 = jM9434b;
                    final float f9 = fM9836a;
                    final Function3 function11 = function5;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.NavigationRailKt$NavigationRail$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9853b(Composer composer2, int i15) {
                            NavigationRailKt.m9838b(windowInsets, modifier8, j15, j16, f9, function11, function4, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9853b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 196608;
            function5 = function3;
            if ((i4 & 64) != 0) {
                i5 |= 1572864;
            } else if ((i3 & 1572864) == 0) {
                if (composerMo14944y.mo14911N(function4)) {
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
                    } else {
                        modifier2 = modifier;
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
                        jM9434b = j6;
                    }
                    if (i6 != 0) {
                        fM9836a = NavigationRailDefaults.f13539a.m9836a();
                    } else {
                        fM9836a = f4;
                    }
                    if (i8 != 0) {
                        i11 = i5;
                        function6 = null;
                    } else {
                        i11 = i5;
                        function6 = function5;
                    }
                } else {
                    if (i13 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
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
                        jM9434b = j6;
                    }
                    if (i6 != 0) {
                        fM9836a = NavigationRailDefaults.f13539a.m9836a();
                    } else {
                        fM9836a = f4;
                    }
                    if (i8 != 0) {
                        i11 = i5;
                        function6 = null;
                    } else {
                        i11 = i5;
                        function6 = function5;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1389243291, i11, -1, "androidx.compose.material.NavigationRail (NavigationRail.kt:108)");
                }
                SurfaceKt.m10177a(modifier2, null, jM9420n, jM9434b, null, fM9836a, ComposableLambdaKt.m16516e(-245908831, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.NavigationRailKt$NavigationRail$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9852b(Composer composer2, int i15) {
                        if ((i15 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-245908831, i15, -1, "androidx.compose.material.NavigationRail.<anonymous> (NavigationRail.kt:115)");
                        }
                        Modifier.Companion companion = Modifier.INSTANCE;
                        Modifier modifierM6833a = SelectableGroupKt.m6833a(PaddingKt.m5393k(WindowInsetsPaddingKt.m5579d(SizeKt.m5458d(companion, 0.0f, 1, null), windowInsets), 0.0f, NavigationRailKt.f13544d, 1, null));
                        Alignment.Horizontal horizontalM16915g = Alignment.INSTANCE.m16915g();
                        Function3 function12 = function6;
                        Function3 function13 = function4;
                        MeasurePolicy measurePolicyM5098a = ColumnKt.m5098a(Arrangement.f7231a.m5027h(), horizontalM16915g, composer2, 48);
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
                        if (function12 != null) {
                            composer2.mo14936q(-1453929415);
                            function12.invoke(columnScopeInstance, composer2, 6);
                            SpacerKt.m5502a(SizeKt.m5463i(companion, NavigationRailKt.f13545e), composer2, 6);
                            composer2.mo14933n();
                        } else {
                            composer2.mo14936q(-1453838120);
                            composer2.mo14933n();
                        }
                        function13.invoke(columnScopeInstance, composer2, 6);
                        composer2.mo14926g();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9852b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, ((i11 >> 3) & 14) | 1572864 | (i11 & 896) | (i11 & 7168) | ((i11 << 3) & 458752), 18);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                function5 = function6;
                modifier3 = modifier2;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i13 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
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
                        jM9434b = j6;
                    }
                    if (i6 != 0) {
                        fM9836a = NavigationRailDefaults.f13539a.m9836a();
                    } else {
                        fM9836a = f4;
                    }
                    if (i8 != 0) {
                        i11 = i5;
                        function6 = null;
                    } else {
                        i11 = i5;
                        function6 = function5;
                    }
                } else {
                    if (i13 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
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
                        jM9434b = j6;
                    }
                    if (i6 != 0) {
                        fM9836a = NavigationRailDefaults.f13539a.m9836a();
                    } else {
                        fM9836a = f4;
                    }
                    if (i8 != 0) {
                        i11 = i5;
                        function6 = null;
                    } else {
                        i11 = i5;
                        function6 = function5;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1389243291, i11, -1, "androidx.compose.material.NavigationRail (NavigationRail.kt:108)");
                }
                SurfaceKt.m10177a(modifier2, null, jM9420n, jM9434b, null, fM9836a, ComposableLambdaKt.m16516e(-245908831, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.NavigationRailKt$NavigationRail$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9852b(Composer composer2, int i15) {
                        if ((i15 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-245908831, i15, -1, "androidx.compose.material.NavigationRail.<anonymous> (NavigationRail.kt:115)");
                        }
                        Modifier.Companion companion = Modifier.INSTANCE;
                        Modifier modifierM6833a = SelectableGroupKt.m6833a(PaddingKt.m5393k(WindowInsetsPaddingKt.m5579d(SizeKt.m5458d(companion, 0.0f, 1, null), windowInsets), 0.0f, NavigationRailKt.f13544d, 1, null));
                        Alignment.Horizontal horizontalM16915g = Alignment.INSTANCE.m16915g();
                        Function3 function12 = function6;
                        Function3 function13 = function4;
                        MeasurePolicy measurePolicyM5098a = ColumnKt.m5098a(Arrangement.f7231a.m5027h(), horizontalM16915g, composer2, 48);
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
                        if (function12 != null) {
                            composer2.mo14936q(-1453929415);
                            function12.invoke(columnScopeInstance, composer2, 6);
                            SpacerKt.m5502a(SizeKt.m5463i(companion, NavigationRailKt.f13545e), composer2, 6);
                            composer2.mo14933n();
                        } else {
                            composer2.mo14936q(-1453838120);
                            composer2.mo14933n();
                        }
                        function13.invoke(columnScopeInstance, composer2, 6);
                        composer2.mo14926g();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9852b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, ((i11 >> 3) & 14) | 1572864 | (i11 & 896) | (i11 & 7168) | ((i11 << 3) & 458752), 18);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                function5 = function6;
                modifier3 = modifier2;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier9 = modifier3;
                final long j17 = jM9420n;
                final long j18 = jM9434b;
                final float f10 = fM9836a;
                final Function3 function12 = function5;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.NavigationRailKt$NavigationRail$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9853b(Composer composer2, int i15) {
                        NavigationRailKt.m9838b(windowInsets, modifier9, j17, j18, f10, function12, function4, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9853b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 24576;
        f4 = f3;
        i8 = i4 & 32;
        if (i8 != 0) {
            if ((196608 & i3) == 0) {
                function5 = function3;
                if (composerMo14944y.mo14911N(function5)) {
                    i9 = 131072;
                } else {
                    i9 = 65536;
                }
                i5 |= i9;
            }
            if ((i4 & 64) != 0) {
                i5 |= 1572864;
            } else if ((i3 & 1572864) == 0) {
                if (composerMo14944y.mo14911N(function4)) {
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
                    } else {
                        modifier2 = modifier;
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
                        jM9434b = j6;
                    }
                    if (i6 != 0) {
                        fM9836a = NavigationRailDefaults.f13539a.m9836a();
                    } else {
                        fM9836a = f4;
                    }
                    if (i8 != 0) {
                        i11 = i5;
                        function6 = null;
                    } else {
                        i11 = i5;
                        function6 = function5;
                    }
                } else {
                    if (i13 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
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
                        jM9434b = j6;
                    }
                    if (i6 != 0) {
                        fM9836a = NavigationRailDefaults.f13539a.m9836a();
                    } else {
                        fM9836a = f4;
                    }
                    if (i8 != 0) {
                        i11 = i5;
                        function6 = null;
                    } else {
                        i11 = i5;
                        function6 = function5;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1389243291, i11, -1, "androidx.compose.material.NavigationRail (NavigationRail.kt:108)");
                }
                SurfaceKt.m10177a(modifier2, null, jM9420n, jM9434b, null, fM9836a, ComposableLambdaKt.m16516e(-245908831, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.NavigationRailKt$NavigationRail$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9852b(Composer composer2, int i15) {
                        if ((i15 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-245908831, i15, -1, "androidx.compose.material.NavigationRail.<anonymous> (NavigationRail.kt:115)");
                        }
                        Modifier.Companion companion = Modifier.INSTANCE;
                        Modifier modifierM6833a = SelectableGroupKt.m6833a(PaddingKt.m5393k(WindowInsetsPaddingKt.m5579d(SizeKt.m5458d(companion, 0.0f, 1, null), windowInsets), 0.0f, NavigationRailKt.f13544d, 1, null));
                        Alignment.Horizontal horizontalM16915g = Alignment.INSTANCE.m16915g();
                        Function3 function13 = function6;
                        Function3 function14 = function4;
                        MeasurePolicy measurePolicyM5098a = ColumnKt.m5098a(Arrangement.f7231a.m5027h(), horizontalM16915g, composer2, 48);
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
                        if (function13 != null) {
                            composer2.mo14936q(-1453929415);
                            function13.invoke(columnScopeInstance, composer2, 6);
                            SpacerKt.m5502a(SizeKt.m5463i(companion, NavigationRailKt.f13545e), composer2, 6);
                            composer2.mo14933n();
                        } else {
                            composer2.mo14936q(-1453838120);
                            composer2.mo14933n();
                        }
                        function14.invoke(columnScopeInstance, composer2, 6);
                        composer2.mo14926g();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9852b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, ((i11 >> 3) & 14) | 1572864 | (i11 & 896) | (i11 & 7168) | ((i11 << 3) & 458752), 18);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                function5 = function6;
                modifier3 = modifier2;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i13 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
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
                        jM9434b = j6;
                    }
                    if (i6 != 0) {
                        fM9836a = NavigationRailDefaults.f13539a.m9836a();
                    } else {
                        fM9836a = f4;
                    }
                    if (i8 != 0) {
                        i11 = i5;
                        function6 = null;
                    } else {
                        i11 = i5;
                        function6 = function5;
                    }
                } else {
                    if (i13 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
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
                        jM9434b = j6;
                    }
                    if (i6 != 0) {
                        fM9836a = NavigationRailDefaults.f13539a.m9836a();
                    } else {
                        fM9836a = f4;
                    }
                    if (i8 != 0) {
                        i11 = i5;
                        function6 = null;
                    } else {
                        i11 = i5;
                        function6 = function5;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1389243291, i11, -1, "androidx.compose.material.NavigationRail (NavigationRail.kt:108)");
                }
                SurfaceKt.m10177a(modifier2, null, jM9420n, jM9434b, null, fM9836a, ComposableLambdaKt.m16516e(-245908831, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.NavigationRailKt$NavigationRail$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9852b(Composer composer2, int i15) {
                        if ((i15 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-245908831, i15, -1, "androidx.compose.material.NavigationRail.<anonymous> (NavigationRail.kt:115)");
                        }
                        Modifier.Companion companion = Modifier.INSTANCE;
                        Modifier modifierM6833a = SelectableGroupKt.m6833a(PaddingKt.m5393k(WindowInsetsPaddingKt.m5579d(SizeKt.m5458d(companion, 0.0f, 1, null), windowInsets), 0.0f, NavigationRailKt.f13544d, 1, null));
                        Alignment.Horizontal horizontalM16915g = Alignment.INSTANCE.m16915g();
                        Function3 function13 = function6;
                        Function3 function14 = function4;
                        MeasurePolicy measurePolicyM5098a = ColumnKt.m5098a(Arrangement.f7231a.m5027h(), horizontalM16915g, composer2, 48);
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
                        if (function13 != null) {
                            composer2.mo14936q(-1453929415);
                            function13.invoke(columnScopeInstance, composer2, 6);
                            SpacerKt.m5502a(SizeKt.m5463i(companion, NavigationRailKt.f13545e), composer2, 6);
                            composer2.mo14933n();
                        } else {
                            composer2.mo14936q(-1453838120);
                            composer2.mo14933n();
                        }
                        function14.invoke(columnScopeInstance, composer2, 6);
                        composer2.mo14926g();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9852b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, ((i11 >> 3) & 14) | 1572864 | (i11 & 896) | (i11 & 7168) | ((i11 << 3) & 458752), 18);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                function5 = function6;
                modifier3 = modifier2;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier10 = modifier3;
                final long j19 = jM9420n;
                final long j110 = jM9434b;
                final float f11 = fM9836a;
                final Function3 function13 = function5;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.NavigationRailKt$NavigationRail$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9853b(Composer composer2, int i15) {
                        NavigationRailKt.m9838b(windowInsets, modifier10, j19, j110, f11, function13, function4, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9853b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 196608;
        function5 = function3;
        if ((i4 & 64) != 0) {
            i5 |= 1572864;
        } else if ((i3 & 1572864) == 0) {
            if (composerMo14944y.mo14911N(function4)) {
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
                } else {
                    modifier2 = modifier;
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
                    jM9434b = j6;
                }
                if (i6 != 0) {
                    fM9836a = NavigationRailDefaults.f13539a.m9836a();
                } else {
                    fM9836a = f4;
                }
                if (i8 != 0) {
                    i11 = i5;
                    function6 = null;
                } else {
                    i11 = i5;
                    function6 = function5;
                }
            } else {
                if (i13 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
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
                    jM9434b = j6;
                }
                if (i6 != 0) {
                    fM9836a = NavigationRailDefaults.f13539a.m9836a();
                } else {
                    fM9836a = f4;
                }
                if (i8 != 0) {
                    i11 = i5;
                    function6 = null;
                } else {
                    i11 = i5;
                    function6 = function5;
                }
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-1389243291, i11, -1, "androidx.compose.material.NavigationRail (NavigationRail.kt:108)");
            }
            SurfaceKt.m10177a(modifier2, null, jM9420n, jM9434b, null, fM9836a, ComposableLambdaKt.m16516e(-245908831, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.NavigationRailKt$NavigationRail$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m9852b(Composer composer2, int i15) {
                    if ((i15 & 3) == 2 && composer2.mo14921b()) {
                        composer2.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-245908831, i15, -1, "androidx.compose.material.NavigationRail.<anonymous> (NavigationRail.kt:115)");
                    }
                    Modifier.Companion companion = Modifier.INSTANCE;
                    Modifier modifierM6833a = SelectableGroupKt.m6833a(PaddingKt.m5393k(WindowInsetsPaddingKt.m5579d(SizeKt.m5458d(companion, 0.0f, 1, null), windowInsets), 0.0f, NavigationRailKt.f13544d, 1, null));
                    Alignment.Horizontal horizontalM16915g = Alignment.INSTANCE.m16915g();
                    Function3 function14 = function6;
                    Function3 function15 = function4;
                    MeasurePolicy measurePolicyM5098a = ColumnKt.m5098a(Arrangement.f7231a.m5027h(), horizontalM16915g, composer2, 48);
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
                    if (function14 != null) {
                        composer2.mo14936q(-1453929415);
                        function14.invoke(columnScopeInstance, composer2, 6);
                        SpacerKt.m5502a(SizeKt.m5463i(companion, NavigationRailKt.f13545e), composer2, 6);
                        composer2.mo14933n();
                    } else {
                        composer2.mo14936q(-1453838120);
                        composer2.mo14933n();
                    }
                    function15.invoke(columnScopeInstance, composer2, 6);
                    composer2.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m9852b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54), composerMo14944y, ((i11 >> 3) & 14) | 1572864 | (i11 & 896) | (i11 & 7168) | ((i11 << 3) & 458752), 18);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            function5 = function6;
            modifier3 = modifier2;
        } else {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i13 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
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
                    jM9434b = j6;
                }
                if (i6 != 0) {
                    fM9836a = NavigationRailDefaults.f13539a.m9836a();
                } else {
                    fM9836a = f4;
                }
                if (i8 != 0) {
                    i11 = i5;
                    function6 = null;
                } else {
                    i11 = i5;
                    function6 = function5;
                }
            } else {
                if (i13 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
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
                    jM9434b = j6;
                }
                if (i6 != 0) {
                    fM9836a = NavigationRailDefaults.f13539a.m9836a();
                } else {
                    fM9836a = f4;
                }
                if (i8 != 0) {
                    i11 = i5;
                    function6 = null;
                } else {
                    i11 = i5;
                    function6 = function5;
                }
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-1389243291, i11, -1, "androidx.compose.material.NavigationRail (NavigationRail.kt:108)");
            }
            SurfaceKt.m10177a(modifier2, null, jM9420n, jM9434b, null, fM9836a, ComposableLambdaKt.m16516e(-245908831, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.NavigationRailKt$NavigationRail$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m9852b(Composer composer2, int i15) {
                    if ((i15 & 3) == 2 && composer2.mo14921b()) {
                        composer2.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-245908831, i15, -1, "androidx.compose.material.NavigationRail.<anonymous> (NavigationRail.kt:115)");
                    }
                    Modifier.Companion companion = Modifier.INSTANCE;
                    Modifier modifierM6833a = SelectableGroupKt.m6833a(PaddingKt.m5393k(WindowInsetsPaddingKt.m5579d(SizeKt.m5458d(companion, 0.0f, 1, null), windowInsets), 0.0f, NavigationRailKt.f13544d, 1, null));
                    Alignment.Horizontal horizontalM16915g = Alignment.INSTANCE.m16915g();
                    Function3 function14 = function6;
                    Function3 function15 = function4;
                    MeasurePolicy measurePolicyM5098a = ColumnKt.m5098a(Arrangement.f7231a.m5027h(), horizontalM16915g, composer2, 48);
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
                    if (function14 != null) {
                        composer2.mo14936q(-1453929415);
                        function14.invoke(columnScopeInstance, composer2, 6);
                        SpacerKt.m5502a(SizeKt.m5463i(companion, NavigationRailKt.f13545e), composer2, 6);
                        composer2.mo14933n();
                    } else {
                        composer2.mo14936q(-1453838120);
                        composer2.mo14933n();
                    }
                    function15.invoke(columnScopeInstance, composer2, 6);
                    composer2.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m9852b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54), composerMo14944y, ((i11 >> 3) & 14) | 1572864 | (i11 & 896) | (i11 & 7168) | ((i11 << 3) & 458752), 18);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            function5 = function6;
            modifier3 = modifier2;
        }
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            final Modifier modifier11 = modifier3;
            final long j111 = jM9420n;
            final long j112 = jM9434b;
            final float f12 = fM9836a;
            final Function3 function14 = function5;
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.NavigationRailKt$NavigationRail$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m9853b(Composer composer2, int i15) {
                    NavigationRailKt.m9838b(windowInsets, modifier11, j111, j112, f12, function14, function4, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m9853b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x011f  */
    /* JADX WARN: Code duplicated, block: B:103:0x0128  */
    /* JADX WARN: Code duplicated, block: B:105:0x012c  */
    /* JADX WARN: Code duplicated, block: B:108:0x0137  */
    /* JADX WARN: Code duplicated, block: B:113:0x0151  */
    /* JADX WARN: Code duplicated, block: B:115:0x0161  */
    /* JADX WARN: Code duplicated, block: B:125:0x0181 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:126:0x0183  */
    /* JADX WARN: Code duplicated, block: B:127:0x0186  */
    /* JADX WARN: Code duplicated, block: B:129:0x018a  */
    /* JADX WARN: Code duplicated, block: B:131:0x018d  */
    /* JADX WARN: Code duplicated, block: B:132:0x0190  */
    /* JADX WARN: Code duplicated, block: B:134:0x0194  */
    /* JADX WARN: Code duplicated, block: B:136:0x0197  */
    /* JADX WARN: Code duplicated, block: B:138:0x019c  */
    /* JADX WARN: Code duplicated, block: B:141:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:142:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:145:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:148:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:151:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:153:0x020b  */
    /* JADX WARN: Code duplicated, block: B:155:0x0221  */
    /* JADX WARN: Code duplicated, block: B:156:0x0224  */
    /* JADX WARN: Code duplicated, block: B:159:0x028f  */
    /* JADX WARN: Code duplicated, block: B:162:0x029b  */
    /* JADX WARN: Code duplicated, block: B:163:0x029f  */
    /* JADX WARN: Code duplicated, block: B:166:0x02be  */
    /* JADX WARN: Code duplicated, block: B:168:0x02cc  */
    /* JADX WARN: Code duplicated, block: B:171:0x0319  */
    /* JADX WARN: Code duplicated, block: B:175:0x032d  */
    /* JADX WARN: Code duplicated, block: B:177:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0055  */
    /* JADX WARN: Code duplicated, block: B:27:0x0058  */
    /* JADX WARN: Code duplicated, block: B:29:0x005c  */
    /* JADX WARN: Code duplicated, block: B:31:0x0062  */
    /* JADX WARN: Code duplicated, block: B:32:0x0065  */
    /* JADX WARN: Code duplicated, block: B:36:0x006c  */
    /* JADX WARN: Code duplicated, block: B:38:0x0071  */
    /* JADX WARN: Code duplicated, block: B:40:0x0075  */
    /* JADX WARN: Code duplicated, block: B:42:0x007d  */
    /* JADX WARN: Code duplicated, block: B:43:0x0080  */
    /* JADX WARN: Code duplicated, block: B:47:0x0087  */
    /* JADX WARN: Code duplicated, block: B:49:0x008c  */
    /* JADX WARN: Code duplicated, block: B:51:0x0090  */
    /* JADX WARN: Code duplicated, block: B:53:0x0098  */
    /* JADX WARN: Code duplicated, block: B:54:0x009b  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:61:0x00af  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:68:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:71:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:73:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:74:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:78:0x00df  */
    /* JADX WARN: Code duplicated, block: B:79:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:81:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:83:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:84:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:88:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:90:0x0105  */
    /* JADX WARN: Code duplicated, block: B:93:0x010e  */
    /* JADX WARN: Code duplicated, block: B:95:0x0112  */
    /* JADX WARN: Code duplicated, block: B:98:0x0119  */
    /* JADX INFO: renamed from: c */
    public static final void m9839c(final boolean z2, final Function0 function0, final Function2 function2, Modifier modifier, boolean z3, Function2 function3, boolean z4, MutableInteractionSource mutableInteractionSource, long j3, long j4, Composer composer, final int i3, final int i4) {
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        boolean z5;
        int i10;
        int i11;
        int i12;
        int i13;
        final boolean z6;
        int i14;
        int i15;
        int i16;
        long jM17826l;
        ComposableLambda composableLambdaM16516e;
        Modifier modifier2;
        final Function2 function4;
        MutableInteractionSource mutableInteractionSource2;
        long jM9416j;
        float f3;
        int iM14891a;
        Function0 function0M19969a;
        Composer composerM15873a;
        Function2 function2M19970b;
        final boolean z7;
        final Function2 function5;
        final Modifier modifier3;
        long j5;
        final MutableInteractionSource mutableInteractionSource3;
        final boolean z8;
        final long j6;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        int i17;
        int i18;
        Composer composerMo14944y = composer.mo14944y(-1813548445);
        if ((i4 & 1) != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = (composerMo14944y.mo14938s(z2) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        if ((2 & i4) == 0) {
            if ((i3 & 48) == 0) {
                i5 |= composerMo14944y.mo14911N(function0) ? 32 : 16;
            }
            if ((4 & i4) != 0) {
                i5 |= 384;
            } else if ((i3 & 384) == 0) {
                if (composerMo14944y.mo14911N(function2)) {
                    i6 = 256;
                } else {
                    i6 = 128;
                }
                i5 |= i6;
            }
            i7 = i4 & 8;
            if (i7 != 0) {
                if ((i3 & 3072) == 0) {
                    if (composerMo14944y.mo14935p(modifier)) {
                        i8 = C13781a.f101803n;
                    } else {
                        i8 = 1024;
                    }
                    i5 |= i8;
                }
                i9 = 16 & i4;
                if (i9 != 0) {
                    if ((i3 & 24576) == 0) {
                        z5 = z3;
                        if (composerMo14944y.mo14938s(z5)) {
                            i10 = Http2.INITIAL_MAX_FRAME_SIZE;
                        } else {
                            i10 = Segment.SIZE;
                        }
                        i5 |= i10;
                    }
                    i11 = 32 & i4;
                    if (i11 != 0) {
                        i5 |= 196608;
                    } else if ((i3 & 196608) == 0) {
                        if (composerMo14944y.mo14911N(function3)) {
                            i12 = 131072;
                        } else {
                            i12 = 65536;
                        }
                        i5 |= i12;
                    }
                    i13 = i4 & 64;
                    if (i13 != 0) {
                        i5 |= 1572864;
                        z6 = z4;
                    } else {
                        z6 = z4;
                        if ((i3 & 1572864) == 0) {
                            if (composerMo14944y.mo14938s(z6)) {
                                i14 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                            } else {
                                i14 = 524288;
                            }
                            i5 |= i14;
                        }
                    }
                    i15 = 128 & i4;
                    if (i15 != 0) {
                        i5 |= 12582912;
                    } else if ((i3 & 12582912) == 0) {
                        if (composerMo14944y.mo14935p(mutableInteractionSource)) {
                            i16 = 8388608;
                        } else {
                            i16 = 4194304;
                        }
                        i5 |= i16;
                    }
                    if ((i3 & 100663296) != 0) {
                        if ((i4 & 256) == 0 || !composerMo14944y.mo14941v(j3)) {
                            i18 = 33554432;
                        } else {
                            i18 = 67108864;
                        }
                        i5 |= i18;
                    }
                    if ((805306368 & i3) == 0) {
                        jM17826l = j4;
                        if ((i4 & 512) == 0 || !composerMo14944y.mo14941v(jM17826l)) {
                            i17 = DriveFile.MODE_READ_ONLY;
                        } else {
                            i17 = DriveFile.MODE_WRITE_ONLY;
                        }
                        i5 |= i17;
                    } else {
                        jM17826l = j4;
                    }
                    if ((306783379 & i5) == 306783378 || !composerMo14944y.mo14921b()) {
                        composerMo14944y.mo14912O();
                        composableLambdaM16516e = null;
                        if ((i3 & 1) != 0 || composerMo14944y.mo14931l()) {
                            if (i7 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i9 != 0) {
                                z5 = true;
                            }
                            if (i11 != 0) {
                                function4 = null;
                            } else {
                                function4 = function3;
                            }
                            if (i13 != 0) {
                                z6 = true;
                            }
                            if (i15 != 0) {
                                mutableInteractionSource2 = null;
                            } else {
                                mutableInteractionSource2 = mutableInteractionSource;
                            }
                            if ((256 & i4) != 0) {
                                jM9416j = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9416j();
                                i5 &= -234881025;
                            } else {
                                jM9416j = j3;
                            }
                            if ((i4 & 512) != 0) {
                                i5 &= -1879048193;
                                jM17826l = Color.m17826l(((Color) composerMo14944y.mo14900C(ContentColorKt.m9483a())).getValue(), ContentAlpha.f12829a.m9480d(composerMo14944y, 6), 0.0f, 0.0f, 0.0f, 14, null);
                            }
                        } else {
                            composerMo14944y.mo14930k();
                            if ((256 & i4) != 0) {
                                i5 &= -234881025;
                            }
                            if ((i4 & 512) != 0) {
                                i5 &= -1879048193;
                            }
                            modifier2 = modifier;
                            function4 = function3;
                            mutableInteractionSource2 = mutableInteractionSource;
                            jM9416j = j3;
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1813548445, i5, -1, "androidx.compose.material.NavigationRailItem (NavigationRail.kt:212)");
                        }
                        if (function4 == null) {
                            composerMo14944y.mo14936q(1653256326);
                        } else {
                            composerMo14944y.mo14936q(1653256327);
                            composableLambdaM16516e = ComposableLambdaKt.m16516e(-180398615, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.NavigationRailKt$NavigationRailItem$styledLabel$1$1
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m9857b(Composer composer2, int i19) {
                                    if ((i19 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-180398615, i19, -1, "androidx.compose.material.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:215)");
                                    }
                                    TextStyle caption = MaterialTheme.f13391a.m9758c(composer2, 6).getCaption();
                                    TextKt.m10465a(caption.m22422b((15695871 & 1) != 0 ? caption.spanStyle.m22277g() : 0L, (15695871 & 2) != 0 ? caption.spanStyle.getFontSize() : 0L, (15695871 & 4) != 0 ? caption.spanStyle.getFontWeight() : null, (15695871 & 8) != 0 ? caption.spanStyle.getFontStyle() : null, (15695871 & 16) != 0 ? caption.spanStyle.getFontSynthesis() : null, (15695871 & 32) != 0 ? caption.spanStyle.getFontFamily() : null, (15695871 & 64) != 0 ? caption.spanStyle.getFontFeatureSettings() : null, (15695871 & 128) != 0 ? caption.spanStyle.getLetterSpacing() : 0L, (15695871 & 256) != 0 ? caption.spanStyle.getBaselineShift() : null, (15695871 & 512) != 0 ? caption.spanStyle.getTextGeometricTransform() : null, (15695871 & 1024) != 0 ? caption.spanStyle.getLocaleList() : null, (15695871 & C13781a.f101803n) != 0 ? caption.spanStyle.getBackground() : 0L, (15695871 & 4096) != 0 ? caption.spanStyle.getTextDecoration() : null, (15695871 & Segment.SIZE) != 0 ? caption.spanStyle.getShadow() : null, (15695871 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? caption.spanStyle.getDrawStyle() : null, (15695871 & 32768) != 0 ? caption.paragraphStyle.getTextAlign() : TextAlign.INSTANCE.m23421a(), (15695871 & 65536) != 0 ? caption.paragraphStyle.getTextDirection() : 0, (15695871 & 131072) != 0 ? caption.paragraphStyle.getLineHeight() : 0L, (15695871 & 262144) != 0 ? caption.paragraphStyle.getTextIndent() : null, (15695871 & 524288) != 0 ? caption.platformStyle : null, (15695871 & ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) != 0 ? caption.paragraphStyle.getLineHeightStyle() : null, (15695871 & 2097152) != 0 ? caption.paragraphStyle.getLineBreak() : 0, (15695871 & 4194304) != 0 ? caption.paragraphStyle.getHyphens() : 0, (15695871 & 8388608) != 0 ? caption.paragraphStyle.getTextMotion() : null), function4, composer2, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m9857b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54);
                        }
                        composerMo14944y.mo14933n();
                        final ComposableLambda composableLambda = composableLambdaM16516e;
                        if (function4 == null) {
                            f3 = f13543c;
                        } else {
                            f3 = f13542b;
                        }
                        Modifier modifierM5474t = SizeKt.m5474t(SelectableKt.m6835a(modifier2, z2, mutableInteractionSource2, RippleKt.m9987f(false, 0.0f, jM9416j, composerMo14944y, ((i5 >> 18) & 896) | 6, 2), z5, Role.m21687h(Role.INSTANCE.m21700g()), function0), f3);
                        MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16913e(), false);
                        iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                        MutableInteractionSource mutableInteractionSource4 = mutableInteractionSource2;
                        CompositionLocalMap compositionLocalMapMo14923d = composerMo14944y.mo14923d();
                        Modifier modifierM16934e = ComposedModifierKt.m16934e(composerMo14944y, modifierM5474t);
                        ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                        Function2 function6 = function4;
                        function0M19969a = companion.m19969a();
                        Modifier modifier4 = modifier2;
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
                        int i19 = i5 >> 24;
                        m9841e(jM9416j, jM17826l, z2, ComposableLambdaKt.m16516e(670576792, true, new Function3<Float, Composer, Integer, Unit>() { // from class: androidx.compose.material.NavigationRailKt$NavigationRailItem$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(3);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9855b(float f4, Composer composer2, int i20) {
                                if ((i20 & 6) == 0) {
                                    i20 |= composer2.mo14939t(f4) ? 4 : 2;
                                }
                                if ((i20 & 19) == 18 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(670576792, i20, -1, "androidx.compose.material.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:248)");
                                }
                                if (z6) {
                                    f4 = 1.0f;
                                }
                                NavigationRailKt.m9840d(function2, composableLambda, f4, composer2, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                m9855b(((Number) obj).floatValue(), (Composer) obj2, ((Number) obj3).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, (i19 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i19 & 14) | 3072 | ((i5 << 6) & 896));
                        composerMo14944y.mo14926g();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        z7 = z5;
                        function5 = function6;
                        modifier3 = modifier4;
                        j5 = jM17826l;
                        mutableInteractionSource3 = mutableInteractionSource4;
                    } else {
                        composerMo14944y.mo14930k();
                        modifier3 = modifier;
                        function5 = function3;
                        jM9416j = j3;
                        z7 = z5;
                        j5 = jM17826l;
                        mutableInteractionSource3 = mutableInteractionSource;
                    }
                    z8 = z6;
                    j6 = j5;
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        final long j7 = jM9416j;
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.NavigationRailKt$NavigationRailItem$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9856b(Composer composer2, int i20) {
                                NavigationRailKt.m9839c(z2, function0, function2, modifier3, z7, function5, z8, mutableInteractionSource3, j7, j6, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9856b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= 24576;
                z5 = z3;
                i11 = 32 & i4;
                if (i11 != 0) {
                    i5 |= 196608;
                } else if ((i3 & 196608) == 0) {
                    if (composerMo14944y.mo14911N(function3)) {
                        i12 = 131072;
                    } else {
                        i12 = 65536;
                    }
                    i5 |= i12;
                }
                i13 = i4 & 64;
                if (i13 != 0) {
                    i5 |= 1572864;
                    z6 = z4;
                } else {
                    z6 = z4;
                    if ((i3 & 1572864) == 0) {
                        if (composerMo14944y.mo14938s(z6)) {
                            i14 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                        } else {
                            i14 = 524288;
                        }
                        i5 |= i14;
                    }
                }
                i15 = 128 & i4;
                if (i15 != 0) {
                    i5 |= 12582912;
                } else if ((i3 & 12582912) == 0) {
                    if (composerMo14944y.mo14935p(mutableInteractionSource)) {
                        i16 = 8388608;
                    } else {
                        i16 = 4194304;
                    }
                    i5 |= i16;
                }
                if ((i3 & 100663296) != 0) {
                    if ((i4 & 256) == 0) {
                        i18 = 33554432;
                    } else {
                        i18 = 33554432;
                    }
                    i5 |= i18;
                }
                if ((805306368 & i3) == 0) {
                    jM17826l = j4;
                    if ((i4 & 512) == 0) {
                        i17 = DriveFile.MODE_READ_ONLY;
                    } else {
                        i17 = DriveFile.MODE_READ_ONLY;
                    }
                    i5 |= i17;
                } else {
                    jM17826l = j4;
                }
                if ((306783379 & i5) == 306783378) {
                    composerMo14944y.mo14912O();
                    composableLambdaM16516e = null;
                    if ((i3 & 1) != 0) {
                        if (i7 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i9 != 0) {
                            z5 = true;
                        }
                        if (i11 != 0) {
                            function4 = null;
                        } else {
                            function4 = function3;
                        }
                        if (i13 != 0) {
                            z6 = true;
                        }
                        if (i15 != 0) {
                            mutableInteractionSource2 = null;
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                        if ((256 & i4) != 0) {
                            jM9416j = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9416j();
                            i5 &= -234881025;
                        } else {
                            jM9416j = j3;
                        }
                        if ((i4 & 512) != 0) {
                            i5 &= -1879048193;
                            jM17826l = Color.m17826l(((Color) composerMo14944y.mo14900C(ContentColorKt.m9483a())).getValue(), ContentAlpha.f12829a.m9480d(composerMo14944y, 6), 0.0f, 0.0f, 0.0f, 14, null);
                        }
                    } else {
                        if (i7 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i9 != 0) {
                            z5 = true;
                        }
                        if (i11 != 0) {
                            function4 = null;
                        } else {
                            function4 = function3;
                        }
                        if (i13 != 0) {
                            z6 = true;
                        }
                        if (i15 != 0) {
                            mutableInteractionSource2 = null;
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                        if ((256 & i4) != 0) {
                            jM9416j = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9416j();
                            i5 &= -234881025;
                        } else {
                            jM9416j = j3;
                        }
                        if ((i4 & 512) != 0) {
                            i5 &= -1879048193;
                            jM17826l = Color.m17826l(((Color) composerMo14944y.mo14900C(ContentColorKt.m9483a())).getValue(), ContentAlpha.f12829a.m9480d(composerMo14944y, 6), 0.0f, 0.0f, 0.0f, 14, null);
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1813548445, i5, -1, "androidx.compose.material.NavigationRailItem (NavigationRail.kt:212)");
                    }
                    if (function4 == null) {
                        composerMo14944y.mo14936q(1653256326);
                    } else {
                        composerMo14944y.mo14936q(1653256327);
                        composableLambdaM16516e = ComposableLambdaKt.m16516e(-180398615, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.NavigationRailKt$NavigationRailItem$styledLabel$1$1
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9857b(Composer composer2, int i110) {
                                if ((i110 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-180398615, i110, -1, "androidx.compose.material.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:215)");
                                }
                                TextStyle caption = MaterialTheme.f13391a.m9758c(composer2, 6).getCaption();
                                TextKt.m10465a(caption.m22422b((15695871 & 1) != 0 ? caption.spanStyle.m22277g() : 0L, (15695871 & 2) != 0 ? caption.spanStyle.getFontSize() : 0L, (15695871 & 4) != 0 ? caption.spanStyle.getFontWeight() : null, (15695871 & 8) != 0 ? caption.spanStyle.getFontStyle() : null, (15695871 & 16) != 0 ? caption.spanStyle.getFontSynthesis() : null, (15695871 & 32) != 0 ? caption.spanStyle.getFontFamily() : null, (15695871 & 64) != 0 ? caption.spanStyle.getFontFeatureSettings() : null, (15695871 & 128) != 0 ? caption.spanStyle.getLetterSpacing() : 0L, (15695871 & 256) != 0 ? caption.spanStyle.getBaselineShift() : null, (15695871 & 512) != 0 ? caption.spanStyle.getTextGeometricTransform() : null, (15695871 & 1024) != 0 ? caption.spanStyle.getLocaleList() : null, (15695871 & C13781a.f101803n) != 0 ? caption.spanStyle.getBackground() : 0L, (15695871 & 4096) != 0 ? caption.spanStyle.getTextDecoration() : null, (15695871 & Segment.SIZE) != 0 ? caption.spanStyle.getShadow() : null, (15695871 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? caption.spanStyle.getDrawStyle() : null, (15695871 & 32768) != 0 ? caption.paragraphStyle.getTextAlign() : TextAlign.INSTANCE.m23421a(), (15695871 & 65536) != 0 ? caption.paragraphStyle.getTextDirection() : 0, (15695871 & 131072) != 0 ? caption.paragraphStyle.getLineHeight() : 0L, (15695871 & 262144) != 0 ? caption.paragraphStyle.getTextIndent() : null, (15695871 & 524288) != 0 ? caption.platformStyle : null, (15695871 & ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) != 0 ? caption.paragraphStyle.getLineHeightStyle() : null, (15695871 & 2097152) != 0 ? caption.paragraphStyle.getLineBreak() : 0, (15695871 & 4194304) != 0 ? caption.paragraphStyle.getHyphens() : 0, (15695871 & 8388608) != 0 ? caption.paragraphStyle.getTextMotion() : null), function4, composer2, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9857b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54);
                    }
                    composerMo14944y.mo14933n();
                    final Function2 composableLambda2 = composableLambdaM16516e;
                    if (function4 == null) {
                        f3 = f13543c;
                    } else {
                        f3 = f13542b;
                    }
                    Modifier modifierM5474t2 = SizeKt.m5474t(SelectableKt.m6835a(modifier2, z2, mutableInteractionSource2, RippleKt.m9987f(false, 0.0f, jM9416j, composerMo14944y, ((i5 >> 18) & 896) | 6, 2), z5, Role.m21687h(Role.INSTANCE.m21700g()), function0), f3);
                    MeasurePolicy measurePolicyM5080h2 = BoxKt.m5080h(Alignment.INSTANCE.m16913e(), false);
                    iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                    MutableInteractionSource mutableInteractionSource5 = mutableInteractionSource2;
                    CompositionLocalMap compositionLocalMapMo14923d2 = composerMo14944y.mo14923d();
                    Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5474t2);
                    ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                    Function2 function7 = function4;
                    function0M19969a = companion2.m19969a();
                    Modifier modifier5 = modifier2;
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
                    int i110 = i5 >> 24;
                    m9841e(jM9416j, jM17826l, z2, ComposableLambdaKt.m16516e(670576792, true, new Function3<Float, Composer, Integer, Unit>() { // from class: androidx.compose.material.NavigationRailKt$NavigationRailItem$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(3);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9855b(float f4, Composer composer2, int i20) {
                            if ((i20 & 6) == 0) {
                                i20 |= composer2.mo14939t(f4) ? 4 : 2;
                            }
                            if ((i20 & 19) == 18 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(670576792, i20, -1, "androidx.compose.material.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:248)");
                            }
                            if (z6) {
                                f4 = 1.0f;
                            }
                            NavigationRailKt.m9840d(function2, composableLambda2, f4, composer2, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                            m9855b(((Number) obj).floatValue(), (Composer) obj2, ((Number) obj3).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, (i110 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i110 & 14) | 3072 | ((i5 << 6) & 896));
                    composerMo14944y.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    z7 = z5;
                    function5 = function7;
                    modifier3 = modifier5;
                    j5 = jM17826l;
                    mutableInteractionSource3 = mutableInteractionSource5;
                } else {
                    composerMo14944y.mo14912O();
                    composableLambdaM16516e = null;
                    if ((i3 & 1) != 0) {
                        if (i7 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i9 != 0) {
                            z5 = true;
                        }
                        if (i11 != 0) {
                            function4 = null;
                        } else {
                            function4 = function3;
                        }
                        if (i13 != 0) {
                            z6 = true;
                        }
                        if (i15 != 0) {
                            mutableInteractionSource2 = null;
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                        if ((256 & i4) != 0) {
                            jM9416j = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9416j();
                            i5 &= -234881025;
                        } else {
                            jM9416j = j3;
                        }
                        if ((i4 & 512) != 0) {
                            i5 &= -1879048193;
                            jM17826l = Color.m17826l(((Color) composerMo14944y.mo14900C(ContentColorKt.m9483a())).getValue(), ContentAlpha.f12829a.m9480d(composerMo14944y, 6), 0.0f, 0.0f, 0.0f, 14, null);
                        }
                    } else {
                        if (i7 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i9 != 0) {
                            z5 = true;
                        }
                        if (i11 != 0) {
                            function4 = null;
                        } else {
                            function4 = function3;
                        }
                        if (i13 != 0) {
                            z6 = true;
                        }
                        if (i15 != 0) {
                            mutableInteractionSource2 = null;
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                        if ((256 & i4) != 0) {
                            jM9416j = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9416j();
                            i5 &= -234881025;
                        } else {
                            jM9416j = j3;
                        }
                        if ((i4 & 512) != 0) {
                            i5 &= -1879048193;
                            jM17826l = Color.m17826l(((Color) composerMo14944y.mo14900C(ContentColorKt.m9483a())).getValue(), ContentAlpha.f12829a.m9480d(composerMo14944y, 6), 0.0f, 0.0f, 0.0f, 14, null);
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1813548445, i5, -1, "androidx.compose.material.NavigationRailItem (NavigationRail.kt:212)");
                    }
                    if (function4 == null) {
                        composerMo14944y.mo14936q(1653256326);
                    } else {
                        composerMo14944y.mo14936q(1653256327);
                        composableLambdaM16516e = ComposableLambdaKt.m16516e(-180398615, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.NavigationRailKt$NavigationRailItem$styledLabel$1$1
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9857b(Composer composer2, int i111) {
                                if ((i111 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-180398615, i111, -1, "androidx.compose.material.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:215)");
                                }
                                TextStyle caption = MaterialTheme.f13391a.m9758c(composer2, 6).getCaption();
                                TextKt.m10465a(caption.m22422b((15695871 & 1) != 0 ? caption.spanStyle.m22277g() : 0L, (15695871 & 2) != 0 ? caption.spanStyle.getFontSize() : 0L, (15695871 & 4) != 0 ? caption.spanStyle.getFontWeight() : null, (15695871 & 8) != 0 ? caption.spanStyle.getFontStyle() : null, (15695871 & 16) != 0 ? caption.spanStyle.getFontSynthesis() : null, (15695871 & 32) != 0 ? caption.spanStyle.getFontFamily() : null, (15695871 & 64) != 0 ? caption.spanStyle.getFontFeatureSettings() : null, (15695871 & 128) != 0 ? caption.spanStyle.getLetterSpacing() : 0L, (15695871 & 256) != 0 ? caption.spanStyle.getBaselineShift() : null, (15695871 & 512) != 0 ? caption.spanStyle.getTextGeometricTransform() : null, (15695871 & 1024) != 0 ? caption.spanStyle.getLocaleList() : null, (15695871 & C13781a.f101803n) != 0 ? caption.spanStyle.getBackground() : 0L, (15695871 & 4096) != 0 ? caption.spanStyle.getTextDecoration() : null, (15695871 & Segment.SIZE) != 0 ? caption.spanStyle.getShadow() : null, (15695871 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? caption.spanStyle.getDrawStyle() : null, (15695871 & 32768) != 0 ? caption.paragraphStyle.getTextAlign() : TextAlign.INSTANCE.m23421a(), (15695871 & 65536) != 0 ? caption.paragraphStyle.getTextDirection() : 0, (15695871 & 131072) != 0 ? caption.paragraphStyle.getLineHeight() : 0L, (15695871 & 262144) != 0 ? caption.paragraphStyle.getTextIndent() : null, (15695871 & 524288) != 0 ? caption.platformStyle : null, (15695871 & ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) != 0 ? caption.paragraphStyle.getLineHeightStyle() : null, (15695871 & 2097152) != 0 ? caption.paragraphStyle.getLineBreak() : 0, (15695871 & 4194304) != 0 ? caption.paragraphStyle.getHyphens() : 0, (15695871 & 8388608) != 0 ? caption.paragraphStyle.getTextMotion() : null), function4, composer2, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9857b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54);
                    }
                    composerMo14944y.mo14933n();
                    final Function2 composableLambda3 = composableLambdaM16516e;
                    if (function4 == null) {
                        f3 = f13543c;
                    } else {
                        f3 = f13542b;
                    }
                    Modifier modifierM5474t3 = SizeKt.m5474t(SelectableKt.m6835a(modifier2, z2, mutableInteractionSource2, RippleKt.m9987f(false, 0.0f, jM9416j, composerMo14944y, ((i5 >> 18) & 896) | 6, 2), z5, Role.m21687h(Role.INSTANCE.m21700g()), function0), f3);
                    MeasurePolicy measurePolicyM5080h3 = BoxKt.m5080h(Alignment.INSTANCE.m16913e(), false);
                    iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                    MutableInteractionSource mutableInteractionSource6 = mutableInteractionSource2;
                    CompositionLocalMap compositionLocalMapMo14923d3 = composerMo14944y.mo14923d();
                    Modifier modifierM16934e3 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5474t3);
                    ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
                    Function2 function8 = function4;
                    function0M19969a = companion3.m19969a();
                    Modifier modifier6 = modifier2;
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
                    int i111 = i5 >> 24;
                    m9841e(jM9416j, jM17826l, z2, ComposableLambdaKt.m16516e(670576792, true, new Function3<Float, Composer, Integer, Unit>() { // from class: androidx.compose.material.NavigationRailKt$NavigationRailItem$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(3);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9855b(float f4, Composer composer2, int i20) {
                            if ((i20 & 6) == 0) {
                                i20 |= composer2.mo14939t(f4) ? 4 : 2;
                            }
                            if ((i20 & 19) == 18 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(670576792, i20, -1, "androidx.compose.material.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:248)");
                            }
                            if (z6) {
                                f4 = 1.0f;
                            }
                            NavigationRailKt.m9840d(function2, composableLambda3, f4, composer2, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                            m9855b(((Number) obj).floatValue(), (Composer) obj2, ((Number) obj3).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, (i111 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i111 & 14) | 3072 | ((i5 << 6) & 896));
                    composerMo14944y.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    z7 = z5;
                    function5 = function8;
                    modifier3 = modifier6;
                    j5 = jM17826l;
                    mutableInteractionSource3 = mutableInteractionSource6;
                }
                z8 = z6;
                j6 = j5;
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final long j8 = jM9416j;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.NavigationRailKt$NavigationRailItem$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9856b(Composer composer2, int i20) {
                            NavigationRailKt.m9839c(z2, function0, function2, modifier3, z7, function5, z8, mutableInteractionSource3, j8, j6, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9856b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 3072;
            i9 = 16 & i4;
            if (i9 != 0) {
                if ((i3 & 24576) == 0) {
                    z5 = z3;
                    if (composerMo14944y.mo14938s(z5)) {
                        i10 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i10 = Segment.SIZE;
                    }
                    i5 |= i10;
                }
                i11 = 32 & i4;
                if (i11 != 0) {
                    i5 |= 196608;
                } else if ((i3 & 196608) == 0) {
                    if (composerMo14944y.mo14911N(function3)) {
                        i12 = 131072;
                    } else {
                        i12 = 65536;
                    }
                    i5 |= i12;
                }
                i13 = i4 & 64;
                if (i13 != 0) {
                    i5 |= 1572864;
                    z6 = z4;
                } else {
                    z6 = z4;
                    if ((i3 & 1572864) == 0) {
                        if (composerMo14944y.mo14938s(z6)) {
                            i14 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                        } else {
                            i14 = 524288;
                        }
                        i5 |= i14;
                    }
                }
                i15 = 128 & i4;
                if (i15 != 0) {
                    i5 |= 12582912;
                } else if ((i3 & 12582912) == 0) {
                    if (composerMo14944y.mo14935p(mutableInteractionSource)) {
                        i16 = 8388608;
                    } else {
                        i16 = 4194304;
                    }
                    i5 |= i16;
                }
                if ((i3 & 100663296) != 0) {
                    if ((i4 & 256) == 0) {
                        i18 = 33554432;
                    } else {
                        i18 = 33554432;
                    }
                    i5 |= i18;
                }
                if ((805306368 & i3) == 0) {
                    jM17826l = j4;
                    if ((i4 & 512) == 0) {
                        i17 = DriveFile.MODE_READ_ONLY;
                    } else {
                        i17 = DriveFile.MODE_READ_ONLY;
                    }
                    i5 |= i17;
                } else {
                    jM17826l = j4;
                }
                if ((306783379 & i5) == 306783378) {
                    composerMo14944y.mo14912O();
                    composableLambdaM16516e = null;
                    if ((i3 & 1) != 0) {
                        if (i7 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i9 != 0) {
                            z5 = true;
                        }
                        if (i11 != 0) {
                            function4 = null;
                        } else {
                            function4 = function3;
                        }
                        if (i13 != 0) {
                            z6 = true;
                        }
                        if (i15 != 0) {
                            mutableInteractionSource2 = null;
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                        if ((256 & i4) != 0) {
                            jM9416j = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9416j();
                            i5 &= -234881025;
                        } else {
                            jM9416j = j3;
                        }
                        if ((i4 & 512) != 0) {
                            i5 &= -1879048193;
                            jM17826l = Color.m17826l(((Color) composerMo14944y.mo14900C(ContentColorKt.m9483a())).getValue(), ContentAlpha.f12829a.m9480d(composerMo14944y, 6), 0.0f, 0.0f, 0.0f, 14, null);
                        }
                    } else {
                        if (i7 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i9 != 0) {
                            z5 = true;
                        }
                        if (i11 != 0) {
                            function4 = null;
                        } else {
                            function4 = function3;
                        }
                        if (i13 != 0) {
                            z6 = true;
                        }
                        if (i15 != 0) {
                            mutableInteractionSource2 = null;
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                        if ((256 & i4) != 0) {
                            jM9416j = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9416j();
                            i5 &= -234881025;
                        } else {
                            jM9416j = j3;
                        }
                        if ((i4 & 512) != 0) {
                            i5 &= -1879048193;
                            jM17826l = Color.m17826l(((Color) composerMo14944y.mo14900C(ContentColorKt.m9483a())).getValue(), ContentAlpha.f12829a.m9480d(composerMo14944y, 6), 0.0f, 0.0f, 0.0f, 14, null);
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1813548445, i5, -1, "androidx.compose.material.NavigationRailItem (NavigationRail.kt:212)");
                    }
                    if (function4 == null) {
                        composerMo14944y.mo14936q(1653256326);
                    } else {
                        composerMo14944y.mo14936q(1653256327);
                        composableLambdaM16516e = ComposableLambdaKt.m16516e(-180398615, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.NavigationRailKt$NavigationRailItem$styledLabel$1$1
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9857b(Composer composer2, int i112) {
                                if ((i112 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-180398615, i112, -1, "androidx.compose.material.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:215)");
                                }
                                TextStyle caption = MaterialTheme.f13391a.m9758c(composer2, 6).getCaption();
                                TextKt.m10465a(caption.m22422b((15695871 & 1) != 0 ? caption.spanStyle.m22277g() : 0L, (15695871 & 2) != 0 ? caption.spanStyle.getFontSize() : 0L, (15695871 & 4) != 0 ? caption.spanStyle.getFontWeight() : null, (15695871 & 8) != 0 ? caption.spanStyle.getFontStyle() : null, (15695871 & 16) != 0 ? caption.spanStyle.getFontSynthesis() : null, (15695871 & 32) != 0 ? caption.spanStyle.getFontFamily() : null, (15695871 & 64) != 0 ? caption.spanStyle.getFontFeatureSettings() : null, (15695871 & 128) != 0 ? caption.spanStyle.getLetterSpacing() : 0L, (15695871 & 256) != 0 ? caption.spanStyle.getBaselineShift() : null, (15695871 & 512) != 0 ? caption.spanStyle.getTextGeometricTransform() : null, (15695871 & 1024) != 0 ? caption.spanStyle.getLocaleList() : null, (15695871 & C13781a.f101803n) != 0 ? caption.spanStyle.getBackground() : 0L, (15695871 & 4096) != 0 ? caption.spanStyle.getTextDecoration() : null, (15695871 & Segment.SIZE) != 0 ? caption.spanStyle.getShadow() : null, (15695871 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? caption.spanStyle.getDrawStyle() : null, (15695871 & 32768) != 0 ? caption.paragraphStyle.getTextAlign() : TextAlign.INSTANCE.m23421a(), (15695871 & 65536) != 0 ? caption.paragraphStyle.getTextDirection() : 0, (15695871 & 131072) != 0 ? caption.paragraphStyle.getLineHeight() : 0L, (15695871 & 262144) != 0 ? caption.paragraphStyle.getTextIndent() : null, (15695871 & 524288) != 0 ? caption.platformStyle : null, (15695871 & ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) != 0 ? caption.paragraphStyle.getLineHeightStyle() : null, (15695871 & 2097152) != 0 ? caption.paragraphStyle.getLineBreak() : 0, (15695871 & 4194304) != 0 ? caption.paragraphStyle.getHyphens() : 0, (15695871 & 8388608) != 0 ? caption.paragraphStyle.getTextMotion() : null), function4, composer2, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9857b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54);
                    }
                    composerMo14944y.mo14933n();
                    final Function2 composableLambda4 = composableLambdaM16516e;
                    if (function4 == null) {
                        f3 = f13543c;
                    } else {
                        f3 = f13542b;
                    }
                    Modifier modifierM5474t4 = SizeKt.m5474t(SelectableKt.m6835a(modifier2, z2, mutableInteractionSource2, RippleKt.m9987f(false, 0.0f, jM9416j, composerMo14944y, ((i5 >> 18) & 896) | 6, 2), z5, Role.m21687h(Role.INSTANCE.m21700g()), function0), f3);
                    MeasurePolicy measurePolicyM5080h4 = BoxKt.m5080h(Alignment.INSTANCE.m16913e(), false);
                    iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                    MutableInteractionSource mutableInteractionSource7 = mutableInteractionSource2;
                    CompositionLocalMap compositionLocalMapMo14923d4 = composerMo14944y.mo14923d();
                    Modifier modifierM16934e4 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5474t4);
                    ComposeUiNode.Companion companion4 = ComposeUiNode.INSTANCE;
                    Function2 function9 = function4;
                    function0M19969a = companion4.m19969a();
                    Modifier modifier7 = modifier2;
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
                    int i112 = i5 >> 24;
                    m9841e(jM9416j, jM17826l, z2, ComposableLambdaKt.m16516e(670576792, true, new Function3<Float, Composer, Integer, Unit>() { // from class: androidx.compose.material.NavigationRailKt$NavigationRailItem$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(3);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9855b(float f4, Composer composer2, int i20) {
                            if ((i20 & 6) == 0) {
                                i20 |= composer2.mo14939t(f4) ? 4 : 2;
                            }
                            if ((i20 & 19) == 18 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(670576792, i20, -1, "androidx.compose.material.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:248)");
                            }
                            if (z6) {
                                f4 = 1.0f;
                            }
                            NavigationRailKt.m9840d(function2, composableLambda4, f4, composer2, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                            m9855b(((Number) obj).floatValue(), (Composer) obj2, ((Number) obj3).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, (i112 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i112 & 14) | 3072 | ((i5 << 6) & 896));
                    composerMo14944y.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    z7 = z5;
                    function5 = function9;
                    modifier3 = modifier7;
                    j5 = jM17826l;
                    mutableInteractionSource3 = mutableInteractionSource7;
                } else {
                    composerMo14944y.mo14912O();
                    composableLambdaM16516e = null;
                    if ((i3 & 1) != 0) {
                        if (i7 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i9 != 0) {
                            z5 = true;
                        }
                        if (i11 != 0) {
                            function4 = null;
                        } else {
                            function4 = function3;
                        }
                        if (i13 != 0) {
                            z6 = true;
                        }
                        if (i15 != 0) {
                            mutableInteractionSource2 = null;
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                        if ((256 & i4) != 0) {
                            jM9416j = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9416j();
                            i5 &= -234881025;
                        } else {
                            jM9416j = j3;
                        }
                        if ((i4 & 512) != 0) {
                            i5 &= -1879048193;
                            jM17826l = Color.m17826l(((Color) composerMo14944y.mo14900C(ContentColorKt.m9483a())).getValue(), ContentAlpha.f12829a.m9480d(composerMo14944y, 6), 0.0f, 0.0f, 0.0f, 14, null);
                        }
                    } else {
                        if (i7 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i9 != 0) {
                            z5 = true;
                        }
                        if (i11 != 0) {
                            function4 = null;
                        } else {
                            function4 = function3;
                        }
                        if (i13 != 0) {
                            z6 = true;
                        }
                        if (i15 != 0) {
                            mutableInteractionSource2 = null;
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                        if ((256 & i4) != 0) {
                            jM9416j = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9416j();
                            i5 &= -234881025;
                        } else {
                            jM9416j = j3;
                        }
                        if ((i4 & 512) != 0) {
                            i5 &= -1879048193;
                            jM17826l = Color.m17826l(((Color) composerMo14944y.mo14900C(ContentColorKt.m9483a())).getValue(), ContentAlpha.f12829a.m9480d(composerMo14944y, 6), 0.0f, 0.0f, 0.0f, 14, null);
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1813548445, i5, -1, "androidx.compose.material.NavigationRailItem (NavigationRail.kt:212)");
                    }
                    if (function4 == null) {
                        composerMo14944y.mo14936q(1653256326);
                    } else {
                        composerMo14944y.mo14936q(1653256327);
                        composableLambdaM16516e = ComposableLambdaKt.m16516e(-180398615, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.NavigationRailKt$NavigationRailItem$styledLabel$1$1
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9857b(Composer composer2, int i113) {
                                if ((i113 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-180398615, i113, -1, "androidx.compose.material.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:215)");
                                }
                                TextStyle caption = MaterialTheme.f13391a.m9758c(composer2, 6).getCaption();
                                TextKt.m10465a(caption.m22422b((15695871 & 1) != 0 ? caption.spanStyle.m22277g() : 0L, (15695871 & 2) != 0 ? caption.spanStyle.getFontSize() : 0L, (15695871 & 4) != 0 ? caption.spanStyle.getFontWeight() : null, (15695871 & 8) != 0 ? caption.spanStyle.getFontStyle() : null, (15695871 & 16) != 0 ? caption.spanStyle.getFontSynthesis() : null, (15695871 & 32) != 0 ? caption.spanStyle.getFontFamily() : null, (15695871 & 64) != 0 ? caption.spanStyle.getFontFeatureSettings() : null, (15695871 & 128) != 0 ? caption.spanStyle.getLetterSpacing() : 0L, (15695871 & 256) != 0 ? caption.spanStyle.getBaselineShift() : null, (15695871 & 512) != 0 ? caption.spanStyle.getTextGeometricTransform() : null, (15695871 & 1024) != 0 ? caption.spanStyle.getLocaleList() : null, (15695871 & C13781a.f101803n) != 0 ? caption.spanStyle.getBackground() : 0L, (15695871 & 4096) != 0 ? caption.spanStyle.getTextDecoration() : null, (15695871 & Segment.SIZE) != 0 ? caption.spanStyle.getShadow() : null, (15695871 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? caption.spanStyle.getDrawStyle() : null, (15695871 & 32768) != 0 ? caption.paragraphStyle.getTextAlign() : TextAlign.INSTANCE.m23421a(), (15695871 & 65536) != 0 ? caption.paragraphStyle.getTextDirection() : 0, (15695871 & 131072) != 0 ? caption.paragraphStyle.getLineHeight() : 0L, (15695871 & 262144) != 0 ? caption.paragraphStyle.getTextIndent() : null, (15695871 & 524288) != 0 ? caption.platformStyle : null, (15695871 & ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) != 0 ? caption.paragraphStyle.getLineHeightStyle() : null, (15695871 & 2097152) != 0 ? caption.paragraphStyle.getLineBreak() : 0, (15695871 & 4194304) != 0 ? caption.paragraphStyle.getHyphens() : 0, (15695871 & 8388608) != 0 ? caption.paragraphStyle.getTextMotion() : null), function4, composer2, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9857b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54);
                    }
                    composerMo14944y.mo14933n();
                    final Function2 composableLambda5 = composableLambdaM16516e;
                    if (function4 == null) {
                        f3 = f13543c;
                    } else {
                        f3 = f13542b;
                    }
                    Modifier modifierM5474t5 = SizeKt.m5474t(SelectableKt.m6835a(modifier2, z2, mutableInteractionSource2, RippleKt.m9987f(false, 0.0f, jM9416j, composerMo14944y, ((i5 >> 18) & 896) | 6, 2), z5, Role.m21687h(Role.INSTANCE.m21700g()), function0), f3);
                    MeasurePolicy measurePolicyM5080h5 = BoxKt.m5080h(Alignment.INSTANCE.m16913e(), false);
                    iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                    MutableInteractionSource mutableInteractionSource8 = mutableInteractionSource2;
                    CompositionLocalMap compositionLocalMapMo14923d5 = composerMo14944y.mo14923d();
                    Modifier modifierM16934e5 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5474t5);
                    ComposeUiNode.Companion companion5 = ComposeUiNode.INSTANCE;
                    Function2 function10 = function4;
                    function0M19969a = companion5.m19969a();
                    Modifier modifier8 = modifier2;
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
                    int i113 = i5 >> 24;
                    m9841e(jM9416j, jM17826l, z2, ComposableLambdaKt.m16516e(670576792, true, new Function3<Float, Composer, Integer, Unit>() { // from class: androidx.compose.material.NavigationRailKt$NavigationRailItem$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(3);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9855b(float f4, Composer composer2, int i20) {
                            if ((i20 & 6) == 0) {
                                i20 |= composer2.mo14939t(f4) ? 4 : 2;
                            }
                            if ((i20 & 19) == 18 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(670576792, i20, -1, "androidx.compose.material.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:248)");
                            }
                            if (z6) {
                                f4 = 1.0f;
                            }
                            NavigationRailKt.m9840d(function2, composableLambda5, f4, composer2, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                            m9855b(((Number) obj).floatValue(), (Composer) obj2, ((Number) obj3).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, (i113 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i113 & 14) | 3072 | ((i5 << 6) & 896));
                    composerMo14944y.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    z7 = z5;
                    function5 = function10;
                    modifier3 = modifier8;
                    j5 = jM17826l;
                    mutableInteractionSource3 = mutableInteractionSource8;
                }
                z8 = z6;
                j6 = j5;
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final long j9 = jM9416j;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.NavigationRailKt$NavigationRailItem$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9856b(Composer composer2, int i20) {
                            NavigationRailKt.m9839c(z2, function0, function2, modifier3, z7, function5, z8, mutableInteractionSource3, j9, j6, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9856b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 24576;
            z5 = z3;
            i11 = 32 & i4;
            if (i11 != 0) {
                i5 |= 196608;
            } else if ((i3 & 196608) == 0) {
                if (composerMo14944y.mo14911N(function3)) {
                    i12 = 131072;
                } else {
                    i12 = 65536;
                }
                i5 |= i12;
            }
            i13 = i4 & 64;
            if (i13 != 0) {
                i5 |= 1572864;
                z6 = z4;
            } else {
                z6 = z4;
                if ((i3 & 1572864) == 0) {
                    if (composerMo14944y.mo14938s(z6)) {
                        i14 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i14 = 524288;
                    }
                    i5 |= i14;
                }
            }
            i15 = 128 & i4;
            if (i15 != 0) {
                i5 |= 12582912;
            } else if ((i3 & 12582912) == 0) {
                if (composerMo14944y.mo14935p(mutableInteractionSource)) {
                    i16 = 8388608;
                } else {
                    i16 = 4194304;
                }
                i5 |= i16;
            }
            if ((i3 & 100663296) != 0) {
                if ((i4 & 256) == 0) {
                    i18 = 33554432;
                } else {
                    i18 = 33554432;
                }
                i5 |= i18;
            }
            if ((805306368 & i3) == 0) {
                jM17826l = j4;
                if ((i4 & 512) == 0) {
                    i17 = DriveFile.MODE_READ_ONLY;
                } else {
                    i17 = DriveFile.MODE_READ_ONLY;
                }
                i5 |= i17;
            } else {
                jM17826l = j4;
            }
            if ((306783379 & i5) == 306783378) {
                composerMo14944y.mo14912O();
                composableLambdaM16516e = null;
                if ((i3 & 1) != 0) {
                    if (i7 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i9 != 0) {
                        z5 = true;
                    }
                    if (i11 != 0) {
                        function4 = null;
                    } else {
                        function4 = function3;
                    }
                    if (i13 != 0) {
                        z6 = true;
                    }
                    if (i15 != 0) {
                        mutableInteractionSource2 = null;
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                    if ((256 & i4) != 0) {
                        jM9416j = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9416j();
                        i5 &= -234881025;
                    } else {
                        jM9416j = j3;
                    }
                    if ((i4 & 512) != 0) {
                        i5 &= -1879048193;
                        jM17826l = Color.m17826l(((Color) composerMo14944y.mo14900C(ContentColorKt.m9483a())).getValue(), ContentAlpha.f12829a.m9480d(composerMo14944y, 6), 0.0f, 0.0f, 0.0f, 14, null);
                    }
                } else {
                    if (i7 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i9 != 0) {
                        z5 = true;
                    }
                    if (i11 != 0) {
                        function4 = null;
                    } else {
                        function4 = function3;
                    }
                    if (i13 != 0) {
                        z6 = true;
                    }
                    if (i15 != 0) {
                        mutableInteractionSource2 = null;
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                    if ((256 & i4) != 0) {
                        jM9416j = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9416j();
                        i5 &= -234881025;
                    } else {
                        jM9416j = j3;
                    }
                    if ((i4 & 512) != 0) {
                        i5 &= -1879048193;
                        jM17826l = Color.m17826l(((Color) composerMo14944y.mo14900C(ContentColorKt.m9483a())).getValue(), ContentAlpha.f12829a.m9480d(composerMo14944y, 6), 0.0f, 0.0f, 0.0f, 14, null);
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1813548445, i5, -1, "androidx.compose.material.NavigationRailItem (NavigationRail.kt:212)");
                }
                if (function4 == null) {
                    composerMo14944y.mo14936q(1653256326);
                } else {
                    composerMo14944y.mo14936q(1653256327);
                    composableLambdaM16516e = ComposableLambdaKt.m16516e(-180398615, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.NavigationRailKt$NavigationRailItem$styledLabel$1$1
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9857b(Composer composer2, int i114) {
                            if ((i114 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-180398615, i114, -1, "androidx.compose.material.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:215)");
                            }
                            TextStyle caption = MaterialTheme.f13391a.m9758c(composer2, 6).getCaption();
                            TextKt.m10465a(caption.m22422b((15695871 & 1) != 0 ? caption.spanStyle.m22277g() : 0L, (15695871 & 2) != 0 ? caption.spanStyle.getFontSize() : 0L, (15695871 & 4) != 0 ? caption.spanStyle.getFontWeight() : null, (15695871 & 8) != 0 ? caption.spanStyle.getFontStyle() : null, (15695871 & 16) != 0 ? caption.spanStyle.getFontSynthesis() : null, (15695871 & 32) != 0 ? caption.spanStyle.getFontFamily() : null, (15695871 & 64) != 0 ? caption.spanStyle.getFontFeatureSettings() : null, (15695871 & 128) != 0 ? caption.spanStyle.getLetterSpacing() : 0L, (15695871 & 256) != 0 ? caption.spanStyle.getBaselineShift() : null, (15695871 & 512) != 0 ? caption.spanStyle.getTextGeometricTransform() : null, (15695871 & 1024) != 0 ? caption.spanStyle.getLocaleList() : null, (15695871 & C13781a.f101803n) != 0 ? caption.spanStyle.getBackground() : 0L, (15695871 & 4096) != 0 ? caption.spanStyle.getTextDecoration() : null, (15695871 & Segment.SIZE) != 0 ? caption.spanStyle.getShadow() : null, (15695871 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? caption.spanStyle.getDrawStyle() : null, (15695871 & 32768) != 0 ? caption.paragraphStyle.getTextAlign() : TextAlign.INSTANCE.m23421a(), (15695871 & 65536) != 0 ? caption.paragraphStyle.getTextDirection() : 0, (15695871 & 131072) != 0 ? caption.paragraphStyle.getLineHeight() : 0L, (15695871 & 262144) != 0 ? caption.paragraphStyle.getTextIndent() : null, (15695871 & 524288) != 0 ? caption.platformStyle : null, (15695871 & ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) != 0 ? caption.paragraphStyle.getLineHeightStyle() : null, (15695871 & 2097152) != 0 ? caption.paragraphStyle.getLineBreak() : 0, (15695871 & 4194304) != 0 ? caption.paragraphStyle.getHyphens() : 0, (15695871 & 8388608) != 0 ? caption.paragraphStyle.getTextMotion() : null), function4, composer2, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9857b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54);
                }
                composerMo14944y.mo14933n();
                final Function2 composableLambda6 = composableLambdaM16516e;
                if (function4 == null) {
                    f3 = f13543c;
                } else {
                    f3 = f13542b;
                }
                Modifier modifierM5474t6 = SizeKt.m5474t(SelectableKt.m6835a(modifier2, z2, mutableInteractionSource2, RippleKt.m9987f(false, 0.0f, jM9416j, composerMo14944y, ((i5 >> 18) & 896) | 6, 2), z5, Role.m21687h(Role.INSTANCE.m21700g()), function0), f3);
                MeasurePolicy measurePolicyM5080h6 = BoxKt.m5080h(Alignment.INSTANCE.m16913e(), false);
                iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                MutableInteractionSource mutableInteractionSource9 = mutableInteractionSource2;
                CompositionLocalMap compositionLocalMapMo14923d6 = composerMo14944y.mo14923d();
                Modifier modifierM16934e6 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5474t6);
                ComposeUiNode.Companion companion6 = ComposeUiNode.INSTANCE;
                Function2 function11 = function4;
                function0M19969a = companion6.m19969a();
                Modifier modifier9 = modifier2;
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
                int i114 = i5 >> 24;
                m9841e(jM9416j, jM17826l, z2, ComposableLambdaKt.m16516e(670576792, true, new Function3<Float, Composer, Integer, Unit>() { // from class: androidx.compose.material.NavigationRailKt$NavigationRailItem$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(3);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9855b(float f4, Composer composer2, int i20) {
                        if ((i20 & 6) == 0) {
                            i20 |= composer2.mo14939t(f4) ? 4 : 2;
                        }
                        if ((i20 & 19) == 18 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(670576792, i20, -1, "androidx.compose.material.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:248)");
                        }
                        if (z6) {
                            f4 = 1.0f;
                        }
                        NavigationRailKt.m9840d(function2, composableLambda6, f4, composer2, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                        m9855b(((Number) obj).floatValue(), (Composer) obj2, ((Number) obj3).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, (i114 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i114 & 14) | 3072 | ((i5 << 6) & 896));
                composerMo14944y.mo14926g();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                z7 = z5;
                function5 = function11;
                modifier3 = modifier9;
                j5 = jM17826l;
                mutableInteractionSource3 = mutableInteractionSource9;
            } else {
                composerMo14944y.mo14912O();
                composableLambdaM16516e = null;
                if ((i3 & 1) != 0) {
                    if (i7 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i9 != 0) {
                        z5 = true;
                    }
                    if (i11 != 0) {
                        function4 = null;
                    } else {
                        function4 = function3;
                    }
                    if (i13 != 0) {
                        z6 = true;
                    }
                    if (i15 != 0) {
                        mutableInteractionSource2 = null;
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                    if ((256 & i4) != 0) {
                        jM9416j = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9416j();
                        i5 &= -234881025;
                    } else {
                        jM9416j = j3;
                    }
                    if ((i4 & 512) != 0) {
                        i5 &= -1879048193;
                        jM17826l = Color.m17826l(((Color) composerMo14944y.mo14900C(ContentColorKt.m9483a())).getValue(), ContentAlpha.f12829a.m9480d(composerMo14944y, 6), 0.0f, 0.0f, 0.0f, 14, null);
                    }
                } else {
                    if (i7 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i9 != 0) {
                        z5 = true;
                    }
                    if (i11 != 0) {
                        function4 = null;
                    } else {
                        function4 = function3;
                    }
                    if (i13 != 0) {
                        z6 = true;
                    }
                    if (i15 != 0) {
                        mutableInteractionSource2 = null;
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                    if ((256 & i4) != 0) {
                        jM9416j = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9416j();
                        i5 &= -234881025;
                    } else {
                        jM9416j = j3;
                    }
                    if ((i4 & 512) != 0) {
                        i5 &= -1879048193;
                        jM17826l = Color.m17826l(((Color) composerMo14944y.mo14900C(ContentColorKt.m9483a())).getValue(), ContentAlpha.f12829a.m9480d(composerMo14944y, 6), 0.0f, 0.0f, 0.0f, 14, null);
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1813548445, i5, -1, "androidx.compose.material.NavigationRailItem (NavigationRail.kt:212)");
                }
                if (function4 == null) {
                    composerMo14944y.mo14936q(1653256326);
                } else {
                    composerMo14944y.mo14936q(1653256327);
                    composableLambdaM16516e = ComposableLambdaKt.m16516e(-180398615, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.NavigationRailKt$NavigationRailItem$styledLabel$1$1
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9857b(Composer composer2, int i115) {
                            if ((i115 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-180398615, i115, -1, "androidx.compose.material.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:215)");
                            }
                            TextStyle caption = MaterialTheme.f13391a.m9758c(composer2, 6).getCaption();
                            TextKt.m10465a(caption.m22422b((15695871 & 1) != 0 ? caption.spanStyle.m22277g() : 0L, (15695871 & 2) != 0 ? caption.spanStyle.getFontSize() : 0L, (15695871 & 4) != 0 ? caption.spanStyle.getFontWeight() : null, (15695871 & 8) != 0 ? caption.spanStyle.getFontStyle() : null, (15695871 & 16) != 0 ? caption.spanStyle.getFontSynthesis() : null, (15695871 & 32) != 0 ? caption.spanStyle.getFontFamily() : null, (15695871 & 64) != 0 ? caption.spanStyle.getFontFeatureSettings() : null, (15695871 & 128) != 0 ? caption.spanStyle.getLetterSpacing() : 0L, (15695871 & 256) != 0 ? caption.spanStyle.getBaselineShift() : null, (15695871 & 512) != 0 ? caption.spanStyle.getTextGeometricTransform() : null, (15695871 & 1024) != 0 ? caption.spanStyle.getLocaleList() : null, (15695871 & C13781a.f101803n) != 0 ? caption.spanStyle.getBackground() : 0L, (15695871 & 4096) != 0 ? caption.spanStyle.getTextDecoration() : null, (15695871 & Segment.SIZE) != 0 ? caption.spanStyle.getShadow() : null, (15695871 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? caption.spanStyle.getDrawStyle() : null, (15695871 & 32768) != 0 ? caption.paragraphStyle.getTextAlign() : TextAlign.INSTANCE.m23421a(), (15695871 & 65536) != 0 ? caption.paragraphStyle.getTextDirection() : 0, (15695871 & 131072) != 0 ? caption.paragraphStyle.getLineHeight() : 0L, (15695871 & 262144) != 0 ? caption.paragraphStyle.getTextIndent() : null, (15695871 & 524288) != 0 ? caption.platformStyle : null, (15695871 & ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) != 0 ? caption.paragraphStyle.getLineHeightStyle() : null, (15695871 & 2097152) != 0 ? caption.paragraphStyle.getLineBreak() : 0, (15695871 & 4194304) != 0 ? caption.paragraphStyle.getHyphens() : 0, (15695871 & 8388608) != 0 ? caption.paragraphStyle.getTextMotion() : null), function4, composer2, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9857b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54);
                }
                composerMo14944y.mo14933n();
                final Function2 composableLambda7 = composableLambdaM16516e;
                if (function4 == null) {
                    f3 = f13543c;
                } else {
                    f3 = f13542b;
                }
                Modifier modifierM5474t7 = SizeKt.m5474t(SelectableKt.m6835a(modifier2, z2, mutableInteractionSource2, RippleKt.m9987f(false, 0.0f, jM9416j, composerMo14944y, ((i5 >> 18) & 896) | 6, 2), z5, Role.m21687h(Role.INSTANCE.m21700g()), function0), f3);
                MeasurePolicy measurePolicyM5080h7 = BoxKt.m5080h(Alignment.INSTANCE.m16913e(), false);
                iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                MutableInteractionSource mutableInteractionSource10 = mutableInteractionSource2;
                CompositionLocalMap compositionLocalMapMo14923d7 = composerMo14944y.mo14923d();
                Modifier modifierM16934e7 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5474t7);
                ComposeUiNode.Companion companion7 = ComposeUiNode.INSTANCE;
                Function2 function12 = function4;
                function0M19969a = companion7.m19969a();
                Modifier modifier10 = modifier2;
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
                int i115 = i5 >> 24;
                m9841e(jM9416j, jM17826l, z2, ComposableLambdaKt.m16516e(670576792, true, new Function3<Float, Composer, Integer, Unit>() { // from class: androidx.compose.material.NavigationRailKt$NavigationRailItem$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(3);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9855b(float f4, Composer composer2, int i20) {
                        if ((i20 & 6) == 0) {
                            i20 |= composer2.mo14939t(f4) ? 4 : 2;
                        }
                        if ((i20 & 19) == 18 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(670576792, i20, -1, "androidx.compose.material.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:248)");
                        }
                        if (z6) {
                            f4 = 1.0f;
                        }
                        NavigationRailKt.m9840d(function2, composableLambda7, f4, composer2, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                        m9855b(((Number) obj).floatValue(), (Composer) obj2, ((Number) obj3).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, (i115 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i115 & 14) | 3072 | ((i5 << 6) & 896));
                composerMo14944y.mo14926g();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                z7 = z5;
                function5 = function12;
                modifier3 = modifier10;
                j5 = jM17826l;
                mutableInteractionSource3 = mutableInteractionSource10;
            }
            z8 = z6;
            j6 = j5;
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final long j10 = jM9416j;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.NavigationRailKt$NavigationRailItem$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9856b(Composer composer2, int i20) {
                        NavigationRailKt.m9839c(z2, function0, function2, modifier3, z7, function5, z8, mutableInteractionSource3, j10, j6, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9856b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 48;
        if ((4 & i4) != 0) {
            i5 |= 384;
        } else if ((i3 & 384) == 0) {
            if (composerMo14944y.mo14911N(function2)) {
                i6 = 256;
            } else {
                i6 = 128;
            }
            i5 |= i6;
        }
        i7 = i4 & 8;
        if (i7 != 0) {
            if ((i3 & 3072) == 0) {
                if (composerMo14944y.mo14935p(modifier)) {
                    i8 = C13781a.f101803n;
                } else {
                    i8 = 1024;
                }
                i5 |= i8;
            }
            i9 = 16 & i4;
            if (i9 != 0) {
                if ((i3 & 24576) == 0) {
                    z5 = z3;
                    if (composerMo14944y.mo14938s(z5)) {
                        i10 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i10 = Segment.SIZE;
                    }
                    i5 |= i10;
                }
                i11 = 32 & i4;
                if (i11 != 0) {
                    i5 |= 196608;
                } else if ((i3 & 196608) == 0) {
                    if (composerMo14944y.mo14911N(function3)) {
                        i12 = 131072;
                    } else {
                        i12 = 65536;
                    }
                    i5 |= i12;
                }
                i13 = i4 & 64;
                if (i13 != 0) {
                    i5 |= 1572864;
                    z6 = z4;
                } else {
                    z6 = z4;
                    if ((i3 & 1572864) == 0) {
                        if (composerMo14944y.mo14938s(z6)) {
                            i14 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                        } else {
                            i14 = 524288;
                        }
                        i5 |= i14;
                    }
                }
                i15 = 128 & i4;
                if (i15 != 0) {
                    i5 |= 12582912;
                } else if ((i3 & 12582912) == 0) {
                    if (composerMo14944y.mo14935p(mutableInteractionSource)) {
                        i16 = 8388608;
                    } else {
                        i16 = 4194304;
                    }
                    i5 |= i16;
                }
                if ((i3 & 100663296) != 0) {
                    if ((i4 & 256) == 0) {
                        i18 = 33554432;
                    } else {
                        i18 = 33554432;
                    }
                    i5 |= i18;
                }
                if ((805306368 & i3) == 0) {
                    jM17826l = j4;
                    if ((i4 & 512) == 0) {
                        i17 = DriveFile.MODE_READ_ONLY;
                    } else {
                        i17 = DriveFile.MODE_READ_ONLY;
                    }
                    i5 |= i17;
                } else {
                    jM17826l = j4;
                }
                if ((306783379 & i5) == 306783378) {
                    composerMo14944y.mo14912O();
                    composableLambdaM16516e = null;
                    if ((i3 & 1) != 0) {
                        if (i7 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i9 != 0) {
                            z5 = true;
                        }
                        if (i11 != 0) {
                            function4 = null;
                        } else {
                            function4 = function3;
                        }
                        if (i13 != 0) {
                            z6 = true;
                        }
                        if (i15 != 0) {
                            mutableInteractionSource2 = null;
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                        if ((256 & i4) != 0) {
                            jM9416j = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9416j();
                            i5 &= -234881025;
                        } else {
                            jM9416j = j3;
                        }
                        if ((i4 & 512) != 0) {
                            i5 &= -1879048193;
                            jM17826l = Color.m17826l(((Color) composerMo14944y.mo14900C(ContentColorKt.m9483a())).getValue(), ContentAlpha.f12829a.m9480d(composerMo14944y, 6), 0.0f, 0.0f, 0.0f, 14, null);
                        }
                    } else {
                        if (i7 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i9 != 0) {
                            z5 = true;
                        }
                        if (i11 != 0) {
                            function4 = null;
                        } else {
                            function4 = function3;
                        }
                        if (i13 != 0) {
                            z6 = true;
                        }
                        if (i15 != 0) {
                            mutableInteractionSource2 = null;
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                        if ((256 & i4) != 0) {
                            jM9416j = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9416j();
                            i5 &= -234881025;
                        } else {
                            jM9416j = j3;
                        }
                        if ((i4 & 512) != 0) {
                            i5 &= -1879048193;
                            jM17826l = Color.m17826l(((Color) composerMo14944y.mo14900C(ContentColorKt.m9483a())).getValue(), ContentAlpha.f12829a.m9480d(composerMo14944y, 6), 0.0f, 0.0f, 0.0f, 14, null);
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1813548445, i5, -1, "androidx.compose.material.NavigationRailItem (NavigationRail.kt:212)");
                    }
                    if (function4 == null) {
                        composerMo14944y.mo14936q(1653256326);
                    } else {
                        composerMo14944y.mo14936q(1653256327);
                        composableLambdaM16516e = ComposableLambdaKt.m16516e(-180398615, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.NavigationRailKt$NavigationRailItem$styledLabel$1$1
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9857b(Composer composer2, int i116) {
                                if ((i116 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-180398615, i116, -1, "androidx.compose.material.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:215)");
                                }
                                TextStyle caption = MaterialTheme.f13391a.m9758c(composer2, 6).getCaption();
                                TextKt.m10465a(caption.m22422b((15695871 & 1) != 0 ? caption.spanStyle.m22277g() : 0L, (15695871 & 2) != 0 ? caption.spanStyle.getFontSize() : 0L, (15695871 & 4) != 0 ? caption.spanStyle.getFontWeight() : null, (15695871 & 8) != 0 ? caption.spanStyle.getFontStyle() : null, (15695871 & 16) != 0 ? caption.spanStyle.getFontSynthesis() : null, (15695871 & 32) != 0 ? caption.spanStyle.getFontFamily() : null, (15695871 & 64) != 0 ? caption.spanStyle.getFontFeatureSettings() : null, (15695871 & 128) != 0 ? caption.spanStyle.getLetterSpacing() : 0L, (15695871 & 256) != 0 ? caption.spanStyle.getBaselineShift() : null, (15695871 & 512) != 0 ? caption.spanStyle.getTextGeometricTransform() : null, (15695871 & 1024) != 0 ? caption.spanStyle.getLocaleList() : null, (15695871 & C13781a.f101803n) != 0 ? caption.spanStyle.getBackground() : 0L, (15695871 & 4096) != 0 ? caption.spanStyle.getTextDecoration() : null, (15695871 & Segment.SIZE) != 0 ? caption.spanStyle.getShadow() : null, (15695871 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? caption.spanStyle.getDrawStyle() : null, (15695871 & 32768) != 0 ? caption.paragraphStyle.getTextAlign() : TextAlign.INSTANCE.m23421a(), (15695871 & 65536) != 0 ? caption.paragraphStyle.getTextDirection() : 0, (15695871 & 131072) != 0 ? caption.paragraphStyle.getLineHeight() : 0L, (15695871 & 262144) != 0 ? caption.paragraphStyle.getTextIndent() : null, (15695871 & 524288) != 0 ? caption.platformStyle : null, (15695871 & ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) != 0 ? caption.paragraphStyle.getLineHeightStyle() : null, (15695871 & 2097152) != 0 ? caption.paragraphStyle.getLineBreak() : 0, (15695871 & 4194304) != 0 ? caption.paragraphStyle.getHyphens() : 0, (15695871 & 8388608) != 0 ? caption.paragraphStyle.getTextMotion() : null), function4, composer2, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9857b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54);
                    }
                    composerMo14944y.mo14933n();
                    final Function2 composableLambda8 = composableLambdaM16516e;
                    if (function4 == null) {
                        f3 = f13543c;
                    } else {
                        f3 = f13542b;
                    }
                    Modifier modifierM5474t8 = SizeKt.m5474t(SelectableKt.m6835a(modifier2, z2, mutableInteractionSource2, RippleKt.m9987f(false, 0.0f, jM9416j, composerMo14944y, ((i5 >> 18) & 896) | 6, 2), z5, Role.m21687h(Role.INSTANCE.m21700g()), function0), f3);
                    MeasurePolicy measurePolicyM5080h8 = BoxKt.m5080h(Alignment.INSTANCE.m16913e(), false);
                    iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                    MutableInteractionSource mutableInteractionSource11 = mutableInteractionSource2;
                    CompositionLocalMap compositionLocalMapMo14923d8 = composerMo14944y.mo14923d();
                    Modifier modifierM16934e8 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5474t8);
                    ComposeUiNode.Companion companion8 = ComposeUiNode.INSTANCE;
                    Function2 function13 = function4;
                    function0M19969a = companion8.m19969a();
                    Modifier modifier11 = modifier2;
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
                    int i116 = i5 >> 24;
                    m9841e(jM9416j, jM17826l, z2, ComposableLambdaKt.m16516e(670576792, true, new Function3<Float, Composer, Integer, Unit>() { // from class: androidx.compose.material.NavigationRailKt$NavigationRailItem$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(3);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9855b(float f4, Composer composer2, int i20) {
                            if ((i20 & 6) == 0) {
                                i20 |= composer2.mo14939t(f4) ? 4 : 2;
                            }
                            if ((i20 & 19) == 18 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(670576792, i20, -1, "androidx.compose.material.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:248)");
                            }
                            if (z6) {
                                f4 = 1.0f;
                            }
                            NavigationRailKt.m9840d(function2, composableLambda8, f4, composer2, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                            m9855b(((Number) obj).floatValue(), (Composer) obj2, ((Number) obj3).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, (i116 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i116 & 14) | 3072 | ((i5 << 6) & 896));
                    composerMo14944y.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    z7 = z5;
                    function5 = function13;
                    modifier3 = modifier11;
                    j5 = jM17826l;
                    mutableInteractionSource3 = mutableInteractionSource11;
                } else {
                    composerMo14944y.mo14912O();
                    composableLambdaM16516e = null;
                    if ((i3 & 1) != 0) {
                        if (i7 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i9 != 0) {
                            z5 = true;
                        }
                        if (i11 != 0) {
                            function4 = null;
                        } else {
                            function4 = function3;
                        }
                        if (i13 != 0) {
                            z6 = true;
                        }
                        if (i15 != 0) {
                            mutableInteractionSource2 = null;
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                        if ((256 & i4) != 0) {
                            jM9416j = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9416j();
                            i5 &= -234881025;
                        } else {
                            jM9416j = j3;
                        }
                        if ((i4 & 512) != 0) {
                            i5 &= -1879048193;
                            jM17826l = Color.m17826l(((Color) composerMo14944y.mo14900C(ContentColorKt.m9483a())).getValue(), ContentAlpha.f12829a.m9480d(composerMo14944y, 6), 0.0f, 0.0f, 0.0f, 14, null);
                        }
                    } else {
                        if (i7 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i9 != 0) {
                            z5 = true;
                        }
                        if (i11 != 0) {
                            function4 = null;
                        } else {
                            function4 = function3;
                        }
                        if (i13 != 0) {
                            z6 = true;
                        }
                        if (i15 != 0) {
                            mutableInteractionSource2 = null;
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                        if ((256 & i4) != 0) {
                            jM9416j = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9416j();
                            i5 &= -234881025;
                        } else {
                            jM9416j = j3;
                        }
                        if ((i4 & 512) != 0) {
                            i5 &= -1879048193;
                            jM17826l = Color.m17826l(((Color) composerMo14944y.mo14900C(ContentColorKt.m9483a())).getValue(), ContentAlpha.f12829a.m9480d(composerMo14944y, 6), 0.0f, 0.0f, 0.0f, 14, null);
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1813548445, i5, -1, "androidx.compose.material.NavigationRailItem (NavigationRail.kt:212)");
                    }
                    if (function4 == null) {
                        composerMo14944y.mo14936q(1653256326);
                    } else {
                        composerMo14944y.mo14936q(1653256327);
                        composableLambdaM16516e = ComposableLambdaKt.m16516e(-180398615, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.NavigationRailKt$NavigationRailItem$styledLabel$1$1
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9857b(Composer composer2, int i117) {
                                if ((i117 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-180398615, i117, -1, "androidx.compose.material.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:215)");
                                }
                                TextStyle caption = MaterialTheme.f13391a.m9758c(composer2, 6).getCaption();
                                TextKt.m10465a(caption.m22422b((15695871 & 1) != 0 ? caption.spanStyle.m22277g() : 0L, (15695871 & 2) != 0 ? caption.spanStyle.getFontSize() : 0L, (15695871 & 4) != 0 ? caption.spanStyle.getFontWeight() : null, (15695871 & 8) != 0 ? caption.spanStyle.getFontStyle() : null, (15695871 & 16) != 0 ? caption.spanStyle.getFontSynthesis() : null, (15695871 & 32) != 0 ? caption.spanStyle.getFontFamily() : null, (15695871 & 64) != 0 ? caption.spanStyle.getFontFeatureSettings() : null, (15695871 & 128) != 0 ? caption.spanStyle.getLetterSpacing() : 0L, (15695871 & 256) != 0 ? caption.spanStyle.getBaselineShift() : null, (15695871 & 512) != 0 ? caption.spanStyle.getTextGeometricTransform() : null, (15695871 & 1024) != 0 ? caption.spanStyle.getLocaleList() : null, (15695871 & C13781a.f101803n) != 0 ? caption.spanStyle.getBackground() : 0L, (15695871 & 4096) != 0 ? caption.spanStyle.getTextDecoration() : null, (15695871 & Segment.SIZE) != 0 ? caption.spanStyle.getShadow() : null, (15695871 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? caption.spanStyle.getDrawStyle() : null, (15695871 & 32768) != 0 ? caption.paragraphStyle.getTextAlign() : TextAlign.INSTANCE.m23421a(), (15695871 & 65536) != 0 ? caption.paragraphStyle.getTextDirection() : 0, (15695871 & 131072) != 0 ? caption.paragraphStyle.getLineHeight() : 0L, (15695871 & 262144) != 0 ? caption.paragraphStyle.getTextIndent() : null, (15695871 & 524288) != 0 ? caption.platformStyle : null, (15695871 & ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) != 0 ? caption.paragraphStyle.getLineHeightStyle() : null, (15695871 & 2097152) != 0 ? caption.paragraphStyle.getLineBreak() : 0, (15695871 & 4194304) != 0 ? caption.paragraphStyle.getHyphens() : 0, (15695871 & 8388608) != 0 ? caption.paragraphStyle.getTextMotion() : null), function4, composer2, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9857b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54);
                    }
                    composerMo14944y.mo14933n();
                    final Function2 composableLambda9 = composableLambdaM16516e;
                    if (function4 == null) {
                        f3 = f13543c;
                    } else {
                        f3 = f13542b;
                    }
                    Modifier modifierM5474t9 = SizeKt.m5474t(SelectableKt.m6835a(modifier2, z2, mutableInteractionSource2, RippleKt.m9987f(false, 0.0f, jM9416j, composerMo14944y, ((i5 >> 18) & 896) | 6, 2), z5, Role.m21687h(Role.INSTANCE.m21700g()), function0), f3);
                    MeasurePolicy measurePolicyM5080h9 = BoxKt.m5080h(Alignment.INSTANCE.m16913e(), false);
                    iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                    MutableInteractionSource mutableInteractionSource12 = mutableInteractionSource2;
                    CompositionLocalMap compositionLocalMapMo14923d9 = composerMo14944y.mo14923d();
                    Modifier modifierM16934e9 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5474t9);
                    ComposeUiNode.Companion companion9 = ComposeUiNode.INSTANCE;
                    Function2 function14 = function4;
                    function0M19969a = companion9.m19969a();
                    Modifier modifier12 = modifier2;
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
                    int i117 = i5 >> 24;
                    m9841e(jM9416j, jM17826l, z2, ComposableLambdaKt.m16516e(670576792, true, new Function3<Float, Composer, Integer, Unit>() { // from class: androidx.compose.material.NavigationRailKt$NavigationRailItem$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(3);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9855b(float f4, Composer composer2, int i20) {
                            if ((i20 & 6) == 0) {
                                i20 |= composer2.mo14939t(f4) ? 4 : 2;
                            }
                            if ((i20 & 19) == 18 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(670576792, i20, -1, "androidx.compose.material.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:248)");
                            }
                            if (z6) {
                                f4 = 1.0f;
                            }
                            NavigationRailKt.m9840d(function2, composableLambda9, f4, composer2, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                            m9855b(((Number) obj).floatValue(), (Composer) obj2, ((Number) obj3).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, (i117 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i117 & 14) | 3072 | ((i5 << 6) & 896));
                    composerMo14944y.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    z7 = z5;
                    function5 = function14;
                    modifier3 = modifier12;
                    j5 = jM17826l;
                    mutableInteractionSource3 = mutableInteractionSource12;
                }
                z8 = z6;
                j6 = j5;
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final long j11 = jM9416j;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.NavigationRailKt$NavigationRailItem$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9856b(Composer composer2, int i20) {
                            NavigationRailKt.m9839c(z2, function0, function2, modifier3, z7, function5, z8, mutableInteractionSource3, j11, j6, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9856b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 24576;
            z5 = z3;
            i11 = 32 & i4;
            if (i11 != 0) {
                i5 |= 196608;
            } else if ((i3 & 196608) == 0) {
                if (composerMo14944y.mo14911N(function3)) {
                    i12 = 131072;
                } else {
                    i12 = 65536;
                }
                i5 |= i12;
            }
            i13 = i4 & 64;
            if (i13 != 0) {
                i5 |= 1572864;
                z6 = z4;
            } else {
                z6 = z4;
                if ((i3 & 1572864) == 0) {
                    if (composerMo14944y.mo14938s(z6)) {
                        i14 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i14 = 524288;
                    }
                    i5 |= i14;
                }
            }
            i15 = 128 & i4;
            if (i15 != 0) {
                i5 |= 12582912;
            } else if ((i3 & 12582912) == 0) {
                if (composerMo14944y.mo14935p(mutableInteractionSource)) {
                    i16 = 8388608;
                } else {
                    i16 = 4194304;
                }
                i5 |= i16;
            }
            if ((i3 & 100663296) != 0) {
                if ((i4 & 256) == 0) {
                    i18 = 33554432;
                } else {
                    i18 = 33554432;
                }
                i5 |= i18;
            }
            if ((805306368 & i3) == 0) {
                jM17826l = j4;
                if ((i4 & 512) == 0) {
                    i17 = DriveFile.MODE_READ_ONLY;
                } else {
                    i17 = DriveFile.MODE_READ_ONLY;
                }
                i5 |= i17;
            } else {
                jM17826l = j4;
            }
            if ((306783379 & i5) == 306783378) {
                composerMo14944y.mo14912O();
                composableLambdaM16516e = null;
                if ((i3 & 1) != 0) {
                    if (i7 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i9 != 0) {
                        z5 = true;
                    }
                    if (i11 != 0) {
                        function4 = null;
                    } else {
                        function4 = function3;
                    }
                    if (i13 != 0) {
                        z6 = true;
                    }
                    if (i15 != 0) {
                        mutableInteractionSource2 = null;
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                    if ((256 & i4) != 0) {
                        jM9416j = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9416j();
                        i5 &= -234881025;
                    } else {
                        jM9416j = j3;
                    }
                    if ((i4 & 512) != 0) {
                        i5 &= -1879048193;
                        jM17826l = Color.m17826l(((Color) composerMo14944y.mo14900C(ContentColorKt.m9483a())).getValue(), ContentAlpha.f12829a.m9480d(composerMo14944y, 6), 0.0f, 0.0f, 0.0f, 14, null);
                    }
                } else {
                    if (i7 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i9 != 0) {
                        z5 = true;
                    }
                    if (i11 != 0) {
                        function4 = null;
                    } else {
                        function4 = function3;
                    }
                    if (i13 != 0) {
                        z6 = true;
                    }
                    if (i15 != 0) {
                        mutableInteractionSource2 = null;
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                    if ((256 & i4) != 0) {
                        jM9416j = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9416j();
                        i5 &= -234881025;
                    } else {
                        jM9416j = j3;
                    }
                    if ((i4 & 512) != 0) {
                        i5 &= -1879048193;
                        jM17826l = Color.m17826l(((Color) composerMo14944y.mo14900C(ContentColorKt.m9483a())).getValue(), ContentAlpha.f12829a.m9480d(composerMo14944y, 6), 0.0f, 0.0f, 0.0f, 14, null);
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1813548445, i5, -1, "androidx.compose.material.NavigationRailItem (NavigationRail.kt:212)");
                }
                if (function4 == null) {
                    composerMo14944y.mo14936q(1653256326);
                } else {
                    composerMo14944y.mo14936q(1653256327);
                    composableLambdaM16516e = ComposableLambdaKt.m16516e(-180398615, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.NavigationRailKt$NavigationRailItem$styledLabel$1$1
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9857b(Composer composer2, int i118) {
                            if ((i118 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-180398615, i118, -1, "androidx.compose.material.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:215)");
                            }
                            TextStyle caption = MaterialTheme.f13391a.m9758c(composer2, 6).getCaption();
                            TextKt.m10465a(caption.m22422b((15695871 & 1) != 0 ? caption.spanStyle.m22277g() : 0L, (15695871 & 2) != 0 ? caption.spanStyle.getFontSize() : 0L, (15695871 & 4) != 0 ? caption.spanStyle.getFontWeight() : null, (15695871 & 8) != 0 ? caption.spanStyle.getFontStyle() : null, (15695871 & 16) != 0 ? caption.spanStyle.getFontSynthesis() : null, (15695871 & 32) != 0 ? caption.spanStyle.getFontFamily() : null, (15695871 & 64) != 0 ? caption.spanStyle.getFontFeatureSettings() : null, (15695871 & 128) != 0 ? caption.spanStyle.getLetterSpacing() : 0L, (15695871 & 256) != 0 ? caption.spanStyle.getBaselineShift() : null, (15695871 & 512) != 0 ? caption.spanStyle.getTextGeometricTransform() : null, (15695871 & 1024) != 0 ? caption.spanStyle.getLocaleList() : null, (15695871 & C13781a.f101803n) != 0 ? caption.spanStyle.getBackground() : 0L, (15695871 & 4096) != 0 ? caption.spanStyle.getTextDecoration() : null, (15695871 & Segment.SIZE) != 0 ? caption.spanStyle.getShadow() : null, (15695871 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? caption.spanStyle.getDrawStyle() : null, (15695871 & 32768) != 0 ? caption.paragraphStyle.getTextAlign() : TextAlign.INSTANCE.m23421a(), (15695871 & 65536) != 0 ? caption.paragraphStyle.getTextDirection() : 0, (15695871 & 131072) != 0 ? caption.paragraphStyle.getLineHeight() : 0L, (15695871 & 262144) != 0 ? caption.paragraphStyle.getTextIndent() : null, (15695871 & 524288) != 0 ? caption.platformStyle : null, (15695871 & ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) != 0 ? caption.paragraphStyle.getLineHeightStyle() : null, (15695871 & 2097152) != 0 ? caption.paragraphStyle.getLineBreak() : 0, (15695871 & 4194304) != 0 ? caption.paragraphStyle.getHyphens() : 0, (15695871 & 8388608) != 0 ? caption.paragraphStyle.getTextMotion() : null), function4, composer2, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9857b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54);
                }
                composerMo14944y.mo14933n();
                final Function2 composableLambda10 = composableLambdaM16516e;
                if (function4 == null) {
                    f3 = f13543c;
                } else {
                    f3 = f13542b;
                }
                Modifier modifierM5474t10 = SizeKt.m5474t(SelectableKt.m6835a(modifier2, z2, mutableInteractionSource2, RippleKt.m9987f(false, 0.0f, jM9416j, composerMo14944y, ((i5 >> 18) & 896) | 6, 2), z5, Role.m21687h(Role.INSTANCE.m21700g()), function0), f3);
                MeasurePolicy measurePolicyM5080h10 = BoxKt.m5080h(Alignment.INSTANCE.m16913e(), false);
                iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                MutableInteractionSource mutableInteractionSource13 = mutableInteractionSource2;
                CompositionLocalMap compositionLocalMapMo14923d10 = composerMo14944y.mo14923d();
                Modifier modifierM16934e10 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5474t10);
                ComposeUiNode.Companion companion10 = ComposeUiNode.INSTANCE;
                Function2 function15 = function4;
                function0M19969a = companion10.m19969a();
                Modifier modifier13 = modifier2;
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
                int i118 = i5 >> 24;
                m9841e(jM9416j, jM17826l, z2, ComposableLambdaKt.m16516e(670576792, true, new Function3<Float, Composer, Integer, Unit>() { // from class: androidx.compose.material.NavigationRailKt$NavigationRailItem$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(3);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9855b(float f4, Composer composer2, int i20) {
                        if ((i20 & 6) == 0) {
                            i20 |= composer2.mo14939t(f4) ? 4 : 2;
                        }
                        if ((i20 & 19) == 18 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(670576792, i20, -1, "androidx.compose.material.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:248)");
                        }
                        if (z6) {
                            f4 = 1.0f;
                        }
                        NavigationRailKt.m9840d(function2, composableLambda10, f4, composer2, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                        m9855b(((Number) obj).floatValue(), (Composer) obj2, ((Number) obj3).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, (i118 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i118 & 14) | 3072 | ((i5 << 6) & 896));
                composerMo14944y.mo14926g();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                z7 = z5;
                function5 = function15;
                modifier3 = modifier13;
                j5 = jM17826l;
                mutableInteractionSource3 = mutableInteractionSource13;
            } else {
                composerMo14944y.mo14912O();
                composableLambdaM16516e = null;
                if ((i3 & 1) != 0) {
                    if (i7 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i9 != 0) {
                        z5 = true;
                    }
                    if (i11 != 0) {
                        function4 = null;
                    } else {
                        function4 = function3;
                    }
                    if (i13 != 0) {
                        z6 = true;
                    }
                    if (i15 != 0) {
                        mutableInteractionSource2 = null;
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                    if ((256 & i4) != 0) {
                        jM9416j = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9416j();
                        i5 &= -234881025;
                    } else {
                        jM9416j = j3;
                    }
                    if ((i4 & 512) != 0) {
                        i5 &= -1879048193;
                        jM17826l = Color.m17826l(((Color) composerMo14944y.mo14900C(ContentColorKt.m9483a())).getValue(), ContentAlpha.f12829a.m9480d(composerMo14944y, 6), 0.0f, 0.0f, 0.0f, 14, null);
                    }
                } else {
                    if (i7 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i9 != 0) {
                        z5 = true;
                    }
                    if (i11 != 0) {
                        function4 = null;
                    } else {
                        function4 = function3;
                    }
                    if (i13 != 0) {
                        z6 = true;
                    }
                    if (i15 != 0) {
                        mutableInteractionSource2 = null;
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                    if ((256 & i4) != 0) {
                        jM9416j = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9416j();
                        i5 &= -234881025;
                    } else {
                        jM9416j = j3;
                    }
                    if ((i4 & 512) != 0) {
                        i5 &= -1879048193;
                        jM17826l = Color.m17826l(((Color) composerMo14944y.mo14900C(ContentColorKt.m9483a())).getValue(), ContentAlpha.f12829a.m9480d(composerMo14944y, 6), 0.0f, 0.0f, 0.0f, 14, null);
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1813548445, i5, -1, "androidx.compose.material.NavigationRailItem (NavigationRail.kt:212)");
                }
                if (function4 == null) {
                    composerMo14944y.mo14936q(1653256326);
                } else {
                    composerMo14944y.mo14936q(1653256327);
                    composableLambdaM16516e = ComposableLambdaKt.m16516e(-180398615, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.NavigationRailKt$NavigationRailItem$styledLabel$1$1
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9857b(Composer composer2, int i119) {
                            if ((i119 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-180398615, i119, -1, "androidx.compose.material.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:215)");
                            }
                            TextStyle caption = MaterialTheme.f13391a.m9758c(composer2, 6).getCaption();
                            TextKt.m10465a(caption.m22422b((15695871 & 1) != 0 ? caption.spanStyle.m22277g() : 0L, (15695871 & 2) != 0 ? caption.spanStyle.getFontSize() : 0L, (15695871 & 4) != 0 ? caption.spanStyle.getFontWeight() : null, (15695871 & 8) != 0 ? caption.spanStyle.getFontStyle() : null, (15695871 & 16) != 0 ? caption.spanStyle.getFontSynthesis() : null, (15695871 & 32) != 0 ? caption.spanStyle.getFontFamily() : null, (15695871 & 64) != 0 ? caption.spanStyle.getFontFeatureSettings() : null, (15695871 & 128) != 0 ? caption.spanStyle.getLetterSpacing() : 0L, (15695871 & 256) != 0 ? caption.spanStyle.getBaselineShift() : null, (15695871 & 512) != 0 ? caption.spanStyle.getTextGeometricTransform() : null, (15695871 & 1024) != 0 ? caption.spanStyle.getLocaleList() : null, (15695871 & C13781a.f101803n) != 0 ? caption.spanStyle.getBackground() : 0L, (15695871 & 4096) != 0 ? caption.spanStyle.getTextDecoration() : null, (15695871 & Segment.SIZE) != 0 ? caption.spanStyle.getShadow() : null, (15695871 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? caption.spanStyle.getDrawStyle() : null, (15695871 & 32768) != 0 ? caption.paragraphStyle.getTextAlign() : TextAlign.INSTANCE.m23421a(), (15695871 & 65536) != 0 ? caption.paragraphStyle.getTextDirection() : 0, (15695871 & 131072) != 0 ? caption.paragraphStyle.getLineHeight() : 0L, (15695871 & 262144) != 0 ? caption.paragraphStyle.getTextIndent() : null, (15695871 & 524288) != 0 ? caption.platformStyle : null, (15695871 & ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) != 0 ? caption.paragraphStyle.getLineHeightStyle() : null, (15695871 & 2097152) != 0 ? caption.paragraphStyle.getLineBreak() : 0, (15695871 & 4194304) != 0 ? caption.paragraphStyle.getHyphens() : 0, (15695871 & 8388608) != 0 ? caption.paragraphStyle.getTextMotion() : null), function4, composer2, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9857b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54);
                }
                composerMo14944y.mo14933n();
                final Function2 composableLambda11 = composableLambdaM16516e;
                if (function4 == null) {
                    f3 = f13543c;
                } else {
                    f3 = f13542b;
                }
                Modifier modifierM5474t11 = SizeKt.m5474t(SelectableKt.m6835a(modifier2, z2, mutableInteractionSource2, RippleKt.m9987f(false, 0.0f, jM9416j, composerMo14944y, ((i5 >> 18) & 896) | 6, 2), z5, Role.m21687h(Role.INSTANCE.m21700g()), function0), f3);
                MeasurePolicy measurePolicyM5080h11 = BoxKt.m5080h(Alignment.INSTANCE.m16913e(), false);
                iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                MutableInteractionSource mutableInteractionSource14 = mutableInteractionSource2;
                CompositionLocalMap compositionLocalMapMo14923d11 = composerMo14944y.mo14923d();
                Modifier modifierM16934e11 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5474t11);
                ComposeUiNode.Companion companion11 = ComposeUiNode.INSTANCE;
                Function2 function16 = function4;
                function0M19969a = companion11.m19969a();
                Modifier modifier14 = modifier2;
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
                int i119 = i5 >> 24;
                m9841e(jM9416j, jM17826l, z2, ComposableLambdaKt.m16516e(670576792, true, new Function3<Float, Composer, Integer, Unit>() { // from class: androidx.compose.material.NavigationRailKt$NavigationRailItem$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(3);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9855b(float f4, Composer composer2, int i20) {
                        if ((i20 & 6) == 0) {
                            i20 |= composer2.mo14939t(f4) ? 4 : 2;
                        }
                        if ((i20 & 19) == 18 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(670576792, i20, -1, "androidx.compose.material.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:248)");
                        }
                        if (z6) {
                            f4 = 1.0f;
                        }
                        NavigationRailKt.m9840d(function2, composableLambda11, f4, composer2, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                        m9855b(((Number) obj).floatValue(), (Composer) obj2, ((Number) obj3).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, (i119 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i119 & 14) | 3072 | ((i5 << 6) & 896));
                composerMo14944y.mo14926g();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                z7 = z5;
                function5 = function16;
                modifier3 = modifier14;
                j5 = jM17826l;
                mutableInteractionSource3 = mutableInteractionSource14;
            }
            z8 = z6;
            j6 = j5;
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final long j12 = jM9416j;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.NavigationRailKt$NavigationRailItem$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9856b(Composer composer2, int i20) {
                        NavigationRailKt.m9839c(z2, function0, function2, modifier3, z7, function5, z8, mutableInteractionSource3, j12, j6, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9856b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 3072;
        i9 = 16 & i4;
        if (i9 != 0) {
            if ((i3 & 24576) == 0) {
                z5 = z3;
                if (composerMo14944y.mo14938s(z5)) {
                    i10 = Http2.INITIAL_MAX_FRAME_SIZE;
                } else {
                    i10 = Segment.SIZE;
                }
                i5 |= i10;
            }
            i11 = 32 & i4;
            if (i11 != 0) {
                i5 |= 196608;
            } else if ((i3 & 196608) == 0) {
                if (composerMo14944y.mo14911N(function3)) {
                    i12 = 131072;
                } else {
                    i12 = 65536;
                }
                i5 |= i12;
            }
            i13 = i4 & 64;
            if (i13 != 0) {
                i5 |= 1572864;
                z6 = z4;
            } else {
                z6 = z4;
                if ((i3 & 1572864) == 0) {
                    if (composerMo14944y.mo14938s(z6)) {
                        i14 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i14 = 524288;
                    }
                    i5 |= i14;
                }
            }
            i15 = 128 & i4;
            if (i15 != 0) {
                i5 |= 12582912;
            } else if ((i3 & 12582912) == 0) {
                if (composerMo14944y.mo14935p(mutableInteractionSource)) {
                    i16 = 8388608;
                } else {
                    i16 = 4194304;
                }
                i5 |= i16;
            }
            if ((i3 & 100663296) != 0) {
                if ((i4 & 256) == 0) {
                    i18 = 33554432;
                } else {
                    i18 = 33554432;
                }
                i5 |= i18;
            }
            if ((805306368 & i3) == 0) {
                jM17826l = j4;
                if ((i4 & 512) == 0) {
                    i17 = DriveFile.MODE_READ_ONLY;
                } else {
                    i17 = DriveFile.MODE_READ_ONLY;
                }
                i5 |= i17;
            } else {
                jM17826l = j4;
            }
            if ((306783379 & i5) == 306783378) {
                composerMo14944y.mo14912O();
                composableLambdaM16516e = null;
                if ((i3 & 1) != 0) {
                    if (i7 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i9 != 0) {
                        z5 = true;
                    }
                    if (i11 != 0) {
                        function4 = null;
                    } else {
                        function4 = function3;
                    }
                    if (i13 != 0) {
                        z6 = true;
                    }
                    if (i15 != 0) {
                        mutableInteractionSource2 = null;
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                    if ((256 & i4) != 0) {
                        jM9416j = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9416j();
                        i5 &= -234881025;
                    } else {
                        jM9416j = j3;
                    }
                    if ((i4 & 512) != 0) {
                        i5 &= -1879048193;
                        jM17826l = Color.m17826l(((Color) composerMo14944y.mo14900C(ContentColorKt.m9483a())).getValue(), ContentAlpha.f12829a.m9480d(composerMo14944y, 6), 0.0f, 0.0f, 0.0f, 14, null);
                    }
                } else {
                    if (i7 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i9 != 0) {
                        z5 = true;
                    }
                    if (i11 != 0) {
                        function4 = null;
                    } else {
                        function4 = function3;
                    }
                    if (i13 != 0) {
                        z6 = true;
                    }
                    if (i15 != 0) {
                        mutableInteractionSource2 = null;
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                    if ((256 & i4) != 0) {
                        jM9416j = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9416j();
                        i5 &= -234881025;
                    } else {
                        jM9416j = j3;
                    }
                    if ((i4 & 512) != 0) {
                        i5 &= -1879048193;
                        jM17826l = Color.m17826l(((Color) composerMo14944y.mo14900C(ContentColorKt.m9483a())).getValue(), ContentAlpha.f12829a.m9480d(composerMo14944y, 6), 0.0f, 0.0f, 0.0f, 14, null);
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1813548445, i5, -1, "androidx.compose.material.NavigationRailItem (NavigationRail.kt:212)");
                }
                if (function4 == null) {
                    composerMo14944y.mo14936q(1653256326);
                } else {
                    composerMo14944y.mo14936q(1653256327);
                    composableLambdaM16516e = ComposableLambdaKt.m16516e(-180398615, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.NavigationRailKt$NavigationRailItem$styledLabel$1$1
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9857b(Composer composer2, int i1110) {
                            if ((i1110 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-180398615, i1110, -1, "androidx.compose.material.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:215)");
                            }
                            TextStyle caption = MaterialTheme.f13391a.m9758c(composer2, 6).getCaption();
                            TextKt.m10465a(caption.m22422b((15695871 & 1) != 0 ? caption.spanStyle.m22277g() : 0L, (15695871 & 2) != 0 ? caption.spanStyle.getFontSize() : 0L, (15695871 & 4) != 0 ? caption.spanStyle.getFontWeight() : null, (15695871 & 8) != 0 ? caption.spanStyle.getFontStyle() : null, (15695871 & 16) != 0 ? caption.spanStyle.getFontSynthesis() : null, (15695871 & 32) != 0 ? caption.spanStyle.getFontFamily() : null, (15695871 & 64) != 0 ? caption.spanStyle.getFontFeatureSettings() : null, (15695871 & 128) != 0 ? caption.spanStyle.getLetterSpacing() : 0L, (15695871 & 256) != 0 ? caption.spanStyle.getBaselineShift() : null, (15695871 & 512) != 0 ? caption.spanStyle.getTextGeometricTransform() : null, (15695871 & 1024) != 0 ? caption.spanStyle.getLocaleList() : null, (15695871 & C13781a.f101803n) != 0 ? caption.spanStyle.getBackground() : 0L, (15695871 & 4096) != 0 ? caption.spanStyle.getTextDecoration() : null, (15695871 & Segment.SIZE) != 0 ? caption.spanStyle.getShadow() : null, (15695871 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? caption.spanStyle.getDrawStyle() : null, (15695871 & 32768) != 0 ? caption.paragraphStyle.getTextAlign() : TextAlign.INSTANCE.m23421a(), (15695871 & 65536) != 0 ? caption.paragraphStyle.getTextDirection() : 0, (15695871 & 131072) != 0 ? caption.paragraphStyle.getLineHeight() : 0L, (15695871 & 262144) != 0 ? caption.paragraphStyle.getTextIndent() : null, (15695871 & 524288) != 0 ? caption.platformStyle : null, (15695871 & ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) != 0 ? caption.paragraphStyle.getLineHeightStyle() : null, (15695871 & 2097152) != 0 ? caption.paragraphStyle.getLineBreak() : 0, (15695871 & 4194304) != 0 ? caption.paragraphStyle.getHyphens() : 0, (15695871 & 8388608) != 0 ? caption.paragraphStyle.getTextMotion() : null), function4, composer2, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9857b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54);
                }
                composerMo14944y.mo14933n();
                final Function2 composableLambda12 = composableLambdaM16516e;
                if (function4 == null) {
                    f3 = f13543c;
                } else {
                    f3 = f13542b;
                }
                Modifier modifierM5474t12 = SizeKt.m5474t(SelectableKt.m6835a(modifier2, z2, mutableInteractionSource2, RippleKt.m9987f(false, 0.0f, jM9416j, composerMo14944y, ((i5 >> 18) & 896) | 6, 2), z5, Role.m21687h(Role.INSTANCE.m21700g()), function0), f3);
                MeasurePolicy measurePolicyM5080h12 = BoxKt.m5080h(Alignment.INSTANCE.m16913e(), false);
                iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                MutableInteractionSource mutableInteractionSource15 = mutableInteractionSource2;
                CompositionLocalMap compositionLocalMapMo14923d12 = composerMo14944y.mo14923d();
                Modifier modifierM16934e12 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5474t12);
                ComposeUiNode.Companion companion12 = ComposeUiNode.INSTANCE;
                Function2 function17 = function4;
                function0M19969a = companion12.m19969a();
                Modifier modifier15 = modifier2;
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
                int i1110 = i5 >> 24;
                m9841e(jM9416j, jM17826l, z2, ComposableLambdaKt.m16516e(670576792, true, new Function3<Float, Composer, Integer, Unit>() { // from class: androidx.compose.material.NavigationRailKt$NavigationRailItem$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(3);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9855b(float f4, Composer composer2, int i20) {
                        if ((i20 & 6) == 0) {
                            i20 |= composer2.mo14939t(f4) ? 4 : 2;
                        }
                        if ((i20 & 19) == 18 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(670576792, i20, -1, "androidx.compose.material.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:248)");
                        }
                        if (z6) {
                            f4 = 1.0f;
                        }
                        NavigationRailKt.m9840d(function2, composableLambda12, f4, composer2, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                        m9855b(((Number) obj).floatValue(), (Composer) obj2, ((Number) obj3).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, (i1110 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i1110 & 14) | 3072 | ((i5 << 6) & 896));
                composerMo14944y.mo14926g();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                z7 = z5;
                function5 = function17;
                modifier3 = modifier15;
                j5 = jM17826l;
                mutableInteractionSource3 = mutableInteractionSource15;
            } else {
                composerMo14944y.mo14912O();
                composableLambdaM16516e = null;
                if ((i3 & 1) != 0) {
                    if (i7 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i9 != 0) {
                        z5 = true;
                    }
                    if (i11 != 0) {
                        function4 = null;
                    } else {
                        function4 = function3;
                    }
                    if (i13 != 0) {
                        z6 = true;
                    }
                    if (i15 != 0) {
                        mutableInteractionSource2 = null;
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                    if ((256 & i4) != 0) {
                        jM9416j = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9416j();
                        i5 &= -234881025;
                    } else {
                        jM9416j = j3;
                    }
                    if ((i4 & 512) != 0) {
                        i5 &= -1879048193;
                        jM17826l = Color.m17826l(((Color) composerMo14944y.mo14900C(ContentColorKt.m9483a())).getValue(), ContentAlpha.f12829a.m9480d(composerMo14944y, 6), 0.0f, 0.0f, 0.0f, 14, null);
                    }
                } else {
                    if (i7 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i9 != 0) {
                        z5 = true;
                    }
                    if (i11 != 0) {
                        function4 = null;
                    } else {
                        function4 = function3;
                    }
                    if (i13 != 0) {
                        z6 = true;
                    }
                    if (i15 != 0) {
                        mutableInteractionSource2 = null;
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                    if ((256 & i4) != 0) {
                        jM9416j = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9416j();
                        i5 &= -234881025;
                    } else {
                        jM9416j = j3;
                    }
                    if ((i4 & 512) != 0) {
                        i5 &= -1879048193;
                        jM17826l = Color.m17826l(((Color) composerMo14944y.mo14900C(ContentColorKt.m9483a())).getValue(), ContentAlpha.f12829a.m9480d(composerMo14944y, 6), 0.0f, 0.0f, 0.0f, 14, null);
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1813548445, i5, -1, "androidx.compose.material.NavigationRailItem (NavigationRail.kt:212)");
                }
                if (function4 == null) {
                    composerMo14944y.mo14936q(1653256326);
                } else {
                    composerMo14944y.mo14936q(1653256327);
                    composableLambdaM16516e = ComposableLambdaKt.m16516e(-180398615, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.NavigationRailKt$NavigationRailItem$styledLabel$1$1
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9857b(Composer composer2, int i1111) {
                            if ((i1111 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-180398615, i1111, -1, "androidx.compose.material.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:215)");
                            }
                            TextStyle caption = MaterialTheme.f13391a.m9758c(composer2, 6).getCaption();
                            TextKt.m10465a(caption.m22422b((15695871 & 1) != 0 ? caption.spanStyle.m22277g() : 0L, (15695871 & 2) != 0 ? caption.spanStyle.getFontSize() : 0L, (15695871 & 4) != 0 ? caption.spanStyle.getFontWeight() : null, (15695871 & 8) != 0 ? caption.spanStyle.getFontStyle() : null, (15695871 & 16) != 0 ? caption.spanStyle.getFontSynthesis() : null, (15695871 & 32) != 0 ? caption.spanStyle.getFontFamily() : null, (15695871 & 64) != 0 ? caption.spanStyle.getFontFeatureSettings() : null, (15695871 & 128) != 0 ? caption.spanStyle.getLetterSpacing() : 0L, (15695871 & 256) != 0 ? caption.spanStyle.getBaselineShift() : null, (15695871 & 512) != 0 ? caption.spanStyle.getTextGeometricTransform() : null, (15695871 & 1024) != 0 ? caption.spanStyle.getLocaleList() : null, (15695871 & C13781a.f101803n) != 0 ? caption.spanStyle.getBackground() : 0L, (15695871 & 4096) != 0 ? caption.spanStyle.getTextDecoration() : null, (15695871 & Segment.SIZE) != 0 ? caption.spanStyle.getShadow() : null, (15695871 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? caption.spanStyle.getDrawStyle() : null, (15695871 & 32768) != 0 ? caption.paragraphStyle.getTextAlign() : TextAlign.INSTANCE.m23421a(), (15695871 & 65536) != 0 ? caption.paragraphStyle.getTextDirection() : 0, (15695871 & 131072) != 0 ? caption.paragraphStyle.getLineHeight() : 0L, (15695871 & 262144) != 0 ? caption.paragraphStyle.getTextIndent() : null, (15695871 & 524288) != 0 ? caption.platformStyle : null, (15695871 & ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) != 0 ? caption.paragraphStyle.getLineHeightStyle() : null, (15695871 & 2097152) != 0 ? caption.paragraphStyle.getLineBreak() : 0, (15695871 & 4194304) != 0 ? caption.paragraphStyle.getHyphens() : 0, (15695871 & 8388608) != 0 ? caption.paragraphStyle.getTextMotion() : null), function4, composer2, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9857b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54);
                }
                composerMo14944y.mo14933n();
                final Function2 composableLambda13 = composableLambdaM16516e;
                if (function4 == null) {
                    f3 = f13543c;
                } else {
                    f3 = f13542b;
                }
                Modifier modifierM5474t13 = SizeKt.m5474t(SelectableKt.m6835a(modifier2, z2, mutableInteractionSource2, RippleKt.m9987f(false, 0.0f, jM9416j, composerMo14944y, ((i5 >> 18) & 896) | 6, 2), z5, Role.m21687h(Role.INSTANCE.m21700g()), function0), f3);
                MeasurePolicy measurePolicyM5080h13 = BoxKt.m5080h(Alignment.INSTANCE.m16913e(), false);
                iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                MutableInteractionSource mutableInteractionSource16 = mutableInteractionSource2;
                CompositionLocalMap compositionLocalMapMo14923d13 = composerMo14944y.mo14923d();
                Modifier modifierM16934e13 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5474t13);
                ComposeUiNode.Companion companion13 = ComposeUiNode.INSTANCE;
                Function2 function18 = function4;
                function0M19969a = companion13.m19969a();
                Modifier modifier16 = modifier2;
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
                int i1111 = i5 >> 24;
                m9841e(jM9416j, jM17826l, z2, ComposableLambdaKt.m16516e(670576792, true, new Function3<Float, Composer, Integer, Unit>() { // from class: androidx.compose.material.NavigationRailKt$NavigationRailItem$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(3);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9855b(float f4, Composer composer2, int i20) {
                        if ((i20 & 6) == 0) {
                            i20 |= composer2.mo14939t(f4) ? 4 : 2;
                        }
                        if ((i20 & 19) == 18 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(670576792, i20, -1, "androidx.compose.material.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:248)");
                        }
                        if (z6) {
                            f4 = 1.0f;
                        }
                        NavigationRailKt.m9840d(function2, composableLambda13, f4, composer2, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                        m9855b(((Number) obj).floatValue(), (Composer) obj2, ((Number) obj3).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, (i1111 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i1111 & 14) | 3072 | ((i5 << 6) & 896));
                composerMo14944y.mo14926g();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                z7 = z5;
                function5 = function18;
                modifier3 = modifier16;
                j5 = jM17826l;
                mutableInteractionSource3 = mutableInteractionSource16;
            }
            z8 = z6;
            j6 = j5;
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final long j13 = jM9416j;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.NavigationRailKt$NavigationRailItem$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9856b(Composer composer2, int i20) {
                        NavigationRailKt.m9839c(z2, function0, function2, modifier3, z7, function5, z8, mutableInteractionSource3, j13, j6, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9856b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 24576;
        z5 = z3;
        i11 = 32 & i4;
        if (i11 != 0) {
            i5 |= 196608;
        } else if ((i3 & 196608) == 0) {
            if (composerMo14944y.mo14911N(function3)) {
                i12 = 131072;
            } else {
                i12 = 65536;
            }
            i5 |= i12;
        }
        i13 = i4 & 64;
        if (i13 != 0) {
            i5 |= 1572864;
            z6 = z4;
        } else {
            z6 = z4;
            if ((i3 & 1572864) == 0) {
                if (composerMo14944y.mo14938s(z6)) {
                    i14 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                } else {
                    i14 = 524288;
                }
                i5 |= i14;
            }
        }
        i15 = 128 & i4;
        if (i15 != 0) {
            i5 |= 12582912;
        } else if ((i3 & 12582912) == 0) {
            if (composerMo14944y.mo14935p(mutableInteractionSource)) {
                i16 = 8388608;
            } else {
                i16 = 4194304;
            }
            i5 |= i16;
        }
        if ((i3 & 100663296) != 0) {
            if ((i4 & 256) == 0) {
                i18 = 33554432;
            } else {
                i18 = 33554432;
            }
            i5 |= i18;
        }
        if ((805306368 & i3) == 0) {
            jM17826l = j4;
            if ((i4 & 512) == 0) {
                i17 = DriveFile.MODE_READ_ONLY;
            } else {
                i17 = DriveFile.MODE_READ_ONLY;
            }
            i5 |= i17;
        } else {
            jM17826l = j4;
        }
        if ((306783379 & i5) == 306783378) {
            composerMo14944y.mo14912O();
            composableLambdaM16516e = null;
            if ((i3 & 1) != 0) {
                if (i7 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if (i9 != 0) {
                    z5 = true;
                }
                if (i11 != 0) {
                    function4 = null;
                } else {
                    function4 = function3;
                }
                if (i13 != 0) {
                    z6 = true;
                }
                if (i15 != 0) {
                    mutableInteractionSource2 = null;
                } else {
                    mutableInteractionSource2 = mutableInteractionSource;
                }
                if ((256 & i4) != 0) {
                    jM9416j = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9416j();
                    i5 &= -234881025;
                } else {
                    jM9416j = j3;
                }
                if ((i4 & 512) != 0) {
                    i5 &= -1879048193;
                    jM17826l = Color.m17826l(((Color) composerMo14944y.mo14900C(ContentColorKt.m9483a())).getValue(), ContentAlpha.f12829a.m9480d(composerMo14944y, 6), 0.0f, 0.0f, 0.0f, 14, null);
                }
            } else {
                if (i7 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if (i9 != 0) {
                    z5 = true;
                }
                if (i11 != 0) {
                    function4 = null;
                } else {
                    function4 = function3;
                }
                if (i13 != 0) {
                    z6 = true;
                }
                if (i15 != 0) {
                    mutableInteractionSource2 = null;
                } else {
                    mutableInteractionSource2 = mutableInteractionSource;
                }
                if ((256 & i4) != 0) {
                    jM9416j = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9416j();
                    i5 &= -234881025;
                } else {
                    jM9416j = j3;
                }
                if ((i4 & 512) != 0) {
                    i5 &= -1879048193;
                    jM17826l = Color.m17826l(((Color) composerMo14944y.mo14900C(ContentColorKt.m9483a())).getValue(), ContentAlpha.f12829a.m9480d(composerMo14944y, 6), 0.0f, 0.0f, 0.0f, 14, null);
                }
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-1813548445, i5, -1, "androidx.compose.material.NavigationRailItem (NavigationRail.kt:212)");
            }
            if (function4 == null) {
                composerMo14944y.mo14936q(1653256326);
            } else {
                composerMo14944y.mo14936q(1653256327);
                composableLambdaM16516e = ComposableLambdaKt.m16516e(-180398615, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.NavigationRailKt$NavigationRailItem$styledLabel$1$1
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9857b(Composer composer2, int i1112) {
                        if ((i1112 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-180398615, i1112, -1, "androidx.compose.material.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:215)");
                        }
                        TextStyle caption = MaterialTheme.f13391a.m9758c(composer2, 6).getCaption();
                        TextKt.m10465a(caption.m22422b((15695871 & 1) != 0 ? caption.spanStyle.m22277g() : 0L, (15695871 & 2) != 0 ? caption.spanStyle.getFontSize() : 0L, (15695871 & 4) != 0 ? caption.spanStyle.getFontWeight() : null, (15695871 & 8) != 0 ? caption.spanStyle.getFontStyle() : null, (15695871 & 16) != 0 ? caption.spanStyle.getFontSynthesis() : null, (15695871 & 32) != 0 ? caption.spanStyle.getFontFamily() : null, (15695871 & 64) != 0 ? caption.spanStyle.getFontFeatureSettings() : null, (15695871 & 128) != 0 ? caption.spanStyle.getLetterSpacing() : 0L, (15695871 & 256) != 0 ? caption.spanStyle.getBaselineShift() : null, (15695871 & 512) != 0 ? caption.spanStyle.getTextGeometricTransform() : null, (15695871 & 1024) != 0 ? caption.spanStyle.getLocaleList() : null, (15695871 & C13781a.f101803n) != 0 ? caption.spanStyle.getBackground() : 0L, (15695871 & 4096) != 0 ? caption.spanStyle.getTextDecoration() : null, (15695871 & Segment.SIZE) != 0 ? caption.spanStyle.getShadow() : null, (15695871 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? caption.spanStyle.getDrawStyle() : null, (15695871 & 32768) != 0 ? caption.paragraphStyle.getTextAlign() : TextAlign.INSTANCE.m23421a(), (15695871 & 65536) != 0 ? caption.paragraphStyle.getTextDirection() : 0, (15695871 & 131072) != 0 ? caption.paragraphStyle.getLineHeight() : 0L, (15695871 & 262144) != 0 ? caption.paragraphStyle.getTextIndent() : null, (15695871 & 524288) != 0 ? caption.platformStyle : null, (15695871 & ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) != 0 ? caption.paragraphStyle.getLineHeightStyle() : null, (15695871 & 2097152) != 0 ? caption.paragraphStyle.getLineBreak() : 0, (15695871 & 4194304) != 0 ? caption.paragraphStyle.getHyphens() : 0, (15695871 & 8388608) != 0 ? caption.paragraphStyle.getTextMotion() : null), function4, composer2, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9857b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54);
            }
            composerMo14944y.mo14933n();
            final Function2 composableLambda14 = composableLambdaM16516e;
            if (function4 == null) {
                f3 = f13543c;
            } else {
                f3 = f13542b;
            }
            Modifier modifierM5474t14 = SizeKt.m5474t(SelectableKt.m6835a(modifier2, z2, mutableInteractionSource2, RippleKt.m9987f(false, 0.0f, jM9416j, composerMo14944y, ((i5 >> 18) & 896) | 6, 2), z5, Role.m21687h(Role.INSTANCE.m21700g()), function0), f3);
            MeasurePolicy measurePolicyM5080h14 = BoxKt.m5080h(Alignment.INSTANCE.m16913e(), false);
            iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
            MutableInteractionSource mutableInteractionSource17 = mutableInteractionSource2;
            CompositionLocalMap compositionLocalMapMo14923d14 = composerMo14944y.mo14923d();
            Modifier modifierM16934e14 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5474t14);
            ComposeUiNode.Companion companion14 = ComposeUiNode.INSTANCE;
            Function2 function19 = function4;
            function0M19969a = companion14.m19969a();
            Modifier modifier17 = modifier2;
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
            int i1112 = i5 >> 24;
            m9841e(jM9416j, jM17826l, z2, ComposableLambdaKt.m16516e(670576792, true, new Function3<Float, Composer, Integer, Unit>() { // from class: androidx.compose.material.NavigationRailKt$NavigationRailItem$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(3);
                }

                /* JADX INFO: renamed from: b */
                public final void m9855b(float f4, Composer composer2, int i20) {
                    if ((i20 & 6) == 0) {
                        i20 |= composer2.mo14939t(f4) ? 4 : 2;
                    }
                    if ((i20 & 19) == 18 && composer2.mo14921b()) {
                        composer2.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(670576792, i20, -1, "androidx.compose.material.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:248)");
                    }
                    if (z6) {
                        f4 = 1.0f;
                    }
                    NavigationRailKt.m9840d(function2, composableLambda14, f4, composer2, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                    m9855b(((Number) obj).floatValue(), (Composer) obj2, ((Number) obj3).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54), composerMo14944y, (i1112 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i1112 & 14) | 3072 | ((i5 << 6) & 896));
            composerMo14944y.mo14926g();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            z7 = z5;
            function5 = function19;
            modifier3 = modifier17;
            j5 = jM17826l;
            mutableInteractionSource3 = mutableInteractionSource17;
        } else {
            composerMo14944y.mo14912O();
            composableLambdaM16516e = null;
            if ((i3 & 1) != 0) {
                if (i7 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if (i9 != 0) {
                    z5 = true;
                }
                if (i11 != 0) {
                    function4 = null;
                } else {
                    function4 = function3;
                }
                if (i13 != 0) {
                    z6 = true;
                }
                if (i15 != 0) {
                    mutableInteractionSource2 = null;
                } else {
                    mutableInteractionSource2 = mutableInteractionSource;
                }
                if ((256 & i4) != 0) {
                    jM9416j = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9416j();
                    i5 &= -234881025;
                } else {
                    jM9416j = j3;
                }
                if ((i4 & 512) != 0) {
                    i5 &= -1879048193;
                    jM17826l = Color.m17826l(((Color) composerMo14944y.mo14900C(ContentColorKt.m9483a())).getValue(), ContentAlpha.f12829a.m9480d(composerMo14944y, 6), 0.0f, 0.0f, 0.0f, 14, null);
                }
            } else {
                if (i7 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if (i9 != 0) {
                    z5 = true;
                }
                if (i11 != 0) {
                    function4 = null;
                } else {
                    function4 = function3;
                }
                if (i13 != 0) {
                    z6 = true;
                }
                if (i15 != 0) {
                    mutableInteractionSource2 = null;
                } else {
                    mutableInteractionSource2 = mutableInteractionSource;
                }
                if ((256 & i4) != 0) {
                    jM9416j = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9416j();
                    i5 &= -234881025;
                } else {
                    jM9416j = j3;
                }
                if ((i4 & 512) != 0) {
                    i5 &= -1879048193;
                    jM17826l = Color.m17826l(((Color) composerMo14944y.mo14900C(ContentColorKt.m9483a())).getValue(), ContentAlpha.f12829a.m9480d(composerMo14944y, 6), 0.0f, 0.0f, 0.0f, 14, null);
                }
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-1813548445, i5, -1, "androidx.compose.material.NavigationRailItem (NavigationRail.kt:212)");
            }
            if (function4 == null) {
                composerMo14944y.mo14936q(1653256326);
            } else {
                composerMo14944y.mo14936q(1653256327);
                composableLambdaM16516e = ComposableLambdaKt.m16516e(-180398615, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.NavigationRailKt$NavigationRailItem$styledLabel$1$1
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9857b(Composer composer2, int i1113) {
                        if ((i1113 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-180398615, i1113, -1, "androidx.compose.material.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:215)");
                        }
                        TextStyle caption = MaterialTheme.f13391a.m9758c(composer2, 6).getCaption();
                        TextKt.m10465a(caption.m22422b((15695871 & 1) != 0 ? caption.spanStyle.m22277g() : 0L, (15695871 & 2) != 0 ? caption.spanStyle.getFontSize() : 0L, (15695871 & 4) != 0 ? caption.spanStyle.getFontWeight() : null, (15695871 & 8) != 0 ? caption.spanStyle.getFontStyle() : null, (15695871 & 16) != 0 ? caption.spanStyle.getFontSynthesis() : null, (15695871 & 32) != 0 ? caption.spanStyle.getFontFamily() : null, (15695871 & 64) != 0 ? caption.spanStyle.getFontFeatureSettings() : null, (15695871 & 128) != 0 ? caption.spanStyle.getLetterSpacing() : 0L, (15695871 & 256) != 0 ? caption.spanStyle.getBaselineShift() : null, (15695871 & 512) != 0 ? caption.spanStyle.getTextGeometricTransform() : null, (15695871 & 1024) != 0 ? caption.spanStyle.getLocaleList() : null, (15695871 & C13781a.f101803n) != 0 ? caption.spanStyle.getBackground() : 0L, (15695871 & 4096) != 0 ? caption.spanStyle.getTextDecoration() : null, (15695871 & Segment.SIZE) != 0 ? caption.spanStyle.getShadow() : null, (15695871 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? caption.spanStyle.getDrawStyle() : null, (15695871 & 32768) != 0 ? caption.paragraphStyle.getTextAlign() : TextAlign.INSTANCE.m23421a(), (15695871 & 65536) != 0 ? caption.paragraphStyle.getTextDirection() : 0, (15695871 & 131072) != 0 ? caption.paragraphStyle.getLineHeight() : 0L, (15695871 & 262144) != 0 ? caption.paragraphStyle.getTextIndent() : null, (15695871 & 524288) != 0 ? caption.platformStyle : null, (15695871 & ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) != 0 ? caption.paragraphStyle.getLineHeightStyle() : null, (15695871 & 2097152) != 0 ? caption.paragraphStyle.getLineBreak() : 0, (15695871 & 4194304) != 0 ? caption.paragraphStyle.getHyphens() : 0, (15695871 & 8388608) != 0 ? caption.paragraphStyle.getTextMotion() : null), function4, composer2, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9857b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54);
            }
            composerMo14944y.mo14933n();
            final Function2 composableLambda15 = composableLambdaM16516e;
            if (function4 == null) {
                f3 = f13543c;
            } else {
                f3 = f13542b;
            }
            Modifier modifierM5474t15 = SizeKt.m5474t(SelectableKt.m6835a(modifier2, z2, mutableInteractionSource2, RippleKt.m9987f(false, 0.0f, jM9416j, composerMo14944y, ((i5 >> 18) & 896) | 6, 2), z5, Role.m21687h(Role.INSTANCE.m21700g()), function0), f3);
            MeasurePolicy measurePolicyM5080h15 = BoxKt.m5080h(Alignment.INSTANCE.m16913e(), false);
            iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
            MutableInteractionSource mutableInteractionSource18 = mutableInteractionSource2;
            CompositionLocalMap compositionLocalMapMo14923d15 = composerMo14944y.mo14923d();
            Modifier modifierM16934e15 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5474t15);
            ComposeUiNode.Companion companion15 = ComposeUiNode.INSTANCE;
            Function2 function110 = function4;
            function0M19969a = companion15.m19969a();
            Modifier modifier18 = modifier2;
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
            int i1113 = i5 >> 24;
            m9841e(jM9416j, jM17826l, z2, ComposableLambdaKt.m16516e(670576792, true, new Function3<Float, Composer, Integer, Unit>() { // from class: androidx.compose.material.NavigationRailKt$NavigationRailItem$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(3);
                }

                /* JADX INFO: renamed from: b */
                public final void m9855b(float f4, Composer composer2, int i20) {
                    if ((i20 & 6) == 0) {
                        i20 |= composer2.mo14939t(f4) ? 4 : 2;
                    }
                    if ((i20 & 19) == 18 && composer2.mo14921b()) {
                        composer2.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(670576792, i20, -1, "androidx.compose.material.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:248)");
                    }
                    if (z6) {
                        f4 = 1.0f;
                    }
                    NavigationRailKt.m9840d(function2, composableLambda15, f4, composer2, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                    m9855b(((Number) obj).floatValue(), (Composer) obj2, ((Number) obj3).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54), composerMo14944y, (i1113 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i1113 & 14) | 3072 | ((i5 << 6) & 896));
            composerMo14944y.mo14926g();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            z7 = z5;
            function5 = function110;
            modifier3 = modifier18;
            j5 = jM17826l;
            mutableInteractionSource3 = mutableInteractionSource18;
        }
        z8 = z6;
        j6 = j5;
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            final long j14 = jM9416j;
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.NavigationRailKt$NavigationRailItem$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m9856b(Composer composer2, int i20) {
                    NavigationRailKt.m9839c(z2, function0, function2, modifier3, z7, function5, z8, mutableInteractionSource3, j14, j6, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m9856b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final void m9840d(final Function2 function2, final Function2 function3, final float f3, Composer composer, final int i3) {
        int i4;
        Composer composerMo14944y = composer.mo14944y(-1903861684);
        if ((i3 & 6) == 0) {
            i4 = (composerMo14944y.mo14911N(function2) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= composerMo14944y.mo14911N(function3) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= composerMo14944y.mo14939t(f3) ? 256 : 128;
        }
        if ((i4 & 147) == 146 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
        } else {
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-1903861684, i4, -1, "androidx.compose.material.NavigationRailItemBaselineLayout (NavigationRail.kt:327)");
            }
            boolean z2 = ((i4 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) | ((i4 & 896) == 256);
            Object objMo14909L = composerMo14944y.mo14909L();
            if (z2 || objMo14909L == Composer.INSTANCE.m14946a()) {
                objMo14909L = new MeasurePolicy() { // from class: androidx.compose.material.NavigationRailKt$NavigationRailItemBaselineLayout$2$1
                    @Override // androidx.compose.p005ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: a */
                    public final MeasureResult mo2693a(MeasureScope measureScope, List list, long j3) {
                        Placeable placeableMo19637f0;
                        int size = list.size();
                        int i5 = 0;
                        for (int i6 = 0; i6 < size; i6++) {
                            Measurable measurable = (Measurable) list.get(i6);
                            if (Intrinsics.m151739e(LayoutIdKt.m19666a(measurable), "icon")) {
                                Placeable placeableMo19637f1 = measurable.mo19637f0(j3);
                                if (function3 != null) {
                                    int size2 = list.size();
                                    while (true) {
                                        if (i5 >= size2) {
                                            throw new NoSuchElementException("Collection contains no element matching the predicate.");
                                        }
                                        Measurable measurable2 = (Measurable) list.get(i5);
                                        if (Intrinsics.m151739e(LayoutIdKt.m19666a(measurable2), "label")) {
                                            placeableMo19637f0 = measurable2.mo19637f0(Constraints.m23510d(j3, 0, 0, 0, 0, 11, null));
                                            break;
                                        }
                                        i5++;
                                    }
                                } else {
                                    placeableMo19637f0 = null;
                                }
                                Placeable placeable = placeableMo19637f0;
                                if (function3 == null) {
                                    return NavigationRailKt.m9850n(measureScope, placeableMo19637f1, j3);
                                }
                                Intrinsics.m151741g(placeable);
                                return NavigationRailKt.m9851o(measureScope, placeable, placeableMo19637f1, j3, f3);
                            }
                        }
                        throw new NoSuchElementException("Collection contains no element matching the predicate.");
                    }

                    @Override // androidx.compose.p005ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: b */
                    public /* synthetic */ int mo2694b(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i5) {
                        return AbstractC1625c.m19868c(this, intrinsicMeasureScope, list, i5);
                    }

                    @Override // androidx.compose.p005ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: c */
                    public /* synthetic */ int mo2695c(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i5) {
                        return AbstractC1625c.m19869d(this, intrinsicMeasureScope, list, i5);
                    }

                    @Override // androidx.compose.p005ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: d */
                    public /* synthetic */ int mo2696d(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i5) {
                        return AbstractC1625c.m19866a(this, intrinsicMeasureScope, list, i5);
                    }

                    @Override // androidx.compose.p005ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: g */
                    public /* synthetic */ int mo2698g(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i5) {
                        return AbstractC1625c.m19867b(this, intrinsicMeasureScope, list, i5);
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
            function2.invoke(composerMo14944y, Integer.valueOf(i4 & 14));
            composerMo14944y.mo14926g();
            if (function3 != null) {
                composerMo14944y.mo14936q(531660717);
                Modifier modifierM17106a = AlphaKt.m17106a(LayoutIdKt.m19667b(companion, "label"), f3);
                MeasurePolicy measurePolicyM5080h2 = BoxKt.m5080h(companion3.m16923o(), false);
                int iM14891a3 = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d3 = composerMo14944y.mo14923d();
                Modifier modifierM16934e3 = ComposedModifierKt.m16934e(composerMo14944y, modifierM17106a);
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
                function3.invoke(composerMo14944y, Integer.valueOf((i4 >> 3) & 14));
                composerMo14944y.mo14926g();
                composerMo14944y.mo14933n();
            } else {
                composerMo14944y.mo14936q(531852917);
                composerMo14944y.mo14933n();
            }
            composerMo14944y.mo14926g();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        ScopeUpdateScope scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.NavigationRailKt$NavigationRailItemBaselineLayout$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m9858b(Composer composer2, int i5) {
                    NavigationRailKt.m9840d(function2, function3, f3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1));
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m9858b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static final void m9841e(final long j3, final long j4, final boolean z2, final Function3 function3, Composer composer, final int i3) {
        int i4;
        Composer composer2;
        Composer composerMo14944y = composer.mo14944y(-207161906);
        if ((i3 & 6) == 0) {
            i4 = (composerMo14944y.mo14941v(j3) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= composerMo14944y.mo14941v(j4) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= composerMo14944y.mo14938s(z2) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i4 |= composerMo14944y.mo14911N(function3) ? C13781a.f101803n : 1024;
        }
        if ((i4 & 1171) == 1170 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
            composer2 = composerMo14944y;
        } else {
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-207161906, i4, -1, "androidx.compose.material.NavigationRailTransition (NavigationRail.kt:295)");
            }
            composer2 = composerMo14944y;
            final State stateM3212d = AnimateAsStateKt.m3212d(z2 ? 1.0f : 0.0f, f13541a, 0.0f, null, null, composerMo14944y, 48, 28);
            long jM17854h = ColorKt.m17854h(j4, j3, m9842f(stateM3212d));
            CompositionLocalKt.m15170c(new ProvidedValue[]{ContentColorKt.m9483a().m15383d(Color.m17822h(Color.m17826l(jM17854h, 1.0f, 0.0f, 0.0f, 0.0f, 14, null))), ContentAlphaKt.m9481a().m15383d(Float.valueOf(Color.m17829o(jM17854h)))}, ComposableLambdaKt.m16516e(-1688205042, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.NavigationRailKt$NavigationRailTransition$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m9859b(Composer composer3, int i5) {
                    if ((i5 & 3) == 2 && composer3.mo14921b()) {
                        composer3.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1688205042, i5, -1, "androidx.compose.material.NavigationRailTransition.<anonymous> (NavigationRail.kt:307)");
                    }
                    function3.invoke(Float.valueOf(NavigationRailKt.m9842f(stateM3212d)), composer3, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m9859b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            }, composer2, 54), composer2, ProvidedValue.f24868i | 48);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        ScopeUpdateScope scopeUpdateScopeMo14898A = composer2.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.NavigationRailKt$NavigationRailTransition$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m9860b(Composer composer3, int i5) {
                    NavigationRailKt.m9841e(j3, j4, z2, function3, composer3, RecomposeScopeImplKt.m15433a(i3 | 1));
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m9860b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static final float m9842f(State state) {
        return ((Number) state.getValue()).floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public static final MeasureResult m9850n(MeasureScope measureScope, final Placeable placeable, long j3) {
        final int iMax = Math.max(0, (Constraints.m23518l(j3) - placeable.getWidth()) / 2);
        final int iMax2 = Math.max(0, (Constraints.m23517k(j3) - placeable.getHeight()) / 2);
        return AbstractC1627e.m19872b(measureScope, Constraints.m23518l(j3), Constraints.m23517k(j3), null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.material.NavigationRailKt$placeIcon$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m9861b(Placeable.PlacementScope placementScope) {
                Placeable.PlacementScope.m19800m(placementScope, placeable, iMax, iMax2, 0.0f, 4, null);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m9861b((Placeable.PlacementScope) obj);
                return Unit.f175455a;
            }
        }, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public static final MeasureResult m9851o(MeasureScope measureScope, final Placeable placeable, final Placeable placeable2, long j3, final float f3) {
        final int iM23517k = (Constraints.m23517k(j3) - placeable.mo19640g0(AlignmentLineKt.m19573b())) - measureScope.mo4391b1(f13546f);
        final int iM23518l = (Constraints.m23518l(j3) - placeable.getWidth()) / 2;
        final int iMo4391b1 = measureScope.mo4391b1(f13547g);
        int iM23517k2 = (Constraints.m23517k(j3) - placeable2.getHeight()) / 2;
        final int iM23518l2 = (Constraints.m23518l(j3) - placeable2.getWidth()) / 2;
        final int iD = MathKt.m151831d((iM23517k2 - iMo4391b1) * (1 - f3));
        return AbstractC1627e.m19872b(measureScope, Constraints.m23518l(j3), Constraints.m23517k(j3), null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.material.NavigationRailKt$placeLabelAndIcon$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m9862b(Placeable.PlacementScope placementScope) {
                if (f3 != 0.0f) {
                    Placeable.PlacementScope.m19800m(placementScope, placeable, iM23518l, iM23517k + iD, 0.0f, 4, null);
                }
                Placeable.PlacementScope.m19800m(placementScope, placeable2, iM23518l2, iMo4391b1 + iD, 0.0f, 4, null);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m9862b((Placeable.PlacementScope) obj);
                return Unit.f175455a;
            }
        }, 4, null);
    }
}
