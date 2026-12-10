package com.kursx.smartbook.statistics;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.lazy.LazyListStateKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.TextKt;
import androidx.compose.p005ui.Alignment;
import androidx.compose.p005ui.ComposedModifierKt;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.graphics.ColorKt;
import androidx.compose.p005ui.layout.MeasurePolicy;
import androidx.compose.p005ui.node.ComposeUiNode;
import androidx.compose.p005ui.res.ColorResources_androidKt;
import androidx.compose.p005ui.res.PrimitiveResources_androidKt;
import androidx.compose.p005ui.res.StringResources_androidKt;
import androidx.compose.p005ui.text.font.FontWeight;
import androidx.compose.p005ui.text.style.TextAlign;
import androidx.compose.p005ui.unit.C1840Dp;
import androidx.compose.p005ui.unit.TextUnitKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.kursx.smartbook.p225ui.SpacersKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000\u0012\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u001d\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m150671d2 = {"", "Lcom/kursx/smartbook/statistics/UsersTopViewState;", "state", "", "c", "(Ljava/util/List;Landroidx/compose/runtime/Composer;I)V", "statistics_release"}, m150672k = 2, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class UsersTopViewKt {
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final void m109222c(final List list, Composer composer, final int i3) {
        int i4;
        Composer composer2;
        Composer composerMo14944y = composer.mo14944y(-760834579);
        if ((i3 & 6) == 0) {
            i4 = (composerMo14944y.mo14911N(list) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i4 & 3) == 2 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
            composer2 = composerMo14944y;
        } else {
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-760834579, i4, -1, "com.kursx.smartbook.statistics.UsersTopView (UsersTopView.kt:59)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM5391i = PaddingKt.m5391i(BorderKt.m3908f(SizeKt.m5462h(companion, 0.0f, 1, null), C1840Dp.m23553h(1), ColorResources_androidKt.m21586a(com.kursx.smartbook.res.R.color.f114210v, composerMo14944y, 0), RoundedCornerShapeKt.m6878c(C1840Dp.m23553h(8))), C1840Dp.m23553h(16));
            MeasurePolicy measurePolicyM5098a = ColumnKt.m5098a(Arrangement.f7231a.m5027h(), Alignment.INSTANCE.m16915g(), composerMo14944y, 48);
            int iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d = composerMo14944y.mo14923d();
            Modifier modifierM16934e = ComposedModifierKt.m16934e(composerMo14944y, modifierM5391i);
            ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
            Function0 function0M19969a = companion2.m19969a();
            if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                ComposablesKt.m14893c();
            }
            composerMo14944y.mo14928i();
            if (composerMo14944y.mo14943x()) {
                composerMo14944y.mo14915R(function0M19969a);
            } else {
                composerMo14944y.mo14924e();
            }
            Composer composerM15873a = Updater.m15873a(composerMo14944y);
            Updater.m15877e(composerM15873a, measurePolicyM5098a, companion2.m19971c());
            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion2.m19973e());
            Function2 function2M19970b = companion2.m19970b();
            if (composerM15873a.mo14943x() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            }
            Updater.m15877e(composerM15873a, modifierM16934e, companion2.m19972d());
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.f7322a;
            LazyListState lazyListStateM5895c = LazyListStateKt.m5895c(list.size() - 1, 0, composerMo14944y, 0, 2);
            composerMo14944y.mo14936q(492216532);
            boolean zMo14911N = composerMo14944y.mo14911N(list);
            Object objMo14909L = composerMo14944y.mo14909L();
            if (zMo14911N || objMo14909L == Composer.INSTANCE.m14946a()) {
                objMo14909L = new Function1() { // from class: com.kursx.smartbook.statistics.w
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return UsersTopViewKt.m109223d(list, (LazyListScope) obj);
                    }
                };
                composerMo14944y.mo14902E(objMo14909L);
            }
            composerMo14944y.mo14933n();
            LazyDslKt.m5704d(null, lazyListStateM5895c, null, false, null, null, null, false, (Function1) objMo14909L, composerMo14944y, 0, 253);
            SpacersKt.m111133e(16, composerMo14944y, 6);
            BoxKt.m5073a(BackgroundKt.m3852b(SizeKt.m5463i(SizeKt.m5462h(companion, 0.0f, 1, null), C1840Dp.m23553h((float) 0.5d)), ColorResources_androidKt.m21586a(com.kursx.smartbook.res.R.color.f114210v, composerMo14944y, 0), null, 2, null), composerMo14944y, 0);
            SpacersKt.m111133e(8, composerMo14944y, 6);
            composer2 = composerMo14944y;
            TextKt.m10467c(StringResources_androidKt.m21601a(com.kursx.smartbook.shared.R.string.f117732d8, composerMo14944y, 0), null, ColorResources_androidKt.m21586a(com.kursx.smartbook.res.R.color.f114182G, composerMo14944y, 0), 0L, null, null, null, 0L, null, TextAlign.m23414h(TextAlign.INSTANCE.m23421a()), 0L, 0, false, 0, 0, null, null, composer2, 0, 0, 130554);
            composer2.mo14926g();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        ScopeUpdateScope scopeUpdateScopeMo14898A = composer2.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.statistics.x
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return UsersTopViewKt.m109224e(list, i3, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final Unit m109223d(final List list, LazyListScope LazyRow) {
        Intrinsics.m151744j(LazyRow, "$this$LazyRow");
        final C15716x94afc31 c15716x94afc31 = new Function1() { // from class: com.kursx.smartbook.statistics.UsersTopViewKt$UsersTopView$lambda$5$lambda$4$lambda$3$$inlined$items$default$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Void invoke(Object obj) {
                return null;
            }
        };
        LazyRow.mo5750c(list.size(), null, new Function1<Integer, Object>() { // from class: com.kursx.smartbook.statistics.UsersTopViewKt$UsersTopView$lambda$5$lambda$4$lambda$3$$inlined$items$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final Object m109228b(int i3) {
                return c15716x94afc31.invoke(list.get(i3));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return m109228b(((Number) obj).intValue());
            }
        }, ComposableLambdaKt.m16514c(-632812321, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.kursx.smartbook.statistics.UsersTopViewKt$UsersTopView$lambda$5$lambda$4$lambda$3$$inlined$items$default$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(4);
            }

            /* JADX INFO: renamed from: b */
            public final void m109229b(LazyItemScope lazyItemScope, int i3, Composer composer, int i4) {
                int i5;
                if ((i4 & 6) == 0) {
                    i5 = i4 | (composer.mo14935p(lazyItemScope) ? 4 : 2);
                } else {
                    i5 = i4;
                }
                if ((i4 & 48) == 0) {
                    i5 |= composer.mo14940u(i3) ? 32 : 16;
                }
                if ((i5 & 147) == 146 && composer.mo14921b()) {
                    composer.mo14930k();
                    return;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-632812321, i5, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:152)");
                }
                UsersTopViewState usersTopViewState = (UsersTopViewState) list.get(i3);
                composer.mo14936q(-1638130721);
                Modifier.Companion companion = Modifier.INSTANCE;
                Modifier modifierM5393k = PaddingKt.m5393k(companion, C1840Dp.m23553h(4), 0.0f, 2, null);
                Alignment.Companion companion2 = Alignment.INSTANCE;
                MeasurePolicy measurePolicyM5098a = ColumnKt.m5098a(Arrangement.f7231a.m5027h(), companion2.m16915g(), composer, 48);
                int iM14891a = ComposablesKt.m14891a(composer, 0);
                CompositionLocalMap compositionLocalMapMo14923d = composer.mo14923d();
                Modifier modifierM16934e = ComposedModifierKt.m16934e(composer, modifierM5393k);
                ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
                Function0 function0M19969a = companion3.m19969a();
                if (!(composer.mo14945z() instanceof Applier)) {
                    ComposablesKt.m14893c();
                }
                composer.mo14928i();
                if (composer.mo14943x()) {
                    composer.mo14915R(function0M19969a);
                } else {
                    composer.mo14924e();
                }
                Composer composerM15873a = Updater.m15873a(composer);
                Updater.m15877e(composerM15873a, measurePolicyM5098a, companion3.m19971c());
                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion3.m19973e());
                Function2 function2M19970b = companion3.m19970b();
                if (composerM15873a.mo14943x() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                }
                Updater.m15877e(composerM15873a, modifierM16934e, companion3.m19972d());
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.f7322a;
                TextKt.m10467c(usersTopViewState.getDate(), null, ColorResources_androidKt.m21586a(com.kursx.smartbook.res.R.color.f114208t, composer, 0), TextUnitKt.m23666e(PrimitiveResources_androidKt.m21597a(com.kursx.smartbook.res.R.dimen.f114219e, composer, 0)), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 0, 0, 131058);
                SpacersKt.m111133e(4, composer, 6);
                Alignment alignmentM16913e = companion2.m16913e();
                float f3 = 8;
                Modifier modifierM3908f = BorderKt.m3908f(BackgroundKt.m3851a(SizeKt.m5474t(companion, C1840Dp.m23553h(32)), ColorResources_androidKt.m21586a(com.kursx.smartbook.res.R.color.f114183H, composer, 0), RoundedCornerShapeKt.m6878c(C1840Dp.m23553h(f3))), C1840Dp.m23553h(1), ColorKt.m17850d(4285577727L), RoundedCornerShapeKt.m6878c(C1840Dp.m23553h(f3)));
                MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(alignmentM16913e, false);
                int iM14891a2 = ComposablesKt.m14891a(composer, 0);
                CompositionLocalMap compositionLocalMapMo14923d2 = composer.mo14923d();
                Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composer, modifierM3908f);
                Function0 function0M19969a2 = companion3.m19969a();
                if (!(composer.mo14945z() instanceof Applier)) {
                    ComposablesKt.m14893c();
                }
                composer.mo14928i();
                if (composer.mo14943x()) {
                    composer.mo14915R(function0M19969a2);
                } else {
                    composer.mo14924e();
                }
                Composer composerM15873a2 = Updater.m15873a(composer);
                Updater.m15877e(composerM15873a2, measurePolicyM5080h, companion3.m19971c());
                Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion3.m19973e());
                Function2 function2M19970b2 = companion3.m19970b();
                if (composerM15873a2.mo14943x() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                    composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                    composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                }
                Updater.m15877e(composerM15873a2, modifierM16934e2, companion3.m19972d());
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                TextKt.m10467c(usersTopViewState.getTop(), null, ColorResources_androidKt.m21586a(com.kursx.smartbook.res.R.color.f114188M, composer, 0), TextUnitKt.m23666e(PrimitiveResources_androidKt.m21597a(com.kursx.smartbook.res.R.dimen.f114217c, composer, 0)), null, FontWeight.INSTANCE.m22882a(), null, 0L, null, TextAlign.m23414h(TextAlign.INSTANCE.m23421a()), 0L, 0, false, 0, 0, null, null, composer, 196608, 0, 130514);
                composer.mo14926g();
                composer.mo14926g();
                composer.mo14933n();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
            }

            @Override // kotlin.jvm.functions.Function4
            /* JADX INFO: renamed from: z */
            public /* bridge */ /* synthetic */ Object mo2346z(Object obj, Object obj2, Object obj3, Object obj4) {
                m109229b((LazyItemScope) obj, ((Number) obj2).intValue(), (Composer) obj3, ((Number) obj4).intValue());
                return Unit.f175455a;
            }
        }));
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static final Unit m109224e(List list, int i3, Composer composer, int i4) {
        m109222c(list, composer, RecomposeScopeImplKt.m15433a(i3 | 1));
        return Unit.f175455a;
    }
}
