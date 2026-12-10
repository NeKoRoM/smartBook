package com.bykv.p040vk.openvk.preload.geckox.statistic;

import android.accounts.NetworkErrorException;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.bykv.p040vk.openvk.preload.geckox.C5598b;
import com.bykv.p040vk.openvk.preload.geckox.logger.GeckoLogger;
import com.bykv.p040vk.openvk.preload.geckox.model.Common;
import com.bykv.p040vk.openvk.preload.geckox.net.Response;
import com.bykv.p040vk.openvk.preload.geckox.p066a.C5596b;
import com.bykv.p040vk.openvk.preload.geckox.p070c.C5609b;
import com.bykv.p040vk.openvk.preload.geckox.statistic.model.C5655a;
import com.bykv.p040vk.openvk.preload.geckox.statistic.model.C5656b;
import com.bykv.p040vk.openvk.preload.geckox.statistic.model.StatisticModel;
import com.bykv.p040vk.openvk.preload.geckox.utils.C5657a;
import com.bykv.p040vk.openvk.preload.geckox.utils.C5664h;
import com.json.C12918ad;
import com.json.C14107tj;
import com.json.InterfaceC13347c3;
import com.mbridge.msdk.foundation.download.database.DownloadModel;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.bykv.vk.openvk.preload.geckox.statistic.c */
/* JADX INFO: loaded from: classes7.dex */
public final class C5654c {
    /* JADX INFO: renamed from: a */
    private static Integer m56097a(List<StatisticModel.PackageStatisticModel.DownloadFailRecords> list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        return Integer.valueOf(list.size());
    }

    /* JADX INFO: renamed from: a */
    private static JSONObject m56098a(StatisticModel.PackageStatisticModel packageStatisticModel, Common common) throws Exception {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("params_for_special", "gecko");
        jSONObject.put(TtmlNode.TAG_REGION, common.region);
        jSONObject.put("err_code", packageStatisticModel.errCode);
        jSONObject.put("err_msg", packageStatisticModel.errMsg);
        jSONObject.put("sdk_version", common.sdkVersion);
        jSONObject.put("access_key", packageStatisticModel.accessKey);
        jSONObject.put("stats_type", packageStatisticModel.statsType);
        jSONObject.put("device_id", common.deviceId);
        Long l2 = packageStatisticModel.patchId;
        jSONObject.put("patch_id", l2 == null ? 0L : l2.longValue());
        jSONObject.put("group_name", packageStatisticModel.groupName);
        jSONObject.put(C12918ad.f95495y, common.f62831os);
        jSONObject.put("app_version", common.appVersion);
        jSONObject.put("device_model", common.deviceModel);
        jSONObject.put("channel", packageStatisticModel.channel);
        Long l3 = packageStatisticModel.f62846id;
        jSONObject.put("id", l3 == null ? 0L : l3.longValue());
        jSONObject.put(CampaignEx.KEY_ACTIVITY_PATH_AND_NAME, common.f62830ac);
        Integer num = packageStatisticModel.downloadRetryTimes;
        jSONObject.put("download_retry_times", num == null ? 0 : num.intValue());
        String str = packageStatisticModel.downloadUrl;
        if (str == null) {
            str = "";
        }
        jSONObject.put(DownloadModel.DOWNLOAD_URL, str);
        jSONObject.put("download_duration", packageStatisticModel.downloadDuration);
        List<StatisticModel.PackageStatisticModel.DownloadFailRecords> list = packageStatisticModel.downloadFailRecords;
        jSONObject.put("download_fail_records", list != null ? list : "");
        jSONObject.put("log_id", packageStatisticModel.logId);
        Long l4 = packageStatisticModel.activeCheckDuration;
        jSONObject.put("active_check_duration", l4 == null ? 0L : l4.longValue());
        Long l5 = packageStatisticModel.applyDuration;
        jSONObject.put("apply_duration", l5 != null ? l5.longValue() : 0L);
        return jSONObject;
    }

    /* JADX INFO: renamed from: a */
    public static void m56099a(C5598b c5598b, C5652a c5652a) {
        List<StatisticModel.PackageStatisticModel> list;
        StatisticModel statisticModelM56103b = m56103b(c5598b, c5652a);
        if (statisticModelM56103b == null || (list = statisticModelM56103b.packages) == null) {
            return;
        }
        IStatisticMonitor iStatisticMonitor = c5598b.f62718c;
        if (iStatisticMonitor != null) {
            try {
                Iterator<StatisticModel.PackageStatisticModel> it = list.iterator();
                while (it.hasNext()) {
                    iStatisticMonitor.upload("geckosdk_update_stats", m56098a(it.next(), statisticModelM56103b.common));
                }
            } catch (Throwable th) {
                GeckoLogger.m56090w("gecko-debug-tag", "UploadStatistic.upload:", th);
            }
        }
        if (c5598b.f62730o) {
            try {
                String strM55954a = C5609b.m56051a().f62767a.m55954a(statisticModelM56103b);
                if (TextUtils.isEmpty(strM55954a)) {
                    return;
                }
                m56101a(c5598b, strM55954a);
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m56100a(C5598b c5598b, C5656b c5656b) {
        IStatisticMonitor iStatisticMonitor = c5598b.f62718c;
        if (iStatisticMonitor != null) {
            try {
                iStatisticMonitor.upload("geckosdk_query_pkgs", m56105b(c5598b, c5656b));
            } catch (Throwable th) {
                GeckoLogger.m56090w("gecko-debug-tag", "UploadStatistic.upload:", th);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m56101a(final C5598b c5598b, final String str) {
        final String str2 = "https://" + c5598b.f62726k + "/gecko/server/packages/stats";
        C5598b.m56019a().execute(new Runnable() { // from class: com.bykv.vk.openvk.preload.geckox.statistic.c.1
            @Override // java.lang.Runnable
            public final void run() {
                for (int i3 = 0; i3 < 3; i3++) {
                    try {
                        Response responseDoPost = c5598b.f62719d.doPost(str2, str);
                        if (responseDoPost.code != 200) {
                            throw new NetworkErrorException("net work get failed, code: " + responseDoPost.code + ", url:" + str2);
                        }
                        if (new JSONObject(responseDoPost.body).getInt("status") == 0) {
                            return;
                        }
                    } catch (Exception e3) {
                        GeckoLogger.m56090w("gecko-debug-tag", "upload statistic:", e3);
                    }
                }
            }
        });
    }

    /* JADX INFO: renamed from: a */
    private static void m56102a(C5655a c5655a, List<StatisticModel.PackageStatisticModel> list) {
        if (!c5655a.f62848B || !c5655a.f62849C) {
            StatisticModel.PackageStatisticModel packageStatisticModel = new StatisticModel.PackageStatisticModel();
            list.add(packageStatisticModel);
            packageStatisticModel.statsType = 1;
            packageStatisticModel.accessKey = c5655a.f62853a;
            packageStatisticModel.groupName = c5655a.f62854b;
            packageStatisticModel.channel = c5655a.f62855c;
            packageStatisticModel.f62845ac = c5655a.f62868p;
            packageStatisticModel.f62846id = c5655a.f62870r;
            packageStatisticModel.downloadRetryTimes = m56097a(c5655a.f62875w);
            packageStatisticModel.downloadUrl = c5655a.f62874v;
            packageStatisticModel.downloadFailRecords = m56104b(c5655a.f62875w);
            if (c5655a.f62848B) {
                if (c5655a.f62849C) {
                    return;
                }
                packageStatisticModel.errCode = "450";
                packageStatisticModel.errMsg = c5655a.f62851E;
                return;
            }
            packageStatisticModel.errCode = "300";
            List<StatisticModel.PackageStatisticModel.DownloadFailRecords> list2 = c5655a.f62875w;
            if (list2 == null || list2.isEmpty()) {
                return;
            }
            packageStatisticModel.errMsg = c5655a.f62875w.get(0).reason;
            return;
        }
        StatisticModel.PackageStatisticModel packageStatisticModel2 = new StatisticModel.PackageStatisticModel();
        list.add(packageStatisticModel2);
        packageStatisticModel2.statsType = 0;
        packageStatisticModel2.accessKey = c5655a.f62853a;
        packageStatisticModel2.groupName = c5655a.f62854b;
        packageStatisticModel2.channel = c5655a.f62855c;
        packageStatisticModel2.f62845ac = c5655a.f62868p;
        packageStatisticModel2.f62846id = c5655a.f62870r;
        packageStatisticModel2.downloadRetryTimes = m56097a(c5655a.f62875w);
        packageStatisticModel2.downloadUrl = c5655a.f62874v;
        packageStatisticModel2.downloadFailRecords = m56104b(c5655a.f62875w);
        packageStatisticModel2.downloadDuration = Long.valueOf(c5655a.f62877y - c5655a.f62876x);
        if (c5655a.f62850D) {
            StatisticModel.PackageStatisticModel packageStatisticModel3 = new StatisticModel.PackageStatisticModel();
            list.add(packageStatisticModel3);
            packageStatisticModel3.accessKey = c5655a.f62853a;
            packageStatisticModel3.groupName = c5655a.f62854b;
            packageStatisticModel3.statsType = 2;
            packageStatisticModel3.f62846id = c5655a.f62870r;
            packageStatisticModel3.channel = c5655a.f62855c;
            packageStatisticModel3.activeCheckDuration = Long.valueOf(c5655a.f62878z - c5655a.f62877y);
            packageStatisticModel3.applyDuration = Long.valueOf(c5655a.f62847A - c5655a.f62878z);
            return;
        }
        StatisticModel.PackageStatisticModel packageStatisticModel4 = new StatisticModel.PackageStatisticModel();
        list.add(packageStatisticModel4);
        packageStatisticModel4.statsType = 3;
        packageStatisticModel4.accessKey = c5655a.f62853a;
        packageStatisticModel4.groupName = c5655a.f62854b;
        packageStatisticModel4.errCode = "500";
        packageStatisticModel4.f62846id = c5655a.f62870r;
        packageStatisticModel4.channel = c5655a.f62855c;
        packageStatisticModel4.errMsg = c5655a.f62852F;
    }

    /* JADX INFO: renamed from: b */
    private static StatisticModel m56103b(C5598b c5598b, C5652a c5652a) {
        ArrayList arrayList = new ArrayList();
        for (C5655a c5655a : c5652a.m56093a()) {
            if (c5655a.f62856d != null || c5655a.f62858f != 0) {
                if (c5655a.f62860h && c5655a.f62861i) {
                    StatisticModel.PackageStatisticModel packageStatisticModel = new StatisticModel.PackageStatisticModel();
                    arrayList.add(packageStatisticModel);
                    packageStatisticModel.statsType = 100;
                    packageStatisticModel.groupName = c5655a.f62854b;
                    packageStatisticModel.accessKey = c5655a.f62853a;
                    packageStatisticModel.channel = c5655a.f62855c;
                    packageStatisticModel.f62845ac = c5655a.f62868p;
                    packageStatisticModel.f62846id = c5655a.f62870r;
                    packageStatisticModel.patchId = c5655a.f62869q;
                    packageStatisticModel.downloadRetryTimes = m56097a(c5655a.f62857e);
                    packageStatisticModel.downloadUrl = c5655a.f62856d;
                    packageStatisticModel.downloadFailRecords = m56104b(c5655a.f62857e);
                    packageStatisticModel.downloadDuration = Long.valueOf(c5655a.f62859g - c5655a.f62858f);
                    if (!c5655a.f62862j) {
                        StatisticModel.PackageStatisticModel packageStatisticModel2 = new StatisticModel.PackageStatisticModel();
                        arrayList.add(packageStatisticModel2);
                        packageStatisticModel2.statsType = 100;
                        packageStatisticModel2.channel = c5655a.f62855c;
                        packageStatisticModel2.errCode = "403";
                        packageStatisticModel2.errMsg = c5655a.f62872t;
                        packageStatisticModel2.f62845ac = c5655a.f62868p;
                        packageStatisticModel2.patchId = c5655a.f62869q;
                        packageStatisticModel2.f62846id = c5655a.f62870r;
                        packageStatisticModel2.downloadRetryTimes = m56097a(c5655a.f62857e);
                        packageStatisticModel2.downloadUrl = c5655a.f62856d;
                        packageStatisticModel2.downloadFailRecords = m56104b(c5655a.f62857e);
                    } else if (c5655a.f62863k) {
                        StatisticModel.PackageStatisticModel packageStatisticModel3 = new StatisticModel.PackageStatisticModel();
                        arrayList.add(packageStatisticModel3);
                        packageStatisticModel3.accessKey = c5655a.f62853a;
                        packageStatisticModel3.groupName = c5655a.f62854b;
                        packageStatisticModel3.statsType = 102;
                        packageStatisticModel3.patchId = c5655a.f62869q;
                        packageStatisticModel3.f62846id = c5655a.f62870r;
                        packageStatisticModel3.channel = c5655a.f62855c;
                        packageStatisticModel3.activeCheckDuration = Long.valueOf(c5655a.f62866n - c5655a.f62859g);
                        packageStatisticModel3.applyDuration = Long.valueOf(c5655a.f62867o - c5655a.f62866n);
                    } else {
                        StatisticModel.PackageStatisticModel packageStatisticModel4 = new StatisticModel.PackageStatisticModel();
                        arrayList.add(packageStatisticModel4);
                        packageStatisticModel4.accessKey = c5655a.f62853a;
                        packageStatisticModel4.groupName = c5655a.f62854b;
                        packageStatisticModel4.statsType = Integer.valueOf(InterfaceC13347c3.d.b.INSTANCE_AUCTION_RESPONSE_SUCCESS);
                        packageStatisticModel4.errCode = "501";
                        packageStatisticModel4.channel = c5655a.f62855c;
                        packageStatisticModel4.patchId = c5655a.f62869q;
                        packageStatisticModel4.f62846id = c5655a.f62870r;
                        packageStatisticModel4.errMsg = c5655a.f62873u;
                        m56102a(c5655a, arrayList);
                    }
                } else {
                    StatisticModel.PackageStatisticModel packageStatisticModel5 = new StatisticModel.PackageStatisticModel();
                    arrayList.add(packageStatisticModel5);
                    packageStatisticModel5.statsType = 101;
                    packageStatisticModel5.accessKey = c5655a.f62853a;
                    packageStatisticModel5.groupName = c5655a.f62854b;
                    packageStatisticModel5.channel = c5655a.f62855c;
                    packageStatisticModel5.f62845ac = c5655a.f62868p;
                    packageStatisticModel5.patchId = c5655a.f62869q;
                    packageStatisticModel5.f62846id = c5655a.f62870r;
                    packageStatisticModel5.downloadRetryTimes = m56097a(c5655a.f62857e);
                    packageStatisticModel5.downloadUrl = c5655a.f62856d;
                    packageStatisticModel5.downloadFailRecords = m56104b(c5655a.f62857e);
                    if (!c5655a.f62860h) {
                        packageStatisticModel5.errCode = "301";
                        List<StatisticModel.PackageStatisticModel.DownloadFailRecords> list = c5655a.f62857e;
                        if (list != null && !list.isEmpty()) {
                            packageStatisticModel5.errMsg = c5655a.f62857e.get(0).reason;
                        }
                    } else if (!c5655a.f62861i) {
                        packageStatisticModel5.errCode = "402";
                        packageStatisticModel5.errMsg = c5655a.f62871s;
                    }
                    m56102a(c5655a, arrayList);
                }
            }
            m56102a(c5655a, arrayList);
        }
        Context context = c5598b.f62716a;
        arrayList.addAll(C5596b.m56011a(context).m56012a());
        if (arrayList.isEmpty()) {
            return null;
        }
        Common common = new Common(c5598b.f62723h.longValue(), c5598b.f62724i, c5598b.f62725j, C5657a.m56117b(context), C5664h.m56130a(context), c5598b.f62728m, c5598b.f62727l);
        StatisticModel statisticModel = new StatisticModel();
        statisticModel.common = common;
        statisticModel.packages = arrayList;
        String string = UUID.randomUUID().toString();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((StatisticModel.PackageStatisticModel) it.next()).logId = string;
        }
        return statisticModel;
    }

    /* JADX INFO: renamed from: b */
    private static List<StatisticModel.PackageStatisticModel.DownloadFailRecords> m56104b(List<StatisticModel.PackageStatisticModel.DownloadFailRecords> list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        return list;
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m56105b(C5598b c5598b, C5656b c5656b) throws Exception {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("params_for_special", "gecko");
        jSONObject.put("device_id", c5598b.f62725j);
        jSONObject.put(C12918ad.f95495y, 0);
        jSONObject.put("app_version", c5598b.f62724i);
        jSONObject.put("api_version", "v3");
        jSONObject.put(C14107tj.SESSION_HISTORY_KEY_AD_ID, c5598b.f62723h.longValue());
        jSONObject.put("x_tt_logid", c5656b.f62883e);
        jSONObject.put("http_status", c5656b.f62885g);
        jSONObject.put("err_msg", c5656b.f62882d);
        if (TextUtils.isEmpty(c5656b.f62883e)) {
            jSONObject.put("deployments_info", c5656b.f62880b);
            jSONObject.put("local_info", c5656b.f62879a);
            jSONObject.put("custom_info", c5656b.f62881c);
        } else {
            jSONObject.put("deployments_info", "");
            jSONObject.put("local_info", "");
            jSONObject.put("custom_info", "");
        }
        StringBuilder sb = new StringBuilder();
        sb.append(Build.VERSION.SDK_INT);
        jSONObject.put(CommonUrlParts.OS_VERSION, sb.toString());
        jSONObject.put("device_platform", "android");
        jSONObject.put("device_model", Build.MODEL);
        jSONObject.put(CampaignEx.KEY_ACTIVITY_PATH_AND_NAME, c5656b.f62884f);
        return jSONObject;
    }
}
