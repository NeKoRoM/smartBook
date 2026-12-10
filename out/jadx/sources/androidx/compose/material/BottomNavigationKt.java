package androidx.compose.material;

import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.animation.core.TweenSpec;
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
import androidx.compose.p005ui.unit.ConstraintsKt;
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
import kotlin.ranges.RangesKt;
import okhttp3.internal.http2.Http2;
import okio.Segment;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\u001a`\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\u001c\u0010\u000e\u001a\u0018\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t¢\u0006\u0002\b\f¢\u0006\u0002\b\rH\u0007ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001aX\u0010\u0011\u001a\u00020\u000b2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\u001c\u0010\u000e\u001a\u0018\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t¢\u0006\u0002\b\f¢\u0006\u0002\b\rH\u0007ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0094\u0001\u0010\u001f\u001a\u00020\u000b*\u00020\n2\u0006\u0010\u0014\u001a\u00020\u00132\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00152\u0011\u0010\u0017\u001a\r\u0012\u0004\u0012\u00020\u000b0\u0015¢\u0006\u0002\b\f2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0018\u001a\u00020\u00132\u0015\b\u0002\u0010\u0019\u001a\u000f\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0015¢\u0006\u0002\b\f2\b\b\u0002\u0010\u001a\u001a\u00020\u00132\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\b\b\u0002\u0010\u001d\u001a\u00020\u00042\b\b\u0002\u0010\u001e\u001a\u00020\u0004H\u0007ø\u0001\u0000¢\u0006\u0004\b\u001f\u0010 \u001aR\u0010'\u001a\u00020\u000b2\u0006\u0010!\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00132&\u0010\u000e\u001a\"\u0012\u0013\u0012\u00110#¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(&\u0012\u0004\u0012\u00020\u000b0\t¢\u0006\u0002\b\fH\u0003ø\u0001\u0000¢\u0006\u0004\b'\u0010(\u001aA\u0010*\u001a\u00020\u000b2\u0011\u0010\u0017\u001a\r\u0012\u0004\u0012\u00020\u000b0\u0015¢\u0006\u0002\b\f2\u0013\u0010\u0019\u001a\u000f\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0015¢\u0006\u0002\b\f2\b\b\u0001\u0010)\u001a\u00020#H\u0003¢\u0006\u0004\b*\u0010+\u001a&\u00102\u001a\u000201*\u00020,2\u0006\u0010.\u001a\u00020-2\u0006\u00100\u001a\u00020/H\u0002ø\u0001\u0000¢\u0006\u0004\b2\u00103\u001a8\u00105\u001a\u000201*\u00020,2\u0006\u00104\u001a\u00020-2\u0006\u0010.\u001a\u00020-2\u0006\u00100\u001a\u00020/2\b\b\u0001\u0010)\u001a\u00020#H\u0002ø\u0001\u0000¢\u0006\u0004\b5\u00106\"\u001a\u00109\u001a\b\u0012\u0004\u0012\u00020#078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u00108\"\u0014\u0010;\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010:\"\u0014\u0010<\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010:\"\u0014\u0010=\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010:\"\u0014\u0010?\u001a\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010>\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006@²\u0006\f\u0010&\u001a\u00020#8\nX\u008a\u0084\u0002"}, m150671d2 = {"Landroidx/compose/foundation/layout/WindowInsets;", "windowInsets", "Landroidx/compose/ui/Modifier;", "modifier", "Landroidx/compose/ui/graphics/Color;", TtmlNode.ATTR_TTS_BACKGROUND_COLOR, "contentColor", "Landroidx/compose/ui/unit/Dp;", "elevation", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/RowScope;", "", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "content", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/foundation/layout/WindowInsets;Landroidx/compose/ui/Modifier;JJFLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "a", "(Landroidx/compose/ui/Modifier;JJFLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "", "selected", "Lkotlin/Function0;", "onClick", "icon", "enabled", "label", "alwaysShowLabel", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "interactionSource", "selectedContentColor", "unselectedContentColor", "c", "(Landroidx/compose/foundation/layout/RowScope;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/Modifier;ZLkotlin/jvm/functions/Function2;ZLandroidx/compose/foundation/interaction/MutableInteractionSource;JJLandroidx/compose/runtime/Composer;III)V", "activeColor", "inactiveColor", "", "Lkotlin/ParameterName;", "name", "animationProgress", "e", "(JJZLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;I)V", "iconPositionAnimationProgress", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;FLandroidx/compose/runtime/Composer;I)V", "Landroidx/compose/ui/layout/MeasureScope;", "Landroidx/compose/ui/layout/Placeable;", "iconPlaceable", "Landroidx/compose/ui/unit/Constraints;", "constraints", "Landroidx/compose/ui/layout/MeasureResult;", "m", "(Landroidx/compose/ui/layout/MeasureScope;Landroidx/compose/ui/layout/Placeable;J)Landroidx/compose/ui/layout/MeasureResult;", "labelPlaceable", C13832nb.f102296q, "(Landroidx/compose/ui/layout/MeasureScope;Landroidx/compose/ui/layout/Placeable;Landroidx/compose/ui/layout/Placeable;JF)Landroidx/compose/ui/layout/MeasureResult;", "Landroidx/compose/animation/core/TweenSpec;", "Landroidx/compose/animation/core/TweenSpec;", "BottomNavigationAnimationSpec", "F", "BottomNavigationHeight", "BottomNavigationItemHorizontalPadding", "CombinedItemTextBaseline", "Landroidx/compose/foundation/layout/WindowInsets;", "ZeroInsets", "material_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class BottomNavigationKt {

    /* JADX INFO: renamed from: a */
    private static final TweenSpec f12421a = new TweenSpec(300, 0, EasingKt.m3362d(), 2, null);

    /* JADX INFO: renamed from: b */
    private static final float f12422b = C1840Dp.m23553h(56);

    /* JADX INFO: renamed from: c */
    private static final float f12423c;

    /* JADX INFO: renamed from: d */
    private static final float f12424d;

    /* JADX INFO: renamed from: e */
    private static final WindowInsets f12425e;

    static {
        float f3 = 12;
        f12423c = C1840Dp.m23553h(f3);
        f12424d = C1840Dp.m23553h(f3);
        float f4 = 0;
        f12425e = WindowInsetsKt.m5552b(C1840Dp.m23553h(f4), C1840Dp.m23553h(f4), C1840Dp.m23553h(f4), C1840Dp.m23553h(f4));
    }

    /* JADX WARN: Code duplicated, block: B:47:0x007c  */
    /* JADX WARN: Code duplicated, block: B:48:0x0081  */
    /* JADX WARN: Code duplicated, block: B:50:0x0087  */
    /* JADX WARN: Code duplicated, block: B:52:0x008d  */
    /* JADX WARN: Code duplicated, block: B:53:0x0090  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:63:0x00af  */
    /* JADX WARN: Code duplicated, block: B:73:0x00c6 A[PHI: r2 r4 r5 r9
      0x00c6: PHI (r2v5 androidx.compose.ui.Modifier) = (r2v2 androidx.compose.ui.Modifier), (r2v8 androidx.compose.ui.Modifier) binds: [B:84:0x00f2, B:72:0x00c5] A[DONT_GENERATE, DONT_INLINE]
      0x00c6: PHI (r4v18 int) = (r4v14 int), (r4v20 int) binds: [B:84:0x00f2, B:72:0x00c5] A[DONT_GENERATE, DONT_INLINE]
      0x00c6: PHI (r5v6 long) = (r5v3 long), (r5v2 long) binds: [B:84:0x00f2, B:72:0x00c5] A[DONT_GENERATE, DONT_INLINE]
      0x00c6: PHI (r9v10 long) = (r9v2 long), (r9v1 long) binds: [B:84:0x00f2, B:72:0x00c5] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:75:0x00cd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:76:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:77:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:80:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:83:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:85:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:88:0x0105  */
    /* JADX WARN: Code duplicated, block: B:91:0x0136  */
    /* JADX WARN: Code duplicated, block: B:95:0x0140  */
    /* JADX WARN: Code duplicated, block: B:97:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    public static final void m9253a(Modifier modifier, long j3, long j4, float f3, final Function3 function3, Composer composer, final int i3, final int i4) {
        Modifier modifier2;
        int i5;
        long jM9436d;
        long jM9434b;
        float f4;
        int i6;
        Modifier modifier3;
        float fM9252a;
        int i7;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        Composer composerMo14944y = composer.mo14944y(456489494);
        int i8 = i4 & 1;
        if (i8 != 0) {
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
                jM9436d = j3;
                int i9 = composerMo14944y.mo14941v(jM9436d) ? 32 : 16;
                i5 |= i9;
            } else {
                jM9436d = j3;
            }
            i5 |= i9;
        } else {
            jM9436d = j3;
        }
        if ((i3 & 384) == 0) {
            jM9434b = j4;
            i5 |= ((i4 & 4) == 0 && composerMo14944y.mo14941v(jM9434b)) ? 256 : 128;
        } else {
            jM9434b = j4;
        }
        int i10 = i4 & 8;
        if (i10 == 0) {
            if ((i3 & 3072) == 0) {
                f4 = f3;
                i5 |= composerMo14944y.mo14939t(f4) ? C13781a.f101803n : 1024;
            }
            if ((i4 & 16) != 0) {
                i5 |= 24576;
            } else if ((i3 & 24576) == 0) {
                if (composerMo14944y.mo14911N(function3)) {
                    i6 = Http2.INITIAL_MAX_FRAME_SIZE;
                } else {
                    i6 = Segment.SIZE;
                }
                i5 |= i6;
            }
            if ((i5 & 9363) == 9362 || !composerMo14944y.mo14921b()) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0 || composerMo14944y.mo14931l()) {
                    if (i8 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i4 & 2) != 0) {
                        jM9436d = ColorsKt.m9436d(MaterialTheme.f13391a.m9756a(composerMo14944y, 6));
                        i5 &= -113;
                    }
                    if ((i4 & 4) != 0) {
                        jM9434b = ColorsKt.m9434b(jM9436d, composerMo14944y, (i5 >> 3) & 14);
                        i5 &= -897;
                    }
                    if (i10 != 0) {
                        fM9252a = BottomNavigationDefaults.f12419a.m9252a();
                    }
                    long j5 = jM9434b;
                    i7 = i5;
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(456489494, i7, -1, "androidx.compose.material.BottomNavigation (BottomNavigation.kt:160)");
                    }
                    int i11 = i7 << 3;
                    m9254b(f12425e, modifier3, jM9436d, j5, fM9252a, function3, composerMo14944y, (i11 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6 | (i11 & 896) | (i11 & 7168) | (57344 & i11) | (i11 & 458752), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    jM9434b = j5;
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
                fM9252a = f4;
                long j6 = jM9434b;
                i7 = i5;
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(456489494, i7, -1, "androidx.compose.material.BottomNavigation (BottomNavigation.kt:160)");
                }
                int i12 = i7 << 3;
                m9254b(f12425e, modifier3, jM9436d, j6, fM9252a, function3, composerMo14944y, (i12 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6 | (i12 & 896) | (i12 & 7168) | (57344 & i12) | (i12 & 458752), 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                jM9434b = j6;
            } else {
                composerMo14944y.mo14930k();
                modifier3 = modifier2;
                fM9252a = f4;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier4 = modifier3;
                final long j7 = jM9436d;
                final long j8 = jM9434b;
                final float f5 = fM9252a;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.BottomNavigationKt$BottomNavigation$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9269b(Composer composer2, int i13) {
                        BottomNavigationKt.m9253a(modifier4, j7, j8, f5, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9269b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 3072;
        f4 = f3;
        if ((i4 & 16) != 0) {
            i5 |= 24576;
        } else if ((i3 & 24576) == 0) {
            if (composerMo14944y.mo14911N(function3)) {
                i6 = Http2.INITIAL_MAX_FRAME_SIZE;
            } else {
                i6 = Segment.SIZE;
            }
            i5 |= i6;
        }
        if ((i5 & 9363) == 9362) {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i8 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if ((i4 & 2) != 0) {
                    jM9436d = ColorsKt.m9436d(MaterialTheme.f13391a.m9756a(composerMo14944y, 6));
                    i5 &= -113;
                }
                if ((i4 & 4) != 0) {
                    jM9434b = ColorsKt.m9434b(jM9436d, composerMo14944y, (i5 >> 3) & 14);
                    i5 &= -897;
                }
                if (i10 != 0) {
                    fM9252a = BottomNavigationDefaults.f12419a.m9252a();
                } else {
                    fM9252a = f4;
                }
            } else {
                if (i8 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if ((i4 & 2) != 0) {
                    jM9436d = ColorsKt.m9436d(MaterialTheme.f13391a.m9756a(composerMo14944y, 6));
                    i5 &= -113;
                }
                if ((i4 & 4) != 0) {
                    jM9434b = ColorsKt.m9434b(jM9436d, composerMo14944y, (i5 >> 3) & 14);
                    i5 &= -897;
                }
                if (i10 != 0) {
                    fM9252a = BottomNavigationDefaults.f12419a.m9252a();
                } else {
                    fM9252a = f4;
                }
            }
            long j9 = jM9434b;
            i7 = i5;
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(456489494, i7, -1, "androidx.compose.material.BottomNavigation (BottomNavigation.kt:160)");
            }
            int i13 = i7 << 3;
            m9254b(f12425e, modifier3, jM9436d, j9, fM9252a, function3, composerMo14944y, (i13 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6 | (i13 & 896) | (i13 & 7168) | (57344 & i13) | (i13 & 458752), 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            jM9434b = j9;
        } else {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i8 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if ((i4 & 2) != 0) {
                    jM9436d = ColorsKt.m9436d(MaterialTheme.f13391a.m9756a(composerMo14944y, 6));
                    i5 &= -113;
                }
                if ((i4 & 4) != 0) {
                    jM9434b = ColorsKt.m9434b(jM9436d, composerMo14944y, (i5 >> 3) & 14);
                    i5 &= -897;
                }
                if (i10 != 0) {
                    fM9252a = BottomNavigationDefaults.f12419a.m9252a();
                } else {
                    fM9252a = f4;
                }
            } else {
                if (i8 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if ((i4 & 2) != 0) {
                    jM9436d = ColorsKt.m9436d(MaterialTheme.f13391a.m9756a(composerMo14944y, 6));
                    i5 &= -113;
                }
                if ((i4 & 4) != 0) {
                    jM9434b = ColorsKt.m9434b(jM9436d, composerMo14944y, (i5 >> 3) & 14);
                    i5 &= -897;
                }
                if (i10 != 0) {
                    fM9252a = BottomNavigationDefaults.f12419a.m9252a();
                } else {
                    fM9252a = f4;
                }
            }
            long j10 = jM9434b;
            i7 = i5;
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(456489494, i7, -1, "androidx.compose.material.BottomNavigation (BottomNavigation.kt:160)");
            }
            int i14 = i7 << 3;
            m9254b(f12425e, modifier3, jM9436d, j10, fM9252a, function3, composerMo14944y, (i14 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6 | (i14 & 896) | (i14 & 7168) | (57344 & i14) | (i14 & 458752), 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            jM9434b = j10;
        }
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            final Modifier modifier5 = modifier3;
            final long j11 = jM9436d;
            final long j12 = jM9434b;
            final float f6 = fM9252a;
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.BottomNavigationKt$BottomNavigation$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m9269b(Composer composer2, int i15) {
                    BottomNavigationKt.m9253a(modifier5, j11, j12, f6, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m9269b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x015c  */
    /* JADX WARN: Code duplicated, block: B:105:0x0169  */
    /* JADX WARN: Code duplicated, block: B:107:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0045  */
    /* JADX WARN: Code duplicated, block: B:28:0x0049  */
    /* JADX WARN: Code duplicated, block: B:30:0x0051  */
    /* JADX WARN: Code duplicated, block: B:31:0x0054  */
    /* JADX WARN: Code duplicated, block: B:34:0x005a  */
    /* JADX WARN: Code duplicated, block: B:37:0x0060  */
    /* JADX WARN: Code duplicated, block: B:39:0x0064  */
    /* JADX WARN: Code duplicated, block: B:41:0x006c  */
    /* JADX WARN: Code duplicated, block: B:42:0x006f  */
    /* JADX WARN: Code duplicated, block: B:45:0x0075  */
    /* JADX WARN: Code duplicated, block: B:48:0x007b  */
    /* JADX WARN: Code duplicated, block: B:50:0x0080  */
    /* JADX WARN: Code duplicated, block: B:52:0x0084  */
    /* JADX WARN: Code duplicated, block: B:54:0x008c  */
    /* JADX WARN: Code duplicated, block: B:55:0x008f  */
    /* JADX WARN: Code duplicated, block: B:59:0x0098  */
    /* JADX WARN: Code duplicated, block: B:60:0x009a  */
    /* JADX WARN: Code duplicated, block: B:62:0x009e  */
    /* JADX WARN: Code duplicated, block: B:64:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:65:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:69:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:73:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:75:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:84:0x00de A[PHI: r3 r5 r6 r10
      0x00de: PHI (r3v24 int) = (r3v18 int), (r3v25 int), (r3v26 int) binds: [B:94:0x010a, B:82:0x00da, B:83:0x00dc] A[DONT_GENERATE, DONT_INLINE]
      0x00de: PHI (r5v6 androidx.compose.ui.Modifier) = (r5v3 androidx.compose.ui.Modifier), (r5v2 androidx.compose.ui.Modifier), (r5v2 androidx.compose.ui.Modifier) binds: [B:94:0x010a, B:82:0x00da, B:83:0x00dc] A[DONT_GENERATE, DONT_INLINE]
      0x00de: PHI (r6v11 long) = (r6v7 long), (r6v6 long), (r6v6 long) binds: [B:94:0x010a, B:82:0x00da, B:83:0x00dc] A[DONT_GENERATE, DONT_INLINE]
      0x00de: PHI (r10v11 long) = (r10v3 long), (r10v2 long), (r10v2 long) binds: [B:94:0x010a, B:82:0x00da, B:83:0x00dc] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:86:0x00e6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:87:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:90:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:93:0x0100  */
    /* JADX WARN: Code duplicated, block: B:95:0x010c  */
    /* JADX WARN: Code duplicated, block: B:98:0x011e  */
    /* JADX INFO: renamed from: b */
    public static final void m9254b(final WindowInsets windowInsets, Modifier modifier, long j3, long j4, float f3, final Function3 function3, Composer composer, final int i3, final int i4) {
        int i5;
        Modifier modifier2;
        long jM9436d;
        long jM9434b;
        int i6;
        float f4;
        int i7;
        int i8;
        float fM9252a;
        int i9;
        final long j5;
        final float f5;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        Composer composerMo14944y = composer.mo14944y(-1278406810);
        if ((i4 & 1) != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = (composerMo14944y.mo14935p(windowInsets) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        int i10 = i4 & 2;
        if (i10 == 0) {
            if ((i3 & 48) == 0) {
                modifier2 = modifier;
                i5 |= composerMo14944y.mo14935p(modifier2) ? 32 : 16;
            }
            if ((i3 & 384) == 0) {
                if ((i4 & 4) == 0) {
                    jM9436d = j3;
                    int i11 = composerMo14944y.mo14941v(jM9436d) ? 256 : 128;
                    i5 |= i11;
                } else {
                    jM9436d = j3;
                }
                i5 |= i11;
            } else {
                jM9436d = j3;
            }
            if ((i3 & 3072) == 0) {
                if ((i4 & 8) == 0) {
                    jM9434b = j4;
                    int i12 = composerMo14944y.mo14941v(jM9434b) ? C13781a.f101803n : 1024;
                    i5 |= i12;
                } else {
                    jM9434b = j4;
                }
                i5 |= i12;
            } else {
                jM9434b = j4;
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
                if ((i4 & 32) != 0) {
                    i5 |= 196608;
                } else if ((i3 & 196608) == 0) {
                    if (composerMo14944y.mo14911N(function3)) {
                        i8 = 131072;
                    } else {
                        i8 = 65536;
                    }
                    i5 |= i8;
                }
                if ((74899 & i5) == 74898 || !composerMo14944y.mo14921b()) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0 || composerMo14944y.mo14931l()) {
                        if (i10 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if ((i4 & 4) != 0) {
                            jM9436d = ColorsKt.m9436d(MaterialTheme.f13391a.m9756a(composerMo14944y, 6));
                            i5 &= -897;
                        }
                        if ((i4 & 8) != 0) {
                            jM9434b = ColorsKt.m9434b(jM9436d, composerMo14944y, (i5 >> 6) & 14);
                            i5 &= -7169;
                        }
                        if (i6 != 0) {
                            fM9252a = BottomNavigationDefaults.f12419a.m9252a();
                        }
                        long j6 = jM9434b;
                        i9 = i5;
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1278406810, i9, -1, "androidx.compose.material.BottomNavigation (BottomNavigation.kt:105)");
                        }
                        SurfaceKt.m10177a(modifier2, null, jM9436d, j6, null, fM9252a, ComposableLambdaKt.m16516e(-352628062, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.BottomNavigationKt$BottomNavigation$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9267b(Composer composer2, int i13) {
                                if ((i13 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-352628062, i13, -1, "androidx.compose.material.BottomNavigation.<anonymous> (BottomNavigation.kt:112)");
                                }
                                Modifier modifierM6833a = SelectableGroupKt.m6833a(SizeKt.m5456b(WindowInsetsPaddingKt.m5579d(SizeKt.m5462h(Modifier.INSTANCE, 0.0f, 1, null), windowInsets), 0.0f, BottomNavigationKt.f12422b, 1, null));
                                Arrangement.HorizontalOrVertical horizontalOrVerticalM5024e = Arrangement.f7231a.m5024e();
                                Function3 function4 = function3;
                                MeasurePolicy measurePolicyM5432b = RowKt.m5432b(horizontalOrVerticalM5024e, Alignment.INSTANCE.m16920l(), composer2, 6);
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
                                m9267b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, ((i9 >> 3) & 14) | 1572864 | (i9 & 896) | (i9 & 7168) | ((i9 << 3) & 458752), 18);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        jM9434b = j6;
                        j5 = jM9436d;
                        f5 = fM9252a;
                    } else {
                        composerMo14944y.mo14930k();
                        if ((i4 & 4) != 0) {
                            i5 &= -897;
                        }
                        if ((i4 & 8) != 0) {
                            i5 &= -7169;
                        }
                    }
                    fM9252a = f4;
                    long j7 = jM9434b;
                    i9 = i5;
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1278406810, i9, -1, "androidx.compose.material.BottomNavigation (BottomNavigation.kt:105)");
                    }
                    SurfaceKt.m10177a(modifier2, null, jM9436d, j7, null, fM9252a, ComposableLambdaKt.m16516e(-352628062, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.BottomNavigationKt$BottomNavigation$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9267b(Composer composer2, int i13) {
                            if ((i13 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-352628062, i13, -1, "androidx.compose.material.BottomNavigation.<anonymous> (BottomNavigation.kt:112)");
                            }
                            Modifier modifierM6833a = SelectableGroupKt.m6833a(SizeKt.m5456b(WindowInsetsPaddingKt.m5579d(SizeKt.m5462h(Modifier.INSTANCE, 0.0f, 1, null), windowInsets), 0.0f, BottomNavigationKt.f12422b, 1, null));
                            Arrangement.HorizontalOrVertical horizontalOrVerticalM5024e = Arrangement.f7231a.m5024e();
                            Function3 function4 = function3;
                            MeasurePolicy measurePolicyM5432b = RowKt.m5432b(horizontalOrVerticalM5024e, Alignment.INSTANCE.m16920l(), composer2, 6);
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
                            m9267b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, ((i9 >> 3) & 14) | 1572864 | (i9 & 896) | (i9 & 7168) | ((i9 << 3) & 458752), 18);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    jM9434b = j7;
                    j5 = jM9436d;
                    f5 = fM9252a;
                } else {
                    composerMo14944y.mo14930k();
                    j5 = jM9436d;
                    f5 = f4;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier3 = modifier2;
                    final long j8 = jM9434b;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.BottomNavigationKt$BottomNavigation$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9268b(Composer composer2, int i13) {
                            BottomNavigationKt.m9254b(windowInsets, modifier3, j5, j8, f5, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9268b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 24576;
            f4 = f3;
            if ((i4 & 32) != 0) {
                i5 |= 196608;
            } else if ((i3 & 196608) == 0) {
                if (composerMo14944y.mo14911N(function3)) {
                    i8 = 131072;
                } else {
                    i8 = 65536;
                }
                i5 |= i8;
            }
            if ((74899 & i5) == 74898) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i10 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i4 & 4) != 0) {
                        jM9436d = ColorsKt.m9436d(MaterialTheme.f13391a.m9756a(composerMo14944y, 6));
                        i5 &= -897;
                    }
                    if ((i4 & 8) != 0) {
                        jM9434b = ColorsKt.m9434b(jM9436d, composerMo14944y, (i5 >> 6) & 14);
                        i5 &= -7169;
                    }
                    if (i6 != 0) {
                        fM9252a = BottomNavigationDefaults.f12419a.m9252a();
                    } else {
                        fM9252a = f4;
                    }
                } else {
                    if (i10 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i4 & 4) != 0) {
                        jM9436d = ColorsKt.m9436d(MaterialTheme.f13391a.m9756a(composerMo14944y, 6));
                        i5 &= -897;
                    }
                    if ((i4 & 8) != 0) {
                        jM9434b = ColorsKt.m9434b(jM9436d, composerMo14944y, (i5 >> 6) & 14);
                        i5 &= -7169;
                    }
                    if (i6 != 0) {
                        fM9252a = BottomNavigationDefaults.f12419a.m9252a();
                    } else {
                        fM9252a = f4;
                    }
                }
                long j9 = jM9434b;
                i9 = i5;
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1278406810, i9, -1, "androidx.compose.material.BottomNavigation (BottomNavigation.kt:105)");
                }
                SurfaceKt.m10177a(modifier2, null, jM9436d, j9, null, fM9252a, ComposableLambdaKt.m16516e(-352628062, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.BottomNavigationKt$BottomNavigation$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9267b(Composer composer2, int i13) {
                        if ((i13 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-352628062, i13, -1, "androidx.compose.material.BottomNavigation.<anonymous> (BottomNavigation.kt:112)");
                        }
                        Modifier modifierM6833a = SelectableGroupKt.m6833a(SizeKt.m5456b(WindowInsetsPaddingKt.m5579d(SizeKt.m5462h(Modifier.INSTANCE, 0.0f, 1, null), windowInsets), 0.0f, BottomNavigationKt.f12422b, 1, null));
                        Arrangement.HorizontalOrVertical horizontalOrVerticalM5024e = Arrangement.f7231a.m5024e();
                        Function3 function4 = function3;
                        MeasurePolicy measurePolicyM5432b = RowKt.m5432b(horizontalOrVerticalM5024e, Alignment.INSTANCE.m16920l(), composer2, 6);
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
                        m9267b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, ((i9 >> 3) & 14) | 1572864 | (i9 & 896) | (i9 & 7168) | ((i9 << 3) & 458752), 18);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                jM9434b = j9;
                j5 = jM9436d;
                f5 = fM9252a;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i10 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i4 & 4) != 0) {
                        jM9436d = ColorsKt.m9436d(MaterialTheme.f13391a.m9756a(composerMo14944y, 6));
                        i5 &= -897;
                    }
                    if ((i4 & 8) != 0) {
                        jM9434b = ColorsKt.m9434b(jM9436d, composerMo14944y, (i5 >> 6) & 14);
                        i5 &= -7169;
                    }
                    if (i6 != 0) {
                        fM9252a = BottomNavigationDefaults.f12419a.m9252a();
                    } else {
                        fM9252a = f4;
                    }
                } else {
                    if (i10 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i4 & 4) != 0) {
                        jM9436d = ColorsKt.m9436d(MaterialTheme.f13391a.m9756a(composerMo14944y, 6));
                        i5 &= -897;
                    }
                    if ((i4 & 8) != 0) {
                        jM9434b = ColorsKt.m9434b(jM9436d, composerMo14944y, (i5 >> 6) & 14);
                        i5 &= -7169;
                    }
                    if (i6 != 0) {
                        fM9252a = BottomNavigationDefaults.f12419a.m9252a();
                    } else {
                        fM9252a = f4;
                    }
                }
                long j10 = jM9434b;
                i9 = i5;
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1278406810, i9, -1, "androidx.compose.material.BottomNavigation (BottomNavigation.kt:105)");
                }
                SurfaceKt.m10177a(modifier2, null, jM9436d, j10, null, fM9252a, ComposableLambdaKt.m16516e(-352628062, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.BottomNavigationKt$BottomNavigation$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9267b(Composer composer2, int i13) {
                        if ((i13 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-352628062, i13, -1, "androidx.compose.material.BottomNavigation.<anonymous> (BottomNavigation.kt:112)");
                        }
                        Modifier modifierM6833a = SelectableGroupKt.m6833a(SizeKt.m5456b(WindowInsetsPaddingKt.m5579d(SizeKt.m5462h(Modifier.INSTANCE, 0.0f, 1, null), windowInsets), 0.0f, BottomNavigationKt.f12422b, 1, null));
                        Arrangement.HorizontalOrVertical horizontalOrVerticalM5024e = Arrangement.f7231a.m5024e();
                        Function3 function4 = function3;
                        MeasurePolicy measurePolicyM5432b = RowKt.m5432b(horizontalOrVerticalM5024e, Alignment.INSTANCE.m16920l(), composer2, 6);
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
                        m9267b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, ((i9 >> 3) & 14) | 1572864 | (i9 & 896) | (i9 & 7168) | ((i9 << 3) & 458752), 18);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                jM9434b = j10;
                j5 = jM9436d;
                f5 = fM9252a;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier4 = modifier2;
                final long j11 = jM9434b;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.BottomNavigationKt$BottomNavigation$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9268b(Composer composer2, int i13) {
                        BottomNavigationKt.m9254b(windowInsets, modifier4, j5, j11, f5, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9268b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 48;
        modifier2 = modifier;
        if ((i3 & 384) == 0) {
            if ((i4 & 4) == 0) {
                jM9436d = j3;
                if (composerMo14944y.mo14941v(jM9436d)) {
                }
                i5 |= i11;
            } else {
                jM9436d = j3;
            }
            i5 |= i11;
        } else {
            jM9436d = j3;
        }
        if ((i3 & 3072) == 0) {
            if ((i4 & 8) == 0) {
                jM9434b = j4;
                if (composerMo14944y.mo14941v(jM9434b)) {
                }
                i5 |= i12;
            } else {
                jM9434b = j4;
            }
            i5 |= i12;
        } else {
            jM9434b = j4;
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
            if ((i4 & 32) != 0) {
                i5 |= 196608;
            } else if ((i3 & 196608) == 0) {
                if (composerMo14944y.mo14911N(function3)) {
                    i8 = 131072;
                } else {
                    i8 = 65536;
                }
                i5 |= i8;
            }
            if ((74899 & i5) == 74898) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i10 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i4 & 4) != 0) {
                        jM9436d = ColorsKt.m9436d(MaterialTheme.f13391a.m9756a(composerMo14944y, 6));
                        i5 &= -897;
                    }
                    if ((i4 & 8) != 0) {
                        jM9434b = ColorsKt.m9434b(jM9436d, composerMo14944y, (i5 >> 6) & 14);
                        i5 &= -7169;
                    }
                    if (i6 != 0) {
                        fM9252a = BottomNavigationDefaults.f12419a.m9252a();
                    } else {
                        fM9252a = f4;
                    }
                } else {
                    if (i10 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i4 & 4) != 0) {
                        jM9436d = ColorsKt.m9436d(MaterialTheme.f13391a.m9756a(composerMo14944y, 6));
                        i5 &= -897;
                    }
                    if ((i4 & 8) != 0) {
                        jM9434b = ColorsKt.m9434b(jM9436d, composerMo14944y, (i5 >> 6) & 14);
                        i5 &= -7169;
                    }
                    if (i6 != 0) {
                        fM9252a = BottomNavigationDefaults.f12419a.m9252a();
                    } else {
                        fM9252a = f4;
                    }
                }
                long j12 = jM9434b;
                i9 = i5;
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1278406810, i9, -1, "androidx.compose.material.BottomNavigation (BottomNavigation.kt:105)");
                }
                SurfaceKt.m10177a(modifier2, null, jM9436d, j12, null, fM9252a, ComposableLambdaKt.m16516e(-352628062, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.BottomNavigationKt$BottomNavigation$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9267b(Composer composer2, int i13) {
                        if ((i13 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-352628062, i13, -1, "androidx.compose.material.BottomNavigation.<anonymous> (BottomNavigation.kt:112)");
                        }
                        Modifier modifierM6833a = SelectableGroupKt.m6833a(SizeKt.m5456b(WindowInsetsPaddingKt.m5579d(SizeKt.m5462h(Modifier.INSTANCE, 0.0f, 1, null), windowInsets), 0.0f, BottomNavigationKt.f12422b, 1, null));
                        Arrangement.HorizontalOrVertical horizontalOrVerticalM5024e = Arrangement.f7231a.m5024e();
                        Function3 function4 = function3;
                        MeasurePolicy measurePolicyM5432b = RowKt.m5432b(horizontalOrVerticalM5024e, Alignment.INSTANCE.m16920l(), composer2, 6);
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
                        m9267b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, ((i9 >> 3) & 14) | 1572864 | (i9 & 896) | (i9 & 7168) | ((i9 << 3) & 458752), 18);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                jM9434b = j12;
                j5 = jM9436d;
                f5 = fM9252a;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i10 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i4 & 4) != 0) {
                        jM9436d = ColorsKt.m9436d(MaterialTheme.f13391a.m9756a(composerMo14944y, 6));
                        i5 &= -897;
                    }
                    if ((i4 & 8) != 0) {
                        jM9434b = ColorsKt.m9434b(jM9436d, composerMo14944y, (i5 >> 6) & 14);
                        i5 &= -7169;
                    }
                    if (i6 != 0) {
                        fM9252a = BottomNavigationDefaults.f12419a.m9252a();
                    } else {
                        fM9252a = f4;
                    }
                } else {
                    if (i10 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i4 & 4) != 0) {
                        jM9436d = ColorsKt.m9436d(MaterialTheme.f13391a.m9756a(composerMo14944y, 6));
                        i5 &= -897;
                    }
                    if ((i4 & 8) != 0) {
                        jM9434b = ColorsKt.m9434b(jM9436d, composerMo14944y, (i5 >> 6) & 14);
                        i5 &= -7169;
                    }
                    if (i6 != 0) {
                        fM9252a = BottomNavigationDefaults.f12419a.m9252a();
                    } else {
                        fM9252a = f4;
                    }
                }
                long j13 = jM9434b;
                i9 = i5;
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1278406810, i9, -1, "androidx.compose.material.BottomNavigation (BottomNavigation.kt:105)");
                }
                SurfaceKt.m10177a(modifier2, null, jM9436d, j13, null, fM9252a, ComposableLambdaKt.m16516e(-352628062, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.BottomNavigationKt$BottomNavigation$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9267b(Composer composer2, int i13) {
                        if ((i13 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-352628062, i13, -1, "androidx.compose.material.BottomNavigation.<anonymous> (BottomNavigation.kt:112)");
                        }
                        Modifier modifierM6833a = SelectableGroupKt.m6833a(SizeKt.m5456b(WindowInsetsPaddingKt.m5579d(SizeKt.m5462h(Modifier.INSTANCE, 0.0f, 1, null), windowInsets), 0.0f, BottomNavigationKt.f12422b, 1, null));
                        Arrangement.HorizontalOrVertical horizontalOrVerticalM5024e = Arrangement.f7231a.m5024e();
                        Function3 function4 = function3;
                        MeasurePolicy measurePolicyM5432b = RowKt.m5432b(horizontalOrVerticalM5024e, Alignment.INSTANCE.m16920l(), composer2, 6);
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
                        m9267b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, ((i9 >> 3) & 14) | 1572864 | (i9 & 896) | (i9 & 7168) | ((i9 << 3) & 458752), 18);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                jM9434b = j13;
                j5 = jM9436d;
                f5 = fM9252a;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier5 = modifier2;
                final long j14 = jM9434b;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.BottomNavigationKt$BottomNavigation$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9268b(Composer composer2, int i13) {
                        BottomNavigationKt.m9254b(windowInsets, modifier5, j5, j14, f5, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9268b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 24576;
        f4 = f3;
        if ((i4 & 32) != 0) {
            i5 |= 196608;
        } else if ((i3 & 196608) == 0) {
            if (composerMo14944y.mo14911N(function3)) {
                i8 = 131072;
            } else {
                i8 = 65536;
            }
            i5 |= i8;
        }
        if ((74899 & i5) == 74898) {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i10 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if ((i4 & 4) != 0) {
                    jM9436d = ColorsKt.m9436d(MaterialTheme.f13391a.m9756a(composerMo14944y, 6));
                    i5 &= -897;
                }
                if ((i4 & 8) != 0) {
                    jM9434b = ColorsKt.m9434b(jM9436d, composerMo14944y, (i5 >> 6) & 14);
                    i5 &= -7169;
                }
                if (i6 != 0) {
                    fM9252a = BottomNavigationDefaults.f12419a.m9252a();
                } else {
                    fM9252a = f4;
                }
            } else {
                if (i10 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if ((i4 & 4) != 0) {
                    jM9436d = ColorsKt.m9436d(MaterialTheme.f13391a.m9756a(composerMo14944y, 6));
                    i5 &= -897;
                }
                if ((i4 & 8) != 0) {
                    jM9434b = ColorsKt.m9434b(jM9436d, composerMo14944y, (i5 >> 6) & 14);
                    i5 &= -7169;
                }
                if (i6 != 0) {
                    fM9252a = BottomNavigationDefaults.f12419a.m9252a();
                } else {
                    fM9252a = f4;
                }
            }
            long j15 = jM9434b;
            i9 = i5;
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-1278406810, i9, -1, "androidx.compose.material.BottomNavigation (BottomNavigation.kt:105)");
            }
            SurfaceKt.m10177a(modifier2, null, jM9436d, j15, null, fM9252a, ComposableLambdaKt.m16516e(-352628062, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.BottomNavigationKt$BottomNavigation$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m9267b(Composer composer2, int i13) {
                    if ((i13 & 3) == 2 && composer2.mo14921b()) {
                        composer2.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-352628062, i13, -1, "androidx.compose.material.BottomNavigation.<anonymous> (BottomNavigation.kt:112)");
                    }
                    Modifier modifierM6833a = SelectableGroupKt.m6833a(SizeKt.m5456b(WindowInsetsPaddingKt.m5579d(SizeKt.m5462h(Modifier.INSTANCE, 0.0f, 1, null), windowInsets), 0.0f, BottomNavigationKt.f12422b, 1, null));
                    Arrangement.HorizontalOrVertical horizontalOrVerticalM5024e = Arrangement.f7231a.m5024e();
                    Function3 function4 = function3;
                    MeasurePolicy measurePolicyM5432b = RowKt.m5432b(horizontalOrVerticalM5024e, Alignment.INSTANCE.m16920l(), composer2, 6);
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
                    m9267b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54), composerMo14944y, ((i9 >> 3) & 14) | 1572864 | (i9 & 896) | (i9 & 7168) | ((i9 << 3) & 458752), 18);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            jM9434b = j15;
            j5 = jM9436d;
            f5 = fM9252a;
        } else {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i10 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if ((i4 & 4) != 0) {
                    jM9436d = ColorsKt.m9436d(MaterialTheme.f13391a.m9756a(composerMo14944y, 6));
                    i5 &= -897;
                }
                if ((i4 & 8) != 0) {
                    jM9434b = ColorsKt.m9434b(jM9436d, composerMo14944y, (i5 >> 6) & 14);
                    i5 &= -7169;
                }
                if (i6 != 0) {
                    fM9252a = BottomNavigationDefaults.f12419a.m9252a();
                } else {
                    fM9252a = f4;
                }
            } else {
                if (i10 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if ((i4 & 4) != 0) {
                    jM9436d = ColorsKt.m9436d(MaterialTheme.f13391a.m9756a(composerMo14944y, 6));
                    i5 &= -897;
                }
                if ((i4 & 8) != 0) {
                    jM9434b = ColorsKt.m9434b(jM9436d, composerMo14944y, (i5 >> 6) & 14);
                    i5 &= -7169;
                }
                if (i6 != 0) {
                    fM9252a = BottomNavigationDefaults.f12419a.m9252a();
                } else {
                    fM9252a = f4;
                }
            }
            long j16 = jM9434b;
            i9 = i5;
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-1278406810, i9, -1, "androidx.compose.material.BottomNavigation (BottomNavigation.kt:105)");
            }
            SurfaceKt.m10177a(modifier2, null, jM9436d, j16, null, fM9252a, ComposableLambdaKt.m16516e(-352628062, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.BottomNavigationKt$BottomNavigation$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m9267b(Composer composer2, int i13) {
                    if ((i13 & 3) == 2 && composer2.mo14921b()) {
                        composer2.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-352628062, i13, -1, "androidx.compose.material.BottomNavigation.<anonymous> (BottomNavigation.kt:112)");
                    }
                    Modifier modifierM6833a = SelectableGroupKt.m6833a(SizeKt.m5456b(WindowInsetsPaddingKt.m5579d(SizeKt.m5462h(Modifier.INSTANCE, 0.0f, 1, null), windowInsets), 0.0f, BottomNavigationKt.f12422b, 1, null));
                    Arrangement.HorizontalOrVertical horizontalOrVerticalM5024e = Arrangement.f7231a.m5024e();
                    Function3 function4 = function3;
                    MeasurePolicy measurePolicyM5432b = RowKt.m5432b(horizontalOrVerticalM5024e, Alignment.INSTANCE.m16920l(), composer2, 6);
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
                    m9267b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54), composerMo14944y, ((i9 >> 3) & 14) | 1572864 | (i9 & 896) | (i9 & 7168) | ((i9 << 3) & 458752), 18);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            jM9434b = j16;
            j5 = jM9436d;
            f5 = fM9252a;
        }
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            final Modifier modifier6 = modifier2;
            final long j17 = jM9434b;
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.BottomNavigationKt$BottomNavigation$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m9268b(Composer composer2, int i13) {
                    BottomNavigationKt.m9254b(windowInsets, modifier6, j5, j17, f5, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m9268b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x012c  */
    /* JADX WARN: Code duplicated, block: B:103:0x0137 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:107:0x013e  */
    /* JADX WARN: Code duplicated, block: B:110:0x0145  */
    /* JADX WARN: Code duplicated, block: B:112:0x014b  */
    /* JADX WARN: Code duplicated, block: B:115:0x0153  */
    /* JADX WARN: Code duplicated, block: B:117:0x0157  */
    /* JADX WARN: Code duplicated, block: B:120:0x0165  */
    /* JADX WARN: Code duplicated, block: B:126:0x0182  */
    /* JADX WARN: Code duplicated, block: B:128:0x018f  */
    /* JADX WARN: Code duplicated, block: B:138:0x01ad A[PHI: r0 r1 r2 r3 r7 r8 r13 r22
      0x01ad: PHI (r0v12 int) = (r0v4 int), (r0v13 int) binds: [B:158:0x01e5, B:137:0x01a5] A[DONT_GENERATE, DONT_INLINE]
      0x01ad: PHI (r1v21 int) = (r1v16 int), (r1v22 int) binds: [B:158:0x01e5, B:137:0x01a5] A[DONT_GENERATE, DONT_INLINE]
      0x01ad: PHI (r2v12 androidx.compose.foundation.interaction.MutableInteractionSource) = 
      (r2v3 androidx.compose.foundation.interaction.MutableInteractionSource)
      (r2v16 androidx.compose.foundation.interaction.MutableInteractionSource)
     binds: [B:158:0x01e5, B:137:0x01a5] A[DONT_GENERATE, DONT_INLINE]
      0x01ad: PHI (r3v6 boolean) = (r3v3 boolean), (r3v7 boolean) binds: [B:158:0x01e5, B:137:0x01a5] A[DONT_GENERATE, DONT_INLINE]
      0x01ad: PHI (r7v14 androidx.compose.ui.Modifier) = (r7v4 androidx.compose.ui.Modifier), (r7v16 androidx.compose.ui.Modifier) binds: [B:158:0x01e5, B:137:0x01a5] A[DONT_GENERATE, DONT_INLINE]
      0x01ad: PHI (r8v10 kotlin.jvm.functions.Function2) = (r8v3 kotlin.jvm.functions.Function2), (r8v2 kotlin.jvm.functions.Function2) binds: [B:158:0x01e5, B:137:0x01a5] A[DONT_GENERATE, DONT_INLINE]
      0x01ad: PHI (r13v11 boolean) = (r13v3 boolean), (r13v2 boolean) binds: [B:158:0x01e5, B:137:0x01a5] A[DONT_GENERATE, DONT_INLINE]
      0x01ad: PHI (r22v9 long) = (r22v6 long), (r22v10 long) binds: [B:158:0x01e5, B:137:0x01a5] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:139:0x01b0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:140:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:141:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:143:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:145:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:147:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:148:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:150:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:152:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:155:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:156:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:159:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:162:0x0214  */
    /* JADX WARN: Code duplicated, block: B:164:0x021e  */
    /* JADX WARN: Code duplicated, block: B:166:0x022c  */
    /* JADX WARN: Code duplicated, block: B:169:0x02be  */
    /* JADX WARN: Code duplicated, block: B:172:0x02ca  */
    /* JADX WARN: Code duplicated, block: B:173:0x02ce  */
    /* JADX WARN: Code duplicated, block: B:176:0x02ed  */
    /* JADX WARN: Code duplicated, block: B:178:0x02fb  */
    /* JADX WARN: Code duplicated, block: B:181:0x0349  */
    /* JADX WARN: Code duplicated, block: B:185:0x035c  */
    /* JADX WARN: Code duplicated, block: B:187:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x007c  */
    /* JADX WARN: Code duplicated, block: B:38:0x007f  */
    /* JADX WARN: Code duplicated, block: B:40:0x0083  */
    /* JADX WARN: Code duplicated, block: B:42:0x0089  */
    /* JADX WARN: Code duplicated, block: B:43:0x008c  */
    /* JADX WARN: Code duplicated, block: B:47:0x0093  */
    /* JADX WARN: Code duplicated, block: B:49:0x0098  */
    /* JADX WARN: Code duplicated, block: B:51:0x009c  */
    /* JADX WARN: Code duplicated, block: B:53:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:54:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:58:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:59:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:61:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:63:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:64:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:68:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:69:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:71:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:73:0x00de  */
    /* JADX WARN: Code duplicated, block: B:74:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:78:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:79:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:81:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:83:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:84:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:88:0x0108  */
    /* JADX WARN: Code duplicated, block: B:89:0x010d  */
    /* JADX WARN: Code duplicated, block: B:91:0x0113  */
    /* JADX WARN: Code duplicated, block: B:93:0x0119  */
    /* JADX WARN: Code duplicated, block: B:94:0x011c  */
    /* JADX WARN: Code duplicated, block: B:98:0x0126  */
    /* JADX INFO: renamed from: c */
    public static final void m9255c(final RowScope rowScope, final boolean z2, final Function0 function0, final Function2 function2, Modifier modifier, boolean z3, Function2 function3, boolean z4, MutableInteractionSource mutableInteractionSource, long j3, long j4, Composer composer, final int i3, final int i4, final int i5) {
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        boolean z5;
        int i11;
        int i12;
        final Function2 function4;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        ComposableLambda composableLambdaM16516e;
        Modifier modifier2;
        final boolean z6;
        MutableInteractionSource mutableInteractionSource2;
        long value;
        long jM17826l;
        int iM14891a;
        Function0 function0M19969a;
        Composer composerM15873a;
        Function2 function2M19970b;
        final Function2 function5;
        final MutableInteractionSource mutableInteractionSource3;
        final boolean z7;
        final long j5;
        final Modifier modifier3;
        final boolean z8;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        int i19;
        Composer composerMo14944y = composer.mo14944y(-1473735525);
        if ((Integer.MIN_VALUE & i5) != 0) {
            i6 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i6 = i3 | (composerMo14944y.mo14935p(rowScope) ? 4 : 2);
        } else {
            i6 = i3;
        }
        if ((i5 & 1) != 0) {
            i6 |= 48;
        } else if ((i3 & 48) == 0) {
            i6 |= composerMo14944y.mo14938s(z2) ? 32 : 16;
        }
        int i20 = i6;
        if ((i5 & 2) == 0) {
            if ((i3 & 384) == 0) {
                i20 |= composerMo14944y.mo14911N(function0) ? 256 : 128;
            }
            if ((i5 & 4) != 0) {
                i20 |= 3072;
            } else if ((i3 & 3072) == 0) {
                if (composerMo14944y.mo14911N(function2)) {
                    i7 = C13781a.f101803n;
                } else {
                    i7 = 1024;
                }
                i20 |= i7;
            }
            i8 = i5 & 8;
            if (i8 != 0) {
                if ((i3 & 24576) == 0) {
                    if (composerMo14944y.mo14935p(modifier)) {
                        i9 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i9 = Segment.SIZE;
                    }
                    i20 |= i9;
                }
                i10 = 16 & i5;
                if (i10 != 0) {
                    i20 |= 196608;
                    z5 = z3;
                } else {
                    z5 = z3;
                    if ((i3 & 196608) == 0) {
                        if (composerMo14944y.mo14938s(z5)) {
                            i11 = 131072;
                        } else {
                            i11 = 65536;
                        }
                        i20 |= i11;
                    }
                }
                i12 = 32 & i5;
                if (i12 != 0) {
                    i20 |= 1572864;
                    function4 = function3;
                } else {
                    function4 = function3;
                    if ((i3 & 1572864) == 0) {
                        if (composerMo14944y.mo14911N(function4)) {
                            i13 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                        } else {
                            i13 = 524288;
                        }
                        i20 |= i13;
                    }
                }
                i14 = i5 & 64;
                if (i14 != 0) {
                    i20 |= 12582912;
                } else if ((i3 & 12582912) == 0) {
                    if (composerMo14944y.mo14938s(z4)) {
                        i15 = 8388608;
                    } else {
                        i15 = 4194304;
                    }
                    i20 |= i15;
                }
                i16 = 128 & i5;
                if (i16 != 0) {
                    i20 |= 100663296;
                } else if ((i3 & 100663296) == 0) {
                    if (composerMo14944y.mo14935p(mutableInteractionSource)) {
                        i17 = 67108864;
                    } else {
                        i17 = 33554432;
                    }
                    i20 |= i17;
                }
                if ((i3 & DriveFile.MODE_READ_WRITE) != 0) {
                    i20 |= ((i5 & 256) == 0 || !composerMo14944y.mo14941v(j3)) ? DriveFile.MODE_READ_ONLY : DriveFile.MODE_WRITE_ONLY;
                }
                if ((i4 & 6) == 0) {
                    if ((i5 & 512) == 0 || !composerMo14944y.mo14941v(j4)) {
                        i19 = 2;
                    } else {
                        i19 = 4;
                    }
                    i18 = i4 | i19;
                } else {
                    i18 = i4;
                }
                if ((i20 & 306783379) != 306783378 && (i18 & 3) == 2 && composerMo14944y.mo14921b()) {
                    composerMo14944y.mo14930k();
                    modifier3 = modifier;
                    mutableInteractionSource3 = mutableInteractionSource;
                    value = j3;
                    function5 = function4;
                    z8 = z5;
                    z7 = z4;
                    j5 = j4;
                } else {
                    composerMo14944y.mo14912O();
                    composableLambdaM16516e = null;
                    if ((i3 & 1) != 0 || composerMo14944y.mo14931l()) {
                        if (i8 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i10 != 0) {
                            z5 = true;
                        }
                        if (i12 != 0) {
                            function4 = null;
                        }
                        if (i14 != 0) {
                            z6 = true;
                        } else {
                            z6 = z4;
                        }
                        if (i16 != 0) {
                            mutableInteractionSource2 = null;
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                        if ((256 & i5) != 0) {
                            value = ((Color) composerMo14944y.mo14900C(ContentColorKt.m9483a())).getValue();
                            i20 &= -1879048193;
                        } else {
                            value = j3;
                        }
                        if ((i5 & 512) != 0) {
                            jM17826l = Color.m17826l(value, ContentAlpha.f12829a.m9480d(composerMo14944y, 6), 0.0f, 0.0f, 0.0f, 14, null);
                            i18 &= -15;
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1473735525, i20, i18, "androidx.compose.material.BottomNavigationItem (BottomNavigation.kt:208)");
                        }
                        if (function4 == null) {
                            composerMo14944y.mo14936q(399096877);
                            composerMo14944y.mo14933n();
                        } else {
                            composerMo14944y.mo14936q(399096878);
                            composableLambdaM16516e = ComposableLambdaKt.m16516e(1343298261, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.BottomNavigationKt$BottomNavigationItem$styledLabel$1$1
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m9272b(Composer composer2, int i21) {
                                    if ((i21 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(1343298261, i21, -1, "androidx.compose.material.BottomNavigationItem.<anonymous>.<anonymous> (BottomNavigation.kt:211)");
                                    }
                                    TextStyle caption = MaterialTheme.f13391a.m9758c(composer2, 6).getCaption();
                                    TextKt.m10465a(caption.m22422b((15695871 & 1) != 0 ? caption.spanStyle.m22277g() : 0L, (15695871 & 2) != 0 ? caption.spanStyle.getFontSize() : 0L, (15695871 & 4) != 0 ? caption.spanStyle.getFontWeight() : null, (15695871 & 8) != 0 ? caption.spanStyle.getFontStyle() : null, (15695871 & 16) != 0 ? caption.spanStyle.getFontSynthesis() : null, (15695871 & 32) != 0 ? caption.spanStyle.getFontFamily() : null, (15695871 & 64) != 0 ? caption.spanStyle.getFontFeatureSettings() : null, (15695871 & 128) != 0 ? caption.spanStyle.getLetterSpacing() : 0L, (15695871 & 256) != 0 ? caption.spanStyle.getBaselineShift() : null, (15695871 & 512) != 0 ? caption.spanStyle.getTextGeometricTransform() : null, (15695871 & 1024) != 0 ? caption.spanStyle.getLocaleList() : null, (15695871 & C13781a.f101803n) != 0 ? caption.spanStyle.getBackground() : 0L, (15695871 & 4096) != 0 ? caption.spanStyle.getTextDecoration() : null, (15695871 & Segment.SIZE) != 0 ? caption.spanStyle.getShadow() : null, (15695871 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? caption.spanStyle.getDrawStyle() : null, (15695871 & 32768) != 0 ? caption.paragraphStyle.getTextAlign() : TextAlign.INSTANCE.m23421a(), (15695871 & 65536) != 0 ? caption.paragraphStyle.getTextDirection() : 0, (15695871 & 131072) != 0 ? caption.paragraphStyle.getLineHeight() : 0L, (15695871 & 262144) != 0 ? caption.paragraphStyle.getTextIndent() : null, (15695871 & 524288) != 0 ? caption.platformStyle : null, (15695871 & ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) != 0 ? caption.paragraphStyle.getLineHeightStyle() : null, (15695871 & 2097152) != 0 ? caption.paragraphStyle.getLineBreak() : 0, (15695871 & 4194304) != 0 ? caption.paragraphStyle.getHyphens() : 0, (15695871 & 8388608) != 0 ? caption.paragraphStyle.getTextMotion() : null), function4, composer2, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m9272b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54);
                            composerMo14944y.mo14933n();
                        }
                        final ComposableLambda composableLambda = composableLambdaM16516e;
                        Modifier modifierM5683a = AbstractC0724e.m5683a(rowScope, SelectableKt.m6835a(modifier2, z2, mutableInteractionSource2, RippleKt.m9987f(false, 0.0f, value, composerMo14944y, ((i20 >> 21) & 896) | 6, 2), z5, Role.m21687h(Role.INSTANCE.m21700g()), function0), 1.0f, false, 2, null);
                        MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16913e(), false);
                        iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                        MutableInteractionSource mutableInteractionSource4 = mutableInteractionSource2;
                        CompositionLocalMap compositionLocalMapMo14923d = composerMo14944y.mo14923d();
                        Modifier modifierM16934e = ComposedModifierKt.m16934e(composerMo14944y, modifierM5683a);
                        ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                        Modifier modifier4 = modifier2;
                        function0M19969a = companion.m19969a();
                        boolean z9 = z5;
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
                        m9257e(value, jM17826l, z2, ComposableLambdaKt.m16516e(-1411872801, true, new Function3<Float, Composer, Integer, Unit>() { // from class: androidx.compose.material.BottomNavigationKt$BottomNavigationItem$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(3);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9270b(float f3, Composer composer2, int i21) {
                                if ((i21 & 6) == 0) {
                                    i21 |= composer2.mo14939t(f3) ? 4 : 2;
                                }
                                if ((i21 & 19) == 18 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1411872801, i21, -1, "androidx.compose.material.BottomNavigationItem.<anonymous>.<anonymous> (BottomNavigation.kt:238)");
                                }
                                if (z6) {
                                    f3 = 1.0f;
                                }
                                BottomNavigationKt.m9256d(function2, composableLambda, f3, composer2, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                m9270b(((Number) obj).floatValue(), (Composer) obj2, ((Number) obj3).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, ((i18 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ((i20 >> 27) & 14) | 3072 | ((i20 << 3) & 896));
                        composerMo14944y.mo14926g();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        function5 = function4;
                        mutableInteractionSource3 = mutableInteractionSource4;
                        z7 = z6;
                        j5 = jM17826l;
                        modifier3 = modifier4;
                        z8 = z9;
                    } else {
                        composerMo14944y.mo14930k();
                        if ((256 & i5) != 0) {
                            i20 &= -1879048193;
                        }
                        if ((i5 & 512) != 0) {
                            i18 &= -15;
                        }
                        modifier2 = modifier;
                        z6 = z4;
                        mutableInteractionSource2 = mutableInteractionSource;
                        value = j3;
                    }
                    jM17826l = j4;
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1473735525, i20, i18, "androidx.compose.material.BottomNavigationItem (BottomNavigation.kt:208)");
                    }
                    if (function4 == null) {
                        composerMo14944y.mo14936q(399096877);
                        composerMo14944y.mo14933n();
                    } else {
                        composerMo14944y.mo14936q(399096878);
                        composableLambdaM16516e = ComposableLambdaKt.m16516e(1343298261, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.BottomNavigationKt$BottomNavigationItem$styledLabel$1$1
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9272b(Composer composer2, int i21) {
                                if ((i21 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(1343298261, i21, -1, "androidx.compose.material.BottomNavigationItem.<anonymous>.<anonymous> (BottomNavigation.kt:211)");
                                }
                                TextStyle caption = MaterialTheme.f13391a.m9758c(composer2, 6).getCaption();
                                TextKt.m10465a(caption.m22422b((15695871 & 1) != 0 ? caption.spanStyle.m22277g() : 0L, (15695871 & 2) != 0 ? caption.spanStyle.getFontSize() : 0L, (15695871 & 4) != 0 ? caption.spanStyle.getFontWeight() : null, (15695871 & 8) != 0 ? caption.spanStyle.getFontStyle() : null, (15695871 & 16) != 0 ? caption.spanStyle.getFontSynthesis() : null, (15695871 & 32) != 0 ? caption.spanStyle.getFontFamily() : null, (15695871 & 64) != 0 ? caption.spanStyle.getFontFeatureSettings() : null, (15695871 & 128) != 0 ? caption.spanStyle.getLetterSpacing() : 0L, (15695871 & 256) != 0 ? caption.spanStyle.getBaselineShift() : null, (15695871 & 512) != 0 ? caption.spanStyle.getTextGeometricTransform() : null, (15695871 & 1024) != 0 ? caption.spanStyle.getLocaleList() : null, (15695871 & C13781a.f101803n) != 0 ? caption.spanStyle.getBackground() : 0L, (15695871 & 4096) != 0 ? caption.spanStyle.getTextDecoration() : null, (15695871 & Segment.SIZE) != 0 ? caption.spanStyle.getShadow() : null, (15695871 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? caption.spanStyle.getDrawStyle() : null, (15695871 & 32768) != 0 ? caption.paragraphStyle.getTextAlign() : TextAlign.INSTANCE.m23421a(), (15695871 & 65536) != 0 ? caption.paragraphStyle.getTextDirection() : 0, (15695871 & 131072) != 0 ? caption.paragraphStyle.getLineHeight() : 0L, (15695871 & 262144) != 0 ? caption.paragraphStyle.getTextIndent() : null, (15695871 & 524288) != 0 ? caption.platformStyle : null, (15695871 & ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) != 0 ? caption.paragraphStyle.getLineHeightStyle() : null, (15695871 & 2097152) != 0 ? caption.paragraphStyle.getLineBreak() : 0, (15695871 & 4194304) != 0 ? caption.paragraphStyle.getHyphens() : 0, (15695871 & 8388608) != 0 ? caption.paragraphStyle.getTextMotion() : null), function4, composer2, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9272b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54);
                        composerMo14944y.mo14933n();
                    }
                    final Function2 composableLambda2 = composableLambdaM16516e;
                    Modifier modifierM5683a2 = AbstractC0724e.m5683a(rowScope, SelectableKt.m6835a(modifier2, z2, mutableInteractionSource2, RippleKt.m9987f(false, 0.0f, value, composerMo14944y, ((i20 >> 21) & 896) | 6, 2), z5, Role.m21687h(Role.INSTANCE.m21700g()), function0), 1.0f, false, 2, null);
                    MeasurePolicy measurePolicyM5080h2 = BoxKt.m5080h(Alignment.INSTANCE.m16913e(), false);
                    iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                    MutableInteractionSource mutableInteractionSource5 = mutableInteractionSource2;
                    CompositionLocalMap compositionLocalMapMo14923d2 = composerMo14944y.mo14923d();
                    Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5683a2);
                    ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                    Modifier modifier5 = modifier2;
                    function0M19969a = companion2.m19969a();
                    boolean z10 = z5;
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
                    m9257e(value, jM17826l, z2, ComposableLambdaKt.m16516e(-1411872801, true, new Function3<Float, Composer, Integer, Unit>() { // from class: androidx.compose.material.BottomNavigationKt$BottomNavigationItem$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(3);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9270b(float f3, Composer composer2, int i21) {
                            if ((i21 & 6) == 0) {
                                i21 |= composer2.mo14939t(f3) ? 4 : 2;
                            }
                            if ((i21 & 19) == 18 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1411872801, i21, -1, "androidx.compose.material.BottomNavigationItem.<anonymous>.<anonymous> (BottomNavigation.kt:238)");
                            }
                            if (z6) {
                                f3 = 1.0f;
                            }
                            BottomNavigationKt.m9256d(function2, composableLambda2, f3, composer2, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                            m9270b(((Number) obj).floatValue(), (Composer) obj2, ((Number) obj3).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, ((i18 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ((i20 >> 27) & 14) | 3072 | ((i20 << 3) & 896));
                    composerMo14944y.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    function5 = function4;
                    mutableInteractionSource3 = mutableInteractionSource5;
                    z7 = z6;
                    j5 = jM17826l;
                    modifier3 = modifier5;
                    z8 = z10;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final long j6 = value;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.BottomNavigationKt$BottomNavigationItem$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9271b(Composer composer2, int i21) {
                            BottomNavigationKt.m9255c(rowScope, z2, function0, function2, modifier3, z8, function5, z7, mutableInteractionSource3, j6, j5, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9271b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i20 |= 24576;
            i10 = 16 & i5;
            if (i10 != 0) {
                i20 |= 196608;
                z5 = z3;
            } else {
                z5 = z3;
                if ((i3 & 196608) == 0) {
                    if (composerMo14944y.mo14938s(z5)) {
                        i11 = 131072;
                    } else {
                        i11 = 65536;
                    }
                    i20 |= i11;
                }
            }
            i12 = 32 & i5;
            if (i12 != 0) {
                i20 |= 1572864;
                function4 = function3;
            } else {
                function4 = function3;
                if ((i3 & 1572864) == 0) {
                    if (composerMo14944y.mo14911N(function4)) {
                        i13 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i13 = 524288;
                    }
                    i20 |= i13;
                }
            }
            i14 = i5 & 64;
            if (i14 != 0) {
                i20 |= 12582912;
            } else if ((i3 & 12582912) == 0) {
                if (composerMo14944y.mo14938s(z4)) {
                    i15 = 8388608;
                } else {
                    i15 = 4194304;
                }
                i20 |= i15;
            }
            i16 = 128 & i5;
            if (i16 != 0) {
                i20 |= 100663296;
            } else if ((i3 & 100663296) == 0) {
                if (composerMo14944y.mo14935p(mutableInteractionSource)) {
                    i17 = 67108864;
                } else {
                    i17 = 33554432;
                }
                i20 |= i17;
            }
            if ((i3 & DriveFile.MODE_READ_WRITE) != 0) {
                i20 |= ((i5 & 256) == 0 || !composerMo14944y.mo14941v(j3)) ? DriveFile.MODE_READ_ONLY : DriveFile.MODE_WRITE_ONLY;
            }
            if ((i4 & 6) == 0) {
                if ((i5 & 512) == 0) {
                    i19 = 2;
                } else {
                    i19 = 2;
                }
                i18 = i4 | i19;
            } else {
                i18 = i4;
            }
            if ((i20 & 306783379) != 306783378) {
                composerMo14944y.mo14912O();
                composableLambdaM16516e = null;
                if ((i3 & 1) != 0) {
                    if (i8 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i10 != 0) {
                        z5 = true;
                    }
                    if (i12 != 0) {
                        function4 = null;
                    }
                    if (i14 != 0) {
                        z6 = true;
                    } else {
                        z6 = z4;
                    }
                    if (i16 != 0) {
                        mutableInteractionSource2 = null;
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                    if ((256 & i5) != 0) {
                        value = ((Color) composerMo14944y.mo14900C(ContentColorKt.m9483a())).getValue();
                        i20 &= -1879048193;
                    } else {
                        value = j3;
                    }
                    if ((i5 & 512) != 0) {
                        jM17826l = Color.m17826l(value, ContentAlpha.f12829a.m9480d(composerMo14944y, 6), 0.0f, 0.0f, 0.0f, 14, null);
                        i18 &= -15;
                    } else {
                        jM17826l = j4;
                    }
                } else {
                    if (i8 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i10 != 0) {
                        z5 = true;
                    }
                    if (i12 != 0) {
                        function4 = null;
                    }
                    if (i14 != 0) {
                        z6 = true;
                    } else {
                        z6 = z4;
                    }
                    if (i16 != 0) {
                        mutableInteractionSource2 = null;
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                    if ((256 & i5) != 0) {
                        value = ((Color) composerMo14944y.mo14900C(ContentColorKt.m9483a())).getValue();
                        i20 &= -1879048193;
                    } else {
                        value = j3;
                    }
                    if ((i5 & 512) != 0) {
                        jM17826l = Color.m17826l(value, ContentAlpha.f12829a.m9480d(composerMo14944y, 6), 0.0f, 0.0f, 0.0f, 14, null);
                        i18 &= -15;
                    } else {
                        jM17826l = j4;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1473735525, i20, i18, "androidx.compose.material.BottomNavigationItem (BottomNavigation.kt:208)");
                }
                if (function4 == null) {
                    composerMo14944y.mo14936q(399096877);
                    composerMo14944y.mo14933n();
                } else {
                    composerMo14944y.mo14936q(399096878);
                    composableLambdaM16516e = ComposableLambdaKt.m16516e(1343298261, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.BottomNavigationKt$BottomNavigationItem$styledLabel$1$1
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9272b(Composer composer2, int i21) {
                            if ((i21 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(1343298261, i21, -1, "androidx.compose.material.BottomNavigationItem.<anonymous>.<anonymous> (BottomNavigation.kt:211)");
                            }
                            TextStyle caption = MaterialTheme.f13391a.m9758c(composer2, 6).getCaption();
                            TextKt.m10465a(caption.m22422b((15695871 & 1) != 0 ? caption.spanStyle.m22277g() : 0L, (15695871 & 2) != 0 ? caption.spanStyle.getFontSize() : 0L, (15695871 & 4) != 0 ? caption.spanStyle.getFontWeight() : null, (15695871 & 8) != 0 ? caption.spanStyle.getFontStyle() : null, (15695871 & 16) != 0 ? caption.spanStyle.getFontSynthesis() : null, (15695871 & 32) != 0 ? caption.spanStyle.getFontFamily() : null, (15695871 & 64) != 0 ? caption.spanStyle.getFontFeatureSettings() : null, (15695871 & 128) != 0 ? caption.spanStyle.getLetterSpacing() : 0L, (15695871 & 256) != 0 ? caption.spanStyle.getBaselineShift() : null, (15695871 & 512) != 0 ? caption.spanStyle.getTextGeometricTransform() : null, (15695871 & 1024) != 0 ? caption.spanStyle.getLocaleList() : null, (15695871 & C13781a.f101803n) != 0 ? caption.spanStyle.getBackground() : 0L, (15695871 & 4096) != 0 ? caption.spanStyle.getTextDecoration() : null, (15695871 & Segment.SIZE) != 0 ? caption.spanStyle.getShadow() : null, (15695871 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? caption.spanStyle.getDrawStyle() : null, (15695871 & 32768) != 0 ? caption.paragraphStyle.getTextAlign() : TextAlign.INSTANCE.m23421a(), (15695871 & 65536) != 0 ? caption.paragraphStyle.getTextDirection() : 0, (15695871 & 131072) != 0 ? caption.paragraphStyle.getLineHeight() : 0L, (15695871 & 262144) != 0 ? caption.paragraphStyle.getTextIndent() : null, (15695871 & 524288) != 0 ? caption.platformStyle : null, (15695871 & ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) != 0 ? caption.paragraphStyle.getLineHeightStyle() : null, (15695871 & 2097152) != 0 ? caption.paragraphStyle.getLineBreak() : 0, (15695871 & 4194304) != 0 ? caption.paragraphStyle.getHyphens() : 0, (15695871 & 8388608) != 0 ? caption.paragraphStyle.getTextMotion() : null), function4, composer2, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9272b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54);
                    composerMo14944y.mo14933n();
                }
                final Function2 composableLambda3 = composableLambdaM16516e;
                Modifier modifierM5683a3 = AbstractC0724e.m5683a(rowScope, SelectableKt.m6835a(modifier2, z2, mutableInteractionSource2, RippleKt.m9987f(false, 0.0f, value, composerMo14944y, ((i20 >> 21) & 896) | 6, 2), z5, Role.m21687h(Role.INSTANCE.m21700g()), function0), 1.0f, false, 2, null);
                MeasurePolicy measurePolicyM5080h3 = BoxKt.m5080h(Alignment.INSTANCE.m16913e(), false);
                iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                MutableInteractionSource mutableInteractionSource6 = mutableInteractionSource2;
                CompositionLocalMap compositionLocalMapMo14923d3 = composerMo14944y.mo14923d();
                Modifier modifierM16934e3 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5683a3);
                ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
                Modifier modifier6 = modifier2;
                function0M19969a = companion3.m19969a();
                boolean z11 = z5;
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
                m9257e(value, jM17826l, z2, ComposableLambdaKt.m16516e(-1411872801, true, new Function3<Float, Composer, Integer, Unit>() { // from class: androidx.compose.material.BottomNavigationKt$BottomNavigationItem$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(3);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9270b(float f3, Composer composer2, int i21) {
                        if ((i21 & 6) == 0) {
                            i21 |= composer2.mo14939t(f3) ? 4 : 2;
                        }
                        if ((i21 & 19) == 18 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1411872801, i21, -1, "androidx.compose.material.BottomNavigationItem.<anonymous>.<anonymous> (BottomNavigation.kt:238)");
                        }
                        if (z6) {
                            f3 = 1.0f;
                        }
                        BottomNavigationKt.m9256d(function2, composableLambda3, f3, composer2, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                        m9270b(((Number) obj).floatValue(), (Composer) obj2, ((Number) obj3).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, ((i18 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ((i20 >> 27) & 14) | 3072 | ((i20 << 3) & 896));
                composerMo14944y.mo14926g();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                function5 = function4;
                mutableInteractionSource3 = mutableInteractionSource6;
                z7 = z6;
                j5 = jM17826l;
                modifier3 = modifier6;
                z8 = z11;
            } else {
                composerMo14944y.mo14912O();
                composableLambdaM16516e = null;
                if ((i3 & 1) != 0) {
                    if (i8 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i10 != 0) {
                        z5 = true;
                    }
                    if (i12 != 0) {
                        function4 = null;
                    }
                    if (i14 != 0) {
                        z6 = true;
                    } else {
                        z6 = z4;
                    }
                    if (i16 != 0) {
                        mutableInteractionSource2 = null;
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                    if ((256 & i5) != 0) {
                        value = ((Color) composerMo14944y.mo14900C(ContentColorKt.m9483a())).getValue();
                        i20 &= -1879048193;
                    } else {
                        value = j3;
                    }
                    if ((i5 & 512) != 0) {
                        jM17826l = Color.m17826l(value, ContentAlpha.f12829a.m9480d(composerMo14944y, 6), 0.0f, 0.0f, 0.0f, 14, null);
                        i18 &= -15;
                    } else {
                        jM17826l = j4;
                    }
                } else {
                    if (i8 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i10 != 0) {
                        z5 = true;
                    }
                    if (i12 != 0) {
                        function4 = null;
                    }
                    if (i14 != 0) {
                        z6 = true;
                    } else {
                        z6 = z4;
                    }
                    if (i16 != 0) {
                        mutableInteractionSource2 = null;
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                    if ((256 & i5) != 0) {
                        value = ((Color) composerMo14944y.mo14900C(ContentColorKt.m9483a())).getValue();
                        i20 &= -1879048193;
                    } else {
                        value = j3;
                    }
                    if ((i5 & 512) != 0) {
                        jM17826l = Color.m17826l(value, ContentAlpha.f12829a.m9480d(composerMo14944y, 6), 0.0f, 0.0f, 0.0f, 14, null);
                        i18 &= -15;
                    } else {
                        jM17826l = j4;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1473735525, i20, i18, "androidx.compose.material.BottomNavigationItem (BottomNavigation.kt:208)");
                }
                if (function4 == null) {
                    composerMo14944y.mo14936q(399096877);
                    composerMo14944y.mo14933n();
                } else {
                    composerMo14944y.mo14936q(399096878);
                    composableLambdaM16516e = ComposableLambdaKt.m16516e(1343298261, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.BottomNavigationKt$BottomNavigationItem$styledLabel$1$1
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9272b(Composer composer2, int i21) {
                            if ((i21 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(1343298261, i21, -1, "androidx.compose.material.BottomNavigationItem.<anonymous>.<anonymous> (BottomNavigation.kt:211)");
                            }
                            TextStyle caption = MaterialTheme.f13391a.m9758c(composer2, 6).getCaption();
                            TextKt.m10465a(caption.m22422b((15695871 & 1) != 0 ? caption.spanStyle.m22277g() : 0L, (15695871 & 2) != 0 ? caption.spanStyle.getFontSize() : 0L, (15695871 & 4) != 0 ? caption.spanStyle.getFontWeight() : null, (15695871 & 8) != 0 ? caption.spanStyle.getFontStyle() : null, (15695871 & 16) != 0 ? caption.spanStyle.getFontSynthesis() : null, (15695871 & 32) != 0 ? caption.spanStyle.getFontFamily() : null, (15695871 & 64) != 0 ? caption.spanStyle.getFontFeatureSettings() : null, (15695871 & 128) != 0 ? caption.spanStyle.getLetterSpacing() : 0L, (15695871 & 256) != 0 ? caption.spanStyle.getBaselineShift() : null, (15695871 & 512) != 0 ? caption.spanStyle.getTextGeometricTransform() : null, (15695871 & 1024) != 0 ? caption.spanStyle.getLocaleList() : null, (15695871 & C13781a.f101803n) != 0 ? caption.spanStyle.getBackground() : 0L, (15695871 & 4096) != 0 ? caption.spanStyle.getTextDecoration() : null, (15695871 & Segment.SIZE) != 0 ? caption.spanStyle.getShadow() : null, (15695871 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? caption.spanStyle.getDrawStyle() : null, (15695871 & 32768) != 0 ? caption.paragraphStyle.getTextAlign() : TextAlign.INSTANCE.m23421a(), (15695871 & 65536) != 0 ? caption.paragraphStyle.getTextDirection() : 0, (15695871 & 131072) != 0 ? caption.paragraphStyle.getLineHeight() : 0L, (15695871 & 262144) != 0 ? caption.paragraphStyle.getTextIndent() : null, (15695871 & 524288) != 0 ? caption.platformStyle : null, (15695871 & ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) != 0 ? caption.paragraphStyle.getLineHeightStyle() : null, (15695871 & 2097152) != 0 ? caption.paragraphStyle.getLineBreak() : 0, (15695871 & 4194304) != 0 ? caption.paragraphStyle.getHyphens() : 0, (15695871 & 8388608) != 0 ? caption.paragraphStyle.getTextMotion() : null), function4, composer2, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9272b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54);
                    composerMo14944y.mo14933n();
                }
                final Function2 composableLambda4 = composableLambdaM16516e;
                Modifier modifierM5683a4 = AbstractC0724e.m5683a(rowScope, SelectableKt.m6835a(modifier2, z2, mutableInteractionSource2, RippleKt.m9987f(false, 0.0f, value, composerMo14944y, ((i20 >> 21) & 896) | 6, 2), z5, Role.m21687h(Role.INSTANCE.m21700g()), function0), 1.0f, false, 2, null);
                MeasurePolicy measurePolicyM5080h4 = BoxKt.m5080h(Alignment.INSTANCE.m16913e(), false);
                iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                MutableInteractionSource mutableInteractionSource7 = mutableInteractionSource2;
                CompositionLocalMap compositionLocalMapMo14923d4 = composerMo14944y.mo14923d();
                Modifier modifierM16934e4 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5683a4);
                ComposeUiNode.Companion companion4 = ComposeUiNode.INSTANCE;
                Modifier modifier7 = modifier2;
                function0M19969a = companion4.m19969a();
                boolean z12 = z5;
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
                m9257e(value, jM17826l, z2, ComposableLambdaKt.m16516e(-1411872801, true, new Function3<Float, Composer, Integer, Unit>() { // from class: androidx.compose.material.BottomNavigationKt$BottomNavigationItem$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(3);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9270b(float f3, Composer composer2, int i21) {
                        if ((i21 & 6) == 0) {
                            i21 |= composer2.mo14939t(f3) ? 4 : 2;
                        }
                        if ((i21 & 19) == 18 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1411872801, i21, -1, "androidx.compose.material.BottomNavigationItem.<anonymous>.<anonymous> (BottomNavigation.kt:238)");
                        }
                        if (z6) {
                            f3 = 1.0f;
                        }
                        BottomNavigationKt.m9256d(function2, composableLambda4, f3, composer2, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                        m9270b(((Number) obj).floatValue(), (Composer) obj2, ((Number) obj3).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, ((i18 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ((i20 >> 27) & 14) | 3072 | ((i20 << 3) & 896));
                composerMo14944y.mo14926g();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                function5 = function4;
                mutableInteractionSource3 = mutableInteractionSource7;
                z7 = z6;
                j5 = jM17826l;
                modifier3 = modifier7;
                z8 = z12;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final long j7 = value;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.BottomNavigationKt$BottomNavigationItem$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9271b(Composer composer2, int i21) {
                        BottomNavigationKt.m9255c(rowScope, z2, function0, function2, modifier3, z8, function5, z7, mutableInteractionSource3, j7, j5, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9271b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i20 |= 384;
        if ((i5 & 4) != 0) {
            i20 |= 3072;
        } else if ((i3 & 3072) == 0) {
            if (composerMo14944y.mo14911N(function2)) {
                i7 = C13781a.f101803n;
            } else {
                i7 = 1024;
            }
            i20 |= i7;
        }
        i8 = i5 & 8;
        if (i8 != 0) {
            if ((i3 & 24576) == 0) {
                if (composerMo14944y.mo14935p(modifier)) {
                    i9 = Http2.INITIAL_MAX_FRAME_SIZE;
                } else {
                    i9 = Segment.SIZE;
                }
                i20 |= i9;
            }
            i10 = 16 & i5;
            if (i10 != 0) {
                i20 |= 196608;
                z5 = z3;
            } else {
                z5 = z3;
                if ((i3 & 196608) == 0) {
                    if (composerMo14944y.mo14938s(z5)) {
                        i11 = 131072;
                    } else {
                        i11 = 65536;
                    }
                    i20 |= i11;
                }
            }
            i12 = 32 & i5;
            if (i12 != 0) {
                i20 |= 1572864;
                function4 = function3;
            } else {
                function4 = function3;
                if ((i3 & 1572864) == 0) {
                    if (composerMo14944y.mo14911N(function4)) {
                        i13 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i13 = 524288;
                    }
                    i20 |= i13;
                }
            }
            i14 = i5 & 64;
            if (i14 != 0) {
                i20 |= 12582912;
            } else if ((i3 & 12582912) == 0) {
                if (composerMo14944y.mo14938s(z4)) {
                    i15 = 8388608;
                } else {
                    i15 = 4194304;
                }
                i20 |= i15;
            }
            i16 = 128 & i5;
            if (i16 != 0) {
                i20 |= 100663296;
            } else if ((i3 & 100663296) == 0) {
                if (composerMo14944y.mo14935p(mutableInteractionSource)) {
                    i17 = 67108864;
                } else {
                    i17 = 33554432;
                }
                i20 |= i17;
            }
            if ((i3 & DriveFile.MODE_READ_WRITE) != 0) {
                i20 |= ((i5 & 256) == 0 || !composerMo14944y.mo14941v(j3)) ? DriveFile.MODE_READ_ONLY : DriveFile.MODE_WRITE_ONLY;
            }
            if ((i4 & 6) == 0) {
                if ((i5 & 512) == 0) {
                    i19 = 2;
                } else {
                    i19 = 2;
                }
                i18 = i4 | i19;
            } else {
                i18 = i4;
            }
            if ((i20 & 306783379) != 306783378) {
                composerMo14944y.mo14912O();
                composableLambdaM16516e = null;
                if ((i3 & 1) != 0) {
                    if (i8 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i10 != 0) {
                        z5 = true;
                    }
                    if (i12 != 0) {
                        function4 = null;
                    }
                    if (i14 != 0) {
                        z6 = true;
                    } else {
                        z6 = z4;
                    }
                    if (i16 != 0) {
                        mutableInteractionSource2 = null;
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                    if ((256 & i5) != 0) {
                        value = ((Color) composerMo14944y.mo14900C(ContentColorKt.m9483a())).getValue();
                        i20 &= -1879048193;
                    } else {
                        value = j3;
                    }
                    if ((i5 & 512) != 0) {
                        jM17826l = Color.m17826l(value, ContentAlpha.f12829a.m9480d(composerMo14944y, 6), 0.0f, 0.0f, 0.0f, 14, null);
                        i18 &= -15;
                    } else {
                        jM17826l = j4;
                    }
                } else {
                    if (i8 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i10 != 0) {
                        z5 = true;
                    }
                    if (i12 != 0) {
                        function4 = null;
                    }
                    if (i14 != 0) {
                        z6 = true;
                    } else {
                        z6 = z4;
                    }
                    if (i16 != 0) {
                        mutableInteractionSource2 = null;
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                    if ((256 & i5) != 0) {
                        value = ((Color) composerMo14944y.mo14900C(ContentColorKt.m9483a())).getValue();
                        i20 &= -1879048193;
                    } else {
                        value = j3;
                    }
                    if ((i5 & 512) != 0) {
                        jM17826l = Color.m17826l(value, ContentAlpha.f12829a.m9480d(composerMo14944y, 6), 0.0f, 0.0f, 0.0f, 14, null);
                        i18 &= -15;
                    } else {
                        jM17826l = j4;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1473735525, i20, i18, "androidx.compose.material.BottomNavigationItem (BottomNavigation.kt:208)");
                }
                if (function4 == null) {
                    composerMo14944y.mo14936q(399096877);
                    composerMo14944y.mo14933n();
                } else {
                    composerMo14944y.mo14936q(399096878);
                    composableLambdaM16516e = ComposableLambdaKt.m16516e(1343298261, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.BottomNavigationKt$BottomNavigationItem$styledLabel$1$1
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9272b(Composer composer2, int i21) {
                            if ((i21 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(1343298261, i21, -1, "androidx.compose.material.BottomNavigationItem.<anonymous>.<anonymous> (BottomNavigation.kt:211)");
                            }
                            TextStyle caption = MaterialTheme.f13391a.m9758c(composer2, 6).getCaption();
                            TextKt.m10465a(caption.m22422b((15695871 & 1) != 0 ? caption.spanStyle.m22277g() : 0L, (15695871 & 2) != 0 ? caption.spanStyle.getFontSize() : 0L, (15695871 & 4) != 0 ? caption.spanStyle.getFontWeight() : null, (15695871 & 8) != 0 ? caption.spanStyle.getFontStyle() : null, (15695871 & 16) != 0 ? caption.spanStyle.getFontSynthesis() : null, (15695871 & 32) != 0 ? caption.spanStyle.getFontFamily() : null, (15695871 & 64) != 0 ? caption.spanStyle.getFontFeatureSettings() : null, (15695871 & 128) != 0 ? caption.spanStyle.getLetterSpacing() : 0L, (15695871 & 256) != 0 ? caption.spanStyle.getBaselineShift() : null, (15695871 & 512) != 0 ? caption.spanStyle.getTextGeometricTransform() : null, (15695871 & 1024) != 0 ? caption.spanStyle.getLocaleList() : null, (15695871 & C13781a.f101803n) != 0 ? caption.spanStyle.getBackground() : 0L, (15695871 & 4096) != 0 ? caption.spanStyle.getTextDecoration() : null, (15695871 & Segment.SIZE) != 0 ? caption.spanStyle.getShadow() : null, (15695871 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? caption.spanStyle.getDrawStyle() : null, (15695871 & 32768) != 0 ? caption.paragraphStyle.getTextAlign() : TextAlign.INSTANCE.m23421a(), (15695871 & 65536) != 0 ? caption.paragraphStyle.getTextDirection() : 0, (15695871 & 131072) != 0 ? caption.paragraphStyle.getLineHeight() : 0L, (15695871 & 262144) != 0 ? caption.paragraphStyle.getTextIndent() : null, (15695871 & 524288) != 0 ? caption.platformStyle : null, (15695871 & ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) != 0 ? caption.paragraphStyle.getLineHeightStyle() : null, (15695871 & 2097152) != 0 ? caption.paragraphStyle.getLineBreak() : 0, (15695871 & 4194304) != 0 ? caption.paragraphStyle.getHyphens() : 0, (15695871 & 8388608) != 0 ? caption.paragraphStyle.getTextMotion() : null), function4, composer2, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9272b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54);
                    composerMo14944y.mo14933n();
                }
                final Function2 composableLambda5 = composableLambdaM16516e;
                Modifier modifierM5683a5 = AbstractC0724e.m5683a(rowScope, SelectableKt.m6835a(modifier2, z2, mutableInteractionSource2, RippleKt.m9987f(false, 0.0f, value, composerMo14944y, ((i20 >> 21) & 896) | 6, 2), z5, Role.m21687h(Role.INSTANCE.m21700g()), function0), 1.0f, false, 2, null);
                MeasurePolicy measurePolicyM5080h5 = BoxKt.m5080h(Alignment.INSTANCE.m16913e(), false);
                iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                MutableInteractionSource mutableInteractionSource8 = mutableInteractionSource2;
                CompositionLocalMap compositionLocalMapMo14923d5 = composerMo14944y.mo14923d();
                Modifier modifierM16934e5 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5683a5);
                ComposeUiNode.Companion companion5 = ComposeUiNode.INSTANCE;
                Modifier modifier8 = modifier2;
                function0M19969a = companion5.m19969a();
                boolean z13 = z5;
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
                m9257e(value, jM17826l, z2, ComposableLambdaKt.m16516e(-1411872801, true, new Function3<Float, Composer, Integer, Unit>() { // from class: androidx.compose.material.BottomNavigationKt$BottomNavigationItem$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(3);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9270b(float f3, Composer composer2, int i21) {
                        if ((i21 & 6) == 0) {
                            i21 |= composer2.mo14939t(f3) ? 4 : 2;
                        }
                        if ((i21 & 19) == 18 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1411872801, i21, -1, "androidx.compose.material.BottomNavigationItem.<anonymous>.<anonymous> (BottomNavigation.kt:238)");
                        }
                        if (z6) {
                            f3 = 1.0f;
                        }
                        BottomNavigationKt.m9256d(function2, composableLambda5, f3, composer2, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                        m9270b(((Number) obj).floatValue(), (Composer) obj2, ((Number) obj3).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, ((i18 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ((i20 >> 27) & 14) | 3072 | ((i20 << 3) & 896));
                composerMo14944y.mo14926g();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                function5 = function4;
                mutableInteractionSource3 = mutableInteractionSource8;
                z7 = z6;
                j5 = jM17826l;
                modifier3 = modifier8;
                z8 = z13;
            } else {
                composerMo14944y.mo14912O();
                composableLambdaM16516e = null;
                if ((i3 & 1) != 0) {
                    if (i8 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i10 != 0) {
                        z5 = true;
                    }
                    if (i12 != 0) {
                        function4 = null;
                    }
                    if (i14 != 0) {
                        z6 = true;
                    } else {
                        z6 = z4;
                    }
                    if (i16 != 0) {
                        mutableInteractionSource2 = null;
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                    if ((256 & i5) != 0) {
                        value = ((Color) composerMo14944y.mo14900C(ContentColorKt.m9483a())).getValue();
                        i20 &= -1879048193;
                    } else {
                        value = j3;
                    }
                    if ((i5 & 512) != 0) {
                        jM17826l = Color.m17826l(value, ContentAlpha.f12829a.m9480d(composerMo14944y, 6), 0.0f, 0.0f, 0.0f, 14, null);
                        i18 &= -15;
                    } else {
                        jM17826l = j4;
                    }
                } else {
                    if (i8 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i10 != 0) {
                        z5 = true;
                    }
                    if (i12 != 0) {
                        function4 = null;
                    }
                    if (i14 != 0) {
                        z6 = true;
                    } else {
                        z6 = z4;
                    }
                    if (i16 != 0) {
                        mutableInteractionSource2 = null;
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                    if ((256 & i5) != 0) {
                        value = ((Color) composerMo14944y.mo14900C(ContentColorKt.m9483a())).getValue();
                        i20 &= -1879048193;
                    } else {
                        value = j3;
                    }
                    if ((i5 & 512) != 0) {
                        jM17826l = Color.m17826l(value, ContentAlpha.f12829a.m9480d(composerMo14944y, 6), 0.0f, 0.0f, 0.0f, 14, null);
                        i18 &= -15;
                    } else {
                        jM17826l = j4;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1473735525, i20, i18, "androidx.compose.material.BottomNavigationItem (BottomNavigation.kt:208)");
                }
                if (function4 == null) {
                    composerMo14944y.mo14936q(399096877);
                    composerMo14944y.mo14933n();
                } else {
                    composerMo14944y.mo14936q(399096878);
                    composableLambdaM16516e = ComposableLambdaKt.m16516e(1343298261, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.BottomNavigationKt$BottomNavigationItem$styledLabel$1$1
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9272b(Composer composer2, int i21) {
                            if ((i21 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(1343298261, i21, -1, "androidx.compose.material.BottomNavigationItem.<anonymous>.<anonymous> (BottomNavigation.kt:211)");
                            }
                            TextStyle caption = MaterialTheme.f13391a.m9758c(composer2, 6).getCaption();
                            TextKt.m10465a(caption.m22422b((15695871 & 1) != 0 ? caption.spanStyle.m22277g() : 0L, (15695871 & 2) != 0 ? caption.spanStyle.getFontSize() : 0L, (15695871 & 4) != 0 ? caption.spanStyle.getFontWeight() : null, (15695871 & 8) != 0 ? caption.spanStyle.getFontStyle() : null, (15695871 & 16) != 0 ? caption.spanStyle.getFontSynthesis() : null, (15695871 & 32) != 0 ? caption.spanStyle.getFontFamily() : null, (15695871 & 64) != 0 ? caption.spanStyle.getFontFeatureSettings() : null, (15695871 & 128) != 0 ? caption.spanStyle.getLetterSpacing() : 0L, (15695871 & 256) != 0 ? caption.spanStyle.getBaselineShift() : null, (15695871 & 512) != 0 ? caption.spanStyle.getTextGeometricTransform() : null, (15695871 & 1024) != 0 ? caption.spanStyle.getLocaleList() : null, (15695871 & C13781a.f101803n) != 0 ? caption.spanStyle.getBackground() : 0L, (15695871 & 4096) != 0 ? caption.spanStyle.getTextDecoration() : null, (15695871 & Segment.SIZE) != 0 ? caption.spanStyle.getShadow() : null, (15695871 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? caption.spanStyle.getDrawStyle() : null, (15695871 & 32768) != 0 ? caption.paragraphStyle.getTextAlign() : TextAlign.INSTANCE.m23421a(), (15695871 & 65536) != 0 ? caption.paragraphStyle.getTextDirection() : 0, (15695871 & 131072) != 0 ? caption.paragraphStyle.getLineHeight() : 0L, (15695871 & 262144) != 0 ? caption.paragraphStyle.getTextIndent() : null, (15695871 & 524288) != 0 ? caption.platformStyle : null, (15695871 & ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) != 0 ? caption.paragraphStyle.getLineHeightStyle() : null, (15695871 & 2097152) != 0 ? caption.paragraphStyle.getLineBreak() : 0, (15695871 & 4194304) != 0 ? caption.paragraphStyle.getHyphens() : 0, (15695871 & 8388608) != 0 ? caption.paragraphStyle.getTextMotion() : null), function4, composer2, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9272b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54);
                    composerMo14944y.mo14933n();
                }
                final Function2 composableLambda6 = composableLambdaM16516e;
                Modifier modifierM5683a6 = AbstractC0724e.m5683a(rowScope, SelectableKt.m6835a(modifier2, z2, mutableInteractionSource2, RippleKt.m9987f(false, 0.0f, value, composerMo14944y, ((i20 >> 21) & 896) | 6, 2), z5, Role.m21687h(Role.INSTANCE.m21700g()), function0), 1.0f, false, 2, null);
                MeasurePolicy measurePolicyM5080h6 = BoxKt.m5080h(Alignment.INSTANCE.m16913e(), false);
                iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                MutableInteractionSource mutableInteractionSource9 = mutableInteractionSource2;
                CompositionLocalMap compositionLocalMapMo14923d6 = composerMo14944y.mo14923d();
                Modifier modifierM16934e6 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5683a6);
                ComposeUiNode.Companion companion6 = ComposeUiNode.INSTANCE;
                Modifier modifier9 = modifier2;
                function0M19969a = companion6.m19969a();
                boolean z14 = z5;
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
                m9257e(value, jM17826l, z2, ComposableLambdaKt.m16516e(-1411872801, true, new Function3<Float, Composer, Integer, Unit>() { // from class: androidx.compose.material.BottomNavigationKt$BottomNavigationItem$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(3);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9270b(float f3, Composer composer2, int i21) {
                        if ((i21 & 6) == 0) {
                            i21 |= composer2.mo14939t(f3) ? 4 : 2;
                        }
                        if ((i21 & 19) == 18 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1411872801, i21, -1, "androidx.compose.material.BottomNavigationItem.<anonymous>.<anonymous> (BottomNavigation.kt:238)");
                        }
                        if (z6) {
                            f3 = 1.0f;
                        }
                        BottomNavigationKt.m9256d(function2, composableLambda6, f3, composer2, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                        m9270b(((Number) obj).floatValue(), (Composer) obj2, ((Number) obj3).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, ((i18 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ((i20 >> 27) & 14) | 3072 | ((i20 << 3) & 896));
                composerMo14944y.mo14926g();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                function5 = function4;
                mutableInteractionSource3 = mutableInteractionSource9;
                z7 = z6;
                j5 = jM17826l;
                modifier3 = modifier9;
                z8 = z14;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final long j8 = value;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.BottomNavigationKt$BottomNavigationItem$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9271b(Composer composer2, int i21) {
                        BottomNavigationKt.m9255c(rowScope, z2, function0, function2, modifier3, z8, function5, z7, mutableInteractionSource3, j8, j5, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9271b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i20 |= 24576;
        i10 = 16 & i5;
        if (i10 != 0) {
            i20 |= 196608;
            z5 = z3;
        } else {
            z5 = z3;
            if ((i3 & 196608) == 0) {
                if (composerMo14944y.mo14938s(z5)) {
                    i11 = 131072;
                } else {
                    i11 = 65536;
                }
                i20 |= i11;
            }
        }
        i12 = 32 & i5;
        if (i12 != 0) {
            i20 |= 1572864;
            function4 = function3;
        } else {
            function4 = function3;
            if ((i3 & 1572864) == 0) {
                if (composerMo14944y.mo14911N(function4)) {
                    i13 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                } else {
                    i13 = 524288;
                }
                i20 |= i13;
            }
        }
        i14 = i5 & 64;
        if (i14 != 0) {
            i20 |= 12582912;
        } else if ((i3 & 12582912) == 0) {
            if (composerMo14944y.mo14938s(z4)) {
                i15 = 8388608;
            } else {
                i15 = 4194304;
            }
            i20 |= i15;
        }
        i16 = 128 & i5;
        if (i16 != 0) {
            i20 |= 100663296;
        } else if ((i3 & 100663296) == 0) {
            if (composerMo14944y.mo14935p(mutableInteractionSource)) {
                i17 = 67108864;
            } else {
                i17 = 33554432;
            }
            i20 |= i17;
        }
        if ((i3 & DriveFile.MODE_READ_WRITE) != 0) {
            i20 |= ((i5 & 256) == 0 || !composerMo14944y.mo14941v(j3)) ? DriveFile.MODE_READ_ONLY : DriveFile.MODE_WRITE_ONLY;
        }
        if ((i4 & 6) == 0) {
            if ((i5 & 512) == 0) {
                i19 = 2;
            } else {
                i19 = 2;
            }
            i18 = i4 | i19;
        } else {
            i18 = i4;
        }
        if ((i20 & 306783379) != 306783378) {
            composerMo14944y.mo14912O();
            composableLambdaM16516e = null;
            if ((i3 & 1) != 0) {
                if (i8 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if (i10 != 0) {
                    z5 = true;
                }
                if (i12 != 0) {
                    function4 = null;
                }
                if (i14 != 0) {
                    z6 = true;
                } else {
                    z6 = z4;
                }
                if (i16 != 0) {
                    mutableInteractionSource2 = null;
                } else {
                    mutableInteractionSource2 = mutableInteractionSource;
                }
                if ((256 & i5) != 0) {
                    value = ((Color) composerMo14944y.mo14900C(ContentColorKt.m9483a())).getValue();
                    i20 &= -1879048193;
                } else {
                    value = j3;
                }
                if ((i5 & 512) != 0) {
                    jM17826l = Color.m17826l(value, ContentAlpha.f12829a.m9480d(composerMo14944y, 6), 0.0f, 0.0f, 0.0f, 14, null);
                    i18 &= -15;
                } else {
                    jM17826l = j4;
                }
            } else {
                if (i8 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if (i10 != 0) {
                    z5 = true;
                }
                if (i12 != 0) {
                    function4 = null;
                }
                if (i14 != 0) {
                    z6 = true;
                } else {
                    z6 = z4;
                }
                if (i16 != 0) {
                    mutableInteractionSource2 = null;
                } else {
                    mutableInteractionSource2 = mutableInteractionSource;
                }
                if ((256 & i5) != 0) {
                    value = ((Color) composerMo14944y.mo14900C(ContentColorKt.m9483a())).getValue();
                    i20 &= -1879048193;
                } else {
                    value = j3;
                }
                if ((i5 & 512) != 0) {
                    jM17826l = Color.m17826l(value, ContentAlpha.f12829a.m9480d(composerMo14944y, 6), 0.0f, 0.0f, 0.0f, 14, null);
                    i18 &= -15;
                } else {
                    jM17826l = j4;
                }
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-1473735525, i20, i18, "androidx.compose.material.BottomNavigationItem (BottomNavigation.kt:208)");
            }
            if (function4 == null) {
                composerMo14944y.mo14936q(399096877);
                composerMo14944y.mo14933n();
            } else {
                composerMo14944y.mo14936q(399096878);
                composableLambdaM16516e = ComposableLambdaKt.m16516e(1343298261, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.BottomNavigationKt$BottomNavigationItem$styledLabel$1$1
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9272b(Composer composer2, int i21) {
                        if ((i21 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1343298261, i21, -1, "androidx.compose.material.BottomNavigationItem.<anonymous>.<anonymous> (BottomNavigation.kt:211)");
                        }
                        TextStyle caption = MaterialTheme.f13391a.m9758c(composer2, 6).getCaption();
                        TextKt.m10465a(caption.m22422b((15695871 & 1) != 0 ? caption.spanStyle.m22277g() : 0L, (15695871 & 2) != 0 ? caption.spanStyle.getFontSize() : 0L, (15695871 & 4) != 0 ? caption.spanStyle.getFontWeight() : null, (15695871 & 8) != 0 ? caption.spanStyle.getFontStyle() : null, (15695871 & 16) != 0 ? caption.spanStyle.getFontSynthesis() : null, (15695871 & 32) != 0 ? caption.spanStyle.getFontFamily() : null, (15695871 & 64) != 0 ? caption.spanStyle.getFontFeatureSettings() : null, (15695871 & 128) != 0 ? caption.spanStyle.getLetterSpacing() : 0L, (15695871 & 256) != 0 ? caption.spanStyle.getBaselineShift() : null, (15695871 & 512) != 0 ? caption.spanStyle.getTextGeometricTransform() : null, (15695871 & 1024) != 0 ? caption.spanStyle.getLocaleList() : null, (15695871 & C13781a.f101803n) != 0 ? caption.spanStyle.getBackground() : 0L, (15695871 & 4096) != 0 ? caption.spanStyle.getTextDecoration() : null, (15695871 & Segment.SIZE) != 0 ? caption.spanStyle.getShadow() : null, (15695871 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? caption.spanStyle.getDrawStyle() : null, (15695871 & 32768) != 0 ? caption.paragraphStyle.getTextAlign() : TextAlign.INSTANCE.m23421a(), (15695871 & 65536) != 0 ? caption.paragraphStyle.getTextDirection() : 0, (15695871 & 131072) != 0 ? caption.paragraphStyle.getLineHeight() : 0L, (15695871 & 262144) != 0 ? caption.paragraphStyle.getTextIndent() : null, (15695871 & 524288) != 0 ? caption.platformStyle : null, (15695871 & ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) != 0 ? caption.paragraphStyle.getLineHeightStyle() : null, (15695871 & 2097152) != 0 ? caption.paragraphStyle.getLineBreak() : 0, (15695871 & 4194304) != 0 ? caption.paragraphStyle.getHyphens() : 0, (15695871 & 8388608) != 0 ? caption.paragraphStyle.getTextMotion() : null), function4, composer2, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9272b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54);
                composerMo14944y.mo14933n();
            }
            final Function2 composableLambda7 = composableLambdaM16516e;
            Modifier modifierM5683a7 = AbstractC0724e.m5683a(rowScope, SelectableKt.m6835a(modifier2, z2, mutableInteractionSource2, RippleKt.m9987f(false, 0.0f, value, composerMo14944y, ((i20 >> 21) & 896) | 6, 2), z5, Role.m21687h(Role.INSTANCE.m21700g()), function0), 1.0f, false, 2, null);
            MeasurePolicy measurePolicyM5080h7 = BoxKt.m5080h(Alignment.INSTANCE.m16913e(), false);
            iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
            MutableInteractionSource mutableInteractionSource10 = mutableInteractionSource2;
            CompositionLocalMap compositionLocalMapMo14923d7 = composerMo14944y.mo14923d();
            Modifier modifierM16934e7 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5683a7);
            ComposeUiNode.Companion companion7 = ComposeUiNode.INSTANCE;
            Modifier modifier10 = modifier2;
            function0M19969a = companion7.m19969a();
            boolean z15 = z5;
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
            m9257e(value, jM17826l, z2, ComposableLambdaKt.m16516e(-1411872801, true, new Function3<Float, Composer, Integer, Unit>() { // from class: androidx.compose.material.BottomNavigationKt$BottomNavigationItem$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(3);
                }

                /* JADX INFO: renamed from: b */
                public final void m9270b(float f3, Composer composer2, int i21) {
                    if ((i21 & 6) == 0) {
                        i21 |= composer2.mo14939t(f3) ? 4 : 2;
                    }
                    if ((i21 & 19) == 18 && composer2.mo14921b()) {
                        composer2.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1411872801, i21, -1, "androidx.compose.material.BottomNavigationItem.<anonymous>.<anonymous> (BottomNavigation.kt:238)");
                    }
                    if (z6) {
                        f3 = 1.0f;
                    }
                    BottomNavigationKt.m9256d(function2, composableLambda7, f3, composer2, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                    m9270b(((Number) obj).floatValue(), (Composer) obj2, ((Number) obj3).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54), composerMo14944y, ((i18 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ((i20 >> 27) & 14) | 3072 | ((i20 << 3) & 896));
            composerMo14944y.mo14926g();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            function5 = function4;
            mutableInteractionSource3 = mutableInteractionSource10;
            z7 = z6;
            j5 = jM17826l;
            modifier3 = modifier10;
            z8 = z15;
        } else {
            composerMo14944y.mo14912O();
            composableLambdaM16516e = null;
            if ((i3 & 1) != 0) {
                if (i8 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if (i10 != 0) {
                    z5 = true;
                }
                if (i12 != 0) {
                    function4 = null;
                }
                if (i14 != 0) {
                    z6 = true;
                } else {
                    z6 = z4;
                }
                if (i16 != 0) {
                    mutableInteractionSource2 = null;
                } else {
                    mutableInteractionSource2 = mutableInteractionSource;
                }
                if ((256 & i5) != 0) {
                    value = ((Color) composerMo14944y.mo14900C(ContentColorKt.m9483a())).getValue();
                    i20 &= -1879048193;
                } else {
                    value = j3;
                }
                if ((i5 & 512) != 0) {
                    jM17826l = Color.m17826l(value, ContentAlpha.f12829a.m9480d(composerMo14944y, 6), 0.0f, 0.0f, 0.0f, 14, null);
                    i18 &= -15;
                } else {
                    jM17826l = j4;
                }
            } else {
                if (i8 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if (i10 != 0) {
                    z5 = true;
                }
                if (i12 != 0) {
                    function4 = null;
                }
                if (i14 != 0) {
                    z6 = true;
                } else {
                    z6 = z4;
                }
                if (i16 != 0) {
                    mutableInteractionSource2 = null;
                } else {
                    mutableInteractionSource2 = mutableInteractionSource;
                }
                if ((256 & i5) != 0) {
                    value = ((Color) composerMo14944y.mo14900C(ContentColorKt.m9483a())).getValue();
                    i20 &= -1879048193;
                } else {
                    value = j3;
                }
                if ((i5 & 512) != 0) {
                    jM17826l = Color.m17826l(value, ContentAlpha.f12829a.m9480d(composerMo14944y, 6), 0.0f, 0.0f, 0.0f, 14, null);
                    i18 &= -15;
                } else {
                    jM17826l = j4;
                }
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-1473735525, i20, i18, "androidx.compose.material.BottomNavigationItem (BottomNavigation.kt:208)");
            }
            if (function4 == null) {
                composerMo14944y.mo14936q(399096877);
                composerMo14944y.mo14933n();
            } else {
                composerMo14944y.mo14936q(399096878);
                composableLambdaM16516e = ComposableLambdaKt.m16516e(1343298261, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.BottomNavigationKt$BottomNavigationItem$styledLabel$1$1
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9272b(Composer composer2, int i21) {
                        if ((i21 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1343298261, i21, -1, "androidx.compose.material.BottomNavigationItem.<anonymous>.<anonymous> (BottomNavigation.kt:211)");
                        }
                        TextStyle caption = MaterialTheme.f13391a.m9758c(composer2, 6).getCaption();
                        TextKt.m10465a(caption.m22422b((15695871 & 1) != 0 ? caption.spanStyle.m22277g() : 0L, (15695871 & 2) != 0 ? caption.spanStyle.getFontSize() : 0L, (15695871 & 4) != 0 ? caption.spanStyle.getFontWeight() : null, (15695871 & 8) != 0 ? caption.spanStyle.getFontStyle() : null, (15695871 & 16) != 0 ? caption.spanStyle.getFontSynthesis() : null, (15695871 & 32) != 0 ? caption.spanStyle.getFontFamily() : null, (15695871 & 64) != 0 ? caption.spanStyle.getFontFeatureSettings() : null, (15695871 & 128) != 0 ? caption.spanStyle.getLetterSpacing() : 0L, (15695871 & 256) != 0 ? caption.spanStyle.getBaselineShift() : null, (15695871 & 512) != 0 ? caption.spanStyle.getTextGeometricTransform() : null, (15695871 & 1024) != 0 ? caption.spanStyle.getLocaleList() : null, (15695871 & C13781a.f101803n) != 0 ? caption.spanStyle.getBackground() : 0L, (15695871 & 4096) != 0 ? caption.spanStyle.getTextDecoration() : null, (15695871 & Segment.SIZE) != 0 ? caption.spanStyle.getShadow() : null, (15695871 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? caption.spanStyle.getDrawStyle() : null, (15695871 & 32768) != 0 ? caption.paragraphStyle.getTextAlign() : TextAlign.INSTANCE.m23421a(), (15695871 & 65536) != 0 ? caption.paragraphStyle.getTextDirection() : 0, (15695871 & 131072) != 0 ? caption.paragraphStyle.getLineHeight() : 0L, (15695871 & 262144) != 0 ? caption.paragraphStyle.getTextIndent() : null, (15695871 & 524288) != 0 ? caption.platformStyle : null, (15695871 & ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) != 0 ? caption.paragraphStyle.getLineHeightStyle() : null, (15695871 & 2097152) != 0 ? caption.paragraphStyle.getLineBreak() : 0, (15695871 & 4194304) != 0 ? caption.paragraphStyle.getHyphens() : 0, (15695871 & 8388608) != 0 ? caption.paragraphStyle.getTextMotion() : null), function4, composer2, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9272b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54);
                composerMo14944y.mo14933n();
            }
            final Function2 composableLambda8 = composableLambdaM16516e;
            Modifier modifierM5683a8 = AbstractC0724e.m5683a(rowScope, SelectableKt.m6835a(modifier2, z2, mutableInteractionSource2, RippleKt.m9987f(false, 0.0f, value, composerMo14944y, ((i20 >> 21) & 896) | 6, 2), z5, Role.m21687h(Role.INSTANCE.m21700g()), function0), 1.0f, false, 2, null);
            MeasurePolicy measurePolicyM5080h8 = BoxKt.m5080h(Alignment.INSTANCE.m16913e(), false);
            iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
            MutableInteractionSource mutableInteractionSource11 = mutableInteractionSource2;
            CompositionLocalMap compositionLocalMapMo14923d8 = composerMo14944y.mo14923d();
            Modifier modifierM16934e8 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5683a8);
            ComposeUiNode.Companion companion8 = ComposeUiNode.INSTANCE;
            Modifier modifier11 = modifier2;
            function0M19969a = companion8.m19969a();
            boolean z16 = z5;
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
            m9257e(value, jM17826l, z2, ComposableLambdaKt.m16516e(-1411872801, true, new Function3<Float, Composer, Integer, Unit>() { // from class: androidx.compose.material.BottomNavigationKt$BottomNavigationItem$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(3);
                }

                /* JADX INFO: renamed from: b */
                public final void m9270b(float f3, Composer composer2, int i21) {
                    if ((i21 & 6) == 0) {
                        i21 |= composer2.mo14939t(f3) ? 4 : 2;
                    }
                    if ((i21 & 19) == 18 && composer2.mo14921b()) {
                        composer2.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1411872801, i21, -1, "androidx.compose.material.BottomNavigationItem.<anonymous>.<anonymous> (BottomNavigation.kt:238)");
                    }
                    if (z6) {
                        f3 = 1.0f;
                    }
                    BottomNavigationKt.m9256d(function2, composableLambda8, f3, composer2, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                    m9270b(((Number) obj).floatValue(), (Composer) obj2, ((Number) obj3).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54), composerMo14944y, ((i18 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ((i20 >> 27) & 14) | 3072 | ((i20 << 3) & 896));
            composerMo14944y.mo14926g();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            function5 = function4;
            mutableInteractionSource3 = mutableInteractionSource11;
            z7 = z6;
            j5 = jM17826l;
            modifier3 = modifier11;
            z8 = z16;
        }
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            final long j9 = value;
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.BottomNavigationKt$BottomNavigationItem$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m9271b(Composer composer2, int i21) {
                    BottomNavigationKt.m9255c(rowScope, z2, function0, function2, modifier3, z8, function5, z7, mutableInteractionSource3, j9, j5, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m9271b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final void m9256d(final Function2 function2, final Function2 function3, final float f3, Composer composer, final int i3) {
        int i4;
        Composer composerMo14944y = composer.mo14944y(-1162995092);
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
                ComposerKt.m15078S(-1162995092, i4, -1, "androidx.compose.material.BottomNavigationItemBaselineLayout (BottomNavigation.kt:317)");
            }
            boolean z2 = ((i4 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) | ((i4 & 896) == 256);
            Object objMo14909L = composerMo14944y.mo14909L();
            if (z2 || objMo14909L == Composer.INSTANCE.m14946a()) {
                objMo14909L = new MeasurePolicy() { // from class: androidx.compose.material.BottomNavigationKt$BottomNavigationItemBaselineLayout$2$1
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
                                    return BottomNavigationKt.m9265m(measureScope, placeableMo19637f1, j3);
                                }
                                Intrinsics.m151741g(placeable);
                                return BottomNavigationKt.m9266n(measureScope, placeable, placeableMo19637f1, j3, f3);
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
                composerMo14944y.mo14936q(-1180022529);
                Modifier modifierM5393k = PaddingKt.m5393k(AlphaKt.m17106a(LayoutIdKt.m19667b(companion, "label"), f3), f12423c, 0.0f, 2, null);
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
                function3.invoke(composerMo14944y, Integer.valueOf((i4 >> 3) & 14));
                composerMo14944y.mo14926g();
                composerMo14944y.mo14933n();
            } else {
                composerMo14944y.mo14936q(-1179748644);
                composerMo14944y.mo14933n();
            }
            composerMo14944y.mo14926g();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        ScopeUpdateScope scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.BottomNavigationKt$BottomNavigationItemBaselineLayout$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m9273b(Composer composer2, int i5) {
                    BottomNavigationKt.m9256d(function2, function3, f3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1));
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m9273b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static final void m9257e(final long j3, final long j4, final boolean z2, final Function3 function3, Composer composer, final int i3) {
        int i4;
        Composer composer2;
        Composer composerMo14944y = composer.mo14944y(-985175058);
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
                ComposerKt.m15078S(-985175058, i4, -1, "androidx.compose.material.BottomNavigationTransition (BottomNavigation.kt:285)");
            }
            composer2 = composerMo14944y;
            final State stateM3212d = AnimateAsStateKt.m3212d(z2 ? 1.0f : 0.0f, f12421a, 0.0f, null, null, composerMo14944y, 48, 28);
            long jM17854h = ColorKt.m17854h(j4, j3, m9258f(stateM3212d));
            CompositionLocalKt.m15170c(new ProvidedValue[]{ContentColorKt.m9483a().m15383d(Color.m17822h(Color.m17826l(jM17854h, 1.0f, 0.0f, 0.0f, 0.0f, 14, null))), ContentAlphaKt.m9481a().m15383d(Float.valueOf(Color.m17829o(jM17854h)))}, ComposableLambdaKt.m16516e(-138092754, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.BottomNavigationKt$BottomNavigationTransition$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m9274b(Composer composer3, int i5) {
                    if ((i5 & 3) == 2 && composer3.mo14921b()) {
                        composer3.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-138092754, i5, -1, "androidx.compose.material.BottomNavigationTransition.<anonymous> (BottomNavigation.kt:297)");
                    }
                    function3.invoke(Float.valueOf(BottomNavigationKt.m9258f(stateM3212d)), composer3, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m9274b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            }, composer2, 54), composer2, ProvidedValue.f24868i | 48);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        ScopeUpdateScope scopeUpdateScopeMo14898A = composer2.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.BottomNavigationKt$BottomNavigationTransition$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m9275b(Composer composer3, int i5) {
                    BottomNavigationKt.m9257e(j3, j4, z2, function3, composer3, RecomposeScopeImplKt.m15433a(i3 | 1));
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m9275b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static final float m9258f(State state) {
        return ((Number) state.getValue()).floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public static final MeasureResult m9265m(MeasureScope measureScope, final Placeable placeable, long j3) {
        int iM23537h = ConstraintsKt.m23537h(j3, measureScope.mo4391b1(f12422b));
        final int height = (iM23537h - placeable.getHeight()) / 2;
        return AbstractC1627e.m19872b(measureScope, placeable.getWidth(), iM23537h, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.material.BottomNavigationKt$placeIcon$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m9276b(Placeable.PlacementScope placementScope) {
                Placeable.PlacementScope.m19800m(placementScope, placeable, 0, height, 0.0f, 4, null);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m9276b((Placeable.PlacementScope) obj);
                return Unit.f175455a;
            }
        }, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public static final MeasureResult m9266n(MeasureScope measureScope, final Placeable placeable, final Placeable placeable2, long j3, final float f3) {
        int iMo4391b1 = measureScope.mo4391b1(f12424d) - placeable.mo19640g0(AlignmentLineKt.m19572a());
        int height = placeable2.getHeight() + placeable.getHeight() + iMo4391b1;
        int iM23537h = ConstraintsKt.m23537h(j3, Math.max(height, measureScope.mo4391b1(f12422b)));
        final int iD = RangesKt.m151903d((iM23537h - height) / 2, 0);
        int height2 = (iM23537h - placeable2.getHeight()) / 2;
        final int height3 = placeable2.getHeight() + iD + iMo4391b1;
        int iMax = Math.max(placeable.getWidth(), placeable2.getWidth());
        final int width = (iMax - placeable.getWidth()) / 2;
        final int width2 = (iMax - placeable2.getWidth()) / 2;
        final int iD2 = MathKt.m151831d((height2 - iD) * (1 - f3));
        return AbstractC1627e.m19872b(measureScope, iMax, iM23537h, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.material.BottomNavigationKt$placeLabelAndIcon$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m9277b(Placeable.PlacementScope placementScope) {
                if (f3 != 0.0f) {
                    Placeable.PlacementScope.m19800m(placementScope, placeable, width, height3 + iD2, 0.0f, 4, null);
                }
                Placeable.PlacementScope.m19800m(placementScope, placeable2, width2, iD + iD2, 0.0f, 4, null);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m9277b((Placeable.PlacementScope) obj);
                return Unit.f175455a;
            }
        }, 4, null);
    }
}
