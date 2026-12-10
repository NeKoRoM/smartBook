package androidx.compose.material;

import androidx.compose.foundation.layout.AbstractC0724e;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.p005ui.Alignment;
import androidx.compose.p005ui.ComposedModifierKt;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.layout.MeasurePolicy;
import androidx.compose.p005ui.node.ComposeUiNode;
import androidx.compose.p005ui.unit.C1840Dp;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.http2.Http2;
import okio.Segment;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0012\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JV\u0010\f\u001a\u00020\u00072\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0013\u0010\t\u001a\u000f\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0002\b\b2\u0011\u0010\n\u001a\r\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0002\b\b2\u0013\u0010\u000b\u001a\u000f\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0002\b\bH\u0007¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0011\u001a\u00020\u000e8\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0013\u001a\u00020\u000e8\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u0012\u0010\u0010R\u001a\u0010\u0015\u001a\u00020\u000e8\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u0014\u0010\u0010R\u001a\u0010\u0017\u001a\u00020\u000e8\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u0016\u0010\u0010R\u001a\u0010\u0019\u001a\u00020\u000e8\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u0018\u0010\u0010R\u001a\u0010\u001b\u001a\u00020\u000e8\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u001a\u0010\u0010R\u001a\u0010\u001d\u001a\u00020\u000e8\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u001c\u0010\u0010R\u001a\u0010\u001f\u001a\u00020\u000e8\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u001e\u0010\u0010\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006 "}, m150671d2 = {"Landroidx/compose/material/OneLine;", "", "<init>", "()V", "Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function0;", "", "Landroidx/compose/runtime/Composable;", "icon", "text", "trailing", "a", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/ui/unit/Dp;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "F", "MinHeight", "c", "MinHeightWithIcon", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "IconMinPaddedWidth", "e", "IconLeftPadding", "f", "IconVerticalPadding", "g", "ContentLeftPadding", "h", "ContentRightPadding", "i", "TrailingRightPadding", "material_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
final class OneLine {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private static final float IconLeftPadding;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private static final float ContentLeftPadding;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private static final float ContentRightPadding;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private static final float TrailingRightPadding;

    /* JADX INFO: renamed from: a */
    public static final OneLine f13612a = new OneLine();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private static final float MinHeight = C1840Dp.m23553h(48);

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private static final float MinHeightWithIcon = C1840Dp.m23553h(56);

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private static final float IconMinPaddedWidth = C1840Dp.m23553h(40);

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private static final float IconVerticalPadding = C1840Dp.m23553h(8);

    static {
        float f3 = 16;
        IconLeftPadding = C1840Dp.m23553h(f3);
        ContentLeftPadding = C1840Dp.m23553h(f3);
        ContentRightPadding = C1840Dp.m23553h(f3);
        TrailingRightPadding = C1840Dp.m23553h(f3);
    }

    private OneLine() {
    }

    /* JADX INFO: renamed from: a */
    public final void m9866a(Modifier modifier, final Function2 function2, final Function2 function3, final Function2 function4, Composer composer, final int i3, final int i4) {
        Modifier modifier2;
        int i5;
        Composer composerMo14944y = composer.mo14944y(-1884451315);
        int i6 = i4 & 1;
        if (i6 != 0) {
            i5 = i3 | 6;
            modifier2 = modifier;
        } else if ((i3 & 6) == 0) {
            modifier2 = modifier;
            i5 = (composerMo14944y.mo14935p(modifier2) ? 4 : 2) | i3;
        } else {
            modifier2 = modifier;
            i5 = i3;
        }
        if ((i4 & 2) != 0) {
            i5 |= 48;
        } else if ((i3 & 48) == 0) {
            i5 |= composerMo14944y.mo14911N(function2) ? 32 : 16;
        }
        if ((i4 & 4) != 0) {
            i5 |= 384;
        } else if ((i3 & 384) == 0) {
            i5 |= composerMo14944y.mo14911N(function3) ? 256 : 128;
        }
        if ((i4 & 8) != 0) {
            i5 |= 3072;
        } else if ((i3 & 3072) == 0) {
            i5 |= composerMo14944y.mo14911N(function4) ? C13781a.f101803n : 1024;
        }
        if ((i4 & 16) != 0) {
            i5 |= 24576;
        } else if ((i3 & 24576) == 0) {
            i5 |= composerMo14944y.mo14935p(this) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i5 & 9363) == 9362 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
        } else {
            if (i6 != 0) {
                modifier2 = Modifier.INSTANCE;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-1884451315, i5, -1, "androidx.compose.material.OneLine.ListItem (ListItem.kt:143)");
            }
            Modifier modifierM5465k = SizeKt.m5465k(modifier2, function2 == null ? MinHeight : MinHeightWithIcon, 0.0f, 2, null);
            Arrangement.Horizontal horizontalM5026g = Arrangement.f7231a.m5026g();
            Alignment.Companion companion = Alignment.INSTANCE;
            MeasurePolicy measurePolicyM5432b = RowKt.m5432b(horizontalM5026g, companion.m16920l(), composerMo14944y, 0);
            int iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d = composerMo14944y.mo14923d();
            Modifier modifierM16934e = ComposedModifierKt.m16934e(composerMo14944y, modifierM5465k);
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
            Updater.m15877e(composerM15873a, measurePolicyM5432b, companion2.m19971c());
            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion2.m19973e());
            Function2 function2M19970b = companion2.m19970b();
            if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            }
            Updater.m15877e(composerM15873a, modifierM16934e, companion2.m19972d());
            RowScopeInstance rowScopeInstance = RowScopeInstance.f7721a;
            if (function2 != null) {
                composerMo14944y.mo14936q(-1966471444);
                Modifier modifierMo5140b = rowScopeInstance.mo5140b(Modifier.INSTANCE, companion.m16917i());
                float f3 = IconLeftPadding;
                Modifier modifierM5448A = SizeKt.m5448A(modifierMo5140b, C1840Dp.m23553h(f3 + IconMinPaddedWidth), 0.0f, 2, null);
                float f4 = IconVerticalPadding;
                Modifier modifierM5395m = PaddingKt.m5395m(modifierM5448A, f3, f4, 0.0f, f4, 4, null);
                MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(companion.m16916h(), false);
                int iM14891a2 = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d2 = composerMo14944y.mo14923d();
                Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5395m);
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
                function2.invoke(composerMo14944y, Integer.valueOf((i5 >> 3) & 14));
                composerMo14944y.mo14926g();
                composerMo14944y.mo14933n();
            } else {
                composerMo14944y.mo14936q(-1965998632);
                composerMo14944y.mo14933n();
            }
            Modifier.Companion companion3 = Modifier.INSTANCE;
            Modifier modifierM5395m2 = PaddingKt.m5395m(rowScopeInstance.mo5140b(AbstractC0724e.m5683a(rowScopeInstance, companion3, 1.0f, false, 2, null), companion.m16917i()), ContentLeftPadding, 0.0f, ContentRightPadding, 0.0f, 10, null);
            MeasurePolicy measurePolicyM5080h2 = BoxKt.m5080h(companion.m16916h(), false);
            int iM14891a3 = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d3 = composerMo14944y.mo14923d();
            Modifier modifierM16934e3 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5395m2);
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
            BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.f7298a;
            function3.invoke(composerMo14944y, Integer.valueOf((i5 >> 6) & 14));
            composerMo14944y.mo14926g();
            if (function4 != null) {
                composerMo14944y.mo14936q(-1965684354);
                Modifier modifierM5395m3 = PaddingKt.m5395m(rowScopeInstance.mo5140b(companion3, companion.m16917i()), 0.0f, 0.0f, TrailingRightPadding, 0.0f, 11, null);
                MeasurePolicy measurePolicyM5080h3 = BoxKt.m5080h(companion.m16923o(), false);
                int iM14891a4 = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d4 = composerMo14944y.mo14923d();
                Modifier modifierM16934e4 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5395m3);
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
                function4.invoke(composerMo14944y, Integer.valueOf((i5 >> 9) & 14));
                composerMo14944y.mo14926g();
                composerMo14944y.mo14933n();
            } else {
                composerMo14944y.mo14936q(-1965474856);
                composerMo14944y.mo14933n();
            }
            composerMo14944y.mo14926g();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        final Modifier modifier3 = modifier2;
        ScopeUpdateScope scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.OneLine$ListItem$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m9867b(Composer composer2, int i7) {
                    this.f13621g.m9866a(modifier3, function2, function3, function4, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m9867b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }
}
