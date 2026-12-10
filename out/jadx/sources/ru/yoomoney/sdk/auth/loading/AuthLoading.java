package ru.yoomoney.sdk.auth.loading;

import android.net.Uri;
import com.json.sdk.controller.InterfaceC14040f;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.auth.PhoneIdentifier;
import ru.yoomoney.sdk.auth.YooMoneyAuth;
import ru.yoomoney.sdk.auth.api.enrollment.model.EnrollmentProcess;
import ru.yoomoney.sdk.auth.api.login.model.LoginProcess;
import ru.yoomoney.sdk.auth.api.login.model.LoginProcessEnterOauthCode;
import ru.yoomoney.sdk.auth.api.migration.model.MigrationProcess;
import ru.yoomoney.sdk.auth.api.model.Failure;
import ru.yoomoney.sdk.march.Command;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\bÀ\u0002\u0018\u00002\u00020\u0001:\u0005\u0003\u0004\u0005\u0006\u0007B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\b"}, m150671d2 = {"Lru/yoomoney/sdk/auth/loading/AuthLoading;", "", "()V", "Action", "BusinessLogic", "CommandProcessor", "Effect", "State", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class AuthLoading {

    @NotNull
    public static final AuthLoading INSTANCE = new AuthLoading();

    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(m150670d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\f\u0003\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000eB\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\f\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a¨\u0006\u001b"}, m150671d2 = {"Lru/yoomoney/sdk/auth/loading/AuthLoading$Action;", "", "()V", "EnrollmentSetPhoneSuccess", "EnrollmentSuccess", "EnterIdentifierSuccess", "ExecuteEnrollmentSetPhone", "ExecuteEnterIdentifier", "Fail", "Finish", "HandleSberIdResponse", "HandleVkIdResponse", "Load", "LoginSuccess", "MigrationSuccess", "Lru/yoomoney/sdk/auth/loading/AuthLoading$Action$EnrollmentSetPhoneSuccess;", "Lru/yoomoney/sdk/auth/loading/AuthLoading$Action$EnrollmentSuccess;", "Lru/yoomoney/sdk/auth/loading/AuthLoading$Action$EnterIdentifierSuccess;", "Lru/yoomoney/sdk/auth/loading/AuthLoading$Action$ExecuteEnrollmentSetPhone;", "Lru/yoomoney/sdk/auth/loading/AuthLoading$Action$ExecuteEnterIdentifier;", "Lru/yoomoney/sdk/auth/loading/AuthLoading$Action$Fail;", "Lru/yoomoney/sdk/auth/loading/AuthLoading$Action$Finish;", "Lru/yoomoney/sdk/auth/loading/AuthLoading$Action$HandleSberIdResponse;", "Lru/yoomoney/sdk/auth/loading/AuthLoading$Action$HandleVkIdResponse;", "Lru/yoomoney/sdk/auth/loading/AuthLoading$Action$Load;", "Lru/yoomoney/sdk/auth/loading/AuthLoading$Action$LoginSuccess;", "Lru/yoomoney/sdk/auth/loading/AuthLoading$Action$MigrationSuccess;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public static abstract class Action {

        /* JADX INFO: loaded from: classes7.dex */
        @Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, m150671d2 = {"Lru/yoomoney/sdk/auth/loading/AuthLoading$Action$EnrollmentSetPhoneSuccess;", "Lru/yoomoney/sdk/auth/loading/AuthLoading$Action;", "process", "Lru/yoomoney/sdk/auth/api/enrollment/model/EnrollmentProcess;", "(Lru/yoomoney/sdk/auth/api/enrollment/model/EnrollmentProcess;)V", "getProcess", "()Lru/yoomoney/sdk/auth/api/enrollment/model/EnrollmentProcess;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final /* data */ class EnrollmentSetPhoneSuccess extends Action {

            @NotNull
            private final EnrollmentProcess process;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public EnrollmentSetPhoneSuccess(@NotNull EnrollmentProcess process) {
                super(null);
                Intrinsics.m151744j(process, "process");
                this.process = process;
            }

            public static /* synthetic */ EnrollmentSetPhoneSuccess copy$default(EnrollmentSetPhoneSuccess enrollmentSetPhoneSuccess, EnrollmentProcess enrollmentProcess, int i3, Object obj) {
                if ((i3 & 1) != 0) {
                    enrollmentProcess = enrollmentSetPhoneSuccess.process;
                }
                return enrollmentSetPhoneSuccess.copy(enrollmentProcess);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final EnrollmentProcess getProcess() {
                return this.process;
            }

            @NotNull
            public final EnrollmentSetPhoneSuccess copy(@NotNull EnrollmentProcess process) {
                Intrinsics.m151744j(process, "process");
                return new EnrollmentSetPhoneSuccess(process);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof EnrollmentSetPhoneSuccess) && Intrinsics.m151739e(this.process, ((EnrollmentSetPhoneSuccess) other).process);
            }

            @NotNull
            public final EnrollmentProcess getProcess() {
                return this.process;
            }

            public int hashCode() {
                return this.process.hashCode();
            }

            @NotNull
            public String toString() {
                return "EnrollmentSetPhoneSuccess(process=" + this.process + ")";
            }
        }

        /* JADX INFO: loaded from: classes8.dex */
        @Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, m150671d2 = {"Lru/yoomoney/sdk/auth/loading/AuthLoading$Action$EnrollmentSuccess;", "Lru/yoomoney/sdk/auth/loading/AuthLoading$Action;", "process", "Lru/yoomoney/sdk/auth/api/enrollment/model/EnrollmentProcess;", "(Lru/yoomoney/sdk/auth/api/enrollment/model/EnrollmentProcess;)V", "getProcess", "()Lru/yoomoney/sdk/auth/api/enrollment/model/EnrollmentProcess;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final /* data */ class EnrollmentSuccess extends Action {

            @NotNull
            private final EnrollmentProcess process;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public EnrollmentSuccess(@NotNull EnrollmentProcess process) {
                super(null);
                Intrinsics.m151744j(process, "process");
                this.process = process;
            }

            public static /* synthetic */ EnrollmentSuccess copy$default(EnrollmentSuccess enrollmentSuccess, EnrollmentProcess enrollmentProcess, int i3, Object obj) {
                if ((i3 & 1) != 0) {
                    enrollmentProcess = enrollmentSuccess.process;
                }
                return enrollmentSuccess.copy(enrollmentProcess);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final EnrollmentProcess getProcess() {
                return this.process;
            }

            @NotNull
            public final EnrollmentSuccess copy(@NotNull EnrollmentProcess process) {
                Intrinsics.m151744j(process, "process");
                return new EnrollmentSuccess(process);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof EnrollmentSuccess) && Intrinsics.m151739e(this.process, ((EnrollmentSuccess) other).process);
            }

            @NotNull
            public final EnrollmentProcess getProcess() {
                return this.process;
            }

            public int hashCode() {
                return this.process.hashCode();
            }

            @NotNull
            public String toString() {
                return "EnrollmentSuccess(process=" + this.process + ")";
            }
        }

        @Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, m150671d2 = {"Lru/yoomoney/sdk/auth/loading/AuthLoading$Action$EnterIdentifierSuccess;", "Lru/yoomoney/sdk/auth/loading/AuthLoading$Action;", "process", "Lru/yoomoney/sdk/auth/api/login/model/LoginProcess;", "(Lru/yoomoney/sdk/auth/api/login/model/LoginProcess;)V", "getProcess", "()Lru/yoomoney/sdk/auth/api/login/model/LoginProcess;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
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

        /* JADX INFO: loaded from: classes6.dex */
        @Metadata(m150670d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0016"}, m150671d2 = {"Lru/yoomoney/sdk/auth/loading/AuthLoading$Action$ExecuteEnrollmentSetPhone;", "Lru/yoomoney/sdk/auth/loading/AuthLoading$Action;", "phoneIdentifier", "Lru/yoomoney/sdk/auth/PhoneIdentifier;", "process", "Lru/yoomoney/sdk/auth/api/enrollment/model/EnrollmentProcess;", "(Lru/yoomoney/sdk/auth/PhoneIdentifier;Lru/yoomoney/sdk/auth/api/enrollment/model/EnrollmentProcess;)V", "getPhoneIdentifier", "()Lru/yoomoney/sdk/auth/PhoneIdentifier;", "getProcess", "()Lru/yoomoney/sdk/auth/api/enrollment/model/EnrollmentProcess;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final /* data */ class ExecuteEnrollmentSetPhone extends Action {

            @NotNull
            private final PhoneIdentifier phoneIdentifier;

            @NotNull
            private final EnrollmentProcess process;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ExecuteEnrollmentSetPhone(@NotNull PhoneIdentifier phoneIdentifier, @NotNull EnrollmentProcess process) {
                super(null);
                Intrinsics.m151744j(phoneIdentifier, "phoneIdentifier");
                Intrinsics.m151744j(process, "process");
                this.phoneIdentifier = phoneIdentifier;
                this.process = process;
            }

            public static /* synthetic */ ExecuteEnrollmentSetPhone copy$default(ExecuteEnrollmentSetPhone executeEnrollmentSetPhone, PhoneIdentifier phoneIdentifier, EnrollmentProcess enrollmentProcess, int i3, Object obj) {
                if ((i3 & 1) != 0) {
                    phoneIdentifier = executeEnrollmentSetPhone.phoneIdentifier;
                }
                if ((i3 & 2) != 0) {
                    enrollmentProcess = executeEnrollmentSetPhone.process;
                }
                return executeEnrollmentSetPhone.copy(phoneIdentifier, enrollmentProcess);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final PhoneIdentifier getPhoneIdentifier() {
                return this.phoneIdentifier;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final EnrollmentProcess getProcess() {
                return this.process;
            }

            @NotNull
            public final ExecuteEnrollmentSetPhone copy(@NotNull PhoneIdentifier phoneIdentifier, @NotNull EnrollmentProcess process) {
                Intrinsics.m151744j(phoneIdentifier, "phoneIdentifier");
                Intrinsics.m151744j(process, "process");
                return new ExecuteEnrollmentSetPhone(phoneIdentifier, process);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof ExecuteEnrollmentSetPhone)) {
                    return false;
                }
                ExecuteEnrollmentSetPhone executeEnrollmentSetPhone = (ExecuteEnrollmentSetPhone) other;
                return Intrinsics.m151739e(this.phoneIdentifier, executeEnrollmentSetPhone.phoneIdentifier) && Intrinsics.m151739e(this.process, executeEnrollmentSetPhone.process);
            }

            @NotNull
            public final PhoneIdentifier getPhoneIdentifier() {
                return this.phoneIdentifier;
            }

            @NotNull
            public final EnrollmentProcess getProcess() {
                return this.process;
            }

            public int hashCode() {
                return this.process.hashCode() + (this.phoneIdentifier.hashCode() * 31);
            }

            @NotNull
            public String toString() {
                return "ExecuteEnrollmentSetPhone(phoneIdentifier=" + this.phoneIdentifier + ", process=" + this.process + ")";
            }
        }

        /* JADX INFO: loaded from: classes11.dex */
        @Metadata(m150670d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0016"}, m150671d2 = {"Lru/yoomoney/sdk/auth/loading/AuthLoading$Action$ExecuteEnterIdentifier;", "Lru/yoomoney/sdk/auth/loading/AuthLoading$Action;", "phoneIdentifier", "Lru/yoomoney/sdk/auth/PhoneIdentifier;", "process", "Lru/yoomoney/sdk/auth/api/login/model/LoginProcess;", "(Lru/yoomoney/sdk/auth/PhoneIdentifier;Lru/yoomoney/sdk/auth/api/login/model/LoginProcess;)V", "getPhoneIdentifier", "()Lru/yoomoney/sdk/auth/PhoneIdentifier;", "getProcess", "()Lru/yoomoney/sdk/auth/api/login/model/LoginProcess;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final /* data */ class ExecuteEnterIdentifier extends Action {

            @NotNull
            private final PhoneIdentifier phoneIdentifier;

            @NotNull
            private final LoginProcess process;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ExecuteEnterIdentifier(@NotNull PhoneIdentifier phoneIdentifier, @NotNull LoginProcess process) {
                super(null);
                Intrinsics.m151744j(phoneIdentifier, "phoneIdentifier");
                Intrinsics.m151744j(process, "process");
                this.phoneIdentifier = phoneIdentifier;
                this.process = process;
            }

            public static /* synthetic */ ExecuteEnterIdentifier copy$default(ExecuteEnterIdentifier executeEnterIdentifier, PhoneIdentifier phoneIdentifier, LoginProcess loginProcess, int i3, Object obj) {
                if ((i3 & 1) != 0) {
                    phoneIdentifier = executeEnterIdentifier.phoneIdentifier;
                }
                if ((i3 & 2) != 0) {
                    loginProcess = executeEnterIdentifier.process;
                }
                return executeEnterIdentifier.copy(phoneIdentifier, loginProcess);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final PhoneIdentifier getPhoneIdentifier() {
                return this.phoneIdentifier;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final LoginProcess getProcess() {
                return this.process;
            }

            @NotNull
            public final ExecuteEnterIdentifier copy(@NotNull PhoneIdentifier phoneIdentifier, @NotNull LoginProcess process) {
                Intrinsics.m151744j(phoneIdentifier, "phoneIdentifier");
                Intrinsics.m151744j(process, "process");
                return new ExecuteEnterIdentifier(phoneIdentifier, process);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof ExecuteEnterIdentifier)) {
                    return false;
                }
                ExecuteEnterIdentifier executeEnterIdentifier = (ExecuteEnterIdentifier) other;
                return Intrinsics.m151739e(this.phoneIdentifier, executeEnterIdentifier.phoneIdentifier) && Intrinsics.m151739e(this.process, executeEnterIdentifier.process);
            }

            @NotNull
            public final PhoneIdentifier getPhoneIdentifier() {
                return this.phoneIdentifier;
            }

            @NotNull
            public final LoginProcess getProcess() {
                return this.process;
            }

            public int hashCode() {
                return this.process.hashCode() + (this.phoneIdentifier.hashCode() * 31);
            }

            @NotNull
            public String toString() {
                return "ExecuteEnterIdentifier(phoneIdentifier=" + this.phoneIdentifier + ", process=" + this.process + ")";
            }
        }

        /* JADX INFO: loaded from: classes9.dex */
        @Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, m150671d2 = {"Lru/yoomoney/sdk/auth/loading/AuthLoading$Action$Fail;", "Lru/yoomoney/sdk/auth/loading/AuthLoading$Action;", YooMoneyAuth.KEY_FAILURE, "Lru/yoomoney/sdk/auth/api/model/Failure;", "(Lru/yoomoney/sdk/auth/api/model/Failure;)V", "getFailure", "()Lru/yoomoney/sdk/auth/api/model/Failure;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final /* data */ class Fail extends Action {

            @NotNull
            private final Failure failure;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Fail(@NotNull Failure failure) {
                super(null);
                Intrinsics.m151744j(failure, "failure");
                this.failure = failure;
            }

            public static /* synthetic */ Fail copy$default(Fail fail, Failure failure, int i3, Object obj) {
                if ((i3 & 1) != 0) {
                    failure = fail.failure;
                }
                return fail.copy(failure);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final Failure getFailure() {
                return this.failure;
            }

            @NotNull
            public final Fail copy(@NotNull Failure failure) {
                Intrinsics.m151744j(failure, "failure");
                return new Fail(failure);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Fail) && Intrinsics.m151739e(this.failure, ((Fail) other).failure);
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
                return "Fail(failure=" + this.failure + ")";
            }
        }

        /* JADX INFO: loaded from: classes14.dex */
        @Metadata(m150670d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, m150671d2 = {"Lru/yoomoney/sdk/auth/loading/AuthLoading$Action$Finish;", "Lru/yoomoney/sdk/auth/loading/AuthLoading$Action;", "()V", "toString", "", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final class Finish extends Action {

            @NotNull
            public static final Finish INSTANCE = new Finish();

            private Finish() {
                super(null);
            }

            @NotNull
            public String toString() {
                String simpleName = Finish.class.getSimpleName();
                Intrinsics.m151743i(simpleName, "javaClass.simpleName");
                return simpleName;
            }
        }

        /* JADX INFO: loaded from: classes12.dex */
        @Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0015"}, m150671d2 = {"Lru/yoomoney/sdk/auth/loading/AuthLoading$Action$HandleSberIdResponse;", "Lru/yoomoney/sdk/auth/loading/AuthLoading$Action;", "uri", "Landroid/net/Uri;", "returnUrl", "", "(Landroid/net/Uri;Ljava/lang/String;)V", "getReturnUrl", "()Ljava/lang/String;", "getUri", "()Landroid/net/Uri;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final /* data */ class HandleSberIdResponse extends Action {

            @Nullable
            private final String returnUrl;

            @NotNull
            private final Uri uri;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public HandleSberIdResponse(@NotNull Uri uri, @Nullable String str) {
                super(null);
                Intrinsics.m151744j(uri, "uri");
                this.uri = uri;
                this.returnUrl = str;
            }

            public static /* synthetic */ HandleSberIdResponse copy$default(HandleSberIdResponse handleSberIdResponse, Uri uri, String str, int i3, Object obj) {
                if ((i3 & 1) != 0) {
                    uri = handleSberIdResponse.uri;
                }
                if ((i3 & 2) != 0) {
                    str = handleSberIdResponse.returnUrl;
                }
                return handleSberIdResponse.copy(uri, str);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final Uri getUri() {
                return this.uri;
            }

            @Nullable
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getReturnUrl() {
                return this.returnUrl;
            }

            @NotNull
            public final HandleSberIdResponse copy(@NotNull Uri uri, @Nullable String returnUrl) {
                Intrinsics.m151744j(uri, "uri");
                return new HandleSberIdResponse(uri, returnUrl);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof HandleSberIdResponse)) {
                    return false;
                }
                HandleSberIdResponse handleSberIdResponse = (HandleSberIdResponse) other;
                return Intrinsics.m151739e(this.uri, handleSberIdResponse.uri) && Intrinsics.m151739e(this.returnUrl, handleSberIdResponse.returnUrl);
            }

            @Nullable
            public final String getReturnUrl() {
                return this.returnUrl;
            }

            @NotNull
            public final Uri getUri() {
                return this.uri;
            }

            public int hashCode() {
                int iHashCode = this.uri.hashCode() * 31;
                String str = this.returnUrl;
                return iHashCode + (str == null ? 0 : str.hashCode());
            }

            @NotNull
            public String toString() {
                return "HandleSberIdResponse(uri=" + this.uri + ", returnUrl=" + this.returnUrl + ")";
            }
        }

        /* JADX INFO: loaded from: classes14.dex */
        @Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0006J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u0016"}, m150671d2 = {"Lru/yoomoney/sdk/auth/loading/AuthLoading$Action$HandleVkIdResponse;", "Lru/yoomoney/sdk/auth/loading/AuthLoading$Action;", "token", "", CommonUrlParts.UUID, "redirectUrl", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getRedirectUrl", "()Ljava/lang/String;", "getToken", "getUuid", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final /* data */ class HandleVkIdResponse extends Action {

            @Nullable
            private final String redirectUrl;

            @Nullable
            private final String token;

            @Nullable
            private final String uuid;

            public HandleVkIdResponse(@Nullable String str, @Nullable String str2, @Nullable String str3) {
                super(null);
                this.token = str;
                this.uuid = str2;
                this.redirectUrl = str3;
            }

            public static /* synthetic */ HandleVkIdResponse copy$default(HandleVkIdResponse handleVkIdResponse, String str, String str2, String str3, int i3, Object obj) {
                if ((i3 & 1) != 0) {
                    str = handleVkIdResponse.token;
                }
                if ((i3 & 2) != 0) {
                    str2 = handleVkIdResponse.uuid;
                }
                if ((i3 & 4) != 0) {
                    str3 = handleVkIdResponse.redirectUrl;
                }
                return handleVkIdResponse.copy(str, str2, str3);
            }

            @Nullable
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getToken() {
                return this.token;
            }

            @Nullable
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getUuid() {
                return this.uuid;
            }

            @Nullable
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final String getRedirectUrl() {
                return this.redirectUrl;
            }

            @NotNull
            public final HandleVkIdResponse copy(@Nullable String token, @Nullable String uuid, @Nullable String redirectUrl) {
                return new HandleVkIdResponse(token, uuid, redirectUrl);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof HandleVkIdResponse)) {
                    return false;
                }
                HandleVkIdResponse handleVkIdResponse = (HandleVkIdResponse) other;
                return Intrinsics.m151739e(this.token, handleVkIdResponse.token) && Intrinsics.m151739e(this.uuid, handleVkIdResponse.uuid) && Intrinsics.m151739e(this.redirectUrl, handleVkIdResponse.redirectUrl);
            }

            @Nullable
            public final String getRedirectUrl() {
                return this.redirectUrl;
            }

            @Nullable
            public final String getToken() {
                return this.token;
            }

            @Nullable
            public final String getUuid() {
                return this.uuid;
            }

            public int hashCode() {
                String str = this.token;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                String str2 = this.uuid;
                int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
                String str3 = this.redirectUrl;
                return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
            }

            @NotNull
            public String toString() {
                return "HandleVkIdResponse(token=" + this.token + ", uuid=" + this.uuid + ", redirectUrl=" + this.redirectUrl + ")";
            }
        }

        /* JADX INFO: loaded from: classes7.dex */
        @Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0006\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u0007\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\b\u001a\u00020\u00032\b\u0010\t\u001a\u0004\u0018\u00010\nHÖ\u0003J\t\u0010\u000b\u001a\u00020\fHÖ\u0001J\t\u0010\r\u001a\u00020\u000eHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0005¨\u0006\u000f"}, m150671d2 = {"Lru/yoomoney/sdk/auth/loading/AuthLoading$Action$Load;", "Lru/yoomoney/sdk/auth/loading/AuthLoading$Action;", "isForcedEnrollment", "", "(Z)V", "()Z", "component1", "copy", "equals", "other", "", "hashCode", "", "toString", "", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final /* data */ class Load extends Action {
            private final boolean isForcedEnrollment;

            public Load() {
                this(false, 1, null);
            }

            public Load(boolean z2) {
                super(null);
                this.isForcedEnrollment = z2;
            }

            public /* synthetic */ Load(boolean z2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
                this((i3 & 1) != 0 ? false : z2);
            }

            public static /* synthetic */ Load copy$default(Load load, boolean z2, int i3, Object obj) {
                if ((i3 & 1) != 0) {
                    z2 = load.isForcedEnrollment;
                }
                return load.copy(z2);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final boolean getIsForcedEnrollment() {
                return this.isForcedEnrollment;
            }

            @NotNull
            public final Load copy(boolean isForcedEnrollment) {
                return new Load(isForcedEnrollment);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Load) && this.isForcedEnrollment == ((Load) other).isForcedEnrollment;
            }

            public int hashCode() {
                boolean z2 = this.isForcedEnrollment;
                if (z2) {
                    return 1;
                }
                return z2 ? 1 : 0;
            }

            public final boolean isForcedEnrollment() {
                return this.isForcedEnrollment;
            }

            @NotNull
            public String toString() {
                return "Load(isForcedEnrollment=" + this.isForcedEnrollment + ")";
            }
        }

        /* JADX INFO: loaded from: classes8.dex */
        @Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, m150671d2 = {"Lru/yoomoney/sdk/auth/loading/AuthLoading$Action$LoginSuccess;", "Lru/yoomoney/sdk/auth/loading/AuthLoading$Action;", "process", "Lru/yoomoney/sdk/auth/api/login/model/LoginProcess;", "(Lru/yoomoney/sdk/auth/api/login/model/LoginProcess;)V", "getProcess", "()Lru/yoomoney/sdk/auth/api/login/model/LoginProcess;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final /* data */ class LoginSuccess extends Action {

            @NotNull
            private final LoginProcess process;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public LoginSuccess(@NotNull LoginProcess process) {
                super(null);
                Intrinsics.m151744j(process, "process");
                this.process = process;
            }

            public static /* synthetic */ LoginSuccess copy$default(LoginSuccess loginSuccess, LoginProcess loginProcess, int i3, Object obj) {
                if ((i3 & 1) != 0) {
                    loginProcess = loginSuccess.process;
                }
                return loginSuccess.copy(loginProcess);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final LoginProcess getProcess() {
                return this.process;
            }

            @NotNull
            public final LoginSuccess copy(@NotNull LoginProcess process) {
                Intrinsics.m151744j(process, "process");
                return new LoginSuccess(process);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof LoginSuccess) && Intrinsics.m151739e(this.process, ((LoginSuccess) other).process);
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
                return "LoginSuccess(process=" + this.process + ")";
            }
        }

        @Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, m150671d2 = {"Lru/yoomoney/sdk/auth/loading/AuthLoading$Action$MigrationSuccess;", "Lru/yoomoney/sdk/auth/loading/AuthLoading$Action;", "process", "Lru/yoomoney/sdk/auth/api/migration/model/MigrationProcess;", "(Lru/yoomoney/sdk/auth/api/migration/model/MigrationProcess;)V", "getProcess", "()Lru/yoomoney/sdk/auth/api/migration/model/MigrationProcess;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final /* data */ class MigrationSuccess extends Action {

            @NotNull
            private final MigrationProcess process;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MigrationSuccess(@NotNull MigrationProcess process) {
                super(null);
                Intrinsics.m151744j(process, "process");
                this.process = process;
            }

            public static /* synthetic */ MigrationSuccess copy$default(MigrationSuccess migrationSuccess, MigrationProcess migrationProcess, int i3, Object obj) {
                if ((i3 & 1) != 0) {
                    migrationProcess = migrationSuccess.process;
                }
                return migrationSuccess.copy(migrationProcess);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final MigrationProcess getProcess() {
                return this.process;
            }

            @NotNull
            public final MigrationSuccess copy(@NotNull MigrationProcess process) {
                Intrinsics.m151744j(process, "process");
                return new MigrationSuccess(process);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof MigrationSuccess) && Intrinsics.m151739e(this.process, ((MigrationSuccess) other).process);
            }

            @NotNull
            public final MigrationProcess getProcess() {
                return this.process;
            }

            public int hashCode() {
                return this.process.hashCode();
            }

            @NotNull
            public String toString() {
                return "MigrationSuccess(process=" + this.process + ")";
            }
        }

        private Action() {
        }

        public /* synthetic */ Action(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    @Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u000024\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012$\u0012\"\u0012\u0004\u0012\u00020\u0002\u0012\u0010\u0012\u000e\u0012\u0002\b\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00040\u0001J9\u0010\u0007\u001a\"\u0012\u0004\u0012\u00020\u0002\u0012\u0010\u0012\u000e\u0012\u0002\b\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00042\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0003H¦\u0002¨\u0006\n"}, m150671d2 = {"Lru/yoomoney/sdk/auth/loading/AuthLoading$BusinessLogic;", "Lkotlin/Function2;", "Lru/yoomoney/sdk/auth/loading/AuthLoading$State;", "Lru/yoomoney/sdk/auth/loading/AuthLoading$Action;", "Lkotlin/Triple;", "Lru/yoomoney/sdk/march/Command;", "Lru/yoomoney/sdk/auth/loading/AuthLoading$Effect;", "invoke", "state", "action", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public interface BusinessLogic extends Function2<State, Action, Triple<? extends State, ? extends Command<?, ? extends Action>, ? extends Effect>> {
        @Override // kotlin.jvm.functions.Function2
        /* synthetic */ Object invoke(Object obj, Object obj2);

        @NotNull
        Triple<State, Command<?, Action>, Effect> invoke(@NotNull State state, @NotNull Action action);
    }

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J#\u0010\u0002\u001a\u00020\u00032\u0010\u0010\u0004\u001a\f\u0012\u0002\b\u0003\u0012\u0004\u0012\u00020\u00030\u0005H¦Bø\u0001\u0000¢\u0006\u0002\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0007"}, m150671d2 = {"Lru/yoomoney/sdk/auth/loading/AuthLoading$CommandProcessor;", "", "invoke", "Lru/yoomoney/sdk/auth/loading/AuthLoading$Action;", InterfaceC14040f.b.COMMAND, "Lru/yoomoney/sdk/march/Command;", "(Lru/yoomoney/sdk/march/Command;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public interface CommandProcessor {
        @Nullable
        Object invoke(@NotNull Command<?, ? extends Action> command, @NotNull Continuation<? super Action> continuation);
    }

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0003\u0004\u0005\u0006B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0004\u0007\b\t\n¨\u0006\u000b"}, m150671d2 = {"Lru/yoomoney/sdk/auth/loading/AuthLoading$Effect;", "", "()V", "Close", "ShowEnrollment", "ShowLogin", "ShowMigration", "Lru/yoomoney/sdk/auth/loading/AuthLoading$Effect$Close;", "Lru/yoomoney/sdk/auth/loading/AuthLoading$Effect$ShowEnrollment;", "Lru/yoomoney/sdk/auth/loading/AuthLoading$Effect$ShowLogin;", "Lru/yoomoney/sdk/auth/loading/AuthLoading$Effect$ShowMigration;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public static abstract class Effect {

        /* JADX INFO: loaded from: classes9.dex */
        @Metadata(m150670d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, m150671d2 = {"Lru/yoomoney/sdk/auth/loading/AuthLoading$Effect$Close;", "Lru/yoomoney/sdk/auth/loading/AuthLoading$Effect;", "()V", "toString", "", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final class Close extends Effect {

            @NotNull
            public static final Close INSTANCE = new Close();

            private Close() {
                super(null);
            }

            @NotNull
            public String toString() {
                String simpleName = Close.class.getSimpleName();
                Intrinsics.m151743i(simpleName, "javaClass.simpleName");
                return simpleName;
            }
        }

        /* JADX INFO: loaded from: classes11.dex */
        @Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, m150671d2 = {"Lru/yoomoney/sdk/auth/loading/AuthLoading$Effect$ShowEnrollment;", "Lru/yoomoney/sdk/auth/loading/AuthLoading$Effect;", "process", "Lru/yoomoney/sdk/auth/api/enrollment/model/EnrollmentProcess;", "(Lru/yoomoney/sdk/auth/api/enrollment/model/EnrollmentProcess;)V", "getProcess", "()Lru/yoomoney/sdk/auth/api/enrollment/model/EnrollmentProcess;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final /* data */ class ShowEnrollment extends Effect {

            @NotNull
            private final EnrollmentProcess process;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ShowEnrollment(@NotNull EnrollmentProcess process) {
                super(null);
                Intrinsics.m151744j(process, "process");
                this.process = process;
            }

            public static /* synthetic */ ShowEnrollment copy$default(ShowEnrollment showEnrollment, EnrollmentProcess enrollmentProcess, int i3, Object obj) {
                if ((i3 & 1) != 0) {
                    enrollmentProcess = showEnrollment.process;
                }
                return showEnrollment.copy(enrollmentProcess);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final EnrollmentProcess getProcess() {
                return this.process;
            }

            @NotNull
            public final ShowEnrollment copy(@NotNull EnrollmentProcess process) {
                Intrinsics.m151744j(process, "process");
                return new ShowEnrollment(process);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof ShowEnrollment) && Intrinsics.m151739e(this.process, ((ShowEnrollment) other).process);
            }

            @NotNull
            public final EnrollmentProcess getProcess() {
                return this.process;
            }

            public int hashCode() {
                return this.process.hashCode();
            }

            @NotNull
            public String toString() {
                return "ShowEnrollment(process=" + this.process + ")";
            }
        }

        /* JADX INFO: loaded from: classes2.dex */
        @Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, m150671d2 = {"Lru/yoomoney/sdk/auth/loading/AuthLoading$Effect$ShowLogin;", "Lru/yoomoney/sdk/auth/loading/AuthLoading$Effect;", "process", "Lru/yoomoney/sdk/auth/api/login/model/LoginProcess;", "(Lru/yoomoney/sdk/auth/api/login/model/LoginProcess;)V", "getProcess", "()Lru/yoomoney/sdk/auth/api/login/model/LoginProcess;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final /* data */ class ShowLogin extends Effect {

            @NotNull
            private final LoginProcess process;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ShowLogin(@NotNull LoginProcess process) {
                super(null);
                Intrinsics.m151744j(process, "process");
                this.process = process;
            }

            public static /* synthetic */ ShowLogin copy$default(ShowLogin showLogin, LoginProcess loginProcess, int i3, Object obj) {
                if ((i3 & 1) != 0) {
                    loginProcess = showLogin.process;
                }
                return showLogin.copy(loginProcess);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final LoginProcess getProcess() {
                return this.process;
            }

            @NotNull
            public final ShowLogin copy(@NotNull LoginProcess process) {
                Intrinsics.m151744j(process, "process");
                return new ShowLogin(process);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof ShowLogin) && Intrinsics.m151739e(this.process, ((ShowLogin) other).process);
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
                return "ShowLogin(process=" + this.process + ")";
            }
        }

        @Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, m150671d2 = {"Lru/yoomoney/sdk/auth/loading/AuthLoading$Effect$ShowMigration;", "Lru/yoomoney/sdk/auth/loading/AuthLoading$Effect;", "process", "Lru/yoomoney/sdk/auth/api/migration/model/MigrationProcess;", "(Lru/yoomoney/sdk/auth/api/migration/model/MigrationProcess;)V", "getProcess", "()Lru/yoomoney/sdk/auth/api/migration/model/MigrationProcess;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final /* data */ class ShowMigration extends Effect {

            @NotNull
            private final MigrationProcess process;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ShowMigration(@NotNull MigrationProcess process) {
                super(null);
                Intrinsics.m151744j(process, "process");
                this.process = process;
            }

            public static /* synthetic */ ShowMigration copy$default(ShowMigration showMigration, MigrationProcess migrationProcess, int i3, Object obj) {
                if ((i3 & 1) != 0) {
                    migrationProcess = showMigration.process;
                }
                return showMigration.copy(migrationProcess);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final MigrationProcess getProcess() {
                return this.process;
            }

            @NotNull
            public final ShowMigration copy(@NotNull MigrationProcess process) {
                Intrinsics.m151744j(process, "process");
                return new ShowMigration(process);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof ShowMigration) && Intrinsics.m151739e(this.process, ((ShowMigration) other).process);
            }

            @NotNull
            public final MigrationProcess getProcess() {
                return this.process;
            }

            public int hashCode() {
                return this.process.hashCode();
            }

            @NotNull
            public String toString() {
                return "ShowMigration(process=" + this.process + ")";
            }
        }

        private Effect() {
        }

        public /* synthetic */ Effect(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    @Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0003\u0004\u0005\u0006B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0004\u0007\b\t\n¨\u0006\u000b"}, m150671d2 = {"Lru/yoomoney/sdk/auth/loading/AuthLoading$State;", "", "()V", "Error", "Progress", "SberIdAuth", "VkIdAuth", "Lru/yoomoney/sdk/auth/loading/AuthLoading$State$Error;", "Lru/yoomoney/sdk/auth/loading/AuthLoading$State$Progress;", "Lru/yoomoney/sdk/auth/loading/AuthLoading$State$SberIdAuth;", "Lru/yoomoney/sdk/auth/loading/AuthLoading$State$VkIdAuth;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public static abstract class State {

        /* JADX INFO: loaded from: classes12.dex */
        @Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, m150671d2 = {"Lru/yoomoney/sdk/auth/loading/AuthLoading$State$Error;", "Lru/yoomoney/sdk/auth/loading/AuthLoading$State;", YooMoneyAuth.KEY_FAILURE, "Lru/yoomoney/sdk/auth/api/model/Failure;", "(Lru/yoomoney/sdk/auth/api/model/Failure;)V", "getFailure", "()Lru/yoomoney/sdk/auth/api/model/Failure;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final /* data */ class Error extends State {

            @NotNull
            private final Failure failure;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Error(@NotNull Failure failure) {
                super(null);
                Intrinsics.m151744j(failure, "failure");
                this.failure = failure;
            }

            public static /* synthetic */ Error copy$default(Error error, Failure failure, int i3, Object obj) {
                if ((i3 & 1) != 0) {
                    failure = error.failure;
                }
                return error.copy(failure);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final Failure getFailure() {
                return this.failure;
            }

            @NotNull
            public final Error copy(@NotNull Failure failure) {
                Intrinsics.m151744j(failure, "failure");
                return new Error(failure);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Error) && Intrinsics.m151739e(this.failure, ((Error) other).failure);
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
                return "Error(failure=" + this.failure + ")";
            }
        }

        @Metadata(m150670d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, m150671d2 = {"Lru/yoomoney/sdk/auth/loading/AuthLoading$State$Progress;", "Lru/yoomoney/sdk/auth/loading/AuthLoading$State;", "()V", "toString", "", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final class Progress extends State {

            @NotNull
            public static final Progress INSTANCE = new Progress();

            private Progress() {
                super(null);
            }

            @NotNull
            public String toString() {
                String simpleName = Progress.class.getSimpleName();
                Intrinsics.m151743i(simpleName, "javaClass.simpleName");
                return simpleName;
            }
        }

        /* JADX INFO: loaded from: classes8.dex */
        @Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, m150671d2 = {"Lru/yoomoney/sdk/auth/loading/AuthLoading$State$SberIdAuth;", "Lru/yoomoney/sdk/auth/loading/AuthLoading$State;", "process", "Lru/yoomoney/sdk/auth/api/login/model/LoginProcessEnterOauthCode;", "(Lru/yoomoney/sdk/auth/api/login/model/LoginProcessEnterOauthCode;)V", "getProcess", "()Lru/yoomoney/sdk/auth/api/login/model/LoginProcessEnterOauthCode;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final /* data */ class SberIdAuth extends State {

            @NotNull
            private final LoginProcessEnterOauthCode process;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public SberIdAuth(@NotNull LoginProcessEnterOauthCode process) {
                super(null);
                Intrinsics.m151744j(process, "process");
                this.process = process;
            }

            public static /* synthetic */ SberIdAuth copy$default(SberIdAuth sberIdAuth, LoginProcessEnterOauthCode loginProcessEnterOauthCode, int i3, Object obj) {
                if ((i3 & 1) != 0) {
                    loginProcessEnterOauthCode = sberIdAuth.process;
                }
                return sberIdAuth.copy(loginProcessEnterOauthCode);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final LoginProcessEnterOauthCode getProcess() {
                return this.process;
            }

            @NotNull
            public final SberIdAuth copy(@NotNull LoginProcessEnterOauthCode process) {
                Intrinsics.m151744j(process, "process");
                return new SberIdAuth(process);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof SberIdAuth) && Intrinsics.m151739e(this.process, ((SberIdAuth) other).process);
            }

            @NotNull
            public final LoginProcessEnterOauthCode getProcess() {
                return this.process;
            }

            public int hashCode() {
                return this.process.hashCode();
            }

            @NotNull
            public String toString() {
                return "SberIdAuth(process=" + this.process + ")";
            }
        }

        /* JADX INFO: loaded from: classes9.dex */
        @Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, m150671d2 = {"Lru/yoomoney/sdk/auth/loading/AuthLoading$State$VkIdAuth;", "Lru/yoomoney/sdk/auth/loading/AuthLoading$State;", "process", "Lru/yoomoney/sdk/auth/api/login/model/LoginProcessEnterOauthCode;", "(Lru/yoomoney/sdk/auth/api/login/model/LoginProcessEnterOauthCode;)V", "getProcess", "()Lru/yoomoney/sdk/auth/api/login/model/LoginProcessEnterOauthCode;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final /* data */ class VkIdAuth extends State {

            @NotNull
            private final LoginProcessEnterOauthCode process;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public VkIdAuth(@NotNull LoginProcessEnterOauthCode process) {
                super(null);
                Intrinsics.m151744j(process, "process");
                this.process = process;
            }

            public static /* synthetic */ VkIdAuth copy$default(VkIdAuth vkIdAuth, LoginProcessEnterOauthCode loginProcessEnterOauthCode, int i3, Object obj) {
                if ((i3 & 1) != 0) {
                    loginProcessEnterOauthCode = vkIdAuth.process;
                }
                return vkIdAuth.copy(loginProcessEnterOauthCode);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final LoginProcessEnterOauthCode getProcess() {
                return this.process;
            }

            @NotNull
            public final VkIdAuth copy(@NotNull LoginProcessEnterOauthCode process) {
                Intrinsics.m151744j(process, "process");
                return new VkIdAuth(process);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof VkIdAuth) && Intrinsics.m151739e(this.process, ((VkIdAuth) other).process);
            }

            @NotNull
            public final LoginProcessEnterOauthCode getProcess() {
                return this.process;
            }

            public int hashCode() {
                return this.process.hashCode();
            }

            @NotNull
            public String toString() {
                return "VkIdAuth(process=" + this.process + ")";
            }
        }

        private State() {
        }

        public /* synthetic */ State(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private AuthLoading() {
    }
}
