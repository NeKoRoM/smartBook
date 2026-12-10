package androidx.compose.material3;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.foundation.layout.WindowInsetsKt;
import androidx.compose.foundation.layout.WindowInsetsPaddingKt;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.p005ui.Alignment;
import androidx.compose.p005ui.ComposedModifierKt;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.draw.ClipKt;
import androidx.compose.p005ui.layout.MeasurePolicy;
import androidx.compose.p005ui.node.ComposeUiNode;
import androidx.compose.p005ui.text.TextStyle;
import androidx.compose.p005ui.unit.C1840Dp;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.Updater;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m150671d2 = {"", "f", "(Landroidx/compose/runtime/Composer;I)V"}, m150672k = 3, m150673mv = {1, 8, 0})
@SourceDebugExtension
final class AppBarKt$TwoRowsTopAppBar$6 extends Lambda implements Function2<Composer, Integer, Unit> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ WindowInsets f16114g;

    /* JADX INFO: renamed from: h */
    final /* synthetic */ float f16115h;

    /* JADX INFO: renamed from: i */
    final /* synthetic */ TopAppBarColors f16116i;

    /* JADX INFO: renamed from: j */
    final /* synthetic */ Function2 f16117j;

    /* JADX INFO: renamed from: k */
    final /* synthetic */ TextStyle f16118k;

    /* JADX INFO: renamed from: l */
    final /* synthetic */ float f16119l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ boolean f16120m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ Function2 f16121n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ Function2 f16122o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ float f16123p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ TopAppBarScrollBehavior f16124q;

    /* JADX INFO: renamed from: r */
    final /* synthetic */ Function2 f16125r;

    /* JADX INFO: renamed from: s */
    final /* synthetic */ TextStyle f16126s;

    /* JADX INFO: renamed from: t */
    final /* synthetic */ float f16127t;

    /* JADX INFO: renamed from: u */
    final /* synthetic */ Ref.IntRef f16128u;

    /* JADX INFO: renamed from: v */
    final /* synthetic */ boolean f16129v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AppBarKt$TwoRowsTopAppBar$6(WindowInsets windowInsets, float f3, TopAppBarColors topAppBarColors, Function2 function2, TextStyle textStyle, float f4, boolean z2, Function2 function3, Function2 function4, float f5, TopAppBarScrollBehavior topAppBarScrollBehavior, Function2 function5, TextStyle textStyle2, float f6, Ref.IntRef intRef, boolean z3) {
        super(2);
        this.f16114g = windowInsets;
        this.f16115h = f3;
        this.f16116i = topAppBarColors;
        this.f16117j = function2;
        this.f16118k = textStyle;
        this.f16119l = f4;
        this.f16120m = z2;
        this.f16121n = function3;
        this.f16122o = function4;
        this.f16123p = f5;
        this.f16124q = topAppBarScrollBehavior;
        this.f16125r = function5;
        this.f16126s = textStyle2;
        this.f16127t = f6;
        this.f16128u = intRef;
        this.f16129v = z3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static final float m10833g() {
        return 0.0f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static final float m10834i(TopAppBarScrollBehavior topAppBarScrollBehavior) {
        TopAppBarState state;
        if (topAppBarScrollBehavior == null || (state = topAppBarScrollBehavior.getState()) == null) {
            return 0.0f;
        }
        return state.m13435c();
    }

    /* JADX INFO: renamed from: f */
    public final void m10835f(Composer composer, int i3) {
        if ((i3 & 3) == 2 && composer.mo14921b()) {
            composer.mo14930k();
            return;
        }
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-1350062619, i3, -1, "androidx.compose.material3.TwoRowsTopAppBar.<anonymous> (AppBar.kt:2043)");
        }
        WindowInsets windowInsets = this.f16114g;
        float f3 = this.f16115h;
        TopAppBarColors topAppBarColors = this.f16116i;
        Function2 function2 = this.f16117j;
        TextStyle textStyle = this.f16118k;
        float f4 = this.f16119l;
        boolean z2 = this.f16120m;
        Function2 function3 = this.f16121n;
        Function2 function4 = this.f16122o;
        float f5 = this.f16123p;
        final TopAppBarScrollBehavior topAppBarScrollBehavior = this.f16124q;
        Function2 function5 = this.f16125r;
        TextStyle textStyle2 = this.f16126s;
        float f6 = this.f16127t;
        Ref.IntRef intRef = this.f16128u;
        boolean z3 = this.f16129v;
        Modifier.Companion companion = Modifier.INSTANCE;
        Arrangement arrangement = Arrangement.f7231a;
        MeasurePolicy measurePolicyM5098a = ColumnKt.m5098a(arrangement.m5027h(), Alignment.INSTANCE.m16919k(), composer, 0);
        int iM14891a = ComposablesKt.m14891a(composer, 0);
        CompositionLocalMap compositionLocalMapMo14923d = composer.mo14923d();
        Modifier modifierM16934e = ComposedModifierKt.m16934e(composer, companion);
        ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
        Function0 function0M19969a = companion2.m19969a();
        if (!(composer.getApplier() instanceof Applier)) {
            ComposablesKt.m14893c();
        }
        composer.mo14928i();
        if (composer.getInserting()) {
            composer.mo14915R(function0M19969a);
        } else {
            composer.mo14924e();
        }
        Composer composerM15873a = Updater.m15873a(composer);
        Updater.m15877e(composerM15873a, measurePolicyM5098a, companion2.m19971c());
        Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion2.m19973e());
        Function2 function2M19970b = companion2.m19970b();
        if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
        }
        Updater.m15877e(composerM15873a, modifierM16934e, companion2.m19972d());
        ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.f7322a;
        AppBarKt.m10792q(SizeKt.m5465k(ClipKt.m17132b(WindowInsetsPaddingKt.m5579d(companion, windowInsets)), 0.0f, f3, 1, null), new ScrolledOffset() { // from class: androidx.compose.material3.b
            @Override // androidx.compose.material3.ScrolledOffset
            /* JADX INFO: renamed from: a */
            public final float mo12550a() {
                return AppBarKt$TwoRowsTopAppBar$6.m10833g();
            }
        }, topAppBarColors.getNavigationIconContentColor(), topAppBarColors.getTitleContentColor(), topAppBarColors.getActionIconContentColor(), function2, textStyle, f4, arrangement.m5021b(), arrangement.m5026g(), 0, z2, function3, function4, composer, 905969712, 3078);
        Modifier modifierM5465k = SizeKt.m5465k(ClipKt.m17132b(WindowInsetsPaddingKt.m5579d(companion, WindowInsetsKt.m5558h(windowInsets, WindowInsetsSides.INSTANCE.m5643g()))), 0.0f, C1840Dp.m23553h(f5 - f3), 1, null);
        boolean zMo14935p = composer.mo14935p(topAppBarScrollBehavior);
        Object objMo14909L = composer.mo14909L();
        if (zMo14935p || objMo14909L == Composer.INSTANCE.m14946a()) {
            objMo14909L = new ScrolledOffset() { // from class: androidx.compose.material3.c
                @Override // androidx.compose.material3.ScrolledOffset
                /* JADX INFO: renamed from: a */
                public final float mo12550a() {
                    return AppBarKt$TwoRowsTopAppBar$6.m10834i(topAppBarScrollBehavior);
                }
            };
            composer.mo14902E(objMo14909L);
        }
        long navigationIconContentColor = topAppBarColors.getNavigationIconContentColor();
        long titleContentColor = topAppBarColors.getTitleContentColor();
        long actionIconContentColor = topAppBarColors.getActionIconContentColor();
        Arrangement.Vertical verticalM5020a = arrangement.m5020a();
        Arrangement.Horizontal horizontalM5026g = arrangement.m5026g();
        int i4 = intRef.f175967b;
        ComposableSingletons$AppBarKt composableSingletons$AppBarKt = ComposableSingletons$AppBarKt.f16979a;
        AppBarKt.m10792q(modifierM5465k, (ScrolledOffset) objMo14909L, navigationIconContentColor, titleContentColor, actionIconContentColor, function5, textStyle2, f6, verticalM5020a, horizontalM5026g, i4, z3, composableSingletons$AppBarKt.m11264i(), composableSingletons$AppBarKt.m11265j(), composer, 905969664, 3456);
        composer.mo14926g();
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        m10835f((Composer) obj, ((Number) obj2).intValue());
        return Unit.f175455a;
    }
}
