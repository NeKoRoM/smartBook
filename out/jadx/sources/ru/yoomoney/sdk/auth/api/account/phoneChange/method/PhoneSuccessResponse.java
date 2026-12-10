package ru.yoomoney.sdk.auth.api.account.phoneChange.method;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.auth.YooMoneyAuth;
import ru.yoomoney.sdk.auth.api.account.model.ChangePhoneProcess;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0005HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, m150671d2 = {"Lru/yoomoney/sdk/auth/api/account/phoneChange/method/PhoneSuccessResponse;", "", "process", "Lru/yoomoney/sdk/auth/api/account/model/ChangePhoneProcess;", YooMoneyAuth.KEY_TMX_SESSION_ID, "", "(Lru/yoomoney/sdk/auth/api/account/model/ChangePhoneProcess;Ljava/lang/String;)V", "getProcess", "()Lru/yoomoney/sdk/auth/api/account/model/ChangePhoneProcess;", "getTmxSessionId", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final /* data */ class PhoneSuccessResponse {

    @SerializedName("process")
    @NotNull
    private final ChangePhoneProcess process;

    @SerializedName(YooMoneyAuth.KEY_TMX_SESSION_ID)
    @NotNull
    private final String tmxSessionId;

    public PhoneSuccessResponse(@NotNull ChangePhoneProcess process, @NotNull String tmxSessionId) {
        Intrinsics.m151744j(process, "process");
        Intrinsics.m151744j(tmxSessionId, "tmxSessionId");
        this.process = process;
        this.tmxSessionId = tmxSessionId;
    }

    public static /* synthetic */ PhoneSuccessResponse copy$default(PhoneSuccessResponse phoneSuccessResponse, ChangePhoneProcess changePhoneProcess, String str, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            changePhoneProcess = phoneSuccessResponse.process;
        }
        if ((i3 & 2) != 0) {
            str = phoneSuccessResponse.tmxSessionId;
        }
        return phoneSuccessResponse.copy(changePhoneProcess, str);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ChangePhoneProcess getProcess() {
        return this.process;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTmxSessionId() {
        return this.tmxSessionId;
    }

    @NotNull
    public final PhoneSuccessResponse copy(@NotNull ChangePhoneProcess process, @NotNull String tmxSessionId) {
        Intrinsics.m151744j(process, "process");
        Intrinsics.m151744j(tmxSessionId, "tmxSessionId");
        return new PhoneSuccessResponse(process, tmxSessionId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PhoneSuccessResponse)) {
            return false;
        }
        PhoneSuccessResponse phoneSuccessResponse = (PhoneSuccessResponse) other;
        return Intrinsics.m151739e(this.process, phoneSuccessResponse.process) && Intrinsics.m151739e(this.tmxSessionId, phoneSuccessResponse.tmxSessionId);
    }

    @NotNull
    public final ChangePhoneProcess getProcess() {
        return this.process;
    }

    @NotNull
    public final String getTmxSessionId() {
        return this.tmxSessionId;
    }

    public int hashCode() {
        return this.tmxSessionId.hashCode() + (this.process.hashCode() * 31);
    }

    @NotNull
    public String toString() {
        return "PhoneSuccessResponse(process=" + this.process + ", tmxSessionId=" + this.tmxSessionId + ")";
    }
}
