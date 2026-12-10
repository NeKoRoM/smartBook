package ru.yoomoney.sdk.auth.auxToken;

import com.json.sdk.controller.InterfaceC14040f;
import java.util.List;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.auth.YooMoneyAuth;
import ru.yoomoney.sdk.auth.api.account.model.UserAccount;
import ru.yoomoney.sdk.auth.api.auxAuthorization.model.AuxToken;
import ru.yoomoney.sdk.auth.api.auxAuthorization.model.AuxTokenScope;
import ru.yoomoney.sdk.auth.api.model.ApplicationInfo;
import ru.yoomoney.sdk.auth.api.model.Failure;
import ru.yoomoney.sdk.march.Command;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\bÀ\u0002\u0018\u00002\u00020\u0001:\u0005\u0003\u0004\u0005\u0006\u0007B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\b"}, m150671d2 = {"Lru/yoomoney/sdk/auth/auxToken/AuxTokenIssueContract;", "", "()V", "Action", "BusinessLogic", "CommandProcessor", "Effect", "State", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class AuxTokenIssueContract {

    @NotNull
    public static final AuxTokenIssueContract INSTANCE = new AuxTokenIssueContract();

    @Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0006\u0003\u0004\u0005\u0006\u0007\bB\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0006\t\n\u000b\f\r\u000e¨\u0006\u000f"}, m150671d2 = {"Lru/yoomoney/sdk/auth/auxToken/AuxTokenIssueContract$Action;", "", "()V", "AuxTokenIssueFailed", "AuxTokenIssued", "IssueAuxToken", "LoadAuxAuthorizationInfo", "LoadAuxAuthorizationInfoFailed", "LoadAuxAuthorizationInfoSuccess", "Lru/yoomoney/sdk/auth/auxToken/AuxTokenIssueContract$Action$AuxTokenIssueFailed;", "Lru/yoomoney/sdk/auth/auxToken/AuxTokenIssueContract$Action$AuxTokenIssued;", "Lru/yoomoney/sdk/auth/auxToken/AuxTokenIssueContract$Action$IssueAuxToken;", "Lru/yoomoney/sdk/auth/auxToken/AuxTokenIssueContract$Action$LoadAuxAuthorizationInfo;", "Lru/yoomoney/sdk/auth/auxToken/AuxTokenIssueContract$Action$LoadAuxAuthorizationInfoFailed;", "Lru/yoomoney/sdk/auth/auxToken/AuxTokenIssueContract$Action$LoadAuxAuthorizationInfoSuccess;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public static abstract class Action {

        @Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, m150671d2 = {"Lru/yoomoney/sdk/auth/auxToken/AuxTokenIssueContract$Action$AuxTokenIssueFailed;", "Lru/yoomoney/sdk/auth/auxToken/AuxTokenIssueContract$Action;", YooMoneyAuth.KEY_FAILURE, "Lru/yoomoney/sdk/auth/api/model/Failure;", "(Lru/yoomoney/sdk/auth/api/model/Failure;)V", "getFailure", "()Lru/yoomoney/sdk/auth/api/model/Failure;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final /* data */ class AuxTokenIssueFailed extends Action {

            @NotNull
            private final Failure failure;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AuxTokenIssueFailed(@NotNull Failure failure) {
                super(null);
                Intrinsics.m151744j(failure, "failure");
                this.failure = failure;
            }

            public static /* synthetic */ AuxTokenIssueFailed copy$default(AuxTokenIssueFailed auxTokenIssueFailed, Failure failure, int i3, Object obj) {
                if ((i3 & 1) != 0) {
                    failure = auxTokenIssueFailed.failure;
                }
                return auxTokenIssueFailed.copy(failure);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final Failure getFailure() {
                return this.failure;
            }

            @NotNull
            public final AuxTokenIssueFailed copy(@NotNull Failure failure) {
                Intrinsics.m151744j(failure, "failure");
                return new AuxTokenIssueFailed(failure);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof AuxTokenIssueFailed) && Intrinsics.m151739e(this.failure, ((AuxTokenIssueFailed) other).failure);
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
                return "AuxTokenIssueFailed(failure=" + this.failure + ")";
            }
        }

        /* JADX INFO: loaded from: classes3.dex */
        @Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, m150671d2 = {"Lru/yoomoney/sdk/auth/auxToken/AuxTokenIssueContract$Action$AuxTokenIssued;", "Lru/yoomoney/sdk/auth/auxToken/AuxTokenIssueContract$Action;", YooMoneyAuth.KEY_AUX_TOKEN, "Lru/yoomoney/sdk/auth/api/auxAuthorization/model/AuxToken;", "(Lru/yoomoney/sdk/auth/api/auxAuthorization/model/AuxToken;)V", "getAuxToken", "()Lru/yoomoney/sdk/auth/api/auxAuthorization/model/AuxToken;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final /* data */ class AuxTokenIssued extends Action {

            @NotNull
            private final AuxToken auxToken;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AuxTokenIssued(@NotNull AuxToken auxToken) {
                super(null);
                Intrinsics.m151744j(auxToken, "auxToken");
                this.auxToken = auxToken;
            }

            public static /* synthetic */ AuxTokenIssued copy$default(AuxTokenIssued auxTokenIssued, AuxToken auxToken, int i3, Object obj) {
                if ((i3 & 1) != 0) {
                    auxToken = auxTokenIssued.auxToken;
                }
                return auxTokenIssued.copy(auxToken);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final AuxToken getAuxToken() {
                return this.auxToken;
            }

            @NotNull
            public final AuxTokenIssued copy(@NotNull AuxToken auxToken) {
                Intrinsics.m151744j(auxToken, "auxToken");
                return new AuxTokenIssued(auxToken);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof AuxTokenIssued) && Intrinsics.m151739e(this.auxToken, ((AuxTokenIssued) other).auxToken);
            }

            @NotNull
            public final AuxToken getAuxToken() {
                return this.auxToken;
            }

            public int hashCode() {
                return this.auxToken.hashCode();
            }

            @NotNull
            public String toString() {
                return "AuxTokenIssued(auxToken=" + this.auxToken + ")";
            }
        }

        /* JADX INFO: loaded from: classes2.dex */
        @Metadata(m150670d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J/\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, m150671d2 = {"Lru/yoomoney/sdk/auth/auxToken/AuxTokenIssueContract$Action$IssueAuxToken;", "Lru/yoomoney/sdk/auth/auxToken/AuxTokenIssueContract$Action;", "token", "", "scopes", "", "Lru/yoomoney/sdk/auth/api/auxAuthorization/model/AuxTokenScope;", "authCenterClientId", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "getAuthCenterClientId", "()Ljava/lang/String;", "getScopes", "()Ljava/util/List;", "getToken", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final /* data */ class IssueAuxToken extends Action {

            @Nullable
            private final String authCenterClientId;

            @NotNull
            private final List<AuxTokenScope> scopes;

            @NotNull
            private final String token;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public IssueAuxToken(@NotNull String token, @NotNull List<? extends AuxTokenScope> scopes, @Nullable String str) {
                super(null);
                Intrinsics.m151744j(token, "token");
                Intrinsics.m151744j(scopes, "scopes");
                this.token = token;
                this.scopes = scopes;
                this.authCenterClientId = str;
            }

            public /* synthetic */ IssueAuxToken(String str, List list, String str2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, list, (i3 & 4) != 0 ? null : str2);
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ IssueAuxToken copy$default(IssueAuxToken issueAuxToken, String str, List list, String str2, int i3, Object obj) {
                if ((i3 & 1) != 0) {
                    str = issueAuxToken.token;
                }
                if ((i3 & 2) != 0) {
                    list = issueAuxToken.scopes;
                }
                if ((i3 & 4) != 0) {
                    str2 = issueAuxToken.authCenterClientId;
                }
                return issueAuxToken.copy(str, list, str2);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getToken() {
                return this.token;
            }

            @NotNull
            public final List<AuxTokenScope> component2() {
                return this.scopes;
            }

            @Nullable
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final String getAuthCenterClientId() {
                return this.authCenterClientId;
            }

            @NotNull
            public final IssueAuxToken copy(@NotNull String token, @NotNull List<? extends AuxTokenScope> scopes, @Nullable String authCenterClientId) {
                Intrinsics.m151744j(token, "token");
                Intrinsics.m151744j(scopes, "scopes");
                return new IssueAuxToken(token, scopes, authCenterClientId);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof IssueAuxToken)) {
                    return false;
                }
                IssueAuxToken issueAuxToken = (IssueAuxToken) other;
                return Intrinsics.m151739e(this.token, issueAuxToken.token) && Intrinsics.m151739e(this.scopes, issueAuxToken.scopes) && Intrinsics.m151739e(this.authCenterClientId, issueAuxToken.authCenterClientId);
            }

            @Nullable
            public final String getAuthCenterClientId() {
                return this.authCenterClientId;
            }

            @NotNull
            public final List<AuxTokenScope> getScopes() {
                return this.scopes;
            }

            @NotNull
            public final String getToken() {
                return this.token;
            }

            public int hashCode() {
                int iHashCode = (this.scopes.hashCode() + (this.token.hashCode() * 31)) * 31;
                String str = this.authCenterClientId;
                return iHashCode + (str == null ? 0 : str.hashCode());
            }

            @NotNull
            public String toString() {
                return "IssueAuxToken(token=" + this.token + ", scopes=" + this.scopes + ", authCenterClientId=" + this.authCenterClientId + ")";
            }
        }

        /* JADX INFO: loaded from: classes4.dex */
        @Metadata(m150670d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0002\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J-\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, m150671d2 = {"Lru/yoomoney/sdk/auth/auxToken/AuxTokenIssueContract$Action$LoadAuxAuthorizationInfo;", "Lru/yoomoney/sdk/auth/auxToken/AuxTokenIssueContract$Action;", "token", "", "scopes", "", "Lru/yoomoney/sdk/auth/api/auxAuthorization/model/AuxTokenScope;", "authCenterClientId", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "getAuthCenterClientId", "()Ljava/lang/String;", "getScopes", "()Ljava/util/List;", "getToken", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final /* data */ class LoadAuxAuthorizationInfo extends Action {

            @NotNull
            private final String authCenterClientId;

            @NotNull
            private final List<AuxTokenScope> scopes;

            @NotNull
            private final String token;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public LoadAuxAuthorizationInfo(@NotNull String token, @NotNull List<? extends AuxTokenScope> scopes, @NotNull String authCenterClientId) {
                super(null);
                Intrinsics.m151744j(token, "token");
                Intrinsics.m151744j(scopes, "scopes");
                Intrinsics.m151744j(authCenterClientId, "authCenterClientId");
                this.token = token;
                this.scopes = scopes;
                this.authCenterClientId = authCenterClientId;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ LoadAuxAuthorizationInfo copy$default(LoadAuxAuthorizationInfo loadAuxAuthorizationInfo, String str, List list, String str2, int i3, Object obj) {
                if ((i3 & 1) != 0) {
                    str = loadAuxAuthorizationInfo.token;
                }
                if ((i3 & 2) != 0) {
                    list = loadAuxAuthorizationInfo.scopes;
                }
                if ((i3 & 4) != 0) {
                    str2 = loadAuxAuthorizationInfo.authCenterClientId;
                }
                return loadAuxAuthorizationInfo.copy(str, list, str2);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getToken() {
                return this.token;
            }

            @NotNull
            public final List<AuxTokenScope> component2() {
                return this.scopes;
            }

            @NotNull
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final String getAuthCenterClientId() {
                return this.authCenterClientId;
            }

            @NotNull
            public final LoadAuxAuthorizationInfo copy(@NotNull String token, @NotNull List<? extends AuxTokenScope> scopes, @NotNull String authCenterClientId) {
                Intrinsics.m151744j(token, "token");
                Intrinsics.m151744j(scopes, "scopes");
                Intrinsics.m151744j(authCenterClientId, "authCenterClientId");
                return new LoadAuxAuthorizationInfo(token, scopes, authCenterClientId);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof LoadAuxAuthorizationInfo)) {
                    return false;
                }
                LoadAuxAuthorizationInfo loadAuxAuthorizationInfo = (LoadAuxAuthorizationInfo) other;
                return Intrinsics.m151739e(this.token, loadAuxAuthorizationInfo.token) && Intrinsics.m151739e(this.scopes, loadAuxAuthorizationInfo.scopes) && Intrinsics.m151739e(this.authCenterClientId, loadAuxAuthorizationInfo.authCenterClientId);
            }

            @NotNull
            public final String getAuthCenterClientId() {
                return this.authCenterClientId;
            }

            @NotNull
            public final List<AuxTokenScope> getScopes() {
                return this.scopes;
            }

            @NotNull
            public final String getToken() {
                return this.token;
            }

            public int hashCode() {
                return this.authCenterClientId.hashCode() + ((this.scopes.hashCode() + (this.token.hashCode() * 31)) * 31);
            }

            @NotNull
            public String toString() {
                return "LoadAuxAuthorizationInfo(token=" + this.token + ", scopes=" + this.scopes + ", authCenterClientId=" + this.authCenterClientId + ")";
            }
        }

        /* JADX INFO: loaded from: classes6.dex */
        @Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, m150671d2 = {"Lru/yoomoney/sdk/auth/auxToken/AuxTokenIssueContract$Action$LoadAuxAuthorizationInfoFailed;", "Lru/yoomoney/sdk/auth/auxToken/AuxTokenIssueContract$Action;", YooMoneyAuth.KEY_FAILURE, "Lru/yoomoney/sdk/auth/api/model/Failure;", "(Lru/yoomoney/sdk/auth/api/model/Failure;)V", "getFailure", "()Lru/yoomoney/sdk/auth/api/model/Failure;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final /* data */ class LoadAuxAuthorizationInfoFailed extends Action {

            @NotNull
            private final Failure failure;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public LoadAuxAuthorizationInfoFailed(@NotNull Failure failure) {
                super(null);
                Intrinsics.m151744j(failure, "failure");
                this.failure = failure;
            }

            public static /* synthetic */ LoadAuxAuthorizationInfoFailed copy$default(LoadAuxAuthorizationInfoFailed loadAuxAuthorizationInfoFailed, Failure failure, int i3, Object obj) {
                if ((i3 & 1) != 0) {
                    failure = loadAuxAuthorizationInfoFailed.failure;
                }
                return loadAuxAuthorizationInfoFailed.copy(failure);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final Failure getFailure() {
                return this.failure;
            }

            @NotNull
            public final LoadAuxAuthorizationInfoFailed copy(@NotNull Failure failure) {
                Intrinsics.m151744j(failure, "failure");
                return new LoadAuxAuthorizationInfoFailed(failure);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof LoadAuxAuthorizationInfoFailed) && Intrinsics.m151739e(this.failure, ((LoadAuxAuthorizationInfoFailed) other).failure);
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
                return "LoadAuxAuthorizationInfoFailed(failure=" + this.failure + ")";
            }
        }

        /* JADX INFO: loaded from: classes10.dex */
        @Metadata(m150670d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0016"}, m150671d2 = {"Lru/yoomoney/sdk/auth/auxToken/AuxTokenIssueContract$Action$LoadAuxAuthorizationInfoSuccess;", "Lru/yoomoney/sdk/auth/auxToken/AuxTokenIssueContract$Action;", "account", "Lru/yoomoney/sdk/auth/api/account/model/UserAccount;", "applicationInfo", "Lru/yoomoney/sdk/auth/api/model/ApplicationInfo;", "(Lru/yoomoney/sdk/auth/api/account/model/UserAccount;Lru/yoomoney/sdk/auth/api/model/ApplicationInfo;)V", "getAccount", "()Lru/yoomoney/sdk/auth/api/account/model/UserAccount;", "getApplicationInfo", "()Lru/yoomoney/sdk/auth/api/model/ApplicationInfo;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final /* data */ class LoadAuxAuthorizationInfoSuccess extends Action {

            @NotNull
            private final UserAccount account;

            @NotNull
            private final ApplicationInfo applicationInfo;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public LoadAuxAuthorizationInfoSuccess(@NotNull UserAccount account, @NotNull ApplicationInfo applicationInfo) {
                super(null);
                Intrinsics.m151744j(account, "account");
                Intrinsics.m151744j(applicationInfo, "applicationInfo");
                this.account = account;
                this.applicationInfo = applicationInfo;
            }

            public static /* synthetic */ LoadAuxAuthorizationInfoSuccess copy$default(LoadAuxAuthorizationInfoSuccess loadAuxAuthorizationInfoSuccess, UserAccount userAccount, ApplicationInfo applicationInfo, int i3, Object obj) {
                if ((i3 & 1) != 0) {
                    userAccount = loadAuxAuthorizationInfoSuccess.account;
                }
                if ((i3 & 2) != 0) {
                    applicationInfo = loadAuxAuthorizationInfoSuccess.applicationInfo;
                }
                return loadAuxAuthorizationInfoSuccess.copy(userAccount, applicationInfo);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final UserAccount getAccount() {
                return this.account;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final ApplicationInfo getApplicationInfo() {
                return this.applicationInfo;
            }

            @NotNull
            public final LoadAuxAuthorizationInfoSuccess copy(@NotNull UserAccount account, @NotNull ApplicationInfo applicationInfo) {
                Intrinsics.m151744j(account, "account");
                Intrinsics.m151744j(applicationInfo, "applicationInfo");
                return new LoadAuxAuthorizationInfoSuccess(account, applicationInfo);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof LoadAuxAuthorizationInfoSuccess)) {
                    return false;
                }
                LoadAuxAuthorizationInfoSuccess loadAuxAuthorizationInfoSuccess = (LoadAuxAuthorizationInfoSuccess) other;
                return Intrinsics.m151739e(this.account, loadAuxAuthorizationInfoSuccess.account) && Intrinsics.m151739e(this.applicationInfo, loadAuxAuthorizationInfoSuccess.applicationInfo);
            }

            @NotNull
            public final UserAccount getAccount() {
                return this.account;
            }

            @NotNull
            public final ApplicationInfo getApplicationInfo() {
                return this.applicationInfo;
            }

            public int hashCode() {
                return this.applicationInfo.hashCode() + (this.account.hashCode() * 31);
            }

            @NotNull
            public String toString() {
                return "LoadAuxAuthorizationInfoSuccess(account=" + this.account + ", applicationInfo=" + this.applicationInfo + ")";
            }
        }

        private Action() {
        }

        public /* synthetic */ Action(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    @Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u000024\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012$\u0012\"\u0012\u0004\u0012\u00020\u0002\u0012\u0010\u0012\u000e\u0012\u0002\b\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00040\u0001J9\u0010\u0007\u001a\"\u0012\u0004\u0012\u00020\u0002\u0012\u0010\u0012\u000e\u0012\u0002\b\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00042\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0003H¦\u0002¨\u0006\n"}, m150671d2 = {"Lru/yoomoney/sdk/auth/auxToken/AuxTokenIssueContract$BusinessLogic;", "Lkotlin/Function2;", "Lru/yoomoney/sdk/auth/auxToken/AuxTokenIssueContract$State;", "Lru/yoomoney/sdk/auth/auxToken/AuxTokenIssueContract$Action;", "Lkotlin/Triple;", "Lru/yoomoney/sdk/march/Command;", "Lru/yoomoney/sdk/auth/auxToken/AuxTokenIssueContract$Effect;", "invoke", "state", "action", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public interface BusinessLogic extends Function2<State, Action, Triple<? extends State, ? extends Command<?, ? extends Action>, ? extends Effect>> {
        @Override // kotlin.jvm.functions.Function2
        /* synthetic */ Object invoke(Object obj, Object obj2);

        @NotNull
        Triple<State, Command<?, Action>, Effect> invoke(@NotNull State state, @NotNull Action action);
    }

    /* JADX INFO: loaded from: classes14.dex */
    @Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J#\u0010\u0002\u001a\u00020\u00032\u0010\u0010\u0004\u001a\f\u0012\u0002\b\u0003\u0012\u0004\u0012\u00020\u00030\u0005H¦Bø\u0001\u0000¢\u0006\u0002\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0007"}, m150671d2 = {"Lru/yoomoney/sdk/auth/auxToken/AuxTokenIssueContract$CommandProcessor;", "", "invoke", "Lru/yoomoney/sdk/auth/auxToken/AuxTokenIssueContract$Action;", InterfaceC14040f.b.COMMAND, "Lru/yoomoney/sdk/march/Command;", "(Lru/yoomoney/sdk/march/Command;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public interface CommandProcessor {
        @Nullable
        Object invoke(@NotNull Command<?, ? extends Action> command, @NotNull Continuation<? super Action> continuation);
    }

    /* JADX INFO: loaded from: classes14.dex */
    @Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0003\u0004B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0002\u0005\u0006¨\u0006\u0007"}, m150671d2 = {"Lru/yoomoney/sdk/auth/auxToken/AuxTokenIssueContract$Effect;", "", "()V", "AuxTokenIssueFailed", "AuxTokenIssued", "Lru/yoomoney/sdk/auth/auxToken/AuxTokenIssueContract$Effect$AuxTokenIssueFailed;", "Lru/yoomoney/sdk/auth/auxToken/AuxTokenIssueContract$Effect$AuxTokenIssued;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public static abstract class Effect {

        /* JADX INFO: loaded from: classes7.dex */
        @Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, m150671d2 = {"Lru/yoomoney/sdk/auth/auxToken/AuxTokenIssueContract$Effect$AuxTokenIssueFailed;", "Lru/yoomoney/sdk/auth/auxToken/AuxTokenIssueContract$Effect;", YooMoneyAuth.KEY_FAILURE, "Lru/yoomoney/sdk/auth/api/model/Failure;", "(Lru/yoomoney/sdk/auth/api/model/Failure;)V", "getFailure", "()Lru/yoomoney/sdk/auth/api/model/Failure;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final /* data */ class AuxTokenIssueFailed extends Effect {

            @NotNull
            private final Failure failure;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AuxTokenIssueFailed(@NotNull Failure failure) {
                super(null);
                Intrinsics.m151744j(failure, "failure");
                this.failure = failure;
            }

            public static /* synthetic */ AuxTokenIssueFailed copy$default(AuxTokenIssueFailed auxTokenIssueFailed, Failure failure, int i3, Object obj) {
                if ((i3 & 1) != 0) {
                    failure = auxTokenIssueFailed.failure;
                }
                return auxTokenIssueFailed.copy(failure);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final Failure getFailure() {
                return this.failure;
            }

            @NotNull
            public final AuxTokenIssueFailed copy(@NotNull Failure failure) {
                Intrinsics.m151744j(failure, "failure");
                return new AuxTokenIssueFailed(failure);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof AuxTokenIssueFailed) && Intrinsics.m151739e(this.failure, ((AuxTokenIssueFailed) other).failure);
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
                return "AuxTokenIssueFailed(failure=" + this.failure + ")";
            }
        }

        /* JADX INFO: loaded from: classes13.dex */
        @Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, m150671d2 = {"Lru/yoomoney/sdk/auth/auxToken/AuxTokenIssueContract$Effect$AuxTokenIssued;", "Lru/yoomoney/sdk/auth/auxToken/AuxTokenIssueContract$Effect;", YooMoneyAuth.KEY_AUX_TOKEN, "", "(Ljava/lang/String;)V", "getAuxToken", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final /* data */ class AuxTokenIssued extends Effect {

            @NotNull
            private final String auxToken;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AuxTokenIssued(@NotNull String auxToken) {
                super(null);
                Intrinsics.m151744j(auxToken, "auxToken");
                this.auxToken = auxToken;
            }

            public static /* synthetic */ AuxTokenIssued copy$default(AuxTokenIssued auxTokenIssued, String str, int i3, Object obj) {
                if ((i3 & 1) != 0) {
                    str = auxTokenIssued.auxToken;
                }
                return auxTokenIssued.copy(str);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getAuxToken() {
                return this.auxToken;
            }

            @NotNull
            public final AuxTokenIssued copy(@NotNull String auxToken) {
                Intrinsics.m151744j(auxToken, "auxToken");
                return new AuxTokenIssued(auxToken);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof AuxTokenIssued) && Intrinsics.m151739e(this.auxToken, ((AuxTokenIssued) other).auxToken);
            }

            @NotNull
            public final String getAuxToken() {
                return this.auxToken;
            }

            public int hashCode() {
                return this.auxToken.hashCode();
            }

            @NotNull
            public String toString() {
                return "AuxTokenIssued(auxToken=" + this.auxToken + ")";
            }
        }

        private Effect() {
        }

        public /* synthetic */ Effect(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0003\u0004\u0005\u0006B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0004\u0007\b\t\n¨\u0006\u000b"}, m150671d2 = {"Lru/yoomoney/sdk/auth/auxToken/AuxTokenIssueContract$State;", "", "()V", "AuxAuthorizationInfo", "AuxAuthorizationInfoError", "IssuingToken", "LoadingAuxAuthorizationInfo", "Lru/yoomoney/sdk/auth/auxToken/AuxTokenIssueContract$State$AuxAuthorizationInfo;", "Lru/yoomoney/sdk/auth/auxToken/AuxTokenIssueContract$State$AuxAuthorizationInfoError;", "Lru/yoomoney/sdk/auth/auxToken/AuxTokenIssueContract$State$IssuingToken;", "Lru/yoomoney/sdk/auth/auxToken/AuxTokenIssueContract$State$LoadingAuxAuthorizationInfo;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public static abstract class State {

        /* JADX INFO: loaded from: classes14.dex */
        @Metadata(m150670d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0016"}, m150671d2 = {"Lru/yoomoney/sdk/auth/auxToken/AuxTokenIssueContract$State$AuxAuthorizationInfo;", "Lru/yoomoney/sdk/auth/auxToken/AuxTokenIssueContract$State;", "account", "Lru/yoomoney/sdk/auth/api/account/model/UserAccount;", "applicationInfo", "Lru/yoomoney/sdk/auth/api/model/ApplicationInfo;", "(Lru/yoomoney/sdk/auth/api/account/model/UserAccount;Lru/yoomoney/sdk/auth/api/model/ApplicationInfo;)V", "getAccount", "()Lru/yoomoney/sdk/auth/api/account/model/UserAccount;", "getApplicationInfo", "()Lru/yoomoney/sdk/auth/api/model/ApplicationInfo;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final /* data */ class AuxAuthorizationInfo extends State {

            @NotNull
            private final UserAccount account;

            @NotNull
            private final ApplicationInfo applicationInfo;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AuxAuthorizationInfo(@NotNull UserAccount account, @NotNull ApplicationInfo applicationInfo) {
                super(null);
                Intrinsics.m151744j(account, "account");
                Intrinsics.m151744j(applicationInfo, "applicationInfo");
                this.account = account;
                this.applicationInfo = applicationInfo;
            }

            public static /* synthetic */ AuxAuthorizationInfo copy$default(AuxAuthorizationInfo auxAuthorizationInfo, UserAccount userAccount, ApplicationInfo applicationInfo, int i3, Object obj) {
                if ((i3 & 1) != 0) {
                    userAccount = auxAuthorizationInfo.account;
                }
                if ((i3 & 2) != 0) {
                    applicationInfo = auxAuthorizationInfo.applicationInfo;
                }
                return auxAuthorizationInfo.copy(userAccount, applicationInfo);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final UserAccount getAccount() {
                return this.account;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final ApplicationInfo getApplicationInfo() {
                return this.applicationInfo;
            }

            @NotNull
            public final AuxAuthorizationInfo copy(@NotNull UserAccount account, @NotNull ApplicationInfo applicationInfo) {
                Intrinsics.m151744j(account, "account");
                Intrinsics.m151744j(applicationInfo, "applicationInfo");
                return new AuxAuthorizationInfo(account, applicationInfo);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof AuxAuthorizationInfo)) {
                    return false;
                }
                AuxAuthorizationInfo auxAuthorizationInfo = (AuxAuthorizationInfo) other;
                return Intrinsics.m151739e(this.account, auxAuthorizationInfo.account) && Intrinsics.m151739e(this.applicationInfo, auxAuthorizationInfo.applicationInfo);
            }

            @NotNull
            public final UserAccount getAccount() {
                return this.account;
            }

            @NotNull
            public final ApplicationInfo getApplicationInfo() {
                return this.applicationInfo;
            }

            public int hashCode() {
                return this.applicationInfo.hashCode() + (this.account.hashCode() * 31);
            }

            @NotNull
            public String toString() {
                return "AuxAuthorizationInfo(account=" + this.account + ", applicationInfo=" + this.applicationInfo + ")";
            }
        }

        /* JADX INFO: loaded from: classes.dex */
        @Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, m150671d2 = {"Lru/yoomoney/sdk/auth/auxToken/AuxTokenIssueContract$State$AuxAuthorizationInfoError;", "Lru/yoomoney/sdk/auth/auxToken/AuxTokenIssueContract$State;", YooMoneyAuth.KEY_FAILURE, "Lru/yoomoney/sdk/auth/api/model/Failure;", "(Lru/yoomoney/sdk/auth/api/model/Failure;)V", "getFailure", "()Lru/yoomoney/sdk/auth/api/model/Failure;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final /* data */ class AuxAuthorizationInfoError extends State {

            @NotNull
            private final Failure failure;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AuxAuthorizationInfoError(@NotNull Failure failure) {
                super(null);
                Intrinsics.m151744j(failure, "failure");
                this.failure = failure;
            }

            public static /* synthetic */ AuxAuthorizationInfoError copy$default(AuxAuthorizationInfoError auxAuthorizationInfoError, Failure failure, int i3, Object obj) {
                if ((i3 & 1) != 0) {
                    failure = auxAuthorizationInfoError.failure;
                }
                return auxAuthorizationInfoError.copy(failure);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final Failure getFailure() {
                return this.failure;
            }

            @NotNull
            public final AuxAuthorizationInfoError copy(@NotNull Failure failure) {
                Intrinsics.m151744j(failure, "failure");
                return new AuxAuthorizationInfoError(failure);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof AuxAuthorizationInfoError) && Intrinsics.m151739e(this.failure, ((AuxAuthorizationInfoError) other).failure);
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
                return "AuxAuthorizationInfoError(failure=" + this.failure + ")";
            }
        }

        @Metadata(m150670d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\b\u0010\u0014\u001a\u00020\u0015H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0016"}, m150671d2 = {"Lru/yoomoney/sdk/auth/auxToken/AuxTokenIssueContract$State$IssuingToken;", "Lru/yoomoney/sdk/auth/auxToken/AuxTokenIssueContract$State;", "account", "Lru/yoomoney/sdk/auth/api/account/model/UserAccount;", "applicationInfo", "Lru/yoomoney/sdk/auth/api/model/ApplicationInfo;", "(Lru/yoomoney/sdk/auth/api/account/model/UserAccount;Lru/yoomoney/sdk/auth/api/model/ApplicationInfo;)V", "getAccount", "()Lru/yoomoney/sdk/auth/api/account/model/UserAccount;", "getApplicationInfo", "()Lru/yoomoney/sdk/auth/api/model/ApplicationInfo;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final /* data */ class IssuingToken extends State {

            @NotNull
            private final UserAccount account;

            @NotNull
            private final ApplicationInfo applicationInfo;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public IssuingToken(@NotNull UserAccount account, @NotNull ApplicationInfo applicationInfo) {
                super(null);
                Intrinsics.m151744j(account, "account");
                Intrinsics.m151744j(applicationInfo, "applicationInfo");
                this.account = account;
                this.applicationInfo = applicationInfo;
            }

            public static /* synthetic */ IssuingToken copy$default(IssuingToken issuingToken, UserAccount userAccount, ApplicationInfo applicationInfo, int i3, Object obj) {
                if ((i3 & 1) != 0) {
                    userAccount = issuingToken.account;
                }
                if ((i3 & 2) != 0) {
                    applicationInfo = issuingToken.applicationInfo;
                }
                return issuingToken.copy(userAccount, applicationInfo);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final UserAccount getAccount() {
                return this.account;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final ApplicationInfo getApplicationInfo() {
                return this.applicationInfo;
            }

            @NotNull
            public final IssuingToken copy(@NotNull UserAccount account, @NotNull ApplicationInfo applicationInfo) {
                Intrinsics.m151744j(account, "account");
                Intrinsics.m151744j(applicationInfo, "applicationInfo");
                return new IssuingToken(account, applicationInfo);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof IssuingToken)) {
                    return false;
                }
                IssuingToken issuingToken = (IssuingToken) other;
                return Intrinsics.m151739e(this.account, issuingToken.account) && Intrinsics.m151739e(this.applicationInfo, issuingToken.applicationInfo);
            }

            @NotNull
            public final UserAccount getAccount() {
                return this.account;
            }

            @NotNull
            public final ApplicationInfo getApplicationInfo() {
                return this.applicationInfo;
            }

            public int hashCode() {
                return this.applicationInfo.hashCode() + (this.account.hashCode() * 31);
            }

            @NotNull
            public String toString() {
                String simpleName = IssuingToken.class.getSimpleName();
                Intrinsics.m151743i(simpleName, "javaClass.simpleName");
                return simpleName;
            }
        }

        /* JADX INFO: loaded from: classes9.dex */
        @Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, m150671d2 = {"Lru/yoomoney/sdk/auth/auxToken/AuxTokenIssueContract$State$LoadingAuxAuthorizationInfo;", "Lru/yoomoney/sdk/auth/auxToken/AuxTokenIssueContract$State;", "()V", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final class LoadingAuxAuthorizationInfo extends State {

            @NotNull
            public static final LoadingAuxAuthorizationInfo INSTANCE = new LoadingAuxAuthorizationInfo();

            private LoadingAuxAuthorizationInfo() {
                super(null);
            }
        }

        private State() {
        }

        public /* synthetic */ State(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private AuxTokenIssueContract() {
    }
}
