package androidx.compose.material;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.p005ui.Alignment;
import androidx.compose.p005ui.ComposedModifierKt;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.graphics.Shape;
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
import androidx.compose.p005ui.unit.C1840Dp;
import androidx.compose.p005ui.unit.Constraints;
import androidx.compose.p005ui.unit.ConstraintsKt;
import androidx.compose.p005ui.unit.TextUnitKt;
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
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.http2.Http2;
import okio.Segment;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a{\u0010\r\u001a\u00020\u00012\u0011\u0010\u0003\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0002\b\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0015\b\u0002\u0010\u0006\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000¢\u0006\u0002\b\u00022\u0015\b\u0002\u0010\u0007\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000¢\u0006\u0002\b\u00022\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\nH\u0001ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a=\u0010\u0010\u001a\u00020\u0001*\u00020\u000f2\u0013\u0010\u0006\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000¢\u0006\u0002\b\u00022\u0013\u0010\u0007\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000¢\u0006\u0002\b\u0002H\u0001¢\u0006\u0004\b\u0010\u0010\u0011\u001a5\u0010\u0016\u001a\u00020\u00012\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00122\u0011\u0010\u0015\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0002\b\u0002H\u0001ø\u0001\u0000¢\u0006\u0004\b\u0016\u0010\u0017\"\u0014\u0010\u0019\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0018\"\u0014\u0010\u001a\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0018\"\u0014\u0010\u001d\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u001c\"\u0014\u0010\u001f\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001c\"\u0014\u0010!\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010\u001c\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\""}, m150671d2 = {"Lkotlin/Function0;", "", "Landroidx/compose/runtime/Composable;", "buttons", "Landroidx/compose/ui/Modifier;", "modifier", "title", "text", "Landroidx/compose/ui/graphics/Shape;", "shape", "Landroidx/compose/ui/graphics/Color;", TtmlNode.ATTR_TTS_BACKGROUND_COLOR, "contentColor", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/graphics/Shape;JJLandroidx/compose/runtime/Composer;II)V", "Landroidx/compose/foundation/layout/ColumnScope;", "a", "(Landroidx/compose/foundation/layout/ColumnScope;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/ui/unit/Dp;", "mainAxisSpacing", "crossAxisSpacing", "content", "c", "(FFLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/ui/Modifier;", "TitlePadding", "TextPadding", "Landroidx/compose/ui/unit/TextUnit;", "J", "TitleBaselineDistanceFromTop", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "TextBaselineDistanceFromTitle", "e", "TextBaselineDistanceFromTop", "material_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class AlertDialogKt {

    /* JADX INFO: renamed from: a */
    private static final Modifier f11910a;

    /* JADX INFO: renamed from: b */
    private static final Modifier f11911b;

    /* JADX INFO: renamed from: c */
    private static final long f11912c;

    /* JADX INFO: renamed from: d */
    private static final long f11913d;

    /* JADX INFO: renamed from: e */
    private static final long f11914e;

    static {
        Modifier.Companion companion = Modifier.INSTANCE;
        float f3 = 24;
        f11910a = PaddingKt.m5395m(companion, C1840Dp.m23553h(f3), 0.0f, C1840Dp.m23553h(f3), 0.0f, 10, null);
        f11911b = PaddingKt.m5395m(companion, C1840Dp.m23553h(f3), 0.0f, C1840Dp.m23553h(f3), C1840Dp.m23553h(28), 2, null);
        f11912c = TextUnitKt.m23667f(40);
        f11913d = TextUnitKt.m23667f(36);
        f11914e = TextUnitKt.m23667f(38);
    }

    /* JADX INFO: renamed from: a */
    public static final void m9028a(final ColumnScope columnScope, final Function2 function2, final Function2 function3, Composer composer, final int i3) {
        int i4;
        Composer composerMo14944y = composer.mo14944y(-555573207);
        if ((i3 & 6) == 0) {
            i4 = (composerMo14944y.mo14935p(columnScope) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= composerMo14944y.mo14911N(function2) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= composerMo14944y.mo14911N(function3) ? 256 : 128;
        }
        if ((i4 & 147) == 146 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
        } else {
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-555573207, i4, -1, "androidx.compose.material.AlertDialogBaselineLayout (AlertDialog.kt:97)");
            }
            Modifier modifierMo5108a = columnScope.mo5108a(Modifier.INSTANCE, 1.0f, false);
            AlertDialogKt$AlertDialogBaselineLayout$2 alertDialogKt$AlertDialogBaselineLayout$2 = new MeasurePolicy() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogBaselineLayout$2
                /* JADX WARN: Code duplicated, block: B:39:0x00a9  */
                /* JADX WARN: Code duplicated, block: B:47:0x00c3  */
                /* JADX WARN: Code duplicated, block: B:56:0x00e5  */
                @Override // androidx.compose.p005ui.layout.MeasurePolicy
                /* JADX INFO: renamed from: a */
                public final MeasureResult mo2693a(MeasureScope measureScope, List list, long j3) {
                    Object obj;
                    Object obj2;
                    int iIntValue;
                    int iIntValue2;
                    int iIntValue3;
                    final int i5;
                    int size = list.size();
                    int height = 0;
                    int i6 = 0;
                    while (true) {
                        if (i6 >= size) {
                            obj = null;
                            break;
                        }
                        obj = list.get(i6);
                        if (Intrinsics.m151739e(LayoutIdKt.m19666a((Measurable) obj), "title")) {
                            break;
                        }
                        i6++;
                    }
                    Measurable measurable = (Measurable) obj;
                    final Placeable placeableMo19637f0 = measurable != null ? measurable.mo19637f0(Constraints.m23510d(j3, 0, 0, 0, 0, 11, null)) : null;
                    int size2 = list.size();
                    int i7 = 0;
                    while (true) {
                        if (i7 >= size2) {
                            obj2 = null;
                            break;
                        }
                        obj2 = list.get(i7);
                        if (Intrinsics.m151739e(LayoutIdKt.m19666a((Measurable) obj2), "text")) {
                            break;
                        }
                        i7++;
                    }
                    Measurable measurable2 = (Measurable) obj2;
                    final Placeable placeableMo19637f1 = measurable2 != null ? measurable2.mo19637f0(Constraints.m23510d(j3, 0, 0, 0, 0, 11, null)) : null;
                    int iMax = Math.max(placeableMo19637f0 != null ? placeableMo19637f0.getWidth() : 0, placeableMo19637f1 != null ? placeableMo19637f1.getWidth() : 0);
                    if (placeableMo19637f0 == null) {
                        iIntValue = 0;
                    } else {
                        int iIntValue4 = Integer.valueOf(placeableMo19637f0.mo19640g0(AlignmentLineKt.m19572a())).intValue();
                        Integer numValueOf = iIntValue4 == Integer.MIN_VALUE ? null : Integer.valueOf(iIntValue4);
                        if (numValueOf != null) {
                            iIntValue = numValueOf.intValue();
                        } else {
                            iIntValue = 0;
                        }
                    }
                    if (placeableMo19637f0 == null) {
                        iIntValue2 = 0;
                    } else {
                        int iMo19640g0 = placeableMo19637f0.mo19640g0(AlignmentLineKt.m19573b());
                        Integer numValueOf2 = iMo19640g0 == Integer.MIN_VALUE ? null : Integer.valueOf(iMo19640g0);
                        if (numValueOf2 != null) {
                            iIntValue2 = numValueOf2.intValue();
                        } else {
                            iIntValue2 = 0;
                        }
                    }
                    final int iMo4385H1 = measureScope.mo4385H1(AlertDialogKt.f11912c) - iIntValue;
                    if (placeableMo19637f1 == null) {
                        iIntValue3 = 0;
                    } else {
                        int iMo19640g1 = placeableMo19637f1.mo19640g0(AlignmentLineKt.m19572a());
                        Integer numValueOf3 = iMo19640g1 != Integer.MIN_VALUE ? Integer.valueOf(iMo19640g1) : null;
                        if (numValueOf3 != null) {
                            iIntValue3 = numValueOf3.intValue();
                        } else {
                            iIntValue3 = 0;
                        }
                    }
                    int iMo4385H2 = placeableMo19637f0 == null ? measureScope.mo4385H1(AlertDialogKt.f11914e) : measureScope.mo4385H1(AlertDialogKt.f11913d);
                    int height2 = placeableMo19637f0 != null ? placeableMo19637f0.getHeight() + iMo4385H1 : 0;
                    if (placeableMo19637f0 == null) {
                        i5 = iMo4385H2 - iIntValue3;
                    } else {
                        i5 = (iIntValue2 == 0 ? height2 - iIntValue3 : (iMo4385H1 + iIntValue2) - iIntValue3) + iMo4385H2;
                    }
                    if (placeableMo19637f1 != null) {
                        if (iIntValue2 == 0) {
                            height = (placeableMo19637f1.getHeight() + iMo4385H2) - iIntValue3;
                        } else {
                            height = ((placeableMo19637f1.getHeight() + iMo4385H2) - iIntValue3) - ((placeableMo19637f0 != null ? placeableMo19637f0.getHeight() : 0) - iIntValue2);
                        }
                    }
                    return AbstractC1627e.m19872b(measureScope, iMax, height + height2, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogBaselineLayout$2.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9034b(Placeable.PlacementScope placementScope) {
                            Placeable placeable = placeableMo19637f0;
                            if (placeable != null) {
                                Placeable.PlacementScope.m19798i(placementScope, placeable, 0, iMo4385H1, 0.0f, 4, null);
                            }
                            Placeable placeable2 = placeableMo19637f1;
                            if (placeable2 != null) {
                                Placeable.PlacementScope.m19798i(placementScope, placeable2, 0, i5, 0.0f, 4, null);
                            }
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj3) {
                            m9034b((Placeable.PlacementScope) obj3);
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
            int iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d = composerMo14944y.mo14923d();
            Modifier modifierM16934e = ComposedModifierKt.m16934e(composerMo14944y, modifierMo5108a);
            ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
            Function0 function0M19969a = companion.m19969a();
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
            Updater.m15877e(composerM15873a, alertDialogKt$AlertDialogBaselineLayout$2, companion.m19971c());
            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion.m19973e());
            Function2 function2M19970b = companion.m19970b();
            if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            }
            Updater.m15877e(composerM15873a, modifierM16934e, companion.m19972d());
            if (function2 == null) {
                composerMo14944y.mo14936q(1310700478);
            } else {
                composerMo14944y.mo14936q(1310700479);
                Modifier modifierM19667b = LayoutIdKt.m19667b(f11910a, "title");
                Alignment.Companion companion2 = Alignment.INSTANCE;
                Modifier modifierMo5109b = columnScope.mo5109b(modifierM19667b, companion2.m16919k());
                MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(companion2.m16923o(), false);
                int iM14891a2 = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d2 = composerMo14944y.mo14923d();
                Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composerMo14944y, modifierMo5109b);
                Function0 function0M19969a2 = companion.m19969a();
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
                Updater.m15877e(composerM15873a2, measurePolicyM5080h, companion.m19971c());
                Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion.m19973e());
                Function2 function2M19970b2 = companion.m19970b();
                if (composerM15873a2.getInserting() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                    composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                    composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                }
                Updater.m15877e(composerM15873a2, modifierM16934e2, companion.m19972d());
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                function2.invoke(composerMo14944y, 0);
                composerMo14944y.mo14926g();
            }
            composerMo14944y.mo14933n();
            if (function3 == null) {
                composerMo14944y.mo14936q(1310868994);
            } else {
                composerMo14944y.mo14936q(1310868995);
                Modifier modifierM19667b2 = LayoutIdKt.m19667b(f11911b, "text");
                Alignment.Companion companion3 = Alignment.INSTANCE;
                Modifier modifierMo5109b2 = columnScope.mo5109b(modifierM19667b2, companion3.m16919k());
                MeasurePolicy measurePolicyM5080h2 = BoxKt.m5080h(companion3.m16923o(), false);
                int iM14891a3 = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d3 = composerMo14944y.mo14923d();
                Modifier modifierM16934e3 = ComposedModifierKt.m16934e(composerMo14944y, modifierMo5109b2);
                Function0 function0M19969a3 = companion.m19969a();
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
                Updater.m15877e(composerM15873a3, measurePolicyM5080h2, companion.m19971c());
                Updater.m15877e(composerM15873a3, compositionLocalMapMo14923d3, companion.m19973e());
                Function2 function2M19970b3 = companion.m19970b();
                if (composerM15873a3.getInserting() || !Intrinsics.m151739e(composerM15873a3.mo14909L(), Integer.valueOf(iM14891a3))) {
                    composerM15873a3.mo14902E(Integer.valueOf(iM14891a3));
                    composerM15873a3.mo14922c(Integer.valueOf(iM14891a3), function2M19970b3);
                }
                Updater.m15877e(composerM15873a3, modifierM16934e3, companion.m19972d());
                BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.f7298a;
                function3.invoke(composerMo14944y, 0);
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
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogBaselineLayout$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m9035b(Composer composer2, int i5) {
                    AlertDialogKt.m9028a(columnScope, function2, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1));
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m9035b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0117 A[PHI: r0 r3 r4 r6 r7 r8
      0x0117: PHI (r0v7 androidx.compose.ui.Modifier) = (r0v4 androidx.compose.ui.Modifier), (r0v12 androidx.compose.ui.Modifier) binds: [B:119:0x0150, B:99:0x0112] A[DONT_GENERATE, DONT_INLINE]
      0x0117: PHI (r3v28 int) = (r3v19 int), (r3v31 int) binds: [B:119:0x0150, B:99:0x0112] A[DONT_GENERATE, DONT_INLINE]
      0x0117: PHI (r4v5 kotlin.jvm.functions.Function2) = (r4v2 kotlin.jvm.functions.Function2), (r4v6 kotlin.jvm.functions.Function2) binds: [B:119:0x0150, B:99:0x0112] A[DONT_GENERATE, DONT_INLINE]
      0x0117: PHI (r6v12 androidx.compose.ui.graphics.Shape) = (r6v7 androidx.compose.ui.graphics.Shape), (r6v13 androidx.compose.ui.graphics.Shape) binds: [B:119:0x0150, B:99:0x0112] A[DONT_GENERATE, DONT_INLINE]
      0x0117: PHI (r7v6 kotlin.jvm.functions.Function2) = (r7v3 kotlin.jvm.functions.Function2), (r7v2 kotlin.jvm.functions.Function2) binds: [B:119:0x0150, B:99:0x0112] A[DONT_GENERATE, DONT_INLINE]
      0x0117: PHI (r8v11 long) = (r8v7 long), (r8v12 long) binds: [B:119:0x0150, B:99:0x0112] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:101:0x011a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:102:0x011c  */
    /* JADX WARN: Code duplicated, block: B:103:0x011f  */
    /* JADX WARN: Code duplicated, block: B:106:0x0124  */
    /* JADX WARN: Code duplicated, block: B:109:0x0128  */
    /* JADX WARN: Code duplicated, block: B:112:0x012e  */
    /* JADX WARN: Code duplicated, block: B:113:0x013b  */
    /* JADX WARN: Code duplicated, block: B:116:0x0140  */
    /* JADX WARN: Code duplicated, block: B:117:0x014d  */
    /* JADX WARN: Code duplicated, block: B:120:0x0152  */
    /* JADX WARN: Code duplicated, block: B:123:0x0166  */
    /* JADX WARN: Code duplicated, block: B:126:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:130:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:132:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0043  */
    /* JADX WARN: Code duplicated, block: B:28:0x0048  */
    /* JADX WARN: Code duplicated, block: B:30:0x004c  */
    /* JADX WARN: Code duplicated, block: B:32:0x0054  */
    /* JADX WARN: Code duplicated, block: B:33:0x0057  */
    /* JADX WARN: Code duplicated, block: B:37:0x005e  */
    /* JADX WARN: Code duplicated, block: B:39:0x0063  */
    /* JADX WARN: Code duplicated, block: B:41:0x0067  */
    /* JADX WARN: Code duplicated, block: B:43:0x006f  */
    /* JADX WARN: Code duplicated, block: B:44:0x0072  */
    /* JADX WARN: Code duplicated, block: B:48:0x0079  */
    /* JADX WARN: Code duplicated, block: B:50:0x007d  */
    /* JADX WARN: Code duplicated, block: B:52:0x0085  */
    /* JADX WARN: Code duplicated, block: B:53:0x0088  */
    /* JADX WARN: Code duplicated, block: B:56:0x008e  */
    /* JADX WARN: Code duplicated, block: B:59:0x0095  */
    /* JADX WARN: Code duplicated, block: B:61:0x0099  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:64:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:67:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:70:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:72:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:74:0x00be  */
    /* JADX WARN: Code duplicated, block: B:75:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:78:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:81:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:85:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:87:0x00f7  */
    /* JADX INFO: renamed from: b */
    public static final void m9029b(final Function2 function2, Modifier modifier, Function2 function3, Function2 function4, Shape shape, long j3, long j4, Composer composer, final int i3, final int i4) {
        int i5;
        int i6;
        final Function2 function5;
        int i7;
        int i8;
        Function2 function6;
        int i9;
        Shape shape2;
        long j5;
        long j6;
        Modifier modifier2;
        final Function2 function7;
        Shape medium;
        long jM9420n;
        long j7;
        Modifier modifier3;
        final Shape shape3;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        int i10;
        Composer composerMo14944y = composer.mo14944y(-453679601);
        if ((i4 & 1) != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = (composerMo14944y.mo14911N(function2) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        int i11 = i4 & 2;
        if (i11 == 0) {
            if ((i3 & 48) == 0) {
                i5 |= composerMo14944y.mo14935p(modifier) ? 32 : 16;
            }
            i6 = i4 & 4;
            if (i6 != 0) {
                if ((i3 & 384) == 0) {
                    function5 = function3;
                    if (composerMo14944y.mo14911N(function5)) {
                        i7 = 256;
                    } else {
                        i7 = 128;
                    }
                    i5 |= i7;
                }
                i8 = i4 & 8;
                if (i8 != 0) {
                    if ((i3 & 3072) == 0) {
                        function6 = function4;
                        if (composerMo14944y.mo14911N(function6)) {
                            i9 = C13781a.f101803n;
                        } else {
                            i9 = 1024;
                        }
                        i5 |= i9;
                    }
                    if ((i3 & 24576) == 0) {
                        if ((i4 & 16) == 0) {
                            shape2 = shape;
                            if (composerMo14944y.mo14935p(shape2)) {
                                i10 = Http2.INITIAL_MAX_FRAME_SIZE;
                            }
                            i5 |= i10;
                        } else {
                            shape2 = shape;
                        }
                        i10 = Segment.SIZE;
                        i5 |= i10;
                    } else {
                        shape2 = shape;
                    }
                    if ((196608 & i3) == 0) {
                        if ((i4 & 32) == 0) {
                            j5 = j3;
                            int i12 = composerMo14944y.mo14941v(j5) ? 131072 : 65536;
                            i5 |= i12;
                        } else {
                            j5 = j3;
                        }
                        i5 |= i12;
                    } else {
                        j5 = j3;
                    }
                    if ((i3 & 1572864) == 0) {
                        if ((i4 & 64) == 0) {
                            j6 = j4;
                            int i13 = composerMo14944y.mo14941v(j6) ? ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES : 524288;
                            i5 |= i13;
                        } else {
                            j6 = j4;
                        }
                        i5 |= i13;
                    } else {
                        j6 = j4;
                    }
                    if ((i5 & 599187) == 599186 || !composerMo14944y.mo14921b()) {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0 || composerMo14944y.mo14931l()) {
                            if (i11 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            } else {
                                modifier2 = modifier;
                            }
                            if (i6 != 0) {
                                function5 = null;
                            }
                            function7 = i8 == 0 ? function6 : null;
                            if ((i4 & 16) != 0) {
                                medium = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getMedium();
                                i5 &= -57345;
                            } else {
                                medium = shape2;
                            }
                            if ((i4 & 32) != 0) {
                                jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                                i5 &= -458753;
                            } else {
                                jM9420n = j5;
                            }
                            if ((i4 & 64) != 0) {
                                long jM9434b = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 15) & 14);
                                i5 &= -3670017;
                                j7 = jM9434b;
                            }
                            composerMo14944y.mo14903F();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-453679601, i5, -1, "androidx.compose.material.AlertDialogContent (AlertDialog.kt:53)");
                            }
                            int i14 = ((i5 >> 3) & 14) | 1572864;
                            int i15 = i5 >> 9;
                            SurfaceKt.m10177a(modifier2, medium, jM9420n, j7, null, 0.0f, ComposableLambdaKt.m16516e(629950291, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogContent$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m9036b(Composer composer2, int i16) {
                                    ComposableLambda composableLambdaM16516e;
                                    if ((i16 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(629950291, i16, -1, "androidx.compose.material.AlertDialogContent.<anonymous> (AlertDialog.kt:60)");
                                    }
                                    final Function2 function8 = function5;
                                    final Function2 function9 = function7;
                                    Function2 function10 = function2;
                                    Modifier.Companion companion = Modifier.INSTANCE;
                                    MeasurePolicy measurePolicyM5098a = ColumnKt.m5098a(Arrangement.f7231a.m5027h(), Alignment.INSTANCE.m16919k(), composer2, 0);
                                    int iM14891a = ComposablesKt.m14891a(composer2, 0);
                                    CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                                    Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, companion);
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
                                    ComposableLambda composableLambdaM16516e2 = null;
                                    if (function8 == null) {
                                        composer2.mo14936q(-373537744);
                                        composer2.mo14933n();
                                        composableLambdaM16516e = null;
                                    } else {
                                        composer2.mo14936q(-373537743);
                                        composableLambdaM16516e = ComposableLambdaKt.m16516e(620104160, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogContent$1$1$1$1
                                            {
                                                super(2);
                                            }

                                            /* JADX INFO: renamed from: b */
                                            public final void m9037b(Composer composer3, int i17) {
                                                if ((i17 & 3) == 2 && composer3.mo14921b()) {
                                                    composer3.mo14930k();
                                                    return;
                                                }
                                                if (ComposerKt.m15069J()) {
                                                    ComposerKt.m15078S(620104160, i17, -1, "androidx.compose.material.AlertDialogContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:64)");
                                                }
                                                ProvidedValue providedValueM15383d = ContentAlphaKt.m9481a().m15383d(Float.valueOf(ContentAlpha.f12829a.m9479c(composer3, 6)));
                                                final Function2 function11 = function8;
                                                CompositionLocalKt.m15169b(providedValueM15383d, ComposableLambdaKt.m16516e(770166432, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogContent$1$1$1$1.1
                                                    {
                                                        super(2);
                                                    }

                                                    /* JADX INFO: renamed from: b */
                                                    public final void m9038b(Composer composer4, int i18) {
                                                        if ((i18 & 3) == 2 && composer4.mo14921b()) {
                                                            composer4.mo14930k();
                                                            return;
                                                        }
                                                        if (ComposerKt.m15069J()) {
                                                            ComposerKt.m15078S(770166432, i18, -1, "androidx.compose.material.AlertDialogContent.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:65)");
                                                        }
                                                        TextKt.m10465a(MaterialTheme.f13391a.m9758c(composer4, 6).getSubtitle1(), function11, composer4, 0);
                                                        if (ComposerKt.m15069J()) {
                                                            ComposerKt.m15077R();
                                                        }
                                                    }

                                                    @Override // kotlin.jvm.functions.Function2
                                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                                        m9038b((Composer) obj, ((Number) obj2).intValue());
                                                        return Unit.f175455a;
                                                    }
                                                }, composer3, 54), composer3, ProvidedValue.f24868i | 48);
                                                if (ComposerKt.m15069J()) {
                                                    ComposerKt.m15077R();
                                                }
                                            }

                                            @Override // kotlin.jvm.functions.Function2
                                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                                m9037b((Composer) obj, ((Number) obj2).intValue());
                                                return Unit.f175455a;
                                            }
                                        }, composer2, 54);
                                        composer2.mo14933n();
                                    }
                                    if (function9 == null) {
                                        composer2.mo14936q(-373164163);
                                    } else {
                                        composer2.mo14936q(-373164162);
                                        composableLambdaM16516e2 = ComposableLambdaKt.m16516e(1965858367, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogContent$1$1$2$1
                                            {
                                                super(2);
                                            }

                                            /* JADX INFO: renamed from: b */
                                            public final void m9039b(Composer composer3, int i17) {
                                                if ((i17 & 3) == 2 && composer3.mo14921b()) {
                                                    composer3.mo14930k();
                                                    return;
                                                }
                                                if (ComposerKt.m15069J()) {
                                                    ComposerKt.m15078S(1965858367, i17, -1, "androidx.compose.material.AlertDialogContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:72)");
                                                }
                                                ProvidedValue providedValueM15383d = ContentAlphaKt.m9481a().m15383d(Float.valueOf(ContentAlpha.f12829a.m9480d(composer3, 6)));
                                                final Function2 function11 = function9;
                                                CompositionLocalKt.m15169b(providedValueM15383d, ComposableLambdaKt.m16516e(2115920639, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogContent$1$1$2$1.1
                                                    {
                                                        super(2);
                                                    }

                                                    /* JADX INFO: renamed from: b */
                                                    public final void m9040b(Composer composer4, int i18) {
                                                        if ((i18 & 3) == 2 && composer4.mo14921b()) {
                                                            composer4.mo14930k();
                                                            return;
                                                        }
                                                        if (ComposerKt.m15069J()) {
                                                            ComposerKt.m15078S(2115920639, i18, -1, "androidx.compose.material.AlertDialogContent.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:75)");
                                                        }
                                                        TextKt.m10465a(MaterialTheme.f13391a.m9758c(composer4, 6).getBody2(), function11, composer4, 0);
                                                        if (ComposerKt.m15069J()) {
                                                            ComposerKt.m15077R();
                                                        }
                                                    }

                                                    @Override // kotlin.jvm.functions.Function2
                                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                                        m9040b((Composer) obj, ((Number) obj2).intValue());
                                                        return Unit.f175455a;
                                                    }
                                                }, composer3, 54), composer3, ProvidedValue.f24868i | 48);
                                                if (ComposerKt.m15069J()) {
                                                    ComposerKt.m15077R();
                                                }
                                            }

                                            @Override // kotlin.jvm.functions.Function2
                                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                                m9039b((Composer) obj, ((Number) obj2).intValue());
                                                return Unit.f175455a;
                                            }
                                        }, composer2, 54);
                                    }
                                    composer2.mo14933n();
                                    AlertDialogKt.m9028a(columnScopeInstance, composableLambdaM16516e, composableLambdaM16516e2, composer2, 6);
                                    function10.invoke(composer2, 0);
                                    composer2.mo14926g();
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m9036b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54), composerMo14944y, i14 | (i15 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i15 & 896) | (i15 & 7168), 48);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                            modifier3 = modifier2;
                            shape3 = medium;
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
                            modifier2 = modifier;
                            function7 = function6;
                            medium = shape2;
                            jM9420n = j5;
                        }
                        j7 = j6;
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-453679601, i5, -1, "androidx.compose.material.AlertDialogContent (AlertDialog.kt:53)");
                        }
                        int i16 = ((i5 >> 3) & 14) | 1572864;
                        int i17 = i5 >> 9;
                        SurfaceKt.m10177a(modifier2, medium, jM9420n, j7, null, 0.0f, ComposableLambdaKt.m16516e(629950291, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogContent$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9036b(Composer composer2, int i18) {
                                ComposableLambda composableLambdaM16516e;
                                if ((i18 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(629950291, i18, -1, "androidx.compose.material.AlertDialogContent.<anonymous> (AlertDialog.kt:60)");
                                }
                                final Function2 function8 = function5;
                                final Function2 function9 = function7;
                                Function2 function10 = function2;
                                Modifier.Companion companion = Modifier.INSTANCE;
                                MeasurePolicy measurePolicyM5098a = ColumnKt.m5098a(Arrangement.f7231a.m5027h(), Alignment.INSTANCE.m16919k(), composer2, 0);
                                int iM14891a = ComposablesKt.m14891a(composer2, 0);
                                CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                                Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, companion);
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
                                ComposableLambda composableLambdaM16516e2 = null;
                                if (function8 == null) {
                                    composer2.mo14936q(-373537744);
                                    composer2.mo14933n();
                                    composableLambdaM16516e = null;
                                } else {
                                    composer2.mo14936q(-373537743);
                                    composableLambdaM16516e = ComposableLambdaKt.m16516e(620104160, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogContent$1$1$1$1
                                        {
                                            super(2);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m9037b(Composer composer3, int i19) {
                                            if ((i19 & 3) == 2 && composer3.mo14921b()) {
                                                composer3.mo14930k();
                                                return;
                                            }
                                            if (ComposerKt.m15069J()) {
                                                ComposerKt.m15078S(620104160, i19, -1, "androidx.compose.material.AlertDialogContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:64)");
                                            }
                                            ProvidedValue providedValueM15383d = ContentAlphaKt.m9481a().m15383d(Float.valueOf(ContentAlpha.f12829a.m9479c(composer3, 6)));
                                            final Function2 function11 = function8;
                                            CompositionLocalKt.m15169b(providedValueM15383d, ComposableLambdaKt.m16516e(770166432, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogContent$1$1$1$1.1
                                                {
                                                    super(2);
                                                }

                                                /* JADX INFO: renamed from: b */
                                                public final void m9038b(Composer composer4, int i110) {
                                                    if ((i110 & 3) == 2 && composer4.mo14921b()) {
                                                        composer4.mo14930k();
                                                        return;
                                                    }
                                                    if (ComposerKt.m15069J()) {
                                                        ComposerKt.m15078S(770166432, i110, -1, "androidx.compose.material.AlertDialogContent.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:65)");
                                                    }
                                                    TextKt.m10465a(MaterialTheme.f13391a.m9758c(composer4, 6).getSubtitle1(), function11, composer4, 0);
                                                    if (ComposerKt.m15069J()) {
                                                        ComposerKt.m15077R();
                                                    }
                                                }

                                                @Override // kotlin.jvm.functions.Function2
                                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                                    m9038b((Composer) obj, ((Number) obj2).intValue());
                                                    return Unit.f175455a;
                                                }
                                            }, composer3, 54), composer3, ProvidedValue.f24868i | 48);
                                            if (ComposerKt.m15069J()) {
                                                ComposerKt.m15077R();
                                            }
                                        }

                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                            m9037b((Composer) obj, ((Number) obj2).intValue());
                                            return Unit.f175455a;
                                        }
                                    }, composer2, 54);
                                    composer2.mo14933n();
                                }
                                if (function9 == null) {
                                    composer2.mo14936q(-373164163);
                                } else {
                                    composer2.mo14936q(-373164162);
                                    composableLambdaM16516e2 = ComposableLambdaKt.m16516e(1965858367, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogContent$1$1$2$1
                                        {
                                            super(2);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m9039b(Composer composer3, int i19) {
                                            if ((i19 & 3) == 2 && composer3.mo14921b()) {
                                                composer3.mo14930k();
                                                return;
                                            }
                                            if (ComposerKt.m15069J()) {
                                                ComposerKt.m15078S(1965858367, i19, -1, "androidx.compose.material.AlertDialogContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:72)");
                                            }
                                            ProvidedValue providedValueM15383d = ContentAlphaKt.m9481a().m15383d(Float.valueOf(ContentAlpha.f12829a.m9480d(composer3, 6)));
                                            final Function2 function11 = function9;
                                            CompositionLocalKt.m15169b(providedValueM15383d, ComposableLambdaKt.m16516e(2115920639, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogContent$1$1$2$1.1
                                                {
                                                    super(2);
                                                }

                                                /* JADX INFO: renamed from: b */
                                                public final void m9040b(Composer composer4, int i110) {
                                                    if ((i110 & 3) == 2 && composer4.mo14921b()) {
                                                        composer4.mo14930k();
                                                        return;
                                                    }
                                                    if (ComposerKt.m15069J()) {
                                                        ComposerKt.m15078S(2115920639, i110, -1, "androidx.compose.material.AlertDialogContent.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:75)");
                                                    }
                                                    TextKt.m10465a(MaterialTheme.f13391a.m9758c(composer4, 6).getBody2(), function11, composer4, 0);
                                                    if (ComposerKt.m15069J()) {
                                                        ComposerKt.m15077R();
                                                    }
                                                }

                                                @Override // kotlin.jvm.functions.Function2
                                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                                    m9040b((Composer) obj, ((Number) obj2).intValue());
                                                    return Unit.f175455a;
                                                }
                                            }, composer3, 54), composer3, ProvidedValue.f24868i | 48);
                                            if (ComposerKt.m15069J()) {
                                                ComposerKt.m15077R();
                                            }
                                        }

                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                            m9039b((Composer) obj, ((Number) obj2).intValue());
                                            return Unit.f175455a;
                                        }
                                    }, composer2, 54);
                                }
                                composer2.mo14933n();
                                AlertDialogKt.m9028a(columnScopeInstance, composableLambdaM16516e, composableLambdaM16516e2, composer2, 6);
                                function10.invoke(composer2, 0);
                                composer2.mo14926g();
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9036b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, i16 | (i17 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i17 & 896) | (i17 & 7168), 48);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier3 = modifier2;
                        shape3 = medium;
                    } else {
                        composerMo14944y.mo14930k();
                        modifier3 = modifier;
                        function7 = function6;
                        shape3 = shape2;
                        jM9420n = j5;
                        j7 = j6;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        final Modifier modifier4 = modifier3;
                        final Function2 function8 = function5;
                        final long j8 = jM9420n;
                        final long j9 = j7;
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogContent$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9041b(Composer composer2, int i18) {
                                AlertDialogKt.m9029b(function2, modifier4, function8, function7, shape3, j8, j9, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9041b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= 3072;
                function6 = function4;
                if ((i3 & 24576) == 0) {
                    if ((i4 & 16) == 0) {
                        shape2 = shape;
                        if (composerMo14944y.mo14935p(shape2)) {
                            i10 = Http2.INITIAL_MAX_FRAME_SIZE;
                        }
                        i5 |= i10;
                    } else {
                        shape2 = shape;
                    }
                    i10 = Segment.SIZE;
                    i5 |= i10;
                } else {
                    shape2 = shape;
                }
                if ((196608 & i3) == 0) {
                    if ((i4 & 32) == 0) {
                        j5 = j3;
                        if (composerMo14944y.mo14941v(j5)) {
                        }
                        i5 |= i12;
                    } else {
                        j5 = j3;
                    }
                    i5 |= i12;
                } else {
                    j5 = j3;
                }
                if ((i3 & 1572864) == 0) {
                    if ((i4 & 64) == 0) {
                        j6 = j4;
                        if (composerMo14944y.mo14941v(j6)) {
                        }
                        i5 |= i13;
                    } else {
                        j6 = j4;
                    }
                    i5 |= i13;
                } else {
                    j6 = j4;
                }
                if ((i5 & 599187) == 599186) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i11 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i6 != 0) {
                            function5 = null;
                        }
                        if (i8 == 0) {
                        }
                        if ((i4 & 16) != 0) {
                            medium = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getMedium();
                            i5 &= -57345;
                        } else {
                            medium = shape2;
                        }
                        if ((i4 & 32) != 0) {
                            jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                            i5 &= -458753;
                        } else {
                            jM9420n = j5;
                        }
                        if ((i4 & 64) != 0) {
                            long jM9434b2 = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 15) & 14);
                            i5 &= -3670017;
                            j7 = jM9434b2;
                        } else {
                            j7 = j6;
                        }
                    } else {
                        if (i11 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i6 != 0) {
                            function5 = null;
                        }
                        if (i8 == 0) {
                        }
                        if ((i4 & 16) != 0) {
                            medium = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getMedium();
                            i5 &= -57345;
                        } else {
                            medium = shape2;
                        }
                        if ((i4 & 32) != 0) {
                            jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                            i5 &= -458753;
                        } else {
                            jM9420n = j5;
                        }
                        if ((i4 & 64) != 0) {
                            long jM9434b3 = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 15) & 14);
                            i5 &= -3670017;
                            j7 = jM9434b3;
                        } else {
                            j7 = j6;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-453679601, i5, -1, "androidx.compose.material.AlertDialogContent (AlertDialog.kt:53)");
                    }
                    int i18 = ((i5 >> 3) & 14) | 1572864;
                    int i19 = i5 >> 9;
                    SurfaceKt.m10177a(modifier2, medium, jM9420n, j7, null, 0.0f, ComposableLambdaKt.m16516e(629950291, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogContent$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9036b(Composer composer2, int i110) {
                            ComposableLambda composableLambdaM16516e;
                            if ((i110 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(629950291, i110, -1, "androidx.compose.material.AlertDialogContent.<anonymous> (AlertDialog.kt:60)");
                            }
                            final Function2 function9 = function5;
                            final Function2 function10 = function7;
                            Function2 function11 = function2;
                            Modifier.Companion companion = Modifier.INSTANCE;
                            MeasurePolicy measurePolicyM5098a = ColumnKt.m5098a(Arrangement.f7231a.m5027h(), Alignment.INSTANCE.m16919k(), composer2, 0);
                            int iM14891a = ComposablesKt.m14891a(composer2, 0);
                            CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                            Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, companion);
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
                            ComposableLambda composableLambdaM16516e2 = null;
                            if (function9 == null) {
                                composer2.mo14936q(-373537744);
                                composer2.mo14933n();
                                composableLambdaM16516e = null;
                            } else {
                                composer2.mo14936q(-373537743);
                                composableLambdaM16516e = ComposableLambdaKt.m16516e(620104160, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogContent$1$1$1$1
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m9037b(Composer composer3, int i111) {
                                        if ((i111 & 3) == 2 && composer3.mo14921b()) {
                                            composer3.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(620104160, i111, -1, "androidx.compose.material.AlertDialogContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:64)");
                                        }
                                        ProvidedValue providedValueM15383d = ContentAlphaKt.m9481a().m15383d(Float.valueOf(ContentAlpha.f12829a.m9479c(composer3, 6)));
                                        final Function2 function12 = function9;
                                        CompositionLocalKt.m15169b(providedValueM15383d, ComposableLambdaKt.m16516e(770166432, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogContent$1$1$1$1.1
                                            {
                                                super(2);
                                            }

                                            /* JADX INFO: renamed from: b */
                                            public final void m9038b(Composer composer4, int i112) {
                                                if ((i112 & 3) == 2 && composer4.mo14921b()) {
                                                    composer4.mo14930k();
                                                    return;
                                                }
                                                if (ComposerKt.m15069J()) {
                                                    ComposerKt.m15078S(770166432, i112, -1, "androidx.compose.material.AlertDialogContent.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:65)");
                                                }
                                                TextKt.m10465a(MaterialTheme.f13391a.m9758c(composer4, 6).getSubtitle1(), function12, composer4, 0);
                                                if (ComposerKt.m15069J()) {
                                                    ComposerKt.m15077R();
                                                }
                                            }

                                            @Override // kotlin.jvm.functions.Function2
                                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                                m9038b((Composer) obj, ((Number) obj2).intValue());
                                                return Unit.f175455a;
                                            }
                                        }, composer3, 54), composer3, ProvidedValue.f24868i | 48);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m9037b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composer2, 54);
                                composer2.mo14933n();
                            }
                            if (function10 == null) {
                                composer2.mo14936q(-373164163);
                            } else {
                                composer2.mo14936q(-373164162);
                                composableLambdaM16516e2 = ComposableLambdaKt.m16516e(1965858367, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogContent$1$1$2$1
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m9039b(Composer composer3, int i111) {
                                        if ((i111 & 3) == 2 && composer3.mo14921b()) {
                                            composer3.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(1965858367, i111, -1, "androidx.compose.material.AlertDialogContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:72)");
                                        }
                                        ProvidedValue providedValueM15383d = ContentAlphaKt.m9481a().m15383d(Float.valueOf(ContentAlpha.f12829a.m9480d(composer3, 6)));
                                        final Function2 function12 = function10;
                                        CompositionLocalKt.m15169b(providedValueM15383d, ComposableLambdaKt.m16516e(2115920639, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogContent$1$1$2$1.1
                                            {
                                                super(2);
                                            }

                                            /* JADX INFO: renamed from: b */
                                            public final void m9040b(Composer composer4, int i112) {
                                                if ((i112 & 3) == 2 && composer4.mo14921b()) {
                                                    composer4.mo14930k();
                                                    return;
                                                }
                                                if (ComposerKt.m15069J()) {
                                                    ComposerKt.m15078S(2115920639, i112, -1, "androidx.compose.material.AlertDialogContent.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:75)");
                                                }
                                                TextKt.m10465a(MaterialTheme.f13391a.m9758c(composer4, 6).getBody2(), function12, composer4, 0);
                                                if (ComposerKt.m15069J()) {
                                                    ComposerKt.m15077R();
                                                }
                                            }

                                            @Override // kotlin.jvm.functions.Function2
                                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                                m9040b((Composer) obj, ((Number) obj2).intValue());
                                                return Unit.f175455a;
                                            }
                                        }, composer3, 54), composer3, ProvidedValue.f24868i | 48);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m9039b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composer2, 54);
                            }
                            composer2.mo14933n();
                            AlertDialogKt.m9028a(columnScopeInstance, composableLambdaM16516e, composableLambdaM16516e2, composer2, 6);
                            function11.invoke(composer2, 0);
                            composer2.mo14926g();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9036b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, i18 | (i19 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i19 & 896) | (i19 & 7168), 48);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier3 = modifier2;
                    shape3 = medium;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i11 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i6 != 0) {
                            function5 = null;
                        }
                        if (i8 == 0) {
                        }
                        if ((i4 & 16) != 0) {
                            medium = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getMedium();
                            i5 &= -57345;
                        } else {
                            medium = shape2;
                        }
                        if ((i4 & 32) != 0) {
                            jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                            i5 &= -458753;
                        } else {
                            jM9420n = j5;
                        }
                        if ((i4 & 64) != 0) {
                            long jM9434b4 = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 15) & 14);
                            i5 &= -3670017;
                            j7 = jM9434b4;
                        } else {
                            j7 = j6;
                        }
                    } else {
                        if (i11 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i6 != 0) {
                            function5 = null;
                        }
                        if (i8 == 0) {
                        }
                        if ((i4 & 16) != 0) {
                            medium = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getMedium();
                            i5 &= -57345;
                        } else {
                            medium = shape2;
                        }
                        if ((i4 & 32) != 0) {
                            jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                            i5 &= -458753;
                        } else {
                            jM9420n = j5;
                        }
                        if ((i4 & 64) != 0) {
                            long jM9434b5 = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 15) & 14);
                            i5 &= -3670017;
                            j7 = jM9434b5;
                        } else {
                            j7 = j6;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-453679601, i5, -1, "androidx.compose.material.AlertDialogContent (AlertDialog.kt:53)");
                    }
                    int i110 = ((i5 >> 3) & 14) | 1572864;
                    int i111 = i5 >> 9;
                    SurfaceKt.m10177a(modifier2, medium, jM9420n, j7, null, 0.0f, ComposableLambdaKt.m16516e(629950291, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogContent$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9036b(Composer composer2, int i112) {
                            ComposableLambda composableLambdaM16516e;
                            if ((i112 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(629950291, i112, -1, "androidx.compose.material.AlertDialogContent.<anonymous> (AlertDialog.kt:60)");
                            }
                            final Function2 function9 = function5;
                            final Function2 function10 = function7;
                            Function2 function11 = function2;
                            Modifier.Companion companion = Modifier.INSTANCE;
                            MeasurePolicy measurePolicyM5098a = ColumnKt.m5098a(Arrangement.f7231a.m5027h(), Alignment.INSTANCE.m16919k(), composer2, 0);
                            int iM14891a = ComposablesKt.m14891a(composer2, 0);
                            CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                            Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, companion);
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
                            ComposableLambda composableLambdaM16516e2 = null;
                            if (function9 == null) {
                                composer2.mo14936q(-373537744);
                                composer2.mo14933n();
                                composableLambdaM16516e = null;
                            } else {
                                composer2.mo14936q(-373537743);
                                composableLambdaM16516e = ComposableLambdaKt.m16516e(620104160, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogContent$1$1$1$1
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m9037b(Composer composer3, int i113) {
                                        if ((i113 & 3) == 2 && composer3.mo14921b()) {
                                            composer3.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(620104160, i113, -1, "androidx.compose.material.AlertDialogContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:64)");
                                        }
                                        ProvidedValue providedValueM15383d = ContentAlphaKt.m9481a().m15383d(Float.valueOf(ContentAlpha.f12829a.m9479c(composer3, 6)));
                                        final Function2 function12 = function9;
                                        CompositionLocalKt.m15169b(providedValueM15383d, ComposableLambdaKt.m16516e(770166432, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogContent$1$1$1$1.1
                                            {
                                                super(2);
                                            }

                                            /* JADX INFO: renamed from: b */
                                            public final void m9038b(Composer composer4, int i114) {
                                                if ((i114 & 3) == 2 && composer4.mo14921b()) {
                                                    composer4.mo14930k();
                                                    return;
                                                }
                                                if (ComposerKt.m15069J()) {
                                                    ComposerKt.m15078S(770166432, i114, -1, "androidx.compose.material.AlertDialogContent.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:65)");
                                                }
                                                TextKt.m10465a(MaterialTheme.f13391a.m9758c(composer4, 6).getSubtitle1(), function12, composer4, 0);
                                                if (ComposerKt.m15069J()) {
                                                    ComposerKt.m15077R();
                                                }
                                            }

                                            @Override // kotlin.jvm.functions.Function2
                                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                                m9038b((Composer) obj, ((Number) obj2).intValue());
                                                return Unit.f175455a;
                                            }
                                        }, composer3, 54), composer3, ProvidedValue.f24868i | 48);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m9037b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composer2, 54);
                                composer2.mo14933n();
                            }
                            if (function10 == null) {
                                composer2.mo14936q(-373164163);
                            } else {
                                composer2.mo14936q(-373164162);
                                composableLambdaM16516e2 = ComposableLambdaKt.m16516e(1965858367, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogContent$1$1$2$1
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m9039b(Composer composer3, int i113) {
                                        if ((i113 & 3) == 2 && composer3.mo14921b()) {
                                            composer3.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(1965858367, i113, -1, "androidx.compose.material.AlertDialogContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:72)");
                                        }
                                        ProvidedValue providedValueM15383d = ContentAlphaKt.m9481a().m15383d(Float.valueOf(ContentAlpha.f12829a.m9480d(composer3, 6)));
                                        final Function2 function12 = function10;
                                        CompositionLocalKt.m15169b(providedValueM15383d, ComposableLambdaKt.m16516e(2115920639, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogContent$1$1$2$1.1
                                            {
                                                super(2);
                                            }

                                            /* JADX INFO: renamed from: b */
                                            public final void m9040b(Composer composer4, int i114) {
                                                if ((i114 & 3) == 2 && composer4.mo14921b()) {
                                                    composer4.mo14930k();
                                                    return;
                                                }
                                                if (ComposerKt.m15069J()) {
                                                    ComposerKt.m15078S(2115920639, i114, -1, "androidx.compose.material.AlertDialogContent.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:75)");
                                                }
                                                TextKt.m10465a(MaterialTheme.f13391a.m9758c(composer4, 6).getBody2(), function12, composer4, 0);
                                                if (ComposerKt.m15069J()) {
                                                    ComposerKt.m15077R();
                                                }
                                            }

                                            @Override // kotlin.jvm.functions.Function2
                                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                                m9040b((Composer) obj, ((Number) obj2).intValue());
                                                return Unit.f175455a;
                                            }
                                        }, composer3, 54), composer3, ProvidedValue.f24868i | 48);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m9039b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composer2, 54);
                            }
                            composer2.mo14933n();
                            AlertDialogKt.m9028a(columnScopeInstance, composableLambdaM16516e, composableLambdaM16516e2, composer2, 6);
                            function11.invoke(composer2, 0);
                            composer2.mo14926g();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9036b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, i110 | (i111 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i111 & 896) | (i111 & 7168), 48);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier3 = modifier2;
                    shape3 = medium;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier5 = modifier3;
                    final Function2 function9 = function5;
                    final long j10 = jM9420n;
                    final long j11 = j7;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogContent$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9041b(Composer composer2, int i112) {
                            AlertDialogKt.m9029b(function2, modifier5, function9, function7, shape3, j10, j11, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9041b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 384;
            function5 = function3;
            i8 = i4 & 8;
            if (i8 != 0) {
                if ((i3 & 3072) == 0) {
                    function6 = function4;
                    if (composerMo14944y.mo14911N(function6)) {
                        i9 = C13781a.f101803n;
                    } else {
                        i9 = 1024;
                    }
                    i5 |= i9;
                }
                if ((i3 & 24576) == 0) {
                    if ((i4 & 16) == 0) {
                        shape2 = shape;
                        if (composerMo14944y.mo14935p(shape2)) {
                            i10 = Http2.INITIAL_MAX_FRAME_SIZE;
                        }
                        i5 |= i10;
                    } else {
                        shape2 = shape;
                    }
                    i10 = Segment.SIZE;
                    i5 |= i10;
                } else {
                    shape2 = shape;
                }
                if ((196608 & i3) == 0) {
                    if ((i4 & 32) == 0) {
                        j5 = j3;
                        if (composerMo14944y.mo14941v(j5)) {
                        }
                        i5 |= i12;
                    } else {
                        j5 = j3;
                    }
                    i5 |= i12;
                } else {
                    j5 = j3;
                }
                if ((i3 & 1572864) == 0) {
                    if ((i4 & 64) == 0) {
                        j6 = j4;
                        if (composerMo14944y.mo14941v(j6)) {
                        }
                        i5 |= i13;
                    } else {
                        j6 = j4;
                    }
                    i5 |= i13;
                } else {
                    j6 = j4;
                }
                if ((i5 & 599187) == 599186) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i11 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i6 != 0) {
                            function5 = null;
                        }
                        if (i8 == 0) {
                        }
                        if ((i4 & 16) != 0) {
                            medium = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getMedium();
                            i5 &= -57345;
                        } else {
                            medium = shape2;
                        }
                        if ((i4 & 32) != 0) {
                            jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                            i5 &= -458753;
                        } else {
                            jM9420n = j5;
                        }
                        if ((i4 & 64) != 0) {
                            long jM9434b6 = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 15) & 14);
                            i5 &= -3670017;
                            j7 = jM9434b6;
                        } else {
                            j7 = j6;
                        }
                    } else {
                        if (i11 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i6 != 0) {
                            function5 = null;
                        }
                        if (i8 == 0) {
                        }
                        if ((i4 & 16) != 0) {
                            medium = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getMedium();
                            i5 &= -57345;
                        } else {
                            medium = shape2;
                        }
                        if ((i4 & 32) != 0) {
                            jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                            i5 &= -458753;
                        } else {
                            jM9420n = j5;
                        }
                        if ((i4 & 64) != 0) {
                            long jM9434b7 = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 15) & 14);
                            i5 &= -3670017;
                            j7 = jM9434b7;
                        } else {
                            j7 = j6;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-453679601, i5, -1, "androidx.compose.material.AlertDialogContent (AlertDialog.kt:53)");
                    }
                    int i112 = ((i5 >> 3) & 14) | 1572864;
                    int i113 = i5 >> 9;
                    SurfaceKt.m10177a(modifier2, medium, jM9420n, j7, null, 0.0f, ComposableLambdaKt.m16516e(629950291, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogContent$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9036b(Composer composer2, int i114) {
                            ComposableLambda composableLambdaM16516e;
                            if ((i114 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(629950291, i114, -1, "androidx.compose.material.AlertDialogContent.<anonymous> (AlertDialog.kt:60)");
                            }
                            final Function2 function10 = function5;
                            final Function2 function11 = function7;
                            Function2 function12 = function2;
                            Modifier.Companion companion = Modifier.INSTANCE;
                            MeasurePolicy measurePolicyM5098a = ColumnKt.m5098a(Arrangement.f7231a.m5027h(), Alignment.INSTANCE.m16919k(), composer2, 0);
                            int iM14891a = ComposablesKt.m14891a(composer2, 0);
                            CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                            Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, companion);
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
                            ComposableLambda composableLambdaM16516e2 = null;
                            if (function10 == null) {
                                composer2.mo14936q(-373537744);
                                composer2.mo14933n();
                                composableLambdaM16516e = null;
                            } else {
                                composer2.mo14936q(-373537743);
                                composableLambdaM16516e = ComposableLambdaKt.m16516e(620104160, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogContent$1$1$1$1
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m9037b(Composer composer3, int i115) {
                                        if ((i115 & 3) == 2 && composer3.mo14921b()) {
                                            composer3.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(620104160, i115, -1, "androidx.compose.material.AlertDialogContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:64)");
                                        }
                                        ProvidedValue providedValueM15383d = ContentAlphaKt.m9481a().m15383d(Float.valueOf(ContentAlpha.f12829a.m9479c(composer3, 6)));
                                        final Function2 function13 = function10;
                                        CompositionLocalKt.m15169b(providedValueM15383d, ComposableLambdaKt.m16516e(770166432, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogContent$1$1$1$1.1
                                            {
                                                super(2);
                                            }

                                            /* JADX INFO: renamed from: b */
                                            public final void m9038b(Composer composer4, int i116) {
                                                if ((i116 & 3) == 2 && composer4.mo14921b()) {
                                                    composer4.mo14930k();
                                                    return;
                                                }
                                                if (ComposerKt.m15069J()) {
                                                    ComposerKt.m15078S(770166432, i116, -1, "androidx.compose.material.AlertDialogContent.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:65)");
                                                }
                                                TextKt.m10465a(MaterialTheme.f13391a.m9758c(composer4, 6).getSubtitle1(), function13, composer4, 0);
                                                if (ComposerKt.m15069J()) {
                                                    ComposerKt.m15077R();
                                                }
                                            }

                                            @Override // kotlin.jvm.functions.Function2
                                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                                m9038b((Composer) obj, ((Number) obj2).intValue());
                                                return Unit.f175455a;
                                            }
                                        }, composer3, 54), composer3, ProvidedValue.f24868i | 48);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m9037b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composer2, 54);
                                composer2.mo14933n();
                            }
                            if (function11 == null) {
                                composer2.mo14936q(-373164163);
                            } else {
                                composer2.mo14936q(-373164162);
                                composableLambdaM16516e2 = ComposableLambdaKt.m16516e(1965858367, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogContent$1$1$2$1
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m9039b(Composer composer3, int i115) {
                                        if ((i115 & 3) == 2 && composer3.mo14921b()) {
                                            composer3.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(1965858367, i115, -1, "androidx.compose.material.AlertDialogContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:72)");
                                        }
                                        ProvidedValue providedValueM15383d = ContentAlphaKt.m9481a().m15383d(Float.valueOf(ContentAlpha.f12829a.m9480d(composer3, 6)));
                                        final Function2 function13 = function11;
                                        CompositionLocalKt.m15169b(providedValueM15383d, ComposableLambdaKt.m16516e(2115920639, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogContent$1$1$2$1.1
                                            {
                                                super(2);
                                            }

                                            /* JADX INFO: renamed from: b */
                                            public final void m9040b(Composer composer4, int i116) {
                                                if ((i116 & 3) == 2 && composer4.mo14921b()) {
                                                    composer4.mo14930k();
                                                    return;
                                                }
                                                if (ComposerKt.m15069J()) {
                                                    ComposerKt.m15078S(2115920639, i116, -1, "androidx.compose.material.AlertDialogContent.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:75)");
                                                }
                                                TextKt.m10465a(MaterialTheme.f13391a.m9758c(composer4, 6).getBody2(), function13, composer4, 0);
                                                if (ComposerKt.m15069J()) {
                                                    ComposerKt.m15077R();
                                                }
                                            }

                                            @Override // kotlin.jvm.functions.Function2
                                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                                m9040b((Composer) obj, ((Number) obj2).intValue());
                                                return Unit.f175455a;
                                            }
                                        }, composer3, 54), composer3, ProvidedValue.f24868i | 48);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m9039b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composer2, 54);
                            }
                            composer2.mo14933n();
                            AlertDialogKt.m9028a(columnScopeInstance, composableLambdaM16516e, composableLambdaM16516e2, composer2, 6);
                            function12.invoke(composer2, 0);
                            composer2.mo14926g();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9036b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, i112 | (i113 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i113 & 896) | (i113 & 7168), 48);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier3 = modifier2;
                    shape3 = medium;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i11 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i6 != 0) {
                            function5 = null;
                        }
                        if (i8 == 0) {
                        }
                        if ((i4 & 16) != 0) {
                            medium = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getMedium();
                            i5 &= -57345;
                        } else {
                            medium = shape2;
                        }
                        if ((i4 & 32) != 0) {
                            jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                            i5 &= -458753;
                        } else {
                            jM9420n = j5;
                        }
                        if ((i4 & 64) != 0) {
                            long jM9434b8 = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 15) & 14);
                            i5 &= -3670017;
                            j7 = jM9434b8;
                        } else {
                            j7 = j6;
                        }
                    } else {
                        if (i11 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i6 != 0) {
                            function5 = null;
                        }
                        if (i8 == 0) {
                        }
                        if ((i4 & 16) != 0) {
                            medium = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getMedium();
                            i5 &= -57345;
                        } else {
                            medium = shape2;
                        }
                        if ((i4 & 32) != 0) {
                            jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                            i5 &= -458753;
                        } else {
                            jM9420n = j5;
                        }
                        if ((i4 & 64) != 0) {
                            long jM9434b9 = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 15) & 14);
                            i5 &= -3670017;
                            j7 = jM9434b9;
                        } else {
                            j7 = j6;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-453679601, i5, -1, "androidx.compose.material.AlertDialogContent (AlertDialog.kt:53)");
                    }
                    int i114 = ((i5 >> 3) & 14) | 1572864;
                    int i115 = i5 >> 9;
                    SurfaceKt.m10177a(modifier2, medium, jM9420n, j7, null, 0.0f, ComposableLambdaKt.m16516e(629950291, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogContent$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9036b(Composer composer2, int i116) {
                            ComposableLambda composableLambdaM16516e;
                            if ((i116 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(629950291, i116, -1, "androidx.compose.material.AlertDialogContent.<anonymous> (AlertDialog.kt:60)");
                            }
                            final Function2 function10 = function5;
                            final Function2 function11 = function7;
                            Function2 function12 = function2;
                            Modifier.Companion companion = Modifier.INSTANCE;
                            MeasurePolicy measurePolicyM5098a = ColumnKt.m5098a(Arrangement.f7231a.m5027h(), Alignment.INSTANCE.m16919k(), composer2, 0);
                            int iM14891a = ComposablesKt.m14891a(composer2, 0);
                            CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                            Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, companion);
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
                            ComposableLambda composableLambdaM16516e2 = null;
                            if (function10 == null) {
                                composer2.mo14936q(-373537744);
                                composer2.mo14933n();
                                composableLambdaM16516e = null;
                            } else {
                                composer2.mo14936q(-373537743);
                                composableLambdaM16516e = ComposableLambdaKt.m16516e(620104160, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogContent$1$1$1$1
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m9037b(Composer composer3, int i117) {
                                        if ((i117 & 3) == 2 && composer3.mo14921b()) {
                                            composer3.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(620104160, i117, -1, "androidx.compose.material.AlertDialogContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:64)");
                                        }
                                        ProvidedValue providedValueM15383d = ContentAlphaKt.m9481a().m15383d(Float.valueOf(ContentAlpha.f12829a.m9479c(composer3, 6)));
                                        final Function2 function13 = function10;
                                        CompositionLocalKt.m15169b(providedValueM15383d, ComposableLambdaKt.m16516e(770166432, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogContent$1$1$1$1.1
                                            {
                                                super(2);
                                            }

                                            /* JADX INFO: renamed from: b */
                                            public final void m9038b(Composer composer4, int i118) {
                                                if ((i118 & 3) == 2 && composer4.mo14921b()) {
                                                    composer4.mo14930k();
                                                    return;
                                                }
                                                if (ComposerKt.m15069J()) {
                                                    ComposerKt.m15078S(770166432, i118, -1, "androidx.compose.material.AlertDialogContent.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:65)");
                                                }
                                                TextKt.m10465a(MaterialTheme.f13391a.m9758c(composer4, 6).getSubtitle1(), function13, composer4, 0);
                                                if (ComposerKt.m15069J()) {
                                                    ComposerKt.m15077R();
                                                }
                                            }

                                            @Override // kotlin.jvm.functions.Function2
                                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                                m9038b((Composer) obj, ((Number) obj2).intValue());
                                                return Unit.f175455a;
                                            }
                                        }, composer3, 54), composer3, ProvidedValue.f24868i | 48);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m9037b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composer2, 54);
                                composer2.mo14933n();
                            }
                            if (function11 == null) {
                                composer2.mo14936q(-373164163);
                            } else {
                                composer2.mo14936q(-373164162);
                                composableLambdaM16516e2 = ComposableLambdaKt.m16516e(1965858367, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogContent$1$1$2$1
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m9039b(Composer composer3, int i117) {
                                        if ((i117 & 3) == 2 && composer3.mo14921b()) {
                                            composer3.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(1965858367, i117, -1, "androidx.compose.material.AlertDialogContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:72)");
                                        }
                                        ProvidedValue providedValueM15383d = ContentAlphaKt.m9481a().m15383d(Float.valueOf(ContentAlpha.f12829a.m9480d(composer3, 6)));
                                        final Function2 function13 = function11;
                                        CompositionLocalKt.m15169b(providedValueM15383d, ComposableLambdaKt.m16516e(2115920639, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogContent$1$1$2$1.1
                                            {
                                                super(2);
                                            }

                                            /* JADX INFO: renamed from: b */
                                            public final void m9040b(Composer composer4, int i118) {
                                                if ((i118 & 3) == 2 && composer4.mo14921b()) {
                                                    composer4.mo14930k();
                                                    return;
                                                }
                                                if (ComposerKt.m15069J()) {
                                                    ComposerKt.m15078S(2115920639, i118, -1, "androidx.compose.material.AlertDialogContent.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:75)");
                                                }
                                                TextKt.m10465a(MaterialTheme.f13391a.m9758c(composer4, 6).getBody2(), function13, composer4, 0);
                                                if (ComposerKt.m15069J()) {
                                                    ComposerKt.m15077R();
                                                }
                                            }

                                            @Override // kotlin.jvm.functions.Function2
                                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                                m9040b((Composer) obj, ((Number) obj2).intValue());
                                                return Unit.f175455a;
                                            }
                                        }, composer3, 54), composer3, ProvidedValue.f24868i | 48);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m9039b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composer2, 54);
                            }
                            composer2.mo14933n();
                            AlertDialogKt.m9028a(columnScopeInstance, composableLambdaM16516e, composableLambdaM16516e2, composer2, 6);
                            function12.invoke(composer2, 0);
                            composer2.mo14926g();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9036b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, i114 | (i115 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i115 & 896) | (i115 & 7168), 48);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier3 = modifier2;
                    shape3 = medium;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier6 = modifier3;
                    final Function2 function10 = function5;
                    final long j12 = jM9420n;
                    final long j13 = j7;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogContent$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9041b(Composer composer2, int i116) {
                            AlertDialogKt.m9029b(function2, modifier6, function10, function7, shape3, j12, j13, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9041b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 3072;
            function6 = function4;
            if ((i3 & 24576) == 0) {
                if ((i4 & 16) == 0) {
                    shape2 = shape;
                    if (composerMo14944y.mo14935p(shape2)) {
                        i10 = Http2.INITIAL_MAX_FRAME_SIZE;
                    }
                    i5 |= i10;
                } else {
                    shape2 = shape;
                }
                i10 = Segment.SIZE;
                i5 |= i10;
            } else {
                shape2 = shape;
            }
            if ((196608 & i3) == 0) {
                if ((i4 & 32) == 0) {
                    j5 = j3;
                    if (composerMo14944y.mo14941v(j5)) {
                    }
                    i5 |= i12;
                } else {
                    j5 = j3;
                }
                i5 |= i12;
            } else {
                j5 = j3;
            }
            if ((i3 & 1572864) == 0) {
                if ((i4 & 64) == 0) {
                    j6 = j4;
                    if (composerMo14944y.mo14941v(j6)) {
                    }
                    i5 |= i13;
                } else {
                    j6 = j4;
                }
                i5 |= i13;
            } else {
                j6 = j4;
            }
            if ((i5 & 599187) == 599186) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i11 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i6 != 0) {
                        function5 = null;
                    }
                    if (i8 == 0) {
                    }
                    if ((i4 & 16) != 0) {
                        medium = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getMedium();
                        i5 &= -57345;
                    } else {
                        medium = shape2;
                    }
                    if ((i4 & 32) != 0) {
                        jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                        i5 &= -458753;
                    } else {
                        jM9420n = j5;
                    }
                    if ((i4 & 64) != 0) {
                        long jM9434b10 = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 15) & 14);
                        i5 &= -3670017;
                        j7 = jM9434b10;
                    } else {
                        j7 = j6;
                    }
                } else {
                    if (i11 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i6 != 0) {
                        function5 = null;
                    }
                    if (i8 == 0) {
                    }
                    if ((i4 & 16) != 0) {
                        medium = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getMedium();
                        i5 &= -57345;
                    } else {
                        medium = shape2;
                    }
                    if ((i4 & 32) != 0) {
                        jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                        i5 &= -458753;
                    } else {
                        jM9420n = j5;
                    }
                    if ((i4 & 64) != 0) {
                        long jM9434b11 = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 15) & 14);
                        i5 &= -3670017;
                        j7 = jM9434b11;
                    } else {
                        j7 = j6;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-453679601, i5, -1, "androidx.compose.material.AlertDialogContent (AlertDialog.kt:53)");
                }
                int i116 = ((i5 >> 3) & 14) | 1572864;
                int i117 = i5 >> 9;
                SurfaceKt.m10177a(modifier2, medium, jM9420n, j7, null, 0.0f, ComposableLambdaKt.m16516e(629950291, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogContent$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9036b(Composer composer2, int i118) {
                        ComposableLambda composableLambdaM16516e;
                        if ((i118 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(629950291, i118, -1, "androidx.compose.material.AlertDialogContent.<anonymous> (AlertDialog.kt:60)");
                        }
                        final Function2 function11 = function5;
                        final Function2 function12 = function7;
                        Function2 function13 = function2;
                        Modifier.Companion companion = Modifier.INSTANCE;
                        MeasurePolicy measurePolicyM5098a = ColumnKt.m5098a(Arrangement.f7231a.m5027h(), Alignment.INSTANCE.m16919k(), composer2, 0);
                        int iM14891a = ComposablesKt.m14891a(composer2, 0);
                        CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                        Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, companion);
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
                        ComposableLambda composableLambdaM16516e2 = null;
                        if (function11 == null) {
                            composer2.mo14936q(-373537744);
                            composer2.mo14933n();
                            composableLambdaM16516e = null;
                        } else {
                            composer2.mo14936q(-373537743);
                            composableLambdaM16516e = ComposableLambdaKt.m16516e(620104160, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogContent$1$1$1$1
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m9037b(Composer composer3, int i119) {
                                    if ((i119 & 3) == 2 && composer3.mo14921b()) {
                                        composer3.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(620104160, i119, -1, "androidx.compose.material.AlertDialogContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:64)");
                                    }
                                    ProvidedValue providedValueM15383d = ContentAlphaKt.m9481a().m15383d(Float.valueOf(ContentAlpha.f12829a.m9479c(composer3, 6)));
                                    final Function2 function14 = function11;
                                    CompositionLocalKt.m15169b(providedValueM15383d, ComposableLambdaKt.m16516e(770166432, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogContent$1$1$1$1.1
                                        {
                                            super(2);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m9038b(Composer composer4, int i1110) {
                                            if ((i1110 & 3) == 2 && composer4.mo14921b()) {
                                                composer4.mo14930k();
                                                return;
                                            }
                                            if (ComposerKt.m15069J()) {
                                                ComposerKt.m15078S(770166432, i1110, -1, "androidx.compose.material.AlertDialogContent.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:65)");
                                            }
                                            TextKt.m10465a(MaterialTheme.f13391a.m9758c(composer4, 6).getSubtitle1(), function14, composer4, 0);
                                            if (ComposerKt.m15069J()) {
                                                ComposerKt.m15077R();
                                            }
                                        }

                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                            m9038b((Composer) obj, ((Number) obj2).intValue());
                                            return Unit.f175455a;
                                        }
                                    }, composer3, 54), composer3, ProvidedValue.f24868i | 48);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m9037b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer2, 54);
                            composer2.mo14933n();
                        }
                        if (function12 == null) {
                            composer2.mo14936q(-373164163);
                        } else {
                            composer2.mo14936q(-373164162);
                            composableLambdaM16516e2 = ComposableLambdaKt.m16516e(1965858367, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogContent$1$1$2$1
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m9039b(Composer composer3, int i119) {
                                    if ((i119 & 3) == 2 && composer3.mo14921b()) {
                                        composer3.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(1965858367, i119, -1, "androidx.compose.material.AlertDialogContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:72)");
                                    }
                                    ProvidedValue providedValueM15383d = ContentAlphaKt.m9481a().m15383d(Float.valueOf(ContentAlpha.f12829a.m9480d(composer3, 6)));
                                    final Function2 function14 = function12;
                                    CompositionLocalKt.m15169b(providedValueM15383d, ComposableLambdaKt.m16516e(2115920639, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogContent$1$1$2$1.1
                                        {
                                            super(2);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m9040b(Composer composer4, int i1110) {
                                            if ((i1110 & 3) == 2 && composer4.mo14921b()) {
                                                composer4.mo14930k();
                                                return;
                                            }
                                            if (ComposerKt.m15069J()) {
                                                ComposerKt.m15078S(2115920639, i1110, -1, "androidx.compose.material.AlertDialogContent.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:75)");
                                            }
                                            TextKt.m10465a(MaterialTheme.f13391a.m9758c(composer4, 6).getBody2(), function14, composer4, 0);
                                            if (ComposerKt.m15069J()) {
                                                ComposerKt.m15077R();
                                            }
                                        }

                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                            m9040b((Composer) obj, ((Number) obj2).intValue());
                                            return Unit.f175455a;
                                        }
                                    }, composer3, 54), composer3, ProvidedValue.f24868i | 48);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m9039b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer2, 54);
                        }
                        composer2.mo14933n();
                        AlertDialogKt.m9028a(columnScopeInstance, composableLambdaM16516e, composableLambdaM16516e2, composer2, 6);
                        function13.invoke(composer2, 0);
                        composer2.mo14926g();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9036b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, i116 | (i117 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i117 & 896) | (i117 & 7168), 48);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier3 = modifier2;
                shape3 = medium;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i11 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i6 != 0) {
                        function5 = null;
                    }
                    if (i8 == 0) {
                    }
                    if ((i4 & 16) != 0) {
                        medium = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getMedium();
                        i5 &= -57345;
                    } else {
                        medium = shape2;
                    }
                    if ((i4 & 32) != 0) {
                        jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                        i5 &= -458753;
                    } else {
                        jM9420n = j5;
                    }
                    if ((i4 & 64) != 0) {
                        long jM9434b12 = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 15) & 14);
                        i5 &= -3670017;
                        j7 = jM9434b12;
                    } else {
                        j7 = j6;
                    }
                } else {
                    if (i11 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i6 != 0) {
                        function5 = null;
                    }
                    if (i8 == 0) {
                    }
                    if ((i4 & 16) != 0) {
                        medium = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getMedium();
                        i5 &= -57345;
                    } else {
                        medium = shape2;
                    }
                    if ((i4 & 32) != 0) {
                        jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                        i5 &= -458753;
                    } else {
                        jM9420n = j5;
                    }
                    if ((i4 & 64) != 0) {
                        long jM9434b13 = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 15) & 14);
                        i5 &= -3670017;
                        j7 = jM9434b13;
                    } else {
                        j7 = j6;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-453679601, i5, -1, "androidx.compose.material.AlertDialogContent (AlertDialog.kt:53)");
                }
                int i118 = ((i5 >> 3) & 14) | 1572864;
                int i119 = i5 >> 9;
                SurfaceKt.m10177a(modifier2, medium, jM9420n, j7, null, 0.0f, ComposableLambdaKt.m16516e(629950291, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogContent$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9036b(Composer composer2, int i1110) {
                        ComposableLambda composableLambdaM16516e;
                        if ((i1110 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(629950291, i1110, -1, "androidx.compose.material.AlertDialogContent.<anonymous> (AlertDialog.kt:60)");
                        }
                        final Function2 function11 = function5;
                        final Function2 function12 = function7;
                        Function2 function13 = function2;
                        Modifier.Companion companion = Modifier.INSTANCE;
                        MeasurePolicy measurePolicyM5098a = ColumnKt.m5098a(Arrangement.f7231a.m5027h(), Alignment.INSTANCE.m16919k(), composer2, 0);
                        int iM14891a = ComposablesKt.m14891a(composer2, 0);
                        CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                        Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, companion);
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
                        ComposableLambda composableLambdaM16516e2 = null;
                        if (function11 == null) {
                            composer2.mo14936q(-373537744);
                            composer2.mo14933n();
                            composableLambdaM16516e = null;
                        } else {
                            composer2.mo14936q(-373537743);
                            composableLambdaM16516e = ComposableLambdaKt.m16516e(620104160, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogContent$1$1$1$1
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m9037b(Composer composer3, int i1111) {
                                    if ((i1111 & 3) == 2 && composer3.mo14921b()) {
                                        composer3.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(620104160, i1111, -1, "androidx.compose.material.AlertDialogContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:64)");
                                    }
                                    ProvidedValue providedValueM15383d = ContentAlphaKt.m9481a().m15383d(Float.valueOf(ContentAlpha.f12829a.m9479c(composer3, 6)));
                                    final Function2 function14 = function11;
                                    CompositionLocalKt.m15169b(providedValueM15383d, ComposableLambdaKt.m16516e(770166432, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogContent$1$1$1$1.1
                                        {
                                            super(2);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m9038b(Composer composer4, int i1112) {
                                            if ((i1112 & 3) == 2 && composer4.mo14921b()) {
                                                composer4.mo14930k();
                                                return;
                                            }
                                            if (ComposerKt.m15069J()) {
                                                ComposerKt.m15078S(770166432, i1112, -1, "androidx.compose.material.AlertDialogContent.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:65)");
                                            }
                                            TextKt.m10465a(MaterialTheme.f13391a.m9758c(composer4, 6).getSubtitle1(), function14, composer4, 0);
                                            if (ComposerKt.m15069J()) {
                                                ComposerKt.m15077R();
                                            }
                                        }

                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                            m9038b((Composer) obj, ((Number) obj2).intValue());
                                            return Unit.f175455a;
                                        }
                                    }, composer3, 54), composer3, ProvidedValue.f24868i | 48);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m9037b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer2, 54);
                            composer2.mo14933n();
                        }
                        if (function12 == null) {
                            composer2.mo14936q(-373164163);
                        } else {
                            composer2.mo14936q(-373164162);
                            composableLambdaM16516e2 = ComposableLambdaKt.m16516e(1965858367, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogContent$1$1$2$1
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m9039b(Composer composer3, int i1111) {
                                    if ((i1111 & 3) == 2 && composer3.mo14921b()) {
                                        composer3.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(1965858367, i1111, -1, "androidx.compose.material.AlertDialogContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:72)");
                                    }
                                    ProvidedValue providedValueM15383d = ContentAlphaKt.m9481a().m15383d(Float.valueOf(ContentAlpha.f12829a.m9480d(composer3, 6)));
                                    final Function2 function14 = function12;
                                    CompositionLocalKt.m15169b(providedValueM15383d, ComposableLambdaKt.m16516e(2115920639, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogContent$1$1$2$1.1
                                        {
                                            super(2);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m9040b(Composer composer4, int i1112) {
                                            if ((i1112 & 3) == 2 && composer4.mo14921b()) {
                                                composer4.mo14930k();
                                                return;
                                            }
                                            if (ComposerKt.m15069J()) {
                                                ComposerKt.m15078S(2115920639, i1112, -1, "androidx.compose.material.AlertDialogContent.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:75)");
                                            }
                                            TextKt.m10465a(MaterialTheme.f13391a.m9758c(composer4, 6).getBody2(), function14, composer4, 0);
                                            if (ComposerKt.m15069J()) {
                                                ComposerKt.m15077R();
                                            }
                                        }

                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                            m9040b((Composer) obj, ((Number) obj2).intValue());
                                            return Unit.f175455a;
                                        }
                                    }, composer3, 54), composer3, ProvidedValue.f24868i | 48);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m9039b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer2, 54);
                        }
                        composer2.mo14933n();
                        AlertDialogKt.m9028a(columnScopeInstance, composableLambdaM16516e, composableLambdaM16516e2, composer2, 6);
                        function13.invoke(composer2, 0);
                        composer2.mo14926g();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9036b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, i118 | (i119 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i119 & 896) | (i119 & 7168), 48);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier3 = modifier2;
                shape3 = medium;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier7 = modifier3;
                final Function2 function11 = function5;
                final long j14 = jM9420n;
                final long j15 = j7;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogContent$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9041b(Composer composer2, int i1110) {
                        AlertDialogKt.m9029b(function2, modifier7, function11, function7, shape3, j14, j15, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9041b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 48;
        i6 = i4 & 4;
        if (i6 != 0) {
            if ((i3 & 384) == 0) {
                function5 = function3;
                if (composerMo14944y.mo14911N(function5)) {
                    i7 = 256;
                } else {
                    i7 = 128;
                }
                i5 |= i7;
            }
            i8 = i4 & 8;
            if (i8 != 0) {
                if ((i3 & 3072) == 0) {
                    function6 = function4;
                    if (composerMo14944y.mo14911N(function6)) {
                        i9 = C13781a.f101803n;
                    } else {
                        i9 = 1024;
                    }
                    i5 |= i9;
                }
                if ((i3 & 24576) == 0) {
                    if ((i4 & 16) == 0) {
                        shape2 = shape;
                        if (composerMo14944y.mo14935p(shape2)) {
                            i10 = Http2.INITIAL_MAX_FRAME_SIZE;
                        }
                        i5 |= i10;
                    } else {
                        shape2 = shape;
                    }
                    i10 = Segment.SIZE;
                    i5 |= i10;
                } else {
                    shape2 = shape;
                }
                if ((196608 & i3) == 0) {
                    if ((i4 & 32) == 0) {
                        j5 = j3;
                        if (composerMo14944y.mo14941v(j5)) {
                        }
                        i5 |= i12;
                    } else {
                        j5 = j3;
                    }
                    i5 |= i12;
                } else {
                    j5 = j3;
                }
                if ((i3 & 1572864) == 0) {
                    if ((i4 & 64) == 0) {
                        j6 = j4;
                        if (composerMo14944y.mo14941v(j6)) {
                        }
                        i5 |= i13;
                    } else {
                        j6 = j4;
                    }
                    i5 |= i13;
                } else {
                    j6 = j4;
                }
                if ((i5 & 599187) == 599186) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i11 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i6 != 0) {
                            function5 = null;
                        }
                        if (i8 == 0) {
                        }
                        if ((i4 & 16) != 0) {
                            medium = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getMedium();
                            i5 &= -57345;
                        } else {
                            medium = shape2;
                        }
                        if ((i4 & 32) != 0) {
                            jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                            i5 &= -458753;
                        } else {
                            jM9420n = j5;
                        }
                        if ((i4 & 64) != 0) {
                            long jM9434b14 = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 15) & 14);
                            i5 &= -3670017;
                            j7 = jM9434b14;
                        } else {
                            j7 = j6;
                        }
                    } else {
                        if (i11 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i6 != 0) {
                            function5 = null;
                        }
                        if (i8 == 0) {
                        }
                        if ((i4 & 16) != 0) {
                            medium = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getMedium();
                            i5 &= -57345;
                        } else {
                            medium = shape2;
                        }
                        if ((i4 & 32) != 0) {
                            jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                            i5 &= -458753;
                        } else {
                            jM9420n = j5;
                        }
                        if ((i4 & 64) != 0) {
                            long jM9434b15 = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 15) & 14);
                            i5 &= -3670017;
                            j7 = jM9434b15;
                        } else {
                            j7 = j6;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-453679601, i5, -1, "androidx.compose.material.AlertDialogContent (AlertDialog.kt:53)");
                    }
                    int i1110 = ((i5 >> 3) & 14) | 1572864;
                    int i1111 = i5 >> 9;
                    SurfaceKt.m10177a(modifier2, medium, jM9420n, j7, null, 0.0f, ComposableLambdaKt.m16516e(629950291, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogContent$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9036b(Composer composer2, int i1112) {
                            ComposableLambda composableLambdaM16516e;
                            if ((i1112 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(629950291, i1112, -1, "androidx.compose.material.AlertDialogContent.<anonymous> (AlertDialog.kt:60)");
                            }
                            final Function2 function12 = function5;
                            final Function2 function13 = function7;
                            Function2 function14 = function2;
                            Modifier.Companion companion = Modifier.INSTANCE;
                            MeasurePolicy measurePolicyM5098a = ColumnKt.m5098a(Arrangement.f7231a.m5027h(), Alignment.INSTANCE.m16919k(), composer2, 0);
                            int iM14891a = ComposablesKt.m14891a(composer2, 0);
                            CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                            Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, companion);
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
                            ComposableLambda composableLambdaM16516e2 = null;
                            if (function12 == null) {
                                composer2.mo14936q(-373537744);
                                composer2.mo14933n();
                                composableLambdaM16516e = null;
                            } else {
                                composer2.mo14936q(-373537743);
                                composableLambdaM16516e = ComposableLambdaKt.m16516e(620104160, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogContent$1$1$1$1
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m9037b(Composer composer3, int i1113) {
                                        if ((i1113 & 3) == 2 && composer3.mo14921b()) {
                                            composer3.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(620104160, i1113, -1, "androidx.compose.material.AlertDialogContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:64)");
                                        }
                                        ProvidedValue providedValueM15383d = ContentAlphaKt.m9481a().m15383d(Float.valueOf(ContentAlpha.f12829a.m9479c(composer3, 6)));
                                        final Function2 function15 = function12;
                                        CompositionLocalKt.m15169b(providedValueM15383d, ComposableLambdaKt.m16516e(770166432, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogContent$1$1$1$1.1
                                            {
                                                super(2);
                                            }

                                            /* JADX INFO: renamed from: b */
                                            public final void m9038b(Composer composer4, int i1114) {
                                                if ((i1114 & 3) == 2 && composer4.mo14921b()) {
                                                    composer4.mo14930k();
                                                    return;
                                                }
                                                if (ComposerKt.m15069J()) {
                                                    ComposerKt.m15078S(770166432, i1114, -1, "androidx.compose.material.AlertDialogContent.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:65)");
                                                }
                                                TextKt.m10465a(MaterialTheme.f13391a.m9758c(composer4, 6).getSubtitle1(), function15, composer4, 0);
                                                if (ComposerKt.m15069J()) {
                                                    ComposerKt.m15077R();
                                                }
                                            }

                                            @Override // kotlin.jvm.functions.Function2
                                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                                m9038b((Composer) obj, ((Number) obj2).intValue());
                                                return Unit.f175455a;
                                            }
                                        }, composer3, 54), composer3, ProvidedValue.f24868i | 48);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m9037b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composer2, 54);
                                composer2.mo14933n();
                            }
                            if (function13 == null) {
                                composer2.mo14936q(-373164163);
                            } else {
                                composer2.mo14936q(-373164162);
                                composableLambdaM16516e2 = ComposableLambdaKt.m16516e(1965858367, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogContent$1$1$2$1
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m9039b(Composer composer3, int i1113) {
                                        if ((i1113 & 3) == 2 && composer3.mo14921b()) {
                                            composer3.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(1965858367, i1113, -1, "androidx.compose.material.AlertDialogContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:72)");
                                        }
                                        ProvidedValue providedValueM15383d = ContentAlphaKt.m9481a().m15383d(Float.valueOf(ContentAlpha.f12829a.m9480d(composer3, 6)));
                                        final Function2 function15 = function13;
                                        CompositionLocalKt.m15169b(providedValueM15383d, ComposableLambdaKt.m16516e(2115920639, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogContent$1$1$2$1.1
                                            {
                                                super(2);
                                            }

                                            /* JADX INFO: renamed from: b */
                                            public final void m9040b(Composer composer4, int i1114) {
                                                if ((i1114 & 3) == 2 && composer4.mo14921b()) {
                                                    composer4.mo14930k();
                                                    return;
                                                }
                                                if (ComposerKt.m15069J()) {
                                                    ComposerKt.m15078S(2115920639, i1114, -1, "androidx.compose.material.AlertDialogContent.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:75)");
                                                }
                                                TextKt.m10465a(MaterialTheme.f13391a.m9758c(composer4, 6).getBody2(), function15, composer4, 0);
                                                if (ComposerKt.m15069J()) {
                                                    ComposerKt.m15077R();
                                                }
                                            }

                                            @Override // kotlin.jvm.functions.Function2
                                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                                m9040b((Composer) obj, ((Number) obj2).intValue());
                                                return Unit.f175455a;
                                            }
                                        }, composer3, 54), composer3, ProvidedValue.f24868i | 48);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m9039b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composer2, 54);
                            }
                            composer2.mo14933n();
                            AlertDialogKt.m9028a(columnScopeInstance, composableLambdaM16516e, composableLambdaM16516e2, composer2, 6);
                            function14.invoke(composer2, 0);
                            composer2.mo14926g();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9036b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, i1110 | (i1111 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i1111 & 896) | (i1111 & 7168), 48);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier3 = modifier2;
                    shape3 = medium;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i11 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i6 != 0) {
                            function5 = null;
                        }
                        if (i8 == 0) {
                        }
                        if ((i4 & 16) != 0) {
                            medium = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getMedium();
                            i5 &= -57345;
                        } else {
                            medium = shape2;
                        }
                        if ((i4 & 32) != 0) {
                            jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                            i5 &= -458753;
                        } else {
                            jM9420n = j5;
                        }
                        if ((i4 & 64) != 0) {
                            long jM9434b16 = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 15) & 14);
                            i5 &= -3670017;
                            j7 = jM9434b16;
                        } else {
                            j7 = j6;
                        }
                    } else {
                        if (i11 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i6 != 0) {
                            function5 = null;
                        }
                        if (i8 == 0) {
                        }
                        if ((i4 & 16) != 0) {
                            medium = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getMedium();
                            i5 &= -57345;
                        } else {
                            medium = shape2;
                        }
                        if ((i4 & 32) != 0) {
                            jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                            i5 &= -458753;
                        } else {
                            jM9420n = j5;
                        }
                        if ((i4 & 64) != 0) {
                            long jM9434b17 = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 15) & 14);
                            i5 &= -3670017;
                            j7 = jM9434b17;
                        } else {
                            j7 = j6;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-453679601, i5, -1, "androidx.compose.material.AlertDialogContent (AlertDialog.kt:53)");
                    }
                    int i1112 = ((i5 >> 3) & 14) | 1572864;
                    int i1113 = i5 >> 9;
                    SurfaceKt.m10177a(modifier2, medium, jM9420n, j7, null, 0.0f, ComposableLambdaKt.m16516e(629950291, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogContent$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9036b(Composer composer2, int i1114) {
                            ComposableLambda composableLambdaM16516e;
                            if ((i1114 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(629950291, i1114, -1, "androidx.compose.material.AlertDialogContent.<anonymous> (AlertDialog.kt:60)");
                            }
                            final Function2 function12 = function5;
                            final Function2 function13 = function7;
                            Function2 function14 = function2;
                            Modifier.Companion companion = Modifier.INSTANCE;
                            MeasurePolicy measurePolicyM5098a = ColumnKt.m5098a(Arrangement.f7231a.m5027h(), Alignment.INSTANCE.m16919k(), composer2, 0);
                            int iM14891a = ComposablesKt.m14891a(composer2, 0);
                            CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                            Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, companion);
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
                            ComposableLambda composableLambdaM16516e2 = null;
                            if (function12 == null) {
                                composer2.mo14936q(-373537744);
                                composer2.mo14933n();
                                composableLambdaM16516e = null;
                            } else {
                                composer2.mo14936q(-373537743);
                                composableLambdaM16516e = ComposableLambdaKt.m16516e(620104160, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogContent$1$1$1$1
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m9037b(Composer composer3, int i1115) {
                                        if ((i1115 & 3) == 2 && composer3.mo14921b()) {
                                            composer3.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(620104160, i1115, -1, "androidx.compose.material.AlertDialogContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:64)");
                                        }
                                        ProvidedValue providedValueM15383d = ContentAlphaKt.m9481a().m15383d(Float.valueOf(ContentAlpha.f12829a.m9479c(composer3, 6)));
                                        final Function2 function15 = function12;
                                        CompositionLocalKt.m15169b(providedValueM15383d, ComposableLambdaKt.m16516e(770166432, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogContent$1$1$1$1.1
                                            {
                                                super(2);
                                            }

                                            /* JADX INFO: renamed from: b */
                                            public final void m9038b(Composer composer4, int i1116) {
                                                if ((i1116 & 3) == 2 && composer4.mo14921b()) {
                                                    composer4.mo14930k();
                                                    return;
                                                }
                                                if (ComposerKt.m15069J()) {
                                                    ComposerKt.m15078S(770166432, i1116, -1, "androidx.compose.material.AlertDialogContent.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:65)");
                                                }
                                                TextKt.m10465a(MaterialTheme.f13391a.m9758c(composer4, 6).getSubtitle1(), function15, composer4, 0);
                                                if (ComposerKt.m15069J()) {
                                                    ComposerKt.m15077R();
                                                }
                                            }

                                            @Override // kotlin.jvm.functions.Function2
                                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                                m9038b((Composer) obj, ((Number) obj2).intValue());
                                                return Unit.f175455a;
                                            }
                                        }, composer3, 54), composer3, ProvidedValue.f24868i | 48);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m9037b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composer2, 54);
                                composer2.mo14933n();
                            }
                            if (function13 == null) {
                                composer2.mo14936q(-373164163);
                            } else {
                                composer2.mo14936q(-373164162);
                                composableLambdaM16516e2 = ComposableLambdaKt.m16516e(1965858367, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogContent$1$1$2$1
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m9039b(Composer composer3, int i1115) {
                                        if ((i1115 & 3) == 2 && composer3.mo14921b()) {
                                            composer3.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(1965858367, i1115, -1, "androidx.compose.material.AlertDialogContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:72)");
                                        }
                                        ProvidedValue providedValueM15383d = ContentAlphaKt.m9481a().m15383d(Float.valueOf(ContentAlpha.f12829a.m9480d(composer3, 6)));
                                        final Function2 function15 = function13;
                                        CompositionLocalKt.m15169b(providedValueM15383d, ComposableLambdaKt.m16516e(2115920639, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogContent$1$1$2$1.1
                                            {
                                                super(2);
                                            }

                                            /* JADX INFO: renamed from: b */
                                            public final void m9040b(Composer composer4, int i1116) {
                                                if ((i1116 & 3) == 2 && composer4.mo14921b()) {
                                                    composer4.mo14930k();
                                                    return;
                                                }
                                                if (ComposerKt.m15069J()) {
                                                    ComposerKt.m15078S(2115920639, i1116, -1, "androidx.compose.material.AlertDialogContent.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:75)");
                                                }
                                                TextKt.m10465a(MaterialTheme.f13391a.m9758c(composer4, 6).getBody2(), function15, composer4, 0);
                                                if (ComposerKt.m15069J()) {
                                                    ComposerKt.m15077R();
                                                }
                                            }

                                            @Override // kotlin.jvm.functions.Function2
                                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                                m9040b((Composer) obj, ((Number) obj2).intValue());
                                                return Unit.f175455a;
                                            }
                                        }, composer3, 54), composer3, ProvidedValue.f24868i | 48);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m9039b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composer2, 54);
                            }
                            composer2.mo14933n();
                            AlertDialogKt.m9028a(columnScopeInstance, composableLambdaM16516e, composableLambdaM16516e2, composer2, 6);
                            function14.invoke(composer2, 0);
                            composer2.mo14926g();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9036b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, i1112 | (i1113 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i1113 & 896) | (i1113 & 7168), 48);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier3 = modifier2;
                    shape3 = medium;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier8 = modifier3;
                    final Function2 function12 = function5;
                    final long j16 = jM9420n;
                    final long j17 = j7;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogContent$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9041b(Composer composer2, int i1114) {
                            AlertDialogKt.m9029b(function2, modifier8, function12, function7, shape3, j16, j17, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9041b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 3072;
            function6 = function4;
            if ((i3 & 24576) == 0) {
                if ((i4 & 16) == 0) {
                    shape2 = shape;
                    if (composerMo14944y.mo14935p(shape2)) {
                        i10 = Http2.INITIAL_MAX_FRAME_SIZE;
                    }
                    i5 |= i10;
                } else {
                    shape2 = shape;
                }
                i10 = Segment.SIZE;
                i5 |= i10;
            } else {
                shape2 = shape;
            }
            if ((196608 & i3) == 0) {
                if ((i4 & 32) == 0) {
                    j5 = j3;
                    if (composerMo14944y.mo14941v(j5)) {
                    }
                    i5 |= i12;
                } else {
                    j5 = j3;
                }
                i5 |= i12;
            } else {
                j5 = j3;
            }
            if ((i3 & 1572864) == 0) {
                if ((i4 & 64) == 0) {
                    j6 = j4;
                    if (composerMo14944y.mo14941v(j6)) {
                    }
                    i5 |= i13;
                } else {
                    j6 = j4;
                }
                i5 |= i13;
            } else {
                j6 = j4;
            }
            if ((i5 & 599187) == 599186) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i11 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i6 != 0) {
                        function5 = null;
                    }
                    if (i8 == 0) {
                    }
                    if ((i4 & 16) != 0) {
                        medium = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getMedium();
                        i5 &= -57345;
                    } else {
                        medium = shape2;
                    }
                    if ((i4 & 32) != 0) {
                        jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                        i5 &= -458753;
                    } else {
                        jM9420n = j5;
                    }
                    if ((i4 & 64) != 0) {
                        long jM9434b18 = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 15) & 14);
                        i5 &= -3670017;
                        j7 = jM9434b18;
                    } else {
                        j7 = j6;
                    }
                } else {
                    if (i11 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i6 != 0) {
                        function5 = null;
                    }
                    if (i8 == 0) {
                    }
                    if ((i4 & 16) != 0) {
                        medium = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getMedium();
                        i5 &= -57345;
                    } else {
                        medium = shape2;
                    }
                    if ((i4 & 32) != 0) {
                        jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                        i5 &= -458753;
                    } else {
                        jM9420n = j5;
                    }
                    if ((i4 & 64) != 0) {
                        long jM9434b19 = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 15) & 14);
                        i5 &= -3670017;
                        j7 = jM9434b19;
                    } else {
                        j7 = j6;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-453679601, i5, -1, "androidx.compose.material.AlertDialogContent (AlertDialog.kt:53)");
                }
                int i1114 = ((i5 >> 3) & 14) | 1572864;
                int i1115 = i5 >> 9;
                SurfaceKt.m10177a(modifier2, medium, jM9420n, j7, null, 0.0f, ComposableLambdaKt.m16516e(629950291, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogContent$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9036b(Composer composer2, int i1116) {
                        ComposableLambda composableLambdaM16516e;
                        if ((i1116 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(629950291, i1116, -1, "androidx.compose.material.AlertDialogContent.<anonymous> (AlertDialog.kt:60)");
                        }
                        final Function2 function13 = function5;
                        final Function2 function14 = function7;
                        Function2 function15 = function2;
                        Modifier.Companion companion = Modifier.INSTANCE;
                        MeasurePolicy measurePolicyM5098a = ColumnKt.m5098a(Arrangement.f7231a.m5027h(), Alignment.INSTANCE.m16919k(), composer2, 0);
                        int iM14891a = ComposablesKt.m14891a(composer2, 0);
                        CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                        Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, companion);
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
                        ComposableLambda composableLambdaM16516e2 = null;
                        if (function13 == null) {
                            composer2.mo14936q(-373537744);
                            composer2.mo14933n();
                            composableLambdaM16516e = null;
                        } else {
                            composer2.mo14936q(-373537743);
                            composableLambdaM16516e = ComposableLambdaKt.m16516e(620104160, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogContent$1$1$1$1
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m9037b(Composer composer3, int i1117) {
                                    if ((i1117 & 3) == 2 && composer3.mo14921b()) {
                                        composer3.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(620104160, i1117, -1, "androidx.compose.material.AlertDialogContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:64)");
                                    }
                                    ProvidedValue providedValueM15383d = ContentAlphaKt.m9481a().m15383d(Float.valueOf(ContentAlpha.f12829a.m9479c(composer3, 6)));
                                    final Function2 function16 = function13;
                                    CompositionLocalKt.m15169b(providedValueM15383d, ComposableLambdaKt.m16516e(770166432, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogContent$1$1$1$1.1
                                        {
                                            super(2);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m9038b(Composer composer4, int i1118) {
                                            if ((i1118 & 3) == 2 && composer4.mo14921b()) {
                                                composer4.mo14930k();
                                                return;
                                            }
                                            if (ComposerKt.m15069J()) {
                                                ComposerKt.m15078S(770166432, i1118, -1, "androidx.compose.material.AlertDialogContent.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:65)");
                                            }
                                            TextKt.m10465a(MaterialTheme.f13391a.m9758c(composer4, 6).getSubtitle1(), function16, composer4, 0);
                                            if (ComposerKt.m15069J()) {
                                                ComposerKt.m15077R();
                                            }
                                        }

                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                            m9038b((Composer) obj, ((Number) obj2).intValue());
                                            return Unit.f175455a;
                                        }
                                    }, composer3, 54), composer3, ProvidedValue.f24868i | 48);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m9037b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer2, 54);
                            composer2.mo14933n();
                        }
                        if (function14 == null) {
                            composer2.mo14936q(-373164163);
                        } else {
                            composer2.mo14936q(-373164162);
                            composableLambdaM16516e2 = ComposableLambdaKt.m16516e(1965858367, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogContent$1$1$2$1
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m9039b(Composer composer3, int i1117) {
                                    if ((i1117 & 3) == 2 && composer3.mo14921b()) {
                                        composer3.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(1965858367, i1117, -1, "androidx.compose.material.AlertDialogContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:72)");
                                    }
                                    ProvidedValue providedValueM15383d = ContentAlphaKt.m9481a().m15383d(Float.valueOf(ContentAlpha.f12829a.m9480d(composer3, 6)));
                                    final Function2 function16 = function14;
                                    CompositionLocalKt.m15169b(providedValueM15383d, ComposableLambdaKt.m16516e(2115920639, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogContent$1$1$2$1.1
                                        {
                                            super(2);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m9040b(Composer composer4, int i1118) {
                                            if ((i1118 & 3) == 2 && composer4.mo14921b()) {
                                                composer4.mo14930k();
                                                return;
                                            }
                                            if (ComposerKt.m15069J()) {
                                                ComposerKt.m15078S(2115920639, i1118, -1, "androidx.compose.material.AlertDialogContent.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:75)");
                                            }
                                            TextKt.m10465a(MaterialTheme.f13391a.m9758c(composer4, 6).getBody2(), function16, composer4, 0);
                                            if (ComposerKt.m15069J()) {
                                                ComposerKt.m15077R();
                                            }
                                        }

                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                            m9040b((Composer) obj, ((Number) obj2).intValue());
                                            return Unit.f175455a;
                                        }
                                    }, composer3, 54), composer3, ProvidedValue.f24868i | 48);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m9039b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer2, 54);
                        }
                        composer2.mo14933n();
                        AlertDialogKt.m9028a(columnScopeInstance, composableLambdaM16516e, composableLambdaM16516e2, composer2, 6);
                        function15.invoke(composer2, 0);
                        composer2.mo14926g();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9036b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, i1114 | (i1115 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i1115 & 896) | (i1115 & 7168), 48);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier3 = modifier2;
                shape3 = medium;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i11 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i6 != 0) {
                        function5 = null;
                    }
                    if (i8 == 0) {
                    }
                    if ((i4 & 16) != 0) {
                        medium = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getMedium();
                        i5 &= -57345;
                    } else {
                        medium = shape2;
                    }
                    if ((i4 & 32) != 0) {
                        jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                        i5 &= -458753;
                    } else {
                        jM9420n = j5;
                    }
                    if ((i4 & 64) != 0) {
                        long jM9434b110 = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 15) & 14);
                        i5 &= -3670017;
                        j7 = jM9434b110;
                    } else {
                        j7 = j6;
                    }
                } else {
                    if (i11 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i6 != 0) {
                        function5 = null;
                    }
                    if (i8 == 0) {
                    }
                    if ((i4 & 16) != 0) {
                        medium = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getMedium();
                        i5 &= -57345;
                    } else {
                        medium = shape2;
                    }
                    if ((i4 & 32) != 0) {
                        jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                        i5 &= -458753;
                    } else {
                        jM9420n = j5;
                    }
                    if ((i4 & 64) != 0) {
                        long jM9434b111 = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 15) & 14);
                        i5 &= -3670017;
                        j7 = jM9434b111;
                    } else {
                        j7 = j6;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-453679601, i5, -1, "androidx.compose.material.AlertDialogContent (AlertDialog.kt:53)");
                }
                int i1116 = ((i5 >> 3) & 14) | 1572864;
                int i1117 = i5 >> 9;
                SurfaceKt.m10177a(modifier2, medium, jM9420n, j7, null, 0.0f, ComposableLambdaKt.m16516e(629950291, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogContent$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9036b(Composer composer2, int i1118) {
                        ComposableLambda composableLambdaM16516e;
                        if ((i1118 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(629950291, i1118, -1, "androidx.compose.material.AlertDialogContent.<anonymous> (AlertDialog.kt:60)");
                        }
                        final Function2 function13 = function5;
                        final Function2 function14 = function7;
                        Function2 function15 = function2;
                        Modifier.Companion companion = Modifier.INSTANCE;
                        MeasurePolicy measurePolicyM5098a = ColumnKt.m5098a(Arrangement.f7231a.m5027h(), Alignment.INSTANCE.m16919k(), composer2, 0);
                        int iM14891a = ComposablesKt.m14891a(composer2, 0);
                        CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                        Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, companion);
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
                        ComposableLambda composableLambdaM16516e2 = null;
                        if (function13 == null) {
                            composer2.mo14936q(-373537744);
                            composer2.mo14933n();
                            composableLambdaM16516e = null;
                        } else {
                            composer2.mo14936q(-373537743);
                            composableLambdaM16516e = ComposableLambdaKt.m16516e(620104160, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogContent$1$1$1$1
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m9037b(Composer composer3, int i1119) {
                                    if ((i1119 & 3) == 2 && composer3.mo14921b()) {
                                        composer3.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(620104160, i1119, -1, "androidx.compose.material.AlertDialogContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:64)");
                                    }
                                    ProvidedValue providedValueM15383d = ContentAlphaKt.m9481a().m15383d(Float.valueOf(ContentAlpha.f12829a.m9479c(composer3, 6)));
                                    final Function2 function16 = function13;
                                    CompositionLocalKt.m15169b(providedValueM15383d, ComposableLambdaKt.m16516e(770166432, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogContent$1$1$1$1.1
                                        {
                                            super(2);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m9038b(Composer composer4, int i11110) {
                                            if ((i11110 & 3) == 2 && composer4.mo14921b()) {
                                                composer4.mo14930k();
                                                return;
                                            }
                                            if (ComposerKt.m15069J()) {
                                                ComposerKt.m15078S(770166432, i11110, -1, "androidx.compose.material.AlertDialogContent.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:65)");
                                            }
                                            TextKt.m10465a(MaterialTheme.f13391a.m9758c(composer4, 6).getSubtitle1(), function16, composer4, 0);
                                            if (ComposerKt.m15069J()) {
                                                ComposerKt.m15077R();
                                            }
                                        }

                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                            m9038b((Composer) obj, ((Number) obj2).intValue());
                                            return Unit.f175455a;
                                        }
                                    }, composer3, 54), composer3, ProvidedValue.f24868i | 48);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m9037b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer2, 54);
                            composer2.mo14933n();
                        }
                        if (function14 == null) {
                            composer2.mo14936q(-373164163);
                        } else {
                            composer2.mo14936q(-373164162);
                            composableLambdaM16516e2 = ComposableLambdaKt.m16516e(1965858367, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogContent$1$1$2$1
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m9039b(Composer composer3, int i1119) {
                                    if ((i1119 & 3) == 2 && composer3.mo14921b()) {
                                        composer3.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(1965858367, i1119, -1, "androidx.compose.material.AlertDialogContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:72)");
                                    }
                                    ProvidedValue providedValueM15383d = ContentAlphaKt.m9481a().m15383d(Float.valueOf(ContentAlpha.f12829a.m9480d(composer3, 6)));
                                    final Function2 function16 = function14;
                                    CompositionLocalKt.m15169b(providedValueM15383d, ComposableLambdaKt.m16516e(2115920639, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogContent$1$1$2$1.1
                                        {
                                            super(2);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m9040b(Composer composer4, int i11110) {
                                            if ((i11110 & 3) == 2 && composer4.mo14921b()) {
                                                composer4.mo14930k();
                                                return;
                                            }
                                            if (ComposerKt.m15069J()) {
                                                ComposerKt.m15078S(2115920639, i11110, -1, "androidx.compose.material.AlertDialogContent.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:75)");
                                            }
                                            TextKt.m10465a(MaterialTheme.f13391a.m9758c(composer4, 6).getBody2(), function16, composer4, 0);
                                            if (ComposerKt.m15069J()) {
                                                ComposerKt.m15077R();
                                            }
                                        }

                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                            m9040b((Composer) obj, ((Number) obj2).intValue());
                                            return Unit.f175455a;
                                        }
                                    }, composer3, 54), composer3, ProvidedValue.f24868i | 48);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m9039b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer2, 54);
                        }
                        composer2.mo14933n();
                        AlertDialogKt.m9028a(columnScopeInstance, composableLambdaM16516e, composableLambdaM16516e2, composer2, 6);
                        function15.invoke(composer2, 0);
                        composer2.mo14926g();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9036b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, i1116 | (i1117 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i1117 & 896) | (i1117 & 7168), 48);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier3 = modifier2;
                shape3 = medium;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier9 = modifier3;
                final Function2 function13 = function5;
                final long j18 = jM9420n;
                final long j19 = j7;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogContent$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9041b(Composer composer2, int i1118) {
                        AlertDialogKt.m9029b(function2, modifier9, function13, function7, shape3, j18, j19, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9041b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 384;
        function5 = function3;
        i8 = i4 & 8;
        if (i8 != 0) {
            if ((i3 & 3072) == 0) {
                function6 = function4;
                if (composerMo14944y.mo14911N(function6)) {
                    i9 = C13781a.f101803n;
                } else {
                    i9 = 1024;
                }
                i5 |= i9;
            }
            if ((i3 & 24576) == 0) {
                if ((i4 & 16) == 0) {
                    shape2 = shape;
                    if (composerMo14944y.mo14935p(shape2)) {
                        i10 = Http2.INITIAL_MAX_FRAME_SIZE;
                    }
                    i5 |= i10;
                } else {
                    shape2 = shape;
                }
                i10 = Segment.SIZE;
                i5 |= i10;
            } else {
                shape2 = shape;
            }
            if ((196608 & i3) == 0) {
                if ((i4 & 32) == 0) {
                    j5 = j3;
                    if (composerMo14944y.mo14941v(j5)) {
                    }
                    i5 |= i12;
                } else {
                    j5 = j3;
                }
                i5 |= i12;
            } else {
                j5 = j3;
            }
            if ((i3 & 1572864) == 0) {
                if ((i4 & 64) == 0) {
                    j6 = j4;
                    if (composerMo14944y.mo14941v(j6)) {
                    }
                    i5 |= i13;
                } else {
                    j6 = j4;
                }
                i5 |= i13;
            } else {
                j6 = j4;
            }
            if ((i5 & 599187) == 599186) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i11 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i6 != 0) {
                        function5 = null;
                    }
                    if (i8 == 0) {
                    }
                    if ((i4 & 16) != 0) {
                        medium = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getMedium();
                        i5 &= -57345;
                    } else {
                        medium = shape2;
                    }
                    if ((i4 & 32) != 0) {
                        jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                        i5 &= -458753;
                    } else {
                        jM9420n = j5;
                    }
                    if ((i4 & 64) != 0) {
                        long jM9434b112 = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 15) & 14);
                        i5 &= -3670017;
                        j7 = jM9434b112;
                    } else {
                        j7 = j6;
                    }
                } else {
                    if (i11 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i6 != 0) {
                        function5 = null;
                    }
                    if (i8 == 0) {
                    }
                    if ((i4 & 16) != 0) {
                        medium = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getMedium();
                        i5 &= -57345;
                    } else {
                        medium = shape2;
                    }
                    if ((i4 & 32) != 0) {
                        jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                        i5 &= -458753;
                    } else {
                        jM9420n = j5;
                    }
                    if ((i4 & 64) != 0) {
                        long jM9434b113 = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 15) & 14);
                        i5 &= -3670017;
                        j7 = jM9434b113;
                    } else {
                        j7 = j6;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-453679601, i5, -1, "androidx.compose.material.AlertDialogContent (AlertDialog.kt:53)");
                }
                int i1118 = ((i5 >> 3) & 14) | 1572864;
                int i1119 = i5 >> 9;
                SurfaceKt.m10177a(modifier2, medium, jM9420n, j7, null, 0.0f, ComposableLambdaKt.m16516e(629950291, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogContent$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9036b(Composer composer2, int i11110) {
                        ComposableLambda composableLambdaM16516e;
                        if ((i11110 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(629950291, i11110, -1, "androidx.compose.material.AlertDialogContent.<anonymous> (AlertDialog.kt:60)");
                        }
                        final Function2 function14 = function5;
                        final Function2 function15 = function7;
                        Function2 function16 = function2;
                        Modifier.Companion companion = Modifier.INSTANCE;
                        MeasurePolicy measurePolicyM5098a = ColumnKt.m5098a(Arrangement.f7231a.m5027h(), Alignment.INSTANCE.m16919k(), composer2, 0);
                        int iM14891a = ComposablesKt.m14891a(composer2, 0);
                        CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                        Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, companion);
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
                        ComposableLambda composableLambdaM16516e2 = null;
                        if (function14 == null) {
                            composer2.mo14936q(-373537744);
                            composer2.mo14933n();
                            composableLambdaM16516e = null;
                        } else {
                            composer2.mo14936q(-373537743);
                            composableLambdaM16516e = ComposableLambdaKt.m16516e(620104160, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogContent$1$1$1$1
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m9037b(Composer composer3, int i11111) {
                                    if ((i11111 & 3) == 2 && composer3.mo14921b()) {
                                        composer3.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(620104160, i11111, -1, "androidx.compose.material.AlertDialogContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:64)");
                                    }
                                    ProvidedValue providedValueM15383d = ContentAlphaKt.m9481a().m15383d(Float.valueOf(ContentAlpha.f12829a.m9479c(composer3, 6)));
                                    final Function2 function17 = function14;
                                    CompositionLocalKt.m15169b(providedValueM15383d, ComposableLambdaKt.m16516e(770166432, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogContent$1$1$1$1.1
                                        {
                                            super(2);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m9038b(Composer composer4, int i11112) {
                                            if ((i11112 & 3) == 2 && composer4.mo14921b()) {
                                                composer4.mo14930k();
                                                return;
                                            }
                                            if (ComposerKt.m15069J()) {
                                                ComposerKt.m15078S(770166432, i11112, -1, "androidx.compose.material.AlertDialogContent.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:65)");
                                            }
                                            TextKt.m10465a(MaterialTheme.f13391a.m9758c(composer4, 6).getSubtitle1(), function17, composer4, 0);
                                            if (ComposerKt.m15069J()) {
                                                ComposerKt.m15077R();
                                            }
                                        }

                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                            m9038b((Composer) obj, ((Number) obj2).intValue());
                                            return Unit.f175455a;
                                        }
                                    }, composer3, 54), composer3, ProvidedValue.f24868i | 48);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m9037b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer2, 54);
                            composer2.mo14933n();
                        }
                        if (function15 == null) {
                            composer2.mo14936q(-373164163);
                        } else {
                            composer2.mo14936q(-373164162);
                            composableLambdaM16516e2 = ComposableLambdaKt.m16516e(1965858367, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogContent$1$1$2$1
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m9039b(Composer composer3, int i11111) {
                                    if ((i11111 & 3) == 2 && composer3.mo14921b()) {
                                        composer3.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(1965858367, i11111, -1, "androidx.compose.material.AlertDialogContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:72)");
                                    }
                                    ProvidedValue providedValueM15383d = ContentAlphaKt.m9481a().m15383d(Float.valueOf(ContentAlpha.f12829a.m9480d(composer3, 6)));
                                    final Function2 function17 = function15;
                                    CompositionLocalKt.m15169b(providedValueM15383d, ComposableLambdaKt.m16516e(2115920639, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogContent$1$1$2$1.1
                                        {
                                            super(2);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m9040b(Composer composer4, int i11112) {
                                            if ((i11112 & 3) == 2 && composer4.mo14921b()) {
                                                composer4.mo14930k();
                                                return;
                                            }
                                            if (ComposerKt.m15069J()) {
                                                ComposerKt.m15078S(2115920639, i11112, -1, "androidx.compose.material.AlertDialogContent.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:75)");
                                            }
                                            TextKt.m10465a(MaterialTheme.f13391a.m9758c(composer4, 6).getBody2(), function17, composer4, 0);
                                            if (ComposerKt.m15069J()) {
                                                ComposerKt.m15077R();
                                            }
                                        }

                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                            m9040b((Composer) obj, ((Number) obj2).intValue());
                                            return Unit.f175455a;
                                        }
                                    }, composer3, 54), composer3, ProvidedValue.f24868i | 48);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m9039b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer2, 54);
                        }
                        composer2.mo14933n();
                        AlertDialogKt.m9028a(columnScopeInstance, composableLambdaM16516e, composableLambdaM16516e2, composer2, 6);
                        function16.invoke(composer2, 0);
                        composer2.mo14926g();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9036b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, i1118 | (i1119 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i1119 & 896) | (i1119 & 7168), 48);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier3 = modifier2;
                shape3 = medium;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i11 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i6 != 0) {
                        function5 = null;
                    }
                    if (i8 == 0) {
                    }
                    if ((i4 & 16) != 0) {
                        medium = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getMedium();
                        i5 &= -57345;
                    } else {
                        medium = shape2;
                    }
                    if ((i4 & 32) != 0) {
                        jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                        i5 &= -458753;
                    } else {
                        jM9420n = j5;
                    }
                    if ((i4 & 64) != 0) {
                        long jM9434b114 = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 15) & 14);
                        i5 &= -3670017;
                        j7 = jM9434b114;
                    } else {
                        j7 = j6;
                    }
                } else {
                    if (i11 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i6 != 0) {
                        function5 = null;
                    }
                    if (i8 == 0) {
                    }
                    if ((i4 & 16) != 0) {
                        medium = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getMedium();
                        i5 &= -57345;
                    } else {
                        medium = shape2;
                    }
                    if ((i4 & 32) != 0) {
                        jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                        i5 &= -458753;
                    } else {
                        jM9420n = j5;
                    }
                    if ((i4 & 64) != 0) {
                        long jM9434b115 = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 15) & 14);
                        i5 &= -3670017;
                        j7 = jM9434b115;
                    } else {
                        j7 = j6;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-453679601, i5, -1, "androidx.compose.material.AlertDialogContent (AlertDialog.kt:53)");
                }
                int i11110 = ((i5 >> 3) & 14) | 1572864;
                int i11111 = i5 >> 9;
                SurfaceKt.m10177a(modifier2, medium, jM9420n, j7, null, 0.0f, ComposableLambdaKt.m16516e(629950291, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogContent$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9036b(Composer composer2, int i11112) {
                        ComposableLambda composableLambdaM16516e;
                        if ((i11112 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(629950291, i11112, -1, "androidx.compose.material.AlertDialogContent.<anonymous> (AlertDialog.kt:60)");
                        }
                        final Function2 function14 = function5;
                        final Function2 function15 = function7;
                        Function2 function16 = function2;
                        Modifier.Companion companion = Modifier.INSTANCE;
                        MeasurePolicy measurePolicyM5098a = ColumnKt.m5098a(Arrangement.f7231a.m5027h(), Alignment.INSTANCE.m16919k(), composer2, 0);
                        int iM14891a = ComposablesKt.m14891a(composer2, 0);
                        CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                        Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, companion);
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
                        ComposableLambda composableLambdaM16516e2 = null;
                        if (function14 == null) {
                            composer2.mo14936q(-373537744);
                            composer2.mo14933n();
                            composableLambdaM16516e = null;
                        } else {
                            composer2.mo14936q(-373537743);
                            composableLambdaM16516e = ComposableLambdaKt.m16516e(620104160, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogContent$1$1$1$1
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m9037b(Composer composer3, int i11113) {
                                    if ((i11113 & 3) == 2 && composer3.mo14921b()) {
                                        composer3.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(620104160, i11113, -1, "androidx.compose.material.AlertDialogContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:64)");
                                    }
                                    ProvidedValue providedValueM15383d = ContentAlphaKt.m9481a().m15383d(Float.valueOf(ContentAlpha.f12829a.m9479c(composer3, 6)));
                                    final Function2 function17 = function14;
                                    CompositionLocalKt.m15169b(providedValueM15383d, ComposableLambdaKt.m16516e(770166432, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogContent$1$1$1$1.1
                                        {
                                            super(2);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m9038b(Composer composer4, int i11114) {
                                            if ((i11114 & 3) == 2 && composer4.mo14921b()) {
                                                composer4.mo14930k();
                                                return;
                                            }
                                            if (ComposerKt.m15069J()) {
                                                ComposerKt.m15078S(770166432, i11114, -1, "androidx.compose.material.AlertDialogContent.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:65)");
                                            }
                                            TextKt.m10465a(MaterialTheme.f13391a.m9758c(composer4, 6).getSubtitle1(), function17, composer4, 0);
                                            if (ComposerKt.m15069J()) {
                                                ComposerKt.m15077R();
                                            }
                                        }

                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                            m9038b((Composer) obj, ((Number) obj2).intValue());
                                            return Unit.f175455a;
                                        }
                                    }, composer3, 54), composer3, ProvidedValue.f24868i | 48);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m9037b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer2, 54);
                            composer2.mo14933n();
                        }
                        if (function15 == null) {
                            composer2.mo14936q(-373164163);
                        } else {
                            composer2.mo14936q(-373164162);
                            composableLambdaM16516e2 = ComposableLambdaKt.m16516e(1965858367, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogContent$1$1$2$1
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m9039b(Composer composer3, int i11113) {
                                    if ((i11113 & 3) == 2 && composer3.mo14921b()) {
                                        composer3.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(1965858367, i11113, -1, "androidx.compose.material.AlertDialogContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:72)");
                                    }
                                    ProvidedValue providedValueM15383d = ContentAlphaKt.m9481a().m15383d(Float.valueOf(ContentAlpha.f12829a.m9480d(composer3, 6)));
                                    final Function2 function17 = function15;
                                    CompositionLocalKt.m15169b(providedValueM15383d, ComposableLambdaKt.m16516e(2115920639, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogContent$1$1$2$1.1
                                        {
                                            super(2);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m9040b(Composer composer4, int i11114) {
                                            if ((i11114 & 3) == 2 && composer4.mo14921b()) {
                                                composer4.mo14930k();
                                                return;
                                            }
                                            if (ComposerKt.m15069J()) {
                                                ComposerKt.m15078S(2115920639, i11114, -1, "androidx.compose.material.AlertDialogContent.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:75)");
                                            }
                                            TextKt.m10465a(MaterialTheme.f13391a.m9758c(composer4, 6).getBody2(), function17, composer4, 0);
                                            if (ComposerKt.m15069J()) {
                                                ComposerKt.m15077R();
                                            }
                                        }

                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                            m9040b((Composer) obj, ((Number) obj2).intValue());
                                            return Unit.f175455a;
                                        }
                                    }, composer3, 54), composer3, ProvidedValue.f24868i | 48);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m9039b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer2, 54);
                        }
                        composer2.mo14933n();
                        AlertDialogKt.m9028a(columnScopeInstance, composableLambdaM16516e, composableLambdaM16516e2, composer2, 6);
                        function16.invoke(composer2, 0);
                        composer2.mo14926g();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9036b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, i11110 | (i11111 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i11111 & 896) | (i11111 & 7168), 48);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier3 = modifier2;
                shape3 = medium;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier10 = modifier3;
                final Function2 function14 = function5;
                final long j110 = jM9420n;
                final long j111 = j7;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogContent$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9041b(Composer composer2, int i11112) {
                        AlertDialogKt.m9029b(function2, modifier10, function14, function7, shape3, j110, j111, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9041b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 3072;
        function6 = function4;
        if ((i3 & 24576) == 0) {
            if ((i4 & 16) == 0) {
                shape2 = shape;
                if (composerMo14944y.mo14935p(shape2)) {
                    i10 = Http2.INITIAL_MAX_FRAME_SIZE;
                }
                i5 |= i10;
            } else {
                shape2 = shape;
            }
            i10 = Segment.SIZE;
            i5 |= i10;
        } else {
            shape2 = shape;
        }
        if ((196608 & i3) == 0) {
            if ((i4 & 32) == 0) {
                j5 = j3;
                if (composerMo14944y.mo14941v(j5)) {
                }
                i5 |= i12;
            } else {
                j5 = j3;
            }
            i5 |= i12;
        } else {
            j5 = j3;
        }
        if ((i3 & 1572864) == 0) {
            if ((i4 & 64) == 0) {
                j6 = j4;
                if (composerMo14944y.mo14941v(j6)) {
                }
                i5 |= i13;
            } else {
                j6 = j4;
            }
            i5 |= i13;
        } else {
            j6 = j4;
        }
        if ((i5 & 599187) == 599186) {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i11 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if (i6 != 0) {
                    function5 = null;
                }
                if (i8 == 0) {
                }
                if ((i4 & 16) != 0) {
                    medium = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getMedium();
                    i5 &= -57345;
                } else {
                    medium = shape2;
                }
                if ((i4 & 32) != 0) {
                    jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                    i5 &= -458753;
                } else {
                    jM9420n = j5;
                }
                if ((i4 & 64) != 0) {
                    long jM9434b116 = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 15) & 14);
                    i5 &= -3670017;
                    j7 = jM9434b116;
                } else {
                    j7 = j6;
                }
            } else {
                if (i11 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if (i6 != 0) {
                    function5 = null;
                }
                if (i8 == 0) {
                }
                if ((i4 & 16) != 0) {
                    medium = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getMedium();
                    i5 &= -57345;
                } else {
                    medium = shape2;
                }
                if ((i4 & 32) != 0) {
                    jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                    i5 &= -458753;
                } else {
                    jM9420n = j5;
                }
                if ((i4 & 64) != 0) {
                    long jM9434b117 = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 15) & 14);
                    i5 &= -3670017;
                    j7 = jM9434b117;
                } else {
                    j7 = j6;
                }
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-453679601, i5, -1, "androidx.compose.material.AlertDialogContent (AlertDialog.kt:53)");
            }
            int i11112 = ((i5 >> 3) & 14) | 1572864;
            int i11113 = i5 >> 9;
            SurfaceKt.m10177a(modifier2, medium, jM9420n, j7, null, 0.0f, ComposableLambdaKt.m16516e(629950291, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogContent$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m9036b(Composer composer2, int i11114) {
                    ComposableLambda composableLambdaM16516e;
                    if ((i11114 & 3) == 2 && composer2.mo14921b()) {
                        composer2.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(629950291, i11114, -1, "androidx.compose.material.AlertDialogContent.<anonymous> (AlertDialog.kt:60)");
                    }
                    final Function2 function15 = function5;
                    final Function2 function16 = function7;
                    Function2 function17 = function2;
                    Modifier.Companion companion = Modifier.INSTANCE;
                    MeasurePolicy measurePolicyM5098a = ColumnKt.m5098a(Arrangement.f7231a.m5027h(), Alignment.INSTANCE.m16919k(), composer2, 0);
                    int iM14891a = ComposablesKt.m14891a(composer2, 0);
                    CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                    Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, companion);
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
                    ComposableLambda composableLambdaM16516e2 = null;
                    if (function15 == null) {
                        composer2.mo14936q(-373537744);
                        composer2.mo14933n();
                        composableLambdaM16516e = null;
                    } else {
                        composer2.mo14936q(-373537743);
                        composableLambdaM16516e = ComposableLambdaKt.m16516e(620104160, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogContent$1$1$1$1
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9037b(Composer composer3, int i11115) {
                                if ((i11115 & 3) == 2 && composer3.mo14921b()) {
                                    composer3.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(620104160, i11115, -1, "androidx.compose.material.AlertDialogContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:64)");
                                }
                                ProvidedValue providedValueM15383d = ContentAlphaKt.m9481a().m15383d(Float.valueOf(ContentAlpha.f12829a.m9479c(composer3, 6)));
                                final Function2 function18 = function15;
                                CompositionLocalKt.m15169b(providedValueM15383d, ComposableLambdaKt.m16516e(770166432, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogContent$1$1$1$1.1
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m9038b(Composer composer4, int i11116) {
                                        if ((i11116 & 3) == 2 && composer4.mo14921b()) {
                                            composer4.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(770166432, i11116, -1, "androidx.compose.material.AlertDialogContent.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:65)");
                                        }
                                        TextKt.m10465a(MaterialTheme.f13391a.m9758c(composer4, 6).getSubtitle1(), function18, composer4, 0);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m9038b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composer3, 54), composer3, ProvidedValue.f24868i | 48);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9037b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composer2, 54);
                        composer2.mo14933n();
                    }
                    if (function16 == null) {
                        composer2.mo14936q(-373164163);
                    } else {
                        composer2.mo14936q(-373164162);
                        composableLambdaM16516e2 = ComposableLambdaKt.m16516e(1965858367, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogContent$1$1$2$1
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9039b(Composer composer3, int i11115) {
                                if ((i11115 & 3) == 2 && composer3.mo14921b()) {
                                    composer3.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(1965858367, i11115, -1, "androidx.compose.material.AlertDialogContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:72)");
                                }
                                ProvidedValue providedValueM15383d = ContentAlphaKt.m9481a().m15383d(Float.valueOf(ContentAlpha.f12829a.m9480d(composer3, 6)));
                                final Function2 function18 = function16;
                                CompositionLocalKt.m15169b(providedValueM15383d, ComposableLambdaKt.m16516e(2115920639, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogContent$1$1$2$1.1
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m9040b(Composer composer4, int i11116) {
                                        if ((i11116 & 3) == 2 && composer4.mo14921b()) {
                                            composer4.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(2115920639, i11116, -1, "androidx.compose.material.AlertDialogContent.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:75)");
                                        }
                                        TextKt.m10465a(MaterialTheme.f13391a.m9758c(composer4, 6).getBody2(), function18, composer4, 0);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m9040b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composer3, 54), composer3, ProvidedValue.f24868i | 48);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9039b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composer2, 54);
                    }
                    composer2.mo14933n();
                    AlertDialogKt.m9028a(columnScopeInstance, composableLambdaM16516e, composableLambdaM16516e2, composer2, 6);
                    function17.invoke(composer2, 0);
                    composer2.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m9036b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54), composerMo14944y, i11112 | (i11113 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i11113 & 896) | (i11113 & 7168), 48);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            modifier3 = modifier2;
            shape3 = medium;
        } else {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i11 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if (i6 != 0) {
                    function5 = null;
                }
                if (i8 == 0) {
                }
                if ((i4 & 16) != 0) {
                    medium = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getMedium();
                    i5 &= -57345;
                } else {
                    medium = shape2;
                }
                if ((i4 & 32) != 0) {
                    jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                    i5 &= -458753;
                } else {
                    jM9420n = j5;
                }
                if ((i4 & 64) != 0) {
                    long jM9434b118 = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 15) & 14);
                    i5 &= -3670017;
                    j7 = jM9434b118;
                } else {
                    j7 = j6;
                }
            } else {
                if (i11 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if (i6 != 0) {
                    function5 = null;
                }
                if (i8 == 0) {
                }
                if ((i4 & 16) != 0) {
                    medium = MaterialTheme.f13391a.m9757b(composerMo14944y, 6).getMedium();
                    i5 &= -57345;
                } else {
                    medium = shape2;
                }
                if ((i4 & 32) != 0) {
                    jM9420n = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9420n();
                    i5 &= -458753;
                } else {
                    jM9420n = j5;
                }
                if ((i4 & 64) != 0) {
                    long jM9434b119 = ColorsKt.m9434b(jM9420n, composerMo14944y, (i5 >> 15) & 14);
                    i5 &= -3670017;
                    j7 = jM9434b119;
                } else {
                    j7 = j6;
                }
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-453679601, i5, -1, "androidx.compose.material.AlertDialogContent (AlertDialog.kt:53)");
            }
            int i11114 = ((i5 >> 3) & 14) | 1572864;
            int i11115 = i5 >> 9;
            SurfaceKt.m10177a(modifier2, medium, jM9420n, j7, null, 0.0f, ComposableLambdaKt.m16516e(629950291, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogContent$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m9036b(Composer composer2, int i11116) {
                    ComposableLambda composableLambdaM16516e;
                    if ((i11116 & 3) == 2 && composer2.mo14921b()) {
                        composer2.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(629950291, i11116, -1, "androidx.compose.material.AlertDialogContent.<anonymous> (AlertDialog.kt:60)");
                    }
                    final Function2 function15 = function5;
                    final Function2 function16 = function7;
                    Function2 function17 = function2;
                    Modifier.Companion companion = Modifier.INSTANCE;
                    MeasurePolicy measurePolicyM5098a = ColumnKt.m5098a(Arrangement.f7231a.m5027h(), Alignment.INSTANCE.m16919k(), composer2, 0);
                    int iM14891a = ComposablesKt.m14891a(composer2, 0);
                    CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                    Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, companion);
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
                    ComposableLambda composableLambdaM16516e2 = null;
                    if (function15 == null) {
                        composer2.mo14936q(-373537744);
                        composer2.mo14933n();
                        composableLambdaM16516e = null;
                    } else {
                        composer2.mo14936q(-373537743);
                        composableLambdaM16516e = ComposableLambdaKt.m16516e(620104160, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogContent$1$1$1$1
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9037b(Composer composer3, int i11117) {
                                if ((i11117 & 3) == 2 && composer3.mo14921b()) {
                                    composer3.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(620104160, i11117, -1, "androidx.compose.material.AlertDialogContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:64)");
                                }
                                ProvidedValue providedValueM15383d = ContentAlphaKt.m9481a().m15383d(Float.valueOf(ContentAlpha.f12829a.m9479c(composer3, 6)));
                                final Function2 function18 = function15;
                                CompositionLocalKt.m15169b(providedValueM15383d, ComposableLambdaKt.m16516e(770166432, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogContent$1$1$1$1.1
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m9038b(Composer composer4, int i11118) {
                                        if ((i11118 & 3) == 2 && composer4.mo14921b()) {
                                            composer4.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(770166432, i11118, -1, "androidx.compose.material.AlertDialogContent.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:65)");
                                        }
                                        TextKt.m10465a(MaterialTheme.f13391a.m9758c(composer4, 6).getSubtitle1(), function18, composer4, 0);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m9038b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composer3, 54), composer3, ProvidedValue.f24868i | 48);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9037b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composer2, 54);
                        composer2.mo14933n();
                    }
                    if (function16 == null) {
                        composer2.mo14936q(-373164163);
                    } else {
                        composer2.mo14936q(-373164162);
                        composableLambdaM16516e2 = ComposableLambdaKt.m16516e(1965858367, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogContent$1$1$2$1
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9039b(Composer composer3, int i11117) {
                                if ((i11117 & 3) == 2 && composer3.mo14921b()) {
                                    composer3.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(1965858367, i11117, -1, "androidx.compose.material.AlertDialogContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:72)");
                                }
                                ProvidedValue providedValueM15383d = ContentAlphaKt.m9481a().m15383d(Float.valueOf(ContentAlpha.f12829a.m9480d(composer3, 6)));
                                final Function2 function18 = function16;
                                CompositionLocalKt.m15169b(providedValueM15383d, ComposableLambdaKt.m16516e(2115920639, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogContent$1$1$2$1.1
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m9040b(Composer composer4, int i11118) {
                                        if ((i11118 & 3) == 2 && composer4.mo14921b()) {
                                            composer4.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(2115920639, i11118, -1, "androidx.compose.material.AlertDialogContent.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:75)");
                                        }
                                        TextKt.m10465a(MaterialTheme.f13391a.m9758c(composer4, 6).getBody2(), function18, composer4, 0);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m9040b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composer3, 54), composer3, ProvidedValue.f24868i | 48);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9039b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composer2, 54);
                    }
                    composer2.mo14933n();
                    AlertDialogKt.m9028a(columnScopeInstance, composableLambdaM16516e, composableLambdaM16516e2, composer2, 6);
                    function17.invoke(composer2, 0);
                    composer2.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m9036b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54), composerMo14944y, i11114 | (i11115 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i11115 & 896) | (i11115 & 7168), 48);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            modifier3 = modifier2;
            shape3 = medium;
        }
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            final Modifier modifier11 = modifier3;
            final Function2 function15 = function5;
            final long j112 = jM9420n;
            final long j113 = j7;
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogContent$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m9041b(Composer composer2, int i11116) {
                    AlertDialogKt.m9029b(function2, modifier11, function15, function7, shape3, j112, j113, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m9041b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m9030c(final float f3, final float f4, final Function2 function2, Composer composer, final int i3) {
        int i4;
        Composer composerMo14944y = composer.mo14944y(73434452);
        if ((i3 & 6) == 0) {
            i4 = (composerMo14944y.mo14939t(f3) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= composerMo14944y.mo14939t(f4) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= composerMo14944y.mo14911N(function2) ? 256 : 128;
        }
        if ((i4 & 147) == 146 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
        } else {
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(73434452, i4, -1, "androidx.compose.material.AlertDialogFlowRow (AlertDialog.kt:193)");
            }
            boolean z2 = ((i4 & 14) == 4) | ((i4 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32);
            Object objMo14909L = composerMo14944y.mo14909L();
            if (z2 || objMo14909L == Composer.INSTANCE.m14946a()) {
                objMo14909L = new MeasurePolicy() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogFlowRow$1$1
                    /* JADX INFO: renamed from: e */
                    private static final boolean m9042e(List list, Ref.IntRef intRef, MeasureScope measureScope, float f5, long j3, Placeable placeable) {
                        return list.isEmpty() || (intRef.f175967b + measureScope.mo4391b1(f5)) + placeable.getWidth() <= Constraints.m23518l(j3);
                    }

                    /* JADX INFO: renamed from: f */
                    private static final void m9043f(List list, Ref.IntRef intRef, MeasureScope measureScope, float f5, List list2, List list3, Ref.IntRef intRef2, List list4, Ref.IntRef intRef3, Ref.IntRef intRef4) {
                        if (!list.isEmpty()) {
                            intRef.f175967b += measureScope.mo4391b1(f5);
                        }
                        list.add(0, CollectionsKt.m151137o1(list2));
                        list3.add(Integer.valueOf(intRef2.f175967b));
                        list4.add(Integer.valueOf(intRef.f175967b));
                        intRef.f175967b += intRef2.f175967b;
                        intRef3.f175967b = Math.max(intRef3.f175967b, intRef4.f175967b);
                        list2.clear();
                        intRef4.f175967b = 0;
                        intRef2.f175967b = 0;
                    }

                    @Override // androidx.compose.p005ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: a */
                    public final MeasureResult mo2693a(final MeasureScope measureScope, List list, long j3) {
                        AlertDialogKt$AlertDialogFlowRow$1$1 alertDialogKt$AlertDialogFlowRow$1$1;
                        Ref.IntRef intRef;
                        Ref.IntRef intRef2;
                        final ArrayList arrayList = new ArrayList();
                        ArrayList arrayList2 = new ArrayList();
                        final ArrayList arrayList3 = new ArrayList();
                        Ref.IntRef intRef3 = new Ref.IntRef();
                        Ref.IntRef intRef4 = new Ref.IntRef();
                        ArrayList arrayList4 = new ArrayList();
                        Ref.IntRef intRef5 = new Ref.IntRef();
                        Ref.IntRef intRef6 = new Ref.IntRef();
                        long jM23531b = ConstraintsKt.m23531b(0, Constraints.m23518l(j3), 0, 0, 13, null);
                        float f5 = f3;
                        float f6 = f4;
                        int size = list.size();
                        int i5 = 0;
                        while (i5 < size) {
                            Placeable placeableMo19637f0 = ((Measurable) list.get(i5)).mo19637f0(jM23531b);
                            int i6 = i5;
                            int i7 = size;
                            float f7 = f6;
                            long j4 = jM23531b;
                            float f8 = f5;
                            if (m9042e(arrayList4, intRef5, measureScope, f5, j3, placeableMo19637f0)) {
                                intRef = intRef5;
                            } else {
                                intRef = intRef5;
                                m9043f(arrayList, intRef4, measureScope, f7, arrayList4, arrayList2, intRef6, arrayList3, intRef3, intRef);
                            }
                            if (arrayList4.isEmpty()) {
                                intRef2 = intRef;
                            } else {
                                intRef2 = intRef;
                                intRef2.f175967b += measureScope.mo4391b1(f8);
                            }
                            ArrayList arrayList5 = arrayList4;
                            arrayList5.add(placeableMo19637f0);
                            intRef2.f175967b += placeableMo19637f0.getWidth();
                            intRef6.f175967b = Math.max(intRef6.f175967b, placeableMo19637f0.getHeight());
                            i5 = i6 + 1;
                            f5 = f8;
                            intRef5 = intRef2;
                            intRef6 = intRef6;
                            size = i7;
                            f6 = f7;
                            arrayList2 = arrayList2;
                            arrayList4 = arrayList5;
                            jM23531b = j4;
                        }
                        ArrayList arrayList6 = arrayList4;
                        ArrayList arrayList7 = arrayList2;
                        Ref.IntRef intRef7 = intRef6;
                        Ref.IntRef intRef8 = intRef5;
                        if (arrayList6.isEmpty()) {
                            alertDialogKt$AlertDialogFlowRow$1$1 = this;
                        } else {
                            alertDialogKt$AlertDialogFlowRow$1$1 = this;
                            m9043f(arrayList, intRef4, measureScope, f4, arrayList6, arrayList7, intRef7, arrayList3, intRef3, intRef8);
                        }
                        final int iM23518l = Constraints.m23518l(j3) != Integer.MAX_VALUE ? Constraints.m23518l(j3) : Math.max(intRef3.f175967b, Constraints.m23520n(j3));
                        int iMax = Math.max(intRef4.f175967b, Constraints.m23519m(j3));
                        final float f9 = f3;
                        return AbstractC1627e.m19872b(measureScope, iM23518l, iMax, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogFlowRow$1$1.2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9044b(Placeable.PlacementScope placementScope) {
                                List list2 = arrayList;
                                MeasureScope measureScope2 = measureScope;
                                float f10 = f9;
                                int i8 = iM23518l;
                                List list3 = arrayList3;
                                int size2 = list2.size();
                                for (int i9 = 0; i9 < size2; i9++) {
                                    List list4 = (List) list2.get(i9);
                                    int size3 = list4.size();
                                    int[] iArr = new int[size3];
                                    int i10 = 0;
                                    while (i10 < size3) {
                                        iArr[i10] = ((Placeable) list4.get(i10)).getWidth() + (i10 < CollectionsKt.m151044p(list4) ? measureScope2.mo4391b1(f10) : 0);
                                        i10++;
                                    }
                                    Arrangement.Vertical verticalM5020a = Arrangement.f7231a.m5020a();
                                    int[] iArr2 = new int[size3];
                                    for (int i11 = 0; i11 < size3; i11++) {
                                        iArr2[i11] = 0;
                                    }
                                    verticalM5020a.mo5044c(measureScope2, i8, iArr, iArr2);
                                    int size4 = list4.size();
                                    for (int i12 = 0; i12 < size4; i12++) {
                                        Placeable.PlacementScope.m19798i(placementScope, (Placeable) list4.get(i12), iArr2[i12], ((Number) list3.get(i9)).intValue(), 0.0f, 4, null);
                                    }
                                }
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m9044b((Placeable.PlacementScope) obj);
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
                composerMo14944y.mo14902E(objMo14909L);
            }
            MeasurePolicy measurePolicy = (MeasurePolicy) objMo14909L;
            int i5 = (i4 >> 6) & 14;
            Modifier.Companion companion = Modifier.INSTANCE;
            int iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d = composerMo14944y.mo14923d();
            Modifier modifierM16934e = ComposedModifierKt.m16934e(composerMo14944y, companion);
            ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
            Function0 function0M19969a = companion2.m19969a();
            int i6 = ((i5 << 6) & 896) | 6;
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
            function2.invoke(composerMo14944y, Integer.valueOf((i6 >> 6) & 14));
            composerMo14944y.mo14926g();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        ScopeUpdateScope scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogFlowRow$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m9045b(Composer composer2, int i7) {
                    AlertDialogKt.m9030c(f3, f4, function2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1));
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m9045b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }
}
