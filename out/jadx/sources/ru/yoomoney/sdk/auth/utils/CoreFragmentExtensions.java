package ru.yoomoney.sdk.auth.utils;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.util.Log;
import android.view.View;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.google.android.material.snackbar.Snackbar;
import com.json.C14170v8;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.auth.C26106R;
import ru.yoomoney.sdk.auth.YooMoneyAuth;
import ru.yoomoney.sdk.auth.api.model.ErrorTooFrequentlyResend;
import ru.yoomoney.sdk.auth.api.model.Failure;
import ru.yoomoney.sdk.auth.api.model.FeatureFailure;
import ru.yoomoney.sdk.auth.api.model.ProcessError;
import ru.yoomoney.sdk.auth.waitConfirm.WaitConfirmationFragment;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000D\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\u001a\u0018\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0002\u001a\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0000\u001a\u0018\u0010\b\u001a\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0000\u001a\u0014\u0010\t\u001a\u00020\u0007*\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0000\u001a\u0014\u0010\r\u001a\u00020\u0007*\u00020\n2\u0006\u0010\u000e\u001a\u00020\fH\u0000\u001a,\u0010\u000f\u001a\u00020\u0007*\u00020\n2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0000\u001a\u0014\u0010\u0016\u001a\u00020\u0017*\u00020\n2\u0006\u0010\u0018\u001a\u00020\fH\u0000\u001a\u001c\u0010\u0019\u001a\u00020\u0007*\u00020\n2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\fH\u0000\u001a,\u0010\u001b\u001a\u00020\u0007*\u00020\n2\u0006\u0010\u001c\u001a\u00020\f2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\fH\u0000¨\u0006\u001f"}, m150671d2 = {"createSnackBar", "Lcom/google/android/material/snackbar/Snackbar;", "parentView", "Landroid/view/View;", PglCryptUtils.KEY_MESSAGE, "", "noticeError", "", "noticeSuccess", "callPhone", "Landroidx/fragment/app/Fragment;", "phoneNumber", "", "goToStore", HandleInvocationsFromAdViewer.KEY_PACKAGE_NAME, "handleFailure", "fragmentManager", "Landroidx/fragment/app/FragmentManager;", YooMoneyAuth.KEY_FAILURE, "Lru/yoomoney/sdk/auth/api/model/Failure;", "resourceMapper", "Lru/yoomoney/sdk/auth/utils/ResourceMapper;", "isAppInstalled", "", "applicationPackage", "openLinkInBrowser", "url", "sendEmail", "email", "subject", "text", "auth_release"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
@JvmName
public final class CoreFragmentExtensions {
    public static final void callPhone(@NotNull Fragment fragment, @NotNull String phoneNumber) {
        Intrinsics.m151744j(fragment, "<this>");
        Intrinsics.m151744j(phoneNumber, "phoneNumber");
        try {
            fragment.startActivity(new Intent("android.intent.action.DIAL", Uri.fromParts("tel", phoneNumber, null)));
        } catch (ActivityNotFoundException unused) {
            View viewRequireView = fragment.requireView();
            Intrinsics.m151743i(viewRequireView, "requireView()");
            String string = fragment.getString(C26106R.string.auth_error_no_dialer);
            Intrinsics.m151743i(string, "getString(R.string.auth_error_no_dialer)");
            noticeError(viewRequireView, string);
        }
    }

    private static final Snackbar createSnackBar(View view, CharSequence charSequence) {
        Snackbar snackbarM78025l0 = Snackbar.m78025l0(view, charSequence, -1);
        Intrinsics.m151743i(snackbarM78025l0, "make(parentView, message, Snackbar.LENGTH_SHORT)");
        ((TextView) snackbarM78025l0.m77988J().findViewById(C26106R.id.snackbar_text)).setMaxLines(Integer.MAX_VALUE);
        return snackbarM78025l0;
    }

    public static final void goToStore(@NotNull Fragment fragment, @NotNull String packageName) {
        Intrinsics.m151744j(fragment, "<this>");
        Intrinsics.m151744j(packageName, "packageName");
        try {
            fragment.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("market://details?id=" + packageName)));
        } catch (ActivityNotFoundException e3) {
            Log.e(fragment.getClass().getName(), "activity for market:// not found", e3);
            try {
                fragment.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("appmarket://details?id=" + packageName)));
            } catch (ActivityNotFoundException e4) {
                Log.e(fragment.getClass().getName(), "activity for appmarket:// not found", e4);
                View viewRequireView = fragment.requireView();
                Intrinsics.m151743i(viewRequireView, "requireView()");
                String string = fragment.getString(C26106R.string.auth_error_no_app_market);
                Intrinsics.m151743i(string, "getString(R.string.auth_error_no_app_market)");
                noticeError(viewRequireView, string);
            }
        } catch (IllegalStateException e5) {
            Log.e(fragment.getClass().getName(), "error", e5);
        }
    }

    public static final void handleFailure(@NotNull Fragment fragment, @NotNull FragmentManager fragmentManager, @NotNull View parentView, @NotNull Failure failure, @NotNull ResourceMapper resourceMapper) {
        Intrinsics.m151744j(fragment, "<this>");
        Intrinsics.m151744j(fragmentManager, "fragmentManager");
        Intrinsics.m151744j(parentView, "parentView");
        Intrinsics.m151744j(failure, "failure");
        Intrinsics.m151744j(resourceMapper, "resourceMapper");
        if (failure instanceof FeatureFailure) {
            FeatureFailure featureFailure = (FeatureFailure) failure;
            if (featureFailure.getError() instanceof ErrorTooFrequentlyResend) {
                WaitConfirmationFragment.Companion companion = WaitConfirmationFragment.INSTANCE;
                ProcessError error = featureFailure.getError();
                Intrinsics.m151742h(error, "null cannot be cast to non-null type ru.yoomoney.sdk.auth.api.model.ErrorTooFrequentlyResend");
                companion.show(fragmentManager, ((ErrorTooFrequentlyResend) error).getNextResendFrom());
                return;
            }
        }
        noticeError(parentView, resourceMapper.map(failure));
    }

    public static final boolean isAppInstalled(@NotNull Fragment fragment, @NotNull String applicationPackage) {
        Intrinsics.m151744j(fragment, "<this>");
        Intrinsics.m151744j(applicationPackage, "applicationPackage");
        try {
            return fragment.requireContext().getPackageManager().getPackageInfo(applicationPackage, 0) != null;
        } catch (PackageManager.NameNotFoundException unused) {
            return false;
        }
    }

    public static final void noticeError(@NotNull View parentView, @NotNull CharSequence message) {
        Intrinsics.m151744j(parentView, "parentView");
        Intrinsics.m151744j(message, "message");
        createSnackBar(parentView, message).m78027n0(ContextCompat.getColor(parentView.getContext(), C26106R.color.color_alert)).m78030q0(ContextCompat.getColor(parentView.getContext(), C26106R.color.color_type_inverse)).mo77999Z();
    }

    public static final void noticeSuccess(@NotNull View parentView, @NotNull CharSequence message) {
        Intrinsics.m151744j(parentView, "parentView");
        Intrinsics.m151744j(message, "message");
        createSnackBar(parentView, message).m78027n0(ContextCompat.getColor(parentView.getContext(), C26106R.color.color_success)).m78030q0(ContextCompat.getColor(parentView.getContext(), C26106R.color.color_type_inverse)).mo77999Z();
    }

    public static final void openLinkInBrowser(@NotNull Fragment fragment, @NotNull View parentView, @NotNull String url) {
        Intrinsics.m151744j(fragment, "<this>");
        Intrinsics.m151744j(parentView, "parentView");
        Intrinsics.m151744j(url, "url");
        try {
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setData(Uri.parse(url));
            fragment.startActivity(intent);
        } catch (ActivityNotFoundException unused) {
            String string = fragment.getString(C26106R.string.auth_error_no_browser);
            Intrinsics.m151743i(string, "getString(R.string.auth_error_no_browser)");
            noticeError(parentView, string);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0025  */
    public static final void sendEmail(@NotNull Fragment fragment, @NotNull String email, @Nullable String str, @Nullable String str2) throws UnsupportedEncodingException {
        String str3;
        String strSendEmail$encode;
        Intrinsics.m151744j(fragment, "<this>");
        Intrinsics.m151744j(email, "email");
        String str4 = null;
        if (str != null) {
            try {
                String strSendEmail$encode2 = sendEmail$encode(str);
                if (strSendEmail$encode2 != null) {
                    str3 = "subject=" + strSendEmail$encode2;
                } else {
                    str3 = null;
                }
            } catch (ActivityNotFoundException unused) {
                View viewRequireView = fragment.requireView();
                Intrinsics.m151743i(viewRequireView, "requireView()");
                String string = fragment.getString(C26106R.string.auth_error_no_email_client);
                Intrinsics.m151743i(string, "getString(R.string.auth_error_no_email_client)");
                noticeError(viewRequireView, string);
                return;
            }
        } else {
            str3 = null;
        }
        if (str2 != null && (strSendEmail$encode = sendEmail$encode(str2)) != null) {
            str4 = "body=" + strSendEmail$encode;
        }
        fragment.startActivity(new Intent("android.intent.action.SENDTO", Uri.parse("mailto:" + email + CollectionsKt.m151091E0(CollectionsKt.m151047s(str3, str4), C14170v8.i.f104244c, "?", null, 0, null, null, 60, null))));
    }

    public static /* synthetic */ void sendEmail$default(Fragment fragment, String str, String str2, String str3, int i3, Object obj) throws UnsupportedEncodingException {
        if ((i3 & 2) != 0) {
            str2 = null;
        }
        if ((i3 & 4) != 0) {
            str3 = null;
        }
        sendEmail(fragment, str, str2, str3);
    }

    private static final String sendEmail$encode(String str) throws UnsupportedEncodingException {
        String strEncode = URLEncoder.encode(str, C16907C.UTF8_NAME);
        Intrinsics.m151743i(strEncode, "encode(input, \"UTF-8\")");
        return StringsKt.m157963J(strEncode, "+", "%20", false, 4, null);
    }
}
