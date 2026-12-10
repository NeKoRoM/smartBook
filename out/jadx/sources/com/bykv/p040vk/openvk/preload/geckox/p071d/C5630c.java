package com.bykv.p040vk.openvk.preload.geckox.p071d;

import android.accounts.NetworkErrorException;
import android.content.Context;
import android.text.TextUtils;
import android.util.Pair;
import com.bykv.p040vk.openvk.preload.geckox.C5598b;
import com.bykv.p040vk.openvk.preload.geckox.logger.GeckoLogger;
import com.bykv.p040vk.openvk.preload.geckox.model.CheckRequestBodyModel;
import com.bykv.p040vk.openvk.preload.geckox.model.Common;
import com.bykv.p040vk.openvk.preload.geckox.model.ComponentModel;
import com.bykv.p040vk.openvk.preload.geckox.model.UpdatePackage;
import com.bykv.p040vk.openvk.preload.geckox.net.Response;
import com.bykv.p040vk.openvk.preload.geckox.p066a.C5589a;
import com.bykv.p040vk.openvk.preload.geckox.p066a.C5597c;
import com.bykv.p040vk.openvk.preload.geckox.p070c.C5609b;
import com.bykv.p040vk.openvk.preload.geckox.p078e.AbstractC5637a;
import com.bykv.p040vk.openvk.preload.geckox.p081g.C5644a;
import com.bykv.p040vk.openvk.preload.geckox.statistic.C5654c;
import com.bykv.p040vk.openvk.preload.geckox.statistic.model.C5656b;
import com.bykv.p040vk.openvk.preload.geckox.utils.C5657a;
import com.bykv.p040vk.openvk.preload.geckox.utils.C5659c;
import com.bykv.p040vk.openvk.preload.geckox.utils.C5664h;
import com.bykv.p040vk.openvk.preload.geckox.utils.ExecutorC5661e;
import com.bykv.p040vk.openvk.preload.p054a.C5552f;
import com.bykv.p040vk.openvk.preload.p054a.p060c.C5545a;
import com.bykv.p040vk.openvk.preload.p054a.p061d.C5547a;
import com.bykv.p040vk.openvk.preload.p062b.AbstractC5574d;
import com.bykv.p040vk.openvk.preload.p062b.InterfaceC5570b;
import java.io.File;
import java.io.FileFilter;
import java.io.StringReader;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.bykv.vk.openvk.preload.geckox.d.c */
/* JADX INFO: loaded from: classes9.dex */
public class C5630c extends AbstractC5574d<Map<String, List<Pair<String, Long>>>, List<UpdatePackage>> {

    /* JADX INFO: renamed from: g */
    private C5598b f62778g;

    /* JADX INFO: renamed from: h */
    private Map<String, Map<String, Object>> f62779h;

    /* JADX INFO: renamed from: i */
    private Map<String, List<CheckRequestBodyModel.TargetChannel>> f62780i;

    /* JADX INFO: renamed from: j */
    private AbstractC5637a f62781j;

    /* JADX INFO: renamed from: k */
    private String f62782k;

    /* JADX INFO: renamed from: l */
    private C5656b f62783l = new C5656b();

    /* JADX INFO: renamed from: com.bykv.vk.openvk.preload.geckox.d.c$a */
    /* JADX INFO: loaded from: classes10.dex */
    public static class a extends RuntimeException {
        a(String str) {
            super(str);
        }
    }

    /* JADX INFO: renamed from: com.bykv.vk.openvk.preload.geckox.d.c$b */
    /* JADX INFO: loaded from: classes10.dex */
    public static class b extends RuntimeException {
        b(String str, Throwable th) {
            super(str, th);
        }
    }

    /* JADX INFO: renamed from: com.bykv.vk.openvk.preload.geckox.d.c$c */
    /* JADX INFO: loaded from: classes8.dex */
    public static class c extends RuntimeException {
        c(String str, Throwable th) {
            super(str, th);
        }
    }

    /* JADX INFO: renamed from: a */
    private static long m56053a(List<Pair<String, Long>> list, String str) {
        for (Pair<String, Long> pair : list) {
            if (((String) pair.first).equals(str)) {
                return ((Long) pair.second).longValue();
            }
        }
        return 0L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.bykv.p040vk.openvk.preload.p062b.AbstractC5574d
    /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public Object mo55971a(InterfaceC5570b<List<UpdatePackage>> interfaceC5570b, Map<String, List<Pair<String, Long>>> map) throws Exception {
        List<Pair<String, C5644a>> listM56058c;
        char c3 = 2;
        char c4 = 0;
        char c5 = 1;
        GeckoLogger.m56087d("gecko-debug-tag", "start get server channel version[v3]... local channel version:", map);
        Map<String, List<UpdatePackage>> mapM56054a = m56054a(map);
        C5654c.m56100a(this.f62778g, this.f62783l);
        Iterator<Map.Entry<String, List<UpdatePackage>>> it = mapM56054a.entrySet().iterator();
        while (it.hasNext()) {
            Iterator<UpdatePackage> it2 = it.next().getValue().iterator();
            while (it2.hasNext()) {
                UpdatePackage next = it2.next();
                long localVersion = next.getLocalVersion();
                long version = next.getVersion();
                if (version < localVersion) {
                    String channel = next.getChannel();
                    Long lValueOf = Long.valueOf(localVersion);
                    Long lValueOf2 = Long.valueOf(version);
                    Object[] objArr = new Object[5];
                    objArr[c4] = channel;
                    objArr[c5] = "rollback：";
                    objArr[c3] = lValueOf;
                    objArr[3] = "->";
                    objArr[4] = lValueOf2;
                    GeckoLogger.m56087d("gecko-debug-tag", objArr);
                    File[] fileArrListFiles = new File(this.f62778g.f62729n, next.getAccessKey() + File.separator + next.getChannel()).listFiles(new FileFilter() { // from class: com.bykv.vk.openvk.preload.geckox.d.c.1
                        @Override // java.io.FileFilter
                        public final boolean accept(File file) {
                            return file.isDirectory();
                        }
                    });
                    if (fileArrListFiles == null || fileArrListFiles.length == 0) {
                        c3 = 2;
                        c5 = 1;
                        c4 = 0;
                    } else {
                        int length = fileArrListFiles.length;
                        int i3 = 0;
                        while (i3 < length) {
                            File file = fileArrListFiles[i3];
                            try {
                                long j3 = Long.parseLong(file.getName());
                                if (j3 > version) {
                                    final File file2 = new File(file.getParent(), file.getName() + "--pending-delete");
                                    file.renameTo(file2);
                                    ExecutorC5661e.m56127a().execute(new Runnable() { // from class: com.bykv.vk.openvk.preload.geckox.d.c.2
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            C5659c.m56122a(file2);
                                        }
                                    });
                                } else if (j3 == version) {
                                    it2.remove();
                                }
                            } catch (Exception unused) {
                            }
                            i3++;
                            c3 = 2;
                            c5 = 1;
                            c4 = 0;
                        }
                    }
                }
            }
        }
        ArrayList arrayList = new ArrayList();
        Iterator<Map.Entry<String, List<UpdatePackage>>> it3 = mapM56054a.entrySet().iterator();
        while (it3.hasNext()) {
            arrayList.addAll(it3.next().getValue());
        }
        Object objMo55975a = null;
        try {
            listM56058c = m56058c(arrayList);
            try {
                objMo55975a = interfaceC5570b.mo55975a(arrayList);
                m56057b(listM56058c);
                GeckoLogger.m56087d("gecko-debug-tag", "all channel update finished");
            } catch (Throwable th) {
                th = th;
                try {
                    GeckoLogger.m56088e("gecko-debug-tag", "filterChannel:", th);
                    m56057b(listM56058c);
                    GeckoLogger.m56087d("gecko-debug-tag", "all channel update finished");
                } catch (Throwable th2) {
                    m56057b(listM56058c);
                    GeckoLogger.m56087d("gecko-debug-tag", "all channel update finished");
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            th = th3;
            listM56058c = null;
        }
        m56055a(arrayList);
        return objMo55975a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    private Map<String, List<UpdatePackage>> m56054a(Map<String, List<Pair<String, Long>>> map) throws Exception {
        Object objM55953a;
        String strM56056b = m56056b(map);
        String str = "https://" + this.f62778g.f62726k + "/gecko/server/v3/package";
        try {
            this.f62783l.f62884f = C5664h.m56130a(this.f62778g.f62716a);
            Response responseDoPost = this.f62778g.f62719d.doPost(str, strM56056b);
            C5656b c5656b = this.f62783l;
            c5656b.f62885g = responseDoPost.code;
            c5656b.f62882d = responseDoPost.msg;
            Map<String, String> map2 = responseDoPost.headers;
            String str2 = "";
            if (map2 != null && !map2.isEmpty()) {
                String str3 = map2.get("x-tt-logid");
                if (TextUtils.isEmpty(str3)) {
                    str3 = map2.get("X-Tt-Logid");
                    if (TextUtils.isEmpty(str3)) {
                        String str4 = map2.get("X-TT-LOGID");
                        if (!TextUtils.isEmpty(str4)) {
                            str2 = str4;
                        }
                    } else {
                        str2 = str3;
                    }
                } else {
                    str2 = str3;
                }
            }
            c5656b.f62883e = str2;
            if (responseDoPost.code != 200) {
                throw new NetworkErrorException("net work get failed, code: " + responseDoPost.code + ", url:" + str);
            }
            String str5 = responseDoPost.body;
            GeckoLogger.m56087d("gecko-debug-tag", "response:", str5);
            try {
                Type type = new C5545a<com.bykv.p040vk.openvk.preload.geckox.model.Response<ComponentModel>>() { // from class: com.bykv.vk.openvk.preload.geckox.d.c.3
                }.f62547c;
                C5552f c5552f = C5609b.m56051a().f62767a;
                if (str5 == null) {
                    objM55953a = null;
                } else {
                    C5547a c5547a = new C5547a(new StringReader(str5));
                    c5547a.f62556a = c5552f.f62603j;
                    objM55953a = c5552f.m55953a(c5547a, type);
                    C5552f.m55947a(objM55953a, c5547a);
                }
                com.bykv.p040vk.openvk.preload.geckox.model.Response response = (com.bykv.p040vk.openvk.preload.geckox.model.Response) objM55953a;
                int i3 = response.status;
                if (i3 != 0) {
                    if (i3 == 2000) {
                        C5589a.m56008a(this.f62778g);
                        return new HashMap();
                    }
                    String str6 = "check update error，unknow status code，response.status：" + response.status;
                    C5656b c5656b2 = this.f62783l;
                    c5656b2.f62882d = str6;
                    C5654c.m56100a(this.f62778g, c5656b2);
                    throw new a(str6);
                }
                T t2 = response.data;
                if (t2 == 0) {
                    C5656b c5656b3 = this.f62783l;
                    c5656b3.f62882d = "check update error：response.data==null";
                    C5654c.m56100a(this.f62778g, c5656b3);
                    throw new a("check update error：response.data==null");
                }
                C5589a.m56007a(this.f62778g.f62716a, ((ComponentModel) t2).getUniversalStrategies(), this.f62778g.f62729n, this.f62781j);
                Map<String, List<UpdatePackage>> packages = ((ComponentModel) response.data).getPackages();
                if (packages == null || packages.isEmpty()) {
                    C5589a.m56008a(this.f62778g);
                    return new HashMap();
                }
                for (String str7 : this.f62778g.f62720e) {
                    List<UpdatePackage> list = packages.get(str7);
                    if (list != null && !list.isEmpty()) {
                        for (UpdatePackage updatePackage : list) {
                            updatePackage.setAccessKey(str7);
                            updatePackage.setLocalVersion(m56053a(map.get(str7), updatePackage.getChannel()));
                        }
                    }
                }
                return packages;
            } catch (Throwable th) {
                this.f62783l.f62882d = "json parse failed：" + th.getMessage();
                C5654c.m56100a(this.f62778g, this.f62783l);
                throw new b("json parse failed：" + str5 + " caused by:" + th.getMessage(), th);
            }
        } catch (Exception e3) {
            C5654c.m56100a(this.f62778g, this.f62783l);
            throw new c("request failed：url:" + str + ", caused by:" + e3.getMessage(), e3);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m56055a(List<UpdatePackage> list) {
        if (list.isEmpty()) {
            return;
        }
        for (UpdatePackage updatePackage : list) {
            C5597c.m56016a(new File(new File(this.f62778g.f62729n, updatePackage.getAccessKey()), updatePackage.getChannel()).getAbsolutePath());
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: b */
    private String m56056b(Map<String, List<Pair<String, Long>>> map) {
        List<CheckRequestBodyModel.TargetChannel> list;
        CheckRequestBodyModel checkRequestBodyModel = new CheckRequestBodyModel();
        C5598b c5598b = this.f62778g;
        Context context = c5598b.f62716a;
        long jLongValue = c5598b.f62723h.longValue();
        C5598b c5598b2 = this.f62778g;
        String str = c5598b2.f62724i;
        String str2 = c5598b2.f62725j;
        String strM56117b = C5657a.m56117b(context);
        String strM56130a = C5664h.m56130a(context);
        C5598b c5598b3 = this.f62778g;
        checkRequestBodyModel.setCommon(new Common(jLongValue, str, str2, strM56117b, strM56130a, c5598b3.f62728m, c5598b3.f62727l));
        HashMap map2 = new HashMap();
        for (Map.Entry<String, List<Pair<String, Long>>> entry : map.entrySet()) {
            HashMap map3 = new HashMap();
            for (Pair<String, Long> pair : entry.getValue()) {
                CheckRequestBodyModel.LocalChannel localChannel = new CheckRequestBodyModel.LocalChannel();
                localChannel.localVersion = (Long) pair.second;
                map3.put(pair.first, localChannel);
            }
            map2.put(entry.getKey(), map3);
        }
        try {
            C5552f c5552f = C5609b.m56051a().f62767a;
            this.f62783l.f62879a = c5552f.m55954a(map2);
            checkRequestBodyModel.setLocal(map2);
            HashMap map4 = new HashMap();
            for (String str3 : this.f62778g.f62720e) {
                CheckRequestBodyModel.Group group = new CheckRequestBodyModel.Group();
                group.groupName = this.f62782k;
                Map<String, List<CheckRequestBodyModel.TargetChannel>> map5 = this.f62780i;
                if (map5 != null && !map5.isEmpty() && (list = this.f62780i.get(str3)) != null && !list.isEmpty()) {
                    ArrayList arrayList = new ArrayList();
                    group.targetChannels = arrayList;
                    arrayList.addAll(list);
                }
                map4.put(str3, group);
            }
            this.f62783l.f62880b = c5552f.m55954a(map4);
            checkRequestBodyModel.setDeployments(map4);
            Map<String, Map<String, Object>> map6 = this.f62779h;
            if (map6 != null) {
                this.f62783l.f62881c = c5552f.m55954a(map6);
                checkRequestBodyModel.setCustom(this.f62779h);
            }
            return c5552f.m55954a(checkRequestBodyModel);
        } catch (Throwable unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: b */
    private static void m56057b(List<Pair<String, C5644a>> list) {
        if (list == null) {
            return;
        }
        Iterator<Pair<String, C5644a>> it = list.iterator();
        while (it.hasNext()) {
            try {
                ((C5644a) it.next().second).m56072a();
            } catch (Exception e3) {
                GeckoLogger.m56088e("gecko-debug-tag", "releaseLock:", e3);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    private List<Pair<String, C5644a>> m56058c(List<UpdatePackage> list) {
        if (list.isEmpty()) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (UpdatePackage updatePackage : list) {
            try {
                File file = new File(new File(this.f62778g.f62729n, updatePackage.getAccessKey()), updatePackage.getChannel());
                if (file.isFile()) {
                    C5659c.m56122a(file);
                }
                if (!file.mkdirs() && !file.isDirectory()) {
                    GeckoLogger.m56087d("gecko-debug-tag", "can not create channel dir：", file.getAbsolutePath());
                    throw new RuntimeException("can not create channel dir:" + file.getAbsolutePath());
                }
                C5644a c5644aM56071a = C5644a.m56071a(file.getAbsolutePath() + File.separator + "update.lock");
                if (c5644aM56071a != null) {
                    arrayList.add(new Pair(updatePackage.getChannel(), c5644aM56071a));
                    arrayList2.add(updatePackage);
                } else {
                    AbstractC5637a abstractC5637a = this.f62781j;
                    updatePackage.getChannel();
                }
            } catch (Exception e3) {
                GeckoLogger.m56088e("gecko-debug-tag", "filterChannel:", e3);
                updatePackage.getChannel();
                AbstractC5637a abstractC5637a2 = this.f62781j;
            }
        }
        list.clear();
        list.addAll(arrayList2);
        return arrayList;
    }

    @Override // com.bykv.p040vk.openvk.preload.p062b.AbstractC5574d
    /* JADX INFO: renamed from: a */
    public final void mo55986a(Object... objArr) {
        super.mo55986a(objArr);
        this.f62778g = (C5598b) objArr[0];
        this.f62779h = (Map) objArr[1];
        this.f62780i = (Map) objArr[2];
        this.f62781j = (AbstractC5637a) objArr[3];
        this.f62782k = (String) objArr[4];
    }
}
