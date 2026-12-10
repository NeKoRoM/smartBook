package com.kursx.smartbook.store;

import android.content.Context;
import android.content.Intent;
import androidx.core.content.ContextCompat;
import androidx.view.result.contract.ActivityResultContract;
import com.applovin.sdk.AppLovinEventParameters;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.jvm.internal.Intrinsics;
import ru.yoomoney.sdk.kassa.payments.Checkout;
import ru.yoomoney.sdk.kassa.payments.checkoutParameters.PaymentMethodType;
import ru.yoomoney.sdk.kassa.payments.p472ui.color.ColorScheme;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u00002\"\u0012\u0004\u0012\u00020\u0002\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00030\u0001:\u0001\u0019B\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\rJ5\u0010\u0010\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00032\u0006\u0010\u000e\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\"\u0010\u0018\u001a\u00020\u00048\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006\u001a"}, m150671d2 = {"Lcom/kursx/smartbook/store/ConfirmationContract;", "Landroidx/activity/result/contract/ActivityResultContract;", "Lcom/kursx/smartbook/store/ConfirmationContract$Dto;", "Lkotlin/Triple;", "", "", "Landroid/content/Intent;", "<init>", "()V", "Landroid/content/Context;", "context", "input", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroid/content/Context;Lcom/kursx/smartbook/store/ConfirmationContract$Dto;)Landroid/content/Intent;", "resultCode", "intent", "f", "(ILandroid/content/Intent;)Lkotlin/Triple;", "a", "Ljava/lang/String;", "e", "()Ljava/lang/String;", "g", "(Ljava/lang/String;)V", AppLovinEventParameters.PRODUCT_IDENTIFIER, "Dto", "store_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class ConfirmationContract extends ActivityResultContract<Dto, Triple<? extends String, ? extends Integer, ? extends Intent>> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public String sku;

    @Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\f\u001a\u0004\b\u000b\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\f\u001a\u0004\b\u0011\u0010\u000eR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\f\u001a\u0004\b\u000f\u0010\u000eR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\r\u0010\u0012\u001a\u0004\b\u0010\u0010\u0013¨\u0006\u0014"}, m150671d2 = {"Lcom/kursx/smartbook/store/ConfirmationContract$Dto;", "", "", AppLovinEventParameters.PRODUCT_IDENTIFIER, "clientApplicationKey", "shopId", "confirmationUrl", "Lru/yoomoney/sdk/kassa/payments/checkoutParameters/PaymentMethodType;", "paymentMethodType", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lru/yoomoney/sdk/kassa/payments/checkoutParameters/PaymentMethodType;)V", "a", "Ljava/lang/String;", "e", "()Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lru/yoomoney/sdk/kassa/payments/checkoutParameters/PaymentMethodType;", "()Lru/yoomoney/sdk/kassa/payments/checkoutParameters/PaymentMethodType;", "store_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class Dto {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final String sku;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final String clientApplicationKey;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final String shopId;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private final String confirmationUrl;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        private final PaymentMethodType paymentMethodType;

        public Dto(String sku, String clientApplicationKey, String shopId, String confirmationUrl, PaymentMethodType paymentMethodType) {
            Intrinsics.m151744j(sku, "sku");
            Intrinsics.m151744j(clientApplicationKey, "clientApplicationKey");
            Intrinsics.m151744j(shopId, "shopId");
            Intrinsics.m151744j(confirmationUrl, "confirmationUrl");
            Intrinsics.m151744j(paymentMethodType, "paymentMethodType");
            this.sku = sku;
            this.clientApplicationKey = clientApplicationKey;
            this.shopId = shopId;
            this.confirmationUrl = confirmationUrl;
            this.paymentMethodType = paymentMethodType;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getClientApplicationKey() {
            return this.clientApplicationKey;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getConfirmationUrl() {
            return this.confirmationUrl;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final PaymentMethodType getPaymentMethodType() {
            return this.paymentMethodType;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final String getShopId() {
            return this.shopId;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final String getSku() {
            return this.sku;
        }
    }

    @Override // androidx.view.result.contract.ActivityResultContract
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public Intent mo417a(Context context, Dto input) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(input, "input");
        m109292g(input.getSku());
        return Checkout.createConfirmationIntent$default(context, input.getConfirmationUrl(), input.getPaymentMethodType(), input.getClientApplicationKey(), input.getShopId(), new ColorScheme(ContextCompat.getColor(context, com.kursx.smartbook.res.R.color.f114183H)), null, 64, null);
    }

    /* JADX INFO: renamed from: e */
    public final String m109290e() {
        String str = this.sku;
        if (str != null) {
            return str;
        }
        Intrinsics.m151734B(AppLovinEventParameters.PRODUCT_IDENTIFIER);
        return null;
    }

    @Override // androidx.view.result.contract.ActivityResultContract
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public Triple mo418c(int resultCode, Intent intent) {
        return new Triple(m109290e(), Integer.valueOf(resultCode), intent);
    }

    /* JADX INFO: renamed from: g */
    public final void m109292g(String str) {
        Intrinsics.m151744j(str, "<set-?>");
        this.sku = str;
    }
}
