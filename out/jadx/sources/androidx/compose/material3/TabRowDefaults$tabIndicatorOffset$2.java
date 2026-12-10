package androidx.compose.material3;

import androidx.compose.animation.core.AnimateAsStateKt;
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
    final /* synthetic */ TabPosition f20920g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TabRowDefaults$tabIndicatorOffset$2(TabPosition tabPosition) {
        super(3);
        this.f20920g = tabPosition;
    }

    /* JADX INFO: renamed from: f */
    private static final float m13046f(State state) {
        return ((C1840Dp) state.getValue()).getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static final float m13047g(State state) {
        return ((C1840Dp) state.getValue()).getValue();
    }

    /* JADX INFO: renamed from: c */
    public final Modifier m13048c(Modifier modifier, Composer composer, int i3) {
        composer.mo14936q(-1541271084);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-1541271084, i3, -1, "androidx.compose.material3.TabRowDefaults.tabIndicatorOffset.<anonymous> (TabRow.kt:1265)");
        }
        State stateM3211c = AnimateAsStateKt.m3211c(this.f20920g.getWidth(), TabRowKt.f20924c, null, null, composer, 0, 12);
        final State stateM3211c2 = AnimateAsStateKt.m3211c(this.f20920g.getLeft(), TabRowKt.f20924c, null, null, composer, 0, 12);
        Modifier modifierM5452E = SizeKt.m5452E(SizeKt.m5462h(modifier, 0.0f, 1, null), Alignment.INSTANCE.m16912d(), false, 2, null);
        boolean zMo14935p = composer.mo14935p(stateM3211c2);
        Object objMo14909L = composer.mo14909L();
        if (zMo14935p || objMo14909L == Composer.INSTANCE.m14946a()) {
            objMo14909L = new Function1<Density, IntOffset>() { // from class: androidx.compose.material3.TabRowDefaults$tabIndicatorOffset$2$1$1
                {
                    super(1);
                }

                /* JADX INFO: renamed from: b */
                public final long m13049b(Density density) {
                    return IntOffsetKt.m23610a(density.mo4391b1(TabRowDefaults$tabIndicatorOffset$2.m13047g(stateM3211c2)), 0);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    return IntOffset.m23595b(m13049b((Density) obj));
                }
            };
            composer.mo14902E(objMo14909L);
        }
        Modifier modifierM5479y = SizeKt.m5479y(OffsetKt.m5350a(modifierM5452E, (Function1) objMo14909L), m13046f(stateM3211c));
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        composer.mo14933n();
        return modifierM5479y;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return m13048c((Modifier) obj, (Composer) obj2, ((Number) obj3).intValue());
    }
}
