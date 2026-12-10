package androidx.compose.foundation.text.selection;

import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.geometry.Offset;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.State;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000*\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m150671d2 = {"Landroidx/compose/ui/Modifier;", "c", "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/Modifier;"}, m150672k = 3, m150673mv = {1, 8, 0})
@SourceDebugExtension
final class SelectionMagnifierKt$animatedSelectionMagnifier$1 extends Lambda implements Function3<Modifier, Composer, Integer, Modifier> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ Function0 f11730g;

    /* JADX INFO: renamed from: h */
    final /* synthetic */ Function1 f11731h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SelectionMagnifierKt$animatedSelectionMagnifier$1(Function0 function0, Function1 function1) {
        super(3);
        this.f11730g = function0;
        this.f11731h = function1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static final long m8780f(State state) {
        return ((Offset) state.getValue()).getPackedValue();
    }

    /* JADX INFO: renamed from: c */
    public final Modifier m8781c(Modifier modifier, Composer composer, int i3) {
        composer.mo14936q(759876635);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(759876635, i3, -1, "androidx.compose.foundation.text.selection.animatedSelectionMagnifier.<anonymous> (SelectionMagnifier.kt:65)");
        }
        final State stateM8775h = SelectionMagnifierKt.m8775h(this.f11730g, composer, 0);
        Function1 function1 = this.f11731h;
        boolean zMo14935p = composer.mo14935p(stateM8775h);
        Object objMo14909L = composer.mo14909L();
        if (zMo14935p || objMo14909L == Composer.INSTANCE.m14946a()) {
            objMo14909L = new Function0<Offset>() { // from class: androidx.compose.foundation.text.selection.SelectionMagnifierKt$animatedSelectionMagnifier$1$1$1
                {
                    super(0);
                }

                /* JADX INFO: renamed from: b */
                public final long m8782b() {
                    return SelectionMagnifierKt$animatedSelectionMagnifier$1.m8780f(stateM8775h);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Object invoke() {
                    return Offset.m17453d(m8782b());
                }
            };
            composer.mo14902E(objMo14909L);
        }
        Modifier modifier2 = (Modifier) function1.invoke((Function0) objMo14909L);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        composer.mo14933n();
        return modifier2;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return m8781c((Modifier) obj, (Composer) obj2, ((Number) obj3).intValue());
    }
}
