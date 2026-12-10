package com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p042Sg.YFl;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p042Sg.AlY;
import com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p042Sg.C5481wN;
import com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p042Sg.p043Sg.C5469tN;
import com.bytedance.sdk.component.qsH.C6119vc;
import com.bytedance.sdk.component.qsH.qsH;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: renamed from: com.bykv.vk.openvk.YFl.YFl.Sg.Sg.YFl.tN */
/* JADX INFO: loaded from: classes4.dex */
public class C5472tN extends com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p042Sg.YFl.YFl {

    /* JADX INFO: renamed from: a */
    public final File f62133a;

    /* JADX INFO: renamed from: b */
    private final LinkedHashMap f62134b = new LinkedHashMap(0, 0.75f, true);

    /* JADX INFO: renamed from: c */
    private final ReentrantReadWriteLock f62135c;

    /* JADX INFO: renamed from: d */
    private final ReentrantReadWriteLock.ReadLock f62136d;

    /* JADX INFO: renamed from: e */
    private final ReentrantReadWriteLock.WriteLock f62137e;

    /* JADX INFO: renamed from: f */
    private final Set f62138f;

    /* JADX INFO: renamed from: g */
    private volatile long f62139g;

    /* JADX INFO: renamed from: h */
    private volatile float f62140h;

    /* JADX INFO: renamed from: i */
    private final Sg f62141i;

    /* JADX INFO: renamed from: j */
    private final Runnable f62142j;

    /* JADX INFO: renamed from: k */
    private final Handler f62143k;

    /* JADX INFO: renamed from: com.bykv.vk.openvk.YFl.YFl.Sg.Sg.YFl.tN$Sg */
    /* JADX INFO: loaded from: classes12.dex */
    private static final class Sg {

        /* JADX INFO: renamed from: a */
        private final Map f62152a;

        private Sg() {
            this.f62152a = new HashMap();
        }

        /* JADX INFO: renamed from: a */
        synchronized void m55491a(String str) {
            Integer num;
            if (!TextUtils.isEmpty(str) && (num = (Integer) this.f62152a.get(str)) != null) {
                if (num.intValue() == 1) {
                    this.f62152a.remove(str);
                    return;
                }
                this.f62152a.put(str, Integer.valueOf(num.intValue() - 1));
            }
        }

        /* JADX INFO: renamed from: b */
        synchronized void m55492b(String str) {
            if (!TextUtils.isEmpty(str)) {
                Integer num = (Integer) this.f62152a.get(str);
                if (num == null) {
                    this.f62152a.put(str, 1);
                    return;
                }
                this.f62152a.put(str, Integer.valueOf(num.intValue() + 1));
            }
        }

        /* JADX INFO: renamed from: c */
        synchronized boolean m55493c(String str) {
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            return this.f62152a.containsKey(str);
        }
    }

    /* JADX INFO: renamed from: com.bykv.vk.openvk.YFl.YFl.Sg.Sg.YFl.tN$YFl */
    /* JADX INFO: loaded from: classes3.dex */
    public interface YFl {
        void YFl(String str);

        /* JADX INFO: renamed from: a */
        void mo55494a(Set set);
    }

    public C5472tN(File file) throws IOException {
        String str;
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.f62135c = reentrantReadWriteLock;
        this.f62136d = reentrantReadWriteLock.readLock();
        this.f62137e = reentrantReadWriteLock.writeLock();
        this.f62138f = Collections.newSetFromMap(new ConcurrentHashMap());
        this.f62139g = 104857600L;
        this.f62140h = 0.5f;
        this.f62141i = new Sg();
        this.f62142j = new Runnable() { // from class: com.bykv.vk.openvk.YFl.YFl.Sg.Sg.YFl.tN.1
            @Override // java.lang.Runnable
            public void run() {
                C6119vc.m57448Sg(new qsH("cleanupCmd", 1) { // from class: com.bykv.vk.openvk.YFl.YFl.Sg.Sg.YFl.tN.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        C5472tN c5472tN = C5472tN.this;
                        c5472tN.m55481f(c5472tN.f62139g);
                    }
                });
            }
        };
        this.f62143k = new Handler(Looper.getMainLooper());
        if (file != null && file.exists() && file.isDirectory() && file.canRead() && file.canWrite()) {
            this.f62133a = file;
            C6119vc.m57448Sg(new qsH("DiskLruCache", 5) { // from class: com.bykv.vk.openvk.YFl.YFl.Sg.Sg.YFl.tN.2
                @Override // java.lang.Runnable
                public void run() {
                    C5472tN.this.m55480e();
                }
            });
            return;
        }
        if (file == null) {
            str = " dir null";
        } else {
            str = "exists: " + file.exists() + ", isDirectory: " + file.isDirectory() + ", canRead: " + file.canRead() + ", canWrite: " + file.canWrite();
        }
        throw new IOException("dir error!  ".concat(String.valueOf(str)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public void m55480e() {
        this.f62137e.lock();
        try {
            File[] fileArrListFiles = this.f62133a.listFiles();
            if (fileArrListFiles != null && fileArrListFiles.length > 0) {
                final HashMap map = new HashMap(fileArrListFiles.length);
                ArrayList<File> arrayList = new ArrayList(fileArrListFiles.length);
                for (File file : fileArrListFiles) {
                    if (file.isFile()) {
                        arrayList.add(file);
                        map.put(file, Long.valueOf(file.lastModified()));
                    }
                }
                Collections.sort(arrayList, new Comparator<File>() { // from class: com.bykv.vk.openvk.YFl.YFl.Sg.Sg.YFl.tN.3
                    @Override // java.util.Comparator
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public int compare(File file2, File file3) {
                        long jLongValue = ((Long) map.get(file2)).longValue() - ((Long) map.get(file3)).longValue();
                        if (jLongValue < 0) {
                            return -1;
                        }
                        return jLongValue > 0 ? 1 : 0;
                    }
                });
                for (File file2 : arrayList) {
                    this.f62134b.put(m55484i(file2), file2);
                }
            }
            this.f62137e.unlock();
            m55486n();
        } catch (Throwable th) {
            this.f62137e.unlock();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public void m55481f(long j3) {
        HashSet hashSet;
        final HashSet hashSet2 = new HashSet();
        this.f62137e.lock();
        try {
            Iterator it = this.f62134b.entrySet().iterator();
            long length = 0;
            while (it.hasNext()) {
                length += ((File) ((Map.Entry) it.next()).getValue()).length();
            }
            if (length <= j3) {
                this.f62137e.unlock();
                return;
            }
            long j4 = (long) (j3 * this.f62140h);
            hashSet = new HashSet();
            try {
                for (Map.Entry entry : this.f62134b.entrySet()) {
                    File file = (File) entry.getValue();
                    if (file == null || !file.exists()) {
                        hashSet.add(entry.getKey());
                    } else if (!this.f62141i.m55493c(m55484i(file))) {
                        long length2 = file.length();
                        File file2 = new File(file.getAbsolutePath() + "-tmp");
                        if (file.renameTo(file2)) {
                            hashSet2.add(file2);
                            length -= length2;
                            hashSet.add(entry.getKey());
                        }
                    }
                    if (length <= j4) {
                        break;
                    }
                }
                Iterator it2 = hashSet.iterator();
                while (it2.hasNext()) {
                    this.f62134b.remove((String) it2.next());
                }
            } catch (Throwable unused) {
            }
        } catch (Throwable unused2) {
            hashSet = null;
        }
        this.f62137e.unlock();
        Iterator it3 = this.f62138f.iterator();
        while (it3.hasNext()) {
            ((YFl) it3.next()).mo55494a(hashSet);
        }
        C6119vc.m57448Sg(new qsH("trimSize", 1) { // from class: com.bykv.vk.openvk.YFl.YFl.Sg.Sg.YFl.tN.5
            @Override // java.lang.Runnable
            public void run() {
                Iterator it4 = hashSet2.iterator();
                while (it4.hasNext()) {
                    try {
                        ((File) it4.next()).delete();
                    } catch (Throwable unused3) {
                    }
                }
            }
        });
    }

    /* JADX INFO: renamed from: i */
    private String m55484i(File file) {
        return file.getName();
    }

    /* JADX INFO: renamed from: n */
    private void m55486n() {
        this.f62143k.removeCallbacks(this.f62142j);
        this.f62143k.postDelayed(this.f62142j, 10000L);
    }

    @Override // com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p042Sg.YFl.YFl
    /* JADX INFO: renamed from: a */
    public File mo55476a(String str) {
        if (!this.f62136d.tryLock()) {
            return null;
        }
        File file = (File) this.f62134b.get(str);
        this.f62136d.unlock();
        return file;
    }

    @Override // com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p042Sg.YFl.YFl
    /* JADX INFO: renamed from: b */
    public void mo55478b(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f62141i.m55491a(str);
    }

    @Override // com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p042Sg.YFl.YFl
    /* JADX INFO: renamed from: c */
    public void mo55479c(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f62141i.m55492b(str);
    }

    @Override // com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p042Sg.YFl.YFl
    /* JADX INFO: renamed from: d */
    public File mo55477d(String str) {
        this.f62136d.lock();
        File file = (File) this.f62134b.get(str);
        this.f62136d.unlock();
        if (file != null) {
            return file;
        }
        File file2 = new File(this.f62133a, str);
        this.f62137e.lock();
        this.f62134b.put(str, file2);
        this.f62137e.unlock();
        Iterator it = this.f62138f.iterator();
        while (it.hasNext()) {
            ((YFl) it.next()).YFl(str);
        }
        m55486n();
        return file2;
    }

    /* JADX INFO: renamed from: j */
    public void m55487j() {
        AlY.m55401o().m55402a();
        Context contextM55547d = C5481wN.m55547d();
        if (contextM55547d != null) {
            C5469tN.m55462f(contextM55547d).m55464g(0);
        }
        this.f62143k.removeCallbacks(this.f62142j);
        C6119vc.m57448Sg(new qsH("clear", 1) { // from class: com.bykv.vk.openvk.YFl.YFl.Sg.Sg.YFl.tN.4
            @Override // java.lang.Runnable
            public void run() {
                C5472tN.this.m55481f(0L);
            }
        });
    }

    /* JADX INFO: renamed from: k */
    public void m55488k(long j3) {
        this.f62139g = j3;
        m55486n();
    }

    /* JADX INFO: renamed from: l */
    public void m55489l(YFl yFl) {
        if (yFl != null) {
            this.f62138f.add(yFl);
        }
    }
}
