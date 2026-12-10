package com.bykv.p040vk.openvk.preload.geckox.p081g;

import com.bykv.p040vk.openvk.preload.geckox.utils.FileLock;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: renamed from: com.bykv.vk.openvk.preload.geckox.g.b */
/* JADX INFO: loaded from: classes3.dex */
public final class C5645b {

    /* JADX INFO: renamed from: a */
    private static final Map<String, Lock> f62809a = new HashMap();

    /* JADX INFO: renamed from: b */
    private static ReentrantLock f62810b = new ReentrantLock();

    /* JADX INFO: renamed from: c */
    private String f62811c;

    /* JADX INFO: renamed from: d */
    private FileLock f62812d;

    private C5645b(String str, FileLock fileLock) {
        this.f62811c = str;
        this.f62812d = fileLock;
    }

    /* JADX INFO: renamed from: a */
    public static C5645b m56073a(String str) throws Exception {
        f62810b.lock();
        try {
            FileLock fileLockM56107a = FileLock.m56107a(str);
            Map<String, Lock> map = f62809a;
            Lock reentrantLock = map.get(str);
            if (reentrantLock == null) {
                reentrantLock = new ReentrantLock();
                map.put(str, reentrantLock);
            }
            reentrantLock.lock();
            return new C5645b(str, fileLockM56107a);
        } catch (Exception e3) {
            f62810b.unlock();
            throw e3;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m56074a() {
        try {
            this.f62812d.m56112a();
            this.f62812d.m56113b();
            Lock lock = f62809a.get(this.f62811c);
            if (lock != null) {
                lock.unlock();
            }
        } finally {
            f62810b.unlock();
        }
    }
}
