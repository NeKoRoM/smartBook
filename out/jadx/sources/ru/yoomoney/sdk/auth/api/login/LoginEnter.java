package ru.yoomoney.sdk.auth.api.login;

import com.json.sdk.controller.InterfaceC14040f;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.threeten.p424bp.OffsetDateTime;
import ru.yoomoney.sdk.auth.YooMoneyAuth;
import ru.yoomoney.sdk.auth.api.login.model.LoginProcess;
import ru.yoomoney.sdk.auth.api.model.Failure;
import ru.yoomoney.sdk.auth.qrAuth.QrAuthDeclineWorkerKt;
import ru.yoomoney.sdk.march.Command;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\bÀ\u0002\u0018\u00002\u00020\u0001:\u0006\u0003\u0004\u0005\u0006\u0007\bB\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\t"}, m150671d2 = {"Lru/yoomoney/sdk/auth/api/login/LoginEnter;", "", "()V", "Action", "AnalyticsLogger", "BusinessLogic", "CommandProcessor", "Effect", "State", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class LoginEnter {

    @NotNull
    public static final LoginEnter INSTANCE = new LoginEnter();

    /* JADX INFO: loaded from: classes.dex */
    @Metadata(m150670d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\b\u0003\u0004\u0005\u0006\u0007\b\t\nB\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\b\u000b\f\r\u000e\u000f\u0010\u0011\u0012¨\u0006\u0013"}, m150671d2 = {"Lru/yoomoney/sdk/auth/api/login/LoginEnter$Action;", "", "()V", "CloseLoginInformationDialog", "EnterIdentifierSuccess", "LoginChanged", "LoginEnterFailure", "RestartProcess", "ShowLoginInformationDialog", "ShowMigrationDescriptionScreen", "Submit", "Lru/yoomoney/sdk/auth/api/login/LoginEnter$Action$CloseLoginInformationDialog;", "Lru/yoomoney/sdk/auth/api/login/LoginEnter$Action$EnterIdentifierSuccess;", "Lru/yoomoney/sdk/auth/api/login/LoginEnter$Action$LoginChanged;", "Lru/yoomoney/sdk/auth/api/login/LoginEnter$Action$LoginEnterFailure;", "Lru/yoomoney/sdk/auth/api/login/LoginEnter$Action$RestartProcess;", "Lru/yoomoney/sdk/auth/api/login/LoginEnter$Action$ShowLoginInformationDialog;", "Lru/yoomoney/sdk/auth/api/login/LoginEnter$Action$ShowMigrationDescriptionScreen;", "Lru/yoomoney/sdk/auth/api/login/LoginEnter$Action$Submit;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public static abstract class Action {

        /* JADX INFO: loaded from: classes7.dex */
        @Metadata(m150670d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, m150671d2 = {"Lru/yoomoney/sdk/auth/api/login/LoginEnter$Action$CloseLoginInformationDialog;", "Lru/yoomoney/sdk/auth/api/login/LoginEnter$Action;", "()V", "toString", "", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final class CloseLoginInformationDialog extends Action {

            @NotNull
            public static final CloseLoginInformationDialog INSTANCE = new CloseLoginInformationDialog();

            private CloseLoginInformationDialog() {
                super(null);
            }

            @NotNull
            public String toString() {
                return "CloseLoginInformationDialog";
            }
        }

        @Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, m150671d2 = {"Lru/yoomoney/sdk/auth/api/login/LoginEnter$Action$EnterIdentifierSuccess;", "Lru/yoomoney/sdk/auth/api/login/LoginEnter$Action;", "process", "Lru/yoomoney/sdk/auth/api/login/model/LoginProcess;", "(Lru/yoomoney/sdk/auth/api/login/model/LoginProcess;)V", "getProcess", "()Lru/yoomoney/sdk/auth/api/login/model/LoginProcess;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final /* data */ class EnterIdentifierSuccess extends Action {

            @NotNull
            private final LoginProcess process;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public EnterIdentifierSuccess(@NotNull LoginProcess process) {
                super(null);
                Intrinsics.m151744j(process, "process");
                this.process = process;
            }

            public static /* synthetic */ EnterIdentifierSuccess copy$default(EnterIdentifierSuccess enterIdentifierSuccess, LoginProcess loginProcess, int i3, Object obj) {
                if ((i3 & 1) != 0) {
                    loginProcess = enterIdentifierSuccess.process;
                }
                return enterIdentifierSuccess.copy(loginProcess);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final LoginProcess getProcess() {
                return this.process;
            }

            @NotNull
            public final EnterIdentifierSuccess copy(@NotNull LoginProcess process) {
                Intrinsics.m151744j(process, "process");
                return new EnterIdentifierSuccess(process);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof EnterIdentifierSuccess) && Intrinsics.m151739e(this.process, ((EnterIdentifierSuccess) other).process);
            }

            @NotNull
            public final LoginProcess getProcess() {
                return this.process;
            }

            public int hashCode() {
                return this.process.hashCode();
            }

            @NotNull
            public String toString() {
                return "EnterIdentifierSuccess(process=" + this.process + ")";
            }
        }

        /* JADX INFO: loaded from: classes4.dex */
        @Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, m150671d2 = {"Lru/yoomoney/sdk/auth/api/login/LoginEnter$Action$LoginChanged;", "Lru/yoomoney/sdk/auth/api/login/LoginEnter$Action;", "value", "", "(Ljava/lang/String;)V", "getValue", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final /* data */ class LoginChanged extends Action {

            @NotNull
            private final String value;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public LoginChanged(@NotNull String value) {
                super(null);
                Intrinsics.m151744j(value, "value");
                this.value = value;
            }

            public static /* synthetic */ LoginChanged copy$default(LoginChanged loginChanged, String str, int i3, Object obj) {
                if ((i3 & 1) != 0) {
                    str = loginChanged.value;
                }
                return loginChanged.copy(str);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getValue() {
                return this.value;
            }

            @NotNull
            public final LoginChanged copy(@NotNull String value) {
                Intrinsics.m151744j(value, "value");
                return new LoginChanged(value);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof LoginChanged) && Intrinsics.m151739e(this.value, ((LoginChanged) other).value);
            }

            @NotNull
            public final String getValue() {
                return this.value;
            }

            public int hashCode() {
                return this.value.hashCode();
            }

            @NotNull
            public String toString() {
                return "LoginChanged(value=" + this.value + ")";
            }
        }

        /* JADX INFO: loaded from: classes7.dex */
        @Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, m150671d2 = {"Lru/yoomoney/sdk/auth/api/login/LoginEnter$Action$LoginEnterFailure;", "Lru/yoomoney/sdk/auth/api/login/LoginEnter$Action;", YooMoneyAuth.KEY_FAILURE, "Lru/yoomoney/sdk/auth/api/model/Failure;", "(Lru/yoomoney/sdk/auth/api/model/Failure;)V", "getFailure", "()Lru/yoomoney/sdk/auth/api/model/Failure;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final /* data */ class LoginEnterFailure extends Action {

            @NotNull
            private final Failure failure;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public LoginEnterFailure(@NotNull Failure failure) {
                super(null);
                Intrinsics.m151744j(failure, "failure");
                this.failure = failure;
            }

            public static /* synthetic */ LoginEnterFailure copy$default(LoginEnterFailure loginEnterFailure, Failure failure, int i3, Object obj) {
                if ((i3 & 1) != 0) {
                    failure = loginEnterFailure.failure;
                }
                return loginEnterFailure.copy(failure);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final Failure getFailure() {
                return this.failure;
            }

            @NotNull
            public final LoginEnterFailure copy(@NotNull Failure failure) {
                Intrinsics.m151744j(failure, "failure");
                return new LoginEnterFailure(failure);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof LoginEnterFailure) && Intrinsics.m151739e(this.failure, ((LoginEnterFailure) other).failure);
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
                return "LoginEnterFailure(failure=" + this.failure + ")";
            }
        }

        /* JADX INFO: loaded from: classes9.dex */
        @Metadata(m150670d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, m150671d2 = {"Lru/yoomoney/sdk/auth/api/login/LoginEnter$Action$RestartProcess;", "Lru/yoomoney/sdk/auth/api/login/LoginEnter$Action;", "()V", "toString", "", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final class RestartProcess extends Action {

            @NotNull
            public static final RestartProcess INSTANCE = new RestartProcess();

            private RestartProcess() {
                super(null);
            }

            @NotNull
            public String toString() {
                return "RestartProcess";
            }
        }

        /* JADX INFO: loaded from: classes12.dex */
        @Metadata(m150670d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, m150671d2 = {"Lru/yoomoney/sdk/auth/api/login/LoginEnter$Action$ShowLoginInformationDialog;", "Lru/yoomoney/sdk/auth/api/login/LoginEnter$Action;", "()V", "toString", "", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final class ShowLoginInformationDialog extends Action {

            @NotNull
            public static final ShowLoginInformationDialog INSTANCE = new ShowLoginInformationDialog();

            private ShowLoginInformationDialog() {
                super(null);
            }

            @NotNull
            public String toString() {
                return "ShowLoginInformationDialog";
            }
        }

        /* JADX INFO: loaded from: classes9.dex */
        @Metadata(m150670d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, m150671d2 = {"Lru/yoomoney/sdk/auth/api/login/LoginEnter$Action$ShowMigrationDescriptionScreen;", "Lru/yoomoney/sdk/auth/api/login/LoginEnter$Action;", "()V", "toString", "", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final class ShowMigrationDescriptionScreen extends Action {

            @NotNull
            public static final ShowMigrationDescriptionScreen INSTANCE = new ShowMigrationDescriptionScreen();

            private ShowMigrationDescriptionScreen() {
                super(null);
            }

            @NotNull
            public String toString() {
                return "ShowMigrationDescriptionScreen";
            }
        }

        /* JADX INFO: loaded from: classes12.dex */
        @Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0015"}, m150671d2 = {"Lru/yoomoney/sdk/auth/api/login/LoginEnter$Action$Submit;", "Lru/yoomoney/sdk/auth/api/login/LoginEnter$Action;", QrAuthDeclineWorkerKt.KEY_PROCESS_ID, "", "expireAt", "Lorg/threeten/bp/OffsetDateTime;", "(Ljava/lang/String;Lorg/threeten/bp/OffsetDateTime;)V", "getExpireAt", "()Lorg/threeten/bp/OffsetDateTime;", "getProcessId", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final /* data */ class Submit extends Action {

            @NotNull
            private final OffsetDateTime expireAt;

            @NotNull
            private final String processId;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Submit(@NotNull String processId, @NotNull OffsetDateTime expireAt) {
                super(null);
                Intrinsics.m151744j(processId, "processId");
                Intrinsics.m151744j(expireAt, "expireAt");
                this.processId = processId;
                this.expireAt = expireAt;
            }

            public static /* synthetic */ Submit copy$default(Submit submit, String str, OffsetDateTime offsetDateTime, int i3, Object obj) {
                if ((i3 & 1) != 0) {
                    str = submit.processId;
                }
                if ((i3 & 2) != 0) {
                    offsetDateTime = submit.expireAt;
                }
                return submit.copy(str, offsetDateTime);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getProcessId() {
                return this.processId;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final OffsetDateTime getExpireAt() {
                return this.expireAt;
            }

            @NotNull
            public final Submit copy(@NotNull String processId, @NotNull OffsetDateTime expireAt) {
                Intrinsics.m151744j(processId, "processId");
                Intrinsics.m151744j(expireAt, "expireAt");
                return new Submit(processId, expireAt);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Submit)) {
                    return false;
                }
                Submit submit = (Submit) other;
                return Intrinsics.m151739e(this.processId, submit.processId) && Intrinsics.m151739e(this.expireAt, submit.expireAt);
            }

            @NotNull
            public final OffsetDateTime getExpireAt() {
                return this.expireAt;
            }

            @NotNull
            public final String getProcessId() {
                return this.processId;
            }

            public int hashCode() {
                return this.expireAt.hashCode() + (this.processId.hashCode() * 31);
            }

            @NotNull
            public String toString() {
                return "Submit(processId=" + this.processId + ", expireAt=" + this.expireAt + ")";
            }
        }

        private Action() {
        }

        public /* synthetic */ Action(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\b"}, m150671d2 = {"Lru/yoomoney/sdk/auth/api/login/LoginEnter$AnalyticsLogger;", "", "invoke", "", "state", "Lru/yoomoney/sdk/auth/api/login/LoginEnter$State;", "action", "Lru/yoomoney/sdk/auth/api/login/LoginEnter$Action;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public interface AnalyticsLogger {
        void invoke(@NotNull State state, @NotNull Action action);
    }

    /* JADX INFO: loaded from: classes10.dex */
    @Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u000024\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012$\u0012\"\u0012\u0004\u0012\u00020\u0002\u0012\u0010\u0012\u000e\u0012\u0002\b\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00040\u0001J9\u0010\u0007\u001a\"\u0012\u0004\u0012\u00020\u0002\u0012\u0010\u0012\u000e\u0012\u0002\b\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00042\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0003H¦\u0002¨\u0006\n"}, m150671d2 = {"Lru/yoomoney/sdk/auth/api/login/LoginEnter$BusinessLogic;", "Lkotlin/Function2;", "Lru/yoomoney/sdk/auth/api/login/LoginEnter$State;", "Lru/yoomoney/sdk/auth/api/login/LoginEnter$Action;", "Lkotlin/Triple;", "Lru/yoomoney/sdk/march/Command;", "Lru/yoomoney/sdk/auth/api/login/LoginEnter$Effect;", "invoke", "state", "action", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public interface BusinessLogic extends Function2<State, Action, Triple<? extends State, ? extends Command<?, ? extends Action>, ? extends Effect>> {
        @Override // kotlin.jvm.functions.Function2
        /* synthetic */ Object invoke(Object obj, Object obj2);

        @NotNull
        Triple<State, Command<?, Action>, Effect> invoke(@NotNull State state, @NotNull Action action);
    }

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J#\u0010\u0002\u001a\u00020\u00032\u0010\u0010\u0004\u001a\f\u0012\u0002\b\u0003\u0012\u0004\u0012\u00020\u00030\u0005H¦Bø\u0001\u0000¢\u0006\u0002\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0007"}, m150671d2 = {"Lru/yoomoney/sdk/auth/api/login/LoginEnter$CommandProcessor;", "", "invoke", "Lru/yoomoney/sdk/auth/api/login/LoginEnter$Action;", InterfaceC14040f.b.COMMAND, "Lru/yoomoney/sdk/march/Command;", "(Lru/yoomoney/sdk/march/Command;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public interface CommandProcessor {
        @Nullable
        Object invoke(@NotNull Command<?, ? extends Action> command, @NotNull Continuation<? super Action> continuation);
    }

    /* JADX INFO: loaded from: classes14.dex */
    @Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0005\u0003\u0004\u0005\u0006\u0007B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0005\b\t\n\u000b\f¨\u0006\r"}, m150671d2 = {"Lru/yoomoney/sdk/auth/api/login/LoginEnter$Effect;", "", "()V", "OpenMigrationDescriptionScreen", "ResetProcess", "ShowExpireDialog", "ShowFailure", "ShowNextStep", "Lru/yoomoney/sdk/auth/api/login/LoginEnter$Effect$OpenMigrationDescriptionScreen;", "Lru/yoomoney/sdk/auth/api/login/LoginEnter$Effect$ResetProcess;", "Lru/yoomoney/sdk/auth/api/login/LoginEnter$Effect$ShowExpireDialog;", "Lru/yoomoney/sdk/auth/api/login/LoginEnter$Effect$ShowFailure;", "Lru/yoomoney/sdk/auth/api/login/LoginEnter$Effect$ShowNextStep;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public static abstract class Effect {

        /* JADX INFO: loaded from: classes.dex */
        @Metadata(m150670d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, m150671d2 = {"Lru/yoomoney/sdk/auth/api/login/LoginEnter$Effect$OpenMigrationDescriptionScreen;", "Lru/yoomoney/sdk/auth/api/login/LoginEnter$Effect;", "()V", "toString", "", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final class OpenMigrationDescriptionScreen extends Effect {

            @NotNull
            public static final OpenMigrationDescriptionScreen INSTANCE = new OpenMigrationDescriptionScreen();

            private OpenMigrationDescriptionScreen() {
                super(null);
            }

            @NotNull
            public String toString() {
                return "OpenMigrationDescriptionScreen";
            }
        }

        /* JADX INFO: loaded from: classes2.dex */
        @Metadata(m150670d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, m150671d2 = {"Lru/yoomoney/sdk/auth/api/login/LoginEnter$Effect$ResetProcess;", "Lru/yoomoney/sdk/auth/api/login/LoginEnter$Effect;", "()V", "toString", "", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final class ResetProcess extends Effect {

            @NotNull
            public static final ResetProcess INSTANCE = new ResetProcess();

            private ResetProcess() {
                super(null);
            }

            @NotNull
            public String toString() {
                return "ResetProcess";
            }
        }

        /* JADX INFO: loaded from: classes6.dex */
        @Metadata(m150670d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, m150671d2 = {"Lru/yoomoney/sdk/auth/api/login/LoginEnter$Effect$ShowExpireDialog;", "Lru/yoomoney/sdk/auth/api/login/LoginEnter$Effect;", "()V", "toString", "", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final class ShowExpireDialog extends Effect {

            @NotNull
            public static final ShowExpireDialog INSTANCE = new ShowExpireDialog();

            private ShowExpireDialog() {
                super(null);
            }

            @NotNull
            public String toString() {
                return "ShowExpireDialog";
            }
        }

        /* JADX INFO: loaded from: classes10.dex */
        @Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0015"}, m150671d2 = {"Lru/yoomoney/sdk/auth/api/login/LoginEnter$Effect$ShowFailure;", "Lru/yoomoney/sdk/auth/api/login/LoginEnter$Effect;", YooMoneyAuth.KEY_FAILURE, "Lru/yoomoney/sdk/auth/api/model/Failure;", "value", "", "(Lru/yoomoney/sdk/auth/api/model/Failure;Ljava/lang/String;)V", "getFailure", "()Lru/yoomoney/sdk/auth/api/model/Failure;", "getValue", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final /* data */ class ShowFailure extends Effect {

            @NotNull
            private final Failure failure;

            @NotNull
            private final String value;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ShowFailure(@NotNull Failure failure, @NotNull String value) {
                super(null);
                Intrinsics.m151744j(failure, "failure");
                Intrinsics.m151744j(value, "value");
                this.failure = failure;
                this.value = value;
            }

            public static /* synthetic */ ShowFailure copy$default(ShowFailure showFailure, Failure failure, String str, int i3, Object obj) {
                if ((i3 & 1) != 0) {
                    failure = showFailure.failure;
                }
                if ((i3 & 2) != 0) {
                    str = showFailure.value;
                }
                return showFailure.copy(failure, str);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final Failure getFailure() {
                return this.failure;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getValue() {
                return this.value;
            }

            @NotNull
            public final ShowFailure copy(@NotNull Failure failure, @NotNull String value) {
                Intrinsics.m151744j(failure, "failure");
                Intrinsics.m151744j(value, "value");
                return new ShowFailure(failure, value);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof ShowFailure)) {
                    return false;
                }
                ShowFailure showFailure = (ShowFailure) other;
                return Intrinsics.m151739e(this.failure, showFailure.failure) && Intrinsics.m151739e(this.value, showFailure.value);
            }

            @NotNull
            public final Failure getFailure() {
                return this.failure;
            }

            @NotNull
            public final String getValue() {
                return this.value;
            }

            public int hashCode() {
                return this.value.hashCode() + (this.failure.hashCode() * 31);
            }

            @NotNull
            public String toString() {
                return "ShowFailure(failure=" + this.failure + ", value=" + this.value + ")";
            }
        }

        @Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, m150671d2 = {"Lru/yoomoney/sdk/auth/api/login/LoginEnter$Effect$ShowNextStep;", "Lru/yoomoney/sdk/auth/api/login/LoginEnter$Effect;", "process", "Lru/yoomoney/sdk/auth/api/login/model/LoginProcess;", "(Lru/yoomoney/sdk/auth/api/login/model/LoginProcess;)V", "getProcess", "()Lru/yoomoney/sdk/auth/api/login/model/LoginProcess;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final /* data */ class ShowNextStep extends Effect {

            @NotNull
            private final LoginProcess process;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ShowNextStep(@NotNull LoginProcess process) {
                super(null);
                Intrinsics.m151744j(process, "process");
                this.process = process;
            }

            public static /* synthetic */ ShowNextStep copy$default(ShowNextStep showNextStep, LoginProcess loginProcess, int i3, Object obj) {
                if ((i3 & 1) != 0) {
                    loginProcess = showNextStep.process;
                }
                return showNextStep.copy(loginProcess);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final LoginProcess getProcess() {
                return this.process;
            }

            @NotNull
            public final ShowNextStep copy(@NotNull LoginProcess process) {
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
            public final LoginProcess getProcess() {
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

    /* JADX INFO: loaded from: classes9.dex */
    @Metadata(m150670d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0003\u0004\u0005B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0003\u0006\u0007\b¨\u0006\t"}, m150671d2 = {"Lru/yoomoney/sdk/auth/api/login/LoginEnter$State;", "", "()V", "Content", "LoginInformationDialog", "Progress", "Lru/yoomoney/sdk/auth/api/login/LoginEnter$State$Content;", "Lru/yoomoney/sdk/auth/api/login/LoginEnter$State$LoginInformationDialog;", "Lru/yoomoney/sdk/auth/api/login/LoginEnter$State$Progress;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public static abstract class State {

        /* JADX INFO: loaded from: classes3.dex */
        @Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, m150671d2 = {"Lru/yoomoney/sdk/auth/api/login/LoginEnter$State$Content;", "Lru/yoomoney/sdk/auth/api/login/LoginEnter$State;", "value", "", "(Ljava/lang/String;)V", "getValue", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final /* data */ class Content extends State {

            @NotNull
            private final String value;

            /* JADX WARN: Multi-variable type inference failed */
            public Content() {
                this(null, 1, 0 == true ? 1 : 0);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Content(@NotNull String value) {
                super(null);
                Intrinsics.m151744j(value, "value");
                this.value = value;
            }

            public /* synthetic */ Content(String str, int i3, DefaultConstructorMarker defaultConstructorMarker) {
                this((i3 & 1) != 0 ? "" : str);
            }

            public static /* synthetic */ Content copy$default(Content content, String str, int i3, Object obj) {
                if ((i3 & 1) != 0) {
                    str = content.value;
                }
                return content.copy(str);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getValue() {
                return this.value;
            }

            @NotNull
            public final Content copy(@NotNull String value) {
                Intrinsics.m151744j(value, "value");
                return new Content(value);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Content) && Intrinsics.m151739e(this.value, ((Content) other).value);
            }

            @NotNull
            public final String getValue() {
                return this.value;
            }

            public int hashCode() {
                return this.value.hashCode();
            }

            @NotNull
            public String toString() {
                return "Content(value=" + this.value + ")";
            }
        }

        /* JADX INFO: loaded from: classes4.dex */
        @Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, m150671d2 = {"Lru/yoomoney/sdk/auth/api/login/LoginEnter$State$LoginInformationDialog;", "Lru/yoomoney/sdk/auth/api/login/LoginEnter$State;", "value", "", "(Ljava/lang/String;)V", "getValue", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final /* data */ class LoginInformationDialog extends State {

            @NotNull
            private final String value;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public LoginInformationDialog(@NotNull String value) {
                super(null);
                Intrinsics.m151744j(value, "value");
                this.value = value;
            }

            public static /* synthetic */ LoginInformationDialog copy$default(LoginInformationDialog loginInformationDialog, String str, int i3, Object obj) {
                if ((i3 & 1) != 0) {
                    str = loginInformationDialog.value;
                }
                return loginInformationDialog.copy(str);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getValue() {
                return this.value;
            }

            @NotNull
            public final LoginInformationDialog copy(@NotNull String value) {
                Intrinsics.m151744j(value, "value");
                return new LoginInformationDialog(value);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof LoginInformationDialog) && Intrinsics.m151739e(this.value, ((LoginInformationDialog) other).value);
            }

            @NotNull
            public final String getValue() {
                return this.value;
            }

            public int hashCode() {
                return this.value.hashCode();
            }

            @NotNull
            public String toString() {
                return "LoginInformationDialog(value=" + this.value + ")";
            }
        }

        /* JADX INFO: loaded from: classes5.dex */
        @Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, m150671d2 = {"Lru/yoomoney/sdk/auth/api/login/LoginEnter$State$Progress;", "Lru/yoomoney/sdk/auth/api/login/LoginEnter$State;", "value", "", "(Ljava/lang/String;)V", "getValue", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final /* data */ class Progress extends State {

            @NotNull
            private final String value;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Progress(@NotNull String value) {
                super(null);
                Intrinsics.m151744j(value, "value");
                this.value = value;
            }

            public static /* synthetic */ Progress copy$default(Progress progress, String str, int i3, Object obj) {
                if ((i3 & 1) != 0) {
                    str = progress.value;
                }
                return progress.copy(str);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getValue() {
                return this.value;
            }

            @NotNull
            public final Progress copy(@NotNull String value) {
                Intrinsics.m151744j(value, "value");
                return new Progress(value);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Progress) && Intrinsics.m151739e(this.value, ((Progress) other).value);
            }

            @NotNull
            public final String getValue() {
                return this.value;
            }

            public int hashCode() {
                return this.value.hashCode();
            }

            @NotNull
            public String toString() {
                return "Progress(value=" + this.value + ")";
            }
        }

        private State() {
        }

        public /* synthetic */ State(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private LoginEnter() {
    }
}
