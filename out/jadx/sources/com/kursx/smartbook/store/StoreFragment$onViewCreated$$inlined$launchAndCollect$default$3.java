package com.kursx.smartbook.store;

import android.view.View;
import androidx.appcompat.widget.Toolbar;
import com.kursx.smartbook.common.UserDto;
import com.kursx.smartbook.shared.DateTime;
import com.kursx.smartbook.shared.EncrDataImpl;
import com.kursx.smartbook.shared.LoggerKt;
import com.kursx.smartbook.shared.Product;
import com.kursx.smartbook.shared.Profile;
import com.kursx.smartbook.shared.PurchasesChecker;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.Date;
import java.util.List;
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
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¨\u0006\u0003"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "com/kursx/smartbook/shared/extensions/KotlinExtensionsKt$launchAndCollect$2"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.store.StoreFragment$onViewCreated$$inlined$launchAndCollect$default$3", m151441f = "StoreFragment.kt", m151442l = {59}, m151443m = "invokeSuspend")
public final class StoreFragment$onViewCreated$$inlined$launchAndCollect$default$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f119169l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f119170m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ Flow f119171n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ StoreFragment f119172o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ List f119173p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ List f119174q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StoreFragment$onViewCreated$$inlined$launchAndCollect$default$3(Flow flow, Continuation continuation, StoreFragment storeFragment, List list, List list2) {
        super(2, continuation);
        this.f119171n = flow;
        this.f119172o = storeFragment;
        this.f119173p = list;
        this.f119174q = list2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        StoreFragment$onViewCreated$$inlined$launchAndCollect$default$3 storeFragment$onViewCreated$$inlined$launchAndCollect$default$3 = new StoreFragment$onViewCreated$$inlined$launchAndCollect$default$3(this.f119171n, continuation, this.f119172o, this.f119173p, this.f119174q);
        storeFragment$onViewCreated$$inlined$launchAndCollect$default$3.f119170m = obj;
        return storeFragment$onViewCreated$$inlined$launchAndCollect$default$3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((StoreFragment$onViewCreated$$inlined$launchAndCollect$default$3) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f119169l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            final CoroutineScope coroutineScope = (CoroutineScope) this.f119170m;
            Flow flow = this.f119171n;
            final StoreFragment storeFragment = this.f119172o;
            final List list = this.f119173p;
            final List list2 = this.f119174q;
            FlowCollector flowCollector = new FlowCollector() { // from class: com.kursx.smartbook.store.StoreFragment$onViewCreated$$inlined$launchAndCollect$default$3.1
                /* JADX WARN: Code duplicated, block: B:30:0x00b7  */
                /* JADX WARN: Code duplicated, block: B:36:0x00ca  */
                /* JADX WARN: Code duplicated, block: B:50:0x011c  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj2, Continuation continuation) {
                    boolean zAfter;
                    String subscriptionEnd;
                    String email;
                    boolean zAfter2;
                    boolean z2;
                    boolean z3;
                    boolean z4;
                    String subscriptionEnd2;
                    String email2;
                    StoreAdapter storeAdapter = null;
                    String str = "email";
                    boolean z5 = true;
                    if (((Boolean) obj2).booleanValue()) {
                        PurchasesChecker purchasesCheckerM109435d = storeFragment.m109435d();
                        Profile profile = purchasesCheckerM109435d.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
                        UserDto userDto = (UserDto) profile.getUser().getValue();
                        if (userDto == null || (subscriptionEnd2 = userDto.getSubscriptionEnd()) == null) {
                            zAfter2 = false;
                        } else {
                            try {
                                zAfter2 = DateTime.f117260a.m108210k(subscriptionEnd2).after(new Date());
                            } catch (NumberFormatException e3) {
                                UserDto userDto2 = (UserDto) profile.getUser().getValue();
                                if (userDto2 != null && (email2 = userDto2.getEmail()) != null) {
                                    str = email2;
                                }
                                LoggerKt.m108355b(e3, str);
                                zAfter2 = false;
                            }
                        }
                        if (zAfter2) {
                            z2 = true;
                        } else {
                            final Product product = Product.SUBSCRIPTION;
                            final EncrDataImpl secretPrefs = purchasesCheckerM109435d.getSecretPrefs();
                            if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.store.StoreFragment$onViewCreated$lambda$13$$inlined$isPremium$1
                                @Override // kotlin.jvm.functions.Function1
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final Boolean invoke(PurchasesChecker purchasesChecker) {
                                    Intrinsics.m151744j(purchasesChecker, "<this>");
                                    return Boolean.valueOf(secretPrefs.getPreferences().m119168p(product.mo108387e(), false));
                                }
                            }.invoke(purchasesCheckerM109435d)).booleanValue()) {
                                z2 = true;
                            } else {
                                final Product product2 = Product.HALF_YEAR_SUBSCRIPTION;
                                final EncrDataImpl secretPrefs2 = purchasesCheckerM109435d.getSecretPrefs();
                                if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.store.StoreFragment$onViewCreated$lambda$13$$inlined$isPremium$2
                                    @Override // kotlin.jvm.functions.Function1
                                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                    public final Boolean invoke(PurchasesChecker purchasesChecker) {
                                        Intrinsics.m151744j(purchasesChecker, "<this>");
                                        return Boolean.valueOf(secretPrefs2.getPreferences().m119168p(product2.mo108387e(), false));
                                    }
                                }.invoke(purchasesCheckerM109435d)).booleanValue()) {
                                    z2 = true;
                                } else {
                                    final Product product3 = Product.YEAR_SUBSCRIPTION;
                                    final EncrDataImpl secretPrefs3 = purchasesCheckerM109435d.getSecretPrefs();
                                    if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.store.StoreFragment$onViewCreated$lambda$13$$inlined$isPremium$3
                                        @Override // kotlin.jvm.functions.Function1
                                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                        public final Boolean invoke(PurchasesChecker purchasesChecker) {
                                            Intrinsics.m151744j(purchasesChecker, "<this>");
                                            return Boolean.valueOf(secretPrefs3.getPreferences().m119168p(product3.mo108387e(), false));
                                        }
                                    }.invoke(purchasesCheckerM109435d)).booleanValue()) {
                                        z2 = true;
                                    } else {
                                        final Product product4 = Product.YEAR_SUBSCRIPTION_1;
                                        final EncrDataImpl secretPrefs4 = purchasesCheckerM109435d.getSecretPrefs();
                                        if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.store.StoreFragment$onViewCreated$lambda$13$$inlined$isPremium$4
                                            @Override // kotlin.jvm.functions.Function1
                                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                            public final Boolean invoke(PurchasesChecker purchasesChecker) {
                                                Intrinsics.m151744j(purchasesChecker, "<this>");
                                                return Boolean.valueOf(secretPrefs4.getPreferences().m119168p(product4.mo108387e(), false));
                                            }
                                        }.invoke(purchasesCheckerM109435d)).booleanValue()) {
                                            z2 = true;
                                        } else {
                                            z2 = false;
                                        }
                                    }
                                }
                            }
                        }
                        if (!z2) {
                            final Product product5 = Product.PREMIUM;
                            Product product6 = Product.OFFLINE;
                            if (product5 == product6 && purchasesCheckerM109435d.getRegionManager().m108431m()) {
                                z3 = true;
                            } else {
                                final EncrDataImpl secretPrefs5 = purchasesCheckerM109435d.getSecretPrefs();
                                if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.store.StoreFragment$onViewCreated$lambda$13$$inlined$isPremium$5
                                    @Override // kotlin.jvm.functions.Function1
                                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                    public final Boolean invoke(PurchasesChecker purchasesChecker) {
                                        Intrinsics.m151744j(purchasesChecker, "<this>");
                                        return Boolean.valueOf(secretPrefs5.getPreferences().m119168p(product5.mo108387e(), false));
                                    }
                                }.invoke(purchasesCheckerM109435d)).booleanValue() || ((Boolean) purchasesCheckerM109435d.getSecretPrefs().m108259n(product5).invoke(purchasesCheckerM109435d)).booleanValue()) {
                                    z3 = true;
                                } else {
                                    final Profile profile2 = purchasesCheckerM109435d.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
                                    if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.store.StoreFragment$onViewCreated$lambda$13$$inlined$isPremium$6
                                        @Override // kotlin.jvm.functions.Function1
                                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                        public final Boolean invoke(PurchasesChecker purchasesChecker) {
                                            String purchases;
                                            List listO0;
                                            Intrinsics.m151744j(purchasesChecker, "<this>");
                                            UserDto userDto3 = (UserDto) profile2.getUser().getValue();
                                            return Boolean.valueOf((userDto3 == null || (purchases = userDto3.getPurchases()) == null || (listO0 = StringsKt.m157995O0(purchases, new String[]{StringUtils.COMMA}, false, 0, 6, null)) == null) ? false : listO0.contains(product5.mo108386d()));
                                        }
                                    }.invoke(purchasesCheckerM109435d)).booleanValue()) {
                                        z3 = true;
                                    } else {
                                        z3 = false;
                                    }
                                }
                            }
                            if (!z3) {
                                final Product product7 = Product.REWORD_PREMIUM;
                                if (product7 == product6 && purchasesCheckerM109435d.getRegionManager().m108431m()) {
                                    z4 = true;
                                } else {
                                    final EncrDataImpl secretPrefs6 = purchasesCheckerM109435d.getSecretPrefs();
                                    if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.store.StoreFragment$onViewCreated$lambda$13$$inlined$isPremium$7
                                        @Override // kotlin.jvm.functions.Function1
                                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                        public final Boolean invoke(PurchasesChecker purchasesChecker) {
                                            Intrinsics.m151744j(purchasesChecker, "<this>");
                                            return Boolean.valueOf(secretPrefs6.getPreferences().m119168p(product7.mo108387e(), false));
                                        }
                                    }.invoke(purchasesCheckerM109435d)).booleanValue() || ((Boolean) purchasesCheckerM109435d.getSecretPrefs().m108259n(product7).invoke(purchasesCheckerM109435d)).booleanValue()) {
                                        z4 = true;
                                    } else {
                                        final Profile profile3 = purchasesCheckerM109435d.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
                                        if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.store.StoreFragment$onViewCreated$lambda$13$$inlined$isPremium$8
                                            @Override // kotlin.jvm.functions.Function1
                                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                            public final Boolean invoke(PurchasesChecker purchasesChecker) {
                                                String purchases;
                                                List listO0;
                                                Intrinsics.m151744j(purchasesChecker, "<this>");
                                                UserDto userDto3 = (UserDto) profile3.getUser().getValue();
                                                return Boolean.valueOf((userDto3 == null || (purchases = userDto3.getPurchases()) == null || (listO0 = StringsKt.m157995O0(purchases, new String[]{StringUtils.COMMA}, false, 0, 6, null)) == null) ? false : listO0.contains(product7.mo108386d()));
                                            }
                                        }.invoke(purchasesCheckerM109435d)).booleanValue()) {
                                            z4 = true;
                                        } else {
                                            z4 = false;
                                        }
                                    }
                                }
                                if (!z4) {
                                    z5 = false;
                                }
                            }
                        }
                        if (z5) {
                            storeFragment.m109434r0().f119348h.setSubtitle(com.kursx.smartbook.shared.R.string.f117919y5);
                        }
                        storeFragment.m109434r0().f119348h.setTitle(com.kursx.smartbook.shared.R.string.f117591O5);
                        Toolbar toolbar = storeFragment.m109434r0().f119348h;
                        Intrinsics.m151743i(toolbar, "toolbar");
                        ViewExtensionsKt.m108797r(toolbar);
                        storeFragment.m109434r0().f119348h.setNavigationIcon(com.kursx.smartbook.res.R.drawable.f114243c);
                        Toolbar toolbar2 = storeFragment.m109434r0().f119348h;
                        final StoreFragment storeFragment2 = storeFragment;
                        toolbar2.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.store.StoreFragment$onViewCreated$5$1
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                storeFragment2.restrictedAccessFlow.setValue(Boolean.FALSE);
                            }
                        });
                        StoreFragment storeFragment3 = storeFragment;
                        StoreAdapter storeAdapter2 = storeFragment3.listAdapter;
                        if (storeAdapter2 == null) {
                            Intrinsics.m151734B("listAdapter");
                        } else {
                            storeAdapter = storeAdapter2;
                        }
                        storeFragment3.m109403K0(storeAdapter, list);
                    } else {
                        storeFragment.m109434r0().f119348h.setTitle(com.kursx.smartbook.shared.R.string.f117701a7);
                        PurchasesChecker purchasesCheckerM109435d2 = storeFragment.m109435d();
                        Profile profile4 = purchasesCheckerM109435d2.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
                        UserDto userDto3 = (UserDto) profile4.getUser().getValue();
                        if (userDto3 == null || (subscriptionEnd = userDto3.getSubscriptionEnd()) == null) {
                            zAfter = false;
                        } else {
                            try {
                                zAfter = DateTime.f117260a.m108210k(subscriptionEnd).after(new Date());
                            } catch (NumberFormatException e4) {
                                UserDto userDto4 = (UserDto) profile4.getUser().getValue();
                                if (userDto4 != null && (email = userDto4.getEmail()) != null) {
                                    str = email;
                                }
                                LoggerKt.m108355b(e4, str);
                                zAfter = false;
                            }
                        }
                        if (!zAfter) {
                            final Product product8 = Product.SUBSCRIPTION;
                            final EncrDataImpl secretPrefs7 = purchasesCheckerM109435d2.getSecretPrefs();
                            if (!((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.store.StoreFragment$onViewCreated$lambda$13$$inlined$isSubscribed$1
                                @Override // kotlin.jvm.functions.Function1
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final Boolean invoke(PurchasesChecker purchasesChecker) {
                                    Intrinsics.m151744j(purchasesChecker, "<this>");
                                    return Boolean.valueOf(secretPrefs7.getPreferences().m119168p(product8.mo108387e(), false));
                                }
                            }.invoke(purchasesCheckerM109435d2)).booleanValue()) {
                                final Product product9 = Product.HALF_YEAR_SUBSCRIPTION;
                                final EncrDataImpl secretPrefs8 = purchasesCheckerM109435d2.getSecretPrefs();
                                if (!((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.store.StoreFragment$onViewCreated$lambda$13$$inlined$isSubscribed$2
                                    @Override // kotlin.jvm.functions.Function1
                                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                    public final Boolean invoke(PurchasesChecker purchasesChecker) {
                                        Intrinsics.m151744j(purchasesChecker, "<this>");
                                        return Boolean.valueOf(secretPrefs8.getPreferences().m119168p(product9.mo108387e(), false));
                                    }
                                }.invoke(purchasesCheckerM109435d2)).booleanValue()) {
                                    final Product product10 = Product.YEAR_SUBSCRIPTION;
                                    final EncrDataImpl secretPrefs9 = purchasesCheckerM109435d2.getSecretPrefs();
                                    if (!((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.store.StoreFragment$onViewCreated$lambda$13$$inlined$isSubscribed$3
                                        @Override // kotlin.jvm.functions.Function1
                                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                        public final Boolean invoke(PurchasesChecker purchasesChecker) {
                                            Intrinsics.m151744j(purchasesChecker, "<this>");
                                            return Boolean.valueOf(secretPrefs9.getPreferences().m119168p(product10.mo108387e(), false));
                                        }
                                    }.invoke(purchasesCheckerM109435d2)).booleanValue()) {
                                        final Product product11 = Product.YEAR_SUBSCRIPTION_1;
                                        final EncrDataImpl secretPrefs10 = purchasesCheckerM109435d2.getSecretPrefs();
                                        if (!((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.store.StoreFragment$onViewCreated$lambda$13$$inlined$isSubscribed$4
                                            @Override // kotlin.jvm.functions.Function1
                                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                            public final Boolean invoke(PurchasesChecker purchasesChecker) {
                                                Intrinsics.m151744j(purchasesChecker, "<this>");
                                                return Boolean.valueOf(secretPrefs10.getPreferences().m119168p(product11.mo108387e(), false));
                                            }
                                        }.invoke(purchasesCheckerM109435d2)).booleanValue()) {
                                            z5 = false;
                                        }
                                    }
                                }
                            }
                        }
                        if (z5) {
                            storeFragment.m109434r0().f119348h.setSubtitle(com.kursx.smartbook.shared.R.string.f117919y5);
                        }
                        if (storeFragment.requireActivity() instanceof StoreActivity) {
                            Toolbar toolbar3 = storeFragment.m109434r0().f119348h;
                            final StoreFragment storeFragment4 = storeFragment;
                            toolbar3.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.store.StoreFragment$onViewCreated$5$2
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    storeFragment4.requireActivity().finish();
                                }
                            });
                            storeFragment.m109434r0().f119348h.setNavigationIcon(com.kursx.smartbook.res.R.drawable.f114243c);
                        } else {
                            Toolbar toolbar4 = storeFragment.m109434r0().f119348h;
                            Intrinsics.m151743i(toolbar4, "toolbar");
                            ViewExtensionsKt.m108795p(toolbar4);
                        }
                        StoreFragment storeFragment5 = storeFragment;
                        StoreAdapter storeAdapter3 = storeFragment5.listAdapter;
                        if (storeAdapter3 == null) {
                            Intrinsics.m151734B("listAdapter");
                        } else {
                            storeAdapter = storeAdapter3;
                        }
                        storeFragment5.m109404L0(storeAdapter, list2);
                    }
                    return Unit.f175455a;
                }
            };
            this.f119169l = 1;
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
