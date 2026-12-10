package com.kursx.smartbook.onboarding;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.compose.p005ui.platform.ComposeView;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.view.OnBackPressedDispatcher;
import com.arkivanov.decompose.Child;
import com.arkivanov.decompose.DefaultComponentContextBuilderKt;
import com.arkivanov.decompose.extensions.compose.stack.ChildrenKt;
import com.arkivanov.mvikotlin.main.store.DefaultStoreFactory;
import com.kursx.smartbook.common.Analytics;
import com.kursx.smartbook.common.CommonRouter;
import com.kursx.smartbook.common.ContextExtensionsKt;
import com.kursx.smartbook.onyx.EInkApi;
import com.kursx.smartbook.p225ui.SmartBookThemeKt;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.koin.core.Koin;
import org.koin.core.component.KoinComponent;
import org.koin.core.component.KoinScopeComponent;
import org.koin.core.qualifier.Qualifier;
import org.koin.p423mp.KoinPlatformTools;

/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J+\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\rR\u001b\u0010\u0013\u001a\u00020\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001b\u0010\u0018\u001a\u00020\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0010\u001a\u0004\b\u0016\u0010\u0017R\u001b\u0010\u001d\u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u0010\u001a\u0004\b\u001b\u0010\u001cR\u001b\u0010\"\u001a\u00020\u001e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010\u0010\u001a\u0004\b \u0010!R\u001b\u0010'\u001a\u00020#8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b$\u0010\u0010\u001a\u0004\b%\u0010&¨\u0006("}, m150671d2 = {"Lcom/kursx/smartbook/onboarding/OnboardingFragment;", "Landroidx/fragment/app/Fragment;", "Lorg/koin/core/component/KoinComponent;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroidx/compose/ui/platform/ComposeView;", "b0", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroidx/compose/ui/platform/ComposeView;", "Lcom/kursx/smartbook/common/CommonRouter;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lkotlin/Lazy;", "Y", "()Lcom/kursx/smartbook/common/CommonRouter;", "commonRouter", "Lcom/kursx/smartbook/common/Analytics;", "c", "W", "()Lcom/kursx/smartbook/common/Analytics;", "analytics", "Lcom/kursx/smartbook/onyx/EInkApi;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Z", "()Lcom/kursx/smartbook/onyx/EInkApi;", "eInkApi", "Landroidx/activity/OnBackPressedDispatcher;", "f", "X", "()Landroidx/activity/OnBackPressedDispatcher;", "backPressedDispatcher", "Lcom/kursx/smartbook/onboarding/RootComponent;", "g", "a0", "()Lcom/kursx/smartbook/onboarding/RootComponent;", "rootComponent", "onboarding_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class OnboardingFragment extends Fragment implements KoinComponent {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Lazy commonRouter;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Lazy analytics;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Lazy eInkApi;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final Lazy backPressedDispatcher;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final Lazy rootComponent;

    /* JADX WARN: Multi-variable type inference failed */
    public OnboardingFragment() {
        KoinPlatformTools koinPlatformTools = KoinPlatformTools.f187486a;
        LazyThreadSafetyMode lazyThreadSafetyModeM165216b = koinPlatformTools.m165216b();
        final Qualifier qualifier = null;
        final Object[] objArr = 0 == true ? 1 : 0;
        this.commonRouter = LazyKt.m150665a(lazyThreadSafetyModeM165216b, new Function0<CommonRouter>() { // from class: com.kursx.smartbook.onboarding.OnboardingFragment$special$$inlined$inject$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KoinComponent koinComponent = this;
                return (koinComponent instanceof KoinScopeComponent ? ((KoinScopeComponent) koinComponent).getScope() : koinComponent.mo101244m().getScopeRegistry().getRootScope()).m165188e(Reflection.m151767b(CommonRouter.class), qualifier, objArr);
            }
        });
        LazyThreadSafetyMode lazyThreadSafetyModeM165216b2 = koinPlatformTools.m165216b();
        final Object[] objArr2 = 0 == true ? 1 : 0;
        final Object[] objArr3 = 0 == true ? 1 : 0;
        this.analytics = LazyKt.m150665a(lazyThreadSafetyModeM165216b2, new Function0<Analytics>() { // from class: com.kursx.smartbook.onboarding.OnboardingFragment$special$$inlined$inject$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KoinComponent koinComponent = this;
                return (koinComponent instanceof KoinScopeComponent ? ((KoinScopeComponent) koinComponent).getScope() : koinComponent.mo101244m().getScopeRegistry().getRootScope()).m165188e(Reflection.m151767b(Analytics.class), objArr2, objArr3);
            }
        });
        LazyThreadSafetyMode lazyThreadSafetyModeM165216b3 = koinPlatformTools.m165216b();
        final Object[] objArr4 = 0 == true ? 1 : 0;
        final Object[] objArr5 = 0 == true ? 1 : 0;
        this.eInkApi = LazyKt.m150665a(lazyThreadSafetyModeM165216b3, new Function0<EInkApi>() { // from class: com.kursx.smartbook.onboarding.OnboardingFragment$special$$inlined$inject$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KoinComponent koinComponent = this;
                return (koinComponent instanceof KoinScopeComponent ? ((KoinScopeComponent) koinComponent).getScope() : koinComponent.mo101244m().getScopeRegistry().getRootScope()).m165188e(Reflection.m151767b(EInkApi.class), objArr4, objArr5);
            }
        });
        this.backPressedDispatcher = LazyKt.m150666b(new Function0() { // from class: com.kursx.smartbook.onboarding.i
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return OnboardingFragment.m104527V(this.f112114b);
            }
        });
        this.rootComponent = LazyKt.m150666b(new Function0() { // from class: com.kursx.smartbook.onboarding.j
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return OnboardingFragment.m104533c0(this.f112115b);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: V */
    public static final OnBackPressedDispatcher m104527V(OnboardingFragment onboardingFragment) {
        return onboardingFragment.requireActivity().getOnBackPressedDispatcher();
    }

    /* JADX INFO: renamed from: W */
    private final Analytics m104528W() {
        return (Analytics) this.analytics.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: X */
    public final OnBackPressedDispatcher m104529X() {
        return (OnBackPressedDispatcher) this.backPressedDispatcher.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Y */
    public final CommonRouter m104530Y() {
        return (CommonRouter) this.commonRouter.getValue();
    }

    /* JADX INFO: renamed from: Z */
    private final EInkApi m104531Z() {
        return (EInkApi) this.eInkApi.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a0 */
    public final RootComponent m104532a0() {
        return (RootComponent) this.rootComponent.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c0 */
    public static final RootComponent m104533c0(OnboardingFragment onboardingFragment) {
        return new RootComponent(onboardingFragment.m104531Z().mo104684a(), DefaultComponentContextBuilderKt.m54624c(onboardingFragment, onboardingFragment.m104529X(), false, null, 6, null), new DefaultStoreFactory());
    }

    @Override // androidx.fragment.app.Fragment
    /* JADX INFO: renamed from: b0, reason: merged with bridge method [inline-methods] */
    public ComposeView onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.m151744j(inflater, "inflater");
        Context contextRequireContext = requireContext();
        Intrinsics.m151743i(contextRequireContext, "requireContext(...)");
        ComposeView composeView = new ComposeView(contextRequireContext, null, 0, 6, null);
        m104528W().mo101015b("OnboardingFragment");
        composeView.setContent(ComposableLambdaKt.m16514c(843114491, true, new Function2<Composer, Integer, Unit>() { // from class: com.kursx.smartbook.onboarding.OnboardingFragment$onCreateView$1$1
            /* JADX INFO: renamed from: b */
            public final void m104535b(Composer composer, int i3) {
                if ((i3 & 3) == 2 && composer.mo14921b()) {
                    composer.mo14930k();
                    return;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(843114491, i3, -1, "com.kursx.smartbook.onboarding.OnboardingFragment.onCreateView.<anonymous>.<anonymous> (OnboardingFragment.kt:44)");
                }
                Context contextRequireContext2 = this.f112024b.requireContext();
                Intrinsics.m151743i(contextRequireContext2, "requireContext(...)");
                boolean zM101029a = ContextExtensionsKt.m101029a(contextRequireContext2);
                final OnboardingFragment onboardingFragment = this.f112024b;
                SmartBookThemeKt.m111124d(zM101029a, ComposableLambdaKt.m16516e(2055988022, true, new Function2<Composer, Integer, Unit>() { // from class: com.kursx.smartbook.onboarding.OnboardingFragment$onCreateView$1$1.1

                    /* JADX INFO: renamed from: com.kursx.smartbook.onboarding.OnboardingFragment$onCreateView$1$1$1$1, reason: invalid class name */
                    /* JADX INFO: loaded from: classes9.dex */
                    @Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
                    @SourceDebugExtension
                    static final class AnonymousClass1 implements Function3<Child.Created<? extends Object, ? extends RootComponent.Child>, Composer, Integer, Unit> {

                        /* JADX INFO: renamed from: b */
                        final /* synthetic */ OnboardingFragment f112026b;

                        AnonymousClass1(OnboardingFragment onboardingFragment) {
                            this.f112026b = onboardingFragment;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        /* JADX INFO: renamed from: f */
                        public static final Unit m104538f(OnboardingFragment onboardingFragment) {
                            CommonRouter commonRouterM104530Y = onboardingFragment.m104530Y();
                            FragmentActivity fragmentActivityRequireActivity = onboardingFragment.requireActivity();
                            Intrinsics.m151743i(fragmentActivityRequireActivity, "requireActivity(...)");
                            commonRouterM104530Y.mo101018a(fragmentActivityRequireActivity);
                            return Unit.f175455a;
                        }

                        /* JADX INFO: renamed from: c */
                        public final void m104539c(Child.Created child, Composer composer, int i3) {
                            Intrinsics.m151744j(child, "child");
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-209106247, i3, -1, "com.kursx.smartbook.onboarding.OnboardingFragment.onCreateView.<anonymous>.<anonymous>.<anonymous>.<anonymous> (OnboardingFragment.kt:46)");
                            }
                            RootComponent.Child child2 = (RootComponent.Child) child.getInstance();
                            if (!(child2 instanceof RootComponent.Child.Onboarding)) {
                                throw new NoWhenBranchMatchedException();
                            }
                            Unit unit = Unit.f175455a;
                            composer.mo14936q(-1421188858);
                            boolean zMo14911N = composer.mo14911N(this.f112026b) | composer.mo14935p(child2);
                            OnboardingFragment onboardingFragment = this.f112026b;
                            Object objMo14909L = composer.mo14909L();
                            if (zMo14911N || objMo14909L == Composer.INSTANCE.m14946a()) {
                                objMo14909L = new OnboardingFragment$onCreateView$1$1$1$1$1$1(onboardingFragment, child2, null);
                                composer.mo14902E(objMo14909L);
                            }
                            composer.mo14933n();
                            EffectsKt.m15220e(unit, (Function2) objMo14909L, composer, 6);
                            OnboardingComponent component = ((RootComponent.Child.Onboarding) child2).getComponent();
                            composer.mo14936q(-1421173140);
                            boolean zMo14911N2 = composer.mo14911N(this.f112026b);
                            final OnboardingFragment onboardingFragment2 = this.f112026b;
                            Object objMo14909L2 = composer.mo14909L();
                            if (zMo14911N2 || objMo14909L2 == Composer.INSTANCE.m14946a()) {
                                objMo14909L2 = 
                                /*  JADX ERROR: Method code generation error
                                    jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0077: CONSTRUCTOR (r1v3 'objMo14909L2' java.lang.Object) = (r0v8 'onboardingFragment2' com.kursx.smartbook.onboarding.OnboardingFragment A[DONT_INLINE]) A[MD:(com.kursx.smartbook.onboarding.OnboardingFragment):void (m)] call: com.kursx.smartbook.onboarding.k.<init>(com.kursx.smartbook.onboarding.OnboardingFragment):void type: CONSTRUCTOR in method: com.kursx.smartbook.onboarding.OnboardingFragment.onCreateView.1.1.1.1.c(com.arkivanov.decompose.Child$Created, androidx.compose.runtime.Composer, int):void, file: classes9.dex
                                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                                    	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                                    	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                    	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                                    	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                                    	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                                    	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                                    	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
                                    	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:186)
                                    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
                                    	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                                    	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
                                    	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.end(ReferencePipeline.java:284)
                                    	at java.base/java.util.stream.AbstractPipeline.copyInto(AbstractPipeline.java:571)
                                    	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(AbstractPipeline.java:560)
                                    	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(ForEachOps.java:153)
                                    	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(ForEachOps.java:176)
                                    	at java.base/java.util.stream.AbstractPipeline.evaluate(AbstractPipeline.java:265)
                                    	at java.base/java.util.stream.ReferencePipeline.forEach(ReferencePipeline.java:632)
                                    	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:295)
                                    	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:284)
                                    	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:268)
                                    	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:160)
                                    	at jadx.core.codegen.ClassGen.addInnerClass(ClassGen.java:320)
                                    	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:297)
                                    	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:186)
                                    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
                                    	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                                    	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
                                    	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.end(ReferencePipeline.java:284)
                                    	at java.base/java.util.stream.AbstractPipeline.copyInto(AbstractPipeline.java:571)
                                    	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(AbstractPipeline.java:560)
                                    	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(ForEachOps.java:153)
                                    	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(ForEachOps.java:176)
                                    	at java.base/java.util.stream.AbstractPipeline.evaluate(AbstractPipeline.java:265)
                                    	at java.base/java.util.stream.ReferencePipeline.forEach(ReferencePipeline.java:632)
                                    	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:295)
                                    	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:284)
                                    	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:845)
                                    	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
                                    	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                                    	at jadx.core.codegen.InsnGen.addWrappedArg(InsnGen.java:145)
                                    	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:121)
                                    	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:108)
                                    	at jadx.core.codegen.InsnGen.generateMethodArguments(InsnGen.java:1143)
                                    	at jadx.core.codegen.InsnGen.makeInvoke(InsnGen.java:910)
                                    	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:422)
                                    	at jadx.core.codegen.InsnGen.addWrappedArg(InsnGen.java:145)
                                    	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:121)
                                    	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:108)
                                    	at jadx.core.codegen.InsnGen.generateMethodArguments(InsnGen.java:1143)
                                    	at jadx.core.codegen.InsnGen.makeInvoke(InsnGen.java:910)
                                    	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:422)
                                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                                    	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                                    	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                                    	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                                    	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                                    	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                                    	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
                                    	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:186)
                                    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
                                    	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                                    	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
                                    	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.end(ReferencePipeline.java:284)
                                    	at java.base/java.util.stream.AbstractPipeline.copyInto(AbstractPipeline.java:571)
                                    	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(AbstractPipeline.java:560)
                                    	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(ForEachOps.java:153)
                                    	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(ForEachOps.java:176)
                                    	at java.base/java.util.stream.AbstractPipeline.evaluate(AbstractPipeline.java:265)
                                    	at java.base/java.util.stream.ReferencePipeline.forEach(ReferencePipeline.java:632)
                                    	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:295)
                                    	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:284)
                                    	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:845)
                                    	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
                                    	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                                    	at jadx.core.codegen.InsnGen.addWrappedArg(InsnGen.java:145)
                                    	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:121)
                                    	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:108)
                                    	at jadx.core.codegen.InsnGen.generateMethodArguments(InsnGen.java:1143)
                                    	at jadx.core.codegen.InsnGen.makeInvoke(InsnGen.java:910)
                                    	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:422)
                                    	at jadx.core.codegen.InsnGen.addWrappedArg(InsnGen.java:145)
                                    	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:121)
                                    	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:108)
                                    	at jadx.core.codegen.InsnGen.generateMethodArguments(InsnGen.java:1143)
                                    	at jadx.core.codegen.InsnGen.makeInvoke(InsnGen.java:910)
                                    	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:422)
                                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                                    	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                                    	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                                    	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                                    	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                                    	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                                    	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
                                    	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:186)
                                    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
                                    	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                                    	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
                                    	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.end(ReferencePipeline.java:284)
                                    	at java.base/java.util.stream.AbstractPipeline.copyInto(AbstractPipeline.java:571)
                                    	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(AbstractPipeline.java:560)
                                    	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(ForEachOps.java:153)
                                    	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(ForEachOps.java:176)
                                    	at java.base/java.util.stream.AbstractPipeline.evaluate(AbstractPipeline.java:265)
                                    	at java.base/java.util.stream.ReferencePipeline.forEach(ReferencePipeline.java:632)
                                    	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:295)
                                    	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:284)
                                    	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:268)
                                    	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:160)
                                    	at jadx.core.codegen.ClassGen.makeClass(ClassGen.java:104)
                                    	at jadx.core.codegen.CodeGen.wrapCodeGen(CodeGen.java:45)
                                    	at jadx.core.codegen.CodeGen.generateJavaCode(CodeGen.java:34)
                                    	at jadx.core.codegen.CodeGen.generate(CodeGen.java:22)
                                    	at jadx.core.ProcessClass.process(ProcessClass.java:89)
                                    	at jadx.core.ProcessClass.generateCode(ProcessClass.java:127)
                                    	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:414)
                                    	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:402)
                                    	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:352)
                                    Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.kursx.smartbook.onboarding.k, state: NOT_LOADED
                                    	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:315)
                                    	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:807)
                                    	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
                                    	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                                    	... 146 more
                                    */
                                /*
                                    this = this;
                                    java.lang.String r0 = "child"
                                    kotlin.jvm.internal.Intrinsics.m151744j(r4, r0)
                                    boolean r0 = androidx.compose.runtime.ComposerKt.m15069J()
                                    if (r0 == 0) goto L14
                                    r0 = -1
                                    java.lang.String r1 = "com.kursx.smartbook.onboarding.OnboardingFragment.onCreateView.<anonymous>.<anonymous>.<anonymous>.<anonymous> (OnboardingFragment.kt:46)"
                                    r2 = -209106247(0xfffffffff3894ab9, float:-2.1754768E31)
                                    androidx.compose.runtime.ComposerKt.m15078S(r2, r6, r0, r1)
                                L14:
                                    java.lang.Object r4 = r4.getInstance()
                                    com.kursx.smartbook.onboarding.RootComponent$Child r4 = (com.kursx.smartbook.onboarding.RootComponent.Child) r4
                                    boolean r6 = r4 instanceof com.kursx.smartbook.onboarding.RootComponent.Child.Onboarding
                                    if (r6 == 0) goto L90
                                    kotlin.Unit r6 = kotlin.Unit.f175455a
                                    r0 = -1421188858(0xffffffffab4a6106, float:-7.1899463E-13)
                                    r5.mo14936q(r0)
                                    com.kursx.smartbook.onboarding.OnboardingFragment r0 = r3.f112026b
                                    boolean r0 = r5.mo14911N(r0)
                                    boolean r1 = r5.mo14935p(r4)
                                    r0 = r0 | r1
                                    com.kursx.smartbook.onboarding.OnboardingFragment r1 = r3.f112026b
                                    java.lang.Object r2 = r5.mo14909L()
                                    if (r0 != 0) goto L41
                                    androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.INSTANCE
                                    java.lang.Object r0 = r0.m14946a()
                                    if (r2 != r0) goto L4a
                                L41:
                                    com.kursx.smartbook.onboarding.OnboardingFragment$onCreateView$1$1$1$1$1$1 r2 = new com.kursx.smartbook.onboarding.OnboardingFragment$onCreateView$1$1$1$1$1$1
                                    r0 = 0
                                    r2.<init>(r1, r4, r0)
                                    r5.mo14902E(r2)
                                L4a:
                                    kotlin.jvm.functions.Function2 r2 = (kotlin.jvm.functions.Function2) r2
                                    r5.mo14933n()
                                    r0 = 6
                                    androidx.compose.runtime.EffectsKt.m15220e(r6, r2, r5, r0)
                                    com.kursx.smartbook.onboarding.RootComponent$Child$Onboarding r4 = (com.kursx.smartbook.onboarding.RootComponent.Child.Onboarding) r4
                                    com.kursx.smartbook.onboarding.OnboardingComponent r4 = r4.getComponent()
                                    r6 = -1421173140(0xffffffffab4a9e6c, float:-7.198467E-13)
                                    r5.mo14936q(r6)
                                    com.kursx.smartbook.onboarding.OnboardingFragment r6 = r3.f112026b
                                    boolean r6 = r5.mo14911N(r6)
                                    com.kursx.smartbook.onboarding.OnboardingFragment r0 = r3.f112026b
                                    java.lang.Object r1 = r5.mo14909L()
                                    if (r6 != 0) goto L75
                                    androidx.compose.runtime.Composer$Companion r6 = androidx.compose.runtime.Composer.INSTANCE
                                    java.lang.Object r6 = r6.m14946a()
                                    if (r1 != r6) goto L7d
                                L75:
                                    com.kursx.smartbook.onboarding.k r1 = new com.kursx.smartbook.onboarding.k
                                    r1.<init>(r0)
                                    r5.mo14902E(r1)
                                L7d:
                                    kotlin.jvm.functions.Function0 r1 = (kotlin.jvm.functions.Function0) r1
                                    r5.mo14933n()
                                    r6 = 0
                                    com.kursx.smartbook.onboarding.view.OnboardingScreenKt.m104659b(r4, r1, r5, r6)
                                    boolean r4 = androidx.compose.runtime.ComposerKt.m15069J()
                                    if (r4 == 0) goto L8f
                                    androidx.compose.runtime.ComposerKt.m15077R()
                                L8f:
                                    return
                                L90:
                                    kotlin.NoWhenBranchMatchedException r4 = new kotlin.NoWhenBranchMatchedException
                                    r4.<init>()
                                    throw r4
                                */
                                throw new UnsupportedOperationException("Method not decompiled: com.kursx.smartbook.onboarding.OnboardingFragment$onCreateView$1$1.C150501.AnonymousClass1.m104539c(com.arkivanov.decompose.Child$Created, androidx.compose.runtime.Composer, int):void");
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                m104539c((Child.Created) obj, (Composer) obj2, ((Number) obj3).intValue());
                                return Unit.f175455a;
                            }
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m104536b(Composer composer2, int i4) {
                            if ((i4 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(2055988022, i4, -1, "com.kursx.smartbook.onboarding.OnboardingFragment.onCreateView.<anonymous>.<anonymous>.<anonymous> (OnboardingFragment.kt:45)");
                            }
                            ChildrenKt.m54679b(onboardingFragment.m104532a0().getChildStack(), null, null, ComposableLambdaKt.m16516e(-209106247, true, new AnonymousClass1(onboardingFragment), composer2, 54), composer2, 3072, 6);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m104536b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composer, 54), composer, 48);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m104535b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            }));
            return composeView;
        }

        @Override // org.koin.core.component.KoinComponent
        /* JADX INFO: renamed from: m */
        public Koin mo101244m() {
            return KoinComponent.DefaultImpls.m164996a(this);
        }
    }
