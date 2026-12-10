package com.bykv.p040vk.openvk.preload.geckox.p081g;

import android.os.Process;
import android.util.Pair;
import com.bykv.p040vk.openvk.preload.geckox.utils.C5659c;
import com.bykv.p040vk.openvk.preload.geckox.utils.ExecutorC5661e;
import com.bykv.p040vk.openvk.preload.geckox.utils.FileLock;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: renamed from: com.bykv.vk.openvk.preload.geckox.g.c */
/* JADX INFO: loaded from: classes7.dex */
public final class C5646c {

    /* JADX INFO: renamed from: a */
    private static final Map<String, Pair<FileLock, AtomicLong>> f62813a = new HashMap();

    /* JADX INFO: renamed from: a */
    public static void m56075a(String str) throws Exception {
        Map<String, Pair<FileLock, AtomicLong>> map = f62813a;
        synchronized (map) {
            try {
                Pair<FileLock, AtomicLong> pair = map.get(str);
                if (pair == null) {
                    Pair<FileLock, AtomicLong> pair2 = new Pair<>(FileLock.m56108a(str, Process.myPid()), new AtomicLong(0L));
                    map.put(str, pair2);
                    pair = pair2;
                }
                ((AtomicLong) pair.second).incrementAndGet();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m56076b(String str) throws Exception {
        Map<String, Pair<FileLock, AtomicLong>> map = f62813a;
        synchronized (map) {
            try {
                Pair<FileLock, AtomicLong> pair = map.get(str);
                if (pair == null) {
                    throw new RuntimeException("using.lock illegal state");
                }
                long jDecrementAndGet = ((AtomicLong) pair.second).decrementAndGet();
                if (jDecrementAndGet < 0) {
                    throw new RuntimeException("using.lock count illegal");
                }
                if (jDecrementAndGet == 0) {
                    ((FileLock) pair.first).m56112a();
                    map.remove(str);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m56077c(String str) throws Exception {
        Map<String, Pair<FileLock, AtomicLong>> map = f62813a;
        synchronized (map) {
            try {
                FileLock fileLockM56109b = FileLock.m56109b(str);
                if (fileLockM56109b == null) {
                    return;
                }
                Pair<FileLock, AtomicLong> pair = map.get(str);
                if (pair != null && ((AtomicLong) pair.second).get() != 0) {
                    fileLockM56109b.m56112a();
                    FileLock.m56108a(str, Process.myPid());
                    return;
                }
                File parentFile = new File(str).getParentFile();
                final File file = new File(parentFile.getAbsolutePath() + "--pending-delete");
                if (parentFile.renameTo(file)) {
                    fileLockM56109b.m56112a();
                    fileLockM56109b.m56113b();
                    ExecutorC5661e.m56127a().execute(new Runnable() { // from class: com.bykv.vk.openvk.preload.geckox.g.c.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            C5659c.m56122a(file);
                        }
                    });
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
