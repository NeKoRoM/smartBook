package com.mbridge.msdk.foundation.same;

import android.text.TextUtils;
import com.iab.omid.library.mmadbridge.ScriptInjector;
import com.kursx.smartbook.p211db.model.Word;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadRequest;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.net.p265e.C16431d;
import com.mbridge.msdk.foundation.tools.C16487ad;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.foundation.tools.C16491ah;
import com.mbridge.msdk.foundation.tools.C16494ak;
import com.mbridge.msdk.p226a.C16160b;
import java.io.File;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: renamed from: com.mbridge.msdk.foundation.same.d */
/* JADX INFO: loaded from: classes9.dex */
public final class C16410d {

    /* JADX INFO: renamed from: a */
    private static final List<String> f123169a = new LinkedList();

    /* JADX INFO: renamed from: a */
    public static int m112537a(CampaignEx campaignEx, String str) {
        if (campaignEx == null) {
            return -1;
        }
        try {
            return !TextUtils.isEmpty(campaignEx.getMof_template_url()) ? C16494ak.m113044b(campaignEx.getMof_template_url()) : C16494ak.m113044b(str);
        } catch (Exception e3) {
            C16489af.m112967b("SameTools", e3.getMessage());
            return -1;
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m112538a(DownloadRequest<?> downloadRequest) {
        if (downloadRequest == null) {
            return "un_known";
        }
        String str = downloadRequest.get("download_scene", "");
        return TextUtils.isEmpty(str) ? "un_known" : str;
    }

    /* JADX INFO: renamed from: a */
    public static String m112539a(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            String[] strArrSplit = str.split(Word.TAGS_SPLITTER);
            return strArrSplit.length > 0 ? strArrSplit[0].trim() : str.trim();
        } catch (Exception unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m112540a(String str, File file) {
        if (file == null || !file.exists()) {
            return;
        }
        try {
            try {
                List<String> list = f123169a;
                if (list.contains(str)) {
                    try {
                        list.add(str);
                        System.gc();
                        Runtime.getRuntime().gc();
                        return;
                    } catch (Throwable unused) {
                        return;
                    }
                }
                C16487ad.m112950a(C16160b.m111225c(ScriptInjector.injectScriptContentIntoHtml(MBridgeConstans.OMID_JS_SERVICE_CONTENT, C16487ad.m112951b(file))).getBytes(), file);
                list.add(str);
                System.gc();
            } catch (Throwable th) {
                try {
                    C16489af.m112967b("SameTools", th.getMessage());
                    f123169a.add(str);
                    System.gc();
                } catch (Throwable th2) {
                    try {
                        f123169a.add(str);
                        System.gc();
                        Runtime.getRuntime().gc();
                    } catch (Throwable unused2) {
                    }
                    throw th2;
                }
            }
            Runtime.getRuntime().gc();
        } catch (Throwable unused3) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m112541a(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || TextUtils.equals(str2, C16431d.m112589f().f123270c) || TextUtils.equals(str2, C16431d.m112589f().f123241F)) {
            return false;
        }
        return (TextUtils.equals(str, "download_video") || TextUtils.equals(str, "download_image") || TextUtils.equals(str, "download_template") || TextUtils.equals(str, "") || TextUtils.equals(str, "download_other") || TextUtils.equals(str, "download_html") || TextUtils.equals(str, "applets_model") || TextUtils.equals(str, "campaign") || TextUtils.equals(str, "bid_request") || TextUtils.equals(str, "more_offer") || TextUtils.equals(str, "mraid_js") || TextUtils.equals(str, "om_sdk") || TextUtils.equals(str, "roas") || TextUtils.equals(str, "web_env_check_js") || TextUtils.equals(str, "setting")) && C16491ah.m112977a().m112988a("request_track", true);
    }
}
