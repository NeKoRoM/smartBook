package com.yandex.metrica.impl.p356ob;

import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.json.C14207w8;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.rh */
/* JADX INFO: loaded from: classes2.dex */
public class C20972rh implements InterfaceC20864nh<C20783kh> {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final C20729ih f148576a;

    public C20972rh(@NonNull C20729ih c20729ih) {
        this.f148576a = c20729ih;
    }

    /* JADX INFO: renamed from: a */
    private void m132888a(@NonNull Uri.Builder builder, @NonNull C20533bc c20533bc, @NonNull String str) {
        if (c20533bc.m131858a()) {
            builder.appendQueryParameter(this.f148576a.m132277a(str), c20533bc.f147087a.f146999b);
        } else {
            builder.appendQueryParameter(this.f148576a.m132277a(str), "");
        }
    }

    /* JADX INFO: renamed from: a */
    public void m132889a(@NonNull Uri.Builder builder, @NonNull C20783kh c20783kh) {
        int i3;
        String str;
        C19985Fg c19985FgM131451a;
        builder.path("analytics/startup");
        builder.appendQueryParameter(this.f148576a.m132277a(CommonUrlParts.DEVICE_ID), c20783kh.m131963g());
        builder.appendQueryParameter(this.f148576a.m132277a("deviceid2"), c20783kh.m131964h());
        C20146M2 c20146m2M130925v = C20219P0.m130902i().m130925v();
        C20670gc c20670gcM131947a = c20783kh.m131947a();
        if (c20146m2M130925v.m130771c()) {
            builder.appendQueryParameter(this.f148576a.m132277a(CommonUrlParts.ADV_ID), "");
            builder.appendQueryParameter(this.f148576a.m132277a(CommonUrlParts.HUAWEI_OAID), "");
            builder.appendQueryParameter(this.f148576a.m132277a(CommonUrlParts.YANDEX_ADV_ID), "");
        } else {
            m132888a(builder, c20670gcM131947a.m132173a(), CommonUrlParts.ADV_ID);
            m132888a(builder, c20670gcM131947a.m132174b(), CommonUrlParts.HUAWEI_OAID);
            m132888a(builder, c20670gcM131947a.m132175c(), CommonUrlParts.YANDEX_ADV_ID);
        }
        builder.appendQueryParameter(this.f148576a.m132277a(CommonUrlParts.APP_SET_ID), c20783kh.m131958d());
        builder.appendQueryParameter(this.f148576a.m132277a(CommonUrlParts.APP_SET_ID_SCOPE), c20783kh.m131960e());
        builder.appendQueryParameter(this.f148576a.m132277a(CommonUrlParts.APP_PLATFORM), "android");
        builder.appendQueryParameter(this.f148576a.m132277a(CommonUrlParts.PROTOCOL_VERSION), "2");
        builder.appendQueryParameter(this.f148576a.m132277a(CommonUrlParts.ANALYTICS_SDK_VERSION_NAME), "5.0.0");
        builder.appendQueryParameter(this.f148576a.m132277a("model"), c20783kh.m131970n());
        builder.appendQueryParameter(this.f148576a.m132277a(CommonUrlParts.MANUFACTURER), c20783kh.m131969m());
        builder.appendQueryParameter(this.f148576a.m132277a(CommonUrlParts.OS_VERSION), c20783kh.m131972p());
        builder.appendQueryParameter(this.f148576a.m132277a(CommonUrlParts.SCREEN_WIDTH), String.valueOf(c20783kh.m131978v()));
        builder.appendQueryParameter(this.f148576a.m132277a(CommonUrlParts.SCREEN_HEIGHT), String.valueOf(c20783kh.m131977u()));
        builder.appendQueryParameter(this.f148576a.m132277a(CommonUrlParts.SCREEN_DPI), String.valueOf(c20783kh.m131976t()));
        builder.appendQueryParameter(this.f148576a.m132277a(CommonUrlParts.SCALE_FACTOR), String.valueOf(c20783kh.m131975s()));
        builder.appendQueryParameter(this.f148576a.m132277a(CommonUrlParts.LOCALE), c20783kh.m131968l());
        builder.appendQueryParameter(this.f148576a.m132277a(CommonUrlParts.DEVICE_TYPE), c20783kh.m131966j());
        builder.appendQueryParameter(this.f148576a.m132277a("queries"), String.valueOf(1));
        builder.appendQueryParameter(this.f148576a.m132277a("query_hosts"), String.valueOf(2));
        String strM132277a = this.f148576a.m132277a("features");
        String[] strArr = {this.f148576a.m132277a("easy_collecting"), this.f148576a.m132277a("egress"), this.f148576a.m132277a("package_info"), this.f148576a.m132277a("socket"), this.f148576a.m132277a("permissions_collecting"), this.f148576a.m132277a("features_collecting"), this.f148576a.m132277a("location_collecting"), this.f148576a.m132277a("wakeup"), this.f148576a.m132277a("lbs_collecting"), this.f148576a.m132277a("google_aid"), this.f148576a.m132277a("huawei_oaid"), this.f148576a.m132277a("throttling"), this.f148576a.m132277a("wifi_around"), this.f148576a.m132277a("wifi_connected"), this.f148576a.m132277a("cells_around"), this.f148576a.m132277a("sim_info"), this.f148576a.m132277a("sdk_list"), this.f148576a.m132277a("identity_light_collecting"), this.f148576a.m132277a("gpl_collecting"), this.f148576a.m132277a("ui_parsing"), this.f148576a.m132277a("ui_collecting_for_bridge"), this.f148576a.m132277a("ui_event_sending"), this.f148576a.m132277a("ui_raw_event_sending"), this.f148576a.m132277a("cell_additional_info"), this.f148576a.m132277a("cell_additional_info_connected_only"), this.f148576a.m132277a("ssl_pinning")};
        int i4 = C20196O2.f145794a;
        builder.appendQueryParameter(strM132277a, TextUtils.join(StringUtils.COMMA, strArr));
        builder.appendQueryParameter(this.f148576a.m132277a("socket"), String.valueOf(1));
        builder.appendQueryParameter(this.f148576a.m132277a("app_id"), c20783kh.m131973q());
        builder.appendQueryParameter(this.f148576a.m132277a("location_collecting"), String.valueOf(1));
        builder.appendQueryParameter(this.f148576a.m132277a("app_debuggable"), c20783kh.m132183A());
        builder.appendQueryParameter(this.f148576a.m132277a("sdk_list"), String.valueOf(1));
        builder.appendQueryParameter(this.f148576a.m132277a("wakeup"), String.valueOf(1));
        if (c20783kh.m132511M()) {
            String strM132503E = c20783kh.m132503E();
            if (!TextUtils.isEmpty(strM132503E)) {
                builder.appendQueryParameter(this.f148576a.m132277a("country_init"), strM132503E);
            }
            i3 = 1;
        } else {
            i3 = 1;
            builder.appendQueryParameter(this.f148576a.m132277a("detect_locale"), String.valueOf(1));
        }
        C20222P3.a aVarM132501C = c20783kh.m132501C();
        if (!C20345U2.m131424b(aVarM132501C.m130935b())) {
            builder.appendQueryParameter(this.f148576a.m132277a("distribution_customization"), String.valueOf(i3));
            builder.appendQueryParameter(this.f148576a.m132277a("clids_set"), C21166ym.m133494c(aVarM132501C.m130935b()));
            int iOrdinal = aVarM132501C.mo130228a().ordinal();
            if (iOrdinal == i3) {
                str = "api";
            } else if (iOrdinal != 2) {
                str = iOrdinal != 3 ? "" : "retail";
            } else {
                str = "satellite";
            }
            builder.appendQueryParameter(this.f148576a.m132277a("clids_set_source"), str);
            String strM132504F = c20783kh.m132504F();
            String strM132505G = c20783kh.m132505G();
            if (TextUtils.isEmpty(strM132504F) && (c19985FgM131451a = c20783kh.m132507I().m131451a()) != null) {
                strM132504F = c19985FgM131451a.f145174a;
                strM132505G = c19985FgM131451a.f145177d.f145182a;
            }
            if (!TextUtils.isEmpty(strM132504F)) {
                builder.appendQueryParameter(this.f148576a.m132277a("install_referrer"), strM132504F);
                if (strM132505G == null) {
                    strM132505G = "null";
                }
                builder.appendQueryParameter(this.f148576a.m132277a("install_referrer_source"), strM132505G);
            }
        }
        String strM131980x = c20783kh.m131980x();
        if (!TextUtils.isEmpty(strM131980x)) {
            builder.appendQueryParameter(this.f148576a.m132277a(CommonUrlParts.UUID), strM131980x);
        }
        builder.appendQueryParameter(this.f148576a.m132277a("time"), String.valueOf(1));
        builder.appendQueryParameter(this.f148576a.m132277a("requests"), String.valueOf(1));
        builder.appendQueryParameter(this.f148576a.m132277a("stat_sending"), String.valueOf(1));
        builder.appendQueryParameter(this.f148576a.m132277a("permissions"), String.valueOf(1));
        builder.appendQueryParameter(this.f148576a.m132277a("identity_light_collecting"), String.valueOf(1));
        builder.appendQueryParameter(this.f148576a.m132277a("ui_parsing"), String.valueOf(1));
        builder.appendQueryParameter(this.f148576a.m132277a("ui_collecting_for_bridge"), String.valueOf(1));
        builder.appendQueryParameter(this.f148576a.m132277a("ui_event_sending"), String.valueOf(1));
        builder.appendQueryParameter(this.f148576a.m132277a("ui_raw_event_sending"), String.valueOf(1));
        builder.appendQueryParameter(this.f148576a.m132277a("retry_policy"), String.valueOf(1));
        builder.appendQueryParameter(this.f148576a.m132277a("throttling"), String.valueOf(1));
        builder.appendQueryParameter(this.f148576a.m132277a("cache_control"), String.valueOf(1));
        builder.appendQueryParameter(this.f148576a.m132277a("mediascope_api_keys"), String.valueOf(1));
        builder.appendQueryParameter(this.f148576a.m132277a("diagnostics"), String.valueOf(1));
        builder.appendQueryParameter(this.f148576a.m132277a("permissions_collecting"), String.valueOf(1));
        builder.appendQueryParameter(this.f148576a.m132277a("app_system_flag"), c20783kh.m132184B());
        builder.appendQueryParameter(this.f148576a.m132277a("auto_inapp_collecting"), String.valueOf(1));
        builder.appendQueryParameter(this.f148576a.m132277a(C14207w8.ATTRIBUTION), String.valueOf(1));
        builder.appendQueryParameter(this.f148576a.m132277a("easy_collecting"), String.valueOf(1));
        builder.appendQueryParameter(this.f148576a.m132277a("egress"), String.valueOf(1));
        builder.appendQueryParameter(this.f148576a.m132277a("startup_update"), String.valueOf(1));
    }
}
