package androidx.compose.material;

import androidx.compose.foundation.layout.AlignmentLineKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.p005ui.Alignment;
import androidx.compose.p005ui.ComposedModifierKt;
import androidx.compose.p005ui.Modifier;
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
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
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

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0019\u001ax\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0015\b\u0002\u0010\u0005\u001a\u000f\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002¢\u0006\u0002\b\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\u000e\u001a\u00020\r2\u0011\u0010\u000f\u001a\r\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0002\b\u0004H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a`\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\u0014\u001a\u00020\n2\b\b\u0002\u0010\u000e\u001a\u00020\rH\u0007ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016\u001a\"\u0010\u0017\u001a\u00020\u00032\u0011\u0010\u000f\u001a\r\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0002\b\u0004H\u0003¢\u0006\u0004\b\u0017\u0010\u0018\u001a5\u0010\u001a\u001a\u00020\u00032\u0011\u0010\u0019\u001a\r\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0002\b\u00042\u0011\u0010\u0005\u001a\r\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0002\b\u0004H\u0003¢\u0006\u0004\b\u001a\u0010\u001b\u001a5\u0010\u001c\u001a\u00020\u00032\u0011\u0010\u0019\u001a\r\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0002\b\u00042\u0011\u0010\u0005\u001a\r\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0002\b\u0004H\u0003¢\u0006\u0004\b\u001c\u0010\u001b\"\u0014\u0010\u001e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001d\"\u0014\u0010\u001f\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d\"\u0014\u0010 \u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u001d\"\u0014\u0010!\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u001d\"\u0014\u0010\"\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u001d\"\u0014\u0010$\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010\u001d\"\u0014\u0010&\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010\u001d\"\u0014\u0010(\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010\u001d\"\u0014\u0010*\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010\u001d\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006+"}, m150671d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function0;", "", "Landroidx/compose/runtime/Composable;", "action", "", "actionOnNewLine", "Landroidx/compose/ui/graphics/Shape;", "shape", "Landroidx/compose/ui/graphics/Color;", TtmlNode.ATTR_TTS_BACKGROUND_COLOR, "contentColor", "Landroidx/compose/ui/unit/Dp;", "elevation", "content", "c", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/ui/graphics/Shape;JJFLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/material/SnackbarData;", "snackbarData", "actionColor", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroidx/compose/material/SnackbarData;Landroidx/compose/ui/Modifier;ZLandroidx/compose/ui/graphics/Shape;JJJFLandroidx/compose/runtime/Composer;II)V", "e", "(Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "text", "a", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "F", "HeightToFirstLine", "HorizontalSpacing", "HorizontalSpacingButtonSide", "SeparateButtonExtraY", "SnackbarVerticalPadding", "f", "TextEndExtraSpacing", "g", "LongButtonVerticalOffset", "h", "SnackbarMinHeightOneLine", "i", "SnackbarMinHeightTwoLines", "material_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class SnackbarKt {

    /* JADX INFO: renamed from: c */
    private static final float f14409c;

    /* JADX INFO: renamed from: f */
    private static final float f14412f;

    /* JADX INFO: renamed from: a */
    private static final float f14407a = C1840Dp.m23553h(30);

    /* JADX INFO: renamed from: b */
    private static final float f14408b = C1840Dp.m23553h(16);

    /* JADX INFO: renamed from: d */
    private static final float f14410d = C1840Dp.m23553h(2);

    /* JADX INFO: renamed from: e */
    private static final float f14411e = C1840Dp.m23553h(6);

    /* JADX INFO: renamed from: g */
    private static final float f14413g = C1840Dp.m23553h(12);

    /* JADX INFO: renamed from: h */
    private static final float f14414h = C1840Dp.m23553h(48);

    /* JADX INFO: renamed from: i */
    private static final float f14415i = C1840Dp.m23553h(68);

    static {
        float f3 = 8;
        f14409c = C1840Dp.m23553h(f3);
        f14412f = C1840Dp.m23553h(f3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m10130a(final Function2 function2, final Function2 function3, Composer composer, final int i3) {
        int i4;
        Composer composerMo14944y = composer.mo14944y(-1229075900);
        if ((i3 & 6) == 0) {
            i4 = (composerMo14944y.mo14911N(function2) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= composerMo14944y.mo14911N(function3) ? 32 : 16;
        }
        if ((i4 & 19) == 18 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
        } else {
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-1229075900, i4, -1, "androidx.compose.material.NewLineButtonSnackbar (Snackbar.kt:293)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM5462h = SizeKt.m5462h(companion, 0.0f, 1, null);
            float f3 = f14408b;
            float f4 = f14409c;
            Modifier modifierM5395m = PaddingKt.m5395m(modifierM5462h, f3, 0.0f, f4, f14410d, 2, null);
            Arrangement.Vertical verticalM5027h = Arrangement.f7231a.m5027h();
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
            Modifier modifierM5395m2 = PaddingKt.m5395m(AlignmentLineKt.m4989g(companion, f14407a, f14413g), 0.0f, 0.0f, f4, 0.0f, 11, null);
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
            Modifier modifierMo5109b = columnScopeInstance.mo5109b(companion, companion2.m16918j());
            MeasurePolicy measurePolicyM5080h2 = BoxKt.m5080h(companion2.m16923o(), false);
            int iM14891a3 = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d3 = composerMo14944y.mo14923d();
            Modifier modifierM16934e3 = ComposedModifierKt.m16934e(composerMo14944y, modifierMo5109b);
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
            function3.invoke(composerMo14944y, Integer.valueOf((i4 >> 3) & 14));
            composerMo14944y.mo14926g();
            composerMo14944y.mo14926g();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        ScopeUpdateScope scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.SnackbarKt$NewLineButtonSnackbar$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m10142b(Composer composer2, int i5) {
                    SnackbarKt.m10130a(function2, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1));
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m10142b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final void m10131b(final Function2 function2, final Function2 function3, Composer composer, final int i3) {
        int i4;
        Composer composerMo14944y = composer.mo14944y(-534813202);
        if ((i3 & 6) == 0) {
            i4 = (composerMo14944y.mo14911N(function2) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= composerMo14944y.mo14911N(function3) ? 32 : 16;
        }
        if ((i4 & 19) == 18 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
        } else {
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-534813202, i4, -1, "androidx.compose.material.OneRowSnackbar (Snackbar.kt:314)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM5395m = PaddingKt.m5395m(companion, f14408b, 0.0f, f14409c, 0.0f, 10, null);
            Object objMo14909L = composerMo14944y.mo14909L();
            final String str = "text";
            final String str2 = "action";
            if (objMo14909L == Composer.INSTANCE.m14946a()) {
                objMo14909L = new MeasurePolicy() { // from class: androidx.compose.material.SnackbarKt$OneRowSnackbar$2$1
                    @Override // androidx.compose.p005ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: a */
                    public final MeasureResult mo2693a(MeasureScope measureScope, List list, long j3) {
                        final int i5;
                        final int height;
                        int iMax;
                        String str3 = str2;
                        int size = list.size();
                        for (int i6 = 0; i6 < size; i6++) {
                            Measurable measurable = (Measurable) list.get(i6);
                            if (Intrinsics.m151739e(LayoutIdKt.m19666a(measurable), str3)) {
                                final Placeable placeableMo19637f0 = measurable.mo19637f0(j3);
                                int iD = RangesKt.m151903d((Constraints.m23518l(j3) - placeableMo19637f0.getWidth()) - measureScope.mo4391b1(SnackbarKt.f14412f), Constraints.m23520n(j3));
                                String str4 = str;
                                int size2 = list.size();
                                for (int i7 = 0; i7 < size2; i7++) {
                                    Measurable measurable2 = (Measurable) list.get(i7);
                                    if (Intrinsics.m151739e(LayoutIdKt.m19666a(measurable2), str4)) {
                                        final Placeable placeableMo19637f1 = measurable2.mo19637f0(Constraints.m23510d(j3, 0, iD, 0, 0, 9, null));
                                        int iMo19640g0 = placeableMo19637f1.mo19640g0(androidx.compose.p005ui.layout.AlignmentLineKt.m19572a());
                                        int iMo19640g1 = placeableMo19637f1.mo19640g0(androidx.compose.p005ui.layout.AlignmentLineKt.m19573b());
                                        boolean z2 = true;
                                        boolean z3 = (iMo19640g0 == Integer.MIN_VALUE || iMo19640g1 == Integer.MIN_VALUE) ? false : true;
                                        if (iMo19640g0 != iMo19640g1 && z3) {
                                            z2 = false;
                                        }
                                        final int iM23518l = Constraints.m23518l(j3) - placeableMo19637f0.getWidth();
                                        if (z2) {
                                            iMax = Math.max(measureScope.mo4391b1(SnackbarKt.f14414h), placeableMo19637f0.getHeight());
                                            int height2 = (iMax - placeableMo19637f1.getHeight()) / 2;
                                            int iMo19640g2 = placeableMo19637f0.mo19640g0(androidx.compose.p005ui.layout.AlignmentLineKt.m19572a());
                                            height = iMo19640g2 != Integer.MIN_VALUE ? (iMo19640g0 + height2) - iMo19640g2 : 0;
                                            i5 = height2;
                                        } else {
                                            int iMo4391b1 = measureScope.mo4391b1(SnackbarKt.f14407a) - iMo19640g0;
                                            int iMax2 = Math.max(measureScope.mo4391b1(SnackbarKt.f14415i), placeableMo19637f1.getHeight() + iMo4391b1);
                                            i5 = iMo4391b1;
                                            height = (iMax2 - placeableMo19637f0.getHeight()) / 2;
                                            iMax = iMax2;
                                        }
                                        return AbstractC1627e.m19872b(measureScope, Constraints.m23518l(j3), iMax, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.material.SnackbarKt$OneRowSnackbar$2$1.2
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            {
                                                super(1);
                                            }

                                            /* JADX INFO: renamed from: b */
                                            public final void m10143b(Placeable.PlacementScope placementScope) {
                                                Placeable.PlacementScope.m19800m(placementScope, placeableMo19637f1, 0, i5, 0.0f, 4, null);
                                                Placeable.PlacementScope.m19800m(placementScope, placeableMo19637f0, iM23518l, height, 0.0f, 4, null);
                                            }

                                            @Override // kotlin.jvm.functions.Function1
                                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                                m10143b((Placeable.PlacementScope) obj);
                                                return Unit.f175455a;
                                            }
                                        }, 4, null);
                                    }
                                }
                                throw new NoSuchElementException("Collection contains no element matching the predicate.");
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
            Modifier modifierM5393k = PaddingKt.m5393k(LayoutIdKt.m19667b(companion, "text"), 0.0f, f14411e, 1, null);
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
            function3.invoke(composerMo14944y, Integer.valueOf((i4 >> 3) & 14));
            composerMo14944y.mo14926g();
            composerMo14944y.mo14926g();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        ScopeUpdateScope scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.SnackbarKt$OneRowSnackbar$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m10144b(Composer composer2, int i5) {
                    SnackbarKt.m10131b(function2, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1));
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m10144b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:108:0x0136 A[PHI: r0 r2 r4 r5 r6 r8 r13
      0x0136: PHI (r0v15 androidx.compose.ui.Modifier) = (r0v12 androidx.compose.ui.Modifier), (r0v20 androidx.compose.ui.Modifier) binds: [B:128:0x017f, B:107:0x0130] A[DONT_GENERATE, DONT_INLINE]
      0x0136: PHI (r2v14 boolean) = (r2v2 boolean), (r2v15 boolean) binds: [B:128:0x017f, B:107:0x0130] A[DONT_GENERATE, DONT_INLINE]
      0x0136: PHI (r4v26 int) = (r4v20 int), (r4v29 int) binds: [B:128:0x017f, B:107:0x0130] A[DONT_GENERATE, DONT_INLINE]
      0x0136: PHI (r5v8 androidx.compose.ui.graphics.Shape) = (r5v3 androidx.compose.ui.graphics.Shape), (r5v9 androidx.compose.ui.graphics.Shape) binds: [B:128:0x017f, B:107:0x0130] A[DONT_GENERATE, DONT_INLINE]
      0x0136: PHI (r6v6 kotlin.jvm.functions.Function2) = (r6v3 kotlin.jvm.functions.Function2), (r6v2 kotlin.jvm.functions.Function2) binds: [B:128:0x017f, B:107:0x0130] A[DONT_GENERATE, DONT_INLINE]
      0x0136: PHI (r8v9 long) = (r8v4 long), (r8v3 long) binds: [B:128:0x017f, B:107:0x0130] A[DONT_GENERATE, DONT_INLINE]
      0x0136: PHI (r13v11 long) = (r13v3 long), (r13v2 long) binds: [B:128:0x017f, B:107:0x0130] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:110:0x013e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:111:0x0140  */
    /* JADX WARN: Code duplicated, block: B:112:0x0143  */
    /* JADX WARN: Code duplicated, block: B:114:0x0147  */
    /* JADX WARN: Code duplicated, block: B:116:0x014b  */
    /* JADX WARN: Code duplicated, block: B:117:0x014d  */
    /* JADX WARN: Code duplicated, block: B:120:0x0154  */
    /* JADX WARN: Code duplicated, block: B:121:0x0161  */
    /* JADX WARN: Code duplicated, block: B:124:0x0167  */
    /* JADX WARN: Code duplicated, block: B:127:0x0173  */
    /* JADX WARN: Code duplicated, block: B:129:0x0181  */
    /* JADX WARN: Code duplicated, block: B:132:0x0191  */
    /* JADX WARN: Code duplicated, block: B:135:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:139:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:141:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x004c  */
    /* JADX WARN: Code duplicated, block: B:28:0x0051  */
    /* JADX WARN: Code duplicated, block: B:30:0x0055  */
    /* JADX WARN: Code duplicated, block: B:32:0x005d  */
    /* JADX WARN: Code duplicated, block: B:33:0x0060  */
    /* JADX WARN: Code duplicated, block: B:37:0x0067  */
    /* JADX WARN: Code duplicated, block: B:39:0x006b  */
    /* JADX WARN: Code duplicated, block: B:42:0x0076 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:45:0x007c  */
    /* JADX WARN: Code duplicated, block: B:48:0x0082  */
    /* JADX WARN: Code duplicated, block: B:50:0x0086  */
    /* JADX WARN: Code duplicated, block: B:52:0x008e  */
    /* JADX WARN: Code duplicated, block: B:53:0x0091  */
    /* JADX WARN: Code duplicated, block: B:56:0x0097  */
    /* JADX WARN: Code duplicated, block: B:59:0x009e  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:64:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:66:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:69:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:70:0x00be  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:74:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:75:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:79:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:80:0x00da  */
    /* JADX WARN: Code duplicated, block: B:82:0x00de  */
    /* JADX WARN: Code duplicated, block: B:84:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:85:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:89:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:93:0x0108  */
    /* JADX WARN: Code duplicated, block: B:95:0x0115  */
    /* JADX INFO: renamed from: c */
    public static final void m10132c(Modifier modifier, Function2 function2, boolean z2, Shape shape, long j3, long j4, float f3, final Function2 function3, Composer composer, final int i3, final int i4) {
        int i5;
        final Function2 function4;
        int i6;
        int i7;
        long jM10109a;
        long jM9420n;
        int i8;
        int i9;
        int i10;
        Modifier modifier2;
        final boolean z3;
        Shape small;
        float fM23553h;
        int i11;
        Modifier modifier3;
        final Shape shape2;
        final boolean z4;
        final float f4;
        final long j5;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        int i12;
        int i13;
        Composer composerMo14944y = composer.mo14944y(-558258760);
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
                function4 = function2;
                i5 |= composerMo14944y.mo14911N(function4) ? 32 : 16;
            }
            i6 = i4 & 4;
            if (i6 != 0) {
                if ((i3 & 384) == 0) {
                    if (composerMo14944y.mo14938s(z2)) {
                        i7 = 256;
                    } else {
                        i7 = 128;
                    }
                    i5 |= i7;
                }
                if ((i3 & 3072) != 0) {
                    i5 |= ((i4 & 8) == 0 || !composerMo14944y.mo14935p(shape)) ? 1024 : C13781a.f101803n;
                }
                if ((i3 & 24576) == 0) {
                    if ((i4 & 16) == 0) {
                        jM10109a = j3;
                        if (composerMo14944y.mo14941v(jM10109a)) {
                            i13 = Http2.INITIAL_MAX_FRAME_SIZE;
                        }
                        i5 |= i13;
                    } else {
                        jM10109a = j3;
                    }
                    i13 = Segment.SIZE;
                    i5 |= i13;
                } else {
                    jM10109a = j3;
                }
                if ((196608 & i3) == 0) {
                    jM9420n = j4;
                    if ((i4 & 32) == 0 || !composerMo14944y.mo14941v(jM9420n)) {
                        i12 = 65536;
                    } else {
                        i12 = 131072;
                    }
                    i5 |= i12;
                } else {
                    jM9420n = j4;
                }
                i8 = i4 & 64;
                if (i8 != 0) {
                    i5 |= 1572864;
                } else if ((i3 & 1572864) == 0) {
                    if (composerMo14944y.mo14939t(f3)) {
                        i9 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i9 = 524288;
                    }
                    i5 |= i9;
                }
                if ((i4 & 128) != 0) {
                    i5 |= 12582912;
                } else if ((i3 & 12582912) == 0) {
                    if (composerMo14944y.mo14911N(function3)) {
                        i10 = 8388608;
                    } else {
                        i10 = 4194304;
                    }
                    i5 |= i10;
                }
                if ((4793491 & i5) == 4793490 || !composerMo14944y.mo14921b()) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0 || composerMo14944y.mo14931l()) {
                        if (i14 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i15 != 0) {
                            function4 = null;
                        }
                        if (i6 != 0) {
                            z3 = false;
                        } else {
                            z3 = z2;
                        }
                        if ((i4 & 8) != 0) {
                            small = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getSmall();
                            i5 &= -7169;
                        } else {
                            small = shape;
                        }
                        if ((i4 & 16) != 0) {
                            jM10109a = SnackbarDefaults.f14352a.m10109a(composerMo14944y, 6);
                            i5 &= -57345;
                        }
                        if ((i4 & 32) != 0) {
                            jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                            i5 = (-458753) & i5;
                        }
                        if (i8 != 0) {
                            fM23553h = C1840Dp.m23553h(6);
                        }
                        long j6 = jM10109a;
                        i11 = i5;
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-558258760, i11, -1, "androidx.compose.material.Snackbar (Snackbar.kt:92)");
                        }
                        boolean z5 = z3;
                        int i16 = i11 >> 6;
                        SurfaceKt.m10177a(modifier2, small, j6, jM9420n, null, fM23553h, ComposableLambdaKt.m16516e(-2084221700, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.SnackbarKt$Snackbar$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m10145b(Composer composer2, int i17) {
                                if ((i17 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-2084221700, i17, -1, "androidx.compose.material.Snackbar.<anonymous> (Snackbar.kt:100)");
                                }
                                ProvidedValue providedValueM15383d = ContentAlphaKt.m9481a().m15383d(Float.valueOf(ContentAlpha.f12829a.m9479c(composer2, 6)));
                                final Function2 function5 = function4;
                                final Function2 function6 = function3;
                                final boolean z6 = z3;
                                CompositionLocalKt.m15169b(providedValueM15383d, ComposableLambdaKt.m16516e(1939362236, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.SnackbarKt$Snackbar$1.1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m10146b(Composer composer3, int i18) {
                                        if ((i18 & 3) == 2 && composer3.mo14921b()) {
                                            composer3.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(1939362236, i18, -1, "androidx.compose.material.Snackbar.<anonymous>.<anonymous> (Snackbar.kt:101)");
                                        }
                                        TextStyle body2 = MaterialTheme.f13391a.m9758c(composer3, 6).getBody2();
                                        final Function2 function7 = function5;
                                        final Function2 function8 = function6;
                                        final boolean z7 = z6;
                                        TextKt.m10465a(body2, ComposableLambdaKt.m16516e(225114541, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.SnackbarKt.Snackbar.1.1.1
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            {
                                                super(2);
                                            }

                                            /* JADX INFO: renamed from: b */
                                            public final void m10147b(Composer composer4, int i19) {
                                                if ((i19 & 3) == 2 && composer4.mo14921b()) {
                                                    composer4.mo14930k();
                                                    return;
                                                }
                                                if (ComposerKt.m15069J()) {
                                                    ComposerKt.m15078S(225114541, i19, -1, "androidx.compose.material.Snackbar.<anonymous>.<anonymous>.<anonymous> (Snackbar.kt:103)");
                                                }
                                                if (function7 == null) {
                                                    composer4.mo14936q(1850967489);
                                                    SnackbarKt.m10134e(function8, composer4, 0);
                                                    composer4.mo14933n();
                                                } else if (z7) {
                                                    composer4.mo14936q(1850969582);
                                                    SnackbarKt.m10130a(function8, function7, composer4, 0);
                                                    composer4.mo14933n();
                                                } else {
                                                    composer4.mo14936q(1850971719);
                                                    SnackbarKt.m10131b(function8, function7, composer4, 0);
                                                    composer4.mo14933n();
                                                }
                                                if (ComposerKt.m15069J()) {
                                                    ComposerKt.m15077R();
                                                }
                                            }

                                            @Override // kotlin.jvm.functions.Function2
                                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                                m10147b((Composer) obj, ((Number) obj2).intValue());
                                                return Unit.f175455a;
                                            }
                                        }, composer3, 54), composer3, 48);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m10146b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composer2, 54), composer2, ProvidedValue.f24868i | 48);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m10145b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, (i11 & 14) | 1572864 | (i16 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i16 & 896) | (i16 & 7168) | ((i11 >> 3) & 458752), 16);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier3 = modifier2;
                        jM10109a = j6;
                        shape2 = small;
                        z4 = z5;
                        f4 = fM23553h;
                        j5 = jM9420n;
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
                        modifier2 = modifier;
                        z3 = z2;
                        small = shape;
                    }
                    fM23553h = f3;
                    long j7 = jM10109a;
                    i11 = i5;
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-558258760, i11, -1, "androidx.compose.material.Snackbar (Snackbar.kt:92)");
                    }
                    boolean z6 = z3;
                    int i17 = i11 >> 6;
                    SurfaceKt.m10177a(modifier2, small, j7, jM9420n, null, fM23553h, ComposableLambdaKt.m16516e(-2084221700, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.SnackbarKt$Snackbar$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m10145b(Composer composer2, int i18) {
                            if ((i18 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-2084221700, i18, -1, "androidx.compose.material.Snackbar.<anonymous> (Snackbar.kt:100)");
                            }
                            ProvidedValue providedValueM15383d = ContentAlphaKt.m9481a().m15383d(Float.valueOf(ContentAlpha.f12829a.m9479c(composer2, 6)));
                            final Function2 function5 = function4;
                            final Function2 function6 = function3;
                            final boolean z7 = z3;
                            CompositionLocalKt.m15169b(providedValueM15383d, ComposableLambdaKt.m16516e(1939362236, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.SnackbarKt$Snackbar$1.1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m10146b(Composer composer3, int i19) {
                                    if ((i19 & 3) == 2 && composer3.mo14921b()) {
                                        composer3.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(1939362236, i19, -1, "androidx.compose.material.Snackbar.<anonymous>.<anonymous> (Snackbar.kt:101)");
                                    }
                                    TextStyle body2 = MaterialTheme.f13391a.m9758c(composer3, 6).getBody2();
                                    final Function2 function7 = function5;
                                    final Function2 function8 = function6;
                                    final boolean z8 = z7;
                                    TextKt.m10465a(body2, ComposableLambdaKt.m16516e(225114541, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.SnackbarKt.Snackbar.1.1.1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(2);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m10147b(Composer composer4, int i110) {
                                            if ((i110 & 3) == 2 && composer4.mo14921b()) {
                                                composer4.mo14930k();
                                                return;
                                            }
                                            if (ComposerKt.m15069J()) {
                                                ComposerKt.m15078S(225114541, i110, -1, "androidx.compose.material.Snackbar.<anonymous>.<anonymous>.<anonymous> (Snackbar.kt:103)");
                                            }
                                            if (function7 == null) {
                                                composer4.mo14936q(1850967489);
                                                SnackbarKt.m10134e(function8, composer4, 0);
                                                composer4.mo14933n();
                                            } else if (z8) {
                                                composer4.mo14936q(1850969582);
                                                SnackbarKt.m10130a(function8, function7, composer4, 0);
                                                composer4.mo14933n();
                                            } else {
                                                composer4.mo14936q(1850971719);
                                                SnackbarKt.m10131b(function8, function7, composer4, 0);
                                                composer4.mo14933n();
                                            }
                                            if (ComposerKt.m15069J()) {
                                                ComposerKt.m15077R();
                                            }
                                        }

                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                            m10147b((Composer) obj, ((Number) obj2).intValue());
                                            return Unit.f175455a;
                                        }
                                    }, composer3, 54), composer3, 48);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m10146b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer2, 54), composer2, ProvidedValue.f24868i | 48);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m10145b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, (i11 & 14) | 1572864 | (i17 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i17 & 896) | (i17 & 7168) | ((i11 >> 3) & 458752), 16);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier3 = modifier2;
                    jM10109a = j7;
                    shape2 = small;
                    z4 = z6;
                    f4 = fM23553h;
                    j5 = jM9420n;
                } else {
                    composerMo14944y.mo14930k();
                    modifier3 = modifier;
                    z4 = z2;
                    shape2 = shape;
                    j5 = jM9420n;
                    f4 = f3;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier4 = modifier3;
                    final Function2 function5 = function4;
                    final long j8 = jM10109a;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.SnackbarKt$Snackbar$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m10148b(Composer composer2, int i18) {
                            SnackbarKt.m10132c(modifier4, function5, z4, shape2, j8, j5, f4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m10148b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 384;
            if ((i3 & 3072) != 0) {
                i5 |= ((i4 & 8) == 0 || !composerMo14944y.mo14935p(shape)) ? 1024 : C13781a.f101803n;
            }
            if ((i3 & 24576) == 0) {
                if ((i4 & 16) == 0) {
                    jM10109a = j3;
                    if (composerMo14944y.mo14941v(jM10109a)) {
                        i13 = Http2.INITIAL_MAX_FRAME_SIZE;
                    }
                    i5 |= i13;
                } else {
                    jM10109a = j3;
                }
                i13 = Segment.SIZE;
                i5 |= i13;
            } else {
                jM10109a = j3;
            }
            if ((196608 & i3) == 0) {
                jM9420n = j4;
                if ((i4 & 32) == 0) {
                    i12 = 65536;
                } else {
                    i12 = 65536;
                }
                i5 |= i12;
            } else {
                jM9420n = j4;
            }
            i8 = i4 & 64;
            if (i8 != 0) {
                i5 |= 1572864;
            } else if ((i3 & 1572864) == 0) {
                if (composerMo14944y.mo14939t(f3)) {
                    i9 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                } else {
                    i9 = 524288;
                }
                i5 |= i9;
            }
            if ((i4 & 128) != 0) {
                i5 |= 12582912;
            } else if ((i3 & 12582912) == 0) {
                if (composerMo14944y.mo14911N(function3)) {
                    i10 = 8388608;
                } else {
                    i10 = 4194304;
                }
                i5 |= i10;
            }
            if ((4793491 & i5) == 4793490) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i14 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i15 != 0) {
                        function4 = null;
                    }
                    if (i6 != 0) {
                        z3 = false;
                    } else {
                        z3 = z2;
                    }
                    if ((i4 & 8) != 0) {
                        small = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getSmall();
                        i5 &= -7169;
                    } else {
                        small = shape;
                    }
                    if ((i4 & 16) != 0) {
                        jM10109a = SnackbarDefaults.f14352a.m10109a(composerMo14944y, 6);
                        i5 &= -57345;
                    }
                    if ((i4 & 32) != 0) {
                        jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                        i5 = (-458753) & i5;
                    }
                    if (i8 != 0) {
                        fM23553h = C1840Dp.m23553h(6);
                    } else {
                        fM23553h = f3;
                    }
                } else {
                    if (i14 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i15 != 0) {
                        function4 = null;
                    }
                    if (i6 != 0) {
                        z3 = false;
                    } else {
                        z3 = z2;
                    }
                    if ((i4 & 8) != 0) {
                        small = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getSmall();
                        i5 &= -7169;
                    } else {
                        small = shape;
                    }
                    if ((i4 & 16) != 0) {
                        jM10109a = SnackbarDefaults.f14352a.m10109a(composerMo14944y, 6);
                        i5 &= -57345;
                    }
                    if ((i4 & 32) != 0) {
                        jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                        i5 = (-458753) & i5;
                    }
                    if (i8 != 0) {
                        fM23553h = C1840Dp.m23553h(6);
                    } else {
                        fM23553h = f3;
                    }
                }
                long j9 = jM10109a;
                i11 = i5;
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-558258760, i11, -1, "androidx.compose.material.Snackbar (Snackbar.kt:92)");
                }
                boolean z7 = z3;
                int i18 = i11 >> 6;
                SurfaceKt.m10177a(modifier2, small, j9, jM9420n, null, fM23553h, ComposableLambdaKt.m16516e(-2084221700, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.SnackbarKt$Snackbar$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m10145b(Composer composer2, int i19) {
                        if ((i19 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-2084221700, i19, -1, "androidx.compose.material.Snackbar.<anonymous> (Snackbar.kt:100)");
                        }
                        ProvidedValue providedValueM15383d = ContentAlphaKt.m9481a().m15383d(Float.valueOf(ContentAlpha.f12829a.m9479c(composer2, 6)));
                        final Function2 function6 = function4;
                        final Function2 function7 = function3;
                        final boolean z8 = z3;
                        CompositionLocalKt.m15169b(providedValueM15383d, ComposableLambdaKt.m16516e(1939362236, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.SnackbarKt$Snackbar$1.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m10146b(Composer composer3, int i110) {
                                if ((i110 & 3) == 2 && composer3.mo14921b()) {
                                    composer3.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(1939362236, i110, -1, "androidx.compose.material.Snackbar.<anonymous>.<anonymous> (Snackbar.kt:101)");
                                }
                                TextStyle body2 = MaterialTheme.f13391a.m9758c(composer3, 6).getBody2();
                                final Function2 function8 = function6;
                                final Function2 function9 = function7;
                                final boolean z9 = z8;
                                TextKt.m10465a(body2, ComposableLambdaKt.m16516e(225114541, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.SnackbarKt.Snackbar.1.1.1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m10147b(Composer composer4, int i111) {
                                        if ((i111 & 3) == 2 && composer4.mo14921b()) {
                                            composer4.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(225114541, i111, -1, "androidx.compose.material.Snackbar.<anonymous>.<anonymous>.<anonymous> (Snackbar.kt:103)");
                                        }
                                        if (function8 == null) {
                                            composer4.mo14936q(1850967489);
                                            SnackbarKt.m10134e(function9, composer4, 0);
                                            composer4.mo14933n();
                                        } else if (z9) {
                                            composer4.mo14936q(1850969582);
                                            SnackbarKt.m10130a(function9, function8, composer4, 0);
                                            composer4.mo14933n();
                                        } else {
                                            composer4.mo14936q(1850971719);
                                            SnackbarKt.m10131b(function9, function8, composer4, 0);
                                            composer4.mo14933n();
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m10147b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composer3, 54), composer3, 48);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m10146b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composer2, 54), composer2, ProvidedValue.f24868i | 48);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m10145b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, (i11 & 14) | 1572864 | (i18 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i18 & 896) | (i18 & 7168) | ((i11 >> 3) & 458752), 16);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier3 = modifier2;
                jM10109a = j9;
                shape2 = small;
                z4 = z7;
                f4 = fM23553h;
                j5 = jM9420n;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i14 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i15 != 0) {
                        function4 = null;
                    }
                    if (i6 != 0) {
                        z3 = false;
                    } else {
                        z3 = z2;
                    }
                    if ((i4 & 8) != 0) {
                        small = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getSmall();
                        i5 &= -7169;
                    } else {
                        small = shape;
                    }
                    if ((i4 & 16) != 0) {
                        jM10109a = SnackbarDefaults.f14352a.m10109a(composerMo14944y, 6);
                        i5 &= -57345;
                    }
                    if ((i4 & 32) != 0) {
                        jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                        i5 = (-458753) & i5;
                    }
                    if (i8 != 0) {
                        fM23553h = C1840Dp.m23553h(6);
                    } else {
                        fM23553h = f3;
                    }
                } else {
                    if (i14 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i15 != 0) {
                        function4 = null;
                    }
                    if (i6 != 0) {
                        z3 = false;
                    } else {
                        z3 = z2;
                    }
                    if ((i4 & 8) != 0) {
                        small = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getSmall();
                        i5 &= -7169;
                    } else {
                        small = shape;
                    }
                    if ((i4 & 16) != 0) {
                        jM10109a = SnackbarDefaults.f14352a.m10109a(composerMo14944y, 6);
                        i5 &= -57345;
                    }
                    if ((i4 & 32) != 0) {
                        jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                        i5 = (-458753) & i5;
                    }
                    if (i8 != 0) {
                        fM23553h = C1840Dp.m23553h(6);
                    } else {
                        fM23553h = f3;
                    }
                }
                long j10 = jM10109a;
                i11 = i5;
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-558258760, i11, -1, "androidx.compose.material.Snackbar (Snackbar.kt:92)");
                }
                boolean z8 = z3;
                int i19 = i11 >> 6;
                SurfaceKt.m10177a(modifier2, small, j10, jM9420n, null, fM23553h, ComposableLambdaKt.m16516e(-2084221700, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.SnackbarKt$Snackbar$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m10145b(Composer composer2, int i110) {
                        if ((i110 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-2084221700, i110, -1, "androidx.compose.material.Snackbar.<anonymous> (Snackbar.kt:100)");
                        }
                        ProvidedValue providedValueM15383d = ContentAlphaKt.m9481a().m15383d(Float.valueOf(ContentAlpha.f12829a.m9479c(composer2, 6)));
                        final Function2 function6 = function4;
                        final Function2 function7 = function3;
                        final boolean z9 = z3;
                        CompositionLocalKt.m15169b(providedValueM15383d, ComposableLambdaKt.m16516e(1939362236, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.SnackbarKt$Snackbar$1.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m10146b(Composer composer3, int i111) {
                                if ((i111 & 3) == 2 && composer3.mo14921b()) {
                                    composer3.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(1939362236, i111, -1, "androidx.compose.material.Snackbar.<anonymous>.<anonymous> (Snackbar.kt:101)");
                                }
                                TextStyle body2 = MaterialTheme.f13391a.m9758c(composer3, 6).getBody2();
                                final Function2 function8 = function6;
                                final Function2 function9 = function7;
                                final boolean z10 = z9;
                                TextKt.m10465a(body2, ComposableLambdaKt.m16516e(225114541, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.SnackbarKt.Snackbar.1.1.1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m10147b(Composer composer4, int i112) {
                                        if ((i112 & 3) == 2 && composer4.mo14921b()) {
                                            composer4.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(225114541, i112, -1, "androidx.compose.material.Snackbar.<anonymous>.<anonymous>.<anonymous> (Snackbar.kt:103)");
                                        }
                                        if (function8 == null) {
                                            composer4.mo14936q(1850967489);
                                            SnackbarKt.m10134e(function9, composer4, 0);
                                            composer4.mo14933n();
                                        } else if (z10) {
                                            composer4.mo14936q(1850969582);
                                            SnackbarKt.m10130a(function9, function8, composer4, 0);
                                            composer4.mo14933n();
                                        } else {
                                            composer4.mo14936q(1850971719);
                                            SnackbarKt.m10131b(function9, function8, composer4, 0);
                                            composer4.mo14933n();
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m10147b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composer3, 54), composer3, 48);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m10146b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composer2, 54), composer2, ProvidedValue.f24868i | 48);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m10145b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, (i11 & 14) | 1572864 | (i19 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i19 & 896) | (i19 & 7168) | ((i11 >> 3) & 458752), 16);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier3 = modifier2;
                jM10109a = j10;
                shape2 = small;
                z4 = z8;
                f4 = fM23553h;
                j5 = jM9420n;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier5 = modifier3;
                final Function2 function6 = function4;
                final long j11 = jM10109a;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.SnackbarKt$Snackbar$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m10148b(Composer composer2, int i110) {
                        SnackbarKt.m10132c(modifier5, function6, z4, shape2, j11, j5, f4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m10148b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 48;
        function4 = function2;
        i6 = i4 & 4;
        if (i6 != 0) {
            if ((i3 & 384) == 0) {
                if (composerMo14944y.mo14938s(z2)) {
                    i7 = 256;
                } else {
                    i7 = 128;
                }
                i5 |= i7;
            }
            if ((i3 & 3072) != 0) {
                i5 |= ((i4 & 8) == 0 || !composerMo14944y.mo14935p(shape)) ? 1024 : C13781a.f101803n;
            }
            if ((i3 & 24576) == 0) {
                if ((i4 & 16) == 0) {
                    jM10109a = j3;
                    if (composerMo14944y.mo14941v(jM10109a)) {
                        i13 = Http2.INITIAL_MAX_FRAME_SIZE;
                    }
                    i5 |= i13;
                } else {
                    jM10109a = j3;
                }
                i13 = Segment.SIZE;
                i5 |= i13;
            } else {
                jM10109a = j3;
            }
            if ((196608 & i3) == 0) {
                jM9420n = j4;
                if ((i4 & 32) == 0) {
                    i12 = 65536;
                } else {
                    i12 = 65536;
                }
                i5 |= i12;
            } else {
                jM9420n = j4;
            }
            i8 = i4 & 64;
            if (i8 != 0) {
                i5 |= 1572864;
            } else if ((i3 & 1572864) == 0) {
                if (composerMo14944y.mo14939t(f3)) {
                    i9 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                } else {
                    i9 = 524288;
                }
                i5 |= i9;
            }
            if ((i4 & 128) != 0) {
                i5 |= 12582912;
            } else if ((i3 & 12582912) == 0) {
                if (composerMo14944y.mo14911N(function3)) {
                    i10 = 8388608;
                } else {
                    i10 = 4194304;
                }
                i5 |= i10;
            }
            if ((4793491 & i5) == 4793490) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i14 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i15 != 0) {
                        function4 = null;
                    }
                    if (i6 != 0) {
                        z3 = false;
                    } else {
                        z3 = z2;
                    }
                    if ((i4 & 8) != 0) {
                        small = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getSmall();
                        i5 &= -7169;
                    } else {
                        small = shape;
                    }
                    if ((i4 & 16) != 0) {
                        jM10109a = SnackbarDefaults.f14352a.m10109a(composerMo14944y, 6);
                        i5 &= -57345;
                    }
                    if ((i4 & 32) != 0) {
                        jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                        i5 = (-458753) & i5;
                    }
                    if (i8 != 0) {
                        fM23553h = C1840Dp.m23553h(6);
                    } else {
                        fM23553h = f3;
                    }
                } else {
                    if (i14 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i15 != 0) {
                        function4 = null;
                    }
                    if (i6 != 0) {
                        z3 = false;
                    } else {
                        z3 = z2;
                    }
                    if ((i4 & 8) != 0) {
                        small = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getSmall();
                        i5 &= -7169;
                    } else {
                        small = shape;
                    }
                    if ((i4 & 16) != 0) {
                        jM10109a = SnackbarDefaults.f14352a.m10109a(composerMo14944y, 6);
                        i5 &= -57345;
                    }
                    if ((i4 & 32) != 0) {
                        jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                        i5 = (-458753) & i5;
                    }
                    if (i8 != 0) {
                        fM23553h = C1840Dp.m23553h(6);
                    } else {
                        fM23553h = f3;
                    }
                }
                long j12 = jM10109a;
                i11 = i5;
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-558258760, i11, -1, "androidx.compose.material.Snackbar (Snackbar.kt:92)");
                }
                boolean z9 = z3;
                int i110 = i11 >> 6;
                SurfaceKt.m10177a(modifier2, small, j12, jM9420n, null, fM23553h, ComposableLambdaKt.m16516e(-2084221700, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.SnackbarKt$Snackbar$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m10145b(Composer composer2, int i111) {
                        if ((i111 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-2084221700, i111, -1, "androidx.compose.material.Snackbar.<anonymous> (Snackbar.kt:100)");
                        }
                        ProvidedValue providedValueM15383d = ContentAlphaKt.m9481a().m15383d(Float.valueOf(ContentAlpha.f12829a.m9479c(composer2, 6)));
                        final Function2 function7 = function4;
                        final Function2 function8 = function3;
                        final boolean z10 = z3;
                        CompositionLocalKt.m15169b(providedValueM15383d, ComposableLambdaKt.m16516e(1939362236, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.SnackbarKt$Snackbar$1.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m10146b(Composer composer3, int i112) {
                                if ((i112 & 3) == 2 && composer3.mo14921b()) {
                                    composer3.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(1939362236, i112, -1, "androidx.compose.material.Snackbar.<anonymous>.<anonymous> (Snackbar.kt:101)");
                                }
                                TextStyle body2 = MaterialTheme.f13391a.m9758c(composer3, 6).getBody2();
                                final Function2 function9 = function7;
                                final Function2 function10 = function8;
                                final boolean z11 = z10;
                                TextKt.m10465a(body2, ComposableLambdaKt.m16516e(225114541, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.SnackbarKt.Snackbar.1.1.1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m10147b(Composer composer4, int i113) {
                                        if ((i113 & 3) == 2 && composer4.mo14921b()) {
                                            composer4.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(225114541, i113, -1, "androidx.compose.material.Snackbar.<anonymous>.<anonymous>.<anonymous> (Snackbar.kt:103)");
                                        }
                                        if (function9 == null) {
                                            composer4.mo14936q(1850967489);
                                            SnackbarKt.m10134e(function10, composer4, 0);
                                            composer4.mo14933n();
                                        } else if (z11) {
                                            composer4.mo14936q(1850969582);
                                            SnackbarKt.m10130a(function10, function9, composer4, 0);
                                            composer4.mo14933n();
                                        } else {
                                            composer4.mo14936q(1850971719);
                                            SnackbarKt.m10131b(function10, function9, composer4, 0);
                                            composer4.mo14933n();
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m10147b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composer3, 54), composer3, 48);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m10146b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composer2, 54), composer2, ProvidedValue.f24868i | 48);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m10145b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, (i11 & 14) | 1572864 | (i110 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i110 & 896) | (i110 & 7168) | ((i11 >> 3) & 458752), 16);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier3 = modifier2;
                jM10109a = j12;
                shape2 = small;
                z4 = z9;
                f4 = fM23553h;
                j5 = jM9420n;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i14 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i15 != 0) {
                        function4 = null;
                    }
                    if (i6 != 0) {
                        z3 = false;
                    } else {
                        z3 = z2;
                    }
                    if ((i4 & 8) != 0) {
                        small = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getSmall();
                        i5 &= -7169;
                    } else {
                        small = shape;
                    }
                    if ((i4 & 16) != 0) {
                        jM10109a = SnackbarDefaults.f14352a.m10109a(composerMo14944y, 6);
                        i5 &= -57345;
                    }
                    if ((i4 & 32) != 0) {
                        jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                        i5 = (-458753) & i5;
                    }
                    if (i8 != 0) {
                        fM23553h = C1840Dp.m23553h(6);
                    } else {
                        fM23553h = f3;
                    }
                } else {
                    if (i14 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i15 != 0) {
                        function4 = null;
                    }
                    if (i6 != 0) {
                        z3 = false;
                    } else {
                        z3 = z2;
                    }
                    if ((i4 & 8) != 0) {
                        small = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getSmall();
                        i5 &= -7169;
                    } else {
                        small = shape;
                    }
                    if ((i4 & 16) != 0) {
                        jM10109a = SnackbarDefaults.f14352a.m10109a(composerMo14944y, 6);
                        i5 &= -57345;
                    }
                    if ((i4 & 32) != 0) {
                        jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                        i5 = (-458753) & i5;
                    }
                    if (i8 != 0) {
                        fM23553h = C1840Dp.m23553h(6);
                    } else {
                        fM23553h = f3;
                    }
                }
                long j13 = jM10109a;
                i11 = i5;
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-558258760, i11, -1, "androidx.compose.material.Snackbar (Snackbar.kt:92)");
                }
                boolean z10 = z3;
                int i111 = i11 >> 6;
                SurfaceKt.m10177a(modifier2, small, j13, jM9420n, null, fM23553h, ComposableLambdaKt.m16516e(-2084221700, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.SnackbarKt$Snackbar$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m10145b(Composer composer2, int i112) {
                        if ((i112 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-2084221700, i112, -1, "androidx.compose.material.Snackbar.<anonymous> (Snackbar.kt:100)");
                        }
                        ProvidedValue providedValueM15383d = ContentAlphaKt.m9481a().m15383d(Float.valueOf(ContentAlpha.f12829a.m9479c(composer2, 6)));
                        final Function2 function7 = function4;
                        final Function2 function8 = function3;
                        final boolean z11 = z3;
                        CompositionLocalKt.m15169b(providedValueM15383d, ComposableLambdaKt.m16516e(1939362236, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.SnackbarKt$Snackbar$1.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m10146b(Composer composer3, int i113) {
                                if ((i113 & 3) == 2 && composer3.mo14921b()) {
                                    composer3.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(1939362236, i113, -1, "androidx.compose.material.Snackbar.<anonymous>.<anonymous> (Snackbar.kt:101)");
                                }
                                TextStyle body2 = MaterialTheme.f13391a.m9758c(composer3, 6).getBody2();
                                final Function2 function9 = function7;
                                final Function2 function10 = function8;
                                final boolean z12 = z11;
                                TextKt.m10465a(body2, ComposableLambdaKt.m16516e(225114541, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.SnackbarKt.Snackbar.1.1.1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m10147b(Composer composer4, int i114) {
                                        if ((i114 & 3) == 2 && composer4.mo14921b()) {
                                            composer4.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(225114541, i114, -1, "androidx.compose.material.Snackbar.<anonymous>.<anonymous>.<anonymous> (Snackbar.kt:103)");
                                        }
                                        if (function9 == null) {
                                            composer4.mo14936q(1850967489);
                                            SnackbarKt.m10134e(function10, composer4, 0);
                                            composer4.mo14933n();
                                        } else if (z12) {
                                            composer4.mo14936q(1850969582);
                                            SnackbarKt.m10130a(function10, function9, composer4, 0);
                                            composer4.mo14933n();
                                        } else {
                                            composer4.mo14936q(1850971719);
                                            SnackbarKt.m10131b(function10, function9, composer4, 0);
                                            composer4.mo14933n();
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m10147b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composer3, 54), composer3, 48);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m10146b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composer2, 54), composer2, ProvidedValue.f24868i | 48);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m10145b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, (i11 & 14) | 1572864 | (i111 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i111 & 896) | (i111 & 7168) | ((i11 >> 3) & 458752), 16);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier3 = modifier2;
                jM10109a = j13;
                shape2 = small;
                z4 = z10;
                f4 = fM23553h;
                j5 = jM9420n;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier6 = modifier3;
                final Function2 function7 = function4;
                final long j14 = jM10109a;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.SnackbarKt$Snackbar$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m10148b(Composer composer2, int i112) {
                        SnackbarKt.m10132c(modifier6, function7, z4, shape2, j14, j5, f4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m10148b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 384;
        if ((i3 & 3072) != 0) {
            i5 |= ((i4 & 8) == 0 || !composerMo14944y.mo14935p(shape)) ? 1024 : C13781a.f101803n;
        }
        if ((i3 & 24576) == 0) {
            if ((i4 & 16) == 0) {
                jM10109a = j3;
                if (composerMo14944y.mo14941v(jM10109a)) {
                    i13 = Http2.INITIAL_MAX_FRAME_SIZE;
                }
                i5 |= i13;
            } else {
                jM10109a = j3;
            }
            i13 = Segment.SIZE;
            i5 |= i13;
        } else {
            jM10109a = j3;
        }
        if ((196608 & i3) == 0) {
            jM9420n = j4;
            if ((i4 & 32) == 0) {
                i12 = 65536;
            } else {
                i12 = 65536;
            }
            i5 |= i12;
        } else {
            jM9420n = j4;
        }
        i8 = i4 & 64;
        if (i8 != 0) {
            i5 |= 1572864;
        } else if ((i3 & 1572864) == 0) {
            if (composerMo14944y.mo14939t(f3)) {
                i9 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
            } else {
                i9 = 524288;
            }
            i5 |= i9;
        }
        if ((i4 & 128) != 0) {
            i5 |= 12582912;
        } else if ((i3 & 12582912) == 0) {
            if (composerMo14944y.mo14911N(function3)) {
                i10 = 8388608;
            } else {
                i10 = 4194304;
            }
            i5 |= i10;
        }
        if ((4793491 & i5) == 4793490) {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i14 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if (i15 != 0) {
                    function4 = null;
                }
                if (i6 != 0) {
                    z3 = false;
                } else {
                    z3 = z2;
                }
                if ((i4 & 8) != 0) {
                    small = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getSmall();
                    i5 &= -7169;
                } else {
                    small = shape;
                }
                if ((i4 & 16) != 0) {
                    jM10109a = SnackbarDefaults.f14352a.m10109a(composerMo14944y, 6);
                    i5 &= -57345;
                }
                if ((i4 & 32) != 0) {
                    jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                    i5 = (-458753) & i5;
                }
                if (i8 != 0) {
                    fM23553h = C1840Dp.m23553h(6);
                } else {
                    fM23553h = f3;
                }
            } else {
                if (i14 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if (i15 != 0) {
                    function4 = null;
                }
                if (i6 != 0) {
                    z3 = false;
                } else {
                    z3 = z2;
                }
                if ((i4 & 8) != 0) {
                    small = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getSmall();
                    i5 &= -7169;
                } else {
                    small = shape;
                }
                if ((i4 & 16) != 0) {
                    jM10109a = SnackbarDefaults.f14352a.m10109a(composerMo14944y, 6);
                    i5 &= -57345;
                }
                if ((i4 & 32) != 0) {
                    jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                    i5 = (-458753) & i5;
                }
                if (i8 != 0) {
                    fM23553h = C1840Dp.m23553h(6);
                } else {
                    fM23553h = f3;
                }
            }
            long j15 = jM10109a;
            i11 = i5;
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-558258760, i11, -1, "androidx.compose.material.Snackbar (Snackbar.kt:92)");
            }
            boolean z11 = z3;
            int i112 = i11 >> 6;
            SurfaceKt.m10177a(modifier2, small, j15, jM9420n, null, fM23553h, ComposableLambdaKt.m16516e(-2084221700, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.SnackbarKt$Snackbar$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m10145b(Composer composer2, int i113) {
                    if ((i113 & 3) == 2 && composer2.mo14921b()) {
                        composer2.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-2084221700, i113, -1, "androidx.compose.material.Snackbar.<anonymous> (Snackbar.kt:100)");
                    }
                    ProvidedValue providedValueM15383d = ContentAlphaKt.m9481a().m15383d(Float.valueOf(ContentAlpha.f12829a.m9479c(composer2, 6)));
                    final Function2 function8 = function4;
                    final Function2 function9 = function3;
                    final boolean z12 = z3;
                    CompositionLocalKt.m15169b(providedValueM15383d, ComposableLambdaKt.m16516e(1939362236, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.SnackbarKt$Snackbar$1.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m10146b(Composer composer3, int i114) {
                            if ((i114 & 3) == 2 && composer3.mo14921b()) {
                                composer3.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(1939362236, i114, -1, "androidx.compose.material.Snackbar.<anonymous>.<anonymous> (Snackbar.kt:101)");
                            }
                            TextStyle body2 = MaterialTheme.f13391a.m9758c(composer3, 6).getBody2();
                            final Function2 function10 = function8;
                            final Function2 function11 = function9;
                            final boolean z13 = z12;
                            TextKt.m10465a(body2, ComposableLambdaKt.m16516e(225114541, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.SnackbarKt.Snackbar.1.1.1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m10147b(Composer composer4, int i115) {
                                    if ((i115 & 3) == 2 && composer4.mo14921b()) {
                                        composer4.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(225114541, i115, -1, "androidx.compose.material.Snackbar.<anonymous>.<anonymous>.<anonymous> (Snackbar.kt:103)");
                                    }
                                    if (function10 == null) {
                                        composer4.mo14936q(1850967489);
                                        SnackbarKt.m10134e(function11, composer4, 0);
                                        composer4.mo14933n();
                                    } else if (z13) {
                                        composer4.mo14936q(1850969582);
                                        SnackbarKt.m10130a(function11, function10, composer4, 0);
                                        composer4.mo14933n();
                                    } else {
                                        composer4.mo14936q(1850971719);
                                        SnackbarKt.m10131b(function11, function10, composer4, 0);
                                        composer4.mo14933n();
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m10147b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer3, 54), composer3, 48);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m10146b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composer2, 54), composer2, ProvidedValue.f24868i | 48);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m10145b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54), composerMo14944y, (i11 & 14) | 1572864 | (i112 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i112 & 896) | (i112 & 7168) | ((i11 >> 3) & 458752), 16);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            modifier3 = modifier2;
            jM10109a = j15;
            shape2 = small;
            z4 = z11;
            f4 = fM23553h;
            j5 = jM9420n;
        } else {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i14 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if (i15 != 0) {
                    function4 = null;
                }
                if (i6 != 0) {
                    z3 = false;
                } else {
                    z3 = z2;
                }
                if ((i4 & 8) != 0) {
                    small = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getSmall();
                    i5 &= -7169;
                } else {
                    small = shape;
                }
                if ((i4 & 16) != 0) {
                    jM10109a = SnackbarDefaults.f14352a.m10109a(composerMo14944y, 6);
                    i5 &= -57345;
                }
                if ((i4 & 32) != 0) {
                    jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                    i5 = (-458753) & i5;
                }
                if (i8 != 0) {
                    fM23553h = C1840Dp.m23553h(6);
                } else {
                    fM23553h = f3;
                }
            } else {
                if (i14 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if (i15 != 0) {
                    function4 = null;
                }
                if (i6 != 0) {
                    z3 = false;
                } else {
                    z3 = z2;
                }
                if ((i4 & 8) != 0) {
                    small = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getSmall();
                    i5 &= -7169;
                } else {
                    small = shape;
                }
                if ((i4 & 16) != 0) {
                    jM10109a = SnackbarDefaults.f14352a.m10109a(composerMo14944y, 6);
                    i5 &= -57345;
                }
                if ((i4 & 32) != 0) {
                    jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                    i5 = (-458753) & i5;
                }
                if (i8 != 0) {
                    fM23553h = C1840Dp.m23553h(6);
                } else {
                    fM23553h = f3;
                }
            }
            long j16 = jM10109a;
            i11 = i5;
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-558258760, i11, -1, "androidx.compose.material.Snackbar (Snackbar.kt:92)");
            }
            boolean z12 = z3;
            int i113 = i11 >> 6;
            SurfaceKt.m10177a(modifier2, small, j16, jM9420n, null, fM23553h, ComposableLambdaKt.m16516e(-2084221700, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.SnackbarKt$Snackbar$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m10145b(Composer composer2, int i114) {
                    if ((i114 & 3) == 2 && composer2.mo14921b()) {
                        composer2.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-2084221700, i114, -1, "androidx.compose.material.Snackbar.<anonymous> (Snackbar.kt:100)");
                    }
                    ProvidedValue providedValueM15383d = ContentAlphaKt.m9481a().m15383d(Float.valueOf(ContentAlpha.f12829a.m9479c(composer2, 6)));
                    final Function2 function8 = function4;
                    final Function2 function9 = function3;
                    final boolean z13 = z3;
                    CompositionLocalKt.m15169b(providedValueM15383d, ComposableLambdaKt.m16516e(1939362236, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.SnackbarKt$Snackbar$1.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m10146b(Composer composer3, int i115) {
                            if ((i115 & 3) == 2 && composer3.mo14921b()) {
                                composer3.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(1939362236, i115, -1, "androidx.compose.material.Snackbar.<anonymous>.<anonymous> (Snackbar.kt:101)");
                            }
                            TextStyle body2 = MaterialTheme.f13391a.m9758c(composer3, 6).getBody2();
                            final Function2 function10 = function8;
                            final Function2 function11 = function9;
                            final boolean z14 = z13;
                            TextKt.m10465a(body2, ComposableLambdaKt.m16516e(225114541, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.SnackbarKt.Snackbar.1.1.1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m10147b(Composer composer4, int i116) {
                                    if ((i116 & 3) == 2 && composer4.mo14921b()) {
                                        composer4.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(225114541, i116, -1, "androidx.compose.material.Snackbar.<anonymous>.<anonymous>.<anonymous> (Snackbar.kt:103)");
                                    }
                                    if (function10 == null) {
                                        composer4.mo14936q(1850967489);
                                        SnackbarKt.m10134e(function11, composer4, 0);
                                        composer4.mo14933n();
                                    } else if (z14) {
                                        composer4.mo14936q(1850969582);
                                        SnackbarKt.m10130a(function11, function10, composer4, 0);
                                        composer4.mo14933n();
                                    } else {
                                        composer4.mo14936q(1850971719);
                                        SnackbarKt.m10131b(function11, function10, composer4, 0);
                                        composer4.mo14933n();
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m10147b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer3, 54), composer3, 48);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m10146b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composer2, 54), composer2, ProvidedValue.f24868i | 48);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m10145b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54), composerMo14944y, (i11 & 14) | 1572864 | (i113 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i113 & 896) | (i113 & 7168) | ((i11 >> 3) & 458752), 16);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            modifier3 = modifier2;
            jM10109a = j16;
            shape2 = small;
            z4 = z12;
            f4 = fM23553h;
            j5 = jM9420n;
        }
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            final Modifier modifier7 = modifier3;
            final Function2 function8 = function4;
            final long j17 = jM10109a;
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.SnackbarKt$Snackbar$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m10148b(Composer composer2, int i114) {
                    SnackbarKt.m10132c(modifier7, function8, z4, shape2, j17, j5, f4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m10148b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:114:0x0141 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:115:0x0143  */
    /* JADX WARN: Code duplicated, block: B:117:0x0148  */
    /* JADX WARN: Code duplicated, block: B:120:0x014f  */
    /* JADX WARN: Code duplicated, block: B:123:0x0160  */
    /* JADX WARN: Code duplicated, block: B:126:0x016c  */
    /* JADX WARN: Code duplicated, block: B:129:0x017c  */
    /* JADX WARN: Code duplicated, block: B:130:0x0186  */
    /* JADX WARN: Code duplicated, block: B:132:0x018a  */
    /* JADX WARN: Code duplicated, block: B:134:0x0195  */
    /* JADX WARN: Code duplicated, block: B:137:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:140:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:141:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:144:0x0227  */
    /* JADX WARN: Code duplicated, block: B:148:0x0238  */
    /* JADX WARN: Code duplicated, block: B:150:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:29:0x004e  */
    /* JADX WARN: Code duplicated, block: B:31:0x0053  */
    /* JADX WARN: Code duplicated, block: B:33:0x0057  */
    /* JADX WARN: Code duplicated, block: B:35:0x005f  */
    /* JADX WARN: Code duplicated, block: B:36:0x0062  */
    /* JADX WARN: Code duplicated, block: B:40:0x0069  */
    /* JADX WARN: Code duplicated, block: B:42:0x006d  */
    /* JADX WARN: Code duplicated, block: B:44:0x0075  */
    /* JADX WARN: Code duplicated, block: B:45:0x0078  */
    /* JADX WARN: Code duplicated, block: B:48:0x007e  */
    /* JADX WARN: Code duplicated, block: B:51:0x0084  */
    /* JADX WARN: Code duplicated, block: B:53:0x0088  */
    /* JADX WARN: Code duplicated, block: B:55:0x0090  */
    /* JADX WARN: Code duplicated, block: B:56:0x0093  */
    /* JADX WARN: Code duplicated, block: B:59:0x0099  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:64:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:67:0x00af  */
    /* JADX WARN: Code duplicated, block: B:69:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:72:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:74:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:77:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:79:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:82:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:83:0x00db  */
    /* JADX WARN: Code duplicated, block: B:85:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:87:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:88:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:92:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:96:0x0109  */
    /* JADX WARN: Code duplicated, block: B:98:0x0119  */
    /* JADX INFO: renamed from: d */
    public static final void m10133d(final SnackbarData snackbarData, Modifier modifier, boolean z2, Shape shape, long j3, long j4, long j5, float f3, Composer composer, final int i3, final int i4) {
        int i5;
        Modifier modifier2;
        int i6;
        boolean z3;
        int i7;
        Shape small;
        long jM10109a;
        long jM9420n;
        int i8;
        int i9;
        long jM10110b;
        float fM23553h;
        int i10;
        long j6;
        final long j7;
        final String actionLabel;
        final SnackbarData snackbarData2;
        ComposableLambda composableLambda;
        long j8;
        float f4;
        final boolean z4;
        final Shape shape2;
        final long j9;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        int i11;
        int i12;
        int i13;
        Composer composerMo14944y = composer.mo14944y(258660814);
        if ((i4 & 1) != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = ((i3 & 8) == 0 ? composerMo14944y.mo14935p(snackbarData) : composerMo14944y.mo14911N(snackbarData) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        int i14 = i4 & 2;
        if (i14 == 0) {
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
                        small = shape;
                        int i15 = composerMo14944y.mo14935p(small) ? C13781a.f101803n : 1024;
                        i5 |= i15;
                    } else {
                        small = shape;
                    }
                    i5 |= i15;
                } else {
                    small = shape;
                }
                if ((i3 & 24576) == 0) {
                    if ((i4 & 16) == 0) {
                        jM10109a = j3;
                        if (composerMo14944y.mo14941v(jM10109a)) {
                            i13 = Http2.INITIAL_MAX_FRAME_SIZE;
                        }
                        i5 |= i13;
                    } else {
                        jM10109a = j3;
                    }
                    i13 = Segment.SIZE;
                    i5 |= i13;
                } else {
                    jM10109a = j3;
                }
                if ((196608 & i3) == 0) {
                    jM9420n = j4;
                    if ((i4 & 32) == 0 || !composerMo14944y.mo14941v(jM9420n)) {
                        i12 = 65536;
                    } else {
                        i12 = 131072;
                    }
                    i5 |= i12;
                } else {
                    jM9420n = j4;
                }
                if ((1572864 & i3) != 0) {
                    if ((i4 & 64) == 0 || !composerMo14944y.mo14941v(j5)) {
                        i11 = 524288;
                    } else {
                        i11 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    }
                    i5 |= i11;
                }
                i8 = i4 & 128;
                if (i8 != 0) {
                    i5 |= 12582912;
                } else if ((i3 & 12582912) == 0) {
                    if (composerMo14944y.mo14939t(f3)) {
                        i9 = 8388608;
                    } else {
                        i9 = 4194304;
                    }
                    i5 |= i9;
                }
                if ((4793491 & i5) == 4793490 || !composerMo14944y.mo14921b()) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0 || composerMo14944y.mo14931l()) {
                        if (i14 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i6 != 0) {
                            z3 = false;
                        }
                        if ((i4 & 8) != 0) {
                            i5 &= -7169;
                            small = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getSmall();
                        }
                        if ((i4 & 16) != 0) {
                            jM10109a = SnackbarDefaults.f14352a.m10109a(composerMo14944y, 6);
                            i5 &= -57345;
                        }
                        if ((i4 & 32) != 0) {
                            jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                            i5 &= -458753;
                        }
                        if ((i4 & 64) != 0) {
                            jM10110b = SnackbarDefaults.f14352a.m10110b(composerMo14944y, 6);
                            i5 &= -3670017;
                        } else {
                            jM10110b = j5;
                        }
                        if (i8 != 0) {
                            fM23553h = C1840Dp.m23553h(6);
                        } else {
                            fM23553h = f3;
                        }
                        i10 = i5;
                        j6 = jM9420n;
                        j7 = jM10110b;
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
                        fM23553h = f3;
                        i10 = i5;
                        j6 = jM9420n;
                        j7 = j5;
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(258660814, i10, -1, "androidx.compose.material.Snackbar (Snackbar.kt:163)");
                    }
                    actionLabel = snackbarData.getActionLabel();
                    if (actionLabel != null) {
                        composerMo14944y.mo14936q(1609178760);
                        snackbarData2 = snackbarData;
                        ComposableLambda composableLambdaM16516e = ComposableLambdaKt.m16516e(1843479216, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.SnackbarKt$Snackbar$actionComposable$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m10151b(Composer composer2, int i16) {
                                if ((i16 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(1843479216, i16, -1, "androidx.compose.material.Snackbar.<anonymous> (Snackbar.kt:167)");
                                }
                                ButtonColors buttonColorsM9334g = ButtonDefaults.f12626a.m9334g(0L, j7, 0L, composer2, 3072, 5);
                                boolean zMo14911N = composer2.mo14911N(snackbarData2);
                                final SnackbarData snackbarData3 = snackbarData2;
                                Object objMo14909L = composer2.mo14909L();
                                if (zMo14911N || objMo14909L == Composer.INSTANCE.m14946a()) {
                                    objMo14909L = new Function0<Unit>() { // from class: androidx.compose.material.SnackbarKt$Snackbar$actionComposable$1$1$1
                                        {
                                            super(0);
                                        }

                                        @Override // kotlin.jvm.functions.Function0
                                        public /* bridge */ /* synthetic */ Object invoke() {
                                            m168188invoke();
                                            return Unit.f175455a;
                                        }

                                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                        public final void m168188invoke() {
                                            snackbarData3.mo10107a();
                                        }
                                    };
                                    composer2.mo14902E(objMo14909L);
                                }
                                Function0 function0 = (Function0) objMo14909L;
                                final String str = actionLabel;
                                ButtonKt.m9338c(function0, null, false, null, null, null, null, buttonColorsM9334g, null, ComposableLambdaKt.m16516e(-929149933, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: androidx.compose.material.SnackbarKt$Snackbar$actionComposable$1.2
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(3);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m10152b(RowScope rowScope, Composer composer3, int i17) {
                                        if ((i17 & 17) == 16 && composer3.mo14921b()) {
                                            composer3.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(-929149933, i17, -1, "androidx.compose.material.Snackbar.<anonymous>.<anonymous> (Snackbar.kt:170)");
                                        }
                                        TextKt.m10467c(str, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer3, 0, 0, 131070);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function3
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                        m10152b((RowScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composer2, 54), composer2, DriveFile.MODE_READ_WRITE, 382);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m10151b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54);
                        composerMo14944y.mo14933n();
                        composableLambda = composableLambdaM16516e;
                    } else {
                        snackbarData2 = snackbarData;
                        composerMo14944y.mo14936q(1609445763);
                        composerMo14944y.mo14933n();
                        composableLambda = null;
                    }
                    Modifier modifier3 = modifier2;
                    m10132c(PaddingKt.m5391i(modifier2, C1840Dp.m23553h(12)), composableLambda, z3, small, jM10109a, j6, fM23553h, ComposableLambdaKt.m16516e(-261845785, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.SnackbarKt$Snackbar$3
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m10149b(Composer composer2, int i16) {
                            if ((i16 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-261845785, i16, -1, "androidx.compose.material.Snackbar.<anonymous> (Snackbar.kt:178)");
                            }
                            TextKt.m10467c(snackbarData2.getCom.bytedance.sdk.component.pglcrypt.PglCryptUtils.KEY_MESSAGE java.lang.String(), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer2, 0, 0, 131070);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m10149b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, (i10 & 896) | 12582912 | (i10 & 7168) | (57344 & i10) | (458752 & i10) | ((i10 >> 3) & 3670016), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    j8 = j7;
                    modifier2 = modifier3;
                    f4 = fM23553h;
                    z4 = z3;
                    shape2 = small;
                    j9 = j6;
                } else {
                    composerMo14944y.mo14930k();
                    j8 = j5;
                    f4 = f3;
                    z4 = z3;
                    shape2 = small;
                    j9 = jM9420n;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier4 = modifier2;
                    final long j10 = jM10109a;
                    final long j11 = j8;
                    final float f5 = f4;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.SnackbarKt$Snackbar$4
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m10150b(Composer composer2, int i16) {
                            SnackbarKt.m10133d(snackbarData, modifier4, z4, shape2, j10, j9, j11, f5, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m10150b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 384;
            z3 = z2;
            if ((i3 & 3072) == 0) {
                if ((i4 & 8) == 0) {
                    small = shape;
                    if (composerMo14944y.mo14935p(small)) {
                    }
                    i5 |= i15;
                } else {
                    small = shape;
                }
                i5 |= i15;
            } else {
                small = shape;
            }
            if ((i3 & 24576) == 0) {
                if ((i4 & 16) == 0) {
                    jM10109a = j3;
                    if (composerMo14944y.mo14941v(jM10109a)) {
                        i13 = Http2.INITIAL_MAX_FRAME_SIZE;
                    }
                    i5 |= i13;
                } else {
                    jM10109a = j3;
                }
                i13 = Segment.SIZE;
                i5 |= i13;
            } else {
                jM10109a = j3;
            }
            if ((196608 & i3) == 0) {
                jM9420n = j4;
                if ((i4 & 32) == 0) {
                    i12 = 65536;
                } else {
                    i12 = 65536;
                }
                i5 |= i12;
            } else {
                jM9420n = j4;
            }
            if ((1572864 & i3) != 0) {
                if ((i4 & 64) == 0) {
                    i11 = 524288;
                } else {
                    i11 = 524288;
                }
                i5 |= i11;
            }
            i8 = i4 & 128;
            if (i8 != 0) {
                i5 |= 12582912;
            } else if ((i3 & 12582912) == 0) {
                if (composerMo14944y.mo14939t(f3)) {
                    i9 = 8388608;
                } else {
                    i9 = 4194304;
                }
                i5 |= i9;
            }
            if ((4793491 & i5) == 4793490) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i14 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i6 != 0) {
                        z3 = false;
                    }
                    if ((i4 & 8) != 0) {
                        i5 &= -7169;
                        small = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getSmall();
                    }
                    if ((i4 & 16) != 0) {
                        jM10109a = SnackbarDefaults.f14352a.m10109a(composerMo14944y, 6);
                        i5 &= -57345;
                    }
                    if ((i4 & 32) != 0) {
                        jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                        i5 &= -458753;
                    }
                    if ((i4 & 64) != 0) {
                        jM10110b = SnackbarDefaults.f14352a.m10110b(composerMo14944y, 6);
                        i5 &= -3670017;
                    } else {
                        jM10110b = j5;
                    }
                    if (i8 != 0) {
                        fM23553h = C1840Dp.m23553h(6);
                    } else {
                        fM23553h = f3;
                    }
                    i10 = i5;
                    j6 = jM9420n;
                    j7 = jM10110b;
                } else {
                    if (i14 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i6 != 0) {
                        z3 = false;
                    }
                    if ((i4 & 8) != 0) {
                        i5 &= -7169;
                        small = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getSmall();
                    }
                    if ((i4 & 16) != 0) {
                        jM10109a = SnackbarDefaults.f14352a.m10109a(composerMo14944y, 6);
                        i5 &= -57345;
                    }
                    if ((i4 & 32) != 0) {
                        jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                        i5 &= -458753;
                    }
                    if ((i4 & 64) != 0) {
                        jM10110b = SnackbarDefaults.f14352a.m10110b(composerMo14944y, 6);
                        i5 &= -3670017;
                    } else {
                        jM10110b = j5;
                    }
                    if (i8 != 0) {
                        fM23553h = C1840Dp.m23553h(6);
                    } else {
                        fM23553h = f3;
                    }
                    i10 = i5;
                    j6 = jM9420n;
                    j7 = jM10110b;
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(258660814, i10, -1, "androidx.compose.material.Snackbar (Snackbar.kt:163)");
                }
                actionLabel = snackbarData.getActionLabel();
                if (actionLabel != null) {
                    composerMo14944y.mo14936q(1609178760);
                    snackbarData2 = snackbarData;
                    ComposableLambda composableLambdaM16516e2 = ComposableLambdaKt.m16516e(1843479216, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.SnackbarKt$Snackbar$actionComposable$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m10151b(Composer composer2, int i16) {
                            if ((i16 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(1843479216, i16, -1, "androidx.compose.material.Snackbar.<anonymous> (Snackbar.kt:167)");
                            }
                            ButtonColors buttonColorsM9334g = ButtonDefaults.f12626a.m9334g(0L, j7, 0L, composer2, 3072, 5);
                            boolean zMo14911N = composer2.mo14911N(snackbarData2);
                            final SnackbarData snackbarData3 = snackbarData2;
                            Object objMo14909L = composer2.mo14909L();
                            if (zMo14911N || objMo14909L == Composer.INSTANCE.m14946a()) {
                                objMo14909L = new Function0<Unit>() { // from class: androidx.compose.material.SnackbarKt$Snackbar$actionComposable$1$1$1
                                    {
                                        super(0);
                                    }

                                    @Override // kotlin.jvm.functions.Function0
                                    public /* bridge */ /* synthetic */ Object invoke() {
                                        m168188invoke();
                                        return Unit.f175455a;
                                    }

                                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                    public final void m168188invoke() {
                                        snackbarData3.mo10107a();
                                    }
                                };
                                composer2.mo14902E(objMo14909L);
                            }
                            Function0 function0 = (Function0) objMo14909L;
                            final String str = actionLabel;
                            ButtonKt.m9338c(function0, null, false, null, null, null, null, buttonColorsM9334g, null, ComposableLambdaKt.m16516e(-929149933, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: androidx.compose.material.SnackbarKt$Snackbar$actionComposable$1.2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(3);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m10152b(RowScope rowScope, Composer composer3, int i17) {
                                    if ((i17 & 17) == 16 && composer3.mo14921b()) {
                                        composer3.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-929149933, i17, -1, "androidx.compose.material.Snackbar.<anonymous>.<anonymous> (Snackbar.kt:170)");
                                    }
                                    TextKt.m10467c(str, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer3, 0, 0, 131070);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                    m10152b((RowScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer2, 54), composer2, DriveFile.MODE_READ_WRITE, 382);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m10151b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54);
                    composerMo14944y.mo14933n();
                    composableLambda = composableLambdaM16516e2;
                } else {
                    snackbarData2 = snackbarData;
                    composerMo14944y.mo14936q(1609445763);
                    composerMo14944y.mo14933n();
                    composableLambda = null;
                }
                Modifier modifier5 = modifier2;
                m10132c(PaddingKt.m5391i(modifier2, C1840Dp.m23553h(12)), composableLambda, z3, small, jM10109a, j6, fM23553h, ComposableLambdaKt.m16516e(-261845785, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.SnackbarKt$Snackbar$3
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m10149b(Composer composer2, int i16) {
                        if ((i16 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-261845785, i16, -1, "androidx.compose.material.Snackbar.<anonymous> (Snackbar.kt:178)");
                        }
                        TextKt.m10467c(snackbarData2.getCom.bytedance.sdk.component.pglcrypt.PglCryptUtils.KEY_MESSAGE java.lang.String(), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer2, 0, 0, 131070);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m10149b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, (i10 & 896) | 12582912 | (i10 & 7168) | (57344 & i10) | (458752 & i10) | ((i10 >> 3) & 3670016), 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                j8 = j7;
                modifier2 = modifier5;
                f4 = fM23553h;
                z4 = z3;
                shape2 = small;
                j9 = j6;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i14 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i6 != 0) {
                        z3 = false;
                    }
                    if ((i4 & 8) != 0) {
                        i5 &= -7169;
                        small = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getSmall();
                    }
                    if ((i4 & 16) != 0) {
                        jM10109a = SnackbarDefaults.f14352a.m10109a(composerMo14944y, 6);
                        i5 &= -57345;
                    }
                    if ((i4 & 32) != 0) {
                        jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                        i5 &= -458753;
                    }
                    if ((i4 & 64) != 0) {
                        jM10110b = SnackbarDefaults.f14352a.m10110b(composerMo14944y, 6);
                        i5 &= -3670017;
                    } else {
                        jM10110b = j5;
                    }
                    if (i8 != 0) {
                        fM23553h = C1840Dp.m23553h(6);
                    } else {
                        fM23553h = f3;
                    }
                    i10 = i5;
                    j6 = jM9420n;
                    j7 = jM10110b;
                } else {
                    if (i14 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i6 != 0) {
                        z3 = false;
                    }
                    if ((i4 & 8) != 0) {
                        i5 &= -7169;
                        small = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getSmall();
                    }
                    if ((i4 & 16) != 0) {
                        jM10109a = SnackbarDefaults.f14352a.m10109a(composerMo14944y, 6);
                        i5 &= -57345;
                    }
                    if ((i4 & 32) != 0) {
                        jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                        i5 &= -458753;
                    }
                    if ((i4 & 64) != 0) {
                        jM10110b = SnackbarDefaults.f14352a.m10110b(composerMo14944y, 6);
                        i5 &= -3670017;
                    } else {
                        jM10110b = j5;
                    }
                    if (i8 != 0) {
                        fM23553h = C1840Dp.m23553h(6);
                    } else {
                        fM23553h = f3;
                    }
                    i10 = i5;
                    j6 = jM9420n;
                    j7 = jM10110b;
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(258660814, i10, -1, "androidx.compose.material.Snackbar (Snackbar.kt:163)");
                }
                actionLabel = snackbarData.getActionLabel();
                if (actionLabel != null) {
                    composerMo14944y.mo14936q(1609178760);
                    snackbarData2 = snackbarData;
                    ComposableLambda composableLambdaM16516e3 = ComposableLambdaKt.m16516e(1843479216, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.SnackbarKt$Snackbar$actionComposable$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m10151b(Composer composer2, int i16) {
                            if ((i16 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(1843479216, i16, -1, "androidx.compose.material.Snackbar.<anonymous> (Snackbar.kt:167)");
                            }
                            ButtonColors buttonColorsM9334g = ButtonDefaults.f12626a.m9334g(0L, j7, 0L, composer2, 3072, 5);
                            boolean zMo14911N = composer2.mo14911N(snackbarData2);
                            final SnackbarData snackbarData3 = snackbarData2;
                            Object objMo14909L = composer2.mo14909L();
                            if (zMo14911N || objMo14909L == Composer.INSTANCE.m14946a()) {
                                objMo14909L = new Function0<Unit>() { // from class: androidx.compose.material.SnackbarKt$Snackbar$actionComposable$1$1$1
                                    {
                                        super(0);
                                    }

                                    @Override // kotlin.jvm.functions.Function0
                                    public /* bridge */ /* synthetic */ Object invoke() {
                                        m168188invoke();
                                        return Unit.f175455a;
                                    }

                                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                    public final void m168188invoke() {
                                        snackbarData3.mo10107a();
                                    }
                                };
                                composer2.mo14902E(objMo14909L);
                            }
                            Function0 function0 = (Function0) objMo14909L;
                            final String str = actionLabel;
                            ButtonKt.m9338c(function0, null, false, null, null, null, null, buttonColorsM9334g, null, ComposableLambdaKt.m16516e(-929149933, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: androidx.compose.material.SnackbarKt$Snackbar$actionComposable$1.2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(3);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m10152b(RowScope rowScope, Composer composer3, int i17) {
                                    if ((i17 & 17) == 16 && composer3.mo14921b()) {
                                        composer3.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-929149933, i17, -1, "androidx.compose.material.Snackbar.<anonymous>.<anonymous> (Snackbar.kt:170)");
                                    }
                                    TextKt.m10467c(str, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer3, 0, 0, 131070);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                    m10152b((RowScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer2, 54), composer2, DriveFile.MODE_READ_WRITE, 382);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m10151b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54);
                    composerMo14944y.mo14933n();
                    composableLambda = composableLambdaM16516e3;
                } else {
                    snackbarData2 = snackbarData;
                    composerMo14944y.mo14936q(1609445763);
                    composerMo14944y.mo14933n();
                    composableLambda = null;
                }
                Modifier modifier6 = modifier2;
                m10132c(PaddingKt.m5391i(modifier2, C1840Dp.m23553h(12)), composableLambda, z3, small, jM10109a, j6, fM23553h, ComposableLambdaKt.m16516e(-261845785, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.SnackbarKt$Snackbar$3
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m10149b(Composer composer2, int i16) {
                        if ((i16 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-261845785, i16, -1, "androidx.compose.material.Snackbar.<anonymous> (Snackbar.kt:178)");
                        }
                        TextKt.m10467c(snackbarData2.getCom.bytedance.sdk.component.pglcrypt.PglCryptUtils.KEY_MESSAGE java.lang.String(), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer2, 0, 0, 131070);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m10149b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, (i10 & 896) | 12582912 | (i10 & 7168) | (57344 & i10) | (458752 & i10) | ((i10 >> 3) & 3670016), 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                j8 = j7;
                modifier2 = modifier6;
                f4 = fM23553h;
                z4 = z3;
                shape2 = small;
                j9 = j6;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier7 = modifier2;
                final long j12 = jM10109a;
                final long j13 = j8;
                final float f6 = f4;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.SnackbarKt$Snackbar$4
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m10150b(Composer composer2, int i16) {
                        SnackbarKt.m10133d(snackbarData, modifier7, z4, shape2, j12, j9, j13, f6, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m10150b((Composer) obj, ((Number) obj2).intValue());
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
                    small = shape;
                    if (composerMo14944y.mo14935p(small)) {
                    }
                    i5 |= i15;
                } else {
                    small = shape;
                }
                i5 |= i15;
            } else {
                small = shape;
            }
            if ((i3 & 24576) == 0) {
                if ((i4 & 16) == 0) {
                    jM10109a = j3;
                    if (composerMo14944y.mo14941v(jM10109a)) {
                        i13 = Http2.INITIAL_MAX_FRAME_SIZE;
                    }
                    i5 |= i13;
                } else {
                    jM10109a = j3;
                }
                i13 = Segment.SIZE;
                i5 |= i13;
            } else {
                jM10109a = j3;
            }
            if ((196608 & i3) == 0) {
                jM9420n = j4;
                if ((i4 & 32) == 0) {
                    i12 = 65536;
                } else {
                    i12 = 65536;
                }
                i5 |= i12;
            } else {
                jM9420n = j4;
            }
            if ((1572864 & i3) != 0) {
                if ((i4 & 64) == 0) {
                    i11 = 524288;
                } else {
                    i11 = 524288;
                }
                i5 |= i11;
            }
            i8 = i4 & 128;
            if (i8 != 0) {
                i5 |= 12582912;
            } else if ((i3 & 12582912) == 0) {
                if (composerMo14944y.mo14939t(f3)) {
                    i9 = 8388608;
                } else {
                    i9 = 4194304;
                }
                i5 |= i9;
            }
            if ((4793491 & i5) == 4793490) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i14 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i6 != 0) {
                        z3 = false;
                    }
                    if ((i4 & 8) != 0) {
                        i5 &= -7169;
                        small = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getSmall();
                    }
                    if ((i4 & 16) != 0) {
                        jM10109a = SnackbarDefaults.f14352a.m10109a(composerMo14944y, 6);
                        i5 &= -57345;
                    }
                    if ((i4 & 32) != 0) {
                        jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                        i5 &= -458753;
                    }
                    if ((i4 & 64) != 0) {
                        jM10110b = SnackbarDefaults.f14352a.m10110b(composerMo14944y, 6);
                        i5 &= -3670017;
                    } else {
                        jM10110b = j5;
                    }
                    if (i8 != 0) {
                        fM23553h = C1840Dp.m23553h(6);
                    } else {
                        fM23553h = f3;
                    }
                    i10 = i5;
                    j6 = jM9420n;
                    j7 = jM10110b;
                } else {
                    if (i14 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i6 != 0) {
                        z3 = false;
                    }
                    if ((i4 & 8) != 0) {
                        i5 &= -7169;
                        small = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getSmall();
                    }
                    if ((i4 & 16) != 0) {
                        jM10109a = SnackbarDefaults.f14352a.m10109a(composerMo14944y, 6);
                        i5 &= -57345;
                    }
                    if ((i4 & 32) != 0) {
                        jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                        i5 &= -458753;
                    }
                    if ((i4 & 64) != 0) {
                        jM10110b = SnackbarDefaults.f14352a.m10110b(composerMo14944y, 6);
                        i5 &= -3670017;
                    } else {
                        jM10110b = j5;
                    }
                    if (i8 != 0) {
                        fM23553h = C1840Dp.m23553h(6);
                    } else {
                        fM23553h = f3;
                    }
                    i10 = i5;
                    j6 = jM9420n;
                    j7 = jM10110b;
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(258660814, i10, -1, "androidx.compose.material.Snackbar (Snackbar.kt:163)");
                }
                actionLabel = snackbarData.getActionLabel();
                if (actionLabel != null) {
                    composerMo14944y.mo14936q(1609178760);
                    snackbarData2 = snackbarData;
                    ComposableLambda composableLambdaM16516e4 = ComposableLambdaKt.m16516e(1843479216, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.SnackbarKt$Snackbar$actionComposable$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m10151b(Composer composer2, int i16) {
                            if ((i16 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(1843479216, i16, -1, "androidx.compose.material.Snackbar.<anonymous> (Snackbar.kt:167)");
                            }
                            ButtonColors buttonColorsM9334g = ButtonDefaults.f12626a.m9334g(0L, j7, 0L, composer2, 3072, 5);
                            boolean zMo14911N = composer2.mo14911N(snackbarData2);
                            final SnackbarData snackbarData3 = snackbarData2;
                            Object objMo14909L = composer2.mo14909L();
                            if (zMo14911N || objMo14909L == Composer.INSTANCE.m14946a()) {
                                objMo14909L = new Function0<Unit>() { // from class: androidx.compose.material.SnackbarKt$Snackbar$actionComposable$1$1$1
                                    {
                                        super(0);
                                    }

                                    @Override // kotlin.jvm.functions.Function0
                                    public /* bridge */ /* synthetic */ Object invoke() {
                                        m168188invoke();
                                        return Unit.f175455a;
                                    }

                                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                    public final void m168188invoke() {
                                        snackbarData3.mo10107a();
                                    }
                                };
                                composer2.mo14902E(objMo14909L);
                            }
                            Function0 function0 = (Function0) objMo14909L;
                            final String str = actionLabel;
                            ButtonKt.m9338c(function0, null, false, null, null, null, null, buttonColorsM9334g, null, ComposableLambdaKt.m16516e(-929149933, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: androidx.compose.material.SnackbarKt$Snackbar$actionComposable$1.2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(3);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m10152b(RowScope rowScope, Composer composer3, int i17) {
                                    if ((i17 & 17) == 16 && composer3.mo14921b()) {
                                        composer3.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-929149933, i17, -1, "androidx.compose.material.Snackbar.<anonymous>.<anonymous> (Snackbar.kt:170)");
                                    }
                                    TextKt.m10467c(str, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer3, 0, 0, 131070);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                    m10152b((RowScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer2, 54), composer2, DriveFile.MODE_READ_WRITE, 382);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m10151b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54);
                    composerMo14944y.mo14933n();
                    composableLambda = composableLambdaM16516e4;
                } else {
                    snackbarData2 = snackbarData;
                    composerMo14944y.mo14936q(1609445763);
                    composerMo14944y.mo14933n();
                    composableLambda = null;
                }
                Modifier modifier8 = modifier2;
                m10132c(PaddingKt.m5391i(modifier2, C1840Dp.m23553h(12)), composableLambda, z3, small, jM10109a, j6, fM23553h, ComposableLambdaKt.m16516e(-261845785, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.SnackbarKt$Snackbar$3
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m10149b(Composer composer2, int i16) {
                        if ((i16 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-261845785, i16, -1, "androidx.compose.material.Snackbar.<anonymous> (Snackbar.kt:178)");
                        }
                        TextKt.m10467c(snackbarData2.getCom.bytedance.sdk.component.pglcrypt.PglCryptUtils.KEY_MESSAGE java.lang.String(), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer2, 0, 0, 131070);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m10149b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, (i10 & 896) | 12582912 | (i10 & 7168) | (57344 & i10) | (458752 & i10) | ((i10 >> 3) & 3670016), 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                j8 = j7;
                modifier2 = modifier8;
                f4 = fM23553h;
                z4 = z3;
                shape2 = small;
                j9 = j6;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i14 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i6 != 0) {
                        z3 = false;
                    }
                    if ((i4 & 8) != 0) {
                        i5 &= -7169;
                        small = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getSmall();
                    }
                    if ((i4 & 16) != 0) {
                        jM10109a = SnackbarDefaults.f14352a.m10109a(composerMo14944y, 6);
                        i5 &= -57345;
                    }
                    if ((i4 & 32) != 0) {
                        jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                        i5 &= -458753;
                    }
                    if ((i4 & 64) != 0) {
                        jM10110b = SnackbarDefaults.f14352a.m10110b(composerMo14944y, 6);
                        i5 &= -3670017;
                    } else {
                        jM10110b = j5;
                    }
                    if (i8 != 0) {
                        fM23553h = C1840Dp.m23553h(6);
                    } else {
                        fM23553h = f3;
                    }
                    i10 = i5;
                    j6 = jM9420n;
                    j7 = jM10110b;
                } else {
                    if (i14 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i6 != 0) {
                        z3 = false;
                    }
                    if ((i4 & 8) != 0) {
                        i5 &= -7169;
                        small = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getSmall();
                    }
                    if ((i4 & 16) != 0) {
                        jM10109a = SnackbarDefaults.f14352a.m10109a(composerMo14944y, 6);
                        i5 &= -57345;
                    }
                    if ((i4 & 32) != 0) {
                        jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                        i5 &= -458753;
                    }
                    if ((i4 & 64) != 0) {
                        jM10110b = SnackbarDefaults.f14352a.m10110b(composerMo14944y, 6);
                        i5 &= -3670017;
                    } else {
                        jM10110b = j5;
                    }
                    if (i8 != 0) {
                        fM23553h = C1840Dp.m23553h(6);
                    } else {
                        fM23553h = f3;
                    }
                    i10 = i5;
                    j6 = jM9420n;
                    j7 = jM10110b;
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(258660814, i10, -1, "androidx.compose.material.Snackbar (Snackbar.kt:163)");
                }
                actionLabel = snackbarData.getActionLabel();
                if (actionLabel != null) {
                    composerMo14944y.mo14936q(1609178760);
                    snackbarData2 = snackbarData;
                    ComposableLambda composableLambdaM16516e5 = ComposableLambdaKt.m16516e(1843479216, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.SnackbarKt$Snackbar$actionComposable$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m10151b(Composer composer2, int i16) {
                            if ((i16 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(1843479216, i16, -1, "androidx.compose.material.Snackbar.<anonymous> (Snackbar.kt:167)");
                            }
                            ButtonColors buttonColorsM9334g = ButtonDefaults.f12626a.m9334g(0L, j7, 0L, composer2, 3072, 5);
                            boolean zMo14911N = composer2.mo14911N(snackbarData2);
                            final SnackbarData snackbarData3 = snackbarData2;
                            Object objMo14909L = composer2.mo14909L();
                            if (zMo14911N || objMo14909L == Composer.INSTANCE.m14946a()) {
                                objMo14909L = new Function0<Unit>() { // from class: androidx.compose.material.SnackbarKt$Snackbar$actionComposable$1$1$1
                                    {
                                        super(0);
                                    }

                                    @Override // kotlin.jvm.functions.Function0
                                    public /* bridge */ /* synthetic */ Object invoke() {
                                        m168188invoke();
                                        return Unit.f175455a;
                                    }

                                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                    public final void m168188invoke() {
                                        snackbarData3.mo10107a();
                                    }
                                };
                                composer2.mo14902E(objMo14909L);
                            }
                            Function0 function0 = (Function0) objMo14909L;
                            final String str = actionLabel;
                            ButtonKt.m9338c(function0, null, false, null, null, null, null, buttonColorsM9334g, null, ComposableLambdaKt.m16516e(-929149933, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: androidx.compose.material.SnackbarKt$Snackbar$actionComposable$1.2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(3);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m10152b(RowScope rowScope, Composer composer3, int i17) {
                                    if ((i17 & 17) == 16 && composer3.mo14921b()) {
                                        composer3.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-929149933, i17, -1, "androidx.compose.material.Snackbar.<anonymous>.<anonymous> (Snackbar.kt:170)");
                                    }
                                    TextKt.m10467c(str, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer3, 0, 0, 131070);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                    m10152b((RowScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer2, 54), composer2, DriveFile.MODE_READ_WRITE, 382);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m10151b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54);
                    composerMo14944y.mo14933n();
                    composableLambda = composableLambdaM16516e5;
                } else {
                    snackbarData2 = snackbarData;
                    composerMo14944y.mo14936q(1609445763);
                    composerMo14944y.mo14933n();
                    composableLambda = null;
                }
                Modifier modifier9 = modifier2;
                m10132c(PaddingKt.m5391i(modifier2, C1840Dp.m23553h(12)), composableLambda, z3, small, jM10109a, j6, fM23553h, ComposableLambdaKt.m16516e(-261845785, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.SnackbarKt$Snackbar$3
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m10149b(Composer composer2, int i16) {
                        if ((i16 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-261845785, i16, -1, "androidx.compose.material.Snackbar.<anonymous> (Snackbar.kt:178)");
                        }
                        TextKt.m10467c(snackbarData2.getCom.bytedance.sdk.component.pglcrypt.PglCryptUtils.KEY_MESSAGE java.lang.String(), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer2, 0, 0, 131070);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m10149b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, (i10 & 896) | 12582912 | (i10 & 7168) | (57344 & i10) | (458752 & i10) | ((i10 >> 3) & 3670016), 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                j8 = j7;
                modifier2 = modifier9;
                f4 = fM23553h;
                z4 = z3;
                shape2 = small;
                j9 = j6;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier10 = modifier2;
                final long j14 = jM10109a;
                final long j15 = j8;
                final float f7 = f4;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.SnackbarKt$Snackbar$4
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m10150b(Composer composer2, int i16) {
                        SnackbarKt.m10133d(snackbarData, modifier10, z4, shape2, j14, j9, j15, f7, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m10150b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 384;
        z3 = z2;
        if ((i3 & 3072) == 0) {
            if ((i4 & 8) == 0) {
                small = shape;
                if (composerMo14944y.mo14935p(small)) {
                }
                i5 |= i15;
            } else {
                small = shape;
            }
            i5 |= i15;
        } else {
            small = shape;
        }
        if ((i3 & 24576) == 0) {
            if ((i4 & 16) == 0) {
                jM10109a = j3;
                if (composerMo14944y.mo14941v(jM10109a)) {
                    i13 = Http2.INITIAL_MAX_FRAME_SIZE;
                }
                i5 |= i13;
            } else {
                jM10109a = j3;
            }
            i13 = Segment.SIZE;
            i5 |= i13;
        } else {
            jM10109a = j3;
        }
        if ((196608 & i3) == 0) {
            jM9420n = j4;
            if ((i4 & 32) == 0) {
                i12 = 65536;
            } else {
                i12 = 65536;
            }
            i5 |= i12;
        } else {
            jM9420n = j4;
        }
        if ((1572864 & i3) != 0) {
            if ((i4 & 64) == 0) {
                i11 = 524288;
            } else {
                i11 = 524288;
            }
            i5 |= i11;
        }
        i8 = i4 & 128;
        if (i8 != 0) {
            i5 |= 12582912;
        } else if ((i3 & 12582912) == 0) {
            if (composerMo14944y.mo14939t(f3)) {
                i9 = 8388608;
            } else {
                i9 = 4194304;
            }
            i5 |= i9;
        }
        if ((4793491 & i5) == 4793490) {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i14 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i6 != 0) {
                    z3 = false;
                }
                if ((i4 & 8) != 0) {
                    i5 &= -7169;
                    small = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getSmall();
                }
                if ((i4 & 16) != 0) {
                    jM10109a = SnackbarDefaults.f14352a.m10109a(composerMo14944y, 6);
                    i5 &= -57345;
                }
                if ((i4 & 32) != 0) {
                    jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                    i5 &= -458753;
                }
                if ((i4 & 64) != 0) {
                    jM10110b = SnackbarDefaults.f14352a.m10110b(composerMo14944y, 6);
                    i5 &= -3670017;
                } else {
                    jM10110b = j5;
                }
                if (i8 != 0) {
                    fM23553h = C1840Dp.m23553h(6);
                } else {
                    fM23553h = f3;
                }
                i10 = i5;
                j6 = jM9420n;
                j7 = jM10110b;
            } else {
                if (i14 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i6 != 0) {
                    z3 = false;
                }
                if ((i4 & 8) != 0) {
                    i5 &= -7169;
                    small = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getSmall();
                }
                if ((i4 & 16) != 0) {
                    jM10109a = SnackbarDefaults.f14352a.m10109a(composerMo14944y, 6);
                    i5 &= -57345;
                }
                if ((i4 & 32) != 0) {
                    jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                    i5 &= -458753;
                }
                if ((i4 & 64) != 0) {
                    jM10110b = SnackbarDefaults.f14352a.m10110b(composerMo14944y, 6);
                    i5 &= -3670017;
                } else {
                    jM10110b = j5;
                }
                if (i8 != 0) {
                    fM23553h = C1840Dp.m23553h(6);
                } else {
                    fM23553h = f3;
                }
                i10 = i5;
                j6 = jM9420n;
                j7 = jM10110b;
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(258660814, i10, -1, "androidx.compose.material.Snackbar (Snackbar.kt:163)");
            }
            actionLabel = snackbarData.getActionLabel();
            if (actionLabel != null) {
                composerMo14944y.mo14936q(1609178760);
                snackbarData2 = snackbarData;
                ComposableLambda composableLambdaM16516e6 = ComposableLambdaKt.m16516e(1843479216, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.SnackbarKt$Snackbar$actionComposable$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m10151b(Composer composer2, int i16) {
                        if ((i16 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1843479216, i16, -1, "androidx.compose.material.Snackbar.<anonymous> (Snackbar.kt:167)");
                        }
                        ButtonColors buttonColorsM9334g = ButtonDefaults.f12626a.m9334g(0L, j7, 0L, composer2, 3072, 5);
                        boolean zMo14911N = composer2.mo14911N(snackbarData2);
                        final SnackbarData snackbarData3 = snackbarData2;
                        Object objMo14909L = composer2.mo14909L();
                        if (zMo14911N || objMo14909L == Composer.INSTANCE.m14946a()) {
                            objMo14909L = new Function0<Unit>() { // from class: androidx.compose.material.SnackbarKt$Snackbar$actionComposable$1$1$1
                                {
                                    super(0);
                                }

                                @Override // kotlin.jvm.functions.Function0
                                public /* bridge */ /* synthetic */ Object invoke() {
                                    m168188invoke();
                                    return Unit.f175455a;
                                }

                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                public final void m168188invoke() {
                                    snackbarData3.mo10107a();
                                }
                            };
                            composer2.mo14902E(objMo14909L);
                        }
                        Function0 function0 = (Function0) objMo14909L;
                        final String str = actionLabel;
                        ButtonKt.m9338c(function0, null, false, null, null, null, null, buttonColorsM9334g, null, ComposableLambdaKt.m16516e(-929149933, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: androidx.compose.material.SnackbarKt$Snackbar$actionComposable$1.2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(3);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m10152b(RowScope rowScope, Composer composer3, int i17) {
                                if ((i17 & 17) == 16 && composer3.mo14921b()) {
                                    composer3.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-929149933, i17, -1, "androidx.compose.material.Snackbar.<anonymous>.<anonymous> (Snackbar.kt:170)");
                                }
                                TextKt.m10467c(str, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer3, 0, 0, 131070);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                m10152b((RowScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                                return Unit.f175455a;
                            }
                        }, composer2, 54), composer2, DriveFile.MODE_READ_WRITE, 382);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m10151b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54);
                composerMo14944y.mo14933n();
                composableLambda = composableLambdaM16516e6;
            } else {
                snackbarData2 = snackbarData;
                composerMo14944y.mo14936q(1609445763);
                composerMo14944y.mo14933n();
                composableLambda = null;
            }
            Modifier modifier11 = modifier2;
            m10132c(PaddingKt.m5391i(modifier2, C1840Dp.m23553h(12)), composableLambda, z3, small, jM10109a, j6, fM23553h, ComposableLambdaKt.m16516e(-261845785, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.SnackbarKt$Snackbar$3
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m10149b(Composer composer2, int i16) {
                    if ((i16 & 3) == 2 && composer2.mo14921b()) {
                        composer2.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-261845785, i16, -1, "androidx.compose.material.Snackbar.<anonymous> (Snackbar.kt:178)");
                    }
                    TextKt.m10467c(snackbarData2.getCom.bytedance.sdk.component.pglcrypt.PglCryptUtils.KEY_MESSAGE java.lang.String(), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer2, 0, 0, 131070);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m10149b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54), composerMo14944y, (i10 & 896) | 12582912 | (i10 & 7168) | (57344 & i10) | (458752 & i10) | ((i10 >> 3) & 3670016), 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            j8 = j7;
            modifier2 = modifier11;
            f4 = fM23553h;
            z4 = z3;
            shape2 = small;
            j9 = j6;
        } else {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i14 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i6 != 0) {
                    z3 = false;
                }
                if ((i4 & 8) != 0) {
                    i5 &= -7169;
                    small = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getSmall();
                }
                if ((i4 & 16) != 0) {
                    jM10109a = SnackbarDefaults.f14352a.m10109a(composerMo14944y, 6);
                    i5 &= -57345;
                }
                if ((i4 & 32) != 0) {
                    jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                    i5 &= -458753;
                }
                if ((i4 & 64) != 0) {
                    jM10110b = SnackbarDefaults.f14352a.m10110b(composerMo14944y, 6);
                    i5 &= -3670017;
                } else {
                    jM10110b = j5;
                }
                if (i8 != 0) {
                    fM23553h = C1840Dp.m23553h(6);
                } else {
                    fM23553h = f3;
                }
                i10 = i5;
                j6 = jM9420n;
                j7 = jM10110b;
            } else {
                if (i14 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i6 != 0) {
                    z3 = false;
                }
                if ((i4 & 8) != 0) {
                    i5 &= -7169;
                    small = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getSmall();
                }
                if ((i4 & 16) != 0) {
                    jM10109a = SnackbarDefaults.f14352a.m10109a(composerMo14944y, 6);
                    i5 &= -57345;
                }
                if ((i4 & 32) != 0) {
                    jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                    i5 &= -458753;
                }
                if ((i4 & 64) != 0) {
                    jM10110b = SnackbarDefaults.f14352a.m10110b(composerMo14944y, 6);
                    i5 &= -3670017;
                } else {
                    jM10110b = j5;
                }
                if (i8 != 0) {
                    fM23553h = C1840Dp.m23553h(6);
                } else {
                    fM23553h = f3;
                }
                i10 = i5;
                j6 = jM9420n;
                j7 = jM10110b;
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(258660814, i10, -1, "androidx.compose.material.Snackbar (Snackbar.kt:163)");
            }
            actionLabel = snackbarData.getActionLabel();
            if (actionLabel != null) {
                composerMo14944y.mo14936q(1609178760);
                snackbarData2 = snackbarData;
                ComposableLambda composableLambdaM16516e7 = ComposableLambdaKt.m16516e(1843479216, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.SnackbarKt$Snackbar$actionComposable$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m10151b(Composer composer2, int i16) {
                        if ((i16 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1843479216, i16, -1, "androidx.compose.material.Snackbar.<anonymous> (Snackbar.kt:167)");
                        }
                        ButtonColors buttonColorsM9334g = ButtonDefaults.f12626a.m9334g(0L, j7, 0L, composer2, 3072, 5);
                        boolean zMo14911N = composer2.mo14911N(snackbarData2);
                        final SnackbarData snackbarData3 = snackbarData2;
                        Object objMo14909L = composer2.mo14909L();
                        if (zMo14911N || objMo14909L == Composer.INSTANCE.m14946a()) {
                            objMo14909L = new Function0<Unit>() { // from class: androidx.compose.material.SnackbarKt$Snackbar$actionComposable$1$1$1
                                {
                                    super(0);
                                }

                                @Override // kotlin.jvm.functions.Function0
                                public /* bridge */ /* synthetic */ Object invoke() {
                                    m168188invoke();
                                    return Unit.f175455a;
                                }

                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                public final void m168188invoke() {
                                    snackbarData3.mo10107a();
                                }
                            };
                            composer2.mo14902E(objMo14909L);
                        }
                        Function0 function0 = (Function0) objMo14909L;
                        final String str = actionLabel;
                        ButtonKt.m9338c(function0, null, false, null, null, null, null, buttonColorsM9334g, null, ComposableLambdaKt.m16516e(-929149933, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: androidx.compose.material.SnackbarKt$Snackbar$actionComposable$1.2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(3);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m10152b(RowScope rowScope, Composer composer3, int i17) {
                                if ((i17 & 17) == 16 && composer3.mo14921b()) {
                                    composer3.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-929149933, i17, -1, "androidx.compose.material.Snackbar.<anonymous>.<anonymous> (Snackbar.kt:170)");
                                }
                                TextKt.m10467c(str, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer3, 0, 0, 131070);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                m10152b((RowScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                                return Unit.f175455a;
                            }
                        }, composer2, 54), composer2, DriveFile.MODE_READ_WRITE, 382);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m10151b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54);
                composerMo14944y.mo14933n();
                composableLambda = composableLambdaM16516e7;
            } else {
                snackbarData2 = snackbarData;
                composerMo14944y.mo14936q(1609445763);
                composerMo14944y.mo14933n();
                composableLambda = null;
            }
            Modifier modifier12 = modifier2;
            m10132c(PaddingKt.m5391i(modifier2, C1840Dp.m23553h(12)), composableLambda, z3, small, jM10109a, j6, fM23553h, ComposableLambdaKt.m16516e(-261845785, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.SnackbarKt$Snackbar$3
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m10149b(Composer composer2, int i16) {
                    if ((i16 & 3) == 2 && composer2.mo14921b()) {
                        composer2.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-261845785, i16, -1, "androidx.compose.material.Snackbar.<anonymous> (Snackbar.kt:178)");
                    }
                    TextKt.m10467c(snackbarData2.getCom.bytedance.sdk.component.pglcrypt.PglCryptUtils.KEY_MESSAGE java.lang.String(), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer2, 0, 0, 131070);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m10149b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54), composerMo14944y, (i10 & 896) | 12582912 | (i10 & 7168) | (57344 & i10) | (458752 & i10) | ((i10 >> 3) & 3670016), 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            j8 = j7;
            modifier2 = modifier12;
            f4 = fM23553h;
            z4 = z3;
            shape2 = small;
            j9 = j6;
        }
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            final Modifier modifier13 = modifier2;
            final long j16 = jM10109a;
            final long j17 = j8;
            final float f8 = f4;
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.SnackbarKt$Snackbar$4
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m10150b(Composer composer2, int i16) {
                    SnackbarKt.m10133d(snackbarData, modifier13, z4, shape2, j16, j9, j17, f8, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m10150b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static final void m10134e(final Function2 function2, Composer composer, final int i3) {
        int i4;
        Composer composerMo14944y = composer.mo14944y(917397959);
        if ((i3 & 6) == 0) {
            i4 = (composerMo14944y.mo14911N(function2) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i4 & 3) == 2 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
        } else {
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(917397959, i4, -1, "androidx.compose.material.TextOnlySnackbar (Snackbar.kt:238)");
            }
            SnackbarKt$TextOnlySnackbar$2 snackbarKt$TextOnlySnackbar$2 = new MeasurePolicy() { // from class: androidx.compose.material.SnackbarKt$TextOnlySnackbar$2
                @Override // androidx.compose.p005ui.layout.MeasurePolicy
                /* JADX INFO: renamed from: a */
                public final MeasureResult mo2693a(MeasureScope measureScope, List list, long j3) {
                    final ArrayList arrayList = new ArrayList(list.size());
                    int size = list.size();
                    boolean z2 = false;
                    int iMo19640g0 = Integer.MIN_VALUE;
                    int iMo19640g1 = Integer.MIN_VALUE;
                    int iMax = 0;
                    for (int i5 = 0; i5 < size; i5++) {
                        Placeable placeableMo19637f0 = ((Measurable) list.get(i5)).mo19637f0(j3);
                        arrayList.add(placeableMo19637f0);
                        if (placeableMo19637f0.mo19640g0(androidx.compose.p005ui.layout.AlignmentLineKt.m19572a()) != Integer.MIN_VALUE && (iMo19640g0 == Integer.MIN_VALUE || placeableMo19637f0.mo19640g0(androidx.compose.p005ui.layout.AlignmentLineKt.m19572a()) < iMo19640g0)) {
                            iMo19640g0 = placeableMo19637f0.mo19640g0(androidx.compose.p005ui.layout.AlignmentLineKt.m19572a());
                        }
                        if (placeableMo19637f0.mo19640g0(androidx.compose.p005ui.layout.AlignmentLineKt.m19573b()) != Integer.MIN_VALUE && (iMo19640g1 == Integer.MIN_VALUE || placeableMo19637f0.mo19640g0(androidx.compose.p005ui.layout.AlignmentLineKt.m19573b()) > iMo19640g1)) {
                            iMo19640g1 = placeableMo19637f0.mo19640g0(androidx.compose.p005ui.layout.AlignmentLineKt.m19573b());
                        }
                        iMax = Math.max(iMax, placeableMo19637f0.getHeight());
                    }
                    if (iMo19640g0 != Integer.MIN_VALUE && iMo19640g1 != Integer.MIN_VALUE) {
                        z2 = true;
                    }
                    final int iMax2 = Math.max(measureScope.mo4391b1((iMo19640g0 == iMo19640g1 || !z2) ? SnackbarKt.f14414h : SnackbarKt.f14415i), iMax);
                    return AbstractC1627e.m19872b(measureScope, Constraints.m23518l(j3), iMax2, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.material.SnackbarKt$TextOnlySnackbar$2.2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m10153b(Placeable.PlacementScope placementScope) {
                            ArrayList arrayList2 = arrayList;
                            int i6 = iMax2;
                            int size2 = arrayList2.size();
                            for (int i7 = 0; i7 < size2; i7++) {
                                Placeable placeable = (Placeable) arrayList2.get(i7);
                                Placeable.PlacementScope.m19800m(placementScope, placeable, 0, (i6 - placeable.getHeight()) / 2, 0.0f, 4, null);
                            }
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m10153b((Placeable.PlacementScope) obj);
                            return Unit.f175455a;
                        }
                    }, 4, null);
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
            Updater.m15877e(composerM15873a, snackbarKt$TextOnlySnackbar$2, companion2.m19971c());
            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion2.m19973e());
            Function2 function2M19970b = companion2.m19970b();
            if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            }
            Updater.m15877e(composerM15873a, modifierM16934e, companion2.m19972d());
            Modifier modifierM5392j = PaddingKt.m5392j(companion, f14408b, f14411e);
            MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
            int iM14891a2 = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d2 = composerMo14944y.mo14923d();
            Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5392j);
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
            composerMo14944y.mo14926g();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        ScopeUpdateScope scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.SnackbarKt$TextOnlySnackbar$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m10154b(Composer composer2, int i5) {
                    SnackbarKt.m10134e(function2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1));
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m10154b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }
}
