package ru.yoomoney.sdk.yooprofiler;

import com.applovin.sdk.AppLovinEventTypes;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013¨\u0006\u0014"}, m150671d2 = {"Lru/yoomoney/sdk/yooprofiler/ProfileEventType;", "", "value", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "PAYMENT", "REGISTRATION", "DETAILS_CHANGE", "YACARD_3DS2", "PASSWORD_RESET", "LOGIN", "TRANSACTION_OTHER", "C2C", "RKO_CREATION", "RKO_PAYMENT", "RKO_LOGIN", "RKO_DETAILS_CHANGE", "MERCHANT_SHOP_REGISTRATION", "yooprofiler_release"}, m150672k = 1, m150673mv = {1, 6, 0}, m150675xi = 48)
public enum ProfileEventType {
    PAYMENT("payment"),
    REGISTRATION(AppLovinEventTypes.USER_CREATED_ACCOUNT),
    DETAILS_CHANGE("details_change"),
    YACARD_3DS2("yacard_3ds2"),
    PASSWORD_RESET("password_reset"),
    LOGIN(AppLovinEventTypes.USER_LOGGED_IN),
    TRANSACTION_OTHER("transaction_other"),
    C2C("c2c"),
    RKO_CREATION("rko_creation"),
    RKO_PAYMENT("rko_payment"),
    RKO_LOGIN("rko_login"),
    RKO_DETAILS_CHANGE("rko_details_change"),
    MERCHANT_SHOP_REGISTRATION("merchant_shop_registration");

    private final String value;

    ProfileEventType(String str) {
        this.value = str;
    }

    public final String getValue() {
        return this.value;
    }
}
