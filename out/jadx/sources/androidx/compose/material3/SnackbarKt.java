package androidx.compose.material3;

import androidx.compose.foundation.layout.AlignmentLineKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.tokens.SnackbarTokens;
import androidx.compose.p005ui.Alignment;
import androidx.compose.p005ui.ComposedModifierKt;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.graphics.Color;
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
import androidx.compose.p005ui.text.TextStyle;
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
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.google.android.gms.drive.DriveFile;
import com.json.InterfaceC13347c3;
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
import kotlin.ranges.RangesKt;
import okhttp3.internal.http2.Http2;
import okio.Segment;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000e\u001a\u0099\u0001\u0010\u0011\u001a\u00020\u00032\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0015\b\u0002\u0010\u0005\u001a\u000f\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002¢\u0006\u0002\b\u00042\u0015\b\u0002\u0010\u0006\u001a\u000f\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002¢\u0006\u0002\b\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\u000b2\b\b\u0002\u0010\u000f\u001a\u00020\u000b2\u0011\u0010\u0010\u001a\r\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0002\b\u0004H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001aj\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000b2\b\b\u0002\u0010\u0015\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\u000b2\b\b\u0002\u0010\u000f\u001a\u00020\u000bH\u0007ø\u0001\u0000¢\u0006\u0004\b\u0016\u0010\u0017\u001ae\u0010\u001b\u001a\u00020\u00032\u0011\u0010\u0018\u001a\r\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0002\b\u00042\u0011\u0010\u0005\u001a\r\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0002\b\u00042\u0013\u0010\u0006\u001a\u000f\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002¢\u0006\u0002\b\u00042\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000bH\u0003ø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u001c\u001ag\u0010\u001f\u001a\u00020\u00032\u0011\u0010\u0018\u001a\r\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0002\b\u00042\u0013\u0010\u0005\u001a\u000f\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002¢\u0006\u0002\b\u00042\u0013\u0010\u0006\u001a\u000f\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002¢\u0006\u0002\b\u00042\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\u001e\u001a\u00020\u000bH\u0003ø\u0001\u0000¢\u0006\u0004\b\u001f\u0010\u001c\"\u0014\u0010\"\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010!\"\u0014\u0010#\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010!\"\u0014\u0010$\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010!\"\u0014\u0010%\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010!\"\u0014\u0010'\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010!\"\u0014\u0010)\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010!\"\u0014\u0010+\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010!\"\u0014\u0010-\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010!\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006."}, m150671d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function0;", "", "Landroidx/compose/runtime/Composable;", "action", "dismissAction", "", "actionOnNewLine", "Landroidx/compose/ui/graphics/Shape;", "shape", "Landroidx/compose/ui/graphics/Color;", "containerColor", "contentColor", "actionContentColor", "dismissActionContentColor", "content", "c", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/ui/graphics/Shape;JJJJLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/material3/SnackbarData;", "snackbarData", "actionColor", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroidx/compose/material3/SnackbarData;Landroidx/compose/ui/Modifier;ZLandroidx/compose/ui/graphics/Shape;JJJJJLandroidx/compose/runtime/Composer;II)V", "text", "Landroidx/compose/ui/text/TextStyle;", "actionTextStyle", "a", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/text/TextStyle;JJLandroidx/compose/runtime/Composer;I)V", "actionTextColor", "dismissActionColor", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/compose/ui/unit/Dp;", "F", "ContainerMaxWidth", "HeightToFirstLine", "HorizontalSpacing", "HorizontalSpacingButtonSide", "e", "SeparateButtonExtraY", "f", "SnackbarVerticalPadding", "g", "TextEndExtraSpacing", "h", "LongButtonVerticalOffset", "material3_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class SnackbarKt {

    /* JADX INFO: renamed from: d */
    private static final float f20591d;

    /* JADX INFO: renamed from: g */
    private static final float f20594g;

    /* JADX INFO: renamed from: a */
    private static final float f20588a = C1840Dp.m23553h(600);

    /* JADX INFO: renamed from: b */
    private static final float f20589b = C1840Dp.m23553h(30);

    /* JADX INFO: renamed from: c */
    private static final float f20590c = C1840Dp.m23553h(16);

    /* JADX INFO: renamed from: e */
    private static final float f20592e = C1840Dp.m23553h(2);

    /* JADX INFO: renamed from: f */
    private static final float f20593f = C1840Dp.m23553h(6);

    /* JADX INFO: renamed from: h */
    private static final float f20595h = C1840Dp.m23553h(12);

    static {
        float f3 = 8;
        f20591d = C1840Dp.m23553h(f3);
        f20594g = C1840Dp.m23553h(f3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m12910a(final Function2 function2, final Function2 function3, final Function2 function4, final TextStyle textStyle, final long j3, final long j4, Composer composer, final int i3) {
        int i4;
        Composer composerMo14944y = composer.mo14944y(-1332496681);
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
            i4 |= composerMo14944y.mo14935p(textStyle) ? C13781a.f101803n : 1024;
        }
        if ((i3 & 24576) == 0) {
            i4 |= composerMo14944y.mo14941v(j3) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i3) == 0) {
            i4 |= composerMo14944y.mo14941v(j4) ? 131072 : 65536;
        }
        if ((74899 & i4) == 74898 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
        } else {
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-1332496681, i4, -1, "androidx.compose.material3.NewLineButtonSnackbar (Snackbar.kt:263)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM5395m = PaddingKt.m5395m(SizeKt.m5462h(SizeKt.m5448A(companion, 0.0f, f20588a, 1, null), 0.0f, 1, null), f20590c, 0.0f, 0.0f, f20592e, 6, null);
            Arrangement arrangement = Arrangement.f7231a;
            Arrangement.Vertical verticalM5027h = arrangement.m5027h();
            Alignment.Companion companion2 = Alignment.INSTANCE;
            MeasurePolicy measurePolicyM5098a = ColumnKt.m5098a(verticalM5027h, companion2.m16919k(), composerMo14944y, 0);
            int iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d = composerMo14944y.mo14923d();
            Modifier modifierM16934e = ComposedModifierKt.m16934e(composerMo14944y, modifierM5395m);
            ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
            Function0 function0M19969a = companion3.m19969a();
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
            Updater.m15877e(composerM15873a, measurePolicyM5098a, companion3.m19971c());
            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion3.m19973e());
            Function2 function2M19970b = companion3.m19970b();
            if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            }
            Updater.m15877e(composerM15873a, modifierM16934e, companion3.m19972d());
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.f7322a;
            Modifier modifierM4989g = AlignmentLineKt.m4989g(companion, f20589b, f20595h);
            float f3 = f20591d;
            Modifier modifierM5395m2 = PaddingKt.m5395m(modifierM4989g, 0.0f, 0.0f, f3, 0.0f, 11, null);
            MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(companion2.m16923o(), false);
            int iM14891a2 = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d2 = composerMo14944y.mo14923d();
            Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5395m2);
            Function0 function0M19969a2 = companion3.m19969a();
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
            Updater.m15877e(composerM15873a2, measurePolicyM5080h, companion3.m19971c());
            Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion3.m19973e());
            Function2 function2M19970b2 = companion3.m19970b();
            if (composerM15873a2.getInserting() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
            }
            Updater.m15877e(composerM15873a2, modifierM16934e2, companion3.m19972d());
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
            function2.invoke(composerMo14944y, Integer.valueOf(i4 & 14));
            composerMo14944y.mo14926g();
            Modifier modifierM5395m3 = PaddingKt.m5395m(columnScopeInstance.mo5109b(companion, companion2.m16918j()), 0.0f, 0.0f, function4 == null ? f3 : C1840Dp.m23553h(0), 0.0f, 11, null);
            MeasurePolicy measurePolicyM5080h2 = BoxKt.m5080h(companion2.m16923o(), false);
            int iM14891a3 = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d3 = composerMo14944y.mo14923d();
            Modifier modifierM16934e3 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5395m3);
            Function0 function0M19969a3 = companion3.m19969a();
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
            Updater.m15877e(composerM15873a3, measurePolicyM5080h2, companion3.m19971c());
            Updater.m15877e(composerM15873a3, compositionLocalMapMo14923d3, companion3.m19973e());
            Function2 function2M19970b3 = companion3.m19970b();
            if (composerM15873a3.getInserting() || !Intrinsics.m151739e(composerM15873a3.mo14909L(), Integer.valueOf(iM14891a3))) {
                composerM15873a3.mo14902E(Integer.valueOf(iM14891a3));
                composerM15873a3.mo14922c(Integer.valueOf(iM14891a3), function2M19970b3);
            }
            Updater.m15877e(composerM15873a3, modifierM16934e3, companion3.m19972d());
            MeasurePolicy measurePolicyM5432b = RowKt.m5432b(arrangement.m5026g(), companion2.m16920l(), composerMo14944y, 0);
            int iM14891a4 = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d4 = composerMo14944y.mo14923d();
            Modifier modifierM16934e4 = ComposedModifierKt.m16934e(composerMo14944y, companion);
            Function0 function0M19969a4 = companion3.m19969a();
            if (!(composerMo14944y.getApplier() instanceof Applier)) {
                ComposablesKt.m14893c();
            }
            composerMo14944y.mo14928i();
            if (composerMo14944y.getInserting()) {
                composerMo14944y.mo14915R(function0M19969a4);
            } else {
                composerMo14944y.mo14924e();
            }
            Composer composerM15873a4 = Updater.m15873a(composerMo14944y);
            Updater.m15877e(composerM15873a4, measurePolicyM5432b, companion3.m19971c());
            Updater.m15877e(composerM15873a4, compositionLocalMapMo14923d4, companion3.m19973e());
            Function2 function2M19970b4 = companion3.m19970b();
            if (composerM15873a4.getInserting() || !Intrinsics.m151739e(composerM15873a4.mo14909L(), Integer.valueOf(iM14891a4))) {
                composerM15873a4.mo14902E(Integer.valueOf(iM14891a4));
                composerM15873a4.mo14922c(Integer.valueOf(iM14891a4), function2M19970b4);
            }
            Updater.m15877e(composerM15873a4, modifierM16934e4, companion3.m19972d());
            RowScopeInstance rowScopeInstance = RowScopeInstance.f7721a;
            ProvidedValue[] providedValueArr = {ContentColorKt.m11360a().m15383d(Color.m17822h(j3)), TextKt.m13182f().m15383d(textStyle)};
            int i5 = ProvidedValue.f24868i;
            CompositionLocalKt.m15170c(providedValueArr, function3, composerMo14944y, (i4 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | i5);
            composerMo14944y.mo14936q(618603253);
            if (function4 != null) {
                CompositionLocalKt.m15169b(ContentColorKt.m11360a().m15383d(Color.m17822h(j4)), function4, composerMo14944y, i5 | ((i4 >> 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED));
            }
            composerMo14944y.mo14933n();
            composerMo14944y.mo14926g();
            composerMo14944y.mo14926g();
            composerMo14944y.mo14926g();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        ScopeUpdateScope scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SnackbarKt$NewLineButtonSnackbar$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m12919b(Composer composer2, int i6) {
                    SnackbarKt.m12910a(function2, function3, function4, textStyle, j3, j4, composer2, RecomposeScopeImplKt.m15433a(i3 | 1));
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m12919b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final void m12911b(final Function2 function2, final Function2 function3, final Function2 function4, final TextStyle textStyle, final long j3, final long j4, Composer composer, final int i3) {
        int i4;
        Composer composerMo14944y = composer.mo14944y(-903235475);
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
            i4 |= composerMo14944y.mo14935p(textStyle) ? C13781a.f101803n : 1024;
        }
        if ((i3 & 24576) == 0) {
            i4 |= composerMo14944y.mo14941v(j3) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i3) == 0) {
            i4 |= composerMo14944y.mo14941v(j4) ? 131072 : 65536;
        }
        if ((74899 & i4) == 74898 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
        } else {
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-903235475, i4, -1, "androidx.compose.material3.OneRowSnackbar (Snackbar.kt:308)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM5395m = PaddingKt.m5395m(companion, f20590c, 0.0f, function4 == null ? f20591d : C1840Dp.m23553h(0), 0.0f, 10, null);
            Object objMo14909L = composerMo14944y.mo14909L();
            final String str = "text";
            final String str2 = "action";
            final String str3 = "dismissAction";
            if (objMo14909L == Composer.INSTANCE.m14946a()) {
                objMo14909L = new MeasurePolicy() { // from class: androidx.compose.material3.SnackbarKt$OneRowSnackbar$2$1
                    @Override // androidx.compose.p005ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: a */
                    public final MeasureResult mo2693a(MeasureScope measureScope, List list, long j5) {
                        Object obj;
                        Object obj2;
                        Placeable placeable;
                        final int i5;
                        final int height;
                        int iMax;
                        int iMin = Math.min(Constraints.m23518l(j5), measureScope.mo4391b1(SnackbarKt.f20588a));
                        String str4 = str2;
                        int size = list.size();
                        int i6 = 0;
                        while (true) {
                            if (i6 >= size) {
                                obj = null;
                                break;
                            }
                            obj = list.get(i6);
                            if (Intrinsics.m151739e(LayoutIdKt.m19666a((Measurable) obj), str4)) {
                                break;
                            }
                            i6++;
                        }
                        Measurable measurable = (Measurable) obj;
                        Placeable placeableMo19637f0 = measurable != null ? measurable.mo19637f0(j5) : null;
                        String str5 = str3;
                        int size2 = list.size();
                        int i7 = 0;
                        while (true) {
                            if (i7 >= size2) {
                                obj2 = null;
                                break;
                            }
                            obj2 = list.get(i7);
                            if (Intrinsics.m151739e(LayoutIdKt.m19666a((Measurable) obj2), str5)) {
                                break;
                            }
                            i7++;
                        }
                        Measurable measurable2 = (Measurable) obj2;
                        final Placeable placeableMo19637f1 = measurable2 != null ? measurable2.mo19637f0(j5) : null;
                        int width = placeableMo19637f0 != null ? placeableMo19637f0.getWidth() : 0;
                        int height2 = placeableMo19637f0 != null ? placeableMo19637f0.getHeight() : 0;
                        int width2 = placeableMo19637f1 != null ? placeableMo19637f1.getWidth() : 0;
                        int height3 = placeableMo19637f1 != null ? placeableMo19637f1.getHeight() : 0;
                        int iD = RangesKt.m151903d(((iMin - width) - width2) - (width2 == 0 ? measureScope.mo4391b1(SnackbarKt.f20594g) : 0), Constraints.m23520n(j5));
                        String str6 = str;
                        int size3 = list.size();
                        int i8 = 0;
                        while (i8 < size3) {
                            Measurable measurable3 = (Measurable) list.get(i8);
                            if (Intrinsics.m151739e(LayoutIdKt.m19666a(measurable3), str6)) {
                                Placeable placeable2 = placeableMo19637f0;
                                int i9 = height3;
                                final Placeable placeableMo19637f2 = measurable3.mo19637f0(Constraints.m23510d(j5, 0, iD, 0, 0, 9, null));
                                int iMo19640g0 = placeableMo19637f2.mo19640g0(androidx.compose.p005ui.layout.AlignmentLineKt.m19572a());
                                int iMo19640g1 = placeableMo19637f2.mo19640g0(androidx.compose.p005ui.layout.AlignmentLineKt.m19573b());
                                boolean z2 = true;
                                boolean z3 = (iMo19640g0 == Integer.MIN_VALUE || iMo19640g1 == Integer.MIN_VALUE) ? false : true;
                                if (iMo19640g0 != iMo19640g1 && z3) {
                                    z2 = false;
                                }
                                final int i10 = iMin - width2;
                                final int i11 = i10 - width;
                                if (z2) {
                                    iMax = Math.max(measureScope.mo4391b1(SnackbarTokens.f24183a.m14621g()), Math.max(height2, i9));
                                    int height4 = (iMax - placeableMo19637f2.getHeight()) / 2;
                                    if (placeable2 != null) {
                                        placeable = placeable2;
                                        int iMo19640g2 = placeable.mo19640g0(androidx.compose.p005ui.layout.AlignmentLineKt.m19572a());
                                        int i12 = iMo19640g2 != Integer.MIN_VALUE ? (iMo19640g0 + height4) - iMo19640g2 : 0;
                                        height = i12;
                                        i5 = height4;
                                    } else {
                                        placeable = placeable2;
                                    }
                                    height = i12;
                                    i5 = height4;
                                } else {
                                    placeable = placeable2;
                                    int iMo4391b1 = measureScope.mo4391b1(SnackbarKt.f20589b) - iMo19640g0;
                                    int iMax2 = Math.max(measureScope.mo4391b1(SnackbarTokens.f24183a.m14624j()), placeableMo19637f2.getHeight() + iMo4391b1);
                                    i5 = iMo4391b1;
                                    height = placeable != null ? (iMax2 - placeable.getHeight()) / 2 : 0;
                                    iMax = iMax2;
                                }
                                final int height5 = placeableMo19637f1 != null ? (iMax - placeableMo19637f1.getHeight()) / 2 : 0;
                                final Placeable placeable3 = placeable;
                                return AbstractC1627e.m19872b(measureScope, iMin, iMax, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.material3.SnackbarKt$OneRowSnackbar$2$1.2
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m12920b(Placeable.PlacementScope placementScope) {
                                        Placeable.PlacementScope.m19800m(placementScope, placeableMo19637f2, 0, i5, 0.0f, 4, null);
                                        Placeable placeable4 = placeableMo19637f1;
                                        if (placeable4 != null) {
                                            Placeable.PlacementScope.m19800m(placementScope, placeable4, i10, height5, 0.0f, 4, null);
                                        }
                                        Placeable placeable5 = placeable3;
                                        if (placeable5 != null) {
                                            Placeable.PlacementScope.m19800m(placementScope, placeable5, i11, height, 0.0f, 4, null);
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj3) {
                                        m12920b((Placeable.PlacementScope) obj3);
                                        return Unit.f175455a;
                                    }
                                }, 4, null);
                            }
                            i8++;
                            placeableMo19637f0 = placeableMo19637f0;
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
            int iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d = composerMo14944y.mo14923d();
            Modifier modifierM16934e = ComposedModifierKt.m16934e(composerMo14944y, modifierM5395m);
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
            Modifier modifierM5393k = PaddingKt.m5393k(LayoutIdKt.m19667b(companion, "text"), 0.0f, f20593f, 1, null);
            Alignment.Companion companion3 = Alignment.INSTANCE;
            MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(companion3.m16923o(), false);
            int iM14891a2 = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d2 = composerMo14944y.mo14923d();
            Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5393k);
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
            composerMo14944y.mo14936q(-904778058);
            if (function3 != null) {
                Modifier modifierM19667b = LayoutIdKt.m19667b(companion, "action");
                MeasurePolicy measurePolicyM5080h2 = BoxKt.m5080h(companion3.m16923o(), false);
                int iM14891a3 = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d3 = composerMo14944y.mo14923d();
                Modifier modifierM16934e3 = ComposedModifierKt.m16934e(composerMo14944y, modifierM19667b);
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
                CompositionLocalKt.m15170c(new ProvidedValue[]{ContentColorKt.m11360a().m15383d(Color.m17822h(j3)), TextKt.m13182f().m15383d(textStyle)}, function3, composerMo14944y, ProvidedValue.f24868i | (i4 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED));
                composerMo14944y.mo14926g();
            }
            composerMo14944y.mo14933n();
            composerMo14944y.mo14936q(-904766579);
            if (function4 != null) {
                Modifier modifierM19667b2 = LayoutIdKt.m19667b(companion, "dismissAction");
                MeasurePolicy measurePolicyM5080h3 = BoxKt.m5080h(companion3.m16923o(), false);
                int iM14891a4 = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d4 = composerMo14944y.mo14923d();
                Modifier modifierM16934e4 = ComposedModifierKt.m16934e(composerMo14944y, modifierM19667b2);
                Function0 function0M19969a4 = companion2.m19969a();
                if (!(composerMo14944y.getApplier() instanceof Applier)) {
                    ComposablesKt.m14893c();
                }
                composerMo14944y.mo14928i();
                if (composerMo14944y.getInserting()) {
                    composerMo14944y.mo14915R(function0M19969a4);
                } else {
                    composerMo14944y.mo14924e();
                }
                Composer composerM15873a4 = Updater.m15873a(composerMo14944y);
                Updater.m15877e(composerM15873a4, measurePolicyM5080h3, companion2.m19971c());
                Updater.m15877e(composerM15873a4, compositionLocalMapMo14923d4, companion2.m19973e());
                Function2 function2M19970b4 = companion2.m19970b();
                if (composerM15873a4.getInserting() || !Intrinsics.m151739e(composerM15873a4.mo14909L(), Integer.valueOf(iM14891a4))) {
                    composerM15873a4.mo14902E(Integer.valueOf(iM14891a4));
                    composerM15873a4.mo14922c(Integer.valueOf(iM14891a4), function2M19970b4);
                }
                Updater.m15877e(composerM15873a4, modifierM16934e4, companion2.m19972d());
                CompositionLocalKt.m15169b(ContentColorKt.m11360a().m15383d(Color.m17822h(j4)), function4, composerMo14944y, ProvidedValue.f24868i | ((i4 >> 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED));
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
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SnackbarKt$OneRowSnackbar$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m12921b(Composer composer2, int i5) {
                    SnackbarKt.m12911b(function2, function3, function4, textStyle, j3, j4, composer2, RecomposeScopeImplKt.m15433a(i3 | 1));
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m12921b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x010b  */
    /* JADX WARN: Code duplicated, block: B:102:0x0110  */
    /* JADX WARN: Code duplicated, block: B:104:0x0114  */
    /* JADX WARN: Code duplicated, block: B:106:0x011c  */
    /* JADX WARN: Code duplicated, block: B:107:0x011f  */
    /* JADX WARN: Code duplicated, block: B:111:0x012d  */
    /* JADX WARN: Code duplicated, block: B:115:0x0146  */
    /* JADX WARN: Code duplicated, block: B:117:0x015c  */
    /* JADX WARN: Code duplicated, block: B:136:0x018f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:137:0x0191  */
    /* JADX WARN: Code duplicated, block: B:138:0x0194  */
    /* JADX WARN: Code duplicated, block: B:141:0x0199  */
    /* JADX WARN: Code duplicated, block: B:144:0x019d  */
    /* JADX WARN: Code duplicated, block: B:146:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:147:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:150:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:151:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:154:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:157:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:158:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:161:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:162:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:165:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:168:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:171:0x0256  */
    /* JADX WARN: Code duplicated, block: B:175:0x026b  */
    /* JADX WARN: Code duplicated, block: B:177:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x004a  */
    /* JADX WARN: Code duplicated, block: B:28:0x004f  */
    /* JADX WARN: Code duplicated, block: B:30:0x0053  */
    /* JADX WARN: Code duplicated, block: B:32:0x005b  */
    /* JADX WARN: Code duplicated, block: B:33:0x005e  */
    /* JADX WARN: Code duplicated, block: B:37:0x0065  */
    /* JADX WARN: Code duplicated, block: B:39:0x006a  */
    /* JADX WARN: Code duplicated, block: B:41:0x006e  */
    /* JADX WARN: Code duplicated, block: B:43:0x0076  */
    /* JADX WARN: Code duplicated, block: B:44:0x0079  */
    /* JADX WARN: Code duplicated, block: B:48:0x0080  */
    /* JADX WARN: Code duplicated, block: B:50:0x0084  */
    /* JADX WARN: Code duplicated, block: B:53:0x008f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:56:0x0095  */
    /* JADX WARN: Code duplicated, block: B:59:0x009c  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:64:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:67:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:70:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:75:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:77:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:80:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:82:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:85:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:87:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:90:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:92:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:95:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:97:0x0103  */
    /* JADX INFO: renamed from: c */
    public static final void m12912c(Modifier modifier, Function2 function2, Function2 function3, boolean z2, Shape shape, long j3, long j4, long j5, long j6, final Function2 function4, Composer composer, final int i3, final int i4) {
        int i5;
        Function2 function5;
        int i6;
        Function2 function6;
        int i7;
        int i8;
        int i9;
        long jM12885c;
        long jM12887e;
        int i10;
        Modifier modifier2;
        Function2 function7;
        boolean z3;
        Shape shapeM12888f;
        long jM12886d;
        long jM12884b;
        final Function2 function8;
        Modifier modifier3;
        final Shape shape2;
        final boolean z4;
        final long j7;
        long j8;
        final long j9;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        int i11;
        int i12;
        int i13;
        Composer composerMo14944y = composer.mo14944y(-1235788955);
        int i14 = i4 & 1;
        if (i14 != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = (composerMo14944y.mo14935p(modifier) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        int i15 = i4 & 2;
        if (i15 == 0) {
            if ((i3 & 48) == 0) {
                function5 = function2;
                i5 |= composerMo14944y.mo14911N(function5) ? 32 : 16;
            }
            i6 = i4 & 4;
            if (i6 != 0) {
                if ((i3 & 384) == 0) {
                    function6 = function3;
                    if (composerMo14944y.mo14911N(function6)) {
                        i7 = 256;
                    } else {
                        i7 = 128;
                    }
                    i5 |= i7;
                }
                i8 = i4 & 8;
                if (i8 != 0) {
                    if ((i3 & 3072) == 0) {
                        if (composerMo14944y.mo14938s(z2)) {
                            i9 = C13781a.f101803n;
                        } else {
                            i9 = 1024;
                        }
                        i5 |= i9;
                    }
                    if ((i3 & 24576) != 0) {
                        i5 |= ((i4 & 16) == 0 || !composerMo14944y.mo14935p(shape)) ? Segment.SIZE : Http2.INITIAL_MAX_FRAME_SIZE;
                    }
                    if ((196608 & i3) == 0) {
                        if ((i4 & 32) == 0) {
                            jM12885c = j3;
                            int i16 = composerMo14944y.mo14941v(jM12885c) ? 131072 : 65536;
                            i5 |= i16;
                        } else {
                            jM12885c = j3;
                        }
                        i5 |= i16;
                    } else {
                        jM12885c = j3;
                    }
                    if ((i3 & 1572864) != 0) {
                        if ((i4 & 64) == 0 || !composerMo14944y.mo14941v(j4)) {
                            i13 = 524288;
                        } else {
                            i13 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                        }
                        i5 |= i13;
                    }
                    if ((i3 & 12582912) != 0) {
                        if ((i4 & 128) == 0 || !composerMo14944y.mo14941v(j5)) {
                            i12 = 4194304;
                        } else {
                            i12 = 8388608;
                        }
                        i5 |= i12;
                    }
                    if ((100663296 & i3) == 0) {
                        jM12887e = j6;
                        if ((i4 & 256) == 0 || !composerMo14944y.mo14941v(jM12887e)) {
                            i11 = 33554432;
                        } else {
                            i11 = 67108864;
                        }
                        i5 |= i11;
                    } else {
                        jM12887e = j6;
                    }
                    if ((i4 & 512) != 0) {
                        if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                            if (composerMo14944y.mo14911N(function4)) {
                                i10 = DriveFile.MODE_WRITE_ONLY;
                            } else {
                                i10 = DriveFile.MODE_READ_ONLY;
                            }
                            i5 |= i10;
                        }
                        if ((i5 & 306783379) == 306783378 || !composerMo14944y.mo14921b()) {
                            composerMo14944y.mo14912O();
                            if ((i3 & 1) != 0 || composerMo14944y.mo14931l()) {
                                if (i14 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                } else {
                                    modifier2 = modifier;
                                }
                                if (i15 != 0) {
                                    function5 = null;
                                }
                                function7 = i6 == 0 ? function6 : null;
                                if (i8 != 0) {
                                    z3 = false;
                                } else {
                                    z3 = z2;
                                }
                                if ((i4 & 16) != 0) {
                                    shapeM12888f = SnackbarDefaults.f20533a.m12888f(composerMo14944y, 6);
                                    i5 &= -57345;
                                } else {
                                    shapeM12888f = shape;
                                }
                                if ((i4 & 32) != 0) {
                                    jM12885c = SnackbarDefaults.f20533a.m12885c(composerMo14944y, 6);
                                    i5 &= -458753;
                                }
                                if ((i4 & 64) != 0) {
                                    jM12886d = SnackbarDefaults.f20533a.m12886d(composerMo14944y, 6);
                                    i5 &= -3670017;
                                } else {
                                    jM12886d = j4;
                                }
                                if ((i4 & 128) != 0) {
                                    jM12884b = SnackbarDefaults.f20533a.m12884b(composerMo14944y, 6);
                                    i5 &= -29360129;
                                } else {
                                    jM12884b = j5;
                                }
                                if ((i4 & 256) != 0) {
                                    i5 &= -234881025;
                                    jM12887e = SnackbarDefaults.f20533a.m12887e(composerMo14944y, 6);
                                }
                            } else {
                                composerMo14944y.mo14930k();
                                if ((i4 & 16) != 0) {
                                    i5 &= -57345;
                                }
                                if ((i4 & 32) != 0) {
                                    i5 &= -458753;
                                }
                                if ((i4 & 64) != 0) {
                                    i5 &= -3670017;
                                }
                                if ((i4 & 128) != 0) {
                                    i5 &= -29360129;
                                }
                                if ((i4 & 256) != 0) {
                                    i5 &= -234881025;
                                }
                                modifier2 = modifier;
                                z3 = z2;
                                shapeM12888f = shape;
                                jM12886d = j4;
                                jM12884b = j5;
                                function7 = function6;
                            }
                            composerMo14944y.mo14903F();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1235788955, i5, -1, "androidx.compose.material3.Snackbar (Snackbar.kt:113)");
                            }
                            final boolean z5 = z3;
                            final Function2 function9 = function5;
                            final Function2 function10 = function7;
                            final long j10 = jM12884b;
                            final long j11 = jM12887e;
                            Function2 function11 = function7;
                            boolean z6 = z3;
                            int i17 = (i5 & 14) | 12779520;
                            int i18 = i5 >> 9;
                            SurfaceKt.m12940a(modifier2, shapeM12888f, jM12885c, jM12886d, 0.0f, SnackbarTokens.f24183a.m14618d(), null, ComposableLambdaKt.m16516e(-1829663446, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12922b(Composer composer2, int i19) {
                                    if ((i19 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-1829663446, i19, -1, "androidx.compose.material3.Snackbar.<anonymous> (Snackbar.kt:121)");
                                    }
                                    SnackbarTokens snackbarTokens = SnackbarTokens.f24183a;
                                    TextStyle textStyleM13460c = TypographyKt.m13460c(snackbarTokens.m14623i(), composer2, 6);
                                    final TextStyle textStyleM13460c2 = TypographyKt.m13460c(snackbarTokens.m14616b(), composer2, 6);
                                    ProvidedValue providedValueM15383d = TextKt.m13182f().m15383d(textStyleM13460c);
                                    final boolean z7 = z5;
                                    final Function2 function12 = function9;
                                    final Function2 function13 = function4;
                                    final Function2 function14 = function10;
                                    final long j12 = j10;
                                    final long j13 = j11;
                                    CompositionLocalKt.m15169b(providedValueM15383d, ComposableLambdaKt.m16516e(835891690, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$1.1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(2);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m12923b(Composer composer3, int i20) {
                                            if ((i20 & 3) == 2 && composer3.mo14921b()) {
                                                composer3.mo14930k();
                                                return;
                                            }
                                            if (ComposerKt.m15069J()) {
                                                ComposerKt.m15078S(835891690, i20, -1, "androidx.compose.material3.Snackbar.<anonymous>.<anonymous> (Snackbar.kt:124)");
                                            }
                                            if (!z7 || function12 == null) {
                                                composer3.mo14936q(-810701708);
                                                SnackbarKt.m12911b(function13, function12, function14, textStyleM13460c2, j12, j13, composer3, 0);
                                                composer3.mo14933n();
                                            } else {
                                                composer3.mo14936q(-810715387);
                                                SnackbarKt.m12910a(function13, function12, function14, textStyleM13460c2, j12, j13, composer3, 0);
                                                composer3.mo14933n();
                                            }
                                            if (ComposerKt.m15069J()) {
                                                ComposerKt.m15077R();
                                            }
                                        }

                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                            m12923b((Composer) obj, ((Number) obj2).intValue());
                                            return Unit.f175455a;
                                        }
                                    }, composer2, 54), composer2, ProvidedValue.f24868i | 48);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m12922b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54), composerMo14944y, (i18 & 7168) | i17 | (i18 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i18 & 896), 80);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                            function8 = function11;
                            modifier3 = modifier2;
                            shape2 = shapeM12888f;
                            z4 = z6;
                            j7 = jM12886d;
                            j8 = jM12887e;
                            j9 = jM12884b;
                        } else {
                            composerMo14944y.mo14930k();
                            modifier3 = modifier;
                            z4 = z2;
                            shape2 = shape;
                            function8 = function6;
                            j8 = jM12887e;
                            j7 = j4;
                            j9 = j5;
                        }
                        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                        if (scopeUpdateScopeMo14898A != null) {
                            final Modifier modifier4 = modifier3;
                            final Function2 function12 = function5;
                            final long j12 = jM12885c;
                            final long j13 = j8;
                            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12924b(Composer composer2, int i19) {
                                    SnackbarKt.m12912c(modifier4, function12, function8, z4, shape2, j12, j7, j9, j13, function4, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m12924b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            });
                        }
                    }
                    i5 |= DriveFile.MODE_READ_WRITE;
                    if ((i5 & 306783379) == 306783378) {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i14 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i15 != 0) {
                                function5 = null;
                            }
                            if (i6 == 0) {
                            }
                            if (i8 != 0) {
                                z3 = false;
                            } else {
                                z3 = z2;
                            }
                            if ((i4 & 16) != 0) {
                                shapeM12888f = SnackbarDefaults.f20533a.m12888f(composerMo14944y, 6);
                                i5 &= -57345;
                            } else {
                                shapeM12888f = shape;
                            }
                            if ((i4 & 32) != 0) {
                                jM12885c = SnackbarDefaults.f20533a.m12885c(composerMo14944y, 6);
                                i5 &= -458753;
                            }
                            if ((i4 & 64) != 0) {
                                jM12886d = SnackbarDefaults.f20533a.m12886d(composerMo14944y, 6);
                                i5 &= -3670017;
                            } else {
                                jM12886d = j4;
                            }
                            if ((i4 & 128) != 0) {
                                jM12884b = SnackbarDefaults.f20533a.m12884b(composerMo14944y, 6);
                                i5 &= -29360129;
                            } else {
                                jM12884b = j5;
                            }
                            if ((i4 & 256) != 0) {
                                i5 &= -234881025;
                                jM12887e = SnackbarDefaults.f20533a.m12887e(composerMo14944y, 6);
                            }
                        } else {
                            if (i14 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i15 != 0) {
                                function5 = null;
                            }
                            if (i6 == 0) {
                            }
                            if (i8 != 0) {
                                z3 = false;
                            } else {
                                z3 = z2;
                            }
                            if ((i4 & 16) != 0) {
                                shapeM12888f = SnackbarDefaults.f20533a.m12888f(composerMo14944y, 6);
                                i5 &= -57345;
                            } else {
                                shapeM12888f = shape;
                            }
                            if ((i4 & 32) != 0) {
                                jM12885c = SnackbarDefaults.f20533a.m12885c(composerMo14944y, 6);
                                i5 &= -458753;
                            }
                            if ((i4 & 64) != 0) {
                                jM12886d = SnackbarDefaults.f20533a.m12886d(composerMo14944y, 6);
                                i5 &= -3670017;
                            } else {
                                jM12886d = j4;
                            }
                            if ((i4 & 128) != 0) {
                                jM12884b = SnackbarDefaults.f20533a.m12884b(composerMo14944y, 6);
                                i5 &= -29360129;
                            } else {
                                jM12884b = j5;
                            }
                            if ((i4 & 256) != 0) {
                                i5 &= -234881025;
                                jM12887e = SnackbarDefaults.f20533a.m12887e(composerMo14944y, 6);
                            }
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1235788955, i5, -1, "androidx.compose.material3.Snackbar (Snackbar.kt:113)");
                        }
                        final boolean z7 = z3;
                        final Function2 function13 = function5;
                        final Function2 function14 = function7;
                        final long j14 = jM12884b;
                        final long j15 = jM12887e;
                        Function2 function15 = function7;
                        boolean z8 = z3;
                        int i19 = (i5 & 14) | 12779520;
                        int i110 = i5 >> 9;
                        SurfaceKt.m12940a(modifier2, shapeM12888f, jM12885c, jM12886d, 0.0f, SnackbarTokens.f24183a.m14618d(), null, ComposableLambdaKt.m16516e(-1829663446, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12922b(Composer composer2, int i111) {
                                if ((i111 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1829663446, i111, -1, "androidx.compose.material3.Snackbar.<anonymous> (Snackbar.kt:121)");
                                }
                                SnackbarTokens snackbarTokens = SnackbarTokens.f24183a;
                                TextStyle textStyleM13460c = TypographyKt.m13460c(snackbarTokens.m14623i(), composer2, 6);
                                final TextStyle textStyleM13460c2 = TypographyKt.m13460c(snackbarTokens.m14616b(), composer2, 6);
                                ProvidedValue providedValueM15383d = TextKt.m13182f().m15383d(textStyleM13460c);
                                final boolean z9 = z7;
                                final Function2 function16 = function13;
                                final Function2 function17 = function4;
                                final Function2 function18 = function14;
                                final long j16 = j14;
                                final long j17 = j15;
                                CompositionLocalKt.m15169b(providedValueM15383d, ComposableLambdaKt.m16516e(835891690, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$1.1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m12923b(Composer composer3, int i20) {
                                        if ((i20 & 3) == 2 && composer3.mo14921b()) {
                                            composer3.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(835891690, i20, -1, "androidx.compose.material3.Snackbar.<anonymous>.<anonymous> (Snackbar.kt:124)");
                                        }
                                        if (!z9 || function16 == null) {
                                            composer3.mo14936q(-810701708);
                                            SnackbarKt.m12911b(function17, function16, function18, textStyleM13460c2, j16, j17, composer3, 0);
                                            composer3.mo14933n();
                                        } else {
                                            composer3.mo14936q(-810715387);
                                            SnackbarKt.m12910a(function17, function16, function18, textStyleM13460c2, j16, j17, composer3, 0);
                                            composer3.mo14933n();
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m12923b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composer2, 54), composer2, ProvidedValue.f24868i | 48);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m12922b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, (i110 & 7168) | i19 | (i110 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i110 & 896), 80);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        function8 = function15;
                        modifier3 = modifier2;
                        shape2 = shapeM12888f;
                        z4 = z8;
                        j7 = jM12886d;
                        j8 = jM12887e;
                        j9 = jM12884b;
                    } else {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i14 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i15 != 0) {
                                function5 = null;
                            }
                            if (i6 == 0) {
                            }
                            if (i8 != 0) {
                                z3 = false;
                            } else {
                                z3 = z2;
                            }
                            if ((i4 & 16) != 0) {
                                shapeM12888f = SnackbarDefaults.f20533a.m12888f(composerMo14944y, 6);
                                i5 &= -57345;
                            } else {
                                shapeM12888f = shape;
                            }
                            if ((i4 & 32) != 0) {
                                jM12885c = SnackbarDefaults.f20533a.m12885c(composerMo14944y, 6);
                                i5 &= -458753;
                            }
                            if ((i4 & 64) != 0) {
                                jM12886d = SnackbarDefaults.f20533a.m12886d(composerMo14944y, 6);
                                i5 &= -3670017;
                            } else {
                                jM12886d = j4;
                            }
                            if ((i4 & 128) != 0) {
                                jM12884b = SnackbarDefaults.f20533a.m12884b(composerMo14944y, 6);
                                i5 &= -29360129;
                            } else {
                                jM12884b = j5;
                            }
                            if ((i4 & 256) != 0) {
                                i5 &= -234881025;
                                jM12887e = SnackbarDefaults.f20533a.m12887e(composerMo14944y, 6);
                            }
                        } else {
                            if (i14 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i15 != 0) {
                                function5 = null;
                            }
                            if (i6 == 0) {
                            }
                            if (i8 != 0) {
                                z3 = false;
                            } else {
                                z3 = z2;
                            }
                            if ((i4 & 16) != 0) {
                                shapeM12888f = SnackbarDefaults.f20533a.m12888f(composerMo14944y, 6);
                                i5 &= -57345;
                            } else {
                                shapeM12888f = shape;
                            }
                            if ((i4 & 32) != 0) {
                                jM12885c = SnackbarDefaults.f20533a.m12885c(composerMo14944y, 6);
                                i5 &= -458753;
                            }
                            if ((i4 & 64) != 0) {
                                jM12886d = SnackbarDefaults.f20533a.m12886d(composerMo14944y, 6);
                                i5 &= -3670017;
                            } else {
                                jM12886d = j4;
                            }
                            if ((i4 & 128) != 0) {
                                jM12884b = SnackbarDefaults.f20533a.m12884b(composerMo14944y, 6);
                                i5 &= -29360129;
                            } else {
                                jM12884b = j5;
                            }
                            if ((i4 & 256) != 0) {
                                i5 &= -234881025;
                                jM12887e = SnackbarDefaults.f20533a.m12887e(composerMo14944y, 6);
                            }
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1235788955, i5, -1, "androidx.compose.material3.Snackbar (Snackbar.kt:113)");
                        }
                        final boolean z9 = z3;
                        final Function2 function16 = function5;
                        final Function2 function17 = function7;
                        final long j16 = jM12884b;
                        final long j17 = jM12887e;
                        Function2 function18 = function7;
                        boolean z10 = z3;
                        int i111 = (i5 & 14) | 12779520;
                        int i112 = i5 >> 9;
                        SurfaceKt.m12940a(modifier2, shapeM12888f, jM12885c, jM12886d, 0.0f, SnackbarTokens.f24183a.m14618d(), null, ComposableLambdaKt.m16516e(-1829663446, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12922b(Composer composer2, int i113) {
                                if ((i113 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1829663446, i113, -1, "androidx.compose.material3.Snackbar.<anonymous> (Snackbar.kt:121)");
                                }
                                SnackbarTokens snackbarTokens = SnackbarTokens.f24183a;
                                TextStyle textStyleM13460c = TypographyKt.m13460c(snackbarTokens.m14623i(), composer2, 6);
                                final TextStyle textStyleM13460c2 = TypographyKt.m13460c(snackbarTokens.m14616b(), composer2, 6);
                                ProvidedValue providedValueM15383d = TextKt.m13182f().m15383d(textStyleM13460c);
                                final boolean z11 = z9;
                                final Function2 function19 = function16;
                                final Function2 function110 = function4;
                                final Function2 function111 = function17;
                                final long j18 = j16;
                                final long j19 = j17;
                                CompositionLocalKt.m15169b(providedValueM15383d, ComposableLambdaKt.m16516e(835891690, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$1.1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m12923b(Composer composer3, int i20) {
                                        if ((i20 & 3) == 2 && composer3.mo14921b()) {
                                            composer3.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(835891690, i20, -1, "androidx.compose.material3.Snackbar.<anonymous>.<anonymous> (Snackbar.kt:124)");
                                        }
                                        if (!z11 || function19 == null) {
                                            composer3.mo14936q(-810701708);
                                            SnackbarKt.m12911b(function110, function19, function111, textStyleM13460c2, j18, j19, composer3, 0);
                                            composer3.mo14933n();
                                        } else {
                                            composer3.mo14936q(-810715387);
                                            SnackbarKt.m12910a(function110, function19, function111, textStyleM13460c2, j18, j19, composer3, 0);
                                            composer3.mo14933n();
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m12923b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composer2, 54), composer2, ProvidedValue.f24868i | 48);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m12922b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, (i112 & 7168) | i111 | (i112 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i112 & 896), 80);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        function8 = function18;
                        modifier3 = modifier2;
                        shape2 = shapeM12888f;
                        z4 = z10;
                        j7 = jM12886d;
                        j8 = jM12887e;
                        j9 = jM12884b;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        final Modifier modifier5 = modifier3;
                        final Function2 function19 = function5;
                        final long j18 = jM12885c;
                        final long j19 = j8;
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12924b(Composer composer2, int i113) {
                                SnackbarKt.m12912c(modifier5, function19, function8, z4, shape2, j18, j7, j9, j19, function4, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m12924b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= 3072;
                if ((i3 & 24576) != 0) {
                    i5 |= ((i4 & 16) == 0 || !composerMo14944y.mo14935p(shape)) ? Segment.SIZE : Http2.INITIAL_MAX_FRAME_SIZE;
                }
                if ((196608 & i3) == 0) {
                    if ((i4 & 32) == 0) {
                        jM12885c = j3;
                        if (composerMo14944y.mo14941v(jM12885c)) {
                        }
                        i5 |= i16;
                    } else {
                        jM12885c = j3;
                    }
                    i5 |= i16;
                } else {
                    jM12885c = j3;
                }
                if ((i3 & 1572864) != 0) {
                    if ((i4 & 64) == 0) {
                        i13 = 524288;
                    } else {
                        i13 = 524288;
                    }
                    i5 |= i13;
                }
                if ((i3 & 12582912) != 0) {
                    if ((i4 & 128) == 0) {
                        i12 = 4194304;
                    } else {
                        i12 = 4194304;
                    }
                    i5 |= i12;
                }
                if ((100663296 & i3) == 0) {
                    jM12887e = j6;
                    if ((i4 & 256) == 0) {
                        i11 = 33554432;
                    } else {
                        i11 = 33554432;
                    }
                    i5 |= i11;
                } else {
                    jM12887e = j6;
                }
                if ((i4 & 512) != 0) {
                    if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                        if (composerMo14944y.mo14911N(function4)) {
                            i10 = DriveFile.MODE_WRITE_ONLY;
                        } else {
                            i10 = DriveFile.MODE_READ_ONLY;
                        }
                        i5 |= i10;
                    }
                    if ((i5 & 306783379) == 306783378) {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i14 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i15 != 0) {
                                function5 = null;
                            }
                            if (i6 == 0) {
                            }
                            if (i8 != 0) {
                                z3 = false;
                            } else {
                                z3 = z2;
                            }
                            if ((i4 & 16) != 0) {
                                shapeM12888f = SnackbarDefaults.f20533a.m12888f(composerMo14944y, 6);
                                i5 &= -57345;
                            } else {
                                shapeM12888f = shape;
                            }
                            if ((i4 & 32) != 0) {
                                jM12885c = SnackbarDefaults.f20533a.m12885c(composerMo14944y, 6);
                                i5 &= -458753;
                            }
                            if ((i4 & 64) != 0) {
                                jM12886d = SnackbarDefaults.f20533a.m12886d(composerMo14944y, 6);
                                i5 &= -3670017;
                            } else {
                                jM12886d = j4;
                            }
                            if ((i4 & 128) != 0) {
                                jM12884b = SnackbarDefaults.f20533a.m12884b(composerMo14944y, 6);
                                i5 &= -29360129;
                            } else {
                                jM12884b = j5;
                            }
                            if ((i4 & 256) != 0) {
                                i5 &= -234881025;
                                jM12887e = SnackbarDefaults.f20533a.m12887e(composerMo14944y, 6);
                            }
                        } else {
                            if (i14 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i15 != 0) {
                                function5 = null;
                            }
                            if (i6 == 0) {
                            }
                            if (i8 != 0) {
                                z3 = false;
                            } else {
                                z3 = z2;
                            }
                            if ((i4 & 16) != 0) {
                                shapeM12888f = SnackbarDefaults.f20533a.m12888f(composerMo14944y, 6);
                                i5 &= -57345;
                            } else {
                                shapeM12888f = shape;
                            }
                            if ((i4 & 32) != 0) {
                                jM12885c = SnackbarDefaults.f20533a.m12885c(composerMo14944y, 6);
                                i5 &= -458753;
                            }
                            if ((i4 & 64) != 0) {
                                jM12886d = SnackbarDefaults.f20533a.m12886d(composerMo14944y, 6);
                                i5 &= -3670017;
                            } else {
                                jM12886d = j4;
                            }
                            if ((i4 & 128) != 0) {
                                jM12884b = SnackbarDefaults.f20533a.m12884b(composerMo14944y, 6);
                                i5 &= -29360129;
                            } else {
                                jM12884b = j5;
                            }
                            if ((i4 & 256) != 0) {
                                i5 &= -234881025;
                                jM12887e = SnackbarDefaults.f20533a.m12887e(composerMo14944y, 6);
                            }
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1235788955, i5, -1, "androidx.compose.material3.Snackbar (Snackbar.kt:113)");
                        }
                        final boolean z11 = z3;
                        final Function2 function110 = function5;
                        final Function2 function111 = function7;
                        final long j110 = jM12884b;
                        final long j111 = jM12887e;
                        Function2 function112 = function7;
                        boolean z12 = z3;
                        int i113 = (i5 & 14) | 12779520;
                        int i114 = i5 >> 9;
                        SurfaceKt.m12940a(modifier2, shapeM12888f, jM12885c, jM12886d, 0.0f, SnackbarTokens.f24183a.m14618d(), null, ComposableLambdaKt.m16516e(-1829663446, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12922b(Composer composer2, int i115) {
                                if ((i115 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1829663446, i115, -1, "androidx.compose.material3.Snackbar.<anonymous> (Snackbar.kt:121)");
                                }
                                SnackbarTokens snackbarTokens = SnackbarTokens.f24183a;
                                TextStyle textStyleM13460c = TypographyKt.m13460c(snackbarTokens.m14623i(), composer2, 6);
                                final TextStyle textStyleM13460c2 = TypographyKt.m13460c(snackbarTokens.m14616b(), composer2, 6);
                                ProvidedValue providedValueM15383d = TextKt.m13182f().m15383d(textStyleM13460c);
                                final boolean z13 = z11;
                                final Function2 function113 = function110;
                                final Function2 function114 = function4;
                                final Function2 function115 = function111;
                                final long j112 = j110;
                                final long j113 = j111;
                                CompositionLocalKt.m15169b(providedValueM15383d, ComposableLambdaKt.m16516e(835891690, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$1.1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m12923b(Composer composer3, int i20) {
                                        if ((i20 & 3) == 2 && composer3.mo14921b()) {
                                            composer3.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(835891690, i20, -1, "androidx.compose.material3.Snackbar.<anonymous>.<anonymous> (Snackbar.kt:124)");
                                        }
                                        if (!z13 || function113 == null) {
                                            composer3.mo14936q(-810701708);
                                            SnackbarKt.m12911b(function114, function113, function115, textStyleM13460c2, j112, j113, composer3, 0);
                                            composer3.mo14933n();
                                        } else {
                                            composer3.mo14936q(-810715387);
                                            SnackbarKt.m12910a(function114, function113, function115, textStyleM13460c2, j112, j113, composer3, 0);
                                            composer3.mo14933n();
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m12923b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composer2, 54), composer2, ProvidedValue.f24868i | 48);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m12922b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, (i114 & 7168) | i113 | (i114 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i114 & 896), 80);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        function8 = function112;
                        modifier3 = modifier2;
                        shape2 = shapeM12888f;
                        z4 = z12;
                        j7 = jM12886d;
                        j8 = jM12887e;
                        j9 = jM12884b;
                    } else {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i14 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i15 != 0) {
                                function5 = null;
                            }
                            if (i6 == 0) {
                            }
                            if (i8 != 0) {
                                z3 = false;
                            } else {
                                z3 = z2;
                            }
                            if ((i4 & 16) != 0) {
                                shapeM12888f = SnackbarDefaults.f20533a.m12888f(composerMo14944y, 6);
                                i5 &= -57345;
                            } else {
                                shapeM12888f = shape;
                            }
                            if ((i4 & 32) != 0) {
                                jM12885c = SnackbarDefaults.f20533a.m12885c(composerMo14944y, 6);
                                i5 &= -458753;
                            }
                            if ((i4 & 64) != 0) {
                                jM12886d = SnackbarDefaults.f20533a.m12886d(composerMo14944y, 6);
                                i5 &= -3670017;
                            } else {
                                jM12886d = j4;
                            }
                            if ((i4 & 128) != 0) {
                                jM12884b = SnackbarDefaults.f20533a.m12884b(composerMo14944y, 6);
                                i5 &= -29360129;
                            } else {
                                jM12884b = j5;
                            }
                            if ((i4 & 256) != 0) {
                                i5 &= -234881025;
                                jM12887e = SnackbarDefaults.f20533a.m12887e(composerMo14944y, 6);
                            }
                        } else {
                            if (i14 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i15 != 0) {
                                function5 = null;
                            }
                            if (i6 == 0) {
                            }
                            if (i8 != 0) {
                                z3 = false;
                            } else {
                                z3 = z2;
                            }
                            if ((i4 & 16) != 0) {
                                shapeM12888f = SnackbarDefaults.f20533a.m12888f(composerMo14944y, 6);
                                i5 &= -57345;
                            } else {
                                shapeM12888f = shape;
                            }
                            if ((i4 & 32) != 0) {
                                jM12885c = SnackbarDefaults.f20533a.m12885c(composerMo14944y, 6);
                                i5 &= -458753;
                            }
                            if ((i4 & 64) != 0) {
                                jM12886d = SnackbarDefaults.f20533a.m12886d(composerMo14944y, 6);
                                i5 &= -3670017;
                            } else {
                                jM12886d = j4;
                            }
                            if ((i4 & 128) != 0) {
                                jM12884b = SnackbarDefaults.f20533a.m12884b(composerMo14944y, 6);
                                i5 &= -29360129;
                            } else {
                                jM12884b = j5;
                            }
                            if ((i4 & 256) != 0) {
                                i5 &= -234881025;
                                jM12887e = SnackbarDefaults.f20533a.m12887e(composerMo14944y, 6);
                            }
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1235788955, i5, -1, "androidx.compose.material3.Snackbar (Snackbar.kt:113)");
                        }
                        final boolean z13 = z3;
                        final Function2 function113 = function5;
                        final Function2 function114 = function7;
                        final long j112 = jM12884b;
                        final long j113 = jM12887e;
                        Function2 function115 = function7;
                        boolean z14 = z3;
                        int i115 = (i5 & 14) | 12779520;
                        int i116 = i5 >> 9;
                        SurfaceKt.m12940a(modifier2, shapeM12888f, jM12885c, jM12886d, 0.0f, SnackbarTokens.f24183a.m14618d(), null, ComposableLambdaKt.m16516e(-1829663446, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12922b(Composer composer2, int i117) {
                                if ((i117 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1829663446, i117, -1, "androidx.compose.material3.Snackbar.<anonymous> (Snackbar.kt:121)");
                                }
                                SnackbarTokens snackbarTokens = SnackbarTokens.f24183a;
                                TextStyle textStyleM13460c = TypographyKt.m13460c(snackbarTokens.m14623i(), composer2, 6);
                                final TextStyle textStyleM13460c2 = TypographyKt.m13460c(snackbarTokens.m14616b(), composer2, 6);
                                ProvidedValue providedValueM15383d = TextKt.m13182f().m15383d(textStyleM13460c);
                                final boolean z15 = z13;
                                final Function2 function116 = function113;
                                final Function2 function117 = function4;
                                final Function2 function118 = function114;
                                final long j114 = j112;
                                final long j115 = j113;
                                CompositionLocalKt.m15169b(providedValueM15383d, ComposableLambdaKt.m16516e(835891690, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$1.1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m12923b(Composer composer3, int i20) {
                                        if ((i20 & 3) == 2 && composer3.mo14921b()) {
                                            composer3.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(835891690, i20, -1, "androidx.compose.material3.Snackbar.<anonymous>.<anonymous> (Snackbar.kt:124)");
                                        }
                                        if (!z15 || function116 == null) {
                                            composer3.mo14936q(-810701708);
                                            SnackbarKt.m12911b(function117, function116, function118, textStyleM13460c2, j114, j115, composer3, 0);
                                            composer3.mo14933n();
                                        } else {
                                            composer3.mo14936q(-810715387);
                                            SnackbarKt.m12910a(function117, function116, function118, textStyleM13460c2, j114, j115, composer3, 0);
                                            composer3.mo14933n();
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m12923b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composer2, 54), composer2, ProvidedValue.f24868i | 48);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m12922b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, (i116 & 7168) | i115 | (i116 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i116 & 896), 80);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        function8 = function115;
                        modifier3 = modifier2;
                        shape2 = shapeM12888f;
                        z4 = z14;
                        j7 = jM12886d;
                        j8 = jM12887e;
                        j9 = jM12884b;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        final Modifier modifier6 = modifier3;
                        final Function2 function116 = function5;
                        final long j114 = jM12885c;
                        final long j115 = j8;
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12924b(Composer composer2, int i117) {
                                SnackbarKt.m12912c(modifier6, function116, function8, z4, shape2, j114, j7, j9, j115, function4, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m12924b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= DriveFile.MODE_READ_WRITE;
                if ((i5 & 306783379) == 306783378) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i14 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i15 != 0) {
                            function5 = null;
                        }
                        if (i6 == 0) {
                        }
                        if (i8 != 0) {
                            z3 = false;
                        } else {
                            z3 = z2;
                        }
                        if ((i4 & 16) != 0) {
                            shapeM12888f = SnackbarDefaults.f20533a.m12888f(composerMo14944y, 6);
                            i5 &= -57345;
                        } else {
                            shapeM12888f = shape;
                        }
                        if ((i4 & 32) != 0) {
                            jM12885c = SnackbarDefaults.f20533a.m12885c(composerMo14944y, 6);
                            i5 &= -458753;
                        }
                        if ((i4 & 64) != 0) {
                            jM12886d = SnackbarDefaults.f20533a.m12886d(composerMo14944y, 6);
                            i5 &= -3670017;
                        } else {
                            jM12886d = j4;
                        }
                        if ((i4 & 128) != 0) {
                            jM12884b = SnackbarDefaults.f20533a.m12884b(composerMo14944y, 6);
                            i5 &= -29360129;
                        } else {
                            jM12884b = j5;
                        }
                        if ((i4 & 256) != 0) {
                            i5 &= -234881025;
                            jM12887e = SnackbarDefaults.f20533a.m12887e(composerMo14944y, 6);
                        }
                    } else {
                        if (i14 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i15 != 0) {
                            function5 = null;
                        }
                        if (i6 == 0) {
                        }
                        if (i8 != 0) {
                            z3 = false;
                        } else {
                            z3 = z2;
                        }
                        if ((i4 & 16) != 0) {
                            shapeM12888f = SnackbarDefaults.f20533a.m12888f(composerMo14944y, 6);
                            i5 &= -57345;
                        } else {
                            shapeM12888f = shape;
                        }
                        if ((i4 & 32) != 0) {
                            jM12885c = SnackbarDefaults.f20533a.m12885c(composerMo14944y, 6);
                            i5 &= -458753;
                        }
                        if ((i4 & 64) != 0) {
                            jM12886d = SnackbarDefaults.f20533a.m12886d(composerMo14944y, 6);
                            i5 &= -3670017;
                        } else {
                            jM12886d = j4;
                        }
                        if ((i4 & 128) != 0) {
                            jM12884b = SnackbarDefaults.f20533a.m12884b(composerMo14944y, 6);
                            i5 &= -29360129;
                        } else {
                            jM12884b = j5;
                        }
                        if ((i4 & 256) != 0) {
                            i5 &= -234881025;
                            jM12887e = SnackbarDefaults.f20533a.m12887e(composerMo14944y, 6);
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1235788955, i5, -1, "androidx.compose.material3.Snackbar (Snackbar.kt:113)");
                    }
                    final boolean z15 = z3;
                    final Function2 function117 = function5;
                    final Function2 function118 = function7;
                    final long j116 = jM12884b;
                    final long j117 = jM12887e;
                    Function2 function119 = function7;
                    boolean z16 = z3;
                    int i117 = (i5 & 14) | 12779520;
                    int i118 = i5 >> 9;
                    SurfaceKt.m12940a(modifier2, shapeM12888f, jM12885c, jM12886d, 0.0f, SnackbarTokens.f24183a.m14618d(), null, ComposableLambdaKt.m16516e(-1829663446, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12922b(Composer composer2, int i119) {
                            if ((i119 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1829663446, i119, -1, "androidx.compose.material3.Snackbar.<anonymous> (Snackbar.kt:121)");
                            }
                            SnackbarTokens snackbarTokens = SnackbarTokens.f24183a;
                            TextStyle textStyleM13460c = TypographyKt.m13460c(snackbarTokens.m14623i(), composer2, 6);
                            final TextStyle textStyleM13460c2 = TypographyKt.m13460c(snackbarTokens.m14616b(), composer2, 6);
                            ProvidedValue providedValueM15383d = TextKt.m13182f().m15383d(textStyleM13460c);
                            final boolean z17 = z15;
                            final Function2 function1110 = function117;
                            final Function2 function1111 = function4;
                            final Function2 function1112 = function118;
                            final long j118 = j116;
                            final long j119 = j117;
                            CompositionLocalKt.m15169b(providedValueM15383d, ComposableLambdaKt.m16516e(835891690, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$1.1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12923b(Composer composer3, int i20) {
                                    if ((i20 & 3) == 2 && composer3.mo14921b()) {
                                        composer3.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(835891690, i20, -1, "androidx.compose.material3.Snackbar.<anonymous>.<anonymous> (Snackbar.kt:124)");
                                    }
                                    if (!z17 || function1110 == null) {
                                        composer3.mo14936q(-810701708);
                                        SnackbarKt.m12911b(function1111, function1110, function1112, textStyleM13460c2, j118, j119, composer3, 0);
                                        composer3.mo14933n();
                                    } else {
                                        composer3.mo14936q(-810715387);
                                        SnackbarKt.m12910a(function1111, function1110, function1112, textStyleM13460c2, j118, j119, composer3, 0);
                                        composer3.mo14933n();
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m12923b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer2, 54), composer2, ProvidedValue.f24868i | 48);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12922b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, (i118 & 7168) | i117 | (i118 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i118 & 896), 80);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    function8 = function119;
                    modifier3 = modifier2;
                    shape2 = shapeM12888f;
                    z4 = z16;
                    j7 = jM12886d;
                    j8 = jM12887e;
                    j9 = jM12884b;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i14 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i15 != 0) {
                            function5 = null;
                        }
                        if (i6 == 0) {
                        }
                        if (i8 != 0) {
                            z3 = false;
                        } else {
                            z3 = z2;
                        }
                        if ((i4 & 16) != 0) {
                            shapeM12888f = SnackbarDefaults.f20533a.m12888f(composerMo14944y, 6);
                            i5 &= -57345;
                        } else {
                            shapeM12888f = shape;
                        }
                        if ((i4 & 32) != 0) {
                            jM12885c = SnackbarDefaults.f20533a.m12885c(composerMo14944y, 6);
                            i5 &= -458753;
                        }
                        if ((i4 & 64) != 0) {
                            jM12886d = SnackbarDefaults.f20533a.m12886d(composerMo14944y, 6);
                            i5 &= -3670017;
                        } else {
                            jM12886d = j4;
                        }
                        if ((i4 & 128) != 0) {
                            jM12884b = SnackbarDefaults.f20533a.m12884b(composerMo14944y, 6);
                            i5 &= -29360129;
                        } else {
                            jM12884b = j5;
                        }
                        if ((i4 & 256) != 0) {
                            i5 &= -234881025;
                            jM12887e = SnackbarDefaults.f20533a.m12887e(composerMo14944y, 6);
                        }
                    } else {
                        if (i14 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i15 != 0) {
                            function5 = null;
                        }
                        if (i6 == 0) {
                        }
                        if (i8 != 0) {
                            z3 = false;
                        } else {
                            z3 = z2;
                        }
                        if ((i4 & 16) != 0) {
                            shapeM12888f = SnackbarDefaults.f20533a.m12888f(composerMo14944y, 6);
                            i5 &= -57345;
                        } else {
                            shapeM12888f = shape;
                        }
                        if ((i4 & 32) != 0) {
                            jM12885c = SnackbarDefaults.f20533a.m12885c(composerMo14944y, 6);
                            i5 &= -458753;
                        }
                        if ((i4 & 64) != 0) {
                            jM12886d = SnackbarDefaults.f20533a.m12886d(composerMo14944y, 6);
                            i5 &= -3670017;
                        } else {
                            jM12886d = j4;
                        }
                        if ((i4 & 128) != 0) {
                            jM12884b = SnackbarDefaults.f20533a.m12884b(composerMo14944y, 6);
                            i5 &= -29360129;
                        } else {
                            jM12884b = j5;
                        }
                        if ((i4 & 256) != 0) {
                            i5 &= -234881025;
                            jM12887e = SnackbarDefaults.f20533a.m12887e(composerMo14944y, 6);
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1235788955, i5, -1, "androidx.compose.material3.Snackbar (Snackbar.kt:113)");
                    }
                    final boolean z17 = z3;
                    final Function2 function1110 = function5;
                    final Function2 function1111 = function7;
                    final long j118 = jM12884b;
                    final long j119 = jM12887e;
                    Function2 function1112 = function7;
                    boolean z18 = z3;
                    int i119 = (i5 & 14) | 12779520;
                    int i1110 = i5 >> 9;
                    SurfaceKt.m12940a(modifier2, shapeM12888f, jM12885c, jM12886d, 0.0f, SnackbarTokens.f24183a.m14618d(), null, ComposableLambdaKt.m16516e(-1829663446, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12922b(Composer composer2, int i1111) {
                            if ((i1111 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1829663446, i1111, -1, "androidx.compose.material3.Snackbar.<anonymous> (Snackbar.kt:121)");
                            }
                            SnackbarTokens snackbarTokens = SnackbarTokens.f24183a;
                            TextStyle textStyleM13460c = TypographyKt.m13460c(snackbarTokens.m14623i(), composer2, 6);
                            final TextStyle textStyleM13460c2 = TypographyKt.m13460c(snackbarTokens.m14616b(), composer2, 6);
                            ProvidedValue providedValueM15383d = TextKt.m13182f().m15383d(textStyleM13460c);
                            final boolean z19 = z17;
                            final Function2 function1113 = function1110;
                            final Function2 function1114 = function4;
                            final Function2 function1115 = function1111;
                            final long j1110 = j118;
                            final long j1111 = j119;
                            CompositionLocalKt.m15169b(providedValueM15383d, ComposableLambdaKt.m16516e(835891690, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$1.1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12923b(Composer composer3, int i20) {
                                    if ((i20 & 3) == 2 && composer3.mo14921b()) {
                                        composer3.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(835891690, i20, -1, "androidx.compose.material3.Snackbar.<anonymous>.<anonymous> (Snackbar.kt:124)");
                                    }
                                    if (!z19 || function1113 == null) {
                                        composer3.mo14936q(-810701708);
                                        SnackbarKt.m12911b(function1114, function1113, function1115, textStyleM13460c2, j1110, j1111, composer3, 0);
                                        composer3.mo14933n();
                                    } else {
                                        composer3.mo14936q(-810715387);
                                        SnackbarKt.m12910a(function1114, function1113, function1115, textStyleM13460c2, j1110, j1111, composer3, 0);
                                        composer3.mo14933n();
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m12923b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer2, 54), composer2, ProvidedValue.f24868i | 48);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12922b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, (i1110 & 7168) | i119 | (i1110 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i1110 & 896), 80);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    function8 = function1112;
                    modifier3 = modifier2;
                    shape2 = shapeM12888f;
                    z4 = z18;
                    j7 = jM12886d;
                    j8 = jM12887e;
                    j9 = jM12884b;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier7 = modifier3;
                    final Function2 function1113 = function5;
                    final long j1110 = jM12885c;
                    final long j1111 = j8;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12924b(Composer composer2, int i1111) {
                            SnackbarKt.m12912c(modifier7, function1113, function8, z4, shape2, j1110, j7, j9, j1111, function4, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12924b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 384;
            function6 = function3;
            i8 = i4 & 8;
            if (i8 != 0) {
                if ((i3 & 3072) == 0) {
                    if (composerMo14944y.mo14938s(z2)) {
                        i9 = C13781a.f101803n;
                    } else {
                        i9 = 1024;
                    }
                    i5 |= i9;
                }
                if ((i3 & 24576) != 0) {
                    i5 |= ((i4 & 16) == 0 || !composerMo14944y.mo14935p(shape)) ? Segment.SIZE : Http2.INITIAL_MAX_FRAME_SIZE;
                }
                if ((196608 & i3) == 0) {
                    if ((i4 & 32) == 0) {
                        jM12885c = j3;
                        if (composerMo14944y.mo14941v(jM12885c)) {
                        }
                        i5 |= i16;
                    } else {
                        jM12885c = j3;
                    }
                    i5 |= i16;
                } else {
                    jM12885c = j3;
                }
                if ((i3 & 1572864) != 0) {
                    if ((i4 & 64) == 0) {
                        i13 = 524288;
                    } else {
                        i13 = 524288;
                    }
                    i5 |= i13;
                }
                if ((i3 & 12582912) != 0) {
                    if ((i4 & 128) == 0) {
                        i12 = 4194304;
                    } else {
                        i12 = 4194304;
                    }
                    i5 |= i12;
                }
                if ((100663296 & i3) == 0) {
                    jM12887e = j6;
                    if ((i4 & 256) == 0) {
                        i11 = 33554432;
                    } else {
                        i11 = 33554432;
                    }
                    i5 |= i11;
                } else {
                    jM12887e = j6;
                }
                if ((i4 & 512) != 0) {
                    if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                        if (composerMo14944y.mo14911N(function4)) {
                            i10 = DriveFile.MODE_WRITE_ONLY;
                        } else {
                            i10 = DriveFile.MODE_READ_ONLY;
                        }
                        i5 |= i10;
                    }
                    if ((i5 & 306783379) == 306783378) {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i14 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i15 != 0) {
                                function5 = null;
                            }
                            if (i6 == 0) {
                            }
                            if (i8 != 0) {
                                z3 = false;
                            } else {
                                z3 = z2;
                            }
                            if ((i4 & 16) != 0) {
                                shapeM12888f = SnackbarDefaults.f20533a.m12888f(composerMo14944y, 6);
                                i5 &= -57345;
                            } else {
                                shapeM12888f = shape;
                            }
                            if ((i4 & 32) != 0) {
                                jM12885c = SnackbarDefaults.f20533a.m12885c(composerMo14944y, 6);
                                i5 &= -458753;
                            }
                            if ((i4 & 64) != 0) {
                                jM12886d = SnackbarDefaults.f20533a.m12886d(composerMo14944y, 6);
                                i5 &= -3670017;
                            } else {
                                jM12886d = j4;
                            }
                            if ((i4 & 128) != 0) {
                                jM12884b = SnackbarDefaults.f20533a.m12884b(composerMo14944y, 6);
                                i5 &= -29360129;
                            } else {
                                jM12884b = j5;
                            }
                            if ((i4 & 256) != 0) {
                                i5 &= -234881025;
                                jM12887e = SnackbarDefaults.f20533a.m12887e(composerMo14944y, 6);
                            }
                        } else {
                            if (i14 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i15 != 0) {
                                function5 = null;
                            }
                            if (i6 == 0) {
                            }
                            if (i8 != 0) {
                                z3 = false;
                            } else {
                                z3 = z2;
                            }
                            if ((i4 & 16) != 0) {
                                shapeM12888f = SnackbarDefaults.f20533a.m12888f(composerMo14944y, 6);
                                i5 &= -57345;
                            } else {
                                shapeM12888f = shape;
                            }
                            if ((i4 & 32) != 0) {
                                jM12885c = SnackbarDefaults.f20533a.m12885c(composerMo14944y, 6);
                                i5 &= -458753;
                            }
                            if ((i4 & 64) != 0) {
                                jM12886d = SnackbarDefaults.f20533a.m12886d(composerMo14944y, 6);
                                i5 &= -3670017;
                            } else {
                                jM12886d = j4;
                            }
                            if ((i4 & 128) != 0) {
                                jM12884b = SnackbarDefaults.f20533a.m12884b(composerMo14944y, 6);
                                i5 &= -29360129;
                            } else {
                                jM12884b = j5;
                            }
                            if ((i4 & 256) != 0) {
                                i5 &= -234881025;
                                jM12887e = SnackbarDefaults.f20533a.m12887e(composerMo14944y, 6);
                            }
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1235788955, i5, -1, "androidx.compose.material3.Snackbar (Snackbar.kt:113)");
                        }
                        final boolean z19 = z3;
                        final Function2 function1114 = function5;
                        final Function2 function1115 = function7;
                        final long j1112 = jM12884b;
                        final long j1113 = jM12887e;
                        Function2 function1116 = function7;
                        boolean z110 = z3;
                        int i1111 = (i5 & 14) | 12779520;
                        int i1112 = i5 >> 9;
                        SurfaceKt.m12940a(modifier2, shapeM12888f, jM12885c, jM12886d, 0.0f, SnackbarTokens.f24183a.m14618d(), null, ComposableLambdaKt.m16516e(-1829663446, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12922b(Composer composer2, int i1113) {
                                if ((i1113 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1829663446, i1113, -1, "androidx.compose.material3.Snackbar.<anonymous> (Snackbar.kt:121)");
                                }
                                SnackbarTokens snackbarTokens = SnackbarTokens.f24183a;
                                TextStyle textStyleM13460c = TypographyKt.m13460c(snackbarTokens.m14623i(), composer2, 6);
                                final TextStyle textStyleM13460c2 = TypographyKt.m13460c(snackbarTokens.m14616b(), composer2, 6);
                                ProvidedValue providedValueM15383d = TextKt.m13182f().m15383d(textStyleM13460c);
                                final boolean z111 = z19;
                                final Function2 function1117 = function1114;
                                final Function2 function1118 = function4;
                                final Function2 function1119 = function1115;
                                final long j1114 = j1112;
                                final long j1115 = j1113;
                                CompositionLocalKt.m15169b(providedValueM15383d, ComposableLambdaKt.m16516e(835891690, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$1.1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m12923b(Composer composer3, int i20) {
                                        if ((i20 & 3) == 2 && composer3.mo14921b()) {
                                            composer3.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(835891690, i20, -1, "androidx.compose.material3.Snackbar.<anonymous>.<anonymous> (Snackbar.kt:124)");
                                        }
                                        if (!z111 || function1117 == null) {
                                            composer3.mo14936q(-810701708);
                                            SnackbarKt.m12911b(function1118, function1117, function1119, textStyleM13460c2, j1114, j1115, composer3, 0);
                                            composer3.mo14933n();
                                        } else {
                                            composer3.mo14936q(-810715387);
                                            SnackbarKt.m12910a(function1118, function1117, function1119, textStyleM13460c2, j1114, j1115, composer3, 0);
                                            composer3.mo14933n();
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m12923b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composer2, 54), composer2, ProvidedValue.f24868i | 48);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m12922b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, (i1112 & 7168) | i1111 | (i1112 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i1112 & 896), 80);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        function8 = function1116;
                        modifier3 = modifier2;
                        shape2 = shapeM12888f;
                        z4 = z110;
                        j7 = jM12886d;
                        j8 = jM12887e;
                        j9 = jM12884b;
                    } else {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i14 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i15 != 0) {
                                function5 = null;
                            }
                            if (i6 == 0) {
                            }
                            if (i8 != 0) {
                                z3 = false;
                            } else {
                                z3 = z2;
                            }
                            if ((i4 & 16) != 0) {
                                shapeM12888f = SnackbarDefaults.f20533a.m12888f(composerMo14944y, 6);
                                i5 &= -57345;
                            } else {
                                shapeM12888f = shape;
                            }
                            if ((i4 & 32) != 0) {
                                jM12885c = SnackbarDefaults.f20533a.m12885c(composerMo14944y, 6);
                                i5 &= -458753;
                            }
                            if ((i4 & 64) != 0) {
                                jM12886d = SnackbarDefaults.f20533a.m12886d(composerMo14944y, 6);
                                i5 &= -3670017;
                            } else {
                                jM12886d = j4;
                            }
                            if ((i4 & 128) != 0) {
                                jM12884b = SnackbarDefaults.f20533a.m12884b(composerMo14944y, 6);
                                i5 &= -29360129;
                            } else {
                                jM12884b = j5;
                            }
                            if ((i4 & 256) != 0) {
                                i5 &= -234881025;
                                jM12887e = SnackbarDefaults.f20533a.m12887e(composerMo14944y, 6);
                            }
                        } else {
                            if (i14 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i15 != 0) {
                                function5 = null;
                            }
                            if (i6 == 0) {
                            }
                            if (i8 != 0) {
                                z3 = false;
                            } else {
                                z3 = z2;
                            }
                            if ((i4 & 16) != 0) {
                                shapeM12888f = SnackbarDefaults.f20533a.m12888f(composerMo14944y, 6);
                                i5 &= -57345;
                            } else {
                                shapeM12888f = shape;
                            }
                            if ((i4 & 32) != 0) {
                                jM12885c = SnackbarDefaults.f20533a.m12885c(composerMo14944y, 6);
                                i5 &= -458753;
                            }
                            if ((i4 & 64) != 0) {
                                jM12886d = SnackbarDefaults.f20533a.m12886d(composerMo14944y, 6);
                                i5 &= -3670017;
                            } else {
                                jM12886d = j4;
                            }
                            if ((i4 & 128) != 0) {
                                jM12884b = SnackbarDefaults.f20533a.m12884b(composerMo14944y, 6);
                                i5 &= -29360129;
                            } else {
                                jM12884b = j5;
                            }
                            if ((i4 & 256) != 0) {
                                i5 &= -234881025;
                                jM12887e = SnackbarDefaults.f20533a.m12887e(composerMo14944y, 6);
                            }
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1235788955, i5, -1, "androidx.compose.material3.Snackbar (Snackbar.kt:113)");
                        }
                        final boolean z111 = z3;
                        final Function2 function1117 = function5;
                        final Function2 function1118 = function7;
                        final long j1114 = jM12884b;
                        final long j1115 = jM12887e;
                        Function2 function1119 = function7;
                        boolean z112 = z3;
                        int i1113 = (i5 & 14) | 12779520;
                        int i1114 = i5 >> 9;
                        SurfaceKt.m12940a(modifier2, shapeM12888f, jM12885c, jM12886d, 0.0f, SnackbarTokens.f24183a.m14618d(), null, ComposableLambdaKt.m16516e(-1829663446, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12922b(Composer composer2, int i1115) {
                                if ((i1115 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1829663446, i1115, -1, "androidx.compose.material3.Snackbar.<anonymous> (Snackbar.kt:121)");
                                }
                                SnackbarTokens snackbarTokens = SnackbarTokens.f24183a;
                                TextStyle textStyleM13460c = TypographyKt.m13460c(snackbarTokens.m14623i(), composer2, 6);
                                final TextStyle textStyleM13460c2 = TypographyKt.m13460c(snackbarTokens.m14616b(), composer2, 6);
                                ProvidedValue providedValueM15383d = TextKt.m13182f().m15383d(textStyleM13460c);
                                final boolean z113 = z111;
                                final Function2 function11110 = function1117;
                                final Function2 function11111 = function4;
                                final Function2 function11112 = function1118;
                                final long j1116 = j1114;
                                final long j1117 = j1115;
                                CompositionLocalKt.m15169b(providedValueM15383d, ComposableLambdaKt.m16516e(835891690, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$1.1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m12923b(Composer composer3, int i20) {
                                        if ((i20 & 3) == 2 && composer3.mo14921b()) {
                                            composer3.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(835891690, i20, -1, "androidx.compose.material3.Snackbar.<anonymous>.<anonymous> (Snackbar.kt:124)");
                                        }
                                        if (!z113 || function11110 == null) {
                                            composer3.mo14936q(-810701708);
                                            SnackbarKt.m12911b(function11111, function11110, function11112, textStyleM13460c2, j1116, j1117, composer3, 0);
                                            composer3.mo14933n();
                                        } else {
                                            composer3.mo14936q(-810715387);
                                            SnackbarKt.m12910a(function11111, function11110, function11112, textStyleM13460c2, j1116, j1117, composer3, 0);
                                            composer3.mo14933n();
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m12923b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composer2, 54), composer2, ProvidedValue.f24868i | 48);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m12922b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, (i1114 & 7168) | i1113 | (i1114 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i1114 & 896), 80);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        function8 = function1119;
                        modifier3 = modifier2;
                        shape2 = shapeM12888f;
                        z4 = z112;
                        j7 = jM12886d;
                        j8 = jM12887e;
                        j9 = jM12884b;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        final Modifier modifier8 = modifier3;
                        final Function2 function11110 = function5;
                        final long j1116 = jM12885c;
                        final long j1117 = j8;
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12924b(Composer composer2, int i1115) {
                                SnackbarKt.m12912c(modifier8, function11110, function8, z4, shape2, j1116, j7, j9, j1117, function4, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m12924b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= DriveFile.MODE_READ_WRITE;
                if ((i5 & 306783379) == 306783378) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i14 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i15 != 0) {
                            function5 = null;
                        }
                        if (i6 == 0) {
                        }
                        if (i8 != 0) {
                            z3 = false;
                        } else {
                            z3 = z2;
                        }
                        if ((i4 & 16) != 0) {
                            shapeM12888f = SnackbarDefaults.f20533a.m12888f(composerMo14944y, 6);
                            i5 &= -57345;
                        } else {
                            shapeM12888f = shape;
                        }
                        if ((i4 & 32) != 0) {
                            jM12885c = SnackbarDefaults.f20533a.m12885c(composerMo14944y, 6);
                            i5 &= -458753;
                        }
                        if ((i4 & 64) != 0) {
                            jM12886d = SnackbarDefaults.f20533a.m12886d(composerMo14944y, 6);
                            i5 &= -3670017;
                        } else {
                            jM12886d = j4;
                        }
                        if ((i4 & 128) != 0) {
                            jM12884b = SnackbarDefaults.f20533a.m12884b(composerMo14944y, 6);
                            i5 &= -29360129;
                        } else {
                            jM12884b = j5;
                        }
                        if ((i4 & 256) != 0) {
                            i5 &= -234881025;
                            jM12887e = SnackbarDefaults.f20533a.m12887e(composerMo14944y, 6);
                        }
                    } else {
                        if (i14 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i15 != 0) {
                            function5 = null;
                        }
                        if (i6 == 0) {
                        }
                        if (i8 != 0) {
                            z3 = false;
                        } else {
                            z3 = z2;
                        }
                        if ((i4 & 16) != 0) {
                            shapeM12888f = SnackbarDefaults.f20533a.m12888f(composerMo14944y, 6);
                            i5 &= -57345;
                        } else {
                            shapeM12888f = shape;
                        }
                        if ((i4 & 32) != 0) {
                            jM12885c = SnackbarDefaults.f20533a.m12885c(composerMo14944y, 6);
                            i5 &= -458753;
                        }
                        if ((i4 & 64) != 0) {
                            jM12886d = SnackbarDefaults.f20533a.m12886d(composerMo14944y, 6);
                            i5 &= -3670017;
                        } else {
                            jM12886d = j4;
                        }
                        if ((i4 & 128) != 0) {
                            jM12884b = SnackbarDefaults.f20533a.m12884b(composerMo14944y, 6);
                            i5 &= -29360129;
                        } else {
                            jM12884b = j5;
                        }
                        if ((i4 & 256) != 0) {
                            i5 &= -234881025;
                            jM12887e = SnackbarDefaults.f20533a.m12887e(composerMo14944y, 6);
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1235788955, i5, -1, "androidx.compose.material3.Snackbar (Snackbar.kt:113)");
                    }
                    final boolean z113 = z3;
                    final Function2 function11111 = function5;
                    final Function2 function11112 = function7;
                    final long j1118 = jM12884b;
                    final long j1119 = jM12887e;
                    Function2 function11113 = function7;
                    boolean z114 = z3;
                    int i1115 = (i5 & 14) | 12779520;
                    int i1116 = i5 >> 9;
                    SurfaceKt.m12940a(modifier2, shapeM12888f, jM12885c, jM12886d, 0.0f, SnackbarTokens.f24183a.m14618d(), null, ComposableLambdaKt.m16516e(-1829663446, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12922b(Composer composer2, int i1117) {
                            if ((i1117 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1829663446, i1117, -1, "androidx.compose.material3.Snackbar.<anonymous> (Snackbar.kt:121)");
                            }
                            SnackbarTokens snackbarTokens = SnackbarTokens.f24183a;
                            TextStyle textStyleM13460c = TypographyKt.m13460c(snackbarTokens.m14623i(), composer2, 6);
                            final TextStyle textStyleM13460c2 = TypographyKt.m13460c(snackbarTokens.m14616b(), composer2, 6);
                            ProvidedValue providedValueM15383d = TextKt.m13182f().m15383d(textStyleM13460c);
                            final boolean z115 = z113;
                            final Function2 function11114 = function11111;
                            final Function2 function11115 = function4;
                            final Function2 function11116 = function11112;
                            final long j11110 = j1118;
                            final long j11111 = j1119;
                            CompositionLocalKt.m15169b(providedValueM15383d, ComposableLambdaKt.m16516e(835891690, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$1.1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12923b(Composer composer3, int i20) {
                                    if ((i20 & 3) == 2 && composer3.mo14921b()) {
                                        composer3.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(835891690, i20, -1, "androidx.compose.material3.Snackbar.<anonymous>.<anonymous> (Snackbar.kt:124)");
                                    }
                                    if (!z115 || function11114 == null) {
                                        composer3.mo14936q(-810701708);
                                        SnackbarKt.m12911b(function11115, function11114, function11116, textStyleM13460c2, j11110, j11111, composer3, 0);
                                        composer3.mo14933n();
                                    } else {
                                        composer3.mo14936q(-810715387);
                                        SnackbarKt.m12910a(function11115, function11114, function11116, textStyleM13460c2, j11110, j11111, composer3, 0);
                                        composer3.mo14933n();
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m12923b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer2, 54), composer2, ProvidedValue.f24868i | 48);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12922b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, (i1116 & 7168) | i1115 | (i1116 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i1116 & 896), 80);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    function8 = function11113;
                    modifier3 = modifier2;
                    shape2 = shapeM12888f;
                    z4 = z114;
                    j7 = jM12886d;
                    j8 = jM12887e;
                    j9 = jM12884b;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i14 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i15 != 0) {
                            function5 = null;
                        }
                        if (i6 == 0) {
                        }
                        if (i8 != 0) {
                            z3 = false;
                        } else {
                            z3 = z2;
                        }
                        if ((i4 & 16) != 0) {
                            shapeM12888f = SnackbarDefaults.f20533a.m12888f(composerMo14944y, 6);
                            i5 &= -57345;
                        } else {
                            shapeM12888f = shape;
                        }
                        if ((i4 & 32) != 0) {
                            jM12885c = SnackbarDefaults.f20533a.m12885c(composerMo14944y, 6);
                            i5 &= -458753;
                        }
                        if ((i4 & 64) != 0) {
                            jM12886d = SnackbarDefaults.f20533a.m12886d(composerMo14944y, 6);
                            i5 &= -3670017;
                        } else {
                            jM12886d = j4;
                        }
                        if ((i4 & 128) != 0) {
                            jM12884b = SnackbarDefaults.f20533a.m12884b(composerMo14944y, 6);
                            i5 &= -29360129;
                        } else {
                            jM12884b = j5;
                        }
                        if ((i4 & 256) != 0) {
                            i5 &= -234881025;
                            jM12887e = SnackbarDefaults.f20533a.m12887e(composerMo14944y, 6);
                        }
                    } else {
                        if (i14 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i15 != 0) {
                            function5 = null;
                        }
                        if (i6 == 0) {
                        }
                        if (i8 != 0) {
                            z3 = false;
                        } else {
                            z3 = z2;
                        }
                        if ((i4 & 16) != 0) {
                            shapeM12888f = SnackbarDefaults.f20533a.m12888f(composerMo14944y, 6);
                            i5 &= -57345;
                        } else {
                            shapeM12888f = shape;
                        }
                        if ((i4 & 32) != 0) {
                            jM12885c = SnackbarDefaults.f20533a.m12885c(composerMo14944y, 6);
                            i5 &= -458753;
                        }
                        if ((i4 & 64) != 0) {
                            jM12886d = SnackbarDefaults.f20533a.m12886d(composerMo14944y, 6);
                            i5 &= -3670017;
                        } else {
                            jM12886d = j4;
                        }
                        if ((i4 & 128) != 0) {
                            jM12884b = SnackbarDefaults.f20533a.m12884b(composerMo14944y, 6);
                            i5 &= -29360129;
                        } else {
                            jM12884b = j5;
                        }
                        if ((i4 & 256) != 0) {
                            i5 &= -234881025;
                            jM12887e = SnackbarDefaults.f20533a.m12887e(composerMo14944y, 6);
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1235788955, i5, -1, "androidx.compose.material3.Snackbar (Snackbar.kt:113)");
                    }
                    final boolean z115 = z3;
                    final Function2 function11114 = function5;
                    final Function2 function11115 = function7;
                    final long j11110 = jM12884b;
                    final long j11111 = jM12887e;
                    Function2 function11116 = function7;
                    boolean z116 = z3;
                    int i1117 = (i5 & 14) | 12779520;
                    int i1118 = i5 >> 9;
                    SurfaceKt.m12940a(modifier2, shapeM12888f, jM12885c, jM12886d, 0.0f, SnackbarTokens.f24183a.m14618d(), null, ComposableLambdaKt.m16516e(-1829663446, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12922b(Composer composer2, int i1119) {
                            if ((i1119 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1829663446, i1119, -1, "androidx.compose.material3.Snackbar.<anonymous> (Snackbar.kt:121)");
                            }
                            SnackbarTokens snackbarTokens = SnackbarTokens.f24183a;
                            TextStyle textStyleM13460c = TypographyKt.m13460c(snackbarTokens.m14623i(), composer2, 6);
                            final TextStyle textStyleM13460c2 = TypographyKt.m13460c(snackbarTokens.m14616b(), composer2, 6);
                            ProvidedValue providedValueM15383d = TextKt.m13182f().m15383d(textStyleM13460c);
                            final boolean z117 = z115;
                            final Function2 function11117 = function11114;
                            final Function2 function11118 = function4;
                            final Function2 function11119 = function11115;
                            final long j11112 = j11110;
                            final long j11113 = j11111;
                            CompositionLocalKt.m15169b(providedValueM15383d, ComposableLambdaKt.m16516e(835891690, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$1.1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12923b(Composer composer3, int i20) {
                                    if ((i20 & 3) == 2 && composer3.mo14921b()) {
                                        composer3.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(835891690, i20, -1, "androidx.compose.material3.Snackbar.<anonymous>.<anonymous> (Snackbar.kt:124)");
                                    }
                                    if (!z117 || function11117 == null) {
                                        composer3.mo14936q(-810701708);
                                        SnackbarKt.m12911b(function11118, function11117, function11119, textStyleM13460c2, j11112, j11113, composer3, 0);
                                        composer3.mo14933n();
                                    } else {
                                        composer3.mo14936q(-810715387);
                                        SnackbarKt.m12910a(function11118, function11117, function11119, textStyleM13460c2, j11112, j11113, composer3, 0);
                                        composer3.mo14933n();
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m12923b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer2, 54), composer2, ProvidedValue.f24868i | 48);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12922b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, (i1118 & 7168) | i1117 | (i1118 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i1118 & 896), 80);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    function8 = function11116;
                    modifier3 = modifier2;
                    shape2 = shapeM12888f;
                    z4 = z116;
                    j7 = jM12886d;
                    j8 = jM12887e;
                    j9 = jM12884b;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier9 = modifier3;
                    final Function2 function11117 = function5;
                    final long j11112 = jM12885c;
                    final long j11113 = j8;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12924b(Composer composer2, int i1119) {
                            SnackbarKt.m12912c(modifier9, function11117, function8, z4, shape2, j11112, j7, j9, j11113, function4, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12924b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 3072;
            if ((i3 & 24576) != 0) {
                i5 |= ((i4 & 16) == 0 || !composerMo14944y.mo14935p(shape)) ? Segment.SIZE : Http2.INITIAL_MAX_FRAME_SIZE;
            }
            if ((196608 & i3) == 0) {
                if ((i4 & 32) == 0) {
                    jM12885c = j3;
                    if (composerMo14944y.mo14941v(jM12885c)) {
                    }
                    i5 |= i16;
                } else {
                    jM12885c = j3;
                }
                i5 |= i16;
            } else {
                jM12885c = j3;
            }
            if ((i3 & 1572864) != 0) {
                if ((i4 & 64) == 0) {
                    i13 = 524288;
                } else {
                    i13 = 524288;
                }
                i5 |= i13;
            }
            if ((i3 & 12582912) != 0) {
                if ((i4 & 128) == 0) {
                    i12 = 4194304;
                } else {
                    i12 = 4194304;
                }
                i5 |= i12;
            }
            if ((100663296 & i3) == 0) {
                jM12887e = j6;
                if ((i4 & 256) == 0) {
                    i11 = 33554432;
                } else {
                    i11 = 33554432;
                }
                i5 |= i11;
            } else {
                jM12887e = j6;
            }
            if ((i4 & 512) != 0) {
                if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                    if (composerMo14944y.mo14911N(function4)) {
                        i10 = DriveFile.MODE_WRITE_ONLY;
                    } else {
                        i10 = DriveFile.MODE_READ_ONLY;
                    }
                    i5 |= i10;
                }
                if ((i5 & 306783379) == 306783378) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i14 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i15 != 0) {
                            function5 = null;
                        }
                        if (i6 == 0) {
                        }
                        if (i8 != 0) {
                            z3 = false;
                        } else {
                            z3 = z2;
                        }
                        if ((i4 & 16) != 0) {
                            shapeM12888f = SnackbarDefaults.f20533a.m12888f(composerMo14944y, 6);
                            i5 &= -57345;
                        } else {
                            shapeM12888f = shape;
                        }
                        if ((i4 & 32) != 0) {
                            jM12885c = SnackbarDefaults.f20533a.m12885c(composerMo14944y, 6);
                            i5 &= -458753;
                        }
                        if ((i4 & 64) != 0) {
                            jM12886d = SnackbarDefaults.f20533a.m12886d(composerMo14944y, 6);
                            i5 &= -3670017;
                        } else {
                            jM12886d = j4;
                        }
                        if ((i4 & 128) != 0) {
                            jM12884b = SnackbarDefaults.f20533a.m12884b(composerMo14944y, 6);
                            i5 &= -29360129;
                        } else {
                            jM12884b = j5;
                        }
                        if ((i4 & 256) != 0) {
                            i5 &= -234881025;
                            jM12887e = SnackbarDefaults.f20533a.m12887e(composerMo14944y, 6);
                        }
                    } else {
                        if (i14 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i15 != 0) {
                            function5 = null;
                        }
                        if (i6 == 0) {
                        }
                        if (i8 != 0) {
                            z3 = false;
                        } else {
                            z3 = z2;
                        }
                        if ((i4 & 16) != 0) {
                            shapeM12888f = SnackbarDefaults.f20533a.m12888f(composerMo14944y, 6);
                            i5 &= -57345;
                        } else {
                            shapeM12888f = shape;
                        }
                        if ((i4 & 32) != 0) {
                            jM12885c = SnackbarDefaults.f20533a.m12885c(composerMo14944y, 6);
                            i5 &= -458753;
                        }
                        if ((i4 & 64) != 0) {
                            jM12886d = SnackbarDefaults.f20533a.m12886d(composerMo14944y, 6);
                            i5 &= -3670017;
                        } else {
                            jM12886d = j4;
                        }
                        if ((i4 & 128) != 0) {
                            jM12884b = SnackbarDefaults.f20533a.m12884b(composerMo14944y, 6);
                            i5 &= -29360129;
                        } else {
                            jM12884b = j5;
                        }
                        if ((i4 & 256) != 0) {
                            i5 &= -234881025;
                            jM12887e = SnackbarDefaults.f20533a.m12887e(composerMo14944y, 6);
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1235788955, i5, -1, "androidx.compose.material3.Snackbar (Snackbar.kt:113)");
                    }
                    final boolean z117 = z3;
                    final Function2 function11118 = function5;
                    final Function2 function11119 = function7;
                    final long j11114 = jM12884b;
                    final long j11115 = jM12887e;
                    Function2 function111110 = function7;
                    boolean z118 = z3;
                    int i1119 = (i5 & 14) | 12779520;
                    int i11110 = i5 >> 9;
                    SurfaceKt.m12940a(modifier2, shapeM12888f, jM12885c, jM12886d, 0.0f, SnackbarTokens.f24183a.m14618d(), null, ComposableLambdaKt.m16516e(-1829663446, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12922b(Composer composer2, int i11111) {
                            if ((i11111 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1829663446, i11111, -1, "androidx.compose.material3.Snackbar.<anonymous> (Snackbar.kt:121)");
                            }
                            SnackbarTokens snackbarTokens = SnackbarTokens.f24183a;
                            TextStyle textStyleM13460c = TypographyKt.m13460c(snackbarTokens.m14623i(), composer2, 6);
                            final TextStyle textStyleM13460c2 = TypographyKt.m13460c(snackbarTokens.m14616b(), composer2, 6);
                            ProvidedValue providedValueM15383d = TextKt.m13182f().m15383d(textStyleM13460c);
                            final boolean z119 = z117;
                            final Function2 function111111 = function11118;
                            final Function2 function111112 = function4;
                            final Function2 function111113 = function11119;
                            final long j11116 = j11114;
                            final long j11117 = j11115;
                            CompositionLocalKt.m15169b(providedValueM15383d, ComposableLambdaKt.m16516e(835891690, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$1.1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12923b(Composer composer3, int i20) {
                                    if ((i20 & 3) == 2 && composer3.mo14921b()) {
                                        composer3.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(835891690, i20, -1, "androidx.compose.material3.Snackbar.<anonymous>.<anonymous> (Snackbar.kt:124)");
                                    }
                                    if (!z119 || function111111 == null) {
                                        composer3.mo14936q(-810701708);
                                        SnackbarKt.m12911b(function111112, function111111, function111113, textStyleM13460c2, j11116, j11117, composer3, 0);
                                        composer3.mo14933n();
                                    } else {
                                        composer3.mo14936q(-810715387);
                                        SnackbarKt.m12910a(function111112, function111111, function111113, textStyleM13460c2, j11116, j11117, composer3, 0);
                                        composer3.mo14933n();
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m12923b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer2, 54), composer2, ProvidedValue.f24868i | 48);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12922b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, (i11110 & 7168) | i1119 | (i11110 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i11110 & 896), 80);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    function8 = function111110;
                    modifier3 = modifier2;
                    shape2 = shapeM12888f;
                    z4 = z118;
                    j7 = jM12886d;
                    j8 = jM12887e;
                    j9 = jM12884b;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i14 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i15 != 0) {
                            function5 = null;
                        }
                        if (i6 == 0) {
                        }
                        if (i8 != 0) {
                            z3 = false;
                        } else {
                            z3 = z2;
                        }
                        if ((i4 & 16) != 0) {
                            shapeM12888f = SnackbarDefaults.f20533a.m12888f(composerMo14944y, 6);
                            i5 &= -57345;
                        } else {
                            shapeM12888f = shape;
                        }
                        if ((i4 & 32) != 0) {
                            jM12885c = SnackbarDefaults.f20533a.m12885c(composerMo14944y, 6);
                            i5 &= -458753;
                        }
                        if ((i4 & 64) != 0) {
                            jM12886d = SnackbarDefaults.f20533a.m12886d(composerMo14944y, 6);
                            i5 &= -3670017;
                        } else {
                            jM12886d = j4;
                        }
                        if ((i4 & 128) != 0) {
                            jM12884b = SnackbarDefaults.f20533a.m12884b(composerMo14944y, 6);
                            i5 &= -29360129;
                        } else {
                            jM12884b = j5;
                        }
                        if ((i4 & 256) != 0) {
                            i5 &= -234881025;
                            jM12887e = SnackbarDefaults.f20533a.m12887e(composerMo14944y, 6);
                        }
                    } else {
                        if (i14 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i15 != 0) {
                            function5 = null;
                        }
                        if (i6 == 0) {
                        }
                        if (i8 != 0) {
                            z3 = false;
                        } else {
                            z3 = z2;
                        }
                        if ((i4 & 16) != 0) {
                            shapeM12888f = SnackbarDefaults.f20533a.m12888f(composerMo14944y, 6);
                            i5 &= -57345;
                        } else {
                            shapeM12888f = shape;
                        }
                        if ((i4 & 32) != 0) {
                            jM12885c = SnackbarDefaults.f20533a.m12885c(composerMo14944y, 6);
                            i5 &= -458753;
                        }
                        if ((i4 & 64) != 0) {
                            jM12886d = SnackbarDefaults.f20533a.m12886d(composerMo14944y, 6);
                            i5 &= -3670017;
                        } else {
                            jM12886d = j4;
                        }
                        if ((i4 & 128) != 0) {
                            jM12884b = SnackbarDefaults.f20533a.m12884b(composerMo14944y, 6);
                            i5 &= -29360129;
                        } else {
                            jM12884b = j5;
                        }
                        if ((i4 & 256) != 0) {
                            i5 &= -234881025;
                            jM12887e = SnackbarDefaults.f20533a.m12887e(composerMo14944y, 6);
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1235788955, i5, -1, "androidx.compose.material3.Snackbar (Snackbar.kt:113)");
                    }
                    final boolean z119 = z3;
                    final Function2 function111111 = function5;
                    final Function2 function111112 = function7;
                    final long j11116 = jM12884b;
                    final long j11117 = jM12887e;
                    Function2 function111113 = function7;
                    boolean z1110 = z3;
                    int i11111 = (i5 & 14) | 12779520;
                    int i11112 = i5 >> 9;
                    SurfaceKt.m12940a(modifier2, shapeM12888f, jM12885c, jM12886d, 0.0f, SnackbarTokens.f24183a.m14618d(), null, ComposableLambdaKt.m16516e(-1829663446, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12922b(Composer composer2, int i11113) {
                            if ((i11113 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1829663446, i11113, -1, "androidx.compose.material3.Snackbar.<anonymous> (Snackbar.kt:121)");
                            }
                            SnackbarTokens snackbarTokens = SnackbarTokens.f24183a;
                            TextStyle textStyleM13460c = TypographyKt.m13460c(snackbarTokens.m14623i(), composer2, 6);
                            final TextStyle textStyleM13460c2 = TypographyKt.m13460c(snackbarTokens.m14616b(), composer2, 6);
                            ProvidedValue providedValueM15383d = TextKt.m13182f().m15383d(textStyleM13460c);
                            final boolean z1111 = z119;
                            final Function2 function111114 = function111111;
                            final Function2 function111115 = function4;
                            final Function2 function111116 = function111112;
                            final long j11118 = j11116;
                            final long j11119 = j11117;
                            CompositionLocalKt.m15169b(providedValueM15383d, ComposableLambdaKt.m16516e(835891690, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$1.1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12923b(Composer composer3, int i20) {
                                    if ((i20 & 3) == 2 && composer3.mo14921b()) {
                                        composer3.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(835891690, i20, -1, "androidx.compose.material3.Snackbar.<anonymous>.<anonymous> (Snackbar.kt:124)");
                                    }
                                    if (!z1111 || function111114 == null) {
                                        composer3.mo14936q(-810701708);
                                        SnackbarKt.m12911b(function111115, function111114, function111116, textStyleM13460c2, j11118, j11119, composer3, 0);
                                        composer3.mo14933n();
                                    } else {
                                        composer3.mo14936q(-810715387);
                                        SnackbarKt.m12910a(function111115, function111114, function111116, textStyleM13460c2, j11118, j11119, composer3, 0);
                                        composer3.mo14933n();
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m12923b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer2, 54), composer2, ProvidedValue.f24868i | 48);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12922b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, (i11112 & 7168) | i11111 | (i11112 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i11112 & 896), 80);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    function8 = function111113;
                    modifier3 = modifier2;
                    shape2 = shapeM12888f;
                    z4 = z1110;
                    j7 = jM12886d;
                    j8 = jM12887e;
                    j9 = jM12884b;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier10 = modifier3;
                    final Function2 function111114 = function5;
                    final long j11118 = jM12885c;
                    final long j11119 = j8;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12924b(Composer composer2, int i11113) {
                            SnackbarKt.m12912c(modifier10, function111114, function8, z4, shape2, j11118, j7, j9, j11119, function4, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12924b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= DriveFile.MODE_READ_WRITE;
            if ((i5 & 306783379) == 306783378) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i14 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i15 != 0) {
                        function5 = null;
                    }
                    if (i6 == 0) {
                    }
                    if (i8 != 0) {
                        z3 = false;
                    } else {
                        z3 = z2;
                    }
                    if ((i4 & 16) != 0) {
                        shapeM12888f = SnackbarDefaults.f20533a.m12888f(composerMo14944y, 6);
                        i5 &= -57345;
                    } else {
                        shapeM12888f = shape;
                    }
                    if ((i4 & 32) != 0) {
                        jM12885c = SnackbarDefaults.f20533a.m12885c(composerMo14944y, 6);
                        i5 &= -458753;
                    }
                    if ((i4 & 64) != 0) {
                        jM12886d = SnackbarDefaults.f20533a.m12886d(composerMo14944y, 6);
                        i5 &= -3670017;
                    } else {
                        jM12886d = j4;
                    }
                    if ((i4 & 128) != 0) {
                        jM12884b = SnackbarDefaults.f20533a.m12884b(composerMo14944y, 6);
                        i5 &= -29360129;
                    } else {
                        jM12884b = j5;
                    }
                    if ((i4 & 256) != 0) {
                        i5 &= -234881025;
                        jM12887e = SnackbarDefaults.f20533a.m12887e(composerMo14944y, 6);
                    }
                } else {
                    if (i14 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i15 != 0) {
                        function5 = null;
                    }
                    if (i6 == 0) {
                    }
                    if (i8 != 0) {
                        z3 = false;
                    } else {
                        z3 = z2;
                    }
                    if ((i4 & 16) != 0) {
                        shapeM12888f = SnackbarDefaults.f20533a.m12888f(composerMo14944y, 6);
                        i5 &= -57345;
                    } else {
                        shapeM12888f = shape;
                    }
                    if ((i4 & 32) != 0) {
                        jM12885c = SnackbarDefaults.f20533a.m12885c(composerMo14944y, 6);
                        i5 &= -458753;
                    }
                    if ((i4 & 64) != 0) {
                        jM12886d = SnackbarDefaults.f20533a.m12886d(composerMo14944y, 6);
                        i5 &= -3670017;
                    } else {
                        jM12886d = j4;
                    }
                    if ((i4 & 128) != 0) {
                        jM12884b = SnackbarDefaults.f20533a.m12884b(composerMo14944y, 6);
                        i5 &= -29360129;
                    } else {
                        jM12884b = j5;
                    }
                    if ((i4 & 256) != 0) {
                        i5 &= -234881025;
                        jM12887e = SnackbarDefaults.f20533a.m12887e(composerMo14944y, 6);
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1235788955, i5, -1, "androidx.compose.material3.Snackbar (Snackbar.kt:113)");
                }
                final boolean z1111 = z3;
                final Function2 function111115 = function5;
                final Function2 function111116 = function7;
                final long j111110 = jM12884b;
                final long j111111 = jM12887e;
                Function2 function111117 = function7;
                boolean z1112 = z3;
                int i11113 = (i5 & 14) | 12779520;
                int i11114 = i5 >> 9;
                SurfaceKt.m12940a(modifier2, shapeM12888f, jM12885c, jM12886d, 0.0f, SnackbarTokens.f24183a.m14618d(), null, ComposableLambdaKt.m16516e(-1829663446, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12922b(Composer composer2, int i11115) {
                        if ((i11115 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1829663446, i11115, -1, "androidx.compose.material3.Snackbar.<anonymous> (Snackbar.kt:121)");
                        }
                        SnackbarTokens snackbarTokens = SnackbarTokens.f24183a;
                        TextStyle textStyleM13460c = TypographyKt.m13460c(snackbarTokens.m14623i(), composer2, 6);
                        final TextStyle textStyleM13460c2 = TypographyKt.m13460c(snackbarTokens.m14616b(), composer2, 6);
                        ProvidedValue providedValueM15383d = TextKt.m13182f().m15383d(textStyleM13460c);
                        final boolean z1113 = z1111;
                        final Function2 function111118 = function111115;
                        final Function2 function111119 = function4;
                        final Function2 function1111110 = function111116;
                        final long j111112 = j111110;
                        final long j111113 = j111111;
                        CompositionLocalKt.m15169b(providedValueM15383d, ComposableLambdaKt.m16516e(835891690, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$1.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12923b(Composer composer3, int i20) {
                                if ((i20 & 3) == 2 && composer3.mo14921b()) {
                                    composer3.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(835891690, i20, -1, "androidx.compose.material3.Snackbar.<anonymous>.<anonymous> (Snackbar.kt:124)");
                                }
                                if (!z1113 || function111118 == null) {
                                    composer3.mo14936q(-810701708);
                                    SnackbarKt.m12911b(function111119, function111118, function1111110, textStyleM13460c2, j111112, j111113, composer3, 0);
                                    composer3.mo14933n();
                                } else {
                                    composer3.mo14936q(-810715387);
                                    SnackbarKt.m12910a(function111119, function111118, function1111110, textStyleM13460c2, j111112, j111113, composer3, 0);
                                    composer3.mo14933n();
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m12923b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composer2, 54), composer2, ProvidedValue.f24868i | 48);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m12922b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, (i11114 & 7168) | i11113 | (i11114 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i11114 & 896), 80);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                function8 = function111117;
                modifier3 = modifier2;
                shape2 = shapeM12888f;
                z4 = z1112;
                j7 = jM12886d;
                j8 = jM12887e;
                j9 = jM12884b;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i14 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i15 != 0) {
                        function5 = null;
                    }
                    if (i6 == 0) {
                    }
                    if (i8 != 0) {
                        z3 = false;
                    } else {
                        z3 = z2;
                    }
                    if ((i4 & 16) != 0) {
                        shapeM12888f = SnackbarDefaults.f20533a.m12888f(composerMo14944y, 6);
                        i5 &= -57345;
                    } else {
                        shapeM12888f = shape;
                    }
                    if ((i4 & 32) != 0) {
                        jM12885c = SnackbarDefaults.f20533a.m12885c(composerMo14944y, 6);
                        i5 &= -458753;
                    }
                    if ((i4 & 64) != 0) {
                        jM12886d = SnackbarDefaults.f20533a.m12886d(composerMo14944y, 6);
                        i5 &= -3670017;
                    } else {
                        jM12886d = j4;
                    }
                    if ((i4 & 128) != 0) {
                        jM12884b = SnackbarDefaults.f20533a.m12884b(composerMo14944y, 6);
                        i5 &= -29360129;
                    } else {
                        jM12884b = j5;
                    }
                    if ((i4 & 256) != 0) {
                        i5 &= -234881025;
                        jM12887e = SnackbarDefaults.f20533a.m12887e(composerMo14944y, 6);
                    }
                } else {
                    if (i14 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i15 != 0) {
                        function5 = null;
                    }
                    if (i6 == 0) {
                    }
                    if (i8 != 0) {
                        z3 = false;
                    } else {
                        z3 = z2;
                    }
                    if ((i4 & 16) != 0) {
                        shapeM12888f = SnackbarDefaults.f20533a.m12888f(composerMo14944y, 6);
                        i5 &= -57345;
                    } else {
                        shapeM12888f = shape;
                    }
                    if ((i4 & 32) != 0) {
                        jM12885c = SnackbarDefaults.f20533a.m12885c(composerMo14944y, 6);
                        i5 &= -458753;
                    }
                    if ((i4 & 64) != 0) {
                        jM12886d = SnackbarDefaults.f20533a.m12886d(composerMo14944y, 6);
                        i5 &= -3670017;
                    } else {
                        jM12886d = j4;
                    }
                    if ((i4 & 128) != 0) {
                        jM12884b = SnackbarDefaults.f20533a.m12884b(composerMo14944y, 6);
                        i5 &= -29360129;
                    } else {
                        jM12884b = j5;
                    }
                    if ((i4 & 256) != 0) {
                        i5 &= -234881025;
                        jM12887e = SnackbarDefaults.f20533a.m12887e(composerMo14944y, 6);
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1235788955, i5, -1, "androidx.compose.material3.Snackbar (Snackbar.kt:113)");
                }
                final boolean z1113 = z3;
                final Function2 function111118 = function5;
                final Function2 function111119 = function7;
                final long j111112 = jM12884b;
                final long j111113 = jM12887e;
                Function2 function1111110 = function7;
                boolean z1114 = z3;
                int i11115 = (i5 & 14) | 12779520;
                int i11116 = i5 >> 9;
                SurfaceKt.m12940a(modifier2, shapeM12888f, jM12885c, jM12886d, 0.0f, SnackbarTokens.f24183a.m14618d(), null, ComposableLambdaKt.m16516e(-1829663446, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12922b(Composer composer2, int i11117) {
                        if ((i11117 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1829663446, i11117, -1, "androidx.compose.material3.Snackbar.<anonymous> (Snackbar.kt:121)");
                        }
                        SnackbarTokens snackbarTokens = SnackbarTokens.f24183a;
                        TextStyle textStyleM13460c = TypographyKt.m13460c(snackbarTokens.m14623i(), composer2, 6);
                        final TextStyle textStyleM13460c2 = TypographyKt.m13460c(snackbarTokens.m14616b(), composer2, 6);
                        ProvidedValue providedValueM15383d = TextKt.m13182f().m15383d(textStyleM13460c);
                        final boolean z1115 = z1113;
                        final Function2 function1111111 = function111118;
                        final Function2 function1111112 = function4;
                        final Function2 function1111113 = function111119;
                        final long j111114 = j111112;
                        final long j111115 = j111113;
                        CompositionLocalKt.m15169b(providedValueM15383d, ComposableLambdaKt.m16516e(835891690, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$1.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12923b(Composer composer3, int i20) {
                                if ((i20 & 3) == 2 && composer3.mo14921b()) {
                                    composer3.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(835891690, i20, -1, "androidx.compose.material3.Snackbar.<anonymous>.<anonymous> (Snackbar.kt:124)");
                                }
                                if (!z1115 || function1111111 == null) {
                                    composer3.mo14936q(-810701708);
                                    SnackbarKt.m12911b(function1111112, function1111111, function1111113, textStyleM13460c2, j111114, j111115, composer3, 0);
                                    composer3.mo14933n();
                                } else {
                                    composer3.mo14936q(-810715387);
                                    SnackbarKt.m12910a(function1111112, function1111111, function1111113, textStyleM13460c2, j111114, j111115, composer3, 0);
                                    composer3.mo14933n();
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m12923b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composer2, 54), composer2, ProvidedValue.f24868i | 48);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m12922b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, (i11116 & 7168) | i11115 | (i11116 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i11116 & 896), 80);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                function8 = function1111110;
                modifier3 = modifier2;
                shape2 = shapeM12888f;
                z4 = z1114;
                j7 = jM12886d;
                j8 = jM12887e;
                j9 = jM12884b;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier11 = modifier3;
                final Function2 function1111111 = function5;
                final long j111114 = jM12885c;
                final long j111115 = j8;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12924b(Composer composer2, int i11117) {
                        SnackbarKt.m12912c(modifier11, function1111111, function8, z4, shape2, j111114, j7, j9, j111115, function4, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m12924b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 48;
        function5 = function2;
        i6 = i4 & 4;
        if (i6 != 0) {
            if ((i3 & 384) == 0) {
                function6 = function3;
                if (composerMo14944y.mo14911N(function6)) {
                    i7 = 256;
                } else {
                    i7 = 128;
                }
                i5 |= i7;
            }
            i8 = i4 & 8;
            if (i8 != 0) {
                if ((i3 & 3072) == 0) {
                    if (composerMo14944y.mo14938s(z2)) {
                        i9 = C13781a.f101803n;
                    } else {
                        i9 = 1024;
                    }
                    i5 |= i9;
                }
                if ((i3 & 24576) != 0) {
                    i5 |= ((i4 & 16) == 0 || !composerMo14944y.mo14935p(shape)) ? Segment.SIZE : Http2.INITIAL_MAX_FRAME_SIZE;
                }
                if ((196608 & i3) == 0) {
                    if ((i4 & 32) == 0) {
                        jM12885c = j3;
                        if (composerMo14944y.mo14941v(jM12885c)) {
                        }
                        i5 |= i16;
                    } else {
                        jM12885c = j3;
                    }
                    i5 |= i16;
                } else {
                    jM12885c = j3;
                }
                if ((i3 & 1572864) != 0) {
                    if ((i4 & 64) == 0) {
                        i13 = 524288;
                    } else {
                        i13 = 524288;
                    }
                    i5 |= i13;
                }
                if ((i3 & 12582912) != 0) {
                    if ((i4 & 128) == 0) {
                        i12 = 4194304;
                    } else {
                        i12 = 4194304;
                    }
                    i5 |= i12;
                }
                if ((100663296 & i3) == 0) {
                    jM12887e = j6;
                    if ((i4 & 256) == 0) {
                        i11 = 33554432;
                    } else {
                        i11 = 33554432;
                    }
                    i5 |= i11;
                } else {
                    jM12887e = j6;
                }
                if ((i4 & 512) != 0) {
                    if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                        if (composerMo14944y.mo14911N(function4)) {
                            i10 = DriveFile.MODE_WRITE_ONLY;
                        } else {
                            i10 = DriveFile.MODE_READ_ONLY;
                        }
                        i5 |= i10;
                    }
                    if ((i5 & 306783379) == 306783378) {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i14 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i15 != 0) {
                                function5 = null;
                            }
                            if (i6 == 0) {
                            }
                            if (i8 != 0) {
                                z3 = false;
                            } else {
                                z3 = z2;
                            }
                            if ((i4 & 16) != 0) {
                                shapeM12888f = SnackbarDefaults.f20533a.m12888f(composerMo14944y, 6);
                                i5 &= -57345;
                            } else {
                                shapeM12888f = shape;
                            }
                            if ((i4 & 32) != 0) {
                                jM12885c = SnackbarDefaults.f20533a.m12885c(composerMo14944y, 6);
                                i5 &= -458753;
                            }
                            if ((i4 & 64) != 0) {
                                jM12886d = SnackbarDefaults.f20533a.m12886d(composerMo14944y, 6);
                                i5 &= -3670017;
                            } else {
                                jM12886d = j4;
                            }
                            if ((i4 & 128) != 0) {
                                jM12884b = SnackbarDefaults.f20533a.m12884b(composerMo14944y, 6);
                                i5 &= -29360129;
                            } else {
                                jM12884b = j5;
                            }
                            if ((i4 & 256) != 0) {
                                i5 &= -234881025;
                                jM12887e = SnackbarDefaults.f20533a.m12887e(composerMo14944y, 6);
                            }
                        } else {
                            if (i14 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i15 != 0) {
                                function5 = null;
                            }
                            if (i6 == 0) {
                            }
                            if (i8 != 0) {
                                z3 = false;
                            } else {
                                z3 = z2;
                            }
                            if ((i4 & 16) != 0) {
                                shapeM12888f = SnackbarDefaults.f20533a.m12888f(composerMo14944y, 6);
                                i5 &= -57345;
                            } else {
                                shapeM12888f = shape;
                            }
                            if ((i4 & 32) != 0) {
                                jM12885c = SnackbarDefaults.f20533a.m12885c(composerMo14944y, 6);
                                i5 &= -458753;
                            }
                            if ((i4 & 64) != 0) {
                                jM12886d = SnackbarDefaults.f20533a.m12886d(composerMo14944y, 6);
                                i5 &= -3670017;
                            } else {
                                jM12886d = j4;
                            }
                            if ((i4 & 128) != 0) {
                                jM12884b = SnackbarDefaults.f20533a.m12884b(composerMo14944y, 6);
                                i5 &= -29360129;
                            } else {
                                jM12884b = j5;
                            }
                            if ((i4 & 256) != 0) {
                                i5 &= -234881025;
                                jM12887e = SnackbarDefaults.f20533a.m12887e(composerMo14944y, 6);
                            }
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1235788955, i5, -1, "androidx.compose.material3.Snackbar (Snackbar.kt:113)");
                        }
                        final boolean z1115 = z3;
                        final Function2 function1111112 = function5;
                        final Function2 function1111113 = function7;
                        final long j111116 = jM12884b;
                        final long j111117 = jM12887e;
                        Function2 function1111114 = function7;
                        boolean z1116 = z3;
                        int i11117 = (i5 & 14) | 12779520;
                        int i11118 = i5 >> 9;
                        SurfaceKt.m12940a(modifier2, shapeM12888f, jM12885c, jM12886d, 0.0f, SnackbarTokens.f24183a.m14618d(), null, ComposableLambdaKt.m16516e(-1829663446, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12922b(Composer composer2, int i11119) {
                                if ((i11119 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1829663446, i11119, -1, "androidx.compose.material3.Snackbar.<anonymous> (Snackbar.kt:121)");
                                }
                                SnackbarTokens snackbarTokens = SnackbarTokens.f24183a;
                                TextStyle textStyleM13460c = TypographyKt.m13460c(snackbarTokens.m14623i(), composer2, 6);
                                final TextStyle textStyleM13460c2 = TypographyKt.m13460c(snackbarTokens.m14616b(), composer2, 6);
                                ProvidedValue providedValueM15383d = TextKt.m13182f().m15383d(textStyleM13460c);
                                final boolean z1117 = z1115;
                                final Function2 function1111115 = function1111112;
                                final Function2 function1111116 = function4;
                                final Function2 function1111117 = function1111113;
                                final long j111118 = j111116;
                                final long j111119 = j111117;
                                CompositionLocalKt.m15169b(providedValueM15383d, ComposableLambdaKt.m16516e(835891690, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$1.1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m12923b(Composer composer3, int i20) {
                                        if ((i20 & 3) == 2 && composer3.mo14921b()) {
                                            composer3.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(835891690, i20, -1, "androidx.compose.material3.Snackbar.<anonymous>.<anonymous> (Snackbar.kt:124)");
                                        }
                                        if (!z1117 || function1111115 == null) {
                                            composer3.mo14936q(-810701708);
                                            SnackbarKt.m12911b(function1111116, function1111115, function1111117, textStyleM13460c2, j111118, j111119, composer3, 0);
                                            composer3.mo14933n();
                                        } else {
                                            composer3.mo14936q(-810715387);
                                            SnackbarKt.m12910a(function1111116, function1111115, function1111117, textStyleM13460c2, j111118, j111119, composer3, 0);
                                            composer3.mo14933n();
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m12923b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composer2, 54), composer2, ProvidedValue.f24868i | 48);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m12922b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, (i11118 & 7168) | i11117 | (i11118 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i11118 & 896), 80);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        function8 = function1111114;
                        modifier3 = modifier2;
                        shape2 = shapeM12888f;
                        z4 = z1116;
                        j7 = jM12886d;
                        j8 = jM12887e;
                        j9 = jM12884b;
                    } else {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i14 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i15 != 0) {
                                function5 = null;
                            }
                            if (i6 == 0) {
                            }
                            if (i8 != 0) {
                                z3 = false;
                            } else {
                                z3 = z2;
                            }
                            if ((i4 & 16) != 0) {
                                shapeM12888f = SnackbarDefaults.f20533a.m12888f(composerMo14944y, 6);
                                i5 &= -57345;
                            } else {
                                shapeM12888f = shape;
                            }
                            if ((i4 & 32) != 0) {
                                jM12885c = SnackbarDefaults.f20533a.m12885c(composerMo14944y, 6);
                                i5 &= -458753;
                            }
                            if ((i4 & 64) != 0) {
                                jM12886d = SnackbarDefaults.f20533a.m12886d(composerMo14944y, 6);
                                i5 &= -3670017;
                            } else {
                                jM12886d = j4;
                            }
                            if ((i4 & 128) != 0) {
                                jM12884b = SnackbarDefaults.f20533a.m12884b(composerMo14944y, 6);
                                i5 &= -29360129;
                            } else {
                                jM12884b = j5;
                            }
                            if ((i4 & 256) != 0) {
                                i5 &= -234881025;
                                jM12887e = SnackbarDefaults.f20533a.m12887e(composerMo14944y, 6);
                            }
                        } else {
                            if (i14 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i15 != 0) {
                                function5 = null;
                            }
                            if (i6 == 0) {
                            }
                            if (i8 != 0) {
                                z3 = false;
                            } else {
                                z3 = z2;
                            }
                            if ((i4 & 16) != 0) {
                                shapeM12888f = SnackbarDefaults.f20533a.m12888f(composerMo14944y, 6);
                                i5 &= -57345;
                            } else {
                                shapeM12888f = shape;
                            }
                            if ((i4 & 32) != 0) {
                                jM12885c = SnackbarDefaults.f20533a.m12885c(composerMo14944y, 6);
                                i5 &= -458753;
                            }
                            if ((i4 & 64) != 0) {
                                jM12886d = SnackbarDefaults.f20533a.m12886d(composerMo14944y, 6);
                                i5 &= -3670017;
                            } else {
                                jM12886d = j4;
                            }
                            if ((i4 & 128) != 0) {
                                jM12884b = SnackbarDefaults.f20533a.m12884b(composerMo14944y, 6);
                                i5 &= -29360129;
                            } else {
                                jM12884b = j5;
                            }
                            if ((i4 & 256) != 0) {
                                i5 &= -234881025;
                                jM12887e = SnackbarDefaults.f20533a.m12887e(composerMo14944y, 6);
                            }
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1235788955, i5, -1, "androidx.compose.material3.Snackbar (Snackbar.kt:113)");
                        }
                        final boolean z1117 = z3;
                        final Function2 function1111115 = function5;
                        final Function2 function1111116 = function7;
                        final long j111118 = jM12884b;
                        final long j111119 = jM12887e;
                        Function2 function1111117 = function7;
                        boolean z1118 = z3;
                        int i11119 = (i5 & 14) | 12779520;
                        int i111110 = i5 >> 9;
                        SurfaceKt.m12940a(modifier2, shapeM12888f, jM12885c, jM12886d, 0.0f, SnackbarTokens.f24183a.m14618d(), null, ComposableLambdaKt.m16516e(-1829663446, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12922b(Composer composer2, int i111111) {
                                if ((i111111 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1829663446, i111111, -1, "androidx.compose.material3.Snackbar.<anonymous> (Snackbar.kt:121)");
                                }
                                SnackbarTokens snackbarTokens = SnackbarTokens.f24183a;
                                TextStyle textStyleM13460c = TypographyKt.m13460c(snackbarTokens.m14623i(), composer2, 6);
                                final TextStyle textStyleM13460c2 = TypographyKt.m13460c(snackbarTokens.m14616b(), composer2, 6);
                                ProvidedValue providedValueM15383d = TextKt.m13182f().m15383d(textStyleM13460c);
                                final boolean z1119 = z1117;
                                final Function2 function1111118 = function1111115;
                                final Function2 function1111119 = function4;
                                final Function2 function11111110 = function1111116;
                                final long j1111110 = j111118;
                                final long j1111111 = j111119;
                                CompositionLocalKt.m15169b(providedValueM15383d, ComposableLambdaKt.m16516e(835891690, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$1.1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m12923b(Composer composer3, int i20) {
                                        if ((i20 & 3) == 2 && composer3.mo14921b()) {
                                            composer3.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(835891690, i20, -1, "androidx.compose.material3.Snackbar.<anonymous>.<anonymous> (Snackbar.kt:124)");
                                        }
                                        if (!z1119 || function1111118 == null) {
                                            composer3.mo14936q(-810701708);
                                            SnackbarKt.m12911b(function1111119, function1111118, function11111110, textStyleM13460c2, j1111110, j1111111, composer3, 0);
                                            composer3.mo14933n();
                                        } else {
                                            composer3.mo14936q(-810715387);
                                            SnackbarKt.m12910a(function1111119, function1111118, function11111110, textStyleM13460c2, j1111110, j1111111, composer3, 0);
                                            composer3.mo14933n();
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m12923b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composer2, 54), composer2, ProvidedValue.f24868i | 48);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m12922b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, (i111110 & 7168) | i11119 | (i111110 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i111110 & 896), 80);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        function8 = function1111117;
                        modifier3 = modifier2;
                        shape2 = shapeM12888f;
                        z4 = z1118;
                        j7 = jM12886d;
                        j8 = jM12887e;
                        j9 = jM12884b;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        final Modifier modifier12 = modifier3;
                        final Function2 function1111118 = function5;
                        final long j1111110 = jM12885c;
                        final long j1111111 = j8;
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12924b(Composer composer2, int i111111) {
                                SnackbarKt.m12912c(modifier12, function1111118, function8, z4, shape2, j1111110, j7, j9, j1111111, function4, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m12924b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= DriveFile.MODE_READ_WRITE;
                if ((i5 & 306783379) == 306783378) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i14 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i15 != 0) {
                            function5 = null;
                        }
                        if (i6 == 0) {
                        }
                        if (i8 != 0) {
                            z3 = false;
                        } else {
                            z3 = z2;
                        }
                        if ((i4 & 16) != 0) {
                            shapeM12888f = SnackbarDefaults.f20533a.m12888f(composerMo14944y, 6);
                            i5 &= -57345;
                        } else {
                            shapeM12888f = shape;
                        }
                        if ((i4 & 32) != 0) {
                            jM12885c = SnackbarDefaults.f20533a.m12885c(composerMo14944y, 6);
                            i5 &= -458753;
                        }
                        if ((i4 & 64) != 0) {
                            jM12886d = SnackbarDefaults.f20533a.m12886d(composerMo14944y, 6);
                            i5 &= -3670017;
                        } else {
                            jM12886d = j4;
                        }
                        if ((i4 & 128) != 0) {
                            jM12884b = SnackbarDefaults.f20533a.m12884b(composerMo14944y, 6);
                            i5 &= -29360129;
                        } else {
                            jM12884b = j5;
                        }
                        if ((i4 & 256) != 0) {
                            i5 &= -234881025;
                            jM12887e = SnackbarDefaults.f20533a.m12887e(composerMo14944y, 6);
                        }
                    } else {
                        if (i14 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i15 != 0) {
                            function5 = null;
                        }
                        if (i6 == 0) {
                        }
                        if (i8 != 0) {
                            z3 = false;
                        } else {
                            z3 = z2;
                        }
                        if ((i4 & 16) != 0) {
                            shapeM12888f = SnackbarDefaults.f20533a.m12888f(composerMo14944y, 6);
                            i5 &= -57345;
                        } else {
                            shapeM12888f = shape;
                        }
                        if ((i4 & 32) != 0) {
                            jM12885c = SnackbarDefaults.f20533a.m12885c(composerMo14944y, 6);
                            i5 &= -458753;
                        }
                        if ((i4 & 64) != 0) {
                            jM12886d = SnackbarDefaults.f20533a.m12886d(composerMo14944y, 6);
                            i5 &= -3670017;
                        } else {
                            jM12886d = j4;
                        }
                        if ((i4 & 128) != 0) {
                            jM12884b = SnackbarDefaults.f20533a.m12884b(composerMo14944y, 6);
                            i5 &= -29360129;
                        } else {
                            jM12884b = j5;
                        }
                        if ((i4 & 256) != 0) {
                            i5 &= -234881025;
                            jM12887e = SnackbarDefaults.f20533a.m12887e(composerMo14944y, 6);
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1235788955, i5, -1, "androidx.compose.material3.Snackbar (Snackbar.kt:113)");
                    }
                    final boolean z1119 = z3;
                    final Function2 function1111119 = function5;
                    final Function2 function11111110 = function7;
                    final long j1111112 = jM12884b;
                    final long j1111113 = jM12887e;
                    Function2 function11111111 = function7;
                    boolean z11110 = z3;
                    int i111111 = (i5 & 14) | 12779520;
                    int i111112 = i5 >> 9;
                    SurfaceKt.m12940a(modifier2, shapeM12888f, jM12885c, jM12886d, 0.0f, SnackbarTokens.f24183a.m14618d(), null, ComposableLambdaKt.m16516e(-1829663446, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12922b(Composer composer2, int i111113) {
                            if ((i111113 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1829663446, i111113, -1, "androidx.compose.material3.Snackbar.<anonymous> (Snackbar.kt:121)");
                            }
                            SnackbarTokens snackbarTokens = SnackbarTokens.f24183a;
                            TextStyle textStyleM13460c = TypographyKt.m13460c(snackbarTokens.m14623i(), composer2, 6);
                            final TextStyle textStyleM13460c2 = TypographyKt.m13460c(snackbarTokens.m14616b(), composer2, 6);
                            ProvidedValue providedValueM15383d = TextKt.m13182f().m15383d(textStyleM13460c);
                            final boolean z11111 = z1119;
                            final Function2 function11111112 = function1111119;
                            final Function2 function11111113 = function4;
                            final Function2 function11111114 = function11111110;
                            final long j1111114 = j1111112;
                            final long j1111115 = j1111113;
                            CompositionLocalKt.m15169b(providedValueM15383d, ComposableLambdaKt.m16516e(835891690, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$1.1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12923b(Composer composer3, int i20) {
                                    if ((i20 & 3) == 2 && composer3.mo14921b()) {
                                        composer3.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(835891690, i20, -1, "androidx.compose.material3.Snackbar.<anonymous>.<anonymous> (Snackbar.kt:124)");
                                    }
                                    if (!z11111 || function11111112 == null) {
                                        composer3.mo14936q(-810701708);
                                        SnackbarKt.m12911b(function11111113, function11111112, function11111114, textStyleM13460c2, j1111114, j1111115, composer3, 0);
                                        composer3.mo14933n();
                                    } else {
                                        composer3.mo14936q(-810715387);
                                        SnackbarKt.m12910a(function11111113, function11111112, function11111114, textStyleM13460c2, j1111114, j1111115, composer3, 0);
                                        composer3.mo14933n();
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m12923b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer2, 54), composer2, ProvidedValue.f24868i | 48);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12922b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, (i111112 & 7168) | i111111 | (i111112 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i111112 & 896), 80);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    function8 = function11111111;
                    modifier3 = modifier2;
                    shape2 = shapeM12888f;
                    z4 = z11110;
                    j7 = jM12886d;
                    j8 = jM12887e;
                    j9 = jM12884b;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i14 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i15 != 0) {
                            function5 = null;
                        }
                        if (i6 == 0) {
                        }
                        if (i8 != 0) {
                            z3 = false;
                        } else {
                            z3 = z2;
                        }
                        if ((i4 & 16) != 0) {
                            shapeM12888f = SnackbarDefaults.f20533a.m12888f(composerMo14944y, 6);
                            i5 &= -57345;
                        } else {
                            shapeM12888f = shape;
                        }
                        if ((i4 & 32) != 0) {
                            jM12885c = SnackbarDefaults.f20533a.m12885c(composerMo14944y, 6);
                            i5 &= -458753;
                        }
                        if ((i4 & 64) != 0) {
                            jM12886d = SnackbarDefaults.f20533a.m12886d(composerMo14944y, 6);
                            i5 &= -3670017;
                        } else {
                            jM12886d = j4;
                        }
                        if ((i4 & 128) != 0) {
                            jM12884b = SnackbarDefaults.f20533a.m12884b(composerMo14944y, 6);
                            i5 &= -29360129;
                        } else {
                            jM12884b = j5;
                        }
                        if ((i4 & 256) != 0) {
                            i5 &= -234881025;
                            jM12887e = SnackbarDefaults.f20533a.m12887e(composerMo14944y, 6);
                        }
                    } else {
                        if (i14 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i15 != 0) {
                            function5 = null;
                        }
                        if (i6 == 0) {
                        }
                        if (i8 != 0) {
                            z3 = false;
                        } else {
                            z3 = z2;
                        }
                        if ((i4 & 16) != 0) {
                            shapeM12888f = SnackbarDefaults.f20533a.m12888f(composerMo14944y, 6);
                            i5 &= -57345;
                        } else {
                            shapeM12888f = shape;
                        }
                        if ((i4 & 32) != 0) {
                            jM12885c = SnackbarDefaults.f20533a.m12885c(composerMo14944y, 6);
                            i5 &= -458753;
                        }
                        if ((i4 & 64) != 0) {
                            jM12886d = SnackbarDefaults.f20533a.m12886d(composerMo14944y, 6);
                            i5 &= -3670017;
                        } else {
                            jM12886d = j4;
                        }
                        if ((i4 & 128) != 0) {
                            jM12884b = SnackbarDefaults.f20533a.m12884b(composerMo14944y, 6);
                            i5 &= -29360129;
                        } else {
                            jM12884b = j5;
                        }
                        if ((i4 & 256) != 0) {
                            i5 &= -234881025;
                            jM12887e = SnackbarDefaults.f20533a.m12887e(composerMo14944y, 6);
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1235788955, i5, -1, "androidx.compose.material3.Snackbar (Snackbar.kt:113)");
                    }
                    final boolean z11111 = z3;
                    final Function2 function11111112 = function5;
                    final Function2 function11111113 = function7;
                    final long j1111114 = jM12884b;
                    final long j1111115 = jM12887e;
                    Function2 function11111114 = function7;
                    boolean z11112 = z3;
                    int i111113 = (i5 & 14) | 12779520;
                    int i111114 = i5 >> 9;
                    SurfaceKt.m12940a(modifier2, shapeM12888f, jM12885c, jM12886d, 0.0f, SnackbarTokens.f24183a.m14618d(), null, ComposableLambdaKt.m16516e(-1829663446, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12922b(Composer composer2, int i111115) {
                            if ((i111115 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1829663446, i111115, -1, "androidx.compose.material3.Snackbar.<anonymous> (Snackbar.kt:121)");
                            }
                            SnackbarTokens snackbarTokens = SnackbarTokens.f24183a;
                            TextStyle textStyleM13460c = TypographyKt.m13460c(snackbarTokens.m14623i(), composer2, 6);
                            final TextStyle textStyleM13460c2 = TypographyKt.m13460c(snackbarTokens.m14616b(), composer2, 6);
                            ProvidedValue providedValueM15383d = TextKt.m13182f().m15383d(textStyleM13460c);
                            final boolean z11113 = z11111;
                            final Function2 function11111115 = function11111112;
                            final Function2 function11111116 = function4;
                            final Function2 function11111117 = function11111113;
                            final long j1111116 = j1111114;
                            final long j1111117 = j1111115;
                            CompositionLocalKt.m15169b(providedValueM15383d, ComposableLambdaKt.m16516e(835891690, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$1.1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12923b(Composer composer3, int i20) {
                                    if ((i20 & 3) == 2 && composer3.mo14921b()) {
                                        composer3.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(835891690, i20, -1, "androidx.compose.material3.Snackbar.<anonymous>.<anonymous> (Snackbar.kt:124)");
                                    }
                                    if (!z11113 || function11111115 == null) {
                                        composer3.mo14936q(-810701708);
                                        SnackbarKt.m12911b(function11111116, function11111115, function11111117, textStyleM13460c2, j1111116, j1111117, composer3, 0);
                                        composer3.mo14933n();
                                    } else {
                                        composer3.mo14936q(-810715387);
                                        SnackbarKt.m12910a(function11111116, function11111115, function11111117, textStyleM13460c2, j1111116, j1111117, composer3, 0);
                                        composer3.mo14933n();
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m12923b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer2, 54), composer2, ProvidedValue.f24868i | 48);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12922b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, (i111114 & 7168) | i111113 | (i111114 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i111114 & 896), 80);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    function8 = function11111114;
                    modifier3 = modifier2;
                    shape2 = shapeM12888f;
                    z4 = z11112;
                    j7 = jM12886d;
                    j8 = jM12887e;
                    j9 = jM12884b;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier13 = modifier3;
                    final Function2 function11111115 = function5;
                    final long j1111116 = jM12885c;
                    final long j1111117 = j8;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12924b(Composer composer2, int i111115) {
                            SnackbarKt.m12912c(modifier13, function11111115, function8, z4, shape2, j1111116, j7, j9, j1111117, function4, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12924b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 3072;
            if ((i3 & 24576) != 0) {
                i5 |= ((i4 & 16) == 0 || !composerMo14944y.mo14935p(shape)) ? Segment.SIZE : Http2.INITIAL_MAX_FRAME_SIZE;
            }
            if ((196608 & i3) == 0) {
                if ((i4 & 32) == 0) {
                    jM12885c = j3;
                    if (composerMo14944y.mo14941v(jM12885c)) {
                    }
                    i5 |= i16;
                } else {
                    jM12885c = j3;
                }
                i5 |= i16;
            } else {
                jM12885c = j3;
            }
            if ((i3 & 1572864) != 0) {
                if ((i4 & 64) == 0) {
                    i13 = 524288;
                } else {
                    i13 = 524288;
                }
                i5 |= i13;
            }
            if ((i3 & 12582912) != 0) {
                if ((i4 & 128) == 0) {
                    i12 = 4194304;
                } else {
                    i12 = 4194304;
                }
                i5 |= i12;
            }
            if ((100663296 & i3) == 0) {
                jM12887e = j6;
                if ((i4 & 256) == 0) {
                    i11 = 33554432;
                } else {
                    i11 = 33554432;
                }
                i5 |= i11;
            } else {
                jM12887e = j6;
            }
            if ((i4 & 512) != 0) {
                if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                    if (composerMo14944y.mo14911N(function4)) {
                        i10 = DriveFile.MODE_WRITE_ONLY;
                    } else {
                        i10 = DriveFile.MODE_READ_ONLY;
                    }
                    i5 |= i10;
                }
                if ((i5 & 306783379) == 306783378) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i14 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i15 != 0) {
                            function5 = null;
                        }
                        if (i6 == 0) {
                        }
                        if (i8 != 0) {
                            z3 = false;
                        } else {
                            z3 = z2;
                        }
                        if ((i4 & 16) != 0) {
                            shapeM12888f = SnackbarDefaults.f20533a.m12888f(composerMo14944y, 6);
                            i5 &= -57345;
                        } else {
                            shapeM12888f = shape;
                        }
                        if ((i4 & 32) != 0) {
                            jM12885c = SnackbarDefaults.f20533a.m12885c(composerMo14944y, 6);
                            i5 &= -458753;
                        }
                        if ((i4 & 64) != 0) {
                            jM12886d = SnackbarDefaults.f20533a.m12886d(composerMo14944y, 6);
                            i5 &= -3670017;
                        } else {
                            jM12886d = j4;
                        }
                        if ((i4 & 128) != 0) {
                            jM12884b = SnackbarDefaults.f20533a.m12884b(composerMo14944y, 6);
                            i5 &= -29360129;
                        } else {
                            jM12884b = j5;
                        }
                        if ((i4 & 256) != 0) {
                            i5 &= -234881025;
                            jM12887e = SnackbarDefaults.f20533a.m12887e(composerMo14944y, 6);
                        }
                    } else {
                        if (i14 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i15 != 0) {
                            function5 = null;
                        }
                        if (i6 == 0) {
                        }
                        if (i8 != 0) {
                            z3 = false;
                        } else {
                            z3 = z2;
                        }
                        if ((i4 & 16) != 0) {
                            shapeM12888f = SnackbarDefaults.f20533a.m12888f(composerMo14944y, 6);
                            i5 &= -57345;
                        } else {
                            shapeM12888f = shape;
                        }
                        if ((i4 & 32) != 0) {
                            jM12885c = SnackbarDefaults.f20533a.m12885c(composerMo14944y, 6);
                            i5 &= -458753;
                        }
                        if ((i4 & 64) != 0) {
                            jM12886d = SnackbarDefaults.f20533a.m12886d(composerMo14944y, 6);
                            i5 &= -3670017;
                        } else {
                            jM12886d = j4;
                        }
                        if ((i4 & 128) != 0) {
                            jM12884b = SnackbarDefaults.f20533a.m12884b(composerMo14944y, 6);
                            i5 &= -29360129;
                        } else {
                            jM12884b = j5;
                        }
                        if ((i4 & 256) != 0) {
                            i5 &= -234881025;
                            jM12887e = SnackbarDefaults.f20533a.m12887e(composerMo14944y, 6);
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1235788955, i5, -1, "androidx.compose.material3.Snackbar (Snackbar.kt:113)");
                    }
                    final boolean z11113 = z3;
                    final Function2 function11111116 = function5;
                    final Function2 function11111117 = function7;
                    final long j1111118 = jM12884b;
                    final long j1111119 = jM12887e;
                    Function2 function11111118 = function7;
                    boolean z11114 = z3;
                    int i111115 = (i5 & 14) | 12779520;
                    int i111116 = i5 >> 9;
                    SurfaceKt.m12940a(modifier2, shapeM12888f, jM12885c, jM12886d, 0.0f, SnackbarTokens.f24183a.m14618d(), null, ComposableLambdaKt.m16516e(-1829663446, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12922b(Composer composer2, int i111117) {
                            if ((i111117 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1829663446, i111117, -1, "androidx.compose.material3.Snackbar.<anonymous> (Snackbar.kt:121)");
                            }
                            SnackbarTokens snackbarTokens = SnackbarTokens.f24183a;
                            TextStyle textStyleM13460c = TypographyKt.m13460c(snackbarTokens.m14623i(), composer2, 6);
                            final TextStyle textStyleM13460c2 = TypographyKt.m13460c(snackbarTokens.m14616b(), composer2, 6);
                            ProvidedValue providedValueM15383d = TextKt.m13182f().m15383d(textStyleM13460c);
                            final boolean z11115 = z11113;
                            final Function2 function11111119 = function11111116;
                            final Function2 function111111110 = function4;
                            final Function2 function111111111 = function11111117;
                            final long j11111110 = j1111118;
                            final long j11111111 = j1111119;
                            CompositionLocalKt.m15169b(providedValueM15383d, ComposableLambdaKt.m16516e(835891690, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$1.1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12923b(Composer composer3, int i20) {
                                    if ((i20 & 3) == 2 && composer3.mo14921b()) {
                                        composer3.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(835891690, i20, -1, "androidx.compose.material3.Snackbar.<anonymous>.<anonymous> (Snackbar.kt:124)");
                                    }
                                    if (!z11115 || function11111119 == null) {
                                        composer3.mo14936q(-810701708);
                                        SnackbarKt.m12911b(function111111110, function11111119, function111111111, textStyleM13460c2, j11111110, j11111111, composer3, 0);
                                        composer3.mo14933n();
                                    } else {
                                        composer3.mo14936q(-810715387);
                                        SnackbarKt.m12910a(function111111110, function11111119, function111111111, textStyleM13460c2, j11111110, j11111111, composer3, 0);
                                        composer3.mo14933n();
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m12923b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer2, 54), composer2, ProvidedValue.f24868i | 48);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12922b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, (i111116 & 7168) | i111115 | (i111116 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i111116 & 896), 80);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    function8 = function11111118;
                    modifier3 = modifier2;
                    shape2 = shapeM12888f;
                    z4 = z11114;
                    j7 = jM12886d;
                    j8 = jM12887e;
                    j9 = jM12884b;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i14 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i15 != 0) {
                            function5 = null;
                        }
                        if (i6 == 0) {
                        }
                        if (i8 != 0) {
                            z3 = false;
                        } else {
                            z3 = z2;
                        }
                        if ((i4 & 16) != 0) {
                            shapeM12888f = SnackbarDefaults.f20533a.m12888f(composerMo14944y, 6);
                            i5 &= -57345;
                        } else {
                            shapeM12888f = shape;
                        }
                        if ((i4 & 32) != 0) {
                            jM12885c = SnackbarDefaults.f20533a.m12885c(composerMo14944y, 6);
                            i5 &= -458753;
                        }
                        if ((i4 & 64) != 0) {
                            jM12886d = SnackbarDefaults.f20533a.m12886d(composerMo14944y, 6);
                            i5 &= -3670017;
                        } else {
                            jM12886d = j4;
                        }
                        if ((i4 & 128) != 0) {
                            jM12884b = SnackbarDefaults.f20533a.m12884b(composerMo14944y, 6);
                            i5 &= -29360129;
                        } else {
                            jM12884b = j5;
                        }
                        if ((i4 & 256) != 0) {
                            i5 &= -234881025;
                            jM12887e = SnackbarDefaults.f20533a.m12887e(composerMo14944y, 6);
                        }
                    } else {
                        if (i14 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i15 != 0) {
                            function5 = null;
                        }
                        if (i6 == 0) {
                        }
                        if (i8 != 0) {
                            z3 = false;
                        } else {
                            z3 = z2;
                        }
                        if ((i4 & 16) != 0) {
                            shapeM12888f = SnackbarDefaults.f20533a.m12888f(composerMo14944y, 6);
                            i5 &= -57345;
                        } else {
                            shapeM12888f = shape;
                        }
                        if ((i4 & 32) != 0) {
                            jM12885c = SnackbarDefaults.f20533a.m12885c(composerMo14944y, 6);
                            i5 &= -458753;
                        }
                        if ((i4 & 64) != 0) {
                            jM12886d = SnackbarDefaults.f20533a.m12886d(composerMo14944y, 6);
                            i5 &= -3670017;
                        } else {
                            jM12886d = j4;
                        }
                        if ((i4 & 128) != 0) {
                            jM12884b = SnackbarDefaults.f20533a.m12884b(composerMo14944y, 6);
                            i5 &= -29360129;
                        } else {
                            jM12884b = j5;
                        }
                        if ((i4 & 256) != 0) {
                            i5 &= -234881025;
                            jM12887e = SnackbarDefaults.f20533a.m12887e(composerMo14944y, 6);
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1235788955, i5, -1, "androidx.compose.material3.Snackbar (Snackbar.kt:113)");
                    }
                    final boolean z11115 = z3;
                    final Function2 function11111119 = function5;
                    final Function2 function111111110 = function7;
                    final long j11111110 = jM12884b;
                    final long j11111111 = jM12887e;
                    Function2 function111111111 = function7;
                    boolean z11116 = z3;
                    int i111117 = (i5 & 14) | 12779520;
                    int i111118 = i5 >> 9;
                    SurfaceKt.m12940a(modifier2, shapeM12888f, jM12885c, jM12886d, 0.0f, SnackbarTokens.f24183a.m14618d(), null, ComposableLambdaKt.m16516e(-1829663446, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12922b(Composer composer2, int i111119) {
                            if ((i111119 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1829663446, i111119, -1, "androidx.compose.material3.Snackbar.<anonymous> (Snackbar.kt:121)");
                            }
                            SnackbarTokens snackbarTokens = SnackbarTokens.f24183a;
                            TextStyle textStyleM13460c = TypographyKt.m13460c(snackbarTokens.m14623i(), composer2, 6);
                            final TextStyle textStyleM13460c2 = TypographyKt.m13460c(snackbarTokens.m14616b(), composer2, 6);
                            ProvidedValue providedValueM15383d = TextKt.m13182f().m15383d(textStyleM13460c);
                            final boolean z11117 = z11115;
                            final Function2 function111111112 = function11111119;
                            final Function2 function111111113 = function4;
                            final Function2 function111111114 = function111111110;
                            final long j11111112 = j11111110;
                            final long j11111113 = j11111111;
                            CompositionLocalKt.m15169b(providedValueM15383d, ComposableLambdaKt.m16516e(835891690, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$1.1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12923b(Composer composer3, int i20) {
                                    if ((i20 & 3) == 2 && composer3.mo14921b()) {
                                        composer3.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(835891690, i20, -1, "androidx.compose.material3.Snackbar.<anonymous>.<anonymous> (Snackbar.kt:124)");
                                    }
                                    if (!z11117 || function111111112 == null) {
                                        composer3.mo14936q(-810701708);
                                        SnackbarKt.m12911b(function111111113, function111111112, function111111114, textStyleM13460c2, j11111112, j11111113, composer3, 0);
                                        composer3.mo14933n();
                                    } else {
                                        composer3.mo14936q(-810715387);
                                        SnackbarKt.m12910a(function111111113, function111111112, function111111114, textStyleM13460c2, j11111112, j11111113, composer3, 0);
                                        composer3.mo14933n();
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m12923b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer2, 54), composer2, ProvidedValue.f24868i | 48);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12922b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, (i111118 & 7168) | i111117 | (i111118 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i111118 & 896), 80);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    function8 = function111111111;
                    modifier3 = modifier2;
                    shape2 = shapeM12888f;
                    z4 = z11116;
                    j7 = jM12886d;
                    j8 = jM12887e;
                    j9 = jM12884b;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier14 = modifier3;
                    final Function2 function111111112 = function5;
                    final long j11111112 = jM12885c;
                    final long j11111113 = j8;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12924b(Composer composer2, int i111119) {
                            SnackbarKt.m12912c(modifier14, function111111112, function8, z4, shape2, j11111112, j7, j9, j11111113, function4, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12924b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= DriveFile.MODE_READ_WRITE;
            if ((i5 & 306783379) == 306783378) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i14 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i15 != 0) {
                        function5 = null;
                    }
                    if (i6 == 0) {
                    }
                    if (i8 != 0) {
                        z3 = false;
                    } else {
                        z3 = z2;
                    }
                    if ((i4 & 16) != 0) {
                        shapeM12888f = SnackbarDefaults.f20533a.m12888f(composerMo14944y, 6);
                        i5 &= -57345;
                    } else {
                        shapeM12888f = shape;
                    }
                    if ((i4 & 32) != 0) {
                        jM12885c = SnackbarDefaults.f20533a.m12885c(composerMo14944y, 6);
                        i5 &= -458753;
                    }
                    if ((i4 & 64) != 0) {
                        jM12886d = SnackbarDefaults.f20533a.m12886d(composerMo14944y, 6);
                        i5 &= -3670017;
                    } else {
                        jM12886d = j4;
                    }
                    if ((i4 & 128) != 0) {
                        jM12884b = SnackbarDefaults.f20533a.m12884b(composerMo14944y, 6);
                        i5 &= -29360129;
                    } else {
                        jM12884b = j5;
                    }
                    if ((i4 & 256) != 0) {
                        i5 &= -234881025;
                        jM12887e = SnackbarDefaults.f20533a.m12887e(composerMo14944y, 6);
                    }
                } else {
                    if (i14 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i15 != 0) {
                        function5 = null;
                    }
                    if (i6 == 0) {
                    }
                    if (i8 != 0) {
                        z3 = false;
                    } else {
                        z3 = z2;
                    }
                    if ((i4 & 16) != 0) {
                        shapeM12888f = SnackbarDefaults.f20533a.m12888f(composerMo14944y, 6);
                        i5 &= -57345;
                    } else {
                        shapeM12888f = shape;
                    }
                    if ((i4 & 32) != 0) {
                        jM12885c = SnackbarDefaults.f20533a.m12885c(composerMo14944y, 6);
                        i5 &= -458753;
                    }
                    if ((i4 & 64) != 0) {
                        jM12886d = SnackbarDefaults.f20533a.m12886d(composerMo14944y, 6);
                        i5 &= -3670017;
                    } else {
                        jM12886d = j4;
                    }
                    if ((i4 & 128) != 0) {
                        jM12884b = SnackbarDefaults.f20533a.m12884b(composerMo14944y, 6);
                        i5 &= -29360129;
                    } else {
                        jM12884b = j5;
                    }
                    if ((i4 & 256) != 0) {
                        i5 &= -234881025;
                        jM12887e = SnackbarDefaults.f20533a.m12887e(composerMo14944y, 6);
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1235788955, i5, -1, "androidx.compose.material3.Snackbar (Snackbar.kt:113)");
                }
                final boolean z11117 = z3;
                final Function2 function111111113 = function5;
                final Function2 function111111114 = function7;
                final long j11111114 = jM12884b;
                final long j11111115 = jM12887e;
                Function2 function111111115 = function7;
                boolean z11118 = z3;
                int i111119 = (i5 & 14) | 12779520;
                int i1111110 = i5 >> 9;
                SurfaceKt.m12940a(modifier2, shapeM12888f, jM12885c, jM12886d, 0.0f, SnackbarTokens.f24183a.m14618d(), null, ComposableLambdaKt.m16516e(-1829663446, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12922b(Composer composer2, int i1111111) {
                        if ((i1111111 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1829663446, i1111111, -1, "androidx.compose.material3.Snackbar.<anonymous> (Snackbar.kt:121)");
                        }
                        SnackbarTokens snackbarTokens = SnackbarTokens.f24183a;
                        TextStyle textStyleM13460c = TypographyKt.m13460c(snackbarTokens.m14623i(), composer2, 6);
                        final TextStyle textStyleM13460c2 = TypographyKt.m13460c(snackbarTokens.m14616b(), composer2, 6);
                        ProvidedValue providedValueM15383d = TextKt.m13182f().m15383d(textStyleM13460c);
                        final boolean z11119 = z11117;
                        final Function2 function111111116 = function111111113;
                        final Function2 function111111117 = function4;
                        final Function2 function111111118 = function111111114;
                        final long j11111116 = j11111114;
                        final long j11111117 = j11111115;
                        CompositionLocalKt.m15169b(providedValueM15383d, ComposableLambdaKt.m16516e(835891690, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$1.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12923b(Composer composer3, int i20) {
                                if ((i20 & 3) == 2 && composer3.mo14921b()) {
                                    composer3.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(835891690, i20, -1, "androidx.compose.material3.Snackbar.<anonymous>.<anonymous> (Snackbar.kt:124)");
                                }
                                if (!z11119 || function111111116 == null) {
                                    composer3.mo14936q(-810701708);
                                    SnackbarKt.m12911b(function111111117, function111111116, function111111118, textStyleM13460c2, j11111116, j11111117, composer3, 0);
                                    composer3.mo14933n();
                                } else {
                                    composer3.mo14936q(-810715387);
                                    SnackbarKt.m12910a(function111111117, function111111116, function111111118, textStyleM13460c2, j11111116, j11111117, composer3, 0);
                                    composer3.mo14933n();
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m12923b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composer2, 54), composer2, ProvidedValue.f24868i | 48);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m12922b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, (i1111110 & 7168) | i111119 | (i1111110 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i1111110 & 896), 80);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                function8 = function111111115;
                modifier3 = modifier2;
                shape2 = shapeM12888f;
                z4 = z11118;
                j7 = jM12886d;
                j8 = jM12887e;
                j9 = jM12884b;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i14 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i15 != 0) {
                        function5 = null;
                    }
                    if (i6 == 0) {
                    }
                    if (i8 != 0) {
                        z3 = false;
                    } else {
                        z3 = z2;
                    }
                    if ((i4 & 16) != 0) {
                        shapeM12888f = SnackbarDefaults.f20533a.m12888f(composerMo14944y, 6);
                        i5 &= -57345;
                    } else {
                        shapeM12888f = shape;
                    }
                    if ((i4 & 32) != 0) {
                        jM12885c = SnackbarDefaults.f20533a.m12885c(composerMo14944y, 6);
                        i5 &= -458753;
                    }
                    if ((i4 & 64) != 0) {
                        jM12886d = SnackbarDefaults.f20533a.m12886d(composerMo14944y, 6);
                        i5 &= -3670017;
                    } else {
                        jM12886d = j4;
                    }
                    if ((i4 & 128) != 0) {
                        jM12884b = SnackbarDefaults.f20533a.m12884b(composerMo14944y, 6);
                        i5 &= -29360129;
                    } else {
                        jM12884b = j5;
                    }
                    if ((i4 & 256) != 0) {
                        i5 &= -234881025;
                        jM12887e = SnackbarDefaults.f20533a.m12887e(composerMo14944y, 6);
                    }
                } else {
                    if (i14 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i15 != 0) {
                        function5 = null;
                    }
                    if (i6 == 0) {
                    }
                    if (i8 != 0) {
                        z3 = false;
                    } else {
                        z3 = z2;
                    }
                    if ((i4 & 16) != 0) {
                        shapeM12888f = SnackbarDefaults.f20533a.m12888f(composerMo14944y, 6);
                        i5 &= -57345;
                    } else {
                        shapeM12888f = shape;
                    }
                    if ((i4 & 32) != 0) {
                        jM12885c = SnackbarDefaults.f20533a.m12885c(composerMo14944y, 6);
                        i5 &= -458753;
                    }
                    if ((i4 & 64) != 0) {
                        jM12886d = SnackbarDefaults.f20533a.m12886d(composerMo14944y, 6);
                        i5 &= -3670017;
                    } else {
                        jM12886d = j4;
                    }
                    if ((i4 & 128) != 0) {
                        jM12884b = SnackbarDefaults.f20533a.m12884b(composerMo14944y, 6);
                        i5 &= -29360129;
                    } else {
                        jM12884b = j5;
                    }
                    if ((i4 & 256) != 0) {
                        i5 &= -234881025;
                        jM12887e = SnackbarDefaults.f20533a.m12887e(composerMo14944y, 6);
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1235788955, i5, -1, "androidx.compose.material3.Snackbar (Snackbar.kt:113)");
                }
                final boolean z11119 = z3;
                final Function2 function111111116 = function5;
                final Function2 function111111117 = function7;
                final long j11111116 = jM12884b;
                final long j11111117 = jM12887e;
                Function2 function111111118 = function7;
                boolean z111110 = z3;
                int i1111111 = (i5 & 14) | 12779520;
                int i1111112 = i5 >> 9;
                SurfaceKt.m12940a(modifier2, shapeM12888f, jM12885c, jM12886d, 0.0f, SnackbarTokens.f24183a.m14618d(), null, ComposableLambdaKt.m16516e(-1829663446, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12922b(Composer composer2, int i1111113) {
                        if ((i1111113 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1829663446, i1111113, -1, "androidx.compose.material3.Snackbar.<anonymous> (Snackbar.kt:121)");
                        }
                        SnackbarTokens snackbarTokens = SnackbarTokens.f24183a;
                        TextStyle textStyleM13460c = TypographyKt.m13460c(snackbarTokens.m14623i(), composer2, 6);
                        final TextStyle textStyleM13460c2 = TypographyKt.m13460c(snackbarTokens.m14616b(), composer2, 6);
                        ProvidedValue providedValueM15383d = TextKt.m13182f().m15383d(textStyleM13460c);
                        final boolean z111111 = z11119;
                        final Function2 function111111119 = function111111116;
                        final Function2 function1111111110 = function4;
                        final Function2 function1111111111 = function111111117;
                        final long j11111118 = j11111116;
                        final long j11111119 = j11111117;
                        CompositionLocalKt.m15169b(providedValueM15383d, ComposableLambdaKt.m16516e(835891690, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$1.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12923b(Composer composer3, int i20) {
                                if ((i20 & 3) == 2 && composer3.mo14921b()) {
                                    composer3.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(835891690, i20, -1, "androidx.compose.material3.Snackbar.<anonymous>.<anonymous> (Snackbar.kt:124)");
                                }
                                if (!z111111 || function111111119 == null) {
                                    composer3.mo14936q(-810701708);
                                    SnackbarKt.m12911b(function1111111110, function111111119, function1111111111, textStyleM13460c2, j11111118, j11111119, composer3, 0);
                                    composer3.mo14933n();
                                } else {
                                    composer3.mo14936q(-810715387);
                                    SnackbarKt.m12910a(function1111111110, function111111119, function1111111111, textStyleM13460c2, j11111118, j11111119, composer3, 0);
                                    composer3.mo14933n();
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m12923b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composer2, 54), composer2, ProvidedValue.f24868i | 48);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m12922b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, (i1111112 & 7168) | i1111111 | (i1111112 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i1111112 & 896), 80);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                function8 = function111111118;
                modifier3 = modifier2;
                shape2 = shapeM12888f;
                z4 = z111110;
                j7 = jM12886d;
                j8 = jM12887e;
                j9 = jM12884b;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier15 = modifier3;
                final Function2 function111111119 = function5;
                final long j11111118 = jM12885c;
                final long j11111119 = j8;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12924b(Composer composer2, int i1111113) {
                        SnackbarKt.m12912c(modifier15, function111111119, function8, z4, shape2, j11111118, j7, j9, j11111119, function4, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m12924b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 384;
        function6 = function3;
        i8 = i4 & 8;
        if (i8 != 0) {
            if ((i3 & 3072) == 0) {
                if (composerMo14944y.mo14938s(z2)) {
                    i9 = C13781a.f101803n;
                } else {
                    i9 = 1024;
                }
                i5 |= i9;
            }
            if ((i3 & 24576) != 0) {
                i5 |= ((i4 & 16) == 0 || !composerMo14944y.mo14935p(shape)) ? Segment.SIZE : Http2.INITIAL_MAX_FRAME_SIZE;
            }
            if ((196608 & i3) == 0) {
                if ((i4 & 32) == 0) {
                    jM12885c = j3;
                    if (composerMo14944y.mo14941v(jM12885c)) {
                    }
                    i5 |= i16;
                } else {
                    jM12885c = j3;
                }
                i5 |= i16;
            } else {
                jM12885c = j3;
            }
            if ((i3 & 1572864) != 0) {
                if ((i4 & 64) == 0) {
                    i13 = 524288;
                } else {
                    i13 = 524288;
                }
                i5 |= i13;
            }
            if ((i3 & 12582912) != 0) {
                if ((i4 & 128) == 0) {
                    i12 = 4194304;
                } else {
                    i12 = 4194304;
                }
                i5 |= i12;
            }
            if ((100663296 & i3) == 0) {
                jM12887e = j6;
                if ((i4 & 256) == 0) {
                    i11 = 33554432;
                } else {
                    i11 = 33554432;
                }
                i5 |= i11;
            } else {
                jM12887e = j6;
            }
            if ((i4 & 512) != 0) {
                if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                    if (composerMo14944y.mo14911N(function4)) {
                        i10 = DriveFile.MODE_WRITE_ONLY;
                    } else {
                        i10 = DriveFile.MODE_READ_ONLY;
                    }
                    i5 |= i10;
                }
                if ((i5 & 306783379) == 306783378) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i14 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i15 != 0) {
                            function5 = null;
                        }
                        if (i6 == 0) {
                        }
                        if (i8 != 0) {
                            z3 = false;
                        } else {
                            z3 = z2;
                        }
                        if ((i4 & 16) != 0) {
                            shapeM12888f = SnackbarDefaults.f20533a.m12888f(composerMo14944y, 6);
                            i5 &= -57345;
                        } else {
                            shapeM12888f = shape;
                        }
                        if ((i4 & 32) != 0) {
                            jM12885c = SnackbarDefaults.f20533a.m12885c(composerMo14944y, 6);
                            i5 &= -458753;
                        }
                        if ((i4 & 64) != 0) {
                            jM12886d = SnackbarDefaults.f20533a.m12886d(composerMo14944y, 6);
                            i5 &= -3670017;
                        } else {
                            jM12886d = j4;
                        }
                        if ((i4 & 128) != 0) {
                            jM12884b = SnackbarDefaults.f20533a.m12884b(composerMo14944y, 6);
                            i5 &= -29360129;
                        } else {
                            jM12884b = j5;
                        }
                        if ((i4 & 256) != 0) {
                            i5 &= -234881025;
                            jM12887e = SnackbarDefaults.f20533a.m12887e(composerMo14944y, 6);
                        }
                    } else {
                        if (i14 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i15 != 0) {
                            function5 = null;
                        }
                        if (i6 == 0) {
                        }
                        if (i8 != 0) {
                            z3 = false;
                        } else {
                            z3 = z2;
                        }
                        if ((i4 & 16) != 0) {
                            shapeM12888f = SnackbarDefaults.f20533a.m12888f(composerMo14944y, 6);
                            i5 &= -57345;
                        } else {
                            shapeM12888f = shape;
                        }
                        if ((i4 & 32) != 0) {
                            jM12885c = SnackbarDefaults.f20533a.m12885c(composerMo14944y, 6);
                            i5 &= -458753;
                        }
                        if ((i4 & 64) != 0) {
                            jM12886d = SnackbarDefaults.f20533a.m12886d(composerMo14944y, 6);
                            i5 &= -3670017;
                        } else {
                            jM12886d = j4;
                        }
                        if ((i4 & 128) != 0) {
                            jM12884b = SnackbarDefaults.f20533a.m12884b(composerMo14944y, 6);
                            i5 &= -29360129;
                        } else {
                            jM12884b = j5;
                        }
                        if ((i4 & 256) != 0) {
                            i5 &= -234881025;
                            jM12887e = SnackbarDefaults.f20533a.m12887e(composerMo14944y, 6);
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1235788955, i5, -1, "androidx.compose.material3.Snackbar (Snackbar.kt:113)");
                    }
                    final boolean z111111 = z3;
                    final Function2 function1111111110 = function5;
                    final Function2 function1111111111 = function7;
                    final long j111111110 = jM12884b;
                    final long j111111111 = jM12887e;
                    Function2 function1111111112 = function7;
                    boolean z111112 = z3;
                    int i1111113 = (i5 & 14) | 12779520;
                    int i1111114 = i5 >> 9;
                    SurfaceKt.m12940a(modifier2, shapeM12888f, jM12885c, jM12886d, 0.0f, SnackbarTokens.f24183a.m14618d(), null, ComposableLambdaKt.m16516e(-1829663446, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12922b(Composer composer2, int i1111115) {
                            if ((i1111115 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1829663446, i1111115, -1, "androidx.compose.material3.Snackbar.<anonymous> (Snackbar.kt:121)");
                            }
                            SnackbarTokens snackbarTokens = SnackbarTokens.f24183a;
                            TextStyle textStyleM13460c = TypographyKt.m13460c(snackbarTokens.m14623i(), composer2, 6);
                            final TextStyle textStyleM13460c2 = TypographyKt.m13460c(snackbarTokens.m14616b(), composer2, 6);
                            ProvidedValue providedValueM15383d = TextKt.m13182f().m15383d(textStyleM13460c);
                            final boolean z111113 = z111111;
                            final Function2 function1111111113 = function1111111110;
                            final Function2 function1111111114 = function4;
                            final Function2 function1111111115 = function1111111111;
                            final long j111111112 = j111111110;
                            final long j111111113 = j111111111;
                            CompositionLocalKt.m15169b(providedValueM15383d, ComposableLambdaKt.m16516e(835891690, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$1.1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12923b(Composer composer3, int i20) {
                                    if ((i20 & 3) == 2 && composer3.mo14921b()) {
                                        composer3.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(835891690, i20, -1, "androidx.compose.material3.Snackbar.<anonymous>.<anonymous> (Snackbar.kt:124)");
                                    }
                                    if (!z111113 || function1111111113 == null) {
                                        composer3.mo14936q(-810701708);
                                        SnackbarKt.m12911b(function1111111114, function1111111113, function1111111115, textStyleM13460c2, j111111112, j111111113, composer3, 0);
                                        composer3.mo14933n();
                                    } else {
                                        composer3.mo14936q(-810715387);
                                        SnackbarKt.m12910a(function1111111114, function1111111113, function1111111115, textStyleM13460c2, j111111112, j111111113, composer3, 0);
                                        composer3.mo14933n();
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m12923b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer2, 54), composer2, ProvidedValue.f24868i | 48);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12922b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, (i1111114 & 7168) | i1111113 | (i1111114 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i1111114 & 896), 80);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    function8 = function1111111112;
                    modifier3 = modifier2;
                    shape2 = shapeM12888f;
                    z4 = z111112;
                    j7 = jM12886d;
                    j8 = jM12887e;
                    j9 = jM12884b;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i14 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i15 != 0) {
                            function5 = null;
                        }
                        if (i6 == 0) {
                        }
                        if (i8 != 0) {
                            z3 = false;
                        } else {
                            z3 = z2;
                        }
                        if ((i4 & 16) != 0) {
                            shapeM12888f = SnackbarDefaults.f20533a.m12888f(composerMo14944y, 6);
                            i5 &= -57345;
                        } else {
                            shapeM12888f = shape;
                        }
                        if ((i4 & 32) != 0) {
                            jM12885c = SnackbarDefaults.f20533a.m12885c(composerMo14944y, 6);
                            i5 &= -458753;
                        }
                        if ((i4 & 64) != 0) {
                            jM12886d = SnackbarDefaults.f20533a.m12886d(composerMo14944y, 6);
                            i5 &= -3670017;
                        } else {
                            jM12886d = j4;
                        }
                        if ((i4 & 128) != 0) {
                            jM12884b = SnackbarDefaults.f20533a.m12884b(composerMo14944y, 6);
                            i5 &= -29360129;
                        } else {
                            jM12884b = j5;
                        }
                        if ((i4 & 256) != 0) {
                            i5 &= -234881025;
                            jM12887e = SnackbarDefaults.f20533a.m12887e(composerMo14944y, 6);
                        }
                    } else {
                        if (i14 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i15 != 0) {
                            function5 = null;
                        }
                        if (i6 == 0) {
                        }
                        if (i8 != 0) {
                            z3 = false;
                        } else {
                            z3 = z2;
                        }
                        if ((i4 & 16) != 0) {
                            shapeM12888f = SnackbarDefaults.f20533a.m12888f(composerMo14944y, 6);
                            i5 &= -57345;
                        } else {
                            shapeM12888f = shape;
                        }
                        if ((i4 & 32) != 0) {
                            jM12885c = SnackbarDefaults.f20533a.m12885c(composerMo14944y, 6);
                            i5 &= -458753;
                        }
                        if ((i4 & 64) != 0) {
                            jM12886d = SnackbarDefaults.f20533a.m12886d(composerMo14944y, 6);
                            i5 &= -3670017;
                        } else {
                            jM12886d = j4;
                        }
                        if ((i4 & 128) != 0) {
                            jM12884b = SnackbarDefaults.f20533a.m12884b(composerMo14944y, 6);
                            i5 &= -29360129;
                        } else {
                            jM12884b = j5;
                        }
                        if ((i4 & 256) != 0) {
                            i5 &= -234881025;
                            jM12887e = SnackbarDefaults.f20533a.m12887e(composerMo14944y, 6);
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1235788955, i5, -1, "androidx.compose.material3.Snackbar (Snackbar.kt:113)");
                    }
                    final boolean z111113 = z3;
                    final Function2 function1111111113 = function5;
                    final Function2 function1111111114 = function7;
                    final long j111111112 = jM12884b;
                    final long j111111113 = jM12887e;
                    Function2 function1111111115 = function7;
                    boolean z111114 = z3;
                    int i1111115 = (i5 & 14) | 12779520;
                    int i1111116 = i5 >> 9;
                    SurfaceKt.m12940a(modifier2, shapeM12888f, jM12885c, jM12886d, 0.0f, SnackbarTokens.f24183a.m14618d(), null, ComposableLambdaKt.m16516e(-1829663446, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12922b(Composer composer2, int i1111117) {
                            if ((i1111117 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1829663446, i1111117, -1, "androidx.compose.material3.Snackbar.<anonymous> (Snackbar.kt:121)");
                            }
                            SnackbarTokens snackbarTokens = SnackbarTokens.f24183a;
                            TextStyle textStyleM13460c = TypographyKt.m13460c(snackbarTokens.m14623i(), composer2, 6);
                            final TextStyle textStyleM13460c2 = TypographyKt.m13460c(snackbarTokens.m14616b(), composer2, 6);
                            ProvidedValue providedValueM15383d = TextKt.m13182f().m15383d(textStyleM13460c);
                            final boolean z111115 = z111113;
                            final Function2 function1111111116 = function1111111113;
                            final Function2 function1111111117 = function4;
                            final Function2 function1111111118 = function1111111114;
                            final long j111111114 = j111111112;
                            final long j111111115 = j111111113;
                            CompositionLocalKt.m15169b(providedValueM15383d, ComposableLambdaKt.m16516e(835891690, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$1.1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12923b(Composer composer3, int i20) {
                                    if ((i20 & 3) == 2 && composer3.mo14921b()) {
                                        composer3.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(835891690, i20, -1, "androidx.compose.material3.Snackbar.<anonymous>.<anonymous> (Snackbar.kt:124)");
                                    }
                                    if (!z111115 || function1111111116 == null) {
                                        composer3.mo14936q(-810701708);
                                        SnackbarKt.m12911b(function1111111117, function1111111116, function1111111118, textStyleM13460c2, j111111114, j111111115, composer3, 0);
                                        composer3.mo14933n();
                                    } else {
                                        composer3.mo14936q(-810715387);
                                        SnackbarKt.m12910a(function1111111117, function1111111116, function1111111118, textStyleM13460c2, j111111114, j111111115, composer3, 0);
                                        composer3.mo14933n();
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m12923b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer2, 54), composer2, ProvidedValue.f24868i | 48);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12922b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, (i1111116 & 7168) | i1111115 | (i1111116 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i1111116 & 896), 80);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    function8 = function1111111115;
                    modifier3 = modifier2;
                    shape2 = shapeM12888f;
                    z4 = z111114;
                    j7 = jM12886d;
                    j8 = jM12887e;
                    j9 = jM12884b;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier16 = modifier3;
                    final Function2 function1111111116 = function5;
                    final long j111111114 = jM12885c;
                    final long j111111115 = j8;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12924b(Composer composer2, int i1111117) {
                            SnackbarKt.m12912c(modifier16, function1111111116, function8, z4, shape2, j111111114, j7, j9, j111111115, function4, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12924b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= DriveFile.MODE_READ_WRITE;
            if ((i5 & 306783379) == 306783378) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i14 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i15 != 0) {
                        function5 = null;
                    }
                    if (i6 == 0) {
                    }
                    if (i8 != 0) {
                        z3 = false;
                    } else {
                        z3 = z2;
                    }
                    if ((i4 & 16) != 0) {
                        shapeM12888f = SnackbarDefaults.f20533a.m12888f(composerMo14944y, 6);
                        i5 &= -57345;
                    } else {
                        shapeM12888f = shape;
                    }
                    if ((i4 & 32) != 0) {
                        jM12885c = SnackbarDefaults.f20533a.m12885c(composerMo14944y, 6);
                        i5 &= -458753;
                    }
                    if ((i4 & 64) != 0) {
                        jM12886d = SnackbarDefaults.f20533a.m12886d(composerMo14944y, 6);
                        i5 &= -3670017;
                    } else {
                        jM12886d = j4;
                    }
                    if ((i4 & 128) != 0) {
                        jM12884b = SnackbarDefaults.f20533a.m12884b(composerMo14944y, 6);
                        i5 &= -29360129;
                    } else {
                        jM12884b = j5;
                    }
                    if ((i4 & 256) != 0) {
                        i5 &= -234881025;
                        jM12887e = SnackbarDefaults.f20533a.m12887e(composerMo14944y, 6);
                    }
                } else {
                    if (i14 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i15 != 0) {
                        function5 = null;
                    }
                    if (i6 == 0) {
                    }
                    if (i8 != 0) {
                        z3 = false;
                    } else {
                        z3 = z2;
                    }
                    if ((i4 & 16) != 0) {
                        shapeM12888f = SnackbarDefaults.f20533a.m12888f(composerMo14944y, 6);
                        i5 &= -57345;
                    } else {
                        shapeM12888f = shape;
                    }
                    if ((i4 & 32) != 0) {
                        jM12885c = SnackbarDefaults.f20533a.m12885c(composerMo14944y, 6);
                        i5 &= -458753;
                    }
                    if ((i4 & 64) != 0) {
                        jM12886d = SnackbarDefaults.f20533a.m12886d(composerMo14944y, 6);
                        i5 &= -3670017;
                    } else {
                        jM12886d = j4;
                    }
                    if ((i4 & 128) != 0) {
                        jM12884b = SnackbarDefaults.f20533a.m12884b(composerMo14944y, 6);
                        i5 &= -29360129;
                    } else {
                        jM12884b = j5;
                    }
                    if ((i4 & 256) != 0) {
                        i5 &= -234881025;
                        jM12887e = SnackbarDefaults.f20533a.m12887e(composerMo14944y, 6);
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1235788955, i5, -1, "androidx.compose.material3.Snackbar (Snackbar.kt:113)");
                }
                final boolean z111115 = z3;
                final Function2 function1111111117 = function5;
                final Function2 function1111111118 = function7;
                final long j111111116 = jM12884b;
                final long j111111117 = jM12887e;
                Function2 function1111111119 = function7;
                boolean z111116 = z3;
                int i1111117 = (i5 & 14) | 12779520;
                int i1111118 = i5 >> 9;
                SurfaceKt.m12940a(modifier2, shapeM12888f, jM12885c, jM12886d, 0.0f, SnackbarTokens.f24183a.m14618d(), null, ComposableLambdaKt.m16516e(-1829663446, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12922b(Composer composer2, int i1111119) {
                        if ((i1111119 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1829663446, i1111119, -1, "androidx.compose.material3.Snackbar.<anonymous> (Snackbar.kt:121)");
                        }
                        SnackbarTokens snackbarTokens = SnackbarTokens.f24183a;
                        TextStyle textStyleM13460c = TypographyKt.m13460c(snackbarTokens.m14623i(), composer2, 6);
                        final TextStyle textStyleM13460c2 = TypographyKt.m13460c(snackbarTokens.m14616b(), composer2, 6);
                        ProvidedValue providedValueM15383d = TextKt.m13182f().m15383d(textStyleM13460c);
                        final boolean z111117 = z111115;
                        final Function2 function11111111110 = function1111111117;
                        final Function2 function11111111111 = function4;
                        final Function2 function11111111112 = function1111111118;
                        final long j111111118 = j111111116;
                        final long j111111119 = j111111117;
                        CompositionLocalKt.m15169b(providedValueM15383d, ComposableLambdaKt.m16516e(835891690, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$1.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12923b(Composer composer3, int i20) {
                                if ((i20 & 3) == 2 && composer3.mo14921b()) {
                                    composer3.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(835891690, i20, -1, "androidx.compose.material3.Snackbar.<anonymous>.<anonymous> (Snackbar.kt:124)");
                                }
                                if (!z111117 || function11111111110 == null) {
                                    composer3.mo14936q(-810701708);
                                    SnackbarKt.m12911b(function11111111111, function11111111110, function11111111112, textStyleM13460c2, j111111118, j111111119, composer3, 0);
                                    composer3.mo14933n();
                                } else {
                                    composer3.mo14936q(-810715387);
                                    SnackbarKt.m12910a(function11111111111, function11111111110, function11111111112, textStyleM13460c2, j111111118, j111111119, composer3, 0);
                                    composer3.mo14933n();
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m12923b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composer2, 54), composer2, ProvidedValue.f24868i | 48);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m12922b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, (i1111118 & 7168) | i1111117 | (i1111118 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i1111118 & 896), 80);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                function8 = function1111111119;
                modifier3 = modifier2;
                shape2 = shapeM12888f;
                z4 = z111116;
                j7 = jM12886d;
                j8 = jM12887e;
                j9 = jM12884b;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i14 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i15 != 0) {
                        function5 = null;
                    }
                    if (i6 == 0) {
                    }
                    if (i8 != 0) {
                        z3 = false;
                    } else {
                        z3 = z2;
                    }
                    if ((i4 & 16) != 0) {
                        shapeM12888f = SnackbarDefaults.f20533a.m12888f(composerMo14944y, 6);
                        i5 &= -57345;
                    } else {
                        shapeM12888f = shape;
                    }
                    if ((i4 & 32) != 0) {
                        jM12885c = SnackbarDefaults.f20533a.m12885c(composerMo14944y, 6);
                        i5 &= -458753;
                    }
                    if ((i4 & 64) != 0) {
                        jM12886d = SnackbarDefaults.f20533a.m12886d(composerMo14944y, 6);
                        i5 &= -3670017;
                    } else {
                        jM12886d = j4;
                    }
                    if ((i4 & 128) != 0) {
                        jM12884b = SnackbarDefaults.f20533a.m12884b(composerMo14944y, 6);
                        i5 &= -29360129;
                    } else {
                        jM12884b = j5;
                    }
                    if ((i4 & 256) != 0) {
                        i5 &= -234881025;
                        jM12887e = SnackbarDefaults.f20533a.m12887e(composerMo14944y, 6);
                    }
                } else {
                    if (i14 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i15 != 0) {
                        function5 = null;
                    }
                    if (i6 == 0) {
                    }
                    if (i8 != 0) {
                        z3 = false;
                    } else {
                        z3 = z2;
                    }
                    if ((i4 & 16) != 0) {
                        shapeM12888f = SnackbarDefaults.f20533a.m12888f(composerMo14944y, 6);
                        i5 &= -57345;
                    } else {
                        shapeM12888f = shape;
                    }
                    if ((i4 & 32) != 0) {
                        jM12885c = SnackbarDefaults.f20533a.m12885c(composerMo14944y, 6);
                        i5 &= -458753;
                    }
                    if ((i4 & 64) != 0) {
                        jM12886d = SnackbarDefaults.f20533a.m12886d(composerMo14944y, 6);
                        i5 &= -3670017;
                    } else {
                        jM12886d = j4;
                    }
                    if ((i4 & 128) != 0) {
                        jM12884b = SnackbarDefaults.f20533a.m12884b(composerMo14944y, 6);
                        i5 &= -29360129;
                    } else {
                        jM12884b = j5;
                    }
                    if ((i4 & 256) != 0) {
                        i5 &= -234881025;
                        jM12887e = SnackbarDefaults.f20533a.m12887e(composerMo14944y, 6);
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1235788955, i5, -1, "androidx.compose.material3.Snackbar (Snackbar.kt:113)");
                }
                final boolean z111117 = z3;
                final Function2 function11111111110 = function5;
                final Function2 function11111111111 = function7;
                final long j111111118 = jM12884b;
                final long j111111119 = jM12887e;
                Function2 function11111111112 = function7;
                boolean z111118 = z3;
                int i1111119 = (i5 & 14) | 12779520;
                int i11111110 = i5 >> 9;
                SurfaceKt.m12940a(modifier2, shapeM12888f, jM12885c, jM12886d, 0.0f, SnackbarTokens.f24183a.m14618d(), null, ComposableLambdaKt.m16516e(-1829663446, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12922b(Composer composer2, int i11111111) {
                        if ((i11111111 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1829663446, i11111111, -1, "androidx.compose.material3.Snackbar.<anonymous> (Snackbar.kt:121)");
                        }
                        SnackbarTokens snackbarTokens = SnackbarTokens.f24183a;
                        TextStyle textStyleM13460c = TypographyKt.m13460c(snackbarTokens.m14623i(), composer2, 6);
                        final TextStyle textStyleM13460c2 = TypographyKt.m13460c(snackbarTokens.m14616b(), composer2, 6);
                        ProvidedValue providedValueM15383d = TextKt.m13182f().m15383d(textStyleM13460c);
                        final boolean z111119 = z111117;
                        final Function2 function11111111113 = function11111111110;
                        final Function2 function11111111114 = function4;
                        final Function2 function11111111115 = function11111111111;
                        final long j1111111110 = j111111118;
                        final long j1111111111 = j111111119;
                        CompositionLocalKt.m15169b(providedValueM15383d, ComposableLambdaKt.m16516e(835891690, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$1.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12923b(Composer composer3, int i20) {
                                if ((i20 & 3) == 2 && composer3.mo14921b()) {
                                    composer3.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(835891690, i20, -1, "androidx.compose.material3.Snackbar.<anonymous>.<anonymous> (Snackbar.kt:124)");
                                }
                                if (!z111119 || function11111111113 == null) {
                                    composer3.mo14936q(-810701708);
                                    SnackbarKt.m12911b(function11111111114, function11111111113, function11111111115, textStyleM13460c2, j1111111110, j1111111111, composer3, 0);
                                    composer3.mo14933n();
                                } else {
                                    composer3.mo14936q(-810715387);
                                    SnackbarKt.m12910a(function11111111114, function11111111113, function11111111115, textStyleM13460c2, j1111111110, j1111111111, composer3, 0);
                                    composer3.mo14933n();
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m12923b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composer2, 54), composer2, ProvidedValue.f24868i | 48);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m12922b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, (i11111110 & 7168) | i1111119 | (i11111110 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i11111110 & 896), 80);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                function8 = function11111111112;
                modifier3 = modifier2;
                shape2 = shapeM12888f;
                z4 = z111118;
                j7 = jM12886d;
                j8 = jM12887e;
                j9 = jM12884b;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier17 = modifier3;
                final Function2 function11111111113 = function5;
                final long j1111111110 = jM12885c;
                final long j1111111111 = j8;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12924b(Composer composer2, int i11111111) {
                        SnackbarKt.m12912c(modifier17, function11111111113, function8, z4, shape2, j1111111110, j7, j9, j1111111111, function4, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m12924b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 3072;
        if ((i3 & 24576) != 0) {
            i5 |= ((i4 & 16) == 0 || !composerMo14944y.mo14935p(shape)) ? Segment.SIZE : Http2.INITIAL_MAX_FRAME_SIZE;
        }
        if ((196608 & i3) == 0) {
            if ((i4 & 32) == 0) {
                jM12885c = j3;
                if (composerMo14944y.mo14941v(jM12885c)) {
                }
                i5 |= i16;
            } else {
                jM12885c = j3;
            }
            i5 |= i16;
        } else {
            jM12885c = j3;
        }
        if ((i3 & 1572864) != 0) {
            if ((i4 & 64) == 0) {
                i13 = 524288;
            } else {
                i13 = 524288;
            }
            i5 |= i13;
        }
        if ((i3 & 12582912) != 0) {
            if ((i4 & 128) == 0) {
                i12 = 4194304;
            } else {
                i12 = 4194304;
            }
            i5 |= i12;
        }
        if ((100663296 & i3) == 0) {
            jM12887e = j6;
            if ((i4 & 256) == 0) {
                i11 = 33554432;
            } else {
                i11 = 33554432;
            }
            i5 |= i11;
        } else {
            jM12887e = j6;
        }
        if ((i4 & 512) != 0) {
            if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                if (composerMo14944y.mo14911N(function4)) {
                    i10 = DriveFile.MODE_WRITE_ONLY;
                } else {
                    i10 = DriveFile.MODE_READ_ONLY;
                }
                i5 |= i10;
            }
            if ((i5 & 306783379) == 306783378) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i14 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i15 != 0) {
                        function5 = null;
                    }
                    if (i6 == 0) {
                    }
                    if (i8 != 0) {
                        z3 = false;
                    } else {
                        z3 = z2;
                    }
                    if ((i4 & 16) != 0) {
                        shapeM12888f = SnackbarDefaults.f20533a.m12888f(composerMo14944y, 6);
                        i5 &= -57345;
                    } else {
                        shapeM12888f = shape;
                    }
                    if ((i4 & 32) != 0) {
                        jM12885c = SnackbarDefaults.f20533a.m12885c(composerMo14944y, 6);
                        i5 &= -458753;
                    }
                    if ((i4 & 64) != 0) {
                        jM12886d = SnackbarDefaults.f20533a.m12886d(composerMo14944y, 6);
                        i5 &= -3670017;
                    } else {
                        jM12886d = j4;
                    }
                    if ((i4 & 128) != 0) {
                        jM12884b = SnackbarDefaults.f20533a.m12884b(composerMo14944y, 6);
                        i5 &= -29360129;
                    } else {
                        jM12884b = j5;
                    }
                    if ((i4 & 256) != 0) {
                        i5 &= -234881025;
                        jM12887e = SnackbarDefaults.f20533a.m12887e(composerMo14944y, 6);
                    }
                } else {
                    if (i14 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i15 != 0) {
                        function5 = null;
                    }
                    if (i6 == 0) {
                    }
                    if (i8 != 0) {
                        z3 = false;
                    } else {
                        z3 = z2;
                    }
                    if ((i4 & 16) != 0) {
                        shapeM12888f = SnackbarDefaults.f20533a.m12888f(composerMo14944y, 6);
                        i5 &= -57345;
                    } else {
                        shapeM12888f = shape;
                    }
                    if ((i4 & 32) != 0) {
                        jM12885c = SnackbarDefaults.f20533a.m12885c(composerMo14944y, 6);
                        i5 &= -458753;
                    }
                    if ((i4 & 64) != 0) {
                        jM12886d = SnackbarDefaults.f20533a.m12886d(composerMo14944y, 6);
                        i5 &= -3670017;
                    } else {
                        jM12886d = j4;
                    }
                    if ((i4 & 128) != 0) {
                        jM12884b = SnackbarDefaults.f20533a.m12884b(composerMo14944y, 6);
                        i5 &= -29360129;
                    } else {
                        jM12884b = j5;
                    }
                    if ((i4 & 256) != 0) {
                        i5 &= -234881025;
                        jM12887e = SnackbarDefaults.f20533a.m12887e(composerMo14944y, 6);
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1235788955, i5, -1, "androidx.compose.material3.Snackbar (Snackbar.kt:113)");
                }
                final boolean z111119 = z3;
                final Function2 function11111111114 = function5;
                final Function2 function11111111115 = function7;
                final long j1111111112 = jM12884b;
                final long j1111111113 = jM12887e;
                Function2 function11111111116 = function7;
                boolean z1111110 = z3;
                int i11111111 = (i5 & 14) | 12779520;
                int i11111112 = i5 >> 9;
                SurfaceKt.m12940a(modifier2, shapeM12888f, jM12885c, jM12886d, 0.0f, SnackbarTokens.f24183a.m14618d(), null, ComposableLambdaKt.m16516e(-1829663446, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12922b(Composer composer2, int i11111113) {
                        if ((i11111113 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1829663446, i11111113, -1, "androidx.compose.material3.Snackbar.<anonymous> (Snackbar.kt:121)");
                        }
                        SnackbarTokens snackbarTokens = SnackbarTokens.f24183a;
                        TextStyle textStyleM13460c = TypographyKt.m13460c(snackbarTokens.m14623i(), composer2, 6);
                        final TextStyle textStyleM13460c2 = TypographyKt.m13460c(snackbarTokens.m14616b(), composer2, 6);
                        ProvidedValue providedValueM15383d = TextKt.m13182f().m15383d(textStyleM13460c);
                        final boolean z1111111 = z111119;
                        final Function2 function11111111117 = function11111111114;
                        final Function2 function11111111118 = function4;
                        final Function2 function11111111119 = function11111111115;
                        final long j1111111114 = j1111111112;
                        final long j1111111115 = j1111111113;
                        CompositionLocalKt.m15169b(providedValueM15383d, ComposableLambdaKt.m16516e(835891690, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$1.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12923b(Composer composer3, int i20) {
                                if ((i20 & 3) == 2 && composer3.mo14921b()) {
                                    composer3.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(835891690, i20, -1, "androidx.compose.material3.Snackbar.<anonymous>.<anonymous> (Snackbar.kt:124)");
                                }
                                if (!z1111111 || function11111111117 == null) {
                                    composer3.mo14936q(-810701708);
                                    SnackbarKt.m12911b(function11111111118, function11111111117, function11111111119, textStyleM13460c2, j1111111114, j1111111115, composer3, 0);
                                    composer3.mo14933n();
                                } else {
                                    composer3.mo14936q(-810715387);
                                    SnackbarKt.m12910a(function11111111118, function11111111117, function11111111119, textStyleM13460c2, j1111111114, j1111111115, composer3, 0);
                                    composer3.mo14933n();
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m12923b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composer2, 54), composer2, ProvidedValue.f24868i | 48);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m12922b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, (i11111112 & 7168) | i11111111 | (i11111112 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i11111112 & 896), 80);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                function8 = function11111111116;
                modifier3 = modifier2;
                shape2 = shapeM12888f;
                z4 = z1111110;
                j7 = jM12886d;
                j8 = jM12887e;
                j9 = jM12884b;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i14 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i15 != 0) {
                        function5 = null;
                    }
                    if (i6 == 0) {
                    }
                    if (i8 != 0) {
                        z3 = false;
                    } else {
                        z3 = z2;
                    }
                    if ((i4 & 16) != 0) {
                        shapeM12888f = SnackbarDefaults.f20533a.m12888f(composerMo14944y, 6);
                        i5 &= -57345;
                    } else {
                        shapeM12888f = shape;
                    }
                    if ((i4 & 32) != 0) {
                        jM12885c = SnackbarDefaults.f20533a.m12885c(composerMo14944y, 6);
                        i5 &= -458753;
                    }
                    if ((i4 & 64) != 0) {
                        jM12886d = SnackbarDefaults.f20533a.m12886d(composerMo14944y, 6);
                        i5 &= -3670017;
                    } else {
                        jM12886d = j4;
                    }
                    if ((i4 & 128) != 0) {
                        jM12884b = SnackbarDefaults.f20533a.m12884b(composerMo14944y, 6);
                        i5 &= -29360129;
                    } else {
                        jM12884b = j5;
                    }
                    if ((i4 & 256) != 0) {
                        i5 &= -234881025;
                        jM12887e = SnackbarDefaults.f20533a.m12887e(composerMo14944y, 6);
                    }
                } else {
                    if (i14 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i15 != 0) {
                        function5 = null;
                    }
                    if (i6 == 0) {
                    }
                    if (i8 != 0) {
                        z3 = false;
                    } else {
                        z3 = z2;
                    }
                    if ((i4 & 16) != 0) {
                        shapeM12888f = SnackbarDefaults.f20533a.m12888f(composerMo14944y, 6);
                        i5 &= -57345;
                    } else {
                        shapeM12888f = shape;
                    }
                    if ((i4 & 32) != 0) {
                        jM12885c = SnackbarDefaults.f20533a.m12885c(composerMo14944y, 6);
                        i5 &= -458753;
                    }
                    if ((i4 & 64) != 0) {
                        jM12886d = SnackbarDefaults.f20533a.m12886d(composerMo14944y, 6);
                        i5 &= -3670017;
                    } else {
                        jM12886d = j4;
                    }
                    if ((i4 & 128) != 0) {
                        jM12884b = SnackbarDefaults.f20533a.m12884b(composerMo14944y, 6);
                        i5 &= -29360129;
                    } else {
                        jM12884b = j5;
                    }
                    if ((i4 & 256) != 0) {
                        i5 &= -234881025;
                        jM12887e = SnackbarDefaults.f20533a.m12887e(composerMo14944y, 6);
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1235788955, i5, -1, "androidx.compose.material3.Snackbar (Snackbar.kt:113)");
                }
                final boolean z1111111 = z3;
                final Function2 function11111111117 = function5;
                final Function2 function11111111118 = function7;
                final long j1111111114 = jM12884b;
                final long j1111111115 = jM12887e;
                Function2 function11111111119 = function7;
                boolean z1111112 = z3;
                int i11111113 = (i5 & 14) | 12779520;
                int i11111114 = i5 >> 9;
                SurfaceKt.m12940a(modifier2, shapeM12888f, jM12885c, jM12886d, 0.0f, SnackbarTokens.f24183a.m14618d(), null, ComposableLambdaKt.m16516e(-1829663446, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12922b(Composer composer2, int i11111115) {
                        if ((i11111115 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1829663446, i11111115, -1, "androidx.compose.material3.Snackbar.<anonymous> (Snackbar.kt:121)");
                        }
                        SnackbarTokens snackbarTokens = SnackbarTokens.f24183a;
                        TextStyle textStyleM13460c = TypographyKt.m13460c(snackbarTokens.m14623i(), composer2, 6);
                        final TextStyle textStyleM13460c2 = TypographyKt.m13460c(snackbarTokens.m14616b(), composer2, 6);
                        ProvidedValue providedValueM15383d = TextKt.m13182f().m15383d(textStyleM13460c);
                        final boolean z1111113 = z1111111;
                        final Function2 function111111111110 = function11111111117;
                        final Function2 function111111111111 = function4;
                        final Function2 function111111111112 = function11111111118;
                        final long j1111111116 = j1111111114;
                        final long j1111111117 = j1111111115;
                        CompositionLocalKt.m15169b(providedValueM15383d, ComposableLambdaKt.m16516e(835891690, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$1.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12923b(Composer composer3, int i20) {
                                if ((i20 & 3) == 2 && composer3.mo14921b()) {
                                    composer3.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(835891690, i20, -1, "androidx.compose.material3.Snackbar.<anonymous>.<anonymous> (Snackbar.kt:124)");
                                }
                                if (!z1111113 || function111111111110 == null) {
                                    composer3.mo14936q(-810701708);
                                    SnackbarKt.m12911b(function111111111111, function111111111110, function111111111112, textStyleM13460c2, j1111111116, j1111111117, composer3, 0);
                                    composer3.mo14933n();
                                } else {
                                    composer3.mo14936q(-810715387);
                                    SnackbarKt.m12910a(function111111111111, function111111111110, function111111111112, textStyleM13460c2, j1111111116, j1111111117, composer3, 0);
                                    composer3.mo14933n();
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m12923b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composer2, 54), composer2, ProvidedValue.f24868i | 48);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m12922b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, (i11111114 & 7168) | i11111113 | (i11111114 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i11111114 & 896), 80);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                function8 = function11111111119;
                modifier3 = modifier2;
                shape2 = shapeM12888f;
                z4 = z1111112;
                j7 = jM12886d;
                j8 = jM12887e;
                j9 = jM12884b;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier18 = modifier3;
                final Function2 function111111111110 = function5;
                final long j1111111116 = jM12885c;
                final long j1111111117 = j8;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12924b(Composer composer2, int i11111115) {
                        SnackbarKt.m12912c(modifier18, function111111111110, function8, z4, shape2, j1111111116, j7, j9, j1111111117, function4, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m12924b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= DriveFile.MODE_READ_WRITE;
        if ((i5 & 306783379) == 306783378) {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i14 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if (i15 != 0) {
                    function5 = null;
                }
                if (i6 == 0) {
                }
                if (i8 != 0) {
                    z3 = false;
                } else {
                    z3 = z2;
                }
                if ((i4 & 16) != 0) {
                    shapeM12888f = SnackbarDefaults.f20533a.m12888f(composerMo14944y, 6);
                    i5 &= -57345;
                } else {
                    shapeM12888f = shape;
                }
                if ((i4 & 32) != 0) {
                    jM12885c = SnackbarDefaults.f20533a.m12885c(composerMo14944y, 6);
                    i5 &= -458753;
                }
                if ((i4 & 64) != 0) {
                    jM12886d = SnackbarDefaults.f20533a.m12886d(composerMo14944y, 6);
                    i5 &= -3670017;
                } else {
                    jM12886d = j4;
                }
                if ((i4 & 128) != 0) {
                    jM12884b = SnackbarDefaults.f20533a.m12884b(composerMo14944y, 6);
                    i5 &= -29360129;
                } else {
                    jM12884b = j5;
                }
                if ((i4 & 256) != 0) {
                    i5 &= -234881025;
                    jM12887e = SnackbarDefaults.f20533a.m12887e(composerMo14944y, 6);
                }
            } else {
                if (i14 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if (i15 != 0) {
                    function5 = null;
                }
                if (i6 == 0) {
                }
                if (i8 != 0) {
                    z3 = false;
                } else {
                    z3 = z2;
                }
                if ((i4 & 16) != 0) {
                    shapeM12888f = SnackbarDefaults.f20533a.m12888f(composerMo14944y, 6);
                    i5 &= -57345;
                } else {
                    shapeM12888f = shape;
                }
                if ((i4 & 32) != 0) {
                    jM12885c = SnackbarDefaults.f20533a.m12885c(composerMo14944y, 6);
                    i5 &= -458753;
                }
                if ((i4 & 64) != 0) {
                    jM12886d = SnackbarDefaults.f20533a.m12886d(composerMo14944y, 6);
                    i5 &= -3670017;
                } else {
                    jM12886d = j4;
                }
                if ((i4 & 128) != 0) {
                    jM12884b = SnackbarDefaults.f20533a.m12884b(composerMo14944y, 6);
                    i5 &= -29360129;
                } else {
                    jM12884b = j5;
                }
                if ((i4 & 256) != 0) {
                    i5 &= -234881025;
                    jM12887e = SnackbarDefaults.f20533a.m12887e(composerMo14944y, 6);
                }
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-1235788955, i5, -1, "androidx.compose.material3.Snackbar (Snackbar.kt:113)");
            }
            final boolean z1111113 = z3;
            final Function2 function111111111111 = function5;
            final Function2 function111111111112 = function7;
            final long j1111111118 = jM12884b;
            final long j1111111119 = jM12887e;
            Function2 function111111111113 = function7;
            boolean z1111114 = z3;
            int i11111115 = (i5 & 14) | 12779520;
            int i11111116 = i5 >> 9;
            SurfaceKt.m12940a(modifier2, shapeM12888f, jM12885c, jM12886d, 0.0f, SnackbarTokens.f24183a.m14618d(), null, ComposableLambdaKt.m16516e(-1829663446, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m12922b(Composer composer2, int i11111117) {
                    if ((i11111117 & 3) == 2 && composer2.mo14921b()) {
                        composer2.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1829663446, i11111117, -1, "androidx.compose.material3.Snackbar.<anonymous> (Snackbar.kt:121)");
                    }
                    SnackbarTokens snackbarTokens = SnackbarTokens.f24183a;
                    TextStyle textStyleM13460c = TypographyKt.m13460c(snackbarTokens.m14623i(), composer2, 6);
                    final TextStyle textStyleM13460c2 = TypographyKt.m13460c(snackbarTokens.m14616b(), composer2, 6);
                    ProvidedValue providedValueM15383d = TextKt.m13182f().m15383d(textStyleM13460c);
                    final boolean z1111115 = z1111113;
                    final Function2 function111111111114 = function111111111111;
                    final Function2 function111111111115 = function4;
                    final Function2 function111111111116 = function111111111112;
                    final long j11111111110 = j1111111118;
                    final long j11111111111 = j1111111119;
                    CompositionLocalKt.m15169b(providedValueM15383d, ComposableLambdaKt.m16516e(835891690, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$1.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12923b(Composer composer3, int i20) {
                            if ((i20 & 3) == 2 && composer3.mo14921b()) {
                                composer3.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(835891690, i20, -1, "androidx.compose.material3.Snackbar.<anonymous>.<anonymous> (Snackbar.kt:124)");
                            }
                            if (!z1111115 || function111111111114 == null) {
                                composer3.mo14936q(-810701708);
                                SnackbarKt.m12911b(function111111111115, function111111111114, function111111111116, textStyleM13460c2, j11111111110, j11111111111, composer3, 0);
                                composer3.mo14933n();
                            } else {
                                composer3.mo14936q(-810715387);
                                SnackbarKt.m12910a(function111111111115, function111111111114, function111111111116, textStyleM13460c2, j11111111110, j11111111111, composer3, 0);
                                composer3.mo14933n();
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12923b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composer2, 54), composer2, ProvidedValue.f24868i | 48);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m12922b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54), composerMo14944y, (i11111116 & 7168) | i11111115 | (i11111116 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i11111116 & 896), 80);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            function8 = function111111111113;
            modifier3 = modifier2;
            shape2 = shapeM12888f;
            z4 = z1111114;
            j7 = jM12886d;
            j8 = jM12887e;
            j9 = jM12884b;
        } else {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i14 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if (i15 != 0) {
                    function5 = null;
                }
                if (i6 == 0) {
                }
                if (i8 != 0) {
                    z3 = false;
                } else {
                    z3 = z2;
                }
                if ((i4 & 16) != 0) {
                    shapeM12888f = SnackbarDefaults.f20533a.m12888f(composerMo14944y, 6);
                    i5 &= -57345;
                } else {
                    shapeM12888f = shape;
                }
                if ((i4 & 32) != 0) {
                    jM12885c = SnackbarDefaults.f20533a.m12885c(composerMo14944y, 6);
                    i5 &= -458753;
                }
                if ((i4 & 64) != 0) {
                    jM12886d = SnackbarDefaults.f20533a.m12886d(composerMo14944y, 6);
                    i5 &= -3670017;
                } else {
                    jM12886d = j4;
                }
                if ((i4 & 128) != 0) {
                    jM12884b = SnackbarDefaults.f20533a.m12884b(composerMo14944y, 6);
                    i5 &= -29360129;
                } else {
                    jM12884b = j5;
                }
                if ((i4 & 256) != 0) {
                    i5 &= -234881025;
                    jM12887e = SnackbarDefaults.f20533a.m12887e(composerMo14944y, 6);
                }
            } else {
                if (i14 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if (i15 != 0) {
                    function5 = null;
                }
                if (i6 == 0) {
                }
                if (i8 != 0) {
                    z3 = false;
                } else {
                    z3 = z2;
                }
                if ((i4 & 16) != 0) {
                    shapeM12888f = SnackbarDefaults.f20533a.m12888f(composerMo14944y, 6);
                    i5 &= -57345;
                } else {
                    shapeM12888f = shape;
                }
                if ((i4 & 32) != 0) {
                    jM12885c = SnackbarDefaults.f20533a.m12885c(composerMo14944y, 6);
                    i5 &= -458753;
                }
                if ((i4 & 64) != 0) {
                    jM12886d = SnackbarDefaults.f20533a.m12886d(composerMo14944y, 6);
                    i5 &= -3670017;
                } else {
                    jM12886d = j4;
                }
                if ((i4 & 128) != 0) {
                    jM12884b = SnackbarDefaults.f20533a.m12884b(composerMo14944y, 6);
                    i5 &= -29360129;
                } else {
                    jM12884b = j5;
                }
                if ((i4 & 256) != 0) {
                    i5 &= -234881025;
                    jM12887e = SnackbarDefaults.f20533a.m12887e(composerMo14944y, 6);
                }
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-1235788955, i5, -1, "androidx.compose.material3.Snackbar (Snackbar.kt:113)");
            }
            final boolean z1111115 = z3;
            final Function2 function111111111114 = function5;
            final Function2 function111111111115 = function7;
            final long j11111111110 = jM12884b;
            final long j11111111111 = jM12887e;
            Function2 function111111111116 = function7;
            boolean z1111116 = z3;
            int i11111117 = (i5 & 14) | 12779520;
            int i11111118 = i5 >> 9;
            SurfaceKt.m12940a(modifier2, shapeM12888f, jM12885c, jM12886d, 0.0f, SnackbarTokens.f24183a.m14618d(), null, ComposableLambdaKt.m16516e(-1829663446, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m12922b(Composer composer2, int i11111119) {
                    if ((i11111119 & 3) == 2 && composer2.mo14921b()) {
                        composer2.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1829663446, i11111119, -1, "androidx.compose.material3.Snackbar.<anonymous> (Snackbar.kt:121)");
                    }
                    SnackbarTokens snackbarTokens = SnackbarTokens.f24183a;
                    TextStyle textStyleM13460c = TypographyKt.m13460c(snackbarTokens.m14623i(), composer2, 6);
                    final TextStyle textStyleM13460c2 = TypographyKt.m13460c(snackbarTokens.m14616b(), composer2, 6);
                    ProvidedValue providedValueM15383d = TextKt.m13182f().m15383d(textStyleM13460c);
                    final boolean z1111117 = z1111115;
                    final Function2 function111111111117 = function111111111114;
                    final Function2 function111111111118 = function4;
                    final Function2 function111111111119 = function111111111115;
                    final long j11111111112 = j11111111110;
                    final long j11111111113 = j11111111111;
                    CompositionLocalKt.m15169b(providedValueM15383d, ComposableLambdaKt.m16516e(835891690, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$1.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12923b(Composer composer3, int i20) {
                            if ((i20 & 3) == 2 && composer3.mo14921b()) {
                                composer3.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(835891690, i20, -1, "androidx.compose.material3.Snackbar.<anonymous>.<anonymous> (Snackbar.kt:124)");
                            }
                            if (!z1111117 || function111111111117 == null) {
                                composer3.mo14936q(-810701708);
                                SnackbarKt.m12911b(function111111111118, function111111111117, function111111111119, textStyleM13460c2, j11111111112, j11111111113, composer3, 0);
                                composer3.mo14933n();
                            } else {
                                composer3.mo14936q(-810715387);
                                SnackbarKt.m12910a(function111111111118, function111111111117, function111111111119, textStyleM13460c2, j11111111112, j11111111113, composer3, 0);
                                composer3.mo14933n();
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12923b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composer2, 54), composer2, ProvidedValue.f24868i | 48);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m12922b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54), composerMo14944y, (i11111118 & 7168) | i11111117 | (i11111118 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i11111118 & 896), 80);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            function8 = function111111111116;
            modifier3 = modifier2;
            shape2 = shapeM12888f;
            z4 = z1111116;
            j7 = jM12886d;
            j8 = jM12887e;
            j9 = jM12884b;
        }
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            final Modifier modifier19 = modifier3;
            final Function2 function111111111117 = function5;
            final long j11111111112 = jM12885c;
            final long j11111111113 = j8;
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m12924b(Composer composer2, int i11111119) {
                    SnackbarKt.m12912c(modifier19, function111111111117, function8, z4, shape2, j11111111112, j7, j9, j11111111113, function4, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m12924b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0107  */
    /* JADX WARN: Code duplicated, block: B:104:0x011f  */
    /* JADX WARN: Code duplicated, block: B:106:0x0135  */
    /* JADX WARN: Code duplicated, block: B:128:0x016e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:129:0x0170  */
    /* JADX WARN: Code duplicated, block: B:130:0x0173  */
    /* JADX WARN: Code duplicated, block: B:132:0x0176  */
    /* JADX WARN: Code duplicated, block: B:133:0x0178  */
    /* JADX WARN: Code duplicated, block: B:136:0x017e  */
    /* JADX WARN: Code duplicated, block: B:137:0x0187  */
    /* JADX WARN: Code duplicated, block: B:140:0x018c  */
    /* JADX WARN: Code duplicated, block: B:141:0x0195  */
    /* JADX WARN: Code duplicated, block: B:144:0x019a  */
    /* JADX WARN: Code duplicated, block: B:145:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:148:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:149:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:152:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:153:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:156:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:157:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:160:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:163:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:164:0x0212  */
    /* JADX WARN: Code duplicated, block: B:167:0x022b  */
    /* JADX WARN: Code duplicated, block: B:168:0x023d  */
    /* JADX WARN: Code duplicated, block: B:171:0x0292  */
    /* JADX WARN: Code duplicated, block: B:175:0x02a0  */
    /* JADX WARN: Code duplicated, block: B:177:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0045  */
    /* JADX WARN: Code duplicated, block: B:28:0x004a  */
    /* JADX WARN: Code duplicated, block: B:30:0x004e  */
    /* JADX WARN: Code duplicated, block: B:32:0x0056  */
    /* JADX WARN: Code duplicated, block: B:33:0x0059  */
    /* JADX WARN: Code duplicated, block: B:37:0x0060  */
    /* JADX WARN: Code duplicated, block: B:39:0x0064  */
    /* JADX WARN: Code duplicated, block: B:41:0x006c  */
    /* JADX WARN: Code duplicated, block: B:42:0x006f  */
    /* JADX WARN: Code duplicated, block: B:45:0x0075  */
    /* JADX WARN: Code duplicated, block: B:48:0x007b  */
    /* JADX WARN: Code duplicated, block: B:50:0x007f  */
    /* JADX WARN: Code duplicated, block: B:52:0x0087  */
    /* JADX WARN: Code duplicated, block: B:53:0x008a  */
    /* JADX WARN: Code duplicated, block: B:56:0x0090  */
    /* JADX WARN: Code duplicated, block: B:59:0x0097  */
    /* JADX WARN: Code duplicated, block: B:61:0x009b  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:64:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:67:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:70:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:72:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:75:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:77:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:80:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:82:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:85:0x00de  */
    /* JADX WARN: Code duplicated, block: B:87:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:90:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:92:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:95:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:97:0x00fc  */
    /* JADX INFO: renamed from: d */
    public static final void m12913d(final SnackbarData snackbarData, Modifier modifier, boolean z2, Shape shape, long j3, long j4, long j5, long j6, long j7, Composer composer, final int i3, final int i4) {
        int i5;
        Modifier modifier2;
        int i6;
        boolean z3;
        int i7;
        Shape shape2;
        long j8;
        long j9;
        Modifier modifier3;
        boolean z4;
        Shape shapeM12888f;
        long jM12885c;
        long jM12886d;
        final long jM12883a;
        long jM12884b;
        long jM12887e;
        long j10;
        final String actionLabel;
        final SnackbarData snackbarData2;
        ComposableLambda composableLambdaM16516e;
        ComposableLambda composableLambdaM16516e2;
        long j11;
        final boolean z5;
        final Shape shape3;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        int i8;
        int i9;
        int i10;
        int i11;
        Composer composerMo14944y = composer.mo14944y(274621471);
        if ((i4 & 1) != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = (composerMo14944y.mo14935p(snackbarData) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        int i12 = i4 & 2;
        if (i12 == 0) {
            if ((i3 & 48) == 0) {
                modifier2 = modifier;
                i5 |= composerMo14944y.mo14935p(modifier2) ? 32 : 16;
            }
            i6 = i4 & 4;
            if (i6 != 0) {
                if ((i3 & 384) == 0) {
                    z3 = z2;
                    if (composerMo14944y.mo14938s(z3)) {
                        i7 = 256;
                    } else {
                        i7 = 128;
                    }
                    i5 |= i7;
                }
                if ((i3 & 3072) == 0) {
                    if ((i4 & 8) == 0) {
                        shape2 = shape;
                        int i13 = composerMo14944y.mo14935p(shape2) ? C13781a.f101803n : 1024;
                        i5 |= i13;
                    } else {
                        shape2 = shape;
                    }
                    i5 |= i13;
                } else {
                    shape2 = shape;
                }
                if ((i3 & 24576) == 0) {
                    if ((i4 & 16) == 0) {
                        j8 = j3;
                        if (composerMo14944y.mo14941v(j8)) {
                            i11 = Http2.INITIAL_MAX_FRAME_SIZE;
                        }
                        i5 |= i11;
                    } else {
                        j8 = j3;
                    }
                    i11 = Segment.SIZE;
                    i5 |= i11;
                } else {
                    j8 = j3;
                }
                if ((196608 & i3) == 0) {
                    if ((i4 & 32) == 0) {
                        j9 = j4;
                        int i14 = composerMo14944y.mo14941v(j9) ? 131072 : 65536;
                        i5 |= i14;
                    } else {
                        j9 = j4;
                    }
                    i5 |= i14;
                } else {
                    j9 = j4;
                }
                if ((1572864 & i3) != 0) {
                    if ((i4 & 64) == 0 || !composerMo14944y.mo14941v(j5)) {
                        i10 = 524288;
                    } else {
                        i10 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    }
                    i5 |= i10;
                }
                if ((i3 & 12582912) != 0) {
                    if ((i4 & 128) == 0 || !composerMo14944y.mo14941v(j6)) {
                        i9 = 4194304;
                    } else {
                        i9 = 8388608;
                    }
                    i5 |= i9;
                }
                if ((100663296 & i3) != 0) {
                    if ((i4 & 256) == 0 || !composerMo14944y.mo14941v(j7)) {
                        i8 = 33554432;
                    } else {
                        i8 = 67108864;
                    }
                    i5 |= i8;
                }
                if ((38347923 & i5) == 38347922 || !composerMo14944y.mo14921b()) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0 || composerMo14944y.mo14931l()) {
                        if (i12 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i6 != 0) {
                            z4 = false;
                        } else {
                            z4 = z3;
                        }
                        if ((i4 & 8) != 0) {
                            shapeM12888f = SnackbarDefaults.f20533a.m12888f(composerMo14944y, 6);
                            i5 &= -7169;
                        } else {
                            shapeM12888f = shape2;
                        }
                        if ((i4 & 16) != 0) {
                            jM12885c = SnackbarDefaults.f20533a.m12885c(composerMo14944y, 6);
                            i5 &= -57345;
                        } else {
                            jM12885c = j8;
                        }
                        if ((i4 & 32) != 0) {
                            jM12886d = SnackbarDefaults.f20533a.m12886d(composerMo14944y, 6);
                            i5 &= -458753;
                        } else {
                            jM12886d = j9;
                        }
                        if ((i4 & 64) != 0) {
                            jM12883a = SnackbarDefaults.f20533a.m12883a(composerMo14944y, 6);
                            i5 &= -3670017;
                        } else {
                            jM12883a = j5;
                        }
                        if ((i4 & 128) != 0) {
                            jM12884b = SnackbarDefaults.f20533a.m12884b(composerMo14944y, 6);
                            i5 &= -29360129;
                        } else {
                            jM12884b = j6;
                        }
                        if ((i4 & 256) != 0) {
                            i5 &= -234881025;
                            j10 = jM12884b;
                            jM12887e = SnackbarDefaults.f20533a.m12887e(composerMo14944y, 6);
                        } else {
                            jM12887e = j7;
                            j10 = jM12884b;
                        }
                    } else {
                        composerMo14944y.mo14930k();
                        if ((i4 & 8) != 0) {
                            i5 &= -7169;
                        }
                        if ((i4 & 16) != 0) {
                            i5 &= -57345;
                        }
                        if ((i4 & 32) != 0) {
                            i5 &= -458753;
                        }
                        if ((i4 & 64) != 0) {
                            i5 &= -3670017;
                        }
                        if ((i4 & 128) != 0) {
                            i5 &= -29360129;
                        }
                        if ((i4 & 256) != 0) {
                            i5 &= -234881025;
                        }
                        j10 = j6;
                        jM12887e = j7;
                        modifier3 = modifier2;
                        z4 = z3;
                        shapeM12888f = shape2;
                        jM12885c = j8;
                        jM12886d = j9;
                        jM12883a = j5;
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(274621471, i5, -1, "androidx.compose.material3.Snackbar (Snackbar.kt:211)");
                    }
                    actionLabel = snackbarData.getVisuals().getActionLabel();
                    composerMo14944y.mo14936q(1561344786);
                    if (actionLabel != null) {
                        snackbarData2 = snackbarData;
                        composableLambdaM16516e = ComposableLambdaKt.m16516e(-1378313599, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$actionComposable$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12927b(Composer composer2, int i15) {
                                if ((i15 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1378313599, i15, -1, "androidx.compose.material3.Snackbar.<anonymous> (Snackbar.kt:216)");
                                }
                                ButtonColors buttonColorsM10967z = ButtonDefaults.f16358a.m10967z(0L, jM12883a, 0L, 0L, composer2, 24576, 13);
                                boolean zMo14935p = composer2.mo14935p(snackbarData2);
                                final SnackbarData snackbarData3 = snackbarData2;
                                Object objMo14909L = composer2.mo14909L();
                                if (zMo14935p || objMo14909L == Composer.INSTANCE.m14946a()) {
                                    objMo14909L = new Function0<Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$actionComposable$1$1$1
                                        {
                                            super(0);
                                        }

                                        @Override // kotlin.jvm.functions.Function0
                                        public /* bridge */ /* synthetic */ Object invoke() {
                                            m168222invoke();
                                            return Unit.f175455a;
                                        }

                                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                        public final void m168222invoke() {
                                            snackbarData3.mo12881a();
                                        }
                                    };
                                    composer2.mo14902E(objMo14909L);
                                }
                                Function0 function0 = (Function0) objMo14909L;
                                final String str = actionLabel;
                                ButtonKt.m10978e(function0, null, false, null, buttonColorsM10967z, null, null, null, null, ComposableLambdaKt.m16516e(521110564, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$actionComposable$1.2
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(3);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m12928b(RowScope rowScope, Composer composer3, int i16) {
                                        if ((i16 & 17) == 16 && composer3.mo14921b()) {
                                            composer3.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(521110564, i16, -1, "androidx.compose.material3.Snackbar.<anonymous>.<anonymous> (Snackbar.kt:219)");
                                        }
                                        TextKt.m13179c(str, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer3, 0, 0, 131070);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function3
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                        m12928b((RowScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composer2, 54), composer2, DriveFile.MODE_READ_WRITE, 494);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m12927b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54);
                    } else {
                        snackbarData2 = snackbarData;
                        composableLambdaM16516e = null;
                    }
                    composerMo14944y.mo14933n();
                    composerMo14944y.mo14936q(1561358724);
                    if (snackbarData.getVisuals().getWithDismissAction()) {
                        composableLambdaM16516e2 = ComposableLambdaKt.m16516e(-1812633777, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$dismissActionComposable$1
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12929b(Composer composer2, int i15) {
                                if ((i15 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1812633777, i15, -1, "androidx.compose.material3.Snackbar.<anonymous> (Snackbar.kt:228)");
                                }
                                boolean zMo14935p = composer2.mo14935p(snackbarData2);
                                final SnackbarData snackbarData3 = snackbarData2;
                                Object objMo14909L = composer2.mo14909L();
                                if (zMo14935p || objMo14909L == Composer.INSTANCE.m14946a()) {
                                    objMo14909L = new Function0<Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$dismissActionComposable$1$1$1
                                        {
                                            super(0);
                                        }

                                        @Override // kotlin.jvm.functions.Function0
                                        public /* bridge */ /* synthetic */ Object invoke() {
                                            m168223invoke();
                                            return Unit.f175455a;
                                        }

                                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                        public final void m168223invoke() {
                                            snackbarData3.dismiss();
                                        }
                                    };
                                    composer2.mo14902E(objMo14909L);
                                }
                                IconButtonKt.m11864e((Function0) objMo14909L, null, false, null, null, ComposableSingletons$SnackbarKt.f17074a.m11340a(), composer2, 196608, 30);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m12929b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54);
                    } else {
                        composableLambdaM16516e2 = null;
                    }
                    composerMo14944y.mo14933n();
                    int i15 = i5 << 3;
                    m12912c(PaddingKt.m5391i(modifier3, C1840Dp.m23553h(12)), composableLambdaM16516e, composableLambdaM16516e2, z4, shapeM12888f, jM12885c, jM12886d, j10, jM12887e, ComposableLambdaKt.m16516e(-1266389126, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$3
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12925b(Composer composer2, int i16) {
                            if ((i16 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1266389126, i16, -1, "androidx.compose.material3.Snackbar.<anonymous> (Snackbar.kt:251)");
                            }
                            TextKt.m13179c(snackbarData2.getVisuals().getCom.bytedance.sdk.component.pglcrypt.PglCryptUtils.KEY_MESSAGE java.lang.String(), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer2, 0, 0, 131070);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12925b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, (i15 & 3670016) | (i15 & 7168) | DriveFile.MODE_READ_WRITE | (57344 & i15) | (458752 & i15) | (29360128 & i5) | (i5 & 234881024), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    j11 = jM12883a;
                    z5 = z4;
                    shape3 = shapeM12888f;
                    modifier2 = modifier3;
                } else {
                    composerMo14944y.mo14930k();
                    j10 = j6;
                    jM12887e = j7;
                    z5 = z3;
                    shape3 = shape2;
                    jM12885c = j8;
                    jM12886d = j9;
                    j11 = j5;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier4 = modifier2;
                    final long j12 = jM12885c;
                    final long j13 = jM12886d;
                    final long j14 = j11;
                    final long j15 = j10;
                    final long j16 = jM12887e;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$4
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12926b(Composer composer2, int i16) {
                            SnackbarKt.m12913d(snackbarData, modifier4, z5, shape3, j12, j13, j14, j15, j16, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12926b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 384;
            z3 = z2;
            if ((i3 & 3072) == 0) {
                if ((i4 & 8) == 0) {
                    shape2 = shape;
                    if (composerMo14944y.mo14935p(shape2)) {
                    }
                    i5 |= i13;
                } else {
                    shape2 = shape;
                }
                i5 |= i13;
            } else {
                shape2 = shape;
            }
            if ((i3 & 24576) == 0) {
                if ((i4 & 16) == 0) {
                    j8 = j3;
                    if (composerMo14944y.mo14941v(j8)) {
                        i11 = Http2.INITIAL_MAX_FRAME_SIZE;
                    }
                    i5 |= i11;
                } else {
                    j8 = j3;
                }
                i11 = Segment.SIZE;
                i5 |= i11;
            } else {
                j8 = j3;
            }
            if ((196608 & i3) == 0) {
                if ((i4 & 32) == 0) {
                    j9 = j4;
                    if (composerMo14944y.mo14941v(j9)) {
                    }
                    i5 |= i14;
                } else {
                    j9 = j4;
                }
                i5 |= i14;
            } else {
                j9 = j4;
            }
            if ((1572864 & i3) != 0) {
                if ((i4 & 64) == 0) {
                    i10 = 524288;
                } else {
                    i10 = 524288;
                }
                i5 |= i10;
            }
            if ((i3 & 12582912) != 0) {
                if ((i4 & 128) == 0) {
                    i9 = 4194304;
                } else {
                    i9 = 4194304;
                }
                i5 |= i9;
            }
            if ((100663296 & i3) != 0) {
                if ((i4 & 256) == 0) {
                    i8 = 33554432;
                } else {
                    i8 = 33554432;
                }
                i5 |= i8;
            }
            if ((38347923 & i5) == 38347922) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i12 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        z4 = false;
                    } else {
                        z4 = z3;
                    }
                    if ((i4 & 8) != 0) {
                        shapeM12888f = SnackbarDefaults.f20533a.m12888f(composerMo14944y, 6);
                        i5 &= -7169;
                    } else {
                        shapeM12888f = shape2;
                    }
                    if ((i4 & 16) != 0) {
                        jM12885c = SnackbarDefaults.f20533a.m12885c(composerMo14944y, 6);
                        i5 &= -57345;
                    } else {
                        jM12885c = j8;
                    }
                    if ((i4 & 32) != 0) {
                        jM12886d = SnackbarDefaults.f20533a.m12886d(composerMo14944y, 6);
                        i5 &= -458753;
                    } else {
                        jM12886d = j9;
                    }
                    if ((i4 & 64) != 0) {
                        jM12883a = SnackbarDefaults.f20533a.m12883a(composerMo14944y, 6);
                        i5 &= -3670017;
                    } else {
                        jM12883a = j5;
                    }
                    if ((i4 & 128) != 0) {
                        jM12884b = SnackbarDefaults.f20533a.m12884b(composerMo14944y, 6);
                        i5 &= -29360129;
                    } else {
                        jM12884b = j6;
                    }
                    if ((i4 & 256) != 0) {
                        i5 &= -234881025;
                        j10 = jM12884b;
                        jM12887e = SnackbarDefaults.f20533a.m12887e(composerMo14944y, 6);
                    } else {
                        jM12887e = j7;
                        j10 = jM12884b;
                    }
                } else {
                    if (i12 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        z4 = false;
                    } else {
                        z4 = z3;
                    }
                    if ((i4 & 8) != 0) {
                        shapeM12888f = SnackbarDefaults.f20533a.m12888f(composerMo14944y, 6);
                        i5 &= -7169;
                    } else {
                        shapeM12888f = shape2;
                    }
                    if ((i4 & 16) != 0) {
                        jM12885c = SnackbarDefaults.f20533a.m12885c(composerMo14944y, 6);
                        i5 &= -57345;
                    } else {
                        jM12885c = j8;
                    }
                    if ((i4 & 32) != 0) {
                        jM12886d = SnackbarDefaults.f20533a.m12886d(composerMo14944y, 6);
                        i5 &= -458753;
                    } else {
                        jM12886d = j9;
                    }
                    if ((i4 & 64) != 0) {
                        jM12883a = SnackbarDefaults.f20533a.m12883a(composerMo14944y, 6);
                        i5 &= -3670017;
                    } else {
                        jM12883a = j5;
                    }
                    if ((i4 & 128) != 0) {
                        jM12884b = SnackbarDefaults.f20533a.m12884b(composerMo14944y, 6);
                        i5 &= -29360129;
                    } else {
                        jM12884b = j6;
                    }
                    if ((i4 & 256) != 0) {
                        i5 &= -234881025;
                        j10 = jM12884b;
                        jM12887e = SnackbarDefaults.f20533a.m12887e(composerMo14944y, 6);
                    } else {
                        jM12887e = j7;
                        j10 = jM12884b;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(274621471, i5, -1, "androidx.compose.material3.Snackbar (Snackbar.kt:211)");
                }
                actionLabel = snackbarData.getVisuals().getActionLabel();
                composerMo14944y.mo14936q(1561344786);
                if (actionLabel != null) {
                    snackbarData2 = snackbarData;
                    composableLambdaM16516e = ComposableLambdaKt.m16516e(-1378313599, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$actionComposable$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12927b(Composer composer2, int i16) {
                            if ((i16 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1378313599, i16, -1, "androidx.compose.material3.Snackbar.<anonymous> (Snackbar.kt:216)");
                            }
                            ButtonColors buttonColorsM10967z = ButtonDefaults.f16358a.m10967z(0L, jM12883a, 0L, 0L, composer2, 24576, 13);
                            boolean zMo14935p = composer2.mo14935p(snackbarData2);
                            final SnackbarData snackbarData3 = snackbarData2;
                            Object objMo14909L = composer2.mo14909L();
                            if (zMo14935p || objMo14909L == Composer.INSTANCE.m14946a()) {
                                objMo14909L = new Function0<Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$actionComposable$1$1$1
                                    {
                                        super(0);
                                    }

                                    @Override // kotlin.jvm.functions.Function0
                                    public /* bridge */ /* synthetic */ Object invoke() {
                                        m168222invoke();
                                        return Unit.f175455a;
                                    }

                                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                    public final void m168222invoke() {
                                        snackbarData3.mo12881a();
                                    }
                                };
                                composer2.mo14902E(objMo14909L);
                            }
                            Function0 function0 = (Function0) objMo14909L;
                            final String str = actionLabel;
                            ButtonKt.m10978e(function0, null, false, null, buttonColorsM10967z, null, null, null, null, ComposableLambdaKt.m16516e(521110564, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$actionComposable$1.2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(3);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12928b(RowScope rowScope, Composer composer3, int i17) {
                                    if ((i17 & 17) == 16 && composer3.mo14921b()) {
                                        composer3.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(521110564, i17, -1, "androidx.compose.material3.Snackbar.<anonymous>.<anonymous> (Snackbar.kt:219)");
                                    }
                                    TextKt.m13179c(str, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer3, 0, 0, 131070);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                    m12928b((RowScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer2, 54), composer2, DriveFile.MODE_READ_WRITE, 494);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12927b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54);
                } else {
                    snackbarData2 = snackbarData;
                    composableLambdaM16516e = null;
                }
                composerMo14944y.mo14933n();
                composerMo14944y.mo14936q(1561358724);
                if (snackbarData.getVisuals().getWithDismissAction()) {
                    composableLambdaM16516e2 = ComposableLambdaKt.m16516e(-1812633777, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$dismissActionComposable$1
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12929b(Composer composer2, int i16) {
                            if ((i16 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1812633777, i16, -1, "androidx.compose.material3.Snackbar.<anonymous> (Snackbar.kt:228)");
                            }
                            boolean zMo14935p = composer2.mo14935p(snackbarData2);
                            final SnackbarData snackbarData3 = snackbarData2;
                            Object objMo14909L = composer2.mo14909L();
                            if (zMo14935p || objMo14909L == Composer.INSTANCE.m14946a()) {
                                objMo14909L = new Function0<Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$dismissActionComposable$1$1$1
                                    {
                                        super(0);
                                    }

                                    @Override // kotlin.jvm.functions.Function0
                                    public /* bridge */ /* synthetic */ Object invoke() {
                                        m168223invoke();
                                        return Unit.f175455a;
                                    }

                                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                    public final void m168223invoke() {
                                        snackbarData3.dismiss();
                                    }
                                };
                                composer2.mo14902E(objMo14909L);
                            }
                            IconButtonKt.m11864e((Function0) objMo14909L, null, false, null, null, ComposableSingletons$SnackbarKt.f17074a.m11340a(), composer2, 196608, 30);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12929b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54);
                } else {
                    composableLambdaM16516e2 = null;
                }
                composerMo14944y.mo14933n();
                int i16 = i5 << 3;
                m12912c(PaddingKt.m5391i(modifier3, C1840Dp.m23553h(12)), composableLambdaM16516e, composableLambdaM16516e2, z4, shapeM12888f, jM12885c, jM12886d, j10, jM12887e, ComposableLambdaKt.m16516e(-1266389126, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$3
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12925b(Composer composer2, int i17) {
                        if ((i17 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1266389126, i17, -1, "androidx.compose.material3.Snackbar.<anonymous> (Snackbar.kt:251)");
                        }
                        TextKt.m13179c(snackbarData2.getVisuals().getCom.bytedance.sdk.component.pglcrypt.PglCryptUtils.KEY_MESSAGE java.lang.String(), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer2, 0, 0, 131070);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m12925b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, (i16 & 3670016) | (i16 & 7168) | DriveFile.MODE_READ_WRITE | (57344 & i16) | (458752 & i16) | (29360128 & i5) | (i5 & 234881024), 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                j11 = jM12883a;
                z5 = z4;
                shape3 = shapeM12888f;
                modifier2 = modifier3;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i12 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        z4 = false;
                    } else {
                        z4 = z3;
                    }
                    if ((i4 & 8) != 0) {
                        shapeM12888f = SnackbarDefaults.f20533a.m12888f(composerMo14944y, 6);
                        i5 &= -7169;
                    } else {
                        shapeM12888f = shape2;
                    }
                    if ((i4 & 16) != 0) {
                        jM12885c = SnackbarDefaults.f20533a.m12885c(composerMo14944y, 6);
                        i5 &= -57345;
                    } else {
                        jM12885c = j8;
                    }
                    if ((i4 & 32) != 0) {
                        jM12886d = SnackbarDefaults.f20533a.m12886d(composerMo14944y, 6);
                        i5 &= -458753;
                    } else {
                        jM12886d = j9;
                    }
                    if ((i4 & 64) != 0) {
                        jM12883a = SnackbarDefaults.f20533a.m12883a(composerMo14944y, 6);
                        i5 &= -3670017;
                    } else {
                        jM12883a = j5;
                    }
                    if ((i4 & 128) != 0) {
                        jM12884b = SnackbarDefaults.f20533a.m12884b(composerMo14944y, 6);
                        i5 &= -29360129;
                    } else {
                        jM12884b = j6;
                    }
                    if ((i4 & 256) != 0) {
                        i5 &= -234881025;
                        j10 = jM12884b;
                        jM12887e = SnackbarDefaults.f20533a.m12887e(composerMo14944y, 6);
                    } else {
                        jM12887e = j7;
                        j10 = jM12884b;
                    }
                } else {
                    if (i12 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        z4 = false;
                    } else {
                        z4 = z3;
                    }
                    if ((i4 & 8) != 0) {
                        shapeM12888f = SnackbarDefaults.f20533a.m12888f(composerMo14944y, 6);
                        i5 &= -7169;
                    } else {
                        shapeM12888f = shape2;
                    }
                    if ((i4 & 16) != 0) {
                        jM12885c = SnackbarDefaults.f20533a.m12885c(composerMo14944y, 6);
                        i5 &= -57345;
                    } else {
                        jM12885c = j8;
                    }
                    if ((i4 & 32) != 0) {
                        jM12886d = SnackbarDefaults.f20533a.m12886d(composerMo14944y, 6);
                        i5 &= -458753;
                    } else {
                        jM12886d = j9;
                    }
                    if ((i4 & 64) != 0) {
                        jM12883a = SnackbarDefaults.f20533a.m12883a(composerMo14944y, 6);
                        i5 &= -3670017;
                    } else {
                        jM12883a = j5;
                    }
                    if ((i4 & 128) != 0) {
                        jM12884b = SnackbarDefaults.f20533a.m12884b(composerMo14944y, 6);
                        i5 &= -29360129;
                    } else {
                        jM12884b = j6;
                    }
                    if ((i4 & 256) != 0) {
                        i5 &= -234881025;
                        j10 = jM12884b;
                        jM12887e = SnackbarDefaults.f20533a.m12887e(composerMo14944y, 6);
                    } else {
                        jM12887e = j7;
                        j10 = jM12884b;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(274621471, i5, -1, "androidx.compose.material3.Snackbar (Snackbar.kt:211)");
                }
                actionLabel = snackbarData.getVisuals().getActionLabel();
                composerMo14944y.mo14936q(1561344786);
                if (actionLabel != null) {
                    snackbarData2 = snackbarData;
                    composableLambdaM16516e = ComposableLambdaKt.m16516e(-1378313599, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$actionComposable$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12927b(Composer composer2, int i17) {
                            if ((i17 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1378313599, i17, -1, "androidx.compose.material3.Snackbar.<anonymous> (Snackbar.kt:216)");
                            }
                            ButtonColors buttonColorsM10967z = ButtonDefaults.f16358a.m10967z(0L, jM12883a, 0L, 0L, composer2, 24576, 13);
                            boolean zMo14935p = composer2.mo14935p(snackbarData2);
                            final SnackbarData snackbarData3 = snackbarData2;
                            Object objMo14909L = composer2.mo14909L();
                            if (zMo14935p || objMo14909L == Composer.INSTANCE.m14946a()) {
                                objMo14909L = new Function0<Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$actionComposable$1$1$1
                                    {
                                        super(0);
                                    }

                                    @Override // kotlin.jvm.functions.Function0
                                    public /* bridge */ /* synthetic */ Object invoke() {
                                        m168222invoke();
                                        return Unit.f175455a;
                                    }

                                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                    public final void m168222invoke() {
                                        snackbarData3.mo12881a();
                                    }
                                };
                                composer2.mo14902E(objMo14909L);
                            }
                            Function0 function0 = (Function0) objMo14909L;
                            final String str = actionLabel;
                            ButtonKt.m10978e(function0, null, false, null, buttonColorsM10967z, null, null, null, null, ComposableLambdaKt.m16516e(521110564, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$actionComposable$1.2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(3);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12928b(RowScope rowScope, Composer composer3, int i18) {
                                    if ((i18 & 17) == 16 && composer3.mo14921b()) {
                                        composer3.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(521110564, i18, -1, "androidx.compose.material3.Snackbar.<anonymous>.<anonymous> (Snackbar.kt:219)");
                                    }
                                    TextKt.m13179c(str, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer3, 0, 0, 131070);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                    m12928b((RowScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer2, 54), composer2, DriveFile.MODE_READ_WRITE, 494);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12927b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54);
                } else {
                    snackbarData2 = snackbarData;
                    composableLambdaM16516e = null;
                }
                composerMo14944y.mo14933n();
                composerMo14944y.mo14936q(1561358724);
                if (snackbarData.getVisuals().getWithDismissAction()) {
                    composableLambdaM16516e2 = ComposableLambdaKt.m16516e(-1812633777, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$dismissActionComposable$1
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12929b(Composer composer2, int i17) {
                            if ((i17 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1812633777, i17, -1, "androidx.compose.material3.Snackbar.<anonymous> (Snackbar.kt:228)");
                            }
                            boolean zMo14935p = composer2.mo14935p(snackbarData2);
                            final SnackbarData snackbarData3 = snackbarData2;
                            Object objMo14909L = composer2.mo14909L();
                            if (zMo14935p || objMo14909L == Composer.INSTANCE.m14946a()) {
                                objMo14909L = new Function0<Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$dismissActionComposable$1$1$1
                                    {
                                        super(0);
                                    }

                                    @Override // kotlin.jvm.functions.Function0
                                    public /* bridge */ /* synthetic */ Object invoke() {
                                        m168223invoke();
                                        return Unit.f175455a;
                                    }

                                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                    public final void m168223invoke() {
                                        snackbarData3.dismiss();
                                    }
                                };
                                composer2.mo14902E(objMo14909L);
                            }
                            IconButtonKt.m11864e((Function0) objMo14909L, null, false, null, null, ComposableSingletons$SnackbarKt.f17074a.m11340a(), composer2, 196608, 30);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12929b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54);
                } else {
                    composableLambdaM16516e2 = null;
                }
                composerMo14944y.mo14933n();
                int i17 = i5 << 3;
                m12912c(PaddingKt.m5391i(modifier3, C1840Dp.m23553h(12)), composableLambdaM16516e, composableLambdaM16516e2, z4, shapeM12888f, jM12885c, jM12886d, j10, jM12887e, ComposableLambdaKt.m16516e(-1266389126, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$3
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12925b(Composer composer2, int i18) {
                        if ((i18 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1266389126, i18, -1, "androidx.compose.material3.Snackbar.<anonymous> (Snackbar.kt:251)");
                        }
                        TextKt.m13179c(snackbarData2.getVisuals().getCom.bytedance.sdk.component.pglcrypt.PglCryptUtils.KEY_MESSAGE java.lang.String(), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer2, 0, 0, 131070);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m12925b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, (i17 & 3670016) | (i17 & 7168) | DriveFile.MODE_READ_WRITE | (57344 & i17) | (458752 & i17) | (29360128 & i5) | (i5 & 234881024), 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                j11 = jM12883a;
                z5 = z4;
                shape3 = shapeM12888f;
                modifier2 = modifier3;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier5 = modifier2;
                final long j17 = jM12885c;
                final long j18 = jM12886d;
                final long j19 = j11;
                final long j110 = j10;
                final long j111 = jM12887e;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$4
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12926b(Composer composer2, int i18) {
                        SnackbarKt.m12913d(snackbarData, modifier5, z5, shape3, j17, j18, j19, j110, j111, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m12926b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 48;
        modifier2 = modifier;
        i6 = i4 & 4;
        if (i6 != 0) {
            if ((i3 & 384) == 0) {
                z3 = z2;
                if (composerMo14944y.mo14938s(z3)) {
                    i7 = 256;
                } else {
                    i7 = 128;
                }
                i5 |= i7;
            }
            if ((i3 & 3072) == 0) {
                if ((i4 & 8) == 0) {
                    shape2 = shape;
                    if (composerMo14944y.mo14935p(shape2)) {
                    }
                    i5 |= i13;
                } else {
                    shape2 = shape;
                }
                i5 |= i13;
            } else {
                shape2 = shape;
            }
            if ((i3 & 24576) == 0) {
                if ((i4 & 16) == 0) {
                    j8 = j3;
                    if (composerMo14944y.mo14941v(j8)) {
                        i11 = Http2.INITIAL_MAX_FRAME_SIZE;
                    }
                    i5 |= i11;
                } else {
                    j8 = j3;
                }
                i11 = Segment.SIZE;
                i5 |= i11;
            } else {
                j8 = j3;
            }
            if ((196608 & i3) == 0) {
                if ((i4 & 32) == 0) {
                    j9 = j4;
                    if (composerMo14944y.mo14941v(j9)) {
                    }
                    i5 |= i14;
                } else {
                    j9 = j4;
                }
                i5 |= i14;
            } else {
                j9 = j4;
            }
            if ((1572864 & i3) != 0) {
                if ((i4 & 64) == 0) {
                    i10 = 524288;
                } else {
                    i10 = 524288;
                }
                i5 |= i10;
            }
            if ((i3 & 12582912) != 0) {
                if ((i4 & 128) == 0) {
                    i9 = 4194304;
                } else {
                    i9 = 4194304;
                }
                i5 |= i9;
            }
            if ((100663296 & i3) != 0) {
                if ((i4 & 256) == 0) {
                    i8 = 33554432;
                } else {
                    i8 = 33554432;
                }
                i5 |= i8;
            }
            if ((38347923 & i5) == 38347922) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i12 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        z4 = false;
                    } else {
                        z4 = z3;
                    }
                    if ((i4 & 8) != 0) {
                        shapeM12888f = SnackbarDefaults.f20533a.m12888f(composerMo14944y, 6);
                        i5 &= -7169;
                    } else {
                        shapeM12888f = shape2;
                    }
                    if ((i4 & 16) != 0) {
                        jM12885c = SnackbarDefaults.f20533a.m12885c(composerMo14944y, 6);
                        i5 &= -57345;
                    } else {
                        jM12885c = j8;
                    }
                    if ((i4 & 32) != 0) {
                        jM12886d = SnackbarDefaults.f20533a.m12886d(composerMo14944y, 6);
                        i5 &= -458753;
                    } else {
                        jM12886d = j9;
                    }
                    if ((i4 & 64) != 0) {
                        jM12883a = SnackbarDefaults.f20533a.m12883a(composerMo14944y, 6);
                        i5 &= -3670017;
                    } else {
                        jM12883a = j5;
                    }
                    if ((i4 & 128) != 0) {
                        jM12884b = SnackbarDefaults.f20533a.m12884b(composerMo14944y, 6);
                        i5 &= -29360129;
                    } else {
                        jM12884b = j6;
                    }
                    if ((i4 & 256) != 0) {
                        i5 &= -234881025;
                        j10 = jM12884b;
                        jM12887e = SnackbarDefaults.f20533a.m12887e(composerMo14944y, 6);
                    } else {
                        jM12887e = j7;
                        j10 = jM12884b;
                    }
                } else {
                    if (i12 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        z4 = false;
                    } else {
                        z4 = z3;
                    }
                    if ((i4 & 8) != 0) {
                        shapeM12888f = SnackbarDefaults.f20533a.m12888f(composerMo14944y, 6);
                        i5 &= -7169;
                    } else {
                        shapeM12888f = shape2;
                    }
                    if ((i4 & 16) != 0) {
                        jM12885c = SnackbarDefaults.f20533a.m12885c(composerMo14944y, 6);
                        i5 &= -57345;
                    } else {
                        jM12885c = j8;
                    }
                    if ((i4 & 32) != 0) {
                        jM12886d = SnackbarDefaults.f20533a.m12886d(composerMo14944y, 6);
                        i5 &= -458753;
                    } else {
                        jM12886d = j9;
                    }
                    if ((i4 & 64) != 0) {
                        jM12883a = SnackbarDefaults.f20533a.m12883a(composerMo14944y, 6);
                        i5 &= -3670017;
                    } else {
                        jM12883a = j5;
                    }
                    if ((i4 & 128) != 0) {
                        jM12884b = SnackbarDefaults.f20533a.m12884b(composerMo14944y, 6);
                        i5 &= -29360129;
                    } else {
                        jM12884b = j6;
                    }
                    if ((i4 & 256) != 0) {
                        i5 &= -234881025;
                        j10 = jM12884b;
                        jM12887e = SnackbarDefaults.f20533a.m12887e(composerMo14944y, 6);
                    } else {
                        jM12887e = j7;
                        j10 = jM12884b;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(274621471, i5, -1, "androidx.compose.material3.Snackbar (Snackbar.kt:211)");
                }
                actionLabel = snackbarData.getVisuals().getActionLabel();
                composerMo14944y.mo14936q(1561344786);
                if (actionLabel != null) {
                    snackbarData2 = snackbarData;
                    composableLambdaM16516e = ComposableLambdaKt.m16516e(-1378313599, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$actionComposable$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12927b(Composer composer2, int i18) {
                            if ((i18 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1378313599, i18, -1, "androidx.compose.material3.Snackbar.<anonymous> (Snackbar.kt:216)");
                            }
                            ButtonColors buttonColorsM10967z = ButtonDefaults.f16358a.m10967z(0L, jM12883a, 0L, 0L, composer2, 24576, 13);
                            boolean zMo14935p = composer2.mo14935p(snackbarData2);
                            final SnackbarData snackbarData3 = snackbarData2;
                            Object objMo14909L = composer2.mo14909L();
                            if (zMo14935p || objMo14909L == Composer.INSTANCE.m14946a()) {
                                objMo14909L = new Function0<Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$actionComposable$1$1$1
                                    {
                                        super(0);
                                    }

                                    @Override // kotlin.jvm.functions.Function0
                                    public /* bridge */ /* synthetic */ Object invoke() {
                                        m168222invoke();
                                        return Unit.f175455a;
                                    }

                                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                    public final void m168222invoke() {
                                        snackbarData3.mo12881a();
                                    }
                                };
                                composer2.mo14902E(objMo14909L);
                            }
                            Function0 function0 = (Function0) objMo14909L;
                            final String str = actionLabel;
                            ButtonKt.m10978e(function0, null, false, null, buttonColorsM10967z, null, null, null, null, ComposableLambdaKt.m16516e(521110564, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$actionComposable$1.2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(3);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12928b(RowScope rowScope, Composer composer3, int i19) {
                                    if ((i19 & 17) == 16 && composer3.mo14921b()) {
                                        composer3.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(521110564, i19, -1, "androidx.compose.material3.Snackbar.<anonymous>.<anonymous> (Snackbar.kt:219)");
                                    }
                                    TextKt.m13179c(str, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer3, 0, 0, 131070);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                    m12928b((RowScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer2, 54), composer2, DriveFile.MODE_READ_WRITE, 494);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12927b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54);
                } else {
                    snackbarData2 = snackbarData;
                    composableLambdaM16516e = null;
                }
                composerMo14944y.mo14933n();
                composerMo14944y.mo14936q(1561358724);
                if (snackbarData.getVisuals().getWithDismissAction()) {
                    composableLambdaM16516e2 = ComposableLambdaKt.m16516e(-1812633777, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$dismissActionComposable$1
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12929b(Composer composer2, int i18) {
                            if ((i18 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1812633777, i18, -1, "androidx.compose.material3.Snackbar.<anonymous> (Snackbar.kt:228)");
                            }
                            boolean zMo14935p = composer2.mo14935p(snackbarData2);
                            final SnackbarData snackbarData3 = snackbarData2;
                            Object objMo14909L = composer2.mo14909L();
                            if (zMo14935p || objMo14909L == Composer.INSTANCE.m14946a()) {
                                objMo14909L = new Function0<Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$dismissActionComposable$1$1$1
                                    {
                                        super(0);
                                    }

                                    @Override // kotlin.jvm.functions.Function0
                                    public /* bridge */ /* synthetic */ Object invoke() {
                                        m168223invoke();
                                        return Unit.f175455a;
                                    }

                                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                    public final void m168223invoke() {
                                        snackbarData3.dismiss();
                                    }
                                };
                                composer2.mo14902E(objMo14909L);
                            }
                            IconButtonKt.m11864e((Function0) objMo14909L, null, false, null, null, ComposableSingletons$SnackbarKt.f17074a.m11340a(), composer2, 196608, 30);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12929b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54);
                } else {
                    composableLambdaM16516e2 = null;
                }
                composerMo14944y.mo14933n();
                int i18 = i5 << 3;
                m12912c(PaddingKt.m5391i(modifier3, C1840Dp.m23553h(12)), composableLambdaM16516e, composableLambdaM16516e2, z4, shapeM12888f, jM12885c, jM12886d, j10, jM12887e, ComposableLambdaKt.m16516e(-1266389126, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$3
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12925b(Composer composer2, int i19) {
                        if ((i19 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1266389126, i19, -1, "androidx.compose.material3.Snackbar.<anonymous> (Snackbar.kt:251)");
                        }
                        TextKt.m13179c(snackbarData2.getVisuals().getCom.bytedance.sdk.component.pglcrypt.PglCryptUtils.KEY_MESSAGE java.lang.String(), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer2, 0, 0, 131070);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m12925b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, (i18 & 3670016) | (i18 & 7168) | DriveFile.MODE_READ_WRITE | (57344 & i18) | (458752 & i18) | (29360128 & i5) | (i5 & 234881024), 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                j11 = jM12883a;
                z5 = z4;
                shape3 = shapeM12888f;
                modifier2 = modifier3;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i12 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        z4 = false;
                    } else {
                        z4 = z3;
                    }
                    if ((i4 & 8) != 0) {
                        shapeM12888f = SnackbarDefaults.f20533a.m12888f(composerMo14944y, 6);
                        i5 &= -7169;
                    } else {
                        shapeM12888f = shape2;
                    }
                    if ((i4 & 16) != 0) {
                        jM12885c = SnackbarDefaults.f20533a.m12885c(composerMo14944y, 6);
                        i5 &= -57345;
                    } else {
                        jM12885c = j8;
                    }
                    if ((i4 & 32) != 0) {
                        jM12886d = SnackbarDefaults.f20533a.m12886d(composerMo14944y, 6);
                        i5 &= -458753;
                    } else {
                        jM12886d = j9;
                    }
                    if ((i4 & 64) != 0) {
                        jM12883a = SnackbarDefaults.f20533a.m12883a(composerMo14944y, 6);
                        i5 &= -3670017;
                    } else {
                        jM12883a = j5;
                    }
                    if ((i4 & 128) != 0) {
                        jM12884b = SnackbarDefaults.f20533a.m12884b(composerMo14944y, 6);
                        i5 &= -29360129;
                    } else {
                        jM12884b = j6;
                    }
                    if ((i4 & 256) != 0) {
                        i5 &= -234881025;
                        j10 = jM12884b;
                        jM12887e = SnackbarDefaults.f20533a.m12887e(composerMo14944y, 6);
                    } else {
                        jM12887e = j7;
                        j10 = jM12884b;
                    }
                } else {
                    if (i12 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        z4 = false;
                    } else {
                        z4 = z3;
                    }
                    if ((i4 & 8) != 0) {
                        shapeM12888f = SnackbarDefaults.f20533a.m12888f(composerMo14944y, 6);
                        i5 &= -7169;
                    } else {
                        shapeM12888f = shape2;
                    }
                    if ((i4 & 16) != 0) {
                        jM12885c = SnackbarDefaults.f20533a.m12885c(composerMo14944y, 6);
                        i5 &= -57345;
                    } else {
                        jM12885c = j8;
                    }
                    if ((i4 & 32) != 0) {
                        jM12886d = SnackbarDefaults.f20533a.m12886d(composerMo14944y, 6);
                        i5 &= -458753;
                    } else {
                        jM12886d = j9;
                    }
                    if ((i4 & 64) != 0) {
                        jM12883a = SnackbarDefaults.f20533a.m12883a(composerMo14944y, 6);
                        i5 &= -3670017;
                    } else {
                        jM12883a = j5;
                    }
                    if ((i4 & 128) != 0) {
                        jM12884b = SnackbarDefaults.f20533a.m12884b(composerMo14944y, 6);
                        i5 &= -29360129;
                    } else {
                        jM12884b = j6;
                    }
                    if ((i4 & 256) != 0) {
                        i5 &= -234881025;
                        j10 = jM12884b;
                        jM12887e = SnackbarDefaults.f20533a.m12887e(composerMo14944y, 6);
                    } else {
                        jM12887e = j7;
                        j10 = jM12884b;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(274621471, i5, -1, "androidx.compose.material3.Snackbar (Snackbar.kt:211)");
                }
                actionLabel = snackbarData.getVisuals().getActionLabel();
                composerMo14944y.mo14936q(1561344786);
                if (actionLabel != null) {
                    snackbarData2 = snackbarData;
                    composableLambdaM16516e = ComposableLambdaKt.m16516e(-1378313599, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$actionComposable$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12927b(Composer composer2, int i19) {
                            if ((i19 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1378313599, i19, -1, "androidx.compose.material3.Snackbar.<anonymous> (Snackbar.kt:216)");
                            }
                            ButtonColors buttonColorsM10967z = ButtonDefaults.f16358a.m10967z(0L, jM12883a, 0L, 0L, composer2, 24576, 13);
                            boolean zMo14935p = composer2.mo14935p(snackbarData2);
                            final SnackbarData snackbarData3 = snackbarData2;
                            Object objMo14909L = composer2.mo14909L();
                            if (zMo14935p || objMo14909L == Composer.INSTANCE.m14946a()) {
                                objMo14909L = new Function0<Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$actionComposable$1$1$1
                                    {
                                        super(0);
                                    }

                                    @Override // kotlin.jvm.functions.Function0
                                    public /* bridge */ /* synthetic */ Object invoke() {
                                        m168222invoke();
                                        return Unit.f175455a;
                                    }

                                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                    public final void m168222invoke() {
                                        snackbarData3.mo12881a();
                                    }
                                };
                                composer2.mo14902E(objMo14909L);
                            }
                            Function0 function0 = (Function0) objMo14909L;
                            final String str = actionLabel;
                            ButtonKt.m10978e(function0, null, false, null, buttonColorsM10967z, null, null, null, null, ComposableLambdaKt.m16516e(521110564, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$actionComposable$1.2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(3);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12928b(RowScope rowScope, Composer composer3, int i110) {
                                    if ((i110 & 17) == 16 && composer3.mo14921b()) {
                                        composer3.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(521110564, i110, -1, "androidx.compose.material3.Snackbar.<anonymous>.<anonymous> (Snackbar.kt:219)");
                                    }
                                    TextKt.m13179c(str, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer3, 0, 0, 131070);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                    m12928b((RowScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer2, 54), composer2, DriveFile.MODE_READ_WRITE, 494);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12927b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54);
                } else {
                    snackbarData2 = snackbarData;
                    composableLambdaM16516e = null;
                }
                composerMo14944y.mo14933n();
                composerMo14944y.mo14936q(1561358724);
                if (snackbarData.getVisuals().getWithDismissAction()) {
                    composableLambdaM16516e2 = ComposableLambdaKt.m16516e(-1812633777, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$dismissActionComposable$1
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12929b(Composer composer2, int i19) {
                            if ((i19 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1812633777, i19, -1, "androidx.compose.material3.Snackbar.<anonymous> (Snackbar.kt:228)");
                            }
                            boolean zMo14935p = composer2.mo14935p(snackbarData2);
                            final SnackbarData snackbarData3 = snackbarData2;
                            Object objMo14909L = composer2.mo14909L();
                            if (zMo14935p || objMo14909L == Composer.INSTANCE.m14946a()) {
                                objMo14909L = new Function0<Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$dismissActionComposable$1$1$1
                                    {
                                        super(0);
                                    }

                                    @Override // kotlin.jvm.functions.Function0
                                    public /* bridge */ /* synthetic */ Object invoke() {
                                        m168223invoke();
                                        return Unit.f175455a;
                                    }

                                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                    public final void m168223invoke() {
                                        snackbarData3.dismiss();
                                    }
                                };
                                composer2.mo14902E(objMo14909L);
                            }
                            IconButtonKt.m11864e((Function0) objMo14909L, null, false, null, null, ComposableSingletons$SnackbarKt.f17074a.m11340a(), composer2, 196608, 30);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12929b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54);
                } else {
                    composableLambdaM16516e2 = null;
                }
                composerMo14944y.mo14933n();
                int i19 = i5 << 3;
                m12912c(PaddingKt.m5391i(modifier3, C1840Dp.m23553h(12)), composableLambdaM16516e, composableLambdaM16516e2, z4, shapeM12888f, jM12885c, jM12886d, j10, jM12887e, ComposableLambdaKt.m16516e(-1266389126, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$3
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12925b(Composer composer2, int i110) {
                        if ((i110 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1266389126, i110, -1, "androidx.compose.material3.Snackbar.<anonymous> (Snackbar.kt:251)");
                        }
                        TextKt.m13179c(snackbarData2.getVisuals().getCom.bytedance.sdk.component.pglcrypt.PglCryptUtils.KEY_MESSAGE java.lang.String(), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer2, 0, 0, 131070);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m12925b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, (i19 & 3670016) | (i19 & 7168) | DriveFile.MODE_READ_WRITE | (57344 & i19) | (458752 & i19) | (29360128 & i5) | (i5 & 234881024), 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                j11 = jM12883a;
                z5 = z4;
                shape3 = shapeM12888f;
                modifier2 = modifier3;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier6 = modifier2;
                final long j112 = jM12885c;
                final long j113 = jM12886d;
                final long j114 = j11;
                final long j115 = j10;
                final long j116 = jM12887e;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$4
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12926b(Composer composer2, int i110) {
                        SnackbarKt.m12913d(snackbarData, modifier6, z5, shape3, j112, j113, j114, j115, j116, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m12926b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 384;
        z3 = z2;
        if ((i3 & 3072) == 0) {
            if ((i4 & 8) == 0) {
                shape2 = shape;
                if (composerMo14944y.mo14935p(shape2)) {
                }
                i5 |= i13;
            } else {
                shape2 = shape;
            }
            i5 |= i13;
        } else {
            shape2 = shape;
        }
        if ((i3 & 24576) == 0) {
            if ((i4 & 16) == 0) {
                j8 = j3;
                if (composerMo14944y.mo14941v(j8)) {
                    i11 = Http2.INITIAL_MAX_FRAME_SIZE;
                }
                i5 |= i11;
            } else {
                j8 = j3;
            }
            i11 = Segment.SIZE;
            i5 |= i11;
        } else {
            j8 = j3;
        }
        if ((196608 & i3) == 0) {
            if ((i4 & 32) == 0) {
                j9 = j4;
                if (composerMo14944y.mo14941v(j9)) {
                }
                i5 |= i14;
            } else {
                j9 = j4;
            }
            i5 |= i14;
        } else {
            j9 = j4;
        }
        if ((1572864 & i3) != 0) {
            if ((i4 & 64) == 0) {
                i10 = 524288;
            } else {
                i10 = 524288;
            }
            i5 |= i10;
        }
        if ((i3 & 12582912) != 0) {
            if ((i4 & 128) == 0) {
                i9 = 4194304;
            } else {
                i9 = 4194304;
            }
            i5 |= i9;
        }
        if ((100663296 & i3) != 0) {
            if ((i4 & 256) == 0) {
                i8 = 33554432;
            } else {
                i8 = 33554432;
            }
            i5 |= i8;
        }
        if ((38347923 & i5) == 38347922) {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i12 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    z4 = false;
                } else {
                    z4 = z3;
                }
                if ((i4 & 8) != 0) {
                    shapeM12888f = SnackbarDefaults.f20533a.m12888f(composerMo14944y, 6);
                    i5 &= -7169;
                } else {
                    shapeM12888f = shape2;
                }
                if ((i4 & 16) != 0) {
                    jM12885c = SnackbarDefaults.f20533a.m12885c(composerMo14944y, 6);
                    i5 &= -57345;
                } else {
                    jM12885c = j8;
                }
                if ((i4 & 32) != 0) {
                    jM12886d = SnackbarDefaults.f20533a.m12886d(composerMo14944y, 6);
                    i5 &= -458753;
                } else {
                    jM12886d = j9;
                }
                if ((i4 & 64) != 0) {
                    jM12883a = SnackbarDefaults.f20533a.m12883a(composerMo14944y, 6);
                    i5 &= -3670017;
                } else {
                    jM12883a = j5;
                }
                if ((i4 & 128) != 0) {
                    jM12884b = SnackbarDefaults.f20533a.m12884b(composerMo14944y, 6);
                    i5 &= -29360129;
                } else {
                    jM12884b = j6;
                }
                if ((i4 & 256) != 0) {
                    i5 &= -234881025;
                    j10 = jM12884b;
                    jM12887e = SnackbarDefaults.f20533a.m12887e(composerMo14944y, 6);
                } else {
                    jM12887e = j7;
                    j10 = jM12884b;
                }
            } else {
                if (i12 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    z4 = false;
                } else {
                    z4 = z3;
                }
                if ((i4 & 8) != 0) {
                    shapeM12888f = SnackbarDefaults.f20533a.m12888f(composerMo14944y, 6);
                    i5 &= -7169;
                } else {
                    shapeM12888f = shape2;
                }
                if ((i4 & 16) != 0) {
                    jM12885c = SnackbarDefaults.f20533a.m12885c(composerMo14944y, 6);
                    i5 &= -57345;
                } else {
                    jM12885c = j8;
                }
                if ((i4 & 32) != 0) {
                    jM12886d = SnackbarDefaults.f20533a.m12886d(composerMo14944y, 6);
                    i5 &= -458753;
                } else {
                    jM12886d = j9;
                }
                if ((i4 & 64) != 0) {
                    jM12883a = SnackbarDefaults.f20533a.m12883a(composerMo14944y, 6);
                    i5 &= -3670017;
                } else {
                    jM12883a = j5;
                }
                if ((i4 & 128) != 0) {
                    jM12884b = SnackbarDefaults.f20533a.m12884b(composerMo14944y, 6);
                    i5 &= -29360129;
                } else {
                    jM12884b = j6;
                }
                if ((i4 & 256) != 0) {
                    i5 &= -234881025;
                    j10 = jM12884b;
                    jM12887e = SnackbarDefaults.f20533a.m12887e(composerMo14944y, 6);
                } else {
                    jM12887e = j7;
                    j10 = jM12884b;
                }
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(274621471, i5, -1, "androidx.compose.material3.Snackbar (Snackbar.kt:211)");
            }
            actionLabel = snackbarData.getVisuals().getActionLabel();
            composerMo14944y.mo14936q(1561344786);
            if (actionLabel != null) {
                snackbarData2 = snackbarData;
                composableLambdaM16516e = ComposableLambdaKt.m16516e(-1378313599, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$actionComposable$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12927b(Composer composer2, int i110) {
                        if ((i110 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1378313599, i110, -1, "androidx.compose.material3.Snackbar.<anonymous> (Snackbar.kt:216)");
                        }
                        ButtonColors buttonColorsM10967z = ButtonDefaults.f16358a.m10967z(0L, jM12883a, 0L, 0L, composer2, 24576, 13);
                        boolean zMo14935p = composer2.mo14935p(snackbarData2);
                        final SnackbarData snackbarData3 = snackbarData2;
                        Object objMo14909L = composer2.mo14909L();
                        if (zMo14935p || objMo14909L == Composer.INSTANCE.m14946a()) {
                            objMo14909L = new Function0<Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$actionComposable$1$1$1
                                {
                                    super(0);
                                }

                                @Override // kotlin.jvm.functions.Function0
                                public /* bridge */ /* synthetic */ Object invoke() {
                                    m168222invoke();
                                    return Unit.f175455a;
                                }

                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                public final void m168222invoke() {
                                    snackbarData3.mo12881a();
                                }
                            };
                            composer2.mo14902E(objMo14909L);
                        }
                        Function0 function0 = (Function0) objMo14909L;
                        final String str = actionLabel;
                        ButtonKt.m10978e(function0, null, false, null, buttonColorsM10967z, null, null, null, null, ComposableLambdaKt.m16516e(521110564, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$actionComposable$1.2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(3);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12928b(RowScope rowScope, Composer composer3, int i111) {
                                if ((i111 & 17) == 16 && composer3.mo14921b()) {
                                    composer3.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(521110564, i111, -1, "androidx.compose.material3.Snackbar.<anonymous>.<anonymous> (Snackbar.kt:219)");
                                }
                                TextKt.m13179c(str, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer3, 0, 0, 131070);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                m12928b((RowScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                                return Unit.f175455a;
                            }
                        }, composer2, 54), composer2, DriveFile.MODE_READ_WRITE, 494);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m12927b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54);
            } else {
                snackbarData2 = snackbarData;
                composableLambdaM16516e = null;
            }
            composerMo14944y.mo14933n();
            composerMo14944y.mo14936q(1561358724);
            if (snackbarData.getVisuals().getWithDismissAction()) {
                composableLambdaM16516e2 = ComposableLambdaKt.m16516e(-1812633777, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$dismissActionComposable$1
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12929b(Composer composer2, int i110) {
                        if ((i110 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1812633777, i110, -1, "androidx.compose.material3.Snackbar.<anonymous> (Snackbar.kt:228)");
                        }
                        boolean zMo14935p = composer2.mo14935p(snackbarData2);
                        final SnackbarData snackbarData3 = snackbarData2;
                        Object objMo14909L = composer2.mo14909L();
                        if (zMo14935p || objMo14909L == Composer.INSTANCE.m14946a()) {
                            objMo14909L = new Function0<Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$dismissActionComposable$1$1$1
                                {
                                    super(0);
                                }

                                @Override // kotlin.jvm.functions.Function0
                                public /* bridge */ /* synthetic */ Object invoke() {
                                    m168223invoke();
                                    return Unit.f175455a;
                                }

                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                public final void m168223invoke() {
                                    snackbarData3.dismiss();
                                }
                            };
                            composer2.mo14902E(objMo14909L);
                        }
                        IconButtonKt.m11864e((Function0) objMo14909L, null, false, null, null, ComposableSingletons$SnackbarKt.f17074a.m11340a(), composer2, 196608, 30);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m12929b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54);
            } else {
                composableLambdaM16516e2 = null;
            }
            composerMo14944y.mo14933n();
            int i110 = i5 << 3;
            m12912c(PaddingKt.m5391i(modifier3, C1840Dp.m23553h(12)), composableLambdaM16516e, composableLambdaM16516e2, z4, shapeM12888f, jM12885c, jM12886d, j10, jM12887e, ComposableLambdaKt.m16516e(-1266389126, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$3
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m12925b(Composer composer2, int i111) {
                    if ((i111 & 3) == 2 && composer2.mo14921b()) {
                        composer2.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1266389126, i111, -1, "androidx.compose.material3.Snackbar.<anonymous> (Snackbar.kt:251)");
                    }
                    TextKt.m13179c(snackbarData2.getVisuals().getCom.bytedance.sdk.component.pglcrypt.PglCryptUtils.KEY_MESSAGE java.lang.String(), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer2, 0, 0, 131070);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m12925b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54), composerMo14944y, (i110 & 3670016) | (i110 & 7168) | DriveFile.MODE_READ_WRITE | (57344 & i110) | (458752 & i110) | (29360128 & i5) | (i5 & 234881024), 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            j11 = jM12883a;
            z5 = z4;
            shape3 = shapeM12888f;
            modifier2 = modifier3;
        } else {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i12 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    z4 = false;
                } else {
                    z4 = z3;
                }
                if ((i4 & 8) != 0) {
                    shapeM12888f = SnackbarDefaults.f20533a.m12888f(composerMo14944y, 6);
                    i5 &= -7169;
                } else {
                    shapeM12888f = shape2;
                }
                if ((i4 & 16) != 0) {
                    jM12885c = SnackbarDefaults.f20533a.m12885c(composerMo14944y, 6);
                    i5 &= -57345;
                } else {
                    jM12885c = j8;
                }
                if ((i4 & 32) != 0) {
                    jM12886d = SnackbarDefaults.f20533a.m12886d(composerMo14944y, 6);
                    i5 &= -458753;
                } else {
                    jM12886d = j9;
                }
                if ((i4 & 64) != 0) {
                    jM12883a = SnackbarDefaults.f20533a.m12883a(composerMo14944y, 6);
                    i5 &= -3670017;
                } else {
                    jM12883a = j5;
                }
                if ((i4 & 128) != 0) {
                    jM12884b = SnackbarDefaults.f20533a.m12884b(composerMo14944y, 6);
                    i5 &= -29360129;
                } else {
                    jM12884b = j6;
                }
                if ((i4 & 256) != 0) {
                    i5 &= -234881025;
                    j10 = jM12884b;
                    jM12887e = SnackbarDefaults.f20533a.m12887e(composerMo14944y, 6);
                } else {
                    jM12887e = j7;
                    j10 = jM12884b;
                }
            } else {
                if (i12 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    z4 = false;
                } else {
                    z4 = z3;
                }
                if ((i4 & 8) != 0) {
                    shapeM12888f = SnackbarDefaults.f20533a.m12888f(composerMo14944y, 6);
                    i5 &= -7169;
                } else {
                    shapeM12888f = shape2;
                }
                if ((i4 & 16) != 0) {
                    jM12885c = SnackbarDefaults.f20533a.m12885c(composerMo14944y, 6);
                    i5 &= -57345;
                } else {
                    jM12885c = j8;
                }
                if ((i4 & 32) != 0) {
                    jM12886d = SnackbarDefaults.f20533a.m12886d(composerMo14944y, 6);
                    i5 &= -458753;
                } else {
                    jM12886d = j9;
                }
                if ((i4 & 64) != 0) {
                    jM12883a = SnackbarDefaults.f20533a.m12883a(composerMo14944y, 6);
                    i5 &= -3670017;
                } else {
                    jM12883a = j5;
                }
                if ((i4 & 128) != 0) {
                    jM12884b = SnackbarDefaults.f20533a.m12884b(composerMo14944y, 6);
                    i5 &= -29360129;
                } else {
                    jM12884b = j6;
                }
                if ((i4 & 256) != 0) {
                    i5 &= -234881025;
                    j10 = jM12884b;
                    jM12887e = SnackbarDefaults.f20533a.m12887e(composerMo14944y, 6);
                } else {
                    jM12887e = j7;
                    j10 = jM12884b;
                }
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(274621471, i5, -1, "androidx.compose.material3.Snackbar (Snackbar.kt:211)");
            }
            actionLabel = snackbarData.getVisuals().getActionLabel();
            composerMo14944y.mo14936q(1561344786);
            if (actionLabel != null) {
                snackbarData2 = snackbarData;
                composableLambdaM16516e = ComposableLambdaKt.m16516e(-1378313599, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$actionComposable$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12927b(Composer composer2, int i111) {
                        if ((i111 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1378313599, i111, -1, "androidx.compose.material3.Snackbar.<anonymous> (Snackbar.kt:216)");
                        }
                        ButtonColors buttonColorsM10967z = ButtonDefaults.f16358a.m10967z(0L, jM12883a, 0L, 0L, composer2, 24576, 13);
                        boolean zMo14935p = composer2.mo14935p(snackbarData2);
                        final SnackbarData snackbarData3 = snackbarData2;
                        Object objMo14909L = composer2.mo14909L();
                        if (zMo14935p || objMo14909L == Composer.INSTANCE.m14946a()) {
                            objMo14909L = new Function0<Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$actionComposable$1$1$1
                                {
                                    super(0);
                                }

                                @Override // kotlin.jvm.functions.Function0
                                public /* bridge */ /* synthetic */ Object invoke() {
                                    m168222invoke();
                                    return Unit.f175455a;
                                }

                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                public final void m168222invoke() {
                                    snackbarData3.mo12881a();
                                }
                            };
                            composer2.mo14902E(objMo14909L);
                        }
                        Function0 function0 = (Function0) objMo14909L;
                        final String str = actionLabel;
                        ButtonKt.m10978e(function0, null, false, null, buttonColorsM10967z, null, null, null, null, ComposableLambdaKt.m16516e(521110564, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$actionComposable$1.2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(3);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12928b(RowScope rowScope, Composer composer3, int i112) {
                                if ((i112 & 17) == 16 && composer3.mo14921b()) {
                                    composer3.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(521110564, i112, -1, "androidx.compose.material3.Snackbar.<anonymous>.<anonymous> (Snackbar.kt:219)");
                                }
                                TextKt.m13179c(str, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer3, 0, 0, 131070);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                m12928b((RowScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                                return Unit.f175455a;
                            }
                        }, composer2, 54), composer2, DriveFile.MODE_READ_WRITE, 494);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m12927b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54);
            } else {
                snackbarData2 = snackbarData;
                composableLambdaM16516e = null;
            }
            composerMo14944y.mo14933n();
            composerMo14944y.mo14936q(1561358724);
            if (snackbarData.getVisuals().getWithDismissAction()) {
                composableLambdaM16516e2 = ComposableLambdaKt.m16516e(-1812633777, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$dismissActionComposable$1
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12929b(Composer composer2, int i111) {
                        if ((i111 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1812633777, i111, -1, "androidx.compose.material3.Snackbar.<anonymous> (Snackbar.kt:228)");
                        }
                        boolean zMo14935p = composer2.mo14935p(snackbarData2);
                        final SnackbarData snackbarData3 = snackbarData2;
                        Object objMo14909L = composer2.mo14909L();
                        if (zMo14935p || objMo14909L == Composer.INSTANCE.m14946a()) {
                            objMo14909L = new Function0<Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$dismissActionComposable$1$1$1
                                {
                                    super(0);
                                }

                                @Override // kotlin.jvm.functions.Function0
                                public /* bridge */ /* synthetic */ Object invoke() {
                                    m168223invoke();
                                    return Unit.f175455a;
                                }

                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                public final void m168223invoke() {
                                    snackbarData3.dismiss();
                                }
                            };
                            composer2.mo14902E(objMo14909L);
                        }
                        IconButtonKt.m11864e((Function0) objMo14909L, null, false, null, null, ComposableSingletons$SnackbarKt.f17074a.m11340a(), composer2, 196608, 30);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m12929b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54);
            } else {
                composableLambdaM16516e2 = null;
            }
            composerMo14944y.mo14933n();
            int i111 = i5 << 3;
            m12912c(PaddingKt.m5391i(modifier3, C1840Dp.m23553h(12)), composableLambdaM16516e, composableLambdaM16516e2, z4, shapeM12888f, jM12885c, jM12886d, j10, jM12887e, ComposableLambdaKt.m16516e(-1266389126, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$3
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m12925b(Composer composer2, int i112) {
                    if ((i112 & 3) == 2 && composer2.mo14921b()) {
                        composer2.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1266389126, i112, -1, "androidx.compose.material3.Snackbar.<anonymous> (Snackbar.kt:251)");
                    }
                    TextKt.m13179c(snackbarData2.getVisuals().getCom.bytedance.sdk.component.pglcrypt.PglCryptUtils.KEY_MESSAGE java.lang.String(), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer2, 0, 0, 131070);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m12925b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54), composerMo14944y, (i111 & 3670016) | (i111 & 7168) | DriveFile.MODE_READ_WRITE | (57344 & i111) | (458752 & i111) | (29360128 & i5) | (i5 & 234881024), 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            j11 = jM12883a;
            z5 = z4;
            shape3 = shapeM12888f;
            modifier2 = modifier3;
        }
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            final Modifier modifier7 = modifier2;
            final long j117 = jM12885c;
            final long j118 = jM12886d;
            final long j119 = j11;
            final long j1110 = j10;
            final long j1111 = jM12887e;
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$4
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m12926b(Composer composer2, int i112) {
                    SnackbarKt.m12913d(snackbarData, modifier7, z5, shape3, j117, j118, j119, j1110, j1111, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m12926b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }
}
