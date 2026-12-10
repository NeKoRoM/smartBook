package io.appmetrica.analytics.impl;

import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.json.C14207w8;
import io.appmetrica.analytics.coreapi.internal.control.DataSendingRestrictionController;
import io.appmetrica.analytics.coreapi.internal.identifiers.AdTrackingInfoResult;
import io.appmetrica.analytics.coreapi.internal.identifiers.AdvertisingIdsHolder;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import io.appmetrica.analytics.networktasks.internal.IParamsAppender;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Yk */
/* JADX INFO: loaded from: classes2.dex */
public final class C23929Yk implements IParamsAppender {

    /* JADX INFO: renamed from: a */
    public final C23368Bd f164228a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC23777Sc f164229b;

    public C23929Yk(@NonNull C23368Bd c23368Bd, @NonNull InterfaceC23777Sc interfaceC23777Sc) {
        this.f164228a = c23368Bd;
        this.f164229b = interfaceC23777Sc;
    }

    /* JADX INFO: renamed from: a */
    public final void m144797a(@NonNull Uri.Builder builder, @NonNull DataSendingRestrictionController dataSendingRestrictionController, @NonNull C24032cl c24032cl) {
        AdvertisingIdsHolder advertisingIdsHolder = c24032cl.getAdvertisingIdsHolder();
        if (advertisingIdsHolder == null || dataSendingRestrictionController.isRestrictedForReporter()) {
            builder.appendQueryParameter(this.f164228a.m143983a(CommonUrlParts.ADV_ID), "");
            builder.appendQueryParameter(this.f164228a.m143983a(CommonUrlParts.HUAWEI_OAID), "");
            builder.appendQueryParameter(this.f164228a.m143983a(CommonUrlParts.YANDEX_ADV_ID), "");
            return;
        }
        AdTrackingInfoResult google = advertisingIdsHolder.getGoogle();
        if (google.isValid()) {
            builder.appendQueryParameter(this.f164228a.m143983a(CommonUrlParts.ADV_ID), google.mAdTrackingInfo.advId);
        } else {
            builder.appendQueryParameter(this.f164228a.m143983a(CommonUrlParts.ADV_ID), "");
        }
        AdTrackingInfoResult huawei = advertisingIdsHolder.getHuawei();
        if (huawei.isValid()) {
            builder.appendQueryParameter(this.f164228a.m143983a(CommonUrlParts.HUAWEI_OAID), huawei.mAdTrackingInfo.advId);
        } else {
            builder.appendQueryParameter(this.f164228a.m143983a(CommonUrlParts.HUAWEI_OAID), "");
        }
        AdTrackingInfoResult yandex = advertisingIdsHolder.getYandex();
        if (yandex.isValid()) {
            builder.appendQueryParameter(this.f164228a.m143983a(CommonUrlParts.YANDEX_ADV_ID), yandex.mAdTrackingInfo.advId);
        } else {
            builder.appendQueryParameter(this.f164228a.m143983a(CommonUrlParts.YANDEX_ADV_ID), "");
        }
    }

    @Override // io.appmetrica.analytics.networktasks.internal.IParamsAppender
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void appendParams(@NonNull Uri.Builder builder, @NonNull C24032cl c24032cl) {
        String str;
        C23445Ef c23445Ef;
        builder.path("analytics/startup");
        builder.appendQueryParameter(this.f164228a.m143983a(CommonUrlParts.DEVICE_ID), c24032cl.getDeviceId());
        m144797a(builder, C24235ka.f165164C.m145375f(), c24032cl);
        builder.appendQueryParameter(this.f164228a.m143983a(CommonUrlParts.APP_SET_ID), c24032cl.getAppSetId());
        builder.appendQueryParameter(this.f164228a.m143983a(CommonUrlParts.APP_SET_ID_SCOPE), c24032cl.getAppSetIdScope());
        builder.appendQueryParameter(this.f164228a.m143983a(CommonUrlParts.APP_PLATFORM), c24032cl.getAppPlatform());
        builder.appendQueryParameter(this.f164228a.m143983a(CommonUrlParts.PROTOCOL_VERSION), c24032cl.getProtocolVersion());
        builder.appendQueryParameter(this.f164228a.m143983a(CommonUrlParts.ANALYTICS_SDK_VERSION_NAME), c24032cl.getAnalyticsSdkVersionName());
        builder.appendQueryParameter(this.f164228a.m143983a("model"), c24032cl.getModel());
        builder.appendQueryParameter(this.f164228a.m143983a(CommonUrlParts.MANUFACTURER), c24032cl.getManufacturer());
        builder.appendQueryParameter(this.f164228a.m143983a(CommonUrlParts.OS_VERSION), c24032cl.getOsVersion());
        builder.appendQueryParameter(this.f164228a.m143983a(CommonUrlParts.SCREEN_WIDTH), String.valueOf(c24032cl.getScreenWidth()));
        builder.appendQueryParameter(this.f164228a.m143983a(CommonUrlParts.SCREEN_HEIGHT), String.valueOf(c24032cl.getScreenHeight()));
        builder.appendQueryParameter(this.f164228a.m143983a(CommonUrlParts.SCREEN_DPI), String.valueOf(c24032cl.getScreenDpi()));
        builder.appendQueryParameter(this.f164228a.m143983a(CommonUrlParts.SCALE_FACTOR), String.valueOf(c24032cl.getScaleFactor()));
        builder.appendQueryParameter(this.f164228a.m143983a(CommonUrlParts.LOCALE), c24032cl.getLocale());
        builder.appendQueryParameter(this.f164228a.m143983a(CommonUrlParts.DEVICE_TYPE), c24032cl.getDeviceType());
        builder.appendQueryParameter(this.f164228a.m143983a("queries"), String.valueOf(1));
        builder.appendQueryParameter(this.f164228a.m143983a("query_hosts"), String.valueOf(2));
        String strM143983a = this.f164228a.m143983a("features");
        List<String> listMo143945g = ((C23349Aj) this.f164229b).mo143945g();
        String[] strArr = {this.f164228a.m143983a("permissions_collecting"), this.f164228a.m143983a("features_collecting"), this.f164228a.m143983a("google_aid"), this.f164228a.m143983a("huawei_oaid"), this.f164228a.m143983a("sim_info"), this.f164228a.m143983a("ssl_pinning")};
        ArrayList arrayList = new ArrayList(listMo143945g);
        arrayList.addAll(Arrays.asList(strArr));
        builder.appendQueryParameter(strM143983a, StringUtils.wrapFeatures((String[]) arrayList.toArray(new String[0])));
        builder.appendQueryParameter(this.f164228a.m143983a("app_id"), c24032cl.getPackageName());
        builder.appendQueryParameter(this.f164228a.m143983a("app_debuggable"), ((C23746R5) c24032cl).f163773a);
        if (c24032cl.f164554l) {
            String str2 = c24032cl.f164555m;
            if (!TextUtils.isEmpty(str2)) {
                builder.appendQueryParameter(this.f164228a.m143983a("country_init"), str2);
            }
        } else {
            builder.appendQueryParameter(this.f164228a.m143983a("detect_locale"), String.valueOf(1));
        }
        C23529I3 c23529i3 = c24032cl.f164551i;
        if (!AbstractC24168hn.m145267a(c23529i3.f163364a)) {
            builder.appendQueryParameter(this.f164228a.m143983a("distribution_customization"), String.valueOf(1));
            builder.appendQueryParameter(this.f164228a.m143983a("clids_set"), AbstractC23523Hl.m144225a(c23529i3.f163364a));
            int iOrdinal = c23529i3.f163365b.ordinal();
            if (iOrdinal == 1) {
                str = "api";
            } else if (iOrdinal != 2) {
                str = iOrdinal != 3 ? "" : "retail";
            } else {
                str = "satellite";
            }
            builder.appendQueryParameter(this.f164228a.m143983a("clids_set_source"), str);
            String str3 = c24032cl.f164548f;
            String str4 = c24032cl.f164549g;
            if (TextUtils.isEmpty(str3) && (c23445Ef = c24032cl.f164557o.f163060b) != null) {
                str3 = c23445Ef.f163173a;
                str4 = c23445Ef.f163176d.f163120a;
            }
            if (!TextUtils.isEmpty(str3)) {
                builder.appendQueryParameter(this.f164228a.m143983a("install_referrer"), str3);
                if (str4 == null) {
                    str4 = "null";
                }
                builder.appendQueryParameter(this.f164228a.m143983a("install_referrer_source"), str4);
            }
        }
        String uuid = c24032cl.getUuid();
        if (!TextUtils.isEmpty(uuid)) {
            builder.appendQueryParameter(this.f164228a.m143983a(CommonUrlParts.UUID), uuid);
        }
        builder.appendQueryParameter(this.f164228a.m143983a("time"), String.valueOf(1));
        builder.appendQueryParameter(this.f164228a.m143983a("stat_sending"), String.valueOf(1));
        builder.appendQueryParameter(this.f164228a.m143983a("retry_policy"), String.valueOf(1));
        builder.appendQueryParameter(this.f164228a.m143983a("cache_control"), String.valueOf(1));
        builder.appendQueryParameter(this.f164228a.m143983a("permissions_collecting"), String.valueOf(1));
        builder.appendQueryParameter(this.f164228a.m143983a("app_system_flag"), ((C23746R5) c24032cl).f163774b);
        builder.appendQueryParameter(this.f164228a.m143983a("auto_inapp_collecting"), String.valueOf(1));
        builder.appendQueryParameter(this.f164228a.m143983a(C14207w8.ATTRIBUTION), String.valueOf(1));
        builder.appendQueryParameter(this.f164228a.m143983a("startup_update"), String.valueOf(1));
        builder.appendQueryParameter(this.f164228a.m143983a("external_attribution"), String.valueOf(1));
        Map<String, Integer> mapMo143941c = ((C23349Aj) this.f164229b).mo143941c();
        for (String str5 : mapMo143941c.keySet()) {
            builder.appendQueryParameter(str5, String.valueOf(mapMo143941c.get(str5)));
        }
    }
}
