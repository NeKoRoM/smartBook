package com.bytedance.sdk.component.p129vc.YFl.YFl;

import android.text.TextUtils;
import com.bytedance.sdk.component.p129vc.YFl.AlY.YFl;
import com.bytedance.sdk.component.p129vc.YFl.p131Sg.AlY;
import com.bytedance.sdk.component.p129vc.YFl.p135tN.C6172Sg;
import com.bytedance.sdk.component.p129vc.YFl.qsH;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;

/* JADX INFO: renamed from: com.bytedance.sdk.component.vc.YFl.YFl.Sg */
/* JADX INFO: loaded from: classes14.dex */
public class C6155Sg extends YFl {

    /* JADX INFO: renamed from: Sg */
    private final C6168tN f64742Sg;
    private final AlY YFl;

    /* JADX INFO: renamed from: tN */
    private final Queue<String> f64743tN;

    public C6155Sg() {
        ConcurrentLinkedQueue concurrentLinkedQueue = new ConcurrentLinkedQueue();
        this.f64743tN = concurrentLinkedQueue;
        this.YFl = new C6169vc(concurrentLinkedQueue);
        this.f64742Sg = new C6168tN();
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0018 A[Catch: all -> 0x0051, TryCatch #0 {all -> 0x0051, blocks: (B:3:0x0001, B:5:0x0009, B:7:0x000f, B:66:0x014b, B:69:0x0152, B:70:0x0156, B:72:0x015c, B:76:0x016e, B:11:0x0018, B:13:0x002b, B:15:0x0031, B:16:0x003d, B:18:0x0043, B:21:0x0054, B:22:0x005f, B:24:0x0065, B:25:0x006f, B:27:0x0075, B:29:0x0085, B:30:0x008d, B:31:0x0091, B:33:0x0097, B:34:0x00a5, B:35:0x00b0, B:37:0x00b6, B:38:0x00c4, B:39:0x00c9, B:41:0x00d2, B:43:0x00d8, B:44:0x00db, B:46:0x00e3, B:48:0x00e9, B:49:0x00f2, B:51:0x00f8, B:52:0x0106, B:54:0x010f, B:55:0x0113, B:57:0x0119, B:59:0x0125, B:60:0x0129, B:61:0x0134, B:63:0x013a), top: B:81:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:13:0x002b A[Catch: all -> 0x0051, TryCatch #0 {all -> 0x0051, blocks: (B:3:0x0001, B:5:0x0009, B:7:0x000f, B:66:0x014b, B:69:0x0152, B:70:0x0156, B:72:0x015c, B:76:0x016e, B:11:0x0018, B:13:0x002b, B:15:0x0031, B:16:0x003d, B:18:0x0043, B:21:0x0054, B:22:0x005f, B:24:0x0065, B:25:0x006f, B:27:0x0075, B:29:0x0085, B:30:0x008d, B:31:0x0091, B:33:0x0097, B:34:0x00a5, B:35:0x00b0, B:37:0x00b6, B:38:0x00c4, B:39:0x00c9, B:41:0x00d2, B:43:0x00d8, B:44:0x00db, B:46:0x00e3, B:48:0x00e9, B:49:0x00f2, B:51:0x00f8, B:52:0x0106, B:54:0x010f, B:55:0x0113, B:57:0x0119, B:59:0x0125, B:60:0x0129, B:61:0x0134, B:63:0x013a), top: B:81:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:15:0x0031 A[Catch: all -> 0x0051, TryCatch #0 {all -> 0x0051, blocks: (B:3:0x0001, B:5:0x0009, B:7:0x000f, B:66:0x014b, B:69:0x0152, B:70:0x0156, B:72:0x015c, B:76:0x016e, B:11:0x0018, B:13:0x002b, B:15:0x0031, B:16:0x003d, B:18:0x0043, B:21:0x0054, B:22:0x005f, B:24:0x0065, B:25:0x006f, B:27:0x0075, B:29:0x0085, B:30:0x008d, B:31:0x0091, B:33:0x0097, B:34:0x00a5, B:35:0x00b0, B:37:0x00b6, B:38:0x00c4, B:39:0x00c9, B:41:0x00d2, B:43:0x00d8, B:44:0x00db, B:46:0x00e3, B:48:0x00e9, B:49:0x00f2, B:51:0x00f8, B:52:0x0106, B:54:0x010f, B:55:0x0113, B:57:0x0119, B:59:0x0125, B:60:0x0129, B:61:0x0134, B:63:0x013a), top: B:81:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:18:0x0043 A[Catch: all -> 0x0051, LOOP:1: B:16:0x003d->B:18:0x0043, LOOP_END, TryCatch #0 {all -> 0x0051, blocks: (B:3:0x0001, B:5:0x0009, B:7:0x000f, B:66:0x014b, B:69:0x0152, B:70:0x0156, B:72:0x015c, B:76:0x016e, B:11:0x0018, B:13:0x002b, B:15:0x0031, B:16:0x003d, B:18:0x0043, B:21:0x0054, B:22:0x005f, B:24:0x0065, B:25:0x006f, B:27:0x0075, B:29:0x0085, B:30:0x008d, B:31:0x0091, B:33:0x0097, B:34:0x00a5, B:35:0x00b0, B:37:0x00b6, B:38:0x00c4, B:39:0x00c9, B:41:0x00d2, B:43:0x00d8, B:44:0x00db, B:46:0x00e3, B:48:0x00e9, B:49:0x00f2, B:51:0x00f8, B:52:0x0106, B:54:0x010f, B:55:0x0113, B:57:0x0119, B:59:0x0125, B:60:0x0129, B:61:0x0134, B:63:0x013a), top: B:81:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:24:0x0065 A[Catch: all -> 0x0051, TryCatch #0 {all -> 0x0051, blocks: (B:3:0x0001, B:5:0x0009, B:7:0x000f, B:66:0x014b, B:69:0x0152, B:70:0x0156, B:72:0x015c, B:76:0x016e, B:11:0x0018, B:13:0x002b, B:15:0x0031, B:16:0x003d, B:18:0x0043, B:21:0x0054, B:22:0x005f, B:24:0x0065, B:25:0x006f, B:27:0x0075, B:29:0x0085, B:30:0x008d, B:31:0x0091, B:33:0x0097, B:34:0x00a5, B:35:0x00b0, B:37:0x00b6, B:38:0x00c4, B:39:0x00c9, B:41:0x00d2, B:43:0x00d8, B:44:0x00db, B:46:0x00e3, B:48:0x00e9, B:49:0x00f2, B:51:0x00f8, B:52:0x0106, B:54:0x010f, B:55:0x0113, B:57:0x0119, B:59:0x0125, B:60:0x0129, B:61:0x0134, B:63:0x013a), top: B:81:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:27:0x0075 A[Catch: all -> 0x0051, TryCatch #0 {all -> 0x0051, blocks: (B:3:0x0001, B:5:0x0009, B:7:0x000f, B:66:0x014b, B:69:0x0152, B:70:0x0156, B:72:0x015c, B:76:0x016e, B:11:0x0018, B:13:0x002b, B:15:0x0031, B:16:0x003d, B:18:0x0043, B:21:0x0054, B:22:0x005f, B:24:0x0065, B:25:0x006f, B:27:0x0075, B:29:0x0085, B:30:0x008d, B:31:0x0091, B:33:0x0097, B:34:0x00a5, B:35:0x00b0, B:37:0x00b6, B:38:0x00c4, B:39:0x00c9, B:41:0x00d2, B:43:0x00d8, B:44:0x00db, B:46:0x00e3, B:48:0x00e9, B:49:0x00f2, B:51:0x00f8, B:52:0x0106, B:54:0x010f, B:55:0x0113, B:57:0x0119, B:59:0x0125, B:60:0x0129, B:61:0x0134, B:63:0x013a), top: B:81:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x0097 A[Catch: all -> 0x0051, LOOP:4: B:31:0x0091->B:33:0x0097, LOOP_END, TryCatch #0 {all -> 0x0051, blocks: (B:3:0x0001, B:5:0x0009, B:7:0x000f, B:66:0x014b, B:69:0x0152, B:70:0x0156, B:72:0x015c, B:76:0x016e, B:11:0x0018, B:13:0x002b, B:15:0x0031, B:16:0x003d, B:18:0x0043, B:21:0x0054, B:22:0x005f, B:24:0x0065, B:25:0x006f, B:27:0x0075, B:29:0x0085, B:30:0x008d, B:31:0x0091, B:33:0x0097, B:34:0x00a5, B:35:0x00b0, B:37:0x00b6, B:38:0x00c4, B:39:0x00c9, B:41:0x00d2, B:43:0x00d8, B:44:0x00db, B:46:0x00e3, B:48:0x00e9, B:49:0x00f2, B:51:0x00f8, B:52:0x0106, B:54:0x010f, B:55:0x0113, B:57:0x0119, B:59:0x0125, B:60:0x0129, B:61:0x0134, B:63:0x013a), top: B:81:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x00b6 A[Catch: all -> 0x0051, LOOP:5: B:35:0x00b0->B:37:0x00b6, LOOP_END, TryCatch #0 {all -> 0x0051, blocks: (B:3:0x0001, B:5:0x0009, B:7:0x000f, B:66:0x014b, B:69:0x0152, B:70:0x0156, B:72:0x015c, B:76:0x016e, B:11:0x0018, B:13:0x002b, B:15:0x0031, B:16:0x003d, B:18:0x0043, B:21:0x0054, B:22:0x005f, B:24:0x0065, B:25:0x006f, B:27:0x0075, B:29:0x0085, B:30:0x008d, B:31:0x0091, B:33:0x0097, B:34:0x00a5, B:35:0x00b0, B:37:0x00b6, B:38:0x00c4, B:39:0x00c9, B:41:0x00d2, B:43:0x00d8, B:44:0x00db, B:46:0x00e3, B:48:0x00e9, B:49:0x00f2, B:51:0x00f8, B:52:0x0106, B:54:0x010f, B:55:0x0113, B:57:0x0119, B:59:0x0125, B:60:0x0129, B:61:0x0134, B:63:0x013a), top: B:81:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:85:0x0085 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:89:? A[LOOP:3: B:25:0x006f->B:89:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.sdk.component.p129vc.YFl.YFl.AlY
    public synchronized List<YFl> YFl(int i3, int i4, List<String> list) {
        List list2;
        List<YFl> listM57649Sg;
        HashMap map;
        ArrayList arrayList;
        Iterator it;
        Iterator it2;
        try {
            List<YFl> listYFl = this.YFl.YFl(i3, i4, list);
            if (listYFl == null || listYFl.size() == 0) {
                ArrayList<String> arrayList2 = new ArrayList(this.f64743tN);
                if (list != null && !list.isEmpty()) {
                    arrayList2.addAll(list);
                }
                List<YFl> listYFl2 = this.f64742Sg.YFl(i3, i4, arrayList2);
                if (listYFl2 != null && listYFl2.size() != 0) {
                    HashMap map2 = new HashMap();
                    for (YFl yFl : listYFl2) {
                        map2.put(yFl.mo57532tN(), yFl);
                    }
                    arrayList2.size();
                    if (arrayList2.size() != 0) {
                        for (String str : arrayList2) {
                            if (map2.get(str) != null) {
                                map2.remove(str);
                            }
                        }
                    }
                    listYFl2.clear();
                    Iterator it3 = map2.keySet().iterator();
                    while (it3.hasNext()) {
                        listYFl2.add(map2.get((String) it3.next()));
                    }
                }
                list2 = listYFl2;
            } else {
                listYFl.size();
                if (i3 != 1) {
                    list2 = listYFl;
                    if (i3 == 2) {
                        listM57649Sg = this.f64742Sg.m57649Sg((YFl) listYFl.get(0), listYFl.size());
                        list2 = listYFl;
                        if (listM57649Sg != null) {
                            list2 = listYFl;
                            if (listM57649Sg.size() != 0) {
                                listM57649Sg.size();
                                map = new HashMap();
                                for (YFl yFl2 : listM57649Sg) {
                                    map.put(yFl2.mo57532tN(), yFl2);
                                }
                                arrayList = new ArrayList(this.f64743tN);
                                for (YFl yFl3 : listM57649Sg) {
                                    it2 = arrayList.iterator();
                                    while (it2.hasNext()) {
                                        if (TextUtils.equals(yFl3.mo57532tN(), (String) it2.next())) {
                                            map.remove(yFl3.mo57532tN());
                                            break;
                                        }
                                    }
                                }
                                for (YFl yFl4 : listYFl) {
                                    map.put(yFl4.mo57532tN(), yFl4);
                                }
                                listYFl.clear();
                                it = map.keySet().iterator();
                                while (it.hasNext()) {
                                    listYFl.add(map.get((String) it.next()));
                                }
                                listM57649Sg.clear();
                                list2 = listYFl;
                            }
                        }
                    }
                } else {
                    listM57649Sg = this.f64742Sg.m57649Sg((YFl) listYFl.get(0), listYFl.size());
                    list2 = listYFl;
                    if (listM57649Sg != null) {
                        list2 = listYFl;
                        if (listM57649Sg.size() != 0) {
                            listM57649Sg.size();
                            map = new HashMap();
                            while (r9.hasNext()) {
                                map.put(yFl2.mo57532tN(), yFl2);
                            }
                            arrayList = new ArrayList(this.f64743tN);
                            while (r1.hasNext()) {
                                it2 = arrayList.iterator();
                                while (it2.hasNext()) {
                                    if (TextUtils.equals(yFl3.mo57532tN(), (String) it2.next())) {
                                        map.remove(yFl3.mo57532tN());
                                        break;
                                        break;
                                    }
                                }
                            }
                            while (r9.hasNext()) {
                                map.put(yFl4.mo57532tN(), yFl4);
                            }
                            listYFl.clear();
                            it = map.keySet().iterator();
                            while (it.hasNext()) {
                                listYFl.add(map.get((String) it.next()));
                            }
                            listM57649Sg.clear();
                            list2 = listYFl;
                        }
                    }
                }
            }
            if (list2 != null && !list2.isEmpty()) {
                Iterator it4 = list2.iterator();
                while (it4.hasNext()) {
                    this.f64743tN.offer(((YFl) it4.next()).mo57532tN());
                }
                return list2;
            }
            return new ArrayList();
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.bytedance.sdk.component.p129vc.YFl.YFl.AlY
    public void YFl(int i3, long j3) {
        this.f64742Sg.YFl(i3, j3);
        this.YFl.YFl(i3, j3);
    }

    @Override // com.bytedance.sdk.component.p129vc.YFl.YFl.AlY
    public synchronized void YFl(int i3, List<YFl> list) {
        try {
            Iterator<YFl> it = list.iterator();
            while (it.hasNext()) {
                this.f64743tN.remove(it.next().mo57532tN());
            }
            AlY alY = this.YFl;
            if (alY != null) {
                alY.YFl(i3, list);
            }
            C6168tN c6168tN = this.f64742Sg;
            if (c6168tN != null) {
                c6168tN.YFl(i3, list);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.bytedance.sdk.component.p129vc.YFl.YFl.AlY
    public synchronized void YFl(YFl yFl, int i3) {
        AlY alY;
        if (i3 != 5) {
            try {
                if (qsH.DSW().rkt().YFl(qsH.DSW().m57661vc()) && (alY = this.YFl) != null && yFl != null) {
                    alY.YFl(yFl, i3);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        C6168tN c6168tN = this.f64742Sg;
        if (c6168tN != null && yFl != null) {
            c6168tN.YFl(yFl, i3);
        }
    }

    @Override // com.bytedance.sdk.component.p129vc.YFl.YFl.AlY
    public synchronized boolean YFl(int i3, boolean z2) {
        if (this.YFl.YFl(i3, z2)) {
            C6172Sg.YFl(AlY.AlY.m57591pq(), 1);
            return true;
        }
        if ((i3 != 1 && i3 != 2) || !this.f64742Sg.YFl(i3, z2)) {
            return false;
        }
        C6172Sg.YFl(AlY.AlY.m57589mn(), 1);
        return true;
    }
}
