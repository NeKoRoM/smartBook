package com.kursx.smartbook.trial;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.compose.p005ui.platform.ComposeView;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.view.OnBackPressedDispatcher;
import com.arkivanov.decompose.Child;
import com.arkivanov.decompose.DefaultComponentContextBuilderKt;
import com.arkivanov.decompose.extensions.compose.stack.ChildrenKt;
import com.arkivanov.mvikotlin.main.store.DefaultStoreFactory;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.kursx.smartbook.common.Analytics;
import com.kursx.smartbook.common.CommonRouter;
import com.kursx.smartbook.common.ContextExtensionsKt;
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
import kotlin.reflect.KFunction;
import org.koin.core.Koin;
import org.koin.core.component.KoinComponent;
import org.koin.core.component.KoinScopeComponent;
import org.koin.core.qualifier.Qualifier;
import org.koin.p423mp.KoinPlatformTools;

/* JADX INFO: loaded from: classes12.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J+\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\rR\u001b\u0010\u0013\u001a\u00020\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001b\u0010\u0018\u001a\u00020\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0010\u001a\u0004\b\u0016\u0010\u0017R\u001b\u0010\u001d\u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u0010\u001a\u0004\b\u001b\u0010\u001cR\u001b\u0010\"\u001a\u00020\u001e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010\u0010\u001a\u0004\b \u0010!¨\u0006#"}, m150671d2 = {"Lcom/kursx/smartbook/trial/TrialFragment;", "Lcom/google/android/material/bottomsheet/BottomSheetDialogFragment;", "Lorg/koin/core/component/KoinComponent;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroidx/compose/ui/platform/ComposeView;", "e0", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroidx/compose/ui/platform/ComposeView;", "Lcom/kursx/smartbook/common/CommonRouter;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lkotlin/Lazy;", "c0", "()Lcom/kursx/smartbook/common/CommonRouter;", "commonRouter", "Lcom/kursx/smartbook/common/Analytics;", "c", "a0", "()Lcom/kursx/smartbook/common/Analytics;", "analytics", "Landroidx/activity/OnBackPressedDispatcher;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "b0", "()Landroidx/activity/OnBackPressedDispatcher;", "backPressedDispatcher", "Lcom/kursx/smartbook/trial/TrialRootComponent;", "f", "d0", "()Lcom/kursx/smartbook/trial/TrialRootComponent;", "rootComponent", "trial_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class TrialFragment extends BottomSheetDialogFragment implements KoinComponent {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Lazy commonRouter;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Lazy analytics;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Lazy backPressedDispatcher;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final Lazy rootComponent;

    /* JADX WARN: Multi-variable type inference failed */
    public TrialFragment() {
        KoinPlatformTools koinPlatformTools = KoinPlatformTools.f187486a;
        LazyThreadSafetyMode lazyThreadSafetyModeM165216b = koinPlatformTools.m165216b();
        final Qualifier qualifier = null;
        final Object[] objArr = 0 == true ? 1 : 0;
        this.commonRouter = LazyKt.m150665a(lazyThreadSafetyModeM165216b, new Function0<CommonRouter>() { // from class: com.kursx.smartbook.trial.TrialFragment$special$$inlined$inject$default$1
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
        this.analytics = LazyKt.m150665a(lazyThreadSafetyModeM165216b2, new Function0<Analytics>() { // from class: com.kursx.smartbook.trial.TrialFragment$special$$inlined$inject$default$2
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
        this.backPressedDispatcher = LazyKt.m150666b(new Function0() { // from class: com.kursx.smartbook.trial.l
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TrialFragment.m110919Z(this.f121166b);
            }
        });
        this.rootComponent = LazyKt.m150666b(new Function0() { // from class: com.kursx.smartbook.trial.m
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TrialFragment.m110924f0(this.f121167b);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Z */
    public static final OnBackPressedDispatcher m110919Z(TrialFragment trialFragment) {
        return trialFragment.requireActivity().getOnBackPressedDispatcher();
    }

    /* JADX INFO: renamed from: a0 */
    private final Analytics m110920a0() {
        return (Analytics) this.analytics.getValue();
    }

    /* JADX INFO: renamed from: b0 */
    private final OnBackPressedDispatcher m110921b0() {
        return (OnBackPressedDispatcher) this.backPressedDispatcher.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c0 */
    public final CommonRouter m110922c0() {
        return (CommonRouter) this.commonRouter.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d0 */
    public final TrialRootComponent m110923d0() {
        return (TrialRootComponent) this.rootComponent.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f0 */
    public static final TrialRootComponent m110924f0(TrialFragment trialFragment) {
        return new TrialRootComponent(DefaultComponentContextBuilderKt.m54624c(trialFragment, trialFragment.m110921b0(), false, null, 6, null), new DefaultStoreFactory());
    }

    @Override // androidx.fragment.app.Fragment
    /* JADX INFO: renamed from: e0, reason: merged with bridge method [inline-methods] */
    public ComposeView onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.m151744j(inflater, "inflater");
        Context contextRequireContext = requireContext();
        Intrinsics.m151743i(contextRequireContext, "requireContext(...)");
        ComposeView composeView = new ComposeView(contextRequireContext, null, 0, 6, null);
        m110920a0().mo101015b("TrialFragment");
        composeView.setContent(ComposableLambdaKt.m16514c(557692314, true, new Function2<Composer, Integer, Unit>() { // from class: com.kursx.smartbook.trial.TrialFragment$onCreateView$1$1
            /* JADX INFO: renamed from: b */
            public final void m110926b(Composer composer, int i3) {
                if ((i3 & 3) == 2 && composer.mo14921b()) {
                    composer.mo14930k();
                    return;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(557692314, i3, -1, "com.kursx.smartbook.trial.TrialFragment.onCreateView.<anonymous>.<anonymous> (TrialFragment.kt:39)");
                }
                Context contextRequireContext2 = this.f121098b.requireContext();
                Intrinsics.m151743i(contextRequireContext2, "requireContext(...)");
                boolean zM101029a = ContextExtensionsKt.m101029a(contextRequireContext2);
                final TrialFragment trialFragment = this.f121098b;
                SmartBookThemeKt.m111124d(zM101029a, ComposableLambdaKt.m16516e(1865485247, true, new Function2<Composer, Integer, Unit>() { // from class: com.kursx.smartbook.trial.TrialFragment$onCreateView$1$1.1

                    /* JADX INFO: renamed from: com.kursx.smartbook.trial.TrialFragment$onCreateView$1$1$1$1, reason: invalid class name */
                    /* JADX INFO: loaded from: classes9.dex */
                    @Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
                    @SourceDebugExtension
                    static final class AnonymousClass1 implements Function3<Child.Created<? extends Object, ? extends TrialRootComponent.Child>, Composer, Integer, Unit> {

                        /* JADX INFO: renamed from: b */
                        final /* synthetic */ TrialFragment f121100b;

                        AnonymousClass1(TrialFragment trialFragment) {
                            this.f121100b = trialFragment;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        /* JADX INFO: renamed from: g */
                        public static final Unit m110930g(TrialFragment trialFragment, String it) {
                            Intrinsics.m151744j(it, "it");
                            Context contextRequireContext = trialFragment.requireContext();
                            Intrinsics.m151743i(contextRequireContext, "requireContext(...)");
                            ContextExtensionsKt.m101034f(contextRequireContext, it, 0, 2, null);
                            return Unit.f175455a;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        /* JADX INFO: renamed from: h */
                        public static final Unit m110931h(TrialFragment trialFragment) {
                            trialFragment.dismiss();
                            trialFragment.m110922c0().mo101025h();
                            return Unit.f175455a;
                        }

                        /* JADX INFO: renamed from: f */
                        public final void m110932f(Child.Created child, Composer composer, int i3) {
                            Intrinsics.m151744j(child, "child");
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(1497362076, i3, -1, "com.kursx.smartbook.trial.TrialFragment.onCreateView.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TrialFragment.kt:41)");
                            }
                            TrialRootComponent.Child child2 = (TrialRootComponent.Child) child.getInstance();
                            if (!(child2 instanceof TrialRootComponent.Child.Trial)) {
                                throw new NoWhenBranchMatchedException();
                            }
                            TrialComponent component = ((TrialRootComponent.Child.Trial) child2).getComponent();
                            TrialFragment trialFragment = this.f121100b;
                            composer.mo14936q(-2131282801);
                            boolean zMo14911N = composer.mo14911N(trialFragment);
                            Object objMo14909L = composer.mo14909L();
                            if (zMo14911N || objMo14909L == Composer.INSTANCE.m14946a()) {
                                objMo14909L = new TrialFragment$onCreateView$1$1$1$1$1$1(trialFragment);
                                composer.mo14902E(objMo14909L);
                            }
                            composer.mo14933n();
                            Function0 function0 = (Function0) ((KFunction) objMo14909L);
                            composer.mo14936q(-2131280952);
                            boolean zMo14911N2 = composer.mo14911N(this.f121100b);
                            final TrialFragment trialFragment2 = this.f121100b;
                            Object objMo14909L2 = composer.mo14909L();
                            if (zMo14911N2 || objMo14909L2 == Composer.INSTANCE.m14946a()) {
                                objMo14909L2 = 
                                /*  JADX ERROR: Method code generation error
                                    jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x006b: CONSTRUCTOR (r2v1 'objMo14909L2' java.lang.Object) = (r9v4 'trialFragment2' com.kursx.smartbook.trial.TrialFragment A[DONT_INLINE]) A[MD:(com.kursx.smartbook.trial.TrialFragment):void (m)] call: com.kursx.smartbook.trial.n.<init>(com.kursx.smartbook.trial.TrialFragment):void type: CONSTRUCTOR in method: com.kursx.smartbook.trial.TrialFragment.onCreateView.1.1.1.1.f(com.arkivanov.decompose.Child$Created, androidx.compose.runtime.Composer, int):void, file: classes9.dex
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
                                    Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.kursx.smartbook.trial.n, state: NOT_LOADED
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
                                    kotlin.jvm.internal.Intrinsics.m151744j(r7, r0)
                                    boolean r0 = androidx.compose.runtime.ComposerKt.m15069J()
                                    if (r0 == 0) goto L14
                                    r0 = -1
                                    java.lang.String r1 = "com.kursx.smartbook.trial.TrialFragment.onCreateView.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TrialFragment.kt:41)"
                                    r2 = 1497362076(0x593fee9c, float:3.3765046E15)
                                    androidx.compose.runtime.ComposerKt.m15078S(r2, r9, r0, r1)
                                L14:
                                    java.lang.Object r7 = r7.getInstance()
                                    com.kursx.smartbook.trial.TrialRootComponent$Child r7 = (com.kursx.smartbook.trial.TrialRootComponent.Child) r7
                                    boolean r9 = r7 instanceof com.kursx.smartbook.trial.TrialRootComponent.Child.Trial
                                    if (r9 == 0) goto Lae
                                    com.kursx.smartbook.trial.TrialRootComponent$Child$Trial r7 = (com.kursx.smartbook.trial.TrialRootComponent.Child.Trial) r7
                                    com.kursx.smartbook.trial.TrialComponent r0 = r7.getComponent()
                                    com.kursx.smartbook.trial.TrialFragment r7 = r6.f121100b
                                    r9 = -2131282801(0xffffffff80f7348f, float:-2.2702222E-38)
                                    r8.mo14936q(r9)
                                    boolean r9 = r8.mo14911N(r7)
                                    java.lang.Object r1 = r8.mo14909L()
                                    if (r9 != 0) goto L3e
                                    androidx.compose.runtime.Composer$Companion r9 = androidx.compose.runtime.Composer.INSTANCE
                                    java.lang.Object r9 = r9.m14946a()
                                    if (r1 != r9) goto L46
                                L3e:
                                    com.kursx.smartbook.trial.TrialFragment$onCreateView$1$1$1$1$1$1 r1 = new com.kursx.smartbook.trial.TrialFragment$onCreateView$1$1$1$1$1$1
                                    r1.<init>(r7)
                                    r8.mo14902E(r1)
                                L46:
                                    kotlin.reflect.KFunction r1 = (kotlin.reflect.KFunction) r1
                                    r8.mo14933n()
                                    kotlin.jvm.functions.Function0 r1 = (kotlin.jvm.functions.Function0) r1
                                    r7 = -2131280952(0xffffffff80f73bc8, float:-2.2704813E-38)
                                    r8.mo14936q(r7)
                                    com.kursx.smartbook.trial.TrialFragment r7 = r6.f121100b
                                    boolean r7 = r8.mo14911N(r7)
                                    com.kursx.smartbook.trial.TrialFragment r9 = r6.f121100b
                                    java.lang.Object r2 = r8.mo14909L()
                                    if (r7 != 0) goto L69
                                    androidx.compose.runtime.Composer$Companion r7 = androidx.compose.runtime.Composer.INSTANCE
                                    java.lang.Object r7 = r7.m14946a()
                                    if (r2 != r7) goto L71
                                L69:
                                    com.kursx.smartbook.trial.n r2 = new com.kursx.smartbook.trial.n
                                    r2.<init>(r9)
                                    r8.mo14902E(r2)
                                L71:
                                    kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
                                    r8.mo14933n()
                                    r7 = -2131278261(0xffffffff80f7464b, float:-2.2708584E-38)
                                    r8.mo14936q(r7)
                                    com.kursx.smartbook.trial.TrialFragment r7 = r6.f121100b
                                    boolean r7 = r8.mo14911N(r7)
                                    com.kursx.smartbook.trial.TrialFragment r9 = r6.f121100b
                                    java.lang.Object r3 = r8.mo14909L()
                                    if (r7 != 0) goto L92
                                    androidx.compose.runtime.Composer$Companion r7 = androidx.compose.runtime.Composer.INSTANCE
                                    java.lang.Object r7 = r7.m14946a()
                                    if (r3 != r7) goto L9a
                                L92:
                                    com.kursx.smartbook.trial.o r3 = new com.kursx.smartbook.trial.o
                                    r3.<init>(r9)
                                    r8.mo14902E(r3)
                                L9a:
                                    kotlin.jvm.functions.Function0 r3 = (kotlin.jvm.functions.Function0) r3
                                    r8.mo14933n()
                                    r5 = 0
                                    r4 = r8
                                    com.kursx.smartbook.trial.view.TrialScreenKt.m110979e(r0, r1, r2, r3, r4, r5)
                                    boolean r7 = androidx.compose.runtime.ComposerKt.m15069J()
                                    if (r7 == 0) goto Lad
                                    androidx.compose.runtime.ComposerKt.m15077R()
                                Lad:
                                    return
                                Lae:
                                    kotlin.NoWhenBranchMatchedException r7 = new kotlin.NoWhenBranchMatchedException
                                    r7.<init>()
                                    throw r7
                                */
                                throw new UnsupportedOperationException("Method not decompiled: com.kursx.smartbook.trial.TrialFragment$onCreateView$1$1.C160651.AnonymousClass1.m110932f(com.arkivanov.decompose.Child$Created, androidx.compose.runtime.Composer, int):void");
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                m110932f((Child.Created) obj, (Composer) obj2, ((Number) obj3).intValue());
                                return Unit.f175455a;
                            }
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m110927b(Composer composer2, int i4) {
                            if ((i4 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(1865485247, i4, -1, "com.kursx.smartbook.trial.TrialFragment.onCreateView.<anonymous>.<anonymous>.<anonymous> (TrialFragment.kt:40)");
                            }
                            ChildrenKt.m54679b(trialFragment.m110923d0().getChildStack(), null, null, ComposableLambdaKt.m16516e(1497362076, true, new AnonymousClass1(trialFragment), composer2, 54), composer2, 3072, 6);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m110927b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composer, 54), composer, 48);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m110926b((Composer) obj, ((Number) obj2).intValue());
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
