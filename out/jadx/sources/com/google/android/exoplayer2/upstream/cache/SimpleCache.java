package com.google.android.exoplayer2.upstream.cache;

import android.os.ConditionVariable;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import java.io.File;
import java.io.IOException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.NavigableSet;
import java.util.Random;
import java.util.TreeSet;

/* JADX INFO: loaded from: classes9.dex */
@Deprecated
public final class SimpleCache implements Cache {

    /* JADX INFO: renamed from: l */
    private static final HashSet f80330l = new HashSet();

    /* JADX INFO: renamed from: a */
    private final File f80331a;

    /* JADX INFO: renamed from: b */
    private final CacheEvictor f80332b;

    /* JADX INFO: renamed from: c */
    private final CachedContentIndex f80333c;

    /* JADX INFO: renamed from: d */
    private final CacheFileMetadataIndex f80334d;

    /* JADX INFO: renamed from: e */
    private final HashMap f80335e;

    /* JADX INFO: renamed from: f */
    private final Random f80336f;

    /* JADX INFO: renamed from: g */
    private final boolean f80337g;

    /* JADX INFO: renamed from: h */
    private long f80338h;

    /* JADX INFO: renamed from: i */
    private long f80339i;

    /* JADX INFO: renamed from: j */
    private boolean f80340j;

    /* JADX INFO: renamed from: k */
    private Cache.CacheException f80341k;

    /* JADX INFO: renamed from: com.google.android.exoplayer2.upstream.cache.SimpleCache$1 */
    /* JADX INFO: loaded from: classes2.dex */
    class C102011 extends Thread {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ ConditionVariable f80342b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ SimpleCache f80343c;

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            synchronized (this.f80343c) {
                this.f80342b.open();
                this.f80343c.m73538q();
                this.f80343c.f80332b.onCacheInitialized();
            }
        }
    }

    /* JADX INFO: renamed from: k */
    private void m73534k(SimpleCacheSpan simpleCacheSpan) {
        this.f80333c.m73491k(simpleCacheSpan.f80280b).m73463a(simpleCacheSpan);
        this.f80339i += simpleCacheSpan.f80282d;
        m73541t(simpleCacheSpan);
    }

    /* JADX INFO: renamed from: m */
    private static void m73535m(File file) throws Cache.CacheException {
        if (file.mkdirs() || file.isDirectory()) {
            return;
        }
        String str = "Failed to create cache directory: " + file;
        Log.m73736c("SimpleCache", str);
        throw new Cache.CacheException(str);
    }

    /* JADX INFO: renamed from: n */
    private static long m73536n(File file) throws IOException {
        long jNextLong = new SecureRandom().nextLong();
        long jAbs = jNextLong == Long.MIN_VALUE ? 0L : Math.abs(jNextLong);
        File file2 = new File(file, Long.toString(jAbs, 16) + ".uid");
        if (file2.createNewFile()) {
            return jAbs;
        }
        throw new IOException("Failed to create UID file: " + file2);
    }

    /* JADX INFO: renamed from: p */
    private SimpleCacheSpan m73537p(String str, long j3, long j4) {
        SimpleCacheSpan simpleCacheSpanM73467e;
        CachedContent cachedContentM73487f = this.f80333c.m73487f(str);
        if (cachedContentM73487f == null) {
            return SimpleCacheSpan.m73552h(str, j3, j4);
        }
        while (true) {
            simpleCacheSpanM73467e = cachedContentM73487f.m73467e(j3, j4);
            if (!simpleCacheSpanM73467e.f80283f || simpleCacheSpanM73467e.f80284g.length() == simpleCacheSpanM73467e.f80282d) {
                break;
            }
            m73546y();
        }
        return simpleCacheSpanM73467e;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q */
    public void m73538q() {
        if (!this.f80331a.exists()) {
            try {
                m73535m(this.f80331a);
            } catch (Cache.CacheException e3) {
                this.f80341k = e3;
                return;
            }
        }
        File[] fileArrListFiles = this.f80331a.listFiles();
        if (fileArrListFiles == null) {
            String str = "Failed to list cache directory files: " + this.f80331a;
            Log.m73736c("SimpleCache", str);
            this.f80341k = new Cache.CacheException(str);
            return;
        }
        long jM73540s = m73540s(fileArrListFiles);
        this.f80338h = jM73540s;
        if (jM73540s == -1) {
            try {
                this.f80338h = m73536n(this.f80331a);
            } catch (IOException e4) {
                String str2 = "Failed to create cache UID: " + this.f80331a;
                Log.m73737d("SimpleCache", str2, e4);
                this.f80341k = new Cache.CacheException(str2, e4);
                return;
            }
        }
        try {
            this.f80333c.m73492l(this.f80338h);
            CacheFileMetadataIndex cacheFileMetadataIndex = this.f80334d;
            if (cacheFileMetadataIndex != null) {
                cacheFileMetadataIndex.m73448e(this.f80338h);
                Map mapM73447b = this.f80334d.m73447b();
                m73539r(this.f80331a, true, fileArrListFiles, mapM73447b);
                this.f80334d.m73450g(mapM73447b.keySet());
            } else {
                m73539r(this.f80331a, true, fileArrListFiles, null);
            }
            this.f80333c.m73494p();
            try {
                this.f80333c.m73495q();
            } catch (IOException e5) {
                Log.m73737d("SimpleCache", "Storing index file failed", e5);
            }
        } catch (IOException e6) {
            String str3 = "Failed to initialize cache indices: " + this.f80331a;
            Log.m73737d("SimpleCache", str3, e6);
            this.f80341k = new Cache.CacheException(str3, e6);
        }
    }

    /* JADX INFO: renamed from: r */
    private void m73539r(File file, boolean z2, File[] fileArr, Map map) {
        long j3;
        long j4;
        if (fileArr == null || fileArr.length == 0) {
            if (z2) {
                return;
            }
            file.delete();
            return;
        }
        for (File file2 : fileArr) {
            String name = file2.getName();
            if (z2 && name.indexOf(46) == -1) {
                m73539r(file2, false, file2.listFiles(), map);
            } else if (!z2 || (!CachedContentIndex.m73482m(name) && !name.endsWith(".uid"))) {
                CacheFileMetadata cacheFileMetadata = map != null ? (CacheFileMetadata) map.remove(name) : null;
                if (cacheFileMetadata != null) {
                    j4 = cacheFileMetadata.f80274a;
                    j3 = cacheFileMetadata.f80275b;
                } else {
                    j3 = -9223372036854775807L;
                    j4 = -1;
                }
                SimpleCacheSpan simpleCacheSpanM73550e = SimpleCacheSpan.m73550e(file2, j4, j3, this.f80333c);
                if (simpleCacheSpanM73550e != null) {
                    m73534k(simpleCacheSpanM73550e);
                } else {
                    file2.delete();
                }
            }
        }
    }

    /* JADX INFO: renamed from: s */
    private static long m73540s(File[] fileArr) {
        int length = fileArr.length;
        for (int i3 = 0; i3 < length; i3++) {
            File file = fileArr[i3];
            String name = file.getName();
            if (name.endsWith(".uid")) {
                try {
                    return m73544w(name);
                } catch (NumberFormatException unused) {
                    Log.m73736c("SimpleCache", "Malformed UID file: " + file);
                    file.delete();
                }
            }
        }
        return -1L;
    }

    /* JADX INFO: renamed from: t */
    private void m73541t(SimpleCacheSpan simpleCacheSpan) {
        ArrayList arrayList = (ArrayList) this.f80335e.get(simpleCacheSpan.f80280b);
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((Cache.Listener) arrayList.get(size)).mo73220a(this, simpleCacheSpan);
            }
        }
        this.f80332b.mo73220a(this, simpleCacheSpan);
    }

    /* JADX INFO: renamed from: u */
    private void m73542u(CacheSpan cacheSpan) {
        ArrayList arrayList = (ArrayList) this.f80335e.get(cacheSpan.f80280b);
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((Cache.Listener) arrayList.get(size)).mo73221c(this, cacheSpan);
            }
        }
        this.f80332b.mo73221c(this, cacheSpan);
    }

    /* JADX INFO: renamed from: v */
    private void m73543v(SimpleCacheSpan simpleCacheSpan, CacheSpan cacheSpan) {
        ArrayList arrayList = (ArrayList) this.f80335e.get(simpleCacheSpan.f80280b);
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((Cache.Listener) arrayList.get(size)).mo73222d(this, simpleCacheSpan, cacheSpan);
            }
        }
        this.f80332b.mo73222d(this, simpleCacheSpan, cacheSpan);
    }

    /* JADX INFO: renamed from: w */
    private static long m73544w(String str) {
        return Long.parseLong(str.substring(0, str.indexOf(46)), 16);
    }

    /* JADX INFO: renamed from: x */
    private void m73545x(CacheSpan cacheSpan) {
        CachedContent cachedContentM73487f = this.f80333c.m73487f(cacheSpan.f80280b);
        if (cachedContentM73487f == null || !cachedContentM73487f.m73473k(cacheSpan)) {
            return;
        }
        this.f80339i -= cacheSpan.f80282d;
        if (this.f80334d != null) {
            String name = cacheSpan.f80284g.getName();
            try {
                this.f80334d.m73449f(name);
            } catch (IOException unused) {
                Log.m73742i("SimpleCache", "Failed to remove file index entry for: " + name);
            }
        }
        this.f80333c.m73493n(cachedContentM73487f.f80297b);
        m73542u(cacheSpan);
    }

    /* JADX INFO: renamed from: y */
    private void m73546y() {
        ArrayList arrayList = new ArrayList();
        Iterator it = this.f80333c.m73488g().iterator();
        while (it.hasNext()) {
            for (CacheSpan cacheSpan : ((CachedContent) it.next()).m73468f()) {
                if (cacheSpan.f80284g.length() != cacheSpan.f80282d) {
                    arrayList.add(cacheSpan);
                }
            }
        }
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            m73545x((CacheSpan) arrayList.get(i3));
        }
    }

    /* JADX INFO: renamed from: z */
    private SimpleCacheSpan m73547z(String str, SimpleCacheSpan simpleCacheSpan) {
        boolean z2;
        if (!this.f80337g) {
            return simpleCacheSpan;
        }
        String name = ((File) Assertions.m73586e(simpleCacheSpan.f80284g)).getName();
        long j3 = simpleCacheSpan.f80282d;
        long jCurrentTimeMillis = System.currentTimeMillis();
        CacheFileMetadataIndex cacheFileMetadataIndex = this.f80334d;
        if (cacheFileMetadataIndex != null) {
            try {
                cacheFileMetadataIndex.m73451h(name, j3, jCurrentTimeMillis);
            } catch (IOException unused) {
                Log.m73742i("SimpleCache", "Failed to update index with new touch timestamp.");
            }
            z2 = false;
        } else {
            z2 = true;
        }
        SimpleCacheSpan simpleCacheSpanM73474l = this.f80333c.m73487f(str).m73474l(simpleCacheSpan, jCurrentTimeMillis, z2);
        m73543v(simpleCacheSpan, simpleCacheSpanM73474l);
        return simpleCacheSpanM73474l;
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    /* JADX INFO: renamed from: a */
    public synchronized CacheSpan mo73411a(String str, long j3, long j4) {
        CacheSpan cacheSpanMo73414d;
        Assertions.m73588g(!this.f80340j);
        m73548l();
        while (true) {
            cacheSpanMo73414d = mo73414d(str, j3, j4);
            if (cacheSpanMo73414d == null) {
                wait();
            }
        }
        return cacheSpanMo73414d;
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    /* JADX INFO: renamed from: b */
    public synchronized void mo73412b(String str) {
        Assertions.m73588g(!this.f80340j);
        Iterator it = m73549o(str).iterator();
        while (it.hasNext()) {
            m73545x((CacheSpan) it.next());
        }
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    /* JADX INFO: renamed from: c */
    public synchronized long mo73413c(String str, long j3, long j4) {
        long j5;
        long j6 = j4 == -1 ? Long.MAX_VALUE : j4 + j3;
        long j7 = j6 >= 0 ? j6 : Long.MAX_VALUE;
        j5 = 0;
        while (j3 < j7) {
            long cachedLength = getCachedLength(str, j3, j7 - j3);
            if (cachedLength > 0) {
                j5 += cachedLength;
            } else {
                cachedLength = -cachedLength;
            }
            j3 += cachedLength;
        }
        return j5;
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    /* JADX INFO: renamed from: d */
    public synchronized CacheSpan mo73414d(String str, long j3, long j4) {
        Assertions.m73588g(!this.f80340j);
        m73548l();
        SimpleCacheSpan simpleCacheSpanM73537p = m73537p(str, j3, j4);
        if (simpleCacheSpanM73537p.f80283f) {
            return m73547z(str, simpleCacheSpanM73537p);
        }
        if (this.f80333c.m73491k(str).m73472j(j3, simpleCacheSpanM73537p.f80282d)) {
            return simpleCacheSpanM73537p;
        }
        return null;
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    /* JADX INFO: renamed from: e */
    public synchronized void mo73415e(File file, long j3) {
        Assertions.m73588g(!this.f80340j);
        if (file.exists()) {
            if (j3 == 0) {
                file.delete();
                return;
            }
            SimpleCacheSpan simpleCacheSpan = (SimpleCacheSpan) Assertions.m73586e(SimpleCacheSpan.m73551g(file, j3, this.f80333c));
            CachedContent cachedContent = (CachedContent) Assertions.m73586e(this.f80333c.m73487f(simpleCacheSpan.f80280b));
            Assertions.m73588g(cachedContent.m73470h(simpleCacheSpan.f80281c, simpleCacheSpan.f80282d));
            long jM73558a = AbstractC10204c.m73558a(cachedContent.m73466d());
            if (jM73558a != -1) {
                Assertions.m73588g(simpleCacheSpan.f80281c + simpleCacheSpan.f80282d <= jM73558a);
            }
            if (this.f80334d == null) {
                m73534k(simpleCacheSpan);
                this.f80333c.m73495q();
                notifyAll();
                return;
            }
            try {
                this.f80334d.m73451h(file.getName(), simpleCacheSpan.f80282d, simpleCacheSpan.f80285h);
                m73534k(simpleCacheSpan);
                try {
                    this.f80333c.m73495q();
                    notifyAll();
                    return;
                } catch (IOException e3) {
                    throw new Cache.CacheException(e3);
                }
            } catch (IOException e4) {
                throw new Cache.CacheException(e4);
            }
            throw th;
        }
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    /* JADX INFO: renamed from: f */
    public synchronized void mo73416f(String str, ContentMetadataMutations contentMetadataMutations) {
        Assertions.m73588g(!this.f80340j);
        m73548l();
        this.f80333c.m73485d(str, contentMetadataMutations);
        try {
            this.f80333c.m73495q();
        } catch (IOException e3) {
            throw new Cache.CacheException(e3);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    /* JADX INFO: renamed from: g */
    public synchronized void mo73417g(CacheSpan cacheSpan) {
        Assertions.m73588g(!this.f80340j);
        m73545x(cacheSpan);
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    public synchronized long getCacheSpace() {
        Assertions.m73588g(!this.f80340j);
        return this.f80339i;
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    public synchronized long getCachedLength(String str, long j3, long j4) {
        CachedContent cachedContentM73487f;
        Assertions.m73588g(!this.f80340j);
        if (j4 == -1) {
            j4 = Long.MAX_VALUE;
        }
        cachedContentM73487f = this.f80333c.m73487f(str);
        return cachedContentM73487f != null ? cachedContentM73487f.m73465c(j3, j4) : -j4;
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    public synchronized ContentMetadata getContentMetadata(String str) {
        Assertions.m73588g(!this.f80340j);
        return this.f80333c.m73489h(str);
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    /* JADX INFO: renamed from: h */
    public synchronized void mo73418h(CacheSpan cacheSpan) {
        Assertions.m73588g(!this.f80340j);
        CachedContent cachedContent = (CachedContent) Assertions.m73586e(this.f80333c.m73487f(cacheSpan.f80280b));
        cachedContent.m73475m(cacheSpan.f80281c);
        this.f80333c.m73493n(cachedContent.f80297b);
        notifyAll();
    }

    /* JADX INFO: renamed from: l */
    public synchronized void m73548l() {
        Cache.CacheException cacheException = this.f80341k;
        if (cacheException != null) {
            throw cacheException;
        }
    }

    /* JADX INFO: renamed from: o */
    public synchronized NavigableSet m73549o(String str) {
        CachedContent cachedContentM73487f;
        try {
            Assertions.m73588g(!this.f80340j);
            cachedContentM73487f = this.f80333c.m73487f(str);
        } catch (Throwable th) {
            throw th;
        }
        return (cachedContentM73487f == null || cachedContentM73487f.m73469g()) ? new TreeSet() : new TreeSet((Collection) cachedContentM73487f.m73468f());
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache
    public synchronized File startFile(String str, long j3, long j4) {
        CachedContent cachedContentM73487f;
        File file;
        try {
            Assertions.m73588g(!this.f80340j);
            m73548l();
            cachedContentM73487f = this.f80333c.m73487f(str);
            Assertions.m73586e(cachedContentM73487f);
            Assertions.m73588g(cachedContentM73487f.m73470h(j3, j4));
            if (!this.f80331a.exists()) {
                m73535m(this.f80331a);
                m73546y();
            }
            this.f80332b.mo73443b(this, str, j3, j4);
            file = new File(this.f80331a, Integer.toString(this.f80336f.nextInt(10)));
            if (!file.exists()) {
                m73535m(file);
            }
        } catch (Throwable th) {
            throw th;
        }
        return SimpleCacheSpan.m73554j(file, cachedContentM73487f.f80296a, j3, System.currentTimeMillis());
    }
}
