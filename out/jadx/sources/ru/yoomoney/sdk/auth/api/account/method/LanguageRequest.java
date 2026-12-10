package ru.yoomoney.sdk.auth.api.account.method;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.auth.api.account.model.Language;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, m150671d2 = {"Lru/yoomoney/sdk/auth/api/account/method/LanguageRequest;", "", "value", "Lru/yoomoney/sdk/auth/api/account/model/Language;", "(Lru/yoomoney/sdk/auth/api/account/model/Language;)V", "getValue", "()Lru/yoomoney/sdk/auth/api/account/model/Language;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final /* data */ class LanguageRequest {

    @SerializedName("value")
    @NotNull
    private final Language value;

    public LanguageRequest(@NotNull Language value) {
        Intrinsics.m151744j(value, "value");
        this.value = value;
    }

    public static /* synthetic */ LanguageRequest copy$default(LanguageRequest languageRequest, Language language, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            language = languageRequest.value;
        }
        return languageRequest.copy(language);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Language getValue() {
        return this.value;
    }

    @NotNull
    public final LanguageRequest copy(@NotNull Language value) {
        Intrinsics.m151744j(value, "value");
        return new LanguageRequest(value);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof LanguageRequest) && this.value == ((LanguageRequest) other).value;
    }

    @NotNull
    public final Language getValue() {
        return this.value;
    }

    public int hashCode() {
        return this.value.hashCode();
    }

    @NotNull
    public String toString() {
        return "LanguageRequest(value=" + this.value + ")";
    }
}
