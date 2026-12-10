package com.kursx.smartbook.settings.translators.comparing;

import android.content.Context;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material.AppBarKt;
import androidx.compose.material.IconButtonKt;
import androidx.compose.material.IconKt;
import androidx.compose.material.ScaffoldKt;
import androidx.compose.material.TextKt;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.draw.DrawModifierKt;
import androidx.compose.p005ui.geometry.OffsetKt;
import androidx.compose.p005ui.geometry.Size;
import androidx.compose.p005ui.graphics.drawscope.DrawScope;
import androidx.compose.p005ui.graphics.vector.VectorPainter;
import androidx.compose.p005ui.graphics.vector.VectorPainterKt;
import androidx.compose.p005ui.res.ColorResources_androidKt;
import androidx.compose.p005ui.text.font.FontWeight;
import androidx.compose.p005ui.unit.C1840Dp;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.p504lifecycle.LifecycleOwnerKt;
import androidx.p507navigation.NavController;
import androidx.p507navigation.fragment.FragmentKt;
import com.kursx.smartbook.common.ContextExtensionsKt;
import com.kursx.smartbook.drawables.DrawableRes;
import com.kursx.smartbook.drawables.DrawableResKt;
import com.kursx.smartbook.p225ui.Colors;
import com.kursx.smartbook.p225ui.SmartBookThemeKt;
import com.kursx.smartbook.res.R;
import com.kursx.smartbook.settings.translators.comparing.view.ComparingKt;
import com.kursx.smartbook.strings.StringRes;
import com.kursx.smartbook.strings.StringResKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
final class ComparingFragment$onCreateView$1$1 implements Function2<Composer, Integer, Unit> {

    /* JADX INFO: renamed from: b */
    final /* synthetic */ ComparingFragment f116688b;

    ComparingFragment$onCreateView$1$1(ComparingFragment comparingFragment) {
        this.f116688b = comparingFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static final ComparingState m107809f(State state) {
        return (ComparingState) state.getValue();
    }

    /* JADX INFO: renamed from: c */
    public final void m107810c(Composer composer, int i3) {
        if ((i3 & 3) == 2 && composer.mo14921b()) {
            composer.mo14930k();
            return;
        }
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(1086864492, i3, -1, "com.kursx.smartbook.settings.translators.comparing.ComparingFragment.onCreateView.<anonymous>.<anonymous> (ComparingFragment.kt:73)");
        }
        final State stateM15819b = SnapshotStateKt.m15819b(this.f116688b.m107801a0().getTranslationsFlow(), null, composer, 0, 1);
        Context contextRequireContext = this.f116688b.requireContext();
        Intrinsics.m151743i(contextRequireContext, "requireContext(...)");
        boolean zM101029a = ContextExtensionsKt.m101029a(contextRequireContext);
        final ComparingFragment comparingFragment = this.f116688b;
        SmartBookThemeKt.m111124d(zM101029a, ComposableLambdaKt.m16516e(1051655911, true, new Function2<Composer, Integer, Unit>() { // from class: com.kursx.smartbook.settings.translators.comparing.ComparingFragment$onCreateView$1$1.1

            /* JADX INFO: renamed from: com.kursx.smartbook.settings.translators.comparing.ComparingFragment$onCreateView$1$1$1$1, reason: invalid class name */
            /* JADX INFO: loaded from: classes7.dex */
            @Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
            @SourceDebugExtension
            static final class AnonymousClass1 implements Function2<Composer, Integer, Unit> {

                /* JADX INFO: renamed from: b */
                final /* synthetic */ ComparingFragment f116691b;

                /* JADX INFO: renamed from: com.kursx.smartbook.settings.translators.comparing.ComparingFragment$onCreateView$1$1$1$1$3, reason: invalid class name */
                /* JADX INFO: loaded from: classes6.dex */
                @Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
                @SourceDebugExtension
                static final class AnonymousClass3 implements Function3<RowScope, Composer, Integer, Unit> {

                    /* JADX INFO: renamed from: b */
                    final /* synthetic */ ComparingFragment f116695b;

                    AnonymousClass3(ComparingFragment comparingFragment) {
                        this.f116695b = comparingFragment;
                    }

                    /* JADX INFO: renamed from: f */
                    private static final String m107818f(State state) {
                        return (String) state.getValue();
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    /* JADX INFO: renamed from: g */
                    public static final Unit m107819g(ComparingFragment comparingFragment) {
                        BuildersKt__Builders_commonKt.m158294d(LifecycleOwnerKt.m31350a(comparingFragment), null, null, new ComparingFragment$onCreateView$1$1$1$1$3$1$1$1(comparingFragment, null), 3, null);
                        return Unit.f175455a;
                    }

                    /* JADX INFO: renamed from: c */
                    public final void m107820c(RowScope TopAppBar, Composer composer, int i3) {
                        Intrinsics.m151744j(TopAppBar, "$this$TopAppBar");
                        if ((i3 & 17) == 16 && composer.mo14921b()) {
                            composer.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-2127472335, i3, -1, "com.kursx.smartbook.settings.translators.comparing.ComparingFragment.onCreateView.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ComparingFragment.kt:102)");
                        }
                        String upperCase = this.f116695b.m107806Z().mo104507a(m107818f(SnapshotStateKt.m15819b(this.f116695b.m107801a0().getLanguage(), null, composer, 0, 1))).toUpperCase(Locale.ROOT);
                        Intrinsics.m151743i(upperCase, "toUpperCase(...)");
                        FontWeight fontWeightM22887f = FontWeight.INSTANCE.m22887f();
                        long jM21586a = ColorResources_androidKt.m21586a(R.color.f114183H, composer, 0);
                        Modifier.Companion companion = Modifier.INSTANCE;
                        composer.mo14936q(-60804683);
                        boolean zMo14911N = composer.mo14911N(this.f116695b);
                        final ComparingFragment comparingFragment = this.f116695b;
                        Object objMo14909L = composer.mo14909L();
                        if (zMo14911N || objMo14909L == Composer.INSTANCE.m14946a()) {
                            objMo14909L = new Function0() { // from class: com.kursx.smartbook.settings.translators.comparing.c
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return ComparingFragment$onCreateView$1$1.C155671.AnonymousClass1.AnonymousClass3.m107819g(comparingFragment);
                                }
                            };
                            composer.mo14902E(objMo14909L);
                        }
                        composer.mo14933n();
                        TextKt.m10467c(upperCase, PaddingKt.m5395m(ClickableKt.m3948d(companion, false, null, null, (Function0) objMo14909L, 7, null), 0.0f, 0.0f, C1840Dp.m23553h(12), 0.0f, 11, null), jM21586a, 0L, null, fontWeightM22887f, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 196608, 0, 131032);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                        m107820c((RowScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                        return Unit.f175455a;
                    }
                }

                AnonymousClass1(ComparingFragment comparingFragment) {
                    this.f116691b = comparingFragment;
                }

                /* JADX INFO: Access modifiers changed from: private */
                /* JADX INFO: renamed from: f */
                public static final Unit m107813f(Colors colors, DrawScope drawBehind) {
                    Intrinsics.m151744j(drawBehind, "$this$drawBehind");
                    DrawScope.CC.m18468j(drawBehind, colors.getLine(), OffsetKt.m17475a(0.0f, Size.m17535g(drawBehind.mo18415b())), OffsetKt.m17475a(Size.m17537i(drawBehind.mo18415b()), Size.m17535g(drawBehind.mo18415b())), drawBehind.mo4383D1(C1840Dp.m23553h(1)), 0, null, 0.0f, null, 0, 496, null);
                    return Unit.f175455a;
                }

                /* JADX INFO: renamed from: c */
                public final void m107814c(Composer composer, int i3) {
                    if ((i3 & 3) == 2 && composer.mo14921b()) {
                        composer.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(970897410, i3, -1, "com.kursx.smartbook.settings.translators.comparing.ComparingFragment.onCreateView.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ComparingFragment.kt:77)");
                    }
                    final Colors colors = (Colors) composer.mo14900C(SmartBookThemeKt.m111126f());
                    long actionBar = ((Colors) composer.mo14900C(SmartBookThemeKt.m111126f())).getActionBar();
                    Modifier modifierM5463i = SizeKt.m5463i(BackgroundKt.m3852b(Modifier.INSTANCE, actionBar, null, 2, null), C1840Dp.m23553h(48));
                    composer.mo14936q(-1768835384);
                    boolean zMo14935p = composer.mo14935p(colors);
                    Object objMo14909L = composer.mo14909L();
                    if (zMo14935p || objMo14909L == Composer.INSTANCE.m14946a()) {
                        objMo14909L = new Function1() { // from class: com.kursx.smartbook.settings.translators.comparing.b
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return ComparingFragment$onCreateView$1$1.C155671.AnonymousClass1.m107813f(colors, (DrawScope) obj);
                            }
                        };
                        composer.mo14902E(objMo14909L);
                    }
                    composer.mo14933n();
                    Modifier modifierM17138b = DrawModifierKt.m17138b(modifierM5463i, (Function1) objMo14909L);
                    Function2 function2M107865a = ComposableSingletons$ComparingFragmentKt.f116771a.m107865a();
                    final ComparingFragment comparingFragment = this.f116691b;
                    AppBarKt.m9131g(function2M107865a, modifierM17138b, ComposableLambdaKt.m16516e(243270984, true, new Function2<Composer, Integer, Unit>() { // from class: com.kursx.smartbook.settings.translators.comparing.ComparingFragment.onCreateView.1.1.1.1.2
                        /* JADX INFO: renamed from: b */
                        public final void m107815b(Composer composer2, int i4) {
                            if ((i4 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(243270984, i4, -1, "com.kursx.smartbook.settings.translators.comparing.ComparingFragment.onCreateView.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ComparingFragment.kt:90)");
                            }
                            NavController navControllerM39021a = FragmentKt.m39021a(comparingFragment);
                            composer2.mo14936q(-60839142);
                            boolean zMo14911N = composer2.mo14911N(navControllerM39021a);
                            Object objMo14909L2 = composer2.mo14909L();
                            if (zMo14911N || objMo14909L2 == Composer.INSTANCE.m14946a()) {
                                objMo14909L2 = new ComparingFragment$onCreateView$1$1$1$1$2$1$1(navControllerM39021a);
                                composer2.mo14902E(objMo14909L2);
                            }
                            composer2.mo14933n();
                            final Colors colors2 = colors;
                            IconButtonKt.m9715a((Function0) objMo14909L2, null, false, null, ComposableLambdaKt.m16516e(699219940, true, new Function2<Composer, Integer, Unit>() { // from class: com.kursx.smartbook.settings.translators.comparing.ComparingFragment.onCreateView.1.1.1.1.2.2
                                /* JADX INFO: renamed from: b */
                                public final void m107816b(Composer composer3, int i5) {
                                    if ((i5 & 3) == 2 && composer3.mo14921b()) {
                                        composer3.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(699219940, i5, -1, "com.kursx.smartbook.settings.translators.comparing.ComparingFragment.onCreateView.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ComparingFragment.kt:93)");
                                    }
                                    IconKt.m9719a(VectorPainterKt.m19039h(DrawableResKt.m102594b(DrawableRes.ic_back, composer3, 6), composer3, 0), StringResKt.m109986d(StringRes.back, new Object[0], composer3, 6), null, colors2.getMenuButtonColor(), composer3, VectorPainter.f27333n, 4);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m107816b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer2, 54), composer2, 24576, 14);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m107815b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composer, 54), ComposableLambdaKt.m16516e(-2127472335, true, new AnonymousClass3(this.f116691b), composer, 54), actionBar, 0L, 0.0f, composer, 3462, 96);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m107814c((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            }

            /* JADX INFO: renamed from: com.kursx.smartbook.settings.translators.comparing.ComparingFragment$onCreateView$1$1$1$2, reason: invalid class name */
            /* JADX INFO: loaded from: classes12.dex */
            @Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
            @SourceDebugExtension
            static final class AnonymousClass2 implements Function3<PaddingValues, Composer, Integer, Unit> {

                /* JADX INFO: renamed from: b */
                final /* synthetic */ ComparingFragment f116698b;

                /* JADX INFO: renamed from: c */
                final /* synthetic */ State f116699c;

                AnonymousClass2(ComparingFragment comparingFragment, State state) {
                    this.f116698b = comparingFragment;
                    this.f116699c = state;
                }

                /* JADX INFO: Access modifiers changed from: private */
                /* JADX INFO: renamed from: f */
                public static final Unit m107822f(ComparingFragment comparingFragment, State state) {
                    ComparingViewModel comparingViewModelM107801a0 = comparingFragment.m107801a0();
                    int step = ComparingFragment$onCreateView$1$1.m107809f(state).getStep();
                    List translations = ComparingFragment$onCreateView$1$1.m107809f(state).getTranslations();
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : translations) {
                        if (((ComparingState.Translation) obj).m107834a()) {
                            arrayList.add(obj);
                        }
                    }
                    ArrayList arrayList2 = new ArrayList(CollectionsKt.m151055y(arrayList, 10));
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        arrayList2.add(((ComparingState.Translation) it.next()).getTranslators());
                    }
                    comparingViewModelM107801a0.m107858C(step, CollectionsKt.m151054A(arrayList2));
                    comparingFragment.m107801a0().m107856A();
                    return Unit.f175455a;
                }

                /* JADX INFO: renamed from: c */
                public final void m107823c(PaddingValues innerPadding, Composer composer, int i3) {
                    Intrinsics.m151744j(innerPadding, "innerPadding");
                    if ((i3 & 6) == 0) {
                        i3 |= composer.mo14935p(innerPadding) ? 4 : 2;
                    }
                    if ((i3 & 19) == 18 && composer.mo14921b()) {
                        composer.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(974609769, i3, -1, "com.kursx.smartbook.settings.translators.comparing.ComparingFragment.onCreateView.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ComparingFragment.kt:129)");
                    }
                    ComparingState comparingStateM107809f = ComparingFragment$onCreateView$1$1.m107809f(this.f116699c);
                    composer.mo14936q(-1768816086);
                    boolean zMo14911N = composer.mo14911N(this.f116698b) | composer.mo14935p(this.f116699c);
                    final ComparingFragment comparingFragment = this.f116698b;
                    final State state = this.f116699c;
                    Object objMo14909L = composer.mo14909L();
                    if (zMo14911N || objMo14909L == Composer.INSTANCE.m14946a()) {
                        objMo14909L = new Function0() { // from class: com.kursx.smartbook.settings.translators.comparing.d
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ComparingFragment$onCreateView$1$1.C155671.AnonymousClass2.m107822f(comparingFragment, state);
                            }
                        };
                        composer.mo14902E(objMo14909L);
                    }
                    composer.mo14933n();
                    ComparingKt.m107888b(comparingStateM107809f, (Function0) objMo14909L, PaddingKt.m5390h(Modifier.INSTANCE, innerPadding), composer, ComparingState.f116708f, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                    m107823c((PaddingValues) obj, (Composer) obj2, ((Number) obj3).intValue());
                    return Unit.f175455a;
                }
            }

            /* JADX INFO: renamed from: b */
            public final void m107811b(Composer composer2, int i4) {
                if ((i4 & 3) == 2 && composer2.mo14921b()) {
                    composer2.mo14930k();
                    return;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1051655911, i4, -1, "com.kursx.smartbook.settings.translators.comparing.ComparingFragment.onCreateView.<anonymous>.<anonymous>.<anonymous> (ComparingFragment.kt:75)");
                }
                ScaffoldKt.m9990a(null, null, ComposableLambdaKt.m16516e(970897410, true, new AnonymousClass1(comparingFragment), composer2, 54), null, null, null, 0, false, null, false, null, 0.0f, 0L, 0L, 0L, 0L, 0L, ComposableLambdaKt.m16516e(974609769, true, new AnonymousClass2(comparingFragment, stateM15819b), composer2, 54), composer2, 384, 12582912, 131067);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                m107811b((Composer) obj, ((Number) obj2).intValue());
                return Unit.f175455a;
            }
        }, composer, 54), composer, 48);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        m107810c((Composer) obj, ((Number) obj2).intValue());
        return Unit.f175455a;
    }
}
