package com.yandex.metrica.impl.p356ob;

import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.oh */
/* JADX INFO: loaded from: classes2.dex */
public class C20891oh extends AbstractC20918ph<C20232Pd> {

    /* JADX INFO: renamed from: b */
    @NonNull
    private final C20810lh f148349b;

    /* JADX INFO: renamed from: c */
    private long f148350c;

    public C20891oh() {
        this(new C20810lh());
    }

    @VisibleForTesting
    C20891oh(@NonNull C20810lh c20810lh) {
        this.f148349b = c20810lh;
    }

    /* JADX INFO: renamed from: a */
    public void m132735a(long j3) {
        this.f148350c = j3;
    }

    /* JADX INFO: renamed from: a */
    public void m132736a(@NonNull Uri.Builder builder, @NonNull C20232Pd c20232Pd) {
        m132780a(builder);
        builder.appendPath("location");
        builder.appendQueryParameter(CommonUrlParts.DEVICE_ID, c20232Pd.m131963g());
        builder.appendQueryParameter(CommonUrlParts.DEVICE_TYPE, c20232Pd.m131966j());
        builder.appendQueryParameter(CommonUrlParts.UUID, c20232Pd.m131980x());
        builder.appendQueryParameter(CommonUrlParts.ANALYTICS_SDK_VERSION_NAME, "5.0.0");
        builder.appendQueryParameter(CommonUrlParts.ANALYTICS_SDK_BUILD_NUMBER, "45001354");
        builder.appendQueryParameter(CommonUrlParts.ANALYTICS_SDK_BUILD_TYPE, c20232Pd.m131967k());
        String strM131967k = c20232Pd.m131967k();
        if (strM131967k != null && strM131967k.contains("source") && !TextUtils.isEmpty("f6c3700f69aeb2f115563bfb01aee99b5faed63c")) {
            builder.appendQueryParameter("commit_hash", "f6c3700f69aeb2f115563bfb01aee99b5faed63c");
        }
        builder.appendQueryParameter(CommonUrlParts.APP_VERSION, c20232Pd.m131962f());
        builder.appendQueryParameter(CommonUrlParts.APP_VERSION_CODE, c20232Pd.m131954b());
        builder.appendQueryParameter(CommonUrlParts.OS_VERSION, c20232Pd.m131972p());
        builder.appendQueryParameter(CommonUrlParts.OS_API_LEVEL, String.valueOf(c20232Pd.m131971o()));
        builder.appendQueryParameter(CommonUrlParts.ROOT_STATUS, c20232Pd.m131965i());
        builder.appendQueryParameter(CommonUrlParts.APP_FRAMEWORK, c20232Pd.m131956c());
        builder.appendQueryParameter("app_id", c20232Pd.m131973q());
        builder.appendQueryParameter(CommonUrlParts.APP_PLATFORM, "android");
        builder.appendQueryParameter(CommonUrlParts.REQUEST_ID, String.valueOf(this.f148350c));
        builder.appendQueryParameter(CommonUrlParts.APP_SET_ID, c20232Pd.m131958d());
        builder.appendQueryParameter(CommonUrlParts.APP_SET_ID_SCOPE, c20232Pd.m131960e());
        this.f148349b.m132608a(builder, c20232Pd.m131947a());
    }
}
