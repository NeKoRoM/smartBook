package androidx.webkit.internal;

import android.content.Context;
import android.net.Uri;
import android.webkit.SafeBrowsingResponse;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import java.util.List;

/* JADX INFO: loaded from: classes14.dex */
@RequiresApi
public class ApiHelperForOMR1 {
    @DoNotInline
    /* JADX INFO: renamed from: a */
    public static void m41513a(@NonNull SafeBrowsingResponse safeBrowsingResponse, boolean z2) {
        safeBrowsingResponse.backToSafety(z2);
    }

    @NonNull
    @DoNotInline
    /* JADX INFO: renamed from: b */
    public static Uri m41514b() {
        return WebView.getSafeBrowsingPrivacyPolicyUrl();
    }

    @DoNotInline
    /* JADX INFO: renamed from: c */
    public static void m41515c(@NonNull SafeBrowsingResponse safeBrowsingResponse, boolean z2) {
        safeBrowsingResponse.proceed(z2);
    }

    @DoNotInline
    /* JADX INFO: renamed from: d */
    public static void m41516d(@NonNull List<String> list, @Nullable ValueCallback<Boolean> valueCallback) {
        WebView.setSafeBrowsingWhitelist(list, valueCallback);
    }

    @DoNotInline
    /* JADX INFO: renamed from: e */
    public static void m41517e(@NonNull SafeBrowsingResponse safeBrowsingResponse, boolean z2) {
        safeBrowsingResponse.showInterstitial(z2);
    }

    @DoNotInline
    /* JADX INFO: renamed from: f */
    public static void m41518f(@NonNull Context context, @Nullable ValueCallback<Boolean> valueCallback) {
        WebView.startSafeBrowsing(context, valueCallback);
    }
}
