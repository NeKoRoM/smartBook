package ru.yoomoney.sdk.kassa.payments.extensions;

import android.content.Context;
import android.content.pm.PackageManager;
import android.util.Log;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import ru.yoomoney.sdk.kassa.payments.R;
import ru.yoomoney.sdk.kassa.payments.metrics.AbstractC27336o0;
import ru.yoomoney.sdk.kassa.payments.metrics.C27338p0;
import ru.yoomoney.sdk.kassa.payments.metrics.C27340q0;
import ru.yoomoney.sdk.kassa.payments.metrics.C27342r0;
import ru.yoomoney.sdk.kassa.payments.metrics.C27344s0;
import ru.yoomoney.sdk.kassa.payments.metrics.C27348u0;
import ru.yoomoney.sdk.kassa.payments.metrics.C27350v0;
import ru.yoomoney.sdk.kassa.payments.metrics.C27352w0;
import ru.yoomoney.sdk.kassa.payments.metrics.C27354x0;
import ru.yoomoney.sdk.kassa.payments.metrics.C27356y0;
import ru.yoomoney.sdk.kassa.payments.model.AbstractC27367a0;
import ru.yoomoney.sdk.kassa.payments.model.AbstractWallet;
import ru.yoomoney.sdk.kassa.payments.model.BankCardPaymentOption;
import ru.yoomoney.sdk.kassa.payments.model.C27421y;
import ru.yoomoney.sdk.kassa.payments.model.LinkedCard;
import ru.yoomoney.sdk.kassa.payments.model.PaymentIdCscConfirmation;
import ru.yoomoney.sdk.kassa.payments.model.SBP;
import ru.yoomoney.sdk.kassa.payments.model.SberBank;
import ru.yoomoney.sdk.kassa.payments.model.SberPayParticipants;
import ru.yoomoney.sdk.kassa.payments.model.Wallet;
import spay.sdk.view.SPayButton;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.extensions.g */
/* JADX INFO: loaded from: classes4.dex */
@JvmName
@SourceDebugExtension
public final class C27266g {

    /* JADX INFO: renamed from: a */
    public static final String f192604a = AbstractC27367a0.class.getSimpleName();

    /* JADX INFO: renamed from: a */
    public static final CharSequence m167002a(AbstractC27367a0 abstractC27367a0, Context context) {
        CharSequence text;
        String str;
        Intrinsics.m151744j(abstractC27367a0, "<this>");
        Intrinsics.m151744j(context, "context");
        if (abstractC27367a0 instanceof BankCardPaymentOption) {
            text = context.getText(R.string.f191521l0);
            str = "context.getText(R.string…_payment_option_new_card)";
        } else if ((abstractC27367a0 instanceof Wallet) || (abstractC27367a0 instanceof AbstractWallet)) {
            text = context.getText(R.string.f191523m0);
            str = "context.getText(R.string…_payment_option_yoomoney)";
        } else {
            if (abstractC27367a0 instanceof LinkedCard) {
                LinkedCard linkedCard = (LinkedCard) abstractC27367a0;
                String name = linkedCard.getName();
                if (name == null || name.length() == 0) {
                    name = null;
                }
                if (name != null) {
                    return name;
                }
                return "•••• " + StringsKt.m158070F1(linkedCard.getPan(), 4);
            }
            if (abstractC27367a0 instanceof SberBank) {
                text = context.getText(R.string.f191537t0);
                str = "context.getText(R.string.ym_sberbank)";
            } else if (abstractC27367a0 instanceof PaymentIdCscConfirmation) {
                text = context.getText(R.string.f191535s0);
                str = "context.getText(R.string.ym_saved_card)";
            } else {
                if (!(abstractC27367a0 instanceof SBP)) {
                    throw new NoWhenBranchMatchedException();
                }
                text = context.getText(R.string.f191539u0);
                str = "context.getText(R.string.ym_sbp)";
            }
        }
        Intrinsics.m151743i(text, str);
        return text;
    }

    /* JADX INFO: renamed from: b */
    public static final AbstractC27336o0 m167003b(AbstractC27367a0 abstractC27367a0, Context context, C27421y c27421y) {
        Intrinsics.m151744j(abstractC27367a0, "<this>");
        Intrinsics.m151744j(context, "context");
        SPayButton sPayButton = new SPayButton(context, null);
        if (abstractC27367a0 instanceof Wallet ? true : abstractC27367a0 instanceof AbstractWallet) {
            return new C27356y0();
        }
        if (abstractC27367a0 instanceof LinkedCard) {
            return new C27340q0();
        }
        if (abstractC27367a0 instanceof BankCardPaymentOption) {
            if (c27421y == null || !c27421y.f192818f) {
                return c27421y != null ? new C27342r0() : new C27338p0();
            }
            return new C27344s0();
        }
        if (!(abstractC27367a0 instanceof SberBank)) {
            if (abstractC27367a0 instanceof PaymentIdCscConfirmation) {
                return new C27348u0();
            }
            if (abstractC27367a0 instanceof SBP) {
                return new C27350v0();
            }
            throw new NoWhenBranchMatchedException();
        }
        String msg = "is ready: " + sPayButton.isReadyForSPaySdk();
        Intrinsics.m151744j(msg, "msg");
        Log.i("YoomoneySberPaySdk", msg);
        return ((SberBank) abstractC27367a0).canPayWithSberPay(context, sPayButton.isReadyForSPaySdk()) ? new C27352w0() : new C27354x0();
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m167004c(Context context, String shopId, boolean z2, SberPayParticipants sberPayParticipants) {
        Intrinsics.m151744j(shopId, "shopId");
        if (!(sberPayParticipants != null && sberPayParticipants.isOnlyForParticipants() && sberPayParticipants.getIds().contains(shopId)) && (sberPayParticipants == null || sberPayParticipants.isOnlyForParticipants())) {
            String packageName = z2 ? "ru.sberbankmobile_alpha" : "ru.sberbankmobile";
            Intrinsics.m151744j(context, "context");
            Intrinsics.m151744j(packageName, "packageName");
            try {
                context.getPackageManager().getPackageInfo(packageName, 0);
                return true;
            } catch (PackageManager.NameNotFoundException unused) {
                return false;
            }
        }
        SPayButton sPayButton = new SPayButton(context, null);
        String msg = "is ready: " + sPayButton.isReadyForSPaySdk();
        Intrinsics.m151744j(msg, "msg");
        Log.i("YoomoneySberPaySdk", msg);
        return sPayButton.isReadyForSPaySdk();
    }
}
