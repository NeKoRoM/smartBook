package androidx.compose.material3;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.foundation.layout.WindowInsetsPaddingKt;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.draw.ClipKt;
import androidx.compose.p005ui.text.TextStyle;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m150671d2 = {"", "c", "(Landroidx/compose/runtime/Composer;I)V"}, m150672k = 3, m150673mv = {1, 8, 0})
@SourceDebugExtension
final class AppBarKt$SingleRowTopAppBar$3 extends Lambda implements Function2<Composer, Integer, Unit> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ WindowInsets f16034g;

    /* JADX INFO: renamed from: h */
    final /* synthetic */ float f16035h;

    /* JADX INFO: renamed from: i */
    final /* synthetic */ TopAppBarScrollBehavior f16036i;

    /* JADX INFO: renamed from: j */
    final /* synthetic */ TopAppBarColors f16037j;

    /* JADX INFO: renamed from: k */
    final /* synthetic */ Function2 f16038k;

    /* JADX INFO: renamed from: l */
    final /* synthetic */ TextStyle f16039l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ boolean f16040m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ Function2 f16041n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ Function2 f16042o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AppBarKt$SingleRowTopAppBar$3(WindowInsets windowInsets, float f3, TopAppBarScrollBehavior topAppBarScrollBehavior, TopAppBarColors topAppBarColors, Function2 function2, TextStyle textStyle, boolean z2, Function2 function3, Function2 function4) {
        super(2);
        this.f16034g = windowInsets;
        this.f16035h = f3;
        this.f16036i = topAppBarScrollBehavior;
        this.f16037j = topAppBarColors;
        this.f16038k = function2;
        this.f16039l = textStyle;
        this.f16040m = z2;
        this.f16041n = function3;
        this.f16042o = function4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static final float m10819f(TopAppBarScrollBehavior topAppBarScrollBehavior) {
        TopAppBarState state;
        if (topAppBarScrollBehavior == null || (state = topAppBarScrollBehavior.getState()) == null) {
            return 0.0f;
        }
        return state.m13435c();
    }

    /* JADX INFO: renamed from: c */
    public final void m10820c(Composer composer, int i3) {
        if ((i3 & 3) == 2 && composer.mo14921b()) {
            composer.mo14930k();
            return;
        }
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-1943739546, i3, -1, "androidx.compose.material3.SingleRowTopAppBar.<anonymous> (AppBar.kt:1927)");
        }
        Modifier modifierM5465k = SizeKt.m5465k(ClipKt.m17132b(WindowInsetsPaddingKt.m5579d(Modifier.INSTANCE, this.f16034g)), 0.0f, this.f16035h, 1, null);
        boolean zMo14935p = composer.mo14935p(this.f16036i);
        final TopAppBarScrollBehavior topAppBarScrollBehavior = this.f16036i;
        Object objMo14909L = composer.mo14909L();
        if (zMo14935p || objMo14909L == Composer.INSTANCE.m14946a()) {
            objMo14909L = new ScrolledOffset() { // from class: androidx.compose.material3.a
                @Override // androidx.compose.material3.ScrolledOffset
                /* JADX INFO: renamed from: a */
                public final float mo12550a() {
                    return AppBarKt$SingleRowTopAppBar$3.m10819f(topAppBarScrollBehavior);
                }
            };
            composer.mo14902E(objMo14909L);
        }
        ScrolledOffset scrolledOffset = (ScrolledOffset) objMo14909L;
        long navigationIconContentColor = this.f16037j.getNavigationIconContentColor();
        long titleContentColor = this.f16037j.getTitleContentColor();
        long actionIconContentColor = this.f16037j.getActionIconContentColor();
        Function2 function2 = this.f16038k;
        TextStyle textStyle = this.f16039l;
        Arrangement arrangement = Arrangement.f7231a;
        AppBarKt.m10792q(modifierM5465k, scrolledOffset, navigationIconContentColor, titleContentColor, actionIconContentColor, function2, textStyle, 1.0f, arrangement.m5021b(), this.f16040m ? arrangement.m5021b() : arrangement.m5026g(), 0, false, this.f16041n, this.f16042o, composer, 113246208, 3126);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        m10820c((Composer) obj, ((Number) obj2).intValue());
        return Unit.f175455a;
    }
}
