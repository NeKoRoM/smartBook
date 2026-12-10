package com.kursx.smartbook.store;

import android.content.Context;
import android.content.Intent;
import androidx.core.content.ContextCompat;
import androidx.view.result.contract.ActivityResultContract;
import com.applovin.sdk.AppLovinEventParameters;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.math.BigDecimal;
import java.util.Currency;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import ru.yoomoney.sdk.kassa.payments.Checkout;
import ru.yoomoney.sdk.kassa.payments.TokenizationResult;
import ru.yoomoney.sdk.kassa.payments.checkoutParameters.Amount;
import ru.yoomoney.sdk.kassa.payments.checkoutParameters.PaymentMethodType;
import ru.yoomoney.sdk.kassa.payments.checkoutParameters.PaymentParameters;
import ru.yoomoney.sdk.kassa.payments.checkoutParameters.SavePaymentMethod;
import ru.yoomoney.sdk.kassa.payments.checkoutParameters.UiParameters;
import ru.yoomoney.sdk.kassa.payments.p472ui.color.ColorScheme;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\u0018\u00002\u001c\u0012\u0004\u0012\u00020\u0002\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00030\u0001:\u0001\u0019B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\rJ/\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00032\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\"\u0010\n\u001a\u00020\u00028\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, m150671d2 = {"Lcom/kursx/smartbook/store/YooMoneyContract;", "Landroidx/activity/result/contract/ActivityResultContract;", "Lcom/kursx/smartbook/store/YooMoneyContract$Dto;", "Lkotlin/Pair;", "", "Lru/yoomoney/sdk/kassa/payments/TokenizationResult;", "<init>", "()V", "Landroid/content/Context;", "context", "input", "Landroid/content/Intent;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroid/content/Context;Lcom/kursx/smartbook/store/YooMoneyContract$Dto;)Landroid/content/Intent;", "", "resultCode", "intent", "f", "(ILandroid/content/Intent;)Lkotlin/Pair;", "a", "Lcom/kursx/smartbook/store/YooMoneyContract$Dto;", "e", "()Lcom/kursx/smartbook/store/YooMoneyContract$Dto;", "g", "(Lcom/kursx/smartbook/store/YooMoneyContract$Dto;)V", "Dto", "store_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class YooMoneyContract extends ActivityResultContract<Dto, Pair<? extends String, ? extends TokenizationResult>> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public Dto input;

    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0010\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\u0002¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u000e\u001a\u0004\b\r\u0010\u0010R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u000e\u001a\u0004\b\u0012\u0010\u0010R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u000e\u001a\u0004\b\u0014\u0010\u0010R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u000e\u001a\u0004\b\u0011\u0010\u0010R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0013\u0010\u0017R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u000e\u001a\u0004\b\u0015\u0010\u0010¨\u0006\u0018"}, m150671d2 = {"Lcom/kursx/smartbook/store/YooMoneyContract$Dto;", "", "", "clientApplicationKey", "authCenterClientId", "shopId", "title", "description", "", "price", AppLovinEventParameters.PRODUCT_IDENTIFIER, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)V", "a", "Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Ljava/lang/String;", "c", "e", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "g", "f", "I", "()I", "store_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class Dto {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final String clientApplicationKey;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final String authCenterClientId;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final String shopId;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private final String title;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        private final String description;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        private final int price;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        private final String sku;

        public Dto(String clientApplicationKey, String authCenterClientId, String shopId, String title, String description, int i3, String sku) {
            Intrinsics.m151744j(clientApplicationKey, "clientApplicationKey");
            Intrinsics.m151744j(authCenterClientId, "authCenterClientId");
            Intrinsics.m151744j(shopId, "shopId");
            Intrinsics.m151744j(title, "title");
            Intrinsics.m151744j(description, "description");
            Intrinsics.m151744j(sku, "sku");
            this.clientApplicationKey = clientApplicationKey;
            this.authCenterClientId = authCenterClientId;
            this.shopId = shopId;
            this.title = title;
            this.description = description;
            this.price = i3;
            this.sku = sku;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getAuthCenterClientId() {
            return this.authCenterClientId;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getClientApplicationKey() {
            return this.clientApplicationKey;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final int getPrice() {
            return this.price;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final String getShopId() {
            return this.shopId;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final String getSku() {
            return this.sku;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final String getTitle() {
            return this.title;
        }
    }

    @Override // androidx.view.result.contract.ActivityResultContract
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public Intent mo417a(Context context, Dto input) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(input, "input");
        m109541g(input);
        BigDecimal bigDecimalValueOf = BigDecimal.valueOf(input.getPrice());
        Intrinsics.m151743i(bigDecimalValueOf, "valueOf(...)");
        Currency currency = Currency.getInstance("RUB");
        Intrinsics.m151743i(currency, "getInstance(...)");
        return Checkout.createTokenizeIntent$default(context, new PaymentParameters(new Amount(bigDecimalValueOf, currency), input.getTitle(), input.getDescription(), input.getClientApplicationKey(), input.getShopId(), SavePaymentMethod.OFF, SetsKt.m151246i(PaymentMethodType.YOO_MONEY, PaymentMethodType.BANK_CARD, PaymentMethodType.SBERBANK, PaymentMethodType.SBP), null, null, null, null, input.getAuthCenterClientId(), null, 6016, null), null, new UiParameters(false, new ColorScheme(ContextCompat.getColor(context, com.kursx.smartbook.res.R.color.f114183H)), 1, null), 4, null);
    }

    /* JADX INFO: renamed from: e */
    public final Dto m109539e() {
        Dto dto = this.input;
        if (dto != null) {
            return dto;
        }
        Intrinsics.m151734B("input");
        return null;
    }

    @Override // androidx.view.result.contract.ActivityResultContract
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public Pair mo418c(int resultCode, Intent intent) {
        if (resultCode != -1 || intent == null) {
            return null;
        }
        return TuplesKt.m150704a(m109539e().getSku(), Checkout.createTokenizationResult(intent));
    }

    /* JADX INFO: renamed from: g */
    public final void m109541g(Dto dto) {
        Intrinsics.m151744j(dto, "<set-?>");
        this.input = dto;
    }
}
