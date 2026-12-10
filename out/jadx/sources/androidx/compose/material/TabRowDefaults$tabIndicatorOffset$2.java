package androidx.compose.material;

import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.p005ui.Alignment;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.unit.C1840Dp;
import androidx.compose.p005ui.unit.Density;
import androidx.compose.p005ui.unit.IntOffset;
import androidx.compose.p005ui.unit.IntOffsetKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.State;
import com.json.mediationsdk.utils.IronSourceConstants;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000*\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m150671d2 = {"Landroidx/compose/ui/Modifier;", "c", "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/Modifier;"}, m150672k = 3, m150673mv = {1, 8, 0})
@SourceDebugExtension
final class TabRowDefaults$tabIndicatorOffset$2 extends Lambda implements Function3<Modifier, Composer, Integer, Modifier> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ TabPosition f14863g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TabRowDefaults$tabIndicatorOffset$2(TabPosition tabPosition) {
        super(3);
        this.f14863g = tabPosition;
    }

    /* JADX INFO: renamed from: f */
    private static final float m10342f(State state) {
        return ((C1840Dp) state.getValue()).getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static final float m10343g(State state) {
        return ((C1840Dp) state.getValue()).getValue();
    }

    /* JADX INFO: renamed from: c */
    public final Modifier m10344c(Modifier modifier, Composer composer, int i3) {
        composer.mo14936q(-398757863);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-398757863, i3, -1, "androidx.compose.material.TabRowDefaults.tabIndicatorOffset.<anonymous> (TabRow.kt:413)");
        }
        State stateM3211c = AnimateAsStateKt.m3211c(this.f14863g.getWidth(), AnimationSpecKt.m3258n(IronSourceConstants.INTERSTITIAL_DAILY_CAPPED, 0, EasingKt.m3362d(), 2, null), null, null, composer, 0, 12);
        final State stateM3211c2 = AnimateAsStateKt.m3211c(this.f14863g.getLeft(), AnimationSpecKt.m3258n(IronSourceConstants.INTERSTITIAL_DAILY_CAPPED, 0, EasingKt.m3362d(), 2, null), null, null, composer, 0, 12);
        Modifier modifierM5452E = SizeKt.m5452E(SizeKt.m5462h(modifier, 0.0f, 1, null), Alignment.INSTANCE.m16912d(), false, 2, null);
        boolean zMo14935p = composer.mo14935p(stateM3211c2);
        Object objMo14909L = composer.mo14909L();
        if (zMo14935p || objMo14909L == Composer.INSTANCE.m14946a()) {
            objMo14909L = new Function1<Density, IntOffset>() { // from class: androidx.compose.material.TabRowDefaults$tabIndicatorOffset$2$1$1
                {
                    super(1);
                }

                /* JADX INFO: renamed from: b */
                public final long m10345b(Density density) {
                    return IntOffsetKt.m23610a(density.mo4391b1(TabRowDefaults$tabIndicatorOffset$2.m10343g(stateM3211c2)), 0);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    return IntOffset.m23595b(m10345b((Density) obj));
                }
            };
            composer.mo14902E(objMo14909L);
        }
        Modifier modifierM5479y = SizeKt.m5479y(OffsetKt.m5350a(modifierM5452E, (Function1) objMo14909L), m10342f(stateM3211c));
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        composer.mo14933n();
        return modifierM5479y;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return m10344c((Modifier) obj, (Composer) obj2, ((Number) obj3).intValue());
    }
}
