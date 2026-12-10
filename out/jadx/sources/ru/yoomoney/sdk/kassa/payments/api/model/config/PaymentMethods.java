package ru.yoomoney.sdk.kassa.payments.api.model.config;

import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p000a.C0229w3;
import p000a.C0245y;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B#\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J'\u0010\u000e\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00032\b\b\u0003\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u0015"}, m150671d2 = {"Lru/yoomoney/sdk/kassa/payments/api/model/config/PaymentMethods;", "", "method", "", "title", "iconUrl", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getIconUrl", "()Ljava/lang/String;", "getMethod", "getTitle", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "library_metricaRealRelease"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final /* data */ class PaymentMethods {

    @NotNull
    private final String iconUrl;

    @NotNull
    private final String method;

    @NotNull
    private final String title;

    public PaymentMethods(@JsonProperty("method") @NotNull String method, @JsonProperty("title") @NotNull String title, @JsonProperty("iconUrl") @NotNull String iconUrl) {
        Intrinsics.m151744j(method, "method");
        Intrinsics.m151744j(title, "title");
        Intrinsics.m151744j(iconUrl, "iconUrl");
        this.method = method;
        this.title = title;
        this.iconUrl = iconUrl;
    }

    public static /* synthetic */ PaymentMethods copy$default(PaymentMethods paymentMethods, String str, String str2, String str3, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = paymentMethods.method;
        }
        if ((i3 & 2) != 0) {
            str2 = paymentMethods.title;
        }
        if ((i3 & 4) != 0) {
            str3 = paymentMethods.iconUrl;
        }
        return paymentMethods.copy(str, str2, str3);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getMethod() {
        return this.method;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getIconUrl() {
        return this.iconUrl;
    }

    @NotNull
    public final PaymentMethods copy(@JsonProperty("method") @NotNull String method, @JsonProperty("title") @NotNull String title, @JsonProperty("iconUrl") @NotNull String iconUrl) {
        Intrinsics.m151744j(method, "method");
        Intrinsics.m151744j(title, "title");
        Intrinsics.m151744j(iconUrl, "iconUrl");
        return new PaymentMethods(method, title, iconUrl);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaymentMethods)) {
            return false;
        }
        PaymentMethods paymentMethods = (PaymentMethods) other;
        return Intrinsics.m151739e(this.method, paymentMethods.method) && Intrinsics.m151739e(this.title, paymentMethods.title) && Intrinsics.m151739e(this.iconUrl, paymentMethods.iconUrl);
    }

    @NotNull
    public final String getIconUrl() {
        return this.iconUrl;
    }

    @NotNull
    public final String getMethod() {
        return this.method;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return this.iconUrl.hashCode() + C0229w3.m149a(this.title, this.method.hashCode() * 31, 31);
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder("PaymentMethods(method=");
        sb.append(this.method);
        sb.append(", title=");
        sb.append(this.title);
        sb.append(", iconUrl=");
        return C0245y.m153a(sb, this.iconUrl, ')');
    }
}
