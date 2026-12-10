package sberid.sdk.auth.login;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.util.Log;
import android.widget.Toast;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import sberid.sdk.auth.R;
import sberid.sdk.auth.analytics.SberIDAnalyticsPlugin;
import sberid.sdk.auth.model.SberIDResultModel;
import sberid.sdk.auth.model.StandName;
import sberid.sdk.auth.p478di.ComponentHolder;
import sberid.sdk.auth.repo.DataSaver;
import sberid.sdk.auth.repo.config.ConfigRepository;
import sberid.sdk.auth.utils.DataUtilsKt;
import sberid.sdk.auth.utils.SberIDBrowserUtilsKt;
import sberid.sdk.auth.utils.UriUtilsKt;
import sberid.sdk.auth.view.activity.WebViewActivity;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 \u001c2\u00020\u0001:\u0001%B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\r\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0015\u001a\u00020\n2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0017\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u001d\u0010\u001a\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u001a\u0010\fJ\u0015\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u001c\u0010\u001dR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u001eR\u0018\u0010 \u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u001eR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010\u0005¨\u0006&"}, m150671d2 = {"Lsberid/sdk/auth/login/SberIDLoginManager;", "", "Lsberid/sdk/auth/model/StandName;", "standName", "<init>", "(Lsberid/sdk/auth/model/StandName;)V", "Landroid/content/Context;", "context", "Landroid/net/Uri;", "uri", "", "g", "(Landroid/content/Context;Landroid/net/Uri;)Z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroid/net/Uri;Landroid/content/Context;)Landroid/net/Uri;", "Landroid/content/Intent;", "intent", "e", "(Landroid/content/Intent;)Z", "", "state", "a", "(Ljava/lang/String;)Z", "data", "c", "(Landroid/net/Uri;)Ljava/lang/String;", "f", "Lsberid/sdk/auth/model/SberIDResultModel;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroid/content/Intent;)Lsberid/sdk/auth/model/SberIDResultModel;", "Ljava/lang/String;", "stateApp", "nonceApp", "Lsberid/sdk/auth/model/StandName;", "getStandName", "()Lsberid/sdk/auth/model/StandName;", "setStandName", "Companion", "SberIdSDK_release"}, m150672k = 1, m150673mv = {1, 4, 0})
public final class SberIDLoginManager {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private String stateApp;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private String nonceApp;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private StandName standName;

    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u001c\b\u0086\u0003\u0018\u00002\u00020\u0001:\u0001'B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u000eR\u0014\u0010\u0011\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u000eR\u0014\u0010\u0012\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\u000eR\u0014\u0010\u0013\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0013\u0010\u000eR\u0014\u0010\u0014\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0014\u0010\u000eR\u0014\u0010\u0015\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0015\u0010\u000eR\u0014\u0010\u0016\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0016\u0010\u000eR\u0014\u0010\u0017\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0017\u0010\u000eR\u0014\u0010\u0018\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0018\u0010\u000eR\u0014\u0010\u0019\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0019\u0010\u000eR\u0014\u0010\u001a\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001a\u0010\u000eR\u0014\u0010\u001b\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001b\u0010\u000eR\u0014\u0010\u001c\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001c\u0010\u000eR\u0014\u0010\u001d\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001d\u0010\u000eR\u0014\u0010\u001e\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001e\u0010\u000eR\u0014\u0010\u001f\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001f\u0010\u000eR\u0014\u0010 \u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b \u0010\u000eR\u0014\u0010!\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b!\u0010\u000eR\u0014\u0010\"\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\"\u0010\u000eR\u0014\u0010#\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b#\u0010\u000eR\u0014\u0010$\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b$\u0010\u000eR\u0014\u0010%\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b%\u0010\u000eR\u0014\u0010&\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b&\u0010\u000e¨\u0006("}, m150671d2 = {"Lsberid/sdk/auth/login/SberIDLoginManager$Companion;", "", "<init>", "()V", "Lsberid/sdk/auth/model/StandName;", "standName", "Landroid/net/Uri$Builder;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lsberid/sdk/auth/model/StandName;)Landroid/net/Uri$Builder;", "Lsberid/sdk/auth/login/SberIDLoginManager$Companion$SberIDBuilder;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Lsberid/sdk/auth/login/SberIDLoginManager$Companion$SberIDBuilder;", "", "AUTH_APP_KEY", "Ljava/lang/String;", "AUTH_CODE", "AUTH_TYPE", "BASE_ERROR", "CHANNEL", "CLIENT_ID", "CODE_CHALLENGE", "CODE_CHALLENGE_METHOD", "CUSTOM_TABS_REDIRECT_URI_KEY", "ERROR_CODE", "ERROR_DESCRIPTION", "HOST_MP", "LOGIN_HINT", "LOG_UID", "NONCE", "PERSONALIZATION", "REDIRECT_URI", "RESPONSE_TYPE", "RESPONSE_TYPE_VALUE", "SBER_ID_SSO_REDIRECT_KEY", "SCHEME_MP", "SCOPE", "STATE", "STATE_ERROR", "TAG", "SberIDBuilder", "SberIdSDK_release"}, m150672k = 1, m150673mv = {1, 4, 0})
    public static final class Companion {

        /* JADX INFO: loaded from: classes8.dex */
        @Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\t\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\u0007J\u0015\u0010\r\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\u0007J\u0015\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u0004¢\u0006\u0004\b\u000f\u0010\u0007J\u0015\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u0004¢\u0006\u0004\b\u0011\u0010\u0007J\u0015\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u0004¢\u0006\u0004\b\u0013\u0010\u0007J\r\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0015\u0010\u0017R\u0016\u0010\b\u001a\u00020\u00048\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0006\u0010\u0017R\u0016\u0010\n\u001a\u00020\u00048\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0011\u0010\u0017R\u0016\u0010\f\u001a\u00020\u00048\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0013\u0010\u0017R\u0016\u0010\u000e\u001a\u00020\u00048\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\r\u0010\u0017R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0017R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u0017R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u0017R\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u0017R\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u0017R\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u0017¨\u0006\u001f"}, m150671d2 = {"Lsberid/sdk/auth/login/SberIDLoginManager$Companion$SberIDBuilder;", "", "<init>", "()V", "", "clientID", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/String;)Lsberid/sdk/auth/login/SberIDLoginManager$Companion$SberIDBuilder;", "scope", "g", "state", "h", "nonce", "e", "redirectUri", "f", "codeChallenge", "c", "codeChallengeMethod", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Landroid/net/Uri;", "a", "()Landroid/net/Uri;", "Ljava/lang/String;", "customTabRedirectUri", "authApp", "customUriScheme", "i", "j", CampaignEx.JSON_KEY_AD_K, "loginHint", "SberIdSDK_release"}, m150672k = 1, m150673mv = {1, 4, 0})
        public static final class SberIDBuilder {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            private String clientID;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata */
            private String scope;

            /* JADX INFO: renamed from: c, reason: from kotlin metadata */
            private String state;

            /* JADX INFO: renamed from: d, reason: from kotlin metadata */
            private String nonce;

            /* JADX INFO: renamed from: e, reason: from kotlin metadata */
            private String redirectUri;

            /* JADX INFO: renamed from: f, reason: from kotlin metadata */
            private String customTabRedirectUri;

            /* JADX INFO: renamed from: g, reason: from kotlin metadata */
            private String authApp;

            /* JADX INFO: renamed from: h, reason: from kotlin metadata */
            private String customUriScheme;

            /* JADX INFO: renamed from: i, reason: from kotlin metadata */
            private String codeChallenge;

            /* JADX INFO: renamed from: j, reason: from kotlin metadata */
            private String codeChallengeMethod;

            /* JADX INFO: renamed from: k, reason: from kotlin metadata */
            private String loginHint;

            /* JADX INFO: renamed from: a */
            public final Uri m167340a() {
                Uri uriBuild;
                DataSaver dataSaver;
                DataSaver dataSaver2;
                String clientID;
                SberIDAnalyticsPlugin sberIDAnalyticsPlugin;
                DataSaver dataSaver3;
                String str = this.customUriScheme;
                String logUid = null;
                if (str != null) {
                    uriBuild = Uri.parse(str);
                } else if (this.customTabRedirectUri != null) {
                    Uri.Builder builderAppendQueryParameter = Companion.m167338c(SberIDLoginManager.INSTANCE, null, 1, null).appendQueryParameter("response_type", "code").appendQueryParameter("app_redirect_uri", this.customTabRedirectUri);
                    ComponentHolder.Companion companion = ComponentHolder.INSTANCE;
                    ComponentHolder componentHolderM167326a = companion.m167326a();
                    String channel = (componentHolderM167326a == null || (dataSaver2 = componentHolderM167326a.get_dataSaver()) == null) ? null : dataSaver2.getChannel();
                    if (channel == null) {
                        channel = "";
                    }
                    Uri.Builder builderAppendQueryParameter2 = builderAppendQueryParameter.appendQueryParameter("channel", channel);
                    ComponentHolder componentHolderM167326a2 = companion.m167326a();
                    uriBuild = builderAppendQueryParameter2.appendQueryParameter("personalization", String.valueOf((componentHolderM167326a2 == null || (dataSaver = componentHolderM167326a2.get_dataSaver()) == null) ? false : dataSaver.getIsPersonalization())).appendQueryParameter("authApp", this.authApp).appendQueryParameter("auth_type", "oidc2app").build();
                } else {
                    uriBuild = new Uri.Builder().scheme("sberbankidlogin").authority("sberbankid").build();
                }
                Uri.Builder builderBuildUpon = uriBuild.buildUpon();
                String str2 = this.loginHint;
                if (str2 != null && !StringsKt.m158041n0(str2)) {
                    builderBuildUpon.appendQueryParameter("login_hint", this.loginHint);
                }
                String str3 = this.codeChallenge;
                if (str3 != null && this.codeChallengeMethod != null) {
                    builderBuildUpon.appendQueryParameter("code_challenge", str3);
                    builderBuildUpon.appendQueryParameter("code_challenge_method", this.codeChallengeMethod);
                }
                ComponentHolder.Companion companion2 = ComponentHolder.INSTANCE;
                ComponentHolder componentHolderM167326a3 = companion2.m167326a();
                if ((componentHolderM167326a3 == null || (dataSaver3 = componentHolderM167326a3.get_dataSaver()) == null || (clientID = dataSaver3.getClientID()) == null) && (clientID = this.clientID) == null) {
                    Intrinsics.m151734B("clientID");
                }
                builderBuildUpon.appendQueryParameter("client_id", clientID);
                String str4 = this.scope;
                if (str4 == null) {
                    Intrinsics.m151734B("scope");
                }
                builderBuildUpon.appendQueryParameter("scope", str4);
                String str5 = this.state;
                if (str5 == null) {
                    Intrinsics.m151734B("state");
                }
                builderBuildUpon.appendQueryParameter("state", str5);
                String str6 = this.nonce;
                if (str6 == null) {
                    Intrinsics.m151734B("nonce");
                }
                builderBuildUpon.appendQueryParameter("nonce", str6);
                String str7 = this.redirectUri;
                if (str7 == null) {
                    Intrinsics.m151734B("redirectUri");
                }
                builderBuildUpon.appendQueryParameter("redirect_uri", str7);
                ComponentHolder componentHolderM167326a4 = companion2.m167326a();
                if (componentHolderM167326a4 != null && (sberIDAnalyticsPlugin = componentHolderM167326a4.get_analyticsPlugin()) != null) {
                    logUid = sberIDAnalyticsPlugin.getLogUid();
                }
                builderBuildUpon.appendQueryParameter("logUid", logUid != null ? logUid : "");
                Uri uriBuild2 = builderBuildUpon.build();
                Intrinsics.m151743i(uriBuild2, "uri.buildUpon().apply {\n…                }.build()");
                return uriBuild2;
            }

            /* JADX INFO: renamed from: b */
            public final SberIDBuilder m167341b(String clientID) {
                Intrinsics.m151744j(clientID, "clientID");
                this.clientID = clientID;
                return this;
            }

            /* JADX INFO: renamed from: c */
            public final SberIDBuilder m167342c(String codeChallenge) {
                Intrinsics.m151744j(codeChallenge, "codeChallenge");
                this.codeChallenge = codeChallenge;
                return this;
            }

            /* JADX INFO: renamed from: d */
            public final SberIDBuilder m167343d(String codeChallengeMethod) {
                Intrinsics.m151744j(codeChallengeMethod, "codeChallengeMethod");
                this.codeChallengeMethod = codeChallengeMethod;
                return this;
            }

            /* JADX INFO: renamed from: e */
            public final SberIDBuilder m167344e(String nonce) {
                Intrinsics.m151744j(nonce, "nonce");
                this.nonce = nonce;
                return this;
            }

            /* JADX INFO: renamed from: f */
            public final SberIDBuilder m167345f(String redirectUri) {
                Intrinsics.m151744j(redirectUri, "redirectUri");
                this.redirectUri = redirectUri;
                return this;
            }

            /* JADX INFO: renamed from: g */
            public final SberIDBuilder m167346g(String scope) {
                Intrinsics.m151744j(scope, "scope");
                this.scope = scope;
                return this;
            }

            /* JADX INFO: renamed from: h */
            public final SberIDBuilder m167347h(String state) {
                Intrinsics.m151744j(state, "state");
                this.state = state;
                return this;
            }
        }

        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public final Uri.Builder m167337b(StandName standName) {
            String url;
            ConfigRepository configRepository;
            ComponentHolder componentHolderM167326a = ComponentHolder.INSTANCE.m167326a();
            if (componentHolderM167326a == null || (configRepository = componentHolderM167326a.get_configRepository()) == null || (url = configRepository.m167405f(standName)) == null) {
                url = standName.getUrl();
            }
            Uri.Builder builderBuildUpon = Uri.parse(url).buildUpon();
            Intrinsics.m151743i(builderBuildUpon, "Uri.parse(componentHolde…tandName.url).buildUpon()");
            return builderBuildUpon;
        }

        /* JADX INFO: renamed from: c */
        static /* synthetic */ Uri.Builder m167338c(Companion companion, StandName standName, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                standName = StandName.PROM;
            }
            return companion.m167337b(standName);
        }

        /* JADX INFO: renamed from: d */
        public final SberIDBuilder m167339d() {
            return new SberIDBuilder();
        }
    }

    public SberIDLoginManager(StandName standName) {
        Intrinsics.m151744j(standName, "standName");
        this.standName = standName;
    }

    public /* synthetic */ SberIDLoginManager(StandName standName, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? StandName.PROM : standName);
    }

    /* JADX INFO: renamed from: a */
    private final boolean m167329a(String state) {
        return StringsKt.m157955B(this.stateApp, state, false, 2, null);
    }

    /* JADX INFO: renamed from: b */
    private final Uri m167330b(Uri uri, Context context) {
        DataSaver dataSaver;
        DataSaver dataSaver2;
        String channel = null;
        if (!DataUtilsKt.m167413a(context)) {
            Uri uriBuild = uri.buildUpon().scheme("sberbankidlogin").authority("sberbankid").path(null).appendQueryParameter("auth_type", "app2app").build();
            Intrinsics.m151743i(uriBuild, "uri.buildUpon()\n        …\n                .build()");
            return uriBuild;
        }
        Uri.Builder builderBuildUpon = uri.buildUpon();
        Uri uriBuild2 = INSTANCE.m167337b(this.standName).build();
        builderBuildUpon.scheme(uriBuild2.getScheme());
        builderBuildUpon.encodedAuthority(uriBuild2.getAuthority());
        builderBuildUpon.encodedPath(uriBuild2.getPath());
        Uri.Builder builderAppendQueryParameter = builderBuildUpon.appendQueryParameter("response_type", "code").appendQueryParameter("authApp", AuthApp.NONE.getKeyApp()).appendQueryParameter("auth_type", "app2web");
        ComponentHolder.Companion companion = ComponentHolder.INSTANCE;
        ComponentHolder componentHolderM167326a = companion.m167326a();
        if (componentHolderM167326a != null && (dataSaver2 = componentHolderM167326a.get_dataSaver()) != null) {
            channel = dataSaver2.getChannel();
        }
        if (channel == null) {
            channel = "";
        }
        Uri.Builder builderAppendQueryParameter2 = builderAppendQueryParameter.appendQueryParameter("channel", channel);
        ComponentHolder componentHolderM167326a2 = companion.m167326a();
        Uri uriBuild3 = builderAppendQueryParameter2.appendQueryParameter("personalization", String.valueOf((componentHolderM167326a2 == null || (dataSaver = componentHolderM167326a2.get_dataSaver()) == null) ? false : dataSaver.getIsPersonalization())).build();
        Intrinsics.m151743i(uriBuild3, "uri.buildUpon().apply {\n…\n                .build()");
        return uriBuild3;
    }

    /* JADX INFO: renamed from: c */
    private final String m167331c(Uri data) {
        if (Intrinsics.m151739e(data.getQueryParameter("error"), "null")) {
            return m167329a(data.getQueryParameter("state")) ? "invalid_state" : "internal_error";
        }
        return data.getQueryParameter("error");
    }

    /* JADX INFO: renamed from: e */
    private final boolean m167332e(Intent intent) {
        if (intent.getData() != null) {
            Uri data = intent.getData();
            Intrinsics.m151741g(data);
            if (data.getQueryParameter("code") != null) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: g */
    private final boolean m167333g(Context context, Uri uri) {
        ConfigRepository configRepository;
        Log.d("SberIDLoginManager", "Sber ID start OIDC with uri: " + uri);
        ComponentHolder componentHolderM167326a = ComponentHolder.INSTANCE.m167326a();
        if (componentHolderM167326a != null && (configRepository = componentHolderM167326a.get_configRepository()) != null && configRepository.m167406h() && UriUtilsKt.m167421b(uri)) {
            context.startActivity(WebViewActivity.INSTANCE.m167454a(uri, context));
            return true;
        }
        if (SberIDBrowserUtilsKt.m167419e(context, uri)) {
            return true;
        }
        if (UriUtilsKt.m167421b(uri)) {
            context.startActivity(WebViewActivity.INSTANCE.m167454a(uri, context));
            return true;
        }
        if (SberIDBrowserUtilsKt.m167418d(context, uri)) {
            return true;
        }
        Toast.makeText(context, context.getText(R.string.f194414a), 0).show();
        return false;
    }

    /* JADX INFO: renamed from: d */
    public final SberIDResultModel m167334d(Intent intent) {
        SberIDAnalyticsPlugin sberIDAnalyticsPlugin;
        String str;
        SberIDAnalyticsPlugin sberIDAnalyticsPlugin2;
        Intrinsics.m151744j(intent, "intent");
        SberIDResultModel sberIDResultModel = new SberIDResultModel(null, null, null, null, null, null, 63, null);
        if (intent.getData() == null) {
            return sberIDResultModel;
        }
        Uri data = intent.getData();
        Intrinsics.m151741g(data);
        String queryParameter = data.getQueryParameter("state");
        sberIDResultModel.m167366l(Boolean.valueOf(m167332e(intent) && m167329a(queryParameter)));
        Boolean isSuccess = sberIDResultModel.getIsSuccess();
        Intrinsics.m151741g(isSuccess);
        if (isSuccess.booleanValue()) {
            sberIDResultModel.m167365k(queryParameter);
            sberIDResultModel.m167364j(this.nonceApp);
            Uri data2 = intent.getData();
            Intrinsics.m151741g(data2);
            sberIDResultModel.m167361g(data2.getQueryParameter("code"));
            ComponentHolder componentHolderM167326a = ComponentHolder.INSTANCE.m167326a();
            if (componentHolderM167326a != null && (sberIDAnalyticsPlugin2 = componentHolderM167326a.get_analyticsPlugin()) != null) {
                SberIDAnalyticsPlugin.m167312m(sberIDAnalyticsPlugin2, null, 1, null);
            }
        } else {
            Uri data3 = intent.getData();
            Intrinsics.m151741g(data3);
            Intrinsics.m151743i(data3, "intent.data!!");
            sberIDResultModel.m167363i(m167331c(data3));
            Uri data4 = intent.getData();
            Intrinsics.m151741g(data4);
            sberIDResultModel.m167362h(data4.getQueryParameter("error_code"));
            ComponentHolder componentHolderM167326a2 = ComponentHolder.INSTANCE.m167326a();
            if (componentHolderM167326a2 != null && (sberIDAnalyticsPlugin = componentHolderM167326a2.get_analyticsPlugin()) != null) {
                String errorCode = sberIDResultModel.getErrorCode();
                if (errorCode != null) {
                    str = errorCode + "_";
                } else {
                    str = null;
                }
                sberIDAnalyticsPlugin.m167314l(Intrinsics.m151753s(str, sberIDResultModel.getErrorDescription()));
            }
        }
        this.stateApp = null;
        this.nonceApp = null;
        return sberIDResultModel;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m167335f(Context context, Uri uri) {
        SberIDAnalyticsPlugin sberIDAnalyticsPlugin;
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(uri, "uri");
        this.stateApp = uri.getQueryParameter("state");
        this.nonceApp = uri.getQueryParameter("nonce");
        Uri uriM167330b = m167330b(uri, context);
        if (DataUtilsKt.m167413a(context)) {
            m167333g(context, uriM167330b);
        } else {
            context.startActivity(new Intent("android.intent.action.VIEW", uriM167330b));
        }
        Log.d("SberIDLoginManager", "Sber ID start login with uri: " + uriM167330b);
        ComponentHolder componentHolderM167326a = ComponentHolder.INSTANCE.m167326a();
        if (componentHolderM167326a == null || (sberIDAnalyticsPlugin = componentHolderM167326a.get_analyticsPlugin()) == null) {
            return true;
        }
        sberIDAnalyticsPlugin.m167316o("app2app");
        return true;
    }
}
