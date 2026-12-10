package com.bykv.p040vk.openvk.preload.geckox.p081g;

import com.bykv.p040vk.openvk.preload.geckox.utils.C5658b;
import com.bykv.p040vk.openvk.preload.geckox.utils.FileLock;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: renamed from: com.bykv.vk.openvk.preload.geckox.g.a */
/* JADX INFO: loaded from: classes.dex */
public final class C5644a {

    /* JADX INFO: renamed from: a */
    private static final Map<String, Lock> f62806a = new HashMap();

    /* JADX INFO: renamed from: b */
    private FileLock f62807b;

    /* JADX INFO: renamed from: c */
    private String f62808c;

    private C5644a(String str, FileLock fileLock) {
        this.f62808c = str;
        this.f62807b = fileLock;
    }

    /* JADX INFO: renamed from: a */
    public static C5644a m56071a(String str) throws Exception {
        Map<String, Lock> map = f62806a;
        synchronized (map) {
            try {
                Lock reentrantLock = map.get(str);
                if (reentrantLock == null) {
                    reentrantLock = new ReentrantLock();
                    map.put(str, reentrantLock);
                }
                if (!reentrantLock.tryLock()) {
                    return null;
                }
                try {
                    FileLock fileLockM56110c = FileLock.m56110c(str);
                    if (fileLockM56110c == null) {
                        reentrantLock.unlock();
                        return null;
                    }
                    return new C5644a(str, fileLockM56110c);
                } catch (Exception e3) {
                    reentrantLock.lock();
                    C5658b.m56119a(new RuntimeException(e3));
                    return null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m56072a() {
        Map<String, Lock> map = f62806a;
        synchronized (map) {
            try {
                try {
                    this.f62807b.m56112a();
                    this.f62807b.m56113b();
                    map.get(this.f62808c).unlock();
                } catch (Throwable th) {
                    f62806a.get(this.f62808c).unlock();
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
