package io.appmetrica.analytics.impl;

import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import io.appmetrica.analytics.coreutils.internal.WrapUtils;
import io.appmetrica.analytics.networktasks.internal.AdvIdWithLimitedAppender;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import io.appmetrica.analytics.networktasks.internal.IParamsAppender;
import io.appmetrica.analytics.networktasks.internal.NetworkTaskForSendingDataParamsAppender;
import io.appmetrica.analytics.networktasks.internal.RequestBodyEncrypter;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.tg */
/* JADX INFO: loaded from: classes2.dex */
public final class C24475tg implements IParamsAppender {

    /* JADX INFO: renamed from: a */
    public final AdvIdWithLimitedAppender f165778a;

    /* JADX INFO: renamed from: b */
    public final NetworkTaskForSendingDataParamsAppender f165779b;

    /* JADX INFO: renamed from: c */
    public C24284m7 f165780c;

    /* JADX INFO: renamed from: d */
    public long f165781d;

    public C24475tg(AdvIdWithLimitedAppender advIdWithLimitedAppender, NetworkTaskForSendingDataParamsAppender networkTaskForSendingDataParamsAppender) {
        this.f165778a = advIdWithLimitedAppender;
        this.f165779b = networkTaskForSendingDataParamsAppender;
    }

    public C24475tg(@NonNull RequestBodyEncrypter requestBodyEncrypter) {
        this(new AdvIdWithLimitedAppender(), new NetworkTaskForSendingDataParamsAppender(requestBodyEncrypter));
    }

    /* JADX INFO: renamed from: a */
    public static void m145838a(Uri.Builder builder, String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        builder.appendQueryParameter(str, str2);
    }

    /* JADX INFO: renamed from: a */
    public final void m145839a(long j3) {
        this.f165781d = j3;
    }

    @Override // io.appmetrica.analytics.networktasks.internal.IParamsAppender
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void appendParams(@NonNull Uri.Builder builder, @NonNull C23446Eg c23446Eg) {
        builder.path("report");
        this.f165779b.appendEncryptedData(builder);
        C24284m7 c24284m7 = this.f165780c;
        if (c24284m7 != null) {
            builder.appendQueryParameter(CommonUrlParts.DEVICE_ID, StringUtils.ifIsEmptyToDef(c24284m7.f165301a, c23446Eg.getDeviceId()));
            builder.appendQueryParameter(CommonUrlParts.UUID, StringUtils.ifIsEmptyToDef(this.f165780c.f165302b, c23446Eg.getUuid()));
            m145838a(builder, CommonUrlParts.ANALYTICS_SDK_VERSION_NAME, this.f165780c.f165303c);
            builder.appendQueryParameter(CommonUrlParts.APP_VERSION, StringUtils.ifIsEmptyToDef(this.f165780c.f165306f, c23446Eg.getAppVersion()));
            builder.appendQueryParameter(CommonUrlParts.APP_VERSION_CODE, StringUtils.ifIsEmptyToDef(this.f165780c.f165308h, c23446Eg.getAppBuildNumber()));
            builder.appendQueryParameter(CommonUrlParts.OS_VERSION, StringUtils.ifIsEmptyToDef(this.f165780c.f165309i, c23446Eg.getOsVersion()));
            m145838a(builder, CommonUrlParts.OS_API_LEVEL, this.f165780c.f165310j);
            m145838a(builder, CommonUrlParts.ANALYTICS_SDK_BUILD_NUMBER, this.f165780c.f165304d);
            m145838a(builder, CommonUrlParts.ANALYTICS_SDK_BUILD_TYPE, this.f165780c.f165305e);
            m145838a(builder, "app_debuggable", this.f165780c.f165307g);
            builder.appendQueryParameter(CommonUrlParts.LOCALE, StringUtils.ifIsEmptyToDef(this.f165780c.f165311k, c23446Eg.getLocale()));
            builder.appendQueryParameter(CommonUrlParts.ROOT_STATUS, StringUtils.ifIsEmptyToDef(this.f165780c.f165312l, c23446Eg.getDeviceRootStatus()));
            builder.appendQueryParameter(CommonUrlParts.APP_FRAMEWORK, StringUtils.ifIsEmptyToDef(this.f165780c.f165313m, c23446Eg.getAppFramework()));
            m145838a(builder, "attribution_id", this.f165780c.f165314n);
        }
        builder.appendQueryParameter("api_key_128", c23446Eg.f163187n);
        builder.appendQueryParameter("app_id", c23446Eg.getPackageName());
        builder.appendQueryParameter(CommonUrlParts.APP_PLATFORM, c23446Eg.getAppPlatform());
        builder.appendQueryParameter("model", c23446Eg.getModel());
        builder.appendQueryParameter(CommonUrlParts.MANUFACTURER, c23446Eg.getManufacturer());
        builder.appendQueryParameter(CommonUrlParts.SCREEN_WIDTH, String.valueOf(c23446Eg.getScreenWidth()));
        builder.appendQueryParameter(CommonUrlParts.SCREEN_HEIGHT, String.valueOf(c23446Eg.getScreenHeight()));
        builder.appendQueryParameter(CommonUrlParts.SCREEN_DPI, String.valueOf(c23446Eg.getScreenDpi()));
        builder.appendQueryParameter(CommonUrlParts.SCALE_FACTOR, String.valueOf(c23446Eg.getScaleFactor()));
        builder.appendQueryParameter(CommonUrlParts.DEVICE_TYPE, c23446Eg.getDeviceType());
        m145838a(builder, "clids_set", (String) WrapUtils.getOrDefault(c23446Eg.f163190q, ""));
        builder.appendQueryParameter(CommonUrlParts.APP_SET_ID, c23446Eg.getAppSetId());
        builder.appendQueryParameter(CommonUrlParts.APP_SET_ID_SCOPE, c23446Eg.getAppSetIdScope());
        this.f165778a.appendParams(builder, c23446Eg.getAdvertisingIdsHolder());
        builder.appendQueryParameter(CommonUrlParts.REQUEST_ID, String.valueOf(this.f165781d));
    }

    /* JADX INFO: renamed from: a */
    public final void m145841a(@NonNull C24284m7 c24284m7) {
        this.f165780c = c24284m7;
    }
}
