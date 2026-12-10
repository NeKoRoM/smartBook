package ru.yoomoney.sdk.kassa.payments.model;

import androidx.annotation.Keep;
import com.json.C14128u3;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
@Keep
@Metadata(m150670d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0087\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, m150671d2 = {"Lru/yoomoney/sdk/kassa/payments/model/ConfirmationType;", "", "value", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "EXTERNAL", "REDIRECT", "MOBILE_APPLICATION", "UNKNOWN", "library_metricaRealRelease"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public enum ConfirmationType {
    EXTERNAL(C14128u3.f103862e),
    REDIRECT("redirect"),
    MOBILE_APPLICATION("mobile_application"),
    UNKNOWN("unknown");


    @NotNull
    private final String value;

    ConfirmationType(String str) {
        this.value = str;
    }

    @NotNull
    public final String getValue() {
        return this.value;
    }
}
