package ru.yoomoney.sdk.kassa.payments.navigation;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import androidx.core.os.BundleKt;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ru.yoomoney.sdk.kassa.payments.R;
import ru.yoomoney.sdk.kassa.payments.checkoutParameters.Amount;
import ru.yoomoney.sdk.kassa.payments.checkoutParameters.PaymentMethodType;
import ru.yoomoney.sdk.kassa.payments.confirmation.sberpay.C27060q;
import ru.yoomoney.sdk.kassa.payments.confirmation.sbp.C27086q;
import ru.yoomoney.sdk.kassa.payments.contract.C27101d0;
import ru.yoomoney.sdk.kassa.payments.model.AbstractC27367a0;
import ru.yoomoney.sdk.kassa.payments.model.AbstractC27418v0;
import ru.yoomoney.sdk.kassa.payments.model.BankCardPaymentOption;
import ru.yoomoney.sdk.kassa.payments.model.C27421y;
import ru.yoomoney.sdk.kassa.payments.model.LinkedCard;
import ru.yoomoney.sdk.kassa.payments.model.PaymentIdCscConfirmation;
import ru.yoomoney.sdk.kassa.payments.model.SBP;
import ru.yoomoney.sdk.kassa.payments.model.SberBank;
import ru.yoomoney.sdk.kassa.payments.p472ui.BottomSheetFragmentTransition;
import ru.yoomoney.sdk.kassa.payments.p472ui.CheckoutActivityKt;
import ru.yoomoney.sdk.kassa.payments.p472ui.ContextExtensionsKt;
import ru.yoomoney.sdk.kassa.payments.p472ui.model.StartScreenData;
import ru.yoomoney.sdk.kassa.payments.payment.sbp.C27506c;
import ru.yoomoney.sdk.kassa.payments.payment.tokenize.AbstractC27521c;
import ru.yoomoney.sdk.kassa.payments.paymentAuth.C27610y0;
import ru.yoomoney.sdk.kassa.payments.paymentOptionList.AbstractC27646h;
import ru.yoomoney.sdk.kassa.payments.paymentOptionList.C27666m;
import ru.yoomoney.sdk.kassa.payments.tokenize.C27760w;
import ru.yoomoney.sdk.kassa.payments.unbind.C27814u;
import ru.yoomoney.sdk.kassa.payments.userAuth.AbstractC27824c;
import ru.yoomoney.sdk.kassa.payments.userAuth.C27821a0;
import ru.yoomoney.sdk.kassa.payments.utils.C27871f;
import ru.yoomoney.sdk.march.RuntimeViewModel;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.navigation.a */
/* JADX INFO: loaded from: classes11.dex */
@SourceDebugExtension
public final class C27423a implements InterfaceC27425c {

    /* JADX INFO: renamed from: a */
    public final Context f192827a;

    /* JADX INFO: renamed from: b */
    public final boolean f192828b;

    /* JADX INFO: renamed from: c */
    public FragmentManager f192829c;

    /* JADX INFO: renamed from: d */
    public FragmentActivity f192830d;

    public C27423a(Context context, boolean z2) {
        Intrinsics.m151744j(context, "context");
        this.f192827a = context;
        this.f192828b = z2;
    }

    @Override // ru.yoomoney.sdk.kassa.payments.navigation.InterfaceC27425c
    /* JADX INFO: renamed from: a */
    public final void mo167041a() {
        this.f192829c = null;
        this.f192830d = null;
    }

    @Override // ru.yoomoney.sdk.kassa.payments.navigation.InterfaceC27425c
    /* JADX INFO: renamed from: a */
    public final void mo167042a(Fragment fragment) {
        Intrinsics.m151744j(fragment, "fragment");
        this.f192829c = fragment.getChildFragmentManager();
        this.f192830d = fragment.requireActivity();
    }

    @Override // ru.yoomoney.sdk.kassa.payments.navigation.InterfaceC27425c
    /* JADX INFO: renamed from: b */
    public final void mo167043b(AbstractC27426d screen) {
        C27814u c27814u;
        PaymentMethodType paymentMethodType;
        List listM30943B0;
        Intrinsics.m151744j(screen, "screen");
        if (C27871f.m167198a(this.f192827a) && this.f192828b) {
            Log.d(C27424b.f192831a, "Navigating to " + screen);
        }
        FragmentManager fragmentManager = this.f192829c;
        fragmentManager = null;
        FragmentManager fragmentManager2 = null;
        Fragment fragment = (fragmentManager == null || (listM30943B0 = fragmentManager.m30943B0()) == null) ? null : (Fragment) CollectionsKt.m151095I0(listM30943B0);
        if (screen instanceof AbstractC27426d.b) {
            if (fragment == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            int i3 = C27101d0.f192037n;
            AbstractC27426d.b bVar = (AbstractC27426d.b) screen;
            int i4 = bVar.f192834a;
            String str = bVar.f192835b;
            C27101d0 c27101d0 = new C27101d0();
            c27101d0.setArguments(BundleKt.m27422b(TuplesKt.m150704a("PAYMENT_METHOD_ID", Integer.valueOf(i4)), TuplesKt.m150704a("INSTRUMENT_ID", str)));
            m167045d(fragment, c27101d0, "contractFragment");
            return;
        }
        if (screen instanceof AbstractC27426d.e) {
            FragmentManager fragmentManager3 = this.f192829c;
            if (fragmentManager3 != null) {
                Fragment fragmentM31016m0 = fragmentManager3.m31016m0("paymentOptionListFragment");
                Intrinsics.m151742h(fragmentM31016m0, "null cannot be cast to non-null type ru.yoomoney.sdk.kassa.payments.paymentOptionList.PaymentOptionListFragment");
                C27666m c27666m = (C27666m) fragmentM31016m0;
                if (c27666m.isHidden()) {
                    if (!fragmentManager3.m30991W0() && c27666m.isAdded()) {
                        fragmentManager2 = fragmentManager3;
                    }
                    if (fragmentManager2 != null) {
                        fragmentManager2.m31009j1();
                    }
                }
                c27666m.m167131a0().m167267j(AbstractC27646h.d.f193537a);
                return;
            }
            return;
        }
        if (screen instanceof AbstractC27426d.c) {
            FragmentManager fragmentManager4 = this.f192829c;
            Fragment fragmentM31016m1 = fragmentManager4 != null ? fragmentManager4.m31016m0("authFragment") : null;
            C27821a0 c27821a0 = fragmentM31016m1 instanceof C27821a0 ? (C27821a0) fragmentM31016m1 : null;
            if (c27821a0 != null) {
                RuntimeViewModel runtimeViewModel = (RuntimeViewModel) c27821a0.f194023i.getValue();
                FragmentActivity fragmentActivityRequireActivity = c27821a0.requireActivity();
                Intrinsics.m151743i(fragmentActivityRequireActivity, "requireActivity()");
                Intent intent = (Intent) c27821a0.f194022h.getValue();
                Intrinsics.m151744j(fragmentActivityRequireActivity, "<this>");
                Intrinsics.m151744j(intent, "intent");
                List<ResolveInfo> listQueryIntentActivities = fragmentActivityRequireActivity.getPackageManager().queryIntentActivities(intent, 65536);
                Intrinsics.m151743i(listQueryIntentActivities, "packageManager.queryInte…nager.MATCH_DEFAULT_ONLY)");
                runtimeViewModel.m167267j(new AbstractC27824c.f(true ^ listQueryIntentActivities.isEmpty()));
                return;
            }
            return;
        }
        if (screen instanceof AbstractC27426d.i) {
            if (fragment == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            int i5 = C27760w.f193887h;
            AbstractC27521c tokenizeInputModel = ((AbstractC27426d.i) screen).f192848a;
            Intrinsics.m151744j(tokenizeInputModel, "tokenizeInputModel");
            C27760w c27760w = new C27760w();
            Bundle bundle = new Bundle();
            bundle.putParcelable("tokenizeInputModel", tokenizeInputModel);
            c27760w.setArguments(bundle);
            m167045d(fragment, c27760w, "tokenizeFragment");
            return;
        }
        if (screen instanceof AbstractC27426d.k) {
            AbstractC27426d.k kVar = (AbstractC27426d.k) screen;
            Intent intentPutExtra = new Intent().putExtra(CheckoutActivityKt.EXTRA_PAYMENT_TOKEN, kVar.f192852a.f193172a);
            AbstractC27367a0 abstractC27367a0 = kVar.f192852a.f193173b;
            Intrinsics.m151744j(abstractC27367a0, "<this>");
            if (abstractC27367a0 instanceof BankCardPaymentOption) {
                paymentMethodType = PaymentMethodType.BANK_CARD;
            } else if (abstractC27367a0 instanceof AbstractC27418v0) {
                paymentMethodType = PaymentMethodType.YOO_MONEY;
            } else if (abstractC27367a0 instanceof SberBank) {
                paymentMethodType = PaymentMethodType.SBERBANK;
            } else if (abstractC27367a0 instanceof SBP) {
                paymentMethodType = PaymentMethodType.SBP;
            } else {
                if (!(abstractC27367a0 instanceof PaymentIdCscConfirmation)) {
                    throw new NoWhenBranchMatchedException();
                }
                paymentMethodType = PaymentMethodType.BANK_CARD;
            }
            Intent intentPutExtra2 = intentPutExtra.putExtra("ru.yoomoney.sdk.kassa.payments.extra.PAYMENT_METHOD_TYPE", paymentMethodType);
            Intrinsics.m151743i(intentPutExtra2, "Intent()\n               …putModel.option.toType())");
            FragmentActivity fragmentActivity = this.f192830d;
            if (fragmentActivity != null) {
                fragmentActivity.setResult(-1, intentPutExtra2);
                fragmentActivity.finish();
                return;
            }
            return;
        }
        if (screen instanceof AbstractC27426d.j) {
            FragmentActivity fragmentActivity2 = this.f192830d;
            if (fragmentActivity2 != null) {
                fragmentActivity2.setResult(0);
                fragmentActivity2.finish();
                return;
            }
            return;
        }
        if (screen instanceof AbstractC27426d.d) {
            if (fragment == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            int i6 = C27610y0.f193418k;
            AbstractC27426d.d dVar = (AbstractC27426d.d) screen;
            Amount amount = dVar.f192840a;
            boolean z2 = dVar.f192841b;
            Intrinsics.m151744j(amount, "amount");
            C27610y0 c27610y0 = new C27610y0();
            Bundle bundle2 = new Bundle();
            bundle2.putParcelable("ru.yoomoney.sdk.kassa.payments.impl.paymentAuth.AMOUNT_KEY", amount);
            bundle2.putBoolean("ru.yoomoney.sdk.kassa.payments.impl.paymentAuth.LINK_WALLET_KEY", z2);
            c27610y0.setArguments(bundle2);
            m167045d(fragment, c27610y0, "paymentAuthFragment");
            return;
        }
        if (screen instanceof AbstractC27426d.m) {
            if (fragment == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            int i7 = C27814u.f193991i;
            AbstractC27367a0 abstractC27367a1 = ((AbstractC27426d.m) screen).f192855a;
            Intrinsics.m151742h(abstractC27367a1, "null cannot be cast to non-null type ru.yoomoney.sdk.kassa.payments.model.LinkedCard");
            LinkedCard linkedCard = (LinkedCard) abstractC27367a1;
            Intrinsics.m151744j(linkedCard, "linkedCard");
            c27814u = new C27814u();
            Bundle bundle3 = new Bundle();
            bundle3.putParcelable("ru.yoomoney.sdk.kassa.payments.unbind.PAYMENT_OPTION_LINKED_CARD", linkedCard);
            c27814u.setArguments(bundle3);
        } else {
            if (!(screen instanceof AbstractC27426d.l)) {
                if (screen instanceof AbstractC27426d.f) {
                    if (fragment == null) {
                        throw new IllegalArgumentException("Required value was null.");
                    }
                    int i8 = C27086q.f191967i;
                    ((AbstractC27426d.f) screen).getClass();
                    Intrinsics.m151744j(null, "confirmationData");
                    C27086q c27086q = new C27086q();
                    Bundle bundle4 = new Bundle();
                    bundle4.putString("ru.yoomoney.sdk.kassa.payments.confirmation.CONFIRMATION_DATA", null);
                    c27086q.setArguments(bundle4);
                    throw null;
                }
                if (screen instanceof AbstractC27426d.g ? true : Intrinsics.m151739e(screen, AbstractC27426d.h.f192847a)) {
                    FragmentActivity fragmentActivity3 = this.f192830d;
                    if (fragmentActivity3 != null) {
                        fragmentActivity3.setResult(-1);
                        fragmentActivity3.finish();
                        return;
                    }
                    return;
                }
                if (screen instanceof AbstractC27426d.a) {
                    if (fragment == null) {
                        throw new IllegalArgumentException("Required value was null.");
                    }
                    int i9 = C27506c.f193069r;
                    AbstractC27426d.a aVar = (AbstractC27426d.a) screen;
                    String confirmationUrl = aVar.f192832a;
                    String paymentId = aVar.f192833b;
                    Intrinsics.m151744j(confirmationUrl, "confirmationUrl");
                    Intrinsics.m151744j(paymentId, "paymentId");
                    C27506c c27506c = new C27506c();
                    c27506c.setArguments(BundleKt.m27422b(TuplesKt.m150704a("CONFIRMATION_URL_KEY", confirmationUrl), TuplesKt.m150704a("PAYMENT_ID_KEY", paymentId)));
                    m167045d(fragment, c27506c, "listBanksFragment");
                    return;
                }
                return;
            }
            if (fragment == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            int i10 = C27814u.f193991i;
            C27421y instrumentBankCard = ((AbstractC27426d.l) screen).f192853a;
            Intrinsics.m151744j(instrumentBankCard, "instrumentBankCard");
            c27814u = new C27814u();
            Bundle bundle5 = new Bundle();
            bundle5.putParcelable("ru.yoomoney.sdk.kassa.payments.unbind.PAYMENT_OPTION_INSTRUMENT", instrumentBankCard);
            c27814u.setArguments(bundle5);
        }
        m167045d(fragment, c27814u, "unbindCardFragment");
    }

    @Override // ru.yoomoney.sdk.kassa.payments.navigation.InterfaceC27425c
    /* JADX INFO: renamed from: c */
    public final void mo167044c(StartScreenData startScreenData, Bundle bundle) {
        Intrinsics.m151744j(startScreenData, "startScreenData");
        if (bundle != null) {
            return;
        }
        if (startScreenData instanceof StartScreenData.SBPConfirmationData) {
            StartScreenData.SBPConfirmationData sBPConfirmationData = (StartScreenData.SBPConfirmationData) startScreenData;
            if (sBPConfirmationData.getConfirmationData().length() > 0) {
                String confirmationData = sBPConfirmationData.getConfirmationData();
                FragmentManager fragmentManager = this.f192829c;
                if (fragmentManager != null) {
                    FragmentTransaction inTransaction$lambda$0 = fragmentManager.m31024q();
                    Intrinsics.m151743i(inTransaction$lambda$0, "inTransaction$lambda$0");
                    int i3 = R.id.f191403z;
                    int i4 = C27086q.f191967i;
                    Intrinsics.m151744j(confirmationData, "confirmationData");
                    C27086q c27086q = new C27086q();
                    Bundle bundle2 = new Bundle();
                    bundle2.putString("ru.yoomoney.sdk.kassa.payments.confirmation.CONFIRMATION_DATA", confirmationData);
                    c27086q.setArguments(bundle2);
                    inTransaction$lambda$0.m31133c(i3, c27086q, "confirmationSBPFragment");
                    inTransaction$lambda$0.mo30759k();
                    return;
                }
                return;
            }
        }
        if (startScreenData instanceof StartScreenData.SberPayConfirmationData) {
            StartScreenData.SberPayConfirmationData sberPayConfirmationData = (StartScreenData.SberPayConfirmationData) startScreenData;
            if (sberPayConfirmationData.getConfirmationData().length() > 0) {
                String confirmationData2 = sberPayConfirmationData.getConfirmationData();
                String shopId = sberPayConfirmationData.getShopId();
                FragmentManager fragmentManager2 = this.f192829c;
                if (fragmentManager2 != null) {
                    FragmentTransaction inTransaction$lambda$1 = fragmentManager2.m31024q();
                    Intrinsics.m151743i(inTransaction$lambda$1, "inTransaction$lambda$0");
                    int i5 = R.id.f191403z;
                    int i6 = C27060q.f191872l;
                    Intrinsics.m151744j(confirmationData2, "confirmationData");
                    Intrinsics.m151744j(shopId, "shopId");
                    C27060q c27060q = new C27060q();
                    Bundle bundle3 = new Bundle();
                    bundle3.putString("CONFIRMATION_DATA", confirmationData2);
                    bundle3.putString("SHOP_ID", shopId);
                    c27060q.setArguments(bundle3);
                    inTransaction$lambda$1.m31133c(i5, c27060q, "confirmationSberPayFragment");
                    inTransaction$lambda$1.mo30759k();
                    return;
                }
                return;
            }
        }
        if (startScreenData instanceof StartScreenData.BaseScreenData) {
            StartScreenData.BaseScreenData baseScreenData = (StartScreenData.BaseScreenData) startScreenData;
            FragmentManager fragmentManager3 = this.f192829c;
            if (fragmentManager3 != null) {
                FragmentTransaction inTransaction$lambda$2 = fragmentManager3.m31024q();
                Intrinsics.m151743i(inTransaction$lambda$2, "inTransaction$lambda$0");
                if (baseScreenData.getPaymentMethodType().contains(PaymentMethodType.YOO_MONEY)) {
                    inTransaction$lambda$2.m31133c(R.id.f191330f, new C27821a0(), "authFragment");
                }
                int i7 = R.id.f191403z;
                int i8 = C27666m.f193633n;
                String paymentMethodId = baseScreenData.getPaymentMethodId();
                C27666m c27666m = new C27666m();
                c27666m.setArguments(BundleKt.m27422b(TuplesKt.m150704a("PAYMENT_METHOD_ID", paymentMethodId)));
                inTransaction$lambda$2.m31133c(i7, c27666m, "paymentOptionListFragment");
                inTransaction$lambda$2.mo30759k();
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m167045d(Fragment fragment, Fragment fragment2, String str) {
        FragmentTransaction fragmentTransactionM31024q;
        FragmentTransaction fragmentTransactionM31138h;
        View viewRequireView = fragment.requireView();
        Intrinsics.m151743i(viewRequireView, "fromFragment.requireView()");
        FragmentManager fragmentManager = this.f192829c;
        if (fragmentManager == null || (fragmentTransactionM31024q = fragmentManager.m31024q()) == null) {
            return;
        }
        Context contextRequireContext = fragment.requireContext();
        Intrinsics.m151743i(contextRequireContext, "fromFragment.requireContext()");
        if (!ContextExtensionsKt.isTablet(contextRequireContext)) {
            fragmentTransactionM31024q.m31137g(viewRequireView, viewRequireView.getTransitionName());
            fragmentTransactionM31024q.m31144x(true);
            fragment2.setSharedElementEnterTransition(new BottomSheetFragmentTransition());
        }
        FragmentTransaction fragmentTransactionM31142t = fragmentTransactionM31024q.m31142t(R.id.f191403z, fragment2, str);
        if (fragmentTransactionM31142t == null || (fragmentTransactionM31138h = fragmentTransactionM31142t.m31138h(fragment2.getClass().getName())) == null) {
            return;
        }
        fragmentTransactionM31138h.mo30758j();
    }
}
