package ru.yoomoney.sdk.auth.finishing.success;

import com.json.sdk.controller.InterfaceC14040f;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.auth.C26109a;
import ru.yoomoney.sdk.auth.YooMoneyAuth;
import ru.yoomoney.sdk.auth.api.Process;
import ru.yoomoney.sdk.auth.api.ProcessType;
import ru.yoomoney.sdk.auth.api.account.model.UserAccount;
import ru.yoomoney.sdk.auth.api.account.socialAccount.model.BindSocialAccountResult;
import ru.yoomoney.sdk.auth.api.model.ApplicationInfo;
import ru.yoomoney.sdk.auth.api.model.Failure;
import ru.yoomoney.sdk.auth.qrAuth.QrAuthDeclineWorkerKt;
import ru.yoomoney.sdk.march.Command;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\bÀ\u0002\u0018\u00002\u00020\u0001:\u0006\u0003\u0004\u0005\u0006\u0007\bB\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\t"}, m150671d2 = {"Lru/yoomoney/sdk/auth/finishing/success/AuthFinishingSuccess;", "", "()V", "Action", "AnalyticsLogger", "BusinessLogic", "CommandProcessor", "Effect", "State", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class AuthFinishingSuccess {

    @NotNull
    public static final AuthFinishingSuccess INSTANCE = new AuthFinishingSuccess();

    /* JADX INFO: loaded from: classes.dex */
    @Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0007\u0003\u0004\u0005\u0006\u0007\b\tB\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0007\n\u000b\f\r\u000e\u000f\u0010¨\u0006\u0011"}, m150671d2 = {"Lru/yoomoney/sdk/auth/finishing/success/AuthFinishingSuccess$Action;", "", "()V", "FailAccount", "FailAcquire", "LoadAccount", "LoadAcquire", "LoadAppInfo", "NextStep", "SuccessAccount", "Lru/yoomoney/sdk/auth/finishing/success/AuthFinishingSuccess$Action$FailAccount;", "Lru/yoomoney/sdk/auth/finishing/success/AuthFinishingSuccess$Action$FailAcquire;", "Lru/yoomoney/sdk/auth/finishing/success/AuthFinishingSuccess$Action$LoadAccount;", "Lru/yoomoney/sdk/auth/finishing/success/AuthFinishingSuccess$Action$LoadAcquire;", "Lru/yoomoney/sdk/auth/finishing/success/AuthFinishingSuccess$Action$LoadAppInfo;", "Lru/yoomoney/sdk/auth/finishing/success/AuthFinishingSuccess$Action$NextStep;", "Lru/yoomoney/sdk/auth/finishing/success/AuthFinishingSuccess$Action$SuccessAccount;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public static abstract class Action {

        /* JADX INFO: loaded from: classes7.dex */
        @Metadata(m150670d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0007HÆ\u0003J'\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u001a"}, m150671d2 = {"Lru/yoomoney/sdk/auth/finishing/success/AuthFinishingSuccess$Action$FailAccount;", "Lru/yoomoney/sdk/auth/finishing/success/AuthFinishingSuccess$Action;", "processType", "Lru/yoomoney/sdk/auth/api/ProcessType;", YooMoneyAuth.KEY_ACCESS_TOKEN, "", YooMoneyAuth.KEY_FAILURE, "Lru/yoomoney/sdk/auth/api/model/Failure;", "(Lru/yoomoney/sdk/auth/api/ProcessType;Ljava/lang/String;Lru/yoomoney/sdk/auth/api/model/Failure;)V", "getAccessToken", "()Ljava/lang/String;", "getFailure", "()Lru/yoomoney/sdk/auth/api/model/Failure;", "getProcessType", "()Lru/yoomoney/sdk/auth/api/ProcessType;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final /* data */ class FailAccount extends Action {

            @NotNull
            private final String accessToken;

            @NotNull
            private final Failure failure;

            @NotNull
            private final ProcessType processType;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public FailAccount(@NotNull ProcessType processType, @NotNull String accessToken, @NotNull Failure failure) {
                super(null);
                Intrinsics.m151744j(processType, "processType");
                Intrinsics.m151744j(accessToken, "accessToken");
                Intrinsics.m151744j(failure, "failure");
                this.processType = processType;
                this.accessToken = accessToken;
                this.failure = failure;
            }

            public static /* synthetic */ FailAccount copy$default(FailAccount failAccount, ProcessType processType, String str, Failure failure, int i3, Object obj) {
                if ((i3 & 1) != 0) {
                    processType = failAccount.processType;
                }
                if ((i3 & 2) != 0) {
                    str = failAccount.accessToken;
                }
                if ((i3 & 4) != 0) {
                    failure = failAccount.failure;
                }
                return failAccount.copy(processType, str, failure);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final ProcessType getProcessType() {
                return this.processType;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getAccessToken() {
                return this.accessToken;
            }

            @NotNull
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final Failure getFailure() {
                return this.failure;
            }

            @NotNull
            public final FailAccount copy(@NotNull ProcessType processType, @NotNull String accessToken, @NotNull Failure failure) {
                Intrinsics.m151744j(processType, "processType");
                Intrinsics.m151744j(accessToken, "accessToken");
                Intrinsics.m151744j(failure, "failure");
                return new FailAccount(processType, accessToken, failure);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof FailAccount)) {
                    return false;
                }
                FailAccount failAccount = (FailAccount) other;
                return this.processType == failAccount.processType && Intrinsics.m151739e(this.accessToken, failAccount.accessToken) && Intrinsics.m151739e(this.failure, failAccount.failure);
            }

            @NotNull
            public final String getAccessToken() {
                return this.accessToken;
            }

            @NotNull
            public final Failure getFailure() {
                return this.failure;
            }

            @NotNull
            public final ProcessType getProcessType() {
                return this.processType;
            }

            public int hashCode() {
                return this.failure.hashCode() + C26109a.m166000a(this.accessToken, this.processType.hashCode() * 31, 31);
            }

            @NotNull
            public String toString() {
                return "FailAccount(processType=" + this.processType + ", accessToken=" + this.accessToken + ", failure=" + this.failure + ")";
            }
        }

        @Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, m150671d2 = {"Lru/yoomoney/sdk/auth/finishing/success/AuthFinishingSuccess$Action$FailAcquire;", "Lru/yoomoney/sdk/auth/finishing/success/AuthFinishingSuccess$Action;", YooMoneyAuth.KEY_FAILURE, "Lru/yoomoney/sdk/auth/api/model/Failure;", "(Lru/yoomoney/sdk/auth/api/model/Failure;)V", "getFailure", "()Lru/yoomoney/sdk/auth/api/model/Failure;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final /* data */ class FailAcquire extends Action {

            @NotNull
            private final Failure failure;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public FailAcquire(@NotNull Failure failure) {
                super(null);
                Intrinsics.m151744j(failure, "failure");
                this.failure = failure;
            }

            public static /* synthetic */ FailAcquire copy$default(FailAcquire failAcquire, Failure failure, int i3, Object obj) {
                if ((i3 & 1) != 0) {
                    failure = failAcquire.failure;
                }
                return failAcquire.copy(failure);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final Failure getFailure() {
                return this.failure;
            }

            @NotNull
            public final FailAcquire copy(@NotNull Failure failure) {
                Intrinsics.m151744j(failure, "failure");
                return new FailAcquire(failure);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof FailAcquire) && Intrinsics.m151739e(this.failure, ((FailAcquire) other).failure);
            }

            @NotNull
            public final Failure getFailure() {
                return this.failure;
            }

            public int hashCode() {
                return this.failure.hashCode();
            }

            @NotNull
            public String toString() {
                return "FailAcquire(failure=" + this.failure + ")";
            }
        }

        /* JADX INFO: loaded from: classes4.dex */
        @Metadata(m150670d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0007HÆ\u0003J)\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u001a"}, m150671d2 = {"Lru/yoomoney/sdk/auth/finishing/success/AuthFinishingSuccess$Action$LoadAccount;", "Lru/yoomoney/sdk/auth/finishing/success/AuthFinishingSuccess$Action;", "processType", "Lru/yoomoney/sdk/auth/api/ProcessType;", YooMoneyAuth.KEY_ACCESS_TOKEN, "", "bindSocialAccountResult", "Lru/yoomoney/sdk/auth/api/account/socialAccount/model/BindSocialAccountResult;", "(Lru/yoomoney/sdk/auth/api/ProcessType;Ljava/lang/String;Lru/yoomoney/sdk/auth/api/account/socialAccount/model/BindSocialAccountResult;)V", "getAccessToken", "()Ljava/lang/String;", "getBindSocialAccountResult", "()Lru/yoomoney/sdk/auth/api/account/socialAccount/model/BindSocialAccountResult;", "getProcessType", "()Lru/yoomoney/sdk/auth/api/ProcessType;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final /* data */ class LoadAccount extends Action {

            @NotNull
            private final String accessToken;

            @Nullable
            private final BindSocialAccountResult bindSocialAccountResult;

            @NotNull
            private final ProcessType processType;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public LoadAccount(@NotNull ProcessType processType, @NotNull String accessToken, @Nullable BindSocialAccountResult bindSocialAccountResult) {
                super(null);
                Intrinsics.m151744j(processType, "processType");
                Intrinsics.m151744j(accessToken, "accessToken");
                this.processType = processType;
                this.accessToken = accessToken;
                this.bindSocialAccountResult = bindSocialAccountResult;
            }

            public static /* synthetic */ LoadAccount copy$default(LoadAccount loadAccount, ProcessType processType, String str, BindSocialAccountResult bindSocialAccountResult, int i3, Object obj) {
                if ((i3 & 1) != 0) {
                    processType = loadAccount.processType;
                }
                if ((i3 & 2) != 0) {
                    str = loadAccount.accessToken;
                }
                if ((i3 & 4) != 0) {
                    bindSocialAccountResult = loadAccount.bindSocialAccountResult;
                }
                return loadAccount.copy(processType, str, bindSocialAccountResult);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final ProcessType getProcessType() {
                return this.processType;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getAccessToken() {
                return this.accessToken;
            }

            @Nullable
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final BindSocialAccountResult getBindSocialAccountResult() {
                return this.bindSocialAccountResult;
            }

            @NotNull
            public final LoadAccount copy(@NotNull ProcessType processType, @NotNull String accessToken, @Nullable BindSocialAccountResult bindSocialAccountResult) {
                Intrinsics.m151744j(processType, "processType");
                Intrinsics.m151744j(accessToken, "accessToken");
                return new LoadAccount(processType, accessToken, bindSocialAccountResult);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof LoadAccount)) {
                    return false;
                }
                LoadAccount loadAccount = (LoadAccount) other;
                return this.processType == loadAccount.processType && Intrinsics.m151739e(this.accessToken, loadAccount.accessToken) && Intrinsics.m151739e(this.bindSocialAccountResult, loadAccount.bindSocialAccountResult);
            }

            @NotNull
            public final String getAccessToken() {
                return this.accessToken;
            }

            @Nullable
            public final BindSocialAccountResult getBindSocialAccountResult() {
                return this.bindSocialAccountResult;
            }

            @NotNull
            public final ProcessType getProcessType() {
                return this.processType;
            }

            public int hashCode() {
                int iM166000a = C26109a.m166000a(this.accessToken, this.processType.hashCode() * 31, 31);
                BindSocialAccountResult bindSocialAccountResult = this.bindSocialAccountResult;
                return iM166000a + (bindSocialAccountResult == null ? 0 : bindSocialAccountResult.hashCode());
            }

            @NotNull
            public String toString() {
                return "LoadAccount(processType=" + this.processType + ", accessToken=" + this.accessToken + ", bindSocialAccountResult=" + this.bindSocialAccountResult + ")";
            }
        }

        /* JADX INFO: loaded from: classes9.dex */
        @Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0015"}, m150671d2 = {"Lru/yoomoney/sdk/auth/finishing/success/AuthFinishingSuccess$Action$LoadAcquire;", "Lru/yoomoney/sdk/auth/finishing/success/AuthFinishingSuccess$Action;", "processType", "Lru/yoomoney/sdk/auth/api/ProcessType;", QrAuthDeclineWorkerKt.KEY_PROCESS_ID, "", "(Lru/yoomoney/sdk/auth/api/ProcessType;Ljava/lang/String;)V", "getProcessId", "()Ljava/lang/String;", "getProcessType", "()Lru/yoomoney/sdk/auth/api/ProcessType;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final /* data */ class LoadAcquire extends Action {

            @NotNull
            private final String processId;

            @NotNull
            private final ProcessType processType;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public LoadAcquire(@NotNull ProcessType processType, @NotNull String processId) {
                super(null);
                Intrinsics.m151744j(processType, "processType");
                Intrinsics.m151744j(processId, "processId");
                this.processType = processType;
                this.processId = processId;
            }

            public static /* synthetic */ LoadAcquire copy$default(LoadAcquire loadAcquire, ProcessType processType, String str, int i3, Object obj) {
                if ((i3 & 1) != 0) {
                    processType = loadAcquire.processType;
                }
                if ((i3 & 2) != 0) {
                    str = loadAcquire.processId;
                }
                return loadAcquire.copy(processType, str);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final ProcessType getProcessType() {
                return this.processType;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getProcessId() {
                return this.processId;
            }

            @NotNull
            public final LoadAcquire copy(@NotNull ProcessType processType, @NotNull String processId) {
                Intrinsics.m151744j(processType, "processType");
                Intrinsics.m151744j(processId, "processId");
                return new LoadAcquire(processType, processId);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof LoadAcquire)) {
                    return false;
                }
                LoadAcquire loadAcquire = (LoadAcquire) other;
                return this.processType == loadAcquire.processType && Intrinsics.m151739e(this.processId, loadAcquire.processId);
            }

            @NotNull
            public final String getProcessId() {
                return this.processId;
            }

            @NotNull
            public final ProcessType getProcessType() {
                return this.processType;
            }

            public int hashCode() {
                return this.processId.hashCode() + (this.processType.hashCode() * 31);
            }

            @NotNull
            public String toString() {
                return "LoadAcquire(processType=" + this.processType + ", processId=" + this.processId + ")";
            }
        }

        /* JADX INFO: loaded from: classes13.dex */
        @Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, m150671d2 = {"Lru/yoomoney/sdk/auth/finishing/success/AuthFinishingSuccess$Action$LoadAppInfo;", "Lru/yoomoney/sdk/auth/finishing/success/AuthFinishingSuccess$Action;", "applicationInfo", "Lru/yoomoney/sdk/auth/api/model/ApplicationInfo;", "(Lru/yoomoney/sdk/auth/api/model/ApplicationInfo;)V", "getApplicationInfo", "()Lru/yoomoney/sdk/auth/api/model/ApplicationInfo;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final /* data */ class LoadAppInfo extends Action {

            @NotNull
            private final ApplicationInfo applicationInfo;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public LoadAppInfo(@NotNull ApplicationInfo applicationInfo) {
                super(null);
                Intrinsics.m151744j(applicationInfo, "applicationInfo");
                this.applicationInfo = applicationInfo;
            }

            public static /* synthetic */ LoadAppInfo copy$default(LoadAppInfo loadAppInfo, ApplicationInfo applicationInfo, int i3, Object obj) {
                if ((i3 & 1) != 0) {
                    applicationInfo = loadAppInfo.applicationInfo;
                }
                return loadAppInfo.copy(applicationInfo);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final ApplicationInfo getApplicationInfo() {
                return this.applicationInfo;
            }

            @NotNull
            public final LoadAppInfo copy(@NotNull ApplicationInfo applicationInfo) {
                Intrinsics.m151744j(applicationInfo, "applicationInfo");
                return new LoadAppInfo(applicationInfo);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof LoadAppInfo) && Intrinsics.m151739e(this.applicationInfo, ((LoadAppInfo) other).applicationInfo);
            }

            @NotNull
            public final ApplicationInfo getApplicationInfo() {
                return this.applicationInfo;
            }

            public int hashCode() {
                return this.applicationInfo.hashCode();
            }

            @NotNull
            public String toString() {
                return "LoadAppInfo(applicationInfo=" + this.applicationInfo + ")";
            }
        }

        /* JADX INFO: loaded from: classes11.dex */
        @Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, m150671d2 = {"Lru/yoomoney/sdk/auth/finishing/success/AuthFinishingSuccess$Action$NextStep;", "Lru/yoomoney/sdk/auth/finishing/success/AuthFinishingSuccess$Action;", "process", "Lru/yoomoney/sdk/auth/api/Process;", "(Lru/yoomoney/sdk/auth/api/Process;)V", "getProcess", "()Lru/yoomoney/sdk/auth/api/Process;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final /* data */ class NextStep extends Action {

            @NotNull
            private final Process process;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public NextStep(@NotNull Process process) {
                super(null);
                Intrinsics.m151744j(process, "process");
                this.process = process;
            }

            public static /* synthetic */ NextStep copy$default(NextStep nextStep, Process process, int i3, Object obj) {
                if ((i3 & 1) != 0) {
                    process = nextStep.process;
                }
                return nextStep.copy(process);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final Process getProcess() {
                return this.process;
            }

            @NotNull
            public final NextStep copy(@NotNull Process process) {
                Intrinsics.m151744j(process, "process");
                return new NextStep(process);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof NextStep) && Intrinsics.m151739e(this.process, ((NextStep) other).process);
            }

            @NotNull
            public final Process getProcess() {
                return this.process;
            }

            public int hashCode() {
                return this.process.hashCode();
            }

            @NotNull
            public String toString() {
                return "NextStep(process=" + this.process + ")";
            }
        }

        /* JADX INFO: loaded from: classes12.dex */
        @Metadata(m150670d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\tHÆ\u0003J3\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bHÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001f"}, m150671d2 = {"Lru/yoomoney/sdk/auth/finishing/success/AuthFinishingSuccess$Action$SuccessAccount;", "Lru/yoomoney/sdk/auth/finishing/success/AuthFinishingSuccess$Action;", "processType", "Lru/yoomoney/sdk/auth/api/ProcessType;", YooMoneyAuth.KEY_ACCESS_TOKEN, "", YooMoneyAuth.KEY_USER_ACCOUNT, "Lru/yoomoney/sdk/auth/api/account/model/UserAccount;", "bindSocialAccountResult", "Lru/yoomoney/sdk/auth/api/account/socialAccount/model/BindSocialAccountResult;", "(Lru/yoomoney/sdk/auth/api/ProcessType;Ljava/lang/String;Lru/yoomoney/sdk/auth/api/account/model/UserAccount;Lru/yoomoney/sdk/auth/api/account/socialAccount/model/BindSocialAccountResult;)V", "getAccessToken", "()Ljava/lang/String;", "getBindSocialAccountResult", "()Lru/yoomoney/sdk/auth/api/account/socialAccount/model/BindSocialAccountResult;", "getProcessType", "()Lru/yoomoney/sdk/auth/api/ProcessType;", "getUserAccount", "()Lru/yoomoney/sdk/auth/api/account/model/UserAccount;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final /* data */ class SuccessAccount extends Action {

            @NotNull
            private final String accessToken;

            @Nullable
            private final BindSocialAccountResult bindSocialAccountResult;

            @NotNull
            private final ProcessType processType;

            @NotNull
            private final UserAccount userAccount;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public SuccessAccount(@NotNull ProcessType processType, @NotNull String accessToken, @NotNull UserAccount userAccount, @Nullable BindSocialAccountResult bindSocialAccountResult) {
                super(null);
                Intrinsics.m151744j(processType, "processType");
                Intrinsics.m151744j(accessToken, "accessToken");
                Intrinsics.m151744j(userAccount, "userAccount");
                this.processType = processType;
                this.accessToken = accessToken;
                this.userAccount = userAccount;
                this.bindSocialAccountResult = bindSocialAccountResult;
            }

            public static /* synthetic */ SuccessAccount copy$default(SuccessAccount successAccount, ProcessType processType, String str, UserAccount userAccount, BindSocialAccountResult bindSocialAccountResult, int i3, Object obj) {
                if ((i3 & 1) != 0) {
                    processType = successAccount.processType;
                }
                if ((i3 & 2) != 0) {
                    str = successAccount.accessToken;
                }
                if ((i3 & 4) != 0) {
                    userAccount = successAccount.userAccount;
                }
                if ((i3 & 8) != 0) {
                    bindSocialAccountResult = successAccount.bindSocialAccountResult;
                }
                return successAccount.copy(processType, str, userAccount, bindSocialAccountResult);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final ProcessType getProcessType() {
                return this.processType;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getAccessToken() {
                return this.accessToken;
            }

            @NotNull
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final UserAccount getUserAccount() {
                return this.userAccount;
            }

            @Nullable
            /* JADX INFO: renamed from: component4, reason: from getter */
            public final BindSocialAccountResult getBindSocialAccountResult() {
                return this.bindSocialAccountResult;
            }

            @NotNull
            public final SuccessAccount copy(@NotNull ProcessType processType, @NotNull String accessToken, @NotNull UserAccount userAccount, @Nullable BindSocialAccountResult bindSocialAccountResult) {
                Intrinsics.m151744j(processType, "processType");
                Intrinsics.m151744j(accessToken, "accessToken");
                Intrinsics.m151744j(userAccount, "userAccount");
                return new SuccessAccount(processType, accessToken, userAccount, bindSocialAccountResult);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof SuccessAccount)) {
                    return false;
                }
                SuccessAccount successAccount = (SuccessAccount) other;
                return this.processType == successAccount.processType && Intrinsics.m151739e(this.accessToken, successAccount.accessToken) && Intrinsics.m151739e(this.userAccount, successAccount.userAccount) && Intrinsics.m151739e(this.bindSocialAccountResult, successAccount.bindSocialAccountResult);
            }

            @NotNull
            public final String getAccessToken() {
                return this.accessToken;
            }

            @Nullable
            public final BindSocialAccountResult getBindSocialAccountResult() {
                return this.bindSocialAccountResult;
            }

            @NotNull
            public final ProcessType getProcessType() {
                return this.processType;
            }

            @NotNull
            public final UserAccount getUserAccount() {
                return this.userAccount;
            }

            public int hashCode() {
                int iHashCode = (this.userAccount.hashCode() + C26109a.m166000a(this.accessToken, this.processType.hashCode() * 31, 31)) * 31;
                BindSocialAccountResult bindSocialAccountResult = this.bindSocialAccountResult;
                return iHashCode + (bindSocialAccountResult == null ? 0 : bindSocialAccountResult.hashCode());
            }

            @NotNull
            public String toString() {
                return "SuccessAccount(processType=" + this.processType + ", accessToken=" + this.accessToken + ", userAccount=" + this.userAccount + ", bindSocialAccountResult=" + this.bindSocialAccountResult + ")";
            }
        }

        private Action() {
        }

        public /* synthetic */ Action(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    @Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\b"}, m150671d2 = {"Lru/yoomoney/sdk/auth/finishing/success/AuthFinishingSuccess$AnalyticsLogger;", "", "invoke", "", "state", "Lru/yoomoney/sdk/auth/finishing/success/AuthFinishingSuccess$State;", "action", "Lru/yoomoney/sdk/auth/finishing/success/AuthFinishingSuccess$Action;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public interface AnalyticsLogger {
        void invoke(@NotNull State state, @NotNull Action action);
    }

    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u000024\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012$\u0012\"\u0012\u0004\u0012\u00020\u0002\u0012\u0010\u0012\u000e\u0012\u0002\b\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00040\u0001J9\u0010\u0007\u001a\"\u0012\u0004\u0012\u00020\u0002\u0012\u0010\u0012\u000e\u0012\u0002\b\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00042\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0003H¦\u0002¨\u0006\n"}, m150671d2 = {"Lru/yoomoney/sdk/auth/finishing/success/AuthFinishingSuccess$BusinessLogic;", "Lkotlin/Function2;", "Lru/yoomoney/sdk/auth/finishing/success/AuthFinishingSuccess$State;", "Lru/yoomoney/sdk/auth/finishing/success/AuthFinishingSuccess$Action;", "Lkotlin/Triple;", "Lru/yoomoney/sdk/march/Command;", "Lru/yoomoney/sdk/auth/finishing/success/AuthFinishingSuccess$Effect;", "invoke", "state", "action", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public interface BusinessLogic extends Function2<State, Action, Triple<? extends State, ? extends Command<?, ? extends Action>, ? extends Effect>> {
        @Override // kotlin.jvm.functions.Function2
        /* synthetic */ Object invoke(Object obj, Object obj2);

        @NotNull
        Triple<State, Command<?, Action>, Effect> invoke(@NotNull State state, @NotNull Action action);
    }

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J#\u0010\u0002\u001a\u00020\u00032\u0010\u0010\u0004\u001a\f\u0012\u0002\b\u0003\u0012\u0004\u0012\u00020\u00030\u0005H¦Bø\u0001\u0000¢\u0006\u0002\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0007"}, m150671d2 = {"Lru/yoomoney/sdk/auth/finishing/success/AuthFinishingSuccess$CommandProcessor;", "", "invoke", "Lru/yoomoney/sdk/auth/finishing/success/AuthFinishingSuccess$Action;", InterfaceC14040f.b.COMMAND, "Lru/yoomoney/sdk/march/Command;", "(Lru/yoomoney/sdk/march/Command;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public interface CommandProcessor {
        @Nullable
        Object invoke(@NotNull Command<?, ? extends Action> command, @NotNull Continuation<? super Action> continuation);
    }

    /* JADX INFO: loaded from: classes14.dex */
    @Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0003\u0004B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0002\u0005\u0006¨\u0006\u0007"}, m150671d2 = {"Lru/yoomoney/sdk/auth/finishing/success/AuthFinishingSuccess$Effect;", "", "()V", "Finish", "ShowNextStep", "Lru/yoomoney/sdk/auth/finishing/success/AuthFinishingSuccess$Effect$Finish;", "Lru/yoomoney/sdk/auth/finishing/success/AuthFinishingSuccess$Effect$ShowNextStep;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public static abstract class Effect {

        @Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0015"}, m150671d2 = {"Lru/yoomoney/sdk/auth/finishing/success/AuthFinishingSuccess$Effect$Finish;", "Lru/yoomoney/sdk/auth/finishing/success/AuthFinishingSuccess$Effect;", YooMoneyAuth.KEY_ACCESS_TOKEN, "", YooMoneyAuth.KEY_USER_ACCOUNT, "Lru/yoomoney/sdk/auth/api/account/model/UserAccount;", "(Ljava/lang/String;Lru/yoomoney/sdk/auth/api/account/model/UserAccount;)V", "getAccessToken", "()Ljava/lang/String;", "getUserAccount", "()Lru/yoomoney/sdk/auth/api/account/model/UserAccount;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final /* data */ class Finish extends Effect {

            @NotNull
            private final String accessToken;

            @NotNull
            private final UserAccount userAccount;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Finish(@NotNull String accessToken, @NotNull UserAccount userAccount) {
                super(null);
                Intrinsics.m151744j(accessToken, "accessToken");
                Intrinsics.m151744j(userAccount, "userAccount");
                this.accessToken = accessToken;
                this.userAccount = userAccount;
            }

            public static /* synthetic */ Finish copy$default(Finish finish, String str, UserAccount userAccount, int i3, Object obj) {
                if ((i3 & 1) != 0) {
                    str = finish.accessToken;
                }
                if ((i3 & 2) != 0) {
                    userAccount = finish.userAccount;
                }
                return finish.copy(str, userAccount);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getAccessToken() {
                return this.accessToken;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final UserAccount getUserAccount() {
                return this.userAccount;
            }

            @NotNull
            public final Finish copy(@NotNull String accessToken, @NotNull UserAccount userAccount) {
                Intrinsics.m151744j(accessToken, "accessToken");
                Intrinsics.m151744j(userAccount, "userAccount");
                return new Finish(accessToken, userAccount);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Finish)) {
                    return false;
                }
                Finish finish = (Finish) other;
                return Intrinsics.m151739e(this.accessToken, finish.accessToken) && Intrinsics.m151739e(this.userAccount, finish.userAccount);
            }

            @NotNull
            public final String getAccessToken() {
                return this.accessToken;
            }

            @NotNull
            public final UserAccount getUserAccount() {
                return this.userAccount;
            }

            public int hashCode() {
                return this.userAccount.hashCode() + (this.accessToken.hashCode() * 31);
            }

            @NotNull
            public String toString() {
                return "Finish(accessToken=" + this.accessToken + ", userAccount=" + this.userAccount + ")";
            }
        }

        /* JADX INFO: loaded from: classes6.dex */
        @Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, m150671d2 = {"Lru/yoomoney/sdk/auth/finishing/success/AuthFinishingSuccess$Effect$ShowNextStep;", "Lru/yoomoney/sdk/auth/finishing/success/AuthFinishingSuccess$Effect;", "process", "Lru/yoomoney/sdk/auth/api/Process;", "(Lru/yoomoney/sdk/auth/api/Process;)V", "getProcess", "()Lru/yoomoney/sdk/auth/api/Process;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final /* data */ class ShowNextStep extends Effect {

            @NotNull
            private final Process process;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ShowNextStep(@NotNull Process process) {
                super(null);
                Intrinsics.m151744j(process, "process");
                this.process = process;
            }

            public static /* synthetic */ ShowNextStep copy$default(ShowNextStep showNextStep, Process process, int i3, Object obj) {
                if ((i3 & 1) != 0) {
                    process = showNextStep.process;
                }
                return showNextStep.copy(process);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final Process getProcess() {
                return this.process;
            }

            @NotNull
            public final ShowNextStep copy(@NotNull Process process) {
                Intrinsics.m151744j(process, "process");
                return new ShowNextStep(process);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof ShowNextStep) && Intrinsics.m151739e(this.process, ((ShowNextStep) other).process);
            }

            @NotNull
            public final Process getProcess() {
                return this.process;
            }

            public int hashCode() {
                return this.process.hashCode();
            }

            @NotNull
            public String toString() {
                return "ShowNextStep(process=" + this.process + ")";
            }
        }

        private Effect() {
        }

        public /* synthetic */ Effect(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0003\u0004\u0005\u0006B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0004\u0007\b\t\n¨\u0006\u000b"}, m150671d2 = {"Lru/yoomoney/sdk/auth/finishing/success/AuthFinishingSuccess$State;", "", "()V", "Content", "ErrorAccount", "ErrorAcquire", "Progress", "Lru/yoomoney/sdk/auth/finishing/success/AuthFinishingSuccess$State$Content;", "Lru/yoomoney/sdk/auth/finishing/success/AuthFinishingSuccess$State$ErrorAccount;", "Lru/yoomoney/sdk/auth/finishing/success/AuthFinishingSuccess$State$ErrorAcquire;", "Lru/yoomoney/sdk/auth/finishing/success/AuthFinishingSuccess$State$Progress;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public static abstract class State {

        @Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, m150671d2 = {"Lru/yoomoney/sdk/auth/finishing/success/AuthFinishingSuccess$State$Content;", "Lru/yoomoney/sdk/auth/finishing/success/AuthFinishingSuccess$State;", "applicationInfo", "Lru/yoomoney/sdk/auth/api/model/ApplicationInfo;", "(Lru/yoomoney/sdk/auth/api/model/ApplicationInfo;)V", "getApplicationInfo", "()Lru/yoomoney/sdk/auth/api/model/ApplicationInfo;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final /* data */ class Content extends State {

            @NotNull
            private final ApplicationInfo applicationInfo;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Content(@NotNull ApplicationInfo applicationInfo) {
                super(null);
                Intrinsics.m151744j(applicationInfo, "applicationInfo");
                this.applicationInfo = applicationInfo;
            }

            public static /* synthetic */ Content copy$default(Content content, ApplicationInfo applicationInfo, int i3, Object obj) {
                if ((i3 & 1) != 0) {
                    applicationInfo = content.applicationInfo;
                }
                return content.copy(applicationInfo);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final ApplicationInfo getApplicationInfo() {
                return this.applicationInfo;
            }

            @NotNull
            public final Content copy(@NotNull ApplicationInfo applicationInfo) {
                Intrinsics.m151744j(applicationInfo, "applicationInfo");
                return new Content(applicationInfo);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Content) && Intrinsics.m151739e(this.applicationInfo, ((Content) other).applicationInfo);
            }

            @NotNull
            public final ApplicationInfo getApplicationInfo() {
                return this.applicationInfo;
            }

            public int hashCode() {
                return this.applicationInfo.hashCode();
            }

            @NotNull
            public String toString() {
                return "Content(applicationInfo=" + this.applicationInfo + ")";
            }
        }

        /* JADX INFO: loaded from: classes8.dex */
        @Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0015"}, m150671d2 = {"Lru/yoomoney/sdk/auth/finishing/success/AuthFinishingSuccess$State$ErrorAccount;", "Lru/yoomoney/sdk/auth/finishing/success/AuthFinishingSuccess$State;", YooMoneyAuth.KEY_ACCESS_TOKEN, "", YooMoneyAuth.KEY_FAILURE, "Lru/yoomoney/sdk/auth/api/model/Failure;", "(Ljava/lang/String;Lru/yoomoney/sdk/auth/api/model/Failure;)V", "getAccessToken", "()Ljava/lang/String;", "getFailure", "()Lru/yoomoney/sdk/auth/api/model/Failure;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final /* data */ class ErrorAccount extends State {

            @NotNull
            private final String accessToken;

            @NotNull
            private final Failure failure;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ErrorAccount(@NotNull String accessToken, @NotNull Failure failure) {
                super(null);
                Intrinsics.m151744j(accessToken, "accessToken");
                Intrinsics.m151744j(failure, "failure");
                this.accessToken = accessToken;
                this.failure = failure;
            }

            public static /* synthetic */ ErrorAccount copy$default(ErrorAccount errorAccount, String str, Failure failure, int i3, Object obj) {
                if ((i3 & 1) != 0) {
                    str = errorAccount.accessToken;
                }
                if ((i3 & 2) != 0) {
                    failure = errorAccount.failure;
                }
                return errorAccount.copy(str, failure);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getAccessToken() {
                return this.accessToken;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final Failure getFailure() {
                return this.failure;
            }

            @NotNull
            public final ErrorAccount copy(@NotNull String accessToken, @NotNull Failure failure) {
                Intrinsics.m151744j(accessToken, "accessToken");
                Intrinsics.m151744j(failure, "failure");
                return new ErrorAccount(accessToken, failure);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof ErrorAccount)) {
                    return false;
                }
                ErrorAccount errorAccount = (ErrorAccount) other;
                return Intrinsics.m151739e(this.accessToken, errorAccount.accessToken) && Intrinsics.m151739e(this.failure, errorAccount.failure);
            }

            @NotNull
            public final String getAccessToken() {
                return this.accessToken;
            }

            @NotNull
            public final Failure getFailure() {
                return this.failure;
            }

            public int hashCode() {
                return this.failure.hashCode() + (this.accessToken.hashCode() * 31);
            }

            @NotNull
            public String toString() {
                return "ErrorAccount(accessToken=" + this.accessToken + ", failure=" + this.failure + ")";
            }
        }

        /* JADX INFO: loaded from: classes.dex */
        @Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, m150671d2 = {"Lru/yoomoney/sdk/auth/finishing/success/AuthFinishingSuccess$State$ErrorAcquire;", "Lru/yoomoney/sdk/auth/finishing/success/AuthFinishingSuccess$State;", YooMoneyAuth.KEY_FAILURE, "Lru/yoomoney/sdk/auth/api/model/Failure;", "(Lru/yoomoney/sdk/auth/api/model/Failure;)V", "getFailure", "()Lru/yoomoney/sdk/auth/api/model/Failure;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final /* data */ class ErrorAcquire extends State {

            @NotNull
            private final Failure failure;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ErrorAcquire(@NotNull Failure failure) {
                super(null);
                Intrinsics.m151744j(failure, "failure");
                this.failure = failure;
            }

            public static /* synthetic */ ErrorAcquire copy$default(ErrorAcquire errorAcquire, Failure failure, int i3, Object obj) {
                if ((i3 & 1) != 0) {
                    failure = errorAcquire.failure;
                }
                return errorAcquire.copy(failure);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final Failure getFailure() {
                return this.failure;
            }

            @NotNull
            public final ErrorAcquire copy(@NotNull Failure failure) {
                Intrinsics.m151744j(failure, "failure");
                return new ErrorAcquire(failure);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof ErrorAcquire) && Intrinsics.m151739e(this.failure, ((ErrorAcquire) other).failure);
            }

            @NotNull
            public final Failure getFailure() {
                return this.failure;
            }

            public int hashCode() {
                return this.failure.hashCode();
            }

            @NotNull
            public String toString() {
                return "ErrorAcquire(failure=" + this.failure + ")";
            }
        }

        /* JADX INFO: loaded from: classes13.dex */
        @Metadata(m150670d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, m150671d2 = {"Lru/yoomoney/sdk/auth/finishing/success/AuthFinishingSuccess$State$Progress;", "Lru/yoomoney/sdk/auth/finishing/success/AuthFinishingSuccess$State;", "()V", "toString", "", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final class Progress extends State {

            @NotNull
            public static final Progress INSTANCE = new Progress();

            private Progress() {
                super(null);
            }

            @NotNull
            public String toString() {
                return "Progress";
            }
        }

        private State() {
        }

        public /* synthetic */ State(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private AuthFinishingSuccess() {
    }
}
