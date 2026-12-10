package androidx.compose.material3;

import androidx.compose.p005ui.platform.CompositionLocalsKt;
import androidx.compose.p005ui.unit.C1840Dp;
import androidx.compose.p005ui.unit.Density;
import androidx.compose.p005ui.unit.LayoutDirection;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.view.compose.PredictiveBackHandlerKt;
import com.json.InterfaceC13347c3;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\u001a0\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0017\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0002\b\u0005H\u0001¢\u0006\u0004\b\u0007\u0010\b\"\u001a\u0010\r\u001a\u00020\t8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0007\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u001a\u0010\u0010\u001a\u00020\t8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000e\u0010\n\u001a\u0004\b\u000f\u0010\f\"\u001a\u0010\u0013\u001a\u00020\t8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0011\u0010\n\u001a\u0004\b\u0012\u0010\f¨\u0006\u0014"}, m150671d2 = {"Landroidx/compose/material3/DrawerState;", "drawerState", "Lkotlin/Function1;", "Landroidx/compose/material3/DrawerPredictiveBackState;", "", "Landroidx/compose/runtime/Composable;", "content", "a", "(Landroidx/compose/material3/DrawerState;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/ui/unit/Dp;", "F", "getPredictiveBackDrawerMaxScaleXDistanceGrow", "()F", "PredictiveBackDrawerMaxScaleXDistanceGrow", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "getPredictiveBackDrawerMaxScaleXDistanceShrink", "PredictiveBackDrawerMaxScaleXDistanceShrink", "c", "getPredictiveBackDrawerMaxScaleYDistance", "PredictiveBackDrawerMaxScaleYDistance", "material3_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class NavigationDrawer_androidKt {

    /* JADX INFO: renamed from: a */
    private static final float f18979a = C1840Dp.m23553h(12);

    /* JADX INFO: renamed from: b */
    private static final float f18980b = C1840Dp.m23553h(24);

    /* JADX INFO: renamed from: c */
    private static final float f18981c = C1840Dp.m23553h(48);

    /* JADX INFO: renamed from: a */
    public static final void m12255a(final DrawerState drawerState, Function3 function3, Composer composer, final int i3) {
        int i4;
        int i5;
        DrawerPredictiveBackState drawerPredictiveBackState;
        final Function3 function4;
        Composer composerMo14944y = composer.mo14944y(1444817207);
        if ((i3 & 6) == 0) {
            i4 = (composerMo14944y.mo14935p(drawerState) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= composerMo14944y.mo14911N(function3) ? 32 : 16;
        }
        int i6 = i4;
        if ((i6 & 19) == 18 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
            function4 = function3;
        } else {
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(1444817207, i6, -1, "androidx.compose.material3.DrawerPredictiveBackHandler (NavigationDrawer.android.kt:44)");
            }
            Object objMo14909L = composerMo14944y.mo14909L();
            Composer.Companion companion = Composer.INSTANCE;
            if (objMo14909L == companion.m14946a()) {
                objMo14909L = new DrawerPredictiveBackState();
                composerMo14944y.mo14902E(objMo14909L);
            }
            DrawerPredictiveBackState drawerPredictiveBackState2 = (DrawerPredictiveBackState) objMo14909L;
            Object objMo14909L2 = composerMo14944y.mo14909L();
            if (objMo14909L2 == companion.m14946a()) {
                CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composerMo14944y));
                composerMo14944y.mo14902E(compositionScopedCoroutineScopeCanceller);
                objMo14909L2 = compositionScopedCoroutineScopeCanceller;
            }
            CoroutineScope coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objMo14909L2).getCoroutineScope();
            boolean z2 = composerMo14944y.mo14900C(CompositionLocalsKt.m21165k()) == LayoutDirection.Rtl;
            Ref.FloatRef floatRef = new Ref.FloatRef();
            Ref.FloatRef floatRef2 = new Ref.FloatRef();
            Ref.FloatRef floatRef3 = new Ref.FloatRef();
            Density density = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
            floatRef.f175966b = density.mo4383D1(f18979a);
            floatRef2.f175966b = density.mo4383D1(f18980b);
            floatRef3.f175966b = density.mo4383D1(f18981c);
            boolean zM11671j = drawerState.m11671j();
            int i7 = i6 & 14;
            boolean zMo14938s = composerMo14944y.mo14938s(z2) | composerMo14944y.mo14939t(floatRef.f175966b) | composerMo14944y.mo14939t(floatRef2.f175966b) | composerMo14944y.mo14939t(floatRef3.f175966b) | composerMo14944y.mo14911N(coroutineScope) | (i7 == 4);
            Object objMo14909L3 = composerMo14944y.mo14909L();
            if (zMo14938s || objMo14909L3 == companion.m14946a()) {
                i5 = 0;
                objMo14909L3 = new NavigationDrawer_androidKt$DrawerPredictiveBackHandler$2$1(drawerPredictiveBackState2, coroutineScope, drawerState, z2, floatRef, floatRef2, floatRef3, null);
                composerMo14944y.mo14902E(objMo14909L3);
            } else {
                i5 = 0;
            }
            PredictiveBackHandlerKt.m379a(zM11671j, (Function2) objMo14909L3, composerMo14944y, i5, i5);
            Boolean boolValueOf = Boolean.valueOf(drawerState.m11670i());
            boolean z3 = i7 == 4;
            Object objMo14909L4 = composerMo14944y.mo14909L();
            if (z3 || objMo14909L4 == companion.m14946a()) {
                drawerPredictiveBackState = drawerPredictiveBackState2;
                objMo14909L4 = new NavigationDrawer_androidKt$DrawerPredictiveBackHandler$3$1(drawerState, drawerPredictiveBackState, null);
                composerMo14944y.mo14902E(objMo14909L4);
            } else {
                drawerPredictiveBackState = drawerPredictiveBackState2;
            }
            EffectsKt.m15220e(boolValueOf, (Function2) objMo14909L4, composerMo14944y, i5);
            function4 = function3;
            function4.invoke(drawerPredictiveBackState, composerMo14944y, Integer.valueOf((i6 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6));
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        ScopeUpdateScope scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.NavigationDrawer_androidKt$DrawerPredictiveBackHandler$4
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m12259b(Composer composer2, int i8) {
                    NavigationDrawer_androidKt.m12255a(drawerState, function4, composer2, RecomposeScopeImplKt.m15433a(i3 | 1));
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m12259b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }
}
