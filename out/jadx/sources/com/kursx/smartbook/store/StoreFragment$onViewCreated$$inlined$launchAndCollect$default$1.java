package com.kursx.smartbook.store;

import android.widget.TextView;
import com.kursx.smartbook.common.UserDto;
import com.kursx.smartbook.shared.DateTime;
import com.kursx.smartbook.shared.EncrDataImpl;
import com.kursx.smartbook.shared.LoggerKt;
import com.kursx.smartbook.shared.Product;
import com.kursx.smartbook.shared.Profile;
import com.kursx.smartbook.shared.PurchasesChecker;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import java.util.Date;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¨\u0006\u0003"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "com/kursx/smartbook/shared/extensions/KotlinExtensionsKt$launchAndCollect$2"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.store.StoreFragment$onViewCreated$$inlined$launchAndCollect$default$1", m151441f = "StoreFragment.kt", m151442l = {59}, m151443m = "invokeSuspend")
public final class StoreFragment$onViewCreated$$inlined$launchAndCollect$default$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f119157l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f119158m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ Flow f119159n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ StoreFragment f119160o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StoreFragment$onViewCreated$$inlined$launchAndCollect$default$1(Flow flow, Continuation continuation, StoreFragment storeFragment) {
        super(2, continuation);
        this.f119159n = flow;
        this.f119160o = storeFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        StoreFragment$onViewCreated$$inlined$launchAndCollect$default$1 storeFragment$onViewCreated$$inlined$launchAndCollect$default$1 = new StoreFragment$onViewCreated$$inlined$launchAndCollect$default$1(this.f119159n, continuation, this.f119160o);
        storeFragment$onViewCreated$$inlined$launchAndCollect$default$1.f119158m = obj;
        return storeFragment$onViewCreated$$inlined$launchAndCollect$default$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((StoreFragment$onViewCreated$$inlined$launchAndCollect$default$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f119157l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            final CoroutineScope coroutineScope = (CoroutineScope) this.f119158m;
            Flow flow = this.f119159n;
            final StoreFragment storeFragment = this.f119160o;
            FlowCollector flowCollector = new FlowCollector() { // from class: com.kursx.smartbook.store.StoreFragment$onViewCreated$$inlined$launchAndCollect$default$1.1
                /* JADX WARN: Code duplicated, block: B:27:0x00cc  */
                /* JADX WARN: Code duplicated, block: B:30:0x00eb  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj2, Continuation continuation) {
                    boolean zAfter;
                    boolean z2;
                    String subscriptionEnd;
                    String email;
                    ((Boolean) obj2).booleanValue();
                    storeFragment.m109434r0().f119345e.setText(storeFragment.m109393A0().m109614S());
                    if (storeFragment.m109440v0().m108430j()) {
                        TextView subscriptionTrial = storeFragment.m109434r0().f119347g;
                        Intrinsics.m151743i(subscriptionTrial, "subscriptionTrial");
                        ViewExtensionsKt.m108795p(subscriptionTrial);
                    } else {
                        PurchasesChecker purchasesCheckerM109435d = storeFragment.m109435d();
                        Profile profile = purchasesCheckerM109435d.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
                        UserDto userDto = (UserDto) profile.getUser().getValue();
                        if (userDto == null || (subscriptionEnd = userDto.getSubscriptionEnd()) == null) {
                            zAfter = false;
                        } else {
                            try {
                                zAfter = DateTime.f117260a.m108210k(subscriptionEnd).after(new Date());
                            } catch (NumberFormatException e3) {
                                UserDto userDto2 = (UserDto) profile.getUser().getValue();
                                if (userDto2 == null || (email = userDto2.getEmail()) == null) {
                                    email = "email";
                                }
                                LoggerKt.m108355b(e3, email);
                                zAfter = false;
                            }
                        }
                        if (!zAfter) {
                            final Product product = Product.SUBSCRIPTION;
                            final EncrDataImpl secretPrefs = purchasesCheckerM109435d.getSecretPrefs();
                            if (!((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.store.StoreFragment$onViewCreated$lambda$11$$inlined$isSubscribed$1
                                @Override // kotlin.jvm.functions.Function1
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final Boolean invoke(PurchasesChecker purchasesChecker) {
                                    Intrinsics.m151744j(purchasesChecker, "<this>");
                                    return Boolean.valueOf(secretPrefs.getPreferences().m119168p(product.mo108387e(), false));
                                }
                            }.invoke(purchasesCheckerM109435d)).booleanValue()) {
                                final Product product2 = Product.HALF_YEAR_SUBSCRIPTION;
                                final EncrDataImpl secretPrefs2 = purchasesCheckerM109435d.getSecretPrefs();
                                if (!((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.store.StoreFragment$onViewCreated$lambda$11$$inlined$isSubscribed$2
                                    @Override // kotlin.jvm.functions.Function1
                                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                    public final Boolean invoke(PurchasesChecker purchasesChecker) {
                                        Intrinsics.m151744j(purchasesChecker, "<this>");
                                        return Boolean.valueOf(secretPrefs2.getPreferences().m119168p(product2.mo108387e(), false));
                                    }
                                }.invoke(purchasesCheckerM109435d)).booleanValue()) {
                                    final Product product3 = Product.YEAR_SUBSCRIPTION;
                                    final EncrDataImpl secretPrefs3 = purchasesCheckerM109435d.getSecretPrefs();
                                    if (!((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.store.StoreFragment$onViewCreated$lambda$11$$inlined$isSubscribed$3
                                        @Override // kotlin.jvm.functions.Function1
                                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                        public final Boolean invoke(PurchasesChecker purchasesChecker) {
                                            Intrinsics.m151744j(purchasesChecker, "<this>");
                                            return Boolean.valueOf(secretPrefs3.getPreferences().m119168p(product3.mo108387e(), false));
                                        }
                                    }.invoke(purchasesCheckerM109435d)).booleanValue()) {
                                        final Product product4 = Product.YEAR_SUBSCRIPTION_1;
                                        final EncrDataImpl secretPrefs4 = purchasesCheckerM109435d.getSecretPrefs();
                                        z2 = ((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.store.StoreFragment$onViewCreated$lambda$11$$inlined$isSubscribed$4
                                            @Override // kotlin.jvm.functions.Function1
                                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                            public final Boolean invoke(PurchasesChecker purchasesChecker) {
                                                Intrinsics.m151744j(purchasesChecker, "<this>");
                                                return Boolean.valueOf(secretPrefs4.getPreferences().m119168p(product4.mo108387e(), false));
                                            }
                                        }.invoke(purchasesCheckerM109435d)).booleanValue();
                                    }
                                }
                            }
                        }
                        if (z2) {
                            TextView subscriptionTrial2 = storeFragment.m109434r0().f119347g;
                            Intrinsics.m151743i(subscriptionTrial2, "subscriptionTrial");
                            ViewExtensionsKt.m108795p(subscriptionTrial2);
                        } else {
                            TextView subscriptionTrial3 = storeFragment.m109434r0().f119347g;
                            Intrinsics.m151743i(subscriptionTrial3, "subscriptionTrial");
                            ViewExtensionsKt.m108797r(subscriptionTrial3);
                            storeFragment.m109434r0().f119347g.setText(com.kursx.smartbook.shared.R.string.f117768h7);
                        }
                    }
                    return Unit.f175455a;
                }
            };
            this.f119157l = 1;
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
