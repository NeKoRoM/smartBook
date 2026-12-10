package com.bykv.p040vk.openvk.preload.geckox.p066a;

import android.accounts.NetworkErrorException;
import android.content.Context;
import android.os.SystemClock;
import com.bykv.p040vk.openvk.preload.geckox.C5598b;
import com.bykv.p040vk.openvk.preload.geckox.logger.GeckoLogger;
import com.bykv.p040vk.openvk.preload.geckox.model.Common;
import com.bykv.p040vk.openvk.preload.geckox.model.ComponentModel;
import com.bykv.p040vk.openvk.preload.geckox.net.Response;
import com.bykv.p040vk.openvk.preload.geckox.p070c.C5609b;
import com.bykv.p040vk.openvk.preload.geckox.p078e.AbstractC5637a;
import com.bykv.p040vk.openvk.preload.geckox.statistic.model.StatisticModel;
import com.bykv.p040vk.openvk.preload.geckox.utils.C5657a;
import com.bykv.p040vk.openvk.preload.geckox.utils.C5659c;
import com.bykv.p040vk.openvk.preload.geckox.utils.C5664h;
import com.bykv.p040vk.openvk.preload.geckox.utils.C5666j;
import com.bykv.p040vk.openvk.preload.geckox.utils.ExecutorC5661e;
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.logger.IronSourceError;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.bykv.vk.openvk.preload.geckox.a.a */
/* JADX INFO: loaded from: classes7.dex */
public final class C5589a {

    /* JADX INFO: renamed from: com.bykv.vk.openvk.preload.geckox.a.a$a */
    /* JADX INFO: loaded from: classes13.dex */
    static class a {

        /* JADX INFO: renamed from: a */
        String f62694a;

        /* JADX INFO: renamed from: b */
        String f62695b;

        /* JADX INFO: renamed from: c */
        int f62696c;

        /* JADX INFO: renamed from: d */
        long f62697d;

        /* JADX INFO: renamed from: e */
        File f62698e;

        a(String str, String str2, int i3, long j3, File file) {
            this.f62694a = str;
            this.f62695b = str2;
            this.f62696c = i3;
            this.f62697d = j3;
            this.f62698e = file;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m56007a(final Context context, Map<String, ComponentModel.C5651b> map, File file, final AbstractC5637a abstractC5637a) {
        final ArrayList arrayList;
        ComponentModel.C5651b value;
        List<ComponentModel.C5650a> list;
        Iterator<Map.Entry<String, ComponentModel.C5651b>> it;
        Iterator<ComponentModel.C5650a> it2;
        File file2;
        List<Long> listM56133b;
        File file3;
        List<Long> listM56133b2;
        if (map == null || map.isEmpty()) {
            return;
        }
        try {
            arrayList = new ArrayList();
            Iterator<Map.Entry<String, ComponentModel.C5651b>> it3 = map.entrySet().iterator();
            while (it3.hasNext()) {
                Map.Entry<String, ComponentModel.C5651b> next = it3.next();
                String key = next.getKey();
                File file4 = new File(file, key);
                if (file4.isDirectory() && (value = next.getValue()) != null && (list = value.f62835a) != null && !list.isEmpty()) {
                    List<ComponentModel.C5650a> list2 = value.f62835a;
                    HashSet hashSet = new HashSet();
                    Iterator<ComponentModel.C5650a> it4 = list2.iterator();
                    while (it4.hasNext()) {
                        ComponentModel.C5650a next2 = it4.next();
                        String str = next2.f62832a;
                        if (!hashSet.contains(str)) {
                            hashSet.add(str);
                            int i3 = next2.f62833b;
                            List<Long> list3 = next2.f62834c;
                            File file5 = new File(file4, str);
                            String str2 = "--pending-delete";
                            if (i3 != 1) {
                                if (i3 != 2) {
                                    if (i3 == 3) {
                                        File file6 = new File(file4, str);
                                        File file7 = new File(file4, str + "--pending-delete");
                                        file6.renameTo(file7);
                                        arrayList.add(new a(key, str, i3, 0L, file7));
                                    }
                                } else if (list3 != null && (listM56133b2 = C5666j.m56133b(file5)) != null && !listM56133b2.isEmpty()) {
                                    for (Long l2 : listM56133b2) {
                                        if (list3.get(0).longValue() > l2.longValue()) {
                                            File file8 = new File(file5, l2 + str2);
                                            new File(file5, String.valueOf(l2)).renameTo(file8);
                                            arrayList.add(new a(key, str, i3, l2.longValue(), file8));
                                        }
                                        it3 = it3;
                                        str2 = str2;
                                        list3 = list3;
                                        file4 = file4;
                                        file5 = file5;
                                        it4 = it4;
                                    }
                                }
                                it = it3;
                                it2 = it4;
                                file2 = file4;
                            } else {
                                it = it3;
                                it2 = it4;
                                File file9 = file5;
                                file2 = file4;
                                if (list3 != null && (listM56133b = C5666j.m56133b(file9)) != null && !listM56133b.isEmpty()) {
                                    Iterator<Long> it5 = listM56133b.iterator();
                                    while (it5.hasNext()) {
                                        Long next3 = it5.next();
                                        if (list3.contains(next3)) {
                                            File file10 = file9;
                                            File file11 = new File(file10, next3 + "--pending-delete");
                                            new File(file10, String.valueOf(next3)).renameTo(file11);
                                            file3 = file10;
                                            arrayList.add(new a(key, str, i3, next3.longValue(), file11));
                                        } else {
                                            file3 = file9;
                                        }
                                        it5 = it5;
                                        file9 = file3;
                                    }
                                }
                            }
                            it3 = it;
                            file4 = file2;
                            it4 = it2;
                        }
                    }
                }
            }
        } catch (Exception e3) {
            e3.printStackTrace();
            arrayList = null;
        }
        if (arrayList == null) {
            return;
        }
        ExecutorC5661e.m56127a().execute(new Runnable() { // from class: com.bykv.vk.openvk.preload.geckox.a.a.1
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    Context context2 = context;
                    List<a> list4 = arrayList;
                    if (list4 != null && !list4.isEmpty()) {
                        for (a aVar : list4) {
                            File file12 = aVar.f62698e;
                            long jUptimeMillis = SystemClock.uptimeMillis();
                            boolean zM56122a = C5659c.m56122a(file12);
                            long jUptimeMillis2 = SystemClock.uptimeMillis();
                            if (zM56122a) {
                                C5596b.m56011a(context2).m56013a(aVar.f62694a, aVar.f62695b, aVar.f62696c, 200, aVar.f62697d, 0, null, jUptimeMillis2 - jUptimeMillis);
                            } else {
                                C5596b.m56011a(context2).m56013a(aVar.f62694a, aVar.f62695b, aVar.f62696c, InterfaceC13347c3.c.b.INSTANCE_LOAD, aVar.f62697d, IronSourceError.ERROR_BN_LOAD_AFTER_LONG_INITIATION, "delete failed", jUptimeMillis2 - jUptimeMillis);
                            }
                        }
                    }
                } catch (Exception e4) {
                    GeckoLogger.m56090w("clean-channel", "", e4);
                }
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public static void m56008a(C5598b c5598b) {
        if (c5598b.f62730o) {
            Common common = new Common(c5598b.f62723h.longValue(), c5598b.f62724i, c5598b.f62725j, C5657a.m56117b(c5598b.f62716a), C5664h.m56130a(c5598b.f62716a), c5598b.f62728m, c5598b.f62727l);
            StatisticModel statisticModel = new StatisticModel();
            statisticModel.common = common;
            statisticModel.packages.addAll(C5596b.m56011a(c5598b.f62716a).m56012a());
            if (statisticModel.packages.isEmpty()) {
                return;
            }
            String str = "https://" + c5598b.f62726k + "/gecko/server/packages/stats";
            try {
                Response responseDoPost = c5598b.f62719d.doPost(str, C5609b.m56051a().f62767a.m55954a(statisticModel));
                if (responseDoPost.code == 200) {
                    if (new JSONObject(responseDoPost.body).getInt("status") != 0) {
                        throw new RuntimeException("upload failed");
                    }
                } else {
                    throw new NetworkErrorException("net work get failed, code: " + responseDoPost.code + ", url:" + str);
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }
}
