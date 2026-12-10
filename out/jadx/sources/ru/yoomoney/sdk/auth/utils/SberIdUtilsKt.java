package ru.yoomoney.sdk.auth.utils;

import android.R;
import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.View;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.auth.C26106R;
import ru.yoomoney.sdk.auth.api.account.socialAccount.model.SberOauthCodeParameters;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u00000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u000e\u0010\u000b\u001a\u0004\u0018\u00010\u0001*\u00020\fH\u0000\u001a\f\u0010\r\u001a\u00020\u000e*\u00020\u000fH\u0002\u001a\u001c\u0010\u0010\u001a\u00020\u0011*\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0001H\u0000\u001a\u001c\u0010\u0015\u001a\n \u0017*\u0004\u0018\u00010\u00160\u0016*\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0001H\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0006\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0007\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\b\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\t\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\n\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0018"}, m150671d2 = {"PARAMS_CLIENT_ID", "", "PARAMS_NONCE", "PARAMS_REDIRECT_URI", "PARAMS_RESPONSE_TYPE", "PARAMS_SCOPE", "PARAMS_STATE", "SBOL_HOST", "SBOL_SCHEME", "SBOL_WEB_HOST", "SBOL_WEB_SCHEME", "getSberIdReturnUrl", "Landroid/content/Context;", "isSbolDeeplinkCanBeHandled", "", "Landroid/app/Activity;", "openSbol", "", "parameters", "Lru/yoomoney/sdk/auth/api/account/socialAccount/model/SberOauthCodeParameters;", "redirectUrl", "transformToDeeplink", "Landroid/net/Uri;", "kotlin.jvm.PlatformType", "auth_release"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class SberIdUtilsKt {

    @NotNull
    private static final String PARAMS_CLIENT_ID = "client_id";

    @NotNull
    private static final String PARAMS_NONCE = "nonce";

    @NotNull
    private static final String PARAMS_REDIRECT_URI = "redirect_uri";

    @NotNull
    private static final String PARAMS_RESPONSE_TYPE = "response_type";

    @NotNull
    private static final String PARAMS_SCOPE = "scope";

    @NotNull
    private static final String PARAMS_STATE = "state";

    @NotNull
    private static final String SBOL_HOST = "sberbankid";

    @NotNull
    private static final String SBOL_SCHEME = "sberbankidlogin";

    @NotNull
    private static final String SBOL_WEB_HOST = "online.sberbank.ru";

    @NotNull
    private static final String SBOL_WEB_SCHEME = "https";

    @Nullable
    public static final String getSberIdReturnUrl(@NotNull Context context) {
        Intrinsics.m151744j(context, "<this>");
        String string = context.getString(C26106R.string.auth_sber_id_scheme);
        Intrinsics.m151743i(string, "getString(R.string.auth_sber_id_scheme)");
        String string2 = context.getString(C26106R.string.auth_sber_id_host);
        Intrinsics.m151743i(string2, "getString(R.string.auth_sber_id_host)");
        if (StringsKt.m158041n0(string) || StringsKt.m158041n0(string2)) {
            return null;
        }
        return string + "://" + string2;
    }

    private static final boolean isSbolDeeplinkCanBeHandled(Activity activity) {
        return new Intent("android.intent.action.VIEW", new Uri.Builder().scheme(SBOL_SCHEME).authority(SBOL_HOST).build()).resolveActivity(activity.getPackageManager()) != null;
    }

    public static final void openSbol(@NotNull Activity activity, @NotNull SberOauthCodeParameters parameters, @NotNull String redirectUrl) {
        Intrinsics.m151744j(activity, "<this>");
        Intrinsics.m151744j(parameters, "parameters");
        Intrinsics.m151744j(redirectUrl, "redirectUrl");
        boolean zIsSbolDeeplinkCanBeHandled = isSbolDeeplinkCanBeHandled(activity);
        Uri uriTransformToDeeplink = transformToDeeplink(parameters, redirectUrl);
        if (!zIsSbolDeeplinkCanBeHandled) {
            uriTransformToDeeplink = uriTransformToDeeplink.buildUpon().scheme("https").authority(SBOL_WEB_HOST).appendEncodedPath("CSAFront/oidc/authorize.do").appendQueryParameter(PARAMS_RESPONSE_TYPE, "code").build();
        }
        try {
            activity.startActivity(new Intent("android.intent.action.VIEW", uriTransformToDeeplink));
        } catch (ActivityNotFoundException unused) {
            View viewFindViewById = activity.findViewById(R.id.content);
            Intrinsics.m151743i(viewFindViewById, "findViewById(android.R.id.content)");
            String string = activity.getString(C26106R.string.auth_error_no_browser);
            Intrinsics.m151743i(string, "getString(R.string.auth_error_no_browser)");
            CoreFragmentExtensions.noticeError(viewFindViewById, string);
        }
    }

    private static final Uri transformToDeeplink(SberOauthCodeParameters sberOauthCodeParameters, String str) {
        return new Uri.Builder().scheme(SBOL_SCHEME).authority(SBOL_HOST).appendQueryParameter(PARAMS_CLIENT_ID, sberOauthCodeParameters.getClientId()).appendQueryParameter("state", sberOauthCodeParameters.getState()).appendQueryParameter(PARAMS_NONCE, sberOauthCodeParameters.getNonce()).appendQueryParameter(PARAMS_SCOPE, sberOauthCodeParameters.getScope()).appendQueryParameter(PARAMS_REDIRECT_URI, str).build();
    }
}
