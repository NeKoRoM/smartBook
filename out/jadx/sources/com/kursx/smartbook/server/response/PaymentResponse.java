package com.kursx.smartbook.server.response;

import com.google.gson.annotations.SerializedName;
import com.json.C13371cr;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0001\u0016R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001a\u0010\t\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\f\u0010\u0006R\u001c\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u0004\u001a\u0004\b\u000e\u0010\u0006R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0004\u001a\u0004\b\u0010\u0010\u0006R\u001a\u0010\u0012\u001a\u00020\u00118\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m150671d2 = {"Lcom/kursx/smartbook/server/response/PaymentResponse;", "", "", "time", "Ljava/lang/String;", "getTime", "()Ljava/lang/String;", "token", "getToken", "status", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, C13371cr.f99728n, "a", "updatedAt", "getUpdatedAt", "paymentId", "getPaymentId", "", "userId", "I", "getUserId", "()I", "Response", "server_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class PaymentResponse {

    @SerializedName("payment_id")
    @Nullable
    private final String paymentId;

    @SerializedName(C13371cr.f99728n)
    @Nullable
    private final String response;

    @SerializedName("status")
    @NotNull
    private final String status;

    @SerializedName("time")
    @NotNull
    private final String time;

    @SerializedName("token")
    @NotNull
    private final String token;

    @SerializedName("updated_at")
    @Nullable
    private final String updatedAt;

    @SerializedName("user_id")
    private final int userId;

    /* JADX INFO: loaded from: classes13.dex */
    @Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0002\f\rR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\u000e"}, m150671d2 = {"Lcom/kursx/smartbook/server/response/PaymentResponse$Response;", "", "Lcom/kursx/smartbook/server/response/PaymentResponse$Response$Confirmation;", "confirmation", "Lcom/kursx/smartbook/server/response/PaymentResponse$Response$Confirmation;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Lcom/kursx/smartbook/server/response/PaymentResponse$Response$Confirmation;", "Lcom/kursx/smartbook/server/response/PaymentResponse$Response$CancellationDetails;", "cancellationDetails", "Lcom/kursx/smartbook/server/response/PaymentResponse$Response$CancellationDetails;", "a", "()Lcom/kursx/smartbook/server/response/PaymentResponse$Response$CancellationDetails;", "CancellationDetails", "Confirmation", "server_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class Response {

        @SerializedName("cancellation_details")
        @Nullable
        private final CancellationDetails cancellationDetails;

        @SerializedName("confirmation")
        @Nullable
        private final Confirmation confirmation;

        /* JADX INFO: loaded from: classes7.dex */
        @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006¨\u0006\t"}, m150671d2 = {"Lcom/kursx/smartbook/server/response/PaymentResponse$Response$CancellationDetails;", "", "", "party", "Ljava/lang/String;", "getParty", "()Ljava/lang/String;", "reason", "a", "server_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
        public static final class CancellationDetails {

            @SerializedName("party")
            @NotNull
            private final String party;

            @SerializedName("reason")
            @NotNull
            private final String reason;

            /* JADX INFO: renamed from: a, reason: from getter */
            public final String getReason() {
                return this.reason;
            }
        }

        /* JADX INFO: loaded from: classes12.dex */
        @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006¨\u0006\t"}, m150671d2 = {"Lcom/kursx/smartbook/server/response/PaymentResponse$Response$Confirmation;", "", "", "type", "Ljava/lang/String;", "getType", "()Ljava/lang/String;", "confirmationUrl", "a", "server_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
        public static final class Confirmation {

            @SerializedName("confirmation_url")
            @Nullable
            private final String confirmationUrl;

            @SerializedName("type")
            @NotNull
            private final String type;

            /* JADX INFO: renamed from: a, reason: from getter */
            public final String getConfirmationUrl() {
                return this.confirmationUrl;
            }
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final CancellationDetails getCancellationDetails() {
            return this.cancellationDetails;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final Confirmation getConfirmation() {
            return this.confirmation;
        }
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getResponse() {
        return this.response;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getStatus() {
        return this.status;
    }
}
