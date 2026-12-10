package androidx.media3.datasource.cache;

import android.os.ConditionVariable;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.UnstableApi;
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
@UnstableApi
public final class SimpleCache implements Cache {

    /* JADX INFO: renamed from: l */
    private static final HashSet f40293l = new HashSet();

    /* JADX INFO: renamed from: a */
    private final File f40294a;

    /* JADX INFO: renamed from: b */
    private final CacheEvictor f40295b;

    /* JADX INFO: renamed from: c */
    private final CachedContentIndex f40296c;

    /* JADX INFO: renamed from: d */
    private final CacheFileMetadataIndex f40297d;

    /* JADX INFO: renamed from: e */
    private final HashMap f40298e;

    /* JADX INFO: renamed from: f */
    private final Random f40299f;

    /* JADX INFO: renamed from: g */
    private final boolean f40300g;

    /* JADX INFO: renamed from: h */
    private long f40301h;

    /* JADX INFO: renamed from: i */
    private long f40302i;

    /* JADX INFO: renamed from: j */
    private boolean f40303j;

    /* JADX INFO: renamed from: k */
    private Cache.CacheException f40304k;

    /* JADX INFO: renamed from: androidx.media3.datasource.cache.SimpleCache$1 */
    /* JADX INFO: loaded from: classes2.dex */
    class C25601 extends Thread {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ ConditionVariable f40305b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ SimpleCache f40306c;

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            synchronized (this.f40306c) {
                this.f40305b.open();
                this.f40306c.m33327q();
                this.f40306c.f40295b.onCacheInitialized();
            }
        }
    }

    /* JADX INFO: renamed from: k */
    private void m33323k(SimpleCacheSpan simpleCacheSpan) {
        this.f40296c.m33280k(simpleCacheSpan.f40243b).m33252a(simpleCacheSpan);
        this.f40302i += simpleCacheSpan.f40245d;
        m33330t(simpleCacheSpan);
    }

    /* JADX INFO: renamed from: m */
    private static void m33324m(File file) throws Cache.CacheException {
        if (file.mkdirs() || file.isDirectory()) {
            return;
        }
        String str = "Failed to create cache directory: " + file;
        Log.m32761c("SimpleCache", str);
        throw new Cache.CacheException(str);
    }

    /* JADX INFO: renamed from: n */
    private static long m33325n(File file) throws IOException {
        long jNextLong = new SecureRandom().nextLong();
        long jAbs = jNextLong == Long.MIN_VALUE ? 0L : Math.abs(jNextLong);
        File file2 = new File(file, Long.toString(jAbs, 16) + ".uid");
        if (file2.createNewFile()) {
            return jAbs;
        }
        throw new IOException("Failed to create UID file: " + file2);
    }

    /* JADX INFO: renamed from: p */
    private SimpleCacheSpan m33326p(String str, long j3, long j4) {
        SimpleCacheSpan simpleCacheSpanM33256e;
        CachedContent cachedContentM33276f = this.f40296c.m33276f(str);
        if (cachedContentM33276f == null) {
            return SimpleCacheSpan.m33341h(str, j3, j4);
        }
        while (true) {
            simpleCacheSpanM33256e = cachedContentM33276f.m33256e(j3, j4);
            if (!simpleCacheSpanM33256e.f40246f || ((File) Assertions.m32644e(simpleCacheSpanM33256e.f40247g)).length() == simpleCacheSpanM33256e.f40245d) {
                break;
            }
            m33335y();
        }
        return simpleCacheSpanM33256e;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q */
    public void m33327q() {
        if (!this.f40294a.exists()) {
            try {
                m33324m(this.f40294a);
            } catch (Cache.CacheException e3) {
                this.f40304k = e3;
                return;
            }
        }
        File[] fileArrListFiles = this.f40294a.listFiles();
        if (fileArrListFiles == null) {
            String str = "Failed to list cache directory files: " + this.f40294a;
            Log.m32761c("SimpleCache", str);
            this.f40304k = new Cache.CacheException(str);
            return;
        }
        long jM33329s = m33329s(fileArrListFiles);
        this.f40301h = jM33329s;
        if (jM33329s == -1) {
            try {
                this.f40301h = m33325n(this.f40294a);
            } catch (IOException e4) {
                String str2 = "Failed to create cache UID: " + this.f40294a;
                Log.m32762d("SimpleCache", str2, e4);
                this.f40304k = new Cache.CacheException(str2, e4);
                return;
            }
        }
        try {
            this.f40296c.m33281l(this.f40301h);
            CacheFileMetadataIndex cacheFileMetadataIndex = this.f40297d;
            if (cacheFileMetadataIndex != null) {
                cacheFileMetadataIndex.m33236e(this.f40301h);
                Map mapM33235b = this.f40297d.m33235b();
                m33328r(this.f40294a, true, fileArrListFiles, mapM33235b);
                this.f40297d.m33238g(mapM33235b.keySet());
            } else {
                m33328r(this.f40294a, true, fileArrListFiles, null);
            }
            this.f40296c.m33283p();
            try {
                this.f40296c.m33284q();
            } catch (IOException e5) {
                Log.m32762d("SimpleCache", "Storing index file failed", e5);
            }
        } catch (IOException e6) {
            String str3 = "Failed to initialize cache indices: " + this.f40294a;
            Log.m32762d("SimpleCache", str3, e6);
            this.f40304k = new Cache.CacheException(str3, e6);
        }
    }

    /* JADX INFO: renamed from: r */
    private void m33328r(File file, boolean z2, File[] fileArr, Map map) {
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
                m33328r(file2, false, file2.listFiles(), map);
            } else if (!z2 || (!CachedContentIndex.m33271m(name) && !name.endsWith(".uid"))) {
                CacheFileMetadata cacheFileMetadata = map != null ? (CacheFileMetadata) map.remove(name) : null;
                if (cacheFileMetadata != null) {
                    j4 = cacheFileMetadata.f40237a;
                    j3 = cacheFileMetadata.f40238b;
                } else {
                    j3 = -9223372036854775807L;
                    j4 = -1;
                }
                SimpleCacheSpan simpleCacheSpanM33339e = SimpleCacheSpan.m33339e(file2, j4, j3, this.f40296c);
                if (simpleCacheSpanM33339e != null) {
                    m33323k(simpleCacheSpanM33339e);
                } else {
                    file2.delete();
                }
            }
        }
    }

    /* JADX INFO: renamed from: s */
    private static long m33329s(File[] fileArr) {
        int length = fileArr.length;
        for (int i3 = 0; i3 < length; i3++) {
            File file = fileArr[i3];
            String name = file.getName();
            if (name.endsWith(".uid")) {
                try {
                    return m33333w(name);
                } catch (NumberFormatException unused) {
                    Log.m32761c("SimpleCache", "Malformed UID file: " + file);
                    file.delete();
                }
            }
        }
        return -1L;
    }

    /* JADX INFO: renamed from: t */
    private void m33330t(SimpleCacheSpan simpleCacheSpan) {
        ArrayList arrayList = (ArrayList) this.f40298e.get(simpleCacheSpan.f40243b);
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((Cache.Listener) arrayList.get(size)).mo33205c(this, simpleCacheSpan);
            }
        }
        this.f40295b.mo33205c(this, simpleCacheSpan);
    }

    /* JADX INFO: renamed from: u */
    private void m33331u(CacheSpan cacheSpan) {
        ArrayList arrayList = (ArrayList) this.f40298e.get(cacheSpan.f40243b);
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((Cache.Listener) arrayList.get(size)).mo33206d(this, cacheSpan);
            }
        }
        this.f40295b.mo33206d(this, cacheSpan);
    }

    /* JADX INFO: renamed from: v */
    private void m33332v(SimpleCacheSpan simpleCacheSpan, CacheSpan cacheSpan) {
        ArrayList arrayList = (ArrayList) this.f40298e.get(simpleCacheSpan.f40243b);
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((Cache.Listener) arrayList.get(size)).mo33204b(this, simpleCacheSpan, cacheSpan);
            }
        }
        this.f40295b.mo33204b(this, simpleCacheSpan, cacheSpan);
    }

    /* JADX INFO: renamed from: w */
    private static long m33333w(String str) {
        return Long.parseLong(str.substring(0, str.indexOf(46)), 16);
    }

    /* JADX INFO: renamed from: x */
    private void m33334x(CacheSpan cacheSpan) {
        CachedContent cachedContentM33276f = this.f40296c.m33276f(cacheSpan.f40243b);
        if (cachedContentM33276f == null || !cachedContentM33276f.m33262k(cacheSpan)) {
            return;
        }
        this.f40302i -= cacheSpan.f40245d;
        if (this.f40297d != null) {
            String name = ((File) Assertions.m32644e(cacheSpan.f40247g)).getName();
            try {
                this.f40297d.m33237f(name);
            } catch (IOException unused) {
                Log.m32767i("SimpleCache", "Failed to remove file index entry for: " + name);
            }
        }
        this.f40296c.m33282n(cachedContentM33276f.f40260b);
        m33331u(cacheSpan);
    }

    /* JADX INFO: renamed from: y */
    private void m33335y() {
        ArrayList arrayList = new ArrayList();
        Iterator it = this.f40296c.m33277g().iterator();
        while (it.hasNext()) {
            for (CacheSpan cacheSpan : ((CachedContent) it.next()).m33257f()) {
                if (((File) Assertions.m32644e(cacheSpan.f40247g)).length() != cacheSpan.f40245d) {
                    arrayList.add(cacheSpan);
                }
            }
        }
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            m33334x((CacheSpan) arrayList.get(i3));
        }
    }

    /* JADX INFO: renamed from: z */
    private SimpleCacheSpan m33336z(String str, SimpleCacheSpan simpleCacheSpan) {
        boolean z2;
        if (!this.f40300g) {
            return simpleCacheSpan;
        }
        String name = ((File) Assertions.m32644e(simpleCacheSpan.f40247g)).getName();
        long j3 = simpleCacheSpan.f40245d;
        long jCurrentTimeMillis = System.currentTimeMillis();
        CacheFileMetadataIndex cacheFileMetadataIndex = this.f40297d;
        if (cacheFileMetadataIndex != null) {
            try {
                cacheFileMetadataIndex.m33239h(name, j3, jCurrentTimeMillis);
            } catch (IOException unused) {
                Log.m32767i("SimpleCache", "Failed to update index with new touch timestamp.");
            }
            z2 = false;
        } else {
            z2 = true;
        }
        SimpleCacheSpan simpleCacheSpanM33263l = ((CachedContent) Assertions.m32644e(this.f40296c.m33276f(str))).m33263l(simpleCacheSpan, jCurrentTimeMillis, z2);
        m33332v(simpleCacheSpan, simpleCacheSpanM33263l);
        return simpleCacheSpanM33263l;
    }

    @Override // androidx.media3.datasource.cache.Cache
    /* JADX INFO: renamed from: a */
    public synchronized CacheSpan mo33196a(String str, long j3, long j4) {
        CacheSpan cacheSpanMo33199d;
        Assertions.m32646g(!this.f40303j);
        m33337l();
        while (true) {
            cacheSpanMo33199d = mo33199d(str, j3, j4);
            if (cacheSpanMo33199d == null) {
                wait();
            }
        }
        return cacheSpanMo33199d;
    }

    @Override // androidx.media3.datasource.cache.Cache
    /* JADX INFO: renamed from: b */
    public synchronized void mo33197b(String str) {
        Assertions.m32646g(!this.f40303j);
        Iterator it = m33338o(str).iterator();
        while (it.hasNext()) {
            m33334x((CacheSpan) it.next());
        }
    }

    @Override // androidx.media3.datasource.cache.Cache
    /* JADX INFO: renamed from: c */
    public synchronized long mo33198c(String str, long j3, long j4) {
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

    @Override // androidx.media3.datasource.cache.Cache
    /* JADX INFO: renamed from: d */
    public synchronized CacheSpan mo33199d(String str, long j3, long j4) {
        Assertions.m32646g(!this.f40303j);
        m33337l();
        SimpleCacheSpan simpleCacheSpanM33326p = m33326p(str, j3, j4);
        if (simpleCacheSpanM33326p.f40246f) {
            return m33336z(str, simpleCacheSpanM33326p);
        }
        if (this.f40296c.m33280k(str).m33261j(j3, simpleCacheSpanM33326p.f40245d)) {
            return simpleCacheSpanM33326p;
        }
        return null;
    }

    @Override // androidx.media3.datasource.cache.Cache
    /* JADX INFO: renamed from: e */
    public synchronized void mo33200e(File file, long j3) {
        Assertions.m32646g(!this.f40303j);
        if (file.exists()) {
            if (j3 == 0) {
                file.delete();
                return;
            }
            SimpleCacheSpan simpleCacheSpan = (SimpleCacheSpan) Assertions.m32644e(SimpleCacheSpan.m33340g(file, j3, this.f40296c));
            CachedContent cachedContent = (CachedContent) Assertions.m32644e(this.f40296c.m33276f(simpleCacheSpan.f40243b));
            Assertions.m32646g(cachedContent.m33259h(simpleCacheSpan.f40244c, simpleCacheSpan.f40245d));
            long jM33347a = AbstractC2563c.m33347a(cachedContent.m33255d());
            if (jM33347a != -1) {
                Assertions.m32646g(simpleCacheSpan.f40244c + simpleCacheSpan.f40245d <= jM33347a);
            }
            if (this.f40297d == null) {
                m33323k(simpleCacheSpan);
                this.f40296c.m33284q();
                notifyAll();
                return;
            }
            try {
                this.f40297d.m33239h(file.getName(), simpleCacheSpan.f40245d, simpleCacheSpan.f40248h);
                m33323k(simpleCacheSpan);
                try {
                    this.f40296c.m33284q();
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

    @Override // androidx.media3.datasource.cache.Cache
    /* JADX INFO: renamed from: f */
    public synchronized void mo33201f(CacheSpan cacheSpan) {
        Assertions.m32646g(!this.f40303j);
        m33334x(cacheSpan);
    }

    @Override // androidx.media3.datasource.cache.Cache
    /* JADX INFO: renamed from: g */
    public synchronized void mo33202g(CacheSpan cacheSpan) {
        Assertions.m32646g(!this.f40303j);
        CachedContent cachedContent = (CachedContent) Assertions.m32644e(this.f40296c.m33276f(cacheSpan.f40243b));
        cachedContent.m33264m(cacheSpan.f40244c);
        this.f40296c.m33282n(cachedContent.f40260b);
        notifyAll();
    }

    @Override // androidx.media3.datasource.cache.Cache
    public synchronized long getCacheSpace() {
        Assertions.m32646g(!this.f40303j);
        return this.f40302i;
    }

    @Override // androidx.media3.datasource.cache.Cache
    public synchronized long getCachedLength(String str, long j3, long j4) {
        CachedContent cachedContentM33276f;
        Assertions.m32646g(!this.f40303j);
        if (j4 == -1) {
            j4 = Long.MAX_VALUE;
        }
        cachedContentM33276f = this.f40296c.m33276f(str);
        return cachedContentM33276f != null ? cachedContentM33276f.m33254c(j3, j4) : -j4;
    }

    @Override // androidx.media3.datasource.cache.Cache
    public synchronized ContentMetadata getContentMetadata(String str) {
        Assertions.m32646g(!this.f40303j);
        return this.f40296c.m33278h(str);
    }

    @Override // androidx.media3.datasource.cache.Cache
    /* JADX INFO: renamed from: h */
    public synchronized void mo33203h(String str, ContentMetadataMutations contentMetadataMutations) {
        Assertions.m32646g(!this.f40303j);
        m33337l();
        this.f40296c.m33274d(str, contentMetadataMutations);
        try {
            this.f40296c.m33284q();
        } catch (IOException e3) {
            throw new Cache.CacheException(e3);
        }
    }

    /* JADX INFO: renamed from: l */
    public synchronized void m33337l() {
        Cache.CacheException cacheException = this.f40304k;
        if (cacheException != null) {
            throw cacheException;
        }
    }

    /* JADX INFO: renamed from: o */
    public synchronized NavigableSet m33338o(String str) {
        CachedContent cachedContentM33276f;
        try {
            Assertions.m32646g(!this.f40303j);
            cachedContentM33276f = this.f40296c.m33276f(str);
        } catch (Throwable th) {
            throw th;
        }
        return (cachedContentM33276f == null || cachedContentM33276f.m33258g()) ? new TreeSet() : new TreeSet((Collection) cachedContentM33276f.m33257f());
    }

    @Override // androidx.media3.datasource.cache.Cache
    public synchronized File startFile(String str, long j3, long j4) {
        CachedContent cachedContentM33276f;
        File file;
        try {
            Assertions.m32646g(!this.f40303j);
            m33337l();
            cachedContentM33276f = this.f40296c.m33276f(str);
            Assertions.m32644e(cachedContentM33276f);
            Assertions.m32646g(cachedContentM33276f.m33259h(j3, j4));
            if (!this.f40294a.exists()) {
                m33324m(this.f40294a);
                m33335y();
            }
            this.f40295b.mo33231a(this, str, j3, j4);
            file = new File(this.f40294a, Integer.toString(this.f40299f.nextInt(10)));
            if (!file.exists()) {
                m33324m(file);
            }
        } catch (Throwable th) {
            throw th;
        }
        return SimpleCacheSpan.m33343j(file, cachedContentM33276f.f40259a, j3, System.currentTimeMillis());
    }
}
