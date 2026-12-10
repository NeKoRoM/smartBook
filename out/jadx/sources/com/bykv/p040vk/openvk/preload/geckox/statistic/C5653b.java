package com.bykv.p040vk.openvk.preload.geckox.statistic;

import android.content.Context;
import android.net.Uri;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import com.bykv.p040vk.openvk.preload.geckox.C5598b;
import com.bykv.p040vk.openvk.preload.geckox.model.UpdatePackage;
import com.bykv.p040vk.openvk.preload.geckox.p071d.C5632e;
import com.bykv.p040vk.openvk.preload.geckox.p071d.C5634g;
import com.bykv.p040vk.openvk.preload.geckox.p071d.C5635h;
import com.bykv.p040vk.openvk.preload.geckox.statistic.model.C5655a;
import com.bykv.p040vk.openvk.preload.geckox.statistic.model.StatisticModel;
import com.bykv.p040vk.openvk.preload.geckox.utils.C5664h;
import com.bykv.p040vk.openvk.preload.p062b.AbstractC5574d;
import com.bykv.p040vk.openvk.preload.p062b.InterfaceC5570b;
import com.bykv.p040vk.openvk.preload.p062b.p064b.AbstractC5571a;
import java.util.Map;

/* JADX INFO: renamed from: com.bykv.vk.openvk.preload.geckox.statistic.b */
/* JADX INFO: loaded from: classes14.dex */
public final class C5653b {
    /* JADX INFO: renamed from: a */
    public static AbstractC5571a m56094a(final Context context) {
        return new AbstractC5571a() { // from class: com.bykv.vk.openvk.preload.geckox.statistic.b.4
            @Override // com.bykv.p040vk.openvk.preload.p062b.p064b.AbstractC5571a
            /* JADX INFO: renamed from: a */
            public final <T> void mo55977a(InterfaceC5570b<T> interfaceC5570b, AbstractC5574d abstractC5574d) {
                super.mo55977a(interfaceC5570b, abstractC5574d);
                Pair pair = (Pair) interfaceC5570b.mo55976b(C5634g.class);
                C5655a c5655aM56092a = C5652a.m56091a(abstractC5574d.f62652f).m56092a(((UpdatePackage) pair.second).getChannel());
                c5655aM56092a.f62874v = ((Uri) pair.first).toString();
                c5655aM56092a.f62868p = C5664h.m56130a(context);
                c5655aM56092a.f62876x = SystemClock.uptimeMillis();
                c5655aM56092a.f62870r = Long.valueOf(((UpdatePackage) pair.second).getFullPackage().getId());
                c5655aM56092a.f62855c = ((UpdatePackage) pair.second).getChannel();
                if (!TextUtils.isEmpty(((UpdatePackage) pair.second).getAccessKey())) {
                    c5655aM56092a.f62853a = ((UpdatePackage) pair.second).getAccessKey();
                }
                if (TextUtils.isEmpty(((UpdatePackage) pair.second).getGroupName())) {
                    return;
                }
                c5655aM56092a.f62854b = ((UpdatePackage) pair.second).getGroupName();
            }

            @Override // com.bykv.p040vk.openvk.preload.p062b.p064b.AbstractC5571a
            /* JADX INFO: renamed from: a */
            public final <T> void mo55978a(InterfaceC5570b<T> interfaceC5570b, AbstractC5574d abstractC5574d, Throwable th) {
                super.mo55978a(interfaceC5570b, abstractC5574d, th);
                Pair pair = (Pair) interfaceC5570b.mo55976b(C5634g.class);
                C5655a c5655aM56092a = C5652a.m56091a(abstractC5574d.f62652f).m56092a(((UpdatePackage) pair.second).getChannel());
                String string = ((Uri) pair.first).toString();
                c5655aM56092a.f62848B = false;
                c5655aM56092a.f62877y = SystemClock.uptimeMillis();
                c5655aM56092a.f62875w.add(new StatisticModel.PackageStatisticModel.DownloadFailRecords(string, th.getMessage()));
            }

            @Override // com.bykv.p040vk.openvk.preload.p062b.p064b.AbstractC5571a
            /* JADX INFO: renamed from: b */
            public final <T> void mo55979b(InterfaceC5570b<T> interfaceC5570b, AbstractC5574d abstractC5574d) {
                super.mo55979b(interfaceC5570b, abstractC5574d);
                C5655a c5655aM56092a = C5652a.m56091a(abstractC5574d.f62652f).m56092a(((UpdatePackage) ((Pair) interfaceC5570b.mo55976b(C5634g.class)).second).getChannel());
                c5655aM56092a.f62848B = true;
                c5655aM56092a.f62877y = SystemClock.uptimeMillis();
            }
        };
    }

    /* JADX INFO: renamed from: a */
    public static AbstractC5571a m56095a(final C5598b c5598b) {
        return new AbstractC5571a() { // from class: com.bykv.vk.openvk.preload.geckox.statistic.b.1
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
                    C5654c.m56099a(c5598b, C5652a.m56091a(abstractC5574d.f62652f));
                } catch (Throwable unused) {
                }
            }

            @Override // com.bykv.p040vk.openvk.preload.p062b.p064b.AbstractC5571a
            /* JADX INFO: renamed from: b */
            public final <T> void mo55979b(InterfaceC5570b<T> interfaceC5570b, AbstractC5574d abstractC5574d) {
                super.mo55979b(interfaceC5570b, abstractC5574d);
                try {
                    c5598b.f62731p.put(abstractC5574d.getClass().getSimpleName() + "onEnd", "");
                    if ((abstractC5574d instanceof C5632e) && (abstractC5574d.f62649c instanceof Map)) {
                        c5598b.f62731p.put(abstractC5574d.getClass().getSimpleName(), ((Map) abstractC5574d.f62649c).get("cca47107bfcbdb211d88f3385aeede40"));
                    }
                } catch (Throwable unused) {
                }
            }

            @Override // com.bykv.p040vk.openvk.preload.p062b.p064b.AbstractC5571a
            /* JADX INFO: renamed from: b */
            public final <T> void mo55980b(InterfaceC5570b<T> interfaceC5570b, AbstractC5574d abstractC5574d, Throwable th) {
                super.mo55980b(interfaceC5570b, abstractC5574d, th);
                try {
                    c5598b.f62731p.put(abstractC5574d.getClass().getSimpleName() + "onChainException", th.toString());
                    C5654c.m56099a(c5598b, C5652a.m56091a(abstractC5574d.f62652f));
                } catch (Throwable unused) {
                }
            }

            @Override // com.bykv.p040vk.openvk.preload.p062b.p064b.AbstractC5571a
            /* JADX INFO: renamed from: c */
            public final <T> void mo55981c(InterfaceC5570b<T> interfaceC5570b, AbstractC5574d abstractC5574d) {
                super.mo55981c(interfaceC5570b, abstractC5574d);
                try {
                    C5654c.m56099a(c5598b, C5652a.m56091a(abstractC5574d.f62652f));
                } catch (Throwable unused) {
                }
            }
        };
    }

    /* JADX INFO: renamed from: b */
    public static AbstractC5571a m56096b(final Context context) {
        return new AbstractC5571a() { // from class: com.bykv.vk.openvk.preload.geckox.statistic.b.5
            @Override // com.bykv.p040vk.openvk.preload.p062b.p064b.AbstractC5571a
            /* JADX INFO: renamed from: a */
            public final <T> void mo55977a(InterfaceC5570b<T> interfaceC5570b, AbstractC5574d abstractC5574d) {
                super.mo55977a(interfaceC5570b, abstractC5574d);
                Pair pair = (Pair) interfaceC5570b.mo55976b(C5635h.class);
                C5655a c5655aM56092a = C5652a.m56091a(abstractC5574d.f62652f).m56092a(((UpdatePackage) pair.second).getChannel());
                c5655aM56092a.f62856d = ((Uri) pair.first).toString();
                c5655aM56092a.f62868p = C5664h.m56130a(context);
                c5655aM56092a.f62858f = SystemClock.uptimeMillis();
                c5655aM56092a.f62869q = Long.valueOf(((UpdatePackage) pair.second).getPatch().getId());
                c5655aM56092a.f62870r = Long.valueOf(((UpdatePackage) pair.second).getFullPackage().getId());
                c5655aM56092a.f62855c = ((UpdatePackage) pair.second).getChannel();
            }

            @Override // com.bykv.p040vk.openvk.preload.p062b.p064b.AbstractC5571a
            /* JADX INFO: renamed from: a */
            public final <T> void mo55978a(InterfaceC5570b<T> interfaceC5570b, AbstractC5574d abstractC5574d, Throwable th) {
                super.mo55978a(interfaceC5570b, abstractC5574d, th);
                Pair pair = (Pair) interfaceC5570b.mo55976b(C5635h.class);
                C5655a c5655aM56092a = C5652a.m56091a(abstractC5574d.f62652f).m56092a(((UpdatePackage) pair.second).getChannel());
                String string = ((Uri) pair.first).toString();
                c5655aM56092a.f62860h = false;
                c5655aM56092a.f62859g = SystemClock.uptimeMillis();
                c5655aM56092a.f62857e.add(new StatisticModel.PackageStatisticModel.DownloadFailRecords(string, th.getMessage()));
            }

            @Override // com.bykv.p040vk.openvk.preload.p062b.p064b.AbstractC5571a
            /* JADX INFO: renamed from: b */
            public final <T> void mo55979b(InterfaceC5570b<T> interfaceC5570b, AbstractC5574d abstractC5574d) {
                super.mo55979b(interfaceC5570b, abstractC5574d);
                C5655a c5655aM56092a = C5652a.m56091a(abstractC5574d.f62652f).m56092a(((UpdatePackage) ((Pair) interfaceC5570b.mo55976b(C5635h.class)).second).getChannel());
                c5655aM56092a.f62860h = true;
                c5655aM56092a.f62859g = SystemClock.uptimeMillis();
            }
        };
    }
}
