package com.kursx.smartbook.home;

import android.content.Context;
import android.os.Build;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.p504lifecycle.ViewModelLazy;
import androidx.p504lifecycle.ViewModelProvider;
import androidx.p504lifecycle.ViewModelStore;
import androidx.p504lifecycle.viewmodel.CreationExtras;
import androidx.p507navigation.NavOptions;
import androidx.p507navigation.fragment.NavHostFragment;
import com.afollestad.materialdialogs.MaterialDialog;
import com.kursx.smartbook.export.reword.RewordPromoDialogFragment;
import com.kursx.smartbook.home.p216vm.HomeViewModelEffect;
import com.kursx.smartbook.imports.BookImportsDialog;
import com.kursx.smartbook.news.UpdateAppUseCase;
import com.kursx.smartbook.shared.AnalyticsImpl;
import com.kursx.smartbook.shared.DialogBuilder;
import com.kursx.smartbook.shared.Product;
import com.kursx.smartbook.shared.Util;
import com.kursx.smartbook.shared.routing.Router;
import com.kursx.smartbook.store.p223vm.StoreViewModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¨\u0006\u0003"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "com/kursx/smartbook/shared/extensions/KotlinExtensionsKt$launchAndCollect$2"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.home.HomeFragment$onViewCreated$$inlined$launchAndCollect$default$1", m151441f = "HomeFragment.kt", m151442l = {59}, m151443m = "invokeSuspend")
public final class HomeFragment$onViewCreated$$inlined$launchAndCollect$default$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f109685l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f109686m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ Flow f109687n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ HomeFragment f109688o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeFragment$onViewCreated$$inlined$launchAndCollect$default$1(Flow flow, Continuation continuation, HomeFragment homeFragment) {
        super(2, continuation);
        this.f109687n = flow;
        this.f109688o = homeFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        HomeFragment$onViewCreated$$inlined$launchAndCollect$default$1 homeFragment$onViewCreated$$inlined$launchAndCollect$default$1 = new HomeFragment$onViewCreated$$inlined$launchAndCollect$default$1(this.f109687n, continuation, this.f109688o);
        homeFragment$onViewCreated$$inlined$launchAndCollect$default$1.f109686m = obj;
        return homeFragment$onViewCreated$$inlined$launchAndCollect$default$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((HomeFragment$onViewCreated$$inlined$launchAndCollect$default$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f109685l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            final CoroutineScope coroutineScope = (CoroutineScope) this.f109686m;
            Flow flow = this.f109687n;
            final HomeFragment homeFragment = this.f109688o;
            FlowCollector flowCollector = new FlowCollector() { // from class: com.kursx.smartbook.home.HomeFragment$onViewCreated$$inlined$launchAndCollect$default$1.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj2, Continuation continuation) {
                    MaterialDialog materialDialogM43406a;
                    HomeViewModelEffect homeViewModelEffect = (HomeViewModelEffect) obj2;
                    if (homeViewModelEffect instanceof HomeViewModelEffect.OpenImport) {
                        homeFragment.fileChooser.m420a(Unit.f175455a);
                    } else if (homeViewModelEffect instanceof HomeViewModelEffect.ShowReword) {
                        RewordPromoDialogFragment.Companion companion = RewordPromoDialogFragment.INSTANCE;
                        FragmentActivity fragmentActivityRequireActivity = homeFragment.requireActivity();
                        Intrinsics.m151742h(fragmentActivityRequireActivity, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
                        companion.m102792a((AppCompatActivity) fragmentActivityRequireActivity, homeFragment.m103028p0(), ((HomeViewModelEffect.ShowReword) homeViewModelEffect).getCom.unity3d.ads.core.domain.HandleInvocationsFromAdViewer.KEY_PACKAGE_NAME java.lang.String());
                    } else {
                        final Function0 function0 = null;
                        if (homeViewModelEffect instanceof HomeViewModelEffect.OpenApp) {
                            HomeViewModelEffect.OpenApp openApp = (HomeViewModelEffect.OpenApp) homeViewModelEffect;
                            String str = openApp.getCom.unity3d.ads.core.domain.HandleInvocationsFromAdViewer.KEY_PACKAGE_NAME java.lang.String();
                            if (Intrinsics.m151739e(str, homeFragment.getString(com.kursx.smartbook.shared.R.string.f117464A4))) {
                                homeFragment.m103025l0().mo101014a("MEMEGLISH", TuplesKt.m150704a("language", homeFragment.m103028p0().m104959v()));
                            } else if (Intrinsics.m151739e(str, homeFragment.getString(com.kursx.smartbook.shared.R.string.f117751g))) {
                                AnalyticsImpl.m108162g(homeFragment.m103025l0(), "ALCOGRAM", null, 2, null);
                            }
                            Util util = Util.f118038a;
                            Context contextRequireContext = homeFragment.requireContext();
                            Intrinsics.m151743i(contextRequireContext, "requireContext(...)");
                            Boxing.m151433a(util.m108594i(contextRequireContext, openApp.getCom.unity3d.ads.core.domain.HandleInvocationsFromAdViewer.KEY_PACKAGE_NAME java.lang.String()));
                        } else if (homeViewModelEffect instanceof HomeViewModelEffect.LaunchUpdateFlow) {
                            homeFragment.m103033u0().m108567l();
                        } else if (homeViewModelEffect instanceof HomeViewModelEffect.UpdateApp) {
                            UpdateAppUseCase updateAppUseCaseM103032t0 = homeFragment.m103032t0();
                            FragmentActivity fragmentActivityRequireActivity2 = homeFragment.requireActivity();
                            Intrinsics.m151743i(fragmentActivityRequireActivity2, "requireActivity(...)");
                            Object objInvoke = updateAppUseCaseM103032t0.invoke(fragmentActivityRequireActivity2, continuation);
                            if (objInvoke == IntrinsicsKt.m151432f()) {
                                return objInvoke;
                            }
                        } else if (homeViewModelEffect instanceof HomeViewModelEffect.Dialog) {
                            DialogBuilder dialogBuilder = DialogBuilder.f117290a;
                            Context contextRequireContext2 = homeFragment.requireContext();
                            Intrinsics.m151743i(contextRequireContext2, "requireContext(...)");
                            dialogBuilder.m108238l(contextRequireContext2, ((HomeViewModelEffect.Dialog) homeViewModelEffect).getText());
                        } else if (homeViewModelEffect instanceof HomeViewModelEffect.RaffleAuthDialog) {
                            DialogBuilder dialogBuilder2 = DialogBuilder.f117290a;
                            FragmentActivity fragmentActivityRequireActivity3 = homeFragment.requireActivity();
                            Intrinsics.m151743i(fragmentActivityRequireActivity3, "requireActivity(...)");
                            String string = homeFragment.getString(com.kursx.smartbook.shared.R.string.f117483C5);
                            Intrinsics.m151743i(string, "getString(...)");
                            MaterialDialog materialDialogM108236g = dialogBuilder2.m108236g(fragmentActivityRequireActivity3, string);
                            if (materialDialogM108236g != null && (materialDialogM43406a = materialDialogM108236g.m43406a(false)) != null) {
                                Integer numM151437e = Boxing.m151437e(android.R.string.ok);
                                final HomeFragment homeFragment2 = homeFragment;
                                MaterialDialog materialDialogM43403v = MaterialDialog.m43403v(materialDialogM43406a, numM151437e, null, new Function1<MaterialDialog, Unit>() { // from class: com.kursx.smartbook.home.HomeFragment$onViewCreated$4$1
                                    /* JADX INFO: renamed from: b */
                                    public final void m103038b(MaterialDialog it) {
                                        Intrinsics.m151744j(it, "it");
                                        Router.DefaultImpls.m108935d(homeFragment2.m103031s0(), new Router.BottomSheet.Authorization(true), null, 2, null);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj3) {
                                        m103038b((MaterialDialog) obj3);
                                        return Unit.f175455a;
                                    }
                                }, 2, null);
                                if (materialDialogM43403v != null) {
                                    materialDialogM43403v.show();
                                }
                            }
                        } else if (homeViewModelEffect instanceof HomeViewModelEffect.AddBookDialog) {
                            FragmentManager childFragmentManager = homeFragment.getChildFragmentManager();
                            Intrinsics.m151743i(childFragmentManager, "getChildFragmentManager(...)");
                            FragmentTransaction fragmentTransactionM31024q = childFragmentManager.m31024q();
                            Intrinsics.m151743i(fragmentTransactionM31024q, "beginTransaction()");
                            fragmentTransactionM31024q.m31132b(R.id.f109758o, new BookImportsDialog());
                            fragmentTransactionM31024q.mo30758j();
                        } else if (homeViewModelEffect instanceof HomeViewModelEffect.ShowPushPermission) {
                            if (Build.VERSION.SDK_INT >= 33) {
                                homeFragment.pushPermissionManualLauncher.m420a("android.permission.POST_NOTIFICATIONS");
                            }
                        } else if (homeViewModelEffect instanceof HomeViewModelEffect.ShowLogin) {
                            Router.DefaultImpls.m108935d(homeFragment.m103031s0(), new Router.BottomSheet.Authorization(false), null, 2, null);
                        } else if (homeViewModelEffect instanceof HomeViewModelEffect.OpenStore) {
                            List listM30943B0 = homeFragment.requireParentFragment().requireParentFragment().getChildFragmentManager().m30943B0();
                            Intrinsics.m151743i(listM30943B0, "getFragments(...)");
                            Object objU0 = CollectionsKt.m151148u0(listM30943B0);
                            Intrinsics.m151742h(objU0, "null cannot be cast to non-null type androidx.navigation.fragment.NavHostFragment");
                            ((NavHostFragment) objU0).m39055U().m38629S(R.id.f109734M, null, new NavOptions.Builder().m38838g(R.id.f109763t, false, true).m38832a());
                        } else {
                            if (!(homeViewModelEffect instanceof HomeViewModelEffect.BuyFirstDayTrial)) {
                                throw new NoWhenBranchMatchedException();
                            }
                            AnalyticsImpl.m108162g(homeFragment.m103025l0(), "BUY_FIRST_DAY_TRIAL", null, 2, null);
                            final FragmentActivity fragmentActivityRequireActivity4 = homeFragment.requireActivity();
                            Intrinsics.m151743i(fragmentActivityRequireActivity4, "requireActivity(...)");
                            ((StoreViewModel) new ViewModelLazy(Reflection.m151767b(StoreViewModel.class), new Function0<ViewModelStore>() { // from class: com.kursx.smartbook.home.HomeFragment$onViewCreated$lambda$9$$inlined$viewModels$default$2
                                {
                                    super(0);
                                }

                                @Override // kotlin.jvm.functions.Function0
                                public final ViewModelStore invoke() {
                                    return fragmentActivityRequireActivity4.getViewModelStore();
                                }
                            }, new Function0<ViewModelProvider.Factory>() { // from class: com.kursx.smartbook.home.HomeFragment$onViewCreated$lambda$9$$inlined$viewModels$default$1
                                {
                                    super(0);
                                }

                                @Override // kotlin.jvm.functions.Function0
                                public final ViewModelProvider.Factory invoke() {
                                    return fragmentActivityRequireActivity4.getDefaultViewModelProviderFactory();
                                }
                            }, new Function0<CreationExtras>() { // from class: com.kursx.smartbook.home.HomeFragment$onViewCreated$lambda$9$$inlined$viewModels$default$3
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(0);
                                }

                                @Override // kotlin.jvm.functions.Function0
                                public final CreationExtras invoke() {
                                    CreationExtras creationExtras;
                                    Function0 function1 = function0;
                                    return (function1 == null || (creationExtras = (CreationExtras) function1.invoke()) == null) ? fragmentActivityRequireActivity4.getDefaultViewModelCreationExtras() : creationExtras;
                                }
                            }).getValue()).m109605C(Product.SUBSCRIPTION, homeFragment.m103030r0().mo101051a("first_day_offer"), null);
                        }
                    }
                    return Unit.f175455a;
                }
            };
            this.f109685l = 1;
            if (flow.collect(flowCollector, this) == objF) {
                return objF;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
        }
        return Unit.f175455a;
    }
}
