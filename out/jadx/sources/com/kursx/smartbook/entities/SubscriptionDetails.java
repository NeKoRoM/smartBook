package com.kursx.smartbook.entities;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u00020\u0001:\u0001\u0010B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\t\u0010\u000f¨\u0006\u0011"}, m150671d2 = {"Lcom/kursx/smartbook/entities/SubscriptionDetails;", "", "", "offerId", "", "Lcom/kursx/smartbook/entities/SubscriptionDetails$PricingPhase;", "pricingPhases", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "a", "Ljava/lang/String;", "getOfferId", "()Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/util/List;", "()Ljava/util/List;", "PricingPhase", "entities_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class SubscriptionDetails {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final String offerId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final List pricingPhases;

    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\f\u001a\u0004\b\b\u0010\r¨\u0006\u000e"}, m150671d2 = {"Lcom/kursx/smartbook/entities/SubscriptionDetails$PricingPhase;", "", "", "formattedPrice", "", "billingPeriod", "<init>", "(Ljava/lang/String;I)V", "a", "Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Ljava/lang/String;", "I", "()I", "entities_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class PricingPhase {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final String formattedPrice;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final int billingPeriod;

        public PricingPhase(String formattedPrice, int i3) {
            Intrinsics.m151744j(formattedPrice, "formattedPrice");
            this.formattedPrice = formattedPrice;
            this.billingPeriod = i3;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final int getBillingPeriod() {
            return this.billingPeriod;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getFormattedPrice() {
            return this.formattedPrice;
        }
    }

    public SubscriptionDetails(String offerId, List pricingPhases) {
        Intrinsics.m151744j(offerId, "offerId");
        Intrinsics.m151744j(pricingPhases, "pricingPhases");
        this.offerId = offerId;
        this.pricingPhases = pricingPhases;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final List getPricingPhases() {
        return this.pricingPhases;
    }
}
