package com.bykv.p040vk.openvk.YFl.YFl.p041Sg.YFl.YFl;

import android.os.Build;
import android.text.TextUtils;
import com.bykv.p040vk.openvk.YFl.YFl.YFl.YFl.InterfaceC5498Sg;
import com.bykv.p040vk.openvk.YFl.YFl.YFl.p051tN.C5501tN;
import com.bykv.p040vk.openvk.YFl.YFl.p041Sg.YFl.p047Sg.C5486Sg;
import com.bykv.p040vk.openvk.YFl.YFl.p041Sg.YFl.p047Sg.C5487tN;
import com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p049wN.C5492Sg;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes8.dex */
public class YFl implements InterfaceC5498Sg {

    /* JADX INFO: renamed from: a */
    private String f62255a = "video_reward_full";

    /* JADX INFO: renamed from: b */
    private String f62256b = "video_brand";

    /* JADX INFO: renamed from: c */
    private String f62257c = "video_splash";

    /* JADX INFO: renamed from: d */
    private String f62258d = "video_default";

    /* JADX INFO: renamed from: e */
    private String f62259e = null;

    /* JADX INFO: renamed from: f */
    private String f62260f = null;

    /* JADX INFO: renamed from: g */
    private String f62261g = null;

    /* JADX INFO: renamed from: h */
    private String f62262h = null;

    /* JADX INFO: renamed from: i */
    private String f62263i = null;

    /* JADX INFO: renamed from: a */
    private Set m55617a() {
        HashSet hashSet = new HashSet();
        for (com.bykv.p040vk.openvk.YFl.YFl.p041Sg.YFl.YFl yFl : com.bykv.p040vk.openvk.YFl.YFl.p041Sg.YFl.YFl.f62239g.values()) {
            if (yFl != null && yFl.m55598b() != null) {
                C5501tN c5501tNM55598b = yFl.m55598b();
                hashSet.add(C5492Sg.m55649a(c5501tNM55598b.m55752Sg(), c5501tNM55598b.pDU()).getAbsolutePath());
                hashSet.add(C5492Sg.m55652d(c5501tNM55598b.m55752Sg(), c5501tNM55598b.pDU()).getAbsolutePath());
            }
        }
        for (C5486Sg c5486Sg : C5487tN.f62238a.values()) {
            if (c5486Sg != null && c5486Sg.m55591g() != null) {
                C5501tN c5501tNM55591g = c5486Sg.m55591g();
                hashSet.add(C5492Sg.m55649a(c5501tNM55591g.m55752Sg(), c5501tNM55591g.pDU()).getAbsolutePath());
                hashSet.add(C5492Sg.m55652d(c5501tNM55591g.m55752Sg(), c5501tNM55591g.pDU()).getAbsolutePath());
            }
        }
        return hashSet;
    }

    /* JADX INFO: renamed from: b */
    private static void m55618b(File[] fileArr, int i3, Set set) {
        if (i3 >= 0 && fileArr != null) {
            try {
                if (fileArr.length > i3) {
                    List listAsList = Arrays.asList(fileArr);
                    Collections.sort(listAsList, new Comparator<File>() { // from class: com.bykv.vk.openvk.YFl.YFl.Sg.YFl.YFl.YFl.1
                        @Override // java.util.Comparator
                        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                        public int compare(File file, File file2) {
                            long jLastModified = file2.lastModified() - file.lastModified();
                            if (jLastModified == 0) {
                                return 0;
                            }
                            return jLastModified < 0 ? -1 : 1;
                        }
                    });
                    while (i3 < listAsList.size()) {
                        File file = (File) listAsList.get(i3);
                        if (set != null && !set.contains(file.getAbsolutePath())) {
                            ((File) listAsList.get(i3)).delete();
                        }
                        i3++;
                    }
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: c */
    private List m55619c() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new com.bykv.p040vk.openvk.YFl.YFl.YFl.YFl.YFl(new File(YFl()).listFiles(), com.bykv.p040vk.openvk.YFl.YFl.p041Sg.YFl.m55572g()));
        arrayList.add(new com.bykv.p040vk.openvk.YFl.YFl.YFl.YFl.YFl(new File(mo55621Sg()).listFiles(), com.bykv.p040vk.openvk.YFl.YFl.p041Sg.YFl.m55567b()));
        arrayList.add(new com.bykv.p040vk.openvk.YFl.YFl.YFl.YFl.YFl(new File(m55622d()).listFiles(), com.bykv.p040vk.openvk.YFl.YFl.p041Sg.YFl.m55566a()));
        arrayList.add(new com.bykv.p040vk.openvk.YFl.YFl.YFl.YFl.YFl(new File(mo55623tN()).listFiles(), com.bykv.p040vk.openvk.YFl.YFl.p041Sg.YFl.m55573h()));
        return arrayList;
    }

    @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.YFl.InterfaceC5498Sg
    public synchronized void AlY() {
        try {
            List<com.bykv.p040vk.openvk.YFl.YFl.YFl.YFl.YFl> listM55619c = m55619c();
            if (Build.VERSION.SDK_INT >= 23) {
                Set setM55617a = null;
                for (com.bykv.p040vk.openvk.YFl.YFl.YFl.YFl.YFl yFl : listM55619c) {
                    File[] fileArrM55695b = yFl.m55695b();
                    if (fileArrM55695b != null && fileArrM55695b.length >= yFl.m55694a()) {
                        if (setM55617a == null) {
                            setM55617a = m55617a();
                        }
                        int iM55694a = yFl.m55694a() - 2;
                        if (iM55694a < 0) {
                            iM55694a = 0;
                        }
                        m55618b(yFl.m55695b(), iM55694a, setM55617a);
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.YFl.InterfaceC5498Sg
    /* JADX INFO: renamed from: Sg */
    public long mo55620Sg(C5501tN c5501tN) {
        if (TextUtils.isEmpty(c5501tN.m55752Sg()) || TextUtils.isEmpty(c5501tN.pDU())) {
            return 0L;
        }
        return C5492Sg.m55650b(c5501tN.m55752Sg(), c5501tN.pDU());
    }

    @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.YFl.InterfaceC5498Sg
    /* JADX INFO: renamed from: Sg */
    public String mo55621Sg() {
        if (this.f62262h == null) {
            this.f62262h = this.f62259e + File.separator + this.f62257c;
            File file = new File(this.f62262h);
            if (!file.exists()) {
                file.mkdirs();
            }
        }
        return this.f62262h;
    }

    @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.YFl.InterfaceC5498Sg
    public String YFl() {
        if (this.f62260f == null) {
            this.f62260f = this.f62259e + File.separator + this.f62255a;
            File file = new File(this.f62260f);
            if (!file.exists()) {
                file.mkdirs();
            }
        }
        return this.f62260f;
    }

    @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.YFl.InterfaceC5498Sg
    public void YFl(String str) {
        this.f62259e = str;
    }

    @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.YFl.InterfaceC5498Sg
    public boolean YFl(C5501tN c5501tN) {
        if (TextUtils.isEmpty(c5501tN.m55752Sg()) || TextUtils.isEmpty(c5501tN.pDU())) {
            return false;
        }
        return new File(c5501tN.m55752Sg(), c5501tN.pDU()).exists();
    }

    /* JADX INFO: renamed from: d */
    public String m55622d() {
        if (this.f62261g == null) {
            this.f62261g = this.f62259e + File.separator + this.f62256b;
            File file = new File(this.f62261g);
            if (!file.exists()) {
                file.mkdirs();
            }
        }
        return this.f62261g;
    }

    @Override // com.bykv.p040vk.openvk.YFl.YFl.YFl.YFl.InterfaceC5498Sg
    /* JADX INFO: renamed from: tN */
    public String mo55623tN() {
        if (this.f62263i == null) {
            this.f62263i = this.f62259e + File.separator + this.f62258d;
            File file = new File(this.f62263i);
            if (!file.exists()) {
                file.mkdirs();
            }
        }
        return this.f62263i;
    }
}
