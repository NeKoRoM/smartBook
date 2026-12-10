package com.bykv.p040vk.openvk.preload.geckox;

import android.content.Context;
import android.text.TextUtils;
import android.util.Pair;
import android.webkit.WebResourceResponse;
import androidx.core.app.NotificationCompat;
import com.bykv.p040vk.openvk.preload.falconx.loader.C5585a;
import com.bykv.p040vk.openvk.preload.falconx.loader.ILoader;
import com.bykv.p040vk.openvk.preload.geckox.C5598b;
import com.bykv.p040vk.openvk.preload.geckox.logger.GeckoLogger;
import com.bykv.p040vk.openvk.preload.geckox.model.CheckRequestBodyModel;
import com.bykv.p040vk.openvk.preload.geckox.model.UpdatePackage;
import com.bykv.p040vk.openvk.preload.geckox.model.WebResourceResponseModel;
import com.bykv.p040vk.openvk.preload.geckox.net.INetWork;
import com.bykv.p040vk.openvk.preload.geckox.p066a.p067a.AbstractC5591b;
import com.bykv.p040vk.openvk.preload.geckox.p066a.p067a.C5590a;
import com.bykv.p040vk.openvk.preload.geckox.p070c.C5609b;
import com.bykv.p040vk.openvk.preload.geckox.p071d.C5610a;
import com.bykv.p040vk.openvk.preload.geckox.p071d.C5619b;
import com.bykv.p040vk.openvk.preload.geckox.p071d.C5630c;
import com.bykv.p040vk.openvk.preload.geckox.p071d.C5632e;
import com.bykv.p040vk.openvk.preload.geckox.p071d.C5633f;
import com.bykv.p040vk.openvk.preload.geckox.p071d.C5634g;
import com.bykv.p040vk.openvk.preload.geckox.p071d.C5635h;
import com.bykv.p040vk.openvk.preload.geckox.p071d.C5636i;
import com.bykv.p040vk.openvk.preload.geckox.p071d.p072a.p073a.C5611a;
import com.bykv.p040vk.openvk.preload.geckox.p071d.p072a.p073a.C5612b;
import com.bykv.p040vk.openvk.preload.geckox.p071d.p072a.p073a.C5613c;
import com.bykv.p040vk.openvk.preload.geckox.p071d.p072a.p074b.C5614a;
import com.bykv.p040vk.openvk.preload.geckox.p071d.p072a.p074b.C5615b;
import com.bykv.p040vk.openvk.preload.geckox.p071d.p072a.p074b.C5616c;
import com.bykv.p040vk.openvk.preload.geckox.p071d.p072a.p074b.C5617d;
import com.bykv.p040vk.openvk.preload.geckox.p071d.p072a.p074b.C5618e;
import com.bykv.p040vk.openvk.preload.geckox.p071d.p075b.p076a.C5620a;
import com.bykv.p040vk.openvk.preload.geckox.p071d.p075b.p076a.C5621b;
import com.bykv.p040vk.openvk.preload.geckox.p071d.p075b.p076a.C5622c;
import com.bykv.p040vk.openvk.preload.geckox.p071d.p075b.p076a.C5623d;
import com.bykv.p040vk.openvk.preload.geckox.p071d.p075b.p077b.C5624a;
import com.bykv.p040vk.openvk.preload.geckox.p071d.p075b.p077b.C5625b;
import com.bykv.p040vk.openvk.preload.geckox.p071d.p075b.p077b.C5626c;
import com.bykv.p040vk.openvk.preload.geckox.p071d.p075b.p077b.C5627d;
import com.bykv.p040vk.openvk.preload.geckox.p071d.p075b.p077b.C5628e;
import com.bykv.p040vk.openvk.preload.geckox.p071d.p075b.p077b.C5629f;
import com.bykv.p040vk.openvk.preload.geckox.p078e.AbstractC5637a;
import com.bykv.p040vk.openvk.preload.geckox.p078e.C5638b;
import com.bykv.p040vk.openvk.preload.geckox.p082h.C5647a;
import com.bykv.p040vk.openvk.preload.geckox.p083i.InterfaceC5648a;
import com.bykv.p040vk.openvk.preload.geckox.p083i.p084a.C5649a;
import com.bykv.p040vk.openvk.preload.geckox.statistic.IStatisticMonitor;
import com.bykv.p040vk.openvk.preload.geckox.utils.C5662f;
import com.bykv.p040vk.openvk.preload.p062b.AbstractC5574d;
import com.bykv.p040vk.openvk.preload.p062b.AbstractC5582l;
import com.bykv.p040vk.openvk.preload.p062b.C5573c;
import com.bykv.p040vk.openvk.preload.p062b.C5576f;
import com.bykv.p040vk.openvk.preload.p062b.C5578h;
import com.bykv.p040vk.openvk.preload.p062b.InterfaceC5570b;
import com.bykv.p040vk.openvk.preload.p062b.p064b.AbstractC5571a;
import com.bykv.p040vk.openvk.preload.p062b.p064b.C5572b;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class GeckoHubImp {

    /* JADX INFO: renamed from: com.bykv.vk.openvk.preload.geckox.GeckoHubImp$a */
    /* JADX INFO: loaded from: classes2.dex */
    static class C5587a {

        /* JADX INFO: renamed from: a */
        private static GeckoHubImp f62680a = new GeckoHubImp();
    }

    private GeckoHubImp() {
    }

    public static GeckoHubImp inst(Context context) {
        C5607c.m56040a(context);
        return C5587a.f62680a;
    }

    public static void setRandomHost(String str) {
        C5607c.m56044a(str);
    }

    public static void setThreadPoolExecutorCallback(IThreadPoolCallback iThreadPoolCallback) {
        C5598b.m56020a(iThreadPoolCallback);
    }

    public WebResourceResponse findRes(ILoader iLoader, String str, String str2) {
        return C5607c.m56039a().m56049a(iLoader, str, str2).getWebResourceResponse();
    }

    public WebResourceResponseModel findResAndMsg(ILoader iLoader, String str, String str2) {
        return C5607c.m56039a().m56049a(iLoader, str, str2);
    }

    public C5585a getGeckoResLoader() {
        C5607c.m56039a();
        return C5607c.m56046b();
    }

    public int getResCount(ILoader iLoader, String str) {
        C5607c.m56039a();
        return C5607c.m56038a(iLoader, str);
    }

    public void preload(String str, IStatisticMonitor iStatisticMonitor, Set<String> set, INetWork iNetWork) {
        C5607c c5607cM56039a = C5607c.m56039a();
        if (TextUtils.isEmpty(str)) {
            return;
        }
        C5598b.a aVar = new C5598b.a(C5607c.f62758b);
        aVar.f62733b = Arrays.asList("cca47107bfcbdb211d88f3385aeede40");
        aVar.f62734c = Arrays.asList("cca47107bfcbdb211d88f3385aeede40");
        aVar.f62740i = 38L;
        aVar.f62742k = str;
        aVar.f62741j = "9999999.0.0";
        C5590a.a aVar2 = new C5590a.a();
        aVar2.f62702a = 20;
        AbstractC5591b abstractC5591b = AbstractC5591b.f62707c;
        if (abstractC5591b == null) {
            abstractC5591b = AbstractC5591b.f62705a;
        }
        aVar2.f62703b = abstractC5591b;
        aVar.f62739h = new C5590a(aVar2, (byte) 0);
        aVar.f62744m = C5607c.f62757a;
        aVar.f62738g = false;
        aVar.f62743l = C5607c.f62759c;
        aVar.f62737f = iStatisticMonitor;
        aVar.f62732a = iNetWork;
        C5598b c5598b = new C5598b(aVar, (byte) 0);
        c5607cM56039a.f62761d = iNetWork;
        List<String> list = c5598b.f62720e;
        if (list == null || list.isEmpty()) {
            throw new IllegalArgumentException("access key empty");
        }
        Context context = c5598b.f62716a;
        if (context != null) {
            C5662f.f62893a = context;
        }
        C5588a c5588a = new C5588a(c5598b);
        HashMap map = new HashMap();
        LinkedList linkedList = new LinkedList();
        Iterator<String> it = set.iterator();
        while (it.hasNext()) {
            linkedList.add(new CheckRequestBodyModel.TargetChannel(it.next()));
        }
        map.put("cca47107bfcbdb211d88f3385aeede40", linkedList);
        if (TextUtils.isEmpty("default")) {
            throw new IllegalArgumentException("groupType == null");
        }
        if (!c5588a.m56005a()) {
            throw new IllegalArgumentException("deployments keys not in local keys");
        }
        if (!c5588a.m56006a(map)) {
            throw new IllegalArgumentException("target keys not in deployments keys");
        }
        C5598b.m56021b().execute(new Runnable() { // from class: com.bykv.vk.openvk.preload.geckox.a.1

            /* JADX INFO: renamed from: a */
            final /* synthetic */ String f62686a;

            /* JADX INFO: renamed from: b */
            final /* synthetic */ AbstractC5637a f62687b = null;

            /* JADX INFO: renamed from: c */
            final /* synthetic */ Map f62688c = null;

            /* JADX INFO: renamed from: d */
            final /* synthetic */ Map f62689d;

            AnonymousClass1() {
                str = str;
                map = map;
            }

            /* JADX WARN: Code duplicated, block: B:136:0x0642  */
            /* JADX WARN: Code duplicated, block: B:150:0x0697  */
            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                AbstractC5591b abstractC5591b2;
                AnonymousClass1 anonymousClass1;
                AbstractC5591b abstractC5591b3;
                String str2;
                C5588a c5588a2;
                InterfaceC5648a interfaceC5648a;
                String str3 = "download_gecko_end";
                GeckoLogger.m56087d("gecko-debug-tag", "start check update...", str);
                C5598b c5598b2 = C5588a.this.f62683c;
                C5590a c5590a = c5598b2.f62722g;
                if (c5590a != null) {
                    abstractC5591b2 = c5590a.f62700b;
                    abstractC5591b2.mo56010a(c5590a, c5598b2.f62729n, c5598b2.f62720e);
                } else {
                    abstractC5591b2 = null;
                }
                try {
                    C5588a.this.f62683c.f62731p = new JSONObject();
                    AbstractC5637a abstractC5637a = this.f62687b;
                    C5588a c5588a3 = C5588a.this;
                    File file = c5588a3.f62684d;
                    abstractC5591b3 = abstractC5591b2;
                    try {
                        C5598b c5598b3 = c5588a3.f62683c;
                        C5638b c5638b = c5588a3.f62681a;
                        Map map2 = this.f62688c;
                        Map map3 = map;
                        String str4 = str;
                        try {
                            ArrayList arrayList = new ArrayList();
                            C5578h.a aVarM55989a = new C5578h.a().m55989a(C5632e.class);
                            List<String> list2 = c5598b3.f62721f;
                            Object[] objArr = new Object[2];
                            objArr[0] = file;
                            try {
                                objArr[1] = list2;
                                aVarM55989a.f62664c = objArr;
                                aVarM55989a.f62663b = c5638b.m56059a(C5632e.class);
                                arrayList.add(aVarM55989a.m55990a());
                                C5578h.a aVarM55989a2 = new C5578h.a().m55989a(C5630c.class);
                                Object[] objArr2 = new Object[5];
                                objArr2[0] = c5598b3;
                                objArr2[1] = map2;
                                objArr2[2] = map3;
                                objArr2[3] = abstractC5637a;
                                objArr2[4] = str4;
                                aVarM55989a2.f62664c = objArr2;
                                C5647a.AnonymousClass6 anonymousClass6 = new AbstractC5571a() { // from class: com.bykv.vk.openvk.preload.geckox.h.a.6

                                    /* JADX INFO: renamed from: b */
                                    final /* synthetic */ C5598b f62825b;

                                    public AnonymousClass6() {
                                        c5598b = c5598b3;
                                    }

                                    @Override // com.bykv.p040vk.openvk.preload.p062b.p064b.AbstractC5571a
                                    /* JADX INFO: renamed from: a */
                                    public final <T> void mo55977a(InterfaceC5570b<T> interfaceC5570b, AbstractC5574d abstractC5574d) {
                                        super.mo55977a(interfaceC5570b, abstractC5574d);
                                        try {
                                            c5598b.f62731p.put(abstractC5574d.getClass().getSimpleName() + "onStart", "");
                                        } catch (Throwable unused) {
                                        }
                                    }

                                    @Override // com.bykv.p040vk.openvk.preload.p062b.p064b.AbstractC5571a
                                    /* JADX INFO: renamed from: a */
                                    public final <T> void mo55978a(InterfaceC5570b<T> interfaceC5570b, AbstractC5574d abstractC5574d, Throwable th) {
                                        super.mo55978a(interfaceC5570b, abstractC5574d, th);
                                        interfaceC5570b.mo55974a(C5630c.class);
                                        try {
                                            c5598b.f62731p.put(abstractC5574d.getClass().getSimpleName() + "onException", th.toString());
                                        } catch (Throwable unused) {
                                        }
                                    }

                                    @Override // com.bykv.p040vk.openvk.preload.p062b.p064b.AbstractC5571a
                                    /* JADX INFO: renamed from: b */
                                    public final <T> void mo55979b(InterfaceC5570b<T> interfaceC5570b, AbstractC5574d abstractC5574d) {
                                        super.mo55979b(interfaceC5570b, abstractC5574d);
                                        List<UpdatePackage> list3 = (List) interfaceC5570b.mo55976b(C5630c.class);
                                        interfaceC5570b.mo55974a(C5630c.class);
                                        HashMap map4 = new HashMap();
                                        for (UpdatePackage updatePackage : list3) {
                                            String accessKey = updatePackage.getAccessKey();
                                            List arrayList2 = (List) map4.get(accessKey);
                                            if (arrayList2 == null) {
                                                arrayList2 = new ArrayList();
                                            }
                                            arrayList2.add(updatePackage);
                                            map4.put(accessKey, arrayList2);
                                        }
                                        try {
                                            c5598b.f62731p.put(abstractC5574d.getClass().getSimpleName() + "onEnd", "");
                                        } catch (Throwable unused) {
                                        }
                                    }

                                    @Override // com.bykv.p040vk.openvk.preload.p062b.p064b.AbstractC5571a
                                    /* JADX INFO: renamed from: b */
                                    public final <T> void mo55980b(InterfaceC5570b<T> interfaceC5570b, AbstractC5574d abstractC5574d, Throwable th) {
                                        super.mo55980b(interfaceC5570b, abstractC5574d, th);
                                        try {
                                            c5598b.f62731p.put(abstractC5574d.getClass().getSimpleName() + "onChainException", th.toString());
                                        } catch (Throwable unused) {
                                        }
                                    }
                                };
                                AbstractC5571a abstractC5571aM56059a = c5638b.m56059a(C5630c.class);
                                AbstractC5571a[] abstractC5571aArr = new AbstractC5571a[2];
                                abstractC5571aArr[0] = anonymousClass6;
                                abstractC5571aArr[1] = abstractC5571aM56059a;
                                aVarM55989a2.f62663b = new C5572b(abstractC5571aArr);
                                arrayList.add(aVarM55989a2.m55990a());
                                C5578h.a aVarM55989a3 = new C5578h.a().m55989a(C5633f.class);
                                Object[] objArr3 = new Object[1];
                                objArr3[0] = C5598b.m56019a();
                                aVarM55989a3.f62664c = objArr3;
                                aVarM55989a3.f62663b = new AbstractC5571a() { // from class: com.bykv.vk.openvk.preload.geckox.h.a.1

                                    /* JADX INFO: renamed from: b */
                                    final /* synthetic */ C5598b f62816b;

                                    public AnonymousClass1() {
                                        c5598b = c5598b3;
                                    }

                                    @Override // com.bykv.p040vk.openvk.preload.p062b.p064b.AbstractC5571a
                                    /* JADX INFO: renamed from: a */
                                    public final <T> void mo55977a(InterfaceC5570b<T> interfaceC5570b, AbstractC5574d abstractC5574d) {
                                        super.mo55977a(interfaceC5570b, abstractC5574d);
                                        try {
                                            c5598b.f62731p.put(abstractC5574d.getClass().getSimpleName() + "onStart", "");
                                        } catch (Throwable unused) {
                                        }
                                    }

                                    @Override // com.bykv.p040vk.openvk.preload.p062b.p064b.AbstractC5571a
                                    /* JADX INFO: renamed from: a */
                                    public final <T> void mo55978a(InterfaceC5570b<T> interfaceC5570b, AbstractC5574d abstractC5574d, Throwable th) {
                                        super.mo55978a(interfaceC5570b, abstractC5574d, th);
                                        if (abstractC5637a != null) {
                                            ((UpdatePackage) interfaceC5570b.mo55976b(C5633f.class)).getChannel();
                                        }
                                        try {
                                            c5598b.f62731p.put(abstractC5574d.getClass().getSimpleName() + "onException", th.toString());
                                        } catch (Throwable unused) {
                                        }
                                    }

                                    @Override // com.bykv.p040vk.openvk.preload.p062b.p064b.AbstractC5571a
                                    /* JADX INFO: renamed from: b */
                                    public final <T> void mo55979b(InterfaceC5570b<T> interfaceC5570b, AbstractC5574d abstractC5574d) {
                                        super.mo55979b(interfaceC5570b, abstractC5574d);
                                        try {
                                            c5598b.f62731p.put(abstractC5574d.getClass().getSimpleName() + "onEnd", "");
                                        } catch (Throwable unused) {
                                        }
                                    }

                                    @Override // com.bykv.p040vk.openvk.preload.p062b.p064b.AbstractC5571a
                                    /* JADX INFO: renamed from: b */
                                    public final <T> void mo55980b(InterfaceC5570b<T> interfaceC5570b, AbstractC5574d abstractC5574d, Throwable th) {
                                        super.mo55980b(interfaceC5570b, abstractC5574d, th);
                                        try {
                                            c5598b.f62731p.put(abstractC5574d.getClass().getSimpleName() + "onChainException", th.toString());
                                        } catch (Throwable unused) {
                                        }
                                    }

                                    @Override // com.bykv.p040vk.openvk.preload.p062b.p064b.AbstractC5571a
                                    /* JADX INFO: renamed from: c */
                                    public final <T> void mo55981c(InterfaceC5570b<T> interfaceC5570b, AbstractC5574d abstractC5574d) {
                                        super.mo55981c(interfaceC5570b, abstractC5574d);
                                        try {
                                            c5598b.f62731p.put(abstractC5574d.getClass().getSimpleName() + "onPipelineEnd", "");
                                        } catch (Throwable unused) {
                                        }
                                    }
                                };
                                arrayList.add(aVarM55989a3.m55990a());
                                AbstractC5582l.b bVar = new AbstractC5582l.b();
                                AbstractC5582l.a aVarM56001a = bVar.m56001a("branch_zip");
                                AbstractC5582l.b bVar2 = new AbstractC5582l.b();
                                AbstractC5582l.a aVarM56001a2 = bVar2.m56001a("patch");
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add(new C5578h.a().m55989a(C5635h.class).m55990a());
                                C5578h.a aVarM55989a4 = new C5578h.a().m55989a(C5626c.class);
                                Object[] objArr4 = new Object[2];
                                objArr4[0] = c5598b3;
                                objArr4[1] = file;
                                aVarM55989a4.f62664c = objArr4;
                                AbstractC5571a abstractC5571aM56081b = C5647a.m56081b(abstractC5637a, c5598b3);
                                AbstractC5571a abstractC5571aM56059a2 = c5638b.m56059a(C5626c.class);
                                AbstractC5571a[] abstractC5571aArr2 = new AbstractC5571a[2];
                                abstractC5571aArr2[0] = abstractC5571aM56081b;
                                abstractC5571aArr2[1] = abstractC5571aM56059a2;
                                aVarM55989a4.f62663b = new C5572b(abstractC5571aArr2);
                                arrayList2.add(aVarM55989a4.m55990a());
                                C5578h.a aVarM55989a5 = new C5578h.a().m55989a(C5625b.class);
                                AbstractC5571a abstractC5571aM56080a = C5647a.m56080a(abstractC5637a, c5598b3);
                                AbstractC5571a abstractC5571aM56059a3 = c5638b.m56059a(C5625b.class);
                                AbstractC5571a[] abstractC5571aArr3 = new AbstractC5571a[2];
                                abstractC5571aArr3[0] = abstractC5571aM56080a;
                                abstractC5571aArr3[1] = abstractC5571aM56059a3;
                                aVarM55989a5.f62663b = new C5572b(abstractC5571aArr3);
                                arrayList2.add(aVarM55989a5.m55990a());
                                C5578h.a aVarM55989a6 = new C5578h.a().m55989a(C5627d.class);
                                Object[] objArr5 = new Object[1];
                                objArr5[0] = c5598b3;
                                aVarM55989a6.f62664c = objArr5;
                                AbstractC5571a abstractC5571aM56080a2 = C5647a.m56080a(abstractC5637a, c5598b3);
                                AbstractC5571a abstractC5571aM56059a4 = c5638b.m56059a(C5627d.class);
                                AbstractC5571a[] abstractC5571aArr4 = new AbstractC5571a[2];
                                abstractC5571aArr4[0] = abstractC5571aM56080a2;
                                abstractC5571aArr4[1] = abstractC5571aM56059a4;
                                aVarM55989a6.f62663b = new C5572b(abstractC5571aArr4);
                                arrayList2.add(aVarM55989a6.m55990a());
                                C5578h.a aVarM55989a7 = new C5578h.a().m55989a(C5624a.class);
                                AbstractC5571a abstractC5571aM56080a3 = C5647a.m56080a(abstractC5637a, c5598b3);
                                AbstractC5571a abstractC5571aM56059a5 = c5638b.m56059a(C5624a.class);
                                AbstractC5571a[] abstractC5571aArr5 = new AbstractC5571a[2];
                                abstractC5571aArr5[0] = abstractC5571aM56080a3;
                                abstractC5571aArr5[1] = abstractC5571aM56059a5;
                                aVarM55989a7.f62663b = new C5572b(abstractC5571aArr5);
                                arrayList2.add(aVarM55989a7.m55990a());
                                C5578h.a aVarM55989a8 = new C5578h.a().m55989a(C5629f.class);
                                AbstractC5571a abstractC5571aM56080a4 = C5647a.m56080a(abstractC5637a, c5598b3);
                                AbstractC5571a abstractC5571aM56059a6 = c5638b.m56059a(C5629f.class);
                                AbstractC5571a[] abstractC5571aArr6 = new AbstractC5571a[2];
                                abstractC5571aArr6[0] = abstractC5571aM56080a4;
                                abstractC5571aArr6[1] = abstractC5571aM56059a6;
                                aVarM55989a8.f62663b = new C5572b(abstractC5571aArr6);
                                arrayList2.add(aVarM55989a8.m55990a());
                                C5578h.a aVarM55989a9 = new C5578h.a().m55989a(C5628e.class);
                                AbstractC5571a[] abstractC5571aArr7 = new AbstractC5571a[1];
                                abstractC5571aArr7[0] = C5647a.m56079a(abstractC5637a);
                                aVarM55989a9.f62663b = new C5572b(abstractC5571aArr7);
                                arrayList2.add(aVarM55989a9.m55990a());
                                aVarM56001a2.m55999a(arrayList2);
                                AbstractC5582l.a aVarM56001a3 = bVar2.m56001a("full");
                                ArrayList arrayList3 = new ArrayList();
                                arrayList3.add(new C5578h.a().m55989a(C5634g.class).m55990a());
                                C5578h.a aVarM55989a10 = new C5578h.a().m55989a(C5621b.class);
                                Object[] objArr6 = new Object[2];
                                objArr6[0] = c5598b3;
                                objArr6[1] = file;
                                aVarM55989a10.f62664c = objArr6;
                                AbstractC5571a abstractC5571aM56081b2 = C5647a.m56081b(abstractC5637a, c5598b3);
                                AbstractC5571a abstractC5571aM56059a7 = c5638b.m56059a(C5621b.class);
                                AbstractC5571a[] abstractC5571aArr8 = new AbstractC5571a[2];
                                abstractC5571aArr8[0] = abstractC5571aM56081b2;
                                abstractC5571aArr8[1] = abstractC5571aM56059a7;
                                aVarM55989a10.f62663b = new C5572b(abstractC5571aArr8);
                                arrayList3.add(aVarM55989a10.m55990a());
                                C5578h.a aVarM55989a11 = new C5578h.a().m55989a(C5620a.class);
                                AbstractC5571a abstractC5571aM56080a5 = C5647a.m56080a(abstractC5637a, c5598b3);
                                AbstractC5571a abstractC5571aM56059a8 = c5638b.m56059a(C5620a.class);
                                AbstractC5571a[] abstractC5571aArr9 = new AbstractC5571a[2];
                                abstractC5571aArr9[0] = abstractC5571aM56080a5;
                                abstractC5571aArr9[1] = abstractC5571aM56059a8;
                                aVarM55989a11.f62663b = new C5572b(abstractC5571aArr9);
                                arrayList3.add(aVarM55989a11.m55990a());
                                C5578h.a aVarM55989a12 = new C5578h.a().m55989a(C5623d.class);
                                AbstractC5571a abstractC5571aM56080a6 = C5647a.m56080a(abstractC5637a, c5598b3);
                                AbstractC5571a abstractC5571aM56059a9 = c5638b.m56059a(C5623d.class);
                                AbstractC5571a[] abstractC5571aArr10 = new AbstractC5571a[2];
                                abstractC5571aArr10[0] = abstractC5571aM56080a6;
                                abstractC5571aArr10[1] = abstractC5571aM56059a9;
                                aVarM55989a12.f62663b = new C5572b(abstractC5571aArr10);
                                arrayList3.add(aVarM55989a12.m55990a());
                                C5578h.a aVarM55989a13 = new C5578h.a().m55989a(C5622c.class);
                                AbstractC5571a[] abstractC5571aArr11 = new AbstractC5571a[1];
                                abstractC5571aArr11[0] = C5647a.m56079a(abstractC5637a);
                                aVarM55989a13.f62663b = new C5572b(abstractC5571aArr11);
                                arrayList3.add(aVarM55989a13.m55990a());
                                aVarM56001a3.m55999a(arrayList3);
                                AbstractC5582l.a aVarM55998a = aVarM56001a.m55998a(bVar2.m56000a(C5619b.class));
                                C5578h.a aVarM55989a14 = new C5578h.a().m55989a(C5576f.class);
                                aVarM55989a14.f62663b = C5647a.m56078a(c5598b3);
                                aVarM55998a.m55998a(aVarM55989a14.m55990a());
                                AbstractC5582l.a aVarM56001a4 = bVar.m56001a("branch_single_file");
                                AbstractC5582l.b bVar3 = new AbstractC5582l.b();
                                AbstractC5582l.a aVarM56001a5 = bVar3.m56001a("patch");
                                ArrayList arrayList4 = new ArrayList();
                                arrayList4.add(new C5578h.a().m55989a(C5635h.class).m55990a());
                                C5578h.a aVarM55989a15 = new C5578h.a().m55989a(C5616c.class);
                                Object[] objArr7 = new Object[2];
                                objArr7[0] = c5598b3;
                                objArr7[1] = file;
                                aVarM55989a15.f62664c = objArr7;
                                AbstractC5571a abstractC5571aM56081b3 = C5647a.m56081b(abstractC5637a, c5598b3);
                                AbstractC5571a abstractC5571aM56059a10 = c5638b.m56059a(C5616c.class);
                                AbstractC5571a[] abstractC5571aArr12 = new AbstractC5571a[2];
                                abstractC5571aArr12[0] = abstractC5571aM56081b3;
                                abstractC5571aArr12[1] = abstractC5571aM56059a10;
                                aVarM55989a15.f62663b = new C5572b(abstractC5571aArr12);
                                arrayList4.add(aVarM55989a15.m55990a());
                                C5578h.a aVarM55989a16 = new C5578h.a().m55989a(C5615b.class);
                                AbstractC5571a abstractC5571aM56080a7 = C5647a.m56080a(abstractC5637a, c5598b3);
                                AbstractC5571a abstractC5571aM56059a11 = c5638b.m56059a(C5615b.class);
                                AbstractC5571a[] abstractC5571aArr13 = new AbstractC5571a[2];
                                abstractC5571aArr13[0] = abstractC5571aM56080a7;
                                abstractC5571aArr13[1] = abstractC5571aM56059a11;
                                aVarM55989a16.f62663b = new C5572b(abstractC5571aArr13);
                                arrayList4.add(aVarM55989a16.m55990a());
                                C5578h.a aVarM55989a17 = new C5578h.a().m55989a(C5617d.class);
                                Object[] objArr8 = new Object[1];
                                objArr8[0] = c5598b3;
                                aVarM55989a17.f62664c = objArr8;
                                AbstractC5571a abstractC5571aM56080a8 = C5647a.m56080a(abstractC5637a, c5598b3);
                                AbstractC5571a abstractC5571aM56059a12 = c5638b.m56059a(C5617d.class);
                                AbstractC5571a[] abstractC5571aArr14 = new AbstractC5571a[2];
                                abstractC5571aArr14[0] = abstractC5571aM56080a8;
                                abstractC5571aArr14[1] = abstractC5571aM56059a12;
                                aVarM55989a17.f62663b = new C5572b(abstractC5571aArr14);
                                arrayList4.add(aVarM55989a17.m55990a());
                                C5578h.a aVarM55989a18 = new C5578h.a().m55989a(C5614a.class);
                                AbstractC5571a abstractC5571aM56080a9 = C5647a.m56080a(abstractC5637a, c5598b3);
                                AbstractC5571a abstractC5571aM56059a13 = c5638b.m56059a(C5614a.class);
                                AbstractC5571a[] abstractC5571aArr15 = new AbstractC5571a[2];
                                abstractC5571aArr15[0] = abstractC5571aM56080a9;
                                abstractC5571aArr15[1] = abstractC5571aM56059a13;
                                aVarM55989a18.f62663b = new C5572b(abstractC5571aArr15);
                                arrayList4.add(aVarM55989a18.m55990a());
                                C5578h.a aVarM55989a19 = new C5578h.a().m55989a(C5618e.class);
                                AbstractC5571a abstractC5571aM56079a = C5647a.m56079a(abstractC5637a);
                                AbstractC5571a abstractC5571aM56059a14 = c5638b.m56059a(C5618e.class);
                                AbstractC5571a[] abstractC5571aArr16 = new AbstractC5571a[2];
                                abstractC5571aArr16[0] = abstractC5571aM56079a;
                                abstractC5571aArr16[1] = abstractC5571aM56059a14;
                                aVarM55989a19.f62663b = new C5572b(abstractC5571aArr16);
                                arrayList4.add(aVarM55989a19.m55990a());
                                aVarM56001a5.m55999a(arrayList4);
                                AbstractC5582l.a aVarM56001a6 = bVar3.m56001a("full");
                                ArrayList arrayList5 = new ArrayList();
                                arrayList5.add(new C5578h.a().m55989a(C5634g.class).m55990a());
                                C5578h.a aVarM55989a20 = new C5578h.a().m55989a(C5612b.class);
                                Object[] objArr9 = new Object[2];
                                objArr9[0] = c5598b3;
                                objArr9[1] = file;
                                aVarM55989a20.f62664c = objArr9;
                                AbstractC5571a abstractC5571aM56081b4 = C5647a.m56081b(abstractC5637a, c5598b3);
                                AbstractC5571a abstractC5571aM56059a15 = c5638b.m56059a(C5612b.class);
                                AbstractC5571a[] abstractC5571aArr17 = new AbstractC5571a[2];
                                abstractC5571aArr17[0] = abstractC5571aM56081b4;
                                abstractC5571aArr17[1] = abstractC5571aM56059a15;
                                aVarM55989a20.f62663b = new C5572b(abstractC5571aArr17);
                                arrayList5.add(aVarM55989a20.m55990a());
                                C5578h.a aVarM55989a21 = new C5578h.a().m55989a(C5611a.class);
                                AbstractC5571a abstractC5571aM56080a10 = C5647a.m56080a(abstractC5637a, c5598b3);
                                AbstractC5571a abstractC5571aM56059a16 = c5638b.m56059a(C5611a.class);
                                AbstractC5571a[] abstractC5571aArr18 = new AbstractC5571a[2];
                                abstractC5571aArr18[0] = abstractC5571aM56080a10;
                                abstractC5571aArr18[1] = abstractC5571aM56059a16;
                                aVarM55989a21.f62663b = new C5572b(abstractC5571aArr18);
                                arrayList5.add(aVarM55989a21.m55990a());
                                C5578h.a aVarM55989a22 = new C5578h.a().m55989a(C5613c.class);
                                AbstractC5571a abstractC5571aM56079a2 = C5647a.m56079a(abstractC5637a);
                                AbstractC5571a abstractC5571aM56059a17 = c5638b.m56059a(C5613c.class);
                                AbstractC5571a[] abstractC5571aArr19 = new AbstractC5571a[2];
                                abstractC5571aArr19[0] = abstractC5571aM56079a2;
                                abstractC5571aArr19[1] = abstractC5571aM56059a17;
                                aVarM55989a22.f62663b = new C5572b(abstractC5571aArr19);
                                arrayList5.add(aVarM55989a22.m55990a());
                                aVarM56001a6.m55999a(arrayList5);
                                AbstractC5582l.a aVarM55998a2 = aVarM56001a4.m55998a(bVar3.m56000a(C5619b.class));
                                C5578h.a aVarM55989a23 = new C5578h.a().m55989a(C5576f.class);
                                aVarM55989a23.f62663b = C5647a.m56078a(c5598b3);
                                aVarM55998a2.m55998a(aVarM55989a23.m55990a());
                                AbstractC5582l.a aVarM56001a7 = bVar.m56001a("branch_myarchive_file");
                                AbstractC5582l.b bVar4 = new AbstractC5582l.b();
                                bVar4.m56001a("patch").m55999a(Collections.emptyList());
                                bVar4.m56001a("full").m55999a(Collections.emptyList());
                                AbstractC5582l.a aVarM55998a3 = aVarM56001a7.m55998a(bVar4.m56000a(C5619b.class));
                                C5578h.a aVarM55989a24 = new C5578h.a().m55989a(C5576f.class);
                                aVarM55989a24.f62663b = C5647a.m56078a(c5598b3);
                                aVarM55998a3.m55998a(aVarM55989a24.m55990a());
                                arrayList.add(bVar.m56000a(C5610a.class));
                                C5578h.a aVarM55989a25 = new C5578h.a().m55989a(C5636i.class);
                                aVarM55989a25.f62663b = new AbstractC5571a() { // from class: com.bykv.vk.openvk.preload.geckox.h.a.2

                                    /* JADX INFO: renamed from: b */
                                    final /* synthetic */ C5598b f62818b;

                                    public AnonymousClass2() {
                                        c5598b = c5598b3;
                                    }

                                    @Override // com.bykv.p040vk.openvk.preload.p062b.p064b.AbstractC5571a
                                    /* JADX INFO: renamed from: a */
                                    public final <T> void mo55977a(InterfaceC5570b<T> interfaceC5570b, AbstractC5574d abstractC5574d) {
                                        super.mo55977a(interfaceC5570b, abstractC5574d);
                                        try {
                                            c5598b.f62731p.put(abstractC5574d.getClass().getSimpleName() + "onStart", "");
                                        } catch (Throwable unused) {
                                        }
                                    }

                                    @Override // com.bykv.p040vk.openvk.preload.p062b.p064b.AbstractC5571a
                                    /* JADX INFO: renamed from: a */
                                    public final <T> void mo55978a(InterfaceC5570b<T> interfaceC5570b, AbstractC5574d abstractC5574d, Throwable th) {
                                        super.mo55978a(interfaceC5570b, abstractC5574d, th);
                                        try {
                                            c5598b.f62731p.put(abstractC5574d.getClass().getSimpleName() + "onException", th.toString());
                                        } catch (Throwable unused) {
                                        }
                                    }

                                    @Override // com.bykv.p040vk.openvk.preload.p062b.p064b.AbstractC5571a
                                    /* JADX INFO: renamed from: b */
                                    public final <T> void mo55979b(InterfaceC5570b<T> interfaceC5570b, AbstractC5574d abstractC5574d) {
                                        super.mo55979b(interfaceC5570b, abstractC5574d);
                                        try {
                                            c5598b.f62731p.put(abstractC5574d.getClass().getSimpleName() + "onEnd", "");
                                        } catch (Throwable unused) {
                                        }
                                    }

                                    @Override // com.bykv.p040vk.openvk.preload.p062b.p064b.AbstractC5571a
                                    /* JADX INFO: renamed from: b */
                                    public final <T> void mo55980b(InterfaceC5570b<T> interfaceC5570b, AbstractC5574d abstractC5574d, Throwable th) {
                                        super.mo55980b(interfaceC5570b, abstractC5574d, th);
                                        try {
                                            c5598b.f62731p.put(abstractC5574d.getClass().getSimpleName() + "onChainException", th.toString());
                                        } catch (Throwable unused) {
                                        }
                                    }

                                    @Override // com.bykv.p040vk.openvk.preload.p062b.p064b.AbstractC5571a
                                    /* JADX INFO: renamed from: c */
                                    public final <T> void mo55981c(InterfaceC5570b<T> interfaceC5570b, AbstractC5574d abstractC5574d) {
                                        super.mo55981c(interfaceC5570b, abstractC5574d);
                                        Pair pair = (Pair) interfaceC5570b.mo55974a(C5636i.class);
                                        if (abstractC5637a != null) {
                                            Object obj = pair.first;
                                            ((Long) pair.second).longValue();
                                        }
                                    }
                                };
                                arrayList.add(aVarM55989a25.m55990a());
                                anonymousClass1 = this;
                                try {
                                    Object objMo55975a = C5573c.m55984a(arrayList, null, null).mo55975a(str);
                                    Object[] objArr10 = new Object[2];
                                    objArr10[0] = "update finished";
                                    try {
                                        objArr10[1] = objMo55975a;
                                        str2 = "gecko-debug-tag";
                                        try {
                                            GeckoLogger.m56087d(str2, objArr10);
                                            if (abstractC5591b3 != null) {
                                                abstractC5591b3.mo56009a();
                                            }
                                            C5598b c5598b4 = C5588a.this.f62683c;
                                            c5598b4.f62718c.upload(str3, c5598b4.f62731p);
                                            GeckoLogger.m56087d(str2, "all channel update finished");
                                        } catch (Exception e3) {
                                            e = e3;
                                            Exception exc = e;
                                            try {
                                                JSONObject jSONObject = new JSONObject();
                                                jSONObject.put("success", false);
                                                jSONObject.put(NotificationCompat.CATEGORY_MESSAGE, exc.toString());
                                                jSONObject.put("code", 2);
                                                C5588a.this.f62683c.f62731p = jSONObject;
                                            } catch (Throwable unused) {
                                            }
                                            try {
                                                GeckoLogger.m56090w(str2, "Gecko update failed:", exc);
                                                if (abstractC5591b3 != null) {
                                                    abstractC5591b3.mo56009a();
                                                }
                                                C5598b c5598b5 = C5588a.this.f62683c;
                                                c5598b5.f62718c.upload(str3, c5598b5.f62731p);
                                                GeckoLogger.m56087d(str2, "all channel update finished");
                                            } catch (Throwable th) {
                                                th = th;
                                                Throwable th2 = th;
                                                if (abstractC5591b3 != null) {
                                                    abstractC5591b3.mo56009a();
                                                }
                                                C5598b c5598b6 = C5588a.this.f62683c;
                                                c5598b6.f62718c.upload(str3, c5598b6.f62731p);
                                                GeckoLogger.m56087d(str2, "all channel update finished");
                                                throw th2;
                                            }
                                        } catch (Throwable th3) {
                                            th = th3;
                                            str3 = str3;
                                            Throwable th4 = th;
                                            if (abstractC5591b3 != null) {
                                                abstractC5591b3.mo56009a();
                                            }
                                            C5598b c5598b7 = C5588a.this.f62683c;
                                            c5598b7.f62718c.upload(str3, c5598b7.f62731p);
                                            GeckoLogger.m56087d(str2, "all channel update finished");
                                            throw th4;
                                        }
                                    } catch (Exception e4) {
                                        e = e4;
                                        str2 = "gecko-debug-tag";
                                        Exception exc2 = e;
                                        JSONObject jSONObject2 = new JSONObject();
                                        jSONObject2.put("success", false);
                                        jSONObject2.put(NotificationCompat.CATEGORY_MESSAGE, exc2.toString());
                                        jSONObject2.put("code", 2);
                                        C5588a.this.f62683c.f62731p = jSONObject2;
                                        GeckoLogger.m56090w(str2, "Gecko update failed:", exc2);
                                        if (abstractC5591b3 != null) {
                                            abstractC5591b3.mo56009a();
                                        }
                                        C5598b c5598b8 = C5588a.this.f62683c;
                                        c5598b8.f62718c.upload(str3, c5598b8.f62731p);
                                        GeckoLogger.m56087d(str2, "all channel update finished");
                                        c5588a2 = C5588a.this;
                                        ArrayList arrayList6 = new ArrayList();
                                        arrayList6.addAll(c5588a2.f62683c.f62720e);
                                        String strM55954a = C5609b.m56051a().f62767a.m55954a(new C5649a(arrayList6));
                                        interfaceC5648a = c5588a2.f62683c.f62717b;
                                        if (interfaceC5648a == null) {
                                        }
                                        c5588a2.f62682b.add(strM55954a);
                                    } catch (Throwable th5) {
                                        th = th5;
                                        str3 = str3;
                                        str2 = "gecko-debug-tag";
                                        Throwable th6 = th;
                                        if (abstractC5591b3 != null) {
                                            abstractC5591b3.mo56009a();
                                        }
                                        C5598b c5598b9 = C5588a.this.f62683c;
                                        c5598b9.f62718c.upload(str3, c5598b9.f62731p);
                                        GeckoLogger.m56087d(str2, "all channel update finished");
                                        throw th6;
                                    }
                                } catch (Exception e5) {
                                    e = e5;
                                } catch (Throwable th7) {
                                    th = th7;
                                }
                            } catch (Exception e6) {
                                e = e6;
                                anonymousClass1 = this;
                            } catch (Throwable th8) {
                                th = th8;
                                anonymousClass1 = this;
                            }
                        } catch (Exception e7) {
                            e = e7;
                            anonymousClass1 = this;
                        } catch (Throwable th9) {
                            th = th9;
                            anonymousClass1 = this;
                        }
                    } catch (Exception e8) {
                        e = e8;
                        anonymousClass1 = this;
                    } catch (Throwable th10) {
                        th = th10;
                        anonymousClass1 = this;
                    }
                } catch (Exception e9) {
                    e = e9;
                    anonymousClass1 = this;
                    abstractC5591b3 = abstractC5591b2;
                } catch (Throwable th11) {
                    th = th11;
                    anonymousClass1 = this;
                    abstractC5591b3 = abstractC5591b2;
                }
                c5588a2 = C5588a.this;
                ArrayList arrayList7 = new ArrayList();
                arrayList7.addAll(c5588a2.f62683c.f62720e);
                try {
                    String strM55954a2 = C5609b.m56051a().f62767a.m55954a(new C5649a(arrayList7));
                    interfaceC5648a = c5588a2.f62683c.f62717b;
                    if (!(interfaceC5648a == null && interfaceC5648a.m56082a()) && c5588a2.f62682b.size() < 10) {
                        c5588a2.f62682b.add(strM55954a2);
                    }
                } catch (Throwable unused2) {
                }
            }
        });
    }

    public void releaseGeckoResLoader(ILoader iLoader) {
        C5607c.m56039a();
        C5607c.m56043a(iLoader);
    }
}
