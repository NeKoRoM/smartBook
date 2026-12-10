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
import androidx.fragment.app.FragmentActivity;
import androidx.view.OnBackPressedDispatcher;
import com.arkivanov.decompose.Child;
import com.arkivanov.decompose.DefaultComponentContextBuilderKt;
import com.arkivanov.decompose.extensions.compose.stack.ChildrenKt;
import com.arkivanov.mvikotlin.main.store.DefaultStoreFactory;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.kursx.smartbook.common.Analytics;
import com.kursx.smartbook.common.CommonRouter;
import com.kursx.smartbook.common.ContextExtensionsKt;
import com.kursx.smartbook.faq.FaqComponent;
import com.kursx.smartbook.faq.FaqRootComponent;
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

/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J+\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\rR\u001b\u0010\u0013\u001a\u00020\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001b\u0010\u0018\u001a\u00020\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0010\u001a\u0004\b\u0016\u0010\u0017R\u001b\u0010\u001d\u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u0010\u001a\u0004\b\u001b\u0010\u001cR\u001b\u0010\"\u001a\u00020\u001e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010\u0010\u001a\u0004\b \u0010!¨\u0006#"}, m150671d2 = {"Lcom/kursx/smartbook/trial/FaqFragment;", "Lcom/google/android/material/bottomsheet/BottomSheetDialogFragment;", "Lorg/koin/core/component/KoinComponent;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroidx/compose/ui/platform/ComposeView;", "e0", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroidx/compose/ui/platform/ComposeView;", "Lcom/kursx/smartbook/common/CommonRouter;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lkotlin/Lazy;", "c0", "()Lcom/kursx/smartbook/common/CommonRouter;", "commonRouter", "Lcom/kursx/smartbook/common/Analytics;", "c", "a0", "()Lcom/kursx/smartbook/common/Analytics;", "analytics", "Landroidx/activity/OnBackPressedDispatcher;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "b0", "()Landroidx/activity/OnBackPressedDispatcher;", "backPressedDispatcher", "Lcom/kursx/smartbook/faq/FaqRootComponent;", "f", "d0", "()Lcom/kursx/smartbook/faq/FaqRootComponent;", "rootComponent", "faq_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class FaqFragment extends BottomSheetDialogFragment implements KoinComponent {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Lazy commonRouter;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Lazy analytics;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Lazy backPressedDispatcher;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final Lazy rootComponent;

    /* JADX WARN: Multi-variable type inference failed */
    public FaqFragment() {
        KoinPlatformTools koinPlatformTools = KoinPlatformTools.f187486a;
        LazyThreadSafetyMode lazyThreadSafetyModeM165216b = koinPlatformTools.m165216b();
        final Qualifier qualifier = null;
        final Object[] objArr = 0 == true ? 1 : 0;
        this.commonRouter = LazyKt.m150665a(lazyThreadSafetyModeM165216b, new Function0<CommonRouter>() { // from class: com.kursx.smartbook.trial.FaqFragment$special$$inlined$inject$default$1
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
        this.analytics = LazyKt.m150665a(lazyThreadSafetyModeM165216b2, new Function0<Analytics>() { // from class: com.kursx.smartbook.trial.FaqFragment$special$$inlined$inject$default$2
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
        this.backPressedDispatcher = LazyKt.m150666b(new Function0() { // from class: com.kursx.smartbook.trial.d
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return FaqFragment.m110883Z(this.f121158b);
            }
        });
        this.rootComponent = LazyKt.m150666b(new Function0() { // from class: com.kursx.smartbook.trial.e
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return FaqFragment.m110888f0(this.f121159b);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Z */
    public static final OnBackPressedDispatcher m110883Z(FaqFragment faqFragment) {
        return faqFragment.requireActivity().getOnBackPressedDispatcher();
    }

    /* JADX INFO: renamed from: a0 */
    private final Analytics m110884a0() {
        return (Analytics) this.analytics.getValue();
    }

    /* JADX INFO: renamed from: b0 */
    private final OnBackPressedDispatcher m110885b0() {
        return (OnBackPressedDispatcher) this.backPressedDispatcher.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c0 */
    public final CommonRouter m110886c0() {
        return (CommonRouter) this.commonRouter.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d0 */
    public final FaqRootComponent m110887d0() {
        return (FaqRootComponent) this.rootComponent.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f0 */
    public static final FaqRootComponent m110888f0(FaqFragment faqFragment) {
        return new FaqRootComponent(DefaultComponentContextBuilderKt.m54624c(faqFragment, faqFragment.m110885b0(), false, null, 6, null), new DefaultStoreFactory());
    }

    @Override // androidx.fragment.app.Fragment
    /* JADX INFO: renamed from: e0, reason: merged with bridge method [inline-methods] */
    public ComposeView onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.m151744j(inflater, "inflater");
        Context contextRequireContext = requireContext();
        Intrinsics.m151743i(contextRequireContext, "requireContext(...)");
        ComposeView composeView = new ComposeView(contextRequireContext, null, 0, 6, null);
        m110884a0().mo101015b("FaqFragment");
        composeView.setContent(ComposableLambdaKt.m16514c(-1620092646, true, new Function2<Composer, Integer, Unit>() { // from class: com.kursx.smartbook.trial.FaqFragment$onCreateView$1$1
            /* JADX INFO: renamed from: b */
            public final void m110890b(Composer composer, int i3) {
                if ((i3 & 3) == 2 && composer.mo14921b()) {
                    composer.mo14930k();
                    return;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1620092646, i3, -1, "com.kursx.smartbook.trial.FaqFragment.onCreateView.<anonymous>.<anonymous> (FaqFragment.kt:39)");
                }
                Context contextRequireContext2 = this.f121071b.requireContext();
                Intrinsics.m151743i(contextRequireContext2, "requireContext(...)");
                boolean zM101029a = ContextExtensionsKt.m101029a(contextRequireContext2);
                final FaqFragment faqFragment = this.f121071b;
                SmartBookThemeKt.m111124d(zM101029a, ComposableLambdaKt.m16516e(-354055745, true, new Function2<Composer, Integer, Unit>() { // from class: com.kursx.smartbook.trial.FaqFragment$onCreateView$1$1.1

                    /* JADX INFO: renamed from: com.kursx.smartbook.trial.FaqFragment$onCreateView$1$1$1$1, reason: invalid class name */
                    /* JADX INFO: loaded from: classes11.dex */
                    @Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
                    @SourceDebugExtension
                    static final class AnonymousClass1 implements Function3<Child.Created<? extends Object, ? extends FaqRootComponent.Child>, Composer, Integer, Unit> {

                        /* JADX INFO: renamed from: b */
                        final /* synthetic */ FaqFragment f121073b;

                        AnonymousClass1(FaqFragment faqFragment) {
                            this.f121073b = faqFragment;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        /* JADX INFO: renamed from: k */
                        public static final Unit m110897k(FaqFragment faqFragment) {
                            faqFragment.m110886c0().mo101026i();
                            faqFragment.dismiss();
                            return Unit.f175455a;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        /* JADX INFO: renamed from: l */
                        public static final Unit m110898l(FaqFragment faqFragment) {
                            CommonRouter commonRouterM110886c0 = faqFragment.m110886c0();
                            FragmentActivity fragmentActivityRequireActivity = faqFragment.requireActivity();
                            Intrinsics.m151743i(fragmentActivityRequireActivity, "requireActivity(...)");
                            commonRouterM110886c0.mo101022e(fragmentActivityRequireActivity);
                            faqFragment.dismiss();
                            return Unit.f175455a;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        /* JADX INFO: renamed from: m */
                        public static final Unit m110899m(FaqFragment faqFragment) {
                            CommonRouter commonRouterM110886c0 = faqFragment.m110886c0();
                            FragmentActivity fragmentActivityRequireActivity = faqFragment.requireActivity();
                            Intrinsics.m151743i(fragmentActivityRequireActivity, "requireActivity(...)");
                            commonRouterM110886c0.mo101023f(fragmentActivityRequireActivity);
                            faqFragment.dismiss();
                            return Unit.f175455a;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        /* JADX INFO: renamed from: n */
                        public static final Unit m110900n(FaqFragment faqFragment, String url) {
                            Intrinsics.m151744j(url, "url");
                            faqFragment.m110886c0().mo101021d(url);
                            faqFragment.dismiss();
                            return Unit.f175455a;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        /* JADX INFO: renamed from: o */
                        public static final Unit m110901o(FaqFragment faqFragment) {
                            faqFragment.m110886c0().mo101027j();
                            faqFragment.dismiss();
                            return Unit.f175455a;
                        }

                        /* JADX INFO: renamed from: i */
                        public final void m110902i(Child.Created child, Composer composer, int i3) {
                            Intrinsics.m151744j(child, "child");
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1416420, i3, -1, "com.kursx.smartbook.trial.FaqFragment.onCreateView.<anonymous>.<anonymous>.<anonymous>.<anonymous> (FaqFragment.kt:41)");
                            }
                            FaqRootComponent.Child child2 = (FaqRootComponent.Child) child.getInstance();
                            if (!(child2 instanceof FaqRootComponent.Child.Faq)) {
                                throw new NoWhenBranchMatchedException();
                            }
                            FaqComponent component = ((FaqRootComponent.Child.Faq) child2).getComponent();
                            FaqFragment faqFragment = this.f121073b;
                            composer.mo14936q(1808066447);
                            boolean zMo14911N = composer.mo14911N(faqFragment);
                            Object objMo14909L = composer.mo14909L();
                            if (zMo14911N || objMo14909L == Composer.INSTANCE.m14946a()) {
                                objMo14909L = new FaqFragment$onCreateView$1$1$1$1$1$1(faqFragment);
                                composer.mo14902E(objMo14909L);
                            }
                            composer.mo14933n();
                            Function0 function0 = (Function0) ((KFunction) objMo14909L);
                            composer.mo14936q(1808068357);
                            boolean zMo14911N2 = composer.mo14911N(this.f121073b);
                            final FaqFragment faqFragment2 = this.f121073b;
                            Object objMo14909L2 = composer.mo14909L();
                            if (zMo14911N2 || objMo14909L2 == Composer.INSTANCE.m14946a()) {
                                objMo14909L2 = 
                                /*  JADX ERROR: Method code generation error
                                    jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x006b: CONSTRUCTOR (r2v1 'objMo14909L2' java.lang.Object) = (r12v4 'faqFragment2' com.kursx.smartbook.trial.FaqFragment A[DONT_INLINE]) A[MD:(com.kursx.smartbook.trial.FaqFragment):void (m)] call: com.kursx.smartbook.trial.f.<init>(com.kursx.smartbook.trial.FaqFragment):void type: CONSTRUCTOR in method: com.kursx.smartbook.trial.FaqFragment.onCreateView.1.1.1.1.i(com.arkivanov.decompose.Child$Created, androidx.compose.runtime.Composer, int):void, file: classes11.dex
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
                                    Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.kursx.smartbook.trial.f, state: NOT_LOADED
                                    	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:315)
                                    	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:807)
                                    	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
                                    	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                                    	... 146 more
                                    */
                                /*
                                    Method dump skipped, instruction units count: 303
                                    To view this dump add '--comments-level debug' option
                                */
                                throw new UnsupportedOperationException("Method not decompiled: com.kursx.smartbook.trial.FaqFragment$onCreateView$1$1.C160641.AnonymousClass1.m110902i(com.arkivanov.decompose.Child$Created, androidx.compose.runtime.Composer, int):void");
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                m110902i((Child.Created) obj, (Composer) obj2, ((Number) obj3).intValue());
                                return Unit.f175455a;
                            }
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m110891b(Composer composer2, int i4) {
                            if ((i4 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-354055745, i4, -1, "com.kursx.smartbook.trial.FaqFragment.onCreateView.<anonymous>.<anonymous>.<anonymous> (FaqFragment.kt:40)");
                            }
                            ChildrenKt.m54679b(faqFragment.m110887d0().getChildStack(), null, null, ComposableLambdaKt.m16516e(-1416420, true, new AnonymousClass1(faqFragment), composer2, 54), composer2, 3072, 6);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m110891b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composer, 54), composer, 48);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m110890b((Composer) obj, ((Number) obj2).intValue());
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
